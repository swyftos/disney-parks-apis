package bp;

import com.disney.id.android.OneIDSCALPController;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a'\u0010\u0003\u001a\u00020\u0001*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a/\u0010\u0006\u001a\u00020\u0001*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "", "key", "b", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;", OneIDSCALPController.USE_VERSION_DEFAULT, "a", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "android-ref-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class u {
    public static final String a(Map<String, String> map, String str, String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, OneIDSCALPController.USE_VERSION_DEFAULT);
        return (map == null || (str3 = map.get(str)) == null) ? str2 : str3;
    }

    public static final String b(Map<String, String> map, String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        return a(map, str, "");
    }
}
