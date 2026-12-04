package S;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: SparseArrayCompat.jvm.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001a\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u0006J!\u0010\u0010\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u000bJ\u0017\u0010\u001c\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b#\u0010\u0013J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\u00168\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020*8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b#\u0010+R\u001e\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0-8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020\u00038\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b!\u00102¨\u00064"}, d2 = {"LS/l;", "E", "", "", "initialCapacity", "<init>", "(I)V", "e", "()LS/l;", "key", "g", "(I)Ljava/lang/Object;", "index", "Lza/G;", "p", "value", "q", "(ILjava/lang/Object;)Ljava/lang/Object;", "o", "(ILjava/lang/Object;)V", "r", "()I", "", "m", "()Z", "n", "(I)I", "s", "j", "l", "(Ljava/lang/Object;)I", "f", "(Ljava/lang/Object;)Z", "d", "()V", "b", "", "toString", "()Ljava/lang/String;", "a", "Z", "garbage", "", "[I", "keys", "", "", "c", "[Ljava/lang/Object;", "values", "I", "size", "collection"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public class l<E> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public /* synthetic */ boolean garbage;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public /* synthetic */ int[] keys;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public /* synthetic */ Object[] values;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public /* synthetic */ int size;

    public l() {
        this(0, 1, null);
    }

    public void b(int key, E value) {
        int i5 = this.size;
        if (i5 != 0 && key <= this.keys[i5 - 1]) {
            o(key, value);
            return;
        }
        if (this.garbage && i5 >= this.keys.length) {
            m.d(this);
        }
        int i6 = this.size;
        if (i6 >= this.keys.length) {
            int iE = T.a.e(i6 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.keys, iE);
            t.e(iArrCopyOf, "copyOf(this, newSize)");
            this.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iE);
            t.e(objArrCopyOf, "copyOf(this, newSize)");
            this.values = objArrCopyOf;
        }
        this.keys[i6] = key;
        this.values[i6] = value;
        this.size = i6 + 1;
    }

    public void d() {
        int i5 = this.size;
        Object[] objArr = this.values;
        for (int i6 = 0; i6 < i5; i6++) {
            objArr[i6] = null;
        }
        this.size = 0;
        this.garbage = false;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public l<E> clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        t.d(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        l<E> lVar = (l) objClone;
        lVar.keys = (int[]) this.keys.clone();
        lVar.values = (Object[]) this.values.clone();
        return lVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x001c A[RETURN] */
    public boolean f(E value) {
        if (this.garbage) {
            m.d(this);
        }
        int i5 = this.size;
        int i6 = 0;
        while (i6 < i5) {
            if (this.values[i6] == value) {
                if (i6 >= 0) {
                    return true;
                }
                return false;
            }
            i6++;
        }
        i6 = -1;
        if (i6 >= 0) {
            return true;
        }
        return false;
    }

    public E g(int key) {
        return (E) m.c(this, key);
    }

    public int j(int key) {
        if (this.garbage) {
            m.d(this);
        }
        return T.a.a(this.keys, this.size, key);
    }

    public int l(E value) {
        if (this.garbage) {
            m.d(this);
        }
        int i5 = this.size;
        for (int i6 = 0; i6 < i5; i6++) {
            if (this.values[i6] == value) {
                return i6;
            }
        }
        return -1;
    }

    public boolean m() {
        return r() == 0;
    }

    public int n(int index) {
        if (this.garbage) {
            m.d(this);
        }
        return this.keys[index];
    }

    public void o(int key, E value) {
        int iA = T.a.a(this.keys, this.size, key);
        if (iA >= 0) {
            this.values[iA] = value;
            return;
        }
        int i5 = ~iA;
        if (i5 < this.size && this.values[i5] == m.f3938a) {
            this.keys[i5] = key;
            this.values[i5] = value;
            return;
        }
        if (this.garbage && this.size >= this.keys.length) {
            m.d(this);
            i5 = ~T.a.a(this.keys, this.size, key);
        }
        int i6 = this.size;
        if (i6 >= this.keys.length) {
            int iE = T.a.e(i6 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.keys, iE);
            t.e(iArrCopyOf, "copyOf(this, newSize)");
            this.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iE);
            t.e(objArrCopyOf, "copyOf(this, newSize)");
            this.values = objArrCopyOf;
        }
        int i7 = this.size;
        if (i7 - i5 != 0) {
            int[] iArr = this.keys;
            int i8 = i5 + 1;
            kotlin.collections.j.f(iArr, iArr, i8, i5, i7);
            Object[] objArr = this.values;
            kotlin.collections.j.h(objArr, objArr, i8, i5, this.size);
        }
        this.keys[i5] = key;
        this.values[i5] = value;
        this.size++;
    }

    public void p(int index) {
        if (this.values[index] != m.f3938a) {
            this.values[index] = m.f3938a;
            this.garbage = true;
        }
    }

    public E q(int key, E value) {
        int iJ = j(key);
        if (iJ < 0) {
            return null;
        }
        Object[] objArr = this.values;
        E e5 = (E) objArr[iJ];
        objArr[iJ] = value;
        return e5;
    }

    public int r() {
        if (this.garbage) {
            m.d(this);
        }
        return this.size;
    }

    public E s(int index) {
        if (this.garbage) {
            m.d(this);
        }
        return (E) this.values[index];
    }

    public String toString() {
        if (r() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.size * 28);
        sb.append('{');
        int i5 = this.size;
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(n(i6));
            sb.append('=');
            E eS = s(i6);
            if (eS != this) {
                sb.append(eS);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        t.e(string, "buffer.toString()");
        return string;
    }

    public l(int i5) {
        if (i5 == 0) {
            this.keys = T.a.f4224a;
            this.values = T.a.f4226c;
        } else {
            int iE = T.a.e(i5);
            this.keys = new int[iE];
            this.values = new Object[iE];
        }
    }

    public /* synthetic */ l(int i5, int i6, kotlin.jvm.internal.k kVar) {
        this((i6 & 1) != 0 ? 10 : i5);
    }
}
