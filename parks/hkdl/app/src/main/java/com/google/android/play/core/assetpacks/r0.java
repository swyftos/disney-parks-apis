package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class r0 extends b {
    private final int b;
    private final String c;
    private final String d;

    r0(int i, String str, String str2) {
        this.b = i;
        this.c = str;
        this.d = str2;
    }

    @Override // com.google.android.play.core.assetpacks.b
    public final String b() {
        return this.d;
    }

    @Override // com.google.android.play.core.assetpacks.b
    public final int c() {
        return this.b;
    }

    @Override // com.google.android.play.core.assetpacks.b
    public final String d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.b == bVar.c() && ((str = this.c) != null ? str.equals(bVar.d()) : bVar.d() == null) && ((str2 = this.d) != null ? str2.equals(bVar.b()) : bVar.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.b ^ 1000003;
        String str = this.c;
        int iHashCode = ((i * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.d;
        return iHashCode ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "AssetPackLocation{packStorageMethod=" + this.b + ", path=" + this.c + ", assetsPath=" + this.d + "}";
    }
}
