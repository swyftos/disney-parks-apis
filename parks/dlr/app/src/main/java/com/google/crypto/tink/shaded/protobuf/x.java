package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
class x implements r0 {
    private static final x a = new x();

    private x() {
    }

    public static x c() {
        return a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public q0 a(Class<?> cls) {
        if (!y.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (q0) y.t(cls.asSubclass(y.class)).h();
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public boolean b(Class<?> cls) {
        return y.class.isAssignableFrom(cls);
    }
}
