package xv;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class w5 implements dl0.e<UserDataStorage> {
    private final dl0.j<Context> contextProvider;
    private final e5 module;

    private w5(e5 e5Var, dl0.j<Context> jVar) {
        this.module = e5Var;
        this.contextProvider = jVar;
    }

    public static w5 a(e5 e5Var, dl0.j<Context> jVar) {
        return new w5(e5Var, jVar);
    }

    public static UserDataStorage c(e5 e5Var, Context context) {
        return (UserDataStorage) dl0.i.e(e5Var.r(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UserDataStorage get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
