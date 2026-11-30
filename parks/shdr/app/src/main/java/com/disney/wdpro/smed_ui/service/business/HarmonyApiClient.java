package com.disney.wdpro.smed_ui.service.business;

import com.disney.wdpro.smed_ui.service.manager.HarmonyManager;
import com.disney.wdpro.smed_ui.service.model.LuckyDrawHistoryResponse;
import com.disney.wdpro.smed_ui.service.model.LuckyDrawResultResponse;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public interface HarmonyApiClient {
    LuckyDrawHistoryResponse getLuckyDrawHistory(String str, String str2, String str3) throws IOException;

    LuckyDrawResultResponse getLuckyDrawResult(String str, String str2) throws IOException;

    HarmonyManager.RunLuckyDrawEvent runLuckyDraw(String str, List list) throws IOException;
}
