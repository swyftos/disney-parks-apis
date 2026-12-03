package jp.tokyodisneyresort.portalapp.ui.details.facility;

import I8.q0;
import O1.m;
import O1.s;
import T7.h;
import android.content.Context;
import android.os.Bundle;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMaster;
import jp.tokyodisneyresort.portalapp.ui.details.facility.FacilityDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.d;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1291m;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import p079za.k;
import p079za.l;
import p079za.q;

/* JADX INFO: compiled from: FacilityDetailActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 32\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u00014B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR(\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010-\u001a\u0004\u0018\u00010)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010,R\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010%\u001a\u0004\b0\u00101¨\u00065"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/facility/FacilityDetailActivity;", "LI8/q0;", "Ld7/b;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/d;", "Ljp/tokyodisneyresort/portalapp/utils/m;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/c;", "LM8/b$b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Ldagger/android/a;", "", "f", "()Ldagger/android/a;", "LM8/d;", "serviceType", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "O", "(LM8/d;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "Ldagger/android/DispatchingAndroidInjector;", "F", "Ldagger/android/DispatchingAndroidInjector;", "G4", "()Ldagger/android/DispatchingAndroidInjector;", "setDispatchingAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "dispatchingAndroidInjector", "", "G", "Lza/k;", "H4", "()J", "facilityId", "LT7/h;", "H", "I4", "()LT7/h;", "facilityType", "", "I", "J4", "()Z", "isSnapPhoto", "J", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class FacilityDetailActivity extends q0 implements d7.b, d, InterfaceC1291m, c, M8.b.InterfaceC0030b {

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @a
    public DispatchingAndroidInjector<Object> dispatchingAndroidInjector;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final k facilityId = l.a(new Ka.a() { // from class: V8.i
        @Override // Ka.a
        public final Object invoke() {
            return Long.valueOf(FacilityDetailActivity.E4(this.a));
        }
    });

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final k facilityType = l.a(new Ka.a() { // from class: V8.j
        @Override // Ka.a
        public final Object invoke() {
            return FacilityDetailActivity.F4(this.a);
        }
    });

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final k isSnapPhoto = l.a(new Ka.a() { // from class: V8.k
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(FacilityDetailActivity.K4(this.a));
        }
    });

    /* JADX INFO: compiled from: FacilityDetailActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[h.values().length];
            try {
                iArr[h.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[h.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[h.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[h.f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[h.e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[h.g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[h.h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
            int[] iArr2 = new int[M8.d.values().length];
            try {
                iArr2[M8.d.ENTRY_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            b = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final long E4(FacilityDetailActivity facilityDetailActivity) {
        return facilityDetailActivity.getIntent().getLongExtra("key_facility_id", -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final h F4(FacilityDetailActivity facilityDetailActivity) {
        h serializableExtra = facilityDetailActivity.getIntent().getSerializableExtra("key_facility_type");
        if (serializableExtra instanceof h) {
            return serializableExtra;
        }
        return null;
    }

    private final long H4() {
        return ((Number) this.facilityId.getValue()).longValue();
    }

    private final h I4() {
        return (h) this.facilityType.getValue();
    }

    private final boolean J4() {
        return ((Boolean) this.isSnapPhoto.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean K4(FacilityDetailActivity facilityDetailActivity) {
        return facilityDetailActivity.getIntent().getBooleanExtra("key_snap_photo", false);
    }

    public final DispatchingAndroidInjector<Object> G4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.dispatchingAndroidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C1346t.w("dispatchingAndroidInjector");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void I(Context context, int i, StandbyPassCategory standbyPassCategory, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar, Ka.a<G> aVar2) {
        c.b.d(this, context, i, standbyPassCategory, fragmentManager, bVar, aVar, aVar2);
    }

    @Override // M8.b.InterfaceC0030b
    public void O(M8.d serviceType, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
        C1346t.f(serviceType, "serviceType");
        C1346t.f(categoryType, "categoryType");
        int i = b.b[serviceType.ordinal()];
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void U(Context context, int i, StandbyPassMaster standbyPassMaster, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar) {
        c.b.g(this, context, i, standbyPassMaster, fragmentManager, bVar, aVar);
    }

    @Override // I8.q0
    public View V2() {
        View viewFindViewById = findViewById(R.id.container);
        C1346t.e(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    public dagger.android.a<Object> f() {
        return G4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        int i;
        d7.a.a(this);
        getWindow().requestFeature(12);
        Transition transitionInflateTransition = TransitionInflater.from(this).inflateTransition(R.transition.shared_element);
        getWindow().setSharedElementEnterTransition(transitionInflateTransition);
        getWindow().setSharedElementExitTransition(transitionInflateTransition);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_facility_detail);
        m mVarA = U7.a.a(this, R.id.nav_host_fragment);
        s sVarB = mVarA.F().b(R.navigation.nav_graph_facility_detail);
        h hVarI4 = I4();
        switch (hVarI4 == null ? -1 : b.a[hVarI4.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                i = R.id.attractionDetailFragment;
                break;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                i = R.id.entertainmentDetailFragment;
                break;
            case 3:
                i = R.id.greetingDetailFragment;
                break;
            case 4:
                i = R.id.shopDetailFragment;
                break;
            case 5:
                i = R.id.restaurantDetailFragment;
                break;
            case 6:
                i = R.id.serviceDetailFragment;
                break;
            case 7:
                i = R.id.snapPhotoDetailFragment;
                break;
            default:
                throw new IllegalStateException("No FacilityDetail: " + this);
        }
        sVarB.V(i);
        mVarA.i0(sVarB, j0.d.a(new q[]{new q("key_facility_id", Long.valueOf(H4())), new q("key_snap_photo", Boolean.valueOf(J4()))}));
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.d
    public void p(Context context, int i, EntryRequestMasterV2 entryRequestMasterV2, boolean z, FragmentManager fragmentManager, P7.a aVar) {
        d.b.c(this, context, i, entryRequestMasterV2, z, fragmentManager, aVar);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.d
    public void w0(Context context, int i, EntryRequestMasterV2 entryRequestMasterV2, boolean z, P7.a aVar) {
        d.b.a(this, context, i, entryRequestMasterV2, z, aVar);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void z(Context context, int i, StandbyPassCategory standbyPassCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar) {
        c.b.b(this, context, i, standbyPassCategory, bVar, aVar);
    }
}
