package com.disney.wdpro.mstemplate.utils;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import com.disney.wdpro.mstemplate.manager.VideoTemplateContext;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001a\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007H\u0002J;\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0013H\u0002¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u0007J\u000e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u0007J\u000e\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u0007¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/mstemplate/utils/AndroidVersionExt;", "", "<init>", "()V", "getRealPathAndroid", "", "contentURI", "Landroid/net/Uri;", "getRealImagePathFromURI", "contentResolver", "Landroid/content/ContentResolver;", "getRealPathFromUri", "context", "Landroid/content/Context;", "uri", "getRealPathFromUri_AboveApi19", "getDataColumn", "selection", "selectionArgs", "", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "isExternalStorageDocument", "", "isDownloadsDocument", "isMediaDocument", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AndroidVersionExt {
    public static final AndroidVersionExt INSTANCE = new AndroidVersionExt();

    private AndroidVersionExt() {
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0044  */
    /* JADX WARN: Code duplicated, block: B:32:? A[SYNTHETIC] */
    private final String getDataColumn(Context context, Uri uri, String selection, String[] selectionArgs) throws Throwable {
        Throwable th;
        Exception exc;
        Cursor cursorQuery;
        Cursor cursor = null;
        try {
            cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, selection, selectionArgs, null);
            if (cursorQuery != null) {
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                            cursorQuery.close();
                            return string;
                        }
                    } catch (Exception e) {
                        exc = e;
                        exc.printStackTrace();
                        if (cursorQuery != null) {
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        throw th;
                    }
                    cursor.close();
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception e2) {
            exc = e2;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                throw th;
            }
            cursor.close();
            throw th;
        }
        return null;
    }

    private final String getRealImagePathFromURI(ContentResolver contentResolver, Uri contentURI) {
        Cursor cursorQuery = contentResolver.query(contentURI, null, null, null, null);
        if (cursorQuery == null) {
            return contentURI.getPath();
        }
        cursorQuery.moveToFirst();
        try {
            return cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            cursorQuery.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0141  */
    private final String getRealPathFromUri_AboveApi19(Context context, Uri uri) {
        List listEmptyList;
        Uri contentUri;
        List listEmptyList2;
        if (DocumentsContract.isDocumentUri(context, uri)) {
            if (isExternalStorageDocument(uri)) {
                String documentId = DocumentsContract.getDocumentId(uri);
                Intrinsics.checkNotNull(documentId);
                List listSplit = new Regex(":").split(documentId, 0);
                if (!listSplit.isEmpty()) {
                    ListIterator listIterator = listSplit.listIterator(listSplit.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            listEmptyList2 = CollectionsKt.emptyList();
                            break;
                        }
                        if (((String) listIterator.previous()).length() != 0) {
                            listEmptyList2 = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                } else {
                    listEmptyList2 = CollectionsKt.emptyList();
                    break;
                }
                String[] strArr = (String[]) listEmptyList2.toArray(new String[0]);
                if (StringsKt.equals("primary", strArr[0], true)) {
                    return Environment.getExternalStorageDirectory() + "/" + strArr[1];
                }
            } else {
                if (isDownloadsDocument(uri)) {
                    String documentId2 = DocumentsContract.getDocumentId(uri);
                    Uri uri2 = Uri.parse("content://downloads/public_downloads");
                    Intrinsics.checkNotNullExpressionValue(uri2, "parse(this)");
                    Intrinsics.checkNotNull(documentId2);
                    Uri uriWithAppendedId = ContentUris.withAppendedId(uri2, Long.parseLong(documentId2));
                    Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
                    return getDataColumn(context, uriWithAppendedId, null, null);
                }
                if (isMediaDocument(uri)) {
                    String documentId3 = DocumentsContract.getDocumentId(uri);
                    Intrinsics.checkNotNull(documentId3);
                    List listSplit2 = new Regex(":").split(documentId3, 0);
                    if (!listSplit2.isEmpty()) {
                        ListIterator listIterator2 = listSplit2.listIterator(listSplit2.size());
                        while (true) {
                            if (!listIterator2.hasPrevious()) {
                                listEmptyList = CollectionsKt.emptyList();
                                break;
                            }
                            if (((String) listIterator2.previous()).length() != 0) {
                                listEmptyList = CollectionsKt.take(listSplit2, listIterator2.nextIndex() + 1);
                                break;
                            }
                        }
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                        break;
                    }
                    String[] strArr2 = (String[]) listEmptyList.toArray(new String[0]);
                    String str = strArr2[0];
                    if (str == null) {
                        contentUri = MediaStore.Files.getContentUri("external");
                    } else {
                        int iHashCode = str.hashCode();
                        if (iHashCode != 93166550) {
                            if (iHashCode != 100313435) {
                                if (iHashCode == 112202875 && str.equals("video")) {
                                    contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                                } else {
                                    contentUri = MediaStore.Files.getContentUri("external");
                                }
                            } else if (str.equals("image")) {
                                contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                            } else {
                                contentUri = MediaStore.Files.getContentUri("external");
                            }
                        } else if (str.equals("audio")) {
                            contentUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                        } else {
                            contentUri = MediaStore.Files.getContentUri("external");
                        }
                    }
                    return getDataColumn(context, contentUri, "_id=?", new String[]{strArr2[1]});
                }
            }
        } else {
            if (StringsKt.equals("content", uri.getScheme(), true)) {
                return getDataColumn(context, uri, null, null);
            }
            if (StringsKt.equals("file", uri.getScheme(), true)) {
                return uri.getPath();
            }
        }
        return null;
    }

    public final String getRealPathAndroid(Uri contentURI) {
        Intrinsics.checkNotNullParameter(contentURI, "contentURI");
        ContentResolver contentResolver = VideoTemplateContext.INSTANCE.getInstance().getContext().getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
        return getRealImagePathFromURI(contentResolver, contentURI);
    }

    public final String getRealPathFromUri(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return getRealPathFromUri_AboveApi19(context, uri);
    }

    public final boolean isDownloadsDocument(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return Intrinsics.areEqual("com.android.providers.downloads.documents", uri.getAuthority());
    }

    public final boolean isExternalStorageDocument(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return Intrinsics.areEqual("com.android.externalstorage.documents", uri.getAuthority());
    }

    public final boolean isMediaDocument(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return Intrinsics.areEqual("com.android.providers.media.documents", uri.getAuthority());
    }
}
