package com.google.android.recaptcha.internal;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzhg {

    @NotNull
    private final Function2 zza;

    public zzhg(@NotNull Function2 function2) {
        this.zza = function2;
    }

    @Nullable
    public final Object zza(@NotNull zzhk zzhkVar, @NotNull Continuation continuation) {
        return this.zza.invoke(zzhkVar, continuation);
    }
}
