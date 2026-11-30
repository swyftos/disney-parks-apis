package d6;

import android.net.Uri;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public interface m {
    static long b(m mVar) {
        return mVar.a("exo_len", -1L);
    }

    static Uri c(m mVar) {
        String str = mVar.get("exo_redir", null);
        if (str == null) {
            return null;
        }
        return Uri.parse(str);
    }

    long a(String str, long j6);

    String get(String str, String str2);
}
