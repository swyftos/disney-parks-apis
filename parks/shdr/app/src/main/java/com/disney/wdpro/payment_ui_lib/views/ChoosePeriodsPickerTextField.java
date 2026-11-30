package com.disney.wdpro.payment_ui_lib.views;

import android.content.Context;
import android.util.AttributeSet;
import com.disney.wdpro.payment_ui_lib.model.InstallmentPeriod;
import com.disney.wdpro.support.input.PickerTextField;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ChoosePeriodsPickerTextField extends PickerTextField<InstallmentPeriod> {
    private Context context;

    public ChoosePeriodsPickerTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.context = context;
    }

    private void loadContent(InstallmentPeriod[] installmentPeriodArr) {
        loadContent(installmentPeriodArr, "", getContext());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSelectedPeriod(String str) {
        Preconditions.checkArgument(!Strings.isNullOrEmpty(str));
        int i = 0;
        while (true) {
            T[] tArr = this.entries;
            if (i >= ((InstallmentPeriod[]) tArr).length) {
                getEditText().setText("");
                return;
            } else {
                if (((InstallmentPeriod[]) tArr)[i].getInstallmentPeriod().equals(str)) {
                    setSelectedEntry(((InstallmentPeriod[]) this.entries)[i]);
                    return;
                }
                i++;
            }
        }
    }

    public void showInstallmentPeriodsList(InstallmentPeriod[] installmentPeriodArr) {
        loadContent(installmentPeriodArr);
        if (getSelectedEntry() == null) {
            setSelectedEntry(installmentPeriodArr[0]);
        }
    }
}
