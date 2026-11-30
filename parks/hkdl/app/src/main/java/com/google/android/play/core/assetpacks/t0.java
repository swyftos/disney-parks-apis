package com.google.android.play.core.assetpacks;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class t0 extends d {
    private final long a;
    private final Map b;

    t0(long j, Map map) {
        this.a = j;
        this.b = map;
    }

    @Override // com.google.android.play.core.assetpacks.d
    public final Map<String, AssetPackState> b() {
        return this.b;
    }

    @Override // com.google.android.play.core.assetpacks.d
    public final long c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.a == dVar.c() && this.b.equals(dVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        return this.b.hashCode() ^ ((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "AssetPackStates{totalBytes=" + this.a + ", packStates=" + this.b.toString() + "}";
    }
}
