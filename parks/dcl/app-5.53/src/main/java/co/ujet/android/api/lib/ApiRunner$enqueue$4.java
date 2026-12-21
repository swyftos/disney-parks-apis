package co.ujet.android.api.lib;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"co/ujet/android/api/lib/ApiRunner$enqueue$4", "Lco/ujet/android/api/lib/ApiCallback;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nApiRunner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApiRunner.kt\nco/ujet/android/api/lib/ApiRunner$enqueue$4\n*L\n1#1,367:1\n*E\n"})
public final class ApiRunner$enqueue$4 implements ApiCallback<Object> {
    @Override // co.ujet.android.api.lib.ApiCallback
    public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
        Intrinsics.checkNotNullParameter(apiResponse, "response");
        throw null;
    }

    @Override // co.ujet.android.api.lib.ApiCallback
    public final void a(HttpRequest httpRequest, Throwable th) {
        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
        Intrinsics.checkNotNullParameter(th, "throwable");
        throw null;
    }
}
