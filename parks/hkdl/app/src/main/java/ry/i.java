package ry;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.entity.ArrivalWindowErrorModel;
import com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import ln0.d0;
import sy.MobileOrderRecommendArrivalWindowNewOfferModel;
import zu.n;
import zu.o;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 52\u00020\u0001:\u0003678J\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0013J\u000f\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\fJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\fR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001d0 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010)\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R(\u0010+\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b+\u0010,\u0012\u0004\b0\u0010\f\u001a\u0004\b-\u0010.\"\u0004\b/\u0010\u0017R\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020&018F¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00069"}, d2 = {"Lry/i;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/ArrivalWindowErrorModel;", "params", "", "K", "(Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/ArrivalWindowErrorModel;)V", "Lsy/z;", "model", "E", "(Lsy/z;)V", "N", "()V", "P", "O", "I", "", "alertMessage", "J", "(Ljava/lang/String;)V", "", "dismissFlow", "H", "(Z)V", "R", "Q", "L", "M", "Lln0/d0;", "Lry/i$c;", "_recommendAWState", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "recommendAWState", "Lkotlinx/coroutines/flow/StateFlow;", "F", "()Lkotlinx/coroutines/flow/StateFlow;", "Lto/b;", "Lry/i$b;", "recommendAwEventMutableLiveData", "Lto/b;", "parentClassName", "Ljava/lang/String;", "navigateToMenu", "Z", "getNavigateToMenu", "()Z", "setNavigateToMenu", "getNavigateToMenu$annotations", "Landroidx/lifecycle/m0;", "G", "()Landroidx/lifecycle/m0;", "recommendAwEvents", "Companion", "b", "c", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderArrivalWindowErrorViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderArrivalWindowErrorViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,264:1\n230#2,5:265\n230#2,5:270\n*S KotlinDebug\n*F\n+ 1 MobileOrderArrivalWindowErrorViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel\n*L\n156#1:265,5\n243#1:270,5\n*E\n"})
public final class i extends r1 {
    private final d0<MobileOrderRecommendAWState> _recommendAWState;
    private boolean navigateToMenu;
    private String parentClassName;
    private final StateFlow<MobileOrderRecommendAWState> recommendAWState;
    private final to.b<b> recommendAwEventMutableLiveData;
    private static final a Companion = new a(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lry/i$a;", "", "<init>", "()V", "", "DEFAULT_DISMISS_HOST_ACTIVITY_DELAY", "J", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lry/i$b;", "", "<init>", "()V", "a", "c", "b", "Lry/i$b$a;", "Lry/i$b$b;", "Lry/i$b$c;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static abstract class b {

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lry/i$b$a;", "Lry/i$b;", "", "delay", "<init>", "(J)V", "J", "a", "()J", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class a extends b {
            private final long delay;

            public a(long j) {
                super(null);
                this.delay = j;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final long getDelay() {
                return this.delay;
            }

            public /* synthetic */ a(long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? 0L : j);
            }
        }

        /* JADX INFO: renamed from: ry.i$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lry/i$b$b;", "Lry/i$b;", "<init>", "()V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class C0069b extends b {
            public static final C0069b INSTANCE = new C0069b();

            private C0069b() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lry/i$b$c;", "Lry/i$b;", "", "headerText", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class c extends b {
            private final String headerText;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getHeaderText() {
                return this.headerText;
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: ry.i$c, reason: from toString */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lry/i$c;", "", "", "loading", "Lzu/n;", "locationBanner", "Lsy/z;", "newOfferModel", "Lsy/h;", "expiredOfferModel", "<init>", "(ZLzu/n;Lsy/z;Lsy/h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "b", "()Z", "Lzu/n;", "c", "()Lzu/n;", "Lsy/z;", "d", "()Lsy/z;", "Lsy/h;", "a", "()Lsy/h;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MobileOrderRecommendAWState {
        public static final int $stable = n.$stable;
        private final boolean loading;
        private final n locationBanner;
        private final MobileOrderRecommendArrivalWindowNewOfferModel newOfferModel;

        public MobileOrderRecommendAWState() {
            this(false, null, null, null, 15, null);
        }

        public final sy.h a() {
            return null;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final n getLocationBanner() {
            return this.locationBanner;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final MobileOrderRecommendArrivalWindowNewOfferModel getNewOfferModel() {
            return this.newOfferModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MobileOrderRecommendAWState)) {
                return false;
            }
            MobileOrderRecommendAWState mobileOrderRecommendAWState = (MobileOrderRecommendAWState) other;
            return this.loading == mobileOrderRecommendAWState.loading && Intrinsics.areEqual(this.locationBanner, mobileOrderRecommendAWState.locationBanner) && Intrinsics.areEqual(this.newOfferModel, mobileOrderRecommendAWState.newOfferModel) && Intrinsics.areEqual((Object) null, (Object) null);
        }

        public int hashCode() {
            int iHashCode = ((Boolean.hashCode(this.loading) * 31) + this.locationBanner.hashCode()) * 31;
            MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel = this.newOfferModel;
            return (iHashCode + (mobileOrderRecommendArrivalWindowNewOfferModel == null ? 0 : mobileOrderRecommendArrivalWindowNewOfferModel.hashCode())) * 31;
        }

        public String toString() {
            return "MobileOrderRecommendAWState(loading=" + this.loading + ", locationBanner=" + this.locationBanner + ", newOfferModel=" + this.newOfferModel + ", expiredOfferModel=" + ((Object) null) + ")";
        }

        public MobileOrderRecommendAWState(boolean z, n nVar, MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, sy.h hVar) {
            Intrinsics.checkNotNullParameter(nVar, "locationBanner");
            this.loading = z;
            this.locationBanner = nVar;
            this.newOfferModel = mobileOrderRecommendArrivalWindowNewOfferModel;
        }

        public /* synthetic */ MobileOrderRecommendAWState(boolean z, n nVar, MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, sy.h hVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? new n((String) null, (String) null, (String) null, false, (o) null, 31, (DefaultConstructorMarker) null) : nVar, (i & 4) != 0 ? null : mobileOrderRecommendArrivalWindowNewOfferModel, (i & 8) != 0 ? null : hVar);
        }
    }

    private final void L() {
        throw null;
    }

    private final void M() {
        if (Intrinsics.areEqual(this.parentClassName, MobileOrderFinderDetailsActivity.class.getSimpleName())) {
            this.recommendAwEventMutableLiveData.setValue(b.C0069b.INSTANCE);
        } else {
            L();
            this.recommendAwEventMutableLiveData.setValue(new b.a(1000L));
        }
    }

    private final void Q() {
        throw null;
    }

    private final void R(String alertMessage) {
        throw null;
    }

    public final void E(MobileOrderRecommendArrivalWindowNewOfferModel model) {
        throw null;
    }

    public final StateFlow<MobileOrderRecommendAWState> F() {
        return this.recommendAWState;
    }

    public final m0<b> G() {
        return this.recommendAwEventMutableLiveData;
    }

    public final void H(boolean dismissFlow) {
        Q();
        P();
        ((MobileOrderRecommendAWState) this._recommendAWState.getValue()).a();
        if (!dismissFlow) {
            this.recommendAwEventMutableLiveData.setValue(b.C0069b.INSTANCE);
        } else {
            this.recommendAwEventMutableLiveData.setValue(new b.a(0L, 1, null));
        }
    }

    public final void I() {
        ((MobileOrderRecommendAWState) this._recommendAWState.getValue()).a();
        this.recommendAwEventMutableLiveData.setValue(b.C0069b.INSTANCE);
    }

    public final void J(String alertMessage) {
        R(alertMessage);
        P();
        M();
    }

    public final void K(ArrivalWindowErrorModel params) {
        s1.a(this);
        throw null;
    }

    public final void N() {
        throw null;
    }

    public final void O() {
        throw null;
    }

    public final void P() {
        if (this.navigateToMenu) {
            return;
        }
        s1.a(this);
        throw null;
    }
}
