package com.disney.wdpro.ma.support.colorpicker.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.ma.support.colorpicker.R$id;
import com.disney.wdpro.ma.support.colorpicker.R$layout;
import com.disney.wdpro.ma.support.colorpicker.view.MAColorPickerView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MaColorCustomizeViewBinding implements ViewBinding {
    public final TextView colorPickerUsageDescriptionView;
    public final MAColorPickerView colorPickerView;
    public final TextView colorTitle;
    public final TextView colorValue;
    public final Button customizeDoneButton;
    public final Group expandedViewsGroup;
    private final ConstraintLayout rootView;

    private MaColorCustomizeViewBinding(ConstraintLayout constraintLayout, TextView textView, MAColorPickerView mAColorPickerView, TextView textView2, TextView textView3, Button button, Group group) {
        this.rootView = constraintLayout;
        this.colorPickerUsageDescriptionView = textView;
        this.colorPickerView = mAColorPickerView;
        this.colorTitle = textView2;
        this.colorValue = textView3;
        this.customizeDoneButton = button;
        this.expandedViewsGroup = group;
    }

    public static MaColorCustomizeViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.ma_color_customize_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static MaColorCustomizeViewBinding bind(View view) {
        Group groupFindChildViewById;
        int i = R$id.colorPickerUsageDescriptionView;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R$id.colorPickerView;
            MAColorPickerView mAColorPickerView = (MAColorPickerView) ViewBindings.findChildViewById(view, i);
            if (mAColorPickerView != null) {
                i = R$id.colorTitle;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R$id.colorValue;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R$id.customizeDoneButton;
                        Button button = (Button) ViewBindings.findChildViewById(view, i);
                        if (button != null && (groupFindChildViewById = ViewBindings.findChildViewById(view, (i = R$id.expandedViewsGroup))) != null) {
                            return new MaColorCustomizeViewBinding((ConstraintLayout) view, textView, mAColorPickerView, textView2, textView3, button, groupFindChildViewById);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
