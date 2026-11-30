package com.adobe.marketing.mobile.aepcomposeui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import com.adobe.marketing.mobile.aepcomposeui.state.SmallImageCardUIState;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.SmallImageTemplate;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SmallImageUI.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0003H\u0016R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/SmallImageUI;", "Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/SmallImageTemplate;", "Lcom/adobe/marketing/mobile/aepcomposeui/state/SmallImageCardUIState;", MessagingConstants.ContentCard.UIKeys.TEMPLATE, "state", "(Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/SmallImageTemplate;Lcom/adobe/marketing/mobile/aepcomposeui/state/SmallImageCardUIState;)V", "_state", "Landroidx/compose/runtime/MutableState;", "getState", "getTemplate", "updateState", "", "newState", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SmallImageUI implements AepUI<SmallImageTemplate, SmallImageCardUIState> {
    public static final int $stable = 8;
    private final MutableState<SmallImageCardUIState> _state;
    private final SmallImageTemplate template;

    public SmallImageUI(SmallImageTemplate template, SmallImageCardUIState state) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(state, "state");
        this.template = template;
        this._state = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(state, null, 2, null);
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.AepUI
    public void updateState(SmallImageCardUIState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        this._state.setValue(newState);
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.AepUI
    public SmallImageTemplate getTemplate() {
        return this.template;
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.AepUI
    public SmallImageCardUIState getState() {
        return this._state.getValue();
    }
}
