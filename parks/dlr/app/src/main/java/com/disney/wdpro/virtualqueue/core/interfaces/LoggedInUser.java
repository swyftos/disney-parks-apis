package com.disney.wdpro.virtualqueue.core.interfaces;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/interfaces/LoggedInUser;", "", "getLoggedInUserName", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface LoggedInUser {
    @Nullable
    Object getLoggedInUserName(@NotNull Continuation<? super String> continuation);
}
