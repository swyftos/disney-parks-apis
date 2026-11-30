package com.disney.wdpro.eservices_ui.commons.utils;

import android.content.Context;
import com.disney.wdpro.eservices_ui.key.actions.ActivationAction;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/FileSaverUtil;", "", "<init>", "()V", "saveFile", "", "context", "Landroid/content/Context;", ActivationAction.CONTENT, "", "filename", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FileSaverUtil {

    @NotNull
    public static final FileSaverUtil INSTANCE = new FileSaverUtil();

    private FileSaverUtil() {
    }

    @Nullable
    public final String saveFile(@NotNull Context context, @NotNull byte[] content, @NotNull String filename) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, ActivationAction.CONTENT);
        Intrinsics.checkNotNullParameter(filename, "filename");
        try {
            File file = new File(context.getFilesDir(), filename);
            FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput(filename, 0);
            try {
                fileOutputStreamOpenFileOutput.write(content);
                fileOutputStreamOpenFileOutput.close();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStreamOpenFileOutput, (Throwable) null);
                return file.getPath();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStreamOpenFileOutput, th);
                    throw th2;
                }
            }
        } catch (FileNotFoundException | IOException unused) {
            return null;
        }
    }
}
