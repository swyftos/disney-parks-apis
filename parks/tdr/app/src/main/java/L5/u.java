package L5;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: FileBackedNativeSessionFile.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class u implements y {
    private final File a;
    private final String b;
    private final String c;

    u(String str, String str2, File file) {
        this.b = str;
        this.c = str2;
        this.a = file;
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
                            int i = inputStreamJ.read(bArr);
                            if (i <= 0) {
                                gZIPOutputStream.finish();
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                gZIPOutputStream.close();
                                byteArrayOutputStream.close();
                                inputStreamJ.close();
                                return byteArray;
                            }
                            gZIPOutputStream.write(bArr, 0, i);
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

    @Override // L5.y
    public InputStream j() {
        if (this.a.exists() && this.a.isFile()) {
            try {
                return new FileInputStream(this.a);
            } catch (FileNotFoundException unused) {
            }
        }
        return null;
    }

    @Override // L5.y
    public N5.A.d.b k() {
        byte[] bArrA = a();
        if (bArrA != null) {
            return N5.A.d.b.a().b(bArrA).c(this.b).a();
        }
        return null;
    }

    @Override // L5.y
    public String l() {
        return this.c;
    }
}
