package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.fragments.detail.cta.CallToBookCTAProviderImpl;
import com.disney.wdpro.facilityui.fragments.detail.cta.PhotoPassCTA;
import com.disney.wdpro.facilityui.model.FacetCategory;
import com.disney.wdpro.facilityui.model.FacilityFinderItem;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.facilityui.util.FacilityConstantsKt;
import com.disney.wdpro.facilityui.util.FinderItemUtils;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter;
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.views.CallToAction;
import com.disney.wdpro.support.widget.TextFlowLayout;
import com.google.common.collect.Maps;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class FacilityTitleDelegateAdapter implements StickyHeaderDelegateAdapter<FacilityTitleViewHolder, FinderDetailViewModel> {
    private static final String INDOOR_FRIENDLY_ID = "indoor";
    private static final String OUTDOOR_FRIENDLY_ID = "outdoor";
    private ACPUtils acpUtils;
    private AnalyticsHelper analyticsHelper;
    private CallToBookCTAProviderImpl callToBookCTAProvider;

    public class FacilityTitleViewHolder extends RecyclerView.ViewHolder {
        private View dividerLine;
        private TextView nameTextView;
        private TextView photoPassTextView;
        private TextView reserveTextView;
        private View rootView;
        private TextView sponsorTextView;
        private TextFlowLayout textFlowLayout;

        public FacilityTitleViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.finderitem_row_title, viewGroup, false));
            this.nameTextView = (TextView) this.itemView.findViewById(R.id.finder_detail_name);
            this.sponsorTextView = (TextView) this.itemView.findViewById(R.id.finder_detail_sponsor);
            this.textFlowLayout = (TextFlowLayout) this.itemView.findViewById(R.id.textFlowLayout);
            this.reserveTextView = (TextView) this.itemView.findViewById(R.id.reserveTextView);
            this.photoPassTextView = (TextView) this.itemView.findViewById(R.id.photoPassTextView);
            this.dividerLine = this.itemView.findViewById(R.id.dividerLine);
            this.rootView = this.itemView;
        }
    }

    public static /* synthetic */ void $r8$lambda$QXGLuPc_PeMpJjgRFDb4det0asM(FacilityTitleDelegateAdapter facilityTitleDelegateAdapter, FacilityTitleViewHolder facilityTitleViewHolder, String str, View view) {
        facilityTitleDelegateAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        facilityTitleDelegateAdapter.navigationToCTASection(facilityTitleViewHolder.itemView.getContext(), new PhotoPassCTA(facilityTitleViewHolder.itemView.getContext(), str));
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public static /* synthetic */ void $r8$lambda$U1b0NtEEf6wqUbwywvxj1aiZGJs(FacilityTitleDelegateAdapter facilityTitleDelegateAdapter, FinderDetailViewModel finderDetailViewModel, FacilityTitleViewHolder facilityTitleViewHolder, View view) {
        facilityTitleDelegateAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        List<CallToAction> cTAs = facilityTitleDelegateAdapter.callToBookCTAProvider.getCTAs(finderDetailViewModel);
        if ((facilityTitleViewHolder.itemView.getContext() instanceof CTASection.CTAListener) && cTAs.size() > 0) {
            ((CTASection.CTAListener) facilityTitleViewHolder.itemView.getContext()).onCallToActionClicked(cTAs.get(0));
            facilityTitleDelegateAdapter.analyticsReservationClickEvent(finderDetailViewModel.getFinderItem());
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Inject
    public FacilityTitleDelegateAdapter(CallToBookCTAProviderImpl callToBookCTAProviderImpl, ACPUtils aCPUtils, AnalyticsHelper analyticsHelper) {
        this.callToBookCTAProvider = callToBookCTAProviderImpl;
        this.acpUtils = aCPUtils;
        this.analyticsHelper = analyticsHelper;
    }

    private void analyticsReservationClickEvent(FinderItem finderItem) {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
        analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_DETAIL_RESERVATION_EVENT, Maps.immutableEntry("page_name", finderAnalyticsConstants.buildFinderDetailPageName(finderItem.getFacilityType().name(), FacilityAnalyticsHelperUtilsKt.splitFacilityId(finderItem.getId()))), Maps.immutableEntry("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(finderItem.getId())), Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderDetailScreenType(finderItem.getFacilityType().name())), Maps.immutableEntry("entity_type", finderAnalyticsConstants.getTrackingEntityType(finderItem.getFacilityType().name())));
    }

    private List<String> buildDefaultTags(FinderDetailViewModel finderDetailViewModel) {
        String value;
        List<FacilityFacet> facetByCategory = finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.HEIGHT);
        List<FacilityFacet> facetByCategory2 = finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.THRILL_LEVEL);
        List<FacilityFacet> facetByCategory3 = finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.INTERESTS);
        ArrayList arrayList = new ArrayList();
        if (facetByCategory != null && facetByCategory.size() > 0) {
            String value2 = facetByCategory.get(0).getValue();
            if (!TextUtils.isEmpty(value2)) {
                arrayList.add(value2);
            }
        }
        if (facetByCategory3 != null && facetByCategory3.size() > 0) {
            int i = 0;
            while (true) {
                if (i >= facetByCategory3.size()) {
                    value = null;
                    break;
                }
                String urlFriendlyId = facetByCategory3.get(i).getUrlFriendlyId();
                if (urlFriendlyId.startsWith(OUTDOOR_FRIENDLY_ID) || urlFriendlyId.startsWith(INDOOR_FRIENDLY_ID)) {
                    value = facetByCategory3.get(i).getValue();
                    break;
                }
                i++;
            }
            if (!TextUtils.isEmpty(value)) {
                arrayList.add(value);
            }
        }
        if (facetByCategory2 != null && facetByCategory2.size() > 0) {
            String value3 = facetByCategory2.get(0).getValue();
            if (!TextUtils.isEmpty(value3)) {
                arrayList.add(value3);
            }
        }
        return arrayList;
    }

    private List<String> buildDiningTags(FinderDetailViewModel finderDetailViewModel) {
        ArrayList arrayList = new ArrayList();
        List<FacilityFacet> detailFacetList = finderDetailViewModel.getFinderDetailModel().getDetailFacetList();
        if (detailFacetList.isEmpty()) {
            List<FacilityFacet> facetByCategory = finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.CUISINE);
            List<FacilityFacet> facetsListForGroup = finderDetailViewModel.getFacetsListForGroup(FacetCategory.FacetCategoryTypes.DINING_EXP);
            if (facetByCategory.size() > 0) {
                arrayList.add(facetByCategory.get(0).getValue());
            }
            if (facetsListForGroup.size() > 0) {
                arrayList.add(facetsListForGroup.get(0).getValue());
                if (facetsListForGroup.size() > 1) {
                    arrayList.add(facetsListForGroup.get(1).getValue());
                    return arrayList;
                }
            }
        } else {
            for (FacilityFacet facilityFacet : detailFacetList) {
                if (arrayList.size() <= 2) {
                    arrayList.add(facilityFacet.getValue());
                }
            }
        }
        return arrayList;
    }

    private List<String> buildEntertainmentTags(FinderDetailViewModel finderDetailViewModel) {
        String value;
        List<FacilityFacet> facetByCategory = finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.INTERESTS);
        List<FacilityFacet> facetByCategory2 = finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.ENTERTAINMENT_TYPE);
        ArrayList arrayList = new ArrayList();
        if (facetByCategory != null && facetByCategory.size() > 0) {
            int i = 0;
            while (true) {
                if (i >= facetByCategory.size()) {
                    value = null;
                    break;
                }
                String urlFriendlyId = facetByCategory.get(i).getUrlFriendlyId();
                if (urlFriendlyId.startsWith(OUTDOOR_FRIENDLY_ID) || urlFriendlyId.startsWith(INDOOR_FRIENDLY_ID)) {
                    value = facetByCategory.get(i).getValue();
                    break;
                }
                i++;
            }
            if (!TextUtils.isEmpty(value)) {
                arrayList.add(value);
            }
        }
        if (facetByCategory2 != null && facetByCategory2.size() > 0) {
            arrayList.add(facetByCategory2.get(0).getValue());
        }
        return arrayList;
    }

    private List<String> buildTags(FinderDetailViewModel finderDetailViewModel) {
        String strName = finderDetailViewModel.getFinderItem().getFacilityType().name();
        if (FacilityType.FacilityTypes.DINING.name().equals(strName)) {
            return buildDiningTags(finderDetailViewModel);
        }
        if (FacilityType.FacilityTypes.ENTERTAINMENT.name().equals(strName)) {
            return buildEntertainmentTags(finderDetailViewModel);
        }
        return FacilityType.FacilityTypes.ATTRACTIONS.name().equals(strName) ? buildDefaultTags(finderDetailViewModel) : new ArrayList();
    }

    private void initPhotoPassView(final FacilityTitleViewHolder facilityTitleViewHolder, FinderDetailViewModel finderDetailViewModel) {
        if (!FacilityConstantsKt.PHOTO_PASS.equalsIgnoreCase(finderDetailViewModel.getFinderItem().getSubType())) {
            facilityTitleViewHolder.photoPassTextView.setVisibility(8);
            return;
        }
        facilityTitleViewHolder.photoPassTextView.setVisibility(0);
        final String photoPassURL = !TextUtils.isEmpty(this.acpUtils.getPhotoPassURL()) ? this.acpUtils.getPhotoPassURL() : facilityTitleViewHolder.itemView.getContext().getString(R.string.finder_detail_photo_pass_url);
        facilityTitleViewHolder.photoPassTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityTitleDelegateAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FacilityTitleDelegateAdapter.$r8$lambda$QXGLuPc_PeMpJjgRFDb4det0asM(this.f$0, facilityTitleViewHolder, photoPassURL, view);
            }
        });
    }

    private void initReserveTextView(final FacilityTitleViewHolder facilityTitleViewHolder, final FinderDetailViewModel finderDetailViewModel) {
        if (FacilityType.FacilityTypes.DINING.name().equals(finderDetailViewModel.getFinderItem().getFacilityType().name())) {
            facilityTitleViewHolder.reserveTextView.setText(R.string.finder_detail_reserve_text);
        } else {
            facilityTitleViewHolder.reserveTextView.setText(R.string.finder_detail_call_phone_text);
        }
        facilityTitleViewHolder.reserveTextView.setVisibility(TextUtils.isEmpty(((FacilityFinderItem) finderDetailViewModel.getFinderItem()).getPhoneNumber()) ? 8 : 0);
        facilityTitleViewHolder.reserveTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityTitleDelegateAdapter$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FacilityTitleDelegateAdapter.$r8$lambda$U1b0NtEEf6wqUbwywvxj1aiZGJs(this.f$0, finderDetailViewModel, facilityTitleViewHolder, view);
            }
        });
    }

    private void initTagView(FacilityTitleViewHolder facilityTitleViewHolder, List<String> list, FinderDetailViewModel finderDetailViewModel) {
        if (list.size() <= 0) {
            facilityTitleViewHolder.textFlowLayout.setVisibility(8);
            return;
        }
        facilityTitleViewHolder.textFlowLayout.initData(list);
        facilityTitleViewHolder.textFlowLayout.setVisibility(0);
        facilityTitleViewHolder.dividerLine.setVisibility(finderDetailViewModel.isShowImportantInfo() ? 0 : 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void navigationToCTASection(Context context, CallToAction callToAction) {
        if (!(context instanceof CTASection.CTAListener) || callToAction == null) {
            return;
        }
        ((CTASection.CTAListener) context).onCallToActionClicked(callToAction);
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter
    public void onBindStickyHeaderViewHolder(FacilityTitleViewHolder facilityTitleViewHolder, FinderDetailViewModel finderDetailViewModel) {
        onBindViewHolder(facilityTitleViewHolder, finderDetailViewModel);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x003d  */
    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(FacilityTitleViewHolder facilityTitleViewHolder, FinderDetailViewModel finderDetailViewModel) {
        FinderItem finderItem = finderDetailViewModel.getFinderItem();
        facilityTitleViewHolder.nameTextView.setText(Html.fromHtml(FinderItemUtils.INSTANCE.getFinderItemTitle(finderItem, finderDetailViewModel.getPoiFinderItem())));
        if (finderItem instanceof FacilityFinderItem) {
            FacilityFinderItem facilityFinderItem = (FacilityFinderItem) finderItem;
            if (TextUtils.isEmpty(facilityFinderItem.getSponsor())) {
                facilityTitleViewHolder.sponsorTextView.setVisibility(8);
            } else {
                facilityTitleViewHolder.sponsorTextView.setText(facilityFinderItem.getSponsor());
                facilityTitleViewHolder.sponsorTextView.setVisibility(0);
            }
        } else {
            facilityTitleViewHolder.sponsorTextView.setVisibility(8);
        }
        List<String> listBuildTags = buildTags(finderDetailViewModel);
        finderDetailViewModel.getFinderDetailModel().setFacilityDetailsTags(listBuildTags);
        initTagView(facilityTitleViewHolder, listBuildTags, finderDetailViewModel);
        initReserveTextView(facilityTitleViewHolder, finderDetailViewModel);
        initPhotoPassView(facilityTitleViewHolder, finderDetailViewModel);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public FacilityTitleViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new FacilityTitleViewHolder(viewGroup);
    }
}
