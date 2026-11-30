package com.vuforia.engine.app;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public class VuforiaContentProvider extends ContentProvider {
    private static final int RECORDING_ID = 1;
    private static final String TAG = "VuforiaContentProvider";
    private File mBaseDir;
    private final UriMatcher mUriMatcher = new UriMatcher(-1);

    private File getFileForUri(Uri uri) {
        String encodedPath = uri.getEncodedPath();
        File file = new File(this.mBaseDir, Uri.decode(encodedPath.substring(encodedPath.lastIndexOf(47) + 1)));
        try {
            return file.getCanonicalFile();
        } catch (IOException unused) {
            throw new IllegalArgumentException("Failed to resolve canonical path for " + file);
        }
    }

    public static Uri getUriForFile(Context context, File file) {
        return Uri.parse(String.format("content://%s/recordings", context.getPackageName() + ".vuforia.share") + "/" + file.getName());
    }

    private static String[] resolveRecordingsProjection(String[] strArr) {
        return strArr != null ? strArr : VuforiaRecordingContract.PROJECTION_ALL;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        throw new UnsupportedOperationException("no external delete");
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(uri.toString()));
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("no external inserts");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        if (context == null) {
            return false;
        }
        String str = context.getPackageName() + ".vuforia.share";
        this.mBaseDir = new File(context.getExternalFilesDir(null), "Recordings");
        this.mUriMatcher.addURI(str, "recordings/*", 1);
        return true;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) throws FileNotFoundException {
        return ParcelFileDescriptor.open(getFileForUri(uri), ParcelFileDescriptor.parseMode(str));
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (this.mUriMatcher.match(uri) != 1) {
            return null;
        }
        MatrixCursor matrixCursor = new MatrixCursor(resolveRecordingsProjection(strArr));
        File fileForUri = getFileForUri(uri);
        MatrixCursor.RowBuilder rowBuilderNewRow = matrixCursor.newRow();
        rowBuilderNewRow.add(VuforiaRecordingContract.Columns.DISPLAY_NAME, fileForUri.getName());
        rowBuilderNewRow.add(VuforiaRecordingContract.Columns.SIZE, Long.valueOf(fileForUri.length()));
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("no external updates");
    }
}
