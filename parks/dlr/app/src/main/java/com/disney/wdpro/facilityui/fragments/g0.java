package com.disney.wdpro.facilityui.fragments;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import so.PinStackDialogData;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u0090\u00012\u00020\u00012\u00020\u0002:\u0002\u0091\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u001d\u0010\u000b\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ;\u0010\u0012\u001a\u00020\u00052*\u0010\u0011\u001a&\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000e\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t\u0018\u00010\u000f\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0016\u001a\u00020\u00052\u0018\u0010\u0015\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\u00140\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0013J'\u0010\u001a\u001a\u00020\u00052\u0016\u0010\u0019\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00180\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0013J\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010\u0004J\u0017\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0005H\u0016¢\u0006\u0004\b/\u0010\u0004J\u0017\u00101\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0014H\u0016¢\u0006\u0004\b1\u00102J!\u00104\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u001d2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b4\u00105J\u001f\u0010;\u001a\u00020:2\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208H\u0014¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0005H\u0016¢\u0006\u0004\b=\u0010\u0004J\u000f\u0010>\u001a\u00020\u0005H\u0016¢\u0006\u0004\b>\u0010\u0004J\u000f\u0010?\u001a\u00020\u0014H\u0016¢\u0006\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010P\u001a\u00020O8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010W\u001a\u00020V8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010^\u001a\u00020]8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010e\u001a\u00020d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010l\u001a\u00020k8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010s\u001a\u00020r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\u0018\u0010z\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0018\u0010|\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0019\u0010\u007f\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001a\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0019\u0010\u0084\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0019\u0010\u0086\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0085\u0001R\u0019\u0010\u0087\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0085\u0001R\u0019\u0010\u0088\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0085\u0001R\u0019\u0010\u0089\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u0085\u0001R\u001a\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0019\u0010\u008d\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u0085\u0001R\u0019\u0010\u008e\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001¨\u0006\u0092\u0001"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/g0;", "Lcom/disney/wdpro/facilityui/maps/b;", "Lim/a;", "<init>", "()V", "", "observeLiveData", "v0", "", "Lro/x;", "facilities", "J0", "(Ljava/util/List;)V", "Lkotlin/Pair;", "", "Lcom/google/common/collect/x0;", "", "clusterData", "T0", "(Lkotlin/Pair;)V", "", "boundsData", "R0", "Lcom/disney/wdpro/facilityui/event/i;", "Lcom/disney/wdpro/facilityui/event/g;", "waitTimesAndScheduleData", "V0", "Lpo/d;", "marker", "Landroid/view/View;", "getInfoWindow", "(Lpo/d;)Landroid/view/View;", "Q0", "setupMap", "L0", "U0", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/facilityui/maps/a$a;", "mapDisplayMode", "()Lcom/disney/wdpro/facilityui/maps/a$a;", "onResume", "hidden", "onHiddenChanged", "(Z)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/disney/wdpro/facilityui/maps/r;", "mapConfiguration", "Lcom/disney/wdpro/facilityui/maps/provider/h;", "mapProvider", "Lcom/disney/wdpro/facilityui/maps/s;", "getMapLocationChangeListener", "(Lcom/disney/wdpro/facilityui/maps/r;Lcom/disney/wdpro/facilityui/maps/provider/h;)Lcom/disney/wdpro/facilityui/maps/s;", "onDestroyView", "onDetach", "onBackPressed", "()Z", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/commons/monitor/l;", "getLocationMonitor", "()Lcom/disney/wdpro/commons/monitor/l;", "setLocationMonitor", "(Lcom/disney/wdpro/commons/monitor/l;)V", "Lcom/disney/wdpro/facilityui/business/u;", "facilityLocationRule", "Lcom/disney/wdpro/facilityui/business/u;", "s0", "()Lcom/disney/wdpro/facilityui/business/u;", "setFacilityLocationRule", "(Lcom/disney/wdpro/facilityui/business/u;)V", "Lcom/disney/wdpro/facilityui/business/v;", "facilityStatusRule", "Lcom/disney/wdpro/facilityui/business/v;", "t0", "()Lcom/disney/wdpro/facilityui/business/v;", "setFacilityStatusRule", "(Lcom/disney/wdpro/facilityui/business/v;)V", "Lcom/disney/wdpro/facilityui/fragments/y0;", "facilityConfig", "Lcom/disney/wdpro/facilityui/fragments/y0;", "q0", "()Lcom/disney/wdpro/facilityui/fragments/y0;", "setFacilityConfig", "(Lcom/disney/wdpro/facilityui/fragments/y0;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/facilityui/fragments/finder/d;", "facilityDetailNavigationProvider", "Lcom/disney/wdpro/facilityui/fragments/finder/d;", "r0", "()Lcom/disney/wdpro/facilityui/fragments/finder/d;", "setFacilityDetailNavigationProvider", "(Lcom/disney/wdpro/facilityui/fragments/finder/d;)V", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "getLiveConfigurations", "()Lcom/disney/wdpro/commons/config/LiveConfigurations;", "setLiveConfigurations", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;)V", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/l;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/l;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/l;)V", "Lim/b;", "navigator", "Lim/b;", "mLastSelectedMarker", "Lpo/d;", "Lcom/disney/wdpro/facilityui/adapters/f;", "infoWindowViewHolder", "Lcom/disney/wdpro/facilityui/adapters/f;", "Lcom/disney/wdpro/facilityui/adapters/h;", "infoWindowAdapter", "Lcom/disney/wdpro/facilityui/adapters/h;", "showBounds", "Z", g0.ARG_FOLLOW_ME, g0.ARG_SHOW_LOCATE_ME_BUTTON, g0.ARG_ZOOM_LOCATION_FILTER, "shouldRestoreDialog", "Lcom/disney/wdpro/facilityui/viewmodels/g1;", "mapViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/g1;", g0.ARG_OBSERVE_USER_INTERACTIONS, "disneyMode", "Lcom/disney/wdpro/facilityui/maps/a$a;", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaymaxMapFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaymaxMapFragment.kt\ncom/disney/wdpro/facilityui/fragments/BaymaxMapFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,470:1\n1586#2:471\n1661#2,3:472\n*S KotlinDebug\n*F\n+ 1 BaymaxMapFragment.kt\ncom/disney/wdpro/facilityui/fragments/BaymaxMapFragment\n*L\n332#1:471\n332#1:472,3\n*E\n"})
public final class g0 extends com.disney.wdpro.facilityui.maps.b implements im.a {

