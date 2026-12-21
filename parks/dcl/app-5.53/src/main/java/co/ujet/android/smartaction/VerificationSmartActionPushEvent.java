package co.ujet.android.smartaction;

import co.ujet.android.data.constant.CommunicationType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/smartaction/VerificationSmartActionPushEvent;", "Lco/ujet/android/smartaction/SmartActionPushEvent;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final /* data */ class VerificationSmartActionPushEvent implements SmartActionPushEvent {

    /* JADX INFO: renamed from: a, reason: from toString */
    public final int smartActionId;

    /* JADX INFO: renamed from: b, reason: from toString */
    public final CommunicationType communicationType;

    /* JADX INFO: renamed from: c, reason: from toString */
    public final int communicationId;

    /* JADX INFO: renamed from: d, reason: from toString */
    public final String message;

    public VerificationSmartActionPushEvent(int i, CommunicationType communicationType, int i2, String str) {
        Intrinsics.checkNotNullParameter(communicationType, "communicationType");
        Intrinsics.checkNotNullParameter(str, "message");
        this.smartActionId = i;
        this.communicationType = communicationType;
        this.communicationId = i2;
        this.message = str;
    }

    @Override // co.ujet.android.smartaction.SmartActionPushEvent
    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getSmartActionId() {
        return this.smartActionId;
    }

    @Override // co.ujet.android.smartaction.SmartActionPushEvent
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @Override // co.ujet.android.smartaction.SmartActionPushEvent
    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getCommunicationId() {
        return this.communicationId;
    }

    @Override // co.ujet.android.smartaction.SmartActionPushEvent
    /* JADX INFO: renamed from: d, reason: from getter */
    public final CommunicationType getCommunicationType() {
        return this.communicationType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VerificationSmartActionPushEvent)) {
            return false;
        }
        VerificationSmartActionPushEvent verificationSmartActionPushEvent = (VerificationSmartActionPushEvent) obj;
        return this.smartActionId == verificationSmartActionPushEvent.smartActionId && this.communicationType == verificationSmartActionPushEvent.communicationType && this.communicationId == verificationSmartActionPushEvent.communicationId && Intrinsics.areEqual(this.message, verificationSmartActionPushEvent.message);
    }

    public final int hashCode() {
        return this.message.hashCode() + ((Integer.hashCode(this.communicationId) + ((this.communicationType.hashCode() + (Integer.hashCode(this.smartActionId) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "VerificationSmartActionPushEvent(smartActionId=" + this.smartActionId + ", communicationType=" + this.communicationType + ", communicationId=" + this.communicationId + ", message=" + this.message + ")";
    }
}
