package com.contentsquare.android.sdk;

import ch.qos.logback.core.CoreConstants;
import com.amazonaws.services.s3.internal.Constants;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class Q {

    @NotNull
    public final byte[] a;

    @NotNull
    public final String b;

    public Q(@NotNull String str, @NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "payload");
        Intrinsics.checkNotNullParameter(str, Constants.URL_ENCODING);
        this.a = bArr;
        this.b = str;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(Q.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.contentsquare.android.internal.features.sessionreplay.processing.dispatcher.BatchContainer");
        Q q = (Q) obj;
        return Arrays.equals(this.a, q.a) && Intrinsics.areEqual(this.b, q.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Arrays.hashCode(this.a) * 31);
    }

    @NotNull
    public final String toString() {
        return "BatchContainer(payload=" + Arrays.toString(this.a) + ", url=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
