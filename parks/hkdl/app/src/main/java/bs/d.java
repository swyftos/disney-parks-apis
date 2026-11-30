package bs;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.support.accessibility.DisneyCheckBox;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class d implements s9.a {
    public final DisneyCheckBox requiredMagicBandsOptOutCheckbox;
    public final TextView requiredMagicBandsOptOutTitle;
    private final LinearLayout rootView;

    private d(LinearLayout linearLayout, DisneyCheckBox disneyCheckBox, TextView textView) {
        this.rootView = linearLayout;
        this.requiredMagicBandsOptOutCheckbox = disneyCheckBox;
        this.requiredMagicBandsOptOutTitle = textView;
    }

    public static d a(View view) {
        int i = xr.a.required_magic_bands_opt_out_checkbox;
        DisneyCheckBox disneyCheckBoxA = s9.b.a(view, i);
        if (disneyCheckBoxA != null) {
            i = xr.a.required_magic_bands_opt_out_title;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null) {
                return new d((LinearLayout) view, disneyCheckBoxA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static d c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(xr.c.magic_bands_opt_out_update, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
