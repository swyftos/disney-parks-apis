package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fi0 implements lw4 {
    public static final fi0 a = new fi0();

    @Override // com.snap.camerakit.internal.lw4
    public final boolean a(Class cls) {
        return sm1.class.isAssignableFrom(cls);
    }

    @Override // com.snap.camerakit.internal.lw4
    public final xy5 b(Class cls) {
        if (!sm1.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (xy5) sm1.g(cls.asSubclass(sm1.class)).h(lc1.BUILD_MESSAGE_INFO);
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
        }
    }
}
