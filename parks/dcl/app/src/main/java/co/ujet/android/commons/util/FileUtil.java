package co.ujet.android.commons.util;

import android.graphics.Bitmap;
import co.ujet.android.modulemanager.entrypoints.log.Logger;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;
import org.jivesoftware.smackx.jingle_filetransfer.element.JingleFileTransferChild;

/* JADX INFO: compiled from: FileUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\nJ\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0011H\u0007J\u001c\u0010\u0015\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\nH\u0007J\u0012\u0010\u0017\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J&\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001a\u001a\u00020\u001bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lco/ujet/android/commons/util/FileUtil;", "", "()V", "BYTES_FILE_SIZE", "", "copyInputStreamToFile", "", "in", "Ljava/io/InputStream;", JingleFileTransferChild.ELEMENT, "Ljava/io/File;", "exists", "", "filename", "", "formatFileSize", "getFileSize", "", "getFileSizeInMB", "", "fileSize", "isFileInDir", "dir", "removeFile", "saveTempImage", "outputDir", "bitmap", "Landroid/graphics/Bitmap;", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFileUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileUtil.kt\nco/ujet/android/commons/util/FileUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n1#2:116\n*E\n"})
public final class FileUtil {
    private static final int BYTES_FILE_SIZE = 1024;
    public static final FileUtil INSTANCE = new FileUtil();

    private FileUtil() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    @JvmStatic
    public static final String saveTempImage(File outputDir, String filename, Bitmap bitmap) {
        FileOutputStream fileOutputStream;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ?? r2 = 0;
        try {
            try {
                File fileCreateTempFile = File.createTempFile(filename, ".jpg", outputDir);
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 85, fileOutputStream);
                    fileOutputStream.flush();
                    String absolutePath = fileCreateTempFile.getAbsolutePath();
                    IOUtil.closeQuietly(fileOutputStream);
                    return absolutePath;
                } catch (IOException e) {
                    e = e;
                    Logger.INSTANCE.w(e, "Failed to save a temp image file", new Object[0]);
                    IOUtil.closeQuietly(fileOutputStream);
                    return null;
                } catch (IllegalStateException e2) {
                    e = e2;
                    Logger.INSTANCE.w(e, "Failed to save a temp image file", new Object[0]);
                    IOUtil.closeQuietly(fileOutputStream);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                r2 = filename;
                IOUtil.closeQuietly(r2);
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            fileOutputStream = null;
        } catch (IllegalStateException e4) {
            e = e4;
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            IOUtil.closeQuietly(r2);
            throw th;
        }
    }

    @JvmStatic
    public static final void copyInputStreamToFile(InputStream in, File file) throws IOException {
        Intrinsics.checkNotNullParameter(in, "in");
        Intrinsics.checkNotNullParameter(file, "file");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = in.read(bArr);
                if (i > 0) {
                    fileOutputStream.write(bArr, 0, i);
                } else {
                    fileOutputStream.close();
                    in.close();
                    return;
                }
            }
        } catch (IOException e) {
            if (!file.delete()) {
                Logger.INSTANCE.d("Failed to delete %s", file.getAbsolutePath());
            }
            throw e;
        }
    }

    @JvmStatic
    public static final boolean removeFile(String filename) {
        if (filename == null) {
            return false;
        }
        File file = new File(filename);
        if (!file.isFile()) {
            return false;
        }
        Logger.INSTANCE.d("Delete file %s", file.getAbsolutePath());
        return file.delete();
    }

    @JvmStatic
    public static final long getFileSize(String filename) {
        if (filename == null) {
            return -1L;
        }
        File file = new File(filename);
        if (!file.isFile()) {
            return -1L;
        }
        Logger.INSTANCE.d("delete [%s]", file.getAbsolutePath());
        return file.length();
    }

    @JvmStatic
    public static final boolean exists(String filename) {
        return filename != null && new File(filename).isFile();
    }

    @JvmStatic
    public static final boolean isFileInDir(String filename, File dir) {
        if (filename != null && dir != null) {
            File file = new File(filename);
            if (dir.isDirectory() && file.exists() && file.isFile()) {
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
                String absolutePath2 = dir.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath2, "dir.absolutePath");
                if (StringsKt.startsWith$default(absolutePath, absolutePath2, false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @JvmStatic
    public static final double getFileSizeInMB(long fileSize) {
        return Math.round((fileSize / ((double) DurationKt.NANOS_IN_MILLIS)) * 10.0d) / 10.0d;
    }

    public final String formatFileSize(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        double length = file.length();
        double d = 1024;
        double d2 = length / d;
        double d3 = d2 / d;
        DecimalFormat decimalFormat = new DecimalFormat("#.#");
        if (d3 >= 1.0d) {
            return decimalFormat.format(d3) + " MB";
        }
        if (d2 >= 1.0d) {
            return decimalFormat.format(d2) + " KB";
        }
        return length + " Bytes";
    }
}
