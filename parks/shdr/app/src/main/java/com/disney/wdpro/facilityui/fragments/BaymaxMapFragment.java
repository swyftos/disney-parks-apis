package com.disney.wdpro.facilityui.fragments;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.utils.DistanceUtil;
import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.wdpro.commons.navigation.BackPressHandler;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.commons.utils.LatitudeLongitude;
import com.disney.wdpro.commons.utils.LatitudeLongitudeBounds;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.dto.FacilityCategoryDTO;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FinderListAdapter;
import com.disney.wdpro.facilityui.adapters.FinderListViewHolder;
import com.disney.wdpro.facilityui.adapters.FinderMapAdapter;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.maps.DisneyMapFragment;
import com.disney.wdpro.facilityui.maps.FinderInfoWindowDialogFragment;
import com.disney.wdpro.facilityui.maps.MapBottomDetailDialogFragment;
import com.disney.wdpro.facilityui.maps.pins.DisneyMarker;
import com.disney.wdpro.facilityui.maps.pins.OnFinderClusterItemSelectedListener;
import com.disney.wdpro.facilityui.maps.pins.baidu.BaiduFinderClusterItem;
import com.disney.wdpro.facilityui.maps.provider.BaseMapProvider;
import com.disney.wdpro.facilityui.maps.provider.LocationChangeListener;
import com.disney.wdpro.facilityui.maps.provider.MapChangeListener;
import com.disney.wdpro.facilityui.maps.provider.MapProvider;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.PinStackDialogData;
import com.disney.wdpro.facilityui.util.DistancesUtils;
import com.disney.wdpro.facilityui.util.FacilityConstantsKt;
import com.disney.wdpro.facilityui.util.FinderPopupShowUtil;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.util.MapTypeEnum;
import com.disney.wdpro.facilityui.viewmodels.FinderShareViewModel;
import com.disney.wdpro.facilityui.viewmodels.FinderViewModel;
import com.disney.wdpro.support.bottombar.BottomBarViewModel;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u0000 \u0096\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0096\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010`\u001a\u00020a2\u0006\u0010b\u001a\u00020cH\u0016J\u0012\u0010d\u001a\u00020a2\b\u0010e\u001a\u0004\u0018\u00010fH\u0016J\u001a\u0010g\u001a\u00020a2\u0006\u0010h\u001a\u00020i2\b\u0010e\u001a\u0004\u0018\u00010fH\u0016J\u0010\u0010j\u001a\u00020a2\u0006\u0010k\u001a\u000209H\u0016J\u0006\u0010l\u001a\u00020aJ\b\u0010m\u001a\u00020aH\u0016J\b\u0010n\u001a\u00020aH\u0016J\b\u0010o\u001a\u00020aH\u0016J\b\u0010p\u001a\u00020aH\u0002J \u0010q\u001a\u00020a2\u0006\u0010r\u001a\u00020s2\u0006\u0010t\u001a\u0002092\u0006\u00100\u001a\u000201H\u0002J\b\u0010u\u001a\u00020aH\u0002J\b\u0010v\u001a\u00020aH\u0002J\u0016\u0010w\u001a\u00020a2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020E0DH\u0016J\b\u0010x\u001a\u00020aH\u0002J\u0010\u0010y\u001a\u00020a2\u0006\u0010z\u001a\u00020{H\u0002J4\u0010|\u001a\u00020a2*\u0010}\u001a&\u0012\f\u0012\n\u0012\u0004\u0012\u00020E\u0018\u00010\u007f\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020E\u0018\u00010K\u0018\u00010~H\u0002J$\u0010\u0080\u0001\u001a\u00020a2\u0019\u0010\u0081\u0001\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0D\u0012\u0004\u0012\u0002090~H\u0002J\u0013\u0010\u0082\u0001\u001a\u00020a2\b\u0010\u0083\u0001\u001a\u00030\u0084\u0001H\u0002J\u0014\u0010\u0085\u0001\u001a\u0004\u0018\u00010i2\u0007\u0010\u0086\u0001\u001a\u000203H\u0002J\t\u0010\u0087\u0001\u001a\u00020aH\u0002J\t\u0010\u0088\u0001\u001a\u00020aH\u0002J\u0010\u0010\u0089\u0001\u001a\u00020a2\u0007\u0010\u008a\u0001\u001a\u000209J\t\u0010\u008b\u0001\u001a\u000209H\u0002J\t\u0010\u008c\u0001\u001a\u00020aH\u0002J\u0007\u0010\u008d\u0001\u001a\u00020aJ\t\u0010\u008e\u0001\u001a\u000209H\u0016J\t\u0010\u008f\u0001\u001a\u00020aH\u0016J\u0013\u0010\u0090\u0001\u001a\u00020a2\b\u0010\u0091\u0001\u001a\u00030\u0092\u0001H\u0016J\t\u0010\u0093\u0001\u001a\u000209H\u0016J\u0012\u0010\u0094\u0001\u001a\u00020a2\u0007\u0010\u0095\u0001\u001a\u00020EH\u0016R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010$\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001e\u0010*\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010:\u001a\u00020;X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u000e\u0010@\u001a\u00020AX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u000209X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010C\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010DX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR(\u0010J\u001a\u0010\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020E\u0018\u00010KX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR(\u0010Q\u001a\u0010\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020E\u0018\u00010RX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u000e\u0010X\u001a\u000209X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u000209X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010Z\u001a\u0010\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020\\\u0018\u00010[X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u000209X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020_X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0097\u0001"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/BaymaxMapFragment;", "Lcom/disney/wdpro/facilityui/maps/DisneyMapFragment;", "Lcom/disney/wdpro/commons/navigation/BackPressHandler;", "Lcom/disney/wdpro/facilityui/maps/MapBottomDetailDialogFragment$MapBottomDetailDialogListener;", "<init>", "()V", "facilityLocationRule", "Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;", "getFacilityLocationRule", "()Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;", "setFacilityLocationRule", "(Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;)V", "facilityStatusRule", "Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;", "getFacilityStatusRule", "()Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;", "setFacilityStatusRule", "(Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;)V", "facilityConfig", "Lcom/disney/wdpro/facilityui/fragments/FacilityConfig;", "getFacilityConfig", "()Lcom/disney/wdpro/facilityui/fragments/FacilityConfig;", "setFacilityConfig", "(Lcom/disney/wdpro/facilityui/fragments/FacilityConfig;)V", "facilityDao", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "getFacilityDao", "()Lcom/disney/wdpro/facility/dao/FacilityDAO;", "setFacilityDao", "(Lcom/disney/wdpro/facility/dao/FacilityDAO;)V", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "getFacilityUIManager", "()Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "setFacilityUIManager", "(Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;)V", "geoLocationUtil", "Lcom/disney/shdr/geo_location/GeoLocationUtil;", "getGeoLocationUtil", "()Lcom/disney/shdr/geo_location/GeoLocationUtil;", "setGeoLocationUtil", "(Lcom/disney/shdr/geo_location/GeoLocationUtil;)V", "finderShareViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/FinderShareViewModel;", "getFinderShareViewModel", "()Lcom/disney/wdpro/facilityui/viewmodels/FinderShareViewModel;", "setFinderShareViewModel", "(Lcom/disney/wdpro/facilityui/viewmodels/FinderShareViewModel;)V", "navigator", "Lcom/disney/wdpro/commons/navigation/NavigationExecutor;", "mLastSelectedMarker", "Lcom/disney/wdpro/facilityui/maps/pins/DisneyMarker;", "infoWindowViewHolder", "Lcom/disney/wdpro/facilityui/adapters/FinderListViewHolder;", "infoWindowAdapter", "Lcom/disney/wdpro/facilityui/adapters/FinderMapAdapter;", "showBounds", "", "mapViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/FinderViewModel;", "getMapViewModel", "()Lcom/disney/wdpro/facilityui/viewmodels/FinderViewModel;", "setMapViewModel", "(Lcom/disney/wdpro/facilityui/viewmodels/FinderViewModel;)V", "bottomBarViewModel", "Lcom/disney/wdpro/support/bottombar/BottomBarViewModel;", BaymaxMapFragment.ARG_OBSERVE_USER_INTERACTIONS, "facilities", "", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "getFacilities", "()Ljava/util/List;", "setFacilities", "(Ljava/util/List;)V", FinderInfoWindowDialogFragment.ANCESTORS, "Lcom/google/common/collect/ImmutableMap;", "", "getAncestors", "()Lcom/google/common/collect/ImmutableMap;", "setAncestors", "(Lcom/google/common/collect/ImmutableMap;)V", "groupedFacilities", "Lcom/google/common/collect/ImmutableListMultimap;", "Lcom/disney/wdpro/commons/utils/LatitudeLongitude;", "getGroupedFacilities", "()Lcom/google/common/collect/ImmutableListMultimap;", "setGroupedFacilities", "(Lcom/google/common/collect/ImmutableListMultimap;)V", "lastOnPropertyStatus", "shouldRestoreDialog", FinderInfoWindowDialogFragment.FACILITY_FACETS, "Lcom/google/common/collect/ArrayListMultimap;", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "firstLoad", "lastUserLatLng", "Lcom/baidu/mapapi/model/LatLng;", "onAttach", "", "context", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "Landroid/view/View;", "onHiddenChanged", "hidden", "hiddenBottomCard", "onDestroyView", "onDetach", "onResume", "observeLiveData", "showNewMapBottomDetailDialog", "pinStackDialogData", "Lcom/disney/wdpro/facilityui/model/PinStackDialogData;", "canNavigateToDetails", "findMe", "updateWaitTime", "refreshBounds", "initializeUIComponents", "userLocationChange", "location", "Landroid/location/Location;", "updateClusterUI", "clusterData", "Lkotlin/Pair;", "", "updateBoundsUI", "boundsData", "updateSchedulesUI", "scheduleEvent", "Lcom/disney/wdpro/facilityui/event/SchedulesEvent;", "getInfoWindow", "marker", "unbindLocationChangeListener", "setupMap", "onGuestOnProperty", "isOnProperty", "isLocationPermissionGranted", "setMapPadding", "refreshPinSelectedStatus", "onBackPressed", "dismiss", "show", UIProperty.height, "", "isFromDCSMap", "onNavigateToDetails", "finderItem", "Companion", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BaymaxMapFragment extends DisneyMapFragment implements BackPressHandler, MapBottomDetailDialogFragment.MapBottomDetailDialogListener {
    private static final String ARG_FOLLOW_ME = "followMe";
    private static final String ARG_MAP_PEEK = "mapPeek";
    private static final String ARG_OBSERVE_USER_INTERACTIONS = "observeUserInteractions";
    private static final String ARG_REQUEST_LOCATION_PERMISSIONS = "requestLocationPermissions";
    private static final String ARG_SHOW_LOCATE_ME_BUTTON = "showLocateMeButton";
    private static final String ARG_SHOW_PROPERTY_BOUNDS = "showPropertyBounds";
    private static final String ARG_ZOOM_LOCATION_FILTER = "zoomWithLocationFilter";
    private static final String BOUNDS_ARGS = "boundsArgs";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final boolean DEFAULT_SHOW_PROPERTY_BOUNDS = false;
    private ImmutableMap<String, FinderItem> ancestors;
    private BottomBarViewModel bottomBarViewModel;
    private List<? extends FinderItem> facilities;

    @Inject
    public FacilityConfig facilityConfig;

    @Inject
    public FacilityDAO facilityDao;
    private ArrayListMultimap<String, FacilityFacet> facilityFacets;

    @Inject
    public FacilityLocationRule facilityLocationRule;

    @Inject
    public FacilityStatusRule facilityStatusRule;

    @Inject
    public FacilityUIManager facilityUIManager;

    @Inject
    public FinderShareViewModel finderShareViewModel;

    @Inject
    public GeoLocationUtil geoLocationUtil;
    private ImmutableListMultimap<LatitudeLongitude, FinderItem> groupedFacilities;
    private FinderMapAdapter infoWindowAdapter;
    private FinderListViewHolder infoWindowViewHolder;
    private boolean lastOnPropertyStatus;
    private DisneyMarker mLastSelectedMarker;
    protected FinderViewModel mapViewModel;
    private NavigationExecutor navigator;
    private boolean shouldRestoreDialog;
    private boolean showBounds;
    private boolean observeUserInteractions = true;
    private boolean firstLoad = true;
    private LatLng lastUserLatLng = new LatLng(TangramUtils.DEFAULT_ZERO_MARGIN, TangramUtils.DEFAULT_ZERO_MARGIN);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/BaymaxMapFragment$Companion;", "", "<init>", "()V", "ARG_SHOW_PROPERTY_BOUNDS", "", "ARG_SHOW_LOCATE_ME_BUTTON", "ARG_FOLLOW_ME", "ARG_ZOOM_LOCATION_FILTER", "ARG_MAP_PEEK", "ARG_REQUEST_LOCATION_PERMISSIONS", "ARG_OBSERVE_USER_INTERACTIONS", "BOUNDS_ARGS", "DEFAULT_SHOW_PROPERTY_BOUNDS", "", "newInstance", "Lcom/disney/wdpro/facilityui/fragments/BaymaxMapFragment;", BaymaxMapFragment.ARG_SHOW_PROPERTY_BOUNDS, "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ BaymaxMapFragment newInstance$default(Companion companion, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return companion.newInstance(z);
        }

        public final BaymaxMapFragment newInstance(boolean showPropertyBounds) {
            Bundle bundle = new Bundle();
            bundle.putBoolean(BaymaxMapFragment.BOUNDS_ARGS, showPropertyBounds);
            BaymaxMapFragment baymaxMapFragment = new BaymaxMapFragment();
            baymaxMapFragment.setArguments(bundle);
            return baymaxMapFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void findMe() {
        if (!isLocationPermissionGranted()) {
            FinderPopupShowUtil finderPopupShowUtil = FinderPopupShowUtil.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            FinderPopupShowUtil.showLocationPermissionMulanDialog$default(finderPopupShowUtil, contextRequireContext, null, null, null, null, 30, null);
            return;
        }
        if (getGeoLocationUtil().isInParkBounds(requireContext())) {
            getMapProvider().centerOnUserLocation();
            return;
        }
        FinderPopupShowUtil finderPopupShowUtil2 = FinderPopupShowUtil.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        finderPopupShowUtil2.notInParkToast(fragmentActivityRequireActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getInfoWindow(DisneyMarker marker) {
        if (getActivity() != null && getMapViewModel().getSelectedItem() != null) {
            if (getMapViewModel().shouldShowPinStackDialog()) {
                getMapProvider().getMapView().post(new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxMapFragment$$ExternalSyntheticLambda12
                    @Override // java.lang.Runnable
                    public final void run() {
                        BaymaxMapFragment.getInfoWindow$lambda$18(this.f$0);
                    }
                });
                return null;
            }
            this.mLastSelectedMarker = marker;
            if (this.infoWindowViewHolder == null) {
                FinderMapAdapter finderMapAdapter = this.infoWindowAdapter;
                if (finderMapAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("infoWindowAdapter");
                    finderMapAdapter = null;
                }
                RecyclerView.ViewHolder viewHolderCreateViewHolder = finderMapAdapter.createViewHolder(getMapProvider().getMapView(), 0);
                Intrinsics.checkNotNullExpressionValue(viewHolderCreateViewHolder, "createViewHolder(...)");
                if (viewHolderCreateViewHolder instanceof FinderListViewHolder) {
                    this.infoWindowViewHolder = (FinderListViewHolder) viewHolderCreateViewHolder;
                }
            }
            WaitTimesEvent waitTimesEvent = (WaitTimesEvent) getMapViewModel().waitTimeData().getValue();
            if (waitTimesEvent != null) {
                FinderMapAdapter finderMapAdapter2 = this.infoWindowAdapter;
                if (finderMapAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("infoWindowAdapter");
                    finderMapAdapter2 = null;
                }
                finderMapAdapter2.setWaitTimes(waitTimesEvent);
            }
            SchedulesEvent schedulesEvent = (SchedulesEvent) getMapViewModel().scheduleData().getValue();
            if (schedulesEvent != null) {
                FinderMapAdapter finderMapAdapter3 = this.infoWindowAdapter;
                if (finderMapAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("infoWindowAdapter");
                    finderMapAdapter3 = null;
                }
                finderMapAdapter3.setSchedules(schedulesEvent);
            }
            ArrayListMultimap<String, FacilityFacet> arrayListMultimap = (ArrayListMultimap) getMapViewModel().facetsData().getValue();
            if (arrayListMultimap != null) {
                FinderMapAdapter finderMapAdapter4 = this.infoWindowAdapter;
                if (finderMapAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("infoWindowAdapter");
                    finderMapAdapter4 = null;
                }
                finderMapAdapter4.facets = arrayListMultimap;
            }
            FinderMapAdapter finderMapAdapter5 = this.infoWindowAdapter;
            if (finderMapAdapter5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("infoWindowAdapter");
                finderMapAdapter5 = null;
            }
            finderMapAdapter5.showLocationOnMaker(true);
            FinderListViewHolder finderListViewHolder = this.infoWindowViewHolder;
            if (finderListViewHolder != null) {
                FinderMapAdapter finderMapAdapter6 = this.infoWindowAdapter;
                if (finderMapAdapter6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("infoWindowAdapter");
                    finderMapAdapter6 = null;
                }
                finderMapAdapter6.bindViewHolder(finderListViewHolder, 0);
            }
            BaseMapProvider mapProvider = getMapProvider();
            FinderListViewHolder finderListViewHolder2 = this.infoWindowViewHolder;
            mapProvider.setMarkerWithInfoWindow(marker, finderListViewHolder2 != null ? finderListViewHolder2.itemView : null);
            FinderListViewHolder finderListViewHolder3 = this.infoWindowViewHolder;
            if (finderListViewHolder3 != null) {
                return finderListViewHolder3.itemView;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getInfoWindow$lambda$18(BaymaxMapFragment baymaxMapFragment) {
        baymaxMapFragment.getMapViewModel().showPinStackDialog();
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(baymaxMapFragment), null, null, new BaymaxMapFragment$getInfoWindow$1$1(baymaxMapFragment, null), 3, null);
    }

    private final void initializeUIComponents() {
        setupMap();
        FinderMapAdapter finderMapAdapter = new FinderMapAdapter(getContext(), getFacilityLocationRule(), getFacilityStatusRule(), getFacilityConfig(), getFacilityDao(), getFacilityUIManager(), this.authenticationManager, getAcpUtils());
        this.infoWindowAdapter = finderMapAdapter;
        finderMapAdapter.setImageDownloadListener(new FinderListAdapter.ImageDownloadListener() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxMapFragment$$ExternalSyntheticLambda13
            @Override // com.disney.wdpro.facilityui.adapters.FinderListAdapter.ImageDownloadListener
            public final void onImageDownloaded(int i, boolean z) {
                BaymaxMapFragment.initializeUIComponents$lambda$15(this.f$0, i, z);
            }
        });
        getMapProvider().setLocationChangeListener(new LocationChangeListener() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxMapFragment$$ExternalSyntheticLambda14
            @Override // com.disney.wdpro.facilityui.maps.provider.LocationChangeListener
            public final void onLocationChange(Location location) {
                BaymaxMapFragment.initializeUIComponents$lambda$16(this.f$0, location);
            }
        });
        getMapProvider().setMapChangeListener(new MapChangeListener() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxMapFragment$$ExternalSyntheticLambda15
            @Override // com.disney.wdpro.facilityui.maps.provider.MapChangeListener
            public final void onMapStatusChangeFinish(MapStatus mapStatus) {
                BaymaxMapFragment.initializeUIComponents$lambda$17(this.f$0, mapStatus);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeUIComponents$lambda$15(BaymaxMapFragment baymaxMapFragment, int i, boolean z) {
        DisneyMarker disneyMarker;
        DisneyMarker disneyMarker2 = baymaxMapFragment.mLastSelectedMarker;
        if (disneyMarker2 == null || !disneyMarker2.isInfoWindowShown() || (disneyMarker = baymaxMapFragment.mLastSelectedMarker) == null) {
            return;
        }
        disneyMarker.showInfoWindow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeUIComponents$lambda$16(BaymaxMapFragment baymaxMapFragment, Location location) {
        Intrinsics.checkNotNull(location);
        baymaxMapFragment.userLocationChange(location);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeUIComponents$lambda$17(BaymaxMapFragment baymaxMapFragment, MapStatus mapStatus) {
        baymaxMapFragment.getMapViewModel().changedMapStatus();
    }

    private final boolean isLocationPermissionGranted() {
        FinderUtils finderUtils = FinderUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return finderUtils.hasPermission(contextRequireContext, "android.permission.ACCESS_FINE_LOCATION");
    }

    private final void observeLiveData() {
        manage(getMapViewModel().groupedFacilities()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxMapFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaymaxMapFragment.observeLiveData$lambda$1(this.f$0, (ImmutableListMultimap) obj);
            }
        });
        manage(getMapViewModel().boundsData()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxMapFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaymaxMapFragment.observeLiveData$lambda$3(this.f$0, (Pair) obj);
            }
        });
        manage(getMapViewModel().clusterData()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxMapFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaymaxMapFragment.observeLiveData$lambda$4(this.f$0, (Pair) obj);
            }
        });
        manage(getMapViewModel().waitTimeData()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxMapFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaymaxMapFragment.observeLiveData$lambda$6(this.f$0, (WaitTimesEvent) obj);
            }
        });
        manage(getMapViewModel().scheduleData()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxMapFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaymaxMapFragment.observeLiveData$lambda$8(this.f$0, (SchedulesEvent) obj);
            }
        });
        if (this.observeUserInteractions) {
            manage(getMapViewModel().bottomListSheetState()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxMapFragment$$ExternalSyntheticLambda5
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    BaymaxMapFragment.observeLiveData$lambda$9(this.f$0, ((Integer) obj).intValue());
                }
            });
            manage(getMapViewModel().bottomFilterSheetState()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxMapFragment$$ExternalSyntheticLambda6
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    BaymaxMapFragment.observeLiveData$lambda$10(this.f$0, ((Integer) obj).intValue());
                }
            });
            manage(getMapViewModel().pinStackDialogData()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxMapFragment$$ExternalSyntheticLambda7
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    BaymaxMapFragment.observeLiveData$lambda$12(this.f$0, (PinStackDialogData) obj);
                }
            });
            manage(getMapViewModel().locateMeClicked()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxMapFragment$$ExternalSyntheticLambda8
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    BaymaxMapFragment baymaxMapFragment = this.f$0;
                    ((Boolean) obj).booleanValue();
                    baymaxMapFragment.findMe();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$1(BaymaxMapFragment baymaxMapFragment, ImmutableListMultimap groupedFacilities) {
        Intrinsics.checkNotNullParameter(groupedFacilities, "groupedFacilities");
        if (baymaxMapFragment.getMapProvider() != null) {
            BaseMapProvider mapProvider = baymaxMapFragment.getMapProvider();
            Intrinsics.checkNotNull(mapProvider, "null cannot be cast to non-null type com.disney.wdpro.facilityui.maps.provider.BaseMapProvider");
            mapProvider.setFacilities(groupedFacilities);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$10(BaymaxMapFragment baymaxMapFragment, int i) {
        DisneyMarker disneyMarker;
        if (i != 4 || (disneyMarker = baymaxMapFragment.mLastSelectedMarker) == null) {
            return;
        }
        disneyMarker.hideInfoWindow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$12(BaymaxMapFragment baymaxMapFragment, PinStackDialogData finderWindowDialogInfo) {
        Intrinsics.checkNotNullParameter(finderWindowDialogInfo, "finderWindowDialogInfo");
        BottomBarViewModel bottomBarViewModel = baymaxMapFragment.bottomBarViewModel;
        if (bottomBarViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
            bottomBarViewModel = null;
        }
        bottomBarViewModel.hide();
        MapBottomDetailDialogFragment mapBottomDetailDialogFragment = baymaxMapFragment.getMapBottomDetailDialogFragment();
        if (mapBottomDetailDialogFragment != null) {
            mapBottomDetailDialogFragment.dismiss();
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(baymaxMapFragment), null, null, new BaymaxMapFragment$observeLiveData$8$1$1(baymaxMapFragment, finderWindowDialogInfo, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$3(BaymaxMapFragment baymaxMapFragment, Pair boundsData) {
        Intrinsics.checkNotNullParameter(boundsData, "boundsData");
        baymaxMapFragment.updateBoundsUI(boundsData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$4(BaymaxMapFragment baymaxMapFragment, Pair clusterData) {
        Intrinsics.checkNotNullParameter(clusterData, "clusterData");
        baymaxMapFragment.updateClusterUI(clusterData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$6(BaymaxMapFragment baymaxMapFragment, WaitTimesEvent waitTimesData) {
        Intrinsics.checkNotNullParameter(waitTimesData, "waitTimesData");
        baymaxMapFragment.updateWaitTime();
        MapBottomDetailDialogFragment mapBottomDetailDialogFragment = baymaxMapFragment.getMapBottomDetailDialogFragment();
        if (mapBottomDetailDialogFragment != null) {
            mapBottomDetailDialogFragment.refreshWaitTime(waitTimesData);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$8(BaymaxMapFragment baymaxMapFragment, SchedulesEvent scheduleData) {
        Intrinsics.checkNotNullParameter(scheduleData, "scheduleData");
        baymaxMapFragment.updateSchedulesUI(scheduleData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$9(BaymaxMapFragment baymaxMapFragment, int i) {
        DisneyMarker disneyMarker;
        if (i != 4 || (disneyMarker = baymaxMapFragment.mLastSelectedMarker) == null) {
            return;
        }
        disneyMarker.hideInfoWindow();
    }

    private final void setMapPadding() {
        getMapProvider().setPadding(0, 0, 0, (int) getResources().getDimension(R.dimen.maps_logo_bottom_padding));
    }

    private final void setupMap() {
        getMapProvider().setInfoWindowAdapter(new BaseMapProvider.InfoWindowAdapter() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxMapFragment.setupMap.1
            @Override // com.disney.wdpro.facilityui.maps.provider.BaseMapProvider.InfoWindowAdapter
            public View getInfoContents() {
                return null;
            }

            @Override // com.disney.wdpro.facilityui.maps.provider.BaseMapProvider.InfoWindowAdapter
            public View getInfoWindow(DisneyMarker marker) {
                Intrinsics.checkNotNullParameter(marker, "marker");
                return BaymaxMapFragment.this.getInfoWindow(marker);
            }

            @Override // com.disney.wdpro.facilityui.maps.provider.BaseMapProvider.InfoWindowAdapter
            public void onItemMarkerClick(BaiduFinderClusterItem marker) {
                BaymaxMapFragment.this.getMapProvider().onItemClick(marker);
            }
        });
        getMapProvider().setOnInfoWindowClickListener(new BaseMapProvider.OnInfoWindowClickListener() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxMapFragment$$ExternalSyntheticLambda9
            @Override // com.disney.wdpro.facilityui.maps.provider.BaseMapProvider.OnInfoWindowClickListener
            public final void onInfoWindowClick(DisneyMarker disneyMarker) {
                BaymaxMapFragment.setupMap$lambda$23(this.f$0, disneyMarker);
            }
        });
        setMapPadding();
        if (this.showBounds) {
            LatitudeLongitudeBounds destinationPropertyBounds = getMapConfiguration().getDestinationPropertyBounds();
            Intrinsics.checkNotNullExpressionValue(destinationPropertyBounds, "getDestinationPropertyBounds(...)");
            displayBounds(destinationPropertyBounds);
        }
        if (getMapProvider() != null) {
            getMapProvider().setOnFacilitySelectedListener(new OnFinderClusterItemSelectedListener() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxMapFragment$$ExternalSyntheticLambda10
                @Override // com.disney.wdpro.facilityui.maps.pins.OnFinderClusterItemSelectedListener
                public final void onFinderClusterItemSelected(BaiduFinderClusterItem baiduFinderClusterItem) {
                    BaymaxMapFragment.setupMap$lambda$24(this.f$0, baiduFinderClusterItem);
                }
            });
        }
        getMapProvider().setOnMapClickListener(new MapProvider.OnMapClickListener() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxMapFragment$$ExternalSyntheticLambda11
            @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider.OnMapClickListener
            public final void onMapClicked(LatitudeLongitude latitudeLongitude) {
                BaymaxMapFragment.setupMap$lambda$25(this.f$0, latitudeLongitude);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupMap$lambda$23(BaymaxMapFragment baymaxMapFragment, DisneyMarker disneyMarker) {
        baymaxMapFragment.getMapViewModel().onInfoWindowSelected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupMap$lambda$24(BaymaxMapFragment baymaxMapFragment, BaiduFinderClusterItem baiduFinderClusterItem) {
        baymaxMapFragment.getMapViewModel().onFinderClusterItemSelected(baiduFinderClusterItem);
        if (baiduFinderClusterItem != null) {
            KeyboardUtil.hideKeyboard((Activity) baymaxMapFragment.requireActivity());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupMap$lambda$25(BaymaxMapFragment baymaxMapFragment, LatitudeLongitude latitudeLongitude) {
        baymaxMapFragment.getMapViewModel().mapOnClickListener();
        baymaxMapFragment.getMapViewModel().changedMapStatus();
        baymaxMapFragment.getMapViewModel().onFinderClusterItemSelected(null);
        if (baymaxMapFragment.isFromDCSMap()) {
            baymaxMapFragment.hiddenBottomCard();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showNewMapBottomDetailDialog(PinStackDialogData pinStackDialogData, boolean canNavigateToDetails, NavigationExecutor navigator) {
        FacilityCategoryDTO facilityCategoryDTO = (FacilityCategoryDTO) getMapViewModel().getCategorySelected().getValue();
        showPinStackDialog(pinStackDialogData, facilityCategoryDTO != null ? facilityCategoryDTO.getKey() : null, canNavigateToDetails, navigator);
        MapBottomDetailDialogFragment mapBottomDetailDialogFragment = getMapBottomDetailDialogFragment();
        if (mapBottomDetailDialogFragment != null) {
            mapBottomDetailDialogFragment.setOnMapBottomDetailDialogListener(this);
        }
    }

    private final void unbindLocationChangeListener() {
        getMapProvider().setLocationChangeListener(null);
    }

    private final void updateBoundsUI(Pair boundsData) {
        List<? extends FinderItem> list = (List) boundsData.getFirst();
        if (((Boolean) boundsData.getSecond()).booleanValue()) {
            refreshBounds(list);
        }
    }

    private final void updateClusterUI(Pair clusterData) {
        FinderMapAdapter finderMapAdapter = this.infoWindowAdapter;
        if (finderMapAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoWindowAdapter");
            finderMapAdapter = null;
        }
        finderMapAdapter.setFacilities(clusterData != null ? (List) clusterData.getFirst() : null, clusterData != null ? (ImmutableMap) clusterData.getSecond() : null);
    }

    private final void updateSchedulesUI(SchedulesEvent scheduleEvent) {
    }

    private final void updateWaitTime() {
        getMapProvider().reloadWaitTimes();
    }

    private final void userLocationChange(Location location) {
        if (!getGeoLocationUtil().isInParkBounds(getContext())) {
            onGuestOnProperty(false);
            return;
        }
        LatLng latLng = new LatLng(location.getLatitude(), location.getLongitude());
        if (DistancesUtils.isOutDistance(DistanceUtil.getDistance(this.lastUserLatLng, latLng))) {
            this.lastUserLatLng = latLng;
            onGuestOnProperty(true);
            FacilityCategoryDTO facilityCategoryDTO = (FacilityCategoryDTO) getMapViewModel().getCategorySelected().getValue();
            if (StringsKt.equals(FacilityConstantsKt.NEARBY, facilityCategoryDTO != null ? facilityCategoryDTO.getKey() : null, true)) {
                getFacilityUIManager().lookupNearBy();
            } else {
                getMapViewModel().distanceRefreshListener();
            }
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.MapBottomDetailDialogFragment.MapBottomDetailDialogListener
    public void dismiss() {
        getMapViewModel().onMapBottomCardHeight(0);
    }

    protected final ImmutableMap<String, FinderItem> getAncestors() {
        return this.ancestors;
    }

    @Override // com.disney.wdpro.facilityui.maps.DisneyMapFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    protected final List<FinderItem> getFacilities() {
        return this.facilities;
    }

    public final FacilityConfig getFacilityConfig() {
        FacilityConfig facilityConfig = this.facilityConfig;
        if (facilityConfig != null) {
            return facilityConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityConfig");
        return null;
    }

    public final FacilityDAO getFacilityDao() {
        FacilityDAO facilityDAO = this.facilityDao;
        if (facilityDAO != null) {
            return facilityDAO;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityDao");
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

    public final FacilityStatusRule getFacilityStatusRule() {
        FacilityStatusRule facilityStatusRule = this.facilityStatusRule;
        if (facilityStatusRule != null) {
            return facilityStatusRule;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityStatusRule");
        return null;
    }

    public final FacilityUIManager getFacilityUIManager() {
        FacilityUIManager facilityUIManager = this.facilityUIManager;
        if (facilityUIManager != null) {
            return facilityUIManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityUIManager");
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

    public final GeoLocationUtil getGeoLocationUtil() {
        GeoLocationUtil geoLocationUtil = this.geoLocationUtil;
        if (geoLocationUtil != null) {
            return geoLocationUtil;
        }
        Intrinsics.throwUninitializedPropertyAccessException("geoLocationUtil");
        return null;
    }

    protected final ImmutableListMultimap<LatitudeLongitude, FinderItem> getGroupedFacilities() {
        return this.groupedFacilities;
    }

    protected final FinderViewModel getMapViewModel() {
        FinderViewModel finderViewModel = this.mapViewModel;
        if (finderViewModel != null) {
            return finderViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
        return null;
    }

    public final void hiddenBottomCard() {
        MapBottomDetailDialogFragment mapBottomDetailDialogFragment = getMapBottomDetailDialogFragment();
        if (mapBottomDetailDialogFragment == null || !mapBottomDetailDialogFragment.isVisible()) {
            return;
        }
        this.shouldRestoreDialog = true;
        MapBottomDetailDialogFragment mapBottomDetailDialogFragment2 = getMapBottomDetailDialogFragment();
        if (mapBottomDetailDialogFragment2 != null) {
            mapBottomDetailDialogFragment2.dismiss();
        }
        getMapViewModel().setSelectedItem(null);
    }

    @Override // com.disney.wdpro.facilityui.maps.MapBottomDetailDialogFragment.MapBottomDetailDialogListener
    public boolean isFromDCSMap() {
        return false;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        ComponentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.commons.navigation.NavigationExecutor");
        this.navigator = (NavigationExecutor) activity;
    }

    @Override // com.disney.wdpro.commons.navigation.BackPressHandler
    public boolean onBackPressed() {
        DisneyMarker disneyMarker;
        DisneyMarker disneyMarker2 = this.mLastSelectedMarker;
        if (disneyMarker2 != null && disneyMarker2.isInfoWindowShown() && (disneyMarker = this.mLastSelectedMarker) != null) {
            disneyMarker.hideInfoWindow();
        }
        return false;
    }

    @Override // com.disney.wdpro.facilityui.maps.DisneyMapFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.facilityui.FacilityUIComponentProvider");
        ((FacilityUIComponentProvider) application).getFacilityUiComponent().inject(this);
        Bundle arguments = getArguments();
        this.showBounds = arguments != null ? arguments.getBoolean(BOUNDS_ARGS, false) : false;
        setMapViewModel((FinderViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(FinderViewModel.class));
        this.bottomBarViewModel = (BottomBarViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(BottomBarViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        unbindLocationChangeListener();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        this.navigator = null;
        super.onDetach();
    }

    public final void onGuestOnProperty(boolean isOnProperty) {
        getMapViewModel().setGuestOnProperty(isOnProperty);
        Float userLocationInitialZoom = getMapConfiguration().getUserLocationInitialZoom();
        if (userLocationInitialZoom != null && isOnProperty && isOnProperty != this.lastOnPropertyStatus) {
            this.lastOnPropertyStatus = isOnProperty;
            getMapProvider().centerOnUserLocation(userLocationInitialZoom.floatValue());
        } else {
            if (!this.firstLoad || getMapViewModel().getIsFromDCSMap()) {
                return;
            }
            this.firstLoad = false;
            getMapProvider().centerOnUserLocation();
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.DisneyMapFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        MapBottomDetailDialogFragment mapBottomDetailDialogFragment;
        super.onHiddenChanged(hidden);
        if (hidden && (mapBottomDetailDialogFragment = getMapBottomDetailDialogFragment()) != null && mapBottomDetailDialogFragment.isVisible()) {
            this.shouldRestoreDialog = true;
            MapBottomDetailDialogFragment mapBottomDetailDialogFragment2 = getMapBottomDetailDialogFragment();
            if (mapBottomDetailDialogFragment2 != null) {
                mapBottomDetailDialogFragment2.dismiss();
                return;
            }
            return;
        }
        if (hidden || !this.shouldRestoreDialog) {
            this.shouldRestoreDialog = false;
            return;
        }
        MapBottomDetailDialogFragment mapBottomDetailDialogFragment3 = getMapBottomDetailDialogFragment();
        if (mapBottomDetailDialogFragment3 != null) {
            mapBottomDetailDialogFragment3.show(requireFragmentManager(), "dialog");
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.MapBottomDetailDialogFragment.MapBottomDetailDialogListener
    public void onNavigateToDetails(FinderItem finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
    }

    @Override // com.disney.wdpro.facilityui.maps.DisneyMapFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getParadeRouteViewModel().onMapTypeEnumChange(MapTypeEnum.MAIN);
        getParadeRouteViewModel().onDisplayParadeRoutes();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initializeUIComponents();
        observeLiveData();
    }

    public void refreshBounds(List<? extends FinderItem> facilities) {
        Intrinsics.checkNotNullParameter(facilities, "facilities");
        if (CollectionsUtils.isNullOrEmpty(facilities)) {
            return;
        }
        if (facilities.size() == 1) {
            FinderItem next = facilities.iterator().next();
            if (next.getLatitude() == TangramUtils.DEFAULT_ZERO_MARGIN || next.getLongitude() == TangramUtils.DEFAULT_ZERO_MARGIN) {
                return;
            }
            getMapProvider().moveCamera(new LatitudeLongitude(next.getLatitude(), next.getLongitude()), getMapConfiguration().getDefZoom());
            return;
        }
        LatitudeLongitudeBounds.Builder builder = new LatitudeLongitudeBounds.Builder();
        for (FinderItem finderItem : facilities) {
            if (finderItem.getLatitude() != TangramUtils.DEFAULT_ZERO_MARGIN && finderItem.getLongitude() != TangramUtils.DEFAULT_ZERO_MARGIN) {
                builder.include(new LatitudeLongitude(finderItem.getLatitude(), finderItem.getLongitude()));
            }
        }
        getMapProvider().moveCamera(builder.build(), (int) getResources().getDimension(R.dimen.margin_small));
    }

    public final void refreshPinSelectedStatus() {
        getMapProvider().refreshPinSelectedStatus();
    }

    protected final void setAncestors(ImmutableMap<String, FinderItem> immutableMap) {
        this.ancestors = immutableMap;
    }

    protected final void setFacilities(List<? extends FinderItem> list) {
        this.facilities = list;
    }

    public final void setFacilityConfig(FacilityConfig facilityConfig) {
        Intrinsics.checkNotNullParameter(facilityConfig, "<set-?>");
        this.facilityConfig = facilityConfig;
    }

    public final void setFacilityDao(FacilityDAO facilityDAO) {
        Intrinsics.checkNotNullParameter(facilityDAO, "<set-?>");
        this.facilityDao = facilityDAO;
    }

    public final void setFacilityLocationRule(FacilityLocationRule facilityLocationRule) {
        Intrinsics.checkNotNullParameter(facilityLocationRule, "<set-?>");
        this.facilityLocationRule = facilityLocationRule;
    }

    public final void setFacilityStatusRule(FacilityStatusRule facilityStatusRule) {
        Intrinsics.checkNotNullParameter(facilityStatusRule, "<set-?>");
        this.facilityStatusRule = facilityStatusRule;
    }

    public final void setFacilityUIManager(FacilityUIManager facilityUIManager) {
        Intrinsics.checkNotNullParameter(facilityUIManager, "<set-?>");
        this.facilityUIManager = facilityUIManager;
    }

    public final void setFinderShareViewModel(FinderShareViewModel finderShareViewModel) {
        Intrinsics.checkNotNullParameter(finderShareViewModel, "<set-?>");
        this.finderShareViewModel = finderShareViewModel;
    }

    public final void setGeoLocationUtil(GeoLocationUtil geoLocationUtil) {
        Intrinsics.checkNotNullParameter(geoLocationUtil, "<set-?>");
        this.geoLocationUtil = geoLocationUtil;
    }

    protected final void setGroupedFacilities(ImmutableListMultimap<LatitudeLongitude, FinderItem> immutableListMultimap) {
        this.groupedFacilities = immutableListMultimap;
    }

    protected final void setMapViewModel(FinderViewModel finderViewModel) {
        Intrinsics.checkNotNullParameter(finderViewModel, "<set-?>");
        this.mapViewModel = finderViewModel;
    }

    @Override // com.disney.wdpro.facilityui.maps.MapBottomDetailDialogFragment.MapBottomDetailDialogListener
    public void show(int height) {
        getMapViewModel().onMapBottomCardHeight(height);
    }
}
