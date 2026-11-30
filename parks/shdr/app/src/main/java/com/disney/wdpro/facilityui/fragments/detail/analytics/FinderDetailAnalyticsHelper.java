package com.disney.wdpro.facilityui.fragments.detail.analytics;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.model.FacilityAnalyticsConstants;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.share_lib.track.ShareAnalyticsHelper;
import com.google.common.collect.Maps;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\u0018\u00002\u00020\u0001:\u0003/01B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\"\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0013J*\u0010\u0014\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u0018\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0007J\u0016\u0010\u0019\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0007J\u0016\u0010\u001b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u001f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010 \u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u0011J\u001e\u0010\"\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0011J\u0018\u0010$\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010%\u001a\u00020&J \u0010'\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010)J\u0010\u0010*\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010+\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010,\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0018\u0010-\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010.\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/analytics/FinderDetailAnalyticsHelper;", "", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "finderPageCode", "Lcom/disney/wdpro/facilityui/fragments/detail/analytics/FinderDetailAnalyticsHelper$FinderPageCode;", "enableTracking", "", "<init>", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;Lcom/disney/wdpro/facilityui/fragments/detail/analytics/FinderDetailAnalyticsHelper$FinderPageCode;Z)V", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;Lcom/disney/wdpro/facilityui/fragments/detail/analytics/FinderDetailAnalyticsHelper$FinderPageCode;)V", "analyticsFinderDetailPageViewEvent", "", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "analyticsContentFinderDetail", "SimpleName", "", "analyticsState", "", "analyticsFinderDetailPageEvent", FinderDetailsActivity.TRACK_PREVIOUS_SCREEN_TYPE, "entryPoint", "isBestSellers", "analyticsGalleryEvent", "analyticsCollectEvent", "isAddCollect", "analyticsCollectAlertViewEvent", "collectStatus", "Lcom/disney/wdpro/facilityui/fragments/detail/analytics/FinderDetailAnalyticsHelper$CollectCallbackCode;", "analyticsCollectAlertClickEvent", "analyticsSettingReminderClickEvent", "analyticsNotificationSettingPopUpViewTrack", "popViewHint", "analyticsNotificationSettingPopUpClickTrack", "ctaValue", "analyticsSettingReminderAlertViewEvent", "settingReminderToastCode", "Lcom/disney/wdpro/facilityui/fragments/detail/analytics/FinderDetailAnalyticsHelper$SettingReminderToastCode;", "analyticsSettingReminderSaveEvent", "reminderTimes", "", "analyticsShareButtonClickEvent", "analyticsAllLocationModuleViewEvent", "buildCollectStatusAlertText", "buildCollectScreenType", "buildCollectPageName", "FinderPageCode", "CollectCallbackCode", "SettingReminderToastCode", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinderDetailAnalyticsHelper {
    private final AnalyticsHelper analyticsHelper;
    private final boolean enableTracking;
    private final FinderPageCode finderPageCode;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/analytics/FinderDetailAnalyticsHelper$CollectCallbackCode;", "", "<init>", "(Ljava/lang/String;I)V", "ADD_COLLECT_SUCCESS", "CANCEL_COLLECT_SUCCESS", "ADD_COLLECT_FAILED", "CANCEL_COLLECT_FAILED", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum CollectCallbackCode {
        ADD_COLLECT_SUCCESS,
        CANCEL_COLLECT_SUCCESS,
        ADD_COLLECT_FAILED,
        CANCEL_COLLECT_FAILED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/analytics/FinderDetailAnalyticsHelper$FinderPageCode;", "", "<init>", "(Ljava/lang/String;I)V", "FINDER_MAIN_MAP_PAGE", "FINDER_DETAIL_PAGE", "FINDER_DETAIL_MAP_PAGE", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum FinderPageCode {
        FINDER_MAIN_MAP_PAGE,
        FINDER_DETAIL_PAGE,
        FINDER_DETAIL_MAP_PAGE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/analytics/FinderDetailAnalyticsHelper$SettingReminderToastCode;", "", UIProperty.action_value, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "SET_TIME_REMINDER_SUCCESSFULLY", "EDIT_TIME_REMINDER_SUCCESSFULLY", "SHOW_IS_GOING_TO_BEGIN", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum SettingReminderToastCode {
        SET_TIME_REMINDER_SUCCESSFULLY("set_time_reminder_successfully"),
        EDIT_TIME_REMINDER_SUCCESSFULLY("edit_time_reminder_successfully"),
        SHOW_IS_GOING_TO_BEGIN("show_is_going_to_begin");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        SettingReminderToastCode(String str) {
            this.value = str;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[CollectCallbackCode.values().length];
            try {
                iArr[CollectCallbackCode.ADD_COLLECT_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CollectCallbackCode.ADD_COLLECT_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CollectCallbackCode.CANCEL_COLLECT_SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CollectCallbackCode.CANCEL_COLLECT_FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[FinderPageCode.values().length];
            try {
                iArr2[FinderPageCode.FINDER_MAIN_MAP_PAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[FinderPageCode.FINDER_DETAIL_PAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[FinderPageCode.FINDER_DETAIL_MAP_PAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderDetailAnalyticsHelper(AnalyticsHelper analyticsHelper, FinderPageCode finderPageCode) {
        this(analyticsHelper, finderPageCode, true);
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(finderPageCode, "finderPageCode");
    }

    public FinderDetailAnalyticsHelper(AnalyticsHelper analyticsHelper, FinderPageCode finderPageCode, boolean z) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(finderPageCode, "finderPageCode");
        this.analyticsHelper = analyticsHelper;
        this.finderPageCode = finderPageCode;
        this.enableTracking = z;
    }

    private final String buildCollectPageName(FinderPageCode finderPageCode, FinderItem finderItem) {
        int i = WhenMappings.$EnumSwitchMapping$1[finderPageCode.ordinal()];
        if (i == 1) {
            return "content/map";
        }
        if (i == 2) {
            FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
            String type = finderItem.getType().getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            String id = finderItem.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            return finderAnalyticsConstants.buildFinderDetailPageName(type, FacilityAnalyticsHelperUtilsKt.splitFacilityId(id));
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        FinderAnalyticsConstants finderAnalyticsConstants2 = FinderAnalyticsConstants.INSTANCE;
        String type2 = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
        String id2 = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        return finderAnalyticsConstants2.buildFinderDetailMapPageName(type2, FacilityAnalyticsHelperUtilsKt.splitFacilityId(id2));
    }

    private final String buildCollectScreenType(FinderPageCode finderPageCode, FinderItem finderItem) {
        int i = WhenMappings.$EnumSwitchMapping$1[finderPageCode.ordinal()];
        if (i == 1) {
            return "map";
        }
        if (i != 2) {
            if (i == 3) {
                return "find_on_map";
            }
            throw new NoWhenBranchMatchedException();
        }
        FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
        String type = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return finderAnalyticsConstants.buildFinderDetailScreenType(type);
    }

    private final String buildCollectStatusAlertText(CollectCallbackCode collectStatus) {
        int i = WhenMappings.$EnumSwitchMapping$0[collectStatus.ordinal()];
        if (i == 1) {
            return "added_to_favorites";
        }
        if (i == 2) {
            return "failed_add_to_favorites";
        }
        if (i == 3) {
            return "canceled_favorite";
        }
        if (i == 4) {
            return "failed_cancel_favorite";
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void analyticsAllLocationModuleViewEvent(FinderItem finderItem) {
        if (finderItem == null) {
            return;
        }
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
        String strName = finderItem.getFacilityType().name();
        Intrinsics.checkNotNullExpressionValue(strName, "name(...)");
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        Map.Entry entryImmutableEntry = Maps.immutableEntry("page_name", finderAnalyticsConstants.buildFinderDetailPageName(strName, FacilityAnalyticsHelperUtilsKt.splitFacilityId(id)));
        Map.Entry entryImmutableEntry2 = Maps.immutableEntry(FinderAnalyticsConstants.FINDER_DETAIL_MODULE_NAME, FinderAnalyticsConstants.FINDER_DETAIL_ALL_LOCATION_VALUE_MORE);
        String id2 = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        analyticsHelper.trackEvent("module_view", entryImmutableEntry, entryImmutableEntry2, Maps.immutableEntry("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(id2)), Maps.immutableEntry("entity_type", finderAnalyticsConstants.getTrackingEntityType(finderItem.getFacilityType().name())));
    }

    public final void analyticsCollectAlertClickEvent(FinderItem finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        if (this.enableTracking) {
            this.analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_DETAIL_FAVORITE_USER_ALERT_CLICK_EVENT, Maps.immutableEntry("screen_type", buildCollectScreenType(this.finderPageCode, finderItem)), Maps.immutableEntry("page_name", buildCollectPageName(this.finderPageCode, finderItem)), Maps.immutableEntry("alert_text", buildCollectStatusAlertText(CollectCallbackCode.ADD_COLLECT_SUCCESS)), Maps.immutableEntry("cta_name", "view_detail"));
        }
    }

    public final void analyticsCollectAlertViewEvent(FinderItem finderItem, CollectCallbackCode collectStatus) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(collectStatus, "collectStatus");
        if (this.enableTracking) {
            this.analyticsHelper.trackEvent("user_alert_view", Maps.immutableEntry("screen_type", buildCollectScreenType(this.finderPageCode, finderItem)), Maps.immutableEntry("page_name", buildCollectPageName(this.finderPageCode, finderItem)), Maps.immutableEntry("alert_text", buildCollectStatusAlertText(collectStatus)));
        }
    }

    public final void analyticsCollectEvent(FinderItem finderItem, boolean isAddCollect) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        if (this.enableTracking) {
            AnalyticsHelper analyticsHelper = this.analyticsHelper;
            Map.Entry entryImmutableEntry = Maps.immutableEntry("screen_type", buildCollectScreenType(this.finderPageCode, finderItem));
            Map.Entry entryImmutableEntry2 = Maps.immutableEntry("page_name", buildCollectPageName(this.finderPageCode, finderItem));
            String id = finderItem.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_DETAIL_FAVORITE_CLICK_EVENT_NAME, entryImmutableEntry, entryImmutableEntry2, Maps.immutableEntry("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(id)), Maps.immutableEntry("entity_type", FinderAnalyticsConstants.INSTANCE.getTrackingEntityType(finderItem.getFacilityType().name())), Maps.immutableEntry(FinderAnalyticsConstants.FINDER_DETAIL_FAVORITE_TYPE_EVENT, isAddCollect ? FinderAnalyticsConstants.FINDER_DETAIL_FAVORITE_TYPE_ADD_FAVORITES_EVENT : FinderAnalyticsConstants.FINDER_DETAIL_FAVORITE_TYPE_CANCEL_FAVORITES_EVENT));
        }
    }

    public final void analyticsContentFinderDetail(String SimpleName, Map<String, String> analyticsState) {
        Intrinsics.checkNotNullParameter(SimpleName, "SimpleName");
        Intrinsics.checkNotNullParameter(analyticsState, "analyticsState");
        if (this.enableTracking) {
            this.analyticsHelper.trackStateWithSTEM(FacilityAnalyticsConstants.ANALYTICS_CONTENT_FINDER_DETAIL, FinderDetailAnalyticsHelper.class.getSimpleName(), analyticsState);
        }
    }

    public final void analyticsFinderDetailPageEvent(String previousScreenType, String entryPoint, boolean isBestSellers, FinderItem finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        if (this.enableTracking) {
            String type = finderItem.getType().getType();
            boolean zAreEqual = Intrinsics.areEqual(finderItem.getFacilityType().name(), "DINING");
            FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
            Intrinsics.checkNotNull(type);
            String id = finderItem.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            String strBuildFinderDetailPageName = finderAnalyticsConstants.buildFinderDetailPageName(type, FacilityAnalyticsHelperUtilsKt.splitFacilityId(id));
            AnalyticsHelper analyticsHelper = this.analyticsHelper;
            String id2 = finderItem.getId();
            Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
            analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_DETAIL_PAGE_VIEW_EVENT, Maps.immutableEntry("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(id2)), Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderDetailScreenType(type)), Maps.immutableEntry(FinderAnalyticsConstants.FINDER_DETAIL_TYPE, finderAnalyticsConstants.getDetailPageType(zAreEqual, isBestSellers)), Maps.immutableEntry("entity_type", finderAnalyticsConstants.getTrackingEntityType(type)), Maps.immutableEntry(FinderAnalyticsConstants.FINDER_DETAIL_PREVIOUS_SCREEN_TYPE, previousScreenType), Maps.immutableEntry("entry_point", entryPoint), Maps.immutableEntry("page_name", strBuildFinderDetailPageName));
        }
    }

    public final void analyticsFinderDetailPageViewEvent(FinderItem finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        if (this.enableTracking) {
            this.analyticsHelper.trackEvent("page_view", Maps.immutableEntry("screen_type", "detail_" + finderItem.getType().getType()), Maps.immutableEntry("page_name", "content/finder/" + finderItem.getType().getType() + "/" + finderItem.getId()));
        }
    }

    public final void analyticsGalleryEvent(FinderItem finderItem, boolean isBestSellers) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        if (this.enableTracking) {
            AnalyticsHelper analyticsHelper = this.analyticsHelper;
            FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
            String type = finderItem.getType().getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            String id = finderItem.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            Map.Entry entryImmutableEntry = Maps.immutableEntry("page_name", finderAnalyticsConstants.buildFinderDetailPageName(type, FacilityAnalyticsHelperUtilsKt.splitFacilityId(id)));
            String id2 = finderItem.getId();
            Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
            Map.Entry entryImmutableEntry2 = Maps.immutableEntry("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(id2));
            String type2 = finderItem.getType().getType();
            Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
            analyticsHelper.trackEvent("gallery_click", entryImmutableEntry, entryImmutableEntry2, Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderDetailScreenType(type2)), Maps.immutableEntry("entity_type", finderAnalyticsConstants.getTrackingEntityType(finderItem.getType().getType())), Maps.immutableEntry(FinderAnalyticsConstants.FINDER_DETAIL_PAGE_TYPE, finderAnalyticsConstants.getFinderDetailPageType(isBestSellers)));
        }
    }

    public final void analyticsNotificationSettingPopUpClickTrack(FinderItem finderItem, String popViewHint, String ctaValue) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(popViewHint, "popViewHint");
        Intrinsics.checkNotNullParameter(ctaValue, "ctaValue");
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
        String type = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        Map.Entry entryImmutableEntry = Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderDetailScreenType(type));
        String type2 = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        analyticsHelper.trackEvent("popup_click", entryImmutableEntry, Maps.immutableEntry("page_name", finderAnalyticsConstants.buildFinderDetailPageName(type2, FacilityAnalyticsHelperUtilsKt.splitFacilityId(id))), Maps.immutableEntry("popup_name", FinderAnalyticsConstants.FINDER_REMINDER_NOTIFICATION_PERMISSION_REQUIRED), Maps.immutableEntry("popup_text", popViewHint), Maps.immutableEntry("cta_name", ctaValue));
    }

    public final void analyticsNotificationSettingPopUpViewTrack(FinderItem finderItem, String popViewHint) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(popViewHint, "popViewHint");
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
        String type = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        Map.Entry entryImmutableEntry = Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderDetailScreenType(type));
        String type2 = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        analyticsHelper.trackEvent("popup_view", entryImmutableEntry, Maps.immutableEntry("page_name", finderAnalyticsConstants.buildFinderDetailPageName(type2, FacilityAnalyticsHelperUtilsKt.splitFacilityId(id))), Maps.immutableEntry("popup_name", FinderAnalyticsConstants.FINDER_REMINDER_NOTIFICATION_PERMISSION_REQUIRED), Maps.immutableEntry("popup_text", popViewHint));
    }

    public final void analyticsSettingReminderAlertViewEvent(FinderItem finderItem, SettingReminderToastCode settingReminderToastCode) {
        Intrinsics.checkNotNullParameter(settingReminderToastCode, "settingReminderToastCode");
        if (finderItem == null) {
            return;
        }
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
        String type = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        Map.Entry entryImmutableEntry = Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderDetailScreenType(type));
        String type2 = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        analyticsHelper.trackEvent("user_alert_view", entryImmutableEntry, Maps.immutableEntry("page_name", finderAnalyticsConstants.buildFinderDetailPageName(type2, FacilityAnalyticsHelperUtilsKt.splitFacilityId(id))), Maps.immutableEntry("alert_text", settingReminderToastCode.getValue()));
    }

    public final void analyticsSettingReminderClickEvent(FinderItem finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
        String type = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        Map.Entry entryImmutableEntry = Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderDetailScreenType(type));
        String type2 = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        Map.Entry entryImmutableEntry2 = Maps.immutableEntry("page_name", finderAnalyticsConstants.buildFinderDetailPageName(type2, FacilityAnalyticsHelperUtilsKt.splitFacilityId(id)));
        Map.Entry entryImmutableEntry3 = Maps.immutableEntry("entity_type", finderAnalyticsConstants.getTrackingEntityType(finderItem.getFacilityType().name()));
        String id2 = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_DETAIL_REMINDER_CLICK, entryImmutableEntry, entryImmutableEntry2, entryImmutableEntry3, Maps.immutableEntry("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(id2)));
    }

    public final void analyticsSettingReminderSaveEvent(FinderItem finderItem, List<String> reminderTimes) {
        List<String> list;
        if (finderItem == null || (list = reminderTimes) == null || list.isEmpty()) {
            return;
        }
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
        String type = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        Map.Entry entryImmutableEntry = Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderDetailScreenType(type));
        String type2 = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        Map.Entry entryImmutableEntry2 = Maps.immutableEntry("page_name", finderAnalyticsConstants.buildFinderDetailPageName(type2, FacilityAnalyticsHelperUtilsKt.splitFacilityId(id)));
        Map.Entry entryImmutableEntry3 = Maps.immutableEntry("entity_type", finderAnalyticsConstants.getTrackingEntityType(finderItem.getFacilityType().name()));
        String id2 = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_REMINDER_SAVE_CLICK, entryImmutableEntry, entryImmutableEntry2, entryImmutableEntry3, Maps.immutableEntry("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(id2)), Maps.immutableEntry(FinderAnalyticsConstants.FINDER_REMINDER_REMINDER_TIME, CollectionsKt.joinToString$default(reminderTimes, Constants.SEMICOLON_STRING, null, null, 0, null, null, 62, null)), Maps.immutableEntry(FinderAnalyticsConstants.FINDER_REMINDER_TIME_QUANTITY, String.valueOf(reminderTimes.size())));
    }

    public final void analyticsShareButtonClickEvent(FinderItem finderItem) {
        if (finderItem == null) {
            return;
        }
        ShareAnalyticsHelper shareAnalyticsHelper = new ShareAnalyticsHelper(this.analyticsHelper);
        FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
        String type = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        String strBuildFinderDetailScreenType = finderAnalyticsConstants.buildFinderDetailScreenType(type);
        String type2 = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        shareAnalyticsHelper.analyticsShareBtnClickTrack(strBuildFinderDetailScreenType, finderAnalyticsConstants.buildFinderDetailPageName(type2, FacilityAnalyticsHelperUtilsKt.splitFacilityId(id)));
    }
}
