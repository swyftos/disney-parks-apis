package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FormCompleteEvent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J>\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/FormCompleteEventData;", "", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "smartActionId", "", "details", "Lco/ujet/android/commons/domain/chat/message/FormCompleteEventDetails;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lco/ujet/android/commons/domain/chat/message/FormCompleteEventDetails;)V", "getDetails", "()Lco/ujet/android/commons/domain/chat/message/FormCompleteEventDetails;", "getSmartActionId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStatus", "()Ljava/lang/String;", "getTimestamp", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lco/ujet/android/commons/domain/chat/message/FormCompleteEventDetails;)Lco/ujet/android/commons/domain/chat/message/FormCompleteEventData;", "equals", "", "other", "hashCode", "toString", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class FormCompleteEventData {

    @SerializedName("details")
    private final FormCompleteEventDetails details;

    @SerializedName("smart_action_id")
    private final Integer smartActionId;

    @SerializedName(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS)
    private final String status;

    @SerializedName(AssuranceConstants.AssuranceEventKeys.TIMESTAMP)
    private final String timestamp;

    public FormCompleteEventData() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ FormCompleteEventData copy$default(FormCompleteEventData formCompleteEventData, String str, String str2, Integer num, FormCompleteEventDetails formCompleteEventDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            str = formCompleteEventData.status;
        }
        if ((i & 2) != 0) {
            str2 = formCompleteEventData.timestamp;
        }
        if ((i & 4) != 0) {
            num = formCompleteEventData.smartActionId;
        }
        if ((i & 8) != 0) {
            formCompleteEventDetails = formCompleteEventData.details;
        }
        return formCompleteEventData.copy(str, str2, num, formCompleteEventDetails);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getSmartActionId() {
        return this.smartActionId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FormCompleteEventDetails getDetails() {
        return this.details;
    }

    public final FormCompleteEventData copy(String status, String timestamp, Integer smartActionId, FormCompleteEventDetails details) {
        return new FormCompleteEventData(status, timestamp, smartActionId, details);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FormCompleteEventData)) {
            return false;
        }
        FormCompleteEventData formCompleteEventData = (FormCompleteEventData) other;
        return Intrinsics.areEqual(this.status, formCompleteEventData.status) && Intrinsics.areEqual(this.timestamp, formCompleteEventData.timestamp) && Intrinsics.areEqual(this.smartActionId, formCompleteEventData.smartActionId) && Intrinsics.areEqual(this.details, formCompleteEventData.details);
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.timestamp;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.smartActionId;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        FormCompleteEventDetails formCompleteEventDetails = this.details;
        return iHashCode3 + (formCompleteEventDetails != null ? formCompleteEventDetails.hashCode() : 0);
    }

    public String toString() {
        return "FormCompleteEventData(status=" + this.status + ", timestamp=" + this.timestamp + ", smartActionId=" + this.smartActionId + ", details=" + this.details + ")";
    }

    public FormCompleteEventData(String str, String str2, Integer num, FormCompleteEventDetails formCompleteEventDetails) {
        this.status = str;
        this.timestamp = str2;
        this.smartActionId = num;
        this.details = formCompleteEventDetails;
    }

    public /* synthetic */ FormCompleteEventData(String str, String str2, Integer num, FormCompleteEventDetails formCompleteEventDetails, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : formCompleteEventDetails);
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public final Integer getSmartActionId() {
        return this.smartActionId;
    }

    public final FormCompleteEventDetails getDetails() {
        return this.details;
    }
}
