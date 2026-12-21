package jp.tokyodisneyresort.portalapp.flux.stores;

import Y7.LoginSession;
import androidx.p013lifecycle.LiveData;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: Tvc2WebViewScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/Tvc2WebViewScreenStore;", "Lv8/h;", "Lv8/d;", "dispatcher", "<init>", "(Lv8/d;)V", "Landroidx/lifecycle/LiveData;", "LY7/g;", "h", "Landroidx/lifecycle/LiveData;", "D", "()Landroidx/lifecycle/LiveData;", "loginSession", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Tvc2WebViewScreenStore extends p283v8.h {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LiveData<LoginSession> loginSession;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Tvc2WebViewScreenStore(p283v8.d dispatcher) {
        super(dispatcher);
        C4448t.f(dispatcher, "dispatcher");
        final jp.tokyodisneyresort.portalapp.utils.I0 i10 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.Tvc2WebViewScreenStore$loginSession$lambda$2$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.Tvc2WebViewScreenStore$loginSession$lambda$2$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42873a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.Tvc2WebViewScreenStore$loginSession$lambda$2$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.Tvc2WebViewScreenStore$loginSession$lambda$2$$inlined$subscribe$1$2", f = "Tvc2WebViewScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42874j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42875k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42874j = obj;
                        this.f42875k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42873a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42875k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42875k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42874j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42875k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42873a;
                        if (obj instanceof p335z8.h0.LoginSessionGot) {
                            anonymousClass1.f42875k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.Q9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Tvc2WebViewScreenStore.E(i10, (p335z8.h0.LoginSessionGot) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD2 = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.Tvc2WebViewScreenStore$loginSession$lambda$2$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.Tvc2WebViewScreenStore$loginSession$lambda$2$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42878a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.Tvc2WebViewScreenStore$loginSession$lambda$2$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.Tvc2WebViewScreenStore$loginSession$lambda$2$$inlined$subscribe$2$2", f = "Tvc2WebViewScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42879j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42880k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42879j = obj;
                        this.f42880k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42878a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42880k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42880k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42879j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42880k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42878a;
                        if (obj instanceof z8.h0.a) {
                            anonymousClass1.f42880k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.R9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Tvc2WebViewScreenStore.F(i10, (z8.h0.a) obj);
            }
        });
        this.loginSession = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G E(jp.tokyodisneyresort.portalapp.utils.I0 i10, p335z8.h0.LoginSessionGot it) {
        C4448t.f(it, "it");
        i10.p(it.getLoginSession());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G F(jp.tokyodisneyresort.portalapp.utils.I0 i10, z8.h0.a it) {
        C4448t.f(it, "it");
        i10.p(null);
        return p337za.G.f62060a;
    }

    public final LiveData<LoginSession> D() {
        return this.loginSession;
    }
}
