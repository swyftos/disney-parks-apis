package expo.modules.network;

import expo.modules.kotlin.exception.CodedException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lexpo/modules/network/NetworkAccessException;", "Lexpo/modules/kotlin/exception/CodedException;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Exception;)V", "expo-network_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NetworkAccessException extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkAccessException(@NotNull Exception e) {
        super("Unable to access network information", e.getCause());
        Intrinsics.checkNotNullParameter(e, "e");
    }
}
