package com.adobe.marketing.mobile.campaign;

import android.database.sqlite.SQLiteDatabase;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.StringUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FileUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0007J\u001a\u0010\n\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\bH\u0007J\u001a\u0010\u000e\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u0006H\u0007J\"\u0010\u0011\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/adobe/marketing/mobile/campaign/FileUtils;", "", "()V", "MAX_BUFFER_SIZE", "", "TAG", "", "deleteDatabaseFromCacheDir", "", "fileName", "deleteFile", "fileToDelete", "Ljava/io/File;", "recursive", "extractFromZip", "zipFile", "outputDirectoryPath", "readInputStreamIntoFile", "file", "inputStream", "Ljava/io/InputStream;", "append", "campaign_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class FileUtils {
    public static final FileUtils INSTANCE = new FileUtils();
    private static final int MAX_BUFFER_SIZE = 4096;
    private static final String TAG = "FileUtils";

    private FileUtils() {
    }

    @JvmStatic
    public static final boolean deleteDatabaseFromCacheDir(String fileName) {
        try {
            File applicationCacheDir = ServiceProvider.getInstance().getDeviceInfoService().getApplicationCacheDir();
            if (applicationCacheDir != null && !StringUtils.isNullOrEmpty(fileName)) {
                return SQLiteDatabase.deleteDatabase(new File(applicationCacheDir, fileName));
            }
            return false;
        } catch (Exception e) {
            Log.debug("Campaign", "FileUtils", "Failed to delete (%s) in cache folder, exception occurred: (%s)", fileName, e.getLocalizedMessage());
            return false;
        }
    }

    @JvmStatic
    public static final boolean readInputStreamIntoFile(File file, InputStream inputStream, boolean append) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file, append);
            try {
                ByteStreamsKt.copyTo(inputStream, fileOutputStream, MAX_BUFFER_SIZE);
                CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                return true;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            Log.debug("Campaign", "FileUtils", "Unexpected exception while attempting to write to file: " + (file != null ? file.getPath() : null) + " (" + e + ')', new Object[0]);
            return false;
        }
    }

    @JvmStatic
    public static final boolean extractFromZip(File zipFile, String outputDirectoryPath) {
        Intrinsics.checkNotNullParameter(outputDirectoryPath, "outputDirectoryPath");
        if (zipFile == null) {
            return false;
        }
        File file = new File(outputDirectoryPath);
        if (!file.exists() && !file.mkdir()) {
            Log.debug("Campaign", "FileUtils", "Could not create the output directory " + outputDirectoryPath, new Object[0]);
            return false;
        }
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(zipFile));
            try {
                ZipInputStream zipInputStream2 = zipInputStream;
                ZipEntry nextEntry = zipInputStream2.getNextEntry();
                String canonicalPath = file.getCanonicalPath();
                if (nextEntry == null) {
                    Log.debug("Campaign", "FileUtils", "Zip file was invalid", new Object[0]);
                    CloseableKt.closeFinally(zipInputStream, (Throwable) null);
                    return false;
                }
                boolean inputStreamIntoFile = true;
                boolean z = true;
                while (nextEntry != null && inputStreamIntoFile) {
                    File file2 = new File(outputDirectoryPath + File.separator + nextEntry.getName());
                    String canonicalPath2 = file2.getCanonicalPath();
                    Intrinsics.checkNotNullExpressionValue(canonicalPath2, "newZipEntryFile.canonicalPath");
                    Intrinsics.checkNotNullExpressionValue(canonicalPath, "outputFolderCanonicalPath");
                    if (!StringsKt.startsWith$default(canonicalPath2, canonicalPath, false, 2, (Object) null)) {
                        Log.debug("Campaign", "FileUtils", "The zip file contained an invalid path. Verify that your zip file is formatted correctly and has not been tampered with.", new Object[0]);
                        CloseableKt.closeFinally(zipInputStream, (Throwable) null);
                        return false;
                    }
                    if (nextEntry.isDirectory()) {
                        inputStreamIntoFile = file2.exists() || file2.mkdirs();
                    } else {
                        File parentFile = file2.getParentFile();
                        if (parentFile != null && (parentFile.exists() || parentFile.mkdirs())) {
                            inputStreamIntoFile = readInputStreamIntoFile(file2, zipInputStream2, false);
                        } else {
                            Log.debug("Campaign", "FileUtils", "Could not extract the file " + file2.getAbsolutePath(), new Object[0]);
                            CloseableKt.closeFinally(zipInputStream, (Throwable) null);
                            return false;
                        }
                    }
                    z = z && inputStreamIntoFile;
                    zipInputStream2.closeEntry();
                    nextEntry = zipInputStream2.getNextEntry();
                }
                zipInputStream2.closeEntry();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(zipInputStream, (Throwable) null);
                return z;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(zipInputStream, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            Log.debug("Campaign", "FileUtils", "Extraction failed - " + e, new Object[0]);
            return false;
        }
    }

    @JvmStatic
    public static final boolean deleteFile(File fileToDelete, boolean recursive) throws SecurityException {
        if (fileToDelete == null) {
            return false;
        }
        return recursive ? FilesKt.deleteRecursively(fileToDelete) : fileToDelete.delete();
    }
}
