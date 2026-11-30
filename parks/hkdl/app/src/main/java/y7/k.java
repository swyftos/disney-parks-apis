package y7;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class k {
    public static String a(androidx.media3.common.a aVar) {
        String str = aVar.o;
        if (x5.v.t(str)) {
            return "video/mp4";
        }
        if (x5.v.o(str)) {
            return "audio/mp4";
        }
        if (!x5.v.q(str)) {
            return "application/mp4";
        }
        if (Objects.equals(str, "image/heic")) {
            return "image/heif";
        }
        return Objects.equals(str, "image/avif") ? "image/avif" : "application/mp4";
    }

    public static String b(List<z> list) {
        Iterator<z> it = list.iterator();
        boolean z = false;
        String str = null;
        while (it.hasNext()) {
            String str2 = it.next().a.g.o;
            if (x5.v.t(str2)) {
                return "video/mp4";
            }
            if (x5.v.o(str2)) {
                z = true;
            } else if (x5.v.q(str2)) {
                if (Objects.equals(str2, "image/heic")) {
                    str = "image/heif";
                } else if (Objects.equals(str2, "image/avif")) {
                    str = "image/avif";
                }
            }
        }
        if (z) {
            return "audio/mp4";
        }
        return str != null ? str : "application/mp4";
    }
}
