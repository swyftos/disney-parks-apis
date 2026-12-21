package jp.tokyodisneyresort.portalapp.flux.stores;

import androidx.p013lifecycle.LiveData;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterByCategory;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p335z8.AbstractC5811o;

/* JADX INFO: compiled from: FacilityDetailCommonScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000bR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0013\u0010\u000bR\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\t\u001a\u0004\b\u0017\u0010\u000bR\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\t\u001a\u0004\b\u001b\u0010\u000bR\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\t\u001a\u0004\b\u001f\u0010\u000bR\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020!0\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010\t\u001a\u0004\b#\u0010\u000bR\u001f\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0\u00068\u0006¢\u0006\f\n\u0004\b&\u0010\t\u001a\u0004\b'\u0010\u000bR\u001f\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u00068\u0006¢\u0006\f\n\u0004\b*\u0010\t\u001a\u0004\b+\u0010\u000bR\u001f\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0\u00068\u0006¢\u0006\f\n\u0004\b.\u0010\t\u001a\u0004\b/\u0010\u000b¨\u00061"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailCommonScreenStore;", "Lv8/h;", "Lv8/d;", "dispatcher", "<init>", "(Lv8/d;)V", "Landroidx/lifecycle/LiveData;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "h", "Landroidx/lifecycle/LiveData;", "O", "()Landroidx/lifecycle/LiveData;", "attraction", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "i", "P", "entertainment", "Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "j", "getGreeting", "greeting", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "k", "getRestaurant", "restaurant", "Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "l", "getShop", "shop", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "m", "getServiceSpot", "serviceSpot", "Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;", "n", "getSnapPhoto", "snapPhoto", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassCategory;", "o", "S", "standbyPassCategory", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;", "p", "R", "priorityPassCategory", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "q", "Q", "entryRequestMaster", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FacilityDetailCommonScreenStore extends p283v8.h {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LiveData<AttractionV2> attraction;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Entertainment> entertainment;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Greeting> greeting;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Restaurant> restaurant;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Shop> shop;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final LiveData<ServiceSpot> serviceSpot;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final LiveData<SnapPhoto> snapPhoto;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final LiveData<StandbyPassCategory> standbyPassCategory;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final LiveData<PriorityPassMasterByCategory> priorityPassCategory;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final LiveData<EntryRequestMasterV2> entryRequestMaster;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacilityDetailCommonScreenStore(p283v8.d dispatcher) {
        super(dispatcher);
        C4448t.f(dispatcher, "dispatcher");
        final p012ab.t<p283v8.a> tVarD = dispatcher.d();
        this.attraction = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40749a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$1$2", f = "FacilityDetailCommonScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40750j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40751k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40750j = obj;
                        this.f40751k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40749a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40751k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40751k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40750j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40751k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40749a;
                        if (obj instanceof AbstractC5811o.AttractionGot) {
                            anonymousClass1.f40751k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.B1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return FacilityDetailCommonScreenStore.L((AttractionV2) obj, (AbstractC5811o.AttractionGot) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD2 = dispatcher.d();
        this.entertainment = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40759a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$2$2", f = "FacilityDetailCommonScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40760j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40761k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40760j = obj;
                        this.f40761k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40759a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40761k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40761k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40760j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40761k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40759a;
                        if (obj instanceof AbstractC5811o.EntertainmentGot) {
                            anonymousClass1.f40761k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD2.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.C1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return FacilityDetailCommonScreenStore.M((Entertainment) obj, (AbstractC5811o.EntertainmentGot) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD3 = dispatcher.d();
        this.greeting = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40764a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$3$2", f = "FacilityDetailCommonScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40765j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40766k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40765j = obj;
                        this.f40766k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40764a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40766k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40766k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40765j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40766k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40764a;
                        if (obj instanceof AbstractC5811o.GreetingGot) {
                            anonymousClass1.f40766k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD3.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.D1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return FacilityDetailCommonScreenStore.T((Greeting) obj, (AbstractC5811o.GreetingGot) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD4 = dispatcher.d();
        this.restaurant = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$4

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40769a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$4$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$4$2", f = "FacilityDetailCommonScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40770j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40771k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40770j = obj;
                        this.f40771k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40769a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40771k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40771k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40770j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40771k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40769a;
                        if (obj instanceof AbstractC5811o.RestaurantGot) {
                            anonymousClass1.f40771k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD4.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.E1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return FacilityDetailCommonScreenStore.V((Restaurant) obj, (AbstractC5811o.RestaurantGot) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD5 = dispatcher.d();
        this.shop = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$5

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40774a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$5$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$5$2", f = "FacilityDetailCommonScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40775j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40776k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40775j = obj;
                        this.f40776k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40774a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40776k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40776k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40775j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40776k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40774a;
                        if (obj instanceof AbstractC5811o.ShopGot) {
                            anonymousClass1.f40776k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD5.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.F1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return FacilityDetailCommonScreenStore.X((Shop) obj, (AbstractC5811o.ShopGot) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD6 = dispatcher.d();
        this.serviceSpot = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$6

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$6$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40779a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$6$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$6$2", f = "FacilityDetailCommonScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40780j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40781k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40780j = obj;
                        this.f40781k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40779a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40781k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40781k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40780j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40781k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40779a;
                        if (obj instanceof AbstractC5811o.ServiceSpotGot) {
                            anonymousClass1.f40781k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD6.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.G1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return FacilityDetailCommonScreenStore.W((ServiceSpot) obj, (AbstractC5811o.ServiceSpotGot) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD7 = dispatcher.d();
        this.snapPhoto = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$7

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$7$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40784a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$7$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$7$2", f = "FacilityDetailCommonScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40785j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40786k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40785j = obj;
                        this.f40786k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40784a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40786k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40786k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40785j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40786k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40784a;
                        if (obj instanceof AbstractC5811o.SnapPhotoGot) {
                            anonymousClass1.f40786k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD7.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.H1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return FacilityDetailCommonScreenStore.Y((SnapPhoto) obj, (AbstractC5811o.SnapPhotoGot) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD8 = dispatcher.d();
        this.standbyPassCategory = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$8

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$8$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40789a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$8$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$8$2", f = "FacilityDetailCommonScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40790j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40791k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40790j = obj;
                        this.f40791k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40789a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40791k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40791k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40790j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40791k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40789a;
                        if (obj instanceof AbstractC5811o.StandbyPassCategoryGot) {
                            anonymousClass1.f40791k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD8.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.I1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return FacilityDetailCommonScreenStore.Z((StandbyPassCategory) obj, (AbstractC5811o.StandbyPassCategoryGot) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD9 = dispatcher.d();
        this.priorityPassCategory = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$9

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$9$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40794a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$9$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$9$2", f = "FacilityDetailCommonScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40795j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40796k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40795j = obj;
                        this.f40796k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40794a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40796k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40796k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40795j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40796k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40794a;
                        if (obj instanceof AbstractC5811o.PriorityPassCategoryGot) {
                            anonymousClass1.f40796k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD9.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.J1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return FacilityDetailCommonScreenStore.U((PriorityPassMasterByCategory) obj, (AbstractC5811o.PriorityPassCategoryGot) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD10 = dispatcher.d();
        this.entryRequestMaster = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$10

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$10$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40754a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$10$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore$special$$inlined$subscribe$10$2", f = "FacilityDetailCommonScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40755j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40756k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40755j = obj;
                        this.f40756k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40754a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40756k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40756k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40755j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40756k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40754a;
                        if (obj instanceof AbstractC5811o.EntryRequestMasterGot) {
                            anonymousClass1.f40756k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD10.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.K1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return FacilityDetailCommonScreenStore.N((EntryRequestMasterV2) obj, (AbstractC5811o.EntryRequestMasterGot) obj2);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AttractionV2 L(AttractionV2 attractionV2, AbstractC5811o.AttractionGot action) {
        C4448t.f(action, "action");
        return action.getAttraction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Entertainment M(Entertainment entertainment, AbstractC5811o.EntertainmentGot action) {
        C4448t.f(action, "action");
        return action.getEntertainment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EntryRequestMasterV2 N(EntryRequestMasterV2 entryRequestMasterV2, AbstractC5811o.EntryRequestMasterGot action) {
        C4448t.f(action, "action");
        return action.getEntryRequestMaster();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Greeting T(Greeting greeting, AbstractC5811o.GreetingGot action) {
        C4448t.f(action, "action");
        return action.getGreeting();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PriorityPassMasterByCategory U(PriorityPassMasterByCategory priorityPassMasterByCategory, AbstractC5811o.PriorityPassCategoryGot action) {
        C4448t.f(action, "action");
        return action.getPriorityPassCategory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Restaurant V(Restaurant restaurant, AbstractC5811o.RestaurantGot action) {
        C4448t.f(action, "action");
        return action.getRestaurant();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ServiceSpot W(ServiceSpot serviceSpot, AbstractC5811o.ServiceSpotGot action) {
        C4448t.f(action, "action");
        return action.getServiceSpot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shop X(Shop shop, AbstractC5811o.ShopGot action) {
        C4448t.f(action, "action");
        return action.getShop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SnapPhoto Y(SnapPhoto snapPhoto, AbstractC5811o.SnapPhotoGot action) {
        C4448t.f(action, "action");
        return action.getSnapPhoto();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StandbyPassCategory Z(StandbyPassCategory standbyPassCategory, AbstractC5811o.StandbyPassCategoryGot action) {
        C4448t.f(action, "action");
        return action.getStandbyPassCategory();
    }

    public final LiveData<AttractionV2> O() {
        return this.attraction;
    }

    public final LiveData<Entertainment> P() {
        return this.entertainment;
    }

    public final LiveData<EntryRequestMasterV2> Q() {
        return this.entryRequestMaster;
    }

    public final LiveData<PriorityPassMasterByCategory> R() {
        return this.priorityPassCategory;
    }

    public final LiveData<StandbyPassCategory> S() {
        return this.standbyPassCategory;
    }
}
