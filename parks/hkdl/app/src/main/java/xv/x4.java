package xv;

import android.content.Context;
import com.disney.hkdlprofile.HKDLProfileConfiguration;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class x4 implements dl0.e<d5> {
    private final dl0.j<HKDLProfileConfiguration> configurationProvider;
    private final dl0.j<Context> contextProvider;
    private final v4 module;

    private x4(v4 v4Var, dl0.j<Context> jVar, dl0.j<HKDLProfileConfiguration> jVar2) {
        this.module = v4Var;
        this.contextProvider = jVar;
        this.configurationProvider = jVar2;
    }

    public static x4 a(v4 v4Var, dl0.j<Context> jVar, dl0.j<HKDLProfileConfiguration> jVar2) {
        return new x4(v4Var, jVar, jVar2);
    }

    public static d5 c(v4 v4Var, Context context, HKDLProfileConfiguration hKDLProfileConfiguration) {
        return (d5) dl0.i.e(v4Var.c(context, hKDLProfileConfiguration));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d5 get() {
        return c(this.module, (Context) this.contextProvider.get(), (HKDLProfileConfiguration) this.configurationProvider.get());
    }
}
