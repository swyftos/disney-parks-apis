package p296w8;

import Ka.l;
import Ka.p;
import M7.a;
import androidx.p013lifecycle.LiveData;
import jp.tokyodisneyresort.portalapp.utils.I0;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p283v8.h;
import p311xa.D;
import p335z8.AbstractC5797d;
import p337za.G;
import p337za.s;

/* JADX INFO: renamed from: w8.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BrazeRoutingStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000bR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u0012\u0010\u000bR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\t\u001a\u0004\b\u0015\u0010\u000bR\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001b"}, d2 = {"Lw8/o;", "Lv8/h;", "Lv8/d;", "dispatcher", "<init>", "(Lv8/d;)V", "Landroidx/lifecycle/LiveData;", "Lz8/d$a;", "h", "Landroidx/lifecycle/LiveData;", "K", "()Landroidx/lifecycle/LiveData;", "brazeActionTypeRouting", "", "i", "M", "restaurantMenuUrl", "j", "O", "tpsToken", "k", "N", "tpsBaseUrl", "LM7/a;", "l", "L", "facility", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5563o extends h {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LiveData<AbstractC5797d.BrazeActionTypeRouting> brazeActionTypeRouting;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> restaurantMenuUrl;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> tpsToken;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> tpsBaseUrl;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final LiveData<M7.a> facility;

    /* JADX INFO: renamed from: w8.o$a */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements p012ab.d<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p012ab.d f59407a;

        /* JADX INFO: renamed from: w8.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class C0557a<T> implements p012ab.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p012ab.e f59408a;

            /* JADX INFO: renamed from: w8.o$a$a$a, reason: collision with other inner class name */
            @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingStore$brazeActionTypeRouting$lambda$2$$inlined$subscribe$1$2", f = "BrazeRoutingStore.kt", l = {50}, m = "emit")
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class C0558a extends p144kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                /* synthetic */ Object f59409j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                int f59410k;

                public C0558a(Ca.e eVar) {
                    super(eVar);
                }

                @Override // p144kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f59409j = obj;
                    this.f59410k |= Integer.MIN_VALUE;
                    return C0557a.this.emit(null, this);
                }
            }

            public C0557a(p012ab.e eVar) {
                this.f59408a = eVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p012ab.e
            public final Object emit(Object obj, Ca.e eVar) {
                C0558a c0558a;
                if (eVar instanceof C0558a) {
                    c0558a = (C0558a) eVar;
                    int i10 = c0558a.f59410k;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0558a.f59410k = i10 - Integer.MIN_VALUE;
                    } else {
                        c0558a = new C0558a(eVar);
                    }
                } else {
                    c0558a = new C0558a(eVar);
                }
                Object obj2 = c0558a.f59409j;
                Object objF = Da.b.f();
                int i11 = c0558a.f59410k;
                if (i11 == 0) {
                    s.b(obj2);
                    p012ab.e eVar2 = this.f59408a;
                    if (obj instanceof AbstractC5797d.BrazeActionTypeRouting) {
                        c0558a.f59410k = 1;
                        if (eVar2.emit(obj, c0558a) == objF) {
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

        public a(p012ab.d dVar) {
            this.f59407a = dVar;
        }

        @Override // p012ab.d
        public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
            Object objCollect = this.f59407a.collect(new C0557a(eVar), eVar2);
            return objCollect == Da.b.f() ? objCollect : G.f62060a;
        }
    }

    /* JADX INFO: renamed from: w8.o$b */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements p012ab.d<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p012ab.d f59412a;

        /* JADX INFO: renamed from: w8.o$b$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a<T> implements p012ab.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p012ab.e f59413a;

            /* JADX INFO: renamed from: w8.o$b$a$a, reason: collision with other inner class name */
            @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingStore$brazeActionTypeRouting$lambda$2$$inlined$subscribe$2$2", f = "BrazeRoutingStore.kt", l = {50}, m = "emit")
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class C0559a extends p144kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                /* synthetic */ Object f59414j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                int f59415k;

                public C0559a(Ca.e eVar) {
                    super(eVar);
                }

                @Override // p144kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f59414j = obj;
                    this.f59415k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(p012ab.e eVar) {
                this.f59413a = eVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p012ab.e
            public final Object emit(Object obj, Ca.e eVar) {
                C0559a c0559a;
                if (eVar instanceof C0559a) {
                    c0559a = (C0559a) eVar;
                    int i10 = c0559a.f59415k;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0559a.f59415k = i10 - Integer.MIN_VALUE;
                    } else {
                        c0559a = new C0559a(eVar);
                    }
                } else {
                    c0559a = new C0559a(eVar);
                }
                Object obj2 = c0559a.f59414j;
                Object objF = Da.b.f();
                int i11 = c0559a.f59415k;
                if (i11 == 0) {
                    s.b(obj2);
                    p012ab.e eVar2 = this.f59413a;
                    if (obj instanceof AbstractC5797d.C0599d) {
                        c0559a.f59415k = 1;
                        if (eVar2.emit(obj, c0559a) == objF) {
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

        public b(p012ab.d dVar) {
            this.f59412a = dVar;
        }

        @Override // p012ab.d
        public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
            Object objCollect = this.f59412a.collect(new a(eVar), eVar2);
            return objCollect == Da.b.f() ? objCollect : G.f62060a;
        }
    }

    /* JADX INFO: renamed from: w8.o$c */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements p012ab.d<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p012ab.d f59417a;

        /* JADX INFO: renamed from: w8.o$c$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a<T> implements p012ab.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p012ab.e f59418a;

            /* JADX INFO: renamed from: w8.o$c$a$a, reason: collision with other inner class name */
            @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingStore$special$$inlined$subscribe$1$2", f = "BrazeRoutingStore.kt", l = {50}, m = "emit")
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class C0560a extends p144kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                /* synthetic */ Object f59419j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                int f59420k;

                public C0560a(Ca.e eVar) {
                    super(eVar);
                }

                @Override // p144kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f59419j = obj;
                    this.f59420k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(p012ab.e eVar) {
                this.f59418a = eVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p012ab.e
            public final Object emit(Object obj, Ca.e eVar) {
                C0560a c0560a;
                if (eVar instanceof C0560a) {
                    c0560a = (C0560a) eVar;
                    int i10 = c0560a.f59420k;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0560a.f59420k = i10 - Integer.MIN_VALUE;
                    } else {
                        c0560a = new C0560a(eVar);
                    }
                } else {
                    c0560a = new C0560a(eVar);
                }
                Object obj2 = c0560a.f59419j;
                Object objF = Da.b.f();
                int i11 = c0560a.f59420k;
                if (i11 == 0) {
                    s.b(obj2);
                    p012ab.e eVar2 = this.f59418a;
                    if (obj instanceof AbstractC5797d.BrazeRestaurantMenuUrlGot) {
                        c0560a.f59420k = 1;
                        if (eVar2.emit(obj, c0560a) == objF) {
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

        public c(p012ab.d dVar) {
            this.f59417a = dVar;
        }

        @Override // p012ab.d
        public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
            Object objCollect = this.f59417a.collect(new a(eVar), eVar2);
            return objCollect == Da.b.f() ? objCollect : G.f62060a;
        }
    }

    /* JADX INFO: renamed from: w8.o$d */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements p012ab.d<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p012ab.d f59422a;

        /* JADX INFO: renamed from: w8.o$d$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a<T> implements p012ab.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p012ab.e f59423a;

            /* JADX INFO: renamed from: w8.o$d$a$a, reason: collision with other inner class name */
            @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingStore$special$$inlined$subscribe$2$2", f = "BrazeRoutingStore.kt", l = {50}, m = "emit")
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class C0561a extends p144kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                /* synthetic */ Object f59424j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                int f59425k;

                public C0561a(Ca.e eVar) {
                    super(eVar);
                }

                @Override // p144kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f59424j = obj;
                    this.f59425k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(p012ab.e eVar) {
                this.f59423a = eVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p012ab.e
            public final Object emit(Object obj, Ca.e eVar) {
                C0561a c0561a;
                if (eVar instanceof C0561a) {
                    c0561a = (C0561a) eVar;
                    int i10 = c0561a.f59425k;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0561a.f59425k = i10 - Integer.MIN_VALUE;
                    } else {
                        c0561a = new C0561a(eVar);
                    }
                } else {
                    c0561a = new C0561a(eVar);
                }
                Object obj2 = c0561a.f59424j;
                Object objF = Da.b.f();
                int i11 = c0561a.f59425k;
                if (i11 == 0) {
                    s.b(obj2);
                    p012ab.e eVar2 = this.f59423a;
                    if (obj instanceof AbstractC5797d.BrazeTpsTokenUrlGot) {
                        c0561a.f59425k = 1;
                        if (eVar2.emit(obj, c0561a) == objF) {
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

        public d(p012ab.d dVar) {
            this.f59422a = dVar;
        }

        @Override // p012ab.d
        public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
            Object objCollect = this.f59422a.collect(new a(eVar), eVar2);
            return objCollect == Da.b.f() ? objCollect : G.f62060a;
        }
    }

    /* JADX INFO: renamed from: w8.o$e */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e implements p012ab.d<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p012ab.d f59427a;

        /* JADX INFO: renamed from: w8.o$e$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a<T> implements p012ab.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p012ab.e f59428a;

            /* JADX INFO: renamed from: w8.o$e$a$a, reason: collision with other inner class name */
            @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingStore$special$$inlined$subscribe$3$2", f = "BrazeRoutingStore.kt", l = {50}, m = "emit")
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class C0562a extends p144kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                /* synthetic */ Object f59429j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                int f59430k;

                public C0562a(Ca.e eVar) {
                    super(eVar);
                }

                @Override // p144kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f59429j = obj;
                    this.f59430k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(p012ab.e eVar) {
                this.f59428a = eVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p012ab.e
            public final Object emit(Object obj, Ca.e eVar) {
                C0562a c0562a;
                if (eVar instanceof C0562a) {
                    c0562a = (C0562a) eVar;
                    int i10 = c0562a.f59430k;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0562a.f59430k = i10 - Integer.MIN_VALUE;
                    } else {
                        c0562a = new C0562a(eVar);
                    }
                } else {
                    c0562a = new C0562a(eVar);
                }
                Object obj2 = c0562a.f59429j;
                Object objF = Da.b.f();
                int i11 = c0562a.f59430k;
                if (i11 == 0) {
                    s.b(obj2);
                    p012ab.e eVar2 = this.f59428a;
                    if (obj instanceof AbstractC5797d.BrazeTpsBaseUrlGot) {
                        c0562a.f59430k = 1;
                        if (eVar2.emit(obj, c0562a) == objF) {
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

        public e(p012ab.d dVar) {
            this.f59427a = dVar;
        }

        @Override // p012ab.d
        public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
            Object objCollect = this.f59427a.collect(new a(eVar), eVar2);
            return objCollect == Da.b.f() ? objCollect : G.f62060a;
        }
    }

    /* JADX INFO: renamed from: w8.o$f */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f implements p012ab.d<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p012ab.d f59432a;

        /* JADX INFO: renamed from: w8.o$f$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a<T> implements p012ab.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p012ab.e f59433a;

            /* JADX INFO: renamed from: w8.o$f$a$a, reason: collision with other inner class name */
            @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingStore$special$$inlined$subscribe$4$2", f = "BrazeRoutingStore.kt", l = {50}, m = "emit")
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class C0563a extends p144kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                /* synthetic */ Object f59434j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                int f59435k;

                public C0563a(Ca.e eVar) {
                    super(eVar);
                }

                @Override // p144kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f59434j = obj;
                    this.f59435k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(p012ab.e eVar) {
                this.f59433a = eVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p012ab.e
            public final Object emit(Object obj, Ca.e eVar) {
                C0563a c0563a;
                if (eVar instanceof C0563a) {
                    c0563a = (C0563a) eVar;
                    int i10 = c0563a.f59435k;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0563a.f59435k = i10 - Integer.MIN_VALUE;
                    } else {
                        c0563a = new C0563a(eVar);
                    }
                } else {
                    c0563a = new C0563a(eVar);
                }
                Object obj2 = c0563a.f59434j;
                Object objF = Da.b.f();
                int i11 = c0563a.f59435k;
                if (i11 == 0) {
                    s.b(obj2);
                    p012ab.e eVar2 = this.f59433a;
                    if (obj instanceof AbstractC5797d.BrazeFacilityGot) {
                        c0563a.f59435k = 1;
                        if (eVar2.emit(obj, c0563a) == objF) {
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

        public f(p012ab.d dVar) {
            this.f59432a = dVar;
        }

        @Override // p012ab.d
        public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
            Object objCollect = this.f59432a.collect(new a(eVar), eVar2);
            return objCollect == Da.b.f() ? objCollect : G.f62060a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @p139k7.a
    public C5563o(p283v8.d dispatcher) {
        super(dispatcher);
        C4448t.f(dispatcher, "dispatcher");
        final I0 i10 = new I0(this);
        i10.s(new a(dispatcher.d()), new l() { // from class: w8.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5563o.H(i10, (AbstractC5797d.BrazeActionTypeRouting) obj);
            }
        });
        i10.s(new b(dispatcher.d()), new l() { // from class: w8.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5563o.I(i10, (AbstractC5797d.C0599d) obj);
            }
        });
        this.brazeActionTypeRouting = i10;
        this.restaurantMenuUrl = D.b(new c(dispatcher.d()), this, null, new p() { // from class: w8.k
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return C5563o.P((String) obj, (AbstractC5797d.BrazeRestaurantMenuUrlGot) obj2);
            }
        }, 2, null);
        this.tpsToken = D.b(new d(dispatcher.d()), this, null, new p() { // from class: w8.l
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return C5563o.R((String) obj, (AbstractC5797d.BrazeTpsTokenUrlGot) obj2);
            }
        }, 2, null);
        this.tpsBaseUrl = D.b(new e(dispatcher.d()), this, null, new p() { // from class: w8.m
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return C5563o.Q((String) obj, (AbstractC5797d.BrazeTpsBaseUrlGot) obj2);
            }
        }, 2, null);
        this.facility = D.b(new f(dispatcher.d()), this, null, new p() { // from class: w8.n
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return C5563o.J((a) obj, (AbstractC5797d.BrazeFacilityGot) obj2);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(I0 i10, AbstractC5797d.BrazeActionTypeRouting it) {
        C4448t.f(it, "it");
        i10.p(it);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I(I0 i10, AbstractC5797d.C0599d it) {
        C4448t.f(it, "it");
        i10.p(null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final M7.a J(M7.a aVar, AbstractC5797d.BrazeFacilityGot action) {
        C4448t.f(action, "action");
        return action.getFacility();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String P(String str, AbstractC5797d.BrazeRestaurantMenuUrlGot action) {
        C4448t.f(action, "action");
        return action.getMenuUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Q(String str, AbstractC5797d.BrazeTpsBaseUrlGot action) {
        C4448t.f(action, "action");
        return action.getTpsBaseUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String R(String str, AbstractC5797d.BrazeTpsTokenUrlGot action) {
        C4448t.f(action, "action");
        return action.getTpsToken();
    }

    public final LiveData<AbstractC5797d.BrazeActionTypeRouting> K() {
        return this.brazeActionTypeRouting;
    }

    public final LiveData<M7.a> L() {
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
