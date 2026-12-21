package co.ujet.android.api.request;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0007\b\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lco/ujet/android/api/request/EventRequest;", "", "Lco/ujet/android/api/request/EventRequest$EventRequestData;", TextModalViewModel.CODE_POINT_EVENT, "Lco/ujet/android/api/request/EventRequest$EventRequestData;", "getEvent", "()Lco/ujet/android/api/request/EventRequest$EventRequestData;", "Companion", "EventRequestData", "EventRequestPayload", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final /* data */ class EventRequest {

    @SerializedName(TextModalViewModel.CODE_POINT_EVENT)
    private final EventRequestData event;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/api/request/EventRequest$Companion;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lco/ujet/android/api/request/EventRequest$EventRequestData;", "", "", "name", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "Lco/ujet/android/api/request/EventRequest$EventRequestPayload;", AssuranceConstants.AssuranceEventKeys.PAYLOAD, "Lco/ujet/android/api/request/EventRequest$EventRequestPayload;", "getPayload", "()Lco/ujet/android/api/request/EventRequest$EventRequestPayload;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final /* data */ class EventRequestData {

        @SerializedName("name")
        private final String name;

        @SerializedName(AssuranceConstants.AssuranceEventKeys.PAYLOAD)
        private final EventRequestPayload payload;

        public EventRequestData(String str, EventRequestPayload eventRequestPayload) {
            Intrinsics.checkNotNullParameter(str, "name");
            Intrinsics.checkNotNullParameter(eventRequestPayload, AssuranceConstants.AssuranceEventKeys.PAYLOAD);
            this.name = str;
            this.payload = eventRequestPayload;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EventRequestData)) {
                return false;
            }
            EventRequestData eventRequestData = (EventRequestData) obj;
            return Intrinsics.areEqual(this.name, eventRequestData.name) && Intrinsics.areEqual(this.payload, eventRequestData.payload);
        }

        public final int hashCode() {
            return this.payload.hashCode() + (this.name.hashCode() * 31);
        }

        public final String toString() {
            return "EventRequestData(name=" + this.name + ", payload=" + this.payload + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lco/ujet/android/api/request/EventRequest$EventRequestPayload;", "", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "buttonTitle", "getButtonTitle", "name", "getName", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final /* data */ class EventRequestPayload {

        @SerializedName("button_title")
        private final String buttonTitle;

        @SerializedName("name")
        private final String name;

        @SerializedName("title")
        private final String title;

        public EventRequestPayload() {
            this(null, null, null, 7);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EventRequestPayload)) {
                return false;
            }
            EventRequestPayload eventRequestPayload = (EventRequestPayload) obj;
            return Intrinsics.areEqual(this.title, eventRequestPayload.title) && Intrinsics.areEqual(this.buttonTitle, eventRequestPayload.buttonTitle) && Intrinsics.areEqual(this.name, eventRequestPayload.name);
        }

        public final int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.buttonTitle;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.name;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public final String toString() {
            return "EventRequestPayload(title=" + this.title + ", buttonTitle=" + this.buttonTitle + ", name=" + this.name + ")";
        }

        public EventRequestPayload(String str, String str2, String str3, int i) {
            str = (i & 1) != 0 ? null : str;
            str2 = (i & 2) != 0 ? null : str2;
            str3 = (i & 4) != 0 ? null : str3;
            this.title = str;
            this.buttonTitle = str2;
            this.name = str3;
        }
    }

    public EventRequest(EventRequestData eventRequestData) {
        Intrinsics.checkNotNullParameter(eventRequestData, TextModalViewModel.CODE_POINT_EVENT);
        this.event = eventRequestData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EventRequest) && Intrinsics.areEqual(this.event, ((EventRequest) obj).event);
    }

    public final int hashCode() {
        return this.event.hashCode();
    }

    public final String toString() {
        return "EventRequest(event=" + this.event + ")";
    }
}
