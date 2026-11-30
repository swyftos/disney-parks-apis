package com.disney.wdpro.facilityui.util;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.config.model.RemoteConfig;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.RelatedMediasInfo;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.fragments.detail.FinderDetailModel;
import com.disney.wdpro.facilityui.fragments.detail.constant.FacilityDisplayInType;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.NearbyFacility;
import com.disney.wdpro.facilityui.model.SearchFacilityInfo;
import com.disney.wdpro.facilityui.model.SearchFinderItem;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.bean.BannerMediaType;
import com.disney.wdpro.media_player_lib.utils.PlayerUtils;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.MyFavourite;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.permission.Analytics.PermissionAnalyticsConstants;
import com.disney.wdpro.support.permission.Analytics.PermissionAnalyticsHelper;
import com.disney.wdpro.support.permission.AndPermission;
import com.disney.wdpro.support.permission.Permission;
import com.disney.wdpro.support.permission.PermissionUtils;
import com.disney.wdpro.support.permission.action.Action;
import com.disney.wdpro.support.permission.checker.DoubleChecker;
import com.disney.wdpro.support.permission.model.PermissionModel;
import com.google.common.base.Predicate;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.mobile.auth.gatewayauth.Constant;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0004\u0087\u0001\u0088\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u000e\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000bJ\u0016\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000bJ\u000e\u0010\"\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u000bJ\u0016\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000bJ\u0016\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*J\u000e\u0010+\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(J\u000e\u0010,\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(J\u000e\u0010-\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(J\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u000bJ\u0012\u00102\u001a\u0004\u0018\u0001032\u0006\u0010'\u001a\u00020(H\u0002J\u0018\u00104\u001a\u00020\u00052\u0006\u0010'\u001a\u00020(2\b\u00105\u001a\u0004\u0018\u00010\u000bJ\u0010\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109J\u000e\u0010:\u001a\u00020\u000b2\u0006\u00108\u001a\u000209J\u0010\u0010;\u001a\u00020\u00052\b\u0010<\u001a\u0004\u0018\u00010=J\u000e\u0010>\u001a\u00020\u00052\u0006\u0010?\u001a\u00020@J\u000e\u0010A\u001a\u00020\u00052\u0006\u0010'\u001a\u00020(J\u000e\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020\u000bJ\u000e\u0010E\u001a\u00020C2\u0006\u0010D\u001a\u00020\u000bJ\u0016\u0010F\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0016j\b\u0012\u0004\u0012\u00020\u000b`\u0017J\u000e\u0010G\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020\u000bJ\u0016\u0010I\u001a\b\u0012\u0004\u0012\u0002090\n2\b\u0010J\u001a\u0004\u0018\u00010KJ \u0010L\u001a\u0004\u0018\u0001092\u0006\u0010'\u001a\u00020(2\u000e\u0010M\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\nJ\"\u0010N\u001a\b\u0012\u0004\u0012\u00020O0\n2\u0006\u0010'\u001a\u00020(2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020O0\nJ\u001e\u0010P\u001a\b\u0012\u0004\u0012\u00020O0Q2\u000e\u0010R\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0002J\u0016\u0010S\u001a\b\u0012\u0004\u0012\u00020\u000b0Q2\u0006\u0010T\u001a\u00020OH\u0002J\u0016\u0010U\u001a\u00020C2\u0006\u0010'\u001a\u00020(2\u0006\u0010V\u001a\u00020WJ.\u0010X\u001a\b\u0012\u0004\u0012\u0002090\n2\u0006\u0010'\u001a\u00020(2\u000e\u0010M\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\n2\b\u0010Y\u001a\u0004\u0018\u00010ZJ$\u0010[\u001a\b\u0012\u0004\u0012\u0002090\n2\u0006\u0010'\u001a\u00020(2\u000e\u0010M\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\nJ&\u0010\\\u001a\b\u0012\u0004\u0012\u0002090\n2\u000e\u0010M\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\n2\b\u0010Y\u001a\u0004\u0018\u00010ZJ$\u0010]\u001a\b\u0012\u0004\u0012\u0002090\n2\f\u0010^\u001a\b\u0012\u0004\u0012\u0002090\n2\b\u0010Y\u001a\u0004\u0018\u00010ZJ\u0010\u0010_\u001a\u00020`2\b\u0010a\u001a\u0004\u0018\u00010bJ\"\u0010c\u001a\u00020\u000b2\b\u00108\u001a\u0004\u0018\u0001092\b\u0010d\u001a\u0004\u0018\u00010e2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0018\u0010f\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010D\u001a\u00020\u000bJ\u001a\u0010g\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010h\u001a\u0004\u0018\u00010iJ \u0010j\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010D\u001a\u00020\u000b2\u0006\u0010k\u001a\u00020\u000bJ\u000e\u0010l\u001a\u00020\u00052\u0006\u0010m\u001a\u00020nJ\u0010\u0010o\u001a\u00020\u00052\b\u0010m\u001a\u0004\u0018\u00010nJ\u000e\u0010l\u001a\u00020\u00052\u0006\u00108\u001a\u000209J\u0012\u0010p\u001a\u0004\u0018\u00010q2\b\u00108\u001a\u0004\u0018\u000109J*\u0010r\u001a\b\u0012\u0004\u0012\u00020s0\n2\b\u0010t\u001a\u0004\u0018\u00010u2\b\u00108\u001a\u0004\u0018\u0001092\b\u0010v\u001a\u0004\u0018\u000109J$\u0010w\u001a\n\u0012\u0004\u0012\u00020s\u0018\u00010\n2\b\u00108\u001a\u0004\u0018\u0001092\b\u0010v\u001a\u0004\u0018\u000109H\u0002J\u001a\u0010x\u001a\u0004\u0018\u00010s2\u0006\u0010y\u001a\u00020z2\u0006\u00108\u001a\u000209H\u0002J\u0018\u0010{\u001a\b\u0012\u0004\u0012\u00020s0\n*\b\u0012\u0004\u0012\u00020s0\nH\u0002J&\u0010|\u001a\b\u0012\u0004\u0012\u00020s0\n2\f\u0010}\u001a\b\u0012\u0004\u0012\u00020s0~2\b\u00108\u001a\u0004\u0018\u000109H\u0002J\u0015\u0010\u007f\u001a\u0005\u0018\u00010\u0080\u00012\b\u00108\u001a\u0004\u0018\u000109H\u0002J\u001b\u0010\u0081\u0001\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010D\u001a\u00020\u000bH\u0002J\u0013\u0010\u0082\u0001\u001a\u00020\u00052\b\u0010h\u001a\u0004\u0018\u00010iH\u0002J\u0019\u0010\u0083\u0001\u001a\u00020C2\u0006\u0010'\u001a\u00020(2\u0006\u0010V\u001a\u00020WH\u0002J\u0015\u0010\u0084\u0001\u001a\u00020\u00052\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0086\u0001H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0016j\b\u0012\u0004\u0012\u00020\u000b`\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0089\u0001"}, d2 = {"Lcom/disney/wdpro/facilityui/util/FinderUtils;", "", "<init>", "()V", "isShowTodayPlanList", "", "()Z", "setShowTodayPlanList", "(Z)V", "toDayPlanFacilityIds", "", "", "getToDayPlanFacilityIds", "()Ljava/util/List;", "setToDayPlanFacilityIds", "(Ljava/util/List;)V", "TIME_FORMAT_NORMAL", "FIRST_DISPLAY_FINDER_PERMISSION", "TIME_BRIEF", "BANNER_VIDEO_TYPE", "BANNER_IMAGE_TYPE", "collectFacilityIds", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "DEFAULT_SCHEDULE_DAYS_NUMBER", "", "getAcpConfigScheduleDaysNumber", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getTime", FacialPassConstants.KEY_REQUEST_SOURCE, "getTimeSlot", Constant.START_TIME, "endTime", "getDate", "Ljava/util/Date;", UIProperty.isHidden, "serverTime", "dipToPx", "context", "Landroid/content/Context;", "dpValue", "", "getScreenRealWidth", "getScreenRealHeight", "getDensityDpi", "getStringToDate", "", "dateString", "pattern", "getDisplay", "Landroid/view/Display;", "hasPermission", "permission", "buildDisplayInType", "Lcom/disney/wdpro/facilityui/fragments/detail/constant/FacilityDisplayInType;", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "getAncestorFacilityIdByFinderItem", "collectToggleOn", "favouriteConfigure", "Lcom/disney/wdpro/support/acp/model/MyFavourite;", "isCollectFacilityType", "type", "Lcom/disney/wdpro/facilityui/model/FacilityType;", "isNetworkNotConnected", "addCollectFacilityId", "", "facilityId", "removeCollectFacilityId", "getCollectFacilityIds", "decodeDeepLink", "deepLink", "buildFacilityPins", "finderDetailModel", "Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailModel;", "findRecentFacility", "facilities", "filterNearbyFacilitiesWithRemoteConfig", "Lcom/disney/wdpro/facilityui/model/NearbyFacility;", "excludeFacilitiesPredicate", "Lcom/google/common/base/Predicate;", "finderHiddenFacilities", "sameFacilityPredicate", MapController.ITEM_LAYER_TAG, "showLocationPermissionDialog", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "filterOutAllHiddenFacility", "schedulesEvent", "Lcom/disney/wdpro/facilityui/event/SchedulesEvent;", "filterFacilitiesWithRemoteConfig", "hideFacilityByFacilityRuleType", "sortFacilitiesByStoppedStatus", "needShowFinderFacilities", "getFacilityCloseActionType", "Lcom/disney/wdpro/facilityui/util/FinderUtils$FacilityCloseAction;", "facility", "Lcom/disney/wdpro/facility/model/Facility;", "getWaitTimes", "waitTimesEvent", "Lcom/disney/wdpro/facilityui/event/WaitTimesEvent;", "isExitFacilityId", "isExitOnlyFacility", "waitTimeInfo", "Lcom/disney/wdpro/facility/model/WaitTimeInfo;", "hintEntryFacilityWaitTime", "waitTime", "isFacilityCategory", "searchFacilityInfo", "Lcom/disney/wdpro/facilityui/model/SearchFacilityInfo;", "isAdHockFacilityCategory", "getSearchFinderItem", "Lcom/disney/wdpro/facilityui/model/SearchFinderItem;", "buildFinderDetailTopGallery", "Lcom/disney/wdpro/media_player_lib/banner/bean/BannerDataBean;", "facilityDAO", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "poiFinderItem", "createPoiBannerDataBean", "createBannerDataBean", "media", "Lcom/disney/wdpro/facility/model/RelatedMediasInfo;", "sortedByVideoFirst", "addLargeImageUrlToList", "bannerDataBeans", "", "getSearchFacilityCategory", "Lcom/disney/wdpro/facilityui/util/FinderUtils$SearchFacilityCategory;", "isEntryFacility", "isExitOnlyWaitTimeStatus", "trackLocationPermissionAction", "isScheduleClosedType", "scheduleType", "Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;", "FacilityCloseAction", "SearchFacilityCategory", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinderUtils {
    private static final String BANNER_IMAGE_TYPE = "image";
    private static final String BANNER_VIDEO_TYPE = "video";
    private static final int DEFAULT_SCHEDULE_DAYS_NUMBER = 30;
    public static final String FIRST_DISPLAY_FINDER_PERMISSION = "firstDisplayFinderPermission";
    public static final FinderUtils INSTANCE = new FinderUtils();
    private static final String TIME_BRIEF = "H:mm";
    public static final String TIME_FORMAT_NORMAL = "yyyy-MM-dd'T'HH:mm:ss";
    private static ArrayList<String> collectFacilityIds;
    private static boolean isShowTodayPlanList;
    private static List<String> toDayPlanFacilityIds;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/facilityui/util/FinderUtils$FacilityCloseAction;", "", "<init>", "(Ljava/lang/String;I)V", "Hide", "Sink", "Default", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum FacilityCloseAction {
        Hide,
        Sink,
        Default;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/facilityui/util/FinderUtils$SearchFacilityCategory;", "", UIProperty.action_value, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "FACILITY", "COMMON", "OTHER_FACILITY", "SUB_CATEGORY_ADS", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum SearchFacilityCategory {
        FACILITY("FACILITY"),
        COMMON("COMMON"),
        OTHER_FACILITY("OTHER_FACILITY"),
        SUB_CATEGORY_ADS("ADS");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        SearchFacilityCategory(String str) {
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
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[Schedule.ScheduleType.values().length];
            try {
                iArr[Schedule.ScheduleType.REFURBISHMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Schedule.ScheduleType.CLOSED_FOR_PRIVATE_EVENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Schedule.ScheduleType.CLOSED_FOR_WEATHER_EVENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Schedule.ScheduleType.CLOSED_FOR_CAST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Schedule.ScheduleType.CLOSED_FOR_EVENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Schedule.ScheduleType.CLOSED_FOR_OTHER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Schedule.ScheduleType.CLOSED_FOR_SEASON.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Schedule.ScheduleType.CLOSED_FOR_SCHEDULE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[FacilityCloseAction.values().length];
            try {
                iArr2[FacilityCloseAction.Sink.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[SearchFacilityCategory.values().length];
            try {
                iArr3[SearchFacilityCategory.FACILITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[BannerMediaType.values().length];
            try {
                iArr4[BannerMediaType.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[BannerMediaType.IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    static {
        ArrayList<String> arrayListNewArrayList = Lists.newArrayList();
        Intrinsics.checkNotNullExpressionValue(arrayListNewArrayList, "newArrayList(...)");
        collectFacilityIds = arrayListNewArrayList;
    }

    private FinderUtils() {
    }

    private final List<BannerDataBean> addLargeImageUrlToList(List<BannerDataBean> bannerDataBeans, FinderItem finderItem) {
        if (finderItem != null) {
            FinderItemUtils finderItemUtils = FinderItemUtils.INSTANCE;
            int i = 0;
            if (finderItemUtils.getFacilityHeaderImage(finderItem, false).length() == 0) {
                return bannerDataBeans;
            }
            BannerDataBean bannerDataBeanBuildBannerDataBean = FinderAdapterUtils.buildBannerDataBean(finderItem, finderItemUtils.getFacilityHeaderImage(finderItem, false), BannerMediaType.IMAGE);
            if (bannerDataBeans.isEmpty()) {
                Intrinsics.checkNotNull(bannerDataBeanBuildBannerDataBean);
                bannerDataBeans.add(bannerDataBeanBuildBannerDataBean);
                return bannerDataBeans;
            }
            Iterator<BannerDataBean> it = bannerDataBeans.iterator();
            int size = 0;
            while (true) {
                if (!it.hasNext()) {
                    size = -1;
                    break;
                }
                if (it.next().getViewType() == BannerMediaType.IMAGE) {
                    break;
                }
                size++;
            }
            Iterator<BannerDataBean> it2 = bannerDataBeans.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    i = -1;
                    break;
                }
                if (it2.next().getViewType() == BannerMediaType.VIDEO) {
                    break;
                }
                i++;
            }
            if (size == -1) {
                size = i != -1 ? i + 1 : bannerDataBeans.size();
            }
            if (size >= 0 && size <= bannerDataBeans.size()) {
                Intrinsics.checkNotNull(bannerDataBeanBuildBannerDataBean);
                bannerDataBeans.add(size, bannerDataBeanBuildBannerDataBean);
                return bannerDataBeans;
            }
            Intrinsics.checkNotNull(bannerDataBeanBuildBannerDataBean);
            bannerDataBeans.add(bannerDataBeanBuildBannerDataBean);
        }
        return bannerDataBeans;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0032 A[PHI: r0
  0x0032: PHI (r0v5 java.lang.String) = (r0v0 java.lang.String), (r0v6 java.lang.String) binds: [B:20:0x0038, B:17:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x003b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    /* JADX WARN: Code duplicated, block: B:31:0x0069 A[RETURN] */
    private final BannerDataBean createBannerDataBean(RelatedMediasInfo media, FinderItem finderItem) {
        String thumbnailUrl;
        String str;
        String thumbnailUrl2;
        String imageUrl;
        String str2;
        String type;
        String title = media.getTitle();
        String imageUrl2 = media.getImageUrl();
        String thumbnailUrl3 = "";
        if (imageUrl2 == null || imageUrl2.length() == 0) {
            thumbnailUrl = media.getThumbnailUrl();
            if (thumbnailUrl == null) {
                str = "";
            }
            thumbnailUrl2 = media.getThumbnailUrl();
            if (thumbnailUrl2 != null || thumbnailUrl2.length() == 0) {
                imageUrl = media.getImageUrl();
                if (imageUrl != null) {
                    str2 = imageUrl;
                }
                type = media.getType();
                if (Intrinsics.areEqual(type, "video")) {
                    return FinderAdapterUtils.buildBannerDataBean(finderItem, media.getVideoUrl(), BannerMediaType.VIDEO, title, str, str2);
                }
                if (Intrinsics.areEqual(type, "image")) {
                    return FinderAdapterUtils.buildBannerDataBean(finderItem, str, BannerMediaType.IMAGE, title, str, str2);
                }
                return null;
            }
            thumbnailUrl3 = media.getThumbnailUrl();
            str2 = thumbnailUrl3;
            type = media.getType();
            if (Intrinsics.areEqual(type, "video")) {
                return FinderAdapterUtils.buildBannerDataBean(finderItem, media.getVideoUrl(), BannerMediaType.VIDEO, title, str, str2);
            }
            if (Intrinsics.areEqual(type, "image")) {
                return FinderAdapterUtils.buildBannerDataBean(finderItem, str, BannerMediaType.IMAGE, title, str, str2);
            }
            return null;
        }
        thumbnailUrl = media.getImageUrl();
        str = thumbnailUrl;
        thumbnailUrl2 = media.getThumbnailUrl();
        if (thumbnailUrl2 != null) {
            imageUrl = media.getImageUrl();
            if (imageUrl != null) {
                str2 = thumbnailUrl3;
            } else {
                str2 = imageUrl;
            }
        } else {
            imageUrl = media.getImageUrl();
            if (imageUrl != null) {
                str2 = thumbnailUrl3;
            } else {
                str2 = imageUrl;
            }
        }
        type = media.getType();
        if (Intrinsics.areEqual(type, "video")) {
            return FinderAdapterUtils.buildBannerDataBean(finderItem, media.getVideoUrl(), BannerMediaType.VIDEO, title, str, str2);
        }
        if (Intrinsics.areEqual(type, "image")) {
            return FinderAdapterUtils.buildBannerDataBean(finderItem, str, BannerMediaType.IMAGE, title, str, str2);
        }
        return null;
    }

    private final List<BannerDataBean> createPoiBannerDataBean(FinderItem finderItem, FinderItem poiFinderItem) {
        if (poiFinderItem == null) {
            return null;
        }
        FinderItemUtils finderItemUtils = FinderItemUtils.INSTANCE;
        String facilityHeaderImage = finderItemUtils.getFacilityHeaderImage(poiFinderItem, false);
        if (facilityHeaderImage.length() == 0) {
            facilityHeaderImage = finderItemUtils.getFacilityHeaderImage(finderItem, false);
        }
        String str = facilityHeaderImage;
        String facilityHeaderImage2 = finderItemUtils.getFacilityHeaderImage(poiFinderItem, true);
        if (facilityHeaderImage2.length() == 0) {
            facilityHeaderImage2 = finderItemUtils.getFacilityHeaderImage(finderItem, true);
        }
        return CollectionsKt.listOf(FinderAdapterUtils.buildBannerDataBean(poiFinderItem, str, BannerMediaType.IMAGE, poiFinderItem.getName(), str, facilityHeaderImage2));
    }

    private final Predicate<NearbyFacility> excludeFacilitiesPredicate(final List<String> finderHiddenFacilities) {
        return new Predicate() { // from class: com.disney.wdpro.facilityui.util.FinderUtils$$ExternalSyntheticLambda3
            @Override // com.google.common.base.Predicate
            public final boolean apply(Object obj) {
                return FinderUtils.excludeFacilitiesPredicate$lambda$4(finderHiddenFacilities, (NearbyFacility) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean excludeFacilitiesPredicate$lambda$4(List list, NearbyFacility nearbyFacility) {
        return FluentIterable.from(list).filter(nearbyFacility != null ? INSTANCE.sameFacilityPredicate(nearbyFacility) : null).isEmpty();
    }

    private final Display getDisplay(Context context) {
        WindowManager windowManager;
        if (context instanceof Activity) {
            windowManager = ((Activity) context).getWindowManager();
            Intrinsics.checkNotNull(windowManager);
        } else {
            Object systemService = context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            windowManager = (WindowManager) systemService;
        }
        return windowManager.getDefaultDisplay();
    }

    private final SearchFacilityCategory getSearchFacilityCategory(FinderItem finderItem) {
        if (finderItem == null) {
            return null;
        }
        SearchFinderItem searchFinderItem = getSearchFinderItem(finderItem);
        if (searchFinderItem != null && searchFinderItem.getFacilityFinderItemInfo() == null) {
            if (searchFinderItem.getSearchInfo() != null) {
                return isAdHockFacilityCategory(searchFinderItem.getSearchInfo()) ? SearchFacilityCategory.COMMON : SearchFacilityCategory.OTHER_FACILITY;
            }
            return null;
        }
        return SearchFacilityCategory.FACILITY;
    }

    private final boolean isEntryFacility(ACPUtils acpUtils, String facilityId) {
        return ((acpUtils != null ? acpUtils.getZootopiaLandEntryExit() : null) == null || TextUtils.isEmpty(acpUtils.getZootopiaLandEntryExit().getLandEntryFacilityID()) || !Intrinsics.areEqual(facilityId, acpUtils.getZootopiaLandEntryExit().getLandEntryFacilityID())) ? false : true;
    }

    private final boolean isExitOnlyWaitTimeStatus(WaitTimeInfo waitTimeInfo) {
        return waitTimeInfo != null && StringsKt.equals(FacilityConstantsKt.FACILITY_EXIT_ONLY_TAG, waitTimeInfo.getStatus(), true);
    }

    private final boolean isScheduleClosedType(Schedule.ScheduleType scheduleType) {
        switch (scheduleType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[scheduleType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    private final Predicate<String> sameFacilityPredicate(final NearbyFacility item) {
        return new Predicate() { // from class: com.disney.wdpro.facilityui.util.FinderUtils$$ExternalSyntheticLambda0
            @Override // com.google.common.base.Predicate
            public final boolean apply(Object obj) {
                return FinderUtils.sameFacilityPredicate$lambda$5(item, (String) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean sameFacilityPredicate$lambda$5(NearbyFacility nearbyFacility, String str) {
        String facilityId = nearbyFacility.getFacilityId();
        Intrinsics.checkNotNullExpressionValue(facilityId, "getFacilityId(...)");
        Intrinsics.checkNotNull(str);
        return StringsKt.contains$default((CharSequence) facilityId, (CharSequence) str, false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLocationPermissionDialog$lambda$6(Context context, AnalyticsHelper analyticsHelper, List list) {
        INSTANCE.trackLocationPermissionAction(context, analyticsHelper);
        SharedPreferenceUtility.putBoolean(context, FIRST_DISPLAY_FINDER_PERMISSION, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLocationPermissionDialog$lambda$7(Context context, AnalyticsHelper analyticsHelper, List list) {
        PermissionUtils.setDisplayTipDialogFirstTime(context);
        INSTANCE.trackLocationPermissionAction(context, analyticsHelper);
        SharedPreferenceUtility.putBoolean(context, FIRST_DISPLAY_FINDER_PERMISSION, true);
    }

    private final List<BannerDataBean> sortedByVideoFirst(List<BannerDataBean> list) {
        return CollectionsKt.sortedWith(list, new Comparator() { // from class: com.disney.wdpro.facilityui.util.FinderUtils$sortedByVideoFirst$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int i;
                BannerMediaType viewType = ((BannerDataBean) t).getViewType();
                int[] iArr = FinderUtils.WhenMappings.$EnumSwitchMapping$3;
                int i2 = iArr[viewType.ordinal()];
                int i3 = 0;
                if (i2 != 1) {
                    i = i2 != 2 ? 2 : 1;
                } else {
                    i = 0;
                }
                Integer numValueOf = Integer.valueOf(i);
                int i4 = iArr[((BannerDataBean) t2).getViewType().ordinal()];
                if (i4 != 1) {
                    i3 = i4 != 2 ? 2 : 1;
                }
                return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(i3));
            }
        });
    }

    private final void trackLocationPermissionAction(Context context, AnalyticsHelper analyticsHelper) {
        if (PermissionUtils.locationGranted(context, new DoubleChecker())) {
            PermissionAnalyticsHelper.getInstance().trackAction(PermissionAnalyticsConstants.ACTION_PERMISSIONS_ALLOW, analyticsHelper, "Location");
        } else {
            PermissionAnalyticsHelper.getInstance().trackAction(PermissionAnalyticsConstants.ACTION_PERMISSIONS_DENY, analyticsHelper, "Location");
        }
    }

    public final void addCollectFacilityId(String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        if (collectFacilityIds.contains(facilityId)) {
            return;
        }
        collectFacilityIds.add(facilityId);
    }

    public final FacilityDisplayInType buildDisplayInType(FinderItem finderItem) {
        return (finderItem == null || !(TextUtils.isEmpty(finderItem.getDisplayIn()) || Intrinsics.areEqual(finderItem.getDisplayIn(), "Finder"))) ? FacilityDisplayInType.HOT_PAGE : FacilityDisplayInType.MAP_LIST_PAGE;
    }

    public final List<FinderItem> buildFacilityPins(FinderDetailModel finderDetailModel) {
        if (finderDetailModel == null) {
            return CollectionsKt.emptyList();
        }
        if (finderDetailModel.getPoiFinderItem() != null) {
            return CollectionsKt.listOf(finderDetailModel.getPoiFinderItem());
        }
        List<FinderItem> relatedFacilities = finderDetailModel.getRelatedFacilities();
        if (relatedFacilities == null || relatedFacilities.isEmpty()) {
            return CollectionsKt.listOf(finderDetailModel.getFinderItem());
        }
        List<FinderItem> relatedFacilities2 = finderDetailModel.getRelatedFacilities();
        Intrinsics.checkNotNull(relatedFacilities2);
        return relatedFacilities2;
    }

    public final List<BannerDataBean> buildFinderDetailTopGallery(FacilityDAO facilityDAO, FinderItem finderItem, FinderItem poiFinderItem) {
        List<BannerDataBean> listCreatePoiBannerDataBean = createPoiBannerDataBean(finderItem, poiFinderItem);
        List<BannerDataBean> list = listCreatePoiBannerDataBean;
        if (list != null && !list.isEmpty()) {
            return listCreatePoiBannerDataBean;
        }
        if (facilityDAO == null || finderItem == null) {
            return CollectionsKt.emptyList();
        }
        try {
            List<RelatedMediasInfo> listFindRelatedMedias = facilityDAO.findRelatedMedias(finderItem.getId());
            Intrinsics.checkNotNull(listFindRelatedMedias);
            ArrayList arrayList = new ArrayList();
            for (RelatedMediasInfo relatedMediasInfo : listFindRelatedMedias) {
                FinderUtils finderUtils = INSTANCE;
                Intrinsics.checkNotNull(relatedMediasInfo);
                BannerDataBean bannerDataBeanCreateBannerDataBean = finderUtils.createBannerDataBean(relatedMediasInfo, finderItem);
                if (bannerDataBeanCreateBannerDataBean != null) {
                    arrayList.add(bannerDataBeanCreateBannerDataBean);
                }
            }
            return addLargeImageUrlToList(CollectionsKt.toMutableList((Collection) sortedByVideoFirst(arrayList)), finderItem);
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
            return CollectionsKt.emptyList();
        }
    }

    public final boolean collectToggleOn(MyFavourite favouriteConfigure) {
        if ((favouriteConfigure != null ? favouriteConfigure.getToggleOn() : null) == null) {
            return false;
        }
        Boolean toggleOn = favouriteConfigure.getToggleOn();
        Intrinsics.checkNotNull(toggleOn);
        return toggleOn.booleanValue() && Intrinsics.areEqual(favouriteConfigure.getToggleOn(), Boolean.TRUE);
    }

    public final String decodeDeepLink(String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        try {
            return URLDecoder.decode(deepLink, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            ExceptionHandler.normal(e).handleException();
            return deepLink;
        }
    }

    public final int dipToPx(Context context, float dpValue) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((dpValue * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final List<FinderItem> filterFacilitiesWithRemoteConfig(Context context, List<? extends FinderItem> facilities) {
        ArrayList arrayList;
        String str;
        String id;
        RemoteConfig.Values values;
        Intrinsics.checkNotNullParameter(context, "context");
        List<? extends FinderItem> list = facilities;
        if (list == null || list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        RemoteConfig remoteConfig = (RemoteConfig) SharedPreferenceUtility.getObject(context, RemoteConfig.class.getSimpleName(), null, RemoteConfig.class);
        if (remoteConfig == null || (values = remoteConfig.getValues()) == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList();
            List<String> hiddenInFinderFacilities = values.getHiddenInFinderFacilities();
            if (hiddenInFinderFacilities != null) {
                arrayList.addAll(hiddenInFinderFacilities);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : facilities) {
            FinderItem finderItem = (FinderItem) obj;
            if (INSTANCE.isFacilityCategory(finderItem) && !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                do {
                    if (it.hasNext()) {
                        str = (String) it.next();
                        id = finderItem.getId();
                        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                    }
                } while (!StringsKt.contains$default((CharSequence) id, (CharSequence) str, false, 2, (Object) null));
            }
            arrayList2.add(obj);
        }
        return CollectionsKt.toList(arrayList2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<NearbyFacility> filterNearbyFacilitiesWithRemoteConfig(Context context, List<? extends NearbyFacility> facilities) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(facilities, "facilities");
        RemoteConfig remoteConfig = (RemoteConfig) SharedPreferenceUtility.getObject(context, RemoteConfig.class.getSimpleName(), null, RemoteConfig.class);
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        Intrinsics.checkNotNullExpressionValue(arrayListNewArrayList, "newArrayList(...)");
        if ((remoteConfig != null ? remoteConfig.getValues() : null) == null) {
            return facilities;
        }
        RemoteConfig.Values values = remoteConfig.getValues();
        Intrinsics.checkNotNull(values);
        if (values.getHiddenInFinderFacilities() != null) {
            RemoteConfig.Values values2 = remoteConfig.getValues();
            Intrinsics.checkNotNull(values2);
            List<String> hiddenInFinderFacilities = values2.getHiddenInFinderFacilities();
            Intrinsics.checkNotNull(hiddenInFinderFacilities);
            arrayListNewArrayList.addAll(hiddenInFinderFacilities);
        }
        ImmutableList list = FluentIterable.from(facilities).filter(excludeFacilitiesPredicate(arrayListNewArrayList)).toList();
        Intrinsics.checkNotNullExpressionValue(list, "toList(...)");
        return list;
    }

    public final List<FinderItem> filterOutAllHiddenFacility(Context context, List<? extends FinderItem> facilities, SchedulesEvent schedulesEvent) {
        Intrinsics.checkNotNullParameter(context, "context");
        List<? extends FinderItem> list = facilities;
        return (list == null || list.isEmpty() || schedulesEvent == null) ? CollectionsKt.emptyList() : filterFacilitiesWithRemoteConfig(context, hideFacilityByFacilityRuleType(facilities, schedulesEvent));
    }

    public final FinderItem findRecentFacility(Context context, List<? extends FinderItem> facilities) {
        Intrinsics.checkNotNullParameter(context, "context");
        List<? extends FinderItem> list = facilities;
        Object next = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        List<FinderItem> listRelatedFacilitiesSort = FinderItemUtils.INSTANCE.relatedFacilitiesSort(context, facilities);
        if (FinderDistanceUtil.hasLocationPermissionAndEnteredPark(context)) {
            DistancesUtils distancesUtils = DistancesUtils.INSTANCE;
            if (FinderDistanceUtil.isValidLatLng(distancesUtils.getUSER_LAT(), distancesUtils.getUSER_LNG())) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listRelatedFacilitiesSort) {
                    FinderItem finderItem = (FinderItem) obj;
                    if (FinderDistanceUtil.isValidLatLng(finderItem.getLatitude(), finderItem.getLongitude())) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        FinderItem finderItem2 = (FinderItem) next;
                        DistancesUtils distancesUtils2 = DistancesUtils.INSTANCE;
                        double dDistanceOfTwoPoints = distancesUtils2.DistanceOfTwoPoints(distancesUtils2.getUSER_LAT(), distancesUtils2.getUSER_LNG(), finderItem2.getLatitude(), finderItem2.getLongitude());
                        do {
                            Object next2 = it.next();
                            FinderItem finderItem3 = (FinderItem) next2;
                            DistancesUtils distancesUtils3 = DistancesUtils.INSTANCE;
                            double dDistanceOfTwoPoints2 = distancesUtils3.DistanceOfTwoPoints(distancesUtils3.getUSER_LAT(), distancesUtils3.getUSER_LNG(), finderItem3.getLatitude(), finderItem3.getLongitude());
                            if (Double.compare(dDistanceOfTwoPoints, dDistanceOfTwoPoints2) > 0) {
                                next = next2;
                                dDistanceOfTwoPoints = dDistanceOfTwoPoints2;
                            }
                        } while (it.hasNext());
                    }
                }
                return (FinderItem) next;
            }
        }
        return (FinderItem) CollectionsKt.first((List) listRelatedFacilitiesSort);
    }

    public final int getAcpConfigScheduleDaysNumber(ACPUtils acpUtils) {
        if (acpUtils == null || acpUtils.getCalendarDisplayDays() <= 0) {
            return 30;
        }
        return acpUtils.getCalendarDisplayDays();
    }

    public final String getAncestorFacilityIdByFinderItem(FinderItem finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        if (Facility.FacilityDataType.POINT_OF_INTEREST != finderItem.getFacility().getType() || TextUtils.isEmpty(finderItem.getAncestorFacilityId())) {
            String alternativeId = finderItem.getAlternativeId();
            Intrinsics.checkNotNull(alternativeId);
            return alternativeId;
        }
        String ancestorFacilityId = finderItem.getAncestorFacilityId();
        Intrinsics.checkNotNull(ancestorFacilityId);
        return ancestorFacilityId;
    }

    public final ArrayList<String> getCollectFacilityIds() {
        return collectFacilityIds;
    }

    public final Date getDate(String source) throws ParseException {
        Intrinsics.checkNotNullParameter(source, "source");
        Date date = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss").parse(source);
        Intrinsics.checkNotNullExpressionValue(date, "parse(...)");
        return date;
    }

    public final int getDensityDpi(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
        return displayMetrics.densityDpi;
    }

    public final FacilityCloseAction getFacilityCloseActionType(Facility facility) {
        String facilityCloseAction = facility != null ? facility.getFacilityCloseAction() : null;
        if (facilityCloseAction == null || Intrinsics.areEqual(facilityCloseAction, "")) {
            return FacilityCloseAction.Default;
        }
        return Intrinsics.areEqual(facilityCloseAction, "HIDDEN_FACILITY") ? FacilityCloseAction.Hide : FacilityCloseAction.Sink;
    }

    public final int getScreenRealHeight(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Display display = getDisplay(context);
        if (display == null) {
            return 0;
        }
        Point point = new Point();
        display.getRealSize(point);
        return point.y;
    }

    public final int getScreenRealWidth(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Display display = getDisplay(context);
        if (display == null) {
            return 0;
        }
        Point point = new Point();
        display.getRealSize(point);
        return point.x;
    }

    public final SearchFinderItem getSearchFinderItem(FinderItem finderItem) {
        if (finderItem instanceof SearchFinderItem) {
            return (SearchFinderItem) finderItem;
        }
        return null;
    }

    public final long getStringToDate(String dateString, String pattern) {
        Intrinsics.checkNotNullParameter(dateString, "dateString");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        Date date = new Date();
        try {
            date = simpleDateFormat.parse(dateString);
        } catch (ParseException e) {
            ExceptionHandler.normal(e).handleException();
        }
        return date.getTime();
    }

    public final String getTime(String source) throws ParseException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (TextUtils.isEmpty(source)) {
            return "";
        }
        Date date = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss").parse(source);
        Intrinsics.checkNotNullExpressionValue(date, "parse(...)");
        String str = new SimpleDateFormat(TIME_BRIEF).format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String getTimeSlot(String startTime, String endTime) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        if (TextUtils.isEmpty(startTime) || TextUtils.isEmpty(endTime)) {
            return "";
        }
        return getTime(startTime) + " - " + getTime(endTime);
    }

    public final List<String> getToDayPlanFacilityIds() {
        return toDayPlanFacilityIds;
    }

    public final String getWaitTimes(FinderItem finderItem, WaitTimesEvent waitTimesEvent, ACPUtils acpUtils) {
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        if (waitTimesEvent == null || finderItem == null) {
            return "";
        }
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        if (isExitFacilityId(acpUtils, id)) {
            return "";
        }
        String waitTimeStringForFacility = waitTimesEvent.getWaitTimeStringForFacility(finderItem.getId());
        String id2 = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        Intrinsics.checkNotNull(waitTimeStringForFacility);
        return (hintEntryFacilityWaitTime(acpUtils, id2, waitTimeStringForFacility) || TextUtils.isEmpty(waitTimeStringForFacility)) ? "" : waitTimeStringForFacility;
    }

    public final boolean hasPermission(Context context, String permission) {
        Intrinsics.checkNotNullParameter(context, "context");
        Integer numValueOf = permission != null ? Integer.valueOf(context.checkCallingOrSelfPermission(permission)) : null;
        return numValueOf != null && numValueOf.intValue() == 0;
    }

    public final List<FinderItem> hideFacilityByFacilityRuleType(List<? extends FinderItem> facilities, SchedulesEvent schedulesEvent) {
        List<? extends FinderItem> list = facilities;
        if (list == null || list.isEmpty() || schedulesEvent == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : facilities) {
            FinderItem finderItem = (FinderItem) obj;
            Schedule.ScheduleType facilityScheduleType = schedulesEvent.getFacilityScheduleType(finderItem.getAlternativeId());
            FinderUtils finderUtils = INSTANCE;
            if (!(finderUtils.isScheduleClosedType(facilityScheduleType) && finderUtils.getFacilityCloseActionType(finderItem.getFacility()) == FacilityCloseAction.Hide)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean hintEntryFacilityWaitTime(ACPUtils acpUtils, String facilityId, String waitTime) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(waitTime, "waitTime");
        return Intrinsics.areEqual("0", waitTime) && isEntryFacility(acpUtils, facilityId);
    }

    public final boolean isAdHockFacilityCategory(SearchFacilityInfo searchFacilityInfo) {
        if (StringsKt.equals(SearchFacilityCategory.COMMON.getValue(), searchFacilityInfo != null ? searchFacilityInfo.getCategory() : null, true)) {
            return StringsKt.equals(SearchFacilityCategory.SUB_CATEGORY_ADS.getValue(), searchFacilityInfo != null ? searchFacilityInfo.getSubCategory() : null, true);
        }
        return false;
    }

    public final boolean isCollectFacilityType(FacilityType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return type.getTitle() == R.string.facility_type_attractions || type.getTitle() == R.string.facility_type_entertainment || type.getTitle() == R.string.facility_type_dining || type.getTitle() == R.string.facility_type_shopping;
    }

    public final boolean isExitFacilityId(ACPUtils acpUtils, String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        return ((acpUtils != null ? acpUtils.getZootopiaLandEntryExit() : null) == null || TextUtils.isEmpty(acpUtils.getZootopiaLandEntryExit().getLandExitFacilityID()) || !Intrinsics.areEqual(facilityId, acpUtils.getZootopiaLandEntryExit().getLandExitFacilityID())) ? false : true;
    }

    public final boolean isExitOnlyFacility(ACPUtils acpUtils, WaitTimeInfo waitTimeInfo) {
        if (!isExitOnlyWaitTimeStatus(waitTimeInfo) || waitTimeInfo == null) {
            return false;
        }
        String facilityId = waitTimeInfo.getFacilityId();
        Intrinsics.checkNotNullExpressionValue(facilityId, "getFacilityId(...)");
        return isExitFacilityId(acpUtils, facilityId);
    }

    public final boolean isFacilityCategory(FinderItem finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        SearchFacilityCategory searchFacilityCategory = getSearchFacilityCategory(finderItem);
        return (searchFacilityCategory == null ? -1 : WhenMappings.$EnumSwitchMapping$2[searchFacilityCategory.ordinal()]) == 1;
    }

    public final boolean isFacilityCategory(SearchFacilityInfo searchFacilityInfo) {
        Intrinsics.checkNotNullParameter(searchFacilityInfo, "searchFacilityInfo");
        return StringsKt.equals(searchFacilityInfo.getCategory(), SearchFacilityCategory.FACILITY.getValue(), true);
    }

    public final boolean isHidden(String serverTime, String endTime) {
        Intrinsics.checkNotNullParameter(serverTime, "serverTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        if (TextUtils.isEmpty(serverTime) || TextUtils.isEmpty(endTime)) {
            return false;
        }
        return getDate(serverTime).after(getDate(endTime));
    }

    public final boolean isNetworkNotConnected(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return PlayerUtils.getNetworkType(context) == 0 || -1 == PlayerUtils.getNetworkType(context);
    }

    public final boolean isShowTodayPlanList() {
        return isShowTodayPlanList;
    }

    public final void removeCollectFacilityId(String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        collectFacilityIds.remove(facilityId);
    }

    public final void setShowTodayPlanList(boolean z) {
        isShowTodayPlanList = z;
    }

    public final void setToDayPlanFacilityIds(List<String> list) {
        toDayPlanFacilityIds = list;
    }

    public final void showLocationPermissionDialog(final Context context, final AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        if (SharedPreferenceUtility.getBoolean(context, FIRST_DISPLAY_FINDER_PERMISSION, false)) {
            return;
        }
        String[][] strArr = Build.VERSION.SDK_INT >= 30 ? new String[][]{Permission.Group.RUNTIMELOCATION} : new String[][]{Permission.Group.LOCATION};
        AndPermission.with(context).permission((String[][]) Arrays.copyOf(strArr, strArr.length)).onGranted(new Action() { // from class: com.disney.wdpro.facilityui.util.FinderUtils$$ExternalSyntheticLambda1
            @Override // com.disney.wdpro.support.permission.action.Action
            public final void onAction(List list) {
                FinderUtils.showLocationPermissionDialog$lambda$6(context, analyticsHelper, list);
            }
        }).onDenied(new Action() { // from class: com.disney.wdpro.facilityui.util.FinderUtils$$ExternalSyntheticLambda2
            @Override // com.disney.wdpro.support.permission.action.Action
            public final void onAction(List list) {
                FinderUtils.showLocationPermissionDialog$lambda$7(context, analyticsHelper, list);
            }
        }).displayTipDialog(new PermissionModel(context, PermissionModel.PermissionType.Location)).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<FinderItem> sortFacilitiesByStoppedStatus(List<? extends FinderItem> needShowFinderFacilities, final SchedulesEvent schedulesEvent) {
        Intrinsics.checkNotNullParameter(needShowFinderFacilities, "needShowFinderFacilities");
        if (needShowFinderFacilities.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        return schedulesEvent == null ? needShowFinderFacilities : CollectionsKt.sortedWith(needShowFinderFacilities, new Comparator() { // from class: com.disney.wdpro.facilityui.util.FinderUtils$sortFacilitiesByStoppedStatus$$inlined$compareByDescending$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Integer numValueOf;
                int i;
                int i2;
                int iValueOf = 0;
                FinderItem finderItem = (FinderItem) t2;
                FinderUtils finderUtils = FinderUtils.INSTANCE;
                FinderUtils.FacilityCloseAction facilityCloseActionType = finderUtils.getFacilityCloseActionType(finderItem.getFacility());
                int[] iArr = FinderUtils.WhenMappings.$EnumSwitchMapping$1;
                if (iArr[facilityCloseActionType.ordinal()] == 1) {
                    Schedule.ScheduleType facilityScheduleType = schedulesEvent.getFacilityScheduleType(finderItem.getAlternativeId());
                    switch (facilityScheduleType == null ? -1 : FinderUtils.WhenMappings.$EnumSwitchMapping$0[facilityScheduleType.ordinal()]) {
                        case 1:
                            i2 = -1;
                            break;
                        case 2:
                            i2 = -2;
                            break;
                        case 3:
                            i2 = -3;
                            break;
                        case 4:
                            i2 = -4;
                            break;
                        case 5:
                            i2 = -5;
                            break;
                        case 6:
                            i2 = -6;
                            break;
                        case 7:
                            i2 = -7;
                            break;
                        case 8:
                            i2 = -8;
                            break;
                        default:
                            i2 = 0;
                            break;
                    }
                    numValueOf = Integer.valueOf(i2);
                } else {
                    numValueOf = 0;
                }
                FinderItem finderItem2 = (FinderItem) t;
                if (iArr[finderUtils.getFacilityCloseActionType(finderItem2.getFacility()).ordinal()] == 1) {
                    Schedule.ScheduleType facilityScheduleType2 = schedulesEvent.getFacilityScheduleType(finderItem2.getAlternativeId());
                    switch (facilityScheduleType2 == null ? -1 : FinderUtils.WhenMappings.$EnumSwitchMapping$0[facilityScheduleType2.ordinal()]) {
                        case 1:
                            i = -1;
                            break;
                        case 2:
                            i = -2;
                            break;
                        case 3:
                            i = -3;
                            break;
                        case 4:
                            i = -4;
                            break;
                        case 5:
                            i = -5;
                            break;
                        case 6:
                            i = -6;
                            break;
                        case 7:
                            i = -7;
                            break;
                        case 8:
                            i = -8;
                            break;
                        default:
                            i = 0;
                            break;
                    }
                    iValueOf = Integer.valueOf(i);
                }
                return ComparisonsKt.compareValues(numValueOf, iValueOf);
            }
        });
    }
}
