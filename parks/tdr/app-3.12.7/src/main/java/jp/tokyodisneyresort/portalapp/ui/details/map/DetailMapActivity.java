package jp.tokyodisneyresort.portalapp.ui.details.map;

import C8.LocationState;
import H8.p0;
import L7.EnumC1451l;
import P4.InterfaceC1678d;
import W4.AbstractC2002j;
import W4.InterfaceC1998f;
import W4.InterfaceC1999g;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.disney.id.android.Guest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.maps.model.LatLng;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import jp.tokyodisneyresort.portalapp.ui.main.map.card.FacilityCardListViewPager;
import jp.tokyodisneyresort.portalapp.utils.C4372g;
import p144kotlin.Metadata;
import p144kotlin.collections.C4416j;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p256t7.AbstractC5003m;
import p283v8.ActionCreate;
import p296w8.C5615x1;
import p296w8.C5618y;
import p311xa.A0;
import p311xa.C5737p;
import p311xa.E0;

/* JADX INFO: compiled from: DetailMapActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 ¼\u00012\u00020\u00012\u00020\u0002:\u0002½\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001a\u0010\u0004J\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001c\u0010\rJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J-\u0010&\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010%\u001a\u00020$H\u0017¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0007H\u0007¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0007H\u0007¢\u0006\u0004\b)\u0010\u0004J\u0017\u0010,\u001a\u00020\u00072\u0006\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010H\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010P\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR.\u0010Z\u001a\b\u0012\u0004\u0012\u00020R0Q8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bS\u0010T\u0012\u0004\bY\u0010\u0004\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010b\u001a\u00020[8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010i\u001a\u00020c8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\b\\\u0010hR\"\u0010q\u001a\u00020j8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\"\u0010y\u001a\u00020r8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR$\u0010\u0081\u0001\u001a\u00020z8\u0016@\u0016X\u0096.¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R!\u0010\u0087\u0001\u001a\u00030\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R!\u0010\u008c\u0001\u001a\u00030\u0088\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0089\u0001\u0010\u0084\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R!\u0010\u0091\u0001\u001a\u00030\u008d\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u0084\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R \u0010\u0095\u0001\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010\u0084\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R!\u0010\u009a\u0001\u001a\u00030\u0096\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0097\u0001\u0010\u0084\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001RG\u0010\u009f\u0001\u001a)\u0012\r\u0012\u000b \u009b\u0001*\u0004\u0018\u00010\"0\" \u009b\u0001*\u0013\u0012\u000f\b\u0001\u0012\u000b \u009b\u0001*\u0004\u0018\u00010\"0\"0!0!8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u0084\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R#\u0010¤\u0001\u001a\u0005\u0018\u00010 \u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¡\u0001\u0010\u0084\u0001\u001a\u0006\b¢\u0001\u0010£\u0001RF\u0010¦\u0001\u001a)\u0012\r\u0012\u000b \u009b\u0001*\u0004\u0018\u00010\"0\" \u009b\u0001*\u0013\u0012\u000f\b\u0001\u0012\u000b \u009b\u0001*\u0004\u0018\u00010\"0\"0!0!8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bf\u0010\u0084\u0001\u001a\u0006\b¥\u0001\u0010\u009e\u0001R#\u0010«\u0001\u001a\u0005\u0018\u00010§\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¨\u0001\u0010\u0084\u0001\u001a\u0006\b©\u0001\u0010ª\u0001R\u001a\u0010¯\u0001\u001a\u00030¬\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u001a\u0010³\u0001\u001a\u00030°\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u001a\u0010µ\u0001\u001a\u00030\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010\u0083\u0001R\"\u0010¸\u0001\u001a\u0004\u0018\u00010\"8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¶\u0001\u0010\u0084\u0001\u001a\u0006\b·\u0001\u0010\u0094\u0001R\"\u0010»\u0001\u001a\u0004\u0018\u00010\"8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¹\u0001\u0010\u0084\u0001\u001a\u0006\bº\u0001\u0010\u0094\u0001¨\u0006¾\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/map/DetailMapActivity;", "LH8/p0;", "Lj9/m;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "item", "Lza/G;", "v5", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "onStart", "finish", "onResume", "onPause", "onStop", "onDestroy", "outState", "onSaveInstanceState", "onLowMemory", "Landroid/view/View;", "U2", "()Landroid/view/View;", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "X4", "t5", "LSb/a;", "request", "u5", "(LSb/a;)V", "LP4/k;", "x", "()LP4/k;", "Lv8/d;", "E", "Lv8/d;", "c5", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/DetailMapScreenStore;", "F", "Ljp/tokyodisneyresort/portalapp/flux/stores/DetailMapScreenStore;", "m5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/DetailMapScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/DetailMapScreenStore;)V", "sharedStore", "Lw8/y;", "G", "Lw8/y;", "b5", "()Lw8/y;", "setActionCreator", "(Lw8/y;)V", "actionCreator", "Lw8/x1;", "H", "Lw8/x1;", "g5", "()Lw8/x1;", "setLocationActionCreator", "(Lw8/x1;)V", "locationActionCreator", "Lv8/r;", "LC8/u;", "I", "Lv8/r;", "h5", "()Lv8/r;", "setLocationDispatcher", "(Lv8/r;)V", "getLocationDispatcher$annotations", "locationDispatcher", "LP4/d;", "J", "LP4/d;", "B0", "()LP4/d;", "d0", "(LP4/d;)V", "fusedLocationClient", "Lj9/m$b;", "V", "Lj9/m$b;", "o0", "()Lj9/m$b;", "(Lj9/m$b;)V", "locationCallBack", "Lcom/google/android/gms/location/LocationRequest;", "W", "Lcom/google/android/gms/location/LocationRequest;", "f0", "()Lcom/google/android/gms/location/LocationRequest;", "L", "(Lcom/google/android/gms/location/LocationRequest;)V", "locationRequest", "LP4/m;", "X", "LP4/m;", "R0", "()LP4/m;", "A", "(LP4/m;)V", "locationSettingsRequest", "LP4/r;", "Y", "LP4/r;", "o", "()LP4/r;", "n", "(LP4/r;)V", "settingsClient", "", "Z", "Lza/k;", "e5", "()J", "facilityId", "LQ7/h;", "i0", "f5", "()LQ7/h;", "facilityType", "", "j0", "r5", "()Z", "isSnapPhoto", "k0", "k5", "()Ljava/lang/String;", "reservationId", "Lsa/e;", "l0", "l5", "()Lsa/e;", "reservationType", "kotlin.jvm.PlatformType", "m0", "o5", "()[Ljava/lang/String;", "tpsLocationCodes", "LL7/l;", "n0", "d5", "()LL7/l;", "facilityCategory", "n5", "sortedRecommendFoodsFacilityCodes", "Lsa/n;", "p0", "p5", "()Lsa/n;", "transitionType", "Lic/b;", "q0", "Lic/b;", "subscriptions", "Lt7/m;", "r0", "Lt7/m;", "binding", "s0", "cardsInitialized", "t0", "i5", "premierAccessLat", "u0", "j5", "premierAccessLong", "v0", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DetailMapActivity extends p0 implements p128j9.m {

    /* JADX INFO: renamed from: v0, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public DetailMapScreenStore sharedStore;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public C5618y actionCreator;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public C5615x1 locationActionCreator;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.r<LocationState> locationDispatcher;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    public InterfaceC1678d fusedLocationClient;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    public j9.m.b locationCallBack;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    public LocationRequest locationRequest;

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    public P4.m locationSettingsRequest;

    /* JADX INFO: renamed from: Y, reason: collision with root package name and from kotlin metadata */
    public P4.r settingsClient;

    /* JADX INFO: renamed from: q0, reason: collision with root package name and from kotlin metadata */
    private ic.b subscriptions;

    /* JADX INFO: renamed from: r0, reason: collision with root package name and from kotlin metadata */
    private AbstractC5003m binding;

    /* JADX INFO: renamed from: s0, reason: collision with root package name and from kotlin metadata */
    private boolean cardsInitialized;

    /* JADX INFO: renamed from: Z, reason: collision with root package name and from kotlin metadata */
    private final p337za.k facilityId = p337za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.d
        @Override // Ka.a
        public final Object invoke() {
            return Long.valueOf(DetailMapActivity.Z4(this.f43711a));
        }
    });

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    private final p337za.k facilityType = p337za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.f
        @Override // Ka.a
        public final Object invoke() {
            return DetailMapActivity.a5(this.f43713a);
        }
    });

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    private final p337za.k isSnapPhoto = p337za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.g
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(DetailMapActivity.s5(this.f43714a));
        }
    });

    /* JADX INFO: renamed from: k0, reason: collision with root package name and from kotlin metadata */
    private final p337za.k reservationId = p337za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.h
        @Override // Ka.a
        public final Object invoke() {
            return DetailMapActivity.K5(this.f43715a);
        }
    });

    /* JADX INFO: renamed from: l0, reason: collision with root package name and from kotlin metadata */
    private final p337za.k reservationType = p337za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.i
        @Override // Ka.a
        public final Object invoke() {
            return DetailMapActivity.L5(this.f43716a);
        }
    });

    /* JADX INFO: renamed from: m0, reason: collision with root package name and from kotlin metadata */
    private final p337za.k tpsLocationCodes = p337za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.j
        @Override // Ka.a
        public final Object invoke() {
            return DetailMapActivity.P5(this.f43717a);
        }
    });

    /* JADX INFO: renamed from: n0, reason: collision with root package name and from kotlin metadata */
    private final p337za.k facilityCategory = p337za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.k
        @Override // Ka.a
        public final Object invoke() {
            return DetailMapActivity.Y4(this.f43718a);
        }
    });

    /* JADX INFO: renamed from: o0, reason: collision with root package name and from kotlin metadata */
    private final p337za.k sortedRecommendFoodsFacilityCodes = p337za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.m
        @Override // Ka.a
        public final Object invoke() {
            return DetailMapActivity.M5(this.f43720a);
        }
    });

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final p337za.k transitionType = p337za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.n
        @Override // Ka.a
        public final Object invoke() {
            return DetailMapActivity.Q5(this.f43721a);
        }
    });

    /* JADX INFO: renamed from: t0, reason: collision with root package name and from kotlin metadata */
    private final p337za.k premierAccessLat = p337za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.o
        @Override // Ka.a
        public final Object invoke() {
            return DetailMapActivity.I5(this.f43722a);
        }
    });

    /* JADX INFO: renamed from: u0, reason: collision with root package name and from kotlin metadata */
    private final p337za.k premierAccessLong = p337za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.e
        @Override // Ka.a
        public final Object invoke() {
            return DetailMapActivity.J5(this.f43712a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DetailMapActivity.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0016\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J]\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u001b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010 \u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u001b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b \u0010\u001eR\u0014\u0010!\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\"R\u0014\u0010$\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\"R\u0014\u0010%\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\"R\u0014\u0010&\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\"R\u0014\u0010'\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010\"R\u0014\u0010(\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010\"R\u0014\u0010)\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010\"R\u0014\u0010*\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010\"R\u0014\u0010+\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010\"R\u0014\u0010,\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010\"R\u0014\u0010-\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010\"R\u0014\u0010.\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00100\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010\"¨\u00061"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/map/DetailMapActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "id", "LQ7/h;", "category", "", "isSnapPhoto", "LL7/l;", "facilityCategory", "Lsa/n;", "transitionType", "", "premierAccessLat", "premierAccessLong", "Landroid/content/Intent;", "a", "(Landroid/content/Context;JLQ7/h;ZLL7/l;Lsa/n;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "reservationId", "Lsa/e;", "reservationType", "b", "(Landroid/content/Context;Ljava/lang/String;Lsa/e;Lsa/n;)Landroid/content/Intent;", "", "tpsLocationCodes", "g", "(Landroid/content/Context;[Ljava/lang/String;Lsa/n;)Landroid/content/Intent;", "recommendFoodsFacilityCodes", "e", "TAG", "Ljava/lang/String;", "KEY_FACILITY_ID", "KEY_FACILITY_TYPE", "KEY_RESERVATION_ID", "KEY_RESERVATION_TYPE", "KEY_TPS_LOCATION_CODES", "KEY_RECOMMEND_FOODS_FACILITY_CODES", "KEY_SNAP_PHOTO", "KEY_FACILITY_CATEGORY", "KEY_TRANSITION_TYPE", "KEY_PREMIER_ACCESS_LAT", "KEY_PREMIER_ACCESS_LONG", "DEFAULT_FACILITY_ID", "J", "DEFAULT_RESERVATION_ID", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public static /* synthetic */ Intent d(Companion companion, Context context, String str, p246sa.e eVar, p246sa.n nVar, int i10, Object obj) {
            if ((i10 & 8) != 0) {
                nVar = sa.n.e.f51692b;
            }
            return companion.b(context, str, eVar, nVar);
        }

        public static /* synthetic */ Intent f(Companion companion, Context context, String[] strArr, p246sa.n nVar, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                nVar = sa.n.e.f51692b;
            }
            return companion.e(context, strArr, nVar);
        }

        public static /* synthetic */ Intent h(Companion companion, Context context, String[] strArr, p246sa.n nVar, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                nVar = sa.n.e.f51692b;
            }
            return companion.g(context, strArr, nVar);
        }

        public final Intent a(Context context, long id, Q7.h category, boolean isSnapPhoto, EnumC1451l facilityCategory, p246sa.n transitionType, String premierAccessLat, String premierAccessLong) {
            C4448t.f(context, "context");
            C4448t.f(category, "category");
            C4448t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) DetailMapActivity.class);
            intent.putExtra("key_facility_id", id);
            intent.putExtra("key_facility_type", category);
            intent.putExtra("key_snap_photo", isSnapPhoto);
            if (facilityCategory != null) {
                intent.putExtra("key_facility_category", facilityCategory);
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

        public final Intent b(Context context, String reservationId, p246sa.e reservationType, p246sa.n transitionType) {
            C4448t.f(context, "context");
            C4448t.f(reservationId, "reservationId");
            C4448t.f(reservationType, "reservationType");
            C4448t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) DetailMapActivity.class);
            intent.putExtra("key_reservation_id", reservationId);
            intent.putExtra("key_reservation_type", reservationType);
            intent.putExtra("key_transition_type", transitionType);
            return intent;
        }

        public final Intent e(Context context, String[] recommendFoodsFacilityCodes, p246sa.n transitionType) {
            C4448t.f(context, "context");
            C4448t.f(recommendFoodsFacilityCodes, "recommendFoodsFacilityCodes");
            C4448t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) DetailMapActivity.class);
            intent.putExtra("key_recommend_foods_facility_codes", recommendFoodsFacilityCodes);
            intent.putExtra("key_transition_type", transitionType);
            return intent;
        }

        public final Intent g(Context context, String[] tpsLocationCodes, p246sa.n transitionType) {
            C4448t.f(context, "context");
            C4448t.f(tpsLocationCodes, "tpsLocationCodes");
            C4448t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) DetailMapActivity.class);
            intent.putExtra("key_tps_facility_ids", tpsLocationCodes);
            intent.putExtra("key_transition_type", transitionType);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DetailMapActivity.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/details/map/DetailMapActivity$b", "LP4/k;", "Lcom/google/android/gms/location/LocationResult;", "locationResult", "Lza/G;", "b", "(Lcom/google/android/gms/location/LocationResult;)V", "Lcom/google/android/gms/location/LocationAvailability;", "locationAvailability", "a", "(Lcom/google/android/gms/location/LocationAvailability;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends P4.k {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p337za.G f(DetailMapActivity detailMapActivity, P4.n nVar) {
            p283v8.r.g(detailMapActivity.h5(), new Ka.a[]{detailMapActivity.g5().l()}, null, null, 6, null);
            return p337za.G.f62060a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(Ka.l lVar, Object obj) {
            lVar.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(DetailMapActivity detailMapActivity, Exception it) {
            C4448t.f(it, "it");
            p283v8.r.g(detailMapActivity.h5(), new Ka.a[]{detailMapActivity.g5().j()}, null, null, 6, null);
        }

        @Override // P4.k
        public void a(LocationAvailability locationAvailability) {
            C4448t.f(locationAvailability, "locationAvailability");
            if (locationAvailability.h()) {
                return;
            }
            AbstractC2002j<P4.n> abstractC2002jF = DetailMapActivity.this.o().f(DetailMapActivity.this.R0());
            final DetailMapActivity detailMapActivity = DetailMapActivity.this;
            final Ka.l lVar = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.x
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return DetailMapActivity.b.f(detailMapActivity, (P4.n) obj);
                }
            };
            AbstractC2002j<P4.n> abstractC2002jH = abstractC2002jF.h(detailMapActivity, new InterfaceC1999g() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.y
                @Override // W4.InterfaceC1999g
                public final void onSuccess(Object obj) {
                    DetailMapActivity.b.g(lVar, obj);
                }
            });
            final DetailMapActivity detailMapActivity2 = DetailMapActivity.this;
            abstractC2002jH.e(detailMapActivity2, new InterfaceC1998f() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.z
                @Override // W4.InterfaceC1998f
                public final void b(Exception exc) {
                    DetailMapActivity.b.h(detailMapActivity2, exc);
                }
            });
        }

        @Override // P4.k
        public void b(LocationResult locationResult) {
            C4448t.f(locationResult, "locationResult");
            Location locationH = locationResult.h();
            if (locationH != null) {
                DetailMapActivity detailMapActivity = DetailMapActivity.this;
                p283v8.r.g(detailMapActivity.h5(), new Ka.a[]{detailMapActivity.g5().n(new LatLng(locationH.getLatitude(), locationH.getLongitude()))}, null, null, 6, null);
            } else {
                DetailMapActivity detailMapActivity2 = DetailMapActivity.this;
                p283v8.r.g(detailMapActivity2.h5(), new Ka.a[]{detailMapActivity2.g5().l()}, null, null, 6, null);
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DetailMapActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A5(DetailMapActivity detailMapActivity, String it) {
        C4448t.f(it, "it");
        AbstractC5003m abstractC5003m = detailMapActivity.binding;
        if (abstractC5003m == null) {
            C4448t.w("binding");
            abstractC5003m = null;
        }
        abstractC5003m.f53723z.setTitle(it);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G B5(DetailMapActivity detailMapActivity, p337za.q qVar) {
        C4448t.f(qVar, "<destruct>");
        TdrClusterItem mVar = (TdrClusterItem) qVar.b();
        AbstractC5003m abstractC5003m = detailMapActivity.binding;
        AbstractC5003m abstractC5003m2 = null;
        if (abstractC5003m == null) {
            C4448t.w("binding");
            abstractC5003m = null;
        }
        abstractC5003m.f53722y.setSelectedItem(mVar);
        if (detailMapActivity.cardsInitialized || mVar == null) {
            AbstractC5003m abstractC5003m3 = detailMapActivity.binding;
            if (abstractC5003m3 == null) {
                C4448t.w("binding");
                abstractC5003m3 = null;
            }
            FacilityCardListViewPager.S(abstractC5003m3.f53720w, mVar, false, 2, null);
        } else {
            AbstractC5003m abstractC5003m4 = detailMapActivity.binding;
            if (abstractC5003m4 == null) {
                C4448t.w("binding");
            } else {
                abstractC5003m2 = abstractC5003m4;
            }
            abstractC5003m2.f53720w.setFirstSelectedItem(mVar);
            detailMapActivity.cardsInitialized = true;
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G C5(DetailMapActivity detailMapActivity, Boolean bool) {
        AbstractC5003m abstractC5003m = detailMapActivity.binding;
        AbstractC5003m abstractC5003m2 = null;
        if (abstractC5003m == null) {
            C4448t.w("binding");
            abstractC5003m = null;
        }
        abstractC5003m.f53722y.setMyLocation(bool.booleanValue() ? detailMapActivity.X2().getStore().b().getLatlng() : new LatLng(0.0d, 0.0d));
        AbstractC5003m abstractC5003m3 = detailMapActivity.binding;
        if (abstractC5003m3 == null) {
            C4448t.w("binding");
            abstractC5003m3 = null;
        }
        abstractC5003m3.f53722y.setInPark(bool.booleanValue());
        if (bool.booleanValue()) {
            AbstractC5003m abstractC5003m4 = detailMapActivity.binding;
            if (abstractC5003m4 == null) {
                C4448t.w("binding");
            } else {
                abstractC5003m2 = abstractC5003m4;
            }
            DetailMapView mapView = abstractC5003m2.f53722y;
            C4448t.e(mapView, "mapView");
            E0.i(mapView);
        } else {
            AbstractC5003m abstractC5003m5 = detailMapActivity.binding;
            if (abstractC5003m5 == null) {
                C4448t.w("binding");
            } else {
                abstractC5003m2 = abstractC5003m5;
            }
            DetailMapView mapView2 = abstractC5003m2.f53722y;
            C4448t.e(mapView2, "mapView");
            E0.g(mapView2);
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean E5(Boolean bool) {
        return Boolean.valueOf(C4448t.a(bool, Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean F5(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G G5(DetailMapActivity detailMapActivity, Boolean bool) {
        Date date = new Date();
        p230r7.g gVar = p230r7.g.f51057a;
        if (C5737p.d(date, gVar.q())) {
            gVar.J0(date);
            detailMapActivity.W2().z0();
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String I5(DetailMapActivity detailMapActivity) {
        return detailMapActivity.getIntent().getStringExtra("key_premier_access_lat");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String J5(DetailMapActivity detailMapActivity) {
        return detailMapActivity.getIntent().getStringExtra("key_premier_access_long");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String K5(DetailMapActivity detailMapActivity) {
        String stringExtra = detailMapActivity.getIntent().getStringExtra("key_reservation_id");
        return stringExtra == null ? "" : stringExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p246sa.e L5(DetailMapActivity detailMapActivity) {
        Serializable serializableExtra = detailMapActivity.getIntent().getSerializableExtra("key_reservation_type");
        C4448t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.types.ReservationType");
        return (p246sa.e) serializableExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String[] M5(DetailMapActivity detailMapActivity) {
        String[] stringArrayExtra = detailMapActivity.getIntent().getStringArrayExtra("key_recommend_foods_facility_codes");
        return stringArrayExtra == null ? new String[0] : stringArrayExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String[] P5(DetailMapActivity detailMapActivity) {
        String[] stringArrayExtra = detailMapActivity.getIntent().getStringArrayExtra("key_tps_facility_ids");
        return stringArrayExtra == null ? new String[0] : stringArrayExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p246sa.n Q5(DetailMapActivity detailMapActivity) {
        Serializable serializableExtra = detailMapActivity.getIntent().getSerializableExtra("key_transition_type");
        if (serializableExtra instanceof p246sa.n) {
            return (p246sa.n) serializableExtra;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EnumC1451l Y4(DetailMapActivity detailMapActivity) {
        Serializable serializableExtra = detailMapActivity.getIntent().getSerializableExtra("key_facility_category");
        if (serializableExtra instanceof EnumC1451l) {
            return (EnumC1451l) serializableExtra;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long Z4(DetailMapActivity detailMapActivity) {
        return detailMapActivity.getIntent().getLongExtra("key_facility_id", -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Q7.h a5(DetailMapActivity detailMapActivity) {
        Serializable serializableExtra = detailMapActivity.getIntent().getSerializableExtra("key_facility_type");
        C4448t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.facility.FacilityType");
        return (Q7.h) serializableExtra;
    }

    private final EnumC1451l d5() {
        return (EnumC1451l) this.facilityCategory.getValue();
    }

    private final long e5() {
        return ((Number) this.facilityId.getValue()).longValue();
    }

    private final Q7.h f5() {
        return (Q7.h) this.facilityType.getValue();
    }

    private final String i5() {
        return (String) this.premierAccessLat.getValue();
    }

    private final String j5() {
        return (String) this.premierAccessLong.getValue();
    }

    private final String k5() {
        return (String) this.reservationId.getValue();
    }

    private final p246sa.e l5() {
        return (p246sa.e) this.reservationType.getValue();
    }

    private final String[] n5() {
        return (String[]) this.sortedRecommendFoodsFacilityCodes.getValue();
    }

    private final String[] o5() {
        return (String[]) this.tpsLocationCodes.getValue();
    }

    private final p246sa.n p5() {
        return (p246sa.n) this.transitionType.getValue();
    }

    private final boolean r5() {
        return ((Boolean) this.isSnapPhoto.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s5(DetailMapActivity detailMapActivity) {
        return detailMapActivity.getIntent().getBooleanExtra("key_snap_photo", false);
    }

    private final void v5(TdrClusterItem item) {
        AbstractC5003m abstractC5003m = this.binding;
        if (abstractC5003m == null) {
            C4448t.w("binding");
            abstractC5003m = null;
        }
        FacilityCardListViewPager cardListViewpager = abstractC5003m.f53720w;
        C4448t.e(cardListViewpager, "cardListViewpager");
        if (cardListViewpager.getVisibility() == 0) {
            p283v8.d.c(c5(), new ActionCreate[]{b5().j(item)}, null, null, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G w5(DetailMapActivity detailMapActivity, TdrClusterItem it) {
        C4448t.f(it, "it");
        detailMapActivity.v5(it);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G x5(DetailMapActivity detailMapActivity) {
        detailMapActivity.v5(null);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y5(DetailMapActivity detailMapActivity, com.google.android.gms.maps.c it) {
        C4448t.f(it, "it");
        it.m(0);
        p283v8.d.c(detailMapActivity.c5(), new ActionCreate[]{detailMapActivity.b5().i()}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z5(DetailMapActivity detailMapActivity, p337za.q qVar) {
        C4448t.f(qVar, "<destruct>");
        List<TdrClusterItem> list = (List) qVar.b();
        AbstractC5003m abstractC5003m = detailMapActivity.binding;
        AbstractC5003m abstractC5003m2 = null;
        if (abstractC5003m == null) {
            C4448t.w("binding");
            abstractC5003m = null;
        }
        abstractC5003m.f53722y.setClusterItems(list);
        AbstractC5003m abstractC5003m3 = detailMapActivity.binding;
        if (abstractC5003m3 == null) {
            C4448t.w("binding");
        } else {
            abstractC5003m2 = abstractC5003m3;
        }
        abstractC5003m2.f53720w.setAllClusterItems(list);
        return true;
    }

    @Override // p128j9.m
    public void A(P4.m mVar) {
        C4448t.f(mVar, "<set-?>");
        this.locationSettingsRequest = mVar;
    }

    @Override // p128j9.m
    public InterfaceC1678d B0() {
        InterfaceC1678d interfaceC1678d = this.fusedLocationClient;
        if (interfaceC1678d != null) {
            return interfaceC1678d;
        }
        C4448t.w("fusedLocationClient");
        return null;
    }

    @Override // p128j9.m
    public void J(j9.m.b bVar) {
        C4448t.f(bVar, "<set-?>");
        this.locationCallBack = bVar;
    }

    @Override // p128j9.m
    public void L(LocationRequest locationRequest) {
        C4448t.f(locationRequest, "<set-?>");
        this.locationRequest = locationRequest;
    }

    @SuppressLint({"MissingPermission"})
    public void N5(androidx.appcompat.app.c cVar) {
        j9.m.a.l(this, cVar);
    }

    public void O5() {
        j9.m.a.p(this);
    }

    @Override // p128j9.m
    public P4.m R0() {
        P4.m mVar = this.locationSettingsRequest;
        if (mVar != null) {
            return mVar;
        }
        C4448t.w("locationSettingsRequest");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        AbstractC5003m abstractC5003m = this.binding;
        if (abstractC5003m == null) {
            C4448t.w("binding");
            abstractC5003m = null;
        }
        LinearLayout container = abstractC5003m.f53721x;
        C4448t.e(container, "container");
        return container;
    }

    public p336z9.a.GpsNotice W4(androidx.appcompat.app.c cVar, z9.a.u uVar) {
        return j9.m.a.g(this, cVar, uVar);
    }

    public final void X4() {
        C4372g.f46868a.h();
        N5(this);
    }

    public final C5618y b5() {
        C5618y c5618y = this.actionCreator;
        if (c5618y != null) {
            return c5618y;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.d c5() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    @Override // p128j9.m
    public void d0(InterfaceC1678d interfaceC1678d) {
        C4448t.f(interfaceC1678d, "<set-?>");
        this.fusedLocationClient = interfaceC1678d;
    }

    @Override // p128j9.m
    public LocationRequest f0() {
        LocationRequest locationRequest = this.locationRequest;
        if (locationRequest != null) {
            return locationRequest;
        }
        C4448t.w("locationRequest");
        return null;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        p246sa.n nVarP5 = p5();
        if (nVarP5 != null) {
            nVarP5.a(this);
        }
    }

    public final C5615x1 g5() {
        C5615x1 c5615x1 = this.locationActionCreator;
        if (c5615x1 != null) {
            return c5615x1;
        }
        C4448t.w("locationActionCreator");
        return null;
    }

    public final p283v8.r<LocationState> h5() {
        p283v8.r<LocationState> rVar = this.locationDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("locationDispatcher");
        return null;
    }

    public final DetailMapScreenStore m5() {
        DetailMapScreenStore detailMapScreenStore = this.sharedStore;
        if (detailMapScreenStore != null) {
            return detailMapScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // p128j9.m
    public void n(P4.r rVar) {
        C4448t.f(rVar, "<set-?>");
        this.settingsClient = rVar;
    }

    @Override // p128j9.m
    public P4.r o() {
        P4.r rVar = this.settingsClient;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("settingsClient");
        return null;
    }

    @Override // p128j9.m
    public j9.m.b o0() {
        j9.m.b bVar = this.locationCallBack;
        if (bVar != null) {
            return bVar;
        }
        C4448t.w("locationCallBack");
        return null;
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            if (resultCode == -1) {
                N5(this);
            } else {
                if (resultCode != 0) {
                    return;
                }
                O5();
                p283v8.r.g(h5(), new Ka.a[]{g5().j()}, null, null, 6, null);
                c3().f(W4(this, z9.a.u.LOCATION_SETTINGS));
            }
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        AbstractC5003m abstractC5003mD = AbstractC5003m.D(getLayoutInflater());
        this.binding = abstractC5003mD;
        AbstractC5003m abstractC5003m = null;
        if (abstractC5003mD == null) {
            C4448t.w("binding");
            abstractC5003mD = null;
        }
        setContentView(abstractC5003mD.o());
        AbstractC5003m abstractC5003m2 = this.binding;
        if (abstractC5003m2 == null) {
            C4448t.w("binding");
            abstractC5003m2 = null;
        }
        OlcToolbar toolbar = abstractC5003m2.f53723z;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new c());
        AbstractC5003m abstractC5003m3 = this.binding;
        if (abstractC5003m3 == null) {
            C4448t.w("binding");
            abstractC5003m3 = null;
        }
        DetailMapView detailMapView = abstractC5003m3.f53722y;
        detailMapView.f(savedInstanceState);
        detailMapView.setOnClusterItemFocusListener(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailMapActivity.w5(this.f43708a, (TdrClusterItem) obj);
            }
        });
        detailMapView.setOnClusterItemFocusClearListener(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.l
            @Override // Ka.a
            public final Object invoke() {
                return DetailMapActivity.x5(this.f43719a);
            }
        });
        detailMapView.e(new com.google.android.gms.maps.f() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.p
            @Override // com.google.android.gms.maps.f
            public final void c(com.google.android.gms.maps.c cVar) {
                DetailMapActivity.y5(this.f43723a, cVar);
            }
        });
        AbstractC5003m abstractC5003m4 = this.binding;
        if (abstractC5003m4 == null) {
            C4448t.w("binding");
            abstractC5003m4 = null;
        }
        FacilityCardListViewPager facilityCardListViewPager = abstractC5003m4.f53720w;
        C4448t.c(facilityCardListViewPager);
        facilityCardListViewPager.c(new d(facilityCardListViewPager));
        q5(this);
        if (e5() != -1) {
            p283v8.d.c(c5(), new ActionCreate[]{b5().e(e5(), f5(), r5(), d5(), i5(), j5())}, null, null, 6, null);
            C4877d.f51552a.k(this, EnumC4875b.MAP_FROM_FACILITY_DETAIL);
        } else if (k5().length() > 0) {
            p283v8.d.c(c5(), new ActionCreate[]{b5().g(k5(), l5())}, null, null, 6, null);
            C4877d.f51552a.k(this, EnumC4875b.MAP_FROM_FACILITY_DETAIL);
        } else {
            if (o5().length == 0) {
                if (n5().length == 0) {
                    AbstractC5003m abstractC5003m5 = this.binding;
                    if (abstractC5003m5 == null) {
                        C4448t.w("binding");
                    } else {
                        abstractC5003m = abstractC5003m5;
                    }
                    abstractC5003m.f53722y.C();
                } else {
                    p283v8.d dVarC5 = c5();
                    C5618y c5618yB5 = b5();
                    List<String> listL0 = C4416j.l0(n5());
                    String string = getString(R$string.title_recommend_foods_map);
                    C4448t.e(string, "getString(...)");
                    p283v8.d.c(dVarC5, new ActionCreate[]{c5618yB5.f(listL0, string)}, null, null, 6, null);
                    AbstractC5003m abstractC5003m6 = this.binding;
                    if (abstractC5003m6 == null) {
                        C4448t.w("binding");
                        abstractC5003m6 = null;
                    }
                    abstractC5003m6.f53722y.setShouldShowCards(true);
                    AbstractC5003m abstractC5003m7 = this.binding;
                    if (abstractC5003m7 == null) {
                        C4448t.w("binding");
                    } else {
                        abstractC5003m = abstractC5003m7;
                    }
                    FacilityCardListViewPager cardListViewpager = abstractC5003m.f53720w;
                    C4448t.e(cardListViewpager, "cardListViewpager");
                    cardListViewpager.setVisibility(0);
                    C4877d.f51552a.k(this, EnumC4875b.MAP_FROM_FACILITY_DETAIL);
                }
            } else {
                p283v8.d dVarC6 = c5();
                C5618y c5618yB6 = b5();
                List<String> listL1 = C4416j.l0(o5());
                String string2 = getString(R$string.title_tps_map);
                C4448t.e(string2, "getString(...)");
                p283v8.d.c(dVarC6, new ActionCreate[]{c5618yB6.h(listL1, string2)}, null, null, 6, null);
                AbstractC5003m abstractC5003m8 = this.binding;
                if (abstractC5003m8 == null) {
                    C4448t.w("binding");
                    abstractC5003m8 = null;
                }
                abstractC5003m8.f53722y.setShouldShowCards(true);
                AbstractC5003m abstractC5003m9 = this.binding;
                if (abstractC5003m9 == null) {
                    C4448t.w("binding");
                } else {
                    abstractC5003m = abstractC5003m9;
                }
                FacilityCardListViewPager cardListViewpager2 = abstractC5003m.f53720w;
                C4448t.e(cardListViewpager2, "cardListViewpager");
                cardListViewpager2.setVisibility(0);
                C4877d.f51552a.k(this, EnumC4875b.MAP_FROM_TPS);
            }
        }
        A0.D(A0.j(m5().N(), m5().K()), this, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DetailMapActivity.z5(this.f43724a, (p337za.q) obj));
            }
        });
        A0.D(m5().M(), this, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DetailMapActivity.A5(this.f43725a, (String) obj));
            }
        });
        A0.z(A0.u(m5().N(), m5().L()), this, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailMapActivity.B5(this.f43726a, (p337za.q) obj);
            }
        });
        p246sa.n nVarP5 = p5();
        if (nVarP5 != null) {
            nVarP5.c(this);
        }
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        AbstractC5003m abstractC5003m = this.binding;
        if (abstractC5003m == null) {
            C4448t.w("binding");
            abstractC5003m = null;
        }
        abstractC5003m.f53722y.g();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        AbstractC5003m abstractC5003m = this.binding;
        if (abstractC5003m == null) {
            C4448t.w("binding");
            abstractC5003m = null;
        }
        abstractC5003m.f53722y.h();
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onPause() {
        super.onPause();
        AbstractC5003m abstractC5003m = this.binding;
        if (abstractC5003m == null) {
            C4448t.w("binding");
            abstractC5003m = null;
        }
        abstractC5003m.f53722y.i();
        O5();
    }

    @Override // androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, android.app.Activity
    @SuppressLint({"NeedOnRequestPermissionsResult"})
    public void onRequestPermissionsResult(int requestCode, String[] permissions2, int[] grantResults) {
        C4448t.f(permissions2, "permissions");
        C4448t.f(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions2, grantResults);
        B.b(this, requestCode, grantResults);
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onResume() {
        super.onResume();
        AbstractC5003m abstractC5003m = this.binding;
        if (abstractC5003m == null) {
            C4448t.w("binding");
            abstractC5003m = null;
        }
        abstractC5003m.f53722y.j();
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        C4448t.f(outState, "outState");
        super.onSaveInstanceState(outState);
        AbstractC5003m abstractC5003m = this.binding;
        if (abstractC5003m == null) {
            C4448t.w("binding");
            abstractC5003m = null;
        }
        abstractC5003m.f53722y.k(outState);
    }

    @Override // H8.p0, androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStart() {
        super.onStart();
        w4();
        B.a(this);
        AbstractC5003m abstractC5003m = this.binding;
        ic.b bVar = null;
        if (abstractC5003m == null) {
            C4448t.w("binding");
            abstractC5003m = null;
        }
        abstractC5003m.f53722y.l();
        ic.b bVar2 = new ic.b();
        this.subscriptions = bVar2;
        Tb.c<R> cVarF = X2().getStore().f1361c.f(new jp.tokyodisneyresort.portalapp.utils.E0());
        final Ka.l lVar = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailMapActivity.C5(this.f43727a, (Boolean) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.u
            @Override // Xb.b
            public final void a(Object obj) {
                DetailMapActivity.D5(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar2, hVarV);
        ic.b bVar3 = this.subscriptions;
        if (bVar3 == null) {
            C4448t.w("subscriptions");
        } else {
            bVar = bVar3;
        }
        hc.a<Boolean> aVar = X2().getStore().f1362d;
        final Ka.l lVar2 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.v
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailMapActivity.E5((Boolean) obj);
            }
        };
        Tb.c<R> cVarF2 = aVar.k(new Xb.d() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.w
            @Override // Xb.d
            public final Object a(Object obj) {
                return DetailMapActivity.F5(lVar2, obj);
            }
        }).f(new jp.tokyodisneyresort.portalapp.utils.E0());
        final Ka.l lVar3 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailMapActivity.G5(this.f43709a, (Boolean) obj);
            }
        };
        Tb.h hVarV2 = cVarF2.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.c
            @Override // Xb.b
            public final void a(Object obj) {
                DetailMapActivity.H5(lVar3, obj);
            }
        });
        C4448t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar, hVarV2);
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStop() {
        super.onStop();
        AbstractC5003m abstractC5003m = this.binding;
        ic.b bVar = null;
        if (abstractC5003m == null) {
            C4448t.w("binding");
            abstractC5003m = null;
        }
        abstractC5003m.f53722y.m();
        ic.b bVar2 = this.subscriptions;
        if (bVar2 == null) {
            C4448t.w("subscriptions");
        } else {
            bVar = bVar2;
        }
        bVar.d();
        y4();
    }

    public void q5(androidx.appcompat.app.c cVar) {
        j9.m.a.k(this, cVar);
    }

    public final void t5() {
        c3().f(W4(this, z9.a.u.APPLICATION_DETAILS_SETTINGS));
    }

    public final void u5(Sb.a request) {
        C4448t.f(request, "request");
        c3().f(W4(this, z9.a.u.APPLICATION_DETAILS_SETTINGS));
    }

    @Override // p128j9.m
    public P4.k x() {
        return new b();
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/details/map/DetailMapActivity$d", "Landroidx/viewpager/widget/ViewPager$j;", "", "state", "Lza/G;", "e", "(I)V", "position", "", "positionOffset", "positionOffsetPixels", "a", "(IFI)V", "f", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements ViewPager.j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FacilityCardListViewPager f43694b;

        public d(FacilityCardListViewPager facilityCardListViewPager) {
            this.f43694b = facilityCardListViewPager;
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void f(int position) {
            p283v8.d.c(DetailMapActivity.this.c5(), new ActionCreate[]{DetailMapActivity.this.b5().j(this.f43694b.getClusterItems().get(position))}, null, null, 6, null);
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void e(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void a(int position, float positionOffset, int positionOffsetPixels) {
        }
    }
}
