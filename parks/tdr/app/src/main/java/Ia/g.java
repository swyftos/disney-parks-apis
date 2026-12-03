package Ia;

import Ua.s;
import java.io.File;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: FilePathComponents.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\"\u0015\u0010\b\u001a\u00020\u0005*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"", "", "a", "(Ljava/lang/String;)I", "Ljava/io/File;", "", "b", "(Ljava/io/File;)Z", "isRooted", "kotlin-stdlib"}, k = 5, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 49, xs = "kotlin/io/FilesKt")
class g {
    private static final int a(String str) {
        int iF0;
        char c = File.separatorChar;
        int iF1 = s.f0(str, c, 0, false, 4, null);
        if (iF1 == 0) {
            if (str.length() <= 1 || str.charAt(1) != c || (iF0 = s.f0(str, c, 2, false, 4, null)) < 0) {
                return 1;
            }
            int iF2 = s.f0(str, c, iF0 + 1, false, 4, null);
            return iF2 >= 0 ? iF2 + 1 : str.length();
        }
        if (iF1 > 0 && str.charAt(iF1 - 1) == ':') {
            return iF1 + 1;
        }
        if (iF1 == -1 && s.W(str, ':', false, 2, null)) {
            return str.length();
        }
        return 0;
    }

    public static final boolean b(File file) {
        C1346t.f(file, "<this>");
        String path = file.getPath();
        C1346t.e(path, "getPath(...)");
        return a(path) > 0;
    }
}
