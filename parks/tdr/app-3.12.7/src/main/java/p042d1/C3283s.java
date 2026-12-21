package p042d1;

import androidx.media3.common.ParserException;
import java.io.EOFException;
import java.io.IOException;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: renamed from: d1.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtractorUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C3283s {
    @Pure
    public static void a(boolean z10, String str) throws ParserException {
        if (!z10) {
            throw ParserException.a(str, null);
        }
    }

    public static boolean b(InterfaceC3282q interfaceC3282q, byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        try {
            return interfaceC3282q.d(bArr, i10, i11, z10);
        } catch (EOFException e10) {
            if (z10) {
                return false;
            }
            throw e10;
        }
    }

    public static int c(InterfaceC3282q interfaceC3282q, byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        while (i12 < i11) {
            int iL = interfaceC3282q.l(bArr, i10 + i12, i11 - i12);
            if (iL == -1) {
                break;
            }
            i12 += iL;
        }
        return i12;
    }

    public static boolean d(InterfaceC3282q interfaceC3282q, byte[] bArr, int i10, int i11) throws IOException {
        try {
            interfaceC3282q.readFully(bArr, i10, i11);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean e(InterfaceC3282q interfaceC3282q, int i10) throws IOException {
        try {
            interfaceC3282q.m(i10);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
