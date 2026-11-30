package com.disney.wdpro.recommender.ui.experiences;

import android.text.Spanned;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.recommender.cms.database.dto.model.DisplayableFacetData;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapterUtils;", "", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "<init>", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "getDisplayableFacetsForItem", "", "Lcom/disney/wdpro/recommender/ui/experiences/DisplayableFacetAdapterItem;", "facilityFacets", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "shouldShowHeight", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExperiencesItemAdapterUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExperiencesItemAdapterUtils.kt\ncom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapterUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,31:1\n1068#2:32\n1869#2:33\n295#2,2:34\n1870#2:37\n1#3:36\n*S KotlinDebug\n*F\n+ 1 ExperiencesItemAdapterUtils.kt\ncom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapterUtils\n*L\n15#1:32\n15#1:33\n16#1:34,2\n15#1:37\n*E\n"})
public final class ExperiencesItemAdapterUtils {
    public static final int $stable = 8;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @Inject
    public ExperiencesItemAdapterUtils(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        this.recommenderThemer = recommenderThemer;
    }

    @NotNull
    public final List<DisplayableFacetAdapterItem> getDisplayableFacetsForItem(@NotNull List<FacilityFacet> facilityFacets, boolean shouldShowHeight) {
        List<DisplayableFacetData> listSortedWith;
        Object next;
        String value;
        Intrinsics.checkNotNullParameter(facilityFacets, "facilityFacets");
        ArrayList arrayList = new ArrayList();
        List displayableFacets = this.recommenderThemer.getDisplayableFacets();
        if (displayableFacets != null && (listSortedWith = CollectionsKt.sortedWith(displayableFacets, new Comparator() { // from class: com.disney.wdpro.recommender.ui.experiences.ExperiencesItemAdapterUtils$getDisplayableFacetsForItem$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((DisplayableFacetData) t2).getPriority()), Integer.valueOf(((DisplayableFacetData) t).getPriority()));
            }
        })) != null) {
            for (DisplayableFacetData displayableFacetData : listSortedWith) {
                Iterator<T> it = facilityFacets.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((FacilityFacet) next).getFacetId(), displayableFacetData.getFacetId()));
                FacilityFacet facilityFacet = (FacilityFacet) next;
                if (facilityFacet != null) {
                    String titleKey = displayableFacetData.getTitleKey();
                    if (titleKey == null || (value = this.recommenderThemer.getExperienceDataStringForKey(titleKey)) == null) {
                        value = facilityFacet.getValue();
                    }
                    if (Intrinsics.areEqual(facilityFacet.getCategory(), "height") && shouldShowHeight) {
                        Intrinsics.checkNotNull(value);
                        arrayList.add(new DisplayableFacetAdapterItem(value, null));
                    } else if (!Intrinsics.areEqual(facilityFacet.getCategory(), "height")) {
                        String iconKey = displayableFacetData.getIconKey();
                        Spanned experienceDataPeptasiaForKey = iconKey != null ? this.recommenderThemer.getExperienceDataPeptasiaForKey(iconKey) : null;
                        Intrinsics.checkNotNull(value);
                        arrayList.add(new DisplayableFacetAdapterItem(value, experienceDataPeptasiaForKey));
                    }
                }
            }
        }
        return arrayList;
    }
}
