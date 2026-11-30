package i30;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class o extends f {
    private boolean isInverted;

    public o(vd0.o oVar) {
        super(oVar);
        this.isInverted = true;
    }

    @Override // i30.f
    protected vd0.c e(vd0.j jVar) {
        if (this.isInverted) {
            this.isInverted = false;
            return new vd0.c(new ce0.m(jVar.e()));
        }
        this.isInverted = true;
        return new vd0.c(new ce0.m(jVar));
    }
}