    @NotNull
    private static final String ARG_FOLLOW_ME = "followMe";

    @NotNull
    private static final String ARG_MAP_PEEK = "mapPeek";

    @NotNull
    private static final String ARG_OBSERVE_USER_INTERACTIONS = "observeUserInteractions";

    @NotNull
    private static final String ARG_REQUEST_LOCATION_PERMISSIONS = "requestLocationPermissions";

    @NotNull
    private static final String ARG_SHOW_LOCATE_ME_BUTTON = "showLocateMeButton";

    @NotNull
    private static final String ARG_SHOW_PROPERTY_BOUNDS = "showPropertyBounds";

    @NotNull
    private static final String ARG_ZOOM_LOCATION_FILTER = "zoomWithLocationFilter";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int DEFAULT_BOUNDING_LATERAL_INSET = 30;
    private static final boolean DEFAULT_SHOW_PROPERTY_BOUNDS = false;

    @Inject
    public y0 facilityConfig;

    @Inject
    public com.disney.wdpro.facilityui.fragments.finder.d facilityDetailNavigationProvider;

    @Inject
    public com.disney.wdpro.facilityui.business.u facilityLocationRule;

    @Inject
    public com.disney.wdpro.facilityui.business.v facilityStatusRule;
    private boolean followMe;

    @Inject
    public com.disney.wdpro.commons.utils.l glueTextUtil;
    private com.disney.wdpro.facilityui.adapters.h infoWindowAdapter;

    @Nullable
    private com.disney.wdpro.facilityui.adapters.f infoWindowViewHolder;

    @Inject
    public LiveConfigurations liveConfigurations;

    @Inject
    public com.disney.wdpro.commons.monitor.l locationMonitor;

    @Nullable
    private po.d mLastSelectedMarker;
    private com.disney.wdpro.facilityui.viewmodels.g1 mapViewModel;

    @Nullable
    private im.b navigator;
    private boolean shouldRestoreDialog;
    private boolean showBounds;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    private boolean showLocateMeButton = true;
    private boolean zoomWithLocationFilter = true;
    private boolean observeUserInteractions = true;

