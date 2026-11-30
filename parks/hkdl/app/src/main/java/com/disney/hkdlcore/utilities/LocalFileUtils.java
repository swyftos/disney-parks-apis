package com.disney.hkdlcore.utilities;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlcore.constants.CoreConstant;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\"\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0005¨\u0006\u0013"}, d2 = {"Lcom/disney/hkdlcore/utilities/LocalFileUtils;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "readFile", C4Constants.LogDomain.DEFAULT, "context", "Landroid/content/Context;", "resourcePath", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager$ResourcePath;", "writeFile", C4Constants.LogDomain.DEFAULT, "fileName", MethodChannelParams.DATA, "deleteFile", C4Constants.LogDomain.DEFAULT, "storageFolderName", "deleteDownloadedResources", "deleteOldFile", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nLocalFileUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalFileUtils.kt\ncom/disney/hkdlcore/utilities/LocalFileUtils\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,116:1\n13805#2,2:117\n*S KotlinDebug\n*F\n+ 1 LocalFileUtils.kt\ncom/disney/hkdlcore/utilities/LocalFileUtils\n*L\n94#1:117,2\n*E\n"})
public final class LocalFileUtils {
    public static final int $stable = 0;
    public static final LocalFileUtils INSTANCE = new LocalFileUtils();

    private LocalFileUtils() {
    }

    public static /* synthetic */ boolean deleteFile$default(LocalFileUtils localFileUtils, Context context, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = CoreConstant.DOWNLOADED_RESOURCES;
        }
        return localFileUtils.deleteFile(context, str, str2);
    }

    public final boolean deleteDownloadedResources(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            File file = new File(context.getFilesDir(), CoreConstant.DOWNLOADED_RESOURCES);
            if (!file.exists() || !file.canWrite()) {
                return false;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    file2.delete();
                }
            }
            return file.delete() && !file.exists();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable th2 = Result.exceptionOrNull-impl(Result.constructor-impl(ResultKt.createFailure(th)));
            if (th2 == null) {
                return true;
            }
            th2.getMessage();
            return false;
        }
    }

    public final boolean deleteFile(Context context, String fileName, String storageFolderName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        try {
            Result.Companion companion = Result.Companion;
            String str = (storageFolderName == null || !StringsKt.isBlank(storageFolderName)) ? "downloaded_resources/" : C4Constants.LogDomain.DEFAULT;
            File filesDir = context.getFilesDir();
            String lowerCase = (str + fileName).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            File file = new File(filesDir, lowerCase);
            if (file.exists() && file.canWrite()) {
                return file.delete() && !file.exists();
            }
            return false;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable th2 = Result.exceptionOrNull-impl(Result.constructor-impl(ResultKt.createFailure(th)));
            if (th2 != null) {
                th2.getMessage();
            }
            return false;
        }
    }

    public final boolean deleteOldFile(Context context, String fileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        String lowerCase = fileName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return deleteFile(context, lowerCase, C4Constants.LogDomain.DEFAULT);
    }

    public final String readFile(Context context, String resourcePath) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
        try {
            Result.Companion companion = Result.Companion;
            File filesDir = context.getFilesDir();
            String lowerCase = ("downloaded_resources/" + HKDLCommonResourceManager.ResourcePath.INSTANCE.getFileNameFromString(resourcePath)).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            obj = Result.constructor-impl(FilesKt.readText(new File(filesDir, lowerCase), Charsets.UTF_8));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isSuccess-impl(obj)) {
            HKDLCommonResourceManager.ResourcePath.INSTANCE.getFileNameFromString(resourcePath);
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.toString();
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (String) obj;
    }

    public final void writeFile(Context context, String fileName, String data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(data, MethodChannelParams.DATA);
        File filesDir = context.getFilesDir();
        File file = new File(filesDir, CoreConstant.DOWNLOADED_RESOURCES);
        if (!file.exists()) {
            file.mkdirs();
        }
        String lowerCase = ("downloaded_resources/" + fileName).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        FilesKt.writeText$default(new File(filesDir, lowerCase), data, (Charset) null, 2, (Object) null);
    }

    public final String readFile(Context context, HKDLCommonResourceManager.ResourcePath resourcePath) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
        try {
            Result.Companion companion = Result.Companion;
            File filesDir = context.getFilesDir();
            String lowerCase = ("downloaded_resources/" + resourcePath.getFileName()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            obj = Result.constructor-impl(FilesKt.readText(new File(filesDir, lowerCase), Charsets.UTF_8));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isSuccess-impl(obj)) {
            resourcePath.getFileName();
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.toString();
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (String) obj;
    }
}
