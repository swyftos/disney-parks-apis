package com.yasirkula.unity;

import android.annotation.TargetApi;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.util.Size;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import io.flutter.Build;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import kotlin.io.ConstantsKt;
import org.apache.tika.metadata.TikaCoreProperties;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public class NativeGalleryUtils {
    private static int isXiaomiOrMIUI;
    private static String secondaryStoragePath;

    private static BitmapFactory.Options GetImageMetadata(String str) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactoryInstrumentation.decodeFile(str, options);
            return options;
        } catch (Exception e) {
            LogInstrumentation.e("Unity", "Exception:", e);
            return null;
        }
    }

    public static int GetImageOrientation(Context context, String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt("Orientation", 0);
            if (attributeInt != 0) {
                return attributeInt;
            }
        } catch (Exception unused) {
        }
        Cursor cursorQuery = null;
        try {
            cursorQuery = context.getContentResolver().query(Uri.fromFile(new File(str)), new String[]{"orientation"}, null, null, null);
            if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                if (cursorQuery != null) {
                }
                return 0;
            }
            int i = cursorQuery.getInt(cursorQuery.getColumnIndex("orientation"));
            if (i == 90) {
                cursorQuery.close();
                return 6;
            }
            if (i == 180) {
                cursorQuery.close();
                return 3;
            }
            if (i == 270) {
                cursorQuery.close();
                return 8;
            }
            cursorQuery.close();
            return 1;
        } catch (Exception unused2) {
            if (cursorQuery != null) {
            }
        } catch (Throwable th) {
            if (cursorQuery == null) {
                throw th;
            }
            cursorQuery.close();
            throw th;
        }
        cursorQuery.close();
        return 0;
    }

    private static Matrix GetImageOrientationCorrectionMatrix(int i, float f) {
        Matrix matrix = new Matrix();
        switch (i) {
            case 2:
                matrix.postScale(-f, f);
                break;
            case 3:
                matrix.postRotate(180.0f);
                matrix.postScale(f, f);
                break;
            case 4:
                matrix.postScale(f, -f);
                break;
            case 5:
                matrix.postRotate(90.0f);
                matrix.postScale(-f, f);
                break;
            case 6:
                matrix.postRotate(90.0f);
                matrix.postScale(f, f);
                break;
            case 7:
                matrix.postRotate(270.0f);
                matrix.postScale(-f, f);
                break;
            case 8:
                matrix.postRotate(270.0f);
                matrix.postScale(f, f);
                break;
            default:
                matrix.postScale(f, f);
                break;
        }
        return matrix;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0027 A[PHI: r7
  0x0027: PHI (r7v2 int) = (r7v0 int), (r7v1 int) binds: [B:15:0x0025, B:18:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0030 A[PHI: r8
  0x0030: PHI (r8v2 int) = (r8v0 int), (r8v1 int) binds: [B:20:0x002e, B:23:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    public static String GetImageProperties(Context context, String str) {
        BitmapFactory.Options optionsGetImageMetadata = GetImageMetadata(str);
        if (optionsGetImageMetadata == null) {
            return "";
        }
        int i = optionsGetImageMetadata.outWidth;
        int i2 = optionsGetImageMetadata.outHeight;
        String str2 = optionsGetImageMetadata.outMimeType;
        String str3 = str2 != null ? str2 : "";
        int iGetImageOrientation = GetImageOrientation(context, str);
        int i3 = -1;
        if (iGetImageOrientation != 0) {
            int i4 = 1;
            if (iGetImageOrientation == 1) {
                i3 = 0;
            } else if (iGetImageOrientation == 6) {
                i3 = i4;
            } else {
                i4 = 2;
                int i5 = 3;
                if (iGetImageOrientation == 3) {
                    i3 = i4;
                } else if (iGetImageOrientation == 8) {
                    i3 = i5;
                } else {
                    i5 = 4;
                    if (iGetImageOrientation == 2) {
                        i3 = i5;
                    } else if (iGetImageOrientation == 5) {
                        i3 = 5;
                    } else if (iGetImageOrientation == 4) {
                        i3 = 6;
                    } else if (iGetImageOrientation == 7) {
                        i3 = 7;
                    }
                }
            }
        }
        if (iGetImageOrientation == 6 || iGetImageOrientation == 8 || iGetImageOrientation == 5 || iGetImageOrientation == 7) {
            i2 = i;
            i = i2;
        }
        return i + ">" + i2 + ">" + str3 + ">" + i3;
    }

    public static String GetPathFromURI(Context context, Uri uri) throws Throwable {
        Uri uri2;
        String str;
        String[] strArr;
        Throwable th;
        Cursor cursorQuery;
        String string;
        if (uri == null) {
            return null;
        }
        try {
            if (!DocumentsContract.isDocumentUri(context.getApplicationContext(), uri)) {
                uri2 = uri;
                str = null;
                strArr = null;
            } else {
                if ("com.android.externalstorage.documents".equals(uri.getAuthority())) {
                    String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
                    if (!"primary".equalsIgnoreCase(strArrSplit[0])) {
                        return "raw".equalsIgnoreCase(strArrSplit[0]) ? strArrSplit[1] : GetSecondaryStoragePathFor(strArrSplit[1]);
                    }
                    return Environment.getExternalStorageDirectory() + File.separator + strArrSplit[1];
                }
                if ("com.android.providers.downloads.documents".equals(uri.getAuthority())) {
                    String documentId = DocumentsContract.getDocumentId(uri);
                    if (documentId.startsWith("raw:")) {
                        return documentId.substring(4);
                    }
                    if (documentId.indexOf(58) >= 0) {
                        return null;
                    }
                    uri = ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.parseLong(documentId));
                } else if ("com.android.providers.media.documents".equals(uri.getAuthority())) {
                    String[] strArrSplit2 = DocumentsContract.getDocumentId(uri).split(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
                    String str2 = strArrSplit2[0];
                    if ("image".equals(str2)) {
                        uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    } else if ("video".equals(str2)) {
                        uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    } else if ("audio".equals(str2)) {
                        uri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                    } else if ("raw".equals(str2)) {
                        return strArrSplit2[1];
                    }
                    strArr = new String[]{strArrSplit2[1]};
                    str = "_id=?";
                    uri2 = uri;
                }
                uri2 = uri;
                str = null;
                strArr = null;
            }
            if ("content".equalsIgnoreCase(uri2.getScheme())) {
                try {
                    cursorQuery = context.getContentResolver().query(uri2, new String[]{"_data"}, str, strArr, null);
                    if (cursorQuery != null) {
                        try {
                            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_data");
                            if (cursorQuery.moveToFirst() && (string = cursorQuery.getString(columnIndexOrThrow)) != null && string.length() > 0) {
                                cursorQuery.close();
                                return string;
                            }
                        } catch (Exception unused) {
                            if (cursorQuery != null) {
                            }
                            return null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (cursorQuery == null) {
                                throw th;
                            }
                            cursorQuery.close();
                            throw th;
                        }
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (Exception unused2) {
                    cursorQuery = null;
                } catch (Throwable th3) {
                    th = th3;
                    cursorQuery = null;
                }
            } else if ("file".equalsIgnoreCase(uri2.getScheme())) {
                return uri2.getPath();
            }
            return null;
        } catch (Exception e) {
            LogInstrumentation.e("Unity", "Exception:", e);
            return null;
        }
    }

    private static String GetSecondaryStoragePathFor(String str) {
        String str2 = secondaryStoragePath;
        if (str2 != null) {
            if (str2.equals("_NulL_")) {
                return null;
            }
            return secondaryStoragePath + File.separator + str;
        }
        String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
        String str3 = System.getenv("SECONDARY_STORAGE");
        if (str3 == null || str3.length() == 0) {
            str3 = System.getenv("EXTERNAL_SDCARD_STORAGE");
        }
        if (str3 != null && str3.length() > 0) {
            if (!str3.contains(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER)) {
                str3 = str3 + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER;
            }
            for (String str4 : str3.split(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER)) {
                if (str4 != null && str4.length() > 0) {
                    File file = new File(str4);
                    if (file.exists() && file.isDirectory() && file.canRead() && !file.getAbsolutePath().equalsIgnoreCase(absolutePath)) {
                        String str5 = file.getAbsolutePath() + File.separator + str;
                        if (new File(str5).exists()) {
                            secondaryStoragePath = file.getAbsolutePath();
                            return str5;
                        }
                    }
                }
            }
        }
        String[] strArr = {"/storage", "/mnt", "/storage/removable", "/removable", "/data", "/mnt/media_rw", "/mnt/sdcard0"};
        for (int i = 0; i < 7; i++) {
            try {
                for (File file2 : new File(strArr[i]).listFiles()) {
                    if (file2.exists() && file2.isDirectory() && file2.canRead() && !file2.getAbsolutePath().equalsIgnoreCase(absolutePath)) {
                        String str6 = file2.getAbsolutePath() + File.separator + str;
                        if (new File(str6).exists()) {
                            secondaryStoragePath = file2.getAbsolutePath();
                            return str6;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        secondaryStoragePath = "_NulL_";
        return null;
    }

    @TargetApi(17)
    public static String GetVideoProperties(Context context, String str) throws IOException {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
            String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
            String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
            String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(24);
            if (strExtractMetadata == null) {
                strExtractMetadata = "0";
            }
            if (strExtractMetadata2 == null) {
                strExtractMetadata2 = "0";
            }
            if (strExtractMetadata3 == null) {
                strExtractMetadata3 = "0";
            }
            if (strExtractMetadata4 == null) {
                strExtractMetadata4 = "0";
            }
            return strExtractMetadata + ">" + strExtractMetadata2 + ">" + strExtractMetadata3 + ">" + strExtractMetadata4;
        } catch (Exception e) {
            LogInstrumentation.e("Unity", "Exception:", e);
            return "";
        } finally {
            mediaMetadataRetriever.release();
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x00df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x006c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0076  */
    /* JADX WARN: Code duplicated, block: B:38:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x008e  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b6 A[Catch: all -> 0x00a2, Exception -> 0x00a6, TRY_ENTER, TRY_LEAVE, TryCatch #14 {Exception -> 0x00a6, all -> 0x00a2, blocks: (B:22:0x0047, B:46:0x009e, B:53:0x00aa, B:54:0x00ad, B:59:0x00b6, B:23:0x004c, B:25:0x0051, B:45:0x009a, B:39:0x007a), top: B:105:0x0047, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00bf A[Catch: all -> 0x00c5, Exception -> 0x00c7, TRY_ENTER, TryCatch #13 {Exception -> 0x00c7, all -> 0x00c5, blocks: (B:62:0x00bf, B:67:0x00c9), top: B:106:0x00bd }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c9 A[Catch: all -> 0x00c5, Exception -> 0x00c7, TRY_LEAVE, TryCatch #13 {Exception -> 0x00c7, all -> 0x00c5, blocks: (B:62:0x00bf, B:67:0x00c9), top: B:106:0x00bd }] */
    /* JADX WARN: Code duplicated, block: B:73:0x00da  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:87:0x00eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @TargetApi(Build.API_LEVELS.API_29)
    public static String GetVideoThumbnail(Context context, String str, String str2, boolean z, int i, double d) throws Throwable {
        Bitmap scaledFrameAtTime;
        FileOutputStream fileOutputStream;
        Throwable th;
        Exception e;
        MediaMetadataRetriever mediaMetadataRetriever;
        int i2;
        double d2;
        int i3;
        Bitmap bitmap = null;
        if (d >= 0.0d || i > 1024) {
            scaledFrameAtTime = null;
        } else {
            try {
                try {
                    scaledFrameAtTime = ThumbnailUtils.createVideoThumbnail(new File(str), i > 512 ? new Size(1024, 786) : new Size(ConstantsKt.MINIMUM_BLOCK_SIZE, 384), null);
                } catch (Exception e2) {
                    try {
                        LogInstrumentation.e("Unity", "Exception:", e2);
                        scaledFrameAtTime = null;
                        if (scaledFrameAtTime == null) {
                            try {
                                mediaMetadataRetriever = new MediaMetadataRetriever();
                                try {
                                    mediaMetadataRetriever.setDataSource(str);
                                    try {
                                        i3 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
                                        int i4 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
                                        if (i > i3) {
                                            i3 = i;
                                        } else {
                                            i3 = i;
                                        }
                                        i2 = i3;
                                    } catch (Exception unused) {
                                        i2 = i;
                                    }
                                    if (d < 0.0d) {
                                        d2 = 0.0d;
                                    } else {
                                        try {
                                            d2 = Long.parseLong(mediaMetadataRetriever.extractMetadata(9)) / 1000.0d;
                                            if (d <= d2) {
                                                d2 = d;
                                            }
                                        } catch (Exception unused2) {
                                        }
                                    }
                                    scaledFrameAtTime = mediaMetadataRetriever.getScaledFrameAtTime((long) (d2 * 1000000.0d), 2, i2, i2);
                                    mediaMetadataRetriever.release();
                                } catch (Throwable th2) {
                                    mediaMetadataRetriever.release();
                                    throw th2;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                fileOutputStream = null;
                                bitmap = scaledFrameAtTime;
                                try {
                                    LogInstrumentation.e("Unity", "Exception:", e);
                                    if (bitmap != null) {
                                        bitmap.recycle();
                                    }
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (Exception unused3) {
                                        }
                                    }
                                    return "";
                                } catch (Throwable th3) {
                                    th = th3;
                                    if (bitmap != null) {
                                        bitmap.recycle();
                                    }
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (Exception unused4) {
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                fileOutputStream = null;
                                bitmap = scaledFrameAtTime;
                                if (bitmap != null) {
                                    bitmap.recycle();
                                }
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                throw th;
                            }
                        }
                        if (scaledFrameAtTime == null) {
                            if (scaledFrameAtTime != null) {
                                scaledFrameAtTime.recycle();
                            }
                            return "";
                        }
                        fileOutputStream = new FileOutputStream(str2);
                        try {
                            if (z) {
                                scaledFrameAtTime.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                            } else {
                                scaledFrameAtTime.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                            }
                            scaledFrameAtTime.recycle();
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused5) {
                            }
                            return str2;
                        } catch (Exception e4) {
                            e = e4;
                            bitmap = scaledFrameAtTime;
                            LogInstrumentation.e("Unity", "Exception:", e);
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            return "";
                        } catch (Throwable th5) {
                            th = th5;
                            bitmap = scaledFrameAtTime;
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            throw th;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        fileOutputStream = null;
                        LogInstrumentation.e("Unity", "Exception:", e);
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        return "";
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                fileOutputStream = null;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                throw th;
            }
        }
        if (scaledFrameAtTime == null) {
            mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            i3 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int i5 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            if (i > i3 || i <= i5) {
                i3 = i;
            } else if (i3 <= i5) {
                i3 = i5;
            }
            i2 = i3;
            if (d < 0.0d) {
                d2 = 0.0d;
            } else {
                d2 = Long.parseLong(mediaMetadataRetriever.extractMetadata(9)) / 1000.0d;
                if (d <= d2) {
                    d2 = d;
                }
            }
            scaledFrameAtTime = mediaMetadataRetriever.getScaledFrameAtTime((long) (d2 * 1000000.0d), 2, i2, i2);
            mediaMetadataRetriever.release();
        }
        if (scaledFrameAtTime == null) {
            if (scaledFrameAtTime != null) {
                scaledFrameAtTime.recycle();
            }
            return "";
        }
        fileOutputStream = new FileOutputStream(str2);
        if (z) {
            scaledFrameAtTime.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
        } else {
            scaledFrameAtTime.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
        }
        scaledFrameAtTime.recycle();
        fileOutputStream.close();
        return str2;
    }

    public static boolean IsXiaomiOrMIUI() throws Throwable {
        int i = isXiaomiOrMIUI;
        if (i > 0) {
            return true;
        }
        if (i < 0) {
            return false;
        }
        if ("xiaomi".equalsIgnoreCase(android.os.Build.MANUFACTURER)) {
            isXiaomiOrMIUI = 1;
            return true;
        }
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ro.miui.ui.version.name").getInputStream()), 1024);
                try {
                    String line = bufferedReader2.readLine();
                    if (line == null || line.length() <= 0) {
                        isXiaomiOrMIUI = -1;
                        try {
                            bufferedReader2.close();
                        } catch (Exception unused) {
                        }
                        return false;
                    }
                    isXiaomiOrMIUI = 1;
                    try {
                        bufferedReader2.close();
                    } catch (Exception unused2) {
                    }
                    return true;
                } catch (Exception unused3) {
                    bufferedReader = bufferedReader2;
                    isXiaomiOrMIUI = -1;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception unused4) {
                        }
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception unused5) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception unused6) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x010f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x010a  */
    public static String LoadImageAtPath(Context context, String str, String str2, int i) throws Throwable {
        FileOutputStream fileOutputStream;
        BitmapFactory.Options optionsGetImageMetadata = GetImageMetadata(str);
        if (optionsGetImageMetadata == null) {
            return str;
        }
        boolean z = optionsGetImageMetadata.outWidth > i || optionsGetImageMetadata.outHeight > i;
        String str3 = optionsGetImageMetadata.outMimeType;
        if (str3 != null && !str3.equals("image/jpeg") && !optionsGetImageMetadata.outMimeType.equals("image/png")) {
            z = true;
        }
        int iGetImageOrientation = GetImageOrientation(context, str);
        if (iGetImageOrientation != 1 && iGetImageOrientation != 0) {
            z = true;
        }
        if (!z) {
            return str;
        }
        Bitmap bitmap = null;
        try {
            int i2 = optionsGetImageMetadata.outHeight / 2;
            int i3 = optionsGetImageMetadata.outWidth / 2;
            int i4 = 1;
            while (true) {
                if (i2 / i4 < i && i3 / i4 < i) {
                    break;
                }
                i4 *= 2;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = i4;
            options.inJustDecodeBounds = false;
            Bitmap bitmapDecodeFile = BitmapFactoryInstrumentation.decodeFile(str, options);
            try {
                float width = bitmapDecodeFile.getWidth() > i ? i / bitmapDecodeFile.getWidth() : 1.0f;
                float height = bitmapDecodeFile.getHeight() > i ? i / bitmapDecodeFile.getHeight() : 1.0f;
                if (width >= height) {
                    width = height;
                }
                if (width < 1.0f || (iGetImageOrientation != 1 && iGetImageOrientation != 0)) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), GetImageOrientationCorrectionMatrix(iGetImageOrientation, width), true);
                    if (bitmapCreateBitmap != bitmapDecodeFile) {
                        bitmapDecodeFile.recycle();
                        bitmapDecodeFile = bitmapCreateBitmap;
                    }
                }
                fileOutputStream = new FileOutputStream(str2);
                try {
                    String str4 = optionsGetImageMetadata.outMimeType;
                    if (str4 == null || !str4.equals("image/jpeg")) {
                        bitmapDecodeFile.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    } else {
                        bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                    }
                    if (bitmapDecodeFile != null) {
                        bitmapDecodeFile.recycle();
                    }
                    try {
                        fileOutputStream.close();
                    } catch (Exception unused) {
                    }
                    return str2;
                } catch (Exception e) {
                    e = e;
                    bitmap = bitmapDecodeFile;
                    try {
                        LogInstrumentation.e("Unity", "Exception:", e);
                        try {
                            File file = new File(str2);
                            if (file.exists()) {
                                file.delete();
                            }
                        } catch (Exception unused2) {
                        }
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        if (fileOutputStream == null) {
                            return str;
                        }
                        try {
                            fileOutputStream.close();
                            return str;
                        } catch (Exception unused3) {
                            return str;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused4) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bitmap = bitmapDecodeFile;
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Exception e3) {
            e = e3;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    public static boolean WriteFileToStream(File file, OutputStream outputStream) {
        try {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i > 0) {
                            outputStream.write(bArr, 0, i);
                        } else {
                            try {
                                break;
                            } catch (Exception e) {
                                LogInstrumentation.e("Unity", "Exception:", e);
                            }
                        }
                    }
                    fileInputStream.close();
                    try {
                        outputStream.close();
                        return true;
                    } catch (Exception e2) {
                        LogInstrumentation.e("Unity", "Exception:", e2);
                        return true;
                    }
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Exception e3) {
                        LogInstrumentation.e("Unity", "Exception:", e3);
                    }
                    throw th;
                }
            } catch (Exception e4) {
                LogInstrumentation.e("Unity", "Exception:", e4);
                try {
                    outputStream.close();
                } catch (Exception e5) {
                    LogInstrumentation.e("Unity", "Exception:", e5);
                }
                return false;
            }
        } catch (Throwable th2) {
            try {
                outputStream.close();
            } catch (Exception e6) {
                LogInstrumentation.e("Unity", "Exception:", e6);
            }
            throw th2;
        }
    }
}
