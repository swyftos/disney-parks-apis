package I5;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: renamed from: I5.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BytesBackedNativeSessionFile.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class C0877e implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f2824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2826c;

    C0877e(String str, String str2, byte[] bArr) {
        this.f2825b = str;
        this.f2826c = str2;
        this.f2824a = bArr;
    }

    private byte[] a() {
        if (b()) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(this.f2824a);
                    gZIPOutputStream.finish();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    gZIPOutputStream.close();
                    byteArrayOutputStream.close();
                    return byteArray;
                } catch (Throwable th) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    private boolean b() {
        byte[] bArr = this.f2824a;
        return bArr == null || bArr.length == 0;
    }

    @Override // I5.y
    public InputStream j() {
        if (b()) {
            return null;
        }
        return new ByteArrayInputStream(this.f2824a);
    }

    @Override // I5.y
    public K5.A.d.b k() {
        byte[] bArrA = a();
        if (bArrA == null) {
            return null;
        }
        return K5.A.d.b.a().b(bArrA).c(this.f2825b).a();
    }

    @Override // I5.y
    public String l() {
        return this.f2826c;
    }
}
