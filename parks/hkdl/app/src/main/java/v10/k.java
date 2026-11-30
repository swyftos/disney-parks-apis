package v10;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class k implements dl0.e<j> {
    private final dl0.j<y20.u> parkLibSecretConfigProvider;

    private k(dl0.j<y20.u> jVar) {
        this.parkLibSecretConfigProvider = jVar;
    }

    public static k a(dl0.j<y20.u> jVar) {
        return new k(jVar);
    }

    public static j c(y20.u uVar) {
        return new j(uVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c((y20.u) this.parkLibSecretConfigProvider.get());
    }
}
