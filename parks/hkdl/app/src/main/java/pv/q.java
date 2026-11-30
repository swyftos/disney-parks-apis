package pv;

import com.baidu.mapapi.VersionInfo;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lpv/q;", "Lb30/p;", "<init>", "()V", "", "a", "()Ljava/lang/String;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class q implements b30.p {
    public String a() {
        String apiVersion = VersionInfo.getApiVersion();
        if (apiVersion != null) {
            return StringsKt.replace$default(apiVersion, "_", ".", false, 4, (Object) null);
        }
        return null;
    }
}
