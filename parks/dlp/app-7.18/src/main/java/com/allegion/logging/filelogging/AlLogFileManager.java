package com.allegion.logging.filelogging;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import com.allegion.logging.AlLog;
import com.allegion.logging.utility.ZippingUtil;
import java.io.File;
import java.nio.file.Paths;
import java.util.Date;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u0004¨\u0006\u000b"}, d2 = {"Lcom/allegion/logging/filelogging/AlLogFileManager;", "", "()V", "getZipFilePath", "", "fileName", "getZippedLogFiles", "Ljava/io/File;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Context;", "Companion", "AlLogging_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlLogFileManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String LOG_FILES_DIR = "file_log";

    @NotNull
    private static final String ZIP_EXTENSION = ".zip";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/allegion/logging/filelogging/AlLogFileManager$Companion;", "", "()V", "LOG_FILES_DIR", "", "getLOG_FILES_DIR", "()Ljava/lang/String;", "ZIP_EXTENSION", "getZIP_EXTENSION", "AlLogging_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final String getLOG_FILES_DIR() {
            return AlLogFileManager.LOG_FILES_DIR;
        }

        @NotNull
        public final String getZIP_EXTENSION() {
            return AlLogFileManager.ZIP_EXTENSION;
        }
    }

    public static /* synthetic */ File getZippedLogFiles$default(AlLogFileManager alLogFileManager, Context context, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = new Date().toString();
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        }
        return alLogFileManager.getZippedLogFiles(context, str);
    }

    @NotNull
    public final File getZippedLogFiles(@NotNull Context context, @NotNull String fileName) {
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Objects.requireNonNull(context);
        String str = File.separator;
        File zippedFile = ZippingUtil.INSTANCE.getZippedFile(str + context.getFilesDir().getPath() + str + LOG_FILES_DIR, context.getFilesDir().getPath() + str + fileName + ZIP_EXTENSION);
        if (zippedFile.exists() && zippedFile.length() > 0) {
            return zippedFile;
        }
        if (zippedFile.exists() && zippedFile.delete()) {
            AlLog.e("Partial zip file created - [DELETED]", new Object[0]);
        }
        throw new RuntimeException("Failed to perform action. Please try again later.");
    }

    @NotNull
    public final String getZipFilePath(@NotNull String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return Paths.get("", new String[0]).toAbsolutePath() + File.separator + fileName;
    }
}
