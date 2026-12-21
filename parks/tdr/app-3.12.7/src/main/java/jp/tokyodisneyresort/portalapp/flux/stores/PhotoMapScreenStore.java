package jp.tokyodisneyresort.portalapp.flux.stores;

import androidx.p013lifecycle.LiveData;
import java.util.List;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import p077fa.PhotoMapTdrClusterItem;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: PhotoMapScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000bR\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0013\u0010\u000bR#\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\t\u001a\u0004\b\u0018\u0010\u000bR#\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\t\u001a\u0004\b\u001b\u0010\u000bR\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\t\u001a\u0004\b\u001f\u0010\u000bR\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020!0\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010\t\u001a\u0004\b#\u0010\u000bR+\u0010*\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'\u0018\u00010%0\u00068\u0006¢\u0006\f\n\u0004\b(\u0010\t\u001a\u0004\b)\u0010\u000b¨\u0006+"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;", "Lv8/h;", "Lv8/d;", "dispatcher", "<init>", "(Lv8/d;)V", "Landroidx/lifecycle/LiveData;", "Lfa/o;", "h", "Landroidx/lifecycle/LiveData;", "P", "()Landroidx/lifecycle/LiveData;", "photoMapTdrClusterItem", "Ln9/O1;", "i", "N", "mapMode", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "j", "M", "clusterItem", "", "LM7/a;", "k", "L", "allSnapPhotoFacilities", "l", "R", "snapPhotoListData", "LL7/N;", "m", "O", "parkType", "Lsa/g;", "n", "S", "sortType", "Lza/q;", "", "", "o", "Q", "scrollRestoreData", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhotoMapScreenStore extends p283v8.h {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LiveData<PhotoMapTdrClusterItem> photoMapTdrClusterItem;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p180n9.O1> mapMode;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final LiveData<TdrClusterItem> clusterItem;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<M7.a>> allSnapPhotoFacilities;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<M7.a>> snapPhotoListData;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final LiveData<L7.N> parkType;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p246sa.g> sortType;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p337za.q<Integer, Boolean>> scrollRestoreData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoMapScreenStore(p283v8.d dispatcher) {
        super(dispatcher);
        C4448t.f(dispatcher, "dispatcher");
        final p012ab.t<p283v8.a> tVarD = dispatcher.d();
        this.photoMapTdrClusterItem = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41423a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$1$2", f = "PhotoMapScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41424j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41425k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41424j = obj;
                        this.f41425k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41423a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41425k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41425k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41424j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41425k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41423a;
                        if (obj instanceof p335z8.T.SnapPhotoTdrClusterItemsGot) {
                            anonymousClass1.f41425k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.E3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoMapScreenStore.V((PhotoMapTdrClusterItem) obj, (p335z8.T.SnapPhotoTdrClusterItemsGot) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD2 = dispatcher.d();
        this.mapMode = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41428a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$2$2", f = "PhotoMapScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41429j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41430k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41429j = obj;
                        this.f41430k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41428a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41430k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41430k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41429j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41430k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41428a;
                        if (obj instanceof p335z8.T.MapModeChanged) {
                            anonymousClass1.f41430k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.F3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoMapScreenStore.T((p180n9.O1) obj, (p335z8.T.MapModeChanged) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD3 = dispatcher.d();
        this.clusterItem = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41433a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$3$2", f = "PhotoMapScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41434j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41435k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41434j = obj;
                        this.f41435k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41433a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41435k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41435k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41434j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41435k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41433a;
                        if (obj instanceof p335z8.T.ClusterItemSelected) {
                            anonymousClass1.f41435k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.G3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoMapScreenStore.K((TdrClusterItem) obj, (p335z8.T.ClusterItemSelected) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD4 = dispatcher.d();
        this.allSnapPhotoFacilities = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$4

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41438a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$4$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$4$2", f = "PhotoMapScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41439j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41440k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41439j = obj;
                        this.f41440k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41438a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41440k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41440k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41439j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41440k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41438a;
                        if (obj instanceof p335z8.T.AllSnapPhotoFacilitiesGot) {
                            anonymousClass1.f41440k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.H3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoMapScreenStore.J((List) obj, (p335z8.T.AllSnapPhotoFacilitiesGot) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD5 = dispatcher.d();
        this.snapPhotoListData = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$5

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41443a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$5$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$5$2", f = "PhotoMapScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41444j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41445k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41444j = obj;
                        this.f41445k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41443a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41445k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41445k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41444j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41445k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41443a;
                        if (obj instanceof p335z8.T.SnapPhotoListDataGot) {
                            anonymousClass1.f41445k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.I3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoMapScreenStore.X((List) obj, (p335z8.T.SnapPhotoListDataGot) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD6 = dispatcher.d();
        this.parkType = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$6

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$6$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41448a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$6$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$6$2", f = "PhotoMapScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41449j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41450k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41449j = obj;
                        this.f41450k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41448a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41450k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41450k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41449j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41450k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41448a;
                        if (obj instanceof p335z8.T.ParkTypeSelected) {
                            anonymousClass1.f41450k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.J3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoMapScreenStore.U((L7.N) obj, (p335z8.T.ParkTypeSelected) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD7 = dispatcher.d();
        this.sortType = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$7

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$7$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41453a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$7$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$7$2", f = "PhotoMapScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41454j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41455k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41454j = obj;
                        this.f41455k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41453a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41455k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41455k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41454j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41455k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41453a;
                        if (obj instanceof p335z8.T.SortTypeSelected) {
                            anonymousClass1.f41455k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.K3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoMapScreenStore.Y((p246sa.g) obj, (p335z8.T.SortTypeSelected) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD8 = dispatcher.d();
        this.scrollRestoreData = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$8

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$8$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41458a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$8$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore$special$$inlined$subscribe$8$2", f = "PhotoMapScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41459j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41460k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41459j = obj;
                        this.f41460k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41458a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41460k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41460k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41459j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41460k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41458a;
                        if (obj instanceof p335z8.T.ScrollRestoreSet) {
                            anonymousClass1.f41460k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.L3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoMapScreenStore.W((p337za.q) obj, (p335z8.T.ScrollRestoreSet) obj2);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List J(List list, p335z8.T.AllSnapPhotoFacilitiesGot action) {
        C4448t.f(action, "action");
        return action.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TdrClusterItem K(TdrClusterItem tdrClusterItem, p335z8.T.ClusterItemSelected action) {
        C4448t.f(action, "action");
        return action.getClusterItem();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p180n9.O1 T(p180n9.O1 o10, p335z8.T.MapModeChanged action) {
        C4448t.f(action, "action");
        return action.getDisplayMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final L7.N U(L7.N n10, p335z8.T.ParkTypeSelected action) {
        C4448t.f(action, "action");
        return action.getParkType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoMapTdrClusterItem V(PhotoMapTdrClusterItem photoMapTdrClusterItem, p335z8.T.SnapPhotoTdrClusterItemsGot action) {
        C4448t.f(action, "action");
        return action.getPhotoMapTdrClusterItem();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.q W(p337za.q qVar, p335z8.T.ScrollRestoreSet action) {
        C4448t.f(action, "action");
        return action.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List X(List list, p335z8.T.SnapPhotoListDataGot action) {
        C4448t.f(action, "action");
        return action.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p246sa.g Y(p246sa.g gVar, p335z8.T.SortTypeSelected action) {
        C4448t.f(action, "action");
        return action.getSortType();
    }

    public final LiveData<List<M7.a>> L() {
        return this.allSnapPhotoFacilities;
    }

    public final LiveData<TdrClusterItem> M() {
        return this.clusterItem;
    }

    public final LiveData<p180n9.O1> N() {
        return this.mapMode;
    }

    public final LiveData<L7.N> O() {
        return this.parkType;
    }

    public final LiveData<PhotoMapTdrClusterItem> P() {
        return this.photoMapTdrClusterItem;
    }

    public final LiveData<p337za.q<Integer, Boolean>> Q() {
        return this.scrollRestoreData;
    }

    public final LiveData<List<M7.a>> R() {
        return this.snapPhotoListData;
    }

    public final LiveData<p246sa.g> S() {
        return this.sortType;
    }
}
