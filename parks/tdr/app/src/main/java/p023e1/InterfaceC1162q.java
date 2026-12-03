package p023e1;

import K0.InterfaceC0402i;
import java.io.IOException;

/* JADX INFO: renamed from: e1.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtractorInput.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface InterfaceC1162q extends InterfaceC0402i {
    int a(int i5) throws IOException;

    long b();

    @Override // K0.InterfaceC0402i
    int c(byte[] bArr, int i5, int i6) throws IOException;

    boolean e(byte[] bArr, int i5, int i6, boolean z4) throws IOException;

    void g();

    long getPosition();

    boolean i(byte[] bArr, int i5, int i6, boolean z4) throws IOException;

    long j();

    void k(int i5) throws IOException;

    int l(byte[] bArr, int i5, int i6) throws IOException;

    void m(int i5) throws IOException;

    boolean n(int i5, boolean z4) throws IOException;

    void o(byte[] bArr, int i5, int i6) throws IOException;

    void readFully(byte[] bArr, int i5, int i6) throws IOException;
}
