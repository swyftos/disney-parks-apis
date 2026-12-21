package p144kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.ArrayList;
import java.util.List;
import p144kotlin.collections.C4416j;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: BinaryVersion.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public abstract class BinaryVersion {
    public static final Companion Companion = new Companion(null);
    private final int major;
    private final int minor;
    private final int[] numbers;
    private final int patch;
    private final List<Integer> rest;

    /* JADX INFO: compiled from: BinaryVersion.kt */
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        private Companion() {
        }
    }

    public BinaryVersion(int... numbers) {
        List<Integer> listK;
        C4448t.f(numbers, "numbers");
        this.numbers = numbers;
        Integer numI = C4416j.I(numbers, 0);
        this.major = numI != null ? numI.intValue() : -1;
        Integer numI2 = C4416j.I(numbers, 1);
        this.minor = numI2 != null ? numI2.intValue() : -1;
        Integer numI3 = C4416j.I(numbers, 2);
        this.patch = numI3 != null ? numI3.intValue() : -1;
        if (numbers.length <= 3) {
            listK = C4423q.k();
        } else {
            if (numbers.length > 1024) {
                throw new IllegalArgumentException("BinaryVersion with length more than 1024 are not supported. Provided length " + numbers.length + '.');
            }
            listK = C4423q.c1(C4416j.c(numbers).subList(3, numbers.length));
        }
        this.rest = listK;
    }

    public boolean equals(Object obj) {
        if (obj == null || !C4448t.a(getClass(), obj.getClass())) {
            return false;
        }
        BinaryVersion binaryVersion = (BinaryVersion) obj;
        return this.major == binaryVersion.major && this.minor == binaryVersion.minor && this.patch == binaryVersion.patch && C4448t.a(this.rest, binaryVersion.rest);
    }

    public final int getMajor() {
        return this.major;
    }

    public final int getMinor() {
        return this.minor;
    }

    public int hashCode() {
        int i10 = this.major;
        int i11 = i10 + (i10 * 31) + this.minor;
        int i12 = i11 + (i11 * 31) + this.patch;
        return i12 + (i12 * 31) + this.rest.hashCode();
    }

    public final boolean isAtLeast(BinaryVersion version) {
        C4448t.f(version, "version");
        return isAtLeast(version.major, version.minor, version.patch);
    }

    public final boolean isAtMost(int i10, int i11, int i12) {
        int i13 = this.major;
        if (i13 < i10) {
            return true;
        }
        if (i13 > i10) {
            return false;
        }
        int i14 = this.minor;
        if (i14 < i11) {
            return true;
        }
        return i14 <= i11 && this.patch <= i12;
    }

    protected final boolean isCompatibleTo(BinaryVersion ourVersion) {
        C4448t.f(ourVersion, "ourVersion");
        int i10 = this.major;
        if (i10 == 0) {
            return ourVersion.major == 0 && this.minor == ourVersion.minor;
        }
        return i10 == ourVersion.major && this.minor <= ourVersion.minor;
    }

    public final int[] toArray() {
        return this.numbers;
    }

    public String toString() {
        int[] array = toArray();
        ArrayList arrayList = new ArrayList();
        for (int i10 : array) {
            if (i10 == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList.isEmpty() ? "unknown" : C4423q.v0(arrayList, ".", null, null, 0, null, null, 62, null);
    }

    public final boolean isAtLeast(int i10, int i11, int i12) {
        int i13 = this.major;
        if (i13 > i10) {
            return true;
        }
        if (i13 < i10) {
            return false;
        }
        int i14 = this.minor;
        if (i14 > i11) {
            return true;
        }
        return i14 >= i11 && this.patch >= i12;
    }
}
