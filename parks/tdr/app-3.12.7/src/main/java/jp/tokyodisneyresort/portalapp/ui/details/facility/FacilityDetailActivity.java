package jp.tokyodisneyresort.portalapp.ui.details.facility;

import H8.p0;
import Q7.h;
import android.content.Context;
import android.os.Bundle;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import dagger.android.DispatchingAndroidInjector;
import java.io.Serializable;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$navigation;
import jp.tokyodisneyresort.portalapp.R$transition;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMasterV2;
import jp.tokyodisneyresort.portalapp.ui.details.facility.FacilityDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.d;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC4386o;
import kotlin.m;
import kotlin.s;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5707a;
import p314y0.e;
import p337za.G;
import p337za.k;
import p337za.l;
import p337za.q;

/* JADX INFO: compiled from: FacilityDetailActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 32\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u00014B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR(\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010-\u001a\u0004\u0018\u00010)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010,R\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010%\u001a\u0004\b0\u00101¨\u00065"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/facility/FacilityDetailActivity;", "LH8/p0;", "LZ6/b;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/d;", "Ljp/tokyodisneyresort/portalapp/utils/o;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/c;", "LL8/b$b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Ldagger/android/a;", "", "f", "()Ldagger/android/a;", "LL8/d;", "serviceType", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "g0", "(LL8/d;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "Ldagger/android/DispatchingAndroidInjector;", "E", "Ldagger/android/DispatchingAndroidInjector;", "E4", "()Ldagger/android/DispatchingAndroidInjector;", "setDispatchingAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "dispatchingAndroidInjector", "", "F", "Lza/k;", "F4", "()J", "facilityId", "LQ7/h;", "G", "G4", "()LQ7/h;", "facilityType", "", "H", "H4", "()Z", "isSnapPhoto", "I", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FacilityDetailActivity extends p0 implements Z6.b, d, InterfaceC4386o, c, L8.b.InterfaceC0077b {

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    @a
    public DispatchingAndroidInjector<Object> dispatchingAndroidInjector;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private final k facilityId = l.a(new Ka.a() { // from class: U8.i
        @Override // Ka.a
        public final Object invoke() {
            return Long.valueOf(FacilityDetailActivity.C4(this.f11735a));
        }
    });

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private final k facilityType = l.a(new Ka.a() { // from class: U8.j
        @Override // Ka.a
        public final Object invoke() {
            return FacilityDetailActivity.D4(this.f11736a);
        }
    });

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final k isSnapPhoto = l.a(new Ka.a() { // from class: U8.k
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(FacilityDetailActivity.I4(this.f11737a));
        }
    });

    /* JADX INFO: compiled from: FacilityDetailActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f43620b;

        static {
            int[] iArr = new int[h.values().length];
            try {
                iArr[h.ATTRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[h.ENTERTAINMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[h.GREETING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[h.SHOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[h.RESTAURANT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[h.SERVICE_SPOT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[h.SNAP_PHOTO.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f43619a = iArr;
            int[] iArr2 = new int[L8.d.values().length];
            try {
                iArr2[L8.d.ENTRY_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            f43620b = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long C4(FacilityDetailActivity facilityDetailActivity) {
        return facilityDetailActivity.getIntent().getLongExtra("key_facility_id", -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h D4(FacilityDetailActivity facilityDetailActivity) {
        Serializable serializableExtra = facilityDetailActivity.getIntent().getSerializableExtra("key_facility_type");
        if (serializableExtra instanceof h) {
            return (h) serializableExtra;
        }
        return null;
    }

    private final long F4() {
        return ((Number) this.facilityId.getValue()).longValue();
    }

    private final h G4() {
        return (h) this.facilityType.getValue();
    }

    private final boolean H4() {
        return ((Boolean) this.isSnapPhoto.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean I4(FacilityDetailActivity facilityDetailActivity) {
        return facilityDetailActivity.getIntent().getBooleanExtra("key_snap_photo", false);
    }

    public final DispatchingAndroidInjector<Object> E4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.dispatchingAndroidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C4448t.w("dispatchingAndroidInjector");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.d
    public void O0(Context context, int i10, EntryRequestMasterV2 entryRequestMasterV2, boolean z10, M7.a aVar) {
        d.b.a(this, context, i10, entryRequestMasterV2, z10, aVar);
    }

    @Override // H8.p0
    public View U2() {
        View viewFindViewById = findViewById(R$id.container);
        C4448t.e(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void X(Context context, int i10, StandbyPassCategory standbyPassCategory, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, M7.a aVar, Ka.a<G> aVar2) {
        c.b.d(this, context, i10, standbyPassCategory, fragmentManager, bVar, aVar, aVar2);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void a0(Context context, int i10, StandbyPassCategory standbyPassCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, M7.a aVar) {
        c.b.b(this, context, i10, standbyPassCategory, bVar, aVar);
    }

    @Override // Z6.b
    public dagger.android.a<Object> f() {
        return E4();
    }

    @Override // L8.b.InterfaceC0077b
    public void g0(L8.d serviceType, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
        C4448t.f(serviceType, "serviceType");
        C4448t.f(categoryType, "categoryType");
        int i10 = b.f43620b[serviceType.ordinal()];
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void h(Context context, int i10, StandbyPassMasterV2 standbyPassMasterV2, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, M7.a aVar) {
        c.b.g(this, context, i10, standbyPassMasterV2, fragmentManager, bVar, aVar);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.d
    public void k0(Context context, int i10, EntryRequestMasterV2 entryRequestMasterV2, boolean z10, FragmentManager fragmentManager, M7.a aVar) {
        d.b.c(this, context, i10, entryRequestMasterV2, z10, fragmentManager, aVar);
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        int i10;
        Z6.a.a(this);
        getWindow().requestFeature(12);
        Transition transitionInflateTransition = TransitionInflater.from(this).inflateTransition(R$transition.shared_element);
        getWindow().setSharedElementEnterTransition(transitionInflateTransition);
        getWindow().setSharedElementExitTransition(transitionInflateTransition);
        super.onCreate(savedInstanceState);
        setContentView(R$layout.activity_facility_detail);
        m mVarA = C5707a.a(this, R$id.nav_host_fragment);
        s sVarB = mVarA.F().b(R$navigation.nav_graph_facility_detail);
        h hVarG4 = G4();
        switch (hVarG4 == null ? -1 : b.f43619a[hVarG4.ordinal()]) {
            case 1:
                i10 = R$id.attractionDetailFragment;
                break;
            case 2:
                i10 = R$id.entertainmentDetailFragment;
                break;
            case 3:
                i10 = R$id.greetingDetailFragment;
                break;
            case 4:
                i10 = R$id.shopDetailFragment;
                break;
            case 5:
                i10 = R$id.restaurantDetailFragment;
                break;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                i10 = R$id.serviceDetailFragment;
                break;
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                i10 = R$id.snapPhotoDetailFragment;
                break;
            default:
                throw new IllegalStateException("No FacilityDetail: " + this);
        }
        sVarB.V(i10);
        mVarA.i0(sVarB, p106i0.d.a(new q("key_facility_id", Long.valueOf(F4())), new q("key_snap_photo", Boolean.valueOf(H4()))));
    }
}
