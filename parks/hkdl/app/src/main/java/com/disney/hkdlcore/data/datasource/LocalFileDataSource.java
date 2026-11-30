package com.disney.hkdlcore.data.datasource;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlcore.utilities.LocalFileUtils;
import java.io.File;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ\u0018\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/hkdlcore/data/datasource/LocalFileDataSource;", C4Constants.LogDomain.DEFAULT, "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "writeFile", C4Constants.LogDomain.DEFAULT, "fileName", C4Constants.LogDomain.DEFAULT, MethodChannelParams.DATA, "readFile", "removeFile", "removeDownloadedResources", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LocalFileDataSource {
    public static final int $stable = 8;
    private final Context context;

    @Inject
    public LocalFileDataSource(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final String readFile(Context context, String fileName) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        try {
            Result.Companion companion = Result.Companion;
            File filesDir = context.getFilesDir();
            String lowerCase = ("downloaded_resources/" + fileName).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            obj = Result.constructor-impl(FilesKt.readText(new File(filesDir, lowerCase), Charsets.UTF_8));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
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

    public final void removeDownloadedResources() {
        LocalFileUtils.INSTANCE.deleteDownloadedResources(this.context);
    }

    public final void removeFile(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        LocalFileUtils localFileUtils = LocalFileUtils.INSTANCE;
        LocalFileUtils.deleteFile$default(localFileUtils, this.context, fileName, null, 4, null);
        localFileUtils.deleteOldFile(this.context, fileName);
    }

    public final void writeFile(String fileName, String data) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(data, MethodChannelParams.DATA);
        LocalFileUtils.INSTANCE.writeFile(this.context, fileName, data);
    }
}
