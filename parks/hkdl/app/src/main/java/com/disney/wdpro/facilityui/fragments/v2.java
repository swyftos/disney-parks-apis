package com.disney.wdpro.facilityui.fragments;

import android.content.Context;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.util.Patterns;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.google.android.gms.vision.barcode.Barcode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ts.CategoryItem;
import ts.MapPinCTA;
import ts.MapPinModel;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 u2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001vB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u001f\u0010\r\u001a\u00020\u00072\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00072\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ+\u0010\u0015\u001a\u00020\u00072\u001a\u0010\u0014\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0006J\u001b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0006J\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u0006J\u000f\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\u0006J\u000f\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010\u0006J\u0019\u0010#\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J-\u0010)\u001a\u0004\u0018\u00010\u001a2\u0006\u0010&\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010\u0006J\u0017\u0010-\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u0013H\u0016¢\u0006\u0004\b-\u0010.J!\u00100\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b0\u00101J\u001f\u00107\u001a\u0002062\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H\u0014¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0007H\u0016¢\u0006\u0004\b9\u0010\u0006J\u000f\u0010:\u001a\u00020\u0013H\u0016¢\u0006\u0004\b:\u0010;J-\u0010A\u001a\u00020\u00072\u0006\u0010=\u001a\u00020<2\u0014\u0010@\u001a\u0010\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020?\u0018\u00010>H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bD\u0010ER\"\u0010G\u001a\u00020F8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010N\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010U\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u0018\u0010[\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010^\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\"\u0010a\u001a\u00020`8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u0016\u0010g\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010i\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010hR\u0016\u0010j\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010hR\u0016\u0010k\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010hR\u0016\u0010l\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010hR\u0016\u0010n\u001a\u00020m8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010p\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010hR\u0018\u0010q\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010s\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010t¨\u0006w"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/v2;", "Lcom/disney/wdpro/facilityui/maps/f;", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Lvo/a;", "Lwt/h$b;", "<init>", "()V", "", "S2", "R2", "", "Lbp/p;", "facilities", "e3", "(Ljava/util/List;)V", "Lts/o;", "clusterData", "k3", "Lkotlin/Pair;", "", "boundsData", "j3", "(Lkotlin/Pair;)V", "N2", "Lut/d;", "marker", "Landroid/view/View;", "getInfoWindow", "(Lut/d;)Landroid/view/View;", "i3", "setupMap", "f3", "l3", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResume", "hidden", "onHiddenChanged", "(Z)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/disney/wdpro/facilityui/maps/r;", "mapConfiguration", "Lwt/h;", "mapProvider", "Lcom/disney/wdpro/facilityui/maps/s;", "getMapLocationChangeListener", "(Lcom/disney/wdpro/facilityui/maps/r;Lwt/h;)Lcom/disney/wdpro/facilityui/maps/s;", "onDestroyView", "onBackPressed", "()Z", "Lcom/disney/wdpro/support/dashboard/Action;", "action", "", "", "analytics", "handleAction", "(Lcom/disney/wdpro/support/dashboard/Action;Ljava/util/Map;)V", "", "getZoomLevel", "()F", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/commons/monitor/l;", "getLocationMonitor", "()Lcom/disney/wdpro/commons/monitor/l;", "setLocationMonitor", "(Lcom/disney/wdpro/commons/monitor/l;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Q2", "()Lcom/disney/wdpro/commons/config/LiveConfigurations;", "setLiveConfigurations", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;)V", "mLastSelectedMarker", "Lut/d;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "infoWindowViewHolder", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Lnt/l;", "infoWindowAdapter", "Lnt/l;", "P2", "()Lnt/l;", "setInfoWindowAdapter", "(Lnt/l;)V", "showBounds", "Z", "followMe", "showLocateMeButton", "zoomWithLocationFilter", "shouldRestoreDialog", "Liu/c2;", "genericMapViewModel", "Liu/c2;", "observeUserInteractions", "mapType", "Ljava/lang/String;", "zoomLevel", "F", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGenericMapFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericMapFragment.kt\ncom/disney/wdpro/facilityui/fragments/GenericMapFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,514:1\n1586#2:515\n1661#2,3:516\n1915#2,2:519\n1642#2,10:521\n1915#2:531\n1916#2:533\n1652#2:534\n1642#2,10:542\n1915#2:552\n1916#2:554\n1652#2:555\n1642#2,10:556\n1915#2:566\n1916#2:568\n1652#2:569\n1#3:532\n1#3:553\n1#3:567\n566#4:535\n551#4,6:536\n*S KotlinDebug\n*F\n+ 1 GenericMapFragment.kt\ncom/disney/wdpro/facilityui/fragments/GenericMapFragment\n*L\n340#1:515\n340#1:516,3\n348#1:519,2\n371#1:521,10\n371#1:531\n371#1:533\n371#1:534\n266#1:542,10\n266#1:552\n266#1:554\n266#1:555\n290#1:556,10\n290#1:566\n290#1:568\n290#1:569\n371#1:532\n266#1:553\n290#1:567\n488#1:535\n488#1:536,6\n*E\n"})
public final class v2 extends com.disney.wdpro.facilityui.maps.f implements ActionHandler, vo.a, wt.h.b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean followMe;
    private iu.c2 genericMapViewModel;

    @Inject
    public nt.l infoWindowAdapter;
    private RecyclerView.f0 infoWindowViewHolder;

    @Inject
    public LiveConfigurations liveConfigurations;

    @Inject
    public com.disney.wdpro.commons.monitor.l locationMonitor;
    private ut.d mLastSelectedMarker;
    private String mapType;
    private boolean shouldRestoreDialog;
    private boolean showBounds;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    private boolean showLocateMeButton = true;
    private boolean zoomWithLocationFilter = true;
    private boolean observeUserInteractions = true;
    private float zoomLevel = 18.0f;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.v2$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jk\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0014R\u0014\u0010\u001a\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0014R\u0014\u0010\u001b\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0014R\u0014\u0010\u001c\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0014R\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010!R\u0014\u0010#\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/v2$a;", "", "<init>", "()V", "", "showPropertyBounds", "followMe", "isMapPeek", "requestLocationPermissions", "observeUserInteractions", "showLocateMeButton", "zoomWithLocationFilter", "", "mapType", "", "zoomLevel", "Lcom/disney/wdpro/facilityui/fragments/v2;", "a", "(ZZZZZZZLjava/lang/String;Ljava/lang/Float;)Lcom/disney/wdpro/facilityui/fragments/v2;", "MAP_TYPE", "Ljava/lang/String;", "ARG_SHOW_PROPERTY_BOUNDS", "ARG_SHOW_LOCATE_ME_BUTTON", "ARG_FOLLOW_ME", "ARG_ZOOM_LOCATION_FILTER", "ARG_ZOOM_LEVEL", "ARG_MAP_PEEK", "ARG_REQUEST_LOCATION_PERMISSIONS", "ARG_OBSERVE_USER_INTERACTIONS", "DEFAULT_SHOW_PROPERTY_BOUNDS", "Z", "", "DEFAULT_BOUNDING_LATERAL_INSET", "I", "NO_PADDING", "DEFAULT_ZOOM_LEVEL", "F", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ v2 b(Companion companion, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String str, Float f, int i, Object obj) {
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
            if ((i & Barcode.ITF) != 0) {
                str = null;
            }
            if ((i & 256) != 0) {
                f = null;
            }
            return companion.a(z, z2, z3, z4, z5, z6, z7, str, f);
        }

        public final v2 a(boolean showPropertyBounds, boolean followMe, boolean isMapPeek, boolean requestLocationPermissions, boolean observeUserInteractions, boolean showLocateMeButton, boolean zoomWithLocationFilter, String mapType, Float zoomLevel) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("showPropertyBounds", showPropertyBounds);
            bundle.putBoolean("showLocateMeButton", showLocateMeButton);
            bundle.putBoolean("followMe", followMe);
            bundle.putBoolean("mapPeek", isMapPeek);
            bundle.putBoolean("requestLocationPermissions", requestLocationPermissions);
            bundle.putBoolean("observeUserInteractions", observeUserInteractions);
            bundle.putBoolean("zoomWithLocationFilter", zoomWithLocationFilter);
            bundle.putString("map_type", mapType);
            if (zoomLevel != null) {
                bundle.putFloat("zoomLevel", zoomLevel.floatValue());
            }
            v2 v2Var = new v2();
            v2Var.setArguments(bundle);
            return v2Var;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/facilityui/fragments/v2$b", "Lcom/disney/wdpro/facilityui/maps/s;", "", "isOnProperty", "", "c", "(Z)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends com.disney.wdpro.facilityui.maps.s {
        final /* synthetic */ com.disney.wdpro.facilityui.maps.r $mapConfiguration;
        final /* synthetic */ wt.h $mapProvider;
        final /* synthetic */ v2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.disney.wdpro.facilityui.maps.r rVar, wt.h hVar, v2 v2Var) {
            super(rVar, hVar);
            this.$mapConfiguration = rVar;
            this.$mapProvider = hVar;
            this.this$0 = v2Var;
        }

        @Override // com.disney.wdpro.facilityui.maps.s
        protected void c(boolean isOnProperty) {
            String strValueOf;
            String strValueOf2;
            super.c(isOnProperty);
            if (this.this$0.followMe && !isOnProperty) {
                ExperienceInfo.DefaultLocation defaultLocation = this.this$0.Q2().getDefaultLocation();
                if (defaultLocation == null || (strValueOf = defaultLocation.getLatitude()) == null) {
                    strValueOf = String.valueOf(this.$mapConfiguration.k());
                }
                double d = Double.parseDouble(strValueOf);
                ExperienceInfo.DefaultLocation defaultLocation2 = this.this$0.Q2().getDefaultLocation();
                if (defaultLocation2 == null || (strValueOf2 = defaultLocation2.getLongitude()) == null) {
                    strValueOf2 = String.valueOf(this.$mapConfiguration.j());
                }
                this.$mapProvider.moveCamera(new bp.p(d, Double.parseDouble(strValueOf2)), this.this$0.zoomLevel);
            }
            iu.c2 c2Var = this.this$0.genericMapViewModel;
            if (c2Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                c2Var = null;
            }
            c2Var.n1(isOnProperty);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/facilityui/fragments/v2$c", "Lnt/o$a;", "", "a", "()V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements nt.o.a {
        c() {
        }

        @Override // nt.o.a
        public void a() {
            ut.d dVar = v2.this.mLastSelectedMarker;
            if (dVar == null || !dVar.b()) {
                return;
            }
            ut.d dVar2 = v2.this.mLastSelectedMarker;
            if (dVar2 != null) {
                dVar2.a();
            }
            ut.d dVar3 = v2.this.mLastSelectedMarker;
            if (dVar3 != null) {
                dVar3.c();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/facilityui/fragments/v2$d", "Lcom/disney/wdpro/facilityui/maps/k$b;", "", "onDismiss", "()V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements com.disney.wdpro.facilityui.maps.k.b {
        d() {
        }

        @Override // com.disney.wdpro.facilityui.maps.k.b
        public void onDismiss() {
            iu.c2 c2Var = v2.this.genericMapViewModel;
            if (c2Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                c2Var = null;
            }
            c2Var.S0(null);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class e implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        e(Function1 function1) {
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

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/facilityui/fragments/v2$f", "Lwt/a$a;", "Lut/d;", "marker", "Landroid/view/View;", "getInfoWindow", "(Lut/d;)Landroid/view/View;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f implements wt.a.InterfaceC0143a {
        f() {
        }

        @Override // wt.a.InterfaceC0143a
        public View getInfoWindow(ut.d marker) {
            return v2.this.getInfoWindow(marker);
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/disney/wdpro/facilityui/fragments/v2$g", "Lms/l;", "Lut/c;", "Lts/o;", "item", "", "b", "(Lut/c;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class g implements ms.l<ut.c<MapPinModel>> {
        g() {
        }

        @Override // ms.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ut.c<MapPinModel> item) {
            Intrinsics.checkNotNullParameter(item, "item");
            iu.c2 c2Var = v2.this.genericMapViewModel;
            if (c2Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                c2Var = null;
            }
            c2Var.S0(item);
        }
    }

    private final void N2() {
        iu.c2 c2Var = this.genericMapViewModel;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        bp.q qVarT0 = c2Var.getCameraBounds();
        if (qVarT0 != null) {
            this.mapProvider.moveCamera(qVarT0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O2(v2 v2Var) {
        iu.c2 c2Var = v2Var.genericMapViewModel;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        c2Var.N1();
    }

    private final void R2() {
        setupMap();
        P2().S(this);
        P2().P(false);
        P2().U(new c());
        Location locationB = getLocationMonitor().b(true);
        if (locationB != null) {
            boolean zC = bp.t.c(((com.disney.wdpro.facilityui.maps.f) this).mapConfiguration.m(), locationB);
            iu.c2 c2Var = this.genericMapViewModel;
            if (c2Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                c2Var = null;
            }
            c2Var.n1(zC);
            if (!zC || this.followMe) {
                return;
            }
            this.mapProvider.centerOnUserLocation();
        }
    }

    private final void S2() {
        iu.c2 c2Var = this.genericMapViewModel;
        iu.c2 c2Var2 = null;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        manage(c2Var.v0()).observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.h2
            public final Object invoke(Object obj) {
                return v2.T2(this.a, (com.google.common.collect.k0) obj);
            }
        }));
        iu.c2 c2Var3 = this.genericMapViewModel;
        if (c2Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var3 = null;
        }
        manage(c2Var3.Y()).observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.n2
            public final Object invoke(Object obj) {
                return v2.U2(this.a, (Pair) obj);
            }
        }));
        iu.c2 c2Var4 = this.genericMapViewModel;
        if (c2Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var4 = null;
        }
        manage(c2Var4.g0()).observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.o2
            public final Object invoke(Object obj) {
                return v2.W2(this.a, (List) obj);
            }
        }));
        iu.c2 c2Var5 = this.genericMapViewModel;
        if (c2Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var5 = null;
        }
        manage(c2Var5.o0()).observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.p2
            public final Object invoke(Object obj) {
                return v2.X2(this.a, (List) obj);
            }
        }));
        if (this.observeUserInteractions) {
            iu.c2 c2Var6 = this.genericMapViewModel;
            if (c2Var6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                c2Var6 = null;
            }
            manage(c2Var6.X()).observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.q2
                public final Object invoke(Object obj) {
                    return v2.Y2(this.a, (Integer) obj);
                }
            }));
            iu.c2 c2Var7 = this.genericMapViewModel;
            if (c2Var7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                c2Var7 = null;
            }
            manage(c2Var7.a1()).observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.r2
                public final Object invoke(Object obj) {
                    return v2.Z2(this.a, (List) obj);
                }
            }));
            iu.c2 c2Var8 = this.genericMapViewModel;
            if (c2Var8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                c2Var8 = null;
            }
            manage(c2Var8.D0()).observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.s2
                public final Object invoke(Object obj) {
                    return v2.a3(this.a, (Boolean) obj);
                }
            }));
            iu.c2 c2Var9 = this.genericMapViewModel;
            if (c2Var9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                c2Var9 = null;
            }
            manage(c2Var9.z0()).observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.t2
                public final Object invoke(Object obj) {
                    return v2.b3(this.a, (MapPinModel) obj);
                }
            }));
            iu.c2 c2Var10 = this.genericMapViewModel;
            if (c2Var10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                c2Var10 = null;
            }
            manage(c2Var10.Q1()).observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.u2
                public final Object invoke(Object obj) {
                    return v2.c3(this.a, (List) obj);
                }
            }));
            iu.c2 c2Var11 = this.genericMapViewModel;
            if (c2Var11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                c2Var11 = null;
            }
            manage(c2Var11.i0()).observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.i2
                public final Object invoke(Object obj) {
                    return v2.d3(this.a, (CategoryItem) obj);
                }
            }));
            iu.c2 c2Var12 = this.genericMapViewModel;
            if (c2Var12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            } else {
                c2Var2 = c2Var12;
            }
            manage(c2Var2.M0()).observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.m2
                public final Object invoke(Object obj) {
                    return v2.V2(this.a, (rt.a) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T2(v2 v2Var, com.google.common.collect.k0 k0Var) {
        if (k0Var != null) {
            wt.b bVar = v2Var.mapProvider;
            if (bVar instanceof wt.k) {
                Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.disney.wdpro.facilityui.maps.provider.NewBaseMapProvider");
                wt.k kVar = (wt.k) bVar;
                iu.c2 c2Var = v2Var.genericMapViewModel;
                if (c2Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                    c2Var = null;
                }
                kVar.b(k0Var, c2Var.c0());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U2(v2 v2Var, Pair pair) {
        if (pair != null) {
            v2Var.j3(pair);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V2(v2 v2Var, rt.a aVar) {
        nt.l lVarP2 = v2Var.P2();
        Intrinsics.checkNotNull(aVar);
        lVarP2.X(aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W2(v2 v2Var, List list) {
        v2Var.k3(list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X2(v2 v2Var, List list) {
        if (list != null && v2Var.zoomWithLocationFilter) {
            v2Var.zoomWithLocationFilter = false;
            bp.q.a aVar = new bp.q.a();
            Iterator it = list.iterator();
            boolean z = false;
            while (it.hasNext()) {
                bp.q qVar = (bp.q) it.next();
                aVar.b(qVar.c());
                aVar.b(qVar.d());
                z = true;
            }
            if (z) {
                v2Var.mapProvider.moveCamera(aVar.a(), 0);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y2(v2 v2Var, Integer num) {
        ut.d dVar;
        if (num != null && num.intValue() == 4 && (dVar = v2Var.mLastSelectedMarker) != null) {
            dVar.a();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z2(v2 v2Var, List list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ts.k kVarE = ((MapPinModel) it.next()).getMapPinItemBubble();
                if (kVarE != null) {
                    arrayList.add(kVarE);
                }
            }
            v2Var.t2(CollectionsKt.toList(arrayList), true, v2Var);
            com.disney.wdpro.facilityui.maps.k kVar = v2Var.mapInfoWindowDialogFragment;
            if (kVar != null) {
                kVar.z2(v2Var.new d());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a3(v2 v2Var, Boolean bool) {
        v2Var.l3();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b3(v2 v2Var, MapPinModel oVar) {
        Lazy<MapPinCTA> lazyA;
        MapPinCTA mapPinCTA;
        ts.k kVarE = oVar.getMapPinItemBubble();
        if (kVarE != null && (lazyA = kVarE.a()) != null && (mapPinCTA = (MapPinCTA) lazyA.getValue()) != null) {
            v2Var.handleAction(mapPinCTA.getAction(), mapPinCTA.e());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c3(v2 v2Var, List list) {
        List list2;
        ut.d dVar;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ts.k kVarE = ((MapPinModel) it.next()).getMapPinItemBubble();
                if (kVarE != null) {
                    arrayList.add(kVarE);
                }
            }
            list2 = CollectionsKt.toList(arrayList);
        } else {
            list2 = null;
        }
        v2Var.P2().setItemsAndNotify(list2);
        ut.d dVar2 = v2Var.mLastSelectedMarker;
        if (dVar2 != null && dVar2 != null && dVar2.b() && (dVar = v2Var.mLastSelectedMarker) != null) {
            dVar.c();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d3(v2 v2Var, CategoryItem categoryItem) {
        v2Var.P2().N();
        return Unit.INSTANCE;
    }

    private final void e3(List<? extends bp.p> facilities) {
        List<? extends bp.p> list = facilities;
        if (list == null || list.isEmpty()) {
            N2();
            return;
        }
        iu.c2 c2Var = this.genericMapViewModel;
        iu.c2 c2Var2 = null;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        com.google.common.collect.j0<e80.s> j0VarI1 = c2Var.i1();
        if (j0VarI1 != null && !j0VarI1.isEmpty()) {
            iu.c2 c2Var3 = this.genericMapViewModel;
            if (c2Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            } else {
                c2Var2 = c2Var3;
            }
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(j0VarI1, 10));
            Iterator it = j0VarI1.iterator();
            while (it.hasNext()) {
                arrayList.add(((e80.s) it.next()).getId());
            }
            c2Var2.l0(arrayList);
            this.zoomWithLocationFilter = true;
            return;
        }
        if (facilities != null && facilities.size() == 1) {
            bp.p next = facilities.iterator().next();
            this.mapProvider.moveCamera(new bp.p(next.getLatitude(), next.getLongitude()), this.zoomLevel);
            return;
        }
        bp.q.a aVar = new bp.q.a();
        if (facilities != null) {
            for (bp.p pVar : facilities) {
                aVar.b(new bp.p(pVar.getLatitude(), pVar.getLongitude()));
            }
        }
        bp.q qVarA = aVar.a();
        TypedValue typedValue = new TypedValue();
        getResources().getValue(ls.g2.screen_size_factor, typedValue, true);
        this.mapProvider.moveCamera(qVarA, (int) (getResources().getDisplayMetrics().widthPixels * typedValue.getFloat()), (int) (getResources().getDisplayMetrics().heightPixels * typedValue.getFloat()));
    }

    private final void f3() {
        this.mapProvider.setPadding(30, 0, 30, (int) getResources().getDimension(ls.g2.margin_normal));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g3(v2 v2Var, ut.d dVar) {
        iu.c2 c2Var = v2Var.genericMapViewModel;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        c2Var.W0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getInfoWindow(ut.d marker) {
        if (getActivity() != null) {
            iu.c2 c2Var = this.genericMapViewModel;
            if (c2Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                c2Var = null;
            }
            if (c2Var.h1() != null) {
                iu.c2 c2Var2 = this.genericMapViewModel;
                if (c2Var2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                    c2Var2 = null;
                }
                if (c2Var2.F1()) {
                    this.mapProvider.getMapView().post(new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.l2
                        @Override // java.lang.Runnable
                        public final void run() {
                            v2.O2(this.a);
                        }
                    });
                    return null;
                }
                this.mLastSelectedMarker = marker;
                if (this.infoWindowViewHolder == null) {
                    nt.l lVarP2 = P2();
                    ViewGroup mapView = this.mapProvider.getMapView();
                    Intrinsics.checkNotNull(mapView);
                    this.infoWindowViewHolder = lVarP2.onCreateViewHolder(mapView, P2().getItemViewType(0));
                }
                nt.l lVarP3 = P2();
                RecyclerView.f0 f0Var = this.infoWindowViewHolder;
                Intrinsics.checkNotNull(f0Var);
                lVarP3.onBindViewHolder(f0Var, 0);
                wt.b bVar = this.mapProvider;
                RecyclerView.f0 f0Var2 = this.infoWindowViewHolder;
                Intrinsics.checkNotNull(f0Var2);
                bVar.setMarkerWithInfoWindow(marker, f0Var2.itemView);
                RecyclerView.f0 f0Var3 = this.infoWindowViewHolder;
                Intrinsics.checkNotNull(f0Var3);
                return f0Var3.itemView;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h3(v2 v2Var, bp.p pVar) {
        iu.c2 c2Var = v2Var.genericMapViewModel;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        c2Var.S0(null);
    }

    private final void i3() {
        this.mapProvider.setLocationChangeListener(null);
    }

    private final void j3(Pair<? extends List<? extends bp.p>, Boolean> boundsData) {
        List<? extends bp.p> list = (List) boundsData.getFirst();
        if (((Boolean) boundsData.getSecond()).booleanValue()) {
            e3(list);
        } else {
            N2();
        }
    }

    private final void k3(List<MapPinModel> clusterData) {
        List list;
        int itemViewType = P2().getItemCount() > 0 ? P2().getItemViewType(0) : -1;
        if (clusterData != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = clusterData.iterator();
            while (it.hasNext()) {
                ts.k kVarE = ((MapPinModel) it.next()).getMapPinItemBubble();
                if (kVarE != null) {
                    arrayList.add(kVarE);
                }
            }
            list = CollectionsKt.toList(arrayList);
        } else {
            list = null;
        }
        P2().setItemsAndNotify(list);
        if (itemViewType == -1 || clusterData == null || itemViewType == P2().getItemViewType(0)) {
            return;
        }
        this.infoWindowViewHolder = null;
    }

    private final void l3() {
        if (this.showLocateMeButton && this.mapProvider.showLocateMe()) {
            locateMeButtonDisplay(true);
        } else {
            getLocateMeButton().setVisibility(8);
        }
    }

    private final void setupMap() {
        this.mapProvider.setInfoWindowAdapter(new f());
        this.mapProvider.setOnInfoWindowClickListener(new wt.a.b() { // from class: com.disney.wdpro.facilityui.fragments.j2
            @Override // wt.a.b
            public final void R0(ut.d dVar) {
                v2.g3(this.a, dVar);
            }
        });
        f3();
        wt.b bVar = this.mapProvider;
        if (bVar instanceof wt.k) {
            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.disney.wdpro.facilityui.maps.provider.NewBaseMapProvider");
            wt.k kVar = (wt.k) bVar;
            Bundle arguments = getArguments();
            kVar.followUser(arguments != null ? arguments.getBoolean("followMe") : false);
        }
        if (this.showBounds) {
            displayBounds(((com.disney.wdpro.facilityui.maps.f) this).mapConfiguration.m());
        }
        wt.b bVar2 = this.mapProvider;
        if (bVar2 instanceof wt.k) {
            Intrinsics.checkNotNull(bVar2, "null cannot be cast to non-null type com.disney.wdpro.facilityui.maps.provider.NewBaseMapProvider");
            ((wt.k) bVar2).a(new g());
        }
        this.mapProvider.setOnMapClickListener(new wt.h.a() { // from class: com.disney.wdpro.facilityui.fragments.k2
            @Override // wt.h.a
            public final void a(bp.p pVar) {
                v2.h3(this.a, pVar);
            }
        });
    }

    public final nt.l P2() {
        nt.l lVar = this.infoWindowAdapter;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("infoWindowAdapter");
        return null;
    }

    public final LiveConfigurations Q2() {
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

    @Override // com.disney.wdpro.facilityui.maps.f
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

    @Override // wt.h.b
    public float getZoomLevel() {
        return this.zoomLevel;
    }

    public /* bridge */ void handleAction(Action action, Map<String, String> map, Set<String> set) {
        super.handleAction(action, map, set);
    }

    @Override // vo.a
    public boolean onBackPressed() {
        ut.d dVar = this.mLastSelectedMarker;
        if (dVar != null && dVar.b()) {
            ut.d dVar2 = this.mLastSelectedMarker;
            if (dVar2 != null) {
                dVar2.a();
            }
            return true;
        }
        iu.c2 c2Var = this.genericMapViewModel;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        c2Var.s0("Back");
        return false;
    }

    @Override // com.disney.wdpro.facilityui.maps.f, com.disney.wdpro.facilityui.maps.p, com.disney.wdpro.commons.f
    public void onCreate(Bundle savedInstanceState) {
        String string;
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
        this.genericMapViewModel = z ? (iu.c2) androidx.lifecycle.v1.d(requireActivity(), getViewModelFactory()).a(iu.j1.class) : (iu.c2) androidx.lifecycle.v1.d(requireActivity(), getViewModelFactory()).a(iu.c2.class);
        Bundle arguments7 = getArguments();
        if (arguments7 != null && (string = arguments7.getString("map_type")) != null) {
            this.mapType = string;
        }
        Bundle arguments8 = getArguments();
        if (arguments8 != null) {
            float fL = arguments8.getFloat("zoomLevel");
            float minZoom = ((com.disney.wdpro.facilityui.maps.f) this).mapConfiguration.getMinZoom();
            if (fL > ((com.disney.wdpro.facilityui.maps.f) this).mapConfiguration.getMaxZoom() || minZoom > fL) {
                fL = ((com.disney.wdpro.facilityui.maps.f) this).mapConfiguration.l();
            }
            this.zoomLevel = fL;
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.f
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        this.mapProvider.setZoomLevelProvider(this);
        return viewOnCreateView;
    }

    @Override // com.disney.wdpro.commons.f
    public void onDestroyView() {
        i3();
        super.onDestroyView();
    }

    @Override // com.disney.wdpro.facilityui.maps.f, com.disney.wdpro.commons.f
    public void onHiddenChanged(boolean hidden) {
        com.disney.wdpro.facilityui.maps.k kVar;
        super.onHiddenChanged(hidden);
        if (hidden && (kVar = this.mapInfoWindowDialogFragment) != null && kVar.isVisible()) {
            this.shouldRestoreDialog = true;
            com.disney.wdpro.facilityui.maps.k kVar2 = this.mapInfoWindowDialogFragment;
            if (kVar2 != null) {
                kVar2.dismiss();
                return;
            }
            return;
        }
        if (hidden || !this.shouldRestoreDialog) {
            this.shouldRestoreDialog = false;
            return;
        }
        com.disney.wdpro.facilityui.maps.k kVar3 = this.mapInfoWindowDialogFragment;
        if (kVar3 != null) {
            kVar3.show(getParentFragmentManager(), "dialog");
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.f, com.disney.wdpro.facilityui.maps.p, com.disney.wdpro.commons.f
    public void onResume() {
        super.onResume();
        l3();
    }

    @Override // com.disney.wdpro.facilityui.maps.f, com.disney.wdpro.facilityui.maps.p
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        R2();
        S2();
        String str = this.mapType;
        if (str != null) {
            iu.c2 c2Var = this.genericMapViewModel;
            if (c2Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                c2Var = null;
            }
            c2Var.o1(str);
        }
    }

    public void handleAction(Action action, Map<String, String> analytics) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof Action.NavigationCall) {
            if (analytics != null && analytics.containsKey("action")) {
                qm.j jVar = this.analyticsHelper;
                String str = analytics.get("action");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, String> entry : analytics.entrySet()) {
                    if (!Intrinsics.areEqual(entry.getKey(), "action")) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                jVar.b(str, linkedHashMap);
            }
            this.childNavigator.o(((Action.NavigationCall) action).getNavigationEntry());
            return;
        }
        if (action instanceof Action.MethodCall) {
            ((Action.MethodCall) action).getMethod().invoke();
            return;
        }
        Action.DeepLink deepLink = (Action.DeepLink) action;
        if (Patterns.WEB_URL.matcher(deepLink.getUrl()).matches()) {
            this.childNavigator.t(Uri.parse(deepLink.getUrl())).l().navigate();
            return;
        }
        com.disney.wdpro.aligator.c cVar = this.childNavigator;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DeepLinkNavigationEntry.b bVarT = cVar.t(com.disney.wdpro.commons.deeplink.g0.a(contextRequireContext, deepLink.getUrl()));
        String content = deepLink.getContent();
        if (content != null) {
            Bundle bundle = new Bundle();
            bundle.putString("actionContentKey", content);
            bVarT.o(bundle);
        }
        bVarT.navigate();
    }
}
