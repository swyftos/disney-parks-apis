package fl;

import android.content.Context;
import cl.i;
import com.disney.hkdlprofile.data.repository.LoginTokenRepository;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class d implements dl0.e<c> {
    private final j<i> a;
    private final j<LoginTokenRepository> b;
    private final j<Context> c;

    private d(j<i> jVar, j<LoginTokenRepository> jVar2, j<Context> jVar3) {
        this.a = jVar;
        this.b = jVar2;
        this.c = jVar3;
    }

    public static d a(j<i> jVar, j<LoginTokenRepository> jVar2, j<Context> jVar3) {
        return new d(jVar, jVar2, jVar3);
    }

    public static c c(i iVar, LoginTokenRepository loginTokenRepository, Context context) {
        return new c(iVar, loginTokenRepository, context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((i) this.a.get(), (LoginTokenRepository) this.b.get(), (Context) this.c.get());
    }
}
