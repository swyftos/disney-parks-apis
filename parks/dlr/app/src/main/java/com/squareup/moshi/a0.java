package com.squareup.moshi;

import com.snap.camerakit.internal.n36;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0019\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Ljava/lang/reflect/Type;", "Ljava/lang/Class;", "a", "(Ljava/lang/reflect/Type;)Ljava/lang/Class;", "rawType", "moshi"}, k = 2, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class a0 {
    @NotNull
    public static final Class<?> a(@NotNull Type type) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        Class<?> clsG = z.g(type);
        Intrinsics.checkNotNullExpressionValue(clsG, "getRawType(this)");
        return clsG;
    }
}
