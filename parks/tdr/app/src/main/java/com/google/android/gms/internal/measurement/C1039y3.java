package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1039y3 {
    private static final AbstractC1025w3 a = new C1032x3();
    private static final AbstractC1025w3 b;

    static {
        AbstractC1025w3 abstractC1025w3;
        try {
            abstractC1025w3 = (AbstractC1025w3) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            abstractC1025w3 = null;
        }
        b = abstractC1025w3;
    }

    static AbstractC1025w3 a() {
        AbstractC1025w3 abstractC1025w3 = b;
        if (abstractC1025w3 != null) {
            return abstractC1025w3;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static AbstractC1025w3 b() {
        return a;
    }
}
