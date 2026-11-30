package l20;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "category", "Ln80/b;", "a", "(Ljava/lang/String;Ljava/lang/String;)Ln80/b;", "park-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class j0 {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final n80.b a(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        switch (str.hashCode()) {
            case -2052798102:
                if (!str.equals("LEVELN")) {
                    return null;
                }
                break;
            case -1820631284:
                if (!str.equals("TICKET")) {
                    return null;
                }
                break;
            case 83301005:
                if (str.equals("XBAND")) {
                    return Intrinsics.areEqual(str2, "BAND_PLUS") ? n80.b.MAGICBAND_VALIDATOR : n80.b.TICKETS_AND_PASSES_VALIDATOR;
                }
                return null;
            case 1939425571:
                if (str.equals("PHOTOPASS")) {
                    return n80.b.PHOTOPASS_VALIDATOR;
                }
                return null;
            default:
                return null;
        }
        return n80.b.TICKETS_AND_PASSES_VALIDATOR;
    }
}
