package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class w implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final w f7890a = new w();

    private w() {
    }

    public static w c() {
        return f7890a;
    }

    @Override // androidx.datastore.preferences.protobuf.q0
    public p0 a(Class<?> cls) {
        if (!x.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (p0) x.v(cls.asSubclass(x.class)).j();
        } catch (Exception e7) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e7);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.q0
    public boolean b(Class<?> cls) {
        return x.class.isAssignableFrom(cls);
    }
}
