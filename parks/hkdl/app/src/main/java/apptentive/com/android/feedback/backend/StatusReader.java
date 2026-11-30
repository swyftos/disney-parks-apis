package apptentive.com.android.feedback.backend;

import apptentive.com.android.core.w;
import apptentive.com.android.feedback.model.SDKStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ua.CacheControl;
import ua.HttpNetworkResponse;
import ua.i;
import ua.l;
import ua.u;
import ya.d;
import ya.g;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lapptentive/com/android/feedback/backend/StatusReader;", "Lua/u;", "Lapptentive/com/android/feedback/model/SDKStatus;", "<init>", "()V", "", "value", "Lua/b;", "parseCacheControl", "(Ljava/lang/String;)Lua/b;", "Lua/p;", "response", "read", "(Lua/p;)Lapptentive/com/android/feedback/model/SDKStatus;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
final class StatusReader implements u<SDKStatus> {
    public static final StatusReader INSTANCE = new StatusReader();

    private StatusReader() {
    }

    private final CacheControl parseCacheControl(String value) {
        if (value != null) {
            try {
                return CacheControl.INSTANCE.a(value);
            } catch (Exception e) {
                d.e(g.a.c(), "Unable to parse cache control value: " + value, e);
            }
        }
        return new CacheControl(0, 1, null);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // ua.u
    public SDKStatus read(HttpNetworkResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        i iVarC = response.getHeaders().c("Cache-Control");
        CacheControl cacheControl = parseCacheControl(iVarC != null ? iVarC.getValue() : null);
        SDKStatus sDKStatus = (SDKStatus) new l(SDKStatus.class).read(response);
        d.l(g.a.b(), "Status ttl is " + cacheControl.getMaxAgeSeconds());
        return SDKStatus.copy$default(sDKStatus, w.c() + ((double) cacheControl.getMaxAgeSeconds()), null, sDKStatus.getLastUpdate(), false, null, 26, null);
    }
}
