package com.segment.analytics.kotlin.core.utilities;

import com.urbanairship.actions.EnableFeatureAction;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"createDirectory", "", EnableFeatureAction.FEATURE_LOCATION, "Ljava/io/File;", "core"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "FileUtils")
public final class FileUtils {
    public static final void createDirectory(@NotNull File file) throws IOException {
        Intrinsics.checkNotNullParameter(file, EnableFeatureAction.FEATURE_LOCATION);
        if (file.exists() || file.mkdirs() || file.isDirectory()) {
            return;
        }
        throw new IOException("Could not create directory at " + file);
    }
}
