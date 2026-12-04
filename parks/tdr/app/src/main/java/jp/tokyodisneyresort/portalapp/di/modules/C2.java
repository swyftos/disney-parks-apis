package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.BuyTabScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.EatTabScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.MainMapStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.OthersTabScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.PlayTabScreenStore;
import kotlin.Metadata;

/* JADX INFO: compiled from: MainMapModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0012\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\"\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b$\u0010\u001dJ\u0017\u0010&\u001a\u00020%2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b&\u0010'J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b-\u0010\u001dJ\u001f\u0010/\u001a\u00020.2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b/\u00100J\u001f\u00104\u001a\u0002032\u0006\u0010\n\u001a\u00020\t2\u0006\u00102\u001a\u000201H\u0007¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u0002072\u0006\u0010)\u001a\u000206H\u0007¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b:\u0010\u001dJ\u001f\u0010<\u001a\u00020;2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020?2\u0006\u0010)\u001a\u00020>H\u0007¢\u0006\u0004\b@\u0010AJ'\u0010G\u001a\u00020F2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020DH\u0007¢\u0006\u0004\bG\u0010HR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010I¨\u0006J"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/C2;", "", "Ljp/tokyodisneyresort/portalapp/ui/main/b;", "mapFragment", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/main/b;)V", "Ljp/tokyodisneyresort/portalapp/flux/stores/MainMapStoreWrapper;", "l", "()Ljp/tokyodisneyresort/portalapp/flux/stores/MainMapStoreWrapper;", "LT7/f;", "facilityLogic", "La8/c;", "clusterItemCreator", "Lg8/f;", "parkLogic", "Lx8/F1;", "j", "(LT7/f;La8/c;Lg8/f;)Lx8/F1;", "mapStoreWrapper", "Lw8/q;", "LD8/w;", "a", "(Ljp/tokyodisneyresort/portalapp/flux/stores/MainMapStoreWrapper;)Lw8/q;", "k", "()Ljp/tokyodisneyresort/portalapp/ui/main/b;", "Lw8/d;", "dispatcher", "Landroidx/lifecycle/I;", "q", "(Lw8/d;)Landroidx/lifecycle/I;", "fragment", "Landroidx/lifecycle/K$b;", "viewModelFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/PlayTabScreenStore;", "p", "(Ljp/tokyodisneyresort/portalapp/ui/main/b;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/PlayTabScreenStore;", "m", "Lx8/l3;", "n", "(LT7/f;)Lx8/l3;", "Lv9/A;", "delegate", "Lv9/q;", "o", "(Lv9/A;)Lv9/q;", "i", "Ljp/tokyodisneyresort/portalapp/flux/stores/EatTabScreenStore;", "h", "(Ljp/tokyodisneyresort/portalapp/ui/main/b;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/EatTabScreenStore;", "Ll8/b;", "recommendFoodsLogic", "Lx8/E;", "f", "(LT7/f;Ll8/b;)Lx8/E;", "Lq9/H;", "Lq9/q;", "g", "(Lq9/H;)Lq9/q;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/BuyTabScreenStore;", "d", "(Ljp/tokyodisneyresort/portalapp/ui/main/b;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/BuyTabScreenStore;", "Lp9/F;", "Lp9/u;", "c", "(Lp9/F;)Lp9/u;", "Lm8/a;", "recommendGoodsLogic", "Ls8/a;", "tpsUrlLogic", "Lx8/p;", "b", "(LT7/f;Lm8/a;Ls8/a;)Lx8/p;", "Ljp/tokyodisneyresort/portalapp/ui/main/b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final jp.tokyodisneyresort.portalapp.ui.main.b mapFragment;

    public C2(jp.tokyodisneyresort.portalapp.ui.main.b bVar) {
        kotlin.jvm.internal.t.f(bVar, "mapFragment");
        this.mapFragment = bVar;
    }

    public final w8.q<D8.w> a(MainMapStoreWrapper mapStoreWrapper) {
        kotlin.jvm.internal.t.f(mapStoreWrapper, "mapStoreWrapper");
        return new w8.q<>(new C8.l(), mapStoreWrapper.a(), new p048q7.a[]{new p057t7.a()});
    }

    public final x8.p b(T7.f facilityLogic, m8.a recommendGoodsLogic, s8.a tpsUrlLogic) {
        kotlin.jvm.internal.t.f(facilityLogic, "facilityLogic");
        kotlin.jvm.internal.t.f(recommendGoodsLogic, "recommendGoodsLogic");
        kotlin.jvm.internal.t.f(tpsUrlLogic, "tpsUrlLogic");
        return new x8.p(facilityLogic, recommendGoodsLogic, tpsUrlLogic);
    }

    public final p9.u c(p9.F delegate) {
        kotlin.jvm.internal.t.f(delegate, "delegate");
        return delegate;
    }

    public final BuyTabScreenStore d(jp.tokyodisneyresort.portalapp.ui.main.b fragment, androidx.lifecycle.K.b viewModelFactory) {
        kotlin.jvm.internal.t.f(fragment, "fragment");
        kotlin.jvm.internal.t.f(viewModelFactory, "viewModelFactory");
        return new androidx.lifecycle.K(fragment, viewModelFactory).a(BuyTabScreenStore.class);
    }

    public final androidx.lifecycle.I e(w8.d dispatcher) {
        kotlin.jvm.internal.t.f(dispatcher, "dispatcher");
        return new BuyTabScreenStore(dispatcher);
    }

    public final x8.E f(T7.f facilityLogic, l8.b recommendFoodsLogic) {
        kotlin.jvm.internal.t.f(facilityLogic, "facilityLogic");
        kotlin.jvm.internal.t.f(recommendFoodsLogic, "recommendFoodsLogic");
        return new x8.E(facilityLogic, recommendFoodsLogic);
    }

    public final q9.q g(q9.H delegate) {
        kotlin.jvm.internal.t.f(delegate, "delegate");
        return delegate;
    }

    public final EatTabScreenStore h(jp.tokyodisneyresort.portalapp.ui.main.b fragment, androidx.lifecycle.K.b viewModelFactory) {
        kotlin.jvm.internal.t.f(fragment, "fragment");
        kotlin.jvm.internal.t.f(viewModelFactory, "viewModelFactory");
        return new androidx.lifecycle.K(fragment, viewModelFactory).a(EatTabScreenStore.class);
    }

    public final androidx.lifecycle.I i(w8.d dispatcher) {
        kotlin.jvm.internal.t.f(dispatcher, "dispatcher");
        return new EatTabScreenStore(dispatcher);
    }

    public final x8.F1 j(T7.f facilityLogic, a8.c clusterItemCreator, g8.f parkLogic) {
        kotlin.jvm.internal.t.f(facilityLogic, "facilityLogic");
        kotlin.jvm.internal.t.f(clusterItemCreator, "clusterItemCreator");
        kotlin.jvm.internal.t.f(parkLogic, "parkLogic");
        return new x8.F1(facilityLogic, clusterItemCreator, parkLogic);
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final jp.tokyodisneyresort.portalapp.ui.main.b getMapFragment() {
        return this.mapFragment;
    }

    public final MainMapStoreWrapper l() {
        return new MainMapStoreWrapper((D8.x) null, 1, (kotlin.jvm.internal.k) null);
    }

    public final androidx.lifecycle.I m(w8.d dispatcher) {
        kotlin.jvm.internal.t.f(dispatcher, "dispatcher");
        return new OthersTabScreenStore(dispatcher);
    }

    public final x8.l3 n(T7.f facilityLogic) {
        kotlin.jvm.internal.t.f(facilityLogic, "facilityLogic");
        return new x8.l3(facilityLogic);
    }

    public final v9.q o(v9.A delegate) {
        kotlin.jvm.internal.t.f(delegate, "delegate");
        return delegate;
    }

    public final PlayTabScreenStore p(jp.tokyodisneyresort.portalapp.ui.main.b fragment, androidx.lifecycle.K.b viewModelFactory) {
        kotlin.jvm.internal.t.f(fragment, "fragment");
        kotlin.jvm.internal.t.f(viewModelFactory, "viewModelFactory");
        return new androidx.lifecycle.K(fragment, viewModelFactory).a(PlayTabScreenStore.class);
    }

    public final androidx.lifecycle.I q(w8.d dispatcher) {
        kotlin.jvm.internal.t.f(dispatcher, "dispatcher");
        return new PlayTabScreenStore(dispatcher);
    }
}
