package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2828y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC2814w3 f27717a = new C2821x3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AbstractC2814w3 f27718b;

    static {
        AbstractC2814w3 abstractC2814w3;
        try {
            abstractC2814w3 = (AbstractC2814w3) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            abstractC2814w3 = null;
        }
        f27718b = abstractC2814w3;
    }

    static AbstractC2814w3 a() {
        AbstractC2814w3 abstractC2814w3 = f27718b;
        if (abstractC2814w3 != null) {
            return abstractC2814w3;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static AbstractC2814w3 b() {
        return f27717a;
    }
}
