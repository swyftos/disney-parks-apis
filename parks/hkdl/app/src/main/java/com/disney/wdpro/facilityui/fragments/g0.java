package com.disney.wdpro.facilityui.fragments;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import bu.PinStackDialogData;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityLocation;
import com.disney.wdpro.facilityui.maps.pins.FinderClusterItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u0090\u00012\u00020\u00012\u00020\u0002:\u0002\u0091\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u001d\u0010\u000b\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ;\u0010\u0012\u001a\u00020\u00052*\u0010\u0011\u001a&\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000e\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t\u0018\u00010\u000f\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0016\u001a\u00020\u00052\u0018\u0010\u0015\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\u00140\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0013J'\u0010\u001a\u001a\u00020\u00052\u0016\u0010\u0019\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00180\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0013J\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010\u0004J\u0017\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0005H\u0016¢\u0006\u0004\b/\u0010\u0004J\u0017\u00101\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0014H\u0016¢\u0006\u0004\b1\u00102J!\u00104\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u001d2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b4\u00105J\u001f\u0010;\u001a\u00020:2\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208H\u0014¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0005H\u0016¢\u0006\u0004\b=\u0010\u0004J\u000f\u0010>\u001a\u00020\u0005H\u0016¢\u0006\u0004\b>\u0010\u0004J\u000f\u0010?\u001a\u00020\u0014H\u0016¢\u0006\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010P\u001a\u00020O8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010W\u001a\u00020V8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010^\u001a\u00020]8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010e\u001a\u00020d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010l\u001a\u00020k8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010s\u001a\u00020r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\u0018\u0010z\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0018\u0010|\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0019\u0010\u007f\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001a\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0019\u0010\u0084\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0019\u0010\u0086\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0085\u0001R\u0019\u0010\u0087\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0085\u0001R\u0019\u0010\u0088\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0085\u0001R\u0019\u0010\u0089\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u0085\u0001R\u001a\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0019\u0010\u008d\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u0085\u0001R\u0019\u0010\u008e\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001¨\u0006\u0092\u0001"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/g0;", "Lcom/disney/wdpro/facilityui/maps/b;", "Lvo/a;", "<init>", "()V", "", "U2", "S2", "", "Lau/x;", "facilities", "g3", "(Ljava/util/List;)V", "Lkotlin/Pair;", "", "Lcom/google/common/collect/l0;", "", "clusterData", "n3", "(Lkotlin/Pair;)V", "", "boundsData", "m3", "Lws/i;", "Lws/g;", "waitTimesAndScheduleData", "p3", "Lut/d;", "marker", "Landroid/view/View;", "getInfoWindow", "(Lut/d;)Landroid/view/View;", "l3", "setupMap", "h3", "o3", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/facilityui/maps/a$a;", "mapDisplayMode", "()Lcom/disney/wdpro/facilityui/maps/a$a;", "onResume", "hidden", "onHiddenChanged", "(Z)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/disney/wdpro/facilityui/maps/r;", "mapConfiguration", "Lwt/h;", "mapProvider", "Lcom/disney/wdpro/facilityui/maps/s;", "getMapLocationChangeListener", "(Lcom/disney/wdpro/facilityui/maps/r;Lwt/h;)Lcom/disney/wdpro/facilityui/maps/s;", "onDestroyView", "onDetach", "onBackPressed", "()Z", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/commons/monitor/l;", "getLocationMonitor", "()Lcom/disney/wdpro/commons/monitor/l;", "setLocationMonitor", "(Lcom/disney/wdpro/commons/monitor/l;)V", "Lqs/u;", "facilityLocationRule", "Lqs/u;", "N2", "()Lqs/u;", "setFacilityLocationRule", "(Lqs/u;)V", "Lqs/v;", "facilityStatusRule", "Lqs/v;", "O2", "()Lqs/v;", "setFacilityStatusRule", "(Lqs/v;)V", "Lcom/disney/wdpro/facilityui/fragments/y0;", "facilityConfig", "Lcom/disney/wdpro/facilityui/fragments/y0;", "L2", "()Lcom/disney/wdpro/facilityui/fragments/y0;", "setFacilityConfig", "(Lcom/disney/wdpro/facilityui/fragments/y0;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Ljt/d;", "facilityDetailNavigationProvider", "Ljt/d;", "M2", "()Ljt/d;", "setFacilityDetailNavigationProvider", "(Ljt/d;)V", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "R2", "()Lcom/disney/wdpro/commons/config/LiveConfigurations;", "setLiveConfigurations", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;)V", "Lbp/l;", "glueTextUtil", "Lbp/l;", "P2", "()Lbp/l;", "setGlueTextUtil", "(Lbp/l;)V", "Lvo/b;", "navigator", "Lvo/b;", "mLastSelectedMarker", "Lut/d;", "Lns/f;", "infoWindowViewHolder", "Lns/f;", "Lns/h;", "infoWindowAdapter", "Lns/h;", "showBounds", "Z", "followMe", "showLocateMeButton", "zoomWithLocationFilter", "shouldRestoreDialog", "Liu/g1;", "mapViewModel", "Liu/g1;", "observeUserInteractions", "disneyMode", "Lcom/disney/wdpro/facilityui/maps/a$a;", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaymaxMapFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaymaxMapFragment.kt\ncom/disney/wdpro/facilityui/fragments/BaymaxMapFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,470:1\n1586#2:471\n1661#2,3:472\n*S KotlinDebug\n*F\n+ 1 BaymaxMapFragment.kt\ncom/disney/wdpro/facilityui/fragments/BaymaxMapFragment\n*L\n332#1:471\n332#1:472,3\n*E\n"})
public final class g0 extends com.disney.wdpro.facilityui.maps.b implements vo.a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public y0 facilityConfig;

    @Inject
    public jt.d facilityDetailNavigationProvider;

    @Inject
    public qs.u facilityLocationRule;

    @Inject
    public qs.v facilityStatusRule;
    private boolean followMe;

    @Inject
    public bp.l glueTextUtil;
    private ns.h infoWindowAdapter;
    private ns.f infoWindowViewHolder;

    @Inject
    public LiveConfigurations liveConfigurations;

    @Inject
    public com.disney.wdpro.commons.monitor.l locationMonitor;
    private ut.d mLastSelectedMarker;
    private iu.g1 mapViewModel;
    private vo.b navigator;
    private boolean shouldRestoreDialog;
    private boolean showBounds;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    private boolean showLocateMeButton = true;
    private boolean zoomWithLocationFilter = true;
    private boolean observeUserInteractions = true;
    private com.disney.wdpro.facilityui.maps.a.EnumC0048a disneyMode = com.disney.wdpro.facilityui.maps.a.EnumC0048a.FULL_MAP;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.g0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JS\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011R\u0014\u0010\u0017\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/g0$a;", "", "<init>", "()V", "", "showPropertyBounds", "followMe", "isMapPeek", "requestLocationPermissions", "observeUserInteractions", "showLocateMeButton", "zoomWithLocationFilter", "Lcom/disney/wdpro/facilityui/fragments/g0;", "a", "(ZZZZZZZ)Lcom/disney/wdpro/facilityui/fragments/g0;", "", "ARG_SHOW_PROPERTY_BOUNDS", "Ljava/lang/String;", "ARG_SHOW_LOCATE_ME_BUTTON", "ARG_FOLLOW_ME", "ARG_ZOOM_LOCATION_FILTER", "ARG_MAP_PEEK", "ARG_REQUEST_LOCATION_PERMISSIONS", "ARG_OBSERVE_USER_INTERACTIONS", "DEFAULT_SHOW_PROPERTY_BOUNDS", "Z", "", "DEFAULT_BOUNDING_LATERAL_INSET", "I", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ g0 b(Companion companion, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                z2 = false;
            }
            if ((i & 4) != 0) {
                z3 = false;
            }
            if ((i & 8) != 0) {
                z4 = true;
            }
            if ((i & 16) != 0) {
                z5 = true;
            }
            if ((i & 32) != 0) {
                z6 = true;
            }
            if ((i & 64) != 0) {
                z7 = true;
            }
            return companion.a(z, z2, z3, z4, z5, z6, z7);
        }

        public final g0 a(boolean showPropertyBounds, boolean followMe, boolean isMapPeek, boolean requestLocationPermissions, boolean observeUserInteractions, boolean showLocateMeButton, boolean zoomWithLocationFilter) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("showPropertyBounds", showPropertyBounds);
            bundle.putBoolean("showLocateMeButton", showLocateMeButton);
            bundle.putBoolean("followMe", followMe);
            bundle.putBoolean("mapPeek", isMapPeek);
            bundle.putBoolean("requestLocationPermissions", requestLocationPermissions);
            bundle.putBoolean("observeUserInteractions", observeUserInteractions);
            bundle.putBoolean("zoomWithLocationFilter", zoomWithLocationFilter);
            g0 g0Var = new g0();
            g0Var.setArguments(bundle);
            return g0Var;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/facilityui/fragments/g0$b", "Lcom/disney/wdpro/facilityui/maps/s;", "", "isOnProperty", "", "c", "(Z)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends com.disney.wdpro.facilityui.maps.s {
        final /* synthetic */ com.disney.wdpro.facilityui.maps.r $mapConfiguration;
        final /* synthetic */ wt.h $mapProvider;
        final /* synthetic */ g0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.disney.wdpro.facilityui.maps.r rVar, wt.h hVar, g0 g0Var) {
            super(rVar, hVar);
            this.$mapConfiguration = rVar;
            this.$mapProvider = hVar;
            this.this$0 = g0Var;
        }

        @Override // com.disney.wdpro.facilityui.maps.s
        protected void c(boolean isOnProperty) {
            String strValueOf;
            String strValueOf2;
            super.c(isOnProperty);
            if (this.this$0.followMe && !isOnProperty) {
                ExperienceInfo.DefaultLocation defaultLocation = this.this$0.R2().getDefaultLocation();
                if (defaultLocation == null || (strValueOf = defaultLocation.getLatitude()) == null) {
                    strValueOf = String.valueOf(this.$mapConfiguration.k());
                }
                double d = Double.parseDouble(strValueOf);
                ExperienceInfo.DefaultLocation defaultLocation2 = this.this$0.R2().getDefaultLocation();
                if (defaultLocation2 == null || (strValueOf2 = defaultLocation2.getLongitude()) == null) {
                    strValueOf2 = String.valueOf(this.$mapConfiguration.j());
                }
                this.$mapProvider.moveCamera(new bp.p(d, Double.parseDouble(strValueOf2)), this.$mapConfiguration.l());
            }
            iu.g1 g1Var = this.this$0.mapViewModel;
            if (g1Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
                g1Var = null;
            }
            g1Var.w1(isOnProperty);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class c implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/facilityui/fragments/g0$d", "Lwt/a$a;", "Lut/d;", "marker", "Landroid/view/View;", "getInfoWindow", "(Lut/d;)Landroid/view/View;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements wt.a.InterfaceC0143a {
        d() {
        }

        @Override // wt.a.InterfaceC0143a
        public View getInfoWindow(ut.d marker) {
            Intrinsics.checkNotNullParameter(marker, "marker");
            return g0.this.getInfoWindow(marker);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q2(g0 g0Var) {
        iu.g1 g1Var = g0Var.mapViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            g1Var = null;
        }
        g1Var.E1();
    }

    private final void S2() {
        setupMap();
        ns.h hVar = new ns.h(getActivity(), N2(), O2(), L2(), true, R2(), P2());
        this.infoWindowAdapter = hVar;
        hVar.V(new ns.e.d() { // from class: com.disney.wdpro.facilityui.fragments.r
            @Override // ns.e.d
            public final void a(int i) {
                g0.T2(this.a, i);
            }
        });
        Location locationB = getLocationMonitor().b(true);
        if (locationB != null) {
            boolean zC = bp.t.c(((com.disney.wdpro.facilityui.maps.b) this).mapConfiguration.m(), locationB);
            iu.g1 g1Var = this.mapViewModel;
            if (g1Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
                g1Var = null;
            }
            g1Var.w1(zC);
            if (!zC || this.followMe) {
                return;
            }
            this.mapProvider.centerOnUserLocation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T2(g0 g0Var, int i) {
        ut.d dVar;
        ut.d dVar2 = g0Var.mLastSelectedMarker;
        if (dVar2 == null || !dVar2.b() || (dVar = g0Var.mLastSelectedMarker) == null) {
            return;
        }
        dVar.c();
    }

    private final void U2() {
        iu.g1 g1Var = this.mapViewModel;
        iu.g1 g1Var2 = null;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            g1Var = null;
        }
        manage(g1Var.V0()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.q
            public final Object invoke(Object obj) {
                return g0.V2(this.a, (com.google.common.collect.k0) obj);
            }
        }));
        iu.g1 g1Var3 = this.mapViewModel;
        if (g1Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            g1Var3 = null;
        }
        manage(g1Var3.y0()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.x
            public final Object invoke(Object obj) {
                return g0.W2(this.a, (Pair) obj);
            }
        }));
        iu.g1 g1Var4 = this.mapViewModel;
        if (g1Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            g1Var4 = null;
        }
        manage(g1Var4.D0()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.y
            public final Object invoke(Object obj) {
                return g0.X2(this.a, (Pair) obj);
            }
        }));
        iu.g1 g1Var5 = this.mapViewModel;
        if (g1Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            g1Var5 = null;
        }
        manage(g1Var5.G1()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.z
            public final Object invoke(Object obj) {
                return g0.Y2(this.a, (Pair) obj);
            }
        }));
        iu.g1 g1Var6 = this.mapViewModel;
        if (g1Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            g1Var6 = null;
        }
        manage(g1Var6.S0()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.a0
            public final Object invoke(Object obj) {
                return g0.Z2(this.a, (com.google.common.collect.j0) obj);
            }
        }));
        if (this.observeUserInteractions) {
            iu.g1 g1Var7 = this.mapViewModel;
            if (g1Var7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
                g1Var7 = null;
            }
            manage(g1Var7.x0()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.b0
                public final Object invoke(Object obj) {
                    return g0.a3(this.a, (Integer) obj);
                }
            }));
            iu.g1 g1Var8 = this.mapViewModel;
            if (g1Var8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
                g1Var8 = null;
            }
            manage(g1Var8.n1()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.c0
                public final Object invoke(Object obj) {
                    return g0.b3(this.a, (PinStackDialogData) obj);
                }
            }));
            iu.g1 g1Var9 = this.mapViewModel;
            if (g1Var9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
                g1Var9 = null;
            }
            manage(g1Var9.Z0()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.d0
                public final Object invoke(Object obj) {
                    return g0.d3(this.a, (Boolean) obj);
                }
            }));
            iu.g1 g1Var10 = this.mapViewModel;
            if (g1Var10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
                g1Var10 = null;
            }
            manage(g1Var10.W0()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.e0
                public final Object invoke(Object obj) {
                    return g0.e3(this.a, (Pair) obj);
                }
            }));
            iu.g1 g1Var11 = this.mapViewModel;
            if (g1Var11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            } else {
                g1Var2 = g1Var11;
            }
            manage(g1Var2.F1()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.f0
                public final Object invoke(Object obj) {
                    return g0.f3(this.a, (Pair) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V2(g0 g0Var, com.google.common.collect.k0 k0Var) {
        if (k0Var != null) {
            wt.b bVar = g0Var.mapProvider;
            if (bVar instanceof wt.a) {
                Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.disney.wdpro.facilityui.maps.provider.BaseMapProvider");
                ((wt.a) bVar).setFacilities(k0Var);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W2(g0 g0Var, Pair pair) {
        if (pair != null) {
            g0Var.m3(pair);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X2(g0 g0Var, Pair pair) {
        g0Var.n3(pair);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y2(g0 g0Var, Pair pair) {
        if (pair != null) {
            g0Var.p3(pair);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z2(g0 g0Var, com.google.common.collect.j0 j0Var) {
        bp.q locationBounds;
        if (j0Var != null && g0Var.zoomWithLocationFilter) {
            g0Var.zoomWithLocationFilter = false;
            bp.q.a aVar = new bp.q.a();
            com.google.common.collect.b2 b2VarH = j0Var.h();
            Intrinsics.checkNotNullExpressionValue(b2VarH, "iterator(...)");
            boolean z = false;
            while (b2VarH.hasNext()) {
                FacilityLocation bounds = ((Facility) b2VarH.next()).getBounds();
                if (bounds != null && (locationBounds = bounds.getLocationBounds()) != null) {
                    aVar.b(locationBounds.c());
                    aVar.b(locationBounds.d());
                    z = true;
                }
            }
            if (z) {
                g0Var.mapProvider.moveCamera(aVar.a(), 0);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a3(g0 g0Var, Integer num) {
        ut.d dVar;
        if (num != null && num.intValue() == 4 && (dVar = g0Var.mLastSelectedMarker) != null) {
            dVar.a();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b3(final g0 g0Var, PinStackDialogData pinStackDialogData) {
        if (pinStackDialogData != null) {
            g0Var.showPinStackDialog(pinStackDialogData, true);
            g0Var.finderInfoWindowDialogFragment.w2(new com.disney.wdpro.facilityui.maps.d.InterfaceC0049d() { // from class: com.disney.wdpro.facilityui.fragments.v
                @Override // com.disney.wdpro.facilityui.maps.d.InterfaceC0049d
                public final void onDismiss() {
                    g0.c3(this.a);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c3(g0 g0Var) {
        iu.g1 g1Var = g0Var.mapViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            g1Var = null;
        }
        g1Var.f1(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d3(g0 g0Var, Boolean bool) {
        g0Var.o3();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e3(g0 g0Var, Pair pair) {
        vo.b bVar = g0Var.navigator;
        if (bVar != null) {
            jt.d dVarM2 = g0Var.M2();
            androidx.fragment.app.r rVarRequireActivity = g0Var.requireActivity();
            Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
            Intrinsics.checkNotNull(pair);
            bVar.navigate(null, jt.d.c(dVarM2, rVarRequireActivity, (au.x) pair.getFirst(), false, (au.q) pair.getSecond(), 2, ((au.x) pair.getFirst()).getName(), false, null, null, null, 960, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f3(g0 g0Var, Pair pair) {
        Intrinsics.checkNotNull(pair);
        List<au.x> list = (List) pair.getFirst();
        com.google.common.collect.l0<String, au.x> l0Var = (com.google.common.collect.l0) pair.getSecond();
        ns.f fVar = g0Var.infoWindowViewHolder;
        if (fVar != null) {
            ns.h hVar = g0Var.infoWindowAdapter;
            ns.h hVar2 = null;
            if (hVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("infoWindowAdapter");
                hVar = null;
            }
            hVar.U(list, l0Var);
            ns.h hVar3 = g0Var.infoWindowAdapter;
            if (hVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("infoWindowAdapter");
            } else {
                hVar2 = hVar3;
            }
            hVar2.bindViewHolder(fVar, 0);
        }
        return Unit.INSTANCE;
    }

    private final void g3(List<? extends au.x> facilities) {
        if (facilities.isEmpty()) {
            return;
        }
        iu.g1 g1Var = this.mapViewModel;
        iu.g1 g1Var2 = null;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            g1Var = null;
        }
        com.google.common.collect.j0<e80.s> j0VarU0 = g1Var.U0();
        if (j0VarU0 != null && !j0VarU0.isEmpty()) {
            iu.g1 g1Var3 = this.mapViewModel;
            if (g1Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            } else {
                g1Var2 = g1Var3;
            }
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(j0VarU0, 10));
            Iterator it = j0VarU0.iterator();
            while (it.hasNext()) {
                arrayList.add(((e80.s) it.next()).getId());
            }
            g1Var2.H0(arrayList);
            this.zoomWithLocationFilter = true;
            return;
        }
        if (facilities.size() == 1) {
            au.x next = facilities.iterator().next();
            this.mapProvider.moveCamera(new bp.p(next.getLatitude(), next.getLongitude()), ((com.disney.wdpro.facilityui.maps.b) this).mapConfiguration.e());
        } else {
            bp.q.a aVar = new bp.q.a();
            for (au.x xVar : facilities) {
                aVar.b(new bp.p(xVar.getLatitude(), xVar.getLongitude()));
            }
            this.mapProvider.moveCamera(aVar.a(), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getInfoWindow(ut.d marker) {
        ws.g gVar;
        ws.i iVar;
        ns.h hVar = null;
        if (getActivity() != null) {
            iu.g1 g1Var = this.mapViewModel;
            if (g1Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
                g1Var = null;
            }
            if (g1Var.getSelectedItem() != null) {
                iu.g1 g1Var2 = this.mapViewModel;
                if (g1Var2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
                    g1Var2 = null;
                }
                if (g1Var2.z1()) {
                    this.mapProvider.getMapView().post(new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.w
                        @Override // java.lang.Runnable
                        public final void run() {
                            g0.Q2(this.a);
                        }
                    });
                    return null;
                }
                this.mLastSelectedMarker = marker;
                if (this.infoWindowViewHolder == null) {
                    ns.h hVar2 = this.infoWindowAdapter;
                    if (hVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoWindowAdapter");
                        hVar2 = null;
                    }
                    this.infoWindowViewHolder = hVar2.createViewHolder(this.mapProvider.getMapView(), 0);
                }
                iu.g1 g1Var3 = this.mapViewModel;
                if (g1Var3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
                    g1Var3 = null;
                }
                Pair pair = (Pair) g1Var3.G1().getValue();
                if (pair != null && (iVar = (ws.i) pair.getFirst()) != null) {
                    ns.h hVar3 = this.infoWindowAdapter;
                    if (hVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoWindowAdapter");
                        hVar3 = null;
                    }
                    hVar3.Y(iVar);
                }
                iu.g1 g1Var4 = this.mapViewModel;
                if (g1Var4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
                    g1Var4 = null;
                }
                Pair pair2 = (Pair) g1Var4.G1().getValue();
                if (pair2 != null && (gVar = (ws.g) pair2.getSecond()) != null) {
                    ns.h hVar4 = this.infoWindowAdapter;
                    if (hVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoWindowAdapter");
                        hVar4 = null;
                    }
                    hVar4.X(gVar);
                }
                ns.f fVar = this.infoWindowViewHolder;
                if (fVar != null) {
                    ns.h hVar5 = this.infoWindowAdapter;
                    if (hVar5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoWindowAdapter");
                    } else {
                        hVar = hVar5;
                    }
                    hVar.bindViewHolder(fVar, 0);
                }
                wt.b bVar = this.mapProvider;
                ns.f fVar2 = this.infoWindowViewHolder;
                Intrinsics.checkNotNull(fVar2);
                bVar.setMarkerWithInfoWindow(marker, ((RecyclerView.f0) fVar2).itemView);
                ns.f fVar3 = this.infoWindowViewHolder;
                Intrinsics.checkNotNull(fVar3);
                return ((RecyclerView.f0) fVar3).itemView;
            }
        }
        return null;
    }

    private final void h3() {
        this.mapProvider.setPadding(30, 0, 30, (int) getResources().getDimension(ls.g2.margin_normal));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i3(g0 g0Var, ut.d dVar) {
        iu.g1 g1Var = g0Var.mapViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            g1Var = null;
        }
        g1Var.i1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j3(g0 g0Var, FinderClusterItem finderClusterItem) {
        iu.g1 g1Var = g0Var.mapViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            g1Var = null;
        }
        g1Var.f1(finderClusterItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k3(g0 g0Var, bp.p pVar) {
        iu.g1 g1Var = g0Var.mapViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            g1Var = null;
        }
        g1Var.f1(null);
    }

    private final void l3() {
        this.mapProvider.setLocationChangeListener(null);
    }

    private final void m3(Pair<? extends List<? extends au.x>, Boolean> boundsData) {
        List<? extends au.x> list = (List) boundsData.getFirst();
        if (((Boolean) boundsData.getSecond()).booleanValue()) {
            g3(list);
        }
    }

    private final void n3(Pair<? extends List<au.x>, ? extends com.google.common.collect.l0<String, au.x>> clusterData) {
        ns.h hVar = this.infoWindowAdapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoWindowAdapter");
            hVar = null;
        }
        hVar.U(clusterData != null ? (List) clusterData.getFirst() : null, clusterData != null ? (com.google.common.collect.l0) clusterData.getSecond() : null);
    }

    private final void o3() {
        if (this.showLocateMeButton) {
            locateMeButtonDisplay(true);
        } else {
            getLocateMeButton().setVisibility(8);
        }
    }

    private final void p3(Pair<? extends ws.i, ? extends ws.g> waitTimesAndScheduleData) {
        ws.i iVar = (ws.i) waitTimesAndScheduleData.getFirst();
        ws.g gVar = (ws.g) waitTimesAndScheduleData.getSecond();
        wt.b bVar = this.mapProvider;
        if (bVar instanceof wt.a) {
            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.disney.wdpro.facilityui.maps.provider.BaseMapProvider");
            ((wt.a) bVar).reloadWaitTimes(iVar, gVar);
        }
        com.disney.wdpro.facilityui.maps.d dVar = this.finderInfoWindowDialogFragment;
        if (dVar != null) {
            dVar.y2(iVar);
        }
        com.disney.wdpro.facilityui.maps.d dVar2 = this.finderInfoWindowDialogFragment;
        if (dVar2 != null) {
            dVar2.x2(gVar);
        }
        ns.h hVar = this.infoWindowAdapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoWindowAdapter");
            hVar = null;
        }
        hVar.Y(iVar);
    }

    private final void setupMap() {
        this.mapProvider.setInfoWindowAdapter(new d());
        this.mapProvider.setOnInfoWindowClickListener(new wt.a.b() { // from class: com.disney.wdpro.facilityui.fragments.s
            @Override // wt.a.b
            public final void R0(ut.d dVar) {
                g0.i3(this.a, dVar);
            }
        });
        h3();
        wt.b bVar = this.mapProvider;
        if (bVar instanceof wt.a) {
            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.disney.wdpro.facilityui.maps.provider.BaseMapProvider");
            wt.a aVar = (wt.a) bVar;
            Bundle arguments = getArguments();
            aVar.followUser(arguments != null ? arguments.getBoolean("followMe") : false);
        }
        if (this.showBounds) {
            displayBounds(((com.disney.wdpro.facilityui.maps.b) this).mapConfiguration.m());
        }
        wt.b bVar2 = this.mapProvider;
        if (bVar2 instanceof wt.a) {
            Intrinsics.checkNotNull(bVar2, "null cannot be cast to non-null type com.disney.wdpro.facilityui.maps.provider.BaseMapProvider");
            ((wt.a) bVar2).setOnFacilitySelectedListener(new ut.e() { // from class: com.disney.wdpro.facilityui.fragments.t
                @Override // ut.e
                public final void X0(FinderClusterItem finderClusterItem) {
                    g0.j3(this.a, finderClusterItem);
                }
            });
        }
        this.mapProvider.setOnMapClickListener(new wt.h.a() { // from class: com.disney.wdpro.facilityui.fragments.u
            @Override // wt.h.a
            public final void a(bp.p pVar) {
                g0.k3(this.a, pVar);
            }
        });
    }

    public final y0 L2() {
        y0 y0Var = this.facilityConfig;
        if (y0Var != null) {
            return y0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityConfig");
        return null;
    }

    public final jt.d M2() {
        jt.d dVar = this.facilityDetailNavigationProvider;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityDetailNavigationProvider");
        return null;
    }

    public final qs.u N2() {
        qs.u uVar = this.facilityLocationRule;
        if (uVar != null) {
            return uVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityLocationRule");
        return null;
    }

    public final qs.v O2() {
        qs.v vVar = this.facilityStatusRule;
        if (vVar != null) {
            return vVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityStatusRule");
        return null;
    }

    public final bp.l P2() {
        bp.l lVar = this.glueTextUtil;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    public final LiveConfigurations R2() {
        LiveConfigurations liveConfigurations = this.liveConfigurations;
        if (liveConfigurations != null) {
            return liveConfigurations;
        }
        Intrinsics.throwUninitializedPropertyAccessException("liveConfigurations");
        return null;
    }

    public final com.disney.wdpro.commons.monitor.l getLocationMonitor() {
        com.disney.wdpro.commons.monitor.l lVar = this.locationMonitor;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationMonitor");
        return null;
    }

    @Override // com.disney.wdpro.facilityui.maps.b
    protected com.disney.wdpro.facilityui.maps.s getMapLocationChangeListener(com.disney.wdpro.facilityui.maps.r mapConfiguration, wt.h mapProvider) {
        Intrinsics.checkNotNullParameter(mapConfiguration, "mapConfiguration");
        Intrinsics.checkNotNullParameter(mapProvider, "mapProvider");
        return new b(mapConfiguration, mapProvider, this);
    }

    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.facilityui.maps.a
    /* JADX INFO: renamed from: mapDisplayMode, reason: from getter */
    public com.disney.wdpro.facilityui.maps.a.EnumC0048a getDisneyMode() {
        return this.disneyMode;
    }

    @Override // com.disney.wdpro.commons.f
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        super.onAttach(context);
        vo.b activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.commons.navigation.NavigationExecutor");
        this.navigator = activity;
    }

    @Override // vo.a
    public boolean onBackPressed() {
        ut.d dVar = this.mLastSelectedMarker;
        if (dVar == null || !dVar.b()) {
            return false;
        }
        ut.d dVar2 = this.mLastSelectedMarker;
        if (dVar2 != null) {
            dVar2.a();
        }
        return true;
    }

    @Override // com.disney.wdpro.facilityui.maps.b, com.disney.wdpro.facilityui.maps.p, com.disney.wdpro.commons.f
    public void onCreate(Bundle savedInstanceState) {
        iu.g1 g1Var;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        boolean z = arguments != null ? arguments.getBoolean("mapPeek", false) : false;
        Bundle arguments2 = getArguments();
        this.showBounds = arguments2 != null ? arguments2.getBoolean("showPropertyBounds", false) : false;
        Bundle arguments3 = getArguments();
        this.followMe = arguments3 != null ? arguments3.getBoolean("followMe", false) : false;
        Bundle arguments4 = getArguments();
        this.showLocateMeButton = arguments4 != null ? arguments4.getBoolean("showLocateMeButton", true) : true;
        Bundle arguments5 = getArguments();
        this.observeUserInteractions = arguments5 != null ? arguments5.getBoolean("observeUserInteractions", true) : true;
        Bundle arguments6 = getArguments();
        this.zoomWithLocationFilter = arguments6 != null ? arguments6.getBoolean("zoomWithLocationFilter", true) : true;
        if (z) {
            this.disneyMode = com.disney.wdpro.facilityui.maps.a.EnumC0048a.MINI_MAP;
            g1Var = (iu.g1) androidx.lifecycle.v1.d(requireActivity(), getViewModelFactory()).a(iu.f2.class);
        } else {
            this.disneyMode = com.disney.wdpro.facilityui.maps.a.EnumC0048a.FULL_MAP;
            g1Var = (iu.g1) androidx.lifecycle.v1.d(requireActivity(), getViewModelFactory()).a(iu.g1.class);
        }
        this.mapViewModel = g1Var;
    }

    @Override // com.disney.wdpro.commons.f
    public void onDestroyView() {
        l3();
        super.onDestroyView();
    }

    public void onDetach() {
        this.navigator = null;
        super.onDetach();
    }

    @Override // com.disney.wdpro.facilityui.maps.b, com.disney.wdpro.commons.f
    public void onHiddenChanged(boolean hidden) {
        com.disney.wdpro.facilityui.maps.d dVar;
        super.onHiddenChanged(hidden);
        if (hidden && (dVar = this.finderInfoWindowDialogFragment) != null && dVar.isVisible()) {
            this.shouldRestoreDialog = true;
            com.disney.wdpro.facilityui.maps.d dVar2 = this.finderInfoWindowDialogFragment;
            if (dVar2 != null) {
                dVar2.dismiss();
                return;
            }
            return;
        }
        if (hidden || !this.shouldRestoreDialog) {
            this.shouldRestoreDialog = false;
            return;
        }
        com.disney.wdpro.facilityui.maps.d dVar3 = this.finderInfoWindowDialogFragment;
        if (dVar3 != null) {
            dVar3.show(getParentFragmentManager(), "dialog");
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.b, com.disney.wdpro.facilityui.maps.p, com.disney.wdpro.commons.f
    public void onResume() {
        super.onResume();
        o3();
    }

    @Override // com.disney.wdpro.facilityui.maps.b, com.disney.wdpro.facilityui.maps.p
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        S2();
        U2();
    }
}
