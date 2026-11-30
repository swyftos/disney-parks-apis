package com.disney.wdpro.secommerce.ui.calendar.internal;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.support.calendar.internal.k;
import com.disney.wdpro.support.util.f0;

/* JADX INFO: loaded from: classes27.dex */
public class MonthCellTextView extends AppCompatTextView {
    public MonthCellTextView(Context context) {
        this(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setAccessibility(String str, k kVar, boolean z) {
        setImportantForAccessibility(kVar.i() ? 1 : 2);
        if (kVar.j()) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            d dVarM = new d(getContext()).m(str).m(kVar.d()).m(kVar.a()).m(kVar.b());
            com.disney.wdpro.support.calendar.d.b(dVarM, kVar.k(), z);
            setContentDescription(dVarM.toString());
        }
        setFocusable(kVar.i());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void bind(String str, String str2, k kVar, boolean z) {
        setText(str);
        setVisibility(kVar.m() ? 0 : 4);
        f0.B(this, z ? kVar.f() : kVar.e());
        setAccessibility(str2, kVar, z);
    }

    public MonthCellTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MonthCellTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
