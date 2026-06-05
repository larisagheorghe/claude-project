import { SupplierDto } from '../../types/dtos/supplier.dto';

export const MOCK_SUPPLIERS: SupplierDto[] = [
    {
        id: 'supp-1',
        name: 'TechSource Ltd',
        contactEmail: 'contact@techsource.com',
        contactPhone: '+40 21 000 0001'
    },
    {
        id: 'supp-2',
        name: 'Fashion Depot',
        contactEmail: 'hello@fashiondepot.com',
        contactPhone: '+40 21 000 0002'
    },
    {
        id: 'supp-3',
        name: 'HomeGoods Supply Co',
        contactEmail: 'info@homegoodssupply.com',
        contactPhone: '+40 21 000 0003'
    },
    {
        id: 'supp-4',
        name: 'ActiveLife Wholesale',
        contactEmail: 'sales@activelife.com',
        contactPhone: '+40 21 000 0004'
    }
];
