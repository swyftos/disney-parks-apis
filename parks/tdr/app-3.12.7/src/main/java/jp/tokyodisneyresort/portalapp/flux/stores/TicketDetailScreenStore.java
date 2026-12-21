package jp.tokyodisneyresort.portalapp.flux.stores;

import D7.GetTicketInfoResponseV7;
import androidx.p013lifecycle.LiveData;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: TicketDetailScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000bR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0013\u0010\u000bR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0016\u0010\u000bR\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\t\u001a\u0004\b\u0018\u0010\u000bR\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\t\u001a\u0004\b\u001c\u0010\u000bR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\t\u001a\u0004\b \u0010\u000b¨\u0006\""}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/TicketDetailScreenStore;", "Lv8/h;", "Lv8/d;", "dispatcher", "<init>", "(Lv8/d;)V", "Landroidx/lifecycle/LiveData;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "h", "Landroidx/lifecycle/LiveData;", "N", "()Landroidx/lifecycle/LiveData;", "selectedTicketGroup", "Lqa/I;", "i", "K", "displayedViewType", "", "j", "S", "isNeededNicknameAnimation", "k", "isNeededActivityClose", "l", "P", "isCanChangeOpenTicketsAbility", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "m", "L", "fastPassEntitlement", "LD7/g;", "n", "M", "getTicketInfo", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TicketDetailScreenStore extends p283v8.h {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LiveData<TicketGroupV3> selectedTicketGroup;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p220qa.I> displayedViewType;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isNeededNicknameAnimation;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isNeededActivityClose;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isCanChangeOpenTicketsAbility;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final LiveData<FastPassEntitlementResponseV6> fastPassEntitlement;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final LiveData<GetTicketInfoResponseV7> getTicketInfo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TicketDetailScreenStore(p283v8.d dispatcher) {
        super(dispatcher);
        C4448t.f(dispatcher, "dispatcher");
        final p012ab.t<p283v8.a> tVarD = dispatcher.d();
        this.selectedTicketGroup = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42681a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$1$2", f = "TicketDetailScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42682j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42683k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42682j = obj;
                        this.f42683k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42681a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42683k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42683k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42682j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42683k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42681a;
                        if (obj instanceof p335z8.d0.TicketGroupSelected) {
                            anonymousClass1.f42683k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.Z8
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return TicketDetailScreenStore.U((TicketGroupV3) obj, (p335z8.d0.TicketGroupSelected) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD2 = dispatcher.d();
        this.displayedViewType = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42686a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$2$2", f = "TicketDetailScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42687j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42688k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42687j = obj;
                        this.f42688k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42686a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42688k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42688k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42687j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42688k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42686a;
                        if (obj instanceof p335z8.d0.ViewTypeDisplayed) {
                            anonymousClass1.f42688k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.a9
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return TicketDetailScreenStore.I((p220qa.I) obj, (p335z8.d0.ViewTypeDisplayed) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD3 = dispatcher.d();
        this.isNeededNicknameAnimation = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42691a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$3$2", f = "TicketDetailScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42692j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42693k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42692j = obj;
                        this.f42693k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42691a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42693k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42693k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42692j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42693k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42691a;
                        if (obj instanceof p335z8.d0.NicknameAnimationNeeded) {
                            anonymousClass1.f42693k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.b9
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(TicketDetailScreenStore.T((Boolean) obj, (p335z8.d0.NicknameAnimationNeeded) obj2));
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD4 = dispatcher.d();
        this.isNeededActivityClose = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$4

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42696a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$4$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$4$2", f = "TicketDetailScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42697j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42698k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42697j = obj;
                        this.f42698k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42696a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42698k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42698k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42697j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42698k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42696a;
                        if (obj instanceof p335z8.d0.ActivityCloseNeeded) {
                            anonymousClass1.f42698k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.c9
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(TicketDetailScreenStore.R((Boolean) obj, (p335z8.d0.ActivityCloseNeeded) obj2));
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD5 = dispatcher.d();
        this.isCanChangeOpenTicketsAbility = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$5

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42701a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$5$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$5$2", f = "TicketDetailScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42702j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42703k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42702j = obj;
                        this.f42703k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42701a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42703k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42703k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42702j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42703k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42701a;
                        if (obj instanceof p335z8.d0.OpenTicketsAbilityCanChanged) {
                            anonymousClass1.f42703k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.d9
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(TicketDetailScreenStore.Q((Boolean) obj, (p335z8.d0.OpenTicketsAbilityCanChanged) obj2));
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD6 = dispatcher.d();
        this.fastPassEntitlement = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$6

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$6$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42706a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$6$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$6$2", f = "TicketDetailScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42707j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42708k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42707j = obj;
                        this.f42708k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42706a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42708k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42708k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42707j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42708k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42706a;
                        if (obj instanceof p335z8.d0.FastPassEntitlementResponseRequested) {
                            anonymousClass1.f42708k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.e9
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return TicketDetailScreenStore.J((FastPassEntitlementResponseV6) obj, (p335z8.d0.FastPassEntitlementResponseRequested) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD7 = dispatcher.d();
        this.getTicketInfo = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$7

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$7$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42711a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$7$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore$special$$inlined$subscribe$7$2", f = "TicketDetailScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42712j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42713k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42712j = obj;
                        this.f42713k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42711a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42713k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42713k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42712j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42713k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42711a;
                        if (obj instanceof p335z8.d0.TicketInfoRequested) {
                            anonymousClass1.f42713k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.f9
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return TicketDetailScreenStore.O((GetTicketInfoResponseV7) obj, (p335z8.d0.TicketInfoRequested) obj2);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p220qa.I I(p220qa.I i10, p335z8.d0.ViewTypeDisplayed action) {
        C4448t.f(action, "action");
        return action.getTicketDetailViewType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FastPassEntitlementResponseV6 J(FastPassEntitlementResponseV6 fastPassEntitlementResponseV6, p335z8.d0.FastPassEntitlementResponseRequested action) {
        C4448t.f(action, "action");
        return action.getFastPassEntitlement();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetTicketInfoResponseV7 O(GetTicketInfoResponseV7 getTicketInfoResponseV7, p335z8.d0.TicketInfoRequested action) {
        C4448t.f(action, "action");
        return action.getGetTicketInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Q(Boolean bool, p335z8.d0.OpenTicketsAbilityCanChanged action) {
        C4448t.f(action, "action");
        return action.getIsCanChangeOpenTicketsAbility();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean R(Boolean bool, p335z8.d0.ActivityCloseNeeded action) {
        C4448t.f(action, "action");
        return action.getIsNeededActivityClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean T(Boolean bool, p335z8.d0.NicknameAnimationNeeded action) {
        C4448t.f(action, "action");
        return action.getIsNeededNicknameAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TicketGroupV3 U(TicketGroupV3 ticketGroupV3, p335z8.d0.TicketGroupSelected action) {
        C4448t.f(action, "action");
        return action.getTicketGroup();
    }

    public final LiveData<p220qa.I> K() {
        return this.displayedViewType;
    }

    public final LiveData<FastPassEntitlementResponseV6> L() {
        return this.fastPassEntitlement;
    }

    public final LiveData<GetTicketInfoResponseV7> M() {
        return this.getTicketInfo;
    }

    public final LiveData<TicketGroupV3> N() {
        return this.selectedTicketGroup;
    }

    public final LiveData<Boolean> P() {
        return this.isCanChangeOpenTicketsAbility;
    }

    public final LiveData<Boolean> S() {
        return this.isNeededNicknameAnimation;
    }
}
