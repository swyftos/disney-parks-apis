package com.couchbase.lite.internal.utils;

import com.couchbase.lite.CouchbaseLiteError;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.logging.Log;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class FileUtils {
    private FileUtils() {
    }

    public static void copyFile(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    public static boolean deleteContents(String str) {
        return deleteContents(str == null ? null : new File(str));
    }

    private static boolean deleteRecursive(File file) {
        if (file.exists()) {
            return deleteContents(file) && file.delete();
        }
        return true;
    }

    public static boolean eraseFileOrDir(String str) {
        Preconditions.assertNotNull(str, "file or directory");
        return eraseFileOrDir(new File(str));
    }

    public static File getCurrentDirectory() {
        try {
            return new File(C4Constants.LogDomain.DEFAULT).getCanonicalFile();
        } catch (IOException e) {
            throw new CouchbaseLiteError("Can't open current directory", e);
        }
    }

    public static boolean setPermissionRecursive(File file, boolean z, boolean z2) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                setPermissionRecursive(file2, z, z2);
            }
        }
        return file.setReadable(z) && file.setWritable(z2);
    }

    public static File verifyDir(String str) {
        return verifyDir(new File((String) Preconditions.assertNotNull(str, "directory path")));
    }

    @SuppressFBWarnings({"RV_RETURN_VALUE_IGNORED_BAD_PRACTICE"})
    public static boolean deleteContents(File file) {
        boolean z = true;
        if (file != null && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return true;
            }
            for (File file2 : fileArrListFiles) {
                if (!deleteRecursive(file2)) {
                    Log.i(LogDomain.DATABASE, "Failed deleting file: " + file2);
                    z = false;
                }
            }
        }
        return z;
    }

    public static File verifyDir(File file) {
        try {
            file = ((File) Preconditions.assertNotNull(file, "directory")).getCanonicalFile();
            if (!file.exists() || !file.isDirectory()) {
                if (!file.mkdirs()) {
                    e = null;
                    throw new CouchbaseLiteError("Cannot create or access directory at " + file, e);
                }
            }
            return file;
        } catch (IOException e) {
            e = e;
        }
    }

    public static boolean eraseFileOrDir(File file) {
        Preconditions.assertNotNull(file, "file or directory");
        return deleteRecursive(file);
    }
}
