package eb0;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class w {
    private i a;

    /* synthetic */ w(r rVar) {
    }

    public final w a(i iVar) {
        this.a = iVar;
        return this;
    }

    public final g0 b() {
        i iVar = this.a;
        if (iVar != null) {
            return new y(iVar, null);
        }
        throw new IllegalStateException(String.valueOf(i.class.getCanonicalName()).concat(" must be set"));
    }
}
