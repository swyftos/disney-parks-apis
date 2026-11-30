package ak;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class sa {

    @NotNull
    public final byte[] a;

    @NotNull
    public final String b;

    public sa(@NotNull String str, @NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "payload");
        Intrinsics.checkNotNullParameter(str, "url");
        this.a = bArr;
        this.b = str;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(sa.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.contentsquare.android.internal.features.sessionreplay.processing.dispatcher.BatchContainer");
        sa saVar = (sa) obj;
        return Arrays.equals(this.a, saVar.a) && Intrinsics.areEqual(this.b, saVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Arrays.hashCode(this.a) * 31);
    }

    @NotNull
    public final String toString() {
        return "BatchContainer(payload=" + Arrays.toString(this.a) + ", url=" + this.b + ')';
    }
}
