package com.allegion.altranslation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\u001a\u001c\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0006\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002H\u0086\b¢\u0006\u0002\u0010\u0003\u001a\f\u0010\u0004\u001a\u00020\u0002*\u0004\u0018\u00010\u0005¨\u0006\u0006"}, d2 = {"parseJson", "T", "", "(Ljava/lang/String;)Ljava/lang/Object;", "toJson", "", "AlTranslation_release"}, k = 2, mv = {1, 1, 15})
public final class AlJsonKt {
    @NotNull
    public static final String toJson(@Nullable Object obj) {
        return AlJson.toJson(obj);
    }

    @Nullable
    public static final /* synthetic */ <T> T parseJson(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "$this$parseJson");
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) AlJson.parseJson(str, Object.class);
    }
}
