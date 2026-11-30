package com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "", "getFlowType", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamTransactionFlowType;", "setInitialRoute", "", "route", "", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PamFlowTypeRepository {
    @NotNull
    PamTransactionFlowType getFlowType();

    void setInitialRoute(@NotNull String route);
}
