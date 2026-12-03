package jp.tokyodisneyresort.portalapp.ui.photomap;

import D8.LocationState;
import I8.q0;
import Ka.l;
import O7.N;
import Q4.k;
import Q4.n;
import Q4.r;
import U7.C1960z0;
import U7.q1;
import X4.g;
import X4.j;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.maps.model.LatLng;
import dagger.android.DispatchingAndroidInjector;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photomap.PhotoMapActivity;
import jp.tokyodisneyresort.portalapp.utils.C1277e;
import jp.tokyodisneyresort.portalapp.utils.I0;
import jp.tokyodisneyresort.portalapp.utils.Z;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p018ga.PhotoMapTdrClusterItem;
import p029k9.m;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p042o9.N1;
import p066w8.ActionCreate;
import p066w8.q;
import p070x8.C1736g3;
import p070x8.C1830s1;
import p079za.G;
import x7.l0;

/* JADX INFO: compiled from: PhotoMapActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u0082\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0083\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0005J)\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0007¢\u0006\u0004\b!\u0010\u0005J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R(\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u001d\"\u0004\b-\u0010.R\"\u00107\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010?\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010G\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010O\u001a\u00020H8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR.\u0010Y\u001a\b\u0012\u0004\u0012\u00020Q0P8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bR\u0010S\u0012\u0004\bX\u0010\u0005\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010a\u001a\u00020Z8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010i\u001a\u00020b8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010q\u001a\u00020j8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\"\u0010y\u001a\u00020r8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR$\u0010\u0081\u0001\u001a\u00020z8\u0016@\u0016X\u0096.¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0084\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photomap/PhotoMapActivity;", "LI8/q0;", "Lk9/m;", "Ld7/b;", "<init>", "()V", "Lza/G;", "N4", "O4", "S4", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Ldagger/android/DispatchingAndroidInjector;", "", "D4", "()Ldagger/android/DispatchingAndroidInjector;", "LQ4/k;", "w", "()LQ4/k;", "F4", "LSb/a;", "request", "P4", "(LSb/a;)V", "Lx7/l0;", "F", "Lx7/l0;", "binding", "G", "Ldagger/android/DispatchingAndroidInjector;", "G4", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lw8/d;", "H", "Lw8/d;", "H4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;", "I", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;", "L4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;)V", "sharedStore", "Lx8/g3;", "J", "Lx8/g3;", "K4", "()Lx8/g3;", "setSharedActionCreator", "(Lx8/g3;)V", "sharedActionCreator", "Lx8/s1;", "V", "Lx8/s1;", "I4", "()Lx8/s1;", "setLocationActionCreator", "(Lx8/s1;)V", "locationActionCreator", "Lw8/q;", "LD8/u;", "W", "Lw8/q;", "J4", "()Lw8/q;", "setLocationDispatcher", "(Lw8/q;)V", "getLocationDispatcher$annotations", "locationDispatcher", "LQ4/d;", "X", "LQ4/d;", "A0", "()LQ4/d;", "L", "(LQ4/d;)V", "fusedLocationClient", "Lk9/m$b;", "Y", "Lk9/m$b;", "n0", "()Lk9/m$b;", "e0", "(Lk9/m$b;)V", "locationCallBack", "Lcom/google/android/gms/location/LocationRequest;", "Z", "Lcom/google/android/gms/location/LocationRequest;", "d0", "()Lcom/google/android/gms/location/LocationRequest;", "N", "(Lcom/google/android/gms/location/LocationRequest;)V", "locationRequest", "LQ4/m;", "i0", "LQ4/m;", "R0", "()LQ4/m;", "h0", "(LQ4/m;)V", "locationSettingsRequest", "LQ4/r;", "j0", "LQ4/r;", "m", "()LQ4/r;", "K", "(LQ4/r;)V", "settingsClient", "k0", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PhotoMapActivity extends q0 implements m, d7.b {

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private l0 binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @a
    public PhotoMapScreenStore sharedStore;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @a
    public C1736g3 sharedActionCreator;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    @a
    public C1830s1 locationActionCreator;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    @a
    public q<LocationState> locationDispatcher;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public Q4.d fusedLocationClient;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public m.b locationCallBack;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public LocationRequest locationRequest;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    public Q4.m locationSettingsRequest;

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    public r settingsClient;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.photomap.PhotoMapActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PhotoMapActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photomap/PhotoMapActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "a", "(Landroid/content/Context;)Landroid/content/Intent;", "", "MOVE_VIEW_TRANSLATION_Y", "I", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context) {
            C1346t.f(context, "context");
            return new Intent(context, (Class<?>) PhotoMapActivity.class);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PhotoMapActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[N1.values().length];
            try {
                iArr[N1.FULL_MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N1.CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[N1.LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: PhotoMapActivity.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/photomap/PhotoMapActivity$c", "LQ4/k;", "Lcom/google/android/gms/location/LocationResult;", "locationResult", "Lza/G;", "b", "(Lcom/google/android/gms/location/LocationResult;)V", "Lcom/google/android/gms/location/LocationAvailability;", "locationAvailability", "a", "(Lcom/google/android/gms/location/LocationAvailability;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c extends k {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G f(PhotoMapActivity photoMapActivity, n nVar) {
            q.g(photoMapActivity.J4(), new Ka.a[]{photoMapActivity.I4().l()}, null, null, 6, null);
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(l lVar, Object obj) {
            lVar.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(PhotoMapActivity photoMapActivity, Exception it) {
            C1346t.f(it, "it");
            q.g(photoMapActivity.J4(), new Ka.a[]{photoMapActivity.I4().j()}, null, null, 6, null);
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [android.app.Activity, jp.tokyodisneyresort.portalapp.ui.photomap.PhotoMapActivity] */
        /* JADX WARN: Type inference failed for: r3v1, types: [android.app.Activity, jp.tokyodisneyresort.portalapp.ui.photomap.PhotoMapActivity] */
        public void a(LocationAvailability locationAvailability) {
            C1346t.f(locationAvailability, "locationAvailability");
            if (locationAvailability.h()) {
                return;
            }
            j jVarH = PhotoMapActivity.this.m().h(PhotoMapActivity.this.R0());
            final ?? r0 = PhotoMapActivity.this;
            final l lVar = new l() { // from class: ea.c
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PhotoMapActivity.c.f(r0, (n) obj);
                }
            };
            j jVarH2 = jVarH.h((Activity) r0, new g() { // from class: ea.d
                public final void onSuccess(Object obj) {
                    PhotoMapActivity.c.g(lVar, obj);
                }
            });
            final ?? r3 = PhotoMapActivity.this;
            jVarH2.e((Activity) r3, new X4.f() { // from class: ea.e
                public final void b(Exception exc) {
                    PhotoMapActivity.c.h(r3, exc);
                }
            });
        }

        public void b(LocationResult locationResult) {
            C1346t.f(locationResult, "locationResult");
            Location locationH = locationResult.h();
            if (locationH != null) {
                PhotoMapActivity photoMapActivity = PhotoMapActivity.this;
                q.g(photoMapActivity.J4(), new Ka.a[]{photoMapActivity.I4().n(new LatLng(locationH.getLatitude(), locationH.getLongitude()))}, null, null, 6, null);
            } else {
                PhotoMapActivity photoMapActivity2 = PhotoMapActivity.this;
                q.g(photoMapActivity2.J4(), new Ka.a[]{photoMapActivity2.I4().l()}, null, null, 6, null);
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ PhotoMapActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ d b;

            public a(View view, d dVar) {
                this.a = view;
                this.b = dVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public d(View view, PhotoMapActivity photoMapActivity) {
            this.a = view;
            this.b = photoMapActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            Object objE = this.b.L4().N().e();
            N1 n1 = N1.LIST;
            if (objE == n1) {
                p066w8.d.c(this.b.H4(), new ActionCreate[]{this.b.K4().c(N1.FULL_MAP)}, null, null, 6, null);
            } else {
                p066w8.d.c(this.b.H4(), new ActionCreate[]{this.b.K4().c(n1), this.b.K4().g(null)}, null, null, 6, null);
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PhotoMapActivity.this.onBackPressed();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PhotoMapActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void N4() {
        float fC = jp.tokyodisneyresort.portalapp.utils.r.c(this, 128);
        l0 l0Var = this.binding;
        if (l0Var == null) {
            C1346t.w("binding");
            l0Var = null;
        }
        I0.b(fC, l0Var.w);
    }

    private final void O4() {
        l0 l0Var = this.binding;
        if (l0Var == null) {
            C1346t.w("binding");
            l0Var = null;
        }
        I0.b(0.0f, l0Var.w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r5v10, types: [android.view.View, androidx.appcompat.widget.Toolbar, java.lang.Object, jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar] */
    public static final G Q4(PhotoMapActivity photoMapActivity, N1 mapMode) throws IllegalAccessException {
        C1346t.f(mapMode, "mapMode");
        int i = b.a[mapMode.ordinal()];
        if (i != 1) {
            l0 l0VarC = null;
            if (i == 2) {
                PhotoMapTdrClusterItem photoMapTdrClusterItem = (PhotoMapTdrClusterItem) photoMapActivity.L4().P().e();
                l0VarC = photoMapTdrClusterItem != null ? photoMapTdrClusterItem.c() : null;
                if (l0VarC == null || l0VarC.isEmpty()) {
                    photoMapActivity.N4();
                } else {
                    photoMapActivity.O4();
                }
                photoMapActivity.S4();
            } else {
                if (i != 3) {
                    throw new IllegalAccessException();
                }
                l0 l0Var = photoMapActivity.binding;
                if (l0Var == null) {
                    C1346t.w("binding");
                    l0Var = null;
                }
                ?? r5 = l0Var.z;
                r5.setNavigationIcon(b0.f.f(r5.getResources(), R.drawable.icon_back_01, (Resources.Theme) null));
                C1346t.c(r5);
                r5.setNavigationOnClickListener(photoMapActivity.new e());
                l0 l0Var2 = photoMapActivity.binding;
                if (l0Var2 == null) {
                    C1346t.w("binding");
                } else {
                    l0VarC = l0Var2;
                }
                l0VarC.w.setImageResource(R.drawable.icon_map_01);
                photoMapActivity.N4();
            }
        } else {
            photoMapActivity.N4();
            photoMapActivity.S4();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R4(PhotoMapActivity photoMapActivity, PhotoMapTdrClusterItem clusterItems) {
        C1346t.f(clusterItems, "clusterItems");
        l0 l0Var = photoMapActivity.binding;
        if (l0Var == null) {
            C1346t.w("binding");
            l0Var = null;
        }
        ImageButton buttonMode = l0Var.w;
        C1346t.e(buttonMode, "buttonMode");
        buttonMode.setVisibility(!clusterItems.c().isEmpty() ? 0 : 8);
        return G.a;
    }

    private final void S4() {
        l0 l0Var = this.binding;
        l0 l0Var2 = null;
        if (l0Var == null) {
            C1346t.w("binding");
            l0Var = null;
        }
        l0Var.z.setNavigationIcon(b0.f.f(getResources(), R.drawable.icon_close_03, (Resources.Theme) null));
        l0 l0Var3 = this.binding;
        if (l0Var3 == null) {
            C1346t.w("binding");
            l0Var3 = null;
        }
        OlcToolbar toolbar = l0Var3.z;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new f());
        l0 l0Var4 = this.binding;
        if (l0Var4 == null) {
            C1346t.w("binding");
        } else {
            l0Var2 = l0Var4;
        }
        l0Var2.w.setImageResource(R.drawable.icon_list_01);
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

    /* JADX INFO: renamed from: D4, reason: merged with bridge method [inline-methods] */
    public DispatchingAndroidInjector<Object> f() {
        return G4();
    }

    public A9.a.GpsNotice E4(androidx.appcompat.app.c cVar, A9.a.u uVar) {
        return m.a.g(this, cVar, uVar);
    }

    public final void F4() {
        C1277e.a.h();
        T4(this);
    }

    public final DispatchingAndroidInjector<Object> G4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C1346t.w("androidInjector");
        return null;
    }

    public final p066w8.d H4() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final C1830s1 I4() {
        C1830s1 c1830s1 = this.locationActionCreator;
        if (c1830s1 != null) {
            return c1830s1;
        }
        C1346t.w("locationActionCreator");
        return null;
    }

    public final q<LocationState> J4() {
        q<LocationState> qVar = this.locationDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("locationDispatcher");
        return null;
    }

    @Override // p029k9.m
    public void K(r rVar) {
        C1346t.f(rVar, "<set-?>");
        this.settingsClient = rVar;
    }

    public final C1736g3 K4() {
        C1736g3 c1736g3 = this.sharedActionCreator;
        if (c1736g3 != null) {
            return c1736g3;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    @Override // p029k9.m
    public void L(Q4.d dVar) {
        C1346t.f(dVar, "<set-?>");
        this.fusedLocationClient = dVar;
    }

    public final PhotoMapScreenStore L4() {
        PhotoMapScreenStore photoMapScreenStore = this.sharedStore;
        if (photoMapScreenStore != null) {
            return photoMapScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public void M4(androidx.appcompat.app.c cVar) {
        m.a.k(this, cVar);
    }

    @Override // p029k9.m
    public void N(LocationRequest locationRequest) {
        C1346t.f(locationRequest, "<set-?>");
        this.locationRequest = locationRequest;
    }

    public final void P4(Sb.a request) {
        C1346t.f(request, "request");
        d3().f(E4(this, A9.a.u.APPLICATION_DETAILS_SETTINGS));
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

    @SuppressLint({"MissingPermission"})
    public void T4(androidx.appcompat.app.c cVar) {
        m.a.l(this, cVar);
    }

    public void U4() {
        m.a.p(this);
    }

    @Override // I8.q0
    public View V2() {
        l0 l0Var = this.binding;
        if (l0Var == null) {
            C1346t.w("binding");
            l0Var = null;
        }
        return l0Var.x;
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

    @Override // p029k9.m
    public void e0(m.b bVar) {
        C1346t.f(bVar, "<set-?>");
        this.locationCallBack = bVar;
    }

    @Override // p029k9.m
    public void h0(Q4.m mVar) {
        C1346t.f(mVar, "<set-?>");
        this.locationSettingsRequest = mVar;
    }

    @Override // p029k9.m
    public r m() {
        r rVar = this.settingsClient;
        if (rVar != null) {
            return rVar;
        }
        C1346t.w("settingsClient");
        return null;
    }

    @Override // p029k9.m
    public m.b n0() {
        m.b bVar = this.locationCallBack;
        if (bVar != null) {
            return bVar;
        }
        C1346t.w("locationCallBack");
        return null;
    }

    @Override // I8.q0
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            if (resultCode == -1) {
                T4(this);
            } else {
                if (resultCode != 0) {
                    return;
                }
                U4();
                q.g(J4(), new Ka.a[]{I4().j()}, null, null, 6, null);
                d3().f(E4(this, A9.a.u.LOCATION_SETTINGS));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x006a  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        l0 l0VarG = androidx.databinding.f.g(this, R.layout.activity_photo_map);
        this.binding = l0VarG;
        if (l0VarG == null) {
            C1346t.w("binding");
            l0VarG = null;
        }
        ImageButton buttonMode = l0VarG.w;
        C1346t.e(buttonMode, "buttonMode");
        buttonMode.setOnClickListener(new d(buttonMode, this));
        C1960z0.z(L4().N(), this, new l() { // from class: ea.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapActivity.Q4(this.a, (N1) obj);
            }
        });
        C1960z0.z(L4().P(), this, new l() { // from class: ea.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapActivity.R4(this.a, (PhotoMapTdrClusterItem) obj);
            }
        });
        M4(this);
        N parkType = ((LocationState) Y2().getStore().b()).getParkType();
        if (parkType == null) {
            parkType = v7.f.a.D();
        } else {
            if (parkType == N.d) {
                parkType = v7.f.a.D();
            }
            if (parkType == null) {
                parkType = v7.f.a.D();
            }
        }
        p066w8.d.c(H4(), new ActionCreate[]{K4().h(parkType), K4().c(N1.FULL_MAP)}, null, null, 6, null);
    }

    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        y4();
        p012ea.g.a(this);
    }

    protected void onStop() {
        super.onStop();
        A4();
        U4();
    }

    @Override // p029k9.m
    public k w() {
        return new c();
    }
}
