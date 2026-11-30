package p008n1;

import androidx.collection.j0;
import androidx.collection.t0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p1.b;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\"\u0010!J\u0015\u0010#\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b#\u0010!R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b)\u0010*R\"\u0010.\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010(\u001a\u0004\b$\u0010*\"\u0004\b,\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010%R\u001a\u00103\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00102R'\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0003048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b+\u00107R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0003098F¢\u0006\u0006\u001a\u0004\b5\u0010'¨\u0006;"}, d2 = {"Ln1/o2;", "", "", "Ln1/l1;", "keyInfos", "", "startIndex", "<init>", "(Ljava/util/List;I)V", "key", "dataKey", "d", "(ILjava/lang/Object;)Ln1/l1;", "keyInfo", "", "h", "(Ln1/l1;)Z", "from", "to", "", "k", "(II)V", "count", "j", "(III)V", "insertIndex", "i", "(Ln1/l1;I)V", "group", "newCount", "n", "(II)Z", "m", "(Ln1/l1;)I", "g", "o", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "I", "e", "()I", "c", "l", "(I)V", "groupIndex", "usedKeys", "Landroidx/collection/j0;", "Ln1/c1;", "Landroidx/collection/j0;", "groupInfos", "Lp1/b;", "f", "Lkotlin/Lazy;", "()Landroidx/collection/t0;", "keyMap", "", "used", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/Pending\n+ 2 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 3 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,5012:1\n34#2,4:5013\n397#3,3:5017\n354#3,6:5020\n364#3,3:5027\n367#3,9:5031\n400#3:5040\n397#3,3:5041\n354#3,6:5044\n364#3,3:5051\n367#3,9:5055\n400#3:5064\n397#3,3:5065\n354#3,6:5068\n364#3,3:5075\n367#3,9:5079\n400#3:5088\n397#3,3:5089\n354#3,6:5092\n364#3,3:5099\n367#3,9:5103\n400#3:5112\n397#3,3:5113\n354#3,6:5116\n364#3,3:5123\n367#3,9:5127\n400#3:5136\n1399#4:5026\n1270#4:5030\n1399#4:5050\n1270#4:5054\n1399#4:5074\n1270#4:5078\n1399#4:5098\n1270#4:5102\n1399#4:5122\n1270#4:5126\n*S KotlinDebug\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/Pending\n*L\n124#1:5013,4\n168#1:5017,3\n168#1:5020,6\n168#1:5027,3\n168#1:5031,9\n168#1:5040\n174#1:5041,3\n174#1:5044,6\n174#1:5051,3\n174#1:5055,9\n174#1:5064\n184#1:5065,3\n184#1:5068,6\n184#1:5075,3\n184#1:5079,9\n184#1:5088\n190#1:5089,3\n190#1:5092,6\n190#1:5099,3\n190#1:5103,9\n190#1:5112\n210#1:5113,3\n210#1:5116,6\n210#1:5123,3\n210#1:5127,9\n210#1:5136\n168#1:5026\n168#1:5030\n174#1:5050\n174#1:5054\n184#1:5074\n184#1:5078\n190#1:5098\n190#1:5102\n210#1:5122\n210#1:5126\n*E\n"})
final class o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<l1> keyInfos;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int startIndex;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int groupIndex;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<l1> usedKeys;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j0<c1> groupInfos;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Lazy keyMap;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function0<b<Object, l1>> {
        a() {
        }

        public final t0<Object, Object> a() {
            t0<Object, Object> t0VarQ = w.Q(o2.this.b().size());
            o2 o2Var = o2.this;
            int size = o2Var.b().size();
            for (int i6 = 0; i6 < size; i6++) {
                l1 l1Var = o2Var.b().get(i6);
                b.a(t0VarQ, w.H(l1Var), l1Var);
            }
            return t0VarQ;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            return b.b(a());
        }
    }

    public o2(@NotNull List<l1> list, int i6) {
        this.keyInfos = list;
        this.startIndex = i6;
        if (!(i6 >= 0)) {
            q2.a("Invalid start index");
        }
        this.usedKeys = new ArrayList();
        j0<c1> j0Var = new j0<>(0, 1, null);
        int size = list.size();
        int nodes = 0;
        for (int i7 = 0; i7 < size; i7++) {
            l1 l1Var = this.keyInfos.get(i7);
            j0Var.r(l1Var.getLocation(), new c1(i7, nodes, l1Var.getNodes()));
            nodes += l1Var.getNodes();
        }
        this.groupInfos = j0Var;
        this.keyMap = LazyKt.lazy(new a());
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getGroupIndex() {
        return this.groupIndex;
    }

    @NotNull
    public final List<l1> b() {
        return this.keyInfos;
    }

    @NotNull
    public final t0<Object, Object> c() {
        return ((b) this.keyMap.getValue()).getMap();
    }

    @Nullable
    public final l1 d(int key, @Nullable Object dataKey) {
        return (l1) b.l(c(), dataKey != null ? new JoinedKey(Integer.valueOf(key), dataKey) : Integer.valueOf(key));
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getStartIndex() {
        return this.startIndex;
    }

    @NotNull
    public final List<l1> f() {
        return this.usedKeys;
    }

    public final int g(@NotNull l1 keyInfo) {
        c1 c1VarB = this.groupInfos.b(keyInfo.getLocation());
        if (c1VarB != null) {
            return c1VarB.getNodeIndex();
        }
        return -1;
    }

    public final boolean h(@NotNull l1 keyInfo) {
        return this.usedKeys.add(keyInfo);
    }

    public final void i(@NotNull l1 keyInfo, int insertIndex) {
        this.groupInfos.r(keyInfo.getLocation(), new c1(-1, insertIndex, 0));
    }

    public final void j(int from, int to, int count) {
        char c6;
        long j6;
        char c7;
        long j7;
        char c8 = 7;
        long j8 = -9187201950435737472L;
        if (from > to) {
            j0<c1> j0Var = this.groupInfos;
            Object[] objArr = j0Var.values;
            long[] jArr = j0Var.metadata;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i6 = 0;
            while (true) {
                long j9 = jArr[i6];
                if ((((~j9) << c8) & j9 & j8) != j8) {
                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                    int i8 = 0;
                    while (i8 < i7) {
                        if ((j9 & 255) < 128) {
                            c7 = c8;
                            c1 c1Var = (c1) objArr[(i6 << 3) + i8];
                            j7 = j8;
                            int nodeIndex = c1Var.getNodeIndex();
                            if (from <= nodeIndex && nodeIndex < from + count) {
                                c1Var.e((nodeIndex - from) + to);
                            } else if (to <= nodeIndex && nodeIndex < from) {
                                c1Var.e(nodeIndex + count);
                            }
                        } else {
                            c7 = c8;
                            j7 = j8;
                        }
                        j9 >>= 8;
                        i8++;
                        c8 = c7;
                        j8 = j7;
                    }
                    c6 = c8;
                    j6 = j8;
                    if (i7 != 8) {
                        return;
                    }
                } else {
                    c6 = c8;
                    j6 = j8;
                }
                if (i6 == length) {
                    return;
                }
                i6++;
                c8 = c6;
                j8 = j6;
            }
        } else {
            if (to <= from) {
                return;
            }
            j0<c1> j0Var2 = this.groupInfos;
            Object[] objArr2 = j0Var2.values;
            long[] jArr2 = j0Var2.metadata;
            int length2 = jArr2.length - 2;
            if (length2 < 0) {
                return;
            }
            int i9 = 0;
            while (true) {
                long j10 = jArr2[i9];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i10 = 8 - ((~(i9 - length2)) >>> 31);
                    for (int i11 = 0; i11 < i10; i11++) {
                        if ((j10 & 255) < 128) {
                            c1 c1Var2 = (c1) objArr2[(i9 << 3) + i11];
                            int nodeIndex2 = c1Var2.getNodeIndex();
                            if (from <= nodeIndex2 && nodeIndex2 < from + count) {
                                c1Var2.e((nodeIndex2 - from) + to);
                            } else if (from + 1 <= nodeIndex2 && nodeIndex2 < to) {
                                c1Var2.e(nodeIndex2 - count);
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i10 != 8) {
                        return;
                    }
                }
                if (i9 == length2) {
                    return;
                } else {
                    i9++;
                }
            }
        }
    }

    public final void k(int from, int to) {
        char c6;
        long j6;
        char c7;
        long j7;
        char c8 = 7;
        long j8 = -9187201950435737472L;
        if (from > to) {
            j0<c1> j0Var = this.groupInfos;
            Object[] objArr = j0Var.values;
            long[] jArr = j0Var.metadata;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i6 = 0;
            while (true) {
                long j9 = jArr[i6];
                if ((((~j9) << c8) & j9 & j8) != j8) {
                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                    int i8 = 0;
                    while (i8 < i7) {
                        if ((j9 & 255) < 128) {
                            c7 = c8;
                            c1 c1Var = (c1) objArr[(i6 << 3) + i8];
                            j7 = j8;
                            int slotIndex = c1Var.getSlotIndex();
                            if (slotIndex == from) {
                                c1Var.f(to);
                            } else if (to <= slotIndex && slotIndex < from) {
                                c1Var.f(slotIndex + 1);
                            }
                        } else {
                            c7 = c8;
                            j7 = j8;
                        }
                        j9 >>= 8;
                        i8++;
                        c8 = c7;
                        j8 = j7;
                    }
                    c6 = c8;
                    j6 = j8;
                    if (i7 != 8) {
                        return;
                    }
                } else {
                    c6 = c8;
                    j6 = j8;
                }
                if (i6 == length) {
                    return;
                }
                i6++;
                c8 = c6;
                j8 = j6;
            }
        } else {
            if (to <= from) {
                return;
            }
            j0<c1> j0Var2 = this.groupInfos;
            Object[] objArr2 = j0Var2.values;
            long[] jArr2 = j0Var2.metadata;
            int length2 = jArr2.length - 2;
            if (length2 < 0) {
                return;
            }
            int i9 = 0;
            while (true) {
                long j10 = jArr2[i9];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i10 = 8 - ((~(i9 - length2)) >>> 31);
                    for (int i11 = 0; i11 < i10; i11++) {
                        if ((j10 & 255) < 128) {
                            c1 c1Var2 = (c1) objArr2[(i9 << 3) + i11];
                            int slotIndex2 = c1Var2.getSlotIndex();
                            if (slotIndex2 == from) {
                                c1Var2.f(to);
                            } else if (from + 1 <= slotIndex2 && slotIndex2 < to) {
                                c1Var2.f(slotIndex2 - 1);
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i10 != 8) {
                        return;
                    }
                }
                if (i9 == length2) {
                    return;
                } else {
                    i9++;
                }
            }
        }
    }

    public final void l(int i6) {
        this.groupIndex = i6;
    }

    public final int m(@NotNull l1 keyInfo) {
        c1 c1VarB = this.groupInfos.b(keyInfo.getLocation());
        if (c1VarB != null) {
            return c1VarB.getSlotIndex();
        }
        return -1;
    }

    public final boolean n(int group, int newCount) {
        int nodeIndex;
        c1 c1VarB = this.groupInfos.b(group);
        if (c1VarB == null) {
            return false;
        }
        int nodeIndex2 = c1VarB.getNodeIndex();
        int nodeCount = newCount - c1VarB.getNodeCount();
        c1VarB.d(newCount);
        if (nodeCount == 0) {
            return true;
        }
        j0<c1> j0Var = this.groupInfos;
        Object[] objArr = j0Var.values;
        long[] jArr = j0Var.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i6 = 0;
        while (true) {
            long j6 = jArr[i6];
            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8 - ((~(i6 - length)) >>> 31);
                for (int i8 = 0; i8 < i7; i8++) {
                    if ((255 & j6) < 128) {
                        c1 c1Var = (c1) objArr[(i6 << 3) + i8];
                        if (c1Var.getNodeIndex() >= nodeIndex2 && !Intrinsics.areEqual(c1Var, c1VarB) && (nodeIndex = c1Var.getNodeIndex() + nodeCount) >= 0) {
                            c1Var.e(nodeIndex);
                        }
                    }
                    j6 >>= 8;
                }
                if (i7 != 8) {
                    return true;
                }
            }
            if (i6 == length) {
                return true;
            }
            i6++;
        }
    }

    public final int o(@NotNull l1 keyInfo) {
        c1 c1VarB = this.groupInfos.b(keyInfo.getLocation());
        return c1VarB != null ? c1VarB.getNodeCount() : keyInfo.getNodes();
    }
}
