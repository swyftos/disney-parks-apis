package com.disney.wdpro.facilityui.maps.provider.baidu;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.location.BDAbstractLocationListener;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import com.baidu.location.LocationClientOption;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.CircleOptions;
import com.baidu.mapapi.map.GroundOverlayOptions;
import com.baidu.mapapi.map.MapPoi;
import com.baidu.mapapi.map.MapStatusUpdate;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.map.MapView;
import com.baidu.mapapi.map.MarkerOptions;
import com.baidu.mapapi.map.MyLocationConfiguration;
import com.baidu.mapapi.map.MyLocationData;
import com.baidu.mapapi.map.Overlay;
import com.baidu.mapapi.map.OverlayOptions;
import com.baidu.mapapi.map.PolylineOptions;
import com.baidu.mapapi.map.Stroke;
import com.baidu.mapapi.map.TextureMapView;
import com.baidu.mapapi.map.TileOverlayOptions;
import com.baidu.mapapi.map.UiSettings;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.shdr.geo_location.model.POIList;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.utils.LatitudeLongitude;
import com.disney.wdpro.commons.utils.LatitudeLongitudeBounds;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.maps.MapConfiguration;
import com.disney.wdpro.facilityui.maps.overlayutil.GlideUtilKt;
import com.disney.wdpro.facilityui.maps.overlayutil.OrientationSensorListener;
import com.disney.wdpro.facilityui.maps.pins.DisneyMarker;
import com.disney.wdpro.facilityui.maps.pins.OnFinderClusterItemSelectedListener;
import com.disney.wdpro.facilityui.maps.pins.baidu.BaiduClusterManager;
import com.disney.wdpro.facilityui.maps.pins.baidu.BaiduClusterRenderer;
import com.disney.wdpro.facilityui.maps.pins.baidu.BaiduFinderClusterItem;
import com.disney.wdpro.facilityui.maps.provider.BaseMapProvider;
import com.disney.wdpro.facilityui.maps.provider.LocationChangeListener;
import com.disney.wdpro.facilityui.maps.provider.MapChangeListener;
import com.disney.wdpro.facilityui.maps.provider.MapProvider;
import com.disney.wdpro.facilityui.maps.provider.MyPlanMapMarkerBean;
import com.disney.wdpro.facilityui.maps.tiles.baidu.BaiduOnlineTileProvider;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import com.disney.wdpro.facilityui.util.DistancesUtils;
import com.disney.wdpro.facilityui.util.EmulatorUtil;
import com.disney.wdpro.facilityui.util.LinePotEnum;
import com.disney.wdpro.facilityui.util.MapTypeEnum;
import com.disney.wdpro.facilityui.util.ZIndexEnum;
import com.disney.wdpro.facilityui.viewmodels.FinderShareViewModel;
import com.disney.wdpro.facilityui.views.MyPlanMapMarkerView;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.model.LoginAccountManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.navigation.NavigationCoordinate;
import com.disney.wdpro.support.acp.model.navigation.NavigationRouteItem;
import com.disney.wdpro.support.acp.model.navigation.RouteTypeEnum;
import com.disney.wdpro.support.util.LocationManager;
import com.disney.wdpro.support.util.Utils;
import com.disney.wdpro.support.util.ViewUtil;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.UnmodifiableIterator;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000ê\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Ba\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010C\u001a\u00020D2\b\u0010E\u001a\u0004\u0018\u00010F2\u0006\u0010G\u001a\u00020HH\u0016J\b\u0010I\u001a\u00020DH\u0002J\u0010\u0010J\u001a\u00020D2\u0006\u0010G\u001a\u00020HH\u0002J\b\u0010K\u001a\u00020DH\u0002J\b\u0010L\u001a\u00020DH\u0002J\u0010\u0010M\u001a\u00020D2\u0006\u0010N\u001a\u000201H\u0002J\u0010\u0010(\u001a\u00020D2\u0006\u0010R\u001a\u00020)H\u0016J\u0010\u0010S\u001a\u00020D2\u0006\u0010T\u001a\u00020)H\u0016J\u0010\u0010U\u001a\u00020D2\u0006\u0010V\u001a\u00020FH\u0016J\b\u0010W\u001a\u00020DH\u0016J\b\u0010X\u001a\u00020DH\u0016J\b\u0010Y\u001a\u00020DH\u0016J\b\u0010Z\u001a\u00020DH\u0016J(\u0010[\u001a\u00020D2\u0006\u0010\\\u001a\u00020A2\u0006\u0010]\u001a\u00020A2\u0006\u0010^\u001a\u00020A2\u0006\u0010_\u001a\u00020AH\u0016J\u0010\u0010`\u001a\u00020D2\u0006\u0010a\u001a\u00020bH\u0016J\u0010\u0010c\u001a\u00020D2\u0006\u0010+\u001a\u00020,H\u0016J\b\u0010d\u001a\u00020DH\u0016J\u001a\u0010e\u001a\u00020D2\b\u0010f\u001a\u0004\u0018\u00010g2\u0006\u0010h\u001a\u00020iH\u0016J\u001a\u0010j\u001a\u00020D2\b\u0010f\u001a\u0004\u0018\u00010g2\u0006\u0010h\u001a\u00020iH\u0002J\u001c\u0010k\u001a\u00020D2\b\u0010l\u001a\u0004\u0018\u00010m2\b\u0010n\u001a\u0004\u0018\u000101H\u0002J\u001a\u0010o\u001a\u0004\u0018\u0001012\u0006\u0010h\u001a\u00020i2\u0006\u0010p\u001a\u00020qH\u0002J\u0014\u0010r\u001a\u0004\u0018\u0001012\b\u0010s\u001a\u0004\u0018\u00010>H\u0002J \u0010t\u001a\b\u0012\u0004\u0012\u00020u0.2\u0010\u0010v\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010m\u0018\u00010wH\u0002J\u001a\u0010x\u001a\u00020D2\b\u0010f\u001a\u0004\u0018\u00010g2\u0006\u0010h\u001a\u00020iH\u0002J\b\u0010y\u001a\u00020DH\u0002J\u0018\u0010z\u001a\u00020D2\u0006\u0010{\u001a\u00020&2\u0006\u0010|\u001a\u000206H\u0016J\u0018\u0010z\u001a\u00020D2\u0006\u0010a\u001a\u00020b2\u0006\u0010}\u001a\u00020AH\u0016J\u0010\u0010~\u001a\u00020u2\u0006\u0010a\u001a\u00020&H\u0002J\b\u0010*\u001a\u00020DH\u0016J\u0010\u0010*\u001a\u00020D2\u0006\u0010|\u001a\u000206H\u0016J\u0011\u0010\u007f\u001a\u00020D2\u0007\u0010\u0080\u0001\u001a\u00020)H\u0016J\u001b\u0010\u0081\u0001\u001a\u00020D2\u0010\u0010\u0082\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0083\u0001\u0018\u00010wH\u0016J\u001d\u0010\u0084\u0001\u001a\u00020D2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0%H\u0016J(\u0010\u0084\u0001\u001a\u00020D2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0%2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010'H\u0016J\u0013\u0010\u0086\u0001\u001a\u00020D2\b\u0010\u0087\u0001\u001a\u00030\u0088\u0001H\u0016J\u0013\u0010\u0089\u0001\u001a\u00020D2\b\u0010\u0087\u0001\u001a\u00030\u008a\u0001H\u0016J\u0013\u0010\u008b\u0001\u001a\u00020D2\b\u0010\u008c\u0001\u001a\u00030\u008d\u0001H\u0016J\t\u0010\u008e\u0001\u001a\u00020DH\u0016J\u0013\u0010\u008f\u0001\u001a\u00020D2\b\u0010\u0090\u0001\u001a\u00030\u0091\u0001H\u0016J\u0013\u0010\u0092\u0001\u001a\u00020D2\b\u0010\u0093\u0001\u001a\u00030\u0094\u0001H\u0016J\n\u0010\u0095\u0001\u001a\u00030\u0096\u0001H\u0016J\t\u0010\u0097\u0001\u001a\u000208H\u0016J\t\u0010\u0098\u0001\u001a\u00020AH\u0016J\t\u0010\u0099\u0001\u001a\u00020AH\u0016J\u001c\u0010\u009a\u0001\u001a\u00020D2\b\u0010\u009b\u0001\u001a\u00030\u009c\u00012\u0007\u0010\u009d\u0001\u001a\u00020HH\u0016J\t\u0010\u009e\u0001\u001a\u00020DH\u0016J\u0013\u0010\u009f\u0001\u001a\u00020D2\b\u0010 \u0001\u001a\u00030¡\u0001H\u0016J\u0014\u0010¢\u0001\u001a\u00020D2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010!H\u0016J\u0011\u0010£\u0001\u001a\u00020D2\u0006\u0010\"\u001a\u00020#H\u0016J\t\u0010¤\u0001\u001a\u00020DH\u0016J\t\u0010¥\u0001\u001a\u00020DH\u0016J\u0013\u0010¦\u0001\u001a\u00020D2\b\u0010§\u0001\u001a\u00030¨\u0001H\u0016J\u0013\u0010©\u0001\u001a\u00020D2\b\u0010 \u0001\u001a\u00030ª\u0001H\u0002J\u0012\u0010«\u0001\u001a\u00020D2\u0007\u0010¬\u0001\u001a\u00020AH\u0002J\u0012\u0010\u00ad\u0001\u001a\u00030®\u00012\u0006\u0010O\u001a\u00020AH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010$\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010-\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u00010:X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010>X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020>X\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010O\u001a\u00020A8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bP\u0010Q¨\u0006¯\u0001"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/provider/baidu/BaiduMapProvider;", "Lcom/baidu/location/BDAbstractLocationListener;", "Lcom/disney/wdpro/facilityui/maps/provider/BaseMapProvider;", "Lcom/baidu/mapapi/map/BaiduMap$OnMapLoadedCallback;", "mapConfiguration", "Lcom/disney/wdpro/facilityui/maps/MapConfiguration;", "tileProvider", "Lcom/disney/wdpro/facilityui/maps/tiles/baidu/BaiduOnlineTileProvider;", "schedulesAndWaitTimesWrapper", "Lcom/disney/wdpro/facilityui/model/SchedulesAndWaitTimesWrapper;", "facilityStatusRule", "Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "loginAccountManager", "Lcom/disney/wdpro/profile_ui/model/LoginAccountManager;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "geoLocationUtil", "Lcom/disney/shdr/geo_location/GeoLocationUtil;", "finderShareViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/FinderShareViewModel;", "context", "Landroid/content/Context;", "<init>", "(Lcom/disney/wdpro/facilityui/maps/MapConfiguration;Lcom/disney/wdpro/facilityui/maps/tiles/baidu/BaiduOnlineTileProvider;Lcom/disney/wdpro/facilityui/model/SchedulesAndWaitTimesWrapper;Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;Lcom/disney/wdpro/analytics/AnalyticsHelper;Lcom/disney/wdpro/support/acp/ACPUtils;Lcom/disney/wdpro/profile_ui/model/LoginAccountManager;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/shdr/geo_location/GeoLocationUtil;Lcom/disney/wdpro/facilityui/viewmodels/FinderShareViewModel;Landroid/content/Context;)V", "finderClusterManager", "Lcom/disney/wdpro/facilityui/maps/pins/baidu/BaiduClusterManager;", "locationClient", "Lcom/baidu/location/LocationClient;", "locationListener", "Lcom/disney/wdpro/facilityui/maps/provider/LocationChangeListener;", "mapLoadedListener", "Lcom/disney/wdpro/facilityui/maps/provider/BaseMapProvider$MapLoadedListener;", "facilities", "Lcom/google/common/collect/ImmutableListMultimap;", "Lcom/disney/wdpro/commons/utils/LatitudeLongitude;", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "followUser", "", "centerOnUserLocation", "mapTypeEnum", "Lcom/disney/wdpro/facilityui/util/MapTypeEnum;", "overlayList", "", "Lcom/baidu/mapapi/map/Overlay;", "arrowLineBitmapDescriptor", "Lcom/baidu/mapapi/map/BitmapDescriptor;", "imageOverlayBitmapDescriptor", "orientationSensorListener", "Lcom/disney/wdpro/facilityui/maps/overlayutil/OrientationSensorListener;", "mLastX", "", "baiduMap", "Lcom/baidu/mapapi/map/BaiduMap;", "mapView", "Lcom/baidu/mapapi/map/MapView;", "textureMapView", "Lcom/baidu/mapapi/map/TextureMapView;", "userAvatarUrl", "", "isInDisneyBounds", "outOfParkScanSpan", "", "coorType", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "view", "Landroid/view/View;", "initBaiduMapSDK", "initMapView", "initMyLocationSensor", "initMyLocationConfiguration", "setLocationMeIcon", "bitmap", "locationScanSpan", "getLocationScanSpan", "()I", "follow", "onHiddenChanged", "hidden", "onSaveInstanceState", "outState", "onResume", "onPause", "onDestroy", "onLowMemory", "setPadding", "left", UIProperty.top, "right", UIProperty.bottom, "displayBounds", "bounds", "Lcom/disney/wdpro/commons/utils/LatitudeLongitudeBounds;", "setMapTypeEnum", "cleanOverlays", "displayRoutes", "displayImage", "Landroid/graphics/Bitmap;", "routeItem", "Lcom/disney/wdpro/support/acp/model/navigation/NavigationRouteItem;", "displayArrowLine", "addPointToLine", "coordinatePoint", "Lcom/disney/wdpro/support/acp/model/navigation/NavigationCoordinate;", "dotBitmapDescriptor", "getPointBitmapDescriptor", "type", "Lcom/disney/wdpro/facilityui/util/LinePotEnum;", "getBitmapDescriptor", "url", "getLatLngList", "Lcom/baidu/mapapi/model/LatLng;", "sourceList", "", "displayImageOverlay", "cleanRouteRes", "moveCamera", "center", "zoom", UIProperty.padding, "getLatLngFromBounds", "setMyLocationEnabled", "enabled", "setPlanListMapFacilities", "markerBeanList", "Lcom/disney/wdpro/facilityui/maps/provider/MyPlanMapMarkerBean;", "setFacilities", "selectFinderItem", "setOnFacilitySelectedListener", "listener", "Lcom/disney/wdpro/facilityui/maps/pins/OnFinderClusterItemSelectedListener;", "setOnMapClickListener", "Lcom/disney/wdpro/facilityui/maps/provider/MapProvider$OnMapClickListener;", "onItemClick", "currentMarkerItem", "Lcom/disney/wdpro/facilityui/maps/pins/baidu/BaiduFinderClusterItem;", "refreshPinSelectedStatus", "setInfoWindowAdapter", "infoWindowAdapter", "Lcom/disney/wdpro/facilityui/maps/provider/BaseMapProvider$InfoWindowAdapter;", "setOnInfoWindowClickListener", "onInfoWindowClickListener", "Lcom/disney/wdpro/facilityui/maps/provider/BaseMapProvider$OnInfoWindowClickListener;", "getMapView", "Landroid/view/ViewGroup;", "getBaiduMap", "mapLayoutResourceId", "detailMapResourceId", "setMarkerWithInfoWindow", "marker", "Lcom/disney/wdpro/facilityui/maps/pins/DisneyMarker;", "infoWindow", "reloadWaitTimes", "onReceiveLocation", "location", "Lcom/baidu/location/BDLocation;", "setLocationChangeListener", "setMapLoadedListener", "onMapLoaded", "drawCircles", "setMapChangeListener", "mapChangeListener", "Lcom/disney/wdpro/facilityui/maps/provider/MapChangeListener;", "updateInParkStatusAndUserLocation", "Landroid/location/Location;", "switchScanSpan", "newSpan", "buildLocationClientOption", "Lcom/baidu/location/LocationClientOption;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BaiduMapProvider extends BDAbstractLocationListener implements BaseMapProvider, BaiduMap.OnMapLoadedCallback {
    private final ACPUtils acpUtils;
    private final AnalyticsHelper analyticsHelper;
    private BitmapDescriptor arrowLineBitmapDescriptor;
    private final AuthenticationManager authenticationManager;
    private BaiduMap baiduMap;
    private boolean centerOnUserLocation;
    private final Context context;
    private final String coorType;
    private ImmutableListMultimap<LatitudeLongitude, FinderItem> facilities;
    private final FacilityStatusRule facilityStatusRule;
    private BaiduClusterManager finderClusterManager;
    private FinderShareViewModel finderShareViewModel;
    private boolean followUser;
    private GeoLocationUtil geoLocationUtil;
    private BitmapDescriptor imageOverlayBitmapDescriptor;
    private boolean isInDisneyBounds;
    private LocationClient locationClient;
    private LocationChangeListener locationListener;
    private final LoginAccountManager loginAccountManager;
    private float mLastX;
    private final MapConfiguration mapConfiguration;
    private BaseMapProvider.MapLoadedListener mapLoadedListener;
    private MapTypeEnum mapTypeEnum;
    private MapView mapView;
    private OrientationSensorListener orientationSensorListener;
    private final int outOfParkScanSpan;
    private final List<Overlay> overlayList;
    private final SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper;
    private TextureMapView textureMapView;
    private final BaiduOnlineTileProvider tileProvider;
    private String userAvatarUrl;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.maps.provider.baidu.BaiduMapProvider$getBitmapDescriptor$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.facilityui.maps.provider.baidu.BaiduMapProvider$getBitmapDescriptor$1", f = "BaiduMapProvider.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref$ObjectRef $bitmap;
        final /* synthetic */ String $url;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BaiduMapProvider this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.facilityui.maps.provider.baidu.BaiduMapProvider$getBitmapDescriptor$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.facilityui.maps.provider.baidu.BaiduMapProvider$getBitmapDescriptor$1$1", f = "BaiduMapProvider.kt", l = {416}, m = "invokeSuspend")
        static final class C01471 extends SuspendLambda implements Function2 {
            final /* synthetic */ Ref$ObjectRef $bitmap;
            final /* synthetic */ String $url;
            Object L$0;
            int label;
            final /* synthetic */ BaiduMapProvider this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01471(Ref$ObjectRef ref$ObjectRef, BaiduMapProvider baiduMapProvider, String str, Continuation continuation) {
                super(2, continuation);
                this.$bitmap = ref$ObjectRef;
                this.this$0 = baiduMapProvider;
                this.$url = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01471(this.$bitmap, this.this$0, this.$url, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((C01471) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Ref$ObjectRef ref$ObjectRef;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Ref$ObjectRef ref$ObjectRef2 = this.$bitmap;
                    Context context = this.this$0.context;
                    String str = this.$url;
                    this.L$0 = ref$ObjectRef2;
                    this.label = 1;
                    Object objLoadBitmapFromUrl = GlideUtilKt.loadBitmapFromUrl(context, str, this);
                    if (objLoadBitmapFromUrl == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objLoadBitmapFromUrl;
                    ref$ObjectRef = ref$ObjectRef2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ref$ObjectRef = (Ref$ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                ref$ObjectRef.element = obj;
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Ref$ObjectRef ref$ObjectRef, BaiduMapProvider baiduMapProvider, String str, Continuation continuation) {
            super(2, continuation);
            this.$bitmap = ref$ObjectRef;
            this.this$0 = baiduMapProvider;
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$bitmap, this.this$0, this.$url, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.L$0, null, null, new C01471(this.$bitmap, this.this$0, this.$url, null), 3, null);
        }
    }

    @Inject
    public BaiduMapProvider(MapConfiguration mapConfiguration, BaiduOnlineTileProvider tileProvider, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper, FacilityStatusRule facilityStatusRule, AnalyticsHelper analyticsHelper, ACPUtils acpUtils, LoginAccountManager loginAccountManager, AuthenticationManager authenticationManager, GeoLocationUtil geoLocationUtil, FinderShareViewModel finderShareViewModel, Context context) {
        Intrinsics.checkNotNullParameter(mapConfiguration, "mapConfiguration");
        Intrinsics.checkNotNullParameter(tileProvider, "tileProvider");
        Intrinsics.checkNotNullParameter(schedulesAndWaitTimesWrapper, "schedulesAndWaitTimesWrapper");
        Intrinsics.checkNotNullParameter(facilityStatusRule, "facilityStatusRule");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(loginAccountManager, "loginAccountManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(geoLocationUtil, "geoLocationUtil");
        Intrinsics.checkNotNullParameter(finderShareViewModel, "finderShareViewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        this.mapConfiguration = mapConfiguration;
        this.tileProvider = tileProvider;
        this.schedulesAndWaitTimesWrapper = schedulesAndWaitTimesWrapper;
        this.facilityStatusRule = facilityStatusRule;
        this.analyticsHelper = analyticsHelper;
        this.acpUtils = acpUtils;
        this.loginAccountManager = loginAccountManager;
        this.authenticationManager = authenticationManager;
        this.geoLocationUtil = geoLocationUtil;
        this.finderShareViewModel = finderShareViewModel;
        this.context = context;
        this.mapTypeEnum = MapTypeEnum.MAIN;
        this.overlayList = new ArrayList();
        this.isInDisneyBounds = true;
        this.outOfParkScanSpan = 60000;
        this.coorType = "bd09ll";
    }

    private final void addPointToLine(NavigationCoordinate coordinatePoint, BitmapDescriptor dotBitmapDescriptor) {
        List<Overlay> list;
        if ((coordinatePoint != null ? coordinatePoint.getLatitude() : null) == null || coordinatePoint.getLongitude() == null || dotBitmapDescriptor == null) {
            return;
        }
        Double latitude = coordinatePoint.getLatitude();
        Intrinsics.checkNotNull(latitude);
        double dDoubleValue = latitude.doubleValue();
        Double longitude = coordinatePoint.getLongitude();
        Intrinsics.checkNotNull(longitude);
        MarkerOptions markerOptionsZIndex = new MarkerOptions().position(new LatLng(dDoubleValue, longitude.doubleValue())).icon(dotBitmapDescriptor).anchor(0.5f, 0.5f).zIndex(ZIndexEnum.Z_NEGATIVE_20.getIndex());
        Intrinsics.checkNotNullExpressionValue(markerOptionsZIndex, "zIndex(...)");
        BaiduMap baiduMap = this.baiduMap;
        Overlay overlayAddOverlay = baiduMap != null ? baiduMap.addOverlay(markerOptionsZIndex) : null;
        if (overlayAddOverlay == null || (list = this.overlayList) == null) {
            return;
        }
        list.add(overlayAddOverlay);
    }

    private final LocationClientOption buildLocationClientOption(int locationScanSpan) {
        LocationClientOption locationClientOption = new LocationClientOption();
        locationClientOption.setCoorType(this.coorType);
        locationClientOption.setLocationMode(LocationClientOption.LocationMode.Hight_Accuracy);
        locationClientOption.setScanSpan(locationScanSpan);
        locationClientOption.setIsNeedAddress(false);
        locationClientOption.setNeedDeviceDirect(true);
        locationClientOption.setEnableSimulateGps(true);
        return locationClientOption;
    }

    private final void cleanRouteRes() {
        BitmapDescriptor bitmapDescriptor = this.arrowLineBitmapDescriptor;
        if (bitmapDescriptor != null) {
            bitmapDescriptor.recycle();
        }
        BitmapDescriptor bitmapDescriptor2 = this.imageOverlayBitmapDescriptor;
        if (bitmapDescriptor2 != null) {
            bitmapDescriptor2.recycle();
        }
    }

    private final void displayArrowLine(Bitmap displayImage, NavigationRouteItem routeItem) {
        List<NavigationCoordinate> list;
        List<Overlay> list2;
        List<NavigationCoordinate> coordinatePoints = routeItem.getCoordinatePoints();
        if (this.baiduMap == null || (list = coordinatePoints) == null || list.isEmpty() || getLatLngList(coordinatePoints).isEmpty()) {
            return;
        }
        this.arrowLineBitmapDescriptor = displayImage != null ? BitmapDescriptorFactory.fromBitmap(displayImage) : BitmapDescriptorFactory.fromAsset("ic_map_navigation_line_parade.webp");
        PolylineOptions polylineOptionsZIndex = new PolylineOptions().width(32.0f).points(getLatLngList(coordinatePoints)).customTexture(this.arrowLineBitmapDescriptor).zIndex(ZIndexEnum.Z_NEGATIVE_20.getIndex());
        Intrinsics.checkNotNullExpressionValue(polylineOptionsZIndex, "zIndex(...)");
        BaiduMap baiduMap = this.baiduMap;
        Overlay overlayAddOverlay = baiduMap != null ? baiduMap.addOverlay(polylineOptionsZIndex) : null;
        if (overlayAddOverlay != null && (list2 = this.overlayList) != null) {
            list2.add(overlayAddOverlay);
        }
        addPointToLine(coordinatePoints.get(0), getPointBitmapDescriptor(routeItem, LinePotEnum.START));
        int size = coordinatePoints.size();
        if (size <= 1) {
            return;
        }
        addPointToLine(coordinatePoints.get(size - 1), getPointBitmapDescriptor(routeItem, LinePotEnum.END));
    }

    private final void displayImageOverlay(Bitmap displayImage, NavigationRouteItem routeItem) {
        List<Overlay> list;
        if (this.baiduMap == null || routeItem.getCoordinatePoints() == null) {
            return;
        }
        List<NavigationCoordinate> coordinatePoints = routeItem.getCoordinatePoints();
        if (coordinatePoints == null || !coordinatePoints.isEmpty()) {
            this.imageOverlayBitmapDescriptor = displayImage != null ? BitmapDescriptorFactory.fromBitmap(displayImage) : BitmapDescriptorFactory.fromResource(R.drawable.ic_map_navigation_overlay_firework);
            LatLngBounds.Builder builder = new LatLngBounds.Builder();
            Iterator<T> it = getLatLngList(routeItem.getCoordinatePoints()).iterator();
            while (it.hasNext()) {
                builder.include((LatLng) it.next());
            }
            GroundOverlayOptions groundOverlayOptionsZIndex = new GroundOverlayOptions().positionFromBounds(builder.build()).image(this.imageOverlayBitmapDescriptor).zIndex(ZIndexEnum.Z_NEGATIVE_30.getIndex());
            Intrinsics.checkNotNullExpressionValue(groundOverlayOptionsZIndex, "zIndex(...)");
            BaiduMap baiduMap = this.baiduMap;
            Overlay overlayAddOverlay = baiduMap != null ? baiduMap.addOverlay(groundOverlayOptionsZIndex) : null;
            if (overlayAddOverlay == null || (list = this.overlayList) == null) {
                return;
            }
            list.add(overlayAddOverlay);
        }
    }

    private final BitmapDescriptor getBitmapDescriptor(String url) {
        if (url != null && url.length() != 0) {
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass1(ref$ObjectRef, this, url, null), 1, null);
            Bitmap bitmap = (Bitmap) ref$ObjectRef.element;
            Bitmap bitmapCopy = bitmap != null ? bitmap.copy(Bitmap.Config.ARGB_8888, true) : null;
            Bitmap bitmapBitmapScale = bitmapCopy != null ? ViewUtil.bitmapScale(bitmapCopy, 60, 60) : null;
            if (bitmapBitmapScale != null) {
                return BitmapDescriptorFactory.fromBitmap(bitmapBitmapScale);
            }
        }
        return null;
    }

    private final LatLng getLatLngFromBounds(LatitudeLongitude bounds) {
        return new LatLng(bounds.getLatitude(), bounds.getLongitude());
    }

    private final List<LatLng> getLatLngList(List<NavigationCoordinate> sourceList) {
        ArrayList arrayList = new ArrayList();
        if (sourceList != null) {
            Iterator<NavigationCoordinate> it = sourceList.iterator();
            while (it.hasNext()) {
                NavigationCoordinate next = it.next();
                if ((next != null ? next.getLatitude() : null) != null && next.getLongitude() != null) {
                    Double latitude = next.getLatitude();
                    Intrinsics.checkNotNull(latitude);
                    double dDoubleValue = latitude.doubleValue();
                    Double longitude = next.getLongitude();
                    Intrinsics.checkNotNull(longitude);
                    arrayList.add(new LatLng(dDoubleValue, longitude.doubleValue()));
                }
            }
        }
        return arrayList;
    }

    private final BitmapDescriptor getPointBitmapDescriptor(NavigationRouteItem routeItem, LinePotEnum type) {
        BitmapDescriptor bitmapDescriptorFromBitmap;
        if (type == LinePotEnum.START) {
            bitmapDescriptorFromBitmap = routeItem.getIsParadeGoing() ? getBitmapDescriptor(routeItem.getInTimeRouteStartPointImage()) : getBitmapDescriptor(routeItem.getRouteStartPointImage());
        } else {
            bitmapDescriptorFromBitmap = null;
        }
        if (type == LinePotEnum.END) {
            bitmapDescriptorFromBitmap = routeItem.getIsParadeGoing() ? getBitmapDescriptor(routeItem.getInTimeRouteEndPointImage()) : getBitmapDescriptor(routeItem.getRouteEndPointImage());
        }
        if (bitmapDescriptorFromBitmap == null) {
            bitmapDescriptorFromBitmap = BitmapDescriptorFactory.fromBitmap(GlideUtilKt.drawableToBitmap(this.context, R.drawable.ic_map_navigation_dot));
        }
        return bitmapDescriptorFromBitmap == null ? BitmapDescriptorFactory.fromResource(R.drawable.ic_map_navigation_dot) : bitmapDescriptorFromBitmap;
    }

    private final void initBaiduMapSDK() {
        if (SharedPreferenceUtility.getBoolean(this.context, Utils.PRIVACY_POLICY, false)) {
            SDKInitializer.setAgreePrivacy(this.context.getApplicationContext(), true);
        }
    }

    private final void initMapView(View view) {
        this.mapView = (MapView) view.findViewById(R.id.map_view);
        this.textureMapView = (TextureMapView) view.findViewById(R.id.textureMapView);
        if (EmulatorUtil.INSTANCE.isEmulatorDevice(this.context)) {
            MapView mapView = this.mapView;
            if (mapView != null) {
                mapView.setVisibility(8);
            }
            TextureMapView textureMapView = this.textureMapView;
            if (textureMapView != null) {
                textureMapView.setVisibility(0);
            }
            TextureMapView textureMapView2 = this.textureMapView;
            if (textureMapView2 != null) {
                textureMapView2.showZoomControls(false);
            }
            TextureMapView textureMapView3 = this.textureMapView;
            if (textureMapView3 != null) {
                textureMapView3.showScaleControl(false);
            }
            if (ViewUtil.isCurvedScreen(this.context)) {
                int dimension = (int) this.context.getResources().getDimension(com.disney.wdpro.profile_ui.R.dimen.character_grid_horizontal_spacing);
                TextureMapView textureMapView4 = this.textureMapView;
                if (textureMapView4 != null) {
                    textureMapView4.setPadding(dimension, 0, 0, dimension);
                }
            }
            TextureMapView textureMapView5 = this.textureMapView;
            this.baiduMap = textureMapView5 != null ? textureMapView5.getMap() : null;
            return;
        }
        MapView mapView2 = this.mapView;
        if (mapView2 != null) {
            mapView2.setVisibility(0);
        }
        TextureMapView textureMapView6 = this.textureMapView;
        if (textureMapView6 != null) {
            textureMapView6.setVisibility(8);
        }
        MapView mapView3 = this.mapView;
        if (mapView3 != null) {
            mapView3.showZoomControls(false);
        }
        MapView mapView4 = this.mapView;
        if (mapView4 != null) {
            mapView4.showScaleControl(false);
        }
        if (ViewUtil.isCurvedScreen(this.context)) {
            int dimension2 = (int) this.context.getResources().getDimension(com.disney.wdpro.profile_ui.R.dimen.character_grid_horizontal_spacing);
            MapView mapView5 = this.mapView;
            if (mapView5 != null) {
                mapView5.setPadding(dimension2, 0, 0, dimension2);
            }
        }
        MapView mapView6 = this.mapView;
        this.baiduMap = mapView6 != null ? mapView6.getMap() : null;
    }

    private final void initMyLocationConfiguration() {
        if (Intrinsics.areEqual(this.userAvatarUrl, this.loginAccountManager.getAvatar())) {
            return;
        }
        this.userAvatarUrl = this.loginAccountManager.getAvatar();
        Glide.with(this.context).asBitmap().load(this.userAvatarUrl).placeholder(com.disney.wdpro.support.R.drawable.mickeydefault).error(com.disney.wdpro.support.R.drawable.mickeydefault).override(200, 200).into(new SimpleTarget<Bitmap>() { // from class: com.disney.wdpro.facilityui.maps.provider.baidu.BaiduMapProvider.initMyLocationConfiguration.1
            public void onResourceReady(Bitmap resource, Transition<? super Bitmap> transition) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                BaiduMapProvider baiduMapProvider = BaiduMapProvider.this;
                BitmapDescriptor bitmapDescriptorFromBitmap = BitmapDescriptorFactory.fromBitmap(resource);
                Intrinsics.checkNotNullExpressionValue(bitmapDescriptorFromBitmap, "fromBitmap(...)");
                baiduMapProvider.setLocationMeIcon(bitmapDescriptorFromBitmap);
            }

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
            }
        });
    }

    private final void initMyLocationSensor() {
        OrientationSensorListener orientationSensorListener = new OrientationSensorListener(this.context);
        this.orientationSensorListener = orientationSensorListener;
        orientationSensorListener.setOnOrientationListener(new OrientationSensorListener.OnOrientationListener() { // from class: com.disney.wdpro.facilityui.maps.provider.baidu.BaiduMapProvider$$ExternalSyntheticLambda1
            @Override // com.disney.wdpro.facilityui.maps.overlayutil.OrientationSensorListener.OnOrientationListener
            public final void onOrientationChanged(float f) {
                BaiduMapProvider.initMyLocationSensor$lambda$0(this.f$0, f);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initMyLocationSensor$lambda$0(BaiduMapProvider baiduMapProvider, float f) {
        baiduMapProvider.mLastX = f;
        BaiduMap baiduMap = baiduMapProvider.baiduMap;
        if (baiduMap != null) {
            if ((baiduMap != null ? baiduMap.getLocationData() : null) != null) {
                MyLocationData.Builder builderDirection = new MyLocationData.Builder().direction(baiduMapProvider.mLastX);
                BaiduMap baiduMap2 = baiduMapProvider.baiduMap;
                MyLocationData locationData = baiduMap2 != null ? baiduMap2.getLocationData() : null;
                Intrinsics.checkNotNull(locationData);
                MyLocationData.Builder builderLatitude = builderDirection.latitude(locationData.latitude);
                BaiduMap baiduMap3 = baiduMapProvider.baiduMap;
                MyLocationData locationData2 = baiduMap3 != null ? baiduMap3.getLocationData() : null;
                Intrinsics.checkNotNull(locationData2);
                MyLocationData myLocationDataBuild = builderLatitude.longitude(locationData2.longitude).build();
                BaiduMap baiduMap4 = baiduMapProvider.baiduMap;
                if (baiduMap4 != null) {
                    baiduMap4.setMyLocationData(myLocationDataBuild);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void moveCamera$lambda$4(LatitudeLongitude latitudeLongitude, float f, BaiduMapProvider baiduMapProvider) {
        MapStatusUpdate mapStatusUpdateNewLatLngZoom = MapStatusUpdateFactory.newLatLngZoom(new LatLng(latitudeLongitude.getLatitude(), latitudeLongitude.getLongitude()), f);
        BaiduMap baiduMap = baiduMapProvider.baiduMap;
        if (baiduMap != null) {
            baiduMap.animateMapStatus(mapStatusUpdateNewLatLngZoom);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void moveCamera$lambda$5(BaiduMapProvider baiduMapProvider, LatitudeLongitudeBounds latitudeLongitudeBounds, int i) {
        LatitudeLongitude southwest = latitudeLongitudeBounds.getSouthwest();
        Intrinsics.checkNotNullExpressionValue(southwest, "getSouthwest(...)");
        LatLng latLngFromBounds = baiduMapProvider.getLatLngFromBounds(southwest);
        LatitudeLongitude northeast = latitudeLongitudeBounds.getNortheast();
        Intrinsics.checkNotNullExpressionValue(northeast, "getNortheast(...)");
        MapStatusUpdate mapStatusUpdateNewLatLngBounds = MapStatusUpdateFactory.newLatLngBounds(new LatLngBounds.Builder().include(latLngFromBounds).include(baiduMapProvider.getLatLngFromBounds(northeast)).build(), baiduMapProvider.getMapView().getWidth() - i, baiduMapProvider.getMapView().getHeight() - i);
        BaiduMap baiduMap = baiduMapProvider.baiduMap;
        if (baiduMap != null) {
            baiduMap.animateMapStatus(mapStatusUpdateNewLatLngBounds);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLocationMeIcon(BitmapDescriptor bitmap) {
        MyLocationConfiguration myLocationConfigurationBuild = new MyLocationConfiguration.Builder(MyLocationConfiguration.LocationMode.NORMAL, true).setCustomMarker(bitmap).setArrow(BitmapDescriptorFactory.fromResource(R.drawable.icon_map_location_me)).setMarkerSize(0.2f).setArrowSize(0.6f).setAnimation(false).build();
        BaiduMap baiduMap = this.baiduMap;
        if (baiduMap != null) {
            baiduMap.setMyLocationConfiguration(myLocationConfigurationBuild);
        }
    }

    private final void switchScanSpan(int newSpan) {
        LocationClientOption locOption;
        LocationClient locationClient;
        LocationClient locationClient2 = this.locationClient;
        if (locationClient2 == null || (locOption = locationClient2.getLocOption()) == null || locOption.scanSpan == newSpan) {
            return;
        }
        LocationClient locationClient3 = this.locationClient;
        if (Intrinsics.areEqual(locationClient3 != null ? Boolean.valueOf(locationClient3.isStarted()) : null, Boolean.TRUE) && (locationClient = this.locationClient) != null) {
            locationClient.stop();
        }
        LocationClient locationClient4 = this.locationClient;
        if (locationClient4 != null) {
            locationClient4.setLocOption(buildLocationClientOption(newSpan));
        }
        LocationClient locationClient5 = this.locationClient;
        if (locationClient5 != null) {
            locationClient5.start();
        }
    }

    private final void updateInParkStatusAndUserLocation(Location location) {
        boolean zIsInParkBounds = this.geoLocationUtil.isInParkBounds(this.context);
        LocationManager.INSTANCE.getInstance().setUserInParkStatus(zIsInParkBounds);
        if (!zIsInParkBounds) {
            this.isInDisneyBounds = false;
            switchScanSpan(this.outOfParkScanSpan);
            BaiduMap baiduMap = this.baiduMap;
            if (baiduMap != null) {
                baiduMap.setMyLocationEnabled(false);
                return;
            }
            return;
        }
        DistancesUtils distancesUtils = DistancesUtils.INSTANCE;
        distancesUtils.setUSER_LAT(location.getLatitude());
        distancesUtils.setUSER_LNG(location.getLongitude());
        BaiduMap baiduMap2 = this.baiduMap;
        if (baiduMap2 != null) {
            baiduMap2.setMyLocationEnabled(true);
        }
        if (!this.isInDisneyBounds) {
            switchScanSpan(getLocationScanSpan());
            this.isInDisneyBounds = true;
        }
        if (DistancesUtils.isRefreshDistances(location)) {
            this.finderShareViewModel.getUserLocationRefreshEvent().setValue(Unit.INSTANCE);
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider
    public void centerOnUserLocation() {
        BaiduMap baiduMap = this.baiduMap;
        MyLocationData locationData = baiduMap != null ? baiduMap.getLocationData() : null;
        if (locationData == null) {
            this.centerOnUserLocation = true;
            return;
        }
        MapStatusUpdate mapStatusUpdateNewLatLng = MapStatusUpdateFactory.newLatLng(new LatLng(locationData.latitude, locationData.longitude));
        BaiduMap baiduMap2 = this.baiduMap;
        if (baiduMap2 != null) {
            baiduMap2.animateMapStatus(mapStatusUpdateNewLatLng);
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.BaseMapProvider
    public void centerOnUserLocation(float zoom) {
        BaiduMap baiduMap = this.baiduMap;
        if (baiduMap != null) {
            MyLocationData locationData = baiduMap != null ? baiduMap.getLocationData() : null;
            if (locationData != null) {
                moveCamera(new LatitudeLongitude(locationData.latitude, locationData.longitude), zoom);
            }
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider
    public void cleanOverlays() {
        List<Overlay> list;
        if (this.baiduMap == null || (list = this.overlayList) == null || list.isEmpty()) {
            return;
        }
        BaiduMap baiduMap = this.baiduMap;
        if (baiduMap != null) {
            baiduMap.removeOverLays(this.overlayList);
        }
        this.overlayList.clear();
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.BaseMapProvider
    public int detailMapResourceId() {
        return R.layout.baidu_detail_map;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider
    public void displayBounds(LatitudeLongitudeBounds bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Preconditions.checkNotNull(bounds);
        if (this.baiduMap == null) {
            bounds.toString();
            return;
        }
        LatitudeLongitude northeast = bounds.getNortheast();
        LatitudeLongitude southwest = bounds.getSouthwest();
        LatLng latLng = new LatLng(northeast.getLatitude(), northeast.getLongitude());
        LatLng latLng2 = new LatLng(southwest.getLatitude(), northeast.getLongitude());
        LatLng latLng3 = new LatLng(southwest.getLatitude(), southwest.getLongitude());
        LatLng latLng4 = new LatLng(northeast.getLatitude(), southwest.getLongitude());
        ArrayList arrayList = new ArrayList();
        arrayList.add(latLng);
        arrayList.add(latLng2);
        arrayList.add(latLng3);
        arrayList.add(latLng4);
        arrayList.add(latLng);
        PolylineOptions polylineOptionsPoints = new PolylineOptions().width(5.0f).color(-65536).points(arrayList);
        Intrinsics.checkNotNullExpressionValue(polylineOptionsPoints, "points(...)");
        BaiduMap baiduMap = this.baiduMap;
        if (baiduMap != null) {
            baiduMap.addOverlay(polylineOptionsPoints);
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider
    public void displayRoutes(Bitmap displayImage, NavigationRouteItem routeItem) {
        Intrinsics.checkNotNullParameter(routeItem, "routeItem");
        if (this.baiduMap == null || routeItem.getCoordinatePoints() == null) {
            return;
        }
        List<NavigationCoordinate> coordinatePoints = routeItem.getCoordinatePoints();
        if (coordinatePoints == null || !coordinatePoints.isEmpty()) {
            if (routeItem.getRouteTypeEnum() == RouteTypeEnum.KEY_ARROW_LINE) {
                displayArrowLine(displayImage, routeItem);
            } else if (routeItem.getRouteTypeEnum() == RouteTypeEnum.KEY_IMAGE_OVERLAY) {
                displayImageOverlay(displayImage, routeItem);
            }
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.BaseMapProvider
    public void drawCircles() {
        POIList pOIList = (POIList) SharedPreferenceUtility.getObject(this.context, GeoLocationUtil.POI_LIST_KEY, null, POIList.class);
        if (pOIList == null || pOIList.size() == 0) {
            return;
        }
        int size = pOIList.size();
        LatLng[] latLngArr = new LatLng[size];
        OverlayOptions[] overlayOptionsArr = new OverlayOptions[pOIList.size()];
        int[] iArr = new int[pOIList.size()];
        int size2 = pOIList.size();
        for (int i = 0; i < size2; i++) {
            latLngArr[i] = new LatLng(pOIList.get(i).getBDLatitude(), pOIList.get(i).getBDLongitude());
            iArr[i] = pOIList.get(i).getRadius();
        }
        int iArgb = Color.argb(50, 0, 0, 255);
        int iArgb2 = Color.argb(100, 0, 0, 255);
        for (int i2 = 0; i2 < size; i2++) {
            CircleOptions circleOptionsRadius = new CircleOptions().fillColor(iArgb).center(latLngArr[i2]).stroke(new Stroke(1.0f, iArgb2)).radius(iArr[i2]);
            overlayOptionsArr[i2] = circleOptionsRadius;
            BaiduMap baiduMap = this.baiduMap;
            if (baiduMap != null) {
                baiduMap.addOverlay(circleOptionsRadius);
            }
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider
    public void followUser(boolean follow) {
        this.followUser = follow;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider
    public BaiduMap getBaiduMap() {
        BaiduMap map;
        if (EmulatorUtil.INSTANCE.isEmulatorDevice(this.context)) {
            TextureMapView textureMapView = this.textureMapView;
            Intrinsics.checkNotNull(textureMapView);
            map = textureMapView.getMap();
        } else {
            MapView mapView = this.mapView;
            Intrinsics.checkNotNull(mapView);
            map = mapView.getMap();
        }
        Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
        return map;
    }

    protected int getLocationScanSpan() {
        return 1000;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider
    public ViewGroup getMapView() {
        ViewGroup viewGroup = EmulatorUtil.INSTANCE.isEmulatorDevice(this.context) ? this.textureMapView : this.mapView;
        Intrinsics.checkNotNull(viewGroup);
        return viewGroup;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider
    public int mapLayoutResourceId() {
        return R.layout.fragment_baidumap;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider
    public void moveCamera(final LatitudeLongitude center, final float zoom) {
        Intrinsics.checkNotNullParameter(center, "center");
        getMapView().post(new Runnable() { // from class: com.disney.wdpro.facilityui.maps.provider.baidu.BaiduMapProvider$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                BaiduMapProvider.moveCamera$lambda$4(center, zoom, this);
            }
        });
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider
    public void moveCamera(final LatitudeLongitudeBounds bounds, final int padding) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        getMapView().post(new Runnable() { // from class: com.disney.wdpro.facilityui.maps.provider.baidu.BaiduMapProvider$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                BaiduMapProvider.moveCamera$lambda$5(this.f$0, bounds, padding);
            }
        });
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider
    public void onCreate(Bundle savedInstanceState, View view) {
        UiSettings uiSettings;
        UiSettings uiSettings2;
        UiSettings uiSettings3;
        Intrinsics.checkNotNullParameter(view, "view");
        initBaiduMapSDK();
        initMapView(view);
        BaiduMap baiduMap = this.baiduMap;
        if (baiduMap != null) {
            baiduMap.setOnMapLoadedCallback(this);
        }
        BaiduMap baiduMap2 = this.baiduMap;
        if (baiduMap2 != null && (uiSettings3 = baiduMap2.getUiSettings()) != null) {
            uiSettings3.setRotateGesturesEnabled(false);
        }
        BaiduMap baiduMap3 = this.baiduMap;
        if (baiduMap3 != null && (uiSettings2 = baiduMap3.getUiSettings()) != null) {
            uiSettings2.setCompassEnabled(false);
        }
        BaiduMap baiduMap4 = this.baiduMap;
        if (baiduMap4 != null && (uiSettings = baiduMap4.getUiSettings()) != null) {
            uiSettings.setOverlookingGesturesEnabled(false);
        }
        BaiduMap baiduMap5 = this.baiduMap;
        if (baiduMap5 != null) {
            baiduMap5.setMaxAndMinZoomLevel(this.mapConfiguration.getMaxZoom(), this.mapConfiguration.getMinZoom());
        }
        BaiduMap baiduMap6 = this.baiduMap;
        if (baiduMap6 != null) {
            baiduMap6.showMapPoi(false);
        }
        LatLng latLng = new LatLng(this.mapConfiguration.getDefLat(), this.mapConfiguration.getDefLng());
        BaiduMap baiduMap7 = this.baiduMap;
        if (baiduMap7 != null) {
            baiduMap7.setMapStatus(MapStatusUpdateFactory.newLatLngZoom(latLng, this.mapConfiguration.getDefaultInitialZoom()));
        }
        TileOverlayOptions tileOverlayOptions = new TileOverlayOptions();
        tileOverlayOptions.tileProvider(this.tileProvider).setMaxTileTmp(this.context.getResources().getInteger(R.integer.max_tile_size));
        BaiduMap baiduMap8 = this.baiduMap;
        if (baiduMap8 != null) {
            baiduMap8.addTileLayer(tileOverlayOptions);
        }
        BaiduClusterManager baiduClusterManager = new BaiduClusterManager(this.context, this.baiduMap, this.analyticsHelper, this.mapConfiguration, this.schedulesAndWaitTimesWrapper, this.facilityStatusRule, this.authenticationManager, this.acpUtils);
        this.finderClusterManager = baiduClusterManager;
        baiduClusterManager.setRenderer(new BaiduClusterRenderer(this.context, this.baiduMap, this.finderClusterManager));
        BaiduMap baiduMap9 = this.baiduMap;
        if (baiduMap9 != null) {
            baiduMap9.setOnMapStatusChangeListener(this.finderClusterManager);
        }
        BaiduMap baiduMap10 = this.baiduMap;
        if (baiduMap10 != null) {
            baiduMap10.setOnMarkerClickListener(this.finderClusterManager);
        }
        BaiduMap baiduMap11 = this.baiduMap;
        if (baiduMap11 != null) {
            baiduMap11.setMyLocationEnabled(true);
        }
        LocationClient.setAgreePrivacy(true);
        try {
            this.locationClient = new LocationClient(this.context.getApplicationContext());
        } catch (Exception e) {
            e.getMessage();
        }
        LocationClient locationClient = this.locationClient;
        if (locationClient != null) {
            if (locationClient != null) {
                locationClient.setLocOption(buildLocationClientOption(getLocationScanSpan()));
            }
            LocationClient locationClient2 = this.locationClient;
            if (locationClient2 != null) {
                locationClient2.registerLocationListener(this);
            }
        }
        initMyLocationSensor();
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider
    public void onDestroy() {
        if (EmulatorUtil.INSTANCE.isEmulatorDevice(this.context)) {
            TextureMapView textureMapView = this.textureMapView;
            if (textureMapView != null) {
                textureMapView.onDestroy();
            }
        } else {
            MapView mapView = this.mapView;
            if (mapView != null) {
                mapView.onDestroy();
            }
        }
        LocationClient locationClient = this.locationClient;
        if (locationClient != null && locationClient != null) {
            locationClient.unRegisterLocationListener(this);
        }
        cleanRouteRes();
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider
    public void onHiddenChanged(boolean hidden) {
        if (this.baiduMap != null) {
            setMyLocationEnabled(!hidden);
        }
        initMyLocationConfiguration();
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider
    public void onItemClick(BaiduFinderClusterItem currentMarkerItem) {
        Intrinsics.checkNotNullParameter(currentMarkerItem, "currentMarkerItem");
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider
    public void onLowMemory() {
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMapLoadedCallback
    public void onMapLoaded() {
        BaiduMap baiduMap = this.baiduMap;
        if (baiduMap != null) {
            baiduMap.setMapType(3);
        }
        BaseMapProvider.MapLoadedListener mapLoadedListener = this.mapLoadedListener;
        if (mapLoadedListener != null) {
            mapLoadedListener.onMapLoaded();
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider
    public void onPause() {
        setMyLocationEnabled(false);
        OrientationSensorListener orientationSensorListener = this.orientationSensorListener;
        if (orientationSensorListener == null || orientationSensorListener == null) {
            return;
        }
        orientationSensorListener.stop();
    }

    @Override // com.baidu.location.BDAbstractLocationListener
    public void onReceiveLocation(BDLocation location) {
        Intrinsics.checkNotNullParameter(location, "location");
        if (Double.compare(location.getLatitude(), location.getLongitude()) != 0) {
            double latitude = location.getLatitude();
            double longitude = location.getLongitude();
            if (this.mapConfiguration.getDestinationPropertyBounds().contains(new LatitudeLongitude(latitude, longitude))) {
                MyLocationData myLocationDataBuild = new MyLocationData.Builder().direction(this.mLastX).latitude(latitude).longitude(longitude).accuracy(location.getRadius()).build();
                BaiduMap baiduMap = this.baiduMap;
                if (baiduMap != null) {
                    baiduMap.setMyLocationData(myLocationDataBuild);
                }
                if (this.followUser || this.centerOnUserLocation) {
                    this.centerOnUserLocation = false;
                    centerOnUserLocation();
                }
            }
            Location location2 = new Location("gps");
            location2.setLatitude(latitude);
            location2.setLongitude(longitude);
            updateInParkStatusAndUserLocation(location2);
            LocationChangeListener locationChangeListener = this.locationListener;
            if (locationChangeListener != null) {
                locationChangeListener.onLocationChange(location2);
            }
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider
    public void onResume() {
        if (EmulatorUtil.INSTANCE.isEmulatorDevice(this.context)) {
            TextureMapView textureMapView = this.textureMapView;
            if (textureMapView != null) {
                textureMapView.onResume();
            }
        } else {
            MapView mapView = this.mapView;
            if (mapView != null) {
                mapView.onResume();
            }
        }
        switchScanSpan(this.isInDisneyBounds ? getLocationScanSpan() : this.outOfParkScanSpan);
        setMyLocationEnabled(true);
        OrientationSensorListener orientationSensorListener = this.orientationSensorListener;
        if (orientationSensorListener != null && orientationSensorListener != null) {
            orientationSensorListener.start();
        }
        initMyLocationConfiguration();
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider
    public void refreshPinSelectedStatus() {
        BaiduClusterManager baiduClusterManager = this.finderClusterManager;
        if (baiduClusterManager != null) {
            baiduClusterManager.hideInfoWindow();
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.BaseMapProvider
    public void reloadWaitTimes() {
        BaiduClusterManager baiduClusterManager = this.finderClusterManager;
        if (baiduClusterManager != null) {
            baiduClusterManager.reloadWaitTimes();
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.BaseMapProvider
    public void setFacilities(ImmutableListMultimap<LatitudeLongitude, FinderItem> facilities) {
        Intrinsics.checkNotNullParameter(facilities, "facilities");
        setFacilities(facilities, null);
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.BaseMapProvider
    public void setFacilities(ImmutableListMultimap<LatitudeLongitude, FinderItem> facilities, FinderItem selectFinderItem) {
        Intrinsics.checkNotNullParameter(facilities, "facilities");
        ImmutableListMultimap<LatitudeLongitude, FinderItem> immutableListMultimap = this.facilities;
        if (immutableListMultimap == null || !Intrinsics.areEqual(immutableListMultimap, facilities)) {
            this.facilities = facilities;
            ImmutableListMultimap.Builder builder = ImmutableListMultimap.builder();
            UnmodifiableIterator<LatitudeLongitude> it = facilities.keys().iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                LatitudeLongitude next = it.next();
                LatLng latLng = new LatLng(next.getLatitude(), next.getLongitude());
                UnmodifiableIterator<FinderItem> it2 = facilities.get(next).iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    builder.put(latLng, it2.next());
                }
            }
            if (selectFinderItem == null) {
                BaiduClusterManager baiduClusterManager = this.finderClusterManager;
                if (baiduClusterManager != null) {
                    baiduClusterManager.setFacilities(builder.build());
                    return;
                }
                return;
            }
            BaiduClusterManager baiduClusterManager2 = this.finderClusterManager;
            if (baiduClusterManager2 != null) {
                baiduClusterManager2.setFacilities(builder.build(), selectFinderItem);
            }
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.BaseMapProvider
    public void setInfoWindowAdapter(BaseMapProvider.InfoWindowAdapter infoWindowAdapter) {
        Intrinsics.checkNotNullParameter(infoWindowAdapter, "infoWindowAdapter");
        BaiduClusterManager baiduClusterManager = this.finderClusterManager;
        if (baiduClusterManager != null) {
            baiduClusterManager.setInfoWindowAdapter(infoWindowAdapter);
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider
    public void setLocationChangeListener(LocationChangeListener listener) {
        this.locationListener = listener;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.BaseMapProvider
    public void setMapChangeListener(MapChangeListener mapChangeListener) {
        Intrinsics.checkNotNullParameter(mapChangeListener, "mapChangeListener");
        BaiduClusterManager baiduClusterManager = this.finderClusterManager;
        if (baiduClusterManager == null || baiduClusterManager == null) {
            return;
        }
        baiduClusterManager.setMapChangeListener(mapChangeListener);
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.BaseMapProvider
    public void setMapLoadedListener(BaseMapProvider.MapLoadedListener mapLoadedListener) {
        Intrinsics.checkNotNullParameter(mapLoadedListener, "mapLoadedListener");
        this.mapLoadedListener = mapLoadedListener;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider
    public void setMapTypeEnum(MapTypeEnum mapTypeEnum) {
        Intrinsics.checkNotNullParameter(mapTypeEnum, "mapTypeEnum");
        this.mapTypeEnum = mapTypeEnum;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.BaseMapProvider
    public void setMarkerWithInfoWindow(DisneyMarker marker, View infoWindow) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(infoWindow, "infoWindow");
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider
    public void setMyLocationEnabled(boolean enabled) {
        LocationClient locationClient;
        LocationClient locationClient2 = this.locationClient;
        if (locationClient2 == null) {
            return;
        }
        if (!enabled) {
            if (locationClient2 != null) {
                locationClient2.stop();
            }
        } else {
            if (locationClient2 == null || locationClient2.isStarted() || (locationClient = this.locationClient) == null) {
                return;
            }
            locationClient.start();
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.BaseMapProvider
    public void setOnFacilitySelectedListener(OnFinderClusterItemSelectedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        BaiduClusterManager baiduClusterManager = this.finderClusterManager;
        if (baiduClusterManager != null) {
            baiduClusterManager.setOnFacilitySelectedListener(listener);
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.BaseMapProvider
    public void setOnInfoWindowClickListener(BaseMapProvider.OnInfoWindowClickListener onInfoWindowClickListener) {
        Intrinsics.checkNotNullParameter(onInfoWindowClickListener, "onInfoWindowClickListener");
        BaiduClusterManager baiduClusterManager = this.finderClusterManager;
        if (baiduClusterManager != null) {
            baiduClusterManager.setInfoWindowClickListener(onInfoWindowClickListener);
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider
    public void setOnMapClickListener(final MapProvider.OnMapClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        BaiduMap baiduMap = this.baiduMap;
        if (baiduMap != null) {
            baiduMap.setOnMapClickListener(new BaiduMap.OnMapClickListener() { // from class: com.disney.wdpro.facilityui.maps.provider.baidu.BaiduMapProvider.setOnMapClickListener.1
                @Override // com.baidu.mapapi.map.BaiduMap.OnMapClickListener
                public void onMapClick(LatLng latLng) {
                    Intrinsics.checkNotNullParameter(latLng, "latLng");
                    BaiduClusterManager baiduClusterManager = BaiduMapProvider.this.finderClusterManager;
                    if (baiduClusterManager != null) {
                        baiduClusterManager.onMapClick(latLng);
                    }
                    listener.onMapClicked(new LatitudeLongitude(latLng.latitude, latLng.longitude));
                }

                @Override // com.baidu.mapapi.map.BaiduMap.OnMapClickListener
                public void onMapPoiClick(MapPoi mapPoi) {
                    Intrinsics.checkNotNullParameter(mapPoi, "mapPoi");
                }
            });
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider
    public void setPadding(int left, int top, int right, int bottom) {
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.BaseMapProvider
    public void setPlanListMapFacilities(List<MyPlanMapMarkerBean> markerBeanList) {
        List<MyPlanMapMarkerBean> list = markerBeanList;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = markerBeanList.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            MyPlanMapMarkerBean myPlanMapMarkerBean = markerBeanList.get(size);
            MyPlanMapMarkerView myPlanMapMarkerView = new MyPlanMapMarkerView(this.context);
            myPlanMapMarkerView.setIndex(myPlanMapMarkerBean.getIndex());
            MarkerOptions markerOptionsIcon = new MarkerOptions().position(myPlanMapMarkerBean.getLatLng()).icon(myPlanMapMarkerView.getBitmapDescriptor());
            BaiduMap baiduMap = this.baiduMap;
            if (baiduMap != null) {
                baiduMap.addOverlay(markerOptionsIcon);
            }
        }
    }
}
