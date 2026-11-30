package b50;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class b implements s9.a {
    public final View bottomShadow;
    private final LinearLayout rootView;
    public final LinearLayout sectionHeader;
    public final LinearLayout sectionHeaderInnerLayout;
    public final TextView subtitleText;
    public final TextView titleText;

    private b(LinearLayout linearLayout, View view, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.bottomShadow = view;
        this.sectionHeader = linearLayout2;
        this.sectionHeaderInnerLayout = linearLayout3;
        this.subtitleText = textView;
        this.titleText = textView2;
    }

    public static b a(View view) {
        int i = b40.f.bottomShadow;
        View viewA = s9.b.a(view, i);
        if (viewA != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = b40.f.sectionHeaderInnerLayout;
            LinearLayout linearLayout2 = (LinearLayout) s9.b.a(view, i);
            if (linearLayout2 != null) {
                i = b40.f.subtitleText;
                TextView textView = (TextView) s9.b.a(view, i);
                if (textView != null) {
                    i = b40.f.titleText;
                    TextView textView2 = (TextView) s9.b.a(view, i);
                    if (textView2 != null) {
                        return new b(linearLayout, viewA, linearLayout, linearLayout2, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static b c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b40.h.common_section_header, viewGroup, false);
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
