package com.amplitude.android.utilities;

import com.amplitude.common.Logger;
import com.amplitude.common.android.LogcatLogger;
import com.amplitude.core.Amplitude;
import com.amplitude.core.LoggerProvider;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/amplitude/android/utilities/AndroidLoggerProvider;", "Lcom/amplitude/core/LoggerProvider;", "()V", "logger", "Lcom/amplitude/common/Logger;", "getLogger", "()Lcom/amplitude/common/Logger;", "logger$delegate", "Lkotlin/Lazy;", "amplitude", "Lcom/amplitude/core/Amplitude;", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidLoggerProvider implements LoggerProvider {

    /* JADX INFO: renamed from: logger$delegate, reason: from kotlin metadata */
    private final Lazy logger = LazyKt.lazy(new Function0() { // from class: com.amplitude.android.utilities.AndroidLoggerProvider$logger$2
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final LogcatLogger m219invoke() {
            return new LogcatLogger();
        }
    });

    private final Logger getLogger() {
        return (Logger) this.logger.getValue();
    }

    @Override // com.amplitude.core.LoggerProvider
    @NotNull
    public Logger getLogger(@NotNull Amplitude amplitude) {
        Intrinsics.checkNotNullParameter(amplitude, "amplitude");
        return getLogger();
    }
}
