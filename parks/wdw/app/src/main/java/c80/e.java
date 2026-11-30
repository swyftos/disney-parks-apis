package c80;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lc80/e;", "", "<init>", "()V", "", "b", "()[B", "dataBytes", "a", "([B)[B", "Companion", "self-encode-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e {

    @NotNull
    private static final byte[] WRITE_COMMAND_ONE = {61, 0, 0, 0, 0};

    @NotNull
    public final byte[] a(@NotNull byte[] dataBytes) {
        Intrinsics.checkNotNullParameter(dataBytes, "dataBytes");
        return new byte[]{(byte) dataBytes.length, 0, 0};
    }

    @NotNull
    public final byte[] b() {
        byte[] bArr = WRITE_COMMAND_ONE;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }
}
