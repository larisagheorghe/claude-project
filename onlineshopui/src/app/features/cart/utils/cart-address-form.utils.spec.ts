import { createAddressForm } from './cart-address-form.utils';

describe('createAddressForm()', () => {
    it('should create a form group with four controls', () => {
        const form = createAddressForm();
        expect(form.controls['country']).toBeTruthy();
        expect(form.controls['city']).toBeTruthy();
        expect(form.controls['county']).toBeTruthy();
        expect(form.controls['streetAddress']).toBeTruthy();
    });

    it('should be invalid when all fields are empty', () => {
        const form = createAddressForm();
        expect(form.invalid).toBe(true);
    });

    it('should be valid when all fields are populated', () => {
        const form = createAddressForm();
        form.setValue({
            country: 'RO',
            city: 'Cluj-Napoca',
            county: 'Cluj',
            streetAddress: 'Str. Test 1'
        });
        expect(form.valid).toBe(true);
    });

    it('should be invalid when country is empty', () => {
        const form = createAddressForm();
        form.setValue({
            country: '',
            city: 'Cluj-Napoca',
            county: 'Cluj',
            streetAddress: 'Str. Test 1'
        });
        expect(form.controls['country'].hasError('required')).toBe(true);
        expect(form.invalid).toBe(true);
    });

    it('should be invalid when city is empty', () => {
        const form = createAddressForm();
        form.setValue({ country: 'RO', city: '', county: 'Cluj', streetAddress: 'Str. Test 1' });
        expect(form.controls['city'].hasError('required')).toBe(true);
        expect(form.invalid).toBe(true);
    });

    it('should be invalid when county is empty', () => {
        const form = createAddressForm();
        form.setValue({
            country: 'RO',
            city: 'Cluj-Napoca',
            county: '',
            streetAddress: 'Str. Test 1'
        });
        expect(form.controls['county'].hasError('required')).toBe(true);
        expect(form.invalid).toBe(true);
    });

    it('should be invalid when streetAddress is empty', () => {
        const form = createAddressForm();
        form.setValue({ country: 'RO', city: 'Cluj-Napoca', county: 'Cluj', streetAddress: '' });
        expect(form.controls['streetAddress'].hasError('required')).toBe(true);
        expect(form.invalid).toBe(true);
    });

    it('should start with pristine and untouched state', () => {
        const form = createAddressForm();
        expect(form.pristine).toBe(true);
        expect(form.untouched).toBe(true);
    });

    it('should initialise all controls with empty string values', () => {
        const form = createAddressForm();
        expect(form.getRawValue()).toEqual({
            country: '',
            city: '',
            county: '',
            streetAddress: ''
        });
    });

    it('should be invalid when country is whitespace-only', () => {
        const form = createAddressForm();
        form.setValue({
            country: '   ',
            city: 'Cluj-Napoca',
            county: 'Cluj',
            streetAddress: 'Str. Test 1'
        });
        expect(form.controls['country'].hasError('pattern')).toBe(true);
        expect(form.invalid).toBe(true);
    });

    it('should be invalid when city is whitespace-only', () => {
        const form = createAddressForm();
        form.setValue({ country: 'RO', city: '   ', county: 'Cluj', streetAddress: 'Str. Test 1' });
        expect(form.controls['city'].hasError('pattern')).toBe(true);
        expect(form.invalid).toBe(true);
    });

    it('should be invalid when county is whitespace-only', () => {
        const form = createAddressForm();
        form.setValue({
            country: 'RO',
            city: 'Cluj-Napoca',
            county: '   ',
            streetAddress: 'Str. Test 1'
        });
        expect(form.controls['county'].hasError('pattern')).toBe(true);
        expect(form.invalid).toBe(true);
    });

    it('should be invalid when streetAddress is whitespace-only', () => {
        const form = createAddressForm();
        form.setValue({ country: 'RO', city: 'Cluj-Napoca', county: 'Cluj', streetAddress: '   ' });
        expect(form.controls['streetAddress'].hasError('pattern')).toBe(true);
        expect(form.invalid).toBe(true);
    });
});
