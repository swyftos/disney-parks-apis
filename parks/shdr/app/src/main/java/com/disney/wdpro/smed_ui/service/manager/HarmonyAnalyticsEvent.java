package com.disney.wdpro.smed_ui.service.manager;

import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsEvent;", "", "<init>", "()V", "PAGE_VIEW", "", "CTA_CLICK", "POPUP_VIEW", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HarmonyAnalyticsEvent {
    public static final String CTA_CLICK = "cta_click";
    public static final HarmonyAnalyticsEvent INSTANCE = new HarmonyAnalyticsEvent();
    public static final String PAGE_VIEW = "page_view";
    public static final String POPUP_VIEW = "popup_view";

    private HarmonyAnalyticsEvent() {
    }
}
