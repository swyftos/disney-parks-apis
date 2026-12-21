package jp.tokyodisneyresort.portalapp.ui.photomap;

import C8.LocationState;
import H8.p0;
import L7.N;
import P4.InterfaceC1678d;
import W4.AbstractC2002j;
import W4.InterfaceC1998f;
import W4.InterfaceC1999g;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import com.disney.id.android.Guest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.maps.model.LatLng;
import dagger.android.DispatchingAndroidInjector;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import jp.tokyodisneyresort.portalapp.ui.photomap.PhotoMapActivity;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.C4372g;
import jp.tokyodisneyresort.portalapp.utils.C4390t;
import jp.tokyodisneyresort.portalapp.utils.K0;
import p051da.h;
import p077fa.PhotoMapTdrClusterItem;
import p128j9.m;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p180n9.O1;
import p230r7.g;
import p246sa.n;
import p256t7.AbstractC4995l0;
import p283v8.ActionCreate;
import p283v8.r;
import p296w8.C5615x1;
import p296w8.G3;
import p311xa.A0;
import p311xa.s1;
import p337za.G;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: PhotoMapActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u0088\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0089\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0005J)\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\"\u0010\u0005J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R(\u00100\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u001e\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010H\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010P\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR.\u0010Z\u001a\b\u0012\u0004\u0012\u00020R0Q8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bS\u0010T\u0012\u0004\bY\u0010\u0005\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010b\u001a\u00020[8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010i\u001a\u00020c8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bJ\u0010hR\"\u0010q\u001a\u00020j8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\"\u0010y\u001a\u00020r8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR$\u0010\u0081\u0001\u001a\u00020z8\u0016@\u0016X\u0096.¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R#\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001¨\u0006\u008a\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photomap/PhotoMapActivity;", "LH8/p0;", "Lj9/m;", "LZ6/b;", "<init>", "()V", "Lza/G;", "N4", "O4", "S4", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "finish", "", "requestCode", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Ldagger/android/DispatchingAndroidInjector;", "", "C4", "()Ldagger/android/DispatchingAndroidInjector;", "LP4/k;", "x", "()LP4/k;", "E4", "LSb/a;", "request", "P4", "(LSb/a;)V", "Lt7/l0;", "E", "Lt7/l0;", "binding", "F", "Ldagger/android/DispatchingAndroidInjector;", "F4", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lv8/d;", "G", "Lv8/d;", "G4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;", "H", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;", "K4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;)V", "sharedStore", "Lw8/G3;", "I", "Lw8/G3;", "J4", "()Lw8/G3;", "setSharedActionCreator", "(Lw8/G3;)V", "sharedActionCreator", "Lw8/x1;", "J", "Lw8/x1;", "H4", "()Lw8/x1;", "setLocationActionCreator", "(Lw8/x1;)V", "locationActionCreator", "Lv8/r;", "LC8/u;", "V", "Lv8/r;", "I4", "()Lv8/r;", "setLocationDispatcher", "(Lv8/r;)V", "getLocationDispatcher$annotations", "locationDispatcher", "LP4/d;", "W", "LP4/d;", "B0", "()LP4/d;", "d0", "(LP4/d;)V", "fusedLocationClient", "Lj9/m$b;", "X", "Lj9/m$b;", "o0", "()Lj9/m$b;", "(Lj9/m$b;)V", "locationCallBack", "Lcom/google/android/gms/location/LocationRequest;", "Y", "Lcom/google/android/gms/location/LocationRequest;", "f0", "()Lcom/google/android/gms/location/LocationRequest;", "L", "(Lcom/google/android/gms/location/LocationRequest;)V", "locationRequest", "LP4/m;", "Z", "LP4/m;", "R0", "()LP4/m;", "A", "(LP4/m;)V", "locationSettingsRequest", "LP4/r;", "i0", "LP4/r;", "o", "()LP4/r;", "n", "(LP4/r;)V", "settingsClient", "Lsa/n;", "j0", "Lza/k;", "L4", "()Lsa/n;", "transitionType", "k0", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhotoMapActivity extends p0 implements m, Z6.b {

    /* JADX INFO: renamed from: k0, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private AbstractC4995l0 binding;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @a
    public PhotoMapScreenStore sharedStore;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    @a
    public G3 sharedActionCreator;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    @a
    public C5615x1 locationActionCreator;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    @a
    public r<LocationState> locationDispatcher;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    public InterfaceC1678d fusedLocationClient;

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    public m.b locationCallBack;

    /* JADX INFO: renamed from: Y, reason: collision with root package name and from kotlin metadata */
    public LocationRequest locationRequest;

    /* JADX INFO: renamed from: Z, reason: collision with root package name and from kotlin metadata */
    public P4.m locationSettingsRequest;

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    public P4.r settingsClient;

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: da.c
        @Override // Ka.a
        public final Object invoke() {
            return PhotoMapActivity.V4(this.f32957a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.photomap.PhotoMapActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PhotoMapActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photomap/PhotoMapActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "a", "(Landroid/content/Context;)Landroid/content/Intent;", "", "MOVE_VIEW_TRANSLATION_Y", "I", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context) {
            C4448t.f(context, "context");
            Intent intent = new Intent(context, (Class<?>) PhotoMapActivity.class);
            intent.putExtra("key_transition_type", n.e.f51692b);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PhotoMapActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46029a;

        static {
            int[] iArr = new int[O1.values().length];
            try {
                iArr[O1.FULL_MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[O1.CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[O1.LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f46029a = iArr;
        }
    }

    /* JADX INFO: compiled from: PhotoMapActivity.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/photomap/PhotoMapActivity$c", "LP4/k;", "Lcom/google/android/gms/location/LocationResult;", "locationResult", "Lza/G;", "b", "(Lcom/google/android/gms/location/LocationResult;)V", "Lcom/google/android/gms/location/LocationAvailability;", "locationAvailability", "a", "(Lcom/google/android/gms/location/LocationAvailability;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends P4.k {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G f(PhotoMapActivity photoMapActivity, P4.n nVar) {
            r.g(photoMapActivity.I4(), new Ka.a[]{photoMapActivity.H4().l()}, null, null, 6, null);
            return G.f62060a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(Ka.l lVar, Object obj) {
            lVar.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(PhotoMapActivity photoMapActivity, Exception it) {
            C4448t.f(it, "it");
            r.g(photoMapActivity.I4(), new Ka.a[]{photoMapActivity.H4().j()}, null, null, 6, null);
        }

        @Override // P4.k
        public void a(LocationAvailability locationAvailability) {
            C4448t.f(locationAvailability, "locationAvailability");
            if (locationAvailability.h()) {
                return;
            }
            AbstractC2002j<P4.n> abstractC2002jF = PhotoMapActivity.this.o().f(PhotoMapActivity.this.R0());
            final PhotoMapActivity photoMapActivity = PhotoMapActivity.this;
            final Ka.l lVar = new Ka.l() { // from class: da.d
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PhotoMapActivity.c.f(photoMapActivity, (P4.n) obj);
                }
            };
            AbstractC2002j<P4.n> abstractC2002jH = abstractC2002jF.h(photoMapActivity, new InterfaceC1999g() { // from class: da.e
                @Override // W4.InterfaceC1999g
                public final void onSuccess(Object obj) {
                    PhotoMapActivity.c.g(lVar, obj);
                }
            });
            final PhotoMapActivity photoMapActivity2 = PhotoMapActivity.this;
            abstractC2002jH.e(photoMapActivity2, new InterfaceC1998f() { // from class: da.f
                @Override // W4.InterfaceC1998f
                public final void b(Exception exc) {
                    PhotoMapActivity.c.h(photoMapActivity2, exc);
                }
            });
        }

        @Override // P4.k
        public void b(LocationResult locationResult) {
            C4448t.f(locationResult, "locationResult");
            Location locationH = locationResult.h();
            if (locationH != null) {
                PhotoMapActivity photoMapActivity = PhotoMapActivity.this;
                r.g(photoMapActivity.I4(), new Ka.a[]{photoMapActivity.H4().n(new LatLng(locationH.getLatitude(), locationH.getLongitude()))}, null, null, 6, null);
            } else {
                PhotoMapActivity photoMapActivity2 = PhotoMapActivity.this;
                r.g(photoMapActivity2.I4(), new Ka.a[]{photoMapActivity2.H4().l()}, null, null, 6, null);
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PhotoMapActivity f46032b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46033a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f46034b;

            public a(View view, d dVar) {
                this.f46033a = view;
                this.f46034b = dVar;
            }

            public final void a(Long l10) {
                this.f46033a.setOnClickListener(this.f46034b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public d(View view, PhotoMapActivity photoMapActivity) {
            this.f46031a = view;
            this.f46032b = photoMapActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46031a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46031a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46031a, this)));
            O1 o1E = this.f46032b.K4().N().e();
            O1 o10 = O1.LIST;
            if (o1E == o10) {
                p283v8.d.c(this.f46032b.G4(), new ActionCreate[]{this.f46032b.J4().c(O1.FULL_MAP)}, null, null, 6, null);
            } else {
                p283v8.d.c(this.f46032b.G4(), new ActionCreate[]{this.f46032b.J4().c(o10), this.f46032b.J4().g(null)}, null, null, 6, null);
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PhotoMapActivity.this.onBackPressed();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PhotoMapActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    private final n L4() {
        return (n) this.transitionType.getValue();
    }

    private final void N4() {
        float fC = C4390t.c(this, 128);
        AbstractC4995l0 abstractC4995l0 = this.binding;
        if (abstractC4995l0 == null) {
            C4448t.w("binding");
            abstractC4995l0 = null;
        }
        K0.b(fC, abstractC4995l0.f53647w);
    }

    private final void O4() {
        AbstractC4995l0 abstractC4995l0 = this.binding;
        if (abstractC4995l0 == null) {
            C4448t.w("binding");
            abstractC4995l0 = null;
        }
        K0.b(0.0f, abstractC4995l0.f53647w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q4(PhotoMapActivity photoMapActivity, O1 mapMode) throws IllegalAccessException {
        C4448t.f(mapMode, "mapMode");
        int i10 = b.f46029a[mapMode.ordinal()];
        if (i10 != 1) {
            AbstractC4995l0 abstractC4995l0 = null;
            if (i10 == 2) {
                PhotoMapTdrClusterItem photoMapTdrClusterItemE = photoMapActivity.K4().P().e();
                List<TdrClusterItem> listC = photoMapTdrClusterItemE != null ? photoMapTdrClusterItemE.c() : null;
                if (listC == null || listC.isEmpty()) {
                    photoMapActivity.N4();
                } else {
                    photoMapActivity.O4();
                }
                photoMapActivity.S4();
            } else {
                if (i10 != 3) {
                    throw new IllegalAccessException();
                }
                AbstractC4995l0 abstractC4995l1 = photoMapActivity.binding;
                if (abstractC4995l1 == null) {
                    C4448t.w("binding");
                    abstractC4995l1 = null;
                }
                OlcToolbar olcToolbar = abstractC4995l1.f53650z;
                olcToolbar.setNavigationIcon(p001a0.f.f(olcToolbar.getResources(), R$drawable.icon_back_01, null));
                C4448t.c(olcToolbar);
                olcToolbar.setNavigationOnClickListener(photoMapActivity.new e());
                AbstractC4995l0 abstractC4995l2 = photoMapActivity.binding;
                if (abstractC4995l2 == null) {
                    C4448t.w("binding");
                } else {
                    abstractC4995l0 = abstractC4995l2;
                }
                abstractC4995l0.f53647w.setImageResource(R$drawable.icon_map_01);
                photoMapActivity.N4();
            }
        } else {
            photoMapActivity.N4();
            photoMapActivity.S4();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R4(PhotoMapActivity photoMapActivity, PhotoMapTdrClusterItem clusterItems) {
        C4448t.f(clusterItems, "clusterItems");
        AbstractC4995l0 abstractC4995l0 = photoMapActivity.binding;
        if (abstractC4995l0 == null) {
            C4448t.w("binding");
            abstractC4995l0 = null;
        }
        ImageButton buttonMode = abstractC4995l0.f53647w;
        C4448t.e(buttonMode, "buttonMode");
        buttonMode.setVisibility(!clusterItems.c().isEmpty() ? 0 : 8);
        return G.f62060a;
    }

    private final void S4() {
        AbstractC4995l0 abstractC4995l0 = this.binding;
        AbstractC4995l0 abstractC4995l1 = null;
        if (abstractC4995l0 == null) {
            C4448t.w("binding");
            abstractC4995l0 = null;
        }
        abstractC4995l0.f53650z.setNavigationIcon(p001a0.f.f(getResources(), R$drawable.icon_close_03, null));
        AbstractC4995l0 abstractC4995l2 = this.binding;
        if (abstractC4995l2 == null) {
            C4448t.w("binding");
            abstractC4995l2 = null;
        }
        OlcToolbar toolbar = abstractC4995l2.f53650z;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new f());
        AbstractC4995l0 abstractC4995l3 = this.binding;
        if (abstractC4995l3 == null) {
            C4448t.w("binding");
        } else {
            abstractC4995l1 = abstractC4995l3;
        }
        abstractC4995l1.f53647w.setImageResource(R$drawable.icon_list_01);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n V4(PhotoMapActivity photoMapActivity) {
        Object serializableExtra;
        Intent intent = photoMapActivity.getIntent();
        C4448t.e(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            serializableExtra = intent.getSerializableExtra("key_transition_type", n.class);
        } else {
            Object serializableExtra2 = intent.getSerializableExtra("key_transition_type");
            if (!(serializableExtra2 instanceof n)) {
                serializableExtra2 = null;
            }
            serializableExtra = (n) serializableExtra2;
        }
        return (n) serializableExtra;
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

    @Override // Z6.b
    /* JADX INFO: renamed from: C4, reason: merged with bridge method [inline-methods] */
    public DispatchingAndroidInjector<Object> f() {
        return F4();
    }

    public p336z9.a.GpsNotice D4(androidx.appcompat.app.c cVar, z9.a.u uVar) {
        return m.a.g(this, cVar, uVar);
    }

    public final void E4() {
        C4372g.f46868a.h();
        T4(this);
    }

    public final DispatchingAndroidInjector<Object> F4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C4448t.w("androidInjector");
        return null;
    }

    public final p283v8.d G4() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final C5615x1 H4() {
        C5615x1 c5615x1 = this.locationActionCreator;
        if (c5615x1 != null) {
            return c5615x1;
        }
        C4448t.w("locationActionCreator");
        return null;
    }

    public final r<LocationState> I4() {
        r<LocationState> rVar = this.locationDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("locationDispatcher");
        return null;
    }

    @Override // p128j9.m
    public void J(m.b bVar) {
        C4448t.f(bVar, "<set-?>");
        this.locationCallBack = bVar;
    }

    public final G3 J4() {
        G3 g10 = this.sharedActionCreator;
        if (g10 != null) {
            return g10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final PhotoMapScreenStore K4() {
        PhotoMapScreenStore photoMapScreenStore = this.sharedStore;
        if (photoMapScreenStore != null) {
            return photoMapScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // p128j9.m
    public void L(LocationRequest locationRequest) {
        C4448t.f(locationRequest, "<set-?>");
        this.locationRequest = locationRequest;
    }

    public void M4(androidx.appcompat.app.c cVar) {
        m.a.k(this, cVar);
    }

    public final void P4(Sb.a request) {
        C4448t.f(request, "request");
        c3().f(D4(this, z9.a.u.APPLICATION_DETAILS_SETTINGS));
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

    @SuppressLint({"MissingPermission"})
    public void T4(androidx.appcompat.app.c cVar) {
        m.a.l(this, cVar);
    }

    @Override // H8.p0
    public View U2() {
        AbstractC4995l0 abstractC4995l0 = this.binding;
        if (abstractC4995l0 == null) {
            C4448t.w("binding");
            abstractC4995l0 = null;
        }
        return abstractC4995l0.f53648x;
    }

    public void U4() {
        m.a.p(this);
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
        n nVarL4 = L4();
        if (nVarL4 != null) {
            nVarL4.a(this);
        }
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
    public m.b o0() {
        m.b bVar = this.locationCallBack;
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
                T4(this);
            } else {
                if (resultCode != 0) {
                    return;
                }
                U4();
                r.g(I4(), new Ka.a[]{H4().j()}, null, null, 6, null);
                c3().f(D4(this, z9.a.u.LOCATION_SETTINGS));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x006a  */
    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        AbstractC4995l0 abstractC4995l0 = (AbstractC4995l0) androidx.databinding.f.g(this, R$layout.activity_photo_map);
        this.binding = abstractC4995l0;
        if (abstractC4995l0 == null) {
            C4448t.w("binding");
            abstractC4995l0 = null;
        }
        ImageButton buttonMode = abstractC4995l0.f53647w;
        C4448t.e(buttonMode, "buttonMode");
        buttonMode.setOnClickListener(new d(buttonMode, this));
        A0.z(K4().N(), this, new Ka.l() { // from class: da.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapActivity.Q4(this.f32955a, (O1) obj);
            }
        });
        A0.z(K4().P(), this, new Ka.l() { // from class: da.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapActivity.R4(this.f32956a, (PhotoMapTdrClusterItem) obj);
            }
        });
        M4(this);
        N parkType = X2().getStore().b().getParkType();
        if (parkType == null) {
            parkType = g.f51057a.D();
        } else {
            if (parkType == N.TDR) {
                parkType = g.f51057a.D();
            }
            if (parkType == null) {
                parkType = g.f51057a.D();
            }
        }
        p283v8.d.c(G4(), new ActionCreate[]{J4().h(parkType), J4().c(O1.FULL_MAP)}, null, null, 6, null);
        n nVarL4 = L4();
        if (nVarL4 != null) {
            nVarL4.c(this);
        }
    }

    @Override // H8.p0, androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStart() {
        super.onStart();
        w4();
        h.a(this);
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStop() {
        super.onStop();
        y4();
        U4();
    }

    @Override // p128j9.m
    public P4.k x() {
        return new c();
    }
}
