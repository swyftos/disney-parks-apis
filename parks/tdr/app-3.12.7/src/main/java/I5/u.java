package I5;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: FileBackedNativeSessionFile.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class u implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f2958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2960c;

    u(String str, String str2, File file) {
        this.f2959b = str;
        this.f2960c = str2;
        this.f2958a = file;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private byte[] a() {
        byte[] bArr = new byte[8192];
        try {
            InputStream inputStreamJ = j();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    if (inputStreamJ == null) {
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                        if (inputStreamJ != null) {
                            inputStreamJ.close();
                        }
                        return null;
                    }
                    while (true) {
                        try {
                            int i10 = inputStreamJ.read(bArr);
                            if (i10 <= 0) {
                                gZIPOutputStream.finish();
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                gZIPOutputStream.close();
                                byteArrayOutputStream.close();
                                inputStreamJ.close();
                                return byteArray;
                            }
                            gZIPOutputStream.write(bArr, 0, i10);
                        } catch (Throwable th) {
                            try {
                                gZIPOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th;
                    }
                } catch (Throwable th4) {
                    byteArrayOutputStream.close();
                    throw th4;
                }
            } catch (Throwable th5) {
                if (inputStreamJ != null) {
                    try {
                        inputStreamJ.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                }
                throw th5;
            }
            if (inputStreamJ != null) {
                inputStreamJ.close();
            }
            throw th5;
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // I5.y
    public InputStream j() {
        if (this.f2958a.exists() && this.f2958a.isFile()) {
            try {
                return new FileInputStream(this.f2958a);
            } catch (FileNotFoundException unused) {
            }
        }
        return null;
    }

    @Override // I5.y
    public K5.A.d.b k() {
        byte[] bArrA = a();
        if (bArrA != null) {
            return K5.A.d.b.a().b(bArrA).c(this.f2959b).a();
        }
        return null;
    }

    @Override // I5.y
    public String l() {
        return this.f2960c;
    }
}
