package l5;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.p000activity.l0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class b {
    public static boolean a(Context context, Uri uri) {
        if (context.checkCallingOrSelfUriPermission(uri, 2) != 0) {
            return false;
        }
        String strE = e(context, uri);
        int iF = f(context, uri, "flags", 0);
        if (TextUtils.isEmpty(strE)) {
            return false;
        }
        if ((iF & 4) != 0) {
            return true;
        }
        if (!"vnd.android.document/directory".equals(strE) || (iF & 8) == 0) {
            return (TextUtils.isEmpty(strE) || (iF & 2) == 0) ? false : true;
        }
        return true;
    }

    private static void b(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                l0.a(autoCloseable);
            } catch (RuntimeException e6) {
                throw e6;
            } catch (Exception unused) {
            }
        }
    }

    public static boolean c(Context context, Uri uri) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = context.getContentResolver().query(uri, new String[]{"document_id"}, null, null, null);
            return cursorQuery.getCount() > 0;
        } catch (Exception e6) {
            e6.toString();
            return false;
        } finally {
            b(cursorQuery);
        }
    }

    public static String d(Context context, Uri uri) {
        return h(context, uri, "_display_name", null);
    }

    private static String e(Context context, Uri uri) {
        return h(context, uri, "mime_type", null);
    }

    private static int f(Context context, Uri uri, String str, int i6) {
        return (int) g(context, uri, str, i6);
    }

    private static long g(Context context, Uri uri, String str, long j6) {
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, new String[]{str}, null, null, null);
            return (!cursorQuery.moveToFirst() || cursorQuery.isNull(0)) ? j6 : cursorQuery.getLong(0);
        } catch (Exception e6) {
            e6.toString();
            return j6;
        } finally {
            b(cursorQuery);
        }
    }

    private static String h(Context context, Uri uri, String str, String str2) {
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, new String[]{str}, null, null, null);
            return (!cursorQuery.moveToFirst() || cursorQuery.isNull(0)) ? str2 : cursorQuery.getString(0);
        } catch (Exception e6) {
            e6.toString();
            return str2;
        } finally {
            b(cursorQuery);
        }
    }
}
