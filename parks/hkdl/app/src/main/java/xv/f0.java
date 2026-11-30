package xv;

import android.content.Context;
import com.disney.hkdlprofile.HKDLProfileConfiguration;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f0 implements dl0.e<a30.a> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<HKDLProfileConfiguration> hKDLProfileConfigurationProvider;
    private final e0 module;

    private f0(e0 e0Var, dl0.j<Context> jVar, dl0.j<HKDLProfileConfiguration> jVar2) {
        this.module = e0Var;
        this.contextProvider = jVar;
        this.hKDLProfileConfigurationProvider = jVar2;
    }

    public static f0 a(e0 e0Var, dl0.j<Context> jVar, dl0.j<HKDLProfileConfiguration> jVar2) {
        return new f0(e0Var, jVar, jVar2);
    }

    public static a30.a c(e0 e0Var, Context context, HKDLProfileConfiguration hKDLProfileConfiguration) {
        return (a30.a) dl0.i.e(e0Var.a(context, hKDLProfileConfiguration));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a30.a get() {
        return c(this.module, (Context) this.contextProvider.get(), (HKDLProfileConfiguration) this.hKDLProfileConfigurationProvider.get());
    }
}
