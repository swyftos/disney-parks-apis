package jp.tokyodisneyresort.portalapp.flux.stores;

import androidx.lifecycle.LiveData;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: TpsWebViewScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/TpsWebViewScreenStore;", "Lw8/g;", "Lw8/d;", "dispatcher", "<init>", "(Lw8/d;)V", "Landroidx/lifecycle/LiveData;", "", "h", "Landroidx/lifecycle/LiveData;", "I", "()Landroidx/lifecycle/LiveData;", "url", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class TpsWebViewScreenStore extends p066w8.g {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final LiveData<String> url;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TpsWebViewScreenStore(p066w8.d dispatcher) {
        super(dispatcher);
        C1346t.f(dispatcher, "dispatcher");
        final jp.tokyodisneyresort.portalapp.utils.G0 g0 = new jp.tokyodisneyresort.portalapp.utils.G0(this);
        final p002ab.t<p066w8.a> tVarD = dispatcher.d();
        g0.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$1$2", f = "TpsWebViewScreenStore.kt", l = {50}, m = "emit")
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
                        if (obj instanceof A8.g0.TopUrlCreated) {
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.J9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewScreenStore.J(g0, (A8.g0.TopUrlCreated) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD2 = dispatcher.d();
        g0.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$2$2", f = "TpsWebViewScreenStore.kt", l = {50}, m = "emit")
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
                        if (obj instanceof A8.g0.SearchUrlCreated) {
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.K9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewScreenStore.K(g0, (A8.g0.SearchUrlCreated) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD3 = dispatcher.d();
        g0.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$3$2", f = "TpsWebViewScreenStore.kt", l = {50}, m = "emit")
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
                        if (obj instanceof A8.g0.BarcodeSearchUrlCreated) {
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.L9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewScreenStore.L(g0, (A8.g0.BarcodeSearchUrlCreated) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD4 = dispatcher.d();
        g0.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$4

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$4$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$4$2", f = "TpsWebViewScreenStore.kt", l = {50}, m = "emit")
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
                        if (obj instanceof A8.g0.DeepLinkUrlCreated) {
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.M9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewScreenStore.M(g0, (A8.g0.DeepLinkUrlCreated) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD5 = dispatcher.d();
        g0.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$5

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$5$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$5$2", f = "TpsWebViewScreenStore.kt", l = {50}, m = "emit")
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
                        if (obj instanceof A8.g0.PurchaseHistoryUrlCreated) {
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
                Object objCollect = tVarD5.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.N9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewScreenStore.N(g0, (A8.g0.PurchaseHistoryUrlCreated) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD6 = dispatcher.d();
        g0.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$6

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$6$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$6$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$6$2", f = "TpsWebViewScreenStore.kt", l = {50}, m = "emit")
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
                        if (obj instanceof A8.g0.RecommendGoodsUrlCreated) {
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
                Object objCollect = tVarD6.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.O9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewScreenStore.O(g0, (A8.g0.RecommendGoodsUrlCreated) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD7 = dispatcher.d();
        g0.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$7

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$7$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$7$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore$url$lambda$7$$inlined$subscribe$7$2", f = "TpsWebViewScreenStore.kt", l = {50}, m = "emit")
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
                        if (obj instanceof A8.g0.BrazeGoodsUrlCreated) {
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
                Object objCollect = tVarD7.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.P9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewScreenStore.P(g0, (A8.g0.BrazeGoodsUrlCreated) obj);
            }
        });
        this.url = g0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G J(jp.tokyodisneyresort.portalapp.utils.G0 g0, A8.g0.TopUrlCreated it) {
        C1346t.f(it, "it");
        g0.p(it.getUrl());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G K(jp.tokyodisneyresort.portalapp.utils.G0 g0, A8.g0.SearchUrlCreated it) {
        C1346t.f(it, "it");
        g0.p(it.getUrl());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G L(jp.tokyodisneyresort.portalapp.utils.G0 g0, A8.g0.BarcodeSearchUrlCreated it) {
        C1346t.f(it, "it");
        g0.p(it.getUrl());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G M(jp.tokyodisneyresort.portalapp.utils.G0 g0, A8.g0.DeepLinkUrlCreated it) {
        C1346t.f(it, "it");
        g0.p(it.getUrl());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G N(jp.tokyodisneyresort.portalapp.utils.G0 g0, A8.g0.PurchaseHistoryUrlCreated it) {
        C1346t.f(it, "it");
        g0.p(it.getUrl());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G O(jp.tokyodisneyresort.portalapp.utils.G0 g0, A8.g0.RecommendGoodsUrlCreated it) {
        C1346t.f(it, "it");
        g0.p(it.getUrl());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G P(jp.tokyodisneyresort.portalapp.utils.G0 g0, A8.g0.BrazeGoodsUrlCreated it) {
        C1346t.f(it, "it");
        g0.p(it.getUrl());
        return p079za.G.a;
    }

    public final LiveData<String> I() {
        return this.url;
    }
}
