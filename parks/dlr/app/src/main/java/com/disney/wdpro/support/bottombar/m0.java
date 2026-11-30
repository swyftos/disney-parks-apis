package com.disney.wdpro.support.bottombar;

import androidx.core.view.l1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/support/bottombar/m0;", "", "<init>", "()V", "Landroidx/core/view/l1;", "originalInsets", "", "navBarInsetPx", "a", "(Landroidx/core/view/l1;I)Landroidx/core/view/l1;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class m0 {
    public static final int $stable = 0;

    @NotNull
    public static final m0 INSTANCE = new m0();

    private m0() {
    }

    @NotNull
    public final l1 a(@NotNull l1 originalInsets, int navBarInsetPx) {
        Intrinsics.checkNotNullParameter(originalInsets, "originalInsets");
        m4.e eVarG = originalInsets.g(l1.r.i());
        Intrinsics.checkNotNullExpressionValue(eVarG, "getInsets(...)");
        m4.e eVarG2 = originalInsets.g(l1.r.d());
        Intrinsics.checkNotNullExpressionValue(eVarG2, "getInsets(...)");
        l1 l1VarA = new l1.a(originalInsets).b(l1.r.i(), m4.e.c(eVarG.a, eVarG.b, eVarG.c, Math.max(eVarG.d, navBarInsetPx))).b(l1.r.d(), eVarG2).a();
        Intrinsics.checkNotNullExpressionValue(l1VarA, "build(...)");
        return l1VarA;
    }
}
