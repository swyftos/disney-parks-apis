package co.ujet.android.api.lib;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/api/lib/EmptyApiCallback;", "T", "Lco/ujet/android/api/lib/ApiCallback;", "<init>", "()V", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public class EmptyApiCallback<T> implements ApiCallback<T> {
    @Override // co.ujet.android.api.lib.ApiCallback
    public final void a(HttpRequest httpRequest, Throwable throwable) {
        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // co.ujet.android.api.lib.ApiCallback
    public void a(HttpRequest httpRequest, ApiResponse response) {
        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
        Intrinsics.checkNotNullParameter(response, "response");
    }
}
