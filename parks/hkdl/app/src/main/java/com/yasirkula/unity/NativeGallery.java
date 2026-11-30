package com.yasirkula.unity;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.RemoteAction;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import io.flutter.Build;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public class NativeGallery {
    public static final int MEDIA_TYPE_AUDIO = 4;
    public static final int MEDIA_TYPE_IMAGE = 1;
    public static final int MEDIA_TYPE_VIDEO = 2;
    public static boolean mediaSaveOmitDCIM = false;
    public static boolean overwriteExistingMedia = false;

    public static boolean CanSelectMultipleMedia() {
        return true;
    }

    public static boolean CanSelectMultipleMediaTypes() {
        return true;
    }

    @TargetApi(Build.API_LEVELS.API_23)
    public static int CheckPermission(Context context, boolean z, int i) {
        int i2 = android.os.Build.VERSION.SDK_INT;
        if (!z) {
            return 1;
        }
        if (i2 < 33 || context.getApplicationInfo().targetSdkVersion < 33) {
            if (context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                return 0;
            }
        } else {
            if ((i & 1) == 1 && context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0) {
                return 0;
            }
            if ((i & 2) == 2 && context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                return 0;
            }
            if ((i & 4) == 4 && context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                return 0;
            }
        }
        return 1;
    }

    public static String GetImageProperties(Context context, String str) {
        return NativeGalleryUtils.GetImageProperties(context, str);
    }

    public static String GetMimeTypeFromExtension(String str) {
        String mimeTypeFromExtension;
        return (str == null || str.length() == 0 || (mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(str.toLowerCase(Locale.ENGLISH))) == null) ? "" : mimeTypeFromExtension;
    }

    @TargetApi(17)
    public static String GetVideoProperties(Context context, String str) {
        return NativeGalleryUtils.GetVideoProperties(context, str);
    }

    @TargetApi(Build.API_LEVELS.API_29)
    public static String GetVideoThumbnail(Context context, String str, String str2, boolean z, int i, double d) {
        return NativeGalleryUtils.GetVideoThumbnail(context, str, str2, z, i, d);
    }

    public static String LoadImageAtPath(Context context, String str, String str2, int i) {
        return NativeGalleryUtils.LoadImageAtPath(context, str, str2, i);
    }

    public static void MediaDeleteFile(Context context, String str, int i) {
        if (i == 1) {
            context.getContentResolver().delete(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "_data=?", new String[]{str});
        } else if (i == 2) {
            context.getContentResolver().delete(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, "_data=?", new String[]{str});
        } else {
            context.getContentResolver().delete(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, "_data=?", new String[]{str});
        }
    }

    public static void OpenSettings(Context context) {
        Uri uriFromParts = Uri.fromParts("package", context.getPackageName(), null);
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(uriFromParts);
        context.startActivity(intent);
    }

    public static void PickMedia(Context context, NativeGalleryMediaReceiver nativeGalleryMediaReceiver, int i, boolean z, String str, String str2, String str3) {
        if (CheckPermission(context, true, i) != 1) {
            if (z) {
                nativeGalleryMediaReceiver.OnMultipleMediaReceived("");
                return;
            } else {
                nativeGalleryMediaReceiver.OnMediaReceived("");
                return;
            }
        }
        Bundle bundle = new Bundle();
        bundle.putInt(NativeGalleryMediaPickerFragment.MEDIA_TYPE_ID, i);
        bundle.putBoolean(NativeGalleryMediaPickerFragment.SELECT_MULTIPLE_ID, z);
        bundle.putString(NativeGalleryMediaPickerFragment.SAVE_PATH_ID, str);
        bundle.putString(NativeGalleryMediaPickerFragment.MIME_ID, str2);
        bundle.putString(NativeGalleryMediaPickerFragment.TITLE_ID, str3);
        NativeGalleryMediaPickerFragment nativeGalleryMediaPickerFragment = new NativeGalleryMediaPickerFragment(nativeGalleryMediaReceiver);
        nativeGalleryMediaPickerFragment.setArguments(bundle);
        ((Activity) context).getFragmentManager().beginTransaction().add(0, nativeGalleryMediaPickerFragment).commit();
    }

    public static void RequestPermission(Context context, NativeGalleryPermissionReceiver nativeGalleryPermissionReceiver, boolean z, int i, int i2) {
        if (CheckPermission(context, z, i) == 1) {
            nativeGalleryPermissionReceiver.OnPermissionResult(1);
            return;
        }
        if (i2 == 0) {
            nativeGalleryPermissionReceiver.OnPermissionResult(0);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(NativeGalleryPermissionFragment.READ_PERMISSION_ONLY, z);
        bundle.putInt(NativeGalleryPermissionFragment.MEDIA_TYPE_ID, i);
        NativeGalleryPermissionFragment nativeGalleryPermissionFragment = new NativeGalleryPermissionFragment(nativeGalleryPermissionReceiver);
        nativeGalleryPermissionFragment.setArguments(bundle);
        ((Activity) context).getFragmentManager().beginTransaction().add(0, nativeGalleryPermissionFragment).commit();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:107:0x0217 A[Catch: Exception -> 0x025b, IllegalStateException -> 0x025d, TRY_LEAVE, TryCatch #11 {IllegalStateException -> 0x025d, Exception -> 0x025b, blocks: (B:105:0x0209, B:107:0x0217, B:112:0x024e, B:114:0x0254, B:121:0x0261, B:111:0x024b, B:108:0x023c), top: B:167:0x0209, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0254 A[Catch: Exception -> 0x025b, IllegalStateException -> 0x025d, TryCatch #11 {IllegalStateException -> 0x025d, Exception -> 0x025b, blocks: (B:105:0x0209, B:107:0x0217, B:112:0x024e, B:114:0x0254, B:121:0x0261, B:111:0x024b, B:108:0x023c), top: B:167:0x0209, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0261 A[Catch: Exception -> 0x025b, IllegalStateException -> 0x025d, TRY_LEAVE, TryCatch #11 {IllegalStateException -> 0x025d, Exception -> 0x025b, blocks: (B:105:0x0209, B:107:0x0217, B:112:0x024e, B:114:0x0254, B:121:0x0261, B:111:0x024b, B:108:0x023c), top: B:167:0x0209, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x02d3 A[LOOP:0: B:51:0x0101->B:147:0x02d3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:167:0x0209 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x02e3 A[EDGE_INSN: B:169:0x02e3->B:151:0x02e3 BREAK  A[LOOP:0: B:51:0x0101->B:147:0x02d3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:89:0x01dd A[PHI: r3 r7 r8 r11 r28
  0x01dd: PHI (r3v6 android.net.Uri) = (r3v4 android.net.Uri), (r3v10 android.net.Uri) binds: [B:99:0x01f9, B:88:0x01db] A[DONT_GENERATE, DONT_INLINE]
  0x01dd: PHI (r7v9 android.database.Cursor) = (r7v7 android.database.Cursor), (r7v11 android.database.Cursor) binds: [B:99:0x01f9, B:88:0x01db] A[DONT_GENERATE, DONT_INLINE]
  0x01dd: PHI (r8v9 android.net.Uri) = (r8v7 android.net.Uri), (r8v5 android.net.Uri) binds: [B:99:0x01f9, B:88:0x01db] A[DONT_GENERATE, DONT_INLINE]
  0x01dd: PHI (r11v10 java.lang.String) = (r11v8 java.lang.String), (r11v15 java.lang.String) binds: [B:99:0x01f9, B:88:0x01db] A[DONT_GENERATE, DONT_INLINE]
  0x01dd: PHI (r28v5 java.lang.String) = (r28v3 java.lang.String), (r28v10 java.lang.String) binds: [B:99:0x01f9, B:88:0x01db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Instruction removed from duplicated block: B:107:0x0217, please report this as an issue */
    public static String SaveMedia(Context context, int i, String str, String str2) throws Throwable {
        StringBuilder sb;
        Cursor cursor;
        Uri uriWithAppendedId;
        Cursor cursorQuery;
        Uri uriInsert;
        Uri uriInsert2;
        String strGetPathFromURI;
        String str3 = "_id";
        File file = new File(str);
        if (!file.exists()) {
            LogInstrumentation.e("Unity", "Original media file is missing or inaccessible!");
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(47);
        int iLastIndexOf2 = str.lastIndexOf(46);
        String strSubstring = iLastIndexOf >= 0 ? str.substring(iLastIndexOf + 1) : str;
        String strSubstring2 = iLastIndexOf2 >= 0 ? str.substring(iLastIndexOf2 + 1) : "";
        String mimeTypeFromExtension = strSubstring2.length() > 0 ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(strSubstring2.toLowerCase(Locale.ENGLISH)) : null;
        ContentValues contentValues = new ContentValues();
        contentValues.put("title", strSubstring);
        contentValues.put("_display_name", strSubstring);
        contentValues.put("date_added", Long.valueOf(System.currentTimeMillis() / 1000));
        if (mimeTypeFromExtension != null && mimeTypeFromExtension.length() > 0) {
            contentValues.put("mime_type", mimeTypeFromExtension);
        }
        if (i == 1) {
            int iGetImageOrientation = NativeGalleryUtils.GetImageOrientation(context, str);
            if (iGetImageOrientation == 3) {
                contentValues.put("orientation", (Integer) 180);
            } else if (iGetImageOrientation == 5 || iGetImageOrientation == 6) {
                contentValues.put("orientation", (Integer) 90);
            } else if (iGetImageOrientation == 7 || iGetImageOrientation == 8) {
                contentValues.put("orientation", (Integer) 270);
            }
        }
        Uri uri = i == 1 ? MediaStore.Images.Media.EXTERNAL_CONTENT_URI : i == 2 ? MediaStore.Video.Media.EXTERNAL_CONTENT_URI : MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        if (mediaSaveOmitDCIM) {
            sb = new StringBuilder();
        } else {
            sb = new StringBuilder();
            sb.append("DCIM/");
        }
        sb.append(str2);
        sb.append(Constants.SEPARATOR);
        String str4 = "relative_path";
        contentValues.put("relative_path", sb.toString());
        contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        int i2 = 0;
        for (int i3 = 2; i2 < i3; i3 = 2) {
            contentValues.put("is_pending", Boolean.TRUE);
            if (i2 == 1) {
                String str5 = ((strSubstring2.length() <= 0 || strSubstring.length() <= strSubstring2.length()) ? strSubstring : strSubstring.substring(0, (strSubstring.length() - strSubstring2.length()) - 1)) + " " + new SimpleDateFormat("yyyy-MM-dd'T'HH.mm.ss").format(new Date());
                if (strSubstring2.length() > 0) {
                    str5 = str5 + "." + strSubstring2;
                }
                contentValues.put("title", str5);
                contentValues.put("_display_name", str5);
            }
            if (overwriteExistingMedia) {
                try {
                    try {
                        Uri uri2 = uri;
                        try {
                            cursorQuery = context.getContentResolver().query(uri2, new String[]{str3}, "relative_path=? AND _display_name=?", new String[]{contentValues.getAsString(str4), contentValues.getAsString("_display_name")}, null);
                            if (cursorQuery != null) {
                                try {
                                    try {
                                        if (cursorQuery.moveToFirst()) {
                                            str4 = str4;
                                            str3 = str3;
                                            try {
                                                uriWithAppendedId = ContentUris.withAppendedId(uri, cursorQuery.getLong(cursorQuery.getColumnIndex(str3)));
                                                try {
                                                    LogInstrumentation.d("Unity", "Overwriting existing media");
                                                } catch (Exception e) {
                                                    e = e;
                                                    LogInstrumentation.e("Unity", "Couldn't overwrite existing media's metadata:", e);
                                                    if (cursorQuery != null) {
                                                    }
                                                    uriInsert = uriWithAppendedId;
                                                    if (uriInsert == null) {
                                                        uriInsert = context.getContentResolver().insert(uri, contentValues);
                                                    }
                                                    uriInsert2 = uriInsert;
                                                    if (uriInsert2 != null) {
                                                        try {
                                                            if (NativeGalleryUtils.WriteFileToStream(file, context.getContentResolver().openOutputStream(uriInsert2))) {
                                                                contentValues.put("is_pending", Boolean.FALSE);
                                                                context.getContentResolver().update(uriInsert2, contentValues, null, null);
                                                                LogInstrumentation.d("Unity", "Saved media to: " + uriInsert2.toString());
                                                                try {
                                                                    Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                                                                    intent.setData(uriInsert2);
                                                                    context.sendBroadcast(intent);
                                                                } catch (Exception e2) {
                                                                    LogInstrumentation.e("Unity", "Exception:", e2);
                                                                }
                                                                strGetPathFromURI = NativeGalleryUtils.GetPathFromURI(context, uriInsert2);
                                                                if (strGetPathFromURI != null) {
                                                                    strGetPathFromURI = uriInsert2.toString();
                                                                } else {
                                                                    strGetPathFromURI = uriInsert2.toString();
                                                                }
                                                                return strGetPathFromURI;
                                                            }
                                                        } catch (IllegalStateException e3) {
                                                            if (i2 == 1) {
                                                                LogInstrumentation.e("Unity", "Exception:", e3);
                                                            }
                                                            context.getContentResolver().delete(uriInsert2, null, null);
                                                        } catch (Exception e4) {
                                                            LogInstrumentation.e("Unity", "Exception:", e4);
                                                            if (!overwriteExistingMedia || !e4.getClass().getName().equals("android.app.RecoverableSecurityException")) {
                                                                context.getContentResolver().delete(uriInsert2, null, null);
                                                                return "";
                                                            }
                                                            try {
                                                                context.startIntentSender(((RemoteAction) e4.getClass().getMethod("getUserAction", null).invoke(e4, null)).getActionIntent().getIntentSender(), null, 0, 0, 0);
                                                                String strGetPathFromURI2 = NativeGalleryUtils.GetPathFromURI(context, uriInsert2);
                                                                return (strGetPathFromURI2 == null || strGetPathFromURI2.length() <= 0) ? uriInsert2.toString() : strGetPathFromURI2;
                                                            } catch (Exception e5) {
                                                                LogInstrumentation.e("Unity", "RecoverableSecurityException failure:", e5);
                                                                return "";
                                                            }
                                                        }
                                                    }
                                                    if (overwriteExistingMedia) {
                                                        break;
                                                        return "";
                                                    }
                                                    i2++;
                                                    str4 = str4;
                                                    str3 = str3;
                                                    strSubstring = strSubstring;
                                                }
                                            } catch (Exception e6) {
                                                e = e6;
                                                uriWithAppendedId = null;
                                                LogInstrumentation.e("Unity", "Couldn't overwrite existing media's metadata:", e);
                                                if (cursorQuery != null) {
                                                    cursorQuery.close();
                                                }
                                                uriInsert = uriWithAppendedId;
                                                if (uriInsert == null) {
                                                    uriInsert = context.getContentResolver().insert(uri, contentValues);
                                                }
                                                uriInsert2 = uriInsert;
                                                if (uriInsert2 != null) {
                                                    if (NativeGalleryUtils.WriteFileToStream(file, context.getContentResolver().openOutputStream(uriInsert2))) {
                                                        contentValues.put("is_pending", Boolean.FALSE);
                                                        context.getContentResolver().update(uriInsert2, contentValues, null, null);
                                                        LogInstrumentation.d("Unity", "Saved media to: " + uriInsert2.toString());
                                                        Intent intent2 = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                                                        intent2.setData(uriInsert2);
                                                        context.sendBroadcast(intent2);
                                                        strGetPathFromURI = NativeGalleryUtils.GetPathFromURI(context, uriInsert2);
                                                        if (strGetPathFromURI != null) {
                                                            strGetPathFromURI = uriInsert2.toString();
                                                        } else {
                                                            strGetPathFromURI = uriInsert2.toString();
                                                        }
                                                        return strGetPathFromURI;
                                                    }
                                                }
                                                if (overwriteExistingMedia) {
                                                    break;
                                                    return "";
                                                }
                                                i2++;
                                                str4 = str4;
                                                str3 = str3;
                                                strSubstring = strSubstring;
                                            }
                                        } else {
                                            str4 = str4;
                                            str3 = str3;
                                            uriWithAppendedId = null;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        cursor = cursorQuery;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        throw th;
                                    }
                                } catch (Exception e7) {
                                    e = e7;
                                    str4 = str4;
                                    str3 = str3;
                                }
                            } else {
                                str4 = str4;
                                str3 = str3;
                                uriWithAppendedId = null;
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                        } catch (Exception e8) {
                            e = e8;
                            uri = uri2;
                            uriWithAppendedId = null;
                            cursorQuery = null;
                            LogInstrumentation.e("Unity", "Couldn't overwrite existing media's metadata:", e);
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            uriInsert = uriWithAppendedId;
                            if (uriInsert == null) {
                                uriInsert = context.getContentResolver().insert(uri, contentValues);
                            }
                            uriInsert2 = uriInsert;
                            if (uriInsert2 != null) {
                                if (NativeGalleryUtils.WriteFileToStream(file, context.getContentResolver().openOutputStream(uriInsert2))) {
                                    contentValues.put("is_pending", Boolean.FALSE);
                                    context.getContentResolver().update(uriInsert2, contentValues, null, null);
                                    LogInstrumentation.d("Unity", "Saved media to: " + uriInsert2.toString());
                                    Intent intent3 = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                                    intent3.setData(uriInsert2);
                                    context.sendBroadcast(intent3);
                                    strGetPathFromURI = NativeGalleryUtils.GetPathFromURI(context, uriInsert2);
                                    if (strGetPathFromURI != null) {
                                        strGetPathFromURI = uriInsert2.toString();
                                    } else {
                                        strGetPathFromURI = uriInsert2.toString();
                                    }
                                    return strGetPathFromURI;
                                }
                            }
                            if (overwriteExistingMedia) {
                                break;
                                return "";
                            }
                            i2++;
                            str4 = str4;
                            str3 = str3;
                            strSubstring = strSubstring;
                        }
                    } catch (Exception e9) {
                        e = e9;
                    }
                    uriInsert = uriWithAppendedId;
                    if (uriInsert == null) {
                        uriInsert = context.getContentResolver().insert(uri, contentValues);
                    }
                    uriInsert2 = uriInsert;
                } catch (Throwable th2) {
                    th = th2;
                    cursor = null;
                }
            } else {
                uriInsert2 = context.getContentResolver().insert(uri, contentValues);
                str4 = str4;
                str3 = str3;
            }
            if (uriInsert2 != null) {
                if (NativeGalleryUtils.WriteFileToStream(file, context.getContentResolver().openOutputStream(uriInsert2))) {
                    contentValues.put("is_pending", Boolean.FALSE);
                    context.getContentResolver().update(uriInsert2, contentValues, null, null);
                    LogInstrumentation.d("Unity", "Saved media to: " + uriInsert2.toString());
                    Intent intent4 = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                    intent4.setData(uriInsert2);
                    context.sendBroadcast(intent4);
                    strGetPathFromURI = NativeGalleryUtils.GetPathFromURI(context, uriInsert2);
                    if (strGetPathFromURI != null || strGetPathFromURI.length() <= 0) {
                        strGetPathFromURI = uriInsert2.toString();
                    }
                    return strGetPathFromURI;
                }
            }
            if (overwriteExistingMedia) {
                break;
            }
            i2++;
            str4 = str4;
            str3 = str3;
            strSubstring = strSubstring;
        }
        return "";
    }
}
