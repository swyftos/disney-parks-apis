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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"okio/b0", "okio/c0", "okio/d0"}, d2 = {}, k = 4, mv = {2, 2, 0}, xi = 48)
public final class a0 {
    @JvmName(name = "blackhole")
    @NotNull
    public static final o0 a() {
        return c0.a();
    }

    @NotNull
    public static final f b(@NotNull o0 o0Var) {
        return c0.b(o0Var);
    }

    @NotNull
    public static final BufferedSource c(@NotNull q0 q0Var) {
        return c0.c(q0Var);
    }

    @NotNull
    public static final k d(@NotNull k kVar, @NotNull g0 g0Var) throws IOException {
        return d0.a(kVar, g0Var);
    }

    @JvmOverloads
    @NotNull
    public static final o0 e(@NotNull File file, boolean z) throws FileNotFoundException {
        return b0.a(file, z);
    }

    @NotNull
    public static final o0 f(@NotNull OutputStream outputStream) {
        return b0.b(outputStream);
    }

    @JvmName(name = "socket")
    @NotNull
    public static final p0 h(@NotNull Socket socket) {
        return b0.d(socket);
    }

    @NotNull
    public static final q0 i(@NotNull File file) throws FileNotFoundException {
        return b0.e(file);
    }

    @NotNull
    public static final q0 j(@NotNull InputStream inputStream) {
        return b0.f(inputStream);
    }
}
