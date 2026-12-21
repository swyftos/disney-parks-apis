package p306x5;

import java.io.Serializable;
import java.util.Arrays;
import p254t5.m;

/* JADX INFO: compiled from: ImmutableIntArray.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class e implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final e f60385d = new e(new int[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f60386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f60387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f60388c;

    private e(int[] iArr) {
        this(iArr, 0, iArr.length);
    }

    public static e a(int[] iArr) {
        return iArr.length == 0 ? f60385d : new e(Arrays.copyOf(iArr, iArr.length));
    }

    public static e e() {
        return f60385d;
    }

    public int b(int i10) {
        m.h(i10, d());
        return this.f60386a[this.f60387b + i10];
    }

    public boolean c() {
        return this.f60388c == this.f60387b;
    }

    public int d() {
        return this.f60388c - this.f60387b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (d() != eVar.d()) {
            return false;
        }
        for (int i10 = 0; i10 < d(); i10++) {
            if (b(i10) != eVar.b(i10)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int i10 = 1;
        for (int i11 = this.f60387b; i11 < this.f60388c; i11++) {
            i10 = (i10 * 31) + f.i(this.f60386a[i11]);
        }
        return i10;
    }

    public String toString() {
        if (c()) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder(d() * 5);
        sb2.append('[');
        sb2.append(this.f60386a[this.f60387b]);
        int i10 = this.f60387b;
        while (true) {
            i10++;
            if (i10 >= this.f60388c) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            sb2.append(this.f60386a[i10]);
        }
    }

    private e(int[] iArr, int i10, int i11) {
        this.f60386a = iArr;
        this.f60387b = i10;
        this.f60388c = i11;
    }
}
