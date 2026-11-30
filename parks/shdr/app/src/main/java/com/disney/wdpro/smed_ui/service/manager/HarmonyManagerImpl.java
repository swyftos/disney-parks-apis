package com.disney.wdpro.smed_ui.service.manager;

import com.disney.wdpro.smed_ui.service.business.HarmonyApiClient;
import com.disney.wdpro.smed_ui.service.model.LuckyDrawHistoryResponse;
import com.disney.wdpro.smed_ui.service.model.LuckyDrawResultResponse;
import com.disney.wdpro.smed_ui.utils.HarmonyConstantsKt;
import java.io.IOException;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class HarmonyManagerImpl implements HarmonyManager {
    private HarmonyApiClient apiClient;

    @Inject
    public HarmonyManagerImpl(HarmonyApiClient harmonyApiClient) {
        this.apiClient = harmonyApiClient;
    }

    @Override // com.disney.wdpro.smed_ui.service.manager.HarmonyManager
    public HarmonyManager.LuckyDrawCurrentEvent getLuckyDrawCurrent(final String str) {
        return (HarmonyManager.LuckyDrawCurrentEvent) new HarmonyManagerWrapper(HarmonyManager.LuckyDrawCurrentEvent.class, new HarmonyManagerWrapper.HttpExecutor<LuckyDrawHistoryResponse>() { // from class: com.disney.wdpro.smed_ui.service.manager.HarmonyManagerImpl.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.wdpro.smed_ui.service.manager.HarmonyManagerWrapper.HttpExecutor
            public LuckyDrawHistoryResponse execute() throws Exception {
                return HarmonyManagerImpl.this.apiClient.getLuckyDrawHistory(str, HarmonyConstantsKt.QUERY_HISTORY_KEY, "false");
            }
        }).execute();
    }

    @Override // com.disney.wdpro.smed_ui.service.manager.HarmonyManager
    public HarmonyManager.LuckyDrawHistoryEvent getLuckyDrawHistory(final String str) {
        return (HarmonyManager.LuckyDrawHistoryEvent) new HarmonyManagerWrapper(HarmonyManager.LuckyDrawHistoryEvent.class, new HarmonyManagerWrapper.HttpExecutor<LuckyDrawHistoryResponse>() { // from class: com.disney.wdpro.smed_ui.service.manager.HarmonyManagerImpl.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.wdpro.smed_ui.service.manager.HarmonyManagerWrapper.HttpExecutor
            public LuckyDrawHistoryResponse execute() throws Exception {
                return HarmonyManagerImpl.this.apiClient.getLuckyDrawHistory(str, HarmonyConstantsKt.QUERY_HISTORY_KEY, "true");
            }
        }).execute();
    }

    @Override // com.disney.wdpro.smed_ui.service.manager.HarmonyManager
    public HarmonyManager.LuckyDrawResultEvent getLuckyDrawResult(final String str, final String str2) {
        return (HarmonyManager.LuckyDrawResultEvent) new HarmonyManagerWrapper(HarmonyManager.LuckyDrawResultEvent.class, new HarmonyManagerWrapper.HttpExecutor<LuckyDrawResultResponse>() { // from class: com.disney.wdpro.smed_ui.service.manager.HarmonyManagerImpl.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.wdpro.smed_ui.service.manager.HarmonyManagerWrapper.HttpExecutor
            public LuckyDrawResultResponse execute() throws Exception {
                return HarmonyManagerImpl.this.apiClient.getLuckyDrawResult(str, str2);
            }
        }).execute();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.midichlorian.CacheContextModifier
    public HarmonyManager noCache() {
        return null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.midichlorian.CacheContextModifier
    public HarmonyManager preload() {
        return null;
    }

    @Override // com.disney.wdpro.smed_ui.service.manager.HarmonyManager
    public HarmonyManager.RunLuckyDrawEvent runLuckyDraw(String str, List list) throws IOException {
        return this.apiClient.runLuckyDraw(str, list);
    }
}
