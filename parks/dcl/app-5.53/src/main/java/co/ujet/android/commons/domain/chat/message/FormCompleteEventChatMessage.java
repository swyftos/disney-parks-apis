package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.domain.chat.message.base.SendableChatMessage;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: FormCompleteEventChatMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015BQ\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/FormCompleteEventChatMessage;", "Lco/ujet/android/commons/domain/chat/message/base/SendableChatMessage;", "signature", "", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "smartActionId", "", "errorCode", "errorMessage", "eventTimestamp", "localId", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/Date;)V", "getSmartActionId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStatus", "()Ljava/lang/String;", "toJson", "Lorg/json/JSONObject;", "Companion", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FormCompleteEventChatMessage extends SendableChatMessage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String errorCode;
    private final String errorMessage;
    private final String eventTimestamp;
    private final String signature;
    private final Integer smartActionId;
    private final String status;

    @JvmStatic
    public static final FormCompleteEventChatMessage createPending(String str, String str2, Integer num, String str3, String str4, String str5, int i, Date date) {
        return INSTANCE.createPending(str, str2, num, str3, str4, str5, i, date);
    }

    public final String getStatus() {
        return this.status;
    }

    public final Integer getSmartActionId() {
        return this.smartActionId;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormCompleteEventChatMessage(String str, String str2, Integer num, String str3, String str4, String str5, int i, Date date) {
        super(i, date);
        Intrinsics.checkNotNullParameter(date, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
        this.signature = str;
        this.status = str2;
        this.smartActionId = num;
        this.errorCode = str3;
        this.errorMessage = str4;
        this.eventTimestamp = str5;
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatMessage
    public JSONObject toJson() {
        String lowerCase;
        String string;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "form_complete");
            jSONObject.put("local_id", getLocalId());
            jSONObject.put("signature", this.signature);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, this.status);
            jSONObject2.put("smart_action_id", this.smartActionId);
            String str = this.status;
            if (str == null || (string = StringsKt.trim(str).toString()) == null) {
                lowerCase = null;
            } else {
                lowerCase = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            }
            if (!Intrinsics.areEqual(lowerCase, "success")) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("error_code", this.errorCode);
                jSONObject3.put("message", this.errorMessage);
                Unit unit = Unit.INSTANCE;
                jSONObject2.put("details", jSONObject3);
            }
            jSONObject2.put(AssuranceConstants.AssuranceEventKeys.TIMESTAMP, this.eventTimestamp);
            Unit unit2 = Unit.INSTANCE;
            jSONObject.put("data", jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            getLogger().w(e, "failed to convert form complete event message to json", new Object[0]);
            return jSONObject;
        }
    }

    /* JADX INFO: compiled from: FormCompleteEventChatMessage.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JY\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/FormCompleteEventChatMessage$Companion;", "", "()V", "createPending", "Lco/ujet/android/commons/domain/chat/message/FormCompleteEventChatMessage;", "signature", "", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "smartActionId", "", "errorCode", "errorMessage", "eventTimestamp", "localId", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/Date;)Lco/ujet/android/commons/domain/chat/message/FormCompleteEventChatMessage;", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final FormCompleteEventChatMessage createPending(String signature, String status, Integer smartActionId, String errorCode, String errorMessage, String eventTimestamp, int localId, Date timestamp) {
            Intrinsics.checkNotNullParameter(timestamp, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
            return new FormCompleteEventChatMessage(signature, status, smartActionId, errorCode, errorMessage, eventTimestamp, localId, timestamp);
        }
    }
}
