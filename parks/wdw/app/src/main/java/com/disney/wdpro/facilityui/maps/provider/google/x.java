package com.disney.wdpro.facilityui.maps.provider.google;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facilityui.k2;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationListener;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.LocationSource;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.maps.model.TileOverlay;
import com.google.android.gms.maps.model.TileOverlayOptions;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001a\b&\u0018\u0000 Ä\u00012\u00020\u00012\u00020\u0002:\bÅ\u0001Æ\u0001Ç\u0001È\u0001B9\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b\"\u0010#J-\u0010*\u001a\u00020\u00132\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u0011H\u0016¢\u0006\u0004\b-\u0010\u001eJ\r\u0010.\u001a\u00020\u0011¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\u00132\u0006\u00101\u001a\u000200H\u0014¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b4\u00105J\u001f\u00104\u001a\u00020\u00132\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b4\u0010:J'\u00104\u001a\u00020\u00132\u0006\u00107\u001a\u0002062\u0006\u0010;\u001a\u0002082\u0006\u0010<\u001a\u000208H\u0016¢\u0006\u0004\b4\u0010=J\u0017\u0010@\u001a\u00020\u00132\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\bB\u0010\u001eJ\u0019\u0010D\u001a\u00020\u00132\b\u0010C\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0013H\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0013H\u0016¢\u0006\u0004\bH\u0010GJ\u000f\u0010I\u001a\u00020\u0013H\u0016¢\u0006\u0004\bI\u0010GJ\u000f\u0010J\u001a\u00020\u0013H\u0016¢\u0006\u0004\bJ\u0010GJ\u000f\u0010K\u001a\u00020\u0013H\u0016¢\u0006\u0004\bK\u0010GJ\u000f\u0010L\u001a\u00020\u0013H\u0016¢\u0006\u0004\bL\u0010GJ/\u0010Q\u001a\u00020\u00132\u0006\u0010M\u001a\u0002082\u0006\u0010N\u001a\u0002082\u0006\u0010O\u001a\u0002082\u0006\u0010P\u001a\u000208H\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020\u00132\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010U\u001a\u00020\u0013H\u0016¢\u0006\u0004\bU\u0010GJ\u0011\u0010X\u001a\u0004\u0018\u00010WH\u0016¢\u0006\u0004\bX\u0010YJ\u0011\u0010[\u001a\u0004\u0018\u00010ZH\u0016¢\u0006\u0004\b[\u0010\\J\u0019\u0010_\u001a\u00020\u00132\b\u0010^\u001a\u0004\u0018\u00010]H\u0016¢\u0006\u0004\b_\u0010`J#\u0010d\u001a\u00020\u00132\b\u0010b\u001a\u0004\u0018\u00010a2\b\u0010c\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\bd\u0010eJ\u0019\u0010f\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\bf\u0010gJ\u0019\u0010j\u001a\u00020\u00132\b\u0010i\u001a\u0004\u0018\u00010hH\u0016¢\u0006\u0004\bj\u0010kJ\u0019\u0010n\u001a\u00020\u00132\b\u0010m\u001a\u0004\u0018\u00010lH\u0016¢\u0006\u0004\bn\u0010oJ\u001d\u0010r\u001a\b\u0012\u0004\u0012\u00020q0p2\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\br\u0010sJ\u001d\u0010u\u001a\b\u0012\u0004\u0012\u00020q0t2\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\bu\u0010vJ\u0015\u0010x\u001a\b\u0012\u0004\u0012\u00020q0wH&¢\u0006\u0004\bx\u0010yJ\u0017\u0010{\u001a\u00020\u00132\u0006\u0010b\u001a\u00020zH&¢\u0006\u0004\b{\u0010|R\u0014\u0010\u0004\u001a\u00020\u00038\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010}R\u0014\u0010\u0006\u001a\u00020\u00058\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010~R\u0014\u0010\b\u001a\u00020\u00078\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u007fR\u0015\u0010\n\u001a\u00020\t8\u0004X\u0085\u0004¢\u0006\u0007\n\u0005\b\n\u0010\u0080\u0001R\u0015\u0010\f\u001a\u00020\u000b8\u0004X\u0085\u0004¢\u0006\u0007\n\u0005\b\f\u0010\u0081\u0001R\u001f\u0010\u0082\u0001\u001a\u0002088\u0006X\u0086D¢\u0006\u0010\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001f\u0010\u0086\u0001\u001a\u00020\u00188\u0006X\u0086D¢\u0006\u0010\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R,\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008a\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R,\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0014@\u0014X\u0094\u000e¢\u0006\u0018\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001c\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001c\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R,\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u009e\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001\"\u0006\b£\u0001\u0010¤\u0001R,\u0010¦\u0001\u001a\u0005\u0018\u00010¥\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R'\u0010¬\u0001\u001a\u00020\u00118\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0006\b¬\u0001\u0010¡\u0001\u001a\u0005\b\u00ad\u0001\u0010/\"\u0005\b®\u0001\u0010\u001eR,\u0010°\u0001\u001a\u0005\u0018\u00010¯\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b°\u0001\u0010±\u0001\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R1\u0010¶\u0001\u001a\n\u0012\u0004\u0012\u00020q\u0018\u00010p8\u0014@\u0014X\u0094\u000e¢\u0006\u0018\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R1\u0010¼\u0001\u001a\n\u0012\u0004\u0012\u00020q\u0018\u00010t8\u0014@\u0014X\u0094\u000e¢\u0006\u0018\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\bÀ\u0001\u0010Á\u0001R\u001b\u0010Â\u0001\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001¨\u0006É\u0001"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/provider/google/x;", "Lcom/disney/wdpro/facilityui/maps/provider/h;", "Lcom/disney/wdpro/facilityui/maps/provider/b;", "Lcom/disney/wdpro/facilityui/maps/r;", "mapConfiguration", "Lfp/a;", "tileProvider", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "<init>", "(Lcom/disney/wdpro/facilityui/maps/r;Lfp/a;Lcom/disney/wdpro/analytics/k;Landroid/content/Context;Lcom/disney/wdpro/commons/config/LiveConfigurations;)V", "Lcom/google/android/gms/maps/GoogleMap;", dp.c.GOOGLE_MAPS_DISABLED_LOB_ID, "", "enabled", "", "V", "(Lcom/google/android/gms/maps/GoogleMap;Z)V", "Lcom/disney/wdpro/commons/utils/p;", "center", "", "zoom", "g0", "(Lcom/disney/wdpro/commons/utils/p;FLcom/google/android/gms/maps/GoogleMap;)V", "enable", "A0", "(Z)V", "Lcom/disney/wdpro/facilityui/maps/provider/a$a;", "infoWindowAdapter", "Lcom/google/android/gms/maps/GoogleMap$InfoWindowAdapter;", "Y", "(Lcom/disney/wdpro/facilityui/maps/provider/a$a;)Lcom/google/android/gms/maps/GoogleMap$InfoWindowAdapter;", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "view", "Landroidx/lifecycle/e0;", "lifecycleOwner", "onCreate", "(Landroid/os/Bundle;Landroid/view/View;Landroidx/lifecycle/e0;)V", "hidden", "onHiddenChanged", "f0", "()Z", "Lcom/google/android/gms/location/LocationResult;", "location", "p0", "(Lcom/google/android/gms/location/LocationResult;)V", "moveCamera", "(Lcom/disney/wdpro/commons/utils/p;F)V", "Lcom/disney/wdpro/commons/utils/q;", "bounds", "", "padding", "(Lcom/disney/wdpro/commons/utils/q;I)V", "width", "height", "(Lcom/disney/wdpro/commons/utils/q;II)V", "Lcom/disney/wdpro/facilityui/maps/provider/h$a;", "listener", "setOnMapClickListener", "(Lcom/disney/wdpro/facilityui/maps/provider/h$a;)V", "setMyLocationEnabled", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "onPause", "()V", "onResume", "onStart", "onStop", "onDestroy", "onLowMemory", "left", "top", "right", "bottom", "setPadding", "(IIII)V", "displayBounds", "(Lcom/disney/wdpro/commons/utils/q;)V", "centerOnUserLocation", "(F)V", "Landroid/view/ViewGroup;", "getMapView", "()Landroid/view/ViewGroup;", "Lcom/google/android/gms/location/LocationRequest;", "a0", "()Lcom/google/android/gms/location/LocationRequest;", "Lcom/disney/wdpro/facilityui/maps/provider/g;", "locationChangeListener", "setLocationChangeListener", "(Lcom/disney/wdpro/facilityui/maps/provider/g;)V", "Lep/d;", "marker", "infoWindow", "setMarkerWithInfoWindow", "(Lep/d;Landroid/view/View;)V", "setInfoWindowAdapter", "(Lcom/disney/wdpro/facilityui/maps/provider/a$a;)V", "Lcom/disney/wdpro/facilityui/maps/provider/a$b;", "onInfoWindowClickListener", "setOnInfoWindowClickListener", "(Lcom/disney/wdpro/facilityui/maps/provider/a$b;)V", "Lcom/disney/wdpro/facilityui/maps/provider/h$b;", "provider", "setZoomLevelProvider", "(Lcom/disney/wdpro/facilityui/maps/provider/h$b;)V", "Lld0/c;", "Lld0/b;", "S", "(Lcom/google/android/gms/maps/GoogleMap;)Lld0/c;", "Lcom/disney/wdpro/facilityui/maps/provider/google/a;", "T", "(Lcom/google/android/gms/maps/GoogleMap;)Lcom/disney/wdpro/facilityui/maps/provider/google/a;", "Lcom/google/maps/android/clustering/algo/b;", "X", "()Lcom/google/maps/android/clustering/algo/b;", "Lcom/google/android/gms/maps/model/Marker;", "o0", "(Lcom/google/android/gms/maps/model/Marker;)V", "Lcom/disney/wdpro/facilityui/maps/r;", "Lfp/a;", "Lcom/disney/wdpro/analytics/k;", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "LOCATION_UPDATE_INTERVAL", "I", "getLOCATION_UPDATE_INTERVAL", "()I", "CLUSTER_ZOOM_INCREMENT", "F", "W", "()F", "Lcom/google/android/gms/maps/MapView;", "mapView", "Lcom/google/android/gms/maps/MapView;", "d0", "()Lcom/google/android/gms/maps/MapView;", "s0", "(Lcom/google/android/gms/maps/MapView;)V", "Lcom/disney/wdpro/facilityui/maps/provider/google/GoogleMapWrapperLayout;", "mapWrapperLayout", "Lcom/disney/wdpro/facilityui/maps/provider/google/GoogleMapWrapperLayout;", "e0", "()Lcom/disney/wdpro/facilityui/maps/provider/google/GoogleMapWrapperLayout;", "t0", "(Lcom/disney/wdpro/facilityui/maps/provider/google/GoogleMapWrapperLayout;)V", "Lcom/google/android/gms/maps/model/TileOverlay;", "tileOverlay", "Lcom/google/android/gms/maps/model/TileOverlay;", "Lcom/disney/wdpro/facilityui/maps/tiles/a;", "tileVersionObserver", "Lcom/disney/wdpro/facilityui/maps/tiles/a;", "Lcom/disney/wdpro/facilityui/maps/provider/google/x$b;", "locationListener", "Lcom/disney/wdpro/facilityui/maps/provider/google/x$b;", "Z", "()Lcom/disney/wdpro/facilityui/maps/provider/google/x$b;", "setLocationListener", "(Lcom/disney/wdpro/facilityui/maps/provider/google/x$b;)V", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "mLocationProviderClient", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "getMLocationProviderClient", "()Lcom/google/android/gms/location/FusedLocationProviderClient;", "setMLocationProviderClient", "(Lcom/google/android/gms/location/FusedLocationProviderClient;)V", "hiddenState", "getHiddenState", "setHiddenState", "Lcom/disney/wdpro/facilityui/maps/provider/google/x$d;", "locationSource", "Lcom/disney/wdpro/facilityui/maps/provider/google/x$d;", "b0", "()Lcom/disney/wdpro/facilityui/maps/provider/google/x$d;", "setLocationSource", "(Lcom/disney/wdpro/facilityui/maps/provider/google/x$d;)V", "mClusterManager", "Lld0/c;", "getMClusterManager", "()Lld0/c;", "setMClusterManager", "(Lld0/c;)V", "mClusterRenderer", "Lcom/disney/wdpro/facilityui/maps/provider/google/a;", "c0", "()Lcom/disney/wdpro/facilityui/maps/provider/google/a;", "setMClusterRenderer", "(Lcom/disney/wdpro/facilityui/maps/provider/google/a;)V", "zoomLevelProvider", "Lcom/disney/wdpro/facilityui/maps/provider/h$b;", "Companion", "a", "d", "b", "c", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class x implements com.disney.wdpro.facilityui.maps.provider.h, com.disney.wdpro.facilityui.maps.provider.b {
    private static final long WAIT_FOR_MAP_TO_BE_READY_DELAY = 300;
    private final float CLUSTER_ZOOM_INCREMENT;
    private final int LOCATION_UPDATE_INTERVAL;

    @JvmField
    @NotNull
    protected final com.disney.wdpro.analytics.k analyticsHelper;

    @JvmField
    @NotNull
    protected final Context context;
    private boolean hiddenState;

    @JvmField
    @NotNull
    protected final LiveConfigurations liveConfigurations;

    @Nullable
    private b locationListener;

    @Nullable
    private d locationSource;

    @Nullable
    private ld0.c<ld0.b> mClusterManager;

    @Nullable
    private a<ld0.b> mClusterRenderer;

    @Nullable
    private FusedLocationProviderClient mLocationProviderClient;

    @JvmField
    @NotNull
    protected final com.disney.wdpro.facilityui.maps.r mapConfiguration;

    @Nullable
    private MapView mapView;

    @Nullable
    private GoogleMapWrapperLayout mapWrapperLayout;

    @Nullable
    private volatile TileOverlay tileOverlay;

    @JvmField
    @NotNull
    protected final fp.a tileProvider;

    @Nullable
    private com.disney.wdpro.facilityui.maps.tiles.a tileVersionObserver;

    @Nullable
    private com.disney.wdpro.facilityui.maps.provider.h.b zoomLevelProvider;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/provider/google/x$b;", "Lcom/google/android/gms/location/LocationListener;", "Lcom/disney/wdpro/facilityui/maps/provider/g;", "locationChangeListenerRef", "<init>", "(Lcom/disney/wdpro/facilityui/maps/provider/g;)V", "Landroid/location/Location;", "location", "", "onLocationChanged", "(Landroid/location/Location;)V", "Lcom/disney/wdpro/facilityui/maps/provider/g;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    protected static final class b implements LocationListener {

        @NotNull
        private final com.disney.wdpro.facilityui.maps.provider.g locationChangeListenerRef;

        public b(@NotNull com.disney.wdpro.facilityui.maps.provider.g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "locationChangeListenerRef");
            this.locationChangeListenerRef = gVar;
        }

        public void onLocationChanged(@NotNull Location location) {
            Intrinsics.checkNotNullParameter(location, "location");
            this.locationChangeListenerRef.onLocationChange(location);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/provider/google/x$c;", "Lep/d;", "Lcom/google/android/gms/maps/model/Marker;", "marker", "<init>", "(Lcom/google/android/gms/maps/model/Marker;)V", "", "b", "()Z", "", "c", "()V", "a", "Lcom/google/android/gms/maps/model/Marker;", "d", "()Lcom/google/android/gms/maps/model/Marker;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class c implements ep.d {

        @NotNull
        private final Marker marker;

        public c(@NotNull Marker marker) {
            Intrinsics.checkNotNullParameter(marker, "marker");
            this.marker = marker;
        }

        @Override // ep.d
        public void a() {
            this.marker.hideInfoWindow();
        }

        @Override // ep.d
        public boolean b() {
            return this.marker.isInfoWindowShown();
        }

        @Override // ep.d
        public void c() {
            this.marker.showInfoWindow();
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final Marker getMarker() {
            return this.marker;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/provider/google/x$d;", "Lcom/google/android/gms/location/LocationCallback;", "Lcom/google/android/gms/maps/LocationSource;", "Lcom/disney/wdpro/facilityui/maps/provider/google/x;", "provider", "<init>", "(Lcom/disney/wdpro/facilityui/maps/provider/google/x;)V", "Lcom/google/android/gms/maps/LocationSource$OnLocationChangedListener;", "onLocationChangedListener", "", "activate", "(Lcom/google/android/gms/maps/LocationSource$OnLocationChangedListener;)V", "deactivate", "()V", "Lcom/google/android/gms/location/LocationResult;", "location", "onLocationResult", "(Lcom/google/android/gms/location/LocationResult;)V", "mListener", "Lcom/google/android/gms/maps/LocationSource$OnLocationChangedListener;", "Ljava/lang/ref/WeakReference;", "providerRef", "Ljava/lang/ref/WeakReference;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    protected static final class d extends LocationCallback implements LocationSource {

        @Nullable
        private LocationSource.OnLocationChangedListener mListener;

        @NotNull
        private final WeakReference<x> providerRef;

        public d(@NotNull x xVar) {
            Intrinsics.checkNotNullParameter(xVar, "provider");
            this.providerRef = new WeakReference<>(xVar);
        }

        public void activate(@NotNull LocationSource.OnLocationChangedListener onLocationChangedListener) {
            Intrinsics.checkNotNullParameter(onLocationChangedListener, "onLocationChangedListener");
            this.mListener = onLocationChangedListener;
        }

        public void deactivate() {
            this.mListener = null;
        }

        public void onLocationResult(@NotNull LocationResult location) {
            Intrinsics.checkNotNullParameter(location, "location");
            Location lastLocation = location.getLastLocation();
            LocationSource.OnLocationChangedListener onLocationChangedListener = this.mListener;
            if (onLocationChangedListener != null && lastLocation != null) {
                Intrinsics.checkNotNull(onLocationChangedListener);
                onLocationChangedListener.onLocationChanged(lastLocation);
            }
            x xVar = this.providerRef.get();
            if (xVar != null) {
                xVar.p0(location);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/disney/wdpro/facilityui/maps/provider/google/x$e", "Lcom/google/android/gms/maps/GoogleMap$InfoWindowAdapter;", "Lcom/google/android/gms/maps/model/Marker;", "marker", "Landroid/view/View;", "getInfoWindow", "(Lcom/google/android/gms/maps/model/Marker;)Landroid/view/View;", "getInfoContents", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements GoogleMap.InfoWindowAdapter {
        final /* synthetic */ com.disney.wdpro.facilityui.maps.provider.a.InterfaceC0022a $infoWindowAdapter;

        e(com.disney.wdpro.facilityui.maps.provider.a.InterfaceC0022a interfaceC0022a) {
            this.$infoWindowAdapter = interfaceC0022a;
        }

        public View getInfoContents(Marker marker) {
            Intrinsics.checkNotNullParameter(marker, "marker");
            com.disney.wdpro.facilityui.maps.provider.a.InterfaceC0022a interfaceC0022a = this.$infoWindowAdapter;
            if (interfaceC0022a != null) {
                return interfaceC0022a.m();
            }
            return null;
        }

        public View getInfoWindow(Marker marker) {
            Intrinsics.checkNotNullParameter(marker, "marker");
            com.disney.wdpro.facilityui.maps.provider.a.InterfaceC0022a interfaceC0022a = this.$infoWindowAdapter;
            if (interfaceC0022a != null) {
                return interfaceC0022a.getInfoWindow(new c(marker));
            }
            return null;
        }
    }

    public x(@NotNull com.disney.wdpro.facilityui.maps.r rVar, @NotNull fp.a aVar, @NotNull com.disney.wdpro.analytics.k kVar, @NotNull Context context, @NotNull LiveConfigurations liveConfigurations) {
        Intrinsics.checkNotNullParameter(rVar, "mapConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "tileProvider");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        this.mapConfiguration = rVar;
        this.tileProvider = aVar;
        this.analyticsHelper = kVar;
        this.context = context;
        this.liveConfigurations = liveConfigurations;
        this.LOCATION_UPDATE_INTERVAL = t0.LOCATION_UPDATE_INTERVAL;
        this.CLUSTER_ZOOM_INCREMENT = 2.0f;
    }

    private final void A0(boolean enable) {
        LocationRequest locationRequestA0 = a0();
        d dVar = this.locationSource;
        if (dVar != null) {
            if (!enable || !f0() || locationRequestA0 == null) {
                FusedLocationProviderClient fusedLocationProviderClient = this.mLocationProviderClient;
                if (fusedLocationProviderClient != null) {
                    fusedLocationProviderClient.removeLocationUpdates(dVar);
                    return;
                }
                return;
            }
            try {
                FusedLocationProviderClient fusedLocationProviderClient2 = this.mLocationProviderClient;
                if (fusedLocationProviderClient2 != null) {
                    fusedLocationProviderClient2.requestLocationUpdates(locationRequestA0, dVar, Looper.getMainLooper());
                }
            } catch (SecurityException e2) {
                String message = e2.getMessage();
                StringBuilder sb = new StringBuilder();
                sb.append("CommonMapProvider - SecurityPermissionException: ");
                sb.append(message);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(final x xVar, final float f, GoogleMap googleMap) {
        Task lastLocation;
        Intrinsics.checkNotNullParameter(googleMap, "it");
        if (xVar.f0()) {
            try {
                FusedLocationProviderClient fusedLocationProviderClient = xVar.mLocationProviderClient;
                if (fusedLocationProviderClient == null || (lastLocation = fusedLocationProviderClient.getLastLocation()) == null) {
                    return;
                }
                MapView mapView = xVar.getMapView();
                Intrinsics.checkNotNull(mapView);
                Context context = mapView.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                final Function1 function1 = new Function1() { // from class: com.disney.wdpro.facilityui.maps.provider.google.l
                    public final Object invoke(Object obj) {
                        return x.N(this.a, f, (Location) obj);
                    }
                };
                lastLocation.addOnSuccessListener((Activity) context, new OnSuccessListener() { // from class: com.disney.wdpro.facilityui.maps.provider.google.n
                    public final void onSuccess(Object obj) {
                        x.O(function1, obj);
                    }
                });
            } catch (SecurityException e2) {
                e2.getMessage();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N(x xVar, float f, Location location) {
        if (location != null) {
            xVar.moveCamera(new com.disney.wdpro.commons.utils.p(location.getLatitude(), location.getLongitude()), f);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(x xVar, final GoogleMap googleMap) {
        Task lastLocation;
        Intrinsics.checkNotNullParameter(googleMap, dp.c.GOOGLE_MAPS_DISABLED_LOB_ID);
        if (xVar.f0()) {
            try {
                FusedLocationProviderClient fusedLocationProviderClient = xVar.mLocationProviderClient;
                if (fusedLocationProviderClient == null || (lastLocation = fusedLocationProviderClient.getLastLocation()) == null) {
                    return;
                }
                MapView mapView = xVar.getMapView();
                Intrinsics.checkNotNull(mapView);
                Context context = mapView.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                final Function1 function1 = new Function1() { // from class: com.disney.wdpro.facilityui.maps.provider.google.e
                    public final Object invoke(Object obj) {
                        return x.Q(googleMap, (Location) obj);
                    }
                };
                lastLocation.addOnSuccessListener((Activity) context, new OnSuccessListener() { // from class: com.disney.wdpro.facilityui.maps.provider.google.f
                    public final void onSuccess(Object obj) {
                        x.R(function1, obj);
                    }
                });
            } catch (SecurityException e2) {
                e2.getMessage();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q(GoogleMap googleMap, Location location) {
        if (location != null) {
            googleMap.animateCamera(CameraUpdateFactory.newLatLng(new LatLng(location.getLatitude(), location.getLongitude())));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(com.disney.wdpro.commons.utils.q qVar, GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, dp.c.GOOGLE_MAPS_DISABLED_LOB_ID);
        com.google.common.base.s.s(qVar);
        PolylineOptions polylineOptions = new PolylineOptions();
        com.disney.wdpro.commons.utils.p pVarC = qVar.c();
        Intrinsics.checkNotNullExpressionValue(pVarC, "getNortheast(...)");
        PolylineOptions polylineOptionsAdd = polylineOptions.add(com.disney.wdpro.facilityui.util.a0.b(pVarC)).add(new LatLng(qVar.d().getLatitude(), qVar.c().getLongitude()));
        com.disney.wdpro.commons.utils.p pVarD = qVar.d();
        Intrinsics.checkNotNullExpressionValue(pVarD, "getSouthwest(...)");
        PolylineOptions polylineOptionsAdd2 = polylineOptionsAdd.add(com.disney.wdpro.facilityui.util.a0.b(pVarD)).add(new LatLng(qVar.c().getLatitude(), qVar.d().getLongitude()));
        com.disney.wdpro.commons.utils.p pVarC2 = qVar.c();
        Intrinsics.checkNotNullExpressionValue(pVarC2, "getNortheast(...)");
        googleMap.addPolyline(polylineOptionsAdd2.add(com.disney.wdpro.facilityui.util.a0.b(pVarC2)).color(-65536).zIndex(1000.0f));
    }

    private final void V(GoogleMap googleMap, boolean enabled) {
        if (f0()) {
            try {
                googleMap.setMyLocationEnabled(enabled);
            } catch (SecurityException e2) {
                e2.getMessage();
            }
        }
    }

    private final GoogleMap.InfoWindowAdapter Y(com.disney.wdpro.facilityui.maps.provider.a.InterfaceC0022a infoWindowAdapter) {
        return new e(infoWindowAdapter);
    }

    private final void g0(com.disney.wdpro.commons.utils.p center, float zoom, GoogleMap googleMap) {
        CameraUpdate cameraUpdateNewLatLngZoom = CameraUpdateFactory.newLatLngZoom(com.disney.wdpro.facilityui.util.a0.b(center), zoom);
        Intrinsics.checkNotNullExpressionValue(cameraUpdateNewLatLngZoom, "newLatLngZoom(...)");
        googleMap.moveCamera(cameraUpdateNewLatLngZoom);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h0(x xVar, com.disney.wdpro.commons.utils.p pVar, float f, GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, dp.c.GOOGLE_MAPS_DISABLED_LOB_ID);
        xVar.g0(pVar, f, googleMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i0(x xVar, com.disney.wdpro.commons.utils.q qVar, int i) {
        xVar.moveCamera(qVar, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j0(com.disney.wdpro.commons.utils.q qVar, int i, GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, dp.c.GOOGLE_MAPS_DISABLED_LOB_ID);
        CameraUpdate cameraUpdateNewLatLngBounds = CameraUpdateFactory.newLatLngBounds(com.disney.wdpro.facilityui.util.a0.c(qVar), i);
        Intrinsics.checkNotNullExpressionValue(cameraUpdateNewLatLngBounds, "newLatLngBounds(...)");
        googleMap.animateCamera(cameraUpdateNewLatLngBounds);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k0(x xVar, com.disney.wdpro.commons.utils.q qVar, int i, int i2) {
        xVar.moveCamera(qVar, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l0(com.disney.wdpro.commons.utils.q qVar, int i, int i2, GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, dp.c.GOOGLE_MAPS_DISABLED_LOB_ID);
        CameraUpdate cameraUpdateNewLatLngBounds = CameraUpdateFactory.newLatLngBounds(com.disney.wdpro.facilityui.util.a0.c(qVar), i, i2, 0);
        Intrinsics.checkNotNullExpressionValue(cameraUpdateNewLatLngBounds, "newLatLngBounds(...)");
        googleMap.animateCamera(cameraUpdateNewLatLngBounds);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(final x xVar, Bundle bundle, GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, dp.c.GOOGLE_MAPS_DISABLED_LOB_ID);
        googleMap.setMapType(0);
        googleMap.setMaxZoomPreference(xVar.mapConfiguration.getMaxZoom());
        googleMap.getUiSettings().setZoomControlsEnabled(false);
        googleMap.getUiSettings().setZoomGesturesEnabled(true);
        googleMap.getUiSettings().setRotateGesturesEnabled(false);
        googleMap.getUiSettings().setTiltGesturesEnabled(false);
        googleMap.getUiSettings().setCompassEnabled(false);
        googleMap.getUiSettings().setIndoorLevelPickerEnabled(false);
        googleMap.getUiSettings().setMyLocationButtonEnabled(false);
        googleMap.getUiSettings().setMapToolbarEnabled(false);
        if (xVar.mapConfiguration.getMapPanningBounds() != null && xVar.mapConfiguration.getMapPanningBounds().d() != null && xVar.mapConfiguration.getMapPanningBounds().c() != null) {
            googleMap.setLatLngBoundsForCameraTarget(new LatLngBounds(new LatLng(xVar.mapConfiguration.getMapPanningBounds().d().getLatitude(), xVar.mapConfiguration.getMapPanningBounds().d().getLongitude()), new LatLng(xVar.mapConfiguration.getMapPanningBounds().c().getLatitude(), xVar.mapConfiguration.getMapPanningBounds().c().getLongitude())));
        }
        googleMap.setIndoorEnabled(false);
        xVar.V(googleMap, true);
        googleMap.setLocationSource(xVar.locationSource);
        TileOverlayOptions tileOverlayOptionsTileProvider = new TileOverlayOptions().tileProvider(xVar.tileProvider);
        Intrinsics.checkNotNullExpressionValue(tileOverlayOptionsTileProvider, "tileProvider(...)");
        tileOverlayOptionsTileProvider.fadeIn(true);
        xVar.tileOverlay = googleMap.addTileOverlay(tileOverlayOptionsTileProvider);
        com.disney.wdpro.facilityui.maps.tiles.a aVar = new com.disney.wdpro.facilityui.maps.tiles.a(xVar.liveConfigurations, new com.disney.wdpro.facilityui.maps.tiles.a.b() { // from class: com.disney.wdpro.facilityui.maps.provider.google.u
            @Override // com.disney.wdpro.facilityui.maps.tiles.a.b
            public final void a(String str) {
                x.n0(this.a, str);
            }
        });
        xVar.tileVersionObserver = aVar;
        aVar.c();
        ld0.c<ld0.b> cVarS = xVar.S(googleMap);
        cVarS.o(xVar.T(googleMap));
        cVarS.k(new com.google.maps.android.clustering.algo.e(xVar.X()));
        googleMap.setOnCameraIdleListener(cVarS);
        googleMap.setOnMarkerClickListener(cVarS);
        GoogleMapWrapperLayout mapWrapperLayout = xVar.getMapWrapperLayout();
        if (mapWrapperLayout != null) {
            mapWrapperLayout.a(googleMap);
        }
        if (bundle == null) {
            double defLat = xVar.mapConfiguration.getDefLat();
            double defLng = xVar.mapConfiguration.getDefLng();
            ExperienceInfo.DefaultLocation defaultLocation = xVar.liveConfigurations.getDefaultLocation();
            if (com.disney.wdpro.facilityui.util.a0.a(defaultLocation)) {
                String latitude = defaultLocation != null ? defaultLocation.getLatitude() : null;
                Intrinsics.checkNotNull(latitude);
                defLat = Double.parseDouble(latitude);
                String longitude = defaultLocation.getLongitude();
                Intrinsics.checkNotNull(longitude);
                defLng = Double.parseDouble(longitude);
            }
            com.disney.wdpro.commons.utils.p pVar = new com.disney.wdpro.commons.utils.p(defLat, defLng);
            com.disney.wdpro.facilityui.maps.provider.h.b bVar = xVar.zoomLevelProvider;
            xVar.g0(pVar, bVar != null ? bVar.getZoomLevel() : xVar.mapConfiguration.getDefaultInitialZoom(), googleMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n0(x xVar, String str) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        xVar.tileProvider.b(xVar.mapConfiguration.getMapUrl());
        TileOverlay tileOverlay = xVar.tileOverlay;
        if (tileOverlay != null) {
            tileOverlay.clearTileCache();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(final x xVar, com.disney.wdpro.facilityui.maps.provider.a.InterfaceC0022a interfaceC0022a, GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, dp.c.GOOGLE_MAPS_DISABLED_LOB_ID);
        googleMap.setInfoWindowAdapter(xVar.Y(interfaceC0022a));
        googleMap.setOnInfoWindowCloseListener(new GoogleMap.OnInfoWindowCloseListener() { // from class: com.disney.wdpro.facilityui.maps.provider.google.o
            public final void onInfoWindowClose(Marker marker) {
                x.r0(this.a, marker);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r0(x xVar, Marker marker) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        xVar.o0(marker);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u0(boolean z, GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, dp.c.GOOGLE_MAPS_DISABLED_LOB_ID);
        try {
            googleMap.setMyLocationEnabled(z);
        } catch (SecurityException e2) {
            e2.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v0(final com.disney.wdpro.facilityui.maps.provider.a.b bVar, GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, dp.c.GOOGLE_MAPS_DISABLED_LOB_ID);
        googleMap.setOnInfoWindowClickListener(new GoogleMap.OnInfoWindowClickListener() { // from class: com.disney.wdpro.facilityui.maps.provider.google.j
            public final void onInfoWindowClick(Marker marker) {
                x.w0(bVar, marker);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w0(com.disney.wdpro.facilityui.maps.provider.a.b bVar, Marker marker) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        if (bVar != null) {
            bVar.s(new c(marker));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x0(final com.disney.wdpro.facilityui.maps.provider.h.a aVar, GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, dp.c.GOOGLE_MAPS_DISABLED_LOB_ID);
        googleMap.setOnMapClickListener(new GoogleMap.OnMapClickListener() { // from class: com.disney.wdpro.facilityui.maps.provider.google.k
            public final void onMapClick(LatLng latLng) {
                x.y0(aVar, latLng);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y0(com.disney.wdpro.facilityui.maps.provider.h.a aVar, LatLng latLng) {
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        aVar.a(new com.disney.wdpro.commons.utils.p(latLng.latitude, latLng.longitude));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z0(int i, int i2, int i3, int i4, GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, dp.c.GOOGLE_MAPS_DISABLED_LOB_ID);
        googleMap.setPadding(i, i2, i3, i4);
    }

    @NotNull
    public abstract ld0.c<ld0.b> S(@NotNull GoogleMap googleMap);

    @NotNull
    public abstract a<ld0.b> T(@NotNull GoogleMap googleMap);

    /* JADX INFO: renamed from: W, reason: from getter */
    public final float getCLUSTER_ZOOM_INCREMENT() {
        return this.CLUSTER_ZOOM_INCREMENT;
    }

    @NotNull
    public abstract com.google.maps.android.clustering.algo.b<ld0.b> X();

    @Nullable
    /* JADX INFO: renamed from: Z, reason: from getter */
    protected final b getLocationListener() {
        return this.locationListener;
    }

    @Nullable
    public LocationRequest a0() {
        LocationRequest locationRequest = new LocationRequest();
        locationRequest.setInterval(5000L);
        locationRequest.setFastestInterval(5000L);
        locationRequest.setPriority(100);
        return locationRequest;
    }

    @Nullable
    /* JADX INFO: renamed from: b0, reason: from getter */
    protected final d getLocationSource() {
        return this.locationSource;
    }

    @Nullable
    protected a<ld0.b> c0() {
        return this.mClusterRenderer;
    }

    public void centerOnUserLocation(final float zoom) {
        MapView mapView = getMapView();
        if (mapView != null) {
            mapView.getMapAsync(new OnMapReadyCallback() { // from class: com.disney.wdpro.facilityui.maps.provider.google.i
                public final void onMapReady(GoogleMap googleMap) {
                    x.M(this.a, zoom, googleMap);
                }
            });
        }
    }

    @Nullable
    /* JADX INFO: renamed from: d0, reason: from getter */
    public MapView getMapView() {
        return this.mapView;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void displayBounds(@NotNull final com.disney.wdpro.commons.utils.q bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        MapView mapView = getMapView();
        if (mapView != null) {
            mapView.getMapAsync(new OnMapReadyCallback() { // from class: com.disney.wdpro.facilityui.maps.provider.google.b
                public final void onMapReady(GoogleMap googleMap) {
                    x.U(bounds, googleMap);
                }
            });
        }
    }

    @Nullable
    /* JADX INFO: renamed from: e0, reason: from getter */
    protected GoogleMapWrapperLayout getMapWrapperLayout() {
        return this.mapWrapperLayout;
    }

    public final boolean f0() {
        return cn.g.e(this.context, cn.f.LOCATION);
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    @Nullable
    public ViewGroup getMapView() {
        return getMapView();
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void moveCamera(@NotNull final com.disney.wdpro.commons.utils.p center, final float zoom) {
        Intrinsics.checkNotNullParameter(center, "center");
        MapView mapView = getMapView();
        if (mapView != null) {
            mapView.getMapAsync(new OnMapReadyCallback() { // from class: com.disney.wdpro.facilityui.maps.provider.google.p
                public final void onMapReady(GoogleMap googleMap) {
                    x.h0(this.a, center, zoom, googleMap);
                }
            });
        }
    }

    public abstract void o0(@NotNull Marker marker);

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void onCreate(@Nullable final Bundle savedInstanceState, @Nullable View view, @Nullable androidx.lifecycle.e0 lifecycleOwner) {
        Intrinsics.checkNotNull(view);
        this.mLocationProviderClient = LocationServices.getFusedLocationProviderClient(view.getContext());
        t0((GoogleMapWrapperLayout) view.findViewById(k2.map_wrapper));
        s0((MapView) view.findViewById(k2.map_view));
        MapView mapView = getMapView();
        if (mapView != null) {
            mapView.onCreate(savedInstanceState);
        }
        this.locationSource = new d(this);
        MapView mapView2 = getMapView();
        if (mapView2 != null) {
            mapView2.getMapAsync(new OnMapReadyCallback() { // from class: com.disney.wdpro.facilityui.maps.provider.google.s
                public final void onMapReady(GoogleMap googleMap) {
                    x.m0(this.a, savedInstanceState, googleMap);
                }
            });
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void onDestroy() {
        com.disney.wdpro.facilityui.maps.tiles.a aVar = this.tileVersionObserver;
        if (aVar != null) {
            aVar.d();
        }
        MapView mapView = getMapView();
        if (mapView != null) {
            mapView.onDestroy();
        }
        a<ld0.b> aVarC0 = c0();
        if (aVarC0 != null) {
            aVarC0.c(null);
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void onHiddenChanged(boolean hidden) {
        this.hiddenState = hidden;
        setMyLocationEnabled(!hidden);
        A0(!hidden);
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void onLowMemory() {
        MapView mapView = getMapView();
        if (mapView != null) {
            mapView.onLowMemory();
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void onPause() {
        A0(false);
        MapView mapView = getMapView();
        if (mapView != null) {
            mapView.onPause();
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void onResume() {
        if (getMapView() != null) {
            try {
                MapView mapView = getMapView();
                if (mapView != null) {
                    mapView.onResume();
                }
            } catch (IllegalStateException unused) {
            }
        }
        A0(!this.hiddenState);
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void onSaveInstanceState(@Nullable Bundle outState) {
        MapView mapView;
        if (outState == null || (mapView = getMapView()) == null) {
            return;
        }
        mapView.onSaveInstanceState(outState);
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void onStart() {
        MapView mapView = getMapView();
        if (mapView != null) {
            mapView.onStart();
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void onStop() {
        MapView mapView = getMapView();
        if (mapView != null) {
            mapView.onStop();
        }
    }

    protected void p0(@NotNull LocationResult location) {
        b bVar;
        Intrinsics.checkNotNullParameter(location, "location");
        Location lastLocation = location.getLastLocation();
        if (lastLocation == null || (bVar = this.locationListener) == null) {
            return;
        }
        bVar.onLocationChanged(lastLocation);
    }

    public void s0(@Nullable MapView mapView) {
        this.mapView = mapView;
    }

    public void setInfoWindowAdapter(@Nullable final com.disney.wdpro.facilityui.maps.provider.a.InterfaceC0022a infoWindowAdapter) {
        MapView mapView = getMapView();
        if (mapView != null) {
            mapView.getMapAsync(new OnMapReadyCallback() { // from class: com.disney.wdpro.facilityui.maps.provider.google.d
                public final void onMapReady(GoogleMap googleMap) {
                    x.q0(this.a, infoWindowAdapter, googleMap);
                }
            });
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void setLocationChangeListener(@Nullable com.disney.wdpro.facilityui.maps.provider.g locationChangeListener) {
        this.locationListener = locationChangeListener != null ? new b(locationChangeListener) : null;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.b
    public void setMarkerWithInfoWindow(@Nullable ep.d marker, @Nullable View infoWindow) {
        GoogleMapWrapperLayout mapWrapperLayout = getMapWrapperLayout();
        if (mapWrapperLayout != null) {
            Intrinsics.checkNotNull(marker, "null cannot be cast to non-null type com.disney.wdpro.facilityui.maps.provider.google.CommonMapProviderImpl.MarkerWrapper");
            mapWrapperLayout.b(((c) marker).getMarker(), infoWindow);
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void setMyLocationEnabled(final boolean enabled) {
        MapView mapView = getMapView();
        if (mapView != null) {
            mapView.getMapAsync(new OnMapReadyCallback() { // from class: com.disney.wdpro.facilityui.maps.provider.google.t
                public final void onMapReady(GoogleMap googleMap) {
                    x.u0(enabled, googleMap);
                }
            });
        }
    }

    public void setOnInfoWindowClickListener(@Nullable final com.disney.wdpro.facilityui.maps.provider.a.b onInfoWindowClickListener) {
        MapView mapView = getMapView();
        if (mapView != null) {
            mapView.getMapAsync(new OnMapReadyCallback() { // from class: com.disney.wdpro.facilityui.maps.provider.google.g
                public final void onMapReady(GoogleMap googleMap) {
                    x.v0(onInfoWindowClickListener, googleMap);
                }
            });
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void setOnMapClickListener(@NotNull final com.disney.wdpro.facilityui.maps.provider.h.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        MapView mapView = getMapView();
        if (mapView != null) {
            mapView.getMapAsync(new OnMapReadyCallback() { // from class: com.disney.wdpro.facilityui.maps.provider.google.c
                public final void onMapReady(GoogleMap googleMap) {
                    x.x0(listener, googleMap);
                }
            });
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void setPadding(final int left, final int top, final int right, final int bottom) {
        MapView mapView = getMapView();
        if (mapView != null) {
            mapView.getMapAsync(new OnMapReadyCallback() { // from class: com.disney.wdpro.facilityui.maps.provider.google.h
                public final void onMapReady(GoogleMap googleMap) {
                    x.z0(left, top, right, bottom, googleMap);
                }
            });
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void setZoomLevelProvider(@Nullable com.disney.wdpro.facilityui.maps.provider.h.b provider) {
        this.zoomLevelProvider = provider;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.b
    public /* bridge */ boolean showLocateMe() {
        return super.showLocateMe();
    }

    protected void t0(@Nullable GoogleMapWrapperLayout googleMapWrapperLayout) {
        this.mapWrapperLayout = googleMapWrapperLayout;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void centerOnUserLocation() {
        MapView mapView = getMapView();
        if (mapView != null) {
            mapView.getMapAsync(new OnMapReadyCallback() { // from class: com.disney.wdpro.facilityui.maps.provider.google.m
                public final void onMapReady(GoogleMap googleMap) {
                    x.P(this.a, googleMap);
                }
            });
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void moveCamera(@NotNull final com.disney.wdpro.commons.utils.q bounds, final int padding) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        MapView mapView = getMapView();
        if (mapView == null || mapView.isLaidOut()) {
            MapView mapView2 = getMapView();
            if (mapView2 != null) {
                mapView2.getMapAsync(new OnMapReadyCallback() { // from class: com.disney.wdpro.facilityui.maps.provider.google.r
                    public final void onMapReady(GoogleMap googleMap) {
                        x.j0(bounds, padding, googleMap);
                    }
                });
                return;
            }
            return;
        }
        MapView mapView3 = getMapView();
        if (mapView3 != null) {
            mapView3.postDelayed(new Runnable() { // from class: com.disney.wdpro.facilityui.maps.provider.google.q
                @Override // java.lang.Runnable
                public final void run() {
                    x.i0(this.a, bounds, padding);
                }
            }, WAIT_FOR_MAP_TO_BE_READY_DELAY);
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void moveCamera(@NotNull final com.disney.wdpro.commons.utils.q bounds, final int width, final int height) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        MapView mapView = getMapView();
        if (mapView != null && !mapView.isLaidOut()) {
            MapView mapView2 = getMapView();
            if (mapView2 != null) {
                mapView2.postDelayed(new Runnable() { // from class: com.disney.wdpro.facilityui.maps.provider.google.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        x.k0(this.a, bounds, width, height);
                    }
                }, WAIT_FOR_MAP_TO_BE_READY_DELAY);
                return;
            }
            return;
        }
        MapView mapView3 = getMapView();
        if (mapView3 != null) {
            mapView3.getMapAsync(new OnMapReadyCallback() { // from class: com.disney.wdpro.facilityui.maps.provider.google.w
                public final void onMapReady(GoogleMap googleMap) {
                    x.l0(bounds, width, height, googleMap);
                }
            });
        }
    }
}
