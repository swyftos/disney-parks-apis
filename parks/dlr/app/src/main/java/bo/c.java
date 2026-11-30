package bo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.support.views.CTASection;

/* JADX INFO: loaded from: classes35.dex */
public final class c implements z9.a {
    public final CTASection itemCtaSection;
    private final CTASection rootView;

    private c(CTASection cTASection, CTASection cTASection2) {
        this.rootView = cTASection;
        this.itemCtaSection = cTASection2;
    }

    public static c a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        CTASection cTASection = (CTASection) view;
        return new c(cTASection, cTASection);
    }

    public static c c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(l2.finderitem_row_cta, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CTASection getRoot() {
        return this.rootView;
    }
}
