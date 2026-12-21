package jp.tokyodisneyresort.portalapp.flux.stores.timeselect;

import Da.b;
import Ka.l;
import P8.ContentTimeAvailableEntry;
import P8.ContentTimeRangeEntry;
import androidx.p013lifecycle.LiveData;
import jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore;
import jp.tokyodisneyresort.portalapp.utils.I0;
import p012ab.e;
import p012ab.t;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.jvm.internal.C4448t;
import p283v8.a;
import p283v8.d;
import p283v8.h;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: ContentTimeSelectScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenStore;", "Lv8/h;", "Lv8/d;", "dispatcher", "<init>", "(Lv8/d;)V", "Landroidx/lifecycle/LiveData;", "LP8/c;", "h", "Landroidx/lifecycle/LiveData;", "I", "()Landroidx/lifecycle/LiveData;", "selectedContentOffer", "LP8/a;", "i", "H", "contentTimeAvailableEntryRequestInProcess", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContentTimeSelectScreenStore extends h {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LiveData<ContentTimeRangeEntry> selectedContentOffer;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<ContentTimeAvailableEntry> contentTimeAvailableEntryRequestInProcess;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentTimeSelectScreenStore(d dispatcher) {
        super(dispatcher);
        C4448t.f(dispatcher, "dispatcher");
        final I0 i10 = new I0(this);
        final t<a> tVarD = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$selectedContentOffer$lambda$2$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$selectedContentOffer$lambda$2$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ e f43119a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$selectedContentOffer$lambda$2$$inlined$subscribe$1$2$1, reason: invalid class name */
                @f(c = "jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$selectedContentOffer$lambda$2$$inlined$subscribe$1$2", f = "ContentTimeSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f43120j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f43121k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f43120j = obj;
                        this.f43121k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(e eVar) {
                    this.f43119a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f43121k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f43121k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f43120j;
                    Object objF = b.f();
                    int i11 = anonymousClass1.f43121k;
                    if (i11 == 0) {
                        s.b(obj2);
                        e eVar2 = this.f43119a;
                        if (obj instanceof p322y8.a.ContentOfferSelected) {
                            anonymousClass1.f43121k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        s.b(obj2);
                    }
                    return G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == b.f() ? objCollect : G.f62060a;
            }
        }, new l() { // from class: E8.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ContentTimeSelectScreenStore.J(i10, (p322y8.a.ContentOfferSelected) obj);
            }
        });
        final t<a> tVarD2 = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$selectedContentOffer$lambda$2$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$selectedContentOffer$lambda$2$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ e f43124a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$selectedContentOffer$lambda$2$$inlined$subscribe$2$2$1, reason: invalid class name */
                @f(c = "jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$selectedContentOffer$lambda$2$$inlined$subscribe$2$2", f = "ContentTimeSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f43125j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f43126k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f43125j = obj;
                        this.f43126k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(e eVar) {
                    this.f43124a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f43126k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f43126k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f43125j;
                    Object objF = b.f();
                    int i11 = anonymousClass1.f43126k;
                    if (i11 == 0) {
                        s.b(obj2);
                        e eVar2 = this.f43124a;
                        if (obj instanceof y8.a.b) {
                            anonymousClass1.f43126k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        s.b(obj2);
                    }
                    return G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD2.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == b.f() ? objCollect : G.f62060a;
            }
        }, new l() { // from class: E8.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ContentTimeSelectScreenStore.K(i10, (y8.a.b) obj);
            }
        });
        this.selectedContentOffer = i10;
        final I0 i11 = new I0(this);
        final t<a> tVarD3 = dispatcher.d();
        i11.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$contentTimeAvailableEntryRequestInProcess$lambda$5$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$contentTimeAvailableEntryRequestInProcess$lambda$5$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ e f43109a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$contentTimeAvailableEntryRequestInProcess$lambda$5$$inlined$subscribe$1$2$1, reason: invalid class name */
                @f(c = "jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$contentTimeAvailableEntryRequestInProcess$lambda$5$$inlined$subscribe$1$2", f = "ContentTimeSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f43110j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f43111k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f43110j = obj;
                        this.f43111k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(e eVar) {
                    this.f43109a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f43111k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f43111k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f43110j;
                    Object objF = b.f();
                    int i11 = anonymousClass1.f43111k;
                    if (i11 == 0) {
                        s.b(obj2);
                        e eVar2 = this.f43109a;
                        if (obj instanceof p322y8.a.ContentTimeAvailableEntryRequestInProcess) {
                            anonymousClass1.f43111k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        s.b(obj2);
                    }
                    return G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD3.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == b.f() ? objCollect : G.f62060a;
            }
        }, new l() { // from class: E8.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ContentTimeSelectScreenStore.F(i11, (p322y8.a.ContentTimeAvailableEntryRequestInProcess) obj);
            }
        });
        final t<a> tVarD4 = dispatcher.d();
        i11.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$contentTimeAvailableEntryRequestInProcess$lambda$5$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$contentTimeAvailableEntryRequestInProcess$lambda$5$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ e f43114a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$contentTimeAvailableEntryRequestInProcess$lambda$5$$inlined$subscribe$2$2$1, reason: invalid class name */
                @f(c = "jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$contentTimeAvailableEntryRequestInProcess$lambda$5$$inlined$subscribe$2$2", f = "ContentTimeSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f43115j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f43116k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f43115j = obj;
                        this.f43116k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(e eVar) {
                    this.f43114a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f43116k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f43116k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f43115j;
                    Object objF = b.f();
                    int i11 = anonymousClass1.f43116k;
                    if (i11 == 0) {
                        s.b(obj2);
                        e eVar2 = this.f43114a;
                        if (obj instanceof y8.a.d) {
                            anonymousClass1.f43116k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        s.b(obj2);
                    }
                    return G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD4.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == b.f() ? objCollect : G.f62060a;
            }
        }, new l() { // from class: E8.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ContentTimeSelectScreenStore.G(i11, (y8.a.d) obj);
            }
        });
        this.contentTimeAvailableEntryRequestInProcess = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F(I0 i10, p322y8.a.ContentTimeAvailableEntryRequestInProcess it) {
        C4448t.f(it, "it");
        i10.p(it.getTimeEntry());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(I0 i10, y8.a.d it) {
        C4448t.f(it, "it");
        i10.p(null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(I0 i10, p322y8.a.ContentOfferSelected it) {
        C4448t.f(it, "it");
        i10.p(it.getTimeRange());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(I0 i10, y8.a.b it) {
        C4448t.f(it, "it");
        i10.p(null);
        return G.f62060a;
    }

    public final LiveData<ContentTimeAvailableEntry> H() {
        return this.contentTimeAvailableEntryRequestInProcess;
    }

    public final LiveData<ContentTimeRangeEntry> I() {
        return this.selectedContentOffer;
    }
}
