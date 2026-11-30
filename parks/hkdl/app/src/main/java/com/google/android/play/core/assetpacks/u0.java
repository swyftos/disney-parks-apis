package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class u0 extends n3 {
    private final int a;
    private final String b;
    private final long c;
    private final long d;
    private final int e;

    u0(int i, String str, long j, long j2, int i2) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = j2;
        this.e = i2;
    }

    @Override // com.google.android.play.core.assetpacks.n3
    final int a() {
        return this.a;
    }

    @Override // com.google.android.play.core.assetpacks.n3
    final int b() {
        return this.e;
    }

    @Override // com.google.android.play.core.assetpacks.n3
    final long c() {
        return this.c;
    }

    @Override // com.google.android.play.core.assetpacks.n3
    final long d() {
        return this.d;
    }

    @Override // com.google.android.play.core.assetpacks.n3
    final String e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof n3) {
            n3 n3Var = (n3) obj;
            if (this.a == n3Var.a() && ((str = this.b) != null ? str.equals(n3Var.e()) : n3Var.e() == null) && this.c == n3Var.c() && this.d == n3Var.d() && this.e == n3Var.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a ^ 1000003;
        String str = this.b;
        int iHashCode = ((i * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j = this.c;
        int i2 = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.d;
        return this.e ^ ((i2 ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003);
    }

    public final String toString() {
        return "SliceCheckpoint{fileExtractionStatus=" + this.a + ", filePath=" + this.b + ", fileOffset=" + this.c + ", remainingBytes=" + this.d + ", previousChunk=" + this.e + "}";
    }
}
