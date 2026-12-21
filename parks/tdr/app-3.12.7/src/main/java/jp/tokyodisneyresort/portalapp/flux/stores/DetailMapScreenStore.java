package jp.tokyodisneyresort.portalapp.flux.stores;

import androidx.p013lifecycle.LiveData;
import java.util.List;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p335z8.AbstractC5800g;

/* JADX INFO: compiled from: DetailMapScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R#\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\fR\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\n\u001a\u0004\b\u0013\u0010\fR\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\n\u001a\u0004\b\u0017\u0010\f¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/DetailMapScreenStore;", "Lv8/h;", "Lv8/d;", "dispatcher", "<init>", "(Lv8/d;)V", "Landroidx/lifecycle/LiveData;", "", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "h", "Landroidx/lifecycle/LiveData;", "K", "()Landroidx/lifecycle/LiveData;", "clusterItem", "", "i", "M", "title", "j", "L", "selectedItem", "", "k", "N", "isMapReadied", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DetailMapScreenStore extends p283v8.h {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<TdrClusterItem>> clusterItem;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> title;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final LiveData<TdrClusterItem> selectedItem;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isMapReadied;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailMapScreenStore(p283v8.d dispatcher) {
        super(dispatcher);
        C4448t.f(dispatcher, "dispatcher");
        final jp.tokyodisneyresort.portalapp.utils.I0 i10 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$clusterItem$lambda$2$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$clusterItem$lambda$2$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40258a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$clusterItem$lambda$2$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$clusterItem$lambda$2$$inlined$subscribe$1$2", f = "DetailMapScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40259j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40260k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40259j = obj;
                        this.f40260k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40258a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40260k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40260k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40259j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40260k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40258a;
                        if (obj instanceof AbstractC5800g.FacilityLoaded) {
                            anonymousClass1.f40260k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailMapScreenStore.I(i10, (AbstractC5800g.FacilityLoaded) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD2 = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$clusterItem$lambda$2$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$clusterItem$lambda$2$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40263a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$clusterItem$lambda$2$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$clusterItem$lambda$2$$inlined$subscribe$2$2", f = "DetailMapScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40264j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40265k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40264j = obj;
                        this.f40265k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40263a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40265k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40265k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40264j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40265k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40263a;
                        if (obj instanceof AbstractC5800g.TpsRecommendFoodsFacilitiesLoaded) {
                            anonymousClass1.f40265k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailMapScreenStore.J(i10, (AbstractC5800g.TpsRecommendFoodsFacilitiesLoaded) obj);
            }
        });
        this.clusterItem = i10;
        final jp.tokyodisneyresort.portalapp.utils.I0 i11 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD3 = dispatcher.d();
        i11.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$title$lambda$5$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$title$lambda$5$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40283a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$title$lambda$5$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$title$lambda$5$$inlined$subscribe$1$2", f = "DetailMapScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40284j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40285k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40284j = obj;
                        this.f40285k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40283a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40285k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40285k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40284j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40285k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40283a;
                        if (obj instanceof AbstractC5800g.FacilityLoaded) {
                            anonymousClass1.f40285k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailMapScreenStore.R(i11, (AbstractC5800g.FacilityLoaded) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD4 = dispatcher.d();
        i11.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$title$lambda$5$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$title$lambda$5$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40288a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$title$lambda$5$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$title$lambda$5$$inlined$subscribe$2$2", f = "DetailMapScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40289j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40290k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40289j = obj;
                        this.f40290k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40288a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40290k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40290k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40289j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40290k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40288a;
                        if (obj instanceof AbstractC5800g.TpsRecommendFoodsFacilitiesLoaded) {
                            anonymousClass1.f40290k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailMapScreenStore.S(i11, (AbstractC5800g.TpsRecommendFoodsFacilitiesLoaded) obj);
            }
        });
        this.title = i11;
        final jp.tokyodisneyresort.portalapp.utils.I0 i12 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD5 = dispatcher.d();
        i12.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$selectedItem$lambda$8$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$selectedItem$lambda$8$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40268a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$selectedItem$lambda$8$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$selectedItem$lambda$8$$inlined$subscribe$1$2", f = "DetailMapScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40269j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40270k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40269j = obj;
                        this.f40270k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40268a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40270k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40270k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40269j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40270k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40268a;
                        if (obj instanceof AbstractC5800g.TpsRecommendFoodsFacilitiesLoaded) {
                            anonymousClass1.f40270k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailMapScreenStore.P(i12, (AbstractC5800g.TpsRecommendFoodsFacilitiesLoaded) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD6 = dispatcher.d();
        i12.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$selectedItem$lambda$8$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$selectedItem$lambda$8$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40273a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$selectedItem$lambda$8$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$selectedItem$lambda$8$$inlined$subscribe$2$2", f = "DetailMapScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40274j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40275k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40274j = obj;
                        this.f40275k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40273a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40275k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40275k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40274j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40275k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40273a;
                        if (obj instanceof AbstractC5800g.ItemSelected) {
                            anonymousClass1.f40275k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailMapScreenStore.Q(i12, (AbstractC5800g.ItemSelected) obj);
            }
        });
        this.selectedItem = i12;
        final p012ab.t<p283v8.a> tVarD7 = dispatcher.d();
        this.isMapReadied = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$special$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$special$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40278a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$special$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore$special$$inlined$subscribe$1$2", f = "DetailMapScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40279j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40280k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40279j = obj;
                        this.f40280k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40278a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40280k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40280k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40279j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40280k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40278a;
                        if (obj instanceof AbstractC5800g.MapReadied) {
                            anonymousClass1.f40280k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.C
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(DetailMapScreenStore.O((Boolean) obj, (AbstractC5800g.MapReadied) obj2));
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G I(jp.tokyodisneyresort.portalapp.utils.I0 i10, AbstractC5800g.FacilityLoaded it) {
        C4448t.f(it, "it");
        i10.p(it.a());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G J(jp.tokyodisneyresort.portalapp.utils.I0 i10, AbstractC5800g.TpsRecommendFoodsFacilitiesLoaded it) {
        C4448t.f(it, "it");
        i10.p(it.a());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean O(Boolean bool, AbstractC5800g.MapReadied action) {
        C4448t.f(action, "action");
        return action.getIsMapReadied();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G P(jp.tokyodisneyresort.portalapp.utils.I0 i10, AbstractC5800g.TpsRecommendFoodsFacilitiesLoaded it) {
        C4448t.f(it, "it");
        i10.p(it.getSelectedItem());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G Q(jp.tokyodisneyresort.portalapp.utils.I0 i10, AbstractC5800g.ItemSelected it) {
        C4448t.f(it, "it");
        i10.p(it.getSelectedItem());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G R(jp.tokyodisneyresort.portalapp.utils.I0 i10, AbstractC5800g.FacilityLoaded it) {
        C4448t.f(it, "it");
        i10.p(it.getTitle());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G S(jp.tokyodisneyresort.portalapp.utils.I0 i10, AbstractC5800g.TpsRecommendFoodsFacilitiesLoaded it) {
        C4448t.f(it, "it");
        i10.p(it.getTitle());
        return p337za.G.f62060a;
    }

    public final LiveData<List<TdrClusterItem>> K() {
        return this.clusterItem;
    }

    public final LiveData<TdrClusterItem> L() {
        return this.selectedItem;
    }

    public final LiveData<String> M() {
        return this.title;
    }

    public final LiveData<Boolean> N() {
        return this.isMapReadied;
    }
}
