package p108w;

import E.c;
import G.B;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import androidx.camera.core.ImageCaptureException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;
import java.util.UUID;
import p098u.G;
import p117y.f;

/* JADX INFO: compiled from: JpegBytes2Disk.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class A implements G.A<a, G.h> {

    /* JADX INFO: compiled from: JpegBytes2Disk.java */
    static abstract class a {
        a() {
        }

        static a c(B<byte[]> b5, G.g gVar) {
            return new C1408d(b5, gVar);
        }

        abstract G.g a();

        abstract B<byte[]> b();
    }

    A() {
    }

    private static Uri b(File file, File file2) throws ImageCaptureException {
        if (file2.exists()) {
            file2.delete();
        }
        if (file.renameTo(file2)) {
            return Uri.fromFile(file2);
        }
        throw new ImageCaptureException(1, "Failed to overwrite the file: " + file2.getAbsolutePath(), null);
    }

    private static Uri c(File file, G.g gVar) throws Throwable {
        ContentResolver contentResolverA = gVar.a();
        Objects.requireNonNull(contentResolverA);
        ContentValues contentValues = gVar.b() != null ? new ContentValues(gVar.b()) : new ContentValues();
        l(contentValues, 1);
        Uri uri = null;
        try {
            try {
                Uri uriInsert = contentResolverA.insert(gVar.f(), contentValues);
                try {
                    try {
                        if (uriInsert == null) {
                            throw new ImageCaptureException(1, "Failed to insert a MediaStore URI.", null);
                        }
                        e(file, uriInsert, contentResolverA);
                        n(uriInsert, contentResolverA, 0);
                        return uriInsert;
                    } catch (Throwable th) {
                        th = th;
                        uri = uriInsert;
                        if (uri != null) {
                            n(uri, contentResolverA, 0);
                        }
                        throw th;
                    }
                } catch (IOException | SecurityException e5) {
                    e = e5;
                    uri = uriInsert;
                    throw new ImageCaptureException(1, "Failed to write to MediaStore URI: " + uri, e);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException | SecurityException e6) {
            e = e6;
        }
    }

    private static void d(File file, OutputStream outputStream) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i5 = fileInputStream.read(bArr);
                if (i5 <= 0) {
                    fileInputStream.close();
                    return;
                }
                outputStream.write(bArr, 0, i5);
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static void e(File file, Uri uri, ContentResolver contentResolver) throws IOException {
        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri);
        try {
            if (outputStreamOpenOutputStream != null) {
                d(file, outputStreamOpenOutputStream);
                outputStreamOpenOutputStream.close();
            } else {
                throw new FileNotFoundException(uri + " cannot be resolved.");
            }
        } catch (Throwable th) {
            if (outputStreamOpenOutputStream != null) {
                try {
                    outputStreamOpenOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private static File f(G.g gVar) throws ImageCaptureException {
        try {
            File fileC = gVar.c();
            if (fileC == null) {
                return File.createTempFile("CameraX", ".tmp");
            }
            return new File(fileC.getParent(), "CameraX" + UUID.randomUUID().toString() + g(fileC));
        } catch (IOException e5) {
            throw new ImageCaptureException(1, "Failed to create temp file.", e5);
        }
    }

    private static String g(File file) {
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf >= 0 ? name.substring(iLastIndexOf) : "";
    }

    private static boolean h(G.g gVar) {
        return gVar.c() != null;
    }

    private static boolean i(G.g gVar) {
        return (gVar.f() == null || gVar.a() == null || gVar.b() == null) ? false : true;
    }

    private static boolean j(G.g gVar) {
        return gVar.e() != null;
    }

    static Uri k(File file, G.g gVar) throws ImageCaptureException {
        Uri uriB = null;
        try {
            try {
                if (i(gVar)) {
                    uriB = c(file, gVar);
                } else if (j(gVar)) {
                    OutputStream outputStreamE = gVar.e();
                    Objects.requireNonNull(outputStreamE);
                    d(file, outputStreamE);
                } else if (h(gVar)) {
                    File fileC = gVar.c();
                    Objects.requireNonNull(fileC);
                    uriB = b(file, fileC);
                }
                file.delete();
                return uriB;
            } catch (IOException unused) {
                throw new ImageCaptureException(1, "Failed to write to OutputStream.", null);
            }
        } catch (Throwable th) {
            file.delete();
            throw th;
        }
    }

    private static void l(ContentValues contentValues, int i5) {
        contentValues.put("is_pending", Integer.valueOf(i5));
    }

    private static void m(File file, f fVar, G.g gVar, int i5) throws ImageCaptureException {
        try {
            f fVarE = f.e(file);
            fVar.d(fVarE);
            if (fVarE.n() == 0 && i5 != 0) {
                fVarE.u(i5);
            }
            gVar.d();
            throw null;
        } catch (IOException e5) {
            throw new ImageCaptureException(1, "Failed to update Exif data", e5);
        }
    }

    private static void n(Uri uri, ContentResolver contentResolver, int i5) {
        ContentValues contentValues = new ContentValues();
        l(contentValues, i5);
        contentResolver.update(uri, contentValues, null, null);
    }

    private static void o(File file, byte[] bArr) throws ImageCaptureException {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(bArr, 0, new c().b(bArr));
                fileOutputStream.close();
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e5) {
            throw new ImageCaptureException(1, "Failed to write to temp file", e5);
        }
    }

    @Override // G.A
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public G.h apply(a aVar) throws ImageCaptureException {
        B<byte[]> b5 = aVar.b();
        G.g gVarA = aVar.a();
        File fileF = f(gVarA);
        o(fileF, b5.c());
        f fVarD = b5.d();
        Objects.requireNonNull(fVarD);
        m(fileF, fVarD, gVarA, b5.f());
        return new G.h(k(fileF, gVarA));
    }
}
