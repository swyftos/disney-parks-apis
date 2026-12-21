package jp.tokyodisneyresort.portalapp.flux.stores;

import androidx.p013lifecycle.LiveData;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferOption;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p335z8.AbstractC5805l;

/* JADX INFO: compiled from: EntryRequestPreConfirmScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestPreConfirmScreenStore;", "Lv8/h;", "Lv8/d;", "dispatcher", "<init>", "(Lv8/d;)V", "Landroidx/lifecycle/LiveData;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestSeatTypeInfo;", "h", "Landroidx/lifecycle/LiveData;", "E", "()Landroidx/lifecycle/LiveData;", "entryRequestSeatTypeInfo", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferOption;", "i", "F", "selectedOfferOption", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EntryRequestPreConfirmScreenStore extends p283v8.h {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LiveData<EntryRequestSeatTypeInfo> entryRequestSeatTypeInfo;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<EntryRequestOfferOption> selectedOfferOption;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntryRequestPreConfirmScreenStore(p283v8.d dispatcher) {
        super(dispatcher);
        C4448t.f(dispatcher, "dispatcher");
        final p012ab.t<p283v8.a> tVarD = dispatcher.d();
        this.entryRequestSeatTypeInfo = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestPreConfirmScreenStore$special$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestPreConfirmScreenStore$special$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40403a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestPreConfirmScreenStore$special$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestPreConfirmScreenStore$special$$inlined$subscribe$1$2", f = "EntryRequestPreConfirmScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40404j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40405k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40404j = obj;
                        this.f40405k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40403a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40405k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40405k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40404j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40405k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40403a;
                        if (obj instanceof AbstractC5805l.Initialized) {
                            anonymousClass1.f40405k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.Y
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestPreConfirmScreenStore.D((EntryRequestSeatTypeInfo) obj, (AbstractC5805l.Initialized) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD2 = dispatcher.d();
        this.selectedOfferOption = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestPreConfirmScreenStore$special$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestPreConfirmScreenStore$special$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40408a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestPreConfirmScreenStore$special$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestPreConfirmScreenStore$special$$inlined$subscribe$2$2", f = "EntryRequestPreConfirmScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40409j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40410k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40409j = obj;
                        this.f40410k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40408a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40410k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40410k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40409j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40410k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40408a;
                        if (obj instanceof AbstractC5805l.OfferOptionSelected) {
                            anonymousClass1.f40410k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.Z
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestPreConfirmScreenStore.G((EntryRequestOfferOption) obj, (AbstractC5805l.OfferOptionSelected) obj2);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EntryRequestSeatTypeInfo D(EntryRequestSeatTypeInfo entryRequestSeatTypeInfo, AbstractC5805l.Initialized action) {
        C4448t.f(action, "action");
        return action.getEntryRequestSeatTypeInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EntryRequestOfferOption G(EntryRequestOfferOption entryRequestOfferOption, AbstractC5805l.OfferOptionSelected action) {
        C4448t.f(action, "action");
        return action.getOfferOption();
    }

    public final LiveData<EntryRequestSeatTypeInfo> E() {
        return this.entryRequestSeatTypeInfo;
    }

    public final LiveData<EntryRequestOfferOption> F() {
        return this.selectedOfferOption;
    }
}
