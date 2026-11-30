package com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J0\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H¦@¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/h;", "", "Llt/a;", "mbpHub", "", "firmwareVersion", "firmwareUrl", "Lxq/a$b$a;", "mbpConfiguration", "", "a", "(Llt/a;Ljava/lang/String;Ljava/lang/String;Lxq/a$b$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/g;", "getCurrentState", "()Lkotlinx/coroutines/flow/StateFlow;", "currentState", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface h {
    @Nullable
    Object a(@NotNull lt.a aVar, @NotNull String str, @NotNull String str2, @NotNull xq.a.b.a aVar2, @NotNull Continuation<? super Unit> continuation);

    @NotNull
    StateFlow<g> getCurrentState();
}
