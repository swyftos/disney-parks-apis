package com.adobe.marketing.mobile.aepcomposeui;

import com.adobe.marketing.mobile.aepcomposeui.state.AepCardUIState;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate;
import kotlin.Metadata;

/* JADX INFO: compiled from: AepUI.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u00020\u0005J\r\u0010\u0006\u001a\u00028\u0001H&¢\u0006\u0002\u0010\u0007J\r\u0010\b\u001a\u00028\u0000H&¢\u0006\u0002\u0010\tJ\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u0001H&¢\u0006\u0002\u0010\r\u0082\u0001\u0001\u000e¨\u0006\u000f"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;", "T", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "S", "Lcom/adobe/marketing/mobile/aepcomposeui/state/AepCardUIState;", "", "getState", "()Lcom/adobe/marketing/mobile/aepcomposeui/state/AepCardUIState;", "getTemplate", "()Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "updateState", "", "newState", "(Lcom/adobe/marketing/mobile/aepcomposeui/state/AepCardUIState;)V", "Lcom/adobe/marketing/mobile/aepcomposeui/SmallImageUI;", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface AepUI<T extends AepUITemplate, S extends AepCardUIState> {
    S getState();

    T getTemplate();

    void updateState(S newState);
}
