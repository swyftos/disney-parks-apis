package okio;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"okio/b0", "okio/c0", "okio/d0"}, d2 = {}, k = 4, mv = {2, 2, 0}, xi = 48)
public final class a0 {
    @JvmName(name = "blackhole")
    public static final o0 a() {
        return c0.a();
    }

    public static final f b(o0 o0Var) {
        return c0.b(o0Var);
    }

    public static final BufferedSource c(q0 q0Var) {
        return c0.c(q0Var);
    }

    public static final k d(k kVar, g0 g0Var) throws IOException {
        return d0.a(kVar, g0Var);
    }

    @JvmOverloads
    public static final o0 e(File file, boolean z) throws FileNotFoundException {
        return b0.a(file, z);
    }

    public static final o0 f(OutputStream outputStream) {
        return b0.b(outputStream);
    }

    @JvmName(name = "socket")
    public static final p0 h(Socket socket) {
        return b0.d(socket);
    }

    public static final q0 i(File file) throws FileNotFoundException {
        return b0.e(file);
    }

    public static final q0 j(InputStream inputStream) {
        return b0.f(inputStream);
    }
}
