package com.amplitude.android;

import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a%\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"autocaptureOptions", "", "Lcom/amplitude/android/AutocaptureOption;", "init", "Lkotlin/Function1;", "Lcom/amplitude/android/AutocaptureOptionsBuilder;", "", "Lkotlin/ExtensionFunctionType;", "android_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AutocaptureOptionsKt {
    @NotNull
    public static final Set<AutocaptureOption> autocaptureOptions(@NotNull Function1<? super AutocaptureOptionsBuilder, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "init");
        AutocaptureOptionsBuilder autocaptureOptionsBuilder = new AutocaptureOptionsBuilder();
        function1.invoke(autocaptureOptionsBuilder);
        return autocaptureOptionsBuilder.build();
    }
}
