package co.ujet.android.api.lib;

import co.ujet.android.clean.entity.enduser.EndUser;
import co.ujet.android.commons.util.IOUtil;
import co.ujet.android.commons.util.MainLooper;
import co.ujet.android.libs.logger.Logger;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"co/ujet/android/api/lib/Authenticator$requestAuthToken$1", "Lco/ujet/android/api/lib/HttpCallback;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class Authenticator$requestAuthToken$1 implements HttpCallback {
    public final /* synthetic */ Authenticator a;
    public final /* synthetic */ int b;
    public final /* synthetic */ EndUser c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public Authenticator$requestAuthToken$1(Authenticator authenticator, int i, EndUser endUser, String str, String str2) {
        this.a = authenticator;
        this.b = i;
        this.c = endUser;
        this.d = str;
        this.e = str2;
    }

    @Override // co.ujet.android.api.lib.HttpCallback
    public final void a(HttpRequest httpRequest, IOException exception) {
        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.a.a(this.b, exception);
        Logger.b(exception, "Failed to authenticate", new Object[0]);
    }

    @Override // co.ujet.android.api.lib.HttpCallback
    public final void a(HttpRequest httpRequest, HttpResponse response) {
        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
        Intrinsics.checkNotNullParameter(response, "response");
        final int i = response.a;
        final String string = IOUtil.readString(response.c);
        if (string == null) {
            return;
        }
        final Authenticator authenticator = this.a;
        final int i2 = this.b;
        final EndUser endUser = this.c;
        final String str = this.d;
        final String str2 = this.e;
        MainLooper.post(new Runnable() { // from class: co.ujet.android.api.lib.Authenticator$requestAuthToken$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Authenticator$requestAuthToken$1.a(authenticator, i2, i, string, endUser, str, str2);
            }
        });
    }

    public static final void a(Authenticator this$0, int i, int i2, String responseBody, EndUser endUser, String requestToken, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(responseBody, "$responseBody");
        Intrinsics.checkNotNullParameter(endUser, "$endUser");
        Intrinsics.checkNotNullParameter(requestToken, "$requestToken");
        Authenticator.a(this$0, i, i2, responseBody, endUser, requestToken, str);
    }
}
