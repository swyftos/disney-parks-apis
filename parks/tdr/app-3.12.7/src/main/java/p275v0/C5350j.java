package p275v0;

import Xa.C2053i;
import Xa.C2057k;
import Xa.C2086z;
import Xa.InterfaceC2082x;
import Xa.InterfaceC2085y0;
import Xa.L;
import androidx.datastore.core.CorruptionException;
import com.disney.id.android.Guest;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import p091gb.a;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.K;
import p144kotlin.jvm.internal.M;
import p144kotlin.jvm.internal.N;
import p337za.C5826e;
import p337za.G;

/* JADX INFO: renamed from: v0.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 f*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002\u00136Ba\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u00120\b\u0002\u0010\u000b\u001a*\u0012&\u0012$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00060\u0005\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J4\u0010\u0013\u001a\u00028\u00002\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0080@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u001d\u0010\u001cJ\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\u0006\u0010\u001e\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b \u0010!J\u001e\u0010$\u001a\u00020\t2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"H\u0082@¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\tH\u0082@¢\u0006\u0004\b&\u0010\u001cJ\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\u0006\u0010\u001e\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b'\u0010!J\u0010\u0010(\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b(\u0010\u001cJ<\u0010+\u001a\u00028\u00002\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00062\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\b+\u0010,J\u001e\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000.2\u0006\u0010-\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b/\u0010!JI\u00103\u001a\u00028\u0001\"\u0004\b\u0001\u001002\u0006\u0010-\u001a\u00020\u00162\u001c\u00102\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\n01H\u0082@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b3\u00104R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00105R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R \u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000:8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010F\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00028\u00000K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001e\u0010R\u001a\f0OR\b\u0012\u0004\u0012\u00028\u00000\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR \u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000T0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u001b\u0010\\\u001a\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010V\u001a\u0004\bZ\u0010[R \u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\"0]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R!\u0010e\u001a\b\u0012\u0004\u0012\u00028\u00000T8@X\u0080\u0084\u0002¢\u0006\f\u001a\u0004\ba\u0010b*\u0004\bc\u0010d¨\u0006g"}, d2 = {"Lv0/j;", "T", "Lv0/h;", "Lv0/D;", "storage", "", "Lkotlin/Function2;", "Lv0/r;", "LCa/e;", "Lza/G;", "", "initTasksList", "Lv0/d;", "corruptionHandler", "LXa/L;", "scope", "<init>", "(Lv0/D;Ljava/util/List;Lv0/d;LXa/L;)V", "transform", "a", "(LKa/p;LCa/e;)Ljava/lang/Object;", "newData", "", "updateCache", "", "B", "(Ljava/lang/Object;ZLCa/e;)Ljava/lang/Object;", "u", "(LCa/e;)Ljava/lang/Object;", "p", "requireLock", "Lv0/C;", "z", "(ZLCa/e;)Ljava/lang/Object;", "Lv0/v$a;", "update", "t", "(Lv0/v$a;LCa/e;)Ljava/lang/Object;", "v", "w", "x", "LCa/i;", "callerContext", "A", "(LKa/p;LCa/i;LCa/e;)Ljava/lang/Object;", "hasWriteFileLock", "Lv0/e;", "y", "R", "Lkotlin/Function1;", "block", "q", "(ZLKa/l;LCa/e;)Ljava/lang/Object;", "Lv0/D;", "b", "Lv0/d;", "c", "LXa/L;", "Lab/d;", "d", "Lab/d;", "getData", "()Lab/d;", Guest.DATA, "Lgb/a;", "e", "Lgb/a;", "collectorMutex", "f", "I", "collectorCounter", "LXa/y0;", "g", "LXa/y0;", "collectorJob", "Lv0/k;", "h", "Lv0/k;", "inMemoryCache", "Lv0/j$b;", "i", "Lv0/j$b;", "readAndInit", "Lza/k;", "Lv0/E;", "j", "Lza/k;", "storageConnectionDelegate", "Lv0/s;", "k", "r", "()Lv0/s;", "coordinator", "Lv0/A;", "l", "Lv0/A;", "writeActor", "s", "()Lv0/E;", "getStorageConnection$datastore_core_release$delegate", "(Lv0/j;)Ljava/lang/Object;", "storageConnection", "m", "datastore-core_release"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class C5350j<T> implements InterfaceC5348h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final D<T> storage;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC5344d<T> corruptionHandler;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final L scope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final p012ab.d<T> data;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final a collectorMutex;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int collectorCounter;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2085y0 collectorJob;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final p275v0.k<T> inMemoryCache;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final C5350j<T>.b readAndInit;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final p337za.k<E<T>> storageConnectionDelegate;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final p337za.k coordinator;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final A<v0.v.a<T>> writeActor;

    /* JADX INFO: renamed from: v0.j$b */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u0001B7\u0012.\u0010\b\u001a*\u0012&\u0012$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00030\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006H\u0094@¢\u0006\u0004\b\u000b\u0010\fR@\u0010\u000f\u001a,\u0012&\u0012$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lv0/j$b;", "Lv0/y;", "", "Lkotlin/Function2;", "Lv0/r;", "LCa/e;", "Lza/G;", "", "initTasksList", "<init>", "(Lv0/j;Ljava/util/List;)V", "b", "(LCa/e;)Ljava/lang/Object;", "c", "Ljava/util/List;", "initTasks", "datastore-core_release"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    private final class b extends p275v0.y {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private List<? extends Ka.p<? super p275v0.r<T>, ? super Ca.e<? super G>, ? extends Object>> initTasks;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C5350j<T> f56876d;

        /* JADX INFO: renamed from: v0.j$b$a */
        /* JADX INFO: compiled from: DataStoreImpl.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$InitDataStore", f = "DataStoreImpl.kt", l = {430, 434}, m = "doRun")
        @Metadata(k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
        static final class a extends p144kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f56877j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            /* synthetic */ Object f56878k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ C5350j<T>.b f56879l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            int f56880m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C5350j<T>.b bVar, Ca.e<? super a> eVar) {
                super(eVar);
                this.f56879l = bVar;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f56878k = obj;
                this.f56880m |= Integer.MIN_VALUE;
                return this.f56879l.b(this);
            }
        }

        /* JADX INFO: renamed from: v0.j$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DataStoreImpl.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1", f = "DataStoreImpl.kt", l = {437, 458, 546, 468}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lv0/e;", "<anonymous>", "()Lv0/e;"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0})
        static final class C0533b extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super C5345e<T>>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f56881j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            Object f56882k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            Object f56883l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            Object f56884m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            Object f56885n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f56886o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            int f56887p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ C5350j<T> f56888q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ C5350j<T>.b f56889r;

            /* JADX INFO: renamed from: v0.j$b$b$a */
            /* JADX INFO: compiled from: DataStoreImpl.kt */
            @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J4\u0010\u0006\u001a\u00028\u00002\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0096@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"v0/j$b$b$a", "Lv0/r;", "Lkotlin/Function2;", "LCa/e;", "", "transform", "a", "(LKa/p;LCa/e;)Ljava/lang/Object;", "datastore-core_release"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
            public static final class a implements p275v0.r<T> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p091gb.a f56890a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ K f56891b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ N<T> f56892c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ C5350j<T> f56893d;

                /* JADX INFO: renamed from: v0.j$b$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: DataStoreImpl.kt */
                @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1$api$1", f = "DataStoreImpl.kt", l = {544, 447, 449}, m = "updateData")
                @Metadata(k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
                static final class C0534a extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    Object f56894j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    Object f56895k;

                    /* JADX INFO: renamed from: l, reason: collision with root package name */
                    Object f56896l;

                    /* JADX INFO: renamed from: m, reason: collision with root package name */
                    Object f56897m;

                    /* JADX INFO: renamed from: n, reason: collision with root package name */
                    Object f56898n;

                    /* JADX INFO: renamed from: o, reason: collision with root package name */
                    /* synthetic */ Object f56899o;

                    /* JADX INFO: renamed from: q, reason: collision with root package name */
                    int f56901q;

                    C0534a(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f56899o = obj;
                        this.f56901q |= Integer.MIN_VALUE;
                        return a.this.a(null, this);
                    }
                }

                a(p091gb.a aVar, K k10, N<T> n10, C5350j<T> c5350j) {
                    this.f56890a = aVar;
                    this.f56891b = k10;
                    this.f56892c = n10;
                    this.f56893d = c5350j;
                }

                /* JADX WARN: Code duplicated, block: B:37:0x00b8 A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #1 {all -> 0x0056, blocks: (B:21:0x0052, B:35:0x00b0, B:37:0x00b8), top: B:53:0x0052 }] */
                /* JADX WARN: Code duplicated, block: B:40:0x00c8  */
                /* JADX WARN: Code duplicated, block: B:42:0x00cd  */
                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p275v0.r
                public Object a(Ka.p<? super T, ? super Ca.e<? super T>, ? extends Object> pVar, Ca.e<? super T> eVar) throws Throwable {
                    C0534a c0534a;
                    p091gb.a aVar;
                    K k10;
                    N<T> n10;
                    C5350j c5350j;
                    C5350j c5350j2;
                    p091gb.a aVar2;
                    p091gb.a aVar3;
                    N<T> n11;
                    C5350j c5350j3;
                    T t10;
                    if (eVar instanceof C0534a) {
                        c0534a = (C0534a) eVar;
                        int i10 = c0534a.f56901q;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0534a.f56901q = i10 - Integer.MIN_VALUE;
                        } else {
                            c0534a = new C0534a(eVar);
                        }
                    } else {
                        c0534a = new C0534a(eVar);
                    }
                    Object obj = c0534a.f56899o;
                    Object objF = Da.b.f();
                    int i11 = c0534a.f56901q;
                    try {
                        if (i11 == 0) {
                            p337za.s.b(obj);
                            aVar = this.f56890a;
                            k10 = this.f56891b;
                            n10 = this.f56892c;
                            c5350j = (C5350j<T>) this.f56893d;
                            c0534a.f56894j = pVar;
                            c0534a.f56895k = aVar;
                            c0534a.f56896l = k10;
                            c0534a.f56897m = n10;
                            c0534a.f56898n = c5350j;
                            c0534a.f56901q = 1;
                            if (aVar.d(null, c0534a) != objF) {
                            }
                            c5350j2 = c5350j;
                            return objF;
                        }
                        if (i11 != 1) {
                            if (i11 != 2) {
                                if (i11 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                t10 = (T) c0534a.f56896l;
                                n11 = (N) c0534a.f56895k;
                                aVar2 = (p091gb.a) c0534a.f56894j;
                                try {
                                    p337za.s.b(obj);
                                    n11.f47257a = t10;
                                    T t11 = n11.f47257a;
                                    aVar2.g(null);
                                    return t11;
                                } catch (Throwable th) {
                                    th = th;
                                    aVar2.g(null);
                                    throw th;
                                }
                            }
                            C5350j c5350j4 = (C5350j) c0534a.f56896l;
                            n11 = (N) c0534a.f56895k;
                            aVar3 = (p091gb.a) c0534a.f56894j;
                            try {
                                p337za.s.b(obj);
                                c5350j3 = c5350j4;
                                if (!C4448t.a(obj, n11.f47257a)) {
                                    c0534a.f56894j = aVar3;
                                    c0534a.f56895k = n11;
                                    c0534a.f56896l = obj;
                                    c0534a.f56901q = 3;
                                    if (c5350j3.B(obj, false, c0534a) != objF) {
                                        t10 = (T) obj;
                                        aVar2 = aVar3;
                                        n11.f47257a = t10;
                                    }
                                    c5350j2 = c5350j;
                                    return objF;
                                }
                                aVar2 = aVar3;
                                T t12 = n11.f47257a;
                                aVar2.g(null);
                                return t12;
                            } catch (Throwable th2) {
                                th = th2;
                                aVar2 = aVar3;
                                aVar2.g(null);
                                throw th;
                            }
                        }
                        C5350j c5350j5 = (C5350j<T>) ((C5350j) c0534a.f56898n);
                        N<T> n12 = (N) c0534a.f56897m;
                        k10 = (K) c0534a.f56896l;
                        p091gb.a aVar4 = (p091gb.a) c0534a.f56895k;
                        Ka.p<? super T, ? super Ca.e<? super T>, ? extends Object> pVar2 = (Ka.p) c0534a.f56894j;
                        p337za.s.b(obj);
                        n10 = n12;
                        pVar = pVar2;
                        aVar = aVar4;
                        c5350j2 = c5350j5;
                        c5350j2 = c5350j;
                        if (k10.f47254a) {
                            throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                        }
                        T t13 = n10.f47257a;
                        c0534a.f56894j = aVar;
                        c0534a.f56895k = n10;
                        c0534a.f56896l = c5350j2;
                        c0534a.f56897m = null;
                        c0534a.f56898n = null;
                        c0534a.f56901q = 2;
                        Object objInvoke = pVar.invoke(t13, c0534a);
                        if (objInvoke != objF) {
                            aVar3 = aVar;
                            obj = objInvoke;
                            n11 = n10;
                            c5350j3 = c5350j2;
                            if (!C4448t.a(obj, n11.f47257a)) {
                                c0534a.f56894j = aVar3;
                                c0534a.f56895k = n11;
                                c0534a.f56896l = obj;
                                c0534a.f56901q = 3;
                                if (c5350j3.B(obj, false, c0534a) != objF) {
                                    t10 = (T) obj;
                                    aVar2 = aVar3;
                                    n11.f47257a = t10;
                                }
                            } else {
                                aVar2 = aVar3;
                            }
                            T t14 = n11.f47257a;
                            aVar2.g(null);
                            return t14;
                        }
                        c5350j2 = c5350j;
                        return objF;
                    } catch (Throwable th3) {
                        th = th3;
                        aVar2 = aVar;
                        aVar2.g(null);
                        throw th;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0533b(C5350j<T> c5350j, C5350j<T>.b bVar, Ca.e<? super C0533b> eVar) {
                super(1, eVar);
                this.f56888q = c5350j;
                this.f56889r = bVar;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new C0533b(this.f56888q, this.f56889r, eVar);
            }

            @Override // Ka.l
            public final Object invoke(Ca.e<? super C5345e<T>> eVar) {
                return ((C0533b) create(eVar)).invokeSuspend(G.f62060a);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x00af  */
            /* JADX WARN: Code duplicated, block: B:31:0x00e6  */
            /* JADX WARN: Code duplicated, block: B:35:0x00f2  */
            /* JADX WARN: Code duplicated, block: B:39:0x010d  */
            /* JADX WARN: Code duplicated, block: B:48:0x010c A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:0: B:21:0x00a9->B:50:?, LOOP_END, SYNTHETIC] */
            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) throws CorruptionException {
                p091gb.a aVarB;
                K k10;
                N n10;
                N n11;
                K k11;
                p091gb.a aVar;
                Iterator<T> it;
                p091gb.a aVar2;
                K k12;
                N n12;
                a aVar3;
                N n13;
                Ka.p pVar;
                T t10;
                int iHashCode;
                Object objA;
                Object obj2;
                int i10;
                Object objF = Da.b.f();
                int i11 = this.f56887p;
                if (i11 == 0) {
                    p337za.s.b(obj);
                    aVarB = p091gb.g.b(false, 1, null);
                    k10 = new K();
                    n10 = new N();
                    C5350j<T> c5350j = this.f56888q;
                    this.f56881j = aVarB;
                    this.f56882k = k10;
                    this.f56883l = n10;
                    this.f56884m = n10;
                    this.f56887p = 1;
                    obj = c5350j.y(true, this);
                    if (obj != objF) {
                        n11 = n10;
                    }
                    return objF;
                }
                if (i11 == 1) {
                    n10 = (N) this.f56884m;
                    n11 = (N) this.f56883l;
                    k10 = (K) this.f56882k;
                    aVarB = (p091gb.a) this.f56881j;
                    p337za.s.b(obj);
                } else {
                    if (i11 == 2) {
                        it = (Iterator) this.f56885n;
                        aVar3 = (a) this.f56884m;
                        n12 = (N) this.f56883l;
                        k12 = (K) this.f56882k;
                        aVar2 = (p091gb.a) this.f56881j;
                        p337za.s.b(obj);
                        while (it.hasNext()) {
                            pVar = (Ka.p) it.next();
                            this.f56881j = aVar2;
                            this.f56882k = k12;
                            this.f56883l = n12;
                            this.f56884m = aVar3;
                            this.f56885n = it;
                            this.f56887p = 2;
                            if (pVar.invoke(aVar3, this) == objF) {
                                return objF;
                            }
                        }
                        n11 = n12;
                        k11 = k12;
                        aVar = aVar2;
                        ((b) this.f56889r).initTasks = null;
                        this.f56881j = k11;
                        this.f56882k = n11;
                        this.f56883l = aVar;
                        this.f56884m = null;
                        this.f56885n = null;
                        this.f56887p = 3;
                        if (aVar.d(null, this) != objF) {
                            n13 = n11;
                            k11.f47254a = true;
                            G g10 = G.f62060a;
                            aVar.g(null);
                            t10 = n13.f47257a;
                            if (t10 != null) {
                            }
                            p275v0.s sVarR = this.f56888q.r();
                            this.f56881j = t10;
                            this.f56882k = null;
                            this.f56883l = null;
                            this.f56886o = iHashCode;
                            this.f56887p = 4;
                            objA = sVarR.a(this);
                            if (objA != objF) {
                                obj = objA;
                                obj2 = t10;
                                i10 = iHashCode;
                            }
                        }
                        return objF;
                    }
                    if (i11 == 3) {
                        aVar = (p091gb.a) this.f56883l;
                        n13 = (N) this.f56882k;
                        k11 = (K) this.f56881j;
                        p337za.s.b(obj);
                        try {
                            k11.f47254a = true;
                            G g11 = G.f62060a;
                            aVar.g(null);
                            t10 = n13.f47257a;
                            iHashCode = t10 != null ? t10.hashCode() : 0;
                            p275v0.s sVarR2 = this.f56888q.r();
                            this.f56881j = t10;
                            this.f56882k = null;
                            this.f56883l = null;
                            this.f56886o = iHashCode;
                            this.f56887p = 4;
                            objA = sVarR2.a(this);
                            if (objA != objF) {
                                obj = objA;
                                obj2 = t10;
                                i10 = iHashCode;
                            }
                            return objF;
                        } catch (Throwable th) {
                            aVar.g(null);
                            throw th;
                        }
                    }
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = this.f56886o;
                    obj2 = this.f56881j;
                    p337za.s.b(obj);
                }
                return new C5345e(obj2, i10, ((Number) obj).intValue());
                n10.f47257a = (T) ((C5345e) obj).c();
                a aVar4 = new a(aVarB, k10, n11, this.f56888q);
                List list = ((b) this.f56889r).initTasks;
                if (list != null) {
                    it = list.iterator();
                    aVar2 = aVarB;
                    k12 = k10;
                    n12 = n11;
                    aVar3 = aVar4;
                    while (it.hasNext()) {
                        pVar = (Ka.p) it.next();
                        this.f56881j = aVar2;
                        this.f56882k = k12;
                        this.f56883l = n12;
                        this.f56884m = aVar3;
                        this.f56885n = it;
                        this.f56887p = 2;
                        if (pVar.invoke(aVar3, this) == objF) {
                            return objF;
                        }
                    }
                    n11 = n12;
                    k11 = k12;
                    aVar = aVar2;
                } else {
                    k11 = k10;
                    aVar = aVarB;
                }
                ((b) this.f56889r).initTasks = null;
                this.f56881j = k11;
                this.f56882k = n11;
                this.f56883l = aVar;
                this.f56884m = null;
                this.f56885n = null;
                this.f56887p = 3;
                if (aVar.d(null, this) != objF) {
                    n13 = n11;
                    k11.f47254a = true;
                    G g12 = G.f62060a;
                    aVar.g(null);
                    t10 = n13.f47257a;
                    if (t10 != null) {
                    }
                    p275v0.s sVarR3 = this.f56888q.r();
                    this.f56881j = t10;
                    this.f56882k = null;
                    this.f56883l = null;
                    this.f56886o = iHashCode;
                    this.f56887p = 4;
                    objA = sVarR3.a(this);
                    if (objA != objF) {
                        obj = objA;
                        obj2 = t10;
                        i10 = iHashCode;
                        return new C5345e(obj2, i10, ((Number) obj).intValue());
                    }
                }
                return objF;
            }
        }

        public b(C5350j c5350j, List<? extends Ka.p<? super p275v0.r<T>, ? super Ca.e<? super G>, ? extends Object>> initTasksList) {
            C4448t.f(initTasksList, "initTasksList");
            this.f56876d = c5350j;
            this.initTasks = C4423q.c1(initTasksList);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x006d  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
        
            if (r7 == r1) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0078, code lost:
        
            if (r7 == r1) goto L27;
         */
        @Override // p275v0.y
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        protected Object b(Ca.e<? super G> eVar) throws CorruptionException {
            a aVar;
            C5345e c5345e;
            if (eVar instanceof a) {
                aVar = (a) eVar;
                int i10 = aVar.f56880m;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f56880m = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, eVar);
                }
            } else {
                aVar = new a(this, eVar);
            }
            Object objY = aVar.f56878k;
            Object objF = Da.b.f();
            int i11 = aVar.f56880m;
            if (i11 == 0) {
                p337za.s.b(objY);
                List<? extends Ka.p<? super p275v0.r<T>, ? super Ca.e<? super G>, ? extends Object>> list = this.initTasks;
                if (list != null) {
                    C4448t.c(list);
                    if (list.isEmpty()) {
                        C5350j<T> c5350j = this.f56876d;
                        aVar.f56877j = this;
                        aVar.f56880m = 1;
                        objY = c5350j.y(false, aVar);
                    } else {
                        p275v0.s sVarR = this.f56876d.r();
                        C0533b c0533b = new C0533b(this.f56876d, this, null);
                        aVar.f56877j = this;
                        aVar.f56880m = 2;
                        objY = sVarR.c(c0533b, aVar);
                    }
                } else {
                    C5350j<T> c5350j2 = this.f56876d;
                    aVar.f56877j = this;
                    aVar.f56880m = 1;
                    objY = c5350j2.y(false, aVar);
                }
                return objF;
            }
            if (i11 == 1) {
                this = (b) aVar.f56877j;
                p337za.s.b(objY);
                c5345e = (C5345e) objY;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (b) aVar.f56877j;
                p337za.s.b(objY);
                c5345e = (C5345e) objY;
            }
            ((C5350j) this.f56876d).inMemoryCache.c(c5345e);
            return G.f62060a;
        }
    }

    /* JADX INFO: renamed from: v0.j$c */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lv0/s;", "a", "()Lv0/s;"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0})
    static final class c extends AbstractC4450v implements Ka.a<p275v0.s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C5350j<T> f56902a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(C5350j<T> c5350j) {
            super(0);
            this.f56902a = c5350j;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p275v0.s invoke() {
            return this.f56902a.s().getCoordinator();
        }
    }

    /* JADX INFO: renamed from: v0.j$d */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$data$1", f = "DataStoreImpl.kt", l = {72, 74, 100}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lab/e;", "Lza/G;", "<anonymous>", "(Lab/e;)V"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0})
    static final class d extends p144kotlin.coroutines.jvm.internal.l implements Ka.p<p012ab.e<? super T>, Ca.e<? super G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f56903j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f56904k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private /* synthetic */ Object f56905l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ C5350j<T> f56906m;

        /* JADX INFO: renamed from: v0.j$d$a */
        /* JADX INFO: compiled from: DataStoreImpl.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$data$1$1", f = "DataStoreImpl.kt", l = {102}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lab/e;", "Lv0/C;", "Lza/G;", "<anonymous>", "(Lab/e;)V"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0})
        static final class a extends p144kotlin.coroutines.jvm.internal.l implements Ka.p<p012ab.e<? super C<T>>, Ca.e<? super G>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f56907j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ C5350j<T> f56908k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C5350j<T> c5350j, Ca.e<? super a> eVar) {
                super(2, eVar);
                this.f56908k = c5350j;
            }

            @Override // Ka.p
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(p012ab.e<? super C<T>> eVar, Ca.e<? super G> eVar2) {
                return ((a) create(eVar, eVar2)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
                return new a(this.f56908k, eVar);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = Da.b.f();
                int i10 = this.f56907j;
                if (i10 == 0) {
                    p337za.s.b(obj);
                    C5350j<T> c5350j = this.f56908k;
                    this.f56907j = 1;
                    if (c5350j.u(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p337za.s.b(obj);
                }
                return G.f62060a;
            }
        }

        /* JADX INFO: renamed from: v0.j$d$b */
        /* JADX INFO: compiled from: DataStoreImpl.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$data$1$2", f = "DataStoreImpl.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lv0/C;", "it", "", "<anonymous>", "(Lv0/C;)Z"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0})
        static final class b extends p144kotlin.coroutines.jvm.internal.l implements Ka.p<C<T>, Ca.e<? super Boolean>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f56909j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            /* synthetic */ Object f56910k;

            b(Ca.e<? super b> eVar) {
                super(2, eVar);
            }

            @Override // Ka.p
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(C<T> c10, Ca.e<? super Boolean> eVar) {
                return ((b) create(c10, eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
                b bVar = new b(eVar);
                bVar.f56910k = obj;
                return bVar;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f56909j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p337za.s.b(obj);
                return p144kotlin.coroutines.jvm.internal.b.a(!(((C) this.f56910k) instanceof p275v0.q));
            }
        }

        /* JADX INFO: renamed from: v0.j$d$c */
        /* JADX INFO: compiled from: DataStoreImpl.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$data$1$3", f = "DataStoreImpl.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lv0/C;", "it", "", "<anonymous>", "(Lv0/C;)Z"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0})
        static final class c extends p144kotlin.coroutines.jvm.internal.l implements Ka.p<C<T>, Ca.e<? super Boolean>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f56911j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            /* synthetic */ Object f56912k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ C<T> f56913l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(C<T> c10, Ca.e<? super c> eVar) {
                super(2, eVar);
                this.f56913l = c10;
            }

            @Override // Ka.p
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(C<T> c10, Ca.e<? super Boolean> eVar) {
                return ((c) create(c10, eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
                c cVar = new c(this.f56913l, eVar);
                cVar.f56912k = obj;
                return cVar;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f56911j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p337za.s.b(obj);
                C c10 = (C) this.f56912k;
                return p144kotlin.coroutines.jvm.internal.b.a((c10 instanceof C5345e) && c10.getVersion() <= this.f56913l.getVersion());
            }
        }

        /* JADX INFO: renamed from: v0.j$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DataStoreImpl.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$data$1$5", f = "DataStoreImpl.kt", l = {116}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lab/e;", "", "it", "Lza/G;", "<anonymous>", "(Lab/e;Ljava/lang/Throwable;)V"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0})
        static final class C0535d extends p144kotlin.coroutines.jvm.internal.l implements Ka.q<p012ab.e<? super T>, Throwable, Ca.e<? super G>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f56914j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ C5350j<T> f56915k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0535d(C5350j<T> c5350j, Ca.e<? super C0535d> eVar) {
                super(3, eVar);
                this.f56915k = c5350j;
            }

            @Override // Ka.q
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(p012ab.e<? super T> eVar, Throwable th, Ca.e<? super G> eVar2) {
                return new C0535d(this.f56915k, eVar2).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = Da.b.f();
                int i10 = this.f56914j;
                if (i10 == 0) {
                    p337za.s.b(obj);
                    C5350j<T> c5350j = this.f56915k;
                    this.f56914j = 1;
                    if (c5350j.p(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p337za.s.b(obj);
                }
                return G.f62060a;
            }
        }

        /* JADX INFO: renamed from: v0.j$d$e */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
        public static final class e implements p012ab.d<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p012ab.d f56916a;

            /* JADX INFO: renamed from: v0.j$d$e$a */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", "Lza/G;", "emit", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0})
            public static final class a<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f56917a;

                /* JADX INFO: renamed from: v0.j$d$e$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2", f = "DataStoreImpl.kt", l = {223}, m = "emit")
                @Metadata(k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
                public static final class C0536a extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f56918j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f56919k;

                    public C0536a(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f56918j = obj;
                        this.f56919k |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(p012ab.e eVar) {
                    this.f56917a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) throws Throwable {
                    C0536a c0536a;
                    if (eVar instanceof C0536a) {
                        c0536a = (C0536a) eVar;
                        int i10 = c0536a.f56919k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0536a.f56919k = i10 - Integer.MIN_VALUE;
                        } else {
                            c0536a = new C0536a(eVar);
                        }
                    } else {
                        c0536a = new C0536a(eVar);
                    }
                    Object obj2 = c0536a.f56918j;
                    Object objF = Da.b.f();
                    int i11 = c0536a.f56919k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f56917a;
                        C c10 = (C) obj;
                        if (c10 instanceof p275v0.w) {
                            throw ((p275v0.w) c10).getReadException();
                        }
                        if (!(c10 instanceof C5345e)) {
                            if (c10 instanceof p275v0.q ? true : c10 instanceof G) {
                                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        Object objC = ((C5345e) c10).c();
                        c0536a.f56919k = 1;
                        if (eVar2.emit(objC, c0536a) == objF) {
                            return objF;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return G.f62060a;
                }
            }

            public e(p012ab.d dVar) {
                this.f56916a = dVar;
            }

            @Override // p012ab.d
            public Object collect(p012ab.e eVar, Ca.e eVar2) {
                Object objCollect = this.f56916a.collect(new a(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : G.f62060a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(C5350j<T> c5350j, Ca.e<? super d> eVar) {
            super(2, eVar);
            this.f56906m = c5350j;
        }

        @Override // Ka.p
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p012ab.e<? super T> eVar, Ca.e<? super G> eVar2) {
            return ((d) create(eVar, eVar2)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            d dVar = new d(this.f56906m, eVar);
            dVar.f56905l = obj;
            return dVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x00bb, code lost:
        
            if (p012ab.f.i(r1, r9, r8) == r0) goto L33;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4, types: [ab.e, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v6, types: [ab.e] */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r3v12 */
        /* JADX WARN: Type inference failed for: r3v15 */
        /* JADX WARN: Type inference failed for: r3v5 */
        @Override // p144kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            ?? r10;
            C c10;
            ?? r11;
            C c11;
            ?? r12;
            Object objF = Da.b.f();
            int i10 = this.f56904k;
            if (i10 == 0) {
                p337za.s.b(obj);
                p012ab.e eVar = (p012ab.e) this.f56905l;
                C5350j<T> c5350j = this.f56906m;
                this.f56905l = eVar;
                this.f56904k = 1;
                Object objZ = c5350j.z(false, this);
                if (objZ != objF) {
                    r10 = eVar;
                    obj = objZ;
                }
                return objF;
            }
            if (i10 == 1) {
                p012ab.e eVar2 = (p012ab.e) this.f56905l;
                p337za.s.b(obj);
                r10 = eVar2;
            } else if (i10 == 2) {
                c11 = (C) this.f56903j;
                p012ab.e eVar3 = (p012ab.e) this.f56905l;
                p337za.s.b(obj);
                r11 = eVar3;
                c10 = c11;
                r12 = r11;
                r12 = r10;
                p012ab.d dVarN = p012ab.f.n(new e(p012ab.f.g(p012ab.f.p(p012ab.f.o(((C5350j) this.f56906m).inMemoryCache.b(), new a(this.f56906m, null)), new b(null)), new c(c10, null))), new C0535d(this.f56906m, null));
                this.f56905l = null;
                this.f56903j = null;
                this.f56904k = 3;
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p337za.s.b(obj);
            }
            return G.f62060a;
            c10 = (C) obj;
            if (c10 instanceof C5345e) {
                Object objC = ((C5345e) c10).c();
                this.f56905l = r10;
                this.f56903j = c10;
                this.f56904k = 2;
                if (r10.emit(objC, this) != objF) {
                    r11 = r10;
                    c11 = c10;
                    c10 = c11;
                    r12 = r11;
                    r12 = r10;
                    p012ab.d dVarN2 = p012ab.f.n(new e(p012ab.f.g(p012ab.f.p(p012ab.f.o(((C5350j) this.f56906m).inMemoryCache.b(), new a(this.f56906m, null)), new b(null)), new c(c10, null))), new C0535d(this.f56906m, null));
                    this.f56905l = null;
                    this.f56903j = null;
                    this.f56904k = 3;
                }
            } else {
                if (c10 instanceof G) {
                    throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                }
                if (c10 instanceof p275v0.w) {
                    throw ((p275v0.w) c10).getReadException();
                }
                if (c10 instanceof p275v0.q) {
                    r12 = r10;
                    return G.f62060a;
                }
                r12 = r10;
                p012ab.d dVarN3 = p012ab.f.n(new e(p012ab.f.g(p012ab.f.p(p012ab.f.o(((C5350j) this.f56906m).inMemoryCache.b(), new a(this.f56906m, null)), new b(null)), new c(c10, null))), new C0535d(this.f56906m, null));
                this.f56905l = null;
                this.f56903j = null;
                this.f56904k = 3;
            }
            return objF;
        }
    }

    /* JADX INFO: renamed from: v0.j$e */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {544}, m = "decrementCollector")
    @Metadata(k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class e extends p144kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f56921j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f56922k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f56923l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ C5350j<T> f56924m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f56925n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(C5350j<T> c5350j, Ca.e<? super e> eVar) {
            super(eVar);
            this.f56924m = c5350j;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f56923l = obj;
            this.f56925n |= Integer.MIN_VALUE;
            return this.f56924m.p(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: v0.j$f */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$doWithWriteFileLock$3", f = "DataStoreImpl.kt", l = {416}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0002H\u008a@"}, d2 = {"<anonymous>", "R", "T"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class f<R> extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super R>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f56926j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Ka.l<Ca.e<? super R>, Object> f56927k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(Ka.l<? super Ca.e<? super R>, ? extends Object> lVar, Ca.e<? super f> eVar) {
            super(1, eVar);
            this.f56927k = lVar;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new f(this.f56927k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super R> eVar) {
            return ((f) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = Da.b.f();
            int i10 = this.f56926j;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p337za.s.b(obj);
                return obj;
            }
            p337za.s.b(obj);
            Ka.l<Ca.e<? super R>, Object> lVar = this.f56927k;
            this.f56926j = 1;
            Object objInvoke = lVar.invoke(this);
            return objInvoke == objF ? objF : objInvoke;
        }
    }

    /* JADX INFO: renamed from: v0.j$g */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {237, 243, 246}, m = "handleUpdate")
    @Metadata(k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class g extends p144kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f56928j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f56929k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f56930l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f56931m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ C5350j<T> f56932n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f56933o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(C5350j<T> c5350j, Ca.e<? super g> eVar) {
            super(eVar);
            this.f56932n = c5350j;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f56931m = obj;
            this.f56933o |= Integer.MIN_VALUE;
            return this.f56932n.t(null, this);
        }
    }

    /* JADX INFO: renamed from: v0.j$h */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {544}, m = "incrementCollector")
    @Metadata(k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class h extends p144kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f56934j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f56935k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f56936l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ C5350j<T> f56937m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f56938n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(C5350j<T> c5350j, Ca.e<? super h> eVar) {
            super(eVar);
            this.f56937m = c5350j;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f56936l = obj;
            this.f56938n |= Integer.MIN_VALUE;
            return this.f56937m.u(this);
        }
    }

    /* JADX INFO: renamed from: v0.j$i */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$incrementCollector$2$1", f = "DataStoreImpl.kt", l = {134, 135}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "LXa/L;", "Lza/G;", "<anonymous>", "(LXa/L;)V"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0})
    static final class i extends p144kotlin.coroutines.jvm.internal.l implements Ka.p<L, Ca.e<? super G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f56939j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ C5350j<T> f56940k;

        /* JADX INFO: renamed from: v0.j$i$a */
        /* JADX INFO: compiled from: DataStoreImpl.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lza/G;", "it", "b", "(Lza/G;LCa/e;)Ljava/lang/Object;"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0})
        static final class a<T> implements p012ab.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C5350j<T> f56941a;

            a(C5350j<T> c5350j) {
                this.f56941a = c5350j;
            }

            @Override // p012ab.e
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(G g10, Ca.e<? super G> eVar) {
                if (((C5350j) this.f56941a).inMemoryCache.a() instanceof p275v0.q) {
                    return G.f62060a;
                }
                Object objW = this.f56941a.w(true, eVar);
                return objW == Da.b.f() ? objW : G.f62060a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(C5350j<T> c5350j, Ca.e<? super i> eVar) {
            super(2, eVar);
            this.f56940k = c5350j;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            return new i(this.f56940k, eVar);
        }

        @Override // Ka.p
        public final Object invoke(L l10, Ca.e<? super G> eVar) {
            return ((i) create(l10, eVar)).invokeSuspend(G.f62060a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
        
            if (r5.collect(r1, r4) == r0) goto L15;
         */
        @Override // p144kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objF = Da.b.f();
            int i10 = this.f56939j;
            if (i10 == 0) {
                p337za.s.b(obj);
                b bVar = ((C5350j) this.f56940k).readAndInit;
                this.f56939j = 1;
                if (bVar.a(this) != objF) {
                }
                return objF;
            }
            if (i10 == 1) {
                p337za.s.b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p337za.s.b(obj);
            }
            return G.f62060a;
            p012ab.d dVarF = p012ab.f.f(this.f56940k.r().b());
            a aVar = new a(this.f56940k);
            this.f56939j = 2;
        }
    }

    /* JADX INFO: renamed from: v0.j$j, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {264, 266}, m = "readAndInitOrPropagateAndThrowFailure")
    @Metadata(k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class C0537j extends p144kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f56942j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f56943k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f56944l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ C5350j<T> f56945m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f56946n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0537j(C5350j<T> c5350j, Ca.e<? super C0537j> eVar) {
            super(eVar);
            this.f56945m = c5350j;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f56944l = obj;
            this.f56946n |= Integer.MIN_VALUE;
            return this.f56945m.v(this);
        }
    }

    /* JADX INFO: renamed from: v0.j$k */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {287, 296, 304}, m = "readDataAndUpdateCache")
    @Metadata(k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class k extends p144kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f56947j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f56948k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f56949l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f56950m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ C5350j<T> f56951n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f56952o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(C5350j<T> c5350j, Ca.e<? super k> eVar) {
            super(eVar);
            this.f56951n = c5350j;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f56950m = obj;
            this.f56952o |= Integer.MIN_VALUE;
            return this.f56951n.w(false, this);
        }
    }

    /* JADX INFO: renamed from: v0.j$l */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$3", f = "DataStoreImpl.kt", l = {298, 300}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00020\u00030\u0001\"\u0004\b\u0000\u0010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lza/q;", "Lv0/C;", "", "<anonymous>", "()Lza/q;"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0})
    static final class l extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p337za.q<? extends C<T>, ? extends Boolean>>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f56953j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f56954k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ C5350j<T> f56955l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(C5350j<T> c5350j, Ca.e<? super l> eVar) {
            super(1, eVar);
            this.f56955l = c5350j;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new l(this.f56955l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p337za.q<? extends C<T>, Boolean>> eVar) {
            return ((l) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            C wVar;
            Object objF = Da.b.f();
            int i10 = this.f56954k;
            try {
                if (i10 == 0) {
                    p337za.s.b(obj);
                    C5350j<T> c5350j = this.f56955l;
                    this.f56954k = 1;
                    obj = c5350j.y(true, this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = (Throwable) this.f56953j;
                        p337za.s.b(obj);
                        wVar = new p275v0.w(th, ((Number) obj).intValue());
                        return p337za.w.a(wVar, p144kotlin.coroutines.jvm.internal.b.a(true));
                    }
                    p337za.s.b(obj);
                }
                wVar = (C) obj;
            } catch (Throwable th2) {
                p275v0.s sVarR = this.f56955l.r();
                this.f56953j = th2;
                this.f56954k = 2;
                Object objA = sVarR.a(this);
                if (objA != objF) {
                    obj = objA;
                    th = th2;
                }
                return objF;
            }
            return p337za.w.a(wVar, p144kotlin.coroutines.jvm.internal.b.a(true));
        }
    }

    /* JADX INFO: renamed from: v0.j$m */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$4", f = "DataStoreImpl.kt", l = {306, 309}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u00020\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "", "locked", "Lza/q;", "Lv0/C;", "<anonymous>", "(Z)Lza/q;"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0})
    static final class m extends p144kotlin.coroutines.jvm.internal.l implements Ka.p<Boolean, Ca.e<? super p337za.q<? extends C<T>, ? extends Boolean>>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f56956j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f56957k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ boolean f56958l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ C5350j<T> f56959m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ int f56960n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(C5350j<T> c5350j, int i10, Ca.e<? super m> eVar) {
            super(2, eVar);
            this.f56959m = c5350j;
            this.f56960n = i10;
        }

        public final Object b(boolean z10, Ca.e<? super p337za.q<? extends C<T>, Boolean>> eVar) {
            return ((m) create(Boolean.valueOf(z10), eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            m mVar = new m(this.f56959m, this.f56960n, eVar);
            mVar.f56958l = ((Boolean) obj).booleanValue();
            return mVar;
        }

        @Override // Ka.p
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Object obj) {
            return b(bool.booleanValue(), (Ca.e) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v9 */
        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            int iIntValue;
            Throwable th;
            boolean z10;
            C wVar;
            ?? r10;
            ?? r11;
            Object objF = Da.b.f();
            ?? r12 = this.f56957k;
            try {
                if (r12 == 0) {
                    p337za.s.b(obj);
                    boolean z11 = this.f56958l;
                    C5350j<T> c5350j = this.f56959m;
                    this.f56958l = z11;
                    this.f56957k = 1;
                    obj = c5350j.y(z11, this);
                    r12 = z11;
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (r12 != 1) {
                        if (r12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z10 = this.f56958l;
                        th = (Throwable) this.f56956j;
                        p337za.s.b(obj);
                        iIntValue = ((Number) obj).intValue();
                        r11 = z10;
                        wVar = new p275v0.w(th, iIntValue);
                        r10 = r11;
                        return p337za.w.a(wVar, p144kotlin.coroutines.jvm.internal.b.a(r10));
                    }
                    boolean z12 = this.f56958l;
                    p337za.s.b(obj);
                    r12 = z12;
                }
                wVar = (C) obj;
                r10 = r12;
            } catch (Throwable th2) {
                if (r12 != 0) {
                    p275v0.s sVarR = this.f56959m.r();
                    this.f56956j = th2;
                    this.f56958l = r12;
                    this.f56957k = 2;
                    Object objA = sVarR.a(this);
                    if (objA != objF) {
                        obj = objA;
                        th = th2;
                        z10 = r12 == true ? 1 : 0;
                    }
                    return objF;
                }
                iIntValue = this.f56960n;
                th = th2;
                r11 = r12;
            }
            return p337za.w.a(wVar, p144kotlin.coroutines.jvm.internal.b.a(r10));
        }
    }

    /* JADX INFO: renamed from: v0.j$n */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {365, 366, 368, 369, 380, 384}, m = "readDataOrHandleCorruption")
    @Metadata(k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class n extends p144kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f56961j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f56962k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f56963l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Object f56964m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f56965n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f56966o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f56967p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ C5350j<T> f56968q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f56969r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(C5350j<T> c5350j, Ca.e<? super n> eVar) {
            super(eVar);
            this.f56968q = c5350j;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f56967p = obj;
            this.f56969r |= Integer.MIN_VALUE;
            return this.f56968q.y(false, this);
        }
    }

    /* JADX INFO: renamed from: v0.j$o */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2", f = "DataStoreImpl.kt", l = {370, 371}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "locked", "Lv0/e;", "<anonymous>", "(Z)Lv0/e;"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0})
    static final class o extends p144kotlin.coroutines.jvm.internal.l implements Ka.p<Boolean, Ca.e<? super C5345e<T>>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f56970j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f56971k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ boolean f56972l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ C5350j<T> f56973m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ int f56974n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(C5350j<T> c5350j, int i10, Ca.e<? super o> eVar) {
            super(2, eVar);
            this.f56973m = c5350j;
            this.f56974n = i10;
        }

        public final Object b(boolean z10, Ca.e<? super C5345e<T>> eVar) {
            return ((o) create(Boolean.valueOf(z10), eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            o oVar = new o(this.f56973m, this.f56974n, eVar);
            oVar.f56972l = ((Boolean) obj).booleanValue();
            return oVar;
        }

        @Override // Ka.p
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Object obj) {
            return b(bool.booleanValue(), (Ca.e) obj);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x005a  */
        /* JADX WARN: Code duplicated, block: B:23:0x005f  */
        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            int iIntValue;
            Object obj2;
            int iHashCode;
            Object objF = Da.b.f();
            int i10 = this.f56971k;
            if (i10 == 0) {
                p337za.s.b(obj);
                z10 = this.f56972l;
                C5350j<T> c5350j = this.f56973m;
                this.f56972l = z10;
                this.f56971k = 1;
                obj = c5350j.x(this);
                if (obj != objF) {
                }
                return objF;
            }
            if (i10 == 1) {
                z10 = this.f56972l;
                p337za.s.b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f56970j;
                p337za.s.b(obj);
            }
            iIntValue = ((Number) obj).intValue();
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new C5345e(obj2, iHashCode, iIntValue);
            if (z10) {
                p275v0.s sVarR = this.f56973m.r();
                this.f56970j = obj;
                this.f56971k = 2;
                Object objA = sVarR.a(this);
                if (objA != objF) {
                    Object obj3 = obj;
                    obj = objA;
                    obj2 = obj3;
                    iIntValue = ((Number) obj).intValue();
                }
                return objF;
            }
            Object obj4 = obj;
            iIntValue = this.f56974n;
            obj2 = obj4;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new C5345e(obj2, iHashCode, iIntValue);
        }
    }

    /* JADX INFO: renamed from: v0.j$p */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$3", f = "DataStoreImpl.kt", l = {387, 388, 390}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lza/G;", "<anonymous>", "()V"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0})
    static final class p extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f56975j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f56976k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ N<T> f56977l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ C5350j<T> f56978m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ M f56979n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(N<T> n10, C5350j<T> c5350j, M m10, Ca.e<? super p> eVar) {
            super(1, eVar);
            this.f56977l = n10;
            this.f56978m = c5350j;
            this.f56979n = m10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new p(this.f56977l, this.f56978m, this.f56979n, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super G> eVar) {
            return ((p) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            M m10;
            N<T> n10;
            M m11;
            Object objF = Da.b.f();
            int i10 = this.f56976k;
            try {
                if (i10 == 0) {
                    p337za.s.b(obj);
                    n10 = this.f56977l;
                    C5350j<T> c5350j = this.f56978m;
                    this.f56975j = n10;
                    this.f56976k = 1;
                    obj = (T) c5350j.x(this);
                    if (obj == objF) {
                    }
                    return objF;
                }
                if (i10 == 1) {
                    n10 = (N) this.f56975j;
                    p337za.s.b(obj);
                } else {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        m10 = (M) this.f56975j;
                        p337za.s.b(obj);
                        m10.f47256a = ((Number) obj).intValue();
                        return G.f62060a;
                    }
                    m11 = (M) this.f56975j;
                    p337za.s.b(obj);
                }
                m11.f47256a = ((Number) obj).intValue();
                return G.f62060a;
                n10.f47257a = (T) obj;
                m11 = this.f56979n;
                p275v0.s sVarR = this.f56978m.r();
                this.f56975j = m11;
                this.f56976k = 2;
                obj = (T) sVarR.a(this);
                if (obj == objF) {
                    return objF;
                }
                m11.f47256a = ((Number) obj).intValue();
            } catch (CorruptionException unused) {
                M m12 = this.f56979n;
                C5350j<T> c5350j2 = this.f56978m;
                T t10 = this.f56977l.f47257a;
                this.f56975j = m12;
                this.f56976k = 3;
                Object objB = c5350j2.B(t10, true, this);
                if (objB != objF) {
                    obj = (T) objB;
                    m10 = m12;
                }
                return objF;
            }
            return G.f62060a;
        }
    }

    /* JADX INFO: renamed from: v0.j$q */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$readState$2", f = "DataStoreImpl.kt", l = {218, 226}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "LXa/L;", "Lv0/C;", "<anonymous>", "(LXa/L;)Lv0/C;"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0})
    static final class q extends p144kotlin.coroutines.jvm.internal.l implements Ka.p<L, Ca.e<? super C<T>>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f56980j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ C5350j<T> f56981k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f56982l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(C5350j<T> c5350j, boolean z10, Ca.e<? super q> eVar) {
            super(2, eVar);
            this.f56981k = c5350j;
            this.f56982l = z10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            return new q(this.f56981k, this.f56982l, eVar);
        }

        @Override // Ka.p
        public final Object invoke(L l10, Ca.e<? super C<T>> eVar) {
            return ((q) create(l10, eVar)).invokeSuspend(G.f62060a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
        
            if (r5 == r0) goto L20;
         */
        @Override // p144kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objF = Da.b.f();
            int i10 = this.f56980j;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        p337za.s.b(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj);
                    }
                    return (C) obj;
                }
                p337za.s.b(obj);
                if (((C5350j) this.f56981k).inMemoryCache.a() instanceof p275v0.q) {
                    return ((C5350j) this.f56981k).inMemoryCache.a();
                }
                C5350j<T> c5350j = this.f56981k;
                this.f56980j = 1;
                if (c5350j.v(this) != objF) {
                }
                return objF;
                C5350j<T> c5350j2 = this.f56981k;
                boolean z10 = this.f56982l;
                this.f56980j = 2;
                obj = c5350j2.w(z10, this);
            } catch (Throwable th) {
                return new p275v0.w(th, -1);
            }
        }
    }

    /* JADX INFO: renamed from: v0.j$r */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lv0/E;", "a", "()Lv0/E;"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0})
    static final class r extends AbstractC4450v implements Ka.a<E<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C5350j<T> f56983a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(C5350j<T> c5350j) {
            super(0);
            this.f56983a = c5350j;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final E<T> invoke() {
            return ((C5350j) this.f56983a).storage.a();
        }
    }

    /* JADX INFO: renamed from: v0.j$s */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2", f = "DataStoreImpl.kt", l = {330, 331, 337}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\u008a@"}, d2 = {"<anonymous>", "T"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class s extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super T>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f56984j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f56985k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ C5350j<T> f56986l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Ca.i f56987m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Ka.p<T, Ca.e<? super T>, Object> f56988n;

        /* JADX INFO: renamed from: v0.j$s$a */
        /* JADX INFO: compiled from: DataStoreImpl.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2$newData$1", f = "DataStoreImpl.kt", l = {331}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "LXa/L;", "<anonymous>"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0})
        static final class a extends p144kotlin.coroutines.jvm.internal.l implements Ka.p<L, Ca.e<? super T>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f56989j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ Ka.p<T, Ca.e<? super T>, Object> f56990k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ C5345e<T> f56991l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Ka.p<? super T, ? super Ca.e<? super T>, ? extends Object> pVar, C5345e<T> c5345e, Ca.e<? super a> eVar) {
                super(2, eVar);
                this.f56990k = pVar;
                this.f56991l = c5345e;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
                return new a(this.f56990k, this.f56991l, eVar);
            }

            @Override // Ka.p
            public final Object invoke(L l10, Ca.e<? super T> eVar) {
                return ((a) create(l10, eVar)).invokeSuspend(G.f62060a);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to v0.j$s$a for r3v3 'this'  java.lang.Object
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // p144kotlin.coroutines.jvm.internal.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                /*
                    r3 = this;
                    java.lang.Object r0 = Da.b.f()
                    int r1 = r3.f56989j
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    p337za.s.b(r4)
                    return r4
                Lf:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L17:
                    p337za.s.b(r4)
                    Ka.p<T, Ca.e<? super T>, java.lang.Object> r4 = r3.f56990k
                    v0.e<T> r1 = r3.f56991l
                    java.lang.Object r1 = r1.c()
                    r3.f56989j = r2
                    java.lang.Object r3 = r4.invoke(r1, r3)
                    if (r3 != r0) goto L2b
                    return r0
                L2b:
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: p275v0.C5350j.s.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        s(C5350j<T> c5350j, Ca.i iVar, Ka.p<? super T, ? super Ca.e<? super T>, ? extends Object> pVar, Ca.e<? super s> eVar) {
            super(1, eVar);
            this.f56986l = c5350j;
            this.f56987m = iVar;
            this.f56988n = pVar;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new s(this.f56986l, this.f56987m, this.f56988n, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super T> eVar) {
            return ((s) create(eVar)).invokeSuspend(G.f62060a);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type Ca.e to v0.j$s for r8v4 'this'  Ca.e
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // p144kotlin.coroutines.jvm.internal.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = Da.b.f()
                int r1 = r8.f56985k
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2b
                if (r1 == r4) goto L27
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r8 = r8.f56984j
                p337za.s.b(r9)
                return r8
            L17:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1f:
                java.lang.Object r1 = r8.f56984j
                v0.e r1 = (p275v0.C5345e) r1
                p337za.s.b(r9)
                goto L51
            L27:
                p337za.s.b(r9)
                goto L39
            L2b:
                p337za.s.b(r9)
                v0.j<T> r9 = r8.f56986l
                r8.f56985k = r4
                java.lang.Object r9 = p275v0.C5350j.n(r9, r4, r8)
                if (r9 != r0) goto L39
                goto L6a
            L39:
                r1 = r9
                v0.e r1 = (p275v0.C5345e) r1
                Ca.i r9 = r8.f56987m
                v0.j$s$a r5 = new v0.j$s$a
                Ka.p<T, Ca.e<? super T>, java.lang.Object> r6 = r8.f56988n
                r7 = 0
                r5.<init>(r6, r1, r7)
                r8.f56984j = r1
                r8.f56985k = r3
                java.lang.Object r9 = Xa.C2053i.g(r9, r5, r8)
                if (r9 != r0) goto L51
                goto L6a
            L51:
                r1.b()
                java.lang.Object r1 = r1.c()
                boolean r1 = p144kotlin.jvm.internal.C4448t.a(r1, r9)
                if (r1 != 0) goto L6b
                v0.j<T> r1 = r8.f56986l
                r8.f56984j = r9
                r8.f56985k = r2
                java.lang.Object r8 = r1.B(r9, r4, r8)
                if (r8 != r0) goto L6b
            L6a:
                return r0
            L6b:
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: p275v0.C5350j.s.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: v0.j$t */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$updateData$2", f = "DataStoreImpl.kt", l = {169}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "LXa/L;", "<anonymous>"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0})
    static final class t extends p144kotlin.coroutines.jvm.internal.l implements Ka.p<L, Ca.e<? super T>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f56992j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f56993k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ C5350j<T> f56994l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Ka.p<T, Ca.e<? super T>, Object> f56995m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        t(C5350j<T> c5350j, Ka.p<? super T, ? super Ca.e<? super T>, ? extends Object> pVar, Ca.e<? super t> eVar) {
            super(2, eVar);
            this.f56994l = c5350j;
            this.f56995m = pVar;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            t tVar = new t(this.f56994l, this.f56995m, eVar);
            tVar.f56993k = obj;
            return tVar;
        }

        @Override // Ka.p
        public final Object invoke(L l10, Ca.e<? super T> eVar) {
            return ((t) create(l10, eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = Da.b.f();
            int i10 = this.f56992j;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p337za.s.b(obj);
                return obj;
            }
            p337za.s.b(obj);
            L l10 = (L) this.f56993k;
            InterfaceC2082x interfaceC2082xB = C2086z.b(null, 1, null);
            ((C5350j) this.f56994l).writeActor.e(new v0.v.a(this.f56995m, interfaceC2082xB, ((C5350j) this.f56994l).inMemoryCache.a(), l10.getCoroutineContext()));
            this.f56992j = 1;
            Object objL0 = interfaceC2082xB.L0(this);
            return objL0 == objF ? objF : objL0;
        }
    }

    /* JADX INFO: renamed from: v0.j$u */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "it", "Lza/G;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0})
    static final class u extends AbstractC4450v implements Ka.l<Throwable, G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C5350j<T> f56996a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(C5350j<T> c5350j) {
            super(1);
            this.f56996a = c5350j;
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(Throwable th) {
            invoke2(th);
            return G.f62060a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            if (th != null) {
                ((C5350j) this.f56996a).inMemoryCache.c(new p275v0.q(th));
            }
            if (((C5350j) this.f56996a).storageConnectionDelegate.isInitialized()) {
                this.f56996a.s().close();
            }
        }
    }

    /* JADX INFO: renamed from: v0.j$v */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "Lv0/v$a;", "msg", "", "ex", "Lza/G;", "a", "(Lv0/v$a;Ljava/lang/Throwable;)V"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0})
    static final class v extends AbstractC4450v implements Ka.p<v0.v.a<T>, Throwable, G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final v f56997a = new v();

        v() {
            super(2);
        }

        public final void a(v0.v.a<T> msg, Throwable th) {
            C4448t.f(msg, "msg");
            InterfaceC2082x<T> interfaceC2082xA = msg.a();
            if (th == null) {
                th = new CancellationException("DataStore scope was cancelled before updateData could complete");
            }
            interfaceC2082xA.W(th);
        }

        @Override // Ka.p
        public /* bridge */ /* synthetic */ G invoke(Object obj, Throwable th) {
            a((v0.v.a) obj, th);
            return G.f62060a;
        }
    }

    /* JADX INFO: renamed from: v0.j$w */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$writeActor$3", f = "DataStoreImpl.kt", l = {207}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lv0/v$a;", "msg", "Lza/G;", "<anonymous>", "(Lv0/v$a;)V"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0})
    static final class w extends p144kotlin.coroutines.jvm.internal.l implements Ka.p<v0.v.a<T>, Ca.e<? super G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f56998j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f56999k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ C5350j<T> f57000l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        w(C5350j<T> c5350j, Ca.e<? super w> eVar) {
            super(2, eVar);
            this.f57000l = c5350j;
        }

        @Override // Ka.p
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(v0.v.a<T> aVar, Ca.e<? super G> eVar) {
            return ((w) create(aVar, eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            w wVar = new w(this.f57000l, eVar);
            wVar.f56999k = obj;
            return wVar;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = Da.b.f();
            int i10 = this.f56998j;
            if (i10 == 0) {
                p337za.s.b(obj);
                v0.v.a aVar = (v0.v.a) this.f56999k;
                C5350j<T> c5350j = this.f57000l;
                this.f56998j = 1;
                if (c5350j.t(aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p337za.s.b(obj);
            }
            return G.f62060a;
        }
    }

    /* JADX INFO: renamed from: v0.j$x */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {348}, m = "writeData$datastore_core_release")
    @Metadata(k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class x extends p144kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f57001j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f57002k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ C5350j<T> f57003l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f57004m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        x(C5350j<T> c5350j, Ca.e<? super x> eVar) {
            super(eVar);
            this.f57003l = c5350j;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f57002k = obj;
            this.f57004m |= Integer.MIN_VALUE;
            return this.f57003l.B(null, false, this);
        }
    }

    /* JADX INFO: renamed from: v0.j$y */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$writeData$2", f = "DataStoreImpl.kt", l = {352, 353}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lv0/J;", "Lza/G;", "<anonymous>", "(Lv0/J;)V"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0})
    static final class y extends p144kotlin.coroutines.jvm.internal.l implements Ka.p<J<T>, Ca.e<? super G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f57005j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f57006k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private /* synthetic */ Object f57007l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ M f57008m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ C5350j<T> f57009n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ T f57010o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ boolean f57011p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(M m10, C5350j<T> c5350j, T t10, boolean z10, Ca.e<? super y> eVar) {
            super(2, eVar);
            this.f57008m = m10;
            this.f57009n = c5350j;
            this.f57010o = t10;
            this.f57011p = z10;
        }

        @Override // Ka.p
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(J<T> j10, Ca.e<? super G> eVar) {
            return ((y) create(j10, eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            y yVar = new y(this.f57008m, this.f57009n, this.f57010o, this.f57011p, eVar);
            yVar.f57007l = obj;
            return yVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x005a, code lost:
        
            if (r3.b(r7, r6) == r0) goto L16;
         */
        @Override // p144kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            M m10;
            J j10;
            Object objF = Da.b.f();
            int i10 = this.f57006k;
            if (i10 != 0) {
                if (i10 == 1) {
                    m10 = (M) this.f57005j;
                    j10 = (J) this.f57007l;
                    p337za.s.b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p337za.s.b(obj);
                }
                if (this.f57011p) {
                    p275v0.k kVar = ((C5350j) this.f57009n).inMemoryCache;
                    T t10 = this.f57010o;
                    kVar.c(new C5345e(t10, t10 != null ? t10.hashCode() : 0, this.f57008m.f47256a));
                }
                return G.f62060a;
            }
            p337za.s.b(obj);
            J j11 = (J) this.f57007l;
            m10 = this.f57008m;
            p275v0.s sVarR = this.f57009n.r();
            this.f57007l = j11;
            this.f57005j = m10;
            this.f57006k = 1;
            Object objD = sVarR.d(this);
            if (objD != objF) {
                j10 = j11;
                obj = objD;
            }
            return objF;
            m10.f47256a = ((Number) obj).intValue();
            T t11 = this.f57010o;
            this.f57007l = null;
            this.f57005j = null;
            this.f57006k = 2;
        }
    }

    public C5350j(D<T> storage, List<? extends Ka.p<? super p275v0.r<T>, ? super Ca.e<? super G>, ? extends Object>> initTasksList, InterfaceC5344d<T> corruptionHandler, L scope) {
        C4448t.f(storage, "storage");
        C4448t.f(initTasksList, "initTasksList");
        C4448t.f(corruptionHandler, "corruptionHandler");
        C4448t.f(scope, "scope");
        this.storage = storage;
        this.corruptionHandler = corruptionHandler;
        this.scope = scope;
        this.data = p012ab.f.m(new d(this, null));
        this.collectorMutex = p091gb.g.b(false, 1, null);
        this.inMemoryCache = new p275v0.k<>();
        this.readAndInit = new b(this, initTasksList);
        this.storageConnectionDelegate = p337za.l.a(new r(this));
        this.coordinator = p337za.l.a(new c(this));
        this.writeActor = new A<>(scope, new u(this), v.f56997a, new w(this, null));
    }

    private final Object A(Ka.p<? super T, ? super Ca.e<? super T>, ? extends Object> pVar, Ca.i iVar, Ca.e<? super T> eVar) {
        return r().c(new s(this, iVar, pVar, null), eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(Ca.e<? super G> eVar) {
        e eVar2;
        a aVar;
        if (eVar instanceof e) {
            eVar2 = (e) eVar;
            int i10 = eVar2.f56925n;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar2.f56925n = i10 - Integer.MIN_VALUE;
            } else {
                eVar2 = new e(this, eVar);
            }
        } else {
            eVar2 = new e(this, eVar);
        }
        Object obj = eVar2.f56923l;
        Object objF = Da.b.f();
        int i11 = eVar2.f56925n;
        if (i11 == 0) {
            p337za.s.b(obj);
            aVar = this.collectorMutex;
            eVar2.f56921j = this;
            eVar2.f56922k = aVar;
            eVar2.f56925n = 1;
            if (aVar.d(null, eVar2) == objF) {
                return objF;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a aVar2 = (a) eVar2.f56922k;
            C5350j<T> c5350j = (C5350j) eVar2.f56921j;
            p337za.s.b(obj);
            aVar = aVar2;
            this = c5350j;
        }
        try {
            int i12 = this.collectorCounter - 1;
            this.collectorCounter = i12;
            if (i12 == 0) {
                InterfaceC2085y0 interfaceC2085y0 = this.collectorJob;
                if (interfaceC2085y0 != null) {
                    InterfaceC2085y0.a.a(interfaceC2085y0, null, 1, null);
                }
                this.collectorJob = null;
            }
            G g10 = G.f62060a;
            return G.f62060a;
        } finally {
            aVar.g(null);
        }
    }

    private final <R> Object q(boolean z10, Ka.l<? super Ca.e<? super R>, ? extends Object> lVar, Ca.e<? super R> eVar) {
        return z10 ? lVar.invoke(eVar) : r().c(new f(lVar, null), eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p275v0.s r() {
        return (p275v0.s) this.coordinator.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b7, code lost:
    
        if (r8 == r1) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, v0.j, v0.j<T>] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [v0.j] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [Xa.x] */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(v0.v.a<T> aVar, Ca.e<? super G> eVar) {
        g gVar;
        Object objB;
        ?? r10;
        InterfaceC2082x<T> interfaceC2082xA;
        Object objA;
        ?? r11;
        InterfaceC2082x interfaceC2082x;
        if (eVar instanceof g) {
            gVar = (g) eVar;
            int i10 = gVar.f56933o;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f56933o = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, eVar);
            }
        } else {
            gVar = new g(this, eVar);
        }
        Object obj = gVar.f56931m;
        Object objF = Da.b.f();
        int i11 = gVar.f56933o;
        boolean z10 = true;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    interfaceC2082x = (InterfaceC2082x) gVar.f56928j;
                } else if (i11 == 2) {
                    InterfaceC2082x<T> interfaceC2082x2 = (InterfaceC2082x) gVar.f56930l;
                    C5350j c5350j = (C5350j) gVar.f56929k;
                    v0.v.a<T> aVar2 = (v0.v.a) gVar.f56928j;
                    p337za.s.b(obj);
                    interfaceC2082xA = interfaceC2082x2;
                    boolean z11 = (C5350j<T>) c5350j;
                    aVar = aVar2;
                    r11 = z11;
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC2082x = (C5350j<T>) ((InterfaceC2082x) gVar.f56928j);
                }
                p337za.s.b(obj);
                this = interfaceC2082x;
                objB = p337za.r.b(obj);
                r10 = this;
                C2086z.c(r10, objB);
                return G.f62060a;
            }
            p337za.s.b(obj);
            interfaceC2082xA = aVar.a();
            try {
                p337za.r.Companion companion = p337za.r.INSTANCE;
                C<T> cA = this.inMemoryCache.a();
                if (cA instanceof C5345e) {
                    Ka.p<T, Ca.e<? super T>, Object> pVarD = aVar.d();
                    Ca.i callerContext = aVar.getCallerContext();
                    gVar.f56928j = interfaceC2082xA;
                    gVar.f56933o = 1;
                    objA = A(pVarD, callerContext, gVar);
                    if (objA == objF) {
                    }
                    InterfaceC2082x<T> interfaceC2082x3 = interfaceC2082xA;
                    obj = objA;
                    this = interfaceC2082x3;
                    objB = p337za.r.b(obj);
                    r10 = this;
                    C2086z.c(r10, objB);
                    return G.f62060a;
                }
                if (!(cA instanceof p275v0.w)) {
                    z10 = cA instanceof G;
                }
                if (!z10) {
                    if (cA instanceof p275v0.q) {
                        throw ((p275v0.q) cA).getFinalException();
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (cA != aVar.c()) {
                    C4448t.d(cA, "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$2>");
                    throw ((p275v0.w) cA).getReadException();
                }
                gVar.f56928j = aVar;
                gVar.f56929k = this;
                gVar.f56930l = interfaceC2082xA;
                gVar.f56933o = 2;
                if (v(gVar) == objF) {
                    this = this;
                }
                return objF;
            } catch (Throwable th) {
                th = th;
                this = interfaceC2082xA;
                p337za.r.Companion companion2 = p337za.r.INSTANCE;
                objB = p337za.r.b(p337za.s.a(th));
                r10 = this;
            }
            this = this;
            Ka.p<T, Ca.e<? super T>, Object> pVarD2 = aVar.d();
            Ca.i callerContext2 = aVar.getCallerContext();
            gVar.f56928j = interfaceC2082xA;
            gVar.f56929k = null;
            gVar.f56930l = null;
            gVar.f56933o = 3;
            objA = r11.A(pVarD2, callerContext2, gVar);
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u(Ca.e<? super G> eVar) {
        h hVar;
        a aVar;
        if (eVar instanceof h) {
            hVar = (h) eVar;
            int i10 = hVar.f56938n;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f56938n = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(this, eVar);
            }
        } else {
            hVar = new h(this, eVar);
        }
        Object obj = hVar.f56936l;
        Object objF = Da.b.f();
        int i11 = hVar.f56938n;
        if (i11 == 0) {
            p337za.s.b(obj);
            aVar = this.collectorMutex;
            hVar.f56934j = this;
            hVar.f56935k = aVar;
            hVar.f56938n = 1;
            if (aVar.d(null, hVar) == objF) {
                return objF;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a aVar2 = (a) hVar.f56935k;
            C5350j<T> c5350j = (C5350j) hVar.f56934j;
            p337za.s.b(obj);
            aVar = aVar2;
            this = c5350j;
        }
        try {
            int i12 = this.collectorCounter + 1;
            this.collectorCounter = i12;
            if (i12 == 1) {
                this.collectorJob = C2057k.d(this.scope, null, null, new i(this, null), 3, null);
            }
            G g10 = G.f62060a;
            return G.f62060a;
        } finally {
            aVar.g(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
    
        if (r2.c(r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(Ca.e<? super G> eVar) throws Throwable {
        C0537j c0537j;
        int iIntValue;
        C5350j<T> c5350j;
        int i10;
        Throwable th;
        if (eVar instanceof C0537j) {
            c0537j = (C0537j) eVar;
            int i11 = c0537j.f56946n;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0537j.f56946n = i11 - Integer.MIN_VALUE;
            } else {
                c0537j = new C0537j(this, eVar);
            }
        } else {
            c0537j = new C0537j(this, eVar);
        }
        Object objA = c0537j.f56944l;
        Object objF = Da.b.f();
        int i12 = c0537j.f56946n;
        try {
            if (i12 == 0) {
                p337za.s.b(objA);
                p275v0.s sVarR = r();
                c0537j.f56942j = this;
                c0537j.f56946n = 1;
                objA = sVarR.a(c0537j);
                if (objA != objF) {
                }
                return objF;
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = c0537j.f56943k;
                c5350j = (C5350j) c0537j.f56942j;
                try {
                    p337za.s.b(objA);
                    return G.f62060a;
                } catch (Throwable th2) {
                    th = th2;
                    c5350j.inMemoryCache.c(new p275v0.w(th, i10));
                    throw th;
                }
            }
            this = (C5350j) c0537j.f56942j;
            p337za.s.b(objA);
            C5350j<T>.b bVar = this.readAndInit;
            c0537j.f56942j = this;
            c0537j.f56943k = iIntValue;
            c0537j.f56946n = 2;
        } catch (Throwable th3) {
            c5350j = this;
            i10 = iIntValue;
            th = th3;
            c5350j.inMemoryCache.c(new p275v0.w(th, i10));
            throw th;
        }
        iIntValue = ((Number) objA).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:45:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object w(boolean z10, Ca.e<? super C<T>> eVar) {
        k kVar;
        C5350j<T> c5350j;
        C<T> c10;
        C5350j<T> c5350j2;
        p337za.q qVar;
        C<T> c11;
        if (eVar instanceof k) {
            kVar = (k) eVar;
            int i10 = kVar.f56952o;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f56952o = i10 - Integer.MIN_VALUE;
            } else {
                kVar = new k(this, eVar);
            }
        } else {
            kVar = new k(this, eVar);
        }
        Object objE = kVar.f56950m;
        Object objF = Da.b.f();
        int i11 = kVar.f56952o;
        if (i11 == 0) {
            p337za.s.b(objE);
            C<T> cA = this.inMemoryCache.a();
            if (cA instanceof G) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            p275v0.s sVarR = r();
            kVar.f56947j = this;
            kVar.f56948k = cA;
            kVar.f56949l = z10;
            kVar.f56952o = 1;
            Object objA = sVarR.a(kVar);
            if (objA != objF) {
                c5350j = this;
                c10 = cA;
                objE = objA;
            }
            return objF;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                c5350j2 = (C5350j) kVar.f56947j;
                p337za.s.b(objE);
                qVar = (p337za.q) objE;
                c11 = (C) qVar.a();
                if (((Boolean) qVar.b()).booleanValue()) {
                    c5350j2.inMemoryCache.c(c11);
                }
                return c11;
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5350j2 = (C5350j) kVar.f56947j;
            p337za.s.b(objE);
            qVar = (p337za.q) objE;
            c11 = (C) qVar.a();
            if (((Boolean) qVar.b()).booleanValue()) {
                c5350j2.inMemoryCache.c(c11);
            }
            return c11;
        }
        z10 = kVar.f56949l;
        c10 = (C) kVar.f56948k;
        c5350j = (C5350j) kVar.f56947j;
        p337za.s.b(objE);
        int iIntValue = ((Number) objE).intValue();
        boolean z11 = c10 instanceof C5345e;
        int version = z11 ? c10.getVersion() : -1;
        if (z11 && iIntValue == version) {
            return c10;
        }
        if (z10) {
            p275v0.s sVarR2 = c5350j.r();
            l lVar = new l(c5350j, null);
            kVar.f56947j = c5350j;
            kVar.f56948k = null;
            kVar.f56952o = 2;
            objE = sVarR2.c(lVar, kVar);
            if (objE != objF) {
                c5350j2 = c5350j;
                qVar = (p337za.q) objE;
                c11 = (C) qVar.a();
                if (((Boolean) qVar.b()).booleanValue()) {
                    c5350j2.inMemoryCache.c(c11);
                }
                return c11;
            }
        } else {
            p275v0.s sVarR3 = c5350j.r();
            m mVar = new m(c5350j, version, null);
            kVar.f56947j = c5350j;
            kVar.f56948k = null;
            kVar.f56952o = 3;
            objE = sVarR3.e(mVar, kVar);
            if (objE != objF) {
                c5350j2 = c5350j;
                qVar = (p337za.q) objE;
                c11 = (C) qVar.a();
                if (((Boolean) qVar.b()).booleanValue()) {
                    c5350j2.inMemoryCache.c(c11);
                }
                return c11;
            }
        }
        return objF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object x(Ca.e<? super T> eVar) {
        return F.a(s(), eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x00a3 A[Catch: CorruptionException -> 0x0064, TryCatch #1 {CorruptionException -> 0x0064, blocks: (B:19:0x005f, B:54:0x0100, B:24:0x006d, B:51:0x00e3, B:32:0x008a, B:40:0x00a3, B:42:0x00a9, B:36:0x0093, B:48:0x00d1), top: B:76:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:64:0x0142  */
    /* JADX WARN: Code duplicated, block: B:67:0x014a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object y(boolean z10, Ca.e<? super C5345e<T>> eVar) throws CorruptionException {
        n nVar;
        N n10;
        CorruptionException corruptionException;
        C5350j<T> c5350j;
        boolean z11;
        N n11;
        M m10;
        CorruptionException corruptionException2;
        p pVar;
        M m11;
        N n12;
        int iHashCode;
        Object objA;
        C5350j<T> c5350j2;
        int i10;
        Object obj;
        if (eVar instanceof n) {
            nVar = (n) eVar;
            int i11 = nVar.f56969r;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                nVar.f56969r = i11 - Integer.MIN_VALUE;
            } else {
                nVar = new n(this, eVar);
            }
        } else {
            nVar = new n(this, eVar);
        }
        Object obj2 = (T) nVar.f56967p;
        Object objF = Da.b.f();
        try {
            switch (nVar.f56969r) {
                case 0:
                    p337za.s.b(obj2);
                    if (z10) {
                        nVar.f56961j = this;
                        nVar.f56965n = z10;
                        nVar.f56969r = 1;
                        obj2 = (T) x(nVar);
                        if (obj2 != objF) {
                            if (obj2 != null) {
                                iHashCode = obj2.hashCode();
                            } else {
                                iHashCode = 0;
                            }
                            p275v0.s sVarR = this.r();
                            nVar.f56961j = this;
                            nVar.f56962k = obj2;
                            nVar.f56965n = z10;
                            nVar.f56966o = iHashCode;
                            nVar.f56969r = 2;
                            objA = sVarR.a(nVar);
                            if (objA != objF) {
                                c5350j2 = this;
                                i10 = iHashCode;
                                obj = obj2;
                                obj2 = (T) objA;
                                return new C5345e(obj, i10, ((Number) obj2).intValue());
                            }
                        }
                    } else {
                        p275v0.s sVarR2 = r();
                        nVar.f56961j = this;
                        nVar.f56965n = z10;
                        nVar.f56969r = 3;
                        obj2 = (T) sVarR2.a(nVar);
                        if (obj2 != objF) {
                            int iIntValue = ((Number) obj2).intValue();
                            p275v0.s sVarR3 = this.r();
                            o oVar = new o(this, iIntValue, null);
                            nVar.f56961j = this;
                            nVar.f56965n = z10;
                            nVar.f56969r = 4;
                            obj2 = (T) sVarR3.e(oVar, nVar);
                            if (obj2 == objF) {
                            }
                            return (C5345e) obj2;
                        }
                    }
                    return objF;
                case 1:
                    z10 = nVar.f56965n;
                    this = (C5350j) nVar.f56961j;
                    p337za.s.b(obj2);
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    p275v0.s sVarR4 = this.r();
                    nVar.f56961j = this;
                    nVar.f56962k = obj2;
                    nVar.f56965n = z10;
                    nVar.f56966o = iHashCode;
                    nVar.f56969r = 2;
                    objA = sVarR4.a(nVar);
                    if (objA != objF) {
                        c5350j2 = this;
                        i10 = iHashCode;
                        obj = obj2;
                        obj2 = (T) objA;
                        return new C5345e(obj, i10, ((Number) obj2).intValue());
                    }
                    return objF;
                case 2:
                    i10 = nVar.f56966o;
                    z10 = nVar.f56965n;
                    obj = nVar.f56962k;
                    c5350j2 = (C5350j) nVar.f56961j;
                    try {
                        p337za.s.b(obj2);
                        return new C5345e(obj, i10, ((Number) obj2).intValue());
                    } catch (CorruptionException e10) {
                        e = e10;
                        this = c5350j2;
                        n10 = new N();
                        InterfaceC5344d<T> interfaceC5344d = this.corruptionHandler;
                        nVar.f56961j = this;
                        nVar.f56962k = e;
                        nVar.f56963l = n10;
                        nVar.f56964m = n10;
                        nVar.f56965n = z10;
                        nVar.f56969r = 5;
                        Object objA2 = interfaceC5344d.a(e, nVar);
                        if (objA2 != objF) {
                            corruptionException = e;
                            obj2 = (T) objA2;
                            c5350j = this;
                            z11 = z10;
                            n11 = n10;
                            n11.f47257a = (T) obj2;
                            m10 = new M();
                            try {
                                pVar = new p(n10, c5350j, m10, null);
                                nVar.f56961j = corruptionException;
                                nVar.f56962k = n10;
                                nVar.f56963l = m10;
                                nVar.f56964m = null;
                                nVar.f56969r = 6;
                                if (c5350j.q(z11, pVar, nVar) != objF) {
                                    m11 = m10;
                                    n12 = n10;
                                    T t10 = n12.f47257a;
                                    return new C5345e(t10, t10 != null ? t10.hashCode() : 0, m11.f47256a);
                                }
                            } catch (Throwable th) {
                                th = th;
                                corruptionException2 = corruptionException;
                                C5826e.a(corruptionException2, th);
                                throw corruptionException2;
                            }
                        }
                        return objF;
                    }
                case 3:
                    z10 = nVar.f56965n;
                    this = (C5350j) nVar.f56961j;
                    p337za.s.b(obj2);
                    int iIntValue2 = ((Number) obj2).intValue();
                    p275v0.s sVarR5 = this.r();
                    o oVar2 = new o(this, iIntValue2, null);
                    nVar.f56961j = this;
                    nVar.f56965n = z10;
                    nVar.f56969r = 4;
                    obj2 = (T) sVarR5.e(oVar2, nVar);
                    if (obj2 == objF) {
                        return objF;
                    }
                    return (C5345e) obj2;
                case 4:
                    boolean z12 = nVar.f56965n;
                    p337za.s.b(obj2);
                    return (C5345e) obj2;
                case 5:
                    z11 = nVar.f56965n;
                    n11 = (N) nVar.f56964m;
                    n10 = (N) nVar.f56963l;
                    corruptionException = (CorruptionException) nVar.f56962k;
                    c5350j = (C5350j) nVar.f56961j;
                    p337za.s.b(obj2);
                    n11.f47257a = (T) obj2;
                    m10 = new M();
                    pVar = new p(n10, c5350j, m10, null);
                    nVar.f56961j = corruptionException;
                    nVar.f56962k = n10;
                    nVar.f56963l = m10;
                    nVar.f56964m = null;
                    nVar.f56969r = 6;
                    if (c5350j.q(z11, pVar, nVar) != objF) {
                        m11 = m10;
                        n12 = n10;
                        T t11 = n12.f47257a;
                        return new C5345e(t11, t11 != null ? t11.hashCode() : 0, m11.f47256a);
                    }
                    return objF;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    m11 = (M) nVar.f56963l;
                    n12 = (N) nVar.f56962k;
                    corruptionException2 = (CorruptionException) nVar.f56961j;
                    try {
                        p337za.s.b(obj2);
                        T t12 = n12.f47257a;
                        return new C5345e(t12, t12 != null ? t12.hashCode() : 0, m11.f47256a);
                    } catch (Throwable th2) {
                        th = th2;
                        C5826e.a(corruptionException2, th);
                        throw corruptionException2;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CorruptionException e11) {
            e = e11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object z(boolean z10, Ca.e<? super C<T>> eVar) {
        return C2053i.g(this.scope.getCoroutineContext(), new q(this, z10, null), eVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B(T t10, boolean z10, Ca.e<? super Integer> eVar) {
        x xVar;
        M m10;
        if (eVar instanceof x) {
            xVar = (x) eVar;
            int i10 = xVar.f57004m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xVar.f57004m = i10 - Integer.MIN_VALUE;
            } else {
                xVar = new x(this, eVar);
            }
        } else {
            xVar = new x(this, eVar);
        }
        Object obj = xVar.f57002k;
        Object objF = Da.b.f();
        int i11 = xVar.f57004m;
        if (i11 == 0) {
            p337za.s.b(obj);
            M m11 = new M();
            E<T> eS = s();
            y yVar = new y(m11, this, t10, z10, null);
            xVar.f57001j = m11;
            xVar.f57004m = 1;
            if (eS.e(yVar, xVar) == objF) {
                return objF;
            }
            m10 = m11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            m10 = (M) xVar.f57001j;
            p337za.s.b(obj);
        }
        return p144kotlin.coroutines.jvm.internal.b.b(m10.f47256a);
    }

    @Override // p275v0.InterfaceC5348h
    public Object a(Ka.p<? super T, ? super Ca.e<? super T>, ? extends Object> pVar, Ca.e<? super T> eVar) {
        I i10 = (I) eVar.getContext().get(I.Companion.C0530a.f56838a);
        if (i10 != null) {
            i10.b(this);
        }
        return C2053i.g(new I(i10, this), new t(this, pVar, null), eVar);
    }

    @Override // p275v0.InterfaceC5348h
    public p012ab.d<T> getData() {
        return this.data;
    }

    public final E<T> s() {
        return this.storageConnectionDelegate.getValue();
    }
}
