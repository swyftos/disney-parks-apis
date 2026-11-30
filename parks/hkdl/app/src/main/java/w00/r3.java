package w00;

import android.content.Context;
import com.disney.wdpro.commons.settings.SecretConfig;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class r3 implements dl0.e<SecretConfig> {
    private final dl0.j<Context> contextProvider;
    private final k1 module;

    private r3(k1 k1Var, dl0.j<Context> jVar) {
        this.module = k1Var;
        this.contextProvider = jVar;
    }

    public static r3 a(k1 k1Var, dl0.j<Context> jVar) {
        return new r3(k1Var, jVar);
    }

    public static SecretConfig c(k1 k1Var, Context context) {
        return (SecretConfig) dl0.i.e(k1Var.F0(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SecretConfig get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
