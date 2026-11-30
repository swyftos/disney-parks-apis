package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.extension.auth.AuthTokenProvider;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i66 extends i5 {
    public final AuthTokenProvider a;
    public final String b;
    public final nj1 c;

    public i66(AuthTokenProvider authTokenProvider, String str, nj1 nj1Var) {
        vc0.j(str, "fallbackToken");
        vc0.j(nj1Var, "disposeOnClose");
        this.a = authTokenProvider;
        this.b = str;
        this.c = nj1Var;
    }

    public static final void b(i66 i66Var, m02 m02Var, AuthTokenProvider.Result result) {
        String authToken;
        vc0.j(i66Var, "this$0");
        vc0.j(m02Var, "$applier");
        jg1 jg1Var = new jg1();
        if (result instanceof AuthTokenProvider.Result.Success) {
            authToken = ((AuthTokenProvider.Result.Success) result).getAuthToken();
            if (authToken.length() <= 0) {
                authToken = null;
            }
            if (authToken == null) {
                authToken = i66Var.b;
            }
        } else {
            if (!(result instanceof AuthTokenProvider.Result.Failure)) {
                throw new vh3();
            }
            authToken = i66Var.b;
        }
        jg1Var.b(mz3.e, "Bearer " + authToken);
        m02Var.a(jg1Var);
    }

    @Override // com.snap.camerakit.internal.i5
    public final void a(up upVar, Executor executor, final m02 m02Var) {
        vc0.j(executor, "appExecutor");
        ua4.a(ki1.b(this.a.get(new Consumer() { // from class: com.snap.camerakit.internal.b66
            public final void accept(Object obj) {
                i66.b(this.a, m02Var, (AuthTokenProvider.Result) obj);
            }
        })), this.c);
    }
}
