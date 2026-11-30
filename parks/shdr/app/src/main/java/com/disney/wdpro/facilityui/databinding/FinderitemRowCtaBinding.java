package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.support.views.CTASection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderitemRowCtaBinding implements ViewBinding {
    private final CTASection rootView;

    private FinderitemRowCtaBinding(CTASection cTASection) {
        this.rootView = cTASection;
    }

    public static FinderitemRowCtaBinding bind(View view) {
        if (view != null) {
            return new FinderitemRowCtaBinding((CTASection) view);
        }
        throw new NullPointerException("rootView");
    }

    public static FinderitemRowCtaBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderitemRowCtaBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finderitem_row_cta, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public CTASection getRoot() {
        return this.rootView;
    }
}
