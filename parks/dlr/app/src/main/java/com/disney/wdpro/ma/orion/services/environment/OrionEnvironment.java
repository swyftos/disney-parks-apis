package com.disney.wdpro.ma.orion.services.environment;

import com.disney.wdpro.ma.orion.services.ea.environment.OrionEaEnvironment;
import com.disney.wdpro.ma.orion.services.tipboard.environment.OrionTipBoardEnvironment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u00012\u00020\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0004H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/environment/OrionEnvironment;", "Lcom/disney/wdpro/ma/orion/services/tipboard/environment/OrionTipBoardEnvironment;", "Lcom/disney/wdpro/ma/orion/services/ea/environment/OrionEaEnvironment;", "getOrionVASBaseUrl", "", "getOrionVASTipBoardBaseUrl", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionEnvironment extends OrionTipBoardEnvironment, OrionEaEnvironment {
    @Override // com.disney.wdpro.ma.orion.services.ea.environment.OrionEaEnvironment
    @NotNull
    String getOrionVASBaseUrl();

    @Override // com.disney.wdpro.ma.orion.services.tipboard.environment.OrionTipBoardEnvironment
    @NotNull
    String getOrionVASTipBoardBaseUrl();
}
