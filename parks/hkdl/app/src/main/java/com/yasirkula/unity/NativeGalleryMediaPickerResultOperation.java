package com.yasirkula.unity;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public class NativeGalleryMediaPickerResultOperation {
    private boolean cancelled;
    private final Context context;
    private final Intent data;
    public boolean finished;
    private final NativeGalleryMediaReceiver mediaReceiver;
    public int progress;
    private final String savePathDirectory;
    private final String savePathFilename;
    private ArrayList<String> savedFiles;
    private final boolean selectMultiple;
    public boolean sentResult;
    private String unityResult;

    public NativeGalleryMediaPickerResultOperation(Context context, NativeGalleryMediaReceiver nativeGalleryMediaReceiver, Intent intent, boolean z, String str, String str2) {
        this.context = context;
        this.mediaReceiver = nativeGalleryMediaReceiver;
        this.data = intent;
        this.selectMultiple = z;
        this.savePathDirectory = str;
        this.savePathFilename = str2;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x018a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x018c  */
    /* JADX WARN: Code duplicated, block: B:110:0x0195 A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:108:0x0191, B:110:0x0195, B:112:0x0199, B:115:0x01a3, B:116:0x01a8), top: B:137:0x0191 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0199 A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:108:0x0191, B:110:0x0195, B:112:0x0199, B:115:0x01a3, B:116:0x01a8), top: B:137:0x0191 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x01ae A[Catch: Exception -> 0x01b2, TRY_ENTER, TryCatch #6 {Exception -> 0x01b2, blocks: (B:128:0x01c4, B:129:0x01c7, B:130:0x01ca, B:118:0x01ae, B:121:0x01b4), top: B:144:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x01c4 A[Catch: Exception -> 0x01b2, TryCatch #6 {Exception -> 0x01b2, blocks: (B:128:0x01c4, B:129:0x01c7, B:130:0x01ca, B:118:0x01ae, B:121:0x01b4), top: B:144:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:139:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x0142 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x0146 A[EDGE_INSN: B:162:0x0146->B:83:0x0146 BREAK  A[LOOP:1: B:78:0x013a->B:166:0x013a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x0146 A[EDGE_INSN: B:163:0x0146->B:83:0x0146 BREAK  A[LOOP:1: B:78:0x013a->B:166:0x013a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0172 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    /* JADX WARN: Code duplicated, block: B:29:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0073  */
    /* JADX WARN: Code duplicated, block: B:37:0x0079  */
    /* JADX WARN: Code duplicated, block: B:42:0x009b  */
    /* JADX WARN: Code duplicated, block: B:44:0x009e  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f3 A[Catch: Exception -> 0x011a, TryCatch #9 {Exception -> 0x011a, blocks: (B:51:0x00bb, B:61:0x00d2, B:64:0x00eb, B:66:0x00f3, B:68:0x0101, B:71:0x0120, B:72:0x0123), top: B:149:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0101 A[Catch: Exception -> 0x011a, TryCatch #9 {Exception -> 0x011a, blocks: (B:51:0x00bb, B:61:0x00d2, B:64:0x00eb, B:66:0x00f3, B:68:0x0101, B:71:0x0120, B:72:0x0123), top: B:149:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0133  */
    /* JADX WARN: Code duplicated, block: B:84:0x014b A[Catch: all -> 0x0175, TRY_LEAVE, TryCatch #8 {all -> 0x0175, blocks: (B:81:0x0142, B:84:0x014b), top: B:147:0x0142 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0163 A[Catch: all -> 0x0166, TryCatch #3 {all -> 0x0166, blocks: (B:87:0x015d, B:89:0x0163, B:97:0x0179, B:99:0x017d, B:106:0x018e), top: B:143:0x015d }] */
    /* JADX WARN: Code duplicated, block: B:99:0x017d A[Catch: all -> 0x0166, TRY_LEAVE, TryCatch #3 {all -> 0x0166, blocks: (B:87:0x015d, B:89:0x0163, B:97:0x0179, B:99:0x017d, B:106:0x018e), top: B:143:0x015d }] */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x0101, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    private String copyToTempFile(Uri uri) throws Throwable {
        Cursor cursorQuery;
        String strSubstring;
        int iLastIndexOf;
        String type;
        String strSubstring2;
        String extensionFromMimeType;
        int i;
        String str;
        InputStream inputStreamOpenInputStream;
        long j;
        String str2;
        File file;
        FileOutputStream fileOutputStream;
        int i2;
        byte[] bArr;
        int i3;
        FileOutputStream fileOutputStream2;
        int i4;
        FileOutputStream fileOutputStream3;
        int i5;
        int i6;
        int i7;
        String str3 = "Exception:";
        ContentResolver contentResolver = this.context.getContentResolver();
        Cursor cursor = null;
        fileOutputStream = null;
        FileOutputStream fileOutputStream4 = null;
        String str4 = null;
        long jAvailable = -1;
        try {
            cursorQuery = contentResolver.query(uri, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            strSubstring = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
                            try {
                                jAvailable = cursorQuery.getLong(cursorQuery.getColumnIndex("_size"));
                            } catch (Exception e) {
                                e = e;
                                LogInstrumentation.e("Unity", "Exception:", e);
                                if (cursorQuery != null) {
                                }
                                if (strSubstring != null) {
                                    strSubstring = "temp";
                                } else {
                                    strSubstring = "temp";
                                }
                                iLastIndexOf = strSubstring.lastIndexOf(46);
                                if (iLastIndexOf > 0) {
                                    type = contentResolver.getType(uri);
                                    if (type != null) {
                                        strSubstring2 = null;
                                    } else {
                                        strSubstring2 = null;
                                    }
                                } else {
                                    type = contentResolver.getType(uri);
                                    if (type != null) {
                                        strSubstring2 = null;
                                    } else {
                                        strSubstring2 = null;
                                    }
                                }
                                if (strSubstring2 == null) {
                                    strSubstring2 = ".tmp";
                                }
                                i = 0;
                                if (!NativeGalleryMediaPickerFragment.tryPreserveFilenames) {
                                    strSubstring = this.savePathFilename;
                                } else if (strSubstring.endsWith(strSubstring2)) {
                                    strSubstring = strSubstring.substring(0, strSubstring.length() - strSubstring2.length());
                                }
                                inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                                if (inputStreamOpenInputStream == null) {
                                    return null;
                                }
                                j = 0;
                                if (jAvailable < 0) {
                                    try {
                                        jAvailable = inputStreamOpenInputStream.available();
                                    } catch (Exception unused) {
                                    }
                                    if (jAvailable < 0) {
                                        jAvailable = 0;
                                    }
                                }
                                str2 = strSubstring + strSubstring2;
                                if (this.savedFiles != null) {
                                    i6 = 1;
                                    i7 = 0;
                                    while (i7 < this.savedFiles.size()) {
                                        if (this.savedFiles.get(i7).equals(str2)) {
                                            int i8 = i6 + 1;
                                            i6 = i8;
                                            str2 = strSubstring + i8 + strSubstring2;
                                            i7 = -1;
                                        }
                                        i7++;
                                        i6 = i6;
                                    }
                                }
                                try {
                                    file = new File(this.savePathDirectory, str2);
                                    try {
                                        fileOutputStream = new FileOutputStream(file, false);
                                        i2 = (jAvailable > 0L ? 1 : (jAvailable == 0L ? 0 : -1));
                                        try {
                                            this.progress = i2 > 0 ? 0 : -1;
                                            bArr = new byte[ConstantsKt.DEFAULT_BLOCK_SIZE];
                                            while (true) {
                                                i3 = inputStreamOpenInputStream.read(bArr);
                                                fileOutputStream4 = fileOutputStream4;
                                                if (i3 > 0) {
                                                    break;
                                                }
                                                try {
                                                    if (this.cancelled) {
                                                        break;
                                                    }
                                                    fileOutputStream.write(bArr, i, i3);
                                                    if (i2 > 0) {
                                                        String str5 = str3;
                                                        j += (long) i3;
                                                        fileOutputStream3 = fileOutputStream;
                                                        int i9 = i2;
                                                        i5 = (int) ((j / jAvailable) * 100.0d);
                                                        try {
                                                            this.progress = i5;
                                                            if (i5 > 100) {
                                                                this.progress = 100;
                                                            }
                                                            str3 = str5;
                                                            fileOutputStream = fileOutputStream3;
                                                            i2 = i9;
                                                            i = 0;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            fileOutputStream = fileOutputStream3;
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                }
                                                if (fileOutputStream != null) {
                                                    fileOutputStream.close();
                                                }
                                                inputStreamOpenInputStream.close();
                                                throw th;
                                            }
                                            fileOutputStream2 = fileOutputStream;
                                            i4 = i2;
                                            if (this.cancelled) {
                                                fileOutputStream2.close();
                                                try {
                                                    file.delete();
                                                    fileOutputStream = fileOutputStream4;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    fileOutputStream = fileOutputStream4;
                                                }
                                            } else {
                                                if (i4 > 0) {
                                                    this.progress = 100;
                                                }
                                                fileOutputStream = fileOutputStream2;
                                            }
                                            try {
                                                if (this.selectMultiple) {
                                                    if (this.savedFiles == null) {
                                                        this.savedFiles = new ArrayList<>();
                                                    }
                                                    this.savedFiles.add(str2);
                                                }
                                                String absolutePath = file.getAbsolutePath();
                                                if (fileOutputStream != null) {
                                                    fileOutputStream.close();
                                                }
                                                inputStreamOpenInputStream.close();
                                                return absolutePath;
                                            } catch (Throwable th4) {
                                                th = th4;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        fileOutputStream4 = null;
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    str = i6;
                                }
                            }
                        } else {
                            strSubstring = null;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        strSubstring = null;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } else {
                strSubstring = null;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception e4) {
            e = e4;
            cursorQuery = null;
            strSubstring = null;
        } catch (Throwable th8) {
            th = th8;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (strSubstring != null || strSubstring.length() < 3) {
            strSubstring = "temp";
        }
        iLastIndexOf = strSubstring.lastIndexOf(46);
        if (iLastIndexOf > 0 || iLastIndexOf >= strSubstring.length() - 1) {
            type = contentResolver.getType(uri);
            if (type != null || (extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(type)) == null || extensionFromMimeType.length() <= 0) {
                strSubstring2 = null;
            } else {
                strSubstring2 = "." + extensionFromMimeType;
            }
        } else {
            strSubstring2 = strSubstring.substring(iLastIndexOf);
        }
        if (strSubstring2 == null) {
            strSubstring2 = ".tmp";
        }
        i = 0;
        if (!NativeGalleryMediaPickerFragment.tryPreserveFilenames) {
            strSubstring = this.savePathFilename;
        } else if (strSubstring.endsWith(strSubstring2)) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - strSubstring2.length());
        }
        try {
            inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                return null;
            }
            j = 0;
            if (jAvailable < 0) {
                jAvailable = inputStreamOpenInputStream.available();
                if (jAvailable < 0) {
                    jAvailable = 0;
                }
            }
            str2 = strSubstring + strSubstring2;
            if (this.savedFiles != null) {
                i6 = 1;
                i7 = 0;
                while (i7 < this.savedFiles.size()) {
                    if (this.savedFiles.get(i7).equals(str2)) {
                        int i10 = i6 + 1;
                        i6 = i10;
                        str2 = strSubstring + i10 + strSubstring2;
                        i7 = -1;
                    }
                    i7++;
                    i6 = i6;
                }
            }
            file = new File(this.savePathDirectory, str2);
            fileOutputStream = new FileOutputStream(file, false);
            i2 = (jAvailable > 0L ? 1 : (jAvailable == 0L ? 0 : -1));
            this.progress = i2 > 0 ? 0 : -1;
            bArr = new byte[ConstantsKt.DEFAULT_BLOCK_SIZE];
            while (true) {
                i3 = inputStreamOpenInputStream.read(bArr);
                fileOutputStream4 = fileOutputStream4;
                if (i3 > 0) {
                    break;
                    break;
                }
                if (this.cancelled) {
                    break;
                    break;
                }
                fileOutputStream.write(bArr, i, i3);
                if (i2 > 0) {
                    String str6 = str3;
                    j += (long) i3;
                    fileOutputStream3 = fileOutputStream;
                    int i11 = i2;
                    i5 = (int) ((j / jAvailable) * 100.0d);
                    this.progress = i5;
                    if (i5 > 100) {
                        this.progress = 100;
                    }
                    str3 = str6;
                    fileOutputStream = fileOutputStream3;
                    i2 = i11;
                    i = 0;
                }
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                inputStreamOpenInputStream.close();
                throw th;
            }
            fileOutputStream2 = fileOutputStream;
            i4 = i2;
            if (this.cancelled) {
                fileOutputStream2.close();
                file.delete();
                fileOutputStream = fileOutputStream4;
            } else {
                if (i4 > 0) {
                    this.progress = 100;
                }
                fileOutputStream = fileOutputStream2;
            }
            if (this.selectMultiple) {
                if (this.savedFiles == null) {
                    this.savedFiles = new ArrayList<>();
                }
                this.savedFiles.add(str2);
            }
            String absolutePath2 = file.getAbsolutePath();
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            inputStreamOpenInputStream.close();
            return absolutePath2;
        } catch (Exception e5) {
            e = e5;
            str = 0;
            str4 = "Exception:";
        }
        LogInstrumentation.e("Unity", str4, e);
        return str;
    }

    private String getPathFromURI(Uri uri) throws Throwable {
        FileInputStream fileInputStream = null;
        if (uri == null) {
            return null;
        }
        LogInstrumentation.d("Unity", "Selected media uri: " + uri.toString());
        String strGetPathFromURI = NativeGalleryUtils.GetPathFromURI(this.context, uri);
        if (strGetPathFromURI != null && strGetPathFromURI.length() > 0) {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(new File(strGetPathFromURI));
                try {
                    fileInputStream2.read();
                    try {
                        fileInputStream2.close();
                    } catch (Exception unused) {
                    }
                    return strGetPathFromURI;
                } catch (Exception unused2) {
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception unused3) {
                        }
                    }
                    return copyToTempFile(uri);
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception unused4) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused5) {
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return copyToTempFile(uri);
    }

    public void cancel() {
        if (this.cancelled || this.finished) {
            return;
        }
        LogInstrumentation.d("Unity", "Cancelled NativeGalleryMediaPickerResultOperation!");
        this.cancelled = true;
        this.unityResult = "";
    }

    public void execute() {
        this.unityResult = "";
        this.progress = -1;
        try {
            try {
                if (!this.selectMultiple || this.data.getClipData() == null) {
                    String pathFromURI = getPathFromURI(this.data.getData());
                    this.unityResult = pathFromURI;
                    if (pathFromURI == null || (pathFromURI.length() > 0 && !new File(this.unityResult).exists())) {
                        this.unityResult = "";
                    }
                } else {
                    int itemCount = this.data.getClipData().getItemCount();
                    boolean z = true;
                    for (int i = 0; i < itemCount && !this.cancelled; i++) {
                        String pathFromURI2 = getPathFromURI(this.data.getClipData().getItemAt(i).getUri());
                        if (pathFromURI2 != null && pathFromURI2.length() > 0 && new File(pathFromURI2).exists()) {
                            if (z) {
                                this.unityResult += pathFromURI2;
                                z = false;
                            } else {
                                this.unityResult += ">" + pathFromURI2;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                LogInstrumentation.e("Unity", "Exception:", e);
            }
        } finally {
            this.progress = 100;
            this.finished = true;
        }
    }

    public void sendResultToUnity() {
        if (this.sentResult) {
            return;
        }
        this.sentResult = true;
        NativeGalleryMediaReceiver nativeGalleryMediaReceiver = this.mediaReceiver;
        if (nativeGalleryMediaReceiver == null) {
            LogInstrumentation.d("Unity", "NativeGalleryMediaPickerResultOperation.mediaReceiver became null!");
        } else if (this.selectMultiple) {
            nativeGalleryMediaReceiver.OnMultipleMediaReceived(this.unityResult);
        } else {
            nativeGalleryMediaReceiver.OnMediaReceived(this.unityResult);
        }
    }
}
