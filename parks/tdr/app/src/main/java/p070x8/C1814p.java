package p070x8;

import A8.AbstractC0270e;
import Ca.e;
import O7.N;
import T7.f;
import U7.C1939o0;
import com.google.android.gms.maps.model.LatLng;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.coroutines.jvm.internal.l;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p079za.G;
import p079za.s;

/* JADX INFO: renamed from: x8.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BuyTabScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lx8/p;", "", "LT7/f;", "facilityLogic", "Lm8/a;", "recommendGoodsLogic", "Ls8/a;", "tpsUrlLogic", "<init>", "(LT7/f;Lm8/a;Ls8/a;)V", "", "isInPark", "LO7/N;", "parkType", "Lcom/google/android/gms/maps/model/LatLng;", "latLng", "", "displayCount", "Lw8/b;", "d", "(ZLO7/N;Lcom/google/android/gms/maps/model/LatLng;I)Lw8/b;", "requestDisplayCount", "e", "(I)Lw8/b;", "f", "()Lw8/b;", "g", "a", "LT7/f;", "b", "Lm8/a;", "c", "Ls8/a;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1814p {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final f facilityLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final m8.a recommendGoodsLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final s8.a tpsUrlLogic;

    /* JADX INFO: renamed from: x8.p$a */
    /* JADX INFO: compiled from: BuyTabScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BuyTabScreenActionCreator$initializeShops$1", f = "BuyTabScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class a extends l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ boolean k;
        final /* synthetic */ N l;
        final /* synthetic */ C1814p m;
        final /* synthetic */ LatLng n;
        final /* synthetic */ int o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z, N n, C1814p c1814p, LatLng latLng, int i, e<? super a> eVar) {
            super(1, eVar);
            this.k = z;
            this.l = n;
            this.m = c1814p;
            this.n = latLng;
            this.o = i;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return new a(this.k, this.l, this.m, this.n, this.o, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List listK;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            if (!this.k || this.l == null) {
                listK = C1321q.k();
            } else {
                List listL = this.m.facilityLogic.L(this.l);
                LatLng latLng = this.n;
                listK = C1939o0.Q(listL, latLng.a, latLng.b);
            }
            return new AbstractC0270e.Initialized(listK, this.o);
        }
    }

    /* JADX INFO: renamed from: x8.p$b */
    /* JADX INFO: compiled from: BuyTabScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BuyTabScreenActionCreator$loadMoreShops$1", f = "BuyTabScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ int k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i, e<? super b> eVar) {
            super(1, eVar);
            this.k = i;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return new b(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC0270e.DisplayCountUpdated(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.p$c */
    /* JADX INFO: compiled from: BuyTabScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BuyTabScreenActionCreator$requestRecommendGoods$1", f = "BuyTabScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class c extends l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        c(e<? super c> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return C1814p.this.new c(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC0270e.RecommendGoodsRequested(C1814p.this.recommendGoodsLogic.a());
        }
    }

    /* JADX INFO: renamed from: x8.p$d */
    /* JADX INFO: compiled from: BuyTabScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BuyTabScreenActionCreator$requestTpsToken$1", f = "BuyTabScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class d extends l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        d(e<? super d> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return C1814p.this.new d(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC0270e.TpsRequested(C1814p.this.tpsUrlLogic.h().a());
        }
    }

    public C1814p(f facilityLogic, m8.a recommendGoodsLogic, s8.a tpsUrlLogic) {
        C1346t.f(facilityLogic, "facilityLogic");
        C1346t.f(recommendGoodsLogic, "recommendGoodsLogic");
        C1346t.f(tpsUrlLogic, "tpsUrlLogic");
        this.facilityLogic = facilityLogic;
        this.recommendGoodsLogic = recommendGoodsLogic;
        this.tpsUrlLogic = tpsUrlLogic;
    }

    public final ActionCreate d(boolean isInPark, N parkType, LatLng latLng, int displayCount) {
        C1346t.f(latLng, "latLng");
        return new ActionCreate(new a(isInPark, parkType, this, latLng, displayCount, null));
    }

    public final ActionCreate e(int requestDisplayCount) {
        return new ActionCreate(new b(requestDisplayCount, null));
    }

    public final ActionCreate f() {
        return new ActionCreate(new c(null));
    }

    public final ActionCreate g() {
        return new ActionCreate(new d(null));
    }
}
