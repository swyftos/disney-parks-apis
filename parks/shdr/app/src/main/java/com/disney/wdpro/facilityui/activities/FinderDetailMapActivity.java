package com.disney.wdpro.facilityui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.FragmentTransaction;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.utils.LatitudeLongitude;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.model.DSPSchedule;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.OperationSchedule;
import com.disney.wdpro.facilityui.FacilityNavigationEntriesProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.databinding.FragmentFacilityMapDetailBinding;
import com.disney.wdpro.facilityui.fragments.DetailMapFragment;
import com.disney.wdpro.facilityui.fragments.detail.FinderDetailModel;
import com.disney.wdpro.facilityui.manager.FacetCategoryConfig;
import com.disney.wdpro.facilityui.maps.pins.FinderClusterItem;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.facilityui.util.FinderItemUtils;
import com.disney.wdpro.facilityui.util.FinderPopupShowUtil;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.util.PropertyUtil;
import com.disney.wdpro.facilityui.viewmodels.CardInfoModel;
import com.disney.wdpro.facilityui.viewmodels.CardViewState;
import com.disney.wdpro.facilityui.viewmodels.CollectImageStatus;
import com.disney.wdpro.facilityui.viewmodels.CollectStatusToastBanner;
import com.disney.wdpro.facilityui.viewmodels.DetailMapViewModelParam;
import com.disney.wdpro.facilityui.viewmodels.FinderDetailMapViewModel;
import com.disney.wdpro.facilityui.viewmodels.FinderShareViewModel;
import com.disney.wdpro.facilityui.viewmodels.ShowTimeAndStatusInfo;
import com.disney.wdpro.facilityui.views.FinderDetailMapView;
import com.disney.wdpro.fastpassui.business.tranformer.TransformerConstants;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.CollectBean;
import com.disney.wdpro.support.acp.model.MyFavourite;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanBannerFragment;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.fort.andjni.JniLib0;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 p2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001pB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010DH\u0014J\u0012\u0010E\u001a\u00020B2\b\u0010F\u001a\u0004\u0018\u00010GH\u0016J\u0012\u0010H\u001a\u00020B2\b\u0010I\u001a\u0004\u0018\u00010JH\u0016J\b\u0010K\u001a\u00020BH\u0002J\b\u0010L\u001a\u00020BH\u0002J\u0012\u0010M\u001a\u00020B2\b\u0010N\u001a\u0004\u0018\u000105H\u0002J\b\u0010O\u001a\u00020BH\u0002J0\u0010P\u001a\u00020B2\u0006\u0010Q\u001a\u00020;2\b\u0010R\u001a\u0004\u0018\u00010;2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020U0T2\u0006\u0010V\u001a\u00020>H\u0002J\u001a\u0010W\u001a\u00020B2\b\u0010X\u001a\u0004\u0018\u0001092\u0006\u0010Y\u001a\u00020>H\u0002J\b\u0010Z\u001a\u00020BH\u0002J\b\u0010[\u001a\u00020BH\u0002J\u001c\u0010\\\u001a\u00020B2\b\u0010]\u001a\u0004\u0018\u0001012\b\u0010<\u001a\u0004\u0018\u000101H\u0002J\u0012\u0010^\u001a\u0004\u0018\u00010_2\u0006\u0010`\u001a\u00020_H\u0002J\u0010\u0010a\u001a\u00020>2\u0006\u0010b\u001a\u00020cH\u0002J\b\u0010d\u001a\u00020BH\u0016J\b\u0010e\u001a\u00020BH\u0016J\b\u0010f\u001a\u00020BH\u0002J$\u0010g\u001a\u00020B2\b\u0010h\u001a\u0004\u0018\u0001012\b\u0010i\u001a\u0004\u0018\u0001012\u0006\u0010j\u001a\u00020kH\u0002J\b\u0010l\u001a\u00020BH\u0002J\b\u0010m\u001a\u00020BH\u0002J\b\u0010n\u001a\u00020BH\u0002J\b\u0010o\u001a\u00020BH\u0002R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010$\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001e\u0010*\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u000e\u00100\u001a\u000201X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u00010;X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010<\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020>X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020@X\u0082.¢\u0006\u0002\n\u0000¨\u0006q"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/FinderDetailMapActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "Lcom/disney/wdpro/facilityui/views/FinderDetailMapView$SubViewClickListener;", "Lcom/disney/wdpro/facilityui/fragments/DetailMapFragment$DetailMapCallbackListener;", "<init>", "()V", "facetCategoryConfig", "Lcom/disney/wdpro/facilityui/manager/FacetCategoryConfig;", "getFacetCategoryConfig", "()Lcom/disney/wdpro/facilityui/manager/FacetCategoryConfig;", "setFacetCategoryConfig", "(Lcom/disney/wdpro/facilityui/manager/FacetCategoryConfig;)V", "facilityDAO", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "getFacilityDAO", "()Lcom/disney/wdpro/facility/dao/FacilityDAO;", "setFacilityDAO", "(Lcom/disney/wdpro/facility/dao/FacilityDAO;)V", "facilityLocationRule", "Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;", "getFacilityLocationRule", "()Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;", "setFacilityLocationRule", "(Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;)V", "navigatorProvider", "Lcom/disney/wdpro/facilityui/FacilityNavigationEntriesProvider;", "getNavigatorProvider", "()Lcom/disney/wdpro/facilityui/FacilityNavigationEntriesProvider;", "setNavigatorProvider", "(Lcom/disney/wdpro/facilityui/FacilityNavigationEntriesProvider;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "detailMapViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/FinderDetailMapViewModel;", "getDetailMapViewModel", "()Lcom/disney/wdpro/facilityui/viewmodels/FinderDetailMapViewModel;", "setDetailMapViewModel", "(Lcom/disney/wdpro/facilityui/viewmodels/FinderDetailMapViewModel;)V", "finderShareViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/FinderShareViewModel;", "getFinderShareViewModel", "()Lcom/disney/wdpro/facilityui/viewmodels/FinderShareViewModel;", "setFinderShareViewModel", "(Lcom/disney/wdpro/facilityui/viewmodels/FinderShareViewModel;)V", "DB_ID_STRING_FORMATTER", "", "context", "Landroid/content/Context;", "detailMapFragment", "Lcom/disney/wdpro/facilityui/fragments/DetailMapFragment;", "myFavourite", "Lcom/disney/wdpro/support/acp/model/MyFavourite;", "lastCardView", "Landroid/view/View;", "currentSelectedFinderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "poiFacilityId", FinderDetailMapActivity.IS_SHOW_LOCATION_PERMISSION_POPUP, "", "viewBinding", "Lcom/disney/wdpro/facilityui/databinding/FragmentFacilityMapDetailBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "markerOnClickListener", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/facilityui/maps/pins/FinderClusterItem;", "onMapClicked", "pointClicked", "Lcom/disney/wdpro/commons/utils/LatitudeLongitude;", "initExtraData", "observeLiveData", "initDetailMapFragment", "mapFragment", "hintBottomCardInfoView", "initCardInfoView", "finderItem", "ancestorFinderItem", "facetList", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "isDspView", "startAnim", "cardView", "isPopupView", "initClickListener", "facilityCardClickHandle", "navigateToFinderDetailActivity", "ancestorFacilityId", "getMappingFacility", "Lcom/disney/wdpro/facility/model/Facility;", "dspFacility", "shouldShowLocalImage", "type", "Lcom/disney/wdpro/facilityui/model/FacilityType;", "collectClick", "navigateClick", "navigateToNavigationActivity", "showCollectStatusToastBanner", "message", "confirmContent", "bannerType", "Lcom/disney/wdpro/support/dialog/MulanBanner$BannerType;", "navigateToMyFavouritePage", "showNetworkErrorBanner", "navigateToLoginActivity", "showGeneralServiceErrorBanner", "Companion", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinderDetailMapActivity extends BaseActivity implements FinderDetailMapView.SubViewClickListener, DetailMapFragment.DetailMapCallbackListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String EXTRA_KEY_MAP_LINK = "maplink";
    public static final String EXTRA_KEY_MAP_TYPE = "map_type";
    public static final String EXTRA_KEY_PACKAGE_ID = "packageID";
    public static final String EXTRA_KEY_PRODUCT_TYPE_ID = "productTypeID";
    public static final String FACILITY_DETAIL_MAP_PARAM = "facility_detail_map_param";
    public static final String FACILITY_DETAIL_MAP_TYPE_PARAM = "facility_detail_map_type_param";
    public static final String FACILITY_ID = "facilityId";
    public static final String FINDER_LIST_PARAM = "finder_list_param";
    public static final String IS_SHOW_LOCATION_PERMISSION_POPUP = "isShowLocationPermissionPopup";
    public static final String POI_FACILITY_ID = "poiFacilityId";

    @Inject
    public ACPUtils acpUtils;
    private FinderItem currentSelectedFinderItem;
    private DetailMapFragment detailMapFragment;

    @Inject
    public FinderDetailMapViewModel detailMapViewModel;

    @Inject
    public FacetCategoryConfig facetCategoryConfig;

    @Inject
    public FacilityDAO facilityDAO;

    @Inject
    public FacilityLocationRule facilityLocationRule;

    @Inject
    public FinderShareViewModel finderShareViewModel;
    private boolean isShowLocationPermissionPopup;
    private View lastCardView;
    private MyFavourite myFavourite;

    @Inject
    public FacilityNavigationEntriesProvider navigatorProvider;
    private String poiFacilityId;
    private FragmentFacilityMapDetailBinding viewBinding;
    private final String DB_ID_STRING_FORMATTER = TransformerConstants.DB_ID_STRING_FORMATTER;
    private final Context context = this;

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J$\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J:\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u00052\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J(\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J>\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010\u00052\u0006\u0010!\u001a\u00020\"H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/FinderDetailMapActivity$Companion;", "", "<init>", "()V", "FACILITY_DETAIL_MAP_PARAM", "", "FACILITY_DETAIL_MAP_TYPE_PARAM", "FINDER_LIST_PARAM", "EXTRA_KEY_PRODUCT_TYPE_ID", "EXTRA_KEY_PACKAGE_ID", "EXTRA_KEY_MAP_TYPE", "EXTRA_KEY_MAP_LINK", "FACILITY_ID", "POI_FACILITY_ID", "IS_SHOW_LOCATION_PERMISSION_POPUP", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "finderDetailModel", "Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailModel;", "detailMapType", "Lcom/disney/wdpro/facilityui/activities/DetailMapType;", FinderDetailMapActivity.IS_SHOW_LOCATION_PERMISSION_POPUP, "", "facilityId", "poiFacilityId", "facilityList", "", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "mapLink", FinderDetailMapActivity.EXTRA_KEY_PRODUCT_TYPE_ID, FinderDetailMapActivity.EXTRA_KEY_PACKAGE_ID, "dcsMapType", "Lcom/disney/wdpro/facilityui/activities/DCSMapType;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context, DetailMapType detailMapType, String mapLink, String productTypeID, String packageID, DCSMapType dcsMapType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(detailMapType, "detailMapType");
            Intrinsics.checkNotNullParameter(dcsMapType, "dcsMapType");
            Intent intent = new Intent(context, (Class<?>) FinderDetailMapActivity.class);
            intent.putExtra(FinderDetailMapActivity.FACILITY_DETAIL_MAP_TYPE_PARAM, detailMapType);
            intent.putExtra(FinderDetailMapActivity.EXTRA_KEY_MAP_TYPE, dcsMapType);
            intent.putExtra(FinderDetailMapActivity.EXTRA_KEY_MAP_LINK, mapLink);
            intent.putExtra(FinderDetailMapActivity.EXTRA_KEY_PRODUCT_TYPE_ID, productTypeID);
            intent.putExtra(FinderDetailMapActivity.EXTRA_KEY_PACKAGE_ID, packageID);
            return intent;
        }

        public final Intent createIntent(Context context, FinderDetailModel finderDetailModel, DetailMapType detailMapType, boolean isShowLocationPermissionPopup) {
            Intrinsics.checkNotNullParameter(detailMapType, "detailMapType");
            Intent intent = new Intent(context, (Class<?>) FinderDetailMapActivity.class);
            intent.putExtra(FinderDetailMapActivity.FACILITY_DETAIL_MAP_PARAM, finderDetailModel);
            intent.putExtra(FinderDetailMapActivity.FACILITY_DETAIL_MAP_TYPE_PARAM, detailMapType);
            intent.putExtra(FinderDetailMapActivity.IS_SHOW_LOCATION_PERMISSION_POPUP, isShowLocationPermissionPopup);
            return intent;
        }

        public final Intent createIntent(Context context, String facilityId, DetailMapType detailMapType) {
            Intrinsics.checkNotNullParameter(detailMapType, "detailMapType");
            Intent intent = new Intent(context, (Class<?>) FinderDetailMapActivity.class);
            intent.putExtra("facilityId", facilityId);
            intent.putExtra(FinderDetailMapActivity.FACILITY_DETAIL_MAP_TYPE_PARAM, detailMapType);
            return intent;
        }

        public final Intent createIntent(Context context, String facilityId, String poiFacilityId, List<? extends FinderItem> facilityList, DetailMapType detailMapType) {
            Intrinsics.checkNotNullParameter(poiFacilityId, "poiFacilityId");
            Intrinsics.checkNotNullParameter(facilityList, "facilityList");
            Intrinsics.checkNotNullParameter(detailMapType, "detailMapType");
            Intent intent = new Intent(context, (Class<?>) FinderDetailMapActivity.class);
            intent.putExtra("facilityId", facilityId);
            intent.putExtra("poiFacilityId", poiFacilityId);
            intent.putExtra(FinderDetailMapActivity.FINDER_LIST_PARAM, (Serializable) facilityList);
            intent.putExtra(FinderDetailMapActivity.FACILITY_DETAIL_MAP_TYPE_PARAM, detailMapType);
            return intent;
        }

        public final Intent createIntent(Context context, List<? extends FinderItem> facilityList, DetailMapType detailMapType) {
            Intrinsics.checkNotNullParameter(facilityList, "facilityList");
            Intrinsics.checkNotNullParameter(detailMapType, "detailMapType");
            Intent intent = new Intent(context, (Class<?>) FinderDetailMapActivity.class);
            intent.putExtra(FinderDetailMapActivity.FINDER_LIST_PARAM, (Serializable) facilityList);
            intent.putExtra(FinderDetailMapActivity.FACILITY_DETAIL_MAP_TYPE_PARAM, detailMapType);
            return intent;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CardViewState.values().length];
            try {
                iArr[CardViewState.HIND_CARD_VIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final Intent createIntent(Context context, DetailMapType detailMapType, String str, String str2, String str3, DCSMapType dCSMapType) {
        return INSTANCE.createIntent(context, detailMapType, str, str2, str3, dCSMapType);
    }

    public static final Intent createIntent(Context context, FinderDetailModel finderDetailModel, DetailMapType detailMapType, boolean z) {
        return INSTANCE.createIntent(context, finderDetailModel, detailMapType, z);
    }

    public static final Intent createIntent(Context context, String str, DetailMapType detailMapType) {
        return INSTANCE.createIntent(context, str, detailMapType);
    }

    public static final Intent createIntent(Context context, String str, String str2, List<? extends FinderItem> list, DetailMapType detailMapType) {
        return INSTANCE.createIntent(context, str, str2, list, detailMapType);
    }

    public static final Intent createIntent(Context context, List<? extends FinderItem> list, DetailMapType detailMapType) {
        return INSTANCE.createIntent(context, list, detailMapType);
    }

    private final void facilityCardClickHandle() {
        String str = this.poiFacilityId;
        if ((str == null || str.length() == 0) && !getDetailMapViewModel().isMultiplePoi()) {
            onBackPressed();
            return;
        }
        FinderItem finderItem = this.currentSelectedFinderItem;
        String ancestorFacilityId = finderItem != null ? finderItem.getAncestorFacilityId() : null;
        FinderItem finderItem2 = this.currentSelectedFinderItem;
        navigateToFinderDetailActivity(ancestorFacilityId, finderItem2 != null ? finderItem2.getId() : null);
    }

    private final Facility getMappingFacility(Facility dspFacility) {
        Object next;
        String mappingId;
        String id = dspFacility.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String strSplitFacilityId = FacilityAnalyticsHelperUtilsKt.splitFacilityId(id);
        List<OperationSchedule> operationSchedules = ((DSPSchedule) SharedPreferenceUtility.getObject(this.context, DSPSchedule.class.getSimpleName(), null, DSPSchedule.class)).getOperationSchedules();
        Intrinsics.checkNotNullExpressionValue(operationSchedules, "getOperationSchedules(...)");
        Iterator<T> it = operationSchedules.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((OperationSchedule) next).getFacilityId(), strSplitFacilityId));
        OperationSchedule operationSchedule = (OperationSchedule) next;
        if (operationSchedule == null || (mappingId = operationSchedule.getMappingId()) == null) {
            return null;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(this.DB_ID_STRING_FORMATTER, Arrays.copyOf(new Object[]{mappingId, dspFacility.getType().getType()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return getFacilityDAO().findWithId(str);
    }

    private final void hintBottomCardInfoView() {
        FragmentFacilityMapDetailBinding fragmentFacilityMapDetailBinding = this.viewBinding;
        if (fragmentFacilityMapDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFacilityMapDetailBinding = null;
        }
        fragmentFacilityMapDetailBinding.detailMapView.hideCardView();
    }

    private final void initCardInfoView(FinderItem finderItem, FinderItem ancestorFinderItem, List<FacilityFacet> facetList, boolean isDspView) {
        FinderItem finderItem2;
        String name;
        String name2;
        if (!this.isShowLocationPermissionPopup || ancestorFinderItem == null) {
            finderItem2 = ancestorFinderItem;
        } else {
            this.isShowLocationPermissionPopup = false;
            finderItem2 = ancestorFinderItem;
            FinderPopupShowUtil.showLocationPermissionMulanDialog$default(FinderPopupShowUtil.INSTANCE, this.context, this.analyticsHelper, finderItem2, "map", null, 16, null);
        }
        FragmentFacilityMapDetailBinding fragmentFacilityMapDetailBinding = this.viewBinding;
        if (fragmentFacilityMapDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFacilityMapDetailBinding = null;
        }
        fragmentFacilityMapDetailBinding.detailMapView.showCardView();
        FacilityType facilityType = finderItem.getFacilityType();
        Intrinsics.checkNotNullExpressionValue(facilityType, "getFacilityType(...)");
        if (shouldShowLocalImage(facilityType)) {
            FinderDetailMapView finderDetailMapView = fragmentFacilityMapDetailBinding.detailMapView;
            FacilityType facilityType2 = finderItem.getFacilityType();
            Intrinsics.checkNotNullExpressionValue(facilityType2, "getFacilityType(...)");
            finderDetailMapView.loadLocalImage(facilityType2);
        } else {
            FinderDetailMapView finderDetailMapView2 = fragmentFacilityMapDetailBinding.detailMapView;
            FacilityType facilityType3 = finderItem.getFacilityType();
            Intrinsics.checkNotNullExpressionValue(facilityType3, "getFacilityType(...)");
            finderDetailMapView2.loadFontIcon(facilityType3);
        }
        fragmentFacilityMapDetailBinding.detailMapView.setNavigationBtnVisible(!getAcpUtils().isNavigationToggleOff());
        FinderDetailMapView finderDetailMapView3 = fragmentFacilityMapDetailBinding.detailMapView;
        FinderItemUtils finderItemUtils = FinderItemUtils.INSTANCE;
        finderDetailMapView3.loadImage(finderItemUtils.getFacilityHeaderImage(finderItem, true));
        fragmentFacilityMapDetailBinding.detailMapView.setSubTextView(finderItemUtils.getDetailMapFacilityCardLabel(finderItem, getFacetCategoryConfig(), facetList));
        if (finderItem2 != null) {
            fragmentFacilityMapDetailBinding.detailMapView.setDPALayoutVisibility(PropertyUtil.isDPAFacilityForMap(getFacilityDAO(), finderItem2));
            fragmentFacilityMapDetailBinding.detailMapView.setCouponLayoutVisibility(PropertyUtil.isCouponFacilityForMap(getFacilityDAO(), finderItem2));
            FinderDetailMapView finderDetailMapView4 = fragmentFacilityMapDetailBinding.detailMapView;
            String dSPTimeSlot = PropertyUtil.getDSPTimeSlot(finderItem2.getId(), this.context);
            Intrinsics.checkNotNullExpressionValue(dSPTimeSlot, "getDSPTimeSlot(...)");
            finderDetailMapView4.setDSPTextView(dSPTimeSlot);
        } else {
            fragmentFacilityMapDetailBinding.detailMapView.setDPALayoutVisibility(PropertyUtil.isDPAFacilityForMap(getFacilityDAO(), finderItem));
            fragmentFacilityMapDetailBinding.detailMapView.setCouponLayoutVisibility(PropertyUtil.isCouponFacilityForMap(getFacilityDAO(), finderItem));
            FinderDetailMapView finderDetailMapView5 = fragmentFacilityMapDetailBinding.detailMapView;
            String dSPTimeSlot2 = PropertyUtil.getDSPTimeSlot(finderItem.getId(), this.context);
            Intrinsics.checkNotNullExpressionValue(dSPTimeSlot2, "getDSPTimeSlot(...)");
            finderDetailMapView5.setDSPTextView(dSPTimeSlot2);
        }
        if (isDspView) {
            fragmentFacilityMapDetailBinding.detailMapView.hideShowTimeInfoAndStatusInfo();
        }
        if (getDetailMapViewModel().isMultiplePoi() && finderItem2 != null && (finderItem.getFacilityType().getType() == FacilityType.FacilityTypes.ENTERTAINMENT || finderItem.getFacilityType().getType() == FacilityType.FacilityTypes.EVENTS || finderItem.getFacilityType().getType() == FacilityType.FacilityTypes.RECREATION || finderItem.getFacilityType().getType() == FacilityType.FacilityTypes.TOURS)) {
            if (isDspView) {
                FinderDetailMapView finderDetailMapView6 = fragmentFacilityMapDetailBinding.detailMapView;
                Facility facility = finderItem2.getFacility();
                Intrinsics.checkNotNullExpressionValue(facility, "getFacility(...)");
                Facility mappingFacility = getMappingFacility(facility);
                if (mappingFacility == null || (name2 = mappingFacility.getName()) == null) {
                    name2 = finderItem2.getName();
                }
                Spanned spannedFromHtml = Html.fromHtml(name2);
                Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
                finderDetailMapView6.setTitle(spannedFromHtml);
            } else {
                FinderDetailMapView finderDetailMapView7 = fragmentFacilityMapDetailBinding.detailMapView;
                Spanned spannedFromHtml2 = Html.fromHtml(finderItem.getName());
                Intrinsics.checkNotNullExpressionValue(spannedFromHtml2, "fromHtml(...)");
                finderDetailMapView7.setTitle(spannedFromHtml2);
            }
        } else if (isDspView) {
            FinderDetailMapView finderDetailMapView8 = fragmentFacilityMapDetailBinding.detailMapView;
            Facility facility2 = finderItem.getFacility();
            Intrinsics.checkNotNullExpressionValue(facility2, "getFacility(...)");
            Facility mappingFacility2 = getMappingFacility(facility2);
            if (mappingFacility2 == null || (name = mappingFacility2.getName()) == null) {
                name = finderItem.getName();
            }
            Spanned spannedFromHtml3 = Html.fromHtml(name);
            Intrinsics.checkNotNullExpressionValue(spannedFromHtml3, "fromHtml(...)");
            finderDetailMapView8.setTitle(spannedFromHtml3);
        } else {
            FinderDetailMapView finderDetailMapView9 = fragmentFacilityMapDetailBinding.detailMapView;
            Spanned spannedFromHtml4 = Html.fromHtml(finderItem.getName());
            Intrinsics.checkNotNullExpressionValue(spannedFromHtml4, "fromHtml(...)");
            finderDetailMapView9.setTitle(spannedFromHtml4);
        }
        FinderDetailMapView finderDetailMapView10 = fragmentFacilityMapDetailBinding.detailMapView;
        String locationString = getFacilityLocationRule().getLocationString(finderItem);
        Intrinsics.checkNotNullExpressionValue(locationString, "getLocationString(...)");
        finderDetailMapView10.setNavigateTextView(finderItem, locationString);
        startAnim(fragmentFacilityMapDetailBinding.detailMapView.getCardView(), true);
    }

    private final void initClickListener() {
        FragmentFacilityMapDetailBinding fragmentFacilityMapDetailBinding = this.viewBinding;
        if (fragmentFacilityMapDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFacilityMapDetailBinding = null;
        }
        fragmentFacilityMapDetailBinding.detailMapView.setLocationMeOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.facilityui.activities.FinderDetailMapActivity$initClickListener$1$1
            {
                super(1500L);
            }

            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View v) {
                DetailMapFragment detailMapFragment = this.this$0.detailMapFragment;
                if (detailMapFragment != null) {
                    detailMapFragment.findMeLocation();
                }
            }
        });
        fragmentFacilityMapDetailBinding.detailMapView.setBackOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.activities.FinderDetailMapActivity$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FinderDetailMapActivity.initClickListener$lambda$16$lambda$13(this.f$0, view);
            }
        });
        fragmentFacilityMapDetailBinding.detailMapView.setSubViewOnClickListener(this);
        fragmentFacilityMapDetailBinding.detailMapView.getBackView().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.activities.FinderDetailMapActivity$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FinderDetailMapActivity.initClickListener$lambda$16$lambda$14(this.f$0, view);
            }
        });
        fragmentFacilityMapDetailBinding.detailMapView.getCardView().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.activities.FinderDetailMapActivity$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FinderDetailMapActivity.initClickListener$lambda$16$lambda$15(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initClickListener$lambda$16$lambda$13(FinderDetailMapActivity finderDetailMapActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        finderDetailMapActivity.onBackPressed();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void initClickListener$lambda$16$lambda$14(FinderDetailMapActivity finderDetailMapActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        finderDetailMapActivity.finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initClickListener$lambda$16$lambda$15(FinderDetailMapActivity finderDetailMapActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        finderDetailMapActivity.facilityCardClickHandle();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void initDetailMapFragment(DetailMapFragment mapFragment) {
        this.detailMapFragment = mapFragment;
        if (mapFragment != null) {
            if (mapFragment != null) {
                mapFragment.setDetailMapCallbackListener(this);
            }
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            int i = R.id.mapFrameLayout;
            DetailMapFragment detailMapFragment = this.detailMapFragment;
            Intrinsics.checkNotNull(detailMapFragment);
            fragmentTransactionBeginTransaction.add(i, detailMapFragment).commit();
            FragmentTransaction fragmentTransactionBeginTransaction2 = getSupportFragmentManager().beginTransaction();
            DetailMapFragment detailMapFragment2 = this.detailMapFragment;
            Intrinsics.checkNotNull(detailMapFragment2);
            fragmentTransactionBeginTransaction2.show(detailMapFragment2).commit();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initExtraData() {
        ArrayList arrayList;
        this.poiFacilityId = getIntent().getStringExtra("poiFacilityId");
        this.isShowLocationPermissionPopup = getIntent().getBooleanExtra(IS_SHOW_LOCATION_PERMISSION_POPUP, false);
        String stringExtra = getIntent().getStringExtra("facilityId");
        String stringExtra2 = getIntent().getStringExtra(EXTRA_KEY_MAP_LINK);
        String stringExtra3 = getIntent().getStringExtra(EXTRA_KEY_PRODUCT_TYPE_ID);
        String stringExtra4 = getIntent().getStringExtra(EXTRA_KEY_PACKAGE_ID);
        Serializable serializableExtra = getIntent().getSerializableExtra(FACILITY_DETAIL_MAP_TYPE_PARAM);
        DetailMapType detailMapType = serializableExtra instanceof DetailMapType ? (DetailMapType) serializableExtra : null;
        if (detailMapType == null) {
            detailMapType = DetailMapType.DEFAULT;
        }
        DetailMapType detailMapType2 = detailMapType;
        Serializable serializableExtra2 = getIntent().getSerializableExtra(FINDER_LIST_PARAM);
        if (serializableExtra2 != null) {
            List listEmptyList = serializableExtra2 instanceof List ? (List) serializableExtra2 : null;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listEmptyList) {
                if (obj instanceof FinderItem) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        Serializable serializableExtra3 = getIntent().getSerializableExtra(EXTRA_KEY_MAP_TYPE);
        DCSMapType dCSMapType = serializableExtra3 instanceof DCSMapType ? (DCSMapType) serializableExtra3 : null;
        Serializable serializableExtra4 = getIntent().getSerializableExtra(FACILITY_DETAIL_MAP_PARAM);
        getDetailMapViewModel().setInitParam(new DetailMapViewModelParam(stringExtra, this.poiFacilityId, stringExtra2, stringExtra3, stringExtra4, detailMapType2, dCSMapType, serializableExtra4 instanceof FinderDetailModel ? (FinderDetailModel) serializableExtra4 : null, arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateClick$lambda$18(FinderDetailMapActivity finderDetailMapActivity) {
        finderDetailMapActivity.navigateToNavigationActivity();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigateToFinderDetailActivity(String ancestorFacilityId, String poiFacilityId) {
        if (ancestorFacilityId == null || ancestorFacilityId.length() == 0 || poiFacilityId == null || poiFacilityId.length() == 0) {
            return;
        }
        this.navigator.navigateTo((NavigationEntry) ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(FinderDetailsActivity.createPoiFacilityDetailActivityIntent(this, ancestorFacilityId, poiFacilityId, null, null, null)).withAnimations(new SlidingFromRightAnimation())).build());
    }

    private final void navigateToLoginActivity() {
        this.navigator.navigateTo((NavigationEntry) getNavigatorProvider().getHybridLoginNavigationEntry(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToMyFavouritePage() {
        MyFavourite myFavourite = this.myFavourite;
        if (myFavourite != null) {
            if ((myFavourite != null ? myFavourite.getCollectSuccess() : null) != null) {
                MyFavourite myFavourite2 = this.myFavourite;
                CollectBean collectSuccess = myFavourite2 != null ? myFavourite2.getCollectSuccess() : null;
                Intrinsics.checkNotNull(collectSuccess);
                if (collectSuccess.getDeeplink() != null) {
                    MyFavourite myFavourite3 = this.myFavourite;
                    CollectBean collectSuccess2 = myFavourite3 != null ? myFavourite3.getCollectSuccess() : null;
                    Intrinsics.checkNotNull(collectSuccess2);
                    if (TextUtils.isEmpty(collectSuccess2.getDeeplink())) {
                        return;
                    }
                    MyFavourite myFavourite4 = this.myFavourite;
                    CollectBean collectSuccess3 = myFavourite4 != null ? myFavourite4.getCollectSuccess() : null;
                    Intrinsics.checkNotNull(collectSuccess3);
                    String deeplink = collectSuccess3.getDeeplink();
                    this.navigator.navigateTo((NavigationEntry) (deeplink != null ? getNavigatorProvider().getDeepLinkNavigationEntry(deeplink) : null));
                    getDetailMapViewModel().navigateToMyFavouritePageTrackEvent();
                }
            }
        }
    }

    private final void navigateToNavigationActivity() {
        FinderItem finderItem = this.currentSelectedFinderItem;
        if (finderItem == null) {
            return;
        }
        navigate("", ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(FinderNavigationActivity.INSTANCE.createIntent(this.context, finderItem)).withAnimations(new SlidingFromRightAnimation())).build());
    }

    private final void observeLiveData() {
        getDetailMapViewModel().getDetailMapFragment().observe(this, new FinderDetailMapActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.facilityui.activities.FinderDetailMapActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderDetailMapActivity.observeLiveData$lambda$1(this.f$0, (DetailMapFragment) obj);
            }
        }));
        getDetailMapViewModel().getNeedDisplayFinderItemCardInfo().observe(this, new FinderDetailMapActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.facilityui.activities.FinderDetailMapActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderDetailMapActivity.observeLiveData$lambda$2(this.f$0, (CardInfoModel) obj);
            }
        }));
        getDetailMapViewModel().getIsNeedDisplayTodayPlanTag().observe(this, new FinderDetailMapActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.facilityui.activities.FinderDetailMapActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderDetailMapActivity.observeLiveData$lambda$3(this.f$0, (FinderItem) obj);
            }
        }));
        getDetailMapViewModel().getShowTimeAndStatusInfo().observe(this, new FinderDetailMapActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.facilityui.activities.FinderDetailMapActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderDetailMapActivity.observeLiveData$lambda$4(this.f$0, (ShowTimeAndStatusInfo) obj);
            }
        }));
        getDetailMapViewModel().getIsShowCollectView().observe(this, new FinderDetailMapActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.facilityui.activities.FinderDetailMapActivity$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderDetailMapActivity.observeLiveData$lambda$5(this.f$0, (Boolean) obj);
            }
        }));
        getDetailMapViewModel().getSetCollectTips().observe(this, new FinderDetailMapActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.facilityui.activities.FinderDetailMapActivity$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderDetailMapActivity.observeLiveData$lambda$6(this.f$0, (String) obj);
            }
        }));
        getDetailMapViewModel().getSetCollectImageStatus().observe(this, new FinderDetailMapActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.facilityui.activities.FinderDetailMapActivity$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderDetailMapActivity.observeLiveData$lambda$7(this.f$0, (CollectImageStatus) obj);
            }
        }));
        getDetailMapViewModel().getShowGeneralServiceErrorBanner().observe(this, new FinderDetailMapActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.facilityui.activities.FinderDetailMapActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderDetailMapActivity.observeLiveData$lambda$8(this.f$0, (Unit) obj);
            }
        }));
        getDetailMapViewModel().getShowCollectStatusToastBanner().observe(this, new FinderDetailMapActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.facilityui.activities.FinderDetailMapActivity$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderDetailMapActivity.observeLiveData$lambda$9(this.f$0, (CollectStatusToastBanner) obj);
            }
        }));
        getFinderShareViewModel().getUserLocationRefreshEvent().observe(this, new FinderDetailMapActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.facilityui.activities.FinderDetailMapActivity$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderDetailMapActivity.observeLiveData$lambda$11(this.f$0, (Unit) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$1(FinderDetailMapActivity finderDetailMapActivity, DetailMapFragment detailMapFragment) {
        finderDetailMapActivity.initDetailMapFragment(detailMapFragment);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$11(FinderDetailMapActivity finderDetailMapActivity, Unit unit) {
        FinderItem finderItem = finderDetailMapActivity.currentSelectedFinderItem;
        if (finderItem != null) {
            FragmentFacilityMapDetailBinding fragmentFacilityMapDetailBinding = finderDetailMapActivity.viewBinding;
            if (fragmentFacilityMapDetailBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentFacilityMapDetailBinding = null;
            }
            FinderDetailMapView finderDetailMapView = fragmentFacilityMapDetailBinding.detailMapView;
            String locationString = finderDetailMapActivity.getFacilityLocationRule().getLocationString(finderItem);
            Intrinsics.checkNotNullExpressionValue(locationString, "getLocationString(...)");
            finderDetailMapView.setNavigateTextView(finderItem, locationString);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$2(FinderDetailMapActivity finderDetailMapActivity, CardInfoModel cardInfoModel) {
        if ((cardInfoModel != null ? cardInfoModel.getFinderItem() : null) == null) {
            return Unit.INSTANCE;
        }
        finderDetailMapActivity.currentSelectedFinderItem = cardInfoModel.getFinderItem();
        if (WhenMappings.$EnumSwitchMapping$0[cardInfoModel.getCardViewState().ordinal()] == 1) {
            finderDetailMapActivity.hintBottomCardInfoView();
        } else {
            FinderItem finderItem = finderDetailMapActivity.currentSelectedFinderItem;
            Intrinsics.checkNotNull(finderItem);
            finderDetailMapActivity.initCardInfoView(finderItem, cardInfoModel.getAncestorFinderItem(), cardInfoModel.getFacilityFacet(), CardViewState.DSP_CARD_VIEW == cardInfoModel.getCardViewState());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$3(FinderDetailMapActivity finderDetailMapActivity, FinderItem finderItem) {
        ACPUtils acpUtils = finderDetailMapActivity.getAcpUtils();
        FragmentFacilityMapDetailBinding fragmentFacilityMapDetailBinding = finderDetailMapActivity.viewBinding;
        if (fragmentFacilityMapDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFacilityMapDetailBinding = null;
        }
        PropertyUtil.displayPlanTagView(acpUtils, fragmentFacilityMapDetailBinding.detailMapView.getPlanTagView(), finderItem, finderDetailMapActivity.authenticationManager.isUserAuthenticated());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$4(FinderDetailMapActivity finderDetailMapActivity, ShowTimeAndStatusInfo showTimeAndStatusInfo) {
        FragmentFacilityMapDetailBinding fragmentFacilityMapDetailBinding = finderDetailMapActivity.viewBinding;
        if (fragmentFacilityMapDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFacilityMapDetailBinding = null;
        }
        fragmentFacilityMapDetailBinding.detailMapView.setShowTimeAndStatusInfo(showTimeAndStatusInfo.getShowTimes(), showTimeAndStatusInfo.getStatusString(), showTimeAndStatusInfo.getFacilityStatusRule(), showTimeAndStatusInfo.getFinderItem(), showTimeAndStatusInfo.getWaitTimes(), showTimeAndStatusInfo.getSchedules());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$5(FinderDetailMapActivity finderDetailMapActivity, Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        FragmentFacilityMapDetailBinding fragmentFacilityMapDetailBinding = null;
        FragmentFacilityMapDetailBinding fragmentFacilityMapDetailBinding2 = finderDetailMapActivity.viewBinding;
        if (zBooleanValue) {
            if (fragmentFacilityMapDetailBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                fragmentFacilityMapDetailBinding = fragmentFacilityMapDetailBinding2;
            }
            fragmentFacilityMapDetailBinding.detailMapView.showCollectView();
        } else {
            if (fragmentFacilityMapDetailBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                fragmentFacilityMapDetailBinding = fragmentFacilityMapDetailBinding2;
            }
            fragmentFacilityMapDetailBinding.detailMapView.hideCollectView();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$6(FinderDetailMapActivity finderDetailMapActivity, String str) {
        FragmentFacilityMapDetailBinding fragmentFacilityMapDetailBinding = finderDetailMapActivity.viewBinding;
        if (fragmentFacilityMapDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFacilityMapDetailBinding = null;
        }
        fragmentFacilityMapDetailBinding.detailMapView.refreshCollectTips(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$7(FinderDetailMapActivity finderDetailMapActivity, CollectImageStatus collectImageStatus) {
        FragmentFacilityMapDetailBinding fragmentFacilityMapDetailBinding = finderDetailMapActivity.viewBinding;
        if (fragmentFacilityMapDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFacilityMapDetailBinding = null;
        }
        fragmentFacilityMapDetailBinding.detailMapView.refreshCollectView(collectImageStatus.isCollect(), collectImageStatus.isPlayAnimation(), collectImageStatus.getCollectTip(), collectImageStatus.getUnCollectTip());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$8(FinderDetailMapActivity finderDetailMapActivity, Unit unit) {
        finderDetailMapActivity.showGeneralServiceErrorBanner();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$9(FinderDetailMapActivity finderDetailMapActivity, CollectStatusToastBanner collectStatusToastBanner) {
        finderDetailMapActivity.showCollectStatusToastBanner(collectStatusToastBanner.getMessage(), collectStatusToastBanner.getConfirmContent(), collectStatusToastBanner.getBannerType());
        return Unit.INSTANCE;
    }

    private final boolean shouldShowLocalImage(FacilityType type) {
        return type.getTitle() == R.string.facility_type_shopping || type.getTitle() == R.string.facility_type_dining;
    }

    private final void showCollectStatusToastBanner(String message, String confirmContent, MulanBanner.BannerType bannerType) {
        MulanBanner.from(message, this).setBannerType(bannerType).withSingleLayout().withConfirmContent(confirmContent).setAutoCancelTime(3000).addConfirmListener(new MulanBannerFragment.ConfirmListener() { // from class: com.disney.wdpro.facilityui.activities.FinderDetailMapActivity$$ExternalSyntheticLambda15
            @Override // com.disney.wdpro.support.dialog.MulanBannerFragment.ConfirmListener
            public final void onConfirm() {
                this.f$0.navigateToMyFavouritePage();
            }
        }).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showGeneralServiceErrorBanner() {
        if (FinderUtils.INSTANCE.isNetworkNotConnected(this)) {
            showNetworkErrorBanner();
        } else {
            MulanBanner.from(getString(R.string.general_service_error_binner_content), this).withTitle(getString(R.string.general_service_error_binner_title)).setBannerType(MulanBanner.BannerType.WARNING).addListener(new MulanBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.facilityui.activities.FinderDetailMapActivity$$ExternalSyntheticLambda0
                @Override // com.disney.wdpro.support.dialog.MulanBannerFragment.ErrorBannerListener
                public final void onErrorBannerDismiss(String str) {
                    FinderDetailMapActivity.showGeneralServiceErrorBanner$lambda$21(str);
                }
            }).cancelable().setHierarchy(MulanBanner.Hierarchy.SERVICE_ERROR).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showGeneralServiceErrorBanner$lambda$21(String str) {
    }

    private final void showNetworkErrorBanner() {
        MulanBanner.fromNetworkError(this).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void startAnim(View cardView, boolean isPopupView) {
        if (cardView != null) {
            cardView.startAnimation(AnimationUtils.loadAnimation(this, isPopupView ? com.disney.wdpro.support.R.anim.slide_in : com.disney.wdpro.support.R.anim.slide_out));
        }
        if (cardView != null) {
            cardView.setVisibility(isPopupView ? 0 : 8);
        }
        if (isPopupView) {
            this.lastCardView = cardView;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facilityui.views.FinderDetailMapView.SubViewClickListener
    public void collectClick() {
        if (FinderUtils.INSTANCE.isNetworkNotConnected(this)) {
            showNetworkErrorBanner();
        } else if (this.authenticationManager.isUserAuthenticated()) {
            getDetailMapViewModel().executeCollectAction();
        } else {
            getDetailMapViewModel().setRestartCallCollectService(true);
            navigateToLoginActivity();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super/*android.app.Activity*/.dispatchTouchEvent(motionEvent);
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final FinderDetailMapViewModel getDetailMapViewModel() {
        FinderDetailMapViewModel finderDetailMapViewModel = this.detailMapViewModel;
        if (finderDetailMapViewModel != null) {
            return finderDetailMapViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("detailMapViewModel");
        return null;
    }

    public final FacetCategoryConfig getFacetCategoryConfig() {
        FacetCategoryConfig facetCategoryConfig = this.facetCategoryConfig;
        if (facetCategoryConfig != null) {
            return facetCategoryConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facetCategoryConfig");
        return null;
    }

    public final FacilityDAO getFacilityDAO() {
        FacilityDAO facilityDAO = this.facilityDAO;
        if (facilityDAO != null) {
            return facilityDAO;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityDAO");
        return null;
    }

    public final FacilityLocationRule getFacilityLocationRule() {
        FacilityLocationRule facilityLocationRule = this.facilityLocationRule;
        if (facilityLocationRule != null) {
            return facilityLocationRule;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityLocationRule");
        return null;
    }

    public final FinderShareViewModel getFinderShareViewModel() {
        FinderShareViewModel finderShareViewModel = this.finderShareViewModel;
        if (finderShareViewModel != null) {
            return finderShareViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("finderShareViewModel");
        return null;
    }

    public final FacilityNavigationEntriesProvider getNavigatorProvider() {
        FacilityNavigationEntriesProvider facilityNavigationEntriesProvider = this.navigatorProvider;
        if (facilityNavigationEntriesProvider != null) {
            return facilityNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigatorProvider");
        return null;
    }

    @Override // com.disney.wdpro.facilityui.fragments.DetailMapFragment.DetailMapCallbackListener
    public void markerOnClickListener(FinderClusterItem item) {
        startAnim(this.lastCardView, false);
        getDetailMapViewModel().initCurrentSelectedFinderItem(true, item != null ? item.getFacility() : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facilityui.views.FinderDetailMapView.SubViewClickListener
    public void navigateClick() {
        getDetailMapViewModel().navigationClickTrackEvent();
        if (FinderUtils.INSTANCE.hasPermission(this, "android.permission.ACCESS_FINE_LOCATION")) {
            navigateToNavigationActivity();
        } else {
            FinderPopupShowUtil.showLocationPermissionMulanDialog$default(FinderPopupShowUtil.INSTANCE, this, null, null, null, new Function0() { // from class: com.disney.wdpro.facilityui.activities.FinderDetailMapActivity$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: invoke */
                public final Object mo3339invoke() {
                    return FinderDetailMapActivity.navigateClick$lambda$18(this.f$0);
                }
            }, 14, null);
        }
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(FinderDetailMapActivity.class, this, savedInstanceState, 20);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i);
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.disney.wdpro.facilityui.fragments.DetailMapFragment.DetailMapCallbackListener
    public void onMapClicked(LatitudeLongitude pointClicked) {
        View view = this.lastCardView;
        if (view == null || view.getVisibility() != 0) {
            return;
        }
        startAnim(this.lastCardView, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super/*android.app.Activity*/.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setDetailMapViewModel(FinderDetailMapViewModel finderDetailMapViewModel) {
        Intrinsics.checkNotNullParameter(finderDetailMapViewModel, "<set-?>");
        this.detailMapViewModel = finderDetailMapViewModel;
    }

    public final void setFacetCategoryConfig(FacetCategoryConfig facetCategoryConfig) {
        Intrinsics.checkNotNullParameter(facetCategoryConfig, "<set-?>");
        this.facetCategoryConfig = facetCategoryConfig;
    }

    public final void setFacilityDAO(FacilityDAO facilityDAO) {
        Intrinsics.checkNotNullParameter(facilityDAO, "<set-?>");
        this.facilityDAO = facilityDAO;
    }

    public final void setFacilityLocationRule(FacilityLocationRule facilityLocationRule) {
        Intrinsics.checkNotNullParameter(facilityLocationRule, "<set-?>");
        this.facilityLocationRule = facilityLocationRule;
    }

    public final void setFinderShareViewModel(FinderShareViewModel finderShareViewModel) {
        Intrinsics.checkNotNullParameter(finderShareViewModel, "<set-?>");
        this.finderShareViewModel = finderShareViewModel;
    }

    public final void setNavigatorProvider(FacilityNavigationEntriesProvider facilityNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(facilityNavigationEntriesProvider, "<set-?>");
        this.navigatorProvider = facilityNavigationEntriesProvider;
    }
}
