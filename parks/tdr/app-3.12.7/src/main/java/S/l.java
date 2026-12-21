package S;

import java.util.Arrays;
import p144kotlin.Metadata;
import p144kotlin.collections.C4416j;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: SparseArrayCompat.jvm.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001a\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u0006J!\u0010\u0010\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u000bJ\u0017\u0010\u001c\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b#\u0010\u0013J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\u00168\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020*8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b#\u0010+R\u001e\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0-8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020\u00038\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b!\u00102¨\u00064"}, d2 = {"LS/l;", "E", "", "", "initialCapacity", "<init>", "(I)V", "e", "()LS/l;", "key", "g", "(I)Ljava/lang/Object;", "index", "Lza/G;", "p", "value", "q", "(ILjava/lang/Object;)Ljava/lang/Object;", "o", "(ILjava/lang/Object;)V", "r", "()I", "", "m", "()Z", "n", "(I)I", "s", "j", "l", "(Ljava/lang/Object;)I", "f", "(Ljava/lang/Object;)Z", "d", "()V", "b", "", "toString", "()Ljava/lang/String;", "a", "Z", "garbage", "", "[I", "keys", "", "", "c", "[Ljava/lang/Object;", "values", "I", "size", "collection"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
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
        int i10 = this.size;
        if (i10 != 0 && key <= this.keys[i10 - 1]) {
            o(key, value);
            return;
        }
        if (this.garbage && i10 >= this.keys.length) {
            m.d(this);
        }
        int i11 = this.size;
        if (i11 >= this.keys.length) {
            int iE = T.a.e(i11 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.keys, iE);
            C4448t.e(iArrCopyOf, "copyOf(this, newSize)");
            this.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iE);
            C4448t.e(objArrCopyOf, "copyOf(this, newSize)");
            this.values = objArrCopyOf;
        }
        this.keys[i11] = key;
        this.values[i11] = value;
        this.size = i11 + 1;
    }

    public void d() {
        int i10 = this.size;
        Object[] objArr = this.values;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.size = 0;
        this.garbage = false;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public l<E> clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        C4448t.d(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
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
        int i10 = this.size;
        int i11 = 0;
        while (i11 < i10) {
            if (this.values[i11] == value) {
                if (i11 >= 0) {
                    return true;
                }
                return false;
            }
            i11++;
        }
        i11 = -1;
        if (i11 >= 0) {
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
        int i10 = this.size;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.values[i11] == value) {
                return i11;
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
        int i10 = ~iA;
        if (i10 < this.size && this.values[i10] == m.f10980a) {
            this.keys[i10] = key;
            this.values[i10] = value;
            return;
        }
        if (this.garbage && this.size >= this.keys.length) {
            m.d(this);
            i10 = ~T.a.a(this.keys, this.size, key);
        }
        int i11 = this.size;
        if (i11 >= this.keys.length) {
            int iE = T.a.e(i11 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.keys, iE);
            C4448t.e(iArrCopyOf, "copyOf(this, newSize)");
            this.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iE);
            C4448t.e(objArrCopyOf, "copyOf(this, newSize)");
            this.values = objArrCopyOf;
        }
        int i12 = this.size;
        if (i12 - i10 != 0) {
            int[] iArr = this.keys;
            int i13 = i10 + 1;
            C4416j.f(iArr, iArr, i13, i10, i12);
            Object[] objArr = this.values;
            C4416j.h(objArr, objArr, i13, i10, this.size);
        }
        this.keys[i10] = key;
        this.values[i10] = value;
        this.size++;
    }

    public void p(int index) {
        if (this.values[index] != m.f10980a) {
            this.values[index] = m.f10980a;
            this.garbage = true;
        }
    }

    public E q(int key, E value) {
        int iJ = j(key);
        if (iJ < 0) {
            return null;
        }
        Object[] objArr = this.values;
        E e10 = (E) objArr[iJ];
        objArr[iJ] = value;
        return e10;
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
        StringBuilder sb2 = new StringBuilder(this.size * 28);
        sb2.append('{');
        int i10 = this.size;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(n(i11));
            sb2.append('=');
            E eS = s(i11);
            if (eS != this) {
                sb2.append(eS);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        C4448t.e(string, "buffer.toString()");
        return string;
    }

    public l(int i10) {
        if (i10 == 0) {
            this.keys = T.a.f11237a;
            this.values = T.a.f11239c;
        } else {
            int iE = T.a.e(i10);
            this.keys = new int[iE];
            this.values = new Object[iE];
        }
    }

    public /* synthetic */ l(int i10, int i11, C4440k c4440k) {
        this((i11 & 1) != 0 ? 10 : i10);
    }
}
