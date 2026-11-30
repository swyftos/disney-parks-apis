package qs;

import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import com.disney.wdpro.facility.model.FacilityFacet;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class o {
    private final qt.h facetCategoryConfig;

    @Inject
    bp.l glueTextUtil;

    @Inject
    public o(qt.h hVar) {
        this.facetCategoryConfig = hVar;
    }

    private boolean e(au.x xVar) {
        return !FacilityFacet.filterById(xVar.getFacets(), this.facetCategoryConfig.j(au.j.a.MOBILE_ORDER)).isEmpty();
    }

    public CharSequence a(List<FacilityFacet> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        k70.d dVar = new k70.d(this.facetCategoryConfig.d());
        dVar.l(ns.d.f(this.facetCategoryConfig.d(), FacilityFacet.filterByCategory(list, this.facetCategoryConfig.j(au.j.a.PRICE_RANGE)), false));
        Iterator<FacilityFacet> it = FacilityFacet.filterByCategory(list, this.facetCategoryConfig.j(au.j.a.CUISINE)).iterator();
        while (it.hasNext()) {
            dVar.l(it.next().getValue());
        }
        return dVar.toString();
    }

    public CharSequence b(List<FacilityFacet> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (FacilityFacet facilityFacet : FacilityFacet.filterByCategory(list, this.facetCategoryConfig.j(au.j.a.PRICE_RANGE))) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) " - ");
            }
            int length = spannableStringBuilder.length();
            String urlFriendlyId = facilityFacet.getUrlFriendlyId();
            spannableStringBuilder.append((CharSequence) urlFriendlyId);
            spannableStringBuilder.setSpan(new StyleSpan(1), length, urlFriendlyId.length() + length, 0);
        }
        for (FacilityFacet facilityFacet2 : FacilityFacet.filterByCategory(list, this.facetCategoryConfig.j(au.j.a.CUISINE))) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append((CharSequence) facilityFacet2.getValue());
        }
        return spannableStringBuilder;
    }

    CharSequence c(au.x xVar) {
        return e(xVar) ? xVar.M1(this.facetCategoryConfig.d()) : "";
    }

    CharSequence d(au.x xVar) {
        return e(xVar) ? this.glueTextUtil.c(this.facetCategoryConfig.d().getString(xVar.F1().getTitle())) : "";
    }
}
