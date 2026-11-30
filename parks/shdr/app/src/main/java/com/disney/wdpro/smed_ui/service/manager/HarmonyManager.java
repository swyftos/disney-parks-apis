package com.disney.wdpro.smed_ui.service.manager;

import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.smed_ui.service.model.LuckyDrawHistoryResponse;
import com.disney.wdpro.smed_ui.service.model.LuckyDrawResultResponse;
import com.disney.wdpro.smed_ui.service.model.RunLuckyDrawResponse;
import com.disney.wdpro.support.remoteconfig.ResponseEvent;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public interface HarmonyManager extends CacheContextModifier<HarmonyManager> {

    public static class LuckyDrawCurrentEvent extends ResponseEvent<LuckyDrawHistoryResponse> {
    }

    public static class LuckyDrawHistoryEvent extends ResponseEvent<LuckyDrawHistoryResponse> {
    }

    public static class LuckyDrawResultEvent extends ResponseEvent<LuckyDrawResultResponse> {
    }

    public static class RunLuckyDrawEvent extends ResponseEvent<RunLuckyDrawResponse> {
    }

    @UIEvent
    LuckyDrawCurrentEvent getLuckyDrawCurrent(String str);

    @UIEvent
    LuckyDrawHistoryEvent getLuckyDrawHistory(String str);

    @UIEvent
    LuckyDrawResultEvent getLuckyDrawResult(String str, String str2);

    @UIEvent
    RunLuckyDrawEvent runLuckyDraw(String str, List list) throws IOException;
}
