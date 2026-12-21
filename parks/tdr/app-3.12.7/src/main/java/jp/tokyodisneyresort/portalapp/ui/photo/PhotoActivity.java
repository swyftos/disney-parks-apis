package jp.tokyodisneyresort.portalapp.ui.photo;

import H8.p0;
import O9.j;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import dagger.android.DispatchingAndroidInjector;
import java.io.Serializable;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$navigation;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photo.PhotoActivity;
import jp.tokyodisneyresort.portalapp.ui.photo.scan.RideShotScanFragmentArgs;
import jp.tokyodisneyresort.portalapp.utils.M;
import kotlin.m;
import kotlin.r;
import kotlin.s;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p246sa.n;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.d;
import p283v8.t;
import p283v8.v;
import p296w8.H3;
import p311xa.A0;
import p311xa.C5707a;
import p337za.G;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: PhotoActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 92\u00020\u00012\u00020\u0002:\u0001:B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u0004J\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R(\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001d\u00108\u001a\u0004\u0018\u0001038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107¨\u0006;"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/PhotoActivity;", "LH8/p0;", "LZ6/b;", "<init>", "()V", "LN1/m;", "I4", "()LN1/m;", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "finish", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Ldagger/android/DispatchingAndroidInjector;", "", "F4", "()Ldagger/android/DispatchingAndroidInjector;", "E", "Ldagger/android/DispatchingAndroidInjector;", "G4", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lv8/d;", "F", "Lv8/d;", "H4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "G", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "J4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lw8/H3;", "H", "Lw8/H3;", "getSharedActionCreator", "()Lw8/H3;", "setSharedActionCreator", "(Lw8/H3;)V", "sharedActionCreator", "Lsa/n;", "I", "Lza/k;", "K4", "()Lsa/n;", "transitionType", "J", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhotoActivity extends p0 implements Z6.b {

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    @a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @a
    public d dispatcher;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @a
    public PhotoScreenStore sharedStore;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @a
    public H3 sharedActionCreator;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: O9.d
        @Override // Ka.a
        public final Object invoke() {
            return PhotoActivity.Q4(this.f9625a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.photo.PhotoActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PhotoActivity.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/PhotoActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LO9/j;", "destination", "", "fromPendingPurchase", "", "ridePhotoNumber", "Lsa/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;LO9/j;ZLjava/lang/String;Lsa/n;)Landroid/content/Intent;", "KEY_START_DESTINATION", "Ljava/lang/String;", "KEY_RIDE_PHOTO_NUMBER", "KEY_FROM_PENDING_PURCHASE", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, j jVar, boolean z10, String str, n nVar, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                z10 = false;
            }
            boolean z11 = z10;
            if ((i10 & 8) != 0) {
                str = null;
            }
            String str2 = str;
            if ((i10 & 16) != 0) {
                nVar = n.e.f51692b;
            }
            return companion.a(context, jVar, z11, str2, nVar);
        }

        public final Intent a(Context context, j destination, boolean fromPendingPurchase, String ridePhotoNumber, n transitionType) {
            C4448t.f(context, "context");
            C4448t.f(destination, "destination");
            C4448t.f(transitionType, "transitionType");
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
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45782a;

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
            f45782a = iArr;
        }
    }

    private final m I4() {
        Fragment fragmentM0 = getSupportFragmentManager().m0(R$id.nav_host_fragment);
        C4448t.d(fragmentM0, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        return ((NavHostFragment) fragmentM0).w();
    }

    private final n K4() {
        return (n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L4(PhotoActivity photoActivity, RequestStatus it) {
        C4448t.f(it, "it");
        v vVarC = it.c();
        v vVar = v.FULL_SCREEN;
        if (vVarC == vVar && it.d() == t.REQUESTING) {
            photoActivity.v4(photoActivity);
        } else if (it.c() == vVar && it.d() == t.SUCCEEDED) {
            photoActivity.q();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M4(boolean z10) {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N4(final PhotoActivity photoActivity, final A8.b it) {
        C4448t.f(it, "it");
        photoActivity.q();
        r rVarB = photoActivity.I4().B();
        Integer numValueOf = rVarB != null ? Integer.valueOf(rVarB.getId()) : null;
        int i10 = R$id.rideShotScanFragment;
        if (numValueOf == null || numValueOf.intValue() != i10) {
            int i11 = R$id.photoListFragment;
            if (numValueOf == null || numValueOf.intValue() != i11) {
                int i12 = R$id.orderConfirmationFragment;
                if (numValueOf == null || numValueOf.intValue() != i12) {
                    int i13 = R$id.orderFixingFragment;
                    if (numValueOf == null || numValueOf.intValue() != i13) {
                        int i14 = R$id.paymentMethodsChangeFragment;
                        if (numValueOf == null || numValueOf.intValue() != i14) {
                            int i15 = R$id.deliveryDestinationFragment;
                            if (numValueOf == null || numValueOf.intValue() != i15) {
                                int i16 = R$id.authorizeWebViewFragment;
                                if (numValueOf == null || numValueOf.intValue() != i16) {
                                    M.s(photoActivity, it.getError(), new Ka.a() { // from class: O9.f
                                        @Override // Ka.a
                                        public final Object invoke() {
                                            return PhotoActivity.P4();
                                        }
                                    }, new Ka.a() { // from class: O9.e
                                        @Override // Ka.a
                                        public final Object invoke() {
                                            return PhotoActivity.O4(this.f9626a, it);
                                        }
                                    }, null, null, false, 112, null);
                                }
                            }
                        }
                    }
                }
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O4(PhotoActivity photoActivity, A8.b bVar) {
        d dVarH4 = photoActivity.H4();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarH4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P4() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n Q4(PhotoActivity photoActivity) {
        Serializable serializableExtra = photoActivity.getIntent().getSerializableExtra("key_transition_type");
        if (serializableExtra instanceof n) {
            return (n) serializableExtra;
        }
        return null;
    }

    @Override // Z6.b
    /* JADX INFO: renamed from: F4, reason: merged with bridge method [inline-methods] */
    public DispatchingAndroidInjector<Object> f() {
        return G4();
    }

    public final DispatchingAndroidInjector<Object> G4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C4448t.w("androidInjector");
        return null;
    }

    public final d H4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final PhotoScreenStore J4() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        return findViewById(R$id.container);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        n nVarK4 = K4();
        if (nVarK4 != null) {
            nVarK4.a(this);
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        int i10;
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        setContentView(R$layout.activity_photo);
        A0.z(J4().f(), this, new Ka.l() { // from class: O9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoActivity.L4(this.f9623a, (RequestStatus) obj);
            }
        });
        A0.z(J4().z2(), this, new Ka.l() { // from class: O9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoActivity.M4(((Boolean) obj).booleanValue());
            }
        });
        A0.z(J4().a(), this, new Ka.l() { // from class: O9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoActivity.N4(this.f9624a, (A8.b) obj);
            }
        });
        Serializable serializableExtra = getIntent().getSerializableExtra("key_start_destination");
        C4448t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.photo.PhotoStartDestination");
        j jVar = (j) serializableExtra;
        m mVarI4 = I4();
        s sVarB = mVarI4.F().b(R$navigation.nav_graph_photo);
        int i11 = b.f45782a[jVar.ordinal()];
        if (i11 == 1) {
            i10 = R$id.photoListFragment;
        } else if (i11 == 2) {
            i10 = R$id.rideShotScanFragment;
        } else if (i11 == 3) {
            i10 = R$id.photoPurchaseHistoryFragment;
        } else {
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            i10 = R$id.orderCompleteFragment;
        }
        sVarB.V(i10);
        mVarI4.i0(sVarB, new RideShotScanFragmentArgs(getIntent().getStringExtra("key_ride_photo_number")).b());
        if (jVar == j.PHOTO_PURCHASE_HISTORY) {
            C5707a.h(this);
        } else if (jVar == j.PHOTO_PURCHASE_COMPLETE) {
            C5707a.e(this);
        }
        n nVarK4 = K4();
        if (nVarK4 != null) {
            nVarK4.c(this);
        }
    }
}
