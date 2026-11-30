package org.pgpainless.key.generation.type.curve;

/* JADX INFO: loaded from: classes3.dex */
public enum EllipticCurve {
    _P256("P-256");

    private final String name;

    EllipticCurve(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }
}
