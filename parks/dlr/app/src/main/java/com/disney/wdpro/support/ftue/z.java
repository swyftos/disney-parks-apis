package com.disney.wdpro.support.ftue;

import android.content.Context;
import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\r\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0016¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/support/ftue/z;", "Lcom/disney/wdpro/support/ftue/c0;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Lkotlin/Function0;", "", "endListener", "b", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;)V", "d", "Landroid/content/Context;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class z extends c0 {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.support.ftue.c0
    public void b(@NotNull View view, @Nullable Function0<Unit> endListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        j4.w wVarE = e(new j4.q(), view, f(), 0.0f, endListener);
        wVarE.V(1000L);
        wVarE.w();
    }

    @Override // com.disney.wdpro.support.ftue.c0
    public void d(@NotNull View view, @Nullable Function0<Unit> endListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        j4.w wVarE = e(new j4.q(), view, 0.0f, f(), endListener);
        wVarE.V(1000L);
        wVarE.w();
    }
}
