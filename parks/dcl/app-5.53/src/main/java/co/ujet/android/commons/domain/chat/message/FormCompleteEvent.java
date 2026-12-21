package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.libs.uson.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FormCompleteEvent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/FormCompleteEvent;", "", "type", "", "signature", "data", "Lco/ujet/android/commons/domain/chat/message/FormCompleteEventData;", "(Ljava/lang/String;Ljava/lang/String;Lco/ujet/android/commons/domain/chat/message/FormCompleteEventData;)V", "getData", "()Lco/ujet/android/commons/domain/chat/message/FormCompleteEventData;", "getSignature", "()Ljava/lang/String;", "getType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class FormCompleteEvent {

    @SerializedName("data")
    private final FormCompleteEventData data;

    @SerializedName("signature")
    private final String signature;

    @SerializedName("type")
    private final String type;

    public FormCompleteEvent() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ FormCompleteEvent copy$default(FormCompleteEvent formCompleteEvent, String str, String str2, FormCompleteEventData formCompleteEventData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = formCompleteEvent.type;
        }
        if ((i & 2) != 0) {
            str2 = formCompleteEvent.signature;
        }
        if ((i & 4) != 0) {
            formCompleteEventData = formCompleteEvent.data;
        }
        return formCompleteEvent.copy(str, str2, formCompleteEventData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSignature() {
        return this.signature;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FormCompleteEventData getData() {
        return this.data;
    }

    public final FormCompleteEvent copy(String type, String signature, FormCompleteEventData data) {
        return new FormCompleteEvent(type, signature, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FormCompleteEvent)) {
            return false;
        }
        FormCompleteEvent formCompleteEvent = (FormCompleteEvent) other;
        return Intrinsics.areEqual(this.type, formCompleteEvent.type) && Intrinsics.areEqual(this.signature, formCompleteEvent.signature) && Intrinsics.areEqual(this.data, formCompleteEvent.data);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.signature;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        FormCompleteEventData formCompleteEventData = this.data;
        return iHashCode2 + (formCompleteEventData != null ? formCompleteEventData.hashCode() : 0);
    }

    public String toString() {
        return "FormCompleteEvent(type=" + this.type + ", signature=" + this.signature + ", data=" + this.data + ")";
    }

    public FormCompleteEvent(String str, String str2, FormCompleteEventData formCompleteEventData) {
        this.type = str;
        this.signature = str2;
        this.data = formCompleteEventData;
    }

    public /* synthetic */ FormCompleteEvent(String str, String str2, FormCompleteEventData formCompleteEventData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : formCompleteEventData);
    }

    public final String getType() {
        return this.type;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final FormCompleteEventData getData() {
        return this.data;
    }
}
