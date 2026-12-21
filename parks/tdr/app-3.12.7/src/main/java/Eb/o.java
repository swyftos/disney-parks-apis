package Eb;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: JvmOkio.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\u000b\u001a\u00020\u0001*\u00020\n¢\u0006\u0004\b\u000b\u0010\f\"\u001c\u0010\u0011\u001a\n \u000e*\u0004\u0018\u00010\r0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u001c\u0010\u0017\u001a\u00020\u0014*\u00060\u0012j\u0002`\u00138@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Ljava/io/InputStream;", "LEb/A;", "e", "(Ljava/io/InputStream;)LEb/A;", "Ljava/net/Socket;", "LEb/y;", "c", "(Ljava/net/Socket;)LEb/y;", "f", "(Ljava/net/Socket;)LEb/A;", "Ljava/io/File;", "d", "(Ljava/io/File;)LEb/A;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "a", "Ljava/util/logging/Logger;", "logger", "Ljava/lang/AssertionError;", "Lkotlin/AssertionError;", "", "b", "(Ljava/lang/AssertionError;)Z", "isAndroidGetsocknameError", "okio"}, k = 5, mv = {1, 9, 0}, xi = 48, xs = "okio/Okio")
final /* synthetic */ class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f1928a = Logger.getLogger("okio.Okio");

    public static final boolean b(AssertionError assertionError) {
        C4448t.f(assertionError, "<this>");
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? Ua.s.T(message, "getsockname failed", false, 2, null) : false) {
                return true;
            }
        }
        return false;
    }

    public static final y c(Socket socket) throws IOException {
        C4448t.f(socket, "<this>");
        z zVar = new z(socket);
        OutputStream outputStream = socket.getOutputStream();
        C4448t.e(outputStream, "getOutputStream(...)");
        return zVar.z(new sink(outputStream, zVar));
    }

    public static final A d(File file) throws FileNotFoundException {
        C4448t.f(file, "<this>");
        return new source(new FileInputStream(file), B.f1879e);
    }

    public static final A e(InputStream inputStream) {
        C4448t.f(inputStream, "<this>");
        return new source(inputStream, new B());
    }

    public static final A f(Socket socket) throws IOException {
        C4448t.f(socket, "<this>");
        z zVar = new z(socket);
        InputStream inputStream = socket.getInputStream();
        C4448t.e(inputStream, "getInputStream(...)");
        return zVar.A(new source(inputStream, zVar));
    }
}
