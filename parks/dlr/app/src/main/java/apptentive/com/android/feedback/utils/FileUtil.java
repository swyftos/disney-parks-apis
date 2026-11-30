package apptentive.com.android.feedback.utils;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import android.webkit.MimeTypeMap;
import apptentive.com.android.core.p;
import apptentive.com.android.feedback.conversation.ConversationCredentialProvider;
import apptentive.com.android.feedback.model.Message;
import apptentive.com.android.feedback.platform.ApptentiveKitSDKState;
import apptentive.com.android.feedback.platform.FileSystem;
import fb.d;
import fb.f;
import fb.g;
import fb.n;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0004J \u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004J4\u0010#\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010\u0004J\u0010\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0004J\u000e\u0010,\u001a\u00020*2\u0006\u0010-\u001a\u00020.J\u0010\u0010/\u001a\u00020*2\b\u00100\u001a\u0004\u0018\u000101J \u00102\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u0002032\u0006\u0010\"\u001a\u00020\u00042\b\u00104\u001a\u0004\u0018\u00010\u0004J\u0012\u00105\u001a\u0004\u0018\u00010.2\u0006\u0010\u001f\u001a\u000203H\u0002J\u0006\u00106\u001a\u00020\u0004J\"\u00107\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020 2\u0006\u00108\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010\u0004H\u0002J\u001a\u00109\u001a\u00020.2\u0006\u0010\u001c\u001a\u00020\u00042\b\b\u0002\u0010:\u001a\u00020\u001bH\u0007J\u001a\u0010;\u001a\u0004\u0018\u00010\u00042\u0006\u0010<\u001a\u0002032\u0006\u0010=\u001a\u00020>H\u0002J\u0006\u0010?\u001a\u00020\u001bJ\u000e\u0010@\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u0004J\u0010\u0010A\u001a\u00020\u001b2\b\u0010(\u001a\u0004\u0018\u00010\u0004J\u001a\u0010B\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020D2\b\u0010(\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010E\u001a\u00020\u001b2\u0006\u0010F\u001a\u00020DH\u0002J\u0012\u0010G\u001a\u00020\u001b2\b\u0010(\u001a\u0004\u0018\u00010\u0004H\u0002J\u000e\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020.J\u0018\u0010H\u001a\u00020\u00072\u0006\u0010J\u001a\u00020.2\u0006\u0010K\u001a\u00020IH\u0002J\u000e\u0010L\u001a\u00020I2\u0006\u0010M\u001a\u00020\u0004J\u001e\u0010N\u001a\u00020*2\u0006\u0010J\u001a\u00020.2\u0006\u0010K\u001a\u00020I2\u0006\u0010O\u001a\u00020\u0007J\u0010\u0010P\u001a\u00020\u00072\u0006\u0010J\u001a\u00020.H\u0002J\u0016\u0010Q\u001a\u00020*2\u0006\u0010M\u001a\u00020\u00042\u0006\u0010K\u001a\u00020IR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017¨\u0006R"}, d2 = {"Lapptentive/com/android/feedback/utils/FileUtil;", "", "()V", "APPLICATION", "", "AUDIO", "BYTES_BUFFER", "", "DOC", "DOCX", "IMAGE", "MAX_FILE_SIZE", "ONE_MB", "PDF", "PPT", "PPTX", "TEXT", "VIDEO", "XLS", "XLSX", "fileSystem", "Lapptentive/com/android/feedback/platform/FileSystem;", "getFileSystem", "()Lapptentive/com/android/feedback/platform/FileSystem;", "fileSystem$delegate", "Lkotlin/Lazy;", "containsFiles", "", "path", "createLocalStoredAttachment", "Lapptentive/com/android/feedback/model/Message$Attachment;", "activity", "Landroid/app/Activity;", "uriString", "nonce", "createLocalStoredAttachmentFile", "inputStream", "Ljava/io/InputStream;", "sourceUri", "localFilePath", "mimeType", "deleteFile", "", "filePath", "deleteUnrecoverableStorageFiles", "fileOrDirectory", "Ljava/io/File;", "ensureClosed", "stream", "Ljava/io/Closeable;", "generateCacheFilePathFromNonceOrPrefix", "Landroid/content/Context;", "prefix", "getDiskCacheDir", "getDraftStorageName", "getFileName", "uriPath", "getInternalDir", "createIfNecessary", "getMimeTypeFromUri", "context", "contentUri", "Landroid/net/Uri;", "hasOldConversationStorage", "isConversationCacheStoredInLegacyFormat", "isMimeTypeImage", "isValidFile", "fileSize", "", "isValidFileSize", "fileSizeBytes", "isValidMimeType", "readFile", "", "file", "data", "readFileData", "fileLocation", "verifyAllDataRead", "read", "verifyFileSize", "writeFileData", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FileUtil {

    @NotNull
    private static final String APPLICATION = "application";

    @NotNull
    private static final String AUDIO = "audio";
    private static final int BYTES_BUFFER = 1048576;

    @NotNull
    private static final String DOC = "doc";

    @NotNull
    private static final String DOCX = "docx";

    @NotNull
    private static final String IMAGE = "image";
    private static final int MAX_FILE_SIZE = 15728640;
    private static final int ONE_MB = 1048576;

    @NotNull
    private static final String PDF = "pdf";

    @NotNull
    private static final String PPT = "ppt";

    @NotNull
    private static final String PPTX = "pptx";

    @NotNull
    private static final String TEXT = "text";

    @NotNull
    private static final String VIDEO = "video";

    @NotNull
    private static final String XLS = "xls";

    @NotNull
    private static final String XLSX = "xlsx";

    @NotNull
    public static final FileUtil INSTANCE = new FileUtil();

    /* JADX INFO: renamed from: fileSystem$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy fileSystem = LazyKt.lazy(new Function0<FileSystem>() { // from class: apptentive.com.android.feedback.utils.FileUtil$fileSystem$2
        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final FileSystem m202invoke() {
            return ApptentiveKitSDKState.INSTANCE.getFileSystemProvider$apptentive_feedback_release();
        }
    });

    private FileUtil() {
    }

    private final File getDiskCacheDir(Context activity) {
        if ((Intrinsics.areEqual("mounted", Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) && SystemUtils.INSTANCE.hasPermission(activity, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            return activity.getExternalCacheDir();
        }
        File cacheDir = activity.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        return cacheDir;
    }

    private final String getFileName(Activity activity, String uriPath, String mimeType) {
        String str = "file." + mimeType;
        try {
            Cursor cursorQuery = activity.getContentResolver().query(Uri.parse(uriPath), null, null, null);
            if (cursorQuery != null) {
                try {
                    int columnIndex = cursorQuery.getColumnIndex("_display_name");
                    cursorQuery.moveToFirst();
                    if (columnIndex < 0) {
                        columnIndex = 0;
                    }
                    String string = cursorQuery.getString(columnIndex);
                    Intrinsics.checkNotNullExpressionValue(string, "it.getString(if (nameIndex >= 0) nameIndex else 0)");
                    String strReplace$default = StringsKt.replace$default(string, ",", "", false, 4, (Object) null);
                    CloseableKt.closeFinally(cursorQuery, (Throwable) null);
                    if (strReplace$default != null) {
                        return strReplace$default;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(cursorQuery, th);
                        throw th2;
                    }
                }
            }
            return str;
        } catch (Exception unused) {
            d.b(g.UTIL, "Exception while retrieving name, using default: " + str);
            return str;
        }
    }

    private final FileSystem getFileSystem() {
        return (FileSystem) fileSystem.getValue();
    }

    public static /* synthetic */ File getInternalDir$default(FileUtil fileUtil, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return fileUtil.getInternalDir(str, z);
    }

    private final String getMimeTypeFromUri(Context context, Uri contentUri) {
        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver != null) {
            return contentResolver.getType(contentUri);
        }
        return null;
    }

    private final boolean isValidFile(long fileSize, String mimeType) {
        return isValidMimeType(mimeType) && isValidFileSize(fileSize);
    }

    private final boolean isValidFileSize(long fileSizeBytes) {
        long jFreeMemory = Runtime.getRuntime().freeMemory();
        f fVar = g.UTIL;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("File size: ");
        long j = StreamSearcher.MAX_PATTERN_LENGTH;
        long j2 = fileSizeBytes / j;
        sb2.append(j2);
        sb2.append(" kb. Memory available: ");
        long j3 = jFreeMemory / j;
        sb2.append(j3);
        sb2.append(" kb.");
        d.b(fVar, sb2.toString());
        if (fileSizeBytes <= jFreeMemory - ((long) 1048576) && fileSizeBytes <= 15728640) {
            return true;
        }
        d.d(fVar, "File size too large: " + j2 + " kb. Memory available: " + j3 + " kb. File size must be under 15MB");
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
    
        if (r8.equals(apptentive.com.android.feedback.utils.FileUtil.XLSX) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
    
        if (r8.equals(apptentive.com.android.feedback.utils.FileUtil.PPTX) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0070, code lost:
    
        if (r8.equals(apptentive.com.android.feedback.utils.FileUtil.DOCX) != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0079, code lost:
    
        if (r8.equals(apptentive.com.android.feedback.utils.FileUtil.XLS) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
    
        if (r8.equals(apptentive.com.android.feedback.utils.FileUtil.PPT) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008b, code lost:
    
        if (r8.equals(apptentive.com.android.feedback.utils.FileUtil.PDF) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0094, code lost:
    
        if (r8.equals(apptentive.com.android.feedback.utils.FileUtil.DOC) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0097, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b3, code lost:
    
        if (r8.equals(apptentive.com.android.feedback.utils.FileUtil.VIDEO) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00bc, code lost:
    
        if (r8.equals(apptentive.com.android.feedback.utils.FileUtil.IMAGE) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c5, code lost:
    
        if (r8.equals(apptentive.com.android.feedback.utils.FileUtil.AUDIO) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ce, code lost:
    
        if (r8.equals(apptentive.com.android.feedback.utils.FileUtil.TEXT) != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00d0, code lost:
    
        return true;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean isValidMimeType(String mimeType) {
        String str;
        String strSubstring;
        f fVar = g.UTIL;
        d.b(fVar, "Looking for valid mime type for " + mimeType);
        if (mimeType != null) {
            str = mimeType;
            strSubstring = str.substring(0, StringsKt.indexOf$default(str, "/", 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        } else {
            str = mimeType;
            strSubstring = null;
        }
        if (strSubstring != null) {
            switch (strSubstring.hashCode()) {
                case 3556653:
                    break;
                case 93166550:
                    break;
                case 100313435:
                    break;
                case 112202875:
                    break;
                case 1554253136:
                    if (strSubstring.equals(APPLICATION)) {
                        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
                        if (extensionFromMimeType != null) {
                            switch (extensionFromMimeType.hashCode()) {
                                case 99640:
                                    break;
                                case 110834:
                                    break;
                                case 111220:
                                    break;
                                case 118783:
                                    break;
                                case 3088960:
                                    break;
                                case 3447940:
                                    break;
                                case 3682393:
                                    break;
                            }
                        }
                        d.d(fVar, "Unable to find valid application type for mime type: " + str);
                        return false;
                    }
                    break;
            }
        }
        d.d(fVar, "Unable to find valid type for mime type: " + str);
        return false;
    }

    private final int verifyFileSize(File file) throws IOException {
        long length = file.length();
        long jFreeMemory = Runtime.getRuntime().freeMemory();
        f fVar = g.UTIL;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("File size: ");
        long j = StreamSearcher.MAX_PATTERN_LENGTH;
        long j2 = length / j;
        sb2.append(j2);
        sb2.append(" kb. Memory available: ");
        long j3 = jFreeMemory / j;
        sb2.append(j3);
        sb2.append(" kb.");
        d.b(fVar, sb2.toString());
        if (length <= 15728640 || length <= jFreeMemory + ((long) 1048576)) {
            return (int) length;
        }
        throw new IOException(file.getName() + " file size too large: " + j2 + " kb. Memory available: " + j3 + " kb. File size must be under 15MB");
    }

    public final boolean containsFiles(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return getFileSystem().containsFile(path);
    }

    @Nullable
    public final Message.Attachment createLocalStoredAttachment(@NotNull Activity activity, @NotNull String uriString, @NotNull String nonce) throws Throwable {
        Throwable th;
        FileUtil fileUtil;
        InputStream inputStream;
        InputStream inputStreamOpenInputStream;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Uri uri = Uri.parse(uriString);
        InputStream inputStream2 = null;
        String strGenerateCacheFilePathFromNonceOrPrefix = generateCacheFilePathFromNonceOrPrefix(activity, nonce, uri != null ? uri.getLastPathSegment() : null);
        Uri uri2 = Uri.parse(uriString);
        Intrinsics.checkNotNullExpressionValue(uri2, "parse(uriString)");
        String mimeTypeFromUri = getMimeTypeFromUri(activity, uri2);
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String extensionFromMimeType = singleton.getExtensionFromMimeType(mimeTypeFromUri);
        if (extensionFromMimeType == null) {
            extensionFromMimeType = MimeTypeMap.getFileExtensionFromUrl(uriString);
        }
        if (mimeTypeFromUri == null && extensionFromMimeType != null) {
            mimeTypeFromUri = singleton.getMimeTypeFromExtension(extensionFromMimeType);
        }
        String str = mimeTypeFromUri;
        if (extensionFromMimeType != null && extensionFromMimeType.length() != 0) {
            strGenerateCacheFilePathFromNonceOrPrefix = strGenerateCacheFilePathFromNonceOrPrefix + '.' + extensionFromMimeType;
        }
        String str2 = strGenerateCacheFilePathFromNonceOrPrefix;
        if (uri != null) {
            try {
                inputStreamOpenInputStream = activity.getContentResolver().openInputStream(uri);
            } catch (FileNotFoundException unused) {
                fileUtil = this;
                inputStream = null;
                fileUtil.ensureClosed(inputStream);
                return null;
            } catch (Throwable th2) {
                th = th2;
                fileUtil = this;
                fileUtil.ensureClosed(inputStream2);
                throw th;
            }
        } else {
            inputStreamOpenInputStream = null;
        }
        fileUtil = this;
        try {
            Message.Attachment attachmentCreateLocalStoredAttachmentFile = fileUtil.createLocalStoredAttachmentFile(activity, inputStreamOpenInputStream, uriString, str2, str);
            fileUtil.ensureClosed(inputStreamOpenInputStream);
            return attachmentCreateLocalStoredAttachmentFile;
        } catch (FileNotFoundException unused2) {
            inputStream = inputStreamOpenInputStream;
            fileUtil.ensureClosed(inputStream);
            return null;
        } catch (Throwable th3) {
            th = th3;
            inputStream2 = inputStreamOpenInputStream;
            fileUtil.ensureClosed(inputStream2);
            throw th;
        }
    }

    @Nullable
    public final Message.Attachment createLocalStoredAttachmentFile(@NotNull Activity activity, @Nullable InputStream inputStream, @NotNull String sourceUri, @NotNull String localFilePath, @Nullable String mimeType) throws Throwable {
        Throwable th;
        IOException iOException;
        BufferedInputStream bufferedInputStream;
        FileOutputStream fileOutputStream;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sourceUri, "sourceUri");
        Intrinsics.checkNotNullParameter(localFilePath, "localFilePath");
        Closeable closeable = null;
        try {
            if (inputStream == null) {
                return null;
            }
            try {
                System.gc();
                File file = new File(localFilePath);
                if (file.exists()) {
                    file.delete();
                }
                bufferedInputStream = new BufferedInputStream(inputStream);
                try {
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        if (isMimeTypeImage(mimeType)) {
                            Bitmap bitmapCreateScaledBitmapFromLocalImageSource = ImageUtil.INSTANCE.createScaledBitmapFromLocalImageSource(activity, inputStream, sourceUri);
                            if (bitmapCreateScaledBitmapFromLocalImageSource != null) {
                                bitmapCreateScaledBitmapFromLocalImageSource.compress(Bitmap.CompressFormat.JPEG, 95, fileOutputStream);
                            }
                            if (bitmapCreateScaledBitmapFromLocalImageSource != null) {
                                bitmapCreateScaledBitmapFromLocalImageSource.recycle();
                            }
                        } else {
                            try {
                                ByteStreamsKt.copyTo$default(bufferedInputStream, fileOutputStream, 0, 2, (Object) null);
                                CloseableKt.closeFinally(bufferedInputStream, (Throwable) null);
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    CloseableKt.closeFinally(bufferedInputStream, th2);
                                    throw th3;
                                }
                            }
                        }
                        long length = file.length();
                        if (!isValidFile(length, mimeType)) {
                            file.delete();
                            ensureClosed(bufferedInputStream);
                            ensureClosed(fileOutputStream);
                            System.gc();
                            return null;
                        }
                        d.l(g.UTIL, "File successfully saved, size = " + (length / ((long) StreamSearcher.MAX_PATTERN_LENGTH)) + "kb");
                        ensureClosed(bufferedInputStream);
                        ensureClosed(fileOutputStream);
                        System.gc();
                        return new Message.Attachment(n.a(), mimeType, length, null, sourceUri, localFilePath, 0.0d, getFileName(activity, sourceUri, mimeType), false, 328, null);
                    } catch (IOException e) {
                        iOException = e;
                        d.e(g.UTIL, "Error creating local copy of file attachment.", iOException);
                    }
                } catch (IOException e2) {
                    iOException = e2;
                    fileOutputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    closeable = bufferedInputStream;
                    ensureClosed(closeable);
                    ensureClosed(null);
                    System.gc();
                    throw th;
                }
            } catch (IOException e3) {
                iOException = e3;
                bufferedInputStream = null;
                fileOutputStream = null;
            } catch (Throwable th5) {
                th = th5;
                ensureClosed(closeable);
                ensureClosed(null);
                System.gc();
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    public final void deleteFile(@Nullable String filePath) {
        if (filePath == null || StringsKt.isBlank(filePath)) {
            return;
        }
        File file = new File(filePath);
        if (file.exists()) {
            file.delete();
        }
    }

    public final void deleteUnrecoverableStorageFiles(@NotNull File fileOrDirectory) {
        Intrinsics.checkNotNullParameter(fileOrDirectory, "fileOrDirectory");
        try {
            if (fileOrDirectory.isDirectory()) {
                File[] fileArrListFiles = fileOrDirectory.listFiles();
                if (fileArrListFiles == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                for (File file : fileArrListFiles) {
                    Intrinsics.checkNotNullExpressionValue(file, "child");
                    deleteUnrecoverableStorageFiles(file);
                }
            }
            d.b(g.a.c(), "File/directory to be deleted " + fileOrDirectory.getName());
            fileOrDirectory.delete();
        } catch (Exception e) {
            d.e(g.a.c(), "Exception while trying to delete unrecoverable Conversation data files", e);
        }
    }

    public final void ensureClosed(@Nullable Closeable stream) {
        if (stream != null) {
            try {
                if (stream instanceof OutputStream) {
                    ((OutputStream) stream).flush();
                }
                stream.close();
            } catch (IOException e) {
                d.e(g.UTIL, "Exception while closing stream", e);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    /* JADX WARN: Instruction removed from duplicated block: B:7:0x0023, please report this as an issue */
    @NotNull
    public final String generateCacheFilePathFromNonceOrPrefix(@NotNull Context activity, @NotNull String nonce, @Nullable String prefix) {
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        if (prefix != null) {
            str = prefix + '-' + nonce;
            if (str == null) {
                str = "apptentive-api-file-" + nonce;
            }
        } else {
            str = "apptentive-api-file-" + nonce;
        }
        String path = new File(getDiskCacheDir(activity), str).getPath();
        Intrinsics.checkNotNullExpressionValue(path, "cacheFile.path");
        return path;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    @NotNull
    public final String getDraftStorageName() throws p {
        ApptentiveKitSDKState apptentiveKitSDKState = ApptentiveKitSDKState.INSTANCE;
        apptentiveKitSDKState.getSharedPrefDataStore().g("com.apptentive.sdk.messagecenter.draft", 0);
        ConversationCredentialProvider conversationCredentialProvider = apptentiveKitSDKState.getConversationCredentialProvider();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("com.apptentive.sdk.messagecenter.draft");
        String conversationId = conversationCredentialProvider.getConversationId();
        sb2.append(conversationId != null ? EncryptionUtilsKt.sha256(conversationId) : null);
        return sb2.toString();
    }

    @NotNull
    public final File getInternalDir(@NotNull String path, boolean createIfNecessary) {
        Intrinsics.checkNotNullParameter(path, "path");
        return getFileSystem().getInternalDir(path, createIfNecessary);
    }

    public final boolean hasOldConversationStorage() {
        return getFileSystem().hasOldConversationFile();
    }

    public final boolean isConversationCacheStoredInLegacyFormat(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return StringsKt.contains$default(filePath, "apptentive/conversations", false, 2, (Object) null);
    }

    public final boolean isMimeTypeImage(@Nullable String mimeType) {
        if (mimeType == null || StringsKt.isBlank(mimeType)) {
            return false;
        }
        String strSubstring = mimeType.substring(0, StringsKt.indexOf$default(mimeType, "/", 0, false, 6, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return StringsKt.equals(strSubstring, "Image", true);
    }

    @NotNull
    public final byte[] readFile(@NotNull File file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        byte[] bArr = new byte[verifyFileSize(file)];
        verifyAllDataRead(file, bArr, readFile(file, bArr));
        return bArr;
    }

    @NotNull
    public final byte[] readFileData(@NotNull String fileLocation) throws Exception {
        Intrinsics.checkNotNullParameter(fileLocation, "fileLocation");
        try {
            return readFile(new File(fileLocation));
        } catch (Exception e) {
            d.e(g.UTIL, "Exception reading file", e);
            throw e;
        }
    }

    public final void verifyAllDataRead(@NotNull File file, @NotNull byte[] data, int read) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(data, "data");
        if (read == data.length) {
            return;
        }
        throw new IOException("Expected to read " + data.length + " bytes from file " + file.getName() + " but got only " + read + " bytes from file.");
    }

    public final void writeFileData(@NotNull String fileLocation, @NotNull byte[] data) throws IOException {
        Intrinsics.checkNotNullParameter(fileLocation, "fileLocation");
        Intrinsics.checkNotNullParameter(data, "data");
        FileOutputStream fileOutputStream = new FileOutputStream(new File(fileLocation));
        try {
            try {
                fileOutputStream.write(data);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                ensureClosed(fileOutputStream);
            } catch (Exception e) {
                d.e(g.UTIL, "Exception writing file", e);
            } finally {
                ensureClosed(fileOutputStream);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileOutputStream, th);
                throw th2;
            }
        }
    }

    private final int readFile(File file, byte[] data) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            try {
                try {
                    int i = fileInputStream.read(data);
                    CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                    ensureClosed(fileInputStream);
                    return i;
                } catch (Throwable th) {
                    ensureClosed(fileInputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(fileInputStream, th2);
                    throw th3;
                }
            }
        } catch (Exception e) {
            d.e(g.UTIL, "Exception reading file", e);
            throw e;
        }
    }
}
