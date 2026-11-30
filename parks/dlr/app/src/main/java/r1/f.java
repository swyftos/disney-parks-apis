package r1;

import java.util.Arrays;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import p008n1.q2;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010*\n\u0002\b\r\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B7\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJE\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012JA\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0016\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0019JI\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ=\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010!J5\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010#JA\u0010%\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u001bH\u0002¢\u0006\u0004\b%\u0010&J?\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u001bH\u0002¢\u0006\u0004\b'\u0010&J\u001f\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010)JA\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b+\u0010,J\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b-\u0010.J%\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b-\u0010/J\u001d\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b0\u00101J)\u00105\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020302H\u0016¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\b\u0012\u0004\u0012\u00028\u000007H\u0016¢\u0006\u0004\b8\u00109J\u001d\u0010;\u001a\b\u0012\u0004\u0012\u00028\u00000:2\u0006\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b;\u0010<J\u0018\u0010=\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b=\u0010>J%\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b?\u0010/R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010AR\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010\u000eR\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010D¨\u0006G"}, d2 = {"Lr1/f;", "E", "Lq1/e;", "Lr1/c;", "", "", "root", "tail", "", "size", "rootShift", "<init>", "([Ljava/lang/Object;[Ljava/lang/Object;II)V", "s", "()I", "filledTail", "newTail", "o", "([Ljava/lang/Object;[Ljava/lang/Object;[Ljava/lang/Object;)Lr1/f;", "shift", "p", "([Ljava/lang/Object;I[Ljava/lang/Object;)[Ljava/lang/Object;", "tailIndex", "element", "k", "([Ljava/lang/Object;ILjava/lang/Object;)Lr1/f;", "index", "Lr1/e;", "elementCarry", "j", "([Ljava/lang/Object;IILjava/lang/Object;Lr1/e;)[Ljava/lang/Object;", "rootSize", "r", "([Ljava/lang/Object;III)Lq1/e;", "m", "([Ljava/lang/Object;II)Lq1/e;", "tailCarry", "l", "([Ljava/lang/Object;IILr1/e;)[Ljava/lang/Object;", "q", "h", "(I)[Ljava/lang/Object;", "e", "t", "([Ljava/lang/Object;IILjava/lang/Object;)[Ljava/lang/Object;", "add", "(Ljava/lang/Object;)Lq1/e;", "(ILjava/lang/Object;)Lq1/e;", "V0", "(I)Lq1/e;", "Lkotlin/Function1;", "", "predicate", "b0", "(Lkotlin/jvm/functions/Function1;)Lq1/e;", "Lr1/h;", "i", "()Lr1/h;", "", "listIterator", "(I)Ljava/util/ListIterator;", "get", "(I)Ljava/lang/Object;", "set", "a", "[Ljava/lang/Object;", "b", "c", "I", "getSize", "d", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPersistentVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersistentVector.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVector\n+ 2 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,328:1\n34#2,4:329\n1#3:333\n*S KotlinDebug\n*F\n+ 1 PersistentVector.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVector\n*L\n30#1:329,4\n*E\n"})
public final class f<E> extends c<E> implements q1.e<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Object[] root;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Object[] tail;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int size;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int rootShift;

    public f(@NotNull Object[] objArr, @NotNull Object[] objArr2, int i6, int i7) {
        this.root = objArr;
        this.tail = objArr2;
        this.size = i6;
        this.rootShift = i7;
        if (!(size() > 32)) {
            q2.a("Trie-based persistent vector should have at least 33 elements, got " + size());
        }
        u1.a.a(size() - n.d(size()) <= RangesKt.coerceAtMost(objArr2.length, 32));
    }

    private final Object[] h(int index) {
        if (s() <= index) {
            return this.tail;
        }
        Object[] objArr = this.root;
        for (int i6 = this.rootShift; i6 > 0; i6 -= 5) {
            Object[] objArr2 = objArr[n.a(index, i6)];
            Intrinsics.checkNotNull(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
        return objArr;
    }

    private final Object[] j(Object[] root, int shift, int index, Object element, e elementCarry) {
        Object[] objArrCopyOf;
        int iA = n.a(index, shift);
        if (shift == 0) {
            if (iA == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(root, 32);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            }
            ArraysKt.copyInto(root, objArrCopyOf, iA + 1, iA, 31);
            elementCarry.b(root[31]);
            objArrCopyOf[iA] = element;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(root, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(...)");
        int i6 = shift - 5;
        Object obj = root[iA];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iA] = j((Object[]) obj, i6, index, element, elementCarry);
        while (true) {
            iA++;
            if (iA >= 32 || objArrCopyOf2[iA] == null) {
                break;
            }
            Object obj2 = root[iA];
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf2[iA] = j((Object[]) obj2, i6, 0, elementCarry.getValue(), elementCarry);
        }
        return objArrCopyOf2;
    }

    private final f<E> k(Object[] root, int tailIndex, Object element) {
        int size = size() - s();
        Object[] objArrCopyOf = Arrays.copyOf(this.tail, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        if (size < 32) {
            ArraysKt.copyInto(this.tail, objArrCopyOf, tailIndex + 1, tailIndex, size);
            objArrCopyOf[tailIndex] = element;
            return new f<>(root, objArrCopyOf, size() + 1, this.rootShift);
        }
        Object[] objArr = this.tail;
        Object obj = objArr[31];
        ArraysKt.copyInto(objArr, objArrCopyOf, tailIndex + 1, tailIndex, size - 1);
        objArrCopyOf[tailIndex] = element;
        return o(root, objArrCopyOf, n.c(obj));
    }

    private final Object[] l(Object[] root, int shift, int index, e tailCarry) {
        Object[] objArrL;
        int iA = n.a(index, shift);
        if (shift == 5) {
            tailCarry.b(root[iA]);
            objArrL = null;
        } else {
            Object obj = root[iA];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrL = l((Object[]) obj, shift - 5, index, tailCarry);
        }
        if (objArrL == null && iA == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(root, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[iA] = objArrL;
        return objArrCopyOf;
    }

    private final q1.e<E> m(Object[] root, int rootSize, int shift) {
        if (shift == 0) {
            if (root.length == 33) {
                root = Arrays.copyOf(root, 32);
                Intrinsics.checkNotNullExpressionValue(root, "copyOf(...)");
            }
            return new l(root);
        }
        e eVar = new e(null);
        Object[] objArrL = l(root, shift, rootSize - 1, eVar);
        Intrinsics.checkNotNull(objArrL);
        Object value = eVar.getValue();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) value;
        if (objArrL[1] != null) {
            return new f(objArrL, objArr, rootSize, shift);
        }
        Object obj = objArrL[0];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return new f((Object[]) obj, objArr, rootSize, shift - 5);
    }

    private final f<E> o(Object[] root, Object[] filledTail, Object[] newTail) {
        int size = size() >> 5;
        int i6 = this.rootShift;
        if (size <= (1 << i6)) {
            return new f<>(p(root, i6, filledTail), newTail, size() + 1, this.rootShift);
        }
        Object[] objArrC = n.c(root);
        int i7 = this.rootShift + 5;
        return new f<>(p(objArrC, i7, filledTail), newTail, size() + 1, i7);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    private final Object[] p(Object[] root, int shift, Object[] tail) {
        Object[] objArrCopyOf;
        int iA = n.a(size() - 1, shift);
        if (root != null) {
            objArrCopyOf = Arrays.copyOf(root, 32);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            if (objArrCopyOf == null) {
                objArrCopyOf = new Object[32];
            }
        } else {
            objArrCopyOf = new Object[32];
        }
        if (shift == 5) {
            objArrCopyOf[iA] = tail;
            return objArrCopyOf;
        }
        objArrCopyOf[iA] = p((Object[]) objArrCopyOf[iA], shift - 5, tail);
        return objArrCopyOf;
    }

    private final Object[] q(Object[] root, int shift, int index, e tailCarry) {
        Object[] objArrCopyOf;
        int iA = n.a(index, shift);
        if (shift == 0) {
            if (iA == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(root, 32);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            }
            ArraysKt.copyInto(root, objArrCopyOf, iA, iA + 1, 32);
            objArrCopyOf[31] = tailCarry.getValue();
            tailCarry.b(root[iA]);
            return objArrCopyOf;
        }
        int iA2 = root[31] == null ? n.a(s() - 1, shift) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(root, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(...)");
        int i6 = shift - 5;
        int i7 = iA + 1;
        if (i7 <= iA2) {
            while (true) {
                Object obj = objArrCopyOf2[iA2];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrCopyOf2[iA2] = q((Object[]) obj, i6, 0, tailCarry);
                if (iA2 == i7) {
                    break;
                }
                iA2--;
            }
        }
        Object obj2 = objArrCopyOf2[iA];
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iA] = q((Object[]) obj2, i6, index, tailCarry);
        return objArrCopyOf2;
    }

    private final q1.e<E> r(Object[] root, int rootSize, int shift, int index) {
        int size = size() - rootSize;
        u1.a.a(index < size);
        if (size == 1) {
            return m(root, rootSize, shift);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.tail, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        int i6 = size - 1;
        if (index < i6) {
            ArraysKt.copyInto(this.tail, objArrCopyOf, index, index + 1, size);
        }
        objArrCopyOf[i6] = null;
        return new f(root, objArrCopyOf, (rootSize + size) - 1, shift);
    }

    private final int s() {
        return n.d(size());
    }

    private final Object[] t(Object[] root, int shift, int index, Object e6) {
        int iA = n.a(index, shift);
        Object[] objArrCopyOf = Arrays.copyOf(root, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        if (shift == 0) {
            objArrCopyOf[iA] = e6;
            return objArrCopyOf;
        }
        Object obj = objArrCopyOf[iA];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf[iA] = t((Object[]) obj, shift - 5, index, e6);
        return objArrCopyOf;
    }

    @Override // q1.e
    @NotNull
    public q1.e<E> V0(int index) {
        u1.d.a(index, size());
        int iS = s();
        return index >= iS ? r(this.root, iS, this.rootShift, index - iS) : r(q(this.root, this.rootShift, index, new e(this.tail[0])), iS, this.rootShift, 0);
    }

    @Override // q1.e, java.util.List, java.util.Collection
    @NotNull
    public q1.e<E> add(E element) {
        int size = size() - s();
        if (size >= 32) {
            return o(this.root, this.tail, n.c(element));
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.tail, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[size] = element;
        return new f(this.root, objArrCopyOf, size() + 1, this.rootShift);
    }

    @Override // q1.e
    @NotNull
    public q1.e<E> b0(@NotNull Function1<? super E, Boolean> predicate) {
        h<E> hVarBuilder = builder();
        hVarBuilder.J(predicate);
        return hVarBuilder.build();
    }

    @Override // java.util.List
    public E get(int index) {
        u1.d.a(index, size());
        return (E) h(index)[index & 31];
    }

    public int getSize() {
        return this.size;
    }

    @Override // q1.e
    @NotNull
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public h<E> builder() {
        return new h<>(this, this.root, this.tail, this.rootShift);
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<E> listIterator(int index) {
        u1.d.b(index, size());
        return new i(this.root, this.tail, index, size(), (this.rootShift / 5) + 1);
    }

    @Override // q1.e, java.util.List
    @NotNull
    public q1.e<E> set(int index, E element) {
        u1.d.a(index, size());
        if (s() > index) {
            return new f(t(this.root, this.rootShift, index, element), this.tail, size(), this.rootShift);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.tail, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[index & 31] = element;
        return new f(this.root, objArrCopyOf, size(), this.rootShift);
    }

    @Override // q1.e, java.util.List
    @NotNull
    public q1.e<E> add(int index, E element) {
        u1.d.b(index, size());
        if (index == size()) {
            return add((Object) element);
        }
        int iS = s();
        if (index >= iS) {
            return k(this.root, index - iS, element);
        }
        e eVar = new e(null);
        return k(j(this.root, this.rootShift, index, element, eVar), 0, eVar.getValue());
    }
}
