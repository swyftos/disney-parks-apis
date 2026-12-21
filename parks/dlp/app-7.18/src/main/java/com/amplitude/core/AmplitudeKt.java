package com.amplitude.core;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Amplitude", "Lcom/amplitude/core/Amplitude;", "apiKey", "", "configs", "Lkotlin/Function1;", "Lcom/amplitude/core/Configuration;", "", "Lkotlin/ExtensionFunctionType;", "core"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AmplitudeKt {
    @NotNull
    public static final Amplitude Amplitude(@NotNull String str, @NotNull Function1<? super Configuration, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(function1, "configs");
        Configuration configuration = new Configuration(str, 0, 0, null, false, null, null, null, null, null, 0, false, null, null, null, null, 0L, null, null, null, null, null, null, 8388606, null);
        function1.invoke(configuration);
        return new Amplitude(configuration);
    }
}
