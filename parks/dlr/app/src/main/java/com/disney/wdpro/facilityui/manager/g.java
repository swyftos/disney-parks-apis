package com.disney.wdpro.facilityui.manager;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/facilityui/manager/g;", "", "Lyn/c0;", "schedulesRepository", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Lyn/c0;Lkotlinx/coroutines/l0;)V", "Lyn/c0;", "Lkotlinx/coroutines/l0;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g {

    @NotNull
    private final kotlinx.coroutines.l0 ioDispatcher;

    @NotNull
    private final yn.c0 schedulesRepository;

    public g(@NotNull yn.c0 c0Var, @NotNull kotlinx.coroutines.l0 l0Var) {
        Intrinsics.checkNotNullParameter(c0Var, "schedulesRepository");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        this.schedulesRepository = c0Var;
        this.ioDispatcher = l0Var;
    }
}
