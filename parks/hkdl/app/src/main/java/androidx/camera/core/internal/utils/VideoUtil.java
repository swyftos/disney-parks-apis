package androidx.camera.core.internal.utils;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import androidx.camera.core.Logger;
import t4.j;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class VideoUtil {
    private static final String TAG = "VideoUtil";

    private VideoUtil() {
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    public static String getAbsolutePathFromUri(ContentResolver contentResolver, Uri uri) throws Throwable {
        Throwable th;
        Uri uri2;
        RuntimeException runtimeException;
        Cursor cursorQuery = null;
        try {
            try {
                uri2 = uri;
                try {
                    cursorQuery = contentResolver.query(uri2, new String[]{"_data"}, null, null, null);
                    Cursor cursor = (Cursor) j.j(cursorQuery);
                    try {
                        int columnIndexOrThrow = cursor.getColumnIndexOrThrow("_data");
                        cursor.moveToFirst();
                        String string = cursor.getString(columnIndexOrThrow);
                        cursor.close();
                        return string;
                    } catch (RuntimeException e7) {
                        runtimeException = e7;
                        cursorQuery = cursor;
                        Logger.e(TAG, String.format("Failed in getting absolute path for Uri %s with Exception %s", uri2.toString(), runtimeException.toString()));
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return "";
                    } catch (Throwable th2) {
                        th = th2;
                        cursorQuery = cursor;
                        if (cursorQuery == null) {
                            throw th;
                        }
                        cursorQuery.close();
                        throw th;
                    }
                } catch (RuntimeException e8) {
                    e = e8;
                    runtimeException = e;
                    Logger.e(TAG, String.format("Failed in getting absolute path for Uri %s with Exception %s", uri2.toString(), runtimeException.toString()));
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return "";
                }
            } catch (RuntimeException e9) {
                e = e9;
                uri2 = uri;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
