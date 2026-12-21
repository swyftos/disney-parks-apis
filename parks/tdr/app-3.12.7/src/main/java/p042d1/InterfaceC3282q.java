package p042d1;

import J0.InterfaceC0890i;
import java.io.IOException;

/* JADX INFO: renamed from: d1.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtractorInput.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface InterfaceC3282q extends InterfaceC0890i {
    int a(int i10) throws IOException;

    long b();

    @Override // J0.InterfaceC0890i
    int c(byte[] bArr, int i10, int i11) throws IOException;

    boolean d(byte[] bArr, int i10, int i11, boolean z10) throws IOException;

    void f();

    boolean g(byte[] bArr, int i10, int i11, boolean z10) throws IOException;

    long getPosition();

    long j();

    void k(int i10) throws IOException;

    int l(byte[] bArr, int i10, int i11) throws IOException;

    void m(int i10) throws IOException;

    boolean n(int i10, boolean z10) throws IOException;

    void o(byte[] bArr, int i10, int i11) throws IOException;

    void readFully(byte[] bArr, int i10, int i11) throws IOException;
}
