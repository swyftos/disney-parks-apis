package com.adobe.marketing.mobile.assurance.internal.ui.quickconnect;

import androidx.compose.runtime.MutableState;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceSessionStatusListener;
import com.adobe.marketing.mobile.assurance.internal.ui.common.ConnectionState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuickConnectViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u000b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/AssuranceStatusListenerWrapper;", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceSessionStatusListener;", "quickConnectState", "Landroidx/compose/runtime/MutableState;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/common/ConnectionState;", "(Landroidx/compose/runtime/MutableState;)V", "onSessionConnected", "", "onSessionDisconnected", AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR, "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceConnectionError;", "onSessionTerminated", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AssuranceStatusListenerWrapper implements AssuranceSessionStatusListener {
    private final MutableState<ConnectionState> quickConnectState;

    public AssuranceStatusListenerWrapper(MutableState<ConnectionState> mutableState) {
        Intrinsics.checkNotNullParameter(mutableState, "quickConnectState");
        this.quickConnectState = mutableState;
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssuranceSessionStatusListener
    public void onSessionConnected() {
        this.quickConnectState.setValue(ConnectionState.Connected.INSTANCE);
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssuranceSessionStatusListener
    public void onSessionDisconnected(AssuranceConstants.AssuranceConnectionError error) {
        this.quickConnectState.setValue(new ConnectionState.Disconnected(error));
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssuranceSessionStatusListener
    public void onSessionTerminated(AssuranceConstants.AssuranceConnectionError error) {
        this.quickConnectState.setValue(new ConnectionState.Disconnected(error));
    }
}
