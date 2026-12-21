package Wa;

import Ua.C1880f;
import Ua.s;
import java.io.Serializable;
import java.util.Comparator;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p337za.B;

/* JADX INFO: compiled from: Uuid.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u0000 \u001c2\u00060\u0001j\u0002`\u0002:\u0001\u0013B\u0019\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0004\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R \u0010\u0005\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u0012\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001a\u0010\u0016¨\u0006\u001d"}, d2 = {"LWa/b;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "mostSignificantBits", "leastSignificantBits", "<init>", "(JJ)V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "J", "getMostSignificantBits", "()J", "getMostSignificantBits$annotations", "()V", "b", "getLeastSignificantBits", "getLeastSignificantBits$annotations", "c", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final b f12812d = new b(0, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Comparator<b> f12813e = new Comparator() { // from class: Wa.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return b.b((b) obj, (b) obj2);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long mostSignificantBits;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long leastSignificantBits;

    /* JADX INFO: renamed from: Wa.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Uuid.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"LWa/b$a;", "", "<init>", "()V", "", "mostSignificantBits", "leastSignificantBits", "LWa/b;", "a", "(JJ)LWa/b;", "", "uuidString", "c", "(Ljava/lang/String;)LWa/b;", "NIL", "LWa/b;", "b", "()LWa/b;", "", "SIZE_BYTES", "I", "SIZE_BITS", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final b a(long mostSignificantBits, long leastSignificantBits) {
            return (mostSignificantBits == 0 && leastSignificantBits == 0) ? b() : new b(mostSignificantBits, leastSignificantBits);
        }

        public final b b() {
            return b.f12812d;
        }

        public final b c(String uuidString) {
            C4448t.f(uuidString, "uuidString");
            if (uuidString.length() != 36) {
                throw new IllegalArgumentException("Expected a 36-char string in the standard uuid format.");
            }
            long jF = C1880f.f(uuidString, 0, 8, null, 4, null);
            d.c(uuidString, 8);
            long jF2 = C1880f.f(uuidString, 9, 13, null, 4, null);
            d.c(uuidString, 13);
            long jF3 = C1880f.f(uuidString, 14, 18, null, 4, null);
            d.c(uuidString, 18);
            long jF4 = C1880f.f(uuidString, 19, 23, null, 4, null);
            d.c(uuidString, 23);
            return a((jF << 32) | (jF2 << 16) | jF3, C1880f.f(uuidString, 24, 36, null, 4, null) | (jF4 << 48));
        }

        private Companion() {
        }
    }

    public b(long j10, long j11) {
        this.mostSignificantBits = j10;
        this.leastSignificantBits = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int b(b a10, b b10) {
        C4448t.f(a10, "a");
        C4448t.f(b10, "b");
        long j10 = a10.mostSignificantBits;
        return j10 != b10.mostSignificantBits ? Long.compareUnsigned(B.b(j10), B.b(b10.mostSignificantBits)) : Long.compareUnsigned(B.b(a10.leastSignificantBits), B.b(b10.leastSignificantBits));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof b)) {
            return false;
        }
        b bVar = (b) other;
        return this.mostSignificantBits == bVar.mostSignificantBits && this.leastSignificantBits == bVar.leastSignificantBits;
    }

    public int hashCode() {
        long j10 = this.mostSignificantBits ^ this.leastSignificantBits;
        return ((int) (j10 >> 32)) ^ ((int) j10);
    }

    public String toString() {
        byte[] bArr = new byte[36];
        d.d(this.leastSignificantBits, bArr, 24, 6);
        bArr[23] = 45;
        d.d(this.leastSignificantBits >>> 48, bArr, 19, 2);
        bArr[18] = 45;
        d.d(this.mostSignificantBits, bArr, 14, 2);
        bArr[13] = 45;
        d.d(this.mostSignificantBits >>> 16, bArr, 9, 2);
        bArr[8] = 45;
        d.d(this.mostSignificantBits >>> 32, bArr, 0, 4);
        return s.w(bArr);
    }
}
