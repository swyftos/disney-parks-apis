package Eb;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"Eb/o", "Eb/p"}, d2 = {}, k = 4, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 8, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class n {
    public static final e a(y yVar) {
        return p.a(yVar);
    }

    public static final f b(A a) {
        return p.b(a);
    }

    public static final boolean c(AssertionError assertionError) {
        return o.b(assertionError);
    }

    public static final y d(Socket socket) throws IOException {
        return o.c(socket);
    }

    public static final A e(File file) throws FileNotFoundException {
        return o.d(file);
    }

    public static final A f(InputStream inputStream) {
        return o.e(inputStream);
    }

    public static final A g(Socket socket) throws IOException {
        return o.f(socket);
    }
}
