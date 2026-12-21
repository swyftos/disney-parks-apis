package Ia;

import Ua.s;
import java.io.File;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: FilePathComponents.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\"\u0015\u0010\b\u001a\u00020\u0005*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"", "", "a", "(Ljava/lang/String;)I", "Ljava/io/File;", "", "b", "(Ljava/io/File;)Z", "isRooted", "kotlin-stdlib"}, k = 5, mv = {2, 1, 0}, xi = 49, xs = "kotlin/io/FilesKt")
class g {
    private static final int a(String str) {
        int iF0;
        char c10 = File.separatorChar;
        int iF1 = s.f0(str, c10, 0, false, 4, null);
        if (iF1 == 0) {
            if (str.length() <= 1 || str.charAt(1) != c10 || (iF0 = s.f0(str, c10, 2, false, 4, null)) < 0) {
                return 1;
            }
            int iF2 = s.f0(str, c10, iF0 + 1, false, 4, null);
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
        C4448t.f(file, "<this>");
        String path = file.getPath();
        C4448t.e(path, "getPath(...)");
        return a(path) > 0;
    }
}
