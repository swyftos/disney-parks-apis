package e7;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface r extends x5.h {
    int a(int i) throws IOException;

    boolean c(int i, boolean z) throws IOException;

    boolean d(byte[] bArr, int i, int i2, boolean z) throws IOException;

    int e(byte[] bArr, int i, int i2) throws IOException;

    void f(byte[] bArr, int i, int i2) throws IOException;

    long getLength();

    long getPosition();

    boolean h(byte[] bArr, int i, int i2, boolean z) throws IOException;

    void i();

    long l();

    void n(int i) throws IOException;

    void o(int i) throws IOException;

    boolean p(int i, boolean z) throws IOException;

    int read(byte[] bArr, int i, int i2) throws IOException;

    void readFully(byte[] bArr, int i, int i2) throws IOException;
}
