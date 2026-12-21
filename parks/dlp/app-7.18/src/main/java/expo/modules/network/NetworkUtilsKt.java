package expo.modules.network;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¨\u0006\u0003"}, d2 = {"frontPadWithZeros", "", "inputArray", "expo-network_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class NetworkUtilsKt {
    @NotNull
    public static final byte[] frontPadWithZeros(@NotNull byte[] inputArray) {
        Intrinsics.checkNotNullParameter(inputArray, "inputArray");
        byte[] bArr = {0, 0, 0, 0};
        System.arraycopy(inputArray, 0, bArr, 4 - inputArray.length, inputArray.length);
        return bArr;
    }
}
