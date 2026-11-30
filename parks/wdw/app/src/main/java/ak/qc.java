package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class qc implements m6 {

    @NotNull
    public final String a;

    public qc(@NotNull i0 i0Var, @NotNull String str) {
        Intrinsics.checkNotNullParameter(i0Var, "descriptor");
        Intrinsics.checkNotNullParameter(str, "eventWebViewTargetPath");
        String str2 = i0Var.a;
        this.a = i0Var.b + "|webview|" + str;
    }

    @Override // ak.m6
    @NotNull
    public final String a() {
        return this.a;
    }
}
