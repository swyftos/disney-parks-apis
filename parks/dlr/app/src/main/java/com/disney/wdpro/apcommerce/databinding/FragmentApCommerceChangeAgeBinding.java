package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.support.input.DatePickerTextField;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class FragmentApCommerceChangeAgeBinding implements a {
    public final Button btnContinue;
    public final DatePickerTextField changeAgeEditText;
    public final TextView changeAgeTitle;
    public final RelativeLayout guestLayout;
    public final TextView guestName;
    public final ImageView imageAvatar;
    private final RelativeLayout rootView;

    private FragmentApCommerceChangeAgeBinding(RelativeLayout relativeLayout, Button button, DatePickerTextField datePickerTextField, TextView textView, RelativeLayout relativeLayout2, TextView textView2, ImageView imageView) {
        this.rootView = relativeLayout;
        this.btnContinue = button;
        this.changeAgeEditText = datePickerTextField;
        this.changeAgeTitle = textView;
        this.guestLayout = relativeLayout2;
        this.guestName = textView2;
        this.imageAvatar = imageView;
    }

    public static FragmentApCommerceChangeAgeBinding bind(View view) {
        DatePickerTextField datePickerTextFieldA;
        int i = R.id.btn_continue;
        Button button = (Button) b.a(view, i);
        if (button != null && (datePickerTextFieldA = b.a(view, (i = R.id.change_age_edit_text))) != null) {
            i = R.id.change_age_title;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.guest_layout;
                RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
                if (relativeLayout != null) {
                    i = R.id.guest_name;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.image_avatar;
                        ImageView imageView = (ImageView) b.a(view, i);
                        if (imageView != null) {
                            return new FragmentApCommerceChangeAgeBinding((RelativeLayout) view, button, datePickerTextFieldA, textView, relativeLayout, textView2, imageView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentApCommerceChangeAgeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentApCommerceChangeAgeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ap_commerce_change_age, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
