package com.onetrust.otpublishers.headless.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class e implements ViewBinding {
    public final RelativeLayout a;
    public final ImageView b;
    public final SwitchCompat c;
    public final TextView d;
    public final View e;
    public final TextView f;
    public final RelativeLayout g;

    public e(RelativeLayout relativeLayout, ImageView imageView, SwitchCompat switchCompat, TextView textView, View view, TextView textView2, RelativeLayout relativeLayout2) {
        this.a = relativeLayout;
        this.b = imageView;
        this.c = switchCompat;
        this.d = textView;
        this.e = view;
        this.f = textView2;
        this.g = relativeLayout2;
    }

    public static e a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        SwitchCompat switchCompatFindChildViewById;
        View viewFindChildViewById;
        View viewInflate = layoutInflater.inflate(R$layout.ot_google_vendor_list_item, viewGroup, false);
        int i = R$id.gv_show_more;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
        if (imageView != null && (switchCompatFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R$id.switchButton))) != null) {
            i = R$id.vendor_name;
            TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i);
            if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R$id.view3))) != null) {
                i = R$id.view_powered_by_logo;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(viewInflate, i);
                if (textView2 != null) {
                    i = R$id.vl_items;
                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(viewInflate, i);
                    if (relativeLayout != null) {
                        return new e((RelativeLayout) viewInflate, imageView, switchCompatFindChildViewById, textView, viewFindChildViewById, textView2, relativeLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }
}
