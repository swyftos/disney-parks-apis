package yj;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class qc implements m6 {
    public final String a;

    public qc(i0 i0Var, String str) {
        Intrinsics.checkNotNullParameter(i0Var, "descriptor");
        Intrinsics.checkNotNullParameter(str, "eventWebViewTargetPath");
        String str2 = i0Var.a;
        this.a = i0Var.b + "|webview|" + str;
    }

    @Override // yj.m6
    public final String a() {
        return this.a;
    }
}
