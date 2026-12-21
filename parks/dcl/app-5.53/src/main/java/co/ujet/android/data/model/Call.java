package co.ujet.android.data.model;

import co.ujet.android.commons.libs.uson.SerializedName;
import co.ujet.android.data.constant.CallStatus;
import co.ujet.android.data.constant.CallType;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR(\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@BX\u0087\u000e¢\u0006\f\n\u0004\b\u000b\u0010\t\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\tR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\tR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\tR(\u0010\u0011\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@BX\u0087\u000e¢\u0006\f\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u0012\u0010\rR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\tR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\t\u001a\u0004\b\u0015\u0010\rR\u001a\u0010\u0017\u001a\u00020\u00168\u0006X\u0087D¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u00048\u0006X\u0087D¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR$\u0010\u001f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\t\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\"R4\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#8\u0006@BX\u0087\u000e¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0016\u0010*\u001a\u0004\u0018\u00010)8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001c\u0010,\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010\t\u001a\u0004\b-\u0010\r¨\u0006."}, d2 = {"Lco/ujet/android/data/model/Call;", "Lco/ujet/android/data/model/Communication;", "<init>", "()V", "", "id1", "(I)V", "", "type", "Ljava/lang/String;", "<set-?>", "key", "getKey", "()Ljava/lang/String;", "endUserSid", "agentSid", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "scheduledAt", "s", "createdAt", "voipProvider", "w", "", "isRecordingPermitted", "Z", "A", "()Z", "announcementInterval", "I", "n", "()I", "failReason", "p", "setFailReason", "(Ljava/lang/String;)V", "", "Lco/ujet/android/data/model/UjetAgent;", "participants", "Ljava/util/List;", "q", "()Ljava/util/List;", "Lco/ujet/android/data/model/CommunicationMenu;", "selectedMenu", "Lco/ujet/android/data/model/CommunicationMenu;", "region", "r", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nCall.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Call.kt\nco/ujet/android/data/model/Call\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n1755#2,3:132\n2632#2,3:135\n2632#2,3:138\n1#3:141\n*S KotlinDebug\n*F\n+ 1 Call.kt\nco/ujet/android/data/model/Call\n*L\n124#1:132,3\n125#1:135,3\n126#1:138,3\n*E\n"})
public final class Call extends Communication {

    @SerializedName("agent_sid")
    private String agentSid;

    @SerializedName("announcement_interval")
    private final int announcementInterval;

    @SerializedName("created_at")
    private final String createdAt;

    @SerializedName("end_user_sid")
    private String endUserSid;

    @SerializedName("fail_reason")
    private String failReason;

    @SerializedName("recording_permitted")
    private final boolean isRecordingPermitted;

    @SerializedName("key")
    private String key;

    @SerializedName("participants")
    private List<UjetAgent> participants;

    @SerializedName("region")
    private final String region;

    @SerializedName("scheduled_at")
    private String scheduledAt;

    @SerializedName("selected_menu")
    private final CommunicationMenu selectedMenu;

    @SerializedName(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS)
    private String status;

    @SerializedName("type")
    private String type;

    @SerializedName("voip_provider")
    private final String voipProvider;

    public Call() {
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final boolean getIsRecordingPermitted() {
        return this.isRecordingPermitted;
    }

    public final boolean B() {
        CallStatus callStatusA = CallStatus.a(this.status);
        if (callStatusA == null) {
            return false;
        }
        return callStatusA == CallStatus.Scheduled || callStatusA == CallStatus.Queued || callStatusA == CallStatus.Assigned || callStatusA == CallStatus.VaAssigned || callStatusA == CallStatus.Connecting || callStatusA == CallStatus.Connected || callStatusA == CallStatus.VaConnected || callStatusA == CallStatus.Voicemail;
    }

    public final boolean C() {
        CallStatus callStatusA = CallStatus.a(this.status);
        if (callStatusA != null) {
            return callStatusA == CallStatus.Voicemail || callStatusA == CallStatus.VoicemailReceived || callStatusA == CallStatus.VoicemailRead;
        }
        return false;
    }

    @Override // co.ujet.android.data.model.Communication
    /* JADX INFO: renamed from: b */
    public final String getB() {
        return "call";
    }

    @Override // co.ujet.android.data.model.Communication
    /* JADX INFO: renamed from: l */
    public final String getA() {
        return "calls";
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final int getAnnouncementInterval() {
        return this.announcementInterval;
    }

    public final int o() {
        Object next;
        Integer participantId;
        List<UjetAgent> list = this.participants;
        if (list == null) {
            return -1;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            UjetAgent ujetAgent = (UjetAgent) next;
            if (Intrinsics.areEqual(ujetAgent.getType(), "end_user") && !Intrinsics.areEqual(ujetAgent.getStatus(), "finished")) {
                break;
            }
        }
        UjetAgent ujetAgent2 = (UjetAgent) next;
        if (ujetAgent2 == null || (participantId = ujetAgent2.getParticipantId()) == null) {
            return -1;
        }
        return participantId.intValue();
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getFailReason() {
        return this.failReason;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final List getParticipants() {
        return this.participants;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getScheduledAt() {
        return this.scheduledAt;
    }

    public final int t() {
        CommunicationMenu communicationMenu = this.selectedMenu;
        if (communicationMenu == null) {
            return 0;
        }
        Integer numA = communicationMenu.a();
        Intrinsics.checkNotNullExpressionValue(numA, "selectedMenu.id");
        return numA.intValue();
    }

    public final String toString() {
        return this.type + "@" + getId();
    }

    public final CallStatus u() {
        return CallStatus.a(this.status);
    }

    public final CallType v() {
        return CallType.a(this.type);
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final String getVoipProvider() {
        return this.voipProvider;
    }

    public final boolean x() {
        return (C() || CallType.a(this.type) == CallType.Scheduled) ? false : true;
    }

    public final boolean y() {
        List<UjetAgent> list;
        if (getAgent() != null || getVirtualAgent() == null || (list = this.participants) == null || list.isEmpty()) {
            return false;
        }
        for (UjetAgent ujetAgent : list) {
            if (Intrinsics.areEqual(ujetAgent.getType(), "virtual_agent") && Intrinsics.areEqual(ujetAgent.getStatus(), "finished")) {
                List<UjetAgent> list2 = this.participants;
                if (list2 == null) {
                    return false;
                }
                if (!list2.isEmpty()) {
                    for (UjetAgent ujetAgent2 : list2) {
                        if (Intrinsics.areEqual(ujetAgent2.getType(), "virtual_agent") && Intrinsics.areEqual(ujetAgent2.getStatus(), "connected")) {
                            return false;
                        }
                    }
                }
                List<UjetAgent> list3 = this.participants;
                if (list3 == null) {
                    return false;
                }
                if (list3.isEmpty()) {
                    return true;
                }
                for (UjetAgent ujetAgent3 : list3) {
                    if (Intrinsics.areEqual(ujetAgent3.getType(), "agent") && !Intrinsics.areEqual(ujetAgent3.getStatus(), "finished")) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final boolean z() {
        CallStatus callStatusA = CallStatus.a(this.status);
        return callStatusA != null && callStatusA.b();
    }

    public Call(int i) {
        a(i);
        this.type = "IncomingCall";
    }
}
