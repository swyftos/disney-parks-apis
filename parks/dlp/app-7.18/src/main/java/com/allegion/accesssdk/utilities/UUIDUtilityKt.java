package com.allegion.accesssdk.utilities;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"isEmpty", "", "Ljava/util/UUID;", "AccessSdk_prodRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class UUIDUtilityKt {
    public static final boolean isEmpty(@NotNull UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "<this>");
        return Intrinsics.areEqual(uuid, UUIDUtility.INSTANCE.empty());
    }
}
