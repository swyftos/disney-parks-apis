package androidx.collection;

import androidx.core.app.NotificationCompat;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001a\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u0006J\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0006J!\u0010\u0011\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u000bJ\u0017\u0010\u001d\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\fH\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b$\u0010\u0014J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020\u00178\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b$\u0010(R\u0016\u0010,\u001a\u00020*8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\"\u0010+R\u001e\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0-8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010/R\u0016\u00102\u001a\u00020\u00038\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b \u00101R\u0011\u00104\u001a\u00020\u00178G¢\u0006\u0006\u001a\u0004\b3\u0010\u0019¨\u00065"}, d2 = {"Landroidx/collection/m1;", "E", "", "", "initialCapacity", "<init>", "(I)V", "c", "()Landroidx/collection/m1;", "key", "e", "(I)Ljava/lang/Object;", "", "m", "index", "n", "value", "o", "(ILjava/lang/Object;)Ljava/lang/Object;", "k", "(ILjava/lang/Object;)V", "p", "()I", "", "i", "()Z", "j", "(I)I", "r", "g", "h", "(Ljava/lang/Object;)I", "d", "(I)Z", "b", "()V", "a", "", "toString", "()Ljava/lang/String;", "Z", "garbage", "", "[I", "keys", "", "", "[Ljava/lang/Object;", "values", "I", "size", "f", "isEmpty", "collection"}, k = 1, mv = {1, NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSparseArrayCompat.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SparseArrayCompat.jvm.kt\nandroidx/collection/SparseArrayCompat\n+ 2 SparseArrayCompat.kt\nandroidx/collection/SparseArrayCompatKt\n+ 3 CollectionPlatformUtils.jvm.kt\nandroidx/collection/CollectionPlatformUtils\n*L\n1#1,263:1\n250#2,9:264\n263#2,5:273\n271#2,5:278\n279#2,7:283\n294#2,9:290\n327#2,30:299\n360#2,2:329\n327#2,37:331\n367#2,3:368\n327#2,30:371\n371#2:401\n376#2,4:402\n383#2:406\n387#2,4:407\n395#2,5:411\n401#2:417\n406#2,5:418\n414#2,4:423\n422#2,9:427\n435#2:436\n440#2:437\n422#2,9:438\n445#2,8:447\n456#2,17:455\n476#2,21:472\n24#3:416\n*S KotlinDebug\n*F\n+ 1 SparseArrayCompat.jvm.kt\nandroidx/collection/SparseArrayCompat\n*L\n123#1:264,9\n126#1:273,5\n135#1:278,5\n144#1:283,7\n155#1:290,9\n161#1:299,30\n168#1:329,2\n168#1:331,37\n179#1:368,3\n179#1:371,30\n179#1:401\n182#1:402,4\n198#1:406\n204#1:407,4\n210#1:411,5\n210#1:417\n216#1:418,5\n226#1:423,4\n238#1:427,9\n241#1:436\n244#1:437\n244#1:438,9\n247#1:447,8\n253#1:455,17\n261#1:472,21\n210#1:416\n*E\n"})
public class m1<E> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @JvmField
    public /* synthetic */ boolean garbage;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @JvmField
    public /* synthetic */ int[] keys;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @JvmField
    public /* synthetic */ Object[] values;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @JvmField
    public /* synthetic */ int size;

    @JvmOverloads
    public m1() {
        this(0, 1, null);
    }

    public void a(int key, E value) {
        int i6 = this.size;
        if (i6 != 0 && key <= this.keys[i6 - 1]) {
            k(key, value);
            return;
        }
        if (this.garbage && i6 >= this.keys.length) {
            n1.e(this);
        }
        int i7 = this.size;
        if (i7 >= this.keys.length) {
            int iE = y.a.e(i7 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.keys, iE);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iE);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.values = objArrCopyOf;
        }
        this.keys[i7] = key;
        this.values[i7] = value;
        this.size = i7 + 1;
    }

    public void b() {
        int i6 = this.size;
        Object[] objArr = this.values;
        for (int i7 = 0; i7 < i6; i7++) {
            objArr[i7] = null;
        }
        this.size = 0;
        this.garbage = false;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public m1<E> clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        m1<E> m1Var = (m1) objClone;
        m1Var.keys = (int[]) this.keys.clone();
        m1Var.values = (Object[]) this.values.clone();
        return m1Var;
    }

    public boolean d(int key) {
        return g(key) >= 0;
    }

    @Nullable
    public E e(int key) {
        return (E) n1.c(this, key);
    }

    @JvmName(name = "getIsEmpty")
    public final boolean f() {
        return i();
    }

    public int g(int key) {
        if (this.garbage) {
            n1.e(this);
        }
        return y.a.a(this.keys, this.size, key);
    }

    public int h(E value) {
        if (this.garbage) {
            n1.e(this);
        }
        int i6 = this.size;
        for (int i7 = 0; i7 < i6; i7++) {
            if (this.values[i7] == value) {
                return i7;
            }
        }
        return -1;
    }

    public boolean i() {
        return p() == 0;
    }

    public int j(int index) {
        if (this.garbage) {
            n1.e(this);
        }
        return this.keys[index];
    }

    public void k(int key, E value) {
        int iA = y.a.a(this.keys, this.size, key);
        if (iA >= 0) {
            this.values[iA] = value;
            return;
        }
        int i6 = ~iA;
        if (i6 < this.size && this.values[i6] == n1.f2632a) {
            this.keys[i6] = key;
            this.values[i6] = value;
            return;
        }
        if (this.garbage && this.size >= this.keys.length) {
            n1.e(this);
            i6 = ~y.a.a(this.keys, this.size, key);
        }
        int i7 = this.size;
        if (i7 >= this.keys.length) {
            int iE = y.a.e(i7 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.keys, iE);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iE);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.values = objArrCopyOf;
        }
        int i8 = this.size;
        if (i8 - i6 != 0) {
            int[] iArr = this.keys;
            int i9 = i6 + 1;
            ArraysKt.copyInto(iArr, iArr, i9, i6, i8);
            Object[] objArr = this.values;
            ArraysKt.copyInto(objArr, objArr, i9, i6, this.size);
        }
        this.keys[i6] = key;
        this.values[i6] = value;
        this.size++;
    }

    public void m(int key) {
        n1.d(this, key);
    }

    public void n(int index) {
        if (this.values[index] != n1.f2632a) {
            this.values[index] = n1.f2632a;
            this.garbage = true;
        }
    }

    @Nullable
    public E o(int key, E value) {
        int iG = g(key);
        if (iG < 0) {
            return null;
        }
        Object[] objArr = this.values;
        E e6 = (E) objArr[iG];
        objArr[iG] = value;
        return e6;
    }

    public int p() {
        if (this.garbage) {
            n1.e(this);
        }
        return this.size;
    }

    public E r(int index) {
        if (this.garbage) {
            n1.e(this);
        }
        Object[] objArr = this.values;
        if (index < objArr.length) {
            return (E) objArr[index];
        }
        g gVar = g.f2572a;
        throw new ArrayIndexOutOfBoundsException();
    }

    @NotNull
    public String toString() {
        if (p() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.size * 28);
        sb.append('{');
        int i6 = this.size;
        for (int i7 = 0; i7 < i6; i7++) {
            if (i7 > 0) {
                sb.append(", ");
            }
            sb.append(j(i7));
            sb.append('=');
            E eR = r(i7);
            if (eR != this) {
                sb.append(eR);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JvmOverloads
    public m1(int i6) {
        if (i6 == 0) {
            this.keys = y.a.f22134a;
            this.values = y.a.f22136c;
        } else {
            int iE = y.a.e(i6);
            this.keys = new int[iE];
            this.values = new Object[iE];
        }
    }

    public /* synthetic */ m1(int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 10 : i6);
    }
}
