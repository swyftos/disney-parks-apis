package co.ujet.android.service.call;

import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.data.model.Call;
import co.ujet.android.data.model.VirtualAgentSettings;
import co.ujet.android.libs.logger.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"co/ujet/android/service/call/CallManager$getVirtualAgentSettings$1", "Lco/ujet/android/api/lib/ApiCallback;", "Lco/ujet/android/data/model/VirtualAgentSettings;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CallManager$getVirtualAgentSettings$1 implements ApiCallback<VirtualAgentSettings> {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ CallManager c;

    public CallManager$getVirtualAgentSettings$1(int i, String str, CallManager callManager) {
        this.a = i;
        this.b = str;
        this.c = callManager;
    }

    @Override // co.ujet.android.api.lib.ApiCallback
    public final void a(HttpRequest httpRequest, Throwable throwable) {
        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Logger.b(throwable, "Failed to get virtual agent settings for menu %d and language \"%s\"", Integer.valueOf(this.a), this.b);
    }

    @Override // co.ujet.android.api.lib.ApiCallback
    public final void a(HttpRequest httpRequest, ApiResponse response) {
        CallManager.CallStatusListener callStatusListener;
        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.c == null) {
            Logger.f("Failed to get virtual agent settings for menu %d and language \"%s\": %s", Integer.valueOf(this.a), this.b, response.b);
        }
        CallManager callManager = this.c;
        Call call = callManager.e;
        if (call == null || (callStatusListener = callManager.d) == null) {
            return;
        }
        callStatusListener.a((VirtualAgentSettings) response.c, call);
    }
}
