package jp.tokyodisneyresort.portalapp.ui.details.map;

import D8.LocationState;
import I8.q0;
import U7.C1940p;
import U7.C1960z0;
import U7.D0;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.maps.model.LatLng;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import jp.tokyodisneyresort.portalapp.ui.main.map.card.FacilityCardListViewPager;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.C1277e;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1314j;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p070x8.C1830s1;
import p070x8.C1858y;

/* JADX INFO: compiled from: DetailMapActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 ½\u00012\u00020\u00012\u00020\u0002:\u0002¾\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001a\u0010\u0004J\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001c\u0010\rJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J-\u0010&\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010%\u001a\u00020$H\u0017¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0007H\u0007¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0007H\u0007¢\u0006\u0004\b)\u0010\u0004J\u0017\u0010,\u001a\u00020\u00072\u0006\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010H\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010P\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR.\u0010Z\u001a\b\u0012\u0004\u0012\u00020R0Q8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bS\u0010T\u0012\u0004\bY\u0010\u0004\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010b\u001a\u00020[8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010j\u001a\u00020c8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\"\u0010r\u001a\u00020k8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010z\u001a\u00020s8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR%\u0010\u0082\u0001\u001a\u00020{8\u0016@\u0016X\u0096.¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R!\u0010\u0088\u0001\u001a\u00030\u0083\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R!\u0010\u008d\u0001\u001a\u00030\u0089\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010\u0085\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R!\u0010\u0092\u0001\u001a\u00030\u008e\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008f\u0001\u0010\u0085\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R \u0010\u0096\u0001\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u0085\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R!\u0010\u009b\u0001\u001a\u00030\u0097\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u0085\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001RF\u0010\u009f\u0001\u001a)\u0012\r\u0012\u000b \u009c\u0001*\u0004\u0018\u00010\"0\" \u009c\u0001*\u0013\u0012\u000f\b\u0001\u0012\u000b \u009c\u0001*\u0004\u0018\u00010\"0\"0!0!8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bf\u0010\u0085\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R#\u0010¤\u0001\u001a\u0005\u0018\u00010 \u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¡\u0001\u0010\u0085\u0001\u001a\u0006\b¢\u0001\u0010£\u0001RG\u0010§\u0001\u001a)\u0012\r\u0012\u000b \u009c\u0001*\u0004\u0018\u00010\"0\" \u009c\u0001*\u0013\u0012\u000f\b\u0001\u0012\u000b \u009c\u0001*\u0004\u0018\u00010\"0\"0!0!8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¥\u0001\u0010\u0085\u0001\u001a\u0006\b¦\u0001\u0010\u009e\u0001R#\u0010¬\u0001\u001a\u0005\u0018\u00010¨\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b©\u0001\u0010\u0085\u0001\u001a\u0006\bª\u0001\u0010«\u0001R\u001a\u0010°\u0001\u001a\u00030\u00ad\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u001a\u0010´\u0001\u001a\u00030±\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u0019\u0010¶\u0001\u001a\u00030\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bµ\u0001\u0010|R\"\u0010¹\u0001\u001a\u0004\u0018\u00010\"8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b·\u0001\u0010\u0085\u0001\u001a\u0006\b¸\u0001\u0010\u0095\u0001R\"\u0010¼\u0001\u001a\u0004\u0018\u00010\"8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bº\u0001\u0010\u0085\u0001\u001a\u0006\b»\u0001\u0010\u0095\u0001¨\u0006¿\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/map/DetailMapActivity;", "LI8/q0;", "Lk9/m;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "item", "Lza/G;", "x5", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onStart", "finish", "onResume", "onPause", "onStop", "onDestroy", "outState", "onSaveInstanceState", "onLowMemory", "Landroid/view/View;", "V2", "()Landroid/view/View;", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Z4", "v5", "LSb/a;", "request", "w5", "(LSb/a;)V", "LQ4/k;", "w", "()LQ4/k;", "Lw8/d;", "F", "Lw8/d;", "e5", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/DetailMapScreenStore;", "G", "Ljp/tokyodisneyresort/portalapp/flux/stores/DetailMapScreenStore;", "o5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/DetailMapScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/DetailMapScreenStore;)V", "sharedStore", "Lx8/y;", "H", "Lx8/y;", "d5", "()Lx8/y;", "setActionCreator", "(Lx8/y;)V", "actionCreator", "Lx8/s1;", "I", "Lx8/s1;", "i5", "()Lx8/s1;", "setLocationActionCreator", "(Lx8/s1;)V", "locationActionCreator", "Lw8/q;", "LD8/u;", "J", "Lw8/q;", "j5", "()Lw8/q;", "setLocationDispatcher", "(Lw8/q;)V", "getLocationDispatcher$annotations", "locationDispatcher", "LQ4/d;", "V", "LQ4/d;", "A0", "()LQ4/d;", "L", "(LQ4/d;)V", "fusedLocationClient", "Lk9/m$b;", "W", "Lk9/m$b;", "n0", "()Lk9/m$b;", "e0", "(Lk9/m$b;)V", "locationCallBack", "Lcom/google/android/gms/location/LocationRequest;", "X", "Lcom/google/android/gms/location/LocationRequest;", "d0", "()Lcom/google/android/gms/location/LocationRequest;", "N", "(Lcom/google/android/gms/location/LocationRequest;)V", "locationRequest", "LQ4/m;", "Y", "LQ4/m;", "R0", "()LQ4/m;", "h0", "(LQ4/m;)V", "locationSettingsRequest", "LQ4/r;", "Z", "LQ4/r;", "m", "()LQ4/r;", "K", "(LQ4/r;)V", "settingsClient", "", "i0", "Lza/k;", "g5", "()J", "facilityId", "LT7/h;", "j0", "h5", "()LT7/h;", "facilityType", "", "k0", "t5", "()Z", "isSnapPhoto", "l0", "m5", "()Ljava/lang/String;", "reservationId", "Lta/e;", "m0", "n5", "()Lta/e;", "reservationType", "kotlin.jvm.PlatformType", "q5", "()[Ljava/lang/String;", "tpsLocationCodes", "LO7/l;", "o0", "f5", "()LO7/l;", "facilityCategory", "p0", "p5", "sortedRecommendFoodsFacilityCodes", "Lta/n;", "q0", "r5", "()Lta/n;", "transitionType", "Lic/b;", "r0", "Lic/b;", "subscriptions", "Lx7/m;", "s0", "Lx7/m;", "binding", "t0", "cardsInitialized", "u0", "k5", "premierAccessLat", "v0", "l5", "premierAccessLong", "w0", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class DetailMapActivity extends q0 implements p029k9.m {

    /* JADX INFO: renamed from: w0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @o7.a
    public DetailMapScreenStore sharedStore;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @o7.a
    public C1858y actionCreator;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @o7.a
    public C1830s1 locationActionCreator;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @o7.a
    public p066w8.q<LocationState> locationDispatcher;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public Q4.d fusedLocationClient;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public k9.m.b locationCallBack;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public LocationRequest locationRequest;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public Q4.m locationSettingsRequest;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public Q4.r settingsClient;

    /* JADX INFO: renamed from: r0, reason: from kotlin metadata */
    private ic.b subscriptions;

    /* JADX INFO: renamed from: s0, reason: from kotlin metadata */
    private x7.m binding;

    /* JADX INFO: renamed from: t0, reason: from kotlin metadata */
    private boolean cardsInitialized;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    private final p079za.k facilityId = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.d
        @Override // Ka.a
        public final Object invoke() {
            return Long.valueOf(DetailMapActivity.b5(this.a));
        }
    });

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    private final p079za.k facilityType = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.f
        @Override // Ka.a
        public final Object invoke() {
            return DetailMapActivity.c5(this.a);
        }
    });

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    private final p079za.k isSnapPhoto = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.g
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(DetailMapActivity.u5(this.a));
        }
    });

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    private final p079za.k reservationId = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.h
        @Override // Ka.a
        public final Object invoke() {
            return DetailMapActivity.M5(this.a);
        }
    });

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    private final p079za.k reservationType = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.i
        @Override // Ka.a
        public final Object invoke() {
            return DetailMapActivity.N5(this.a);
        }
    });

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    private final p079za.k tpsLocationCodes = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.j
        @Override // Ka.a
        public final Object invoke() {
            return DetailMapActivity.R5(this.a);
        }
    });

    /* JADX INFO: renamed from: o0, reason: from kotlin metadata */
    private final p079za.k facilityCategory = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.k
        @Override // Ka.a
        public final Object invoke() {
            return DetailMapActivity.a5(this.a);
        }
    });

    /* JADX INFO: renamed from: p0, reason: from kotlin metadata */
    private final p079za.k sortedRecommendFoodsFacilityCodes = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.m
        @Override // Ka.a
        public final Object invoke() {
            return DetailMapActivity.O5(this.a);
        }
    });

    /* JADX INFO: renamed from: q0, reason: from kotlin metadata */
    private final p079za.k transitionType = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.n
        @Override // Ka.a
        public final Object invoke() {
            return DetailMapActivity.S5(this.a);
        }
    });

    /* JADX INFO: renamed from: u0, reason: from kotlin metadata */
    private final p079za.k premierAccessLat = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.o
        @Override // Ka.a
        public final Object invoke() {
            return DetailMapActivity.K5(this.a);
        }
    });

    /* JADX INFO: renamed from: v0, reason: from kotlin metadata */
    private final p079za.k premierAccessLong = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.e
        @Override // Ka.a
        public final Object invoke() {
            return DetailMapActivity.L5(this.a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DetailMapActivity.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0016\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J]\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u001b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010 \u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u001b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b \u0010\u001eR\u0014\u0010!\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\"R\u0014\u0010$\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\"R\u0014\u0010%\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\"R\u0014\u0010&\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\"R\u0014\u0010'\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010\"R\u0014\u0010(\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010\"R\u0014\u0010)\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010\"R\u0014\u0010*\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010\"R\u0014\u0010+\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010\"R\u0014\u0010,\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010\"R\u0014\u0010-\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010\"R\u0014\u0010.\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00100\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010\"¨\u00061"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/map/DetailMapActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "id", "LT7/h;", "category", "", "isSnapPhoto", "LO7/l;", "facilityCategory", "Lta/n;", "transitionType", "", "premierAccessLat", "premierAccessLong", "Landroid/content/Intent;", "a", "(Landroid/content/Context;JLT7/h;ZLO7/l;Lta/n;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "reservationId", "Lta/e;", "reservationType", "b", "(Landroid/content/Context;Ljava/lang/String;Lta/e;Lta/n;)Landroid/content/Intent;", "", "tpsLocationCodes", "g", "(Landroid/content/Context;[Ljava/lang/String;Lta/n;)Landroid/content/Intent;", "recommendFoodsFacilityCodes", "e", "TAG", "Ljava/lang/String;", "KEY_FACILITY_ID", "KEY_FACILITY_TYPE", "KEY_RESERVATION_ID", "KEY_RESERVATION_TYPE", "KEY_TPS_LOCATION_CODES", "KEY_RECOMMEND_FOODS_FACILITY_CODES", "KEY_SNAP_PHOTO", "KEY_FACILITY_CATEGORY", "KEY_TRANSITION_TYPE", "KEY_PREMIER_ACCESS_LAT", "KEY_PREMIER_ACCESS_LONG", "DEFAULT_FACILITY_ID", "J", "DEFAULT_RESERVATION_ID", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public static /* synthetic */ Intent d(Companion companion, Context context, String str, p058ta.e eVar, p058ta.n nVar, int i, Object obj) {
            if ((i & 8) != 0) {
                nVar = ta.n.e.b;
            }
            return companion.b(context, str, eVar, nVar);
        }

        public static /* synthetic */ Intent f(Companion companion, Context context, String[] strArr, p058ta.n nVar, int i, Object obj) {
            if ((i & 4) != 0) {
                nVar = ta.n.e.b;
            }
            return companion.e(context, strArr, nVar);
        }

        public static /* synthetic */ Intent h(Companion companion, Context context, String[] strArr, p058ta.n nVar, int i, Object obj) {
            if ((i & 4) != 0) {
                nVar = ta.n.e.b;
            }
            return companion.g(context, strArr, nVar);
        }

        public final Intent a(Context context, long id, T7.h category, boolean isSnapPhoto, O7.l facilityCategory, p058ta.n transitionType, String premierAccessLat, String premierAccessLong) {
            C1346t.f(context, "context");
            C1346t.f(category, "category");
            C1346t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) DetailMapActivity.class);
            intent.putExtra("key_facility_id", id);
            intent.putExtra("key_facility_type", (Serializable) category);
            intent.putExtra("key_snap_photo", isSnapPhoto);
            if (facilityCategory != null) {
                intent.putExtra("key_facility_category", (Serializable) facilityCategory);
            }
            intent.putExtra("key_transition_type", transitionType);
            if (premierAccessLat != null) {
                intent.putExtra("key_premier_access_lat", premierAccessLat);
            }
            if (premierAccessLong != null) {
                intent.putExtra("key_premier_access_long", premierAccessLong);
            }
            return intent;
        }

        public final Intent b(Context context, String reservationId, p058ta.e reservationType, p058ta.n transitionType) {
            C1346t.f(context, "context");
            C1346t.f(reservationId, "reservationId");
            C1346t.f(reservationType, "reservationType");
            C1346t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) DetailMapActivity.class);
            intent.putExtra("key_reservation_id", reservationId);
            intent.putExtra("key_reservation_type", reservationType);
            intent.putExtra("key_transition_type", transitionType);
            return intent;
        }

        public final Intent e(Context context, String[] recommendFoodsFacilityCodes, p058ta.n transitionType) {
            C1346t.f(context, "context");
            C1346t.f(recommendFoodsFacilityCodes, "recommendFoodsFacilityCodes");
            C1346t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) DetailMapActivity.class);
            intent.putExtra("key_recommend_foods_facility_codes", recommendFoodsFacilityCodes);
            intent.putExtra("key_transition_type", transitionType);
            return intent;
        }

        public final Intent g(Context context, String[] tpsLocationCodes, p058ta.n transitionType) {
            C1346t.f(context, "context");
            C1346t.f(tpsLocationCodes, "tpsLocationCodes");
            C1346t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) DetailMapActivity.class);
            intent.putExtra("key_tps_facility_ids", tpsLocationCodes);
            intent.putExtra("key_transition_type", transitionType);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DetailMapActivity.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/details/map/DetailMapActivity$b", "LQ4/k;", "Lcom/google/android/gms/location/LocationResult;", "locationResult", "Lza/G;", "b", "(Lcom/google/android/gms/location/LocationResult;)V", "Lcom/google/android/gms/location/LocationAvailability;", "locationAvailability", "a", "(Lcom/google/android/gms/location/LocationAvailability;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b extends Q4.k {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p079za.G f(DetailMapActivity detailMapActivity, Q4.n nVar) {
            p066w8.q.g(detailMapActivity.j5(), new Ka.a[]{detailMapActivity.i5().l()}, null, null, 6, null);
            return p079za.G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(Ka.l lVar, Object obj) {
            lVar.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(DetailMapActivity detailMapActivity, Exception it) {
            C1346t.f(it, "it");
            p066w8.q.g(detailMapActivity.j5(), new Ka.a[]{detailMapActivity.i5().j()}, null, null, 6, null);
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [android.app.Activity, jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity] */
        /* JADX WARN: Type inference failed for: r3v1, types: [android.app.Activity, jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity] */
        public void a(LocationAvailability locationAvailability) {
            C1346t.f(locationAvailability, "locationAvailability");
            if (locationAvailability.h()) {
                return;
            }
            X4.j jVarH = DetailMapActivity.this.m().h(DetailMapActivity.this.R0());
            final ?? r0 = DetailMapActivity.this;
            final Ka.l lVar = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.x
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return DetailMapActivity.b.f(r0, (Q4.n) obj);
                }
            };
            X4.j jVarH2 = jVarH.h((Activity) r0, new X4.g() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.y
                public final void onSuccess(Object obj) {
                    DetailMapActivity.b.g(lVar, obj);
                }
            });
            final ?? r3 = DetailMapActivity.this;
            jVarH2.e((Activity) r3, new X4.f() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.z
                public final void b(Exception exc) {
                    DetailMapActivity.b.h(r3, exc);
                }
            });
        }

        public void b(LocationResult locationResult) {
            C1346t.f(locationResult, "locationResult");
            Location locationH = locationResult.h();
            if (locationH != null) {
                DetailMapActivity detailMapActivity = DetailMapActivity.this;
                p066w8.q.g(detailMapActivity.j5(), new Ka.a[]{detailMapActivity.i5().n(new LatLng(locationH.getLatitude(), locationH.getLongitude()))}, null, null, 6, null);
            } else {
                DetailMapActivity detailMapActivity2 = DetailMapActivity.this;
                p066w8.q.g(detailMapActivity2.j5(), new Ka.a[]{detailMapActivity2.i5().l()}, null, null, 6, null);
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DetailMapActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A5(DetailMapActivity detailMapActivity, com.google.android.gms.maps.c it) {
        C1346t.f(it, "it");
        it.m(0);
        p066w8.d.c(detailMapActivity.e5(), new ActionCreate[]{detailMapActivity.d5().i()}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B5(DetailMapActivity detailMapActivity, p079za.q qVar) {
        C1346t.f(qVar, "<destruct>");
        List<TdrClusterItem> list = (List) qVar.b();
        x7.m mVar = detailMapActivity.binding;
        x7.m mVar2 = null;
        if (mVar == null) {
            C1346t.w("binding");
            mVar = null;
        }
        mVar.y.setClusterItems(list);
        x7.m mVar3 = detailMapActivity.binding;
        if (mVar3 == null) {
            C1346t.w("binding");
        } else {
            mVar2 = mVar3;
        }
        mVar2.w.setAllClusterItems(list);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C5(DetailMapActivity detailMapActivity, String it) {
        C1346t.f(it, "it");
        x7.m mVar = detailMapActivity.binding;
        if (mVar == null) {
            C1346t.w("binding");
            mVar = null;
        }
        mVar.z.setTitle(it);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G D5(DetailMapActivity detailMapActivity, p079za.q qVar) {
        C1346t.f(qVar, "<destruct>");
        TdrClusterItem tdrClusterItem = (TdrClusterItem) qVar.b();
        x7.m mVar = detailMapActivity.binding;
        x7.m mVar2 = null;
        if (mVar == null) {
            C1346t.w("binding");
            mVar = null;
        }
        mVar.y.setSelectedItem(tdrClusterItem);
        if (detailMapActivity.cardsInitialized || tdrClusterItem == null) {
            x7.m mVar3 = detailMapActivity.binding;
            if (mVar3 == null) {
                C1346t.w("binding");
                mVar3 = null;
            }
            FacilityCardListViewPager.S(mVar3.w, tdrClusterItem, false, 2, null);
        } else {
            x7.m mVar4 = detailMapActivity.binding;
            if (mVar4 == null) {
                C1346t.w("binding");
            } else {
                mVar2 = mVar4;
            }
            mVar2.w.setFirstSelectedItem(tdrClusterItem);
            detailMapActivity.cardsInitialized = true;
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G E5(DetailMapActivity detailMapActivity, Boolean bool) {
        x7.m mVar = detailMapActivity.binding;
        x7.m mVar2 = null;
        if (mVar == null) {
            C1346t.w("binding");
            mVar = null;
        }
        mVar.y.setMyLocation(bool.booleanValue() ? ((LocationState) detailMapActivity.Y2().getStore().b()).getLatlng() : new LatLng(0.0d, 0.0d));
        x7.m mVar3 = detailMapActivity.binding;
        if (mVar3 == null) {
            C1346t.w("binding");
            mVar3 = null;
        }
        mVar3.y.setInPark(bool.booleanValue());
        if (bool.booleanValue()) {
            x7.m mVar4 = detailMapActivity.binding;
            if (mVar4 == null) {
                C1346t.w("binding");
            } else {
                mVar2 = mVar4;
            }
            DetailMapView mapView = mVar2.y;
            C1346t.e(mapView, "mapView");
            D0.i(mapView);
        } else {
            x7.m mVar5 = detailMapActivity.binding;
            if (mVar5 == null) {
                C1346t.w("binding");
            } else {
                mVar2 = mVar5;
            }
            DetailMapView mapView2 = mVar2.y;
            C1346t.e(mapView2, "mapView");
            D0.g(mapView2);
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean G5(Boolean bool) {
        return Boolean.valueOf(C1346t.a(bool, Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean H5(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G I5(DetailMapActivity detailMapActivity, Boolean bool) {
        Date date = new Date();
        v7.f fVar = v7.f.a;
        if (C1940p.d(date, fVar.q())) {
            fVar.J0(date);
            detailMapActivity.X2().z0();
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String K5(DetailMapActivity detailMapActivity) {
        return detailMapActivity.getIntent().getStringExtra("key_premier_access_lat");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String L5(DetailMapActivity detailMapActivity) {
        return detailMapActivity.getIntent().getStringExtra("key_premier_access_long");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String M5(DetailMapActivity detailMapActivity) {
        String stringExtra = detailMapActivity.getIntent().getStringExtra("key_reservation_id");
        return stringExtra == null ? "" : stringExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p058ta.e N5(DetailMapActivity detailMapActivity) {
        Serializable serializableExtra = detailMapActivity.getIntent().getSerializableExtra("key_reservation_type");
        C1346t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.types.ReservationType");
        return (p058ta.e) serializableExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String[] O5(DetailMapActivity detailMapActivity) {
        String[] stringArrayExtra = detailMapActivity.getIntent().getStringArrayExtra("key_recommend_foods_facility_codes");
        return stringArrayExtra == null ? new String[0] : stringArrayExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String[] R5(DetailMapActivity detailMapActivity) {
        String[] stringArrayExtra = detailMapActivity.getIntent().getStringArrayExtra("key_tps_facility_ids");
        return stringArrayExtra == null ? new String[0] : stringArrayExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p058ta.n S5(DetailMapActivity detailMapActivity) {
        Serializable serializableExtra = detailMapActivity.getIntent().getSerializableExtra("key_transition_type");
        if (serializableExtra instanceof p058ta.n) {
            return (p058ta.n) serializableExtra;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final O7.l a5(DetailMapActivity detailMapActivity) {
        O7.l serializableExtra = detailMapActivity.getIntent().getSerializableExtra("key_facility_category");
        if (serializableExtra instanceof O7.l) {
            return serializableExtra;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final long b5(DetailMapActivity detailMapActivity) {
        return detailMapActivity.getIntent().getLongExtra("key_facility_id", -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final T7.h c5(DetailMapActivity detailMapActivity) {
        T7.h serializableExtra = detailMapActivity.getIntent().getSerializableExtra("key_facility_type");
        C1346t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.facility.FacilityType");
        return serializableExtra;
    }

    private final O7.l f5() {
        return (O7.l) this.facilityCategory.getValue();
    }

    private final long g5() {
        return ((Number) this.facilityId.getValue()).longValue();
    }

    private final T7.h h5() {
        return (T7.h) this.facilityType.getValue();
    }

    private final String k5() {
        return (String) this.premierAccessLat.getValue();
    }

    private final String l5() {
        return (String) this.premierAccessLong.getValue();
    }

    private final String m5() {
        return (String) this.reservationId.getValue();
    }

    private final p058ta.e n5() {
        return (p058ta.e) this.reservationType.getValue();
    }

    private final String[] p5() {
        return (String[]) this.sortedRecommendFoodsFacilityCodes.getValue();
    }

    private final String[] q5() {
        return (String[]) this.tpsLocationCodes.getValue();
    }

    private final p058ta.n r5() {
        return (p058ta.n) this.transitionType.getValue();
    }

    private final boolean t5() {
        return ((Boolean) this.isSnapPhoto.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean u5(DetailMapActivity detailMapActivity) {
        return detailMapActivity.getIntent().getBooleanExtra("key_snap_photo", false);
    }

    private final void x5(TdrClusterItem item) {
        x7.m mVar = this.binding;
        if (mVar == null) {
            C1346t.w("binding");
            mVar = null;
        }
        ViewPager cardListViewpager = mVar.w;
        C1346t.e(cardListViewpager, "cardListViewpager");
        if (cardListViewpager.getVisibility() == 0) {
            p066w8.d.c(e5(), new ActionCreate[]{d5().j(item)}, null, null, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G y5(DetailMapActivity detailMapActivity, TdrClusterItem it) {
        C1346t.f(it, "it");
        detailMapActivity.x5(it);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G z5(DetailMapActivity detailMapActivity) {
        detailMapActivity.x5(null);
        return p079za.G.a;
    }

    @Override // p029k9.m
    public Q4.d A0() {
        Q4.d dVar = this.fusedLocationClient;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("fusedLocationClient");
        return null;
    }

    @Override // p029k9.m
    public void K(Q4.r rVar) {
        C1346t.f(rVar, "<set-?>");
        this.settingsClient = rVar;
    }

    @Override // p029k9.m
    public void L(Q4.d dVar) {
        C1346t.f(dVar, "<set-?>");
        this.fusedLocationClient = dVar;
    }

    @Override // p029k9.m
    public void N(LocationRequest locationRequest) {
        C1346t.f(locationRequest, "<set-?>");
        this.locationRequest = locationRequest;
    }

    @SuppressLint({"MissingPermission"})
    public void P5(androidx.appcompat.app.c cVar) {
        k9.m.a.l(this, cVar);
    }

    public void Q5() {
        k9.m.a.p(this);
    }

    @Override // p029k9.m
    public Q4.m R0() {
        Q4.m mVar = this.locationSettingsRequest;
        if (mVar != null) {
            return mVar;
        }
        C1346t.w("locationSettingsRequest");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        x7.m mVar = this.binding;
        if (mVar == null) {
            C1346t.w("binding");
            mVar = null;
        }
        LinearLayout container = mVar.x;
        C1346t.e(container, "container");
        return container;
    }

    public A9.a.GpsNotice Y4(androidx.appcompat.app.c cVar, A9.a.u uVar) {
        return k9.m.a.g(this, cVar, uVar);
    }

    public final void Z4() {
        C1277e.a.h();
        P5(this);
    }

    @Override // p029k9.m
    public LocationRequest d0() {
        LocationRequest locationRequest = this.locationRequest;
        if (locationRequest != null) {
            return locationRequest;
        }
        C1346t.w("locationRequest");
        return null;
    }

    public final C1858y d5() {
        C1858y c1858y = this.actionCreator;
        if (c1858y != null) {
            return c1858y;
        }
        C1346t.w("actionCreator");
        return null;
    }

    @Override // p029k9.m
    public void e0(k9.m.b bVar) {
        C1346t.f(bVar, "<set-?>");
        this.locationCallBack = bVar;
    }

    public final p066w8.d e5() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        p058ta.n nVarR5 = r5();
        if (nVarR5 != null) {
            nVarR5.a(this);
        }
    }

    @Override // p029k9.m
    public void h0(Q4.m mVar) {
        C1346t.f(mVar, "<set-?>");
        this.locationSettingsRequest = mVar;
    }

    public final C1830s1 i5() {
        C1830s1 c1830s1 = this.locationActionCreator;
        if (c1830s1 != null) {
            return c1830s1;
        }
        C1346t.w("locationActionCreator");
        return null;
    }

    public final p066w8.q<LocationState> j5() {
        p066w8.q<LocationState> qVar = this.locationDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("locationDispatcher");
        return null;
    }

    @Override // p029k9.m
    public Q4.r m() {
        Q4.r rVar = this.settingsClient;
        if (rVar != null) {
            return rVar;
        }
        C1346t.w("settingsClient");
        return null;
    }

    @Override // p029k9.m
    public k9.m.b n0() {
        k9.m.b bVar = this.locationCallBack;
        if (bVar != null) {
            return bVar;
        }
        C1346t.w("locationCallBack");
        return null;
    }

    public final DetailMapScreenStore o5() {
        DetailMapScreenStore detailMapScreenStore = this.sharedStore;
        if (detailMapScreenStore != null) {
            return detailMapScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // I8.q0
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            if (resultCode == -1) {
                P5(this);
            } else {
                if (resultCode != 0) {
                    return;
                }
                Q5();
                p066w8.q.g(j5(), new Ka.a[]{i5().j()}, null, null, 6, null);
                d3().f(Y4(this, A9.a.u.LOCATION_SETTINGS));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        ViewDataBinding viewDataBindingD = x7.m.D(getLayoutInflater());
        this.binding = viewDataBindingD;
        x7.m mVar = null;
        if (viewDataBindingD == null) {
            C1346t.w("binding");
            viewDataBindingD = null;
        }
        setContentView(viewDataBindingD.o());
        x7.m mVar2 = this.binding;
        if (mVar2 == null) {
            C1346t.w("binding");
            mVar2 = null;
        }
        OlcToolbar toolbar = mVar2.z;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new c());
        x7.m mVar3 = this.binding;
        if (mVar3 == null) {
            C1346t.w("binding");
            mVar3 = null;
        }
        DetailMapView detailMapView = mVar3.y;
        detailMapView.f(savedInstanceState);
        detailMapView.setOnClusterItemFocusListener(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailMapActivity.y5(this.a, (TdrClusterItem) obj);
            }
        });
        detailMapView.setOnClusterItemFocusClearListener(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.l
            @Override // Ka.a
            public final Object invoke() {
                return DetailMapActivity.z5(this.a);
            }
        });
        detailMapView.e(new com.google.android.gms.maps.f() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.p
            public final void d(com.google.android.gms.maps.c cVar) {
                DetailMapActivity.A5(this.a, cVar);
            }
        });
        x7.m mVar4 = this.binding;
        if (mVar4 == null) {
            C1346t.w("binding");
            mVar4 = null;
        }
        FacilityCardListViewPager facilityCardListViewPager = mVar4.w;
        C1346t.c(facilityCardListViewPager);
        facilityCardListViewPager.c(new d(facilityCardListViewPager));
        s5(this);
        if (g5() != -1) {
            p066w8.d.c(e5(), new ActionCreate[]{d5().e(g5(), h5(), t5(), f5(), k5(), l5())}, null, null, 6, null);
            w7.d.a.k(this, w7.b.K0);
        } else if (m5().length() > 0) {
            p066w8.d.c(e5(), new ActionCreate[]{d5().g(m5(), n5())}, null, null, 6, null);
            w7.d.a.k(this, w7.b.K0);
        } else {
            if (q5().length == 0) {
                if (p5().length == 0) {
                    x7.m mVar5 = this.binding;
                    if (mVar5 == null) {
                        C1346t.w("binding");
                    } else {
                        mVar = mVar5;
                    }
                    mVar.y.C();
                } else {
                    p066w8.d dVarE5 = e5();
                    C1858y c1858yD5 = d5();
                    List<String> listL0 = C1314j.l0(p5());
                    String string = getString(R.string.title_recommend_foods_map);
                    C1346t.e(string, "getString(...)");
                    p066w8.d.c(dVarE5, new ActionCreate[]{c1858yD5.f(listL0, string)}, null, null, 6, null);
                    x7.m mVar6 = this.binding;
                    if (mVar6 == null) {
                        C1346t.w("binding");
                        mVar6 = null;
                    }
                    mVar6.y.setShouldShowCards(true);
                    x7.m mVar7 = this.binding;
                    if (mVar7 == null) {
                        C1346t.w("binding");
                    } else {
                        mVar = mVar7;
                    }
                    ViewPager cardListViewpager = mVar.w;
                    C1346t.e(cardListViewpager, "cardListViewpager");
                    cardListViewpager.setVisibility(0);
                    w7.d.a.k(this, w7.b.K0);
                }
            } else {
                p066w8.d dVarE6 = e5();
                C1858y c1858yD6 = d5();
                List<String> listL1 = C1314j.l0(q5());
                String string2 = getString(R.string.title_tps_map);
                C1346t.e(string2, "getString(...)");
                p066w8.d.c(dVarE6, new ActionCreate[]{c1858yD6.h(listL1, string2)}, null, null, 6, null);
                x7.m mVar8 = this.binding;
                if (mVar8 == null) {
                    C1346t.w("binding");
                    mVar8 = null;
                }
                mVar8.y.setShouldShowCards(true);
                x7.m mVar9 = this.binding;
                if (mVar9 == null) {
                    C1346t.w("binding");
                } else {
                    mVar = mVar9;
                }
                ViewPager cardListViewpager2 = mVar.w;
                C1346t.e(cardListViewpager2, "cardListViewpager");
                cardListViewpager2.setVisibility(0);
                w7.d.a.k(this, w7.b.L0);
            }
        }
        C1960z0.D(C1960z0.j(o5().N(), o5().K()), this, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DetailMapActivity.B5(this.a, (p079za.q) obj));
            }
        });
        C1960z0.D(o5().M(), this, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DetailMapActivity.C5(this.a, (String) obj));
            }
        });
        C1960z0.z(C1960z0.u(o5().N(), o5().L()), this, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailMapActivity.D5(this.a, (p079za.q) obj);
            }
        });
        p058ta.n nVarR5 = r5();
        if (nVarR5 != null) {
            nVarR5.c(this);
        }
    }

    protected void onDestroy() {
        super.onDestroy();
        x7.m mVar = this.binding;
        if (mVar == null) {
            C1346t.w("binding");
            mVar = null;
        }
        mVar.y.g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onLowMemory() {
        super/*android.app.Activity*/.onLowMemory();
        x7.m mVar = this.binding;
        if (mVar == null) {
            C1346t.w("binding");
            mVar = null;
        }
        mVar.y.h();
    }

    @Override // I8.q0
    protected void onPause() {
        super.onPause();
        x7.m mVar = this.binding;
        if (mVar == null) {
            C1346t.w("binding");
            mVar = null;
        }
        mVar.y.i();
        Q5();
    }

    @SuppressLint({"NeedOnRequestPermissionsResult"})
    public void onRequestPermissionsResult(int requestCode, String[] permissions2, int[] grantResults) {
        C1346t.f(permissions2, "permissions");
        C1346t.f(grantResults, "grantResults");
        super/*androidx.fragment.app.u*/.onRequestPermissionsResult(requestCode, permissions2, grantResults);
        B.b(this, requestCode, grantResults);
    }

    @Override // I8.q0
    protected void onResume() {
        super.onResume();
        x7.m mVar = this.binding;
        if (mVar == null) {
            C1346t.w("binding");
            mVar = null;
        }
        mVar.y.j();
    }

    protected void onSaveInstanceState(Bundle outState) {
        C1346t.f(outState, "outState");
        super/*androidx.activity.ComponentActivity*/.onSaveInstanceState(outState);
        x7.m mVar = this.binding;
        if (mVar == null) {
            C1346t.w("binding");
            mVar = null;
        }
        mVar.y.k(outState);
    }

    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        y4();
        B.a(this);
        x7.m mVar = this.binding;
        ic.b bVar = null;
        if (mVar == null) {
            C1346t.w("binding");
            mVar = null;
        }
        mVar.y.l();
        ic.b bVar2 = new ic.b();
        this.subscriptions = bVar2;
        Tb.c<R> cVarF = Y2().getStore().c.f(new C0());
        final Ka.l lVar = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailMapActivity.E5(this.a, (Boolean) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.u
            @Override // Xb.b
            public final void a(Object obj) {
                DetailMapActivity.F5(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar2, hVarV);
        ic.b bVar3 = this.subscriptions;
        if (bVar3 == null) {
            C1346t.w("subscriptions");
        } else {
            bVar = bVar3;
        }
        hc.a<Boolean> aVar = Y2().getStore().d;
        final Ka.l lVar2 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.v
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailMapActivity.G5((Boolean) obj);
            }
        };
        Tb.c<R> cVarF2 = aVar.k(new Xb.d() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.w
            @Override // Xb.d
            public final Object a(Object obj) {
                return DetailMapActivity.H5(lVar2, obj);
            }
        }).f(new C0());
        final Ka.l lVar3 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailMapActivity.I5(this.a, (Boolean) obj);
            }
        };
        Tb.h hVarV2 = cVarF2.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.c
            @Override // Xb.b
            public final void a(Object obj) {
                DetailMapActivity.J5(lVar3, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar, hVarV2);
    }

    protected void onStop() {
        super.onStop();
        x7.m mVar = this.binding;
        ic.b bVar = null;
        if (mVar == null) {
            C1346t.w("binding");
            mVar = null;
        }
        mVar.y.m();
        ic.b bVar2 = this.subscriptions;
        if (bVar2 == null) {
            C1346t.w("subscriptions");
        } else {
            bVar = bVar2;
        }
        bVar.d();
        A4();
    }

    public void s5(androidx.appcompat.app.c cVar) {
        k9.m.a.k(this, cVar);
    }

    public final void v5() {
        d3().f(Y4(this, A9.a.u.APPLICATION_DETAILS_SETTINGS));
    }

    @Override // p029k9.m
    public Q4.k w() {
        return new b();
    }

    public final void w5(Sb.a request) {
        C1346t.f(request, "request");
        d3().f(Y4(this, A9.a.u.APPLICATION_DETAILS_SETTINGS));
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/details/map/DetailMapActivity$d", "Landroidx/viewpager/widget/ViewPager$j;", "", "state", "Lza/G;", "e", "(I)V", "position", "", "positionOffset", "positionOffsetPixels", "a", "(IFI)V", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements ViewPager.j {
        final /* synthetic */ FacilityCardListViewPager b;

        public d(FacilityCardListViewPager facilityCardListViewPager) {
            this.b = facilityCardListViewPager;
        }

        public void f(int position) {
            p066w8.d.c(DetailMapActivity.this.e5(), new ActionCreate[]{DetailMapActivity.this.d5().j(this.b.getClusterItems().get(position))}, null, null, 6, null);
        }

        public void e(int state) {
        }

        public void a(int position, float positionOffset, int positionOffsetPixels) {
        }
    }
}
