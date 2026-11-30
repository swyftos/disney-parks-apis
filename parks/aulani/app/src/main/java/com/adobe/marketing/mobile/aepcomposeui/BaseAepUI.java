package com.adobe.marketing.mobile.aepcomposeui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import com.adobe.marketing.mobile.aepcomposeui.state.AepCardUIState;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseAepUI.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0005B\u0017\b\u0004\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\u0006\u0010\u0007\u001a\u00028\u0001¢\u0006\u0002\u0010\bJ\r\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\rJ\r\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0013R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00028\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b\u0082\u0001\u0003\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/BaseAepUI;", "T", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "S", "Lcom/adobe/marketing/mobile/aepcomposeui/state/AepCardUIState;", "Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;", MessagingConstants.ContentCard.UIKeys.TEMPLATE, "state", "(Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;Lcom/adobe/marketing/mobile/aepcomposeui/state/AepCardUIState;)V", "_state", "Landroidx/compose/runtime/MutableState;", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "getState", "()Lcom/adobe/marketing/mobile/aepcomposeui/state/AepCardUIState;", "getTemplate", "()Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "updateState", "", "newState", "(Lcom/adobe/marketing/mobile/aepcomposeui/state/AepCardUIState;)V", "Lcom/adobe/marketing/mobile/aepcomposeui/ImageOnlyUI;", "Lcom/adobe/marketing/mobile/aepcomposeui/LargeImageUI;", "Lcom/adobe/marketing/mobile/aepcomposeui/SmallImageUI;", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class BaseAepUI<T extends AepUITemplate, S extends AepCardUIState> implements AepUI<T, S> {
    public static final int $stable = 0;
    private final MutableState<S> _state;
    private final T template;

    public /* synthetic */ BaseAepUI(AepUITemplate aepUITemplate, AepCardUIState aepCardUIState, DefaultConstructorMarker defaultConstructorMarker) {
        this(aepUITemplate, aepCardUIState);
    }

    private BaseAepUI(T t, S s) {
        this.template = t;
        this._state = SnapshotStateKt.mutableStateOf$default(s, (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.AepUI
    public void updateState(S newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        this._state.setValue(newState);
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.AepUI
    public T getTemplate() {
        return this.template;
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.AepUI
    public S getState() {
        return (S) this._state.getValue();
    }
}
