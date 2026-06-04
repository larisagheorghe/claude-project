import {
    buildProductsById,
    calculateCartSubtotal,
    calculateLineTotal,
    toCreateOrderDto
} from './cart.utils';
import { CartItem } from '../types/cart-item.type';
import { AddressDto } from '../../../core/types/dtos/location.dto';
import { ProductDto } from '../../../core/types/dtos/product.dto';

const mockAddress: AddressDto = {
    country: 'RO',
    city: 'Cluj-Napoca',
    county: 'Cluj',
    streetAddress: 'Str. Test 1'
};

const makeProduct = (id: string, price: number): ProductDto =>
    ({
        id,
        name: 'Product',
        price,
        weight: 1,
        imageUrl: '',
        category: { id: 'cat-1', name: 'Cat' }
    }) as ProductDto;

describe('toCreateOrderDto()', () => {
    it('should return null when items array is empty', () => {
        expect(toCreateOrderDto([], mockAddress)).toBeNull();
    });

    it('should return a dto with items and address when items are present', () => {
        const items: CartItem[] = [{ productId: 'prod-1', quantity: 2 }];
        const result = toCreateOrderDto(items, mockAddress);

        expect(result).not.toBeNull();
        expect(result!.items).toEqual([{ productId: 'prod-1', quantity: 2 }]);
        expect(result!.address).toEqual(mockAddress);
    });

    it('should map multiple items correctly', () => {
        const items: CartItem[] = [
            { productId: 'prod-1', quantity: 1 },
            { productId: 'prod-2', quantity: 3 }
        ];
        const result = toCreateOrderDto(items, mockAddress);

        expect(result!.items).toHaveLength(2);
        expect(result!.items[1]).toEqual({ productId: 'prod-2', quantity: 3 });
    });

    it('should include the address unchanged in the payload', () => {
        const items: CartItem[] = [{ productId: 'prod-1', quantity: 1 }];
        const result = toCreateOrderDto(items, mockAddress);

        expect(result!.address.country).toBe('RO');
        expect(result!.address.streetAddress).toBe('Str. Test 1');
    });
});

describe('buildProductsById()', () => {
    it('should return an empty map for empty array', () => {
        expect(buildProductsById([])).toEqual(new Map());
    });

    it('should build a map keyed by product id', () => {
        const p1 = makeProduct('a', 10);
        const p2 = makeProduct('b', 20);
        const map = buildProductsById([p1, p2]);

        expect(map.size).toBe(2);
        expect(map.get('a')).toBe(p1);
        expect(map.get('b')).toBe(p2);
    });
});

describe('calculateLineTotal()', () => {
    it('should multiply quantity by price and return two decimal places', () => {
        expect(calculateLineTotal(3, 9.99)).toBe('29.97');
    });

    it('should return "0.00" when quantity is zero', () => {
        expect(calculateLineTotal(0, 9.99)).toBe('0.00');
    });

    it('should handle fractional prices with correct rounding', () => {
        expect(calculateLineTotal(2, 0.005)).toBe('0.01');
    });
});

describe('calculateCartSubtotal()', () => {
    it('should return "0.00" for empty cart', () => {
        expect(calculateCartSubtotal([], new Map())).toBe('0.00');
    });

    it('should sum line totals for all items', () => {
        const p1 = makeProduct('p1', 10);
        const p2 = makeProduct('p2', 5);
        const map = new Map([
            ['p1', p1],
            ['p2', p2]
        ]);
        const items: CartItem[] = [
            { productId: 'p1', quantity: 2 },
            { productId: 'p2', quantity: 3 }
        ];

        expect(calculateCartSubtotal(items, map)).toBe('35.00');
    });

    it('should skip items whose product is not in the map', () => {
        const p1 = makeProduct('p1', 10);
        const map = new Map([['p1', p1]]);
        const items: CartItem[] = [
            { productId: 'p1', quantity: 1 },
            { productId: 'unknown', quantity: 5 }
        ];

        expect(calculateCartSubtotal(items, map)).toBe('10.00');
    });
});