    @NotNull
    private com.disney.wdpro.facilityui.maps.a.EnumC0015a disneyMode = com.disney.wdpro.facilityui.maps.a.EnumC0015a.FULL_MAP;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.g0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JS\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011R\u0014\u0010\u0017\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/g0$a;", "", "<init>", "()V", "", g0.ARG_SHOW_PROPERTY_BOUNDS, g0.ARG_FOLLOW_ME, "isMapPeek", g0.ARG_REQUEST_LOCATION_PERMISSIONS, g0.ARG_OBSERVE_USER_INTERACTIONS, g0.ARG_SHOW_LOCATE_ME_BUTTON, g0.ARG_ZOOM_LOCATION_FILTER, "Lcom/disney/wdpro/facilityui/fragments/g0;", "a", "(ZZZZZZZ)Lcom/disney/wdpro/facilityui/fragments/g0;", "", "ARG_SHOW_PROPERTY_BOUNDS", "Ljava/lang/String;", "ARG_SHOW_LOCATE_ME_BUTTON", "ARG_FOLLOW_ME", "ARG_ZOOM_LOCATION_FILTER", "ARG_MAP_PEEK", "ARG_REQUEST_LOCATION_PERMISSIONS", "ARG_OBSERVE_USER_INTERACTIONS", "DEFAULT_SHOW_PROPERTY_BOUNDS", "Z", "", "DEFAULT_BOUNDING_LATERAL_INSET", "I", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @NotNull
        public final g0 a(boolean showPropertyBounds, boolean followMe, boolean isMapPeek, boolean requestLocationPermissions, boolean observeUserInteractions, boolean showLocateMeButton, boolean zoomWithLocationFilter) {
            Bundle bundle = new Bundle();
            bundle.putBoolean(g0.ARG_SHOW_PROPERTY_BOUNDS, showPropertyBounds);
            bundle.putBoolean(g0.ARG_SHOW_LOCATE_ME_BUTTON, showLocateMeButton);
            bundle.putBoolean(g0.ARG_FOLLOW_ME, followMe);
            bundle.putBoolean(g0.ARG_MAP_PEEK, isMapPeek);
            bundle.putBoolean(g0.ARG_REQUEST_LOCATION_PERMISSIONS, requestLocationPermissions);
            bundle.putBoolean(g0.ARG_OBSERVE_USER_INTERACTIONS, observeUserInteractions);
            bundle.putBoolean(g0.ARG_ZOOM_LOCATION_FILTER, zoomWithLocationFilter);
            g0 g0Var = new g0();
            g0Var.setArguments(bundle);
            return g0Var;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/facilityui/fragments/g0$b", "Lcom/disney/wdpro/facilityui/maps/s;", "", "isOnProperty", "", "setLocateMeProperties", "(Z)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends com.disney.wdpro.facilityui.maps.s {
        final /* synthetic */ com.disney.wdpro.facilityui.maps.r $mapConfiguration;
        final /* synthetic */ com.disney.wdpro.facilityui.maps.provider.h $mapProvider;
        final /* synthetic */ g0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.disney.wdpro.facilityui.maps.r rVar, com.disney.wdpro.facilityui.maps.provider.h hVar, g0 g0Var) {
            super(rVar, hVar);
            this.$mapConfiguration = rVar;
            this.$mapProvider = hVar;
            this.this$0 = g0Var;
        }

        @Override // com.disney.wdpro.facilityui.maps.s
        protected void setLocateMeProperties(boolean isOnProperty) {
            String strValueOf;
            String strValueOf2;
            super.setLocateMeProperties(isOnProperty);
            if (this.this$0.followMe && !isOnProperty) {
                ExperienceInfo.DefaultLocation defaultLocation = this.this$0.getLiveConfigurations().getDefaultLocation();
                if (defaultLocation == null || (strValueOf = defaultLocation.getLatitude()) == null) {
                    strValueOf = String.valueOf(this.$mapConfiguration.getDefLat());
                }
                double d = Double.parseDouble(strValueOf);
                ExperienceInfo.DefaultLocation defaultLocation2 = this.this$0.getLiveConfigurations().getDefaultLocation();
                if (defaultLocation2 == null || (strValueOf2 = defaultLocation2.getLongitude()) == null) {
                    strValueOf2 = String.valueOf(this.$mapConfiguration.getDefLng());
                }
                this.$mapProvider.moveCamera(new com.disney.wdpro.commons.utils.p(d, Double.parseDouble(strValueOf2)), this.$mapConfiguration.getDefaultInitialZoom());
            }
            com.disney.wdpro.facilityui.viewmodels.g1 g1Var = this.this$0.mapViewModel;
            if (g1Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
                g1Var = null;
            }
            g1Var.l1(isOnProperty);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class c implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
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

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/facilityui/fragments/g0$d", "Lcom/disney/wdpro/facilityui/maps/provider/a$a;", "Lpo/d;", "marker", "Landroid/view/View;", "getInfoWindow", "(Lpo/d;)Landroid/view/View;", "i", "()Landroid/view/View;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements com.disney.wdpro.facilityui.maps.provider.a.InterfaceC0017a {
        d() {
        }

        @Override // com.disney.wdpro.facilityui.maps.provider.a.InterfaceC0017a
        public View getInfoWindow(po.d marker) {
            Intrinsics.checkNotNullParameter(marker, "marker");
            return g0.this.getInfoWindow(marker);
        }

        @Override // com.disney.wdpro.facilityui.maps.provider.a.InterfaceC0017a
        public View i() {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A0(g0 g0Var, Pair pair) {
        if (pair != null) {
            g0Var.V0(pair);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B0(g0 g0Var, com.google.common.collect.v0 v0Var) {
        com.disney.wdpro.commons.utils.q locationBounds;
        if (v0Var != null && g0Var.zoomWithLocationFilter) {
            g0Var.zoomWithLocationFilter = false;
            com.disney.wdpro.commons.utils.q.a aVar = new com.disney.wdpro.commons.utils.q.a();
            com.google.common.collect.d3 d3VarJ = v0Var.j();
            Intrinsics.checkNotNullExpressionValue(d3VarJ, "iterator(...)");
            boolean z = false;
            while (d3VarJ.hasNext()) {
                FacilityLocation bounds = ((Facility) d3VarJ.next()).getBounds();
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
    public static final Unit C0(g0 g0Var, Integer num) {
        po.d dVar;
        if (num != null && num.intValue() == 4 && (dVar = g0Var.mLastSelectedMarker) != null) {
            dVar.a();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D0(final g0 g0Var, PinStackDialogData pinStackDialogData) {
        if (pinStackDialogData != null) {
            g0Var.showPinStackDialog(pinStackDialogData, true);
            g0Var.finderInfoWindowDialogFragment.a0(new com.disney.wdpro.facilityui.maps.d.InterfaceC0016d() { // from class: com.disney.wdpro.facilityui.fragments.v
                @Override // com.disney.wdpro.facilityui.maps.d.InterfaceC0016d
                public final void onDismiss() {
                    g0.E0(this.a);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E0(g0 g0Var) {
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var = g0Var.mapViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            g1Var = null;
        }
        g1Var.U0(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F0(g0 g0Var, Boolean bool) {
        g0Var.U0();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G0(g0 g0Var, Pair pair) {
        im.b bVar = g0Var.navigator;
        if (bVar != null) {
            com.disney.wdpro.facilityui.fragments.finder.d dVarR0 = g0Var.r0();
            androidx.fragment.app.r rVarRequireActivity = g0Var.requireActivity();
            Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
            Intrinsics.checkNotNull(pair);
            bVar.navigate((String) null, com.disney.wdpro.facilityui.fragments.finder.d.b(dVarR0, rVarRequireActivity, (ro.x) pair.getFirst(), false, (ro.q) pair.getSecond(), 2, ((ro.x) pair.getFirst()).getName(), false, null, null, null, 960, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H0(g0 g0Var, Pair pair) {
        Intrinsics.checkNotNull(pair);
        List<ro.x> list = (List) pair.getFirst();
        com.google.common.collect.x0<String, ro.x> x0Var = (com.google.common.collect.x0) pair.getSecond();
        com.disney.wdpro.facilityui.adapters.f fVar = g0Var.infoWindowViewHolder;
        if (fVar != null) {
            com.disney.wdpro.facilityui.adapters.h hVar = g0Var.infoWindowAdapter;
            com.disney.wdpro.facilityui.adapters.h hVar2 = null;
            if (hVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("infoWindowAdapter");
                hVar = null;
            }
            hVar.U(list, x0Var);
            com.disney.wdpro.facilityui.adapters.h hVar3 = g0Var.infoWindowAdapter;
            if (hVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("infoWindowAdapter");
            } else {
                hVar2 = hVar3;
            }
            hVar2.bindViewHolder(fVar, 0);
        }
        return Unit.INSTANCE;
    }

    private final void J0(List<? extends ro.x> facilities) {
        if (facilities.isEmpty()) {
            return;
        }
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var = this.mapViewModel;
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var2 = null;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            g1Var = null;
        }
        com.google.common.collect.v0<com.disney.wdpro.support.filter.w> v0VarH0 = g1Var.H0();
        if (v0VarH0 != null && !v0VarH0.isEmpty()) {
            com.disney.wdpro.facilityui.viewmodels.g1 g1Var3 = this.mapViewModel;
            if (g1Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            } else {
                g1Var2 = g1Var3;
            }
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(v0VarH0, 10));
            Iterator it = v0VarH0.iterator();
            while (it.hasNext()) {
                arrayList.add(((com.disney.wdpro.support.filter.w) it.next()).getId());
            }
            g1Var2.v0(arrayList);
            this.zoomWithLocationFilter = true;
            return;
        }
        if (facilities.size() == 1) {
            ro.x next = facilities.iterator().next();
            this.mapProvider.moveCamera(new com.disney.wdpro.commons.utils.p(next.getLatitude(), next.getLongitude()), ((com.disney.wdpro.facilityui.maps.b) this).mapConfiguration.getDefZoom());
        } else {
            com.disney.wdpro.commons.utils.q.a aVar = new com.disney.wdpro.commons.utils.q.a();
            for (ro.x xVar : facilities) {
                aVar.b(new com.disney.wdpro.commons.utils.p(xVar.getLatitude(), xVar.getLongitude()));
            }
            this.mapProvider.moveCamera(aVar.a(), 0);
        }
    }

    private final void L0() {
        this.mapProvider.setPadding(30, 0, 30, (int) getResources().getDimension(com.disney.wdpro.facilityui.g2.margin_normal));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M0(g0 g0Var, po.d dVar) {
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var = g0Var.mapViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            g1Var = null;
        }
        g1Var.X0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N0(g0 g0Var, FinderClusterItem finderClusterItem) {
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var = g0Var.mapViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            g1Var = null;
        }
        g1Var.U0(finderClusterItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O0(g0 g0Var, com.disney.wdpro.commons.utils.p pVar) {
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var = g0Var.mapViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            g1Var = null;
        }
        g1Var.U0(null);
    }

    private final void Q0() {
        this.mapProvider.setLocationChangeListener(null);
    }

    private final void R0(Pair<? extends List<? extends ro.x>, Boolean> boundsData) {
        List<? extends ro.x> list = (List) boundsData.getFirst();
        if (((Boolean) boundsData.getSecond()).booleanValue()) {
            J0(list);
        }
    }

    private final void T0(Pair<? extends List<ro.x>, ? extends com.google.common.collect.x0<String, ro.x>> clusterData) {
        com.disney.wdpro.facilityui.adapters.h hVar = this.infoWindowAdapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoWindowAdapter");
            hVar = null;
        }
        hVar.U(clusterData != null ? (List) clusterData.getFirst() : null, clusterData != null ? (com.google.common.collect.x0) clusterData.getSecond() : null);
    }

    private final void U0() {
        if (this.showLocateMeButton) {
            locateMeButtonDisplay(true);
        } else {
            getLocateMeButton().setVisibility(8);
        }
    }

    private final void V0(Pair<? extends com.disney.wdpro.facilityui.event.i, ? extends com.disney.wdpro.facilityui.event.g> waitTimesAndScheduleData) {
        com.disney.wdpro.facilityui.event.i iVar = (com.disney.wdpro.facilityui.event.i) waitTimesAndScheduleData.getFirst();
        com.disney.wdpro.facilityui.event.g gVar = (com.disney.wdpro.facilityui.event.g) waitTimesAndScheduleData.getSecond();
        com.disney.wdpro.facilityui.maps.provider.b bVar = this.mapProvider;
        if (bVar instanceof com.disney.wdpro.facilityui.maps.provider.a) {
            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.disney.wdpro.facilityui.maps.provider.BaseMapProvider");
            ((com.disney.wdpro.facilityui.maps.provider.a) bVar).reloadWaitTimes(iVar, gVar);
        }
        com.disney.wdpro.facilityui.maps.d dVar = this.finderInfoWindowDialogFragment;
        if (dVar != null) {
            dVar.c0(iVar);
        }
        com.disney.wdpro.facilityui.maps.d dVar2 = this.finderInfoWindowDialogFragment;
        if (dVar2 != null) {
            dVar2.b0(gVar);
        }
        com.disney.wdpro.facilityui.adapters.h hVar = this.infoWindowAdapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoWindowAdapter");
            hVar = null;
        }
        hVar.Y(iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getInfoWindow(po.d marker) {
        com.disney.wdpro.facilityui.event.g gVar;
        com.disney.wdpro.facilityui.event.i iVar;
        com.disney.wdpro.facilityui.adapters.h hVar = null;
        if (getActivity() != null) {
            com.disney.wdpro.facilityui.viewmodels.g1 g1Var = this.mapViewModel;
            if (g1Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
                g1Var = null;
            }
            if (g1Var.getSelectedItem() != null) {
                com.disney.wdpro.facilityui.viewmodels.g1 g1Var2 = this.mapViewModel;
                if (g1Var2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
                    g1Var2 = null;
                }
                if (g1Var2.o1()) {
                    this.mapProvider.getMapView().post(new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.w
                        @Override // java.lang.Runnable
                        public final void run() {
                            g0.u0(this.a);
                        }
                    });
                    return null;
                }
                this.mLastSelectedMarker = marker;
                if (this.infoWindowViewHolder == null) {
                    com.disney.wdpro.facilityui.adapters.h hVar2 = this.infoWindowAdapter;
                    if (hVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoWindowAdapter");
                        hVar2 = null;
                    }
                    this.infoWindowViewHolder = hVar2.createViewHolder(this.mapProvider.getMapView(), 0);
                }
                com.disney.wdpro.facilityui.viewmodels.g1 g1Var3 = this.mapViewModel;
                if (g1Var3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
                    g1Var3 = null;
                }
                Pair pair = (Pair) g1Var3.v1().getValue();
                if (pair != null && (iVar = (com.disney.wdpro.facilityui.event.i) pair.getFirst()) != null) {
                    com.disney.wdpro.facilityui.adapters.h hVar3 = this.infoWindowAdapter;
                    if (hVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoWindowAdapter");
                        hVar3 = null;
                    }
                    hVar3.Y(iVar);
                }
                com.disney.wdpro.facilityui.viewmodels.g1 g1Var4 = this.mapViewModel;
                if (g1Var4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
                    g1Var4 = null;
                }
                Pair pair2 = (Pair) g1Var4.v1().getValue();
                if (pair2 != null && (gVar = (com.disney.wdpro.facilityui.event.g) pair2.getSecond()) != null) {
                    com.disney.wdpro.facilityui.adapters.h hVar4 = this.infoWindowAdapter;
                    if (hVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoWindowAdapter");
                        hVar4 = null;
                    }
                    hVar4.X(gVar);
                }
                com.disney.wdpro.facilityui.adapters.f fVar = this.infoWindowViewHolder;
                if (fVar != null) {
                    com.disney.wdpro.facilityui.adapters.h hVar5 = this.infoWindowAdapter;
                    if (hVar5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoWindowAdapter");
                    } else {
                        hVar = hVar5;
                    }
                    hVar.bindViewHolder(fVar, 0);
                }
                com.disney.wdpro.facilityui.maps.provider.b bVar = this.mapProvider;
                com.disney.wdpro.facilityui.adapters.f fVar2 = this.infoWindowViewHolder;
                Intrinsics.checkNotNull(fVar2);
                bVar.setMarkerWithInfoWindow(marker, ((RecyclerView.g0) fVar2).itemView);
                com.disney.wdpro.facilityui.adapters.f fVar3 = this.infoWindowViewHolder;
                Intrinsics.checkNotNull(fVar3);
                return ((RecyclerView.g0) fVar3).itemView;
            }
        }
        return null;
    }

    private final void observeLiveData() {
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var = this.mapViewModel;
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var2 = null;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            g1Var = null;
        }
        manage(g1Var.J0()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.q
            public final Object invoke(Object obj) {
                return g0.x0(this.a, (com.google.common.collect.w0) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var3 = this.mapViewModel;
        if (g1Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            g1Var3 = null;
        }
        manage(g1Var3.m0()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.x
            public final Object invoke(Object obj) {
                return g0.y0(this.a, (Pair) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var4 = this.mapViewModel;
        if (g1Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            g1Var4 = null;
        }
        manage(g1Var4.r0()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.y
            public final Object invoke(Object obj) {
                return g0.z0(this.a, (Pair) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var5 = this.mapViewModel;
        if (g1Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            g1Var5 = null;
        }
        manage(g1Var5.v1()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.z
            public final Object invoke(Object obj) {
                return g0.A0(this.a, (Pair) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var6 = this.mapViewModel;
        if (g1Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            g1Var6 = null;
        }
        manage(g1Var6.F0()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.a0
            public final Object invoke(Object obj) {
                return g0.B0(this.a, (com.google.common.collect.v0) obj);
            }
        }));
        if (this.observeUserInteractions) {
            com.disney.wdpro.facilityui.viewmodels.g1 g1Var7 = this.mapViewModel;
            if (g1Var7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
                g1Var7 = null;
            }
            manage(g1Var7.l0()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.b0
                public final Object invoke(Object obj) {
                    return g0.C0(this.a, (Integer) obj);
                }
            }));
            com.disney.wdpro.facilityui.viewmodels.g1 g1Var8 = this.mapViewModel;
            if (g1Var8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
                g1Var8 = null;
            }
            manage(g1Var8.d1()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.c0
                public final Object invoke(Object obj) {
                    return g0.D0(this.a, (PinStackDialogData) obj);
                }
            }));
            com.disney.wdpro.facilityui.viewmodels.g1 g1Var9 = this.mapViewModel;
            if (g1Var9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
                g1Var9 = null;
            }
            manage(g1Var9.N0()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.d0
                public final Object invoke(Object obj) {
                    return g0.F0(this.a, (Boolean) obj);
                }
            }));
            com.disney.wdpro.facilityui.viewmodels.g1 g1Var10 = this.mapViewModel;
            if (g1Var10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
                g1Var10 = null;
            }
            manage(g1Var10.K0()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.e0
                public final Object invoke(Object obj) {
                    return g0.G0(this.a, (Pair) obj);
                }
            }));
            com.disney.wdpro.facilityui.viewmodels.g1 g1Var11 = this.mapViewModel;
            if (g1Var11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            } else {
                g1Var2 = g1Var11;
            }
            manage(g1Var2.u1()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.f0
                public final Object invoke(Object obj) {
                    return g0.H0(this.a, (Pair) obj);
                }
            }));
        }
    }

    private final void setupMap() {
        this.mapProvider.setInfoWindowAdapter(new d());
        this.mapProvider.setOnInfoWindowClickListener(new com.disney.wdpro.facilityui.maps.provider.a.b() { // from class: com.disney.wdpro.facilityui.fragments.s
            @Override // com.disney.wdpro.facilityui.maps.provider.a.b
            public final void k(po.d dVar) {
                g0.M0(this.a, dVar);
            }
        });
        L0();
        com.disney.wdpro.facilityui.maps.provider.b bVar = this.mapProvider;
        if (bVar instanceof com.disney.wdpro.facilityui.maps.provider.a) {
            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.disney.wdpro.facilityui.maps.provider.BaseMapProvider");
            com.disney.wdpro.facilityui.maps.provider.a aVar = (com.disney.wdpro.facilityui.maps.provider.a) bVar;
            Bundle arguments = getArguments();
            aVar.followUser(arguments != null ? arguments.getBoolean(ARG_FOLLOW_ME) : false);
        }
        if (this.showBounds) {
            displayBounds(((com.disney.wdpro.facilityui.maps.b) this).mapConfiguration.getDestinationPropertyBounds());
        }
        com.disney.wdpro.facilityui.maps.provider.b bVar2 = this.mapProvider;
        if (bVar2 instanceof com.disney.wdpro.facilityui.maps.provider.a) {
            Intrinsics.checkNotNull(bVar2, "null cannot be cast to non-null type com.disney.wdpro.facilityui.maps.provider.BaseMapProvider");
            ((com.disney.wdpro.facilityui.maps.provider.a) bVar2).setOnFacilitySelectedListener(new po.e() { // from class: com.disney.wdpro.facilityui.fragments.t
                @Override // po.e
                public final void C(FinderClusterItem finderClusterItem) {
                    g0.N0(this.a, finderClusterItem);
                }
            });
        }
        this.mapProvider.setOnMapClickListener(new com.disney.wdpro.facilityui.maps.provider.h.a() { // from class: com.disney.wdpro.facilityui.fragments.u
            @Override // com.disney.wdpro.facilityui.maps.provider.h.a
            public final void a(com.disney.wdpro.commons.utils.p pVar) {
                g0.O0(this.a, pVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u0(g0 g0Var) {
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var = g0Var.mapViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
            g1Var = null;
        }
        g1Var.t1();
    }

    private final void v0() {
        setupMap();
        com.disney.wdpro.facilityui.adapters.h hVar = new com.disney.wdpro.facilityui.adapters.h(getActivity(), s0(), t0(), q0(), true, getLiveConfigurations(), getGlueTextUtil());
        this.infoWindowAdapter = hVar;
        hVar.V(new com.disney.wdpro.facilityui.adapters.e.d() { // from class: com.disney.wdpro.facilityui.fragments.r
            @Override // com.disney.wdpro.facilityui.adapters.e.d
            public final void a(int i) {
                g0.w0(this.a, i);
            }
        });
        Location locationC = getLocationMonitor().c(true);
        if (locationC != null) {
            boolean zC = com.disney.wdpro.commons.utils.t.c(((com.disney.wdpro.facilityui.maps.b) this).mapConfiguration.getDestinationPropertyBounds(), locationC);
            com.disney.wdpro.facilityui.viewmodels.g1 g1Var = this.mapViewModel;
            if (g1Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapViewModel");
                g1Var = null;
            }
            g1Var.l1(zC);
            if (!zC || this.followMe) {
                return;
            }
            this.mapProvider.centerOnUserLocation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w0(g0 g0Var, int i) {
        po.d dVar;
        po.d dVar2 = g0Var.mLastSelectedMarker;
        if (dVar2 == null || !dVar2.b() || (dVar = g0Var.mLastSelectedMarker) == null) {
            return;
        }
        dVar.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x0(g0 g0Var, com.google.common.collect.w0 w0Var) {
        if (w0Var != null) {
            com.disney.wdpro.facilityui.maps.provider.b bVar = g0Var.mapProvider;
            if (bVar instanceof com.disney.wdpro.facilityui.maps.provider.a) {
                Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.disney.wdpro.facilityui.maps.provider.BaseMapProvider");
                ((com.disney.wdpro.facilityui.maps.provider.a) bVar).setFacilities(w0Var);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y0(g0 g0Var, Pair pair) {
        if (pair != null) {
            g0Var.R0(pair);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z0(g0 g0Var, Pair pair) {
        g0Var.T0(pair);
        return Unit.INSTANCE;
    }

    @NotNull
    public final com.disney.wdpro.commons.utils.l getGlueTextUtil() {
        com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    @NotNull
    public final LiveConfigurations getLiveConfigurations() {
        LiveConfigurations liveConfigurations = this.liveConfigurations;
        if (liveConfigurations != null) {
            return liveConfigurations;
        }
        Intrinsics.throwUninitializedPropertyAccessException("liveConfigurations");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.commons.monitor.l getLocationMonitor() {
        com.disney.wdpro.commons.monitor.l lVar = this.locationMonitor;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationMonitor");
        return null;
    }

    @Override // com.disney.wdpro.facilityui.maps.b
    @NotNull
    protected com.disney.wdpro.facilityui.maps.s getMapLocationChangeListener(@NotNull com.disney.wdpro.facilityui.maps.r mapConfiguration, @NotNull com.disney.wdpro.facilityui.maps.provider.h mapProvider) {
        Intrinsics.checkNotNullParameter(mapConfiguration, "mapConfiguration");
        Intrinsics.checkNotNullParameter(mapProvider, "mapProvider");
        return new b(mapConfiguration, mapProvider, this);
    }

    @NotNull
    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.facilityui.maps.a
    @NotNull
    /* JADX INFO: renamed from: mapDisplayMode, reason: from getter */
    public com.disney.wdpro.facilityui.maps.a.EnumC0015a getDisneyMode() {
        return this.disneyMode;
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        im.b activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.commons.navigation.NavigationExecutor");
        this.navigator = activity;
    }

    public boolean onBackPressed() {
        po.d dVar = this.mLastSelectedMarker;
        if (dVar == null || !dVar.b()) {
            return false;
        }
        po.d dVar2 = this.mLastSelectedMarker;
        if (dVar2 != null) {
            dVar2.a();
        }
        return true;
    }

    @Override // com.disney.wdpro.facilityui.maps.b, com.disney.wdpro.facilityui.maps.p
    public void onCreate(@Nullable Bundle savedInstanceState) {
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        boolean z = arguments != null ? arguments.getBoolean(ARG_MAP_PEEK, false) : false;
        Bundle arguments2 = getArguments();
        this.showBounds = arguments2 != null ? arguments2.getBoolean(ARG_SHOW_PROPERTY_BOUNDS, false) : false;
        Bundle arguments3 = getArguments();
        this.followMe = arguments3 != null ? arguments3.getBoolean(ARG_FOLLOW_ME, false) : false;
        Bundle arguments4 = getArguments();
        this.showLocateMeButton = arguments4 != null ? arguments4.getBoolean(ARG_SHOW_LOCATE_ME_BUTTON, true) : true;
        Bundle arguments5 = getArguments();
        this.observeUserInteractions = arguments5 != null ? arguments5.getBoolean(ARG_OBSERVE_USER_INTERACTIONS, true) : true;
        Bundle arguments6 = getArguments();
        this.zoomWithLocationFilter = arguments6 != null ? arguments6.getBoolean(ARG_ZOOM_LOCATION_FILTER, true) : true;
        if (z) {
            this.disneyMode = com.disney.wdpro.facilityui.maps.a.EnumC0015a.MINI_MAP;
            g1Var = (com.disney.wdpro.facilityui.viewmodels.g1) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(com.disney.wdpro.facilityui.viewmodels.f2.class);
        } else {
            this.disneyMode = com.disney.wdpro.facilityui.maps.a.EnumC0015a.FULL_MAP;
            g1Var = (com.disney.wdpro.facilityui.viewmodels.g1) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(com.disney.wdpro.facilityui.viewmodels.g1.class);
        }
        this.mapViewModel = g1Var;
    }

    public void onDestroyView() {
        Q0();
        super.onDestroyView();
    }

    public void onDetach() {
        this.navigator = null;
        super/*androidx.fragment.app.Fragment*/.onDetach();
    }

    @Override // com.disney.wdpro.facilityui.maps.b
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

    @Override // com.disney.wdpro.facilityui.maps.b, com.disney.wdpro.facilityui.maps.p
    public void onResume() {
        super.onResume();
        U0();
    }

    @Override // com.disney.wdpro.facilityui.maps.b, com.disney.wdpro.facilityui.maps.p
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        v0();
        observeLiveData();
    }

    @NotNull
    public final y0 q0() {
        y0 y0Var = this.facilityConfig;
        if (y0Var != null) {
            return y0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityConfig");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.facilityui.fragments.finder.d r0() {
        com.disney.wdpro.facilityui.fragments.finder.d dVar = this.facilityDetailNavigationProvider;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityDetailNavigationProvider");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.facilityui.business.u s0() {
        com.disney.wdpro.facilityui.business.u uVar = this.facilityLocationRule;
        if (uVar != null) {
            return uVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityLocationRule");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.facilityui.business.v t0() {
        com.disney.wdpro.facilityui.business.v vVar = this.facilityStatusRule;
        if (vVar != null) {
            return vVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityStatusRule");
        return null;
    }
}
