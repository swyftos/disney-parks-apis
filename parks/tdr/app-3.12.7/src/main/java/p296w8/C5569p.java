package p296w8;

import Ca.e;
import L7.N;
import Q7.f;
import com.google.android.gms.maps.model.LatLng;
import java.io.IOException;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p283v8.ActionCreate;
import p311xa.C5738p0;
import p335z8.AbstractC5798e;
import p337za.G;
import p337za.s;

/* JADX INFO: renamed from: w8.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BuyTabScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lw8/p;", "", "LQ7/f;", "facilityLogic", "Ll8/a;", "recommendGoodsLogic", "Ls8/a;", "tpsUrlLogic", "<init>", "(LQ7/f;Ll8/a;Ls8/a;)V", "", "isInPark", "LL7/N;", "parkType", "Lcom/google/android/gms/maps/model/LatLng;", "latLng", "", "displayCount", "Lv8/b;", "d", "(ZLL7/N;Lcom/google/android/gms/maps/model/LatLng;I)Lv8/b;", "requestDisplayCount", "e", "(I)Lv8/b;", "f", "()Lv8/b;", "g", "a", "LQ7/f;", "b", "Ll8/a;", "c", "Ls8/a;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5569p {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f facilityLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p154l8.a recommendGoodsLogic;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p244s8.a tpsUrlLogic;

    /* JADX INFO: renamed from: w8.p$a */
    /* JADX INFO: compiled from: BuyTabScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BuyTabScreenActionCreator$initializeShops$1", f = "BuyTabScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class a extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59521j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f59522k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ N f59523l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ C5569p f59524m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ LatLng f59525n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ int f59526o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z10, N n10, C5569p c5569p, LatLng latLng, int i10, e<? super a> eVar) {
            super(1, eVar);
            this.f59522k = z10;
            this.f59523l = n10;
            this.f59524m = c5569p;
            this.f59525n = latLng;
            this.f59526o = i10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return new a(this.f59522k, this.f59523l, this.f59524m, this.f59525n, this.f59526o, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            List listK;
            Da.b.f();
            if (this.f59521j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            if (!this.f59522k || this.f59523l == null) {
                listK = C4423q.k();
            } else {
                List<Shop> listN = this.f59524m.facilityLogic.N(this.f59523l);
                LatLng latLng = this.f59525n;
                listK = C5738p0.Q(listN, latLng.f29389a, latLng.f29390b);
            }
            return new AbstractC5798e.Initialized(listK, this.f59526o);
        }
    }

    /* JADX INFO: renamed from: w8.p$b */
    /* JADX INFO: compiled from: BuyTabScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BuyTabScreenActionCreator$loadMoreShops$1", f = "BuyTabScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class b extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59527j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ int f59528k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i10, e<? super b> eVar) {
            super(1, eVar);
            this.f59528k = i10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return new b(this.f59528k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59527j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC5798e.DisplayCountUpdated(this.f59528k);
        }
    }

    /* JADX INFO: renamed from: w8.p$c */
    /* JADX INFO: compiled from: BuyTabScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BuyTabScreenActionCreator$requestRecommendGoods$1", f = "BuyTabScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class c extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59529j;

        c(e<? super c> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return C5569p.this.new c(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59529j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC5798e.RecommendGoodsRequested(C5569p.this.recommendGoodsLogic.a());
        }
    }

    /* JADX INFO: renamed from: w8.p$d */
    /* JADX INFO: compiled from: BuyTabScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BuyTabScreenActionCreator$requestTpsToken$1", f = "BuyTabScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class d extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59531j;

        d(e<? super d> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return C5569p.this.new d(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59531j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC5798e.TpsRequested(C5569p.this.tpsUrlLogic.h().getToken());
        }
    }

    public C5569p(f facilityLogic, p154l8.a recommendGoodsLogic, p244s8.a tpsUrlLogic) {
        C4448t.f(facilityLogic, "facilityLogic");
        C4448t.f(recommendGoodsLogic, "recommendGoodsLogic");
        C4448t.f(tpsUrlLogic, "tpsUrlLogic");
        this.facilityLogic = facilityLogic;
        this.recommendGoodsLogic = recommendGoodsLogic;
        this.tpsUrlLogic = tpsUrlLogic;
    }

    public final ActionCreate d(boolean isInPark, N parkType, LatLng latLng, int displayCount) {
        C4448t.f(latLng, "latLng");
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
