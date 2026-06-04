import { FormControl, FormGroup, Validators } from '@angular/forms';

function nonBlank(): ReturnType<typeof Validators.pattern> {
    return Validators.pattern(/\S/);
}

export function createAddressForm(): FormGroup {
    return new FormGroup({
        country: new FormControl<string>('', {
            nonNullable: true,
            validators: [Validators.required, nonBlank()]
        }),
        city: new FormControl<string>('', {
            nonNullable: true,
            validators: [Validators.required, nonBlank()]
        }),
        county: new FormControl<string>('', {
            nonNullable: true,
            validators: [Validators.required, nonBlank()]
        }),
        streetAddress: new FormControl<string>('', {
            nonNullable: true,
            validators: [Validators.required, nonBlank()]
        })
    });
}
