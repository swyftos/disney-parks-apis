package expo.modules.fetch;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class RequestHolder {
    private Request request;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RequestHolder) && Intrinsics.areEqual(this.request, ((RequestHolder) obj).request);
    }

    public int hashCode() {
        Request request = this.request;
        if (request == null) {
            return 0;
        }
        return request.hashCode();
    }

    public String toString() {
        return "RequestHolder(request=" + this.request + ")";
    }

    public RequestHolder(Request request) {
        this.request = request;
    }

    public final void setRequest(Request request) {
        this.request = request;
    }
}
