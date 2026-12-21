package com.amplitude.android.utilities;

import com.amplitude.common.Logger;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amplitude/android/utilities/ComposeUtils;", "", "<init>", "()V", "Lcom/amplitude/common/Logger;", "logger", "", "isComposeAvailable", "(Lcom/amplitude/common/Logger;)Z", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ComposeUtils {

    @NotNull
    public static final ComposeUtils INSTANCE = new ComposeUtils();

    private ComposeUtils() {
    }

    public static /* synthetic */ boolean isComposeAvailable$default(ComposeUtils composeUtils, Logger logger, int i, Object obj) {
        if ((i & 1) != 0) {
            logger = null;
        }
        return composeUtils.isComposeAvailable(logger);
    }

    public final boolean isComposeAvailable(@Nullable Logger logger) {
        LoadClass loadClass = LoadClass.INSTANCE;
        return loadClass.isClassAvailable("androidx.compose.ui.node.Owner", logger) && loadClass.isClassAvailable("com.amplitude.android.internal.locators.ComposeViewTargetLocator", logger);
    }
}
