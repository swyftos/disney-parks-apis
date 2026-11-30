package il;

import com.disney.hkdlprofile.model.HKDLProfileEnvironment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class x implements dl0.e<w> {
    private final dl0.j<fl.g> a;
    private final dl0.j<HKDLProfileEnvironment> b;

    private x(dl0.j<fl.g> jVar, dl0.j<HKDLProfileEnvironment> jVar2) {
        this.a = jVar;
        this.b = jVar2;
    }

    public static x a(dl0.j<fl.g> jVar, dl0.j<HKDLProfileEnvironment> jVar2) {
        return new x(jVar, jVar2);
    }

    public static w c(fl.g gVar, HKDLProfileEnvironment hKDLProfileEnvironment) {
        return new w(gVar, hKDLProfileEnvironment);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w get() {
        return c((fl.g) this.a.get(), (HKDLProfileEnvironment) this.b.get());
    }
}
