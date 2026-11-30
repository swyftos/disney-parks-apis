package fl;

import android.content.Context;
import cl.l;
import com.disney.hkdlprofile.data.repository.LoginTokenRepository;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class f implements dl0.e<e> {
    private final j<l> a;
    private final j<LoginTokenRepository> b;
    private final j<Context> c;

    private f(j<l> jVar, j<LoginTokenRepository> jVar2, j<Context> jVar3) {
        this.a = jVar;
        this.b = jVar2;
        this.c = jVar3;
    }

    public static f a(j<l> jVar, j<LoginTokenRepository> jVar2, j<Context> jVar3) {
        return new f(jVar, jVar2, jVar3);
    }

    public static e c(l lVar, LoginTokenRepository loginTokenRepository, Context context) {
        return new e(lVar, loginTokenRepository, context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((l) this.a.get(), (LoginTokenRepository) this.b.get(), (Context) this.c.get());
    }
}
