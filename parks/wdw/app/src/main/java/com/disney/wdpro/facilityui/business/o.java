package com.disney.wdpro.facilityui.business;

import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import com.disney.wdpro.facility.model.FacilityFacet;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class o {
    private final com.disney.wdpro.facilityui.manager.k facetCategoryConfig;

    @Inject
    com.disney.wdpro.commons.utils.l glueTextUtil;

    @Inject
    public o(com.disney.wdpro.facilityui.manager.k kVar) {
        this.facetCategoryConfig = kVar;
    }

    private boolean e(gp.x xVar) {
        return !FacilityFacet.filterById(xVar.getFacets(), this.facetCategoryConfig.j(gp.j.a.MOBILE_ORDER)).isEmpty();
    }

    public CharSequence a(List<FacilityFacet> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.facetCategoryConfig.d());
        dVar.m(com.disney.wdpro.facilityui.adapters.d.f(this.facetCategoryConfig.d(), FacilityFacet.filterByCategory(list, this.facetCategoryConfig.j(gp.j.a.PRICE_RANGE)), false));
        Iterator<FacilityFacet> it = FacilityFacet.filterByCategory(list, this.facetCategoryConfig.j(gp.j.a.CUISINE)).iterator();
        while (it.hasNext()) {
            dVar.m(it.next().getValue());
        }
        return dVar.toString();
    }

    public CharSequence b(List<FacilityFacet> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (FacilityFacet facilityFacet : FacilityFacet.filterByCategory(list, this.facetCategoryConfig.j(gp.j.a.PRICE_RANGE))) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) " - ");
            }
            int length = spannableStringBuilder.length();
            String urlFriendlyId = facilityFacet.getUrlFriendlyId();
            spannableStringBuilder.append((CharSequence) urlFriendlyId);
            spannableStringBuilder.setSpan(new StyleSpan(1), length, urlFriendlyId.length() + length, 0);
        }
        for (FacilityFacet facilityFacet2 : FacilityFacet.filterByCategory(list, this.facetCategoryConfig.j(gp.j.a.CUISINE))) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append((CharSequence) facilityFacet2.getValue());
        }
        return spannableStringBuilder;
    }

    CharSequence c(gp.x xVar) {
        return e(xVar) ? xVar.getFinderIcon(this.facetCategoryConfig.d()) : "";
    }

    CharSequence d(gp.x xVar) {
        return e(xVar) ? this.glueTextUtil.c(this.facetCategoryConfig.d().getString(xVar.getFacilityType().getTitle())) : "";
    }
}
