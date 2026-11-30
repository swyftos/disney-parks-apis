package com.disney.wdpro.support.input.validation;

import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.support.input.DatePickerTextField;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class MaxDateValidator extends AbstractValidator {
    private Date maxDate;
    private SimpleDateFormat simpleDateFormat;

    public MaxDateValidator(Date maxDate) {
        this.maxDate = maxDate;
        this.simpleDateFormat = new SimpleDateFormat(DatePickerTextField.DEFAULT_FORMAT, Locale.US);
    }

    public MaxDateValidator(Date maxDate, SimpleDateFormat dateFormat) {
        this.maxDate = maxDate;
        this.simpleDateFormat = dateFormat;
    }

    @Override // com.disney.wdpro.support.input.validation.Validator
    public boolean validate(String input) {
        if (input.isEmpty()) {
            return true;
        }
        try {
            return this.simpleDateFormat.parse(input).before(this.maxDate);
        } catch (ParseException e) {
            DLog.e(e, "Check Date Input", new Object[0]);
            return false;
        }
    }
}
