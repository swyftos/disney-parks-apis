package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.views.AvenirTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class CustomDialogTitleItemBinding implements ViewBinding {
    private final AvenirTextView rootView;

    private CustomDialogTitleItemBinding(AvenirTextView avenirTextView) {
        this.rootView = avenirTextView;
    }

    public static CustomDialogTitleItemBinding bind(View view) {
        if (view != null) {
            return new CustomDialogTitleItemBinding((AvenirTextView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static CustomDialogTitleItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CustomDialogTitleItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.custom_dialog_title_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public AvenirTextView getRoot() {
        return this.rootView;
    }
}
