package com.disney.wdpro.support.input.validation;

import com.disney.wdpro.support.input.DatePickerTextField;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class MaxDateValidator extends AbstractValidator {
    private Date maxDate;
    private SimpleDateFormat simpleDateFormat;

    public MaxDateValidator(Date date) {
        this.maxDate = date;
        this.simpleDateFormat = new SimpleDateFormat(DatePickerTextField.DEFAULT_FORMAT, Locale.US);
    }

    public MaxDateValidator(Date date, SimpleDateFormat simpleDateFormat) {
        this.maxDate = date;
        this.simpleDateFormat = simpleDateFormat;
    }

    @Override // com.disney.wdpro.support.input.validation.Validator
    public boolean validate(String str) {
        if (str.isEmpty()) {
            return true;
        }
        try {
            return this.simpleDateFormat.parse(str).before(this.maxDate);
        } catch (ParseException unused) {
            return false;
        }
    }
}
