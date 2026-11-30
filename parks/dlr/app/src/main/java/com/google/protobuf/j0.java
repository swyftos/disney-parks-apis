package com.google.protobuf;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
class j0 implements j1 {
    private static final j0 a = new j0();

    private j0() {
    }

    public static j0 c() {
        return a;
    }

    @Override // com.google.protobuf.j1
    public i1 a(Class<?> cls) {
        if (!GeneratedMessageLite.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (i1) GeneratedMessageLite.getDefaultInstance(cls.asSubclass(GeneratedMessageLite.class)).buildMessageInfo();
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e);
        }
    }

    @Override // com.google.protobuf.j1
    public boolean b(Class<?> cls) {
        return GeneratedMessageLite.class.isAssignableFrom(cls);
    }
}
