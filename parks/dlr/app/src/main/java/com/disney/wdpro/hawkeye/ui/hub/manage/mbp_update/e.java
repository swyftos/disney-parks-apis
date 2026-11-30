package com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H¦@¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/e;", "", "Llt/a;", "mbpHub", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeUpdateType$AssetAndFirmwareUpdate;", "updateConfig", "Lxq/a$b$a;", "mbpConfiguration", "", "b", "(Llt/a;Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeUpdateType$AssetAndFirmwareUpdate;Lxq/a$b$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/d;", "a", "()Lkotlinx/coroutines/flow/StateFlow;", "currentStateFlow", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface e {
    @NotNull
    StateFlow<d> a();

    @Nullable
    Object b(@NotNull lt.a aVar, @NotNull HawkeyeUpdateType.AssetAndFirmwareUpdate assetAndFirmwareUpdate, @NotNull xq.a.b.a aVar2, @NotNull Continuation<? super Unit> continuation);
}
