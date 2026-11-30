package com.disney.wdpro.ma.orion.ui.dead_end.di;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/dead_end/di/OrionDeadEndSubcomponentBuilderProvider;", "", "deadEndSubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/dead_end/di/OrionDeadEndSubcomponent$Builder;", "getDeadEndSubcomponentBuilder", "()Lcom/disney/wdpro/ma/orion/ui/dead_end/di/OrionDeadEndSubcomponent$Builder;", "setDeadEndSubcomponentBuilder", "(Lcom/disney/wdpro/ma/orion/ui/dead_end/di/OrionDeadEndSubcomponent$Builder;)V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionDeadEndSubcomponentBuilderProvider {
    @NotNull
    OrionDeadEndSubcomponent.Builder getDeadEndSubcomponentBuilder();

    void setDeadEndSubcomponentBuilder(@NotNull OrionDeadEndSubcomponent.Builder builder);
}
