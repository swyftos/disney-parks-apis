package apptentive.com.android.feedback.model.payloads;

import apptentive.com.android.feedback.Constants;
import apptentive.com.android.feedback.model.SensitiveDataKey;
import apptentive.com.android.feedback.payload.PayloadType;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import apptentive.com.android.feedback.utils.SensitiveDataUtils;
import eb.a;
import fb.n;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0017\u0010\u0013J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b\"\u0010\u0013R'\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010%R*\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b&\u0010%R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lapptentive/com/android/feedback/model/payloads/EventPayload;", "Lapptentive/com/android/feedback/model/payloads/ConversationPayload;", "", "nonce", "label", "interactionId", "", "", "data", "customData", "", "Lapptentive/com/android/feedback/model/payloads/ExtendedData;", "extendedData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;)V", "Lapptentive/com/android/feedback/payload/PayloadType;", "getPayloadType", "()Lapptentive/com/android/feedback/payload/PayloadType;", "getJsonContainer", "()Ljava/lang/String;", "Lbb/n;", "getHttpMethod", "()Lbb/n;", "getHttpPath", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getInteractionId", "Ljava/util/Map;", "getData", "()Ljava/util/Map;", "getCustomData", "Ljava/util/List;", "getExtendedData", "()Ljava/util/List;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EventPayload extends ConversationPayload {

    @SensitiveDataKey
    @Nullable
    private final Map<String, Object> customData;

    @Nullable
    private final Map<String, Object> data;

    @Nullable
    private final List<ExtendedData> extendedData;

    @Nullable
    private final String interactionId;

    @NotNull
    private final String label;

    public /* synthetic */ EventPayload(String str, String str2, String str3, Map map, Map map2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? n.a() : str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : map, (i & 16) != 0 ? null : map2, (i & 32) != 0 ? null : list);
    }

    @Override // apptentive.com.android.feedback.model.payloads.ConversationPayload, apptentive.com.android.feedback.model.payloads.Payload
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventPayload) || !super.equals(other)) {
            return false;
        }
        EventPayload eventPayload = (EventPayload) other;
        return Intrinsics.areEqual(this.label, eventPayload.label) && Intrinsics.areEqual(this.interactionId, eventPayload.interactionId) && Intrinsics.areEqual(this.data, eventPayload.data) && Intrinsics.areEqual(this.customData, eventPayload.customData) && Intrinsics.areEqual(this.extendedData, eventPayload.extendedData);
    }

    @Nullable
    public final Map<String, Object> getCustomData() {
        return this.customData;
    }

    @Nullable
    public final Map<String, Object> getData() {
        return this.data;
    }

    @Nullable
    public final List<ExtendedData> getExtendedData() {
        return this.extendedData;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    @NotNull
    protected bb.n getHttpMethod() {
        return bb.n.POST;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    @NotNull
    protected String getHttpPath() {
        return Constants.INSTANCE.buildHttpPath("events");
    }

    @Nullable
    public final String getInteractionId() {
        return this.interactionId;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    @NotNull
    protected String getJsonContainer() {
        return TextModalViewModel.CODE_POINT_EVENT;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    @NotNull
    protected PayloadType getPayloadType() {
        return PayloadType.Event;
    }

    @Override // apptentive.com.android.feedback.model.payloads.ConversationPayload, apptentive.com.android.feedback.model.payloads.Payload
    public int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + this.label.hashCode()) * 31;
        String str = this.interactionId;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Map<String, Object> map = this.data;
        int iHashCode3 = (iHashCode2 + (map != null ? map.hashCode() : 0)) * 31;
        Map<String, Object> map2 = this.customData;
        int iHashCode4 = (iHashCode3 + (map2 != null ? map2.hashCode() : 0)) * 31;
        List<ExtendedData> list = this.extendedData;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return SensitiveDataUtils.INSTANCE.logWithSanitizeCheck$apptentive_feedback_release(EventPayload.class, a.a.d(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventPayload(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable Map<String, ? extends Object> map, @Nullable Map<String, ? extends Object> map2, @Nullable List<ExtendedData> list) {
        super(str, null, 0.0d, 0, 14, null);
        Intrinsics.checkNotNullParameter(str, "nonce");
        Intrinsics.checkNotNullParameter(str2, "label");
        this.label = str2;
        this.interactionId = str3;
        this.data = map;
        this.customData = map2;
        this.extendedData = list;
    }
}
