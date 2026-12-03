package p070x8;

import A8.AbstractC0269d;
import Ka.l;
import Ka.p;
import P7.a;
import U7.C;
import androidx.lifecycle.LiveData;
import jp.tokyodisneyresort.portalapp.utils.G0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.g;
import p079za.G;
import p079za.s;

/* JADX INFO: renamed from: x8.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BrazeRoutingStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000bR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u0012\u0010\u000bR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\t\u001a\u0004\b\u0015\u0010\u000bR\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001b"}, d2 = {"Lx8/o;", "Lw8/g;", "Lw8/d;", "dispatcher", "<init>", "(Lw8/d;)V", "Landroidx/lifecycle/LiveData;", "LA8/d$a;", "h", "Landroidx/lifecycle/LiveData;", "K", "()Landroidx/lifecycle/LiveData;", "brazeActionTypeRouting", "", "i", "M", "restaurantMenuUrl", "j", "O", "tpsToken", "k", "N", "tpsBaseUrl", "LP7/a;", "l", "L", "facility", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1798o extends g {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final LiveData<AbstractC0269d.BrazeActionTypeRouting> brazeActionTypeRouting;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final LiveData<String> restaurantMenuUrl;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final LiveData<String> tpsToken;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final LiveData<String> tpsBaseUrl;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final LiveData<P7.a> facility;

    /* JADX INFO: renamed from: x8.o$a */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements p002ab.d<Object> {
        final /* synthetic */ p002ab.d a;

        /* JADX INFO: renamed from: x8.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0201a<T> implements p002ab.e {
            final /* synthetic */ p002ab.e a;

            /* JADX INFO: renamed from: x8.o$a$a$a, reason: collision with other inner class name */
            @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingStore$brazeActionTypeRouting$lambda$2$$inlined$subscribe$1$2", f = "BrazeRoutingStore.kt", l = {50}, m = "emit")
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class C0202a extends p032kotlin.coroutines.jvm.internal.d {
                /* synthetic */ Object j;
                int k;

                public C0202a(Ca.e eVar) {
                    super(eVar);
                }

                @Override // p032kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.j = obj;
                    this.k |= Integer.MIN_VALUE;
                    return C0201a.this.emit(null, this);
                }
            }

            public C0201a(p002ab.e eVar) {
                this.a = eVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p002ab.e
            public final Object emit(Object obj, Ca.e eVar) {
                C0202a c0202a;
                if (eVar instanceof C0202a) {
                    c0202a = (C0202a) eVar;
                    int i = c0202a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0202a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0202a = new C0202a(eVar);
                    }
                } else {
                    c0202a = new C0202a(eVar);
                }
                Object obj2 = c0202a.j;
                Object objF = Da.b.f();
                int i2 = c0202a.k;
                if (i2 == 0) {
                    s.b(obj2);
                    p002ab.e eVar2 = this.a;
                    if (obj instanceof AbstractC0269d.BrazeActionTypeRouting) {
                        c0202a.k = 1;
                        if (eVar2.emit(obj, c0202a) == objF) {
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

        public a(p002ab.d dVar) {
            this.a = dVar;
        }

        @Override // p002ab.d
        public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
            Object objCollect = this.a.collect(new C0201a(eVar), eVar2);
            return objCollect == Da.b.f() ? objCollect : G.a;
        }
    }

    /* JADX INFO: renamed from: x8.o$b */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements p002ab.d<Object> {
        final /* synthetic */ p002ab.d a;

        /* JADX INFO: renamed from: x8.o$b$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a<T> implements p002ab.e {
            final /* synthetic */ p002ab.e a;

            /* JADX INFO: renamed from: x8.o$b$a$a, reason: collision with other inner class name */
            @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingStore$brazeActionTypeRouting$lambda$2$$inlined$subscribe$2$2", f = "BrazeRoutingStore.kt", l = {50}, m = "emit")
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class C0203a extends p032kotlin.coroutines.jvm.internal.d {
                /* synthetic */ Object j;
                int k;

                public C0203a(Ca.e eVar) {
                    super(eVar);
                }

                @Override // p032kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.j = obj;
                    this.k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(p002ab.e eVar) {
                this.a = eVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p002ab.e
            public final Object emit(Object obj, Ca.e eVar) {
                C0203a c0203a;
                if (eVar instanceof C0203a) {
                    c0203a = (C0203a) eVar;
                    int i = c0203a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0203a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0203a = new C0203a(eVar);
                    }
                } else {
                    c0203a = new C0203a(eVar);
                }
                Object obj2 = c0203a.j;
                Object objF = Da.b.f();
                int i2 = c0203a.k;
                if (i2 == 0) {
                    s.b(obj2);
                    p002ab.e eVar2 = this.a;
                    if (obj instanceof AbstractC0269d.C0003d) {
                        c0203a.k = 1;
                        if (eVar2.emit(obj, c0203a) == objF) {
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

        public b(p002ab.d dVar) {
            this.a = dVar;
        }

        @Override // p002ab.d
        public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
            Object objCollect = this.a.collect(new a(eVar), eVar2);
            return objCollect == Da.b.f() ? objCollect : G.a;
        }
    }

    /* JADX INFO: renamed from: x8.o$c */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements p002ab.d<Object> {
        final /* synthetic */ p002ab.d a;

        /* JADX INFO: renamed from: x8.o$c$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a<T> implements p002ab.e {
            final /* synthetic */ p002ab.e a;

            /* JADX INFO: renamed from: x8.o$c$a$a, reason: collision with other inner class name */
            @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingStore$special$$inlined$subscribe$1$2", f = "BrazeRoutingStore.kt", l = {50}, m = "emit")
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class C0204a extends p032kotlin.coroutines.jvm.internal.d {
                /* synthetic */ Object j;
                int k;

                public C0204a(Ca.e eVar) {
                    super(eVar);
                }

                @Override // p032kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.j = obj;
                    this.k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(p002ab.e eVar) {
                this.a = eVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p002ab.e
            public final Object emit(Object obj, Ca.e eVar) {
                C0204a c0204a;
                if (eVar instanceof C0204a) {
                    c0204a = (C0204a) eVar;
                    int i = c0204a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0204a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0204a = new C0204a(eVar);
                    }
                } else {
                    c0204a = new C0204a(eVar);
                }
                Object obj2 = c0204a.j;
                Object objF = Da.b.f();
                int i2 = c0204a.k;
                if (i2 == 0) {
                    s.b(obj2);
                    p002ab.e eVar2 = this.a;
                    if (obj instanceof AbstractC0269d.BrazeRestaurantMenuUrlGot) {
                        c0204a.k = 1;
                        if (eVar2.emit(obj, c0204a) == objF) {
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

        public c(p002ab.d dVar) {
            this.a = dVar;
        }

        @Override // p002ab.d
        public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
            Object objCollect = this.a.collect(new a(eVar), eVar2);
            return objCollect == Da.b.f() ? objCollect : G.a;
        }
    }

    /* JADX INFO: renamed from: x8.o$d */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements p002ab.d<Object> {
        final /* synthetic */ p002ab.d a;

        /* JADX INFO: renamed from: x8.o$d$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a<T> implements p002ab.e {
            final /* synthetic */ p002ab.e a;

            /* JADX INFO: renamed from: x8.o$d$a$a, reason: collision with other inner class name */
            @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingStore$special$$inlined$subscribe$2$2", f = "BrazeRoutingStore.kt", l = {50}, m = "emit")
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class C0205a extends p032kotlin.coroutines.jvm.internal.d {
                /* synthetic */ Object j;
                int k;

                public C0205a(Ca.e eVar) {
                    super(eVar);
                }

                @Override // p032kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.j = obj;
                    this.k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(p002ab.e eVar) {
                this.a = eVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p002ab.e
            public final Object emit(Object obj, Ca.e eVar) {
                C0205a c0205a;
                if (eVar instanceof C0205a) {
                    c0205a = (C0205a) eVar;
                    int i = c0205a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0205a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0205a = new C0205a(eVar);
                    }
                } else {
                    c0205a = new C0205a(eVar);
                }
                Object obj2 = c0205a.j;
                Object objF = Da.b.f();
                int i2 = c0205a.k;
                if (i2 == 0) {
                    s.b(obj2);
                    p002ab.e eVar2 = this.a;
                    if (obj instanceof AbstractC0269d.BrazeTpsTokenUrlGot) {
                        c0205a.k = 1;
                        if (eVar2.emit(obj, c0205a) == objF) {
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

        public d(p002ab.d dVar) {
            this.a = dVar;
        }

        @Override // p002ab.d
        public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
            Object objCollect = this.a.collect(new a(eVar), eVar2);
            return objCollect == Da.b.f() ? objCollect : G.a;
        }
    }

    /* JADX INFO: renamed from: x8.o$e */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements p002ab.d<Object> {
        final /* synthetic */ p002ab.d a;

        /* JADX INFO: renamed from: x8.o$e$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a<T> implements p002ab.e {
            final /* synthetic */ p002ab.e a;

            /* JADX INFO: renamed from: x8.o$e$a$a, reason: collision with other inner class name */
            @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingStore$special$$inlined$subscribe$3$2", f = "BrazeRoutingStore.kt", l = {50}, m = "emit")
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class C0206a extends p032kotlin.coroutines.jvm.internal.d {
                /* synthetic */ Object j;
                int k;

                public C0206a(Ca.e eVar) {
                    super(eVar);
                }

                @Override // p032kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.j = obj;
                    this.k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(p002ab.e eVar) {
                this.a = eVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p002ab.e
            public final Object emit(Object obj, Ca.e eVar) {
                C0206a c0206a;
                if (eVar instanceof C0206a) {
                    c0206a = (C0206a) eVar;
                    int i = c0206a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0206a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0206a = new C0206a(eVar);
                    }
                } else {
                    c0206a = new C0206a(eVar);
                }
                Object obj2 = c0206a.j;
                Object objF = Da.b.f();
                int i2 = c0206a.k;
                if (i2 == 0) {
                    s.b(obj2);
                    p002ab.e eVar2 = this.a;
                    if (obj instanceof AbstractC0269d.BrazeTpsBaseUrlGot) {
                        c0206a.k = 1;
                        if (eVar2.emit(obj, c0206a) == objF) {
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

        public e(p002ab.d dVar) {
            this.a = dVar;
        }

        @Override // p002ab.d
        public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
            Object objCollect = this.a.collect(new a(eVar), eVar2);
            return objCollect == Da.b.f() ? objCollect : G.a;
        }
    }

    /* JADX INFO: renamed from: x8.o$f */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements p002ab.d<Object> {
        final /* synthetic */ p002ab.d a;

        /* JADX INFO: renamed from: x8.o$f$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a<T> implements p002ab.e {
            final /* synthetic */ p002ab.e a;

            /* JADX INFO: renamed from: x8.o$f$a$a, reason: collision with other inner class name */
            @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingStore$special$$inlined$subscribe$4$2", f = "BrazeRoutingStore.kt", l = {50}, m = "emit")
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class C0207a extends p032kotlin.coroutines.jvm.internal.d {
                /* synthetic */ Object j;
                int k;

                public C0207a(Ca.e eVar) {
                    super(eVar);
                }

                @Override // p032kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.j = obj;
                    this.k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(p002ab.e eVar) {
                this.a = eVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p002ab.e
            public final Object emit(Object obj, Ca.e eVar) {
                C0207a c0207a;
                if (eVar instanceof C0207a) {
                    c0207a = (C0207a) eVar;
                    int i = c0207a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0207a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0207a = new C0207a(eVar);
                    }
                } else {
                    c0207a = new C0207a(eVar);
                }
                Object obj2 = c0207a.j;
                Object objF = Da.b.f();
                int i2 = c0207a.k;
                if (i2 == 0) {
                    s.b(obj2);
                    p002ab.e eVar2 = this.a;
                    if (obj instanceof AbstractC0269d.BrazeFacilityGot) {
                        c0207a.k = 1;
                        if (eVar2.emit(obj, c0207a) == objF) {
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

        public f(p002ab.d dVar) {
            this.a = dVar;
        }

        @Override // p002ab.d
        public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
            Object objCollect = this.a.collect(new a(eVar), eVar2);
            return objCollect == Da.b.f() ? objCollect : G.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @o7.a
    public C1798o(p066w8.d dispatcher) {
        super(dispatcher);
        C1346t.f(dispatcher, "dispatcher");
        final G0 g0 = new G0(this);
        g0.s(new a(dispatcher.d()), new l() { // from class: x8.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1798o.H(g0, (AbstractC0269d.BrazeActionTypeRouting) obj);
            }
        });
        g0.s(new b(dispatcher.d()), new l() { // from class: x8.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1798o.I(g0, (AbstractC0269d.C0003d) obj);
            }
        });
        this.brazeActionTypeRouting = g0;
        this.restaurantMenuUrl = C.b(new c(dispatcher.d()), this, null, new p() { // from class: x8.k
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return C1798o.P((String) obj, (AbstractC0269d.BrazeRestaurantMenuUrlGot) obj2);
            }
        }, 2, null);
        this.tpsToken = C.b(new d(dispatcher.d()), this, null, new p() { // from class: x8.l
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return C1798o.R((String) obj, (AbstractC0269d.BrazeTpsTokenUrlGot) obj2);
            }
        }, 2, null);
        this.tpsBaseUrl = C.b(new e(dispatcher.d()), this, null, new p() { // from class: x8.m
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return C1798o.Q((String) obj, (AbstractC0269d.BrazeTpsBaseUrlGot) obj2);
            }
        }, 2, null);
        this.facility = C.b(new f(dispatcher.d()), this, null, new p() { // from class: x8.n
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return C1798o.J((a) obj, (AbstractC0269d.BrazeFacilityGot) obj2);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(G0 g0, AbstractC0269d.BrazeActionTypeRouting it) {
        C1346t.f(it, "it");
        g0.p(it);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I(G0 g0, AbstractC0269d.C0003d it) {
        C1346t.f(it, "it");
        g0.p((Object) null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final P7.a J(P7.a aVar, AbstractC0269d.BrazeFacilityGot action) {
        C1346t.f(action, "action");
        return action.getFacility();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String P(String str, AbstractC0269d.BrazeRestaurantMenuUrlGot action) {
        C1346t.f(action, "action");
        return action.getMenuUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Q(String str, AbstractC0269d.BrazeTpsBaseUrlGot action) {
        C1346t.f(action, "action");
        return action.getTpsBaseUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String R(String str, AbstractC0269d.BrazeTpsTokenUrlGot action) {
        C1346t.f(action, "action");
        return action.getTpsToken();
    }

    public final LiveData<AbstractC0269d.BrazeActionTypeRouting> K() {
        return this.brazeActionTypeRouting;
    }

    public final LiveData<P7.a> L() {
        return this.facility;
    }

    public final LiveData<String> M() {
        return this.restaurantMenuUrl;
    }

    public final LiveData<String> N() {
        return this.tpsBaseUrl;
    }

    public final LiveData<String> O() {
        return this.tpsToken;
    }
}
