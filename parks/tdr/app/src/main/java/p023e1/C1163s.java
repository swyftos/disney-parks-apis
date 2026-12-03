package p023e1;

import androidx.media3.common.ParserException;
import java.io.EOFException;
import java.io.IOException;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: renamed from: e1.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtractorUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1163s {
    @Pure
    public static void a(boolean z4, String str) throws ParserException {
        if (!z4) {
            throw ParserException.a(str, null);
        }
    }

    public static boolean b(InterfaceC1162q interfaceC1162q, byte[] bArr, int i5, int i6, boolean z4) throws IOException {
        try {
            return interfaceC1162q.e(bArr, i5, i6, z4);
        } catch (EOFException e5) {
            if (z4) {
                return false;
            }
            throw e5;
        }
    }

    public static int c(InterfaceC1162q interfaceC1162q, byte[] bArr, int i5, int i6) throws IOException {
        int i7 = 0;
        while (i7 < i6) {
            int iL = interfaceC1162q.l(bArr, i5 + i7, i6 - i7);
            if (iL == -1) {
                break;
            }
            i7 += iL;
        }
        return i7;
    }

    public static boolean d(InterfaceC1162q interfaceC1162q, byte[] bArr, int i5, int i6) throws IOException {
        try {
            interfaceC1162q.readFully(bArr, i5, i6);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean e(InterfaceC1162q interfaceC1162q, int i5) throws IOException {
        try {
            interfaceC1162q.m(i5);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
