package jp.tokyodisneyresort.portalapp.di.modules;

import C8.MainMapScreen;
import jp.tokyodisneyresort.portalapp.flux.stores.BuyTabScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.EatTabScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.MainMapStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.OthersTabScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.PlayTabScreenStore;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p296w8.C5569p;

/* JADX INFO: compiled from: MainMapModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0012\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\"\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b$\u0010\u001dJ\u0017\u0010&\u001a\u00020%2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b&\u0010'J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b-\u0010\u001dJ\u001f\u0010/\u001a\u00020.2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b/\u00100J\u001f\u00104\u001a\u0002032\u0006\u0010\n\u001a\u00020\t2\u0006\u00102\u001a\u000201H\u0007¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u0002072\u0006\u0010)\u001a\u000206H\u0007¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b:\u0010\u001dJ\u001f\u0010<\u001a\u00020;2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020?2\u0006\u0010)\u001a\u00020>H\u0007¢\u0006\u0004\b@\u0010AJ'\u0010G\u001a\u00020F2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020DH\u0007¢\u0006\u0004\bG\u0010HR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010I¨\u0006J"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/E2;", "", "Ljp/tokyodisneyresort/portalapp/ui/main/b;", "mapFragment", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/main/b;)V", "Ljp/tokyodisneyresort/portalapp/flux/stores/MainMapStoreWrapper;", "l", "()Ljp/tokyodisneyresort/portalapp/flux/stores/MainMapStoreWrapper;", "LQ7/f;", "facilityLogic", "LZ7/c;", "clusterItemCreator", "Lf8/f;", "parkLogic", "Lw8/K1;", "j", "(LQ7/f;LZ7/c;Lf8/f;)Lw8/K1;", "mapStoreWrapper", "Lv8/r;", "LC8/w;", "a", "(Ljp/tokyodisneyresort/portalapp/flux/stores/MainMapStoreWrapper;)Lv8/r;", "k", "()Ljp/tokyodisneyresort/portalapp/ui/main/b;", "Lv8/d;", "dispatcher", "Landroidx/lifecycle/I;", "q", "(Lv8/d;)Landroidx/lifecycle/I;", "fragment", "Landroidx/lifecycle/K$b;", "viewModelFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/PlayTabScreenStore;", "p", "(Ljp/tokyodisneyresort/portalapp/ui/main/b;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/PlayTabScreenStore;", "m", "Lw8/L3;", "n", "(LQ7/f;)Lw8/L3;", "Lu9/A;", "delegate", "Lu9/q;", "o", "(Lu9/A;)Lu9/q;", "i", "Ljp/tokyodisneyresort/portalapp/flux/stores/EatTabScreenStore;", "h", "(Ljp/tokyodisneyresort/portalapp/ui/main/b;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/EatTabScreenStore;", "Lk8/b;", "recommendFoodsLogic", "Lw8/E;", "f", "(LQ7/f;Lk8/b;)Lw8/E;", "Lp9/H;", "Lp9/q;", "g", "(Lp9/H;)Lp9/q;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/BuyTabScreenStore;", "d", "(Ljp/tokyodisneyresort/portalapp/ui/main/b;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/BuyTabScreenStore;", "Lo9/F;", "Lo9/u;", "c", "(Lo9/F;)Lo9/u;", "Ll8/a;", "recommendGoodsLogic", "Ls8/a;", "tpsUrlLogic", "Lw8/p;", "b", "(LQ7/f;Ll8/a;Ls8/a;)Lw8/p;", "Ljp/tokyodisneyresort/portalapp/ui/main/b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class E2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final jp.tokyodisneyresort.portalapp.ui.main.b mapFragment;

    public E2(jp.tokyodisneyresort.portalapp.ui.main.b mapFragment) {
        C4448t.f(mapFragment, "mapFragment");
        this.mapFragment = mapFragment;
    }

    public final p283v8.r<MainMapScreen> a(MainMapStoreWrapper mapStoreWrapper) {
        C4448t.f(mapStoreWrapper, "mapStoreWrapper");
        return new p283v8.r<>(new B8.l(), mapStoreWrapper.getStore(), new p204p7.a());
    }

    public final C5569p b(Q7.f facilityLogic, p154l8.a recommendGoodsLogic, p244s8.a tpsUrlLogic) {
        C4448t.f(facilityLogic, "facilityLogic");
        C4448t.f(recommendGoodsLogic, "recommendGoodsLogic");
        C4448t.f(tpsUrlLogic, "tpsUrlLogic");
        return new C5569p(facilityLogic, recommendGoodsLogic, tpsUrlLogic);
    }

    public final p193o9.u c(p193o9.F delegate) {
        C4448t.f(delegate, "delegate");
        return delegate;
    }

    public final BuyTabScreenStore d(jp.tokyodisneyresort.portalapp.ui.main.b fragment, androidx.lifecycle.K.b viewModelFactory) {
        C4448t.f(fragment, "fragment");
        C4448t.f(viewModelFactory, "viewModelFactory");
        return (BuyTabScreenStore) new androidx.p013lifecycle.K(fragment, viewModelFactory).a(BuyTabScreenStore.class);
    }

    public final androidx.p013lifecycle.I e(p283v8.d dispatcher) {
        C4448t.f(dispatcher, "dispatcher");
        return new BuyTabScreenStore(dispatcher);
    }

    public final p296w8.E f(Q7.f facilityLogic, p140k8.b recommendFoodsLogic) {
        C4448t.f(facilityLogic, "facilityLogic");
        C4448t.f(recommendFoodsLogic, "recommendFoodsLogic");
        return new p296w8.E(facilityLogic, recommendFoodsLogic);
    }

    public final p206p9.q g(p206p9.H delegate) {
        C4448t.f(delegate, "delegate");
        return delegate;
    }

    public final EatTabScreenStore h(jp.tokyodisneyresort.portalapp.ui.main.b fragment, androidx.lifecycle.K.b viewModelFactory) {
        C4448t.f(fragment, "fragment");
        C4448t.f(viewModelFactory, "viewModelFactory");
        return (EatTabScreenStore) new androidx.p013lifecycle.K(fragment, viewModelFactory).a(EatTabScreenStore.class);
    }

    public final androidx.p013lifecycle.I i(p283v8.d dispatcher) {
        C4448t.f(dispatcher, "dispatcher");
        return new EatTabScreenStore(dispatcher);
    }

    public final p296w8.K1 j(Q7.f facilityLogic, Z7.c clusterItemCreator, p075f8.f parkLogic) {
        C4448t.f(facilityLogic, "facilityLogic");
        C4448t.f(clusterItemCreator, "clusterItemCreator");
        C4448t.f(parkLogic, "parkLogic");
        return new p296w8.K1(facilityLogic, clusterItemCreator, parkLogic);
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final jp.tokyodisneyresort.portalapp.ui.main.b getMapFragment() {
        return this.mapFragment;
    }

    public final MainMapStoreWrapper l() {
        return new MainMapStoreWrapper(null, 1, null);
    }

    public final androidx.p013lifecycle.I m(p283v8.d dispatcher) {
        C4448t.f(dispatcher, "dispatcher");
        return new OthersTabScreenStore(dispatcher);
    }

    public final p296w8.L3 n(Q7.f facilityLogic) {
        C4448t.f(facilityLogic, "facilityLogic");
        return new p296w8.L3(facilityLogic);
    }

    public final p271u9.q o(p271u9.A delegate) {
        C4448t.f(delegate, "delegate");
        return delegate;
    }

    public final PlayTabScreenStore p(jp.tokyodisneyresort.portalapp.ui.main.b fragment, androidx.lifecycle.K.b viewModelFactory) {
        C4448t.f(fragment, "fragment");
        C4448t.f(viewModelFactory, "viewModelFactory");
        return (PlayTabScreenStore) new androidx.p013lifecycle.K(fragment, viewModelFactory).a(PlayTabScreenStore.class);
    }

    public final androidx.p013lifecycle.I q(p283v8.d dispatcher) {
        C4448t.f(dispatcher, "dispatcher");
        return new PlayTabScreenStore(dispatcher);
    }
}
