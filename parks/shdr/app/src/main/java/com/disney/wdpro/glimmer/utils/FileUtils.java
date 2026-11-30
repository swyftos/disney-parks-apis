package com.disney.wdpro.glimmer.utils;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import com.disney.wdpro.facialpass.FacialPassConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FileUtils {
    public static final FileUtils INSTANCE = new FileUtils();

    private FileUtils() {
    }

    private final String handleContentUri(Uri uri, Context context) {
        return Intrinsics.areEqual("com.google.android.apps.photos.content", uri.getAuthority()) ? uri.getLastPathSegment() : queryRealPath(uri, null, null, context);
    }

    private final String handleDocumentUri(Uri uri, Context context) {
        String documentId = DocumentsContract.getDocumentId(uri);
        Intrinsics.checkNotNull(documentId);
        String[] strArr = (String[]) StringsKt.split$default((CharSequence) documentId, new String[]{":"}, false, 0, 6, (Object) null).toArray(new String[0]);
        String authority = uri.getAuthority();
        if (authority != null) {
            int iHashCode = authority.hashCode();
            if (iHashCode != 100313435) {
                if (iHashCode == 320699453 && authority.equals("com.android.providers.downloads.documents")) {
                    Uri uriWithAppendedId = ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.parseLong(documentId));
                    Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
                    return queryRealPath(uriWithAppendedId, null, null, context);
                }
            } else if (authority.equals("image")) {
                Uri uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                Intrinsics.checkNotNull(uri2);
                return queryRealPath(uri2, "_id=?", new String[]{strArr[1]}, context);
            }
        }
        return null;
    }

    private final String queryRealPath(Uri uri, String str, String[] strArr, Context context) {
        String string;
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, null, str, strArr, null);
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor cursor2 = cursor;
                    if (cursor2.moveToFirst()) {
                        string = cursor2.getString(cursor2.getColumnIndexOrThrow("_data"));
                        if (string == null || string.length() == 0) {
                            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                            File file = new File(context.getCacheDir(), System.currentTimeMillis() + FacialPassConstants.PICTURE_FORMAT);
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            if (inputStreamOpenInputStream != null) {
                                try {
                                    ByteStreamsKt.copyTo$default(inputStreamOpenInputStream, fileOutputStream, 0, 2, null);
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        CloseableKt.closeFinally(fileOutputStream, th);
                                        throw th2;
                                    }
                                }
                            }
                            CloseableKt.closeFinally(fileOutputStream, null);
                            string = file.getAbsolutePath();
                        }
                    } else {
                        string = null;
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor, null);
                    return string;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(cursor, th3);
                        throw th4;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final String getRealPathFromUri(Uri uri, Context context) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(context, "context");
        if (DocumentsContract.isDocumentUri(context, uri)) {
            return handleDocumentUri(uri, context);
        }
        if (StringsKt.equals("content", uri.getScheme(), true)) {
            return handleContentUri(uri, context);
        }
        if (StringsKt.equals("file", uri.getScheme(), true)) {
            return uri.getPath();
        }
        return null;
    }
}
