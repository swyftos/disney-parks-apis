package ab;

import Xa.J;
import Xa.L;
import Xa.w0;
import androidx.datastore.core.CorruptionException;
import com.disney.id.android.Guest;
import gb.a;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.K;
import kotlin.jvm.internal.M;
import kotlin.jvm.internal.N;
import za.G;

/* JADX INFO: renamed from: w0.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 f*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002\u00136Ba\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u00120\b\u0002\u0010\u000b\u001a*\u0012&\u0012$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00060\u0005\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J4\u0010\u0013\u001a\u00028\u00002\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0080@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u001d\u0010\u001cJ\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\u0006\u0010\u001e\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b \u0010!J\u001e\u0010$\u001a\u00020\t2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"H\u0082@¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\tH\u0082@¢\u0006\u0004\b&\u0010\u001cJ\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\u0006\u0010\u001e\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b'\u0010!J\u0010\u0010(\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b(\u0010\u001cJ<\u0010+\u001a\u00028\u00002\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00062\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\b+\u0010,J\u001e\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000.2\u0006\u0010-\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b/\u0010!JI\u00103\u001a\u00028\u0001\"\u0004\b\u0001\u001002\u0006\u0010-\u001a\u00020\u00162\u001c\u00102\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\n01H\u0082@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b3\u00104R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00105R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R \u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000:8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010F\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00028\u00000K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001e\u0010R\u001a\f0OR\b\u0012\u0004\u0012\u00028\u00000\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR \u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000T0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u001b\u0010\\\u001a\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010V\u001a\u0004\bZ\u0010[R \u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\"0]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R!\u0010e\u001a\b\u0012\u0004\u0012\u00028\u00000T8@X\u0080\u0084\u0002¢\u0006\f\u001a\u0004\ba\u0010b*\u0004\bc\u0010d¨\u0006g"}, d2 = {"Lw0/j;", "T", "Lw0/h;", "Lw0/D;", "storage", "", "Lkotlin/Function2;", "Lw0/r;", "LCa/e;", "Lza/G;", "", "initTasksList", "Lw0/d;", "corruptionHandler", "LXa/J;", "scope", "<init>", "(Lw0/D;Ljava/util/List;Lw0/d;LXa/J;)V", "transform", "a", "(LKa/p;LCa/e;)Ljava/lang/Object;", "newData", "", "updateCache", "", "B", "(Ljava/lang/Object;ZLCa/e;)Ljava/lang/Object;", "u", "(LCa/e;)Ljava/lang/Object;", "p", "requireLock", "Lw0/C;", "z", "(ZLCa/e;)Ljava/lang/Object;", "Lw0/v$a;", "update", "t", "(Lw0/v$a;LCa/e;)Ljava/lang/Object;", "v", "w", "x", "LCa/i;", "callerContext", "A", "(LKa/p;LCa/i;LCa/e;)Ljava/lang/Object;", "hasWriteFileLock", "Lw0/e;", "y", "R", "Lkotlin/Function1;", "block", "q", "(ZLKa/l;LCa/e;)Ljava/lang/Object;", "Lw0/D;", "b", "Lw0/d;", "c", "LXa/J;", "Lab/d;", "d", "Lab/d;", "getData", "()Lab/d;", Guest.DATA, "Lgb/a;", "e", "Lgb/a;", "collectorMutex", "f", "I", "collectorCounter", "LXa/w0;", "g", "LXa/w0;", "collectorJob", "Lw0/k;", "h", "Lw0/k;", "inMemoryCache", "Lw0/j$b;", "i", "Lw0/j$b;", "readAndInit", "Lza/k;", "Lw0/E;", "j", "Lza/k;", "storageConnectionDelegate", "Lw0/s;", "k", "r", "()Lw0/s;", "coordinator", "Lw0/A;", "l", "Lw0/A;", "writeActor", "s", "()Lw0/E;", "getStorageConnection$datastore_core_release$delegate", "(Lw0/j;)Ljava/lang/Object;", "storageConnection", "m", "datastore-core_release"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class C1439j<T> implements InterfaceC1437h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final D<T> storage;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC1433d<T> corruptionHandler;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final J scope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ab.d<T> data;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final a collectorMutex;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int collectorCounter;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private w0 collectorJob;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final ab.k<T> inMemoryCache;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final C1439j<T>.b readAndInit;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final za.k<E<T>> storageConnectionDelegate;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final za.k coordinator;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final A<w0.v.a<T>> writeActor;

    /* JADX INFO: renamed from: w0.j$b */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u0001B7\u0012.\u0010\b\u001a*\u0012&\u0012$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00030\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006H\u0094@¢\u0006\u0004\b\u000b\u0010\fR@\u0010\u000f\u001a,\u0012&\u0012$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lw0/j$b;", "Lw0/y;", "", "Lkotlin/Function2;", "Lw0/r;", "LCa/e;", "Lza/G;", "", "initTasksList", "<init>", "(Lw0/j;Ljava/util/List;)V", "b", "(LCa/e;)Ljava/lang/Object;", "c", "Ljava/util/List;", "initTasks", "datastore-core_release"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    private final class b extends ab.y {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private List<? extends Ka.p<? super ab.r<T>, ? super Ca.e<? super G>, ? extends Object>> initTasks;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C1439j<T> f20646d;

        /* JADX INFO: renamed from: w0.j$b$a */
        /* JADX INFO: compiled from: DataStoreImpl.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$InitDataStore", f = "DataStoreImpl.kt", l = {430, 434}, m = "doRun")
        @Metadata(k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
        static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f20647j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            /* synthetic */ Object f20648k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ C1439j<T>.b f20649l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            int f20650m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C1439j<T>.b bVar, Ca.e<? super a> eVar) {
                super(eVar);
                this.f20649l = bVar;
            }

            public final Object invokeSuspend(Object obj) {
                this.f20648k = obj;
                this.f20650m |= Integer.MIN_VALUE;
                return this.f20649l.b(this);
            }
        }

        /* JADX INFO: renamed from: w0.j$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DataStoreImpl.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1", f = "DataStoreImpl.kt", l = {437, 458, 546, 468}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lw0/e;", "<anonymous>", "()Lw0/e;"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
        static final class C0221b extends kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super C1434e<T>>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f20651j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            Object f20652k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            Object f20653l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            Object f20654m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            Object f20655n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f20656o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            int f20657p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ C1439j<T> f20658q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ C1439j<T>.b f20659r;

            /* JADX INFO: renamed from: w0.j$b$b$a */
            /* JADX INFO: compiled from: DataStoreImpl.kt */
            @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J4\u0010\u0006\u001a\u00028\u00002\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0096@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"w0/j$b$b$a", "Lw0/r;", "Lkotlin/Function2;", "LCa/e;", "", "transform", "a", "(LKa/p;LCa/e;)Ljava/lang/Object;", "datastore-core_release"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
            public static final class a implements ab.r<T> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ gb.a f20660a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ K f20661b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ N<T> f20662c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ C1439j<T> f20663d;

                /* JADX INFO: renamed from: w0.j$b$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: DataStoreImpl.kt */
                @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1$api$1", f = "DataStoreImpl.kt", l = {544, 447, 449}, m = "updateData")
                @Metadata(k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
                static final class C0222a extends kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    Object f20664j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    Object f20665k;

                    /* JADX INFO: renamed from: l, reason: collision with root package name */
                    Object f20666l;

                    /* JADX INFO: renamed from: m, reason: collision with root package name */
                    Object f20667m;

                    /* JADX INFO: renamed from: n, reason: collision with root package name */
                    Object f20668n;

                    /* JADX INFO: renamed from: o, reason: collision with root package name */
                    /* synthetic */ Object f20669o;

                    /* JADX INFO: renamed from: q, reason: collision with root package name */
                    int f20671q;

                    C0222a(Ca.e eVar) {
                        super(eVar);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.f20669o = obj;
                        this.f20671q |= Integer.MIN_VALUE;
                        return a.this.a(null, this);
                    }
                }

                a(gb.a aVar, K k5, N<T> n5, C1439j<T> c1439j) {
                    this.f20660a = aVar;
                    this.f20661b = k5;
                    this.f20662c = n5;
                    this.f20663d = c1439j;
                }

                /* JADX WARN: Code duplicated, block: B:37:0x00b8 A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #1 {all -> 0x0056, blocks: (B:21:0x0052, B:35:0x00b0, B:37:0x00b8), top: B:53:0x0052 }] */
                /* JADX WARN: Code duplicated, block: B:40:0x00c8  */
                /* JADX WARN: Code duplicated, block: B:42:0x00cd  */
                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // ab.r
                public Object a(Ka.p<? super T, ? super Ca.e<? super T>, ? extends Object> pVar, Ca.e<? super T> eVar) throws Throwable {
                    Ca.e<? super Integer> c0222a;
                    gb.a aVar;
                    K k5;
                    N<T> n5;
                    C1439j c1439j;
                    C1439j c1439j2;
                    gb.a aVar2;
                    gb.a aVar3;
                    N<T> n6;
                    C1439j c1439j3;
                    Object obj;
                    if (eVar instanceof C0222a) {
                        c0222a = (C0222a) eVar;
                        int i5 = c0222a.f20671q;
                        if ((i5 & Integer.MIN_VALUE) != 0) {
                            c0222a.f20671q = i5 - Integer.MIN_VALUE;
                        } else {
                            c0222a = new C0222a(eVar);
                        }
                    } else {
                        c0222a = new C0222a(eVar);
                    }
                    Object obj2 = c0222a.f20669o;
                    Object objF = Da.b.f();
                    int i6 = c0222a.f20671q;
                    try {
                        if (i6 == 0) {
                            za.s.b(obj2);
                            aVar = this.f20660a;
                            k5 = this.f20661b;
                            n5 = this.f20662c;
                            c1439j = (C1439j<T>) this.f20663d;
                            c0222a.f20664j = pVar;
                            c0222a.f20665k = aVar;
                            c0222a.f20666l = k5;
                            c0222a.f20667m = n5;
                            c0222a.f20668n = c1439j;
                            c0222a.f20671q = 1;
                            if (aVar.d((Object) null, c0222a) != objF) {
                            }
                            c1439j2 = c1439j;
                            return objF;
                        }
                        if (i6 != 1) {
                            if (i6 != 2) {
                                if (i6 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                obj = c0222a.f20666l;
                                n6 = (N) c0222a.f20665k;
                                aVar2 = (gb.a) c0222a.f20664j;
                                try {
                                    za.s.b(obj2);
                                    n6.a = obj;
                                    Object obj3 = n6.a;
                                    aVar2.g((Object) null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    aVar2.g((Object) null);
                                    throw th;
                                }
                            }
                            C1439j c1439j4 = (C1439j) c0222a.f20666l;
                            n6 = (N) c0222a.f20665k;
                            aVar3 = (gb.a) c0222a.f20664j;
                            try {
                                za.s.b(obj2);
                                c1439j3 = c1439j4;
                                if (!kotlin.jvm.internal.t.a(obj2, n6.a)) {
                                    c0222a.f20664j = aVar3;
                                    c0222a.f20665k = n6;
                                    c0222a.f20666l = obj2;
                                    c0222a.f20671q = 3;
                                    if (c1439j3.B(obj2, false, c0222a) != objF) {
                                        obj = obj2;
                                        aVar2 = aVar3;
                                        n6.a = obj;
                                    }
                                    c1439j2 = c1439j;
                                    return objF;
                                }
                                aVar2 = aVar3;
                                Object obj4 = n6.a;
                                aVar2.g((Object) null);
                                return obj4;
                            } catch (Throwable th2) {
                                th = th2;
                                aVar2 = aVar3;
                                aVar2.g((Object) null);
                                throw th;
                            }
                        }
                        C1439j c1439j5 = (C1439j<T>) ((C1439j) c0222a.f20668n);
                        N<T> n7 = (N) c0222a.f20667m;
                        k5 = (K) c0222a.f20666l;
                        gb.a aVar4 = (gb.a) c0222a.f20665k;
                        Ka.p<? super T, ? super Ca.e<? super T>, ? extends Object> pVar2 = (Ka.p) c0222a.f20664j;
                        za.s.b(obj2);
                        n5 = n7;
                        pVar = pVar2;
                        aVar = aVar4;
                        c1439j2 = c1439j5;
                        c1439j2 = c1439j;
                        if (k5.a) {
                            throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                        }
                        Object obj5 = n5.a;
                        c0222a.f20664j = aVar;
                        c0222a.f20665k = n5;
                        c0222a.f20666l = c1439j2;
                        c0222a.f20667m = null;
                        c0222a.f20668n = null;
                        c0222a.f20671q = 2;
                        Object objInvoke = pVar.invoke(obj5, c0222a);
                        if (objInvoke != objF) {
                            aVar3 = aVar;
                            obj2 = objInvoke;
                            n6 = n5;
                            c1439j3 = c1439j2;
                            if (!kotlin.jvm.internal.t.a(obj2, n6.a)) {
                                c0222a.f20664j = aVar3;
                                c0222a.f20665k = n6;
                                c0222a.f20666l = obj2;
                                c0222a.f20671q = 3;
                                if (c1439j3.B(obj2, false, c0222a) != objF) {
                                    obj = obj2;
                                    aVar2 = aVar3;
                                    n6.a = obj;
                                }
                            } else {
                                aVar2 = aVar3;
                            }
                            Object obj6 = n6.a;
                            aVar2.g((Object) null);
                            return obj6;
                        }
                        c1439j2 = c1439j;
                        return objF;
                    } catch (Throwable th3) {
                        th = th3;
                        aVar2 = aVar;
                        aVar2.g((Object) null);
                        throw th;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0221b(C1439j<T> c1439j, C1439j<T>.b bVar, Ca.e<? super C0221b> eVar) {
                super(1, eVar);
                this.f20658q = c1439j;
                this.f20659r = bVar;
            }

            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new C0221b(this.f20658q, this.f20659r, eVar);
            }

            public final Object invoke(Ca.e<? super C1434e<T>> eVar) {
                return create(eVar).invokeSuspend(G.a);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x00af  */
            /* JADX WARN: Code duplicated, block: B:31:0x00e6  */
            /* JADX WARN: Code duplicated, block: B:35:0x00f2  */
            /* JADX WARN: Code duplicated, block: B:39:0x010d  */
            /* JADX WARN: Code duplicated, block: B:48:0x010c A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:0: B:21:0x00a9->B:50:?, LOOP_END, SYNTHETIC] */
            public final Object invokeSuspend(Object obj) throws CorruptionException {
                gb.a aVarB;
                K k5;
                N n5;
                N n6;
                K k6;
                gb.a aVar;
                Iterator<T> it;
                gb.a aVar2;
                K k7;
                N n7;
                a aVar3;
                N n8;
                Ka.p pVar;
                Object obj2;
                int iHashCode;
                Object objA;
                Object obj3;
                int i5;
                Object objF = Da.b.f();
                int i6 = this.f20657p;
                if (i6 == 0) {
                    za.s.b(obj);
                    aVarB = gb.g.b(false, 1, (Object) null);
                    k5 = new K();
                    n5 = new N();
                    C1439j<T> c1439j = this.f20658q;
                    this.f20651j = aVarB;
                    this.f20652k = k5;
                    this.f20653l = n5;
                    this.f20654m = n5;
                    this.f20657p = 1;
                    obj = c1439j.y(true, this);
                    if (obj != objF) {
                        n6 = n5;
                    }
                    return objF;
                }
                if (i6 == 1) {
                    n5 = (N) this.f20654m;
                    n6 = (N) this.f20653l;
                    k5 = (K) this.f20652k;
                    aVarB = (gb.a) this.f20651j;
                    za.s.b(obj);
                } else {
                    if (i6 == 2) {
                        it = (Iterator) this.f20655n;
                        aVar3 = (a) this.f20654m;
                        n7 = (N) this.f20653l;
                        k7 = (K) this.f20652k;
                        aVar2 = (gb.a) this.f20651j;
                        za.s.b(obj);
                        while (it.hasNext()) {
                            pVar = (Ka.p) it.next();
                            this.f20651j = aVar2;
                            this.f20652k = k7;
                            this.f20653l = n7;
                            this.f20654m = aVar3;
                            this.f20655n = it;
                            this.f20657p = 2;
                            if (pVar.invoke(aVar3, this) == objF) {
                                return objF;
                            }
                        }
                        n6 = n7;
                        k6 = k7;
                        aVar = aVar2;
                        ((b) this.f20659r).initTasks = null;
                        this.f20651j = k6;
                        this.f20652k = n6;
                        this.f20653l = aVar;
                        this.f20654m = null;
                        this.f20655n = null;
                        this.f20657p = 3;
                        if (aVar.d((Object) null, this) != objF) {
                            n8 = n6;
                            k6.a = true;
                            G g5 = G.a;
                            aVar.g((Object) null);
                            obj2 = n8.a;
                            if (obj2 != null) {
                            }
                            ab.s sVarR = this.f20658q.r();
                            this.f20651j = obj2;
                            this.f20652k = null;
                            this.f20653l = null;
                            this.f20656o = iHashCode;
                            this.f20657p = 4;
                            objA = sVarR.a(this);
                            if (objA != objF) {
                                obj = objA;
                                obj3 = obj2;
                                i5 = iHashCode;
                            }
                        }
                        return objF;
                    }
                    if (i6 == 3) {
                        aVar = (gb.a) this.f20653l;
                        n8 = (N) this.f20652k;
                        k6 = (K) this.f20651j;
                        za.s.b(obj);
                        try {
                            k6.a = true;
                            G g6 = G.a;
                            aVar.g((Object) null);
                            obj2 = n8.a;
                            iHashCode = obj2 != null ? obj2.hashCode() : 0;
                            ab.s sVarR2 = this.f20658q.r();
                            this.f20651j = obj2;
                            this.f20652k = null;
                            this.f20653l = null;
                            this.f20656o = iHashCode;
                            this.f20657p = 4;
                            objA = sVarR2.a(this);
                            if (objA != objF) {
                                obj = objA;
                                obj3 = obj2;
                                i5 = iHashCode;
                            }
                            return objF;
                        } catch (Throwable th) {
                            aVar.g((Object) null);
                            throw th;
                        }
                    }
                    if (i6 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i5 = this.f20656o;
                    obj3 = this.f20651j;
                    za.s.b(obj);
                }
                return new C1434e(obj3, i5, ((Number) obj).intValue());
                n5.a = ((C1434e) obj).c();
                a aVar4 = new a(aVarB, k5, n6, this.f20658q);
                List list = ((b) this.f20659r).initTasks;
                if (list != null) {
                    it = list.iterator();
                    aVar2 = aVarB;
                    k7 = k5;
                    n7 = n6;
                    aVar3 = aVar4;
                    while (it.hasNext()) {
                        pVar = (Ka.p) it.next();
                        this.f20651j = aVar2;
                        this.f20652k = k7;
                        this.f20653l = n7;
                        this.f20654m = aVar3;
                        this.f20655n = it;
                        this.f20657p = 2;
                        if (pVar.invoke(aVar3, this) == objF) {
                            return objF;
                        }
                    }
                    n6 = n7;
                    k6 = k7;
                    aVar = aVar2;
                } else {
                    k6 = k5;
                    aVar = aVarB;
                }
                ((b) this.f20659r).initTasks = null;
                this.f20651j = k6;
                this.f20652k = n6;
                this.f20653l = aVar;
                this.f20654m = null;
                this.f20655n = null;
                this.f20657p = 3;
                if (aVar.d((Object) null, this) != objF) {
                    n8 = n6;
                    k6.a = true;
                    G g7 = G.a;
                    aVar.g((Object) null);
                    obj2 = n8.a;
                    if (obj2 != null) {
                    }
                    ab.s sVarR3 = this.f20658q.r();
                    this.f20651j = obj2;
                    this.f20652k = null;
                    this.f20653l = null;
                    this.f20656o = iHashCode;
                    this.f20657p = 4;
                    objA = sVarR3.a(this);
                    if (objA != objF) {
                        obj = objA;
                        obj3 = obj2;
                        i5 = iHashCode;
                        return new C1434e(obj3, i5, ((Number) obj).intValue());
                    }
                }
                return objF;
            }
        }

        public b(C1439j c1439j, List<? extends Ka.p<? super ab.r<T>, ? super Ca.e<? super G>, ? extends Object>> list) {
            kotlin.jvm.internal.t.f(list, "initTasksList");
            this.f20646d = c1439j;
            this.initTasks = kotlin.collections.q.c1(list);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:25:0x006d  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
        
            if (r7 == r1) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0078, code lost:
        
            if (r7 == r1) goto L27;
         */
        @Override // ab.y
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        protected Object b(Ca.e<? super G> eVar) throws CorruptionException, NoWhenBranchMatchedException {
            a aVar;
            C1434e c1434e;
            if (eVar instanceof a) {
                aVar = (a) eVar;
                int i5 = aVar.f20650m;
                if ((i5 & Integer.MIN_VALUE) != 0) {
                    aVar.f20650m = i5 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, eVar);
                }
            } else {
                aVar = new a(this, eVar);
            }
            Object objY = aVar.f20648k;
            Object objF = Da.b.f();
            int i6 = aVar.f20650m;
            if (i6 == 0) {
                za.s.b(objY);
                List<? extends Ka.p<? super ab.r<T>, ? super Ca.e<? super G>, ? extends Object>> list = this.initTasks;
                if (list != null) {
                    kotlin.jvm.internal.t.c(list);
                    if (list.isEmpty()) {
                        C1439j<T> c1439j = this.f20646d;
                        aVar.f20647j = this;
                        aVar.f20650m = 1;
                        objY = c1439j.y(false, aVar);
                    } else {
                        ab.s sVarR = this.f20646d.r();
                        C0221b c0221b = new C0221b(this.f20646d, this, null);
                        aVar.f20647j = this;
                        aVar.f20650m = 2;
                        objY = sVarR.c(c0221b, aVar);
                    }
                } else {
                    C1439j<T> c1439j2 = this.f20646d;
                    aVar.f20647j = this;
                    aVar.f20650m = 1;
                    objY = c1439j2.y(false, aVar);
                }
                return objF;
            }
            if (i6 == 1) {
                this = (b) aVar.f20647j;
                za.s.b(objY);
                c1434e = (C1434e) objY;
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (b) aVar.f20647j;
                za.s.b(objY);
                c1434e = (C1434e) objY;
            }
            ((C1439j) this.f20646d).inMemoryCache.c(c1434e);
            return G.a;
        }
    }

    /* JADX INFO: renamed from: w0.j$c */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lw0/s;", "a", "()Lw0/s;"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
    static final class c extends kotlin.jvm.internal.v implements Ka.a<ab.s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1439j<T> f20672a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(C1439j<T> c1439j) {
            super(0);
            this.f20672a = c1439j;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ab.s invoke() {
            return this.f20672a.s().c();
        }
    }

    /* JADX INFO: renamed from: w0.j$d */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$data$1", f = "DataStoreImpl.kt", l = {72, 74, 100}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lab/e;", "Lza/G;", "<anonymous>", "(Lab/e;)V"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
    static final class d extends kotlin.coroutines.jvm.internal.l implements Ka.p<ab.e<? super T>, Ca.e<? super G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f20673j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f20674k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private /* synthetic */ Object f20675l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ C1439j<T> f20676m;

        /* JADX INFO: renamed from: w0.j$d$a */
        /* JADX INFO: compiled from: DataStoreImpl.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$data$1$1", f = "DataStoreImpl.kt", l = {102}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lab/e;", "Lw0/C;", "Lza/G;", "<anonymous>", "(Lab/e;)V"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
        static final class a extends kotlin.coroutines.jvm.internal.l implements Ka.p<ab.e<? super C<T>>, Ca.e<? super G>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f20677j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ C1439j<T> f20678k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C1439j<T> c1439j, Ca.e<? super a> eVar) {
                super(2, eVar);
                this.f20678k = c1439j;
            }

            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ab.e<? super C<T>> eVar, Ca.e<? super G> eVar2) {
                return create(eVar, eVar2).invokeSuspend(G.a);
            }

            public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
                return new a(this.f20678k, eVar);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = Da.b.f();
                int i5 = this.f20677j;
                if (i5 == 0) {
                    za.s.b(obj);
                    C1439j<T> c1439j = this.f20678k;
                    this.f20677j = 1;
                    if (c1439j.u(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    za.s.b(obj);
                }
                return G.a;
            }
        }

        /* JADX INFO: renamed from: w0.j$d$b */
        /* JADX INFO: compiled from: DataStoreImpl.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$data$1$2", f = "DataStoreImpl.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lw0/C;", "it", "", "<anonymous>", "(Lw0/C;)Z"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
        static final class b extends kotlin.coroutines.jvm.internal.l implements Ka.p<C<T>, Ca.e<? super Boolean>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f20679j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            /* synthetic */ Object f20680k;

            b(Ca.e<? super b> eVar) {
                super(2, eVar);
            }

            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(C<T> c5, Ca.e<? super Boolean> eVar) {
                return create(c5, eVar).invokeSuspend(G.a);
            }

            public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
                b bVar = new b(eVar);
                bVar.f20680k = obj;
                return bVar;
            }

            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f20679j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.s.b(obj);
                return kotlin.coroutines.jvm.internal.b.a(!(((C) this.f20680k) instanceof ab.q));
            }
        }

        /* JADX INFO: renamed from: w0.j$d$c */
        /* JADX INFO: compiled from: DataStoreImpl.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$data$1$3", f = "DataStoreImpl.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lw0/C;", "it", "", "<anonymous>", "(Lw0/C;)Z"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
        static final class c extends kotlin.coroutines.jvm.internal.l implements Ka.p<C<T>, Ca.e<? super Boolean>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f20681j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            /* synthetic */ Object f20682k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ C<T> f20683l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(C<T> c5, Ca.e<? super c> eVar) {
                super(2, eVar);
                this.f20683l = c5;
            }

            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(C<T> c5, Ca.e<? super Boolean> eVar) {
                return create(c5, eVar).invokeSuspend(G.a);
            }

            public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
                c cVar = new c(this.f20683l, eVar);
                cVar.f20682k = obj;
                return cVar;
            }

            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f20681j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.s.b(obj);
                C c5 = (C) this.f20682k;
                return kotlin.coroutines.jvm.internal.b.a((c5 instanceof C1434e) && c5.getVersion() <= this.f20683l.getVersion());
            }
        }

        /* JADX INFO: renamed from: w0.j$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DataStoreImpl.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$data$1$5", f = "DataStoreImpl.kt", l = {116}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lab/e;", "", "it", "Lza/G;", "<anonymous>", "(Lab/e;Ljava/lang/Throwable;)V"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
        static final class C0223d extends kotlin.coroutines.jvm.internal.l implements Ka.q<ab.e<? super T>, Throwable, Ca.e<? super G>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f20684j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ C1439j<T> f20685k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0223d(C1439j<T> c1439j, Ca.e<? super C0223d> eVar) {
                super(3, eVar);
                this.f20685k = c1439j;
            }

            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ab.e<? super T> eVar, Throwable th, Ca.e<? super G> eVar2) {
                return new C0223d(this.f20685k, eVar2).invokeSuspend(G.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = Da.b.f();
                int i5 = this.f20684j;
                if (i5 == 0) {
                    za.s.b(obj);
                    C1439j<T> c1439j = this.f20685k;
                    this.f20684j = 1;
                    if (c1439j.p(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    za.s.b(obj);
                }
                return G.a;
            }
        }

        /* JADX INFO: renamed from: w0.j$d$e */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
        public static final class e implements ab.d<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ab.d f20686a;

            /* JADX INFO: renamed from: w0.j$d$e$a */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", "Lza/G;", "emit", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
            public static final class a<T> implements ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ ab.e f20687a;

                /* JADX INFO: renamed from: w0.j$d$e$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2", f = "DataStoreImpl.kt", l = {223}, m = "emit")
                @Metadata(k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
                public static final class C0224a extends kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f20688j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f20689k;

                    public C0224a(Ca.e eVar) {
                        super(eVar);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.f20688j = obj;
                        this.f20689k |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(ab.e eVar) {
                    this.f20687a = eVar;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                public final Object emit(Object obj, Ca.e eVar) throws Throwable {
                    C0224a c0224a;
                    if (eVar instanceof C0224a) {
                        c0224a = (C0224a) eVar;
                        int i5 = c0224a.f20689k;
                        if ((i5 & Integer.MIN_VALUE) != 0) {
                            c0224a.f20689k = i5 - Integer.MIN_VALUE;
                        } else {
                            c0224a = new C0224a(eVar);
                        }
                    } else {
                        c0224a = new C0224a(eVar);
                    }
                    Object obj2 = c0224a.f20688j;
                    Object objF = Da.b.f();
                    int i6 = c0224a.f20689k;
                    if (i6 == 0) {
                        za.s.b(obj2);
                        ab.e eVar2 = this.f20687a;
                        C c5 = (C) obj;
                        if (c5 instanceof ab.w) {
                            throw ((ab.w) c5).getReadException();
                        }
                        if (!(c5 instanceof C1434e)) {
                            if (c5 instanceof ab.q ? true : c5 instanceof G) {
                                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        Object objC = ((C1434e) c5).c();
                        c0224a.f20689k = 1;
                        if (eVar2.emit(objC, c0224a) == objF) {
                            return objF;
                        }
                    } else {
                        if (i6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        za.s.b(obj2);
                    }
                    return G.a;
                }
            }

            public e(ab.d dVar) {
                this.f20686a = dVar;
            }

            public Object collect(ab.e eVar, Ca.e eVar2) {
                Object objCollect = this.f20686a.collect(new a(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : G.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(C1439j<T> c1439j, Ca.e<? super d> eVar) {
            super(2, eVar);
            this.f20676m = c1439j;
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ab.e<? super T> eVar, Ca.e<? super G> eVar2) {
            return create(eVar, eVar2).invokeSuspend(G.a);
        }

        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            d dVar = new d(this.f20676m, eVar);
            dVar.f20675l = obj;
            return dVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x00bb, code lost:
        
            if (ab.f.i(r1, r9, r8) == r0) goto L33;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            ab.e eVar;
            C c5;
            ab.e eVar2;
            C c6;
            Object objF = Da.b.f();
            int i5 = this.f20674k;
            if (i5 == 0) {
                za.s.b(obj);
                ab.e eVar3 = (ab.e) this.f20675l;
                C1439j<T> c1439j = this.f20676m;
                this.f20675l = eVar3;
                this.f20674k = 1;
                Object objZ = c1439j.z(false, this);
                if (objZ != objF) {
                    eVar = eVar3;
                    obj = objZ;
                }
                return objF;
            }
            if (i5 == 1) {
                eVar = (ab.e) this.f20675l;
                za.s.b(obj);
            } else if (i5 == 2) {
                c6 = (C) this.f20673j;
                eVar2 = (ab.e) this.f20675l;
                za.s.b(obj);
                c5 = c6;
                eVar = eVar2;
                ab.d dVarN = ab.f.n(new e(ab.f.g(ab.f.p(ab.f.o(((C1439j) this.f20676m).inMemoryCache.b(), new a(this.f20676m, null)), new b(null)), new c(c5, null))), new C0223d(this.f20676m, null));
                this.f20675l = null;
                this.f20673j = null;
                this.f20674k = 3;
            } else {
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.s.b(obj);
            }
            return G.a;
            c5 = (C) obj;
            if (c5 instanceof C1434e) {
                Object objC = ((C1434e) c5).c();
                this.f20675l = eVar;
                this.f20673j = c5;
                this.f20674k = 2;
                if (eVar.emit(objC, this) != objF) {
                    eVar2 = eVar;
                    c6 = c5;
                    c5 = c6;
                    eVar = eVar2;
                    ab.d dVarN2 = ab.f.n(new e(ab.f.g(ab.f.p(ab.f.o(((C1439j) this.f20676m).inMemoryCache.b(), new a(this.f20676m, null)), new b(null)), new c(c5, null))), new C0223d(this.f20676m, null));
                    this.f20675l = null;
                    this.f20673j = null;
                    this.f20674k = 3;
                }
            } else {
                if (c5 instanceof G) {
                    throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                }
                if (c5 instanceof ab.w) {
                    throw ((ab.w) c5).getReadException();
                }
                if (c5 instanceof ab.q) {
                    return G.a;
                }
                ab.d dVarN3 = ab.f.n(new e(ab.f.g(ab.f.p(ab.f.o(((C1439j) this.f20676m).inMemoryCache.b(), new a(this.f20676m, null)), new b(null)), new c(c5, null))), new C0223d(this.f20676m, null));
                this.f20675l = null;
                this.f20673j = null;
                this.f20674k = 3;
            }
            return objF;
        }
    }

    /* JADX INFO: renamed from: w0.j$e */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {544}, m = "decrementCollector")
    @Metadata(k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f20691j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f20692k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f20693l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ C1439j<T> f20694m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f20695n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(C1439j<T> c1439j, Ca.e<? super e> eVar) {
            super(eVar);
            this.f20694m = c1439j;
        }

        public final Object invokeSuspend(Object obj) {
            this.f20693l = obj;
            this.f20695n |= Integer.MIN_VALUE;
            return this.f20694m.p(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: w0.j$f */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$doWithWriteFileLock$3", f = "DataStoreImpl.kt", l = {416}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0002H\u008a@"}, d2 = {"<anonymous>", "R", "T"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class f<R> extends kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super R>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f20696j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Ka.l<Ca.e<? super R>, Object> f20697k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Ka.l<? super Ca.e<? super R>, ? extends Object> lVar, Ca.e<? super f> eVar) {
            super(1, eVar);
            this.f20697k = lVar;
        }

        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new f(this.f20697k, eVar);
        }

        public final Object invoke(Ca.e<? super R> eVar) {
            return create(eVar).invokeSuspend(G.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = Da.b.f();
            int i5 = this.f20696j;
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.s.b(obj);
                return obj;
            }
            za.s.b(obj);
            Ka.l<Ca.e<? super R>, Object> lVar = this.f20697k;
            this.f20696j = 1;
            Object objInvoke = lVar.invoke(this);
            return objInvoke == objF ? objF : objInvoke;
        }
    }

    /* JADX INFO: renamed from: w0.j$g */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {237, 243, 246}, m = "handleUpdate")
    @Metadata(k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f20698j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f20699k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f20700l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f20701m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ C1439j<T> f20702n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f20703o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(C1439j<T> c1439j, Ca.e<? super g> eVar) {
            super(eVar);
            this.f20702n = c1439j;
        }

        public final Object invokeSuspend(Object obj) {
            this.f20701m = obj;
            this.f20703o |= Integer.MIN_VALUE;
            return this.f20702n.t(null, this);
        }
    }

    /* JADX INFO: renamed from: w0.j$h */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {544}, m = "incrementCollector")
    @Metadata(k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f20704j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f20705k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f20706l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ C1439j<T> f20707m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f20708n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(C1439j<T> c1439j, Ca.e<? super h> eVar) {
            super(eVar);
            this.f20707m = c1439j;
        }

        public final Object invokeSuspend(Object obj) {
            this.f20706l = obj;
            this.f20708n |= Integer.MIN_VALUE;
            return this.f20707m.u(this);
        }
    }

    /* JADX INFO: renamed from: w0.j$i */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$incrementCollector$2$1", f = "DataStoreImpl.kt", l = {134, 135}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "LXa/J;", "Lza/G;", "<anonymous>", "(LXa/J;)V"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
    static final class i extends kotlin.coroutines.jvm.internal.l implements Ka.p<J, Ca.e<? super G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f20709j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ C1439j<T> f20710k;

        /* JADX INFO: renamed from: w0.j$i$a */
        /* JADX INFO: compiled from: DataStoreImpl.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lza/G;", "it", "b", "(Lza/G;LCa/e;)Ljava/lang/Object;"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
        static final class a<T> implements ab.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C1439j<T> f20711a;

            a(C1439j<T> c1439j) {
                this.f20711a = c1439j;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(G g5, Ca.e<? super G> eVar) throws NoWhenBranchMatchedException {
                if (((C1439j) this.f20711a).inMemoryCache.a() instanceof ab.q) {
                    return G.a;
                }
                Object objW = this.f20711a.w(true, eVar);
                return objW == Da.b.f() ? objW : G.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(C1439j<T> c1439j, Ca.e<? super i> eVar) {
            super(2, eVar);
            this.f20710k = c1439j;
        }

        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            return new i(this.f20710k, eVar);
        }

        public final Object invoke(J j5, Ca.e<? super G> eVar) {
            return create(j5, eVar).invokeSuspend(G.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
        
            if (r5.collect(r1, r4) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objF = Da.b.f();
            int i5 = this.f20709j;
            if (i5 == 0) {
                za.s.b(obj);
                b bVar = ((C1439j) this.f20710k).readAndInit;
                this.f20709j = 1;
                if (bVar.a(this) != objF) {
                }
                return objF;
            }
            if (i5 == 1) {
                za.s.b(obj);
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.s.b(obj);
            }
            return G.a;
            ab.d dVarF = ab.f.f(this.f20710k.r().b());
            a aVar = new a(this.f20710k);
            this.f20709j = 2;
        }
    }

    /* JADX INFO: renamed from: w0.j$j, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {264, 266}, m = "readAndInitOrPropagateAndThrowFailure")
    @Metadata(k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class C0225j extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f20712j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f20713k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f20714l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ C1439j<T> f20715m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f20716n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0225j(C1439j<T> c1439j, Ca.e<? super C0225j> eVar) {
            super(eVar);
            this.f20715m = c1439j;
        }

        public final Object invokeSuspend(Object obj) {
            this.f20714l = obj;
            this.f20716n |= Integer.MIN_VALUE;
            return this.f20715m.v(this);
        }
    }

    /* JADX INFO: renamed from: w0.j$k */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {287, 296, 304}, m = "readDataAndUpdateCache")
    @Metadata(k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class k extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f20717j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f20718k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f20719l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f20720m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ C1439j<T> f20721n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f20722o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(C1439j<T> c1439j, Ca.e<? super k> eVar) {
            super(eVar);
            this.f20721n = c1439j;
        }

        public final Object invokeSuspend(Object obj) {
            this.f20720m = obj;
            this.f20722o |= Integer.MIN_VALUE;
            return this.f20721n.w(false, this);
        }
    }

    /* JADX INFO: renamed from: w0.j$l */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$3", f = "DataStoreImpl.kt", l = {298, 300}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00020\u00030\u0001\"\u0004\b\u0000\u0010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lza/q;", "Lw0/C;", "", "<anonymous>", "()Lza/q;"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
    static final class l extends kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super za.q<? extends C<T>, ? extends Boolean>>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f20723j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f20724k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ C1439j<T> f20725l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(C1439j<T> c1439j, Ca.e<? super l> eVar) {
            super(1, eVar);
            this.f20725l = c1439j;
        }

        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new l(this.f20725l, eVar);
        }

        public final Object invoke(Ca.e<? super za.q<? extends C<T>, Boolean>> eVar) {
            return create(eVar).invokeSuspend(G.a);
        }

        public final Object invokeSuspend(Object obj) {
            Throwable th;
            C wVar;
            Object objF = Da.b.f();
            int i5 = this.f20724k;
            try {
                if (i5 == 0) {
                    za.s.b(obj);
                    C1439j<T> c1439j = this.f20725l;
                    this.f20724k = 1;
                    obj = c1439j.y(true, this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i5 != 1) {
                        if (i5 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = (Throwable) this.f20723j;
                        za.s.b(obj);
                        wVar = new ab.w(th, ((Number) obj).intValue());
                        return za.w.a(wVar, kotlin.coroutines.jvm.internal.b.a(true));
                    }
                    za.s.b(obj);
                }
                wVar = (C) obj;
            } catch (Throwable th2) {
                ab.s sVarR = this.f20725l.r();
                this.f20723j = th2;
                this.f20724k = 2;
                Object objA = sVarR.a(this);
                if (objA != objF) {
                    obj = objA;
                    th = th2;
                }
                return objF;
            }
            return za.w.a(wVar, kotlin.coroutines.jvm.internal.b.a(true));
        }
    }

    /* JADX INFO: renamed from: w0.j$m */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$4", f = "DataStoreImpl.kt", l = {306, 309}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u00020\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "", "locked", "Lza/q;", "Lw0/C;", "<anonymous>", "(Z)Lza/q;"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
    static final class m extends kotlin.coroutines.jvm.internal.l implements Ka.p<Boolean, Ca.e<? super za.q<? extends C<T>, ? extends Boolean>>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f20726j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f20727k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ boolean f20728l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ C1439j<T> f20729m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ int f20730n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(C1439j<T> c1439j, int i5, Ca.e<? super m> eVar) {
            super(2, eVar);
            this.f20729m = c1439j;
            this.f20730n = i5;
        }

        public final Object b(boolean z4, Ca.e<? super za.q<? extends C<T>, Boolean>> eVar) {
            return create(Boolean.valueOf(z4), eVar).invokeSuspend(G.a);
        }

        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            m mVar = new m(this.f20729m, this.f20730n, eVar);
            mVar.f20728l = ((Boolean) obj).booleanValue();
            return mVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return b(((Boolean) obj).booleanValue(), (Ca.e) obj2);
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
        public final Object invokeSuspend(Object obj) {
            int iIntValue;
            Throwable th;
            boolean z4;
            C wVar;
            ?? r5;
            ?? r6;
            Object objF = Da.b.f();
            ?? r7 = this.f20727k;
            try {
                if (r7 == 0) {
                    za.s.b(obj);
                    boolean z5 = this.f20728l;
                    C1439j<T> c1439j = this.f20729m;
                    this.f20728l = z5;
                    this.f20727k = 1;
                    obj = c1439j.y(z5, this);
                    r7 = z5;
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (r7 != 1) {
                        if (r7 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z4 = this.f20728l;
                        th = (Throwable) this.f20726j;
                        za.s.b(obj);
                        iIntValue = ((Number) obj).intValue();
                        r6 = z4;
                        wVar = new ab.w(th, iIntValue);
                        r5 = r6;
                        return za.w.a(wVar, kotlin.coroutines.jvm.internal.b.a((boolean) r5));
                    }
                    boolean z6 = this.f20728l;
                    za.s.b(obj);
                    r7 = z6;
                }
                wVar = (C) obj;
                r5 = r7;
            } catch (Throwable th2) {
                if (r7 != 0) {
                    ab.s sVarR = this.f20729m.r();
                    this.f20726j = th2;
                    this.f20728l = r7;
                    this.f20727k = 2;
                    Object objA = sVarR.a(this);
                    if (objA != objF) {
                        obj = objA;
                        th = th2;
                        z4 = r7 == true ? 1 : 0;
                    }
                    return objF;
                }
                iIntValue = this.f20730n;
                th = th2;
                r6 = r7;
            }
            return za.w.a(wVar, kotlin.coroutines.jvm.internal.b.a((boolean) r5));
        }
    }

    /* JADX INFO: renamed from: w0.j$n */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {365, 366, 368, 369, 380, 384}, m = "readDataOrHandleCorruption")
    @Metadata(k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class n extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f20731j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f20732k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f20733l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Object f20734m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f20735n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f20736o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f20737p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ C1439j<T> f20738q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f20739r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(C1439j<T> c1439j, Ca.e<? super n> eVar) {
            super(eVar);
            this.f20738q = c1439j;
        }

        public final Object invokeSuspend(Object obj) {
            this.f20737p = obj;
            this.f20739r |= Integer.MIN_VALUE;
            return this.f20738q.y(false, this);
        }
    }

    /* JADX INFO: renamed from: w0.j$o */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2", f = "DataStoreImpl.kt", l = {370, 371}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "locked", "Lw0/e;", "<anonymous>", "(Z)Lw0/e;"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
    static final class o extends kotlin.coroutines.jvm.internal.l implements Ka.p<Boolean, Ca.e<? super C1434e<T>>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f20740j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f20741k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ boolean f20742l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ C1439j<T> f20743m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ int f20744n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(C1439j<T> c1439j, int i5, Ca.e<? super o> eVar) {
            super(2, eVar);
            this.f20743m = c1439j;
            this.f20744n = i5;
        }

        public final Object b(boolean z4, Ca.e<? super C1434e<T>> eVar) {
            return create(Boolean.valueOf(z4), eVar).invokeSuspend(G.a);
        }

        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            o oVar = new o(this.f20743m, this.f20744n, eVar);
            oVar.f20742l = ((Boolean) obj).booleanValue();
            return oVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return b(((Boolean) obj).booleanValue(), (Ca.e) obj2);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x005a  */
        /* JADX WARN: Code duplicated, block: B:23:0x005f  */
        public final Object invokeSuspend(Object obj) {
            boolean z4;
            int iIntValue;
            Object obj2;
            int iHashCode;
            Object objF = Da.b.f();
            int i5 = this.f20741k;
            if (i5 == 0) {
                za.s.b(obj);
                z4 = this.f20742l;
                C1439j<T> c1439j = this.f20743m;
                this.f20742l = z4;
                this.f20741k = 1;
                obj = c1439j.x(this);
                if (obj != objF) {
                }
                return objF;
            }
            if (i5 == 1) {
                z4 = this.f20742l;
                za.s.b(obj);
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f20740j;
                za.s.b(obj);
            }
            iIntValue = ((Number) obj).intValue();
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new C1434e(obj2, iHashCode, iIntValue);
            if (z4) {
                ab.s sVarR = this.f20743m.r();
                this.f20740j = obj;
                this.f20741k = 2;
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
            iIntValue = this.f20744n;
            obj2 = obj4;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new C1434e(obj2, iHashCode, iIntValue);
        }
    }

    /* JADX INFO: renamed from: w0.j$p */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$3", f = "DataStoreImpl.kt", l = {387, 388, 390}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lza/G;", "<anonymous>", "()V"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
    static final class p extends kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f20745j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f20746k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ N<T> f20747l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ C1439j<T> f20748m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ M f20749n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(N<T> n5, C1439j<T> c1439j, M m5, Ca.e<? super p> eVar) {
            super(1, eVar);
            this.f20747l = n5;
            this.f20748m = c1439j;
            this.f20749n = m5;
        }

        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new p(this.f20747l, this.f20748m, this.f20749n, eVar);
        }

        public final Object invoke(Ca.e<? super G> eVar) {
            return create(eVar).invokeSuspend(G.a);
        }

        public final Object invokeSuspend(Object obj) {
            M m5;
            N<T> n5;
            M m6;
            Object objF = Da.b.f();
            int i5 = this.f20746k;
            try {
                if (i5 == 0) {
                    za.s.b(obj);
                    n5 = this.f20747l;
                    C1439j<T> c1439j = this.f20748m;
                    this.f20745j = n5;
                    this.f20746k = 1;
                    obj = c1439j.x(this);
                    if (obj == objF) {
                    }
                    return objF;
                }
                if (i5 == 1) {
                    n5 = (N) this.f20745j;
                    za.s.b(obj);
                } else {
                    if (i5 != 2) {
                        if (i5 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        m5 = (M) this.f20745j;
                        za.s.b(obj);
                        m5.a = ((Number) obj).intValue();
                        return G.a;
                    }
                    m6 = (M) this.f20745j;
                    za.s.b(obj);
                }
                m6.a = ((Number) obj).intValue();
                return G.a;
                n5.a = obj;
                m6 = this.f20749n;
                ab.s sVarR = this.f20748m.r();
                this.f20745j = m6;
                this.f20746k = 2;
                obj = sVarR.a(this);
                if (obj == objF) {
                    return objF;
                }
                m6.a = ((Number) obj).intValue();
            } catch (CorruptionException unused) {
                M m7 = this.f20749n;
                C1439j<T> c1439j2 = this.f20748m;
                Object obj2 = this.f20747l.a;
                this.f20745j = m7;
                this.f20746k = 3;
                Object objB = c1439j2.B((T) obj2, true, (Ca.e<? super Integer>) this);
                if (objB != objF) {
                    obj = objB;
                    m5 = m7;
                }
                return objF;
            }
            return G.a;
        }
    }

    /* JADX INFO: renamed from: w0.j$q */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$readState$2", f = "DataStoreImpl.kt", l = {218, 226}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "LXa/J;", "Lw0/C;", "<anonymous>", "(LXa/J;)Lw0/C;"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
    static final class q extends kotlin.coroutines.jvm.internal.l implements Ka.p<J, Ca.e<? super C<T>>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f20750j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ C1439j<T> f20751k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f20752l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(C1439j<T> c1439j, boolean z4, Ca.e<? super q> eVar) {
            super(2, eVar);
            this.f20751k = c1439j;
            this.f20752l = z4;
        }

        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            return new q(this.f20751k, this.f20752l, eVar);
        }

        public final Object invoke(J j5, Ca.e<? super C<T>> eVar) {
            return create(j5, eVar).invokeSuspend(G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
        
            if (r5 == r0) goto L20;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object objF = Da.b.f();
            int i5 = this.f20750j;
            try {
                if (i5 != 0) {
                    if (i5 == 1) {
                        za.s.b(obj);
                    } else {
                        if (i5 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        za.s.b(obj);
                    }
                    return (C) obj;
                }
                za.s.b(obj);
                if (((C1439j) this.f20751k).inMemoryCache.a() instanceof ab.q) {
                    return ((C1439j) this.f20751k).inMemoryCache.a();
                }
                C1439j<T> c1439j = this.f20751k;
                this.f20750j = 1;
                if (c1439j.v(this) != objF) {
                }
                return objF;
                C1439j<T> c1439j2 = this.f20751k;
                boolean z4 = this.f20752l;
                this.f20750j = 2;
                obj = c1439j2.w(z4, this);
            } catch (Throwable th) {
                return new ab.w(th, -1);
            }
        }
    }

    /* JADX INFO: renamed from: w0.j$r */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lw0/E;", "a", "()Lw0/E;"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
    static final class r extends kotlin.jvm.internal.v implements Ka.a<E<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1439j<T> f20753a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(C1439j<T> c1439j) {
            super(0);
            this.f20753a = c1439j;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final E<T> invoke() {
            return ((C1439j) this.f20753a).storage.a();
        }
    }

    /* JADX INFO: renamed from: w0.j$s */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2", f = "DataStoreImpl.kt", l = {330, 331, 337}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\u008a@"}, d2 = {"<anonymous>", "T"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class s extends kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super T>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f20754j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f20755k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ C1439j<T> f20756l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Ca.i f20757m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Ka.p<T, Ca.e<? super T>, Object> f20758n;

        /* JADX INFO: renamed from: w0.j$s$a */
        /* JADX INFO: compiled from: DataStoreImpl.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2$newData$1", f = "DataStoreImpl.kt", l = {331}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "LXa/J;", "<anonymous>"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
        static final class a extends kotlin.coroutines.jvm.internal.l implements Ka.p<J, Ca.e<? super T>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f20759j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ Ka.p<T, Ca.e<? super T>, Object> f20760k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ C1434e<T> f20761l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Ka.p<? super T, ? super Ca.e<? super T>, ? extends Object> pVar, C1434e<T> c1434e, Ca.e<? super a> eVar) {
                super(2, eVar);
                this.f20760k = pVar;
                this.f20761l = c1434e;
            }

            public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
                return new a(this.f20760k, this.f20761l, eVar);
            }

            public final Object invoke(J j5, Ca.e<? super T> eVar) {
                return create(j5, eVar).invokeSuspend(G.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = Da.b.f();
                int i5 = this.f20759j;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    za.s.b(obj);
                    return obj;
                }
                za.s.b(obj);
                Ka.p<T, Ca.e<? super T>, Object> pVar = this.f20760k;
                T tC = this.f20761l.c();
                this.f20759j = 1;
                Object objInvoke = pVar.invoke(tC, this);
                return objInvoke == objF ? objF : objInvoke;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        s(C1439j<T> c1439j, Ca.i iVar, Ka.p<? super T, ? super Ca.e<? super T>, ? extends Object> pVar, Ca.e<? super s> eVar) {
            super(1, eVar);
            this.f20756l = c1439j;
            this.f20757m = iVar;
            this.f20758n = pVar;
        }

        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new s(this.f20756l, this.f20757m, this.f20758n, eVar);
        }

        public final Object invoke(Ca.e<? super T> eVar) {
            return create(eVar).invokeSuspend(G.a);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x005e  */
        public final Object invokeSuspend(Object obj) throws CorruptionException {
            C1434e c1434e;
            C1439j<T> c1439j;
            Object objF = Da.b.f();
            int i5 = this.f20755k;
            if (i5 == 0) {
                za.s.b(obj);
                C1439j<T> c1439j2 = this.f20756l;
                this.f20755k = 1;
                obj = c1439j2.y(true, this);
                if (obj != objF) {
                }
                return objF;
            }
            if (i5 == 1) {
                za.s.b(obj);
            } else {
                if (i5 != 2) {
                    if (i5 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj2 = this.f20754j;
                    za.s.b(obj);
                    return obj2;
                }
                c1434e = (C1434e) this.f20754j;
                za.s.b(obj);
            }
            c1434e.b();
            if (!kotlin.jvm.internal.t.a(c1434e.c(), obj)) {
                c1439j = this.f20756l;
                this.f20754j = obj;
                this.f20755k = 3;
                if (c1439j.B((T) obj, true, (Ca.e<? super Integer>) this) == objF) {
                    return objF;
                }
            }
            return obj;
            c1434e = (C1434e) obj;
            Ca.i iVar = this.f20757m;
            a aVar = new a(this.f20758n, c1434e, null);
            this.f20754j = c1434e;
            this.f20755k = 2;
            obj = Xa.g.g(iVar, aVar, this);
            if (obj != objF) {
                c1434e.b();
                if (!kotlin.jvm.internal.t.a(c1434e.c(), obj)) {
                    c1439j = this.f20756l;
                    this.f20754j = obj;
                    this.f20755k = 3;
                    if (c1439j.B((T) obj, true, (Ca.e<? super Integer>) this) == objF) {
                    }
                }
                return obj;
            }
            return objF;
        }
    }

    /* JADX INFO: renamed from: w0.j$t */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$updateData$2", f = "DataStoreImpl.kt", l = {169}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "LXa/J;", "<anonymous>"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
    static final class t extends kotlin.coroutines.jvm.internal.l implements Ka.p<J, Ca.e<? super T>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f20762j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f20763k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ C1439j<T> f20764l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Ka.p<T, Ca.e<? super T>, Object> f20765m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        t(C1439j<T> c1439j, Ka.p<? super T, ? super Ca.e<? super T>, ? extends Object> pVar, Ca.e<? super t> eVar) {
            super(2, eVar);
            this.f20764l = c1439j;
            this.f20765m = pVar;
        }

        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            t tVar = new t(this.f20764l, this.f20765m, eVar);
            tVar.f20763k = obj;
            return tVar;
        }

        public final Object invoke(J j5, Ca.e<? super T> eVar) {
            return create(j5, eVar).invokeSuspend(G.a);
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = Da.b.f();
            int i5 = this.f20762j;
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.s.b(obj);
                return obj;
            }
            za.s.b(obj);
            J j5 = (J) this.f20763k;
            Xa.v vVarB = Xa.x.b((w0) null, 1, (Object) null);
            ((C1439j) this.f20764l).writeActor.e(new w0.v.a(this.f20765m, vVarB, ((C1439j) this.f20764l).inMemoryCache.a(), j5.getCoroutineContext()));
            this.f20762j = 1;
            Object objK0 = vVarB.K0(this);
            return objK0 == objF ? objF : objK0;
        }
    }

    /* JADX INFO: renamed from: w0.j$u */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "it", "Lza/G;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
    static final class u extends kotlin.jvm.internal.v implements Ka.l<Throwable, G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1439j<T> f20766a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(C1439j<T> c1439j) {
            super(1);
            this.f20766a = c1439j;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            invoke((Throwable) obj);
            return G.a;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(Throwable th) throws NoWhenBranchMatchedException {
            if (th != null) {
                ((C1439j) this.f20766a).inMemoryCache.c(new ab.q(th));
            }
            if (((C1439j) this.f20766a).storageConnectionDelegate.isInitialized()) {
                this.f20766a.s().close();
            }
        }
    }

    /* JADX INFO: renamed from: w0.j$v */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "Lw0/v$a;", "msg", "", "ex", "Lza/G;", "a", "(Lw0/v$a;Ljava/lang/Throwable;)V"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
    static final class v extends kotlin.jvm.internal.v implements Ka.p<w0.v.a<T>, Throwable, G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final v f20767a = new v();

        v() {
            super(2);
        }

        public final void a(w0.v.a<T> aVar, Throwable th) {
            kotlin.jvm.internal.t.f(aVar, "msg");
            Xa.v<T> vVarA = aVar.a();
            if (th == null) {
                th = new CancellationException("DataStore scope was cancelled before updateData could complete");
            }
            vVarA.T(th);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((w0.v.a) obj, (Throwable) obj2);
            return G.a;
        }
    }

    /* JADX INFO: renamed from: w0.j$w */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$writeActor$3", f = "DataStoreImpl.kt", l = {207}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lw0/v$a;", "msg", "Lza/G;", "<anonymous>", "(Lw0/v$a;)V"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
    static final class w extends kotlin.coroutines.jvm.internal.l implements Ka.p<w0.v.a<T>, Ca.e<? super G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f20768j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f20769k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ C1439j<T> f20770l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        w(C1439j<T> c1439j, Ca.e<? super w> eVar) {
            super(2, eVar);
            this.f20770l = c1439j;
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w0.v.a<T> aVar, Ca.e<? super G> eVar) {
            return create(aVar, eVar).invokeSuspend(G.a);
        }

        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            w wVar = new w(this.f20770l, eVar);
            wVar.f20769k = obj;
            return wVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = Da.b.f();
            int i5 = this.f20768j;
            if (i5 == 0) {
                za.s.b(obj);
                w0.v.a aVar = (w0.v.a) this.f20769k;
                C1439j<T> c1439j = this.f20770l;
                this.f20768j = 1;
                if (c1439j.t(aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.s.b(obj);
            }
            return G.a;
        }
    }

    /* JADX INFO: renamed from: w0.j$x */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {348}, m = "writeData$datastore_core_release")
    @Metadata(k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class x extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f20771j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f20772k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ C1439j<T> f20773l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f20774m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        x(C1439j<T> c1439j, Ca.e<? super x> eVar) {
            super(eVar);
            this.f20773l = c1439j;
        }

        public final Object invokeSuspend(Object obj) {
            this.f20772k = obj;
            this.f20774m |= Integer.MIN_VALUE;
            return this.f20773l.B(null, false, this);
        }
    }

    /* JADX INFO: renamed from: w0.j$y */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$writeData$2", f = "DataStoreImpl.kt", l = {352, 353}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lw0/J;", "Lza/G;", "<anonymous>", "(Lw0/J;)V"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
    static final class y extends kotlin.coroutines.jvm.internal.l implements Ka.p<J<T>, Ca.e<? super G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f20775j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f20776k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private /* synthetic */ Object f20777l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ M f20778m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ C1439j<T> f20779n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ T f20780o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ boolean f20781p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(M m5, C1439j<T> c1439j, T t5, boolean z4, Ca.e<? super y> eVar) {
            super(2, eVar);
            this.f20778m = m5;
            this.f20779n = c1439j;
            this.f20780o = t5;
            this.f20781p = z4;
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(J<T> j5, Ca.e<? super G> eVar) {
            return create(j5, eVar).invokeSuspend(G.a);
        }

        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            y yVar = new y(this.f20778m, this.f20779n, this.f20780o, this.f20781p, eVar);
            yVar.f20777l = obj;
            return yVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x005a, code lost:
        
            if (r3.b(r7, r6) == r0) goto L16;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            M m5;
            J j5;
            Object objF = Da.b.f();
            int i5 = this.f20776k;
            if (i5 != 0) {
                if (i5 == 1) {
                    m5 = (M) this.f20775j;
                    j5 = (J) this.f20777l;
                    za.s.b(obj);
                } else {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    za.s.b(obj);
                }
                if (this.f20781p) {
                    ab.k kVar = ((C1439j) this.f20779n).inMemoryCache;
                    T t5 = this.f20780o;
                    kVar.c(new C1434e(t5, t5 != null ? t5.hashCode() : 0, this.f20778m.a));
                }
                return G.a;
            }
            za.s.b(obj);
            J j6 = (J) this.f20777l;
            m5 = this.f20778m;
            ab.s sVarR = this.f20779n.r();
            this.f20777l = j6;
            this.f20775j = m5;
            this.f20776k = 1;
            Object objD = sVarR.d(this);
            if (objD != objF) {
                j5 = j6;
                obj = objD;
            }
            return objF;
            m5.a = ((Number) obj).intValue();
            T t6 = this.f20780o;
            this.f20777l = null;
            this.f20775j = null;
            this.f20776k = 2;
        }
    }

    public C1439j(D<T> d5, List<? extends Ka.p<? super ab.r<T>, ? super Ca.e<? super G>, ? extends Object>> list, InterfaceC1433d<T> interfaceC1433d, J j5) {
        kotlin.jvm.internal.t.f(d5, "storage");
        kotlin.jvm.internal.t.f(list, "initTasksList");
        kotlin.jvm.internal.t.f(interfaceC1433d, "corruptionHandler");
        kotlin.jvm.internal.t.f(j5, "scope");
        this.storage = d5;
        this.corruptionHandler = interfaceC1433d;
        this.scope = j5;
        this.data = ab.f.m(new d(this, null));
        this.collectorMutex = gb.g.b(false, 1, (Object) null);
        this.inMemoryCache = new ab.k<>();
        this.readAndInit = new b(this, list);
        this.storageConnectionDelegate = za.l.a(new r(this));
        this.coordinator = za.l.a(new c(this));
        this.writeActor = new A<>(j5, new u(this), v.f20767a, new w(this, null));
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
            int i5 = eVar2.f20695n;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                eVar2.f20695n = i5 - Integer.MIN_VALUE;
            } else {
                eVar2 = new e(this, eVar);
            }
        } else {
            eVar2 = new e(this, eVar);
        }
        Object obj = eVar2.f20693l;
        Object objF = Da.b.f();
        int i6 = eVar2.f20695n;
        if (i6 == 0) {
            za.s.b(obj);
            aVar = this.collectorMutex;
            eVar2.f20691j = this;
            eVar2.f20692k = aVar;
            eVar2.f20695n = 1;
            if (aVar.d((Object) null, eVar2) == objF) {
                return objF;
            }
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a aVar2 = (a) eVar2.f20692k;
            C1439j<T> c1439j = (C1439j) eVar2.f20691j;
            za.s.b(obj);
            aVar = aVar2;
            this = c1439j;
        }
        try {
            int i7 = this.collectorCounter - 1;
            this.collectorCounter = i7;
            if (i7 == 0) {
                w0 w0Var = this.collectorJob;
                if (w0Var != null) {
                    w0.a.a(w0Var, (CancellationException) null, 1, (Object) null);
                }
                this.collectorJob = null;
            }
            G g5 = G.a;
            return G.a;
        } finally {
            aVar.g((Object) null);
        }
    }

    private final <R> Object q(boolean z4, Ka.l<? super Ca.e<? super R>, ? extends Object> lVar, Ca.e<? super R> eVar) {
        return z4 ? lVar.invoke(eVar) : r().c(new f(lVar, null), eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ab.s r() {
        return (ab.s) this.coordinator.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b7, code lost:
    
        if (r8 == r1) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(w0.v.a<T> aVar, Ca.e<? super G> eVar) {
        g gVar;
        Object objB;
        C1439j<T> c1439jA;
        Object objA;
        if (eVar instanceof g) {
            gVar = (g) eVar;
            int i5 = gVar.f20703o;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                gVar.f20703o = i5 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, eVar);
            }
        } else {
            gVar = new g(this, eVar);
        }
        Object obj = gVar.f20701m;
        Object objF = Da.b.f();
        int i6 = gVar.f20703o;
        boolean z4 = true;
        try {
            if (i6 != 0) {
                if (i6 == 1) {
                    this = (Xa.v) gVar.f20698j;
                } else if (i6 == 2) {
                    C1439j<T> c1439j = (Xa.v) gVar.f20700l;
                    C1439j<T> c1439j2 = (C1439j) gVar.f20699k;
                    w0.v.a<T> aVar2 = (w0.v.a) gVar.f20698j;
                    za.s.b(obj);
                    c1439jA = c1439j;
                    this = c1439j2;
                    aVar = aVar2;
                } else {
                    if (i6 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = (Xa.v) gVar.f20698j;
                }
                za.s.b(obj);
                objB = za.r.b(obj);
                Xa.x.c(this, objB);
                return G.a;
            }
            za.s.b(obj);
            c1439jA = aVar.a();
            try {
                za.r.a aVar3 = za.r.b;
                C<T> cA = this.inMemoryCache.a();
                if (cA instanceof C1434e) {
                    Ka.p<? super T, ? super Ca.e<? super T>, ? extends Object> pVarD = aVar.d();
                    Ca.i callerContext = aVar.getCallerContext();
                    gVar.f20698j = c1439jA;
                    gVar.f20703o = 1;
                    objA = A(pVarD, callerContext, gVar);
                    if (objA == objF) {
                    }
                    C1439j<T> c1439j3 = c1439jA;
                    obj = objA;
                    this = c1439j3;
                    objB = za.r.b(obj);
                    Xa.x.c(this, objB);
                    return G.a;
                }
                if (!(cA instanceof ab.w)) {
                    z4 = cA instanceof G;
                }
                if (!z4) {
                    if (cA instanceof ab.q) {
                        throw ((ab.q) cA).getFinalException();
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (cA != aVar.c()) {
                    kotlin.jvm.internal.t.d(cA, "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$2>");
                    throw ((ab.w) cA).getReadException();
                }
                gVar.f20698j = aVar;
                gVar.f20699k = this;
                gVar.f20700l = c1439jA;
                gVar.f20703o = 2;
                if (v(gVar) == objF) {
                }
                return objF;
            } catch (Throwable th) {
                th = th;
                this = c1439jA;
                za.r.a aVar4 = za.r.b;
                objB = za.r.b(za.s.a(th));
            }
            Ka.p<? super T, ? super Ca.e<? super T>, ? extends Object> pVarD2 = aVar.d();
            Ca.i callerContext2 = aVar.getCallerContext();
            gVar.f20698j = c1439jA;
            gVar.f20699k = null;
            gVar.f20700l = null;
            gVar.f20703o = 3;
            objA = this.A(pVarD2, callerContext2, gVar);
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
            int i5 = hVar.f20708n;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                hVar.f20708n = i5 - Integer.MIN_VALUE;
            } else {
                hVar = new h(this, eVar);
            }
        } else {
            hVar = new h(this, eVar);
        }
        Object obj = hVar.f20706l;
        Object objF = Da.b.f();
        int i6 = hVar.f20708n;
        if (i6 == 0) {
            za.s.b(obj);
            aVar = this.collectorMutex;
            hVar.f20704j = this;
            hVar.f20705k = aVar;
            hVar.f20708n = 1;
            if (aVar.d((Object) null, hVar) == objF) {
                return objF;
            }
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a aVar2 = (a) hVar.f20705k;
            C1439j<T> c1439j = (C1439j) hVar.f20704j;
            za.s.b(obj);
            aVar = aVar2;
            this = c1439j;
        }
        try {
            int i7 = this.collectorCounter + 1;
            this.collectorCounter = i7;
            if (i7 == 1) {
                this.collectorJob = Xa.g.d(this.scope, (Ca.i) null, (L) null, new i(this, null), 3, (Object) null);
            }
            G g5 = G.a;
            return G.a;
        } finally {
            aVar.g((Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
    
        if (r2.c(r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(Ca.e<? super G> eVar) throws Throwable {
        C0225j c0225j;
        int iIntValue;
        C1439j<T> c1439j;
        int i5;
        Throwable th;
        if (eVar instanceof C0225j) {
            c0225j = (C0225j) eVar;
            int i6 = c0225j.f20716n;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c0225j.f20716n = i6 - Integer.MIN_VALUE;
            } else {
                c0225j = new C0225j(this, eVar);
            }
        } else {
            c0225j = new C0225j(this, eVar);
        }
        Object objA = c0225j.f20714l;
        Object objF = Da.b.f();
        int i7 = c0225j.f20716n;
        try {
            if (i7 == 0) {
                za.s.b(objA);
                ab.s sVarR = r();
                c0225j.f20712j = this;
                c0225j.f20716n = 1;
                objA = sVarR.a(c0225j);
                if (objA != objF) {
                }
                return objF;
            }
            if (i7 != 1) {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i5 = c0225j.f20713k;
                c1439j = (C1439j) c0225j.f20712j;
                try {
                    za.s.b(objA);
                    return G.a;
                } catch (Throwable th2) {
                    th = th2;
                    c1439j.inMemoryCache.c(new ab.w(th, i5));
                    throw th;
                }
            }
            this = (C1439j) c0225j.f20712j;
            za.s.b(objA);
            C1439j<T>.b bVar = this.readAndInit;
            c0225j.f20712j = this;
            c0225j.f20713k = iIntValue;
            c0225j.f20716n = 2;
        } catch (Throwable th3) {
            c1439j = this;
            i5 = iIntValue;
            th = th3;
            c1439j.inMemoryCache.c(new ab.w(th, i5));
            throw th;
        }
        iIntValue = ((Number) objA).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:45:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object w(boolean z4, Ca.e<? super C<T>> eVar) throws NoWhenBranchMatchedException {
        k kVar;
        C1439j<T> c1439j;
        C<T> c5;
        C1439j<T> c1439j2;
        za.q qVar;
        C<T> c6;
        if (eVar instanceof k) {
            kVar = (k) eVar;
            int i5 = kVar.f20722o;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                kVar.f20722o = i5 - Integer.MIN_VALUE;
            } else {
                kVar = new k(this, eVar);
            }
        } else {
            kVar = new k(this, eVar);
        }
        Object objE = kVar.f20720m;
        Object objF = Da.b.f();
        int i6 = kVar.f20722o;
        if (i6 == 0) {
            za.s.b(objE);
            C<T> cA = this.inMemoryCache.a();
            if (cA instanceof G) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            ab.s sVarR = r();
            kVar.f20717j = this;
            kVar.f20718k = cA;
            kVar.f20719l = z4;
            kVar.f20722o = 1;
            Object objA = sVarR.a(kVar);
            if (objA != objF) {
                c1439j = this;
                c5 = cA;
                objE = objA;
            }
            return objF;
        }
        if (i6 != 1) {
            if (i6 == 2) {
                c1439j2 = (C1439j) kVar.f20717j;
                za.s.b(objE);
                qVar = (za.q) objE;
                c6 = (C) qVar.a();
                if (((Boolean) qVar.b()).booleanValue()) {
                    c1439j2.inMemoryCache.c(c6);
                }
                return c6;
            }
            if (i6 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1439j2 = (C1439j) kVar.f20717j;
            za.s.b(objE);
            qVar = (za.q) objE;
            c6 = (C) qVar.a();
            if (((Boolean) qVar.b()).booleanValue()) {
                c1439j2.inMemoryCache.c(c6);
            }
            return c6;
        }
        z4 = kVar.f20719l;
        c5 = (C) kVar.f20718k;
        c1439j = (C1439j) kVar.f20717j;
        za.s.b(objE);
        int iIntValue = ((Number) objE).intValue();
        boolean z5 = c5 instanceof C1434e;
        int version = z5 ? c5.getVersion() : -1;
        if (z5 && iIntValue == version) {
            return c5;
        }
        if (z4) {
            ab.s sVarR2 = c1439j.r();
            l lVar = new l(c1439j, null);
            kVar.f20717j = c1439j;
            kVar.f20718k = null;
            kVar.f20722o = 2;
            objE = sVarR2.c(lVar, kVar);
            if (objE != objF) {
                c1439j2 = c1439j;
                qVar = (za.q) objE;
                c6 = (C) qVar.a();
                if (((Boolean) qVar.b()).booleanValue()) {
                    c1439j2.inMemoryCache.c(c6);
                }
                return c6;
            }
        } else {
            ab.s sVarR3 = c1439j.r();
            m mVar = new m(c1439j, version, null);
            kVar.f20717j = c1439j;
            kVar.f20718k = null;
            kVar.f20722o = 3;
            objE = sVarR3.e(mVar, kVar);
            if (objE != objF) {
                c1439j2 = c1439j;
                qVar = (za.q) objE;
                c6 = (C) qVar.a();
                if (((Boolean) qVar.b()).booleanValue()) {
                    c1439j2.inMemoryCache.c(c6);
                }
                return c6;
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
    public final Object y(boolean z4, Ca.e<? super C1434e<T>> eVar) throws CorruptionException {
        n nVar;
        N n5;
        CorruptionException corruptionException;
        C1439j<T> c1439j;
        boolean z5;
        N n6;
        M m5;
        CorruptionException corruptionException2;
        p pVar;
        M m6;
        N n7;
        int iHashCode;
        Object objA;
        C1439j<T> c1439j2;
        int i5;
        Object obj;
        if (eVar instanceof n) {
            nVar = (n) eVar;
            int i6 = nVar.f20739r;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                nVar.f20739r = i6 - Integer.MIN_VALUE;
            } else {
                nVar = new n(this, eVar);
            }
        } else {
            nVar = new n(this, eVar);
        }
        Object objA2 = nVar.f20737p;
        Object objF = Da.b.f();
        try {
            switch (nVar.f20739r) {
                case 0:
                    za.s.b(objA2);
                    if (z4) {
                        nVar.f20731j = this;
                        nVar.f20735n = z4;
                        nVar.f20739r = 1;
                        objA2 = x(nVar);
                        if (objA2 != objF) {
                            if (objA2 != null) {
                                iHashCode = objA2.hashCode();
                            } else {
                                iHashCode = 0;
                            }
                            ab.s sVarR = this.r();
                            nVar.f20731j = this;
                            nVar.f20732k = objA2;
                            nVar.f20735n = z4;
                            nVar.f20736o = iHashCode;
                            nVar.f20739r = 2;
                            objA = sVarR.a(nVar);
                            if (objA != objF) {
                                c1439j2 = this;
                                i5 = iHashCode;
                                obj = objA2;
                                objA2 = objA;
                                return new C1434e(obj, i5, ((Number) objA2).intValue());
                            }
                        }
                    } else {
                        ab.s sVarR2 = r();
                        nVar.f20731j = this;
                        nVar.f20735n = z4;
                        nVar.f20739r = 3;
                        objA2 = sVarR2.a(nVar);
                        if (objA2 != objF) {
                            int iIntValue = ((Number) objA2).intValue();
                            ab.s sVarR3 = this.r();
                            o oVar = new o(this, iIntValue, null);
                            nVar.f20731j = this;
                            nVar.f20735n = z4;
                            nVar.f20739r = 4;
                            objA2 = sVarR3.e(oVar, nVar);
                            if (objA2 == objF) {
                            }
                            return (C1434e) objA2;
                        }
                    }
                    return objF;
                case 1:
                    z4 = nVar.f20735n;
                    this = (C1439j) nVar.f20731j;
                    za.s.b(objA2);
                    if (objA2 != null) {
                        iHashCode = objA2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    ab.s sVarR4 = this.r();
                    nVar.f20731j = this;
                    nVar.f20732k = objA2;
                    nVar.f20735n = z4;
                    nVar.f20736o = iHashCode;
                    nVar.f20739r = 2;
                    objA = sVarR4.a(nVar);
                    if (objA != objF) {
                        c1439j2 = this;
                        i5 = iHashCode;
                        obj = objA2;
                        objA2 = objA;
                        return new C1434e(obj, i5, ((Number) objA2).intValue());
                    }
                    return objF;
                case 2:
                    i5 = nVar.f20736o;
                    z4 = nVar.f20735n;
                    obj = nVar.f20732k;
                    c1439j2 = (C1439j) nVar.f20731j;
                    try {
                        za.s.b(objA2);
                        return new C1434e(obj, i5, ((Number) objA2).intValue());
                    } catch (CorruptionException e5) {
                        e = e5;
                        this = c1439j2;
                        n5 = new N();
                        InterfaceC1433d<T> interfaceC1433d = this.corruptionHandler;
                        nVar.f20731j = this;
                        nVar.f20732k = e;
                        nVar.f20733l = n5;
                        nVar.f20734m = n5;
                        nVar.f20735n = z4;
                        nVar.f20739r = 5;
                        Object objA3 = interfaceC1433d.a(e, nVar);
                        if (objA3 != objF) {
                            corruptionException = e;
                            objA2 = objA3;
                            c1439j = this;
                            z5 = z4;
                            n6 = n5;
                            n6.a = objA2;
                            m5 = new M();
                            try {
                                pVar = new p(n5, c1439j, m5, null);
                                nVar.f20731j = corruptionException;
                                nVar.f20732k = n5;
                                nVar.f20733l = m5;
                                nVar.f20734m = null;
                                nVar.f20739r = 6;
                                if (c1439j.q(z5, pVar, nVar) != objF) {
                                    m6 = m5;
                                    n7 = n5;
                                    Object obj2 = n7.a;
                                    return new C1434e(obj2, obj2 != null ? obj2.hashCode() : 0, m6.a);
                                }
                            } catch (Throwable th) {
                                th = th;
                                corruptionException2 = corruptionException;
                                za.e.a(corruptionException2, th);
                                throw corruptionException2;
                            }
                        }
                        return objF;
                    }
                case 3:
                    z4 = nVar.f20735n;
                    this = (C1439j) nVar.f20731j;
                    za.s.b(objA2);
                    int iIntValue2 = ((Number) objA2).intValue();
                    ab.s sVarR5 = this.r();
                    o oVar2 = new o(this, iIntValue2, null);
                    nVar.f20731j = this;
                    nVar.f20735n = z4;
                    nVar.f20739r = 4;
                    objA2 = sVarR5.e(oVar2, nVar);
                    if (objA2 == objF) {
                        return objF;
                    }
                    return (C1434e) objA2;
                case 4:
                    boolean z6 = nVar.f20735n;
                    za.s.b(objA2);
                    return (C1434e) objA2;
                case 5:
                    z5 = nVar.f20735n;
                    n6 = (N) nVar.f20734m;
                    n5 = (N) nVar.f20733l;
                    corruptionException = (CorruptionException) nVar.f20732k;
                    c1439j = (C1439j) nVar.f20731j;
                    za.s.b(objA2);
                    n6.a = objA2;
                    m5 = new M();
                    pVar = new p(n5, c1439j, m5, null);
                    nVar.f20731j = corruptionException;
                    nVar.f20732k = n5;
                    nVar.f20733l = m5;
                    nVar.f20734m = null;
                    nVar.f20739r = 6;
                    if (c1439j.q(z5, pVar, nVar) != objF) {
                        m6 = m5;
                        n7 = n5;
                        Object obj3 = n7.a;
                        return new C1434e(obj3, obj3 != null ? obj3.hashCode() : 0, m6.a);
                    }
                    return objF;
                case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    m6 = (M) nVar.f20733l;
                    n7 = (N) nVar.f20732k;
                    corruptionException2 = (CorruptionException) nVar.f20731j;
                    try {
                        za.s.b(objA2);
                        Object obj4 = n7.a;
                        return new C1434e(obj4, obj4 != null ? obj4.hashCode() : 0, m6.a);
                    } catch (Throwable th2) {
                        th = th2;
                        za.e.a(corruptionException2, th);
                        throw corruptionException2;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CorruptionException e6) {
            e = e6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object z(boolean z4, Ca.e<? super C<T>> eVar) {
        return Xa.g.g(this.scope.getCoroutineContext(), new q(this, z4, null), eVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B(T t5, boolean z4, Ca.e<? super Integer> eVar) {
        x xVar;
        M m5;
        if (eVar instanceof x) {
            xVar = (x) eVar;
            int i5 = xVar.f20774m;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                xVar.f20774m = i5 - Integer.MIN_VALUE;
            } else {
                xVar = new x(this, eVar);
            }
        } else {
            xVar = new x(this, eVar);
        }
        Object obj = xVar.f20772k;
        Object objF = Da.b.f();
        int i6 = xVar.f20774m;
        if (i6 == 0) {
            za.s.b(obj);
            M m6 = new M();
            E<T> eS = s();
            y yVar = new y(m6, this, t5, z4, null);
            xVar.f20771j = m6;
            xVar.f20774m = 1;
            if (eS.e(yVar, xVar) == objF) {
                return objF;
            }
            m5 = m6;
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            m5 = (M) xVar.f20771j;
            za.s.b(obj);
        }
        return kotlin.coroutines.jvm.internal.b.b(m5.a);
    }

    @Override // ab.InterfaceC1437h
    public Object a(Ka.p<? super T, ? super Ca.e<? super T>, ? extends Object> pVar, Ca.e<? super T> eVar) {
        I i5 = (I) eVar.getContext().get(I.Companion.C0218a.f20608a);
        if (i5 != null) {
            i5.b(this);
        }
        return Xa.g.g(new I(i5, this), new t(this, pVar, null), eVar);
    }

    @Override // ab.InterfaceC1437h
    public ab.d<T> getData() {
        return this.data;
    }

    public final E<T> s() {
        return (E) this.storageConnectionDelegate.getValue();
    }
}
