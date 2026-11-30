package com.onetrust.otpublishers.headless.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.viewbinding.ViewBinding;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements ViewBinding {
    public final RelativeLayout a;
    public final ImageView b;
    public final SwitchCompat c;
    public final TextView d;
    public final View e;
    public final TextView f;
    public final RelativeLayout g;

    public d(RelativeLayout relativeLayout, ImageView imageView, SwitchCompat switchCompat, TextView textView, View view, TextView textView2, RelativeLayout relativeLayout2) {
        this.a = relativeLayout;
        this.b = imageView;
        this.c = switchCompat;
        this.d = textView;
        this.e = view;
        this.f = textView2;
        this.g = relativeLayout2;
    }

    public static d a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewFindViewById;
        View viewInflate = layoutInflater.inflate(R$layout.ot_google_vendor_list_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        int i = R$id.gv_show_more;
        ImageView imageView = (ImageView) viewInflate.findViewById(i);
        if (imageView != null) {
            i = R$id.switchButton;
            SwitchCompat switchCompat = (SwitchCompat) viewInflate.findViewById(i);
            if (switchCompat != null) {
                i = R$id.vendor_name;
                TextView textView = (TextView) viewInflate.findViewById(i);
                if (textView != null && (viewFindViewById = viewInflate.findViewById((i = R$id.view3))) != null) {
                    i = R$id.view_powered_by_logo;
                    TextView textView2 = (TextView) viewInflate.findViewById(i);
                    if (textView2 != null) {
                        i = R$id.vl_items;
                        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(i);
                        if (relativeLayout != null) {
                            return new d((RelativeLayout) viewInflate, imageView, switchCompat, textView, viewFindViewById, textView2, relativeLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    public RelativeLayout a() {
        return this.a;
    }
}
