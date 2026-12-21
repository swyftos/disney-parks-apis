package com.amplitude.android;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a/\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Amplitude", "Lcom/amplitude/android/Amplitude;", "apiKey", "", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Context;", "configs", "Lkotlin/Function1;", "Lcom/amplitude/android/Configuration;", "", "Lkotlin/ExtensionFunctionType;", "android_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AmplitudeKt {
    @NotNull
    public static final Amplitude Amplitude(@NotNull String str, @NotNull Context context, @NotNull Function1<? super Configuration, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(function1, "configs");
        Configuration configuration = new Configuration(str, context, 0, 0, null, false, null, null, null, null, null, 0, false, null, null, null, null, false, false, false, null, false, false, false, 0L, null, 0L, null, null, false, null, null, null, null, -4, 3, null);
        function1.invoke(configuration);
        return new Amplitude(configuration);
    }
}
