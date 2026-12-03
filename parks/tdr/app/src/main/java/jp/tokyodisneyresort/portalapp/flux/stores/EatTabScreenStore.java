package jp.tokyodisneyresort.portalapp.flux.stores;

import A8.AbstractC0274i;
import androidx.lifecycle.LiveData;
import com.google.android.gms.maps.model.LatLng;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: EatTabScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R#\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR#\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\fR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\n\u001a\u0004\b\u0014\u0010\f¨\u0006\u0016"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/EatTabScreenStore;", "Lw8/g;", "Lw8/d;", "dispatcher", "<init>", "(Lw8/d;)V", "Landroidx/lifecycle/LiveData;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "h", "Landroidx/lifecycle/LiveData;", "H", "()Landroidx/lifecycle/LiveData;", "restaurants", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;", "i", "G", "recommendFoodsInfoList", "Lcom/google/android/gms/maps/model/LatLng;", "j", "F", "latLngForRecommendFoods", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class EatTabScreenStore extends p066w8.g {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final LiveData<List<Restaurant>> restaurants;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final LiveData<List<RecommendFoodsInfo>> recommendFoodsInfoList;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final LiveData<LatLng> latLngForRecommendFoods;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EatTabScreenStore(p066w8.d dispatcher) {
        super(dispatcher);
        C1346t.f(dispatcher, "dispatcher");
        final jp.tokyodisneyresort.portalapp.utils.G0 g0 = new jp.tokyodisneyresort.portalapp.utils.G0(this);
        final p002ab.t<p066w8.a> tVarD = dispatcher.d();
        g0.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EatTabScreenStore$restaurants$lambda$2$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EatTabScreenStore$restaurants$lambda$2$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EatTabScreenStore$restaurants$lambda$2$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EatTabScreenStore$restaurants$lambda$2$$inlined$subscribe$1$2", f = "EatTabScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0274i.SortedRestaurantsLoaded) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EatTabScreenStore.K(g0, (AbstractC0274i.SortedRestaurantsLoaded) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD2 = dispatcher.d();
        g0.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EatTabScreenStore$restaurants$lambda$2$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EatTabScreenStore$restaurants$lambda$2$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EatTabScreenStore$restaurants$lambda$2$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EatTabScreenStore$restaurants$lambda$2$$inlined$subscribe$2$2", f = "EatTabScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0274i.b) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD2.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.E
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EatTabScreenStore.L(g0, (AbstractC0274i.b) obj);
            }
        });
        this.restaurants = g0;
        final p002ab.t<p066w8.a> tVarD3 = dispatcher.d();
        this.recommendFoodsInfoList = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EatTabScreenStore$special$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EatTabScreenStore$special$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EatTabScreenStore$special$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EatTabScreenStore$special$$inlined$subscribe$1$2", f = "EatTabScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0274i.RecommendFoodsGot) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD3.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.F
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EatTabScreenStore.J((List) obj, (AbstractC0274i.RecommendFoodsGot) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD4 = dispatcher.d();
        this.latLngForRecommendFoods = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EatTabScreenStore$special$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EatTabScreenStore$special$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EatTabScreenStore$special$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EatTabScreenStore$special$$inlined$subscribe$2$2", f = "EatTabScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0274i.SortedRestaurantsLoaded) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD4.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.G
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EatTabScreenStore.I((LatLng) obj, (AbstractC0274i.SortedRestaurantsLoaded) obj2);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LatLng I(LatLng latLng, AbstractC0274i.SortedRestaurantsLoaded action) {
        C1346t.f(action, "action");
        return action.getLatLng();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List J(List list, AbstractC0274i.RecommendFoodsGot action) {
        C1346t.f(action, "action");
        return action.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G K(jp.tokyodisneyresort.portalapp.utils.G0 g0, AbstractC0274i.SortedRestaurantsLoaded it) {
        C1346t.f(it, "it");
        g0.p(it.b());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G L(jp.tokyodisneyresort.portalapp.utils.G0 g0, AbstractC0274i.b it) {
        C1346t.f(it, "it");
        g0.p((Object) null);
        return p079za.G.a;
    }

    public final LiveData<LatLng> F() {
        return this.latLngForRecommendFoods;
    }

    public final LiveData<List<RecommendFoodsInfo>> G() {
        return this.recommendFoodsInfoList;
    }

    public final LiveData<List<Restaurant>> H() {
        return this.restaurants;
    }
}
