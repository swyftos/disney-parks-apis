package com.disney.wdpro.ma.support.colorpicker.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.disney.wdpro.ma.support.colorpicker.R;
import com.disney.wdpro.ma.support.colorpicker.view.MAColorPickerView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public final class MaColorCustomizeViewBinding implements a {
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

    public static MaColorCustomizeViewBinding bind(View view) {
        Group groupA;
        int i = R.id.colorPickerUsageDescriptionView;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.colorPickerView;
            MAColorPickerView mAColorPickerView = (MAColorPickerView) b.a(view, i);
            if (mAColorPickerView != null) {
                i = R.id.colorTitle;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.colorValue;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.customizeDoneButton;
                        Button button = (Button) b.a(view, i);
                        if (button != null && (groupA = b.a(view, (i = R.id.expandedViewsGroup))) != null) {
                            return new MaColorCustomizeViewBinding((ConstraintLayout) view, textView, mAColorPickerView, textView2, textView3, button, groupA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaColorCustomizeViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaColorCustomizeViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_color_customize_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
