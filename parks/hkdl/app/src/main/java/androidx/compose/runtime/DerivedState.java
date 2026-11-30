package androidx.compose.runtime;

import androidx.collection.y0;
import androidx.collection.z0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.l3;
import s1.IntRef;

/* JADX INFO: renamed from: androidx.compose.runtime.g, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001.B%\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJA\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u0014R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010!R\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010\u0018\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006/"}, d2 = {"Landroidx/compose/runtime/g;", "T", "Lv1/a0;", "Landroidx/compose/runtime/h;", "Lkotlin/Function0;", "calculation", "Lk1/l3;", "policy", "<init>", "(Lkotlin/jvm/functions/Function0;Lk1/l3;)V", "Landroidx/compose/runtime/g$a;", "readable", "Landroidx/compose/runtime/snapshots/g;", "snapshot", "", "forceDependencyReads", "H", "(Landroidx/compose/runtime/g$a;Landroidx/compose/runtime/snapshots/g;ZLkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/g$a;", "", "J", "()Ljava/lang/String;", "Lv1/b0;", "G", "(Landroidx/compose/runtime/snapshots/g;)Lv1/b0;", "value", "", "t", "(Lv1/b0;)V", "toString", "b", "Lkotlin/jvm/functions/Function0;", "c", "Lk1/l3;", "()Lk1/l3;", "d", "Landroidx/compose/runtime/g$a;", "first", "u", "()Lv1/b0;", "firstStateRecord", "getValue", "()Ljava/lang/Object;", "Landroidx/compose/runtime/h$a;", "z", "()Landroidx/compose/runtime/h$a;", "currentRecord", "a", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDerivedState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DerivedState.kt\nandroidx/compose/runtime/DerivedSnapshotState\n+ 2 DerivedState.kt\nandroidx/compose/runtime/SnapshotStateKt__DerivedStateKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 8 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n*L\n1#1,398:1\n370#2,2:399\n372#2,2:409\n82#2:411\n81#2,3:413\n375#2,2:441\n82#2:443\n81#2,3:445\n370#2,2:448\n372#2,5:458\n424#3,8:401\n424#3,8:450\n1#4:412\n1#4:444\n395#5,4:416\n367#5,6:420\n377#5,3:427\n380#5,9:431\n399#5:440\n1399#6:426\n1270#6:430\n1893#7:463\n1893#7:465\n2474#7:467\n2474#7:468\n2474#7:469\n33#8:464\n33#8:466\n*S KotlinDebug\n*F\n+ 1 DerivedState.kt\nandroidx/compose/runtime/DerivedSnapshotState\n*L\n188#1:399,2\n188#1:409,2\n190#1:411\n190#1:413,3\n188#1:441,2\n204#1:443\n204#1:445,3\n206#1:448,2\n206#1:458,5\n188#1:401,8\n206#1:450,8\n190#1:412\n204#1:444\n192#1:416,4\n192#1:420,6\n192#1:427,3\n192#1:431,9\n192#1:440\n192#1:426\n192#1:430\n231#1:463\n254#1:465\n296#1:467\n306#1:468\n312#1:469\n231#1:464\n254#1:466\n*E\n"})
final class DerivedState<T> extends v1.a0 implements h<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Function0<T> calculation;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final l3<T> policy;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private a<T> first = new a<>(androidx.compose.runtime.snapshots.j.M().getSnapshotId());

    /* JADX INFO: renamed from: androidx.compose.runtime.g$a */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0007\u0018\u0000 <*\u0004\b\u0001\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003:\u0001:B\u0013\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0016\u001a\u00020\u00152\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00182\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0019\u0010\u001aR&\u0010\u001f\u001a\u00060\u0004j\u0002`\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\bR\"\u0010%\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R(\u0010-\u001a\b\u0012\u0004\u0012\u00020'0&8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u00105\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00109\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010 \u001a\u0004\b7\u0010\"\"\u0004\b8\u0010$R\u0014\u0010;\u001a\u00028\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u00102¨\u0006="}, d2 = {"Landroidx/compose/runtime/g$a;", "T", "Lv1/b0;", "Landroidx/compose/runtime/h$a;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "<init>", "(J)V", "value", "", "c", "(Lv1/b0;)V", "d", "()Lv1/b0;", "e", "(J)Lv1/b0;", "Landroidx/compose/runtime/h;", "derivedState", "Landroidx/compose/runtime/snapshots/g;", "snapshot", "", "l", "(Landroidx/compose/runtime/h;Landroidx/compose/runtime/snapshots/g;)Z", "", "m", "(Landroidx/compose/runtime/h;Landroidx/compose/runtime/snapshots/g;)I", "J", "getValidSnapshotId", "()J", "q", "validSnapshotId", "I", "getValidSnapshotWriteCount", "()I", "r", "(I)V", "validSnapshotWriteCount", "Landroidx/collection/y0;", "Lv1/z;", "Landroidx/collection/y0;", "b", "()Landroidx/collection/y0;", "n", "(Landroidx/collection/y0;)V", "dependencies", "", "f", "Ljava/lang/Object;", "k", "()Ljava/lang/Object;", "o", "(Ljava/lang/Object;)V", "result", "g", "getResultHash", "p", "resultHash", "a", "currentValue", "h", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDerivedState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DerivedState.kt\nandroidx/compose/runtime/DerivedSnapshotState$ResultRecord\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 DerivedState.kt\nandroidx/compose/runtime/SnapshotStateKt__DerivedStateKt\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 6 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 7 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,398:1\n1893#2:399\n1893#2:401\n1893#2:403\n33#3:400\n33#3:402\n33#3:404\n370#4,2:405\n372#4,2:415\n375#4,2:442\n424#5,8:407\n395#6,4:417\n367#6,6:421\n377#6,3:428\n380#6,9:432\n399#6:441\n1399#7:427\n1270#7:431\n*S KotlinDebug\n*F\n+ 1 DerivedState.kt\nandroidx/compose/runtime/DerivedSnapshotState$ResultRecord\n*L\n117#1:399\n126#1:401\n137#1:403\n117#1:400\n126#1:402\n137#1:404\n139#1:405,2\n139#1:415,2\n139#1:442,2\n139#1:407,8\n140#1:417,4\n140#1:421,6\n140#1:428,3\n140#1:432,9\n140#1:441\n140#1:427\n140#1:431\n*E\n"})
    public static final class a<T> extends v1.b0 implements h.a<T> {

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f4625i = 8;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final Object f4626j = new Object();

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private long validSnapshotId;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private int validSnapshotWriteCount;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private y0<v1.z> dependencies;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private Object result;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private int resultHash;

        /* JADX INFO: renamed from: androidx.compose.runtime.g$a$a, reason: collision with other inner class name and from kotlin metadata */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/runtime/g$a$a;", "", "<init>", "()V", "Unset", "Ljava/lang/Object;", "a", "()Ljava/lang/Object;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Object a() {
                return a.f4626j;
            }

            private Companion() {
            }
        }

        public a(long j6) {
            super(j6);
            this.dependencies = z0.a();
            this.result = f4626j;
        }

        @Override // androidx.compose.runtime.h.a
        public T a() {
            return (T) this.result;
        }

        @Override // androidx.compose.runtime.h.a
        public y0<v1.z> b() {
            return this.dependencies;
        }

        @Override // v1.b0
        public void c(v1.b0 value) {
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
            a aVar = (a) value;
            n(aVar.b());
            this.result = aVar.result;
            this.resultHash = aVar.resultHash;
        }

        @Override // v1.b0
        public v1.b0 d() {
            return e(androidx.compose.runtime.snapshots.j.M().getSnapshotId());
        }

        @Override // v1.b0
        public v1.b0 e(long snapshotId) {
            return new a(snapshotId);
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final Object getResult() {
            return this.result;
        }

        public final boolean l(h<?> derivedState, androidx.compose.runtime.snapshots.g snapshot) {
            boolean z6;
            boolean z7;
            synchronized (androidx.compose.runtime.snapshots.j.O()) {
                z6 = true;
                z7 = (this.validSnapshotId == snapshot.getSnapshotId() && this.validSnapshotWriteCount == snapshot.getWriteCount()) ? false : true;
            }
            if (this.result == f4626j || (z7 && this.resultHash != m(derivedState, snapshot))) {
                z6 = false;
            }
            if (!z6 || !z7) {
                return z6;
            }
            synchronized (androidx.compose.runtime.snapshots.j.O()) {
                this.validSnapshotId = snapshot.getSnapshotId();
                this.validSnapshotWriteCount = snapshot.getWriteCount();
                Unit unit = Unit.INSTANCE;
            }
            return z6;
        }

        /* JADX WARN: Code duplicated, block: B:44:0x00c6 A[DONT_GENERATE, LOOP:3: B:43:0x00c4->B:44:0x00c6, LOOP_END] */
        public final int m(h<?> derivedState, androidx.compose.runtime.snapshots.g snapshot) {
            y0<v1.z> y0VarB;
            int iA;
            int i6;
            int i7;
            int i8;
            synchronized (androidx.compose.runtime.snapshots.j.O()) {
                y0VarB = b();
            }
            int i9 = 7;
            if (!y0VarB.h()) {
                return 7;
            }
            m1.c<p008k1.k0> cVarC = d0.c();
            p008k1.k0[] k0VarArr = cVarC.content;
            int size = cVarC.getSize();
            for (int i10 = 0; i10 < size; i10++) {
                k0VarArr[i10].b(derivedState);
            }
            try {
                Object[] objArr = y0VarB.keys;
                int[] iArr = y0VarB.values;
                long[] jArr = y0VarB.metadata;
                int length = jArr.length - 2;
                if (length >= 0) {
                    iA = 7;
                    int i11 = 0;
                    while (true) {
                        long j6 = jArr[i11];
                        if ((((~j6) << i9) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i12 = 8;
                            int i13 = 8 - ((~(i11 - length)) >>> 31);
                            int i14 = 0;
                            while (i14 < i13) {
                                if ((j6 & 255) < 128) {
                                    int i15 = (i11 << 3) + i14;
                                    i7 = i9;
                                    v1.z zVar = (v1.z) objArr[i15];
                                    i8 = i12;
                                    if (iArr[i15] == 1) {
                                        v1.b0 b0VarG = zVar instanceof DerivedState ? ((DerivedState) zVar).G(snapshot) : androidx.compose.runtime.snapshots.j.L(zVar.getFirstStateRecord(), snapshot);
                                        iA = (((iA * 31) + s1.g0.a(b0VarG)) * 31) + Long.hashCode(b0VarG.getSnapshotId());
                                    }
                                } else {
                                    i7 = i9;
                                    i8 = i12;
                                }
                                j6 >>= i8;
                                i14++;
                                i9 = i7;
                                i12 = i8;
                            }
                            i6 = i9;
                            if (i13 != i12) {
                                break;
                            }
                        } else {
                            i6 = i9;
                        }
                        if (i11 != length) {
                            i11++;
                            i9 = i6;
                        } else {
                            i9 = iA;
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    return iA;
                }
                iA = i9;
                Unit unit2 = Unit.INSTANCE;
                return iA;
            } finally {
                p008k1.k0[] k0VarArr2 = cVarC.content;
                int size2 = cVarC.getSize();
                for (int i16 = 0; i16 < size2; i16++) {
                    k0VarArr2[i16].a(derivedState);
                }
            }
        }

        public void n(y0<v1.z> y0Var) {
            this.dependencies = y0Var;
        }

        public final void o(Object obj) {
            this.result = obj;
        }

        public final void p(int i6) {
            this.resultHash = i6;
        }

        public final void q(long j6) {
            this.validSnapshotId = j6;
        }

        public final void r(int i6) {
            this.validSnapshotWriteCount = i6;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DerivedState(Function0<? extends T> function0, l3<T> l3Var) {
        this.calculation = function0;
        this.policy = l3Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ab A[Catch: all -> 0x0043, LOOP:1: B:16:0x0056->B:30:0x00ab, LOOP_END, TryCatch #2 {all -> 0x0043, blocks: (B:8:0x0026, B:10:0x0036, B:13:0x0046, B:16:0x0056, B:18:0x0069, B:20:0x0074, B:22:0x007e, B:24:0x0097, B:26:0x009d, B:30:0x00ab, B:31:0x00b1), top: B:87:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x00b1 A[EDGE_INSN: B:92:0x00b1->B:31:0x00b1 BREAK  A[LOOP:1: B:16:0x0056->B:30:0x00ab], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    private final a<T> H(a<T> readable, androidx.compose.runtime.snapshots.g snapshot, boolean forceDependencyReads, Function0<? extends T> calculation) {
        androidx.compose.runtime.snapshots.g.Companion companion;
        l3<T> l3VarB;
        int i6;
        a<T> aVar = readable;
        int i7 = 0;
        if (!aVar.l(this, snapshot)) {
            final androidx.collection.p0 p0Var = new androidx.collection.p0(0, 1, null);
            final IntRef intRef = (IntRef) e0.f4603a.a();
            if (intRef == null) {
                intRef = new IntRef(0);
                e0.f4603a.b(intRef);
            }
            final int element = intRef.getElement();
            m1.c<p008k1.k0> cVarC = d0.c();
            p008k1.k0[] k0VarArr = cVarC.content;
            int size = cVarC.getSize();
            for (int i8 = 0; i8 < size; i8++) {
                k0VarArr[i8].b(this);
            }
            try {
                intRef.b(element + 1);
                Object objG = androidx.compose.runtime.snapshots.g.INSTANCE.g(new Function1() { // from class: androidx.compose.runtime.f
                    public final Object invoke(Object obj) {
                        return DerivedState.I(this.f4605a, intRef, p0Var, element, obj);
                    }
                }, null, calculation);
                intRef.b(element);
                p008k1.k0[] k0VarArr2 = cVarC.content;
                int size2 = cVarC.getSize();
                for (int i9 = 0; i9 < size2; i9++) {
                    k0VarArr2[i9].a(this);
                }
                synchronized (androidx.compose.runtime.snapshots.j.O()) {
                    try {
                        companion = androidx.compose.runtime.snapshots.g.INSTANCE;
                        androidx.compose.runtime.snapshots.g gVarC = companion.c();
                        if (aVar.getResult() == a.INSTANCE.a() || (l3VarB = b()) == 0 || !l3VarB.a(objG, aVar.getResult())) {
                            aVar = (a) androidx.compose.runtime.snapshots.j.V(this.first, this, gVarC);
                            aVar.n(p0Var);
                            aVar.p(aVar.m(this, gVarC));
                            aVar.o(objG);
                        } else {
                            aVar.n(p0Var);
                            aVar.p(aVar.m(this, gVarC));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                IntRef intRef2 = (IntRef) e0.f4603a.a();
                if (intRef2 == null || intRef2.getElement() != 0) {
                    return aVar;
                }
                companion.f();
                synchronized (androidx.compose.runtime.snapshots.j.O()) {
                    androidx.compose.runtime.snapshots.g gVarC2 = companion.c();
                    aVar.q(gVarC2.getSnapshotId());
                    aVar.r(gVarC2.getWriteCount());
                    Unit unit = Unit.INSTANCE;
                }
                return aVar;
            } catch (Throwable th2) {
                p008k1.k0[] k0VarArr3 = cVarC.content;
                int size3 = cVarC.getSize();
                for (int i10 = 0; i10 < size3; i10++) {
                    k0VarArr3[i10].a(this);
                }
                throw th2;
            }
        }
        if (forceDependencyReads) {
            m1.c<p008k1.k0> cVarC2 = d0.c();
            p008k1.k0[] k0VarArr4 = cVarC2.content;
            int size4 = cVarC2.getSize();
            for (int i11 = 0; i11 < size4; i11++) {
                k0VarArr4[i11].b(this);
            }
            try {
                y0<v1.z> y0VarB = aVar.b();
                IntRef intRef3 = (IntRef) e0.f4603a.a();
                if (intRef3 == null) {
                    intRef3 = new IntRef(0);
                    e0.f4603a.b(intRef3);
                }
                int element2 = intRef3.getElement();
                Object[] objArr = y0VarB.keys;
                int[] iArr = y0VarB.values;
                long[] jArr = y0VarB.metadata;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i12 = 0;
                    while (true) {
                        long j6 = jArr[i12];
                        if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i12 != length) {
                                break;
                                break;
                            }
                            i12++;
                            i7 = 0;
                        } else {
                            int i13 = 8;
                            int i14 = 8 - ((~(i12 - length)) >>> 31);
                            while (i7 < i14) {
                                if ((j6 & 255) < 128) {
                                    int i15 = (i12 << 3) + i7;
                                    i6 = i13;
                                    v1.z zVar = (v1.z) objArr[i15];
                                    intRef3.b(element2 + iArr[i15]);
                                    Function1<Object, Unit> function1G = snapshot.g();
                                    if (function1G != null) {
                                        function1G.invoke(zVar);
                                    }
                                } else {
                                    i6 = i13;
                                }
                                j6 >>= i6;
                                i7++;
                                i13 = i6;
                            }
                            if (i14 != i13) {
                                break;
                            }
                            if (i12 != length) {
                                break;
                            }
                            i12++;
                            i7 = 0;
                        }
                    }
                }
                intRef3.b(element2);
                Unit unit2 = Unit.INSTANCE;
            } finally {
                p008k1.k0[] k0VarArr5 = cVarC2.content;
                int size5 = cVarC2.getSize();
                for (int i16 = 0; i16 < size5; i16++) {
                    k0VarArr5[i16].a(this);
                }
            }
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(DerivedState derivedState, IntRef intRef, androidx.collection.p0 p0Var, int i6, Object obj) {
        if (obj == derivedState) {
            throw new IllegalStateException("A derived state calculation cannot read itself");
        }
        if (obj instanceof v1.z) {
            p0Var.u(obj, Math.min(intRef.getElement() - i6, p0Var.e(obj, Integer.MAX_VALUE)));
        }
        return Unit.INSTANCE;
    }

    private final String J() {
        a aVar = (a) androidx.compose.runtime.snapshots.j.K(this.first);
        return aVar.l(this, androidx.compose.runtime.snapshots.g.INSTANCE.c()) ? String.valueOf(aVar.getResult()) : "<Not calculated>";
    }

    public final v1.b0 G(androidx.compose.runtime.snapshots.g snapshot) {
        return H((a) androidx.compose.runtime.snapshots.j.L(this.first, snapshot), snapshot, false, this.calculation);
    }

    @Override // androidx.compose.runtime.h
    public l3<T> b() {
        return this.policy;
    }

    @Override // p008k1.n3
    public T getValue() {
        androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
        Function1<Object, Unit> function1G = companion.c().g();
        if (function1G != null) {
            function1G.invoke(this);
        }
        androidx.compose.runtime.snapshots.g gVarC = companion.c();
        return (T) H((a) androidx.compose.runtime.snapshots.j.L(this.first, gVarC), gVarC, true, this.calculation).getResult();
    }

    @Override // v1.z
    public void t(v1.b0 value) {
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.first = (a) value;
    }

    public String toString() {
        return "DerivedState(value=" + J() + ")@" + hashCode();
    }

    @Override // v1.z
    /* JADX INFO: renamed from: u */
    public v1.b0 getFirstStateRecord() {
        return this.first;
    }

    @Override // androidx.compose.runtime.h
    public h.a<T> z() {
        androidx.compose.runtime.snapshots.g gVarC = androidx.compose.runtime.snapshots.g.INSTANCE.c();
        return H((a) androidx.compose.runtime.snapshots.j.L(this.first, gVarC), gVarC, false, this.calculation);
    }
}
