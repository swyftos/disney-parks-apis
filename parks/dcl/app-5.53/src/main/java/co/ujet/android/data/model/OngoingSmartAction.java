package co.ujet.android.data.model;

import co.ujet.android.commons.libs.uson.SerializedName;
import co.ujet.android.smartaction.data.SmartActionType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class OngoingSmartAction {

    @SerializedName("agent")
    private boolean isAgentRequest;

    @SerializedName("smart_action_id")
    private int smartActionId;

    @SerializedName("type")
    private SmartActionType type;

    public OngoingSmartAction() {
    }

    public final int a() {
        return this.smartActionId;
    }

    public final SmartActionType b() {
        return this.type;
    }

    public final boolean c() {
        return this.isAgentRequest;
    }

    public OngoingSmartAction(int i, SmartActionType smartActionType, boolean z) {
        this.smartActionId = i;
        this.type = smartActionType;
        this.isAgentRequest = z;
    }
}
