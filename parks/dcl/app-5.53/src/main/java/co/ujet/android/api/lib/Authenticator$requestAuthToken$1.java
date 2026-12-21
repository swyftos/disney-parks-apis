package co.ujet.android.api.lib;

import co.ujet.android.clean.entity.enduser.EndUser;
import co.ujet.android.commons.util.IOUtil;
import co.ujet.android.commons.util.MainLooper;
import co.ujet.android.libs.logger.Logger;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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
    public final void a(HttpRequest httpRequest, IOException iOException) {
        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
        Intrinsics.checkNotNullParameter(iOException, "exception");
        this.a.a(this.b, iOException);
        Logger.b(iOException, "Failed to authenticate", new Object[0]);
    }

    @Override // co.ujet.android.api.lib.HttpCallback
    public final void a(HttpRequest httpRequest, HttpResponse httpResponse) {
        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
        Intrinsics.checkNotNullParameter(httpResponse, "response");
        final int i = httpResponse.a;
        final String string = IOUtil.readString(httpResponse.c);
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

    public static final void a(Authenticator authenticator, int i, int i2, String str, EndUser endUser, String str2, String str3) {
        Intrinsics.checkNotNullParameter(authenticator, "this$0");
        Intrinsics.checkNotNullParameter(str, "$responseBody");
        Intrinsics.checkNotNullParameter(endUser, "$endUser");
        Intrinsics.checkNotNullParameter(str2, "$requestToken");
        Authenticator.a(authenticator, i, i2, str, endUser, str2, str3);
    }
}
