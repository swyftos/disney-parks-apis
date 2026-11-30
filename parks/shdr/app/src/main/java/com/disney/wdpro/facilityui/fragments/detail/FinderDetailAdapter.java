package com.disney.wdpro.facilityui.fragments.detail;

import android.app.Activity;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facility.i18n.DisneyLocale;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.fragments.FinderDetailTncPopupListener;
import com.disney.wdpro.facilityui.fragments.FinderReminderListener;
import com.disney.wdpro.facilityui.fragments.detail.config.FinderDetailConfiguration;
import com.disney.wdpro.facilityui.fragments.detail.split.SplitAdapter;
import com.disney.wdpro.facilityui.fragments.detail.split.SplitRecyclerView;
import com.disney.wdpro.facilityui.manager.FacetCategoryConfig;
import com.disney.wdpro.facilityui.manager.FacilityTypeContainer;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.Property;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import com.disney.wdpro.facilityui.util.SchedulesFilter;
import com.disney.wdpro.support.acp.ACPUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FinderDetailAdapter extends SplitAdapter {

    @Inject
    protected ACPUtils acpUtils;
    private Map<FacilitySection, DelegateAdapter> adapterMap;
    private List<Integer> avoidDividerList;
    private final String[] avoidDividerTypeArray;

    @Inject
    protected FacetCategoryConfig facetCategoryConfig;

    @Inject
    protected FacilityLocationRule facilityLocationRule;

    @Inject
    protected FacilityStatusRule facilityStatusRule;

    @Inject
    protected FacilityTypeContainer facilityTypeContainer;

    @Inject
    protected FinderDetailConfiguration finderDetailConfiguration;
    private FinderDetailModel finderDetailModel;
    private FinderDetailViewModel finderDetailViewModel;
    private PromotionDelegateAdapter.PromotionLoadListener loadListener;

    @Inject
    protected DisneyLocale locale;

    @Inject
    protected List<Property> properties;
    private FinderReminderListener reminderListener;

    @Inject
    protected SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper;

    @Inject
    protected SchedulesFilter schedulesFilter;

    @Inject
    protected Time time;
    private FinderDetailTncPopupListener tncpopupListener;

    public FinderDetailAdapter(Activity activity, FinderDetailModel finderDetailModel, FacilitySection facilitySection, FacilitySection facilitySection2, SplitRecyclerView splitRecyclerView, boolean z) {
        super(activity, splitRecyclerView, facilitySection, facilitySection2);
        this.avoidDividerTypeArray = new String[]{FacilitySection.ROW_DETAIL, FacilitySection.HEIGHT_SECTION, FacilitySection.AGE_SECTION, FacilitySection.THRILL_SECTION, FacilitySection.SCHEDULE_SECTION, FacilitySection.DINING_EXP_SECTION, FacilitySection.CUISINE_SECTION, FacilitySection.MERCHANDISE_SECTION, FacilitySection.PERFORMANCES_SECTION, FacilitySection.ENTERTAINMENT_TYPE_SECTION, FacilitySection.EXPERIENCE_TYPE_SECTION, FacilitySection.EVENTS_DATE_SECTION, FacilitySection.TOUR_PRICE_SECTION, FacilitySection.TOUR_TIMES_SECTION, FacilitySection.ENTERTAINMENT_DURATION_SECTION, FacilitySection.PRICE_RANGE_SECTION, FacilitySection.ACTIVITY_TYPE_SECTION};
        ((FacilityUIComponentProvider) activity.getApplicationContext()).getFacilityUiComponent().inject(this);
        this.finderDetailModel = finderDetailModel;
        FinderDetailViewModel finderDetailViewModel = new FinderDetailViewModel(finderDetailModel, this.time, this.schedulesFilter, this.facilityTypeContainer, this.facetCategoryConfig, this.facilityLocationRule, Boolean.valueOf(z), this.acpUtils, this.locale, activity, this.facilityStatusRule, this.schedulesAndWaitTimesWrapper);
        this.finderDetailViewModel = finderDetailViewModel;
        this.recyclerViewType = finderDetailViewModel;
        getSectionData();
    }

    public FinderDetailAdapter(Activity activity, FinderDetailModel finderDetailModel, SplitRecyclerView splitRecyclerView, boolean z) {
        this(activity, finderDetailModel, new FacilitySection(FacilitySection.TITLE_SECTION), new FacilitySection(FacilitySection.DISTANCE_NAVIGATION), splitRecyclerView, z);
    }

    private void getSectionData() {
        this.adapterMap = this.finderDetailConfiguration.sectionsAdapterForFinderItem(this.finderDetailViewModel);
        ArrayList arrayList = new ArrayList(Arrays.asList(this.avoidDividerTypeArray));
        if (this.finderDetailModel.isShowDSPInfo() && this.finderDetailModel.isShowImportantInfo()) {
            arrayList.add(FacilitySection.TITLE_SECTION);
            arrayList.add(FacilitySection.STANDBY_PASS_SECTION);
            updateViewTypeForSplit(new FacilitySection(FacilitySection.IMPORTANT_INFO_SECTION));
            updateViewTypeForSplit(new FacilitySection(FacilitySection.STANDBY_PASS_SECTION));
        } else if (this.finderDetailModel.isShowDSPInfo()) {
            arrayList.add(FacilitySection.TITLE_SECTION);
            updateViewTypeForSplit(new FacilitySection(FacilitySection.STANDBY_PASS_SECTION));
        } else if (this.finderDetailModel.isShowImportantInfo()) {
            arrayList.add(FacilitySection.TITLE_SECTION);
            updateViewTypeForSplit(new FacilitySection(FacilitySection.IMPORTANT_INFO_SECTION));
        }
        this.avoidDividerList = new ArrayList();
        int i = 0;
        for (Map.Entry<FacilitySection, DelegateAdapter> entry : this.adapterMap.entrySet()) {
            if (FacilitySection.PROMOTION_SECTION.equals(entry.getKey().getValue()) && (entry.getValue() instanceof PromotionDelegateAdapter)) {
                ((PromotionDelegateAdapter) entry.getValue()).setLoadListener(this.loadListener);
            }
            if (FacilitySection.SHOW_TIME_SECTION.equals(entry.getKey().getValue()) && this.reminderListener != null && (entry.getValue() instanceof FacilityShowTimeDelegateAdapter)) {
                ((FacilityShowTimeDelegateAdapter) entry.getValue()).setReminderListener(this.reminderListener);
            }
            if (FacilitySection.DISTANCE_NAVIGATION.equals(entry.getKey().getValue()) && this.tncpopupListener != null && (entry.getValue() instanceof FacilityDistanceNavigationDelegateAdapter)) {
                ((FacilityDistanceNavigationDelegateAdapter) entry.getValue()).setTncpopupListener(this.tncpopupListener);
            }
            if (FacilitySection.SHOW_MULTI_LOCATION_SECTION.equals(entry.getKey().getValue()) && this.tncpopupListener != null && (entry.getValue() instanceof MultiLocationDelegateAdapter)) {
                ((MultiLocationDelegateAdapter) entry.getValue()).setTncpopupListener(this.tncpopupListener);
            }
            this.delegateAdapters.put(entry.getKey().getViewType(), entry.getValue());
            if (arrayList.contains(entry.getKey().getValue())) {
                this.avoidDividerList.add(Integer.valueOf(i));
            }
            i++;
        }
        if (this.avoidDividerList.size() >= 1) {
            List<Integer> list = this.avoidDividerList;
            list.remove(list.size() - 1);
        }
        this.items.clear();
        this.items.addAll(this.adapterMap.keySet());
    }

    private void notifySectionChanged(String str) {
        int iIndexOf = this.items.indexOf(new FacilitySection(str));
        if (iIndexOf != -1) {
            notifyItemChanged(iIndexOf);
        }
    }

    public List<Integer> getAvoidDividerList() {
        return this.avoidDividerList;
    }

    public BaseHotListDelegateAdapter getBaseHotListDelegateAdapter(BaseHotListDelegateAdapter.HotListTag hotListTag) {
        BaseHotListDelegateAdapter baseHotListDelegateAdapter = null;
        for (Map.Entry<FacilitySection, DelegateAdapter> entry : this.adapterMap.entrySet()) {
            if (BaseHotListDelegateAdapter.HotListTag.HOT_MERCHANDISE_TAG == hotListTag && FacilitySection.HOT_MERCHANDISE_SECTION.equals(entry.getKey().getValue()) && (entry.getValue() instanceof HotMerchandiseDelegateAdapter)) {
                baseHotListDelegateAdapter = (HotMerchandiseDelegateAdapter) entry.getValue();
            } else if (BaseHotListDelegateAdapter.HotListTag.HOT_FOOD_TAG == hotListTag && FacilitySection.HOT_FOOD_SECTION.equals(entry.getKey().getValue()) && (entry.getValue() instanceof HotFoodDelegateAdapter)) {
                baseHotListDelegateAdapter = (HotFoodDelegateAdapter) entry.getValue();
            }
        }
        return baseHotListDelegateAdapter;
    }

    public int getMultiLocationPosition() {
        return this.items.indexOf(new FacilitySection(FacilitySection.SHOW_MULTI_LOCATION_SECTION));
    }

    public Map<String, String> getTrackableAttributes() {
        return this.finderDetailViewModel.getTrackableAttributes();
    }

    public void onWaitTimesUpdated() {
        WaitTimesEvent waitTimesEvent = this.schedulesAndWaitTimesWrapper.getWaitTimesEvent();
        SchedulesEvent schedulesEvent = this.schedulesAndWaitTimesWrapper.getSchedulesEvent();
        this.finderDetailModel.setWaitTimesEvent(waitTimesEvent);
        FinderItem finderItem = this.finderDetailModel.getFinderItem();
        if (this.finderDetailViewModel.getSchedulesForToday().isEmpty()) {
            removeViewTypeAndNotify(new FacilitySection(FacilitySection.SCHEDULE_SECTION));
        }
        if (this.facilityStatusRule.waitTimeDisplayable(finderItem, waitTimesEvent, schedulesEvent)) {
            notifyDataSetChanged();
            return;
        }
        notifySectionChanged(FacilitySection.TITLE_SECTION);
        if (waitTimesEvent == null || !waitTimesEvent.isFastPassDisplayable(finderItem)) {
            notifySectionChanged(FacilitySection.WAIT_TIMES_FAST_PASS_RETURN_TIMES_SECTION);
            notifySectionChanged(FacilitySection.WAIT_TIME_SECTION);
            notifySectionChanged(FacilitySection.STANDBY_PASS_SECTION);
        }
    }

    public void refreshSection() {
        getSectionData();
    }

    public void setFinderDetailModel(FinderDetailModel finderDetailModel) {
        this.finderDetailModel = finderDetailModel;
        this.finderDetailViewModel.setFinderDetailModel(finderDetailModel);
    }

    public void setLoadListener(PromotionDelegateAdapter.PromotionLoadListener promotionLoadListener) {
        this.loadListener = promotionLoadListener;
    }

    public void setReminderListener(FinderReminderListener finderReminderListener) {
        this.reminderListener = finderReminderListener;
    }

    public void setTncpopupListener(FinderDetailTncPopupListener finderDetailTncPopupListener) {
        this.tncpopupListener = finderDetailTncPopupListener;
    }
}
