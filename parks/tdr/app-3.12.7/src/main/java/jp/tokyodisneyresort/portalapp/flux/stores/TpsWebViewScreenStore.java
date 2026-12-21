package jp.tokyodisneyresort.portalapp.flux.stores;

import androidx.p013lifecycle.LiveData;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: TpsWebViewScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/TpsWebViewScreenStore;", "Lv8/h;", "Lv8/d;", "dispatcher", "<init>", "(Lv8/d;)V", "Landroidx/lifecycle/LiveData;", "", "h", "Landroidx/lifecycle/LiveData;", "I", "()Landroidx/lifecycle/LiveData;", "url", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TpsWebViewScreenStore extends p283v8.h {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> url;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TpsWebViewScreenStore(p283v8.d dispatcher) {
        super(dispatcher);
        C4448t.f(dispatcher, "dispatcher");
        final jp.tokyodisneyresort.portalapp.utils.I0 i10 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42837a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$1$2", f = "TpsWebViewScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42838j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42839k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42838j = obj;
                        this.f42839k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42837a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42839k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42839k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42838j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42839k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42837a;
                        if (obj instanceof p335z8.g0.TopUrlCreated) {
                            anonymousClass1.f42839k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.J9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewScreenStore.J(i10, (p335z8.g0.TopUrlCreated) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD2 = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42842a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$2$2", f = "TpsWebViewScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42843j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42844k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42843j = obj;
                        this.f42844k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42842a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42844k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42844k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42843j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42844k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42842a;
                        if (obj instanceof p335z8.g0.SearchUrlCreated) {
                            anonymousClass1.f42844k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.K9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewScreenStore.K(i10, (p335z8.g0.SearchUrlCreated) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD3 = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42847a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$3$2", f = "TpsWebViewScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42848j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42849k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42848j = obj;
                        this.f42849k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42847a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42849k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42849k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42848j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42849k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42847a;
                        if (obj instanceof p335z8.g0.BarcodeSearchUrlCreated) {
                            anonymousClass1.f42849k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.L9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewScreenStore.L(i10, (p335z8.g0.BarcodeSearchUrlCreated) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD4 = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$4

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42852a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$4$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$4$2", f = "TpsWebViewScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42853j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42854k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42853j = obj;
                        this.f42854k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42852a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42854k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42854k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42853j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42854k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42852a;
                        if (obj instanceof p335z8.g0.DeepLinkUrlCreated) {
                            anonymousClass1.f42854k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.M9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewScreenStore.M(i10, (p335z8.g0.DeepLinkUrlCreated) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD5 = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$5

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42857a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$5$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$5$2", f = "TpsWebViewScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42858j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42859k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42858j = obj;
                        this.f42859k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42857a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42859k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42859k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42858j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42859k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42857a;
                        if (obj instanceof p335z8.g0.PurchaseHistoryUrlCreated) {
                            anonymousClass1.f42859k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.N9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewScreenStore.N(i10, (p335z8.g0.PurchaseHistoryUrlCreated) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD6 = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$6

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$6$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42862a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$6$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$6$2", f = "TpsWebViewScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42863j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42864k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42863j = obj;
                        this.f42864k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42862a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42864k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42864k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42863j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42864k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42862a;
                        if (obj instanceof p335z8.g0.RecommendGoodsUrlCreated) {
                            anonymousClass1.f42864k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.O9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewScreenStore.O(i10, (p335z8.g0.RecommendGoodsUrlCreated) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD7 = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$7

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$7$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42867a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$7$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$7$2", f = "TpsWebViewScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42868j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42869k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42868j = obj;
                        this.f42869k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42867a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42869k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42869k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42868j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42869k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42867a;
                        if (obj instanceof p335z8.g0.BrazeGoodsUrlCreated) {
                            anonymousClass1.f42869k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.P9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewScreenStore.P(i10, (p335z8.g0.BrazeGoodsUrlCreated) obj);
            }
        });
        this.url = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G J(jp.tokyodisneyresort.portalapp.utils.I0 i10, p335z8.g0.TopUrlCreated it) {
        C4448t.f(it, "it");
        i10.p(it.getUrl());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G K(jp.tokyodisneyresort.portalapp.utils.I0 i10, p335z8.g0.SearchUrlCreated it) {
        C4448t.f(it, "it");
        i10.p(it.getUrl());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G L(jp.tokyodisneyresort.portalapp.utils.I0 i10, p335z8.g0.BarcodeSearchUrlCreated it) {
        C4448t.f(it, "it");
        i10.p(it.getUrl());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G M(jp.tokyodisneyresort.portalapp.utils.I0 i10, p335z8.g0.DeepLinkUrlCreated it) {
        C4448t.f(it, "it");
        i10.p(it.getUrl());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G N(jp.tokyodisneyresort.portalapp.utils.I0 i10, p335z8.g0.PurchaseHistoryUrlCreated it) {
        C4448t.f(it, "it");
        i10.p(it.getUrl());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G O(jp.tokyodisneyresort.portalapp.utils.I0 i10, p335z8.g0.RecommendGoodsUrlCreated it) {
        C4448t.f(it, "it");
        i10.p(it.getUrl());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G P(jp.tokyodisneyresort.portalapp.utils.I0 i10, p335z8.g0.BrazeGoodsUrlCreated it) {
        C4448t.f(it, "it");
        i10.p(it.getUrl());
        return p337za.G.f62060a;
    }

    public final LiveData<String> I() {
        return this.url;
    }
}
