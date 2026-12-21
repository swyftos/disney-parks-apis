package expo.modules.intentlauncher.exceptions;

import expo.modules.kotlin.exception.CodedException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lexpo/modules/intentlauncher/exceptions/PackageNotFoundException;", "Lexpo/modules/kotlin/exception/CodedException;", "packageName", "", "<init>", "(Ljava/lang/String;)V", "expo-intent-launcher_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PackageNotFoundException extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackageNotFoundException(@NotNull String packageName) {
        super("Package not found: " + packageName, null, 2, null);
        Intrinsics.checkNotNullParameter(packageName, "packageName");
    }
}
