package fl;

import android.content.Context;
import com.disney.hkdlprofile.data.repository.LoginTokenRepository;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class b implements dl0.e<a> {
    private final j<cl.e> a;
    private final j<cl.a> b;
    private final j<LoginTokenRepository> c;
    private final j<Context> d;

    private b(j<cl.e> jVar, j<cl.a> jVar2, j<LoginTokenRepository> jVar3, j<Context> jVar4) {
        this.a = jVar;
        this.b = jVar2;
        this.c = jVar3;
        this.d = jVar4;
    }

    public static b a(j<cl.e> jVar, j<cl.a> jVar2, j<LoginTokenRepository> jVar3, j<Context> jVar4) {
        return new b(jVar, jVar2, jVar3, jVar4);
    }

    public static a c(cl.e eVar, cl.a aVar, LoginTokenRepository loginTokenRepository, Context context) {
        return new a(eVar, aVar, loginTokenRepository, context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((cl.e) this.a.get(), (cl.a) this.b.get(), (LoginTokenRepository) this.c.get(), (Context) this.d.get());
    }
}
