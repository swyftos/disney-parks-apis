package co.ujet.android.commons.domain.chat.message;

import android.annotation.SuppressLint;
import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.modulemanager.entrypoints.chat.ChatMessage;
import co.ujet.android.modulemanager.entrypoints.log.Logger;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatMessagePreview.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0014\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u0017H\u0016J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u001a"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/ChatMessagePreview;", "Lco/ujet/android/modulemanager/entrypoints/chat/ChatMessage;", "message", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "(Ljava/lang/String;Ljava/lang/String;)V", "logger", "Lco/ujet/android/modulemanager/entrypoints/log/Logger;", "getMessage", "()Ljava/lang/String;", "getTimestamp", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toJson", "Lorg/json/JSONObject;", "toMap", "Ljava/util/HashMap;", "toString", "Companion", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ChatMessagePreview implements ChatMessage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SuppressLint({"SimpleDateFormat"})
    private static final SimpleDateFormat dateFormat;
    private final Logger logger;
    private final String message;
    private final String timestamp;

    public static /* synthetic */ ChatMessagePreview copy$default(ChatMessagePreview chatMessagePreview, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = chatMessagePreview.message;
        }
        if ((i & 2) != 0) {
            str2 = chatMessagePreview.timestamp;
        }
        return chatMessagePreview.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    public final ChatMessagePreview copy(String message, String timestamp) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(timestamp, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
        return new ChatMessagePreview(message, timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatMessagePreview)) {
            return false;
        }
        ChatMessagePreview chatMessagePreview = (ChatMessagePreview) other;
        return Intrinsics.areEqual(this.message, chatMessagePreview.message) && Intrinsics.areEqual(this.timestamp, chatMessagePreview.timestamp);
    }

    public int hashCode() {
        return (this.message.hashCode() * 31) + this.timestamp.hashCode();
    }

    public String toString() {
        return "ChatMessagePreview(message=" + this.message + ", timestamp=" + this.timestamp + ")";
    }

    public ChatMessagePreview(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(str2, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
        this.message = str;
        this.timestamp = str2;
        this.logger = (Logger) EntryPointFactory.INSTANCE.provideEntryPoint(Logger.class);
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatMessage
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("chat_preview", this.message);
            jSONObject.put("chat_preview_updated_at", this.timestamp);
            return jSONObject;
        } catch (JSONException e) {
            this.logger.w(e, "failed convert message preview to json", new Object[0]);
            return jSONObject;
        }
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatMessage
    public HashMap<String, Object> toMap() {
        return MapsKt.hashMapOf(new Pair[]{TuplesKt.to("chat_preview", this.message), TuplesKt.to("chat_preview_updated_at", this.timestamp)});
    }

    /* JADX INFO: compiled from: ChatMessagePreview.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0003\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/ChatMessagePreview$Companion;", "", "()V", "dateFormat", "Ljava/text/SimpleDateFormat;", "from", "Lco/ujet/android/commons/domain/chat/message/ChatMessagePreview;", "message", "", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ChatMessagePreview from(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            String str = ChatMessagePreview.dateFormat.format(Calendar.getInstance().getTime());
            Intrinsics.checkNotNullExpressionValue(str, "dateFormat.format(Calendar.getInstance().time)");
            return new ChatMessagePreview(message, str);
        }
    }

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.sss'Z'");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        dateFormat = simpleDateFormat;
    }
}
