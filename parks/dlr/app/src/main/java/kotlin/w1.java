package kotlin;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final /* synthetic */ class w1 {
    public static /* synthetic */ b2 a(b2.Companion companion, String str, String str2) {
        if (str == null || !str.startsWith("java")) {
            return companion.a(str, str2);
        }
        try {
            return companion.a("j$" + str.substring(4), str2);
        } catch (RuntimeException e) {
            if (e.getCause() instanceof ClassNotFoundException) {
                return companion.a(str, str2);
            }
            throw e;
        }
    }
}
