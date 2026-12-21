package Eb;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import p144kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"Eb/o", "Eb/p"}, d2 = {}, k = 4, mv = {1, 9, 0}, xi = 48)
public final class n {
    public static final e a(y yVar) {
        return p.a(yVar);
    }

    public static final f b(A a10) {
        return p.b(a10);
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
