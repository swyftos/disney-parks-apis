package jp.tokyodisneyresort.portalapp.flux.stores.timeselect;

import Da.b;
import Ka.l;
import Q8.ContentTimeAvailableEntry;
import Q8.ContentTimeRangeEntry;
import androidx.lifecycle.LiveData;
import jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore;
import jp.tokyodisneyresort.portalapp.utils.G0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p002ab.e;
import p002ab.t;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.f;
import p032kotlin.jvm.internal.C1346t;
import p066w8.a;
import p066w8.d;
import p066w8.g;
import p079za.G;
import p079za.s;

/* JADX INFO: compiled from: ContentTimeSelectScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenStore;", "Lw8/g;", "Lw8/d;", "dispatcher", "<init>", "(Lw8/d;)V", "Landroidx/lifecycle/LiveData;", "LQ8/c;", "h", "Landroidx/lifecycle/LiveData;", "I", "()Landroidx/lifecycle/LiveData;", "selectedContentOffer", "LQ8/a;", "i", "H", "contentTimeAvailableEntryRequestInProcess", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class ContentTimeSelectScreenStore extends g {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final LiveData<ContentTimeRangeEntry> selectedContentOffer;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final LiveData<ContentTimeAvailableEntry> contentTimeAvailableEntryRequestInProcess;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentTimeSelectScreenStore(d dispatcher) {
        super(dispatcher);
        C1346t.f(dispatcher, "dispatcher");
        final G0 g0 = new G0(this);
        final t<a> tVarD = dispatcher.d();
        g0.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$selectedContentOffer$lambda$2$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$selectedContentOffer$lambda$2$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements e {
                final /* synthetic */ e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$selectedContentOffer$lambda$2$$inlined$subscribe$1$2$1, reason: invalid class name */
                @f(c = "jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$selectedContentOffer$lambda$2$$inlined$subscribe$1$2", f = "ContentTimeSelectScreenStore.kt", l = {50}, m = "emit")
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

                public AnonymousClass2(e eVar) {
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
                    Object objF = b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        s.b(obj2);
                        e eVar2 = this.a;
                        if (obj instanceof p077z8.a.ContentOfferSelected) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        s.b(obj2);
                    }
                    return G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == b.f() ? objCollect : G.a;
            }
        }, new l() { // from class: F8.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ContentTimeSelectScreenStore.J(g0, (p077z8.a.ContentOfferSelected) obj);
            }
        });
        final t<a> tVarD2 = dispatcher.d();
        g0.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$selectedContentOffer$lambda$2$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$selectedContentOffer$lambda$2$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements e {
                final /* synthetic */ e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$selectedContentOffer$lambda$2$$inlined$subscribe$2$2$1, reason: invalid class name */
                @f(c = "jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$selectedContentOffer$lambda$2$$inlined$subscribe$2$2", f = "ContentTimeSelectScreenStore.kt", l = {50}, m = "emit")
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

                public AnonymousClass2(e eVar) {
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
                    Object objF = b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        s.b(obj2);
                        e eVar2 = this.a;
                        if (obj instanceof z8.a.b) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        s.b(obj2);
                    }
                    return G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD2.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == b.f() ? objCollect : G.a;
            }
        }, new l() { // from class: F8.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ContentTimeSelectScreenStore.K(g0, (z8.a.b) obj);
            }
        });
        this.selectedContentOffer = g0;
        final G0 g1 = new G0(this);
        final t<a> tVarD3 = dispatcher.d();
        g1.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$contentTimeAvailableEntryRequestInProcess$lambda$5$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$contentTimeAvailableEntryRequestInProcess$lambda$5$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements e {
                final /* synthetic */ e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$contentTimeAvailableEntryRequestInProcess$lambda$5$$inlined$subscribe$1$2$1, reason: invalid class name */
                @f(c = "jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$contentTimeAvailableEntryRequestInProcess$lambda$5$$inlined$subscribe$1$2", f = "ContentTimeSelectScreenStore.kt", l = {50}, m = "emit")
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

                public AnonymousClass2(e eVar) {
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
                    Object objF = b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        s.b(obj2);
                        e eVar2 = this.a;
                        if (obj instanceof p077z8.a.ContentTimeAvailableEntryRequestInProcess) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        s.b(obj2);
                    }
                    return G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD3.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == b.f() ? objCollect : G.a;
            }
        }, new l() { // from class: F8.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ContentTimeSelectScreenStore.F(g1, (p077z8.a.ContentTimeAvailableEntryRequestInProcess) obj);
            }
        });
        final t<a> tVarD4 = dispatcher.d();
        g1.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$contentTimeAvailableEntryRequestInProcess$lambda$5$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$contentTimeAvailableEntryRequestInProcess$lambda$5$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements e {
                final /* synthetic */ e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$contentTimeAvailableEntryRequestInProcess$lambda$5$$inlined$subscribe$2$2$1, reason: invalid class name */
                @f(c = "jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore$contentTimeAvailableEntryRequestInProcess$lambda$5$$inlined$subscribe$2$2", f = "ContentTimeSelectScreenStore.kt", l = {50}, m = "emit")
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

                public AnonymousClass2(e eVar) {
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
                    Object objF = b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        s.b(obj2);
                        e eVar2 = this.a;
                        if (obj instanceof z8.a.d) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        s.b(obj2);
                    }
                    return G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD4.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == b.f() ? objCollect : G.a;
            }
        }, new l() { // from class: F8.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ContentTimeSelectScreenStore.G(g1, (z8.a.d) obj);
            }
        });
        this.contentTimeAvailableEntryRequestInProcess = g1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F(G0 g0, p077z8.a.ContentTimeAvailableEntryRequestInProcess it) {
        C1346t.f(it, "it");
        g0.p(it.getTimeEntry());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(G0 g0, z8.a.d it) {
        C1346t.f(it, "it");
        g0.p((Object) null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(G0 g0, p077z8.a.ContentOfferSelected it) {
        C1346t.f(it, "it");
        g0.p(it.getTimeRange());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(G0 g0, z8.a.b it) {
        C1346t.f(it, "it");
        g0.p((Object) null);
        return G.a;
    }

    public final LiveData<ContentTimeAvailableEntry> H() {
        return this.contentTimeAvailableEntryRequestInProcess;
    }

    public final LiveData<ContentTimeRangeEntry> I() {
        return this.selectedContentOffer;
    }
}
