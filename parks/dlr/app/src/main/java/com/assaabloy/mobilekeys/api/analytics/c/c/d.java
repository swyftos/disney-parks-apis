package com.assaabloy.mobilekeys.api.analytics.c.c;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface d {
    void a(@NotNull Function0<Unit> function0);

    void b(int i, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> function1);

    void e(@NotNull Function1<? super Continuation<? super Unit>, ? extends Object> function1);
}
