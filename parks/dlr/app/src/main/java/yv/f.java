package yv;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lyv/f;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "id", "<init>", "(Ljava/lang/String;)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f extends Exception {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(@NotNull String str) {
        super("There was a problem reading the battery state for the MB+ with id: " + str);
        Intrinsics.checkNotNullParameter(str, "id");
    }
}
