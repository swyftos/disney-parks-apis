package jp.tokyodisneyresort.portalapp.ui.photo;

import I8.q0;
import O1.m;
import O1.r;
import P9.j;
import U7.C1960z0;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.navigation.fragment.NavHostFragment;
import dagger.android.DispatchingAndroidInjector;
import java.io.Serializable;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photo.PhotoActivity;
import jp.tokyodisneyresort.portalapp.ui.photo.scan.RideShotScanFragmentArgs;
import jp.tokyodisneyresort.portalapp.utils.K;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.d;
import p066w8.s;
import p066w8.u;
import p070x8.C1741h3;
import p079za.G;
import p079za.k;
import p079za.l;

/* JADX INFO: compiled from: PhotoActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 92\u00020\u00012\u00020\u0002:\u0001:B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u0004J\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R(\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001d\u00108\u001a\u0004\u0018\u0001038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107¨\u0006;"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/PhotoActivity;", "LI8/q0;", "Ld7/b;", "<init>", "()V", "LO1/m;", "K4", "()LO1/m;", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "finish", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Ldagger/android/DispatchingAndroidInjector;", "", "H4", "()Ldagger/android/DispatchingAndroidInjector;", "F", "Ldagger/android/DispatchingAndroidInjector;", "I4", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lw8/d;", "G", "Lw8/d;", "J4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "H", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "L4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lx8/h3;", "I", "Lx8/h3;", "getSharedActionCreator", "()Lx8/h3;", "setSharedActionCreator", "(Lx8/h3;)V", "sharedActionCreator", "Lta/n;", "J", "Lza/k;", "M4", "()Lta/n;", "transitionType", "V", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PhotoActivity extends q0 implements d7.b {

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @a
    public d dispatcher;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @a
    public PhotoScreenStore sharedStore;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @a
    public C1741h3 sharedActionCreator;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: P9.d
        @Override // Ka.a
        public final Object invoke() {
            return PhotoActivity.S4(this.a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.photo.PhotoActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PhotoActivity.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/PhotoActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LP9/j;", "destination", "", "fromPendingPurchase", "", "ridePhotoNumber", "Lta/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;LP9/j;ZLjava/lang/String;Lta/n;)Landroid/content/Intent;", "KEY_START_DESTINATION", "Ljava/lang/String;", "KEY_RIDE_PHOTO_NUMBER", "KEY_FROM_PENDING_PURCHASE", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, j jVar, boolean z, String str, n nVar, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            boolean z2 = z;
            if ((i & 8) != 0) {
                str = null;
            }
            String str2 = str;
            if ((i & 16) != 0) {
                nVar = n.e.b;
            }
            return companion.a(context, jVar, z2, str2, nVar);
        }

        public final Intent a(Context context, j destination, boolean fromPendingPurchase, String ridePhotoNumber, n transitionType) {
            C1346t.f(context, "context");
            C1346t.f(destination, "destination");
            C1346t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) PhotoActivity.class);
            intent.putExtra("key_start_destination", destination);
            intent.putExtra("key_from_pending_purchase", fromPendingPurchase);
            intent.putExtra("key_ride_photo_number", ridePhotoNumber);
            intent.putExtra("key_transition_type", transitionType);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PhotoActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[j.values().length];
            try {
                iArr[j.MY_PHOTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[j.RIDE_SHOT_SCAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[j.PHOTO_PURCHASE_HISTORY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[j.PHOTO_PURCHASE_COMPLETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    private final m K4() {
        NavHostFragment navHostFragmentM0 = getSupportFragmentManager().m0(R.id.nav_host_fragment);
        C1346t.d(navHostFragmentM0, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        return navHostFragmentM0.w();
    }

    private final n M4() {
        return (n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N4(PhotoActivity photoActivity, RequestStatus it) {
        C1346t.f(it, "it");
        u uVarC = it.c();
        u uVar = u.FULL_SCREEN;
        if (uVarC == uVar && it.d() == s.REQUESTING) {
            photoActivity.x4(photoActivity);
        } else if (it.c() == uVar && it.d() == s.SUCCEEDED) {
            photoActivity.o();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O4(boolean z) {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G P4(final PhotoActivity photoActivity, final B8.b it) {
        C1346t.f(it, "it");
        photoActivity.o();
        r rVarB = photoActivity.K4().B();
        Integer numValueOf = rVarB != null ? Integer.valueOf(rVarB.t()) : null;
        int i = R.id.rideShotScanFragment;
        if (numValueOf == null || numValueOf.intValue() != i) {
            int i2 = R.id.photoListFragment;
            if (numValueOf == null || numValueOf.intValue() != i2) {
                int i3 = R.id.orderConfirmationFragment;
                if (numValueOf == null || numValueOf.intValue() != i3) {
                    int i4 = R.id.orderFixingFragment;
                    if (numValueOf == null || numValueOf.intValue() != i4) {
                        int i5 = R.id.paymentMethodsChangeFragment;
                        if (numValueOf == null || numValueOf.intValue() != i5) {
                            int i6 = R.id.deliveryDestinationFragment;
                            if (numValueOf == null || numValueOf.intValue() != i6) {
                                int i7 = R.id.authorizeWebViewFragment;
                                if (numValueOf == null || numValueOf.intValue() != i7) {
                                    K.s(photoActivity, it.getError(), new Ka.a() { // from class: P9.f
                                        @Override // Ka.a
                                        public final Object invoke() {
                                            return PhotoActivity.R4();
                                        }
                                    }, new Ka.a() { // from class: P9.e
                                        @Override // Ka.a
                                        public final Object invoke() {
                                            return PhotoActivity.Q4(this.a, it);
                                        }
                                    }, null, null, false, 112, null);
                                }
                            }
                        }
                    }
                }
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q4(PhotoActivity photoActivity, B8.b bVar) {
        d dVarJ4 = photoActivity.J4();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarJ4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R4() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final n S4(PhotoActivity photoActivity) {
        Serializable serializableExtra = photoActivity.getIntent().getSerializableExtra("key_transition_type");
        if (serializableExtra instanceof n) {
            return (n) serializableExtra;
        }
        return null;
    }

    /* JADX INFO: renamed from: H4, reason: merged with bridge method [inline-methods] */
    public DispatchingAndroidInjector<Object> f() {
        return I4();
    }

    public final DispatchingAndroidInjector<Object> I4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C1346t.w("androidInjector");
        return null;
    }

    public final d J4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final PhotoScreenStore L4() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        return findViewById(R.id.container);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        n nVarM4 = M4();
        if (nVarM4 != null) {
            nVarM4.a(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        int i;
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_photo);
        C1960z0.z(L4().f(), this, new Ka.l() { // from class: P9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoActivity.N4(this.a, (RequestStatus) obj);
            }
        });
        C1960z0.z(L4().z2(), this, new Ka.l() { // from class: P9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoActivity.O4(((Boolean) obj).booleanValue());
            }
        });
        C1960z0.z(L4().a(), this, new Ka.l() { // from class: P9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoActivity.P4(this.a, (B8.b) obj);
            }
        });
        Serializable serializableExtra = getIntent().getSerializableExtra("key_start_destination");
        C1346t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.photo.PhotoStartDestination");
        j jVar = (j) serializableExtra;
        m mVarK4 = K4();
        O1.s sVarB = mVarK4.F().b(R.navigation.nav_graph_photo);
        int i2 = b.a[jVar.ordinal()];
        if (i2 == 1) {
            i = R.id.photoListFragment;
        } else if (i2 == 2) {
            i = R.id.rideShotScanFragment;
        } else if (i2 == 3) {
            i = R.id.photoPurchaseHistoryFragment;
        } else {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            i = R.id.orderCompleteFragment;
        }
        sVarB.V(i);
        mVarK4.i0(sVarB, new RideShotScanFragmentArgs(getIntent().getStringExtra("key_ride_photo_number")).b());
        if (jVar == j.PHOTO_PURCHASE_HISTORY) {
            U7.a.h(this);
        } else if (jVar == j.PHOTO_PURCHASE_COMPLETE) {
            U7.a.e(this);
        }
        n nVarM4 = M4();
        if (nVarM4 != null) {
            nVarM4.c(this);
        }
    }
}
