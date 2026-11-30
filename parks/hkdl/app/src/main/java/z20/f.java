package z20;

import a30.o;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
public class f {
    private boolean distinctlyEnabled;
    private d splashAnimationConfig;

    @Inject
    public f(d dVar, o oVar) {
        this.splashAnimationConfig = dVar;
        this.distinctlyEnabled = (dVar == null || oVar.b()) ? false : true;
    }

    public d a() {
        return this.splashAnimationConfig;
    }

    public boolean b() {
        return this.distinctlyEnabled;
    }
}
