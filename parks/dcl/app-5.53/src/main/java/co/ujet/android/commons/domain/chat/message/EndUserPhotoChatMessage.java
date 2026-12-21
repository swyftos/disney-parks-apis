package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.domain.MediaFile;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: EndUserPhotoChatMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u001f\b\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB/\b\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/EndUserPhotoChatMessage;", "Lco/ujet/android/commons/domain/chat/message/MediaChatMessage;", "localId", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "uploadMedia", "Lco/ujet/android/commons/domain/MediaFile;", "(ILjava/util/Date;Lco/ujet/android/commons/domain/MediaFile;)V", "sid", "", "messageIndex", "", "(ILjava/lang/String;Ljava/util/Date;Lco/ujet/android/commons/domain/MediaFile;J)V", "thumbnailFilename", "getThumbnailFilename", "()Ljava/lang/String;", "messageByEndUser", "", "toJson", "Lorg/json/JSONObject;", "Companion", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class EndUserPhotoChatMessage extends MediaChatMessage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public /* synthetic */ EndUserPhotoChatMessage(int i, String str, Date date, MediaFile mediaFile, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, date, mediaFile, j);
    }

    public /* synthetic */ EndUserPhotoChatMessage(int i, Date date, MediaFile mediaFile, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, date, mediaFile);
    }

    @JvmStatic
    public static final EndUserPhotoChatMessage createPending(int i, Date date, MediaFile mediaFile) {
        return INSTANCE.createPending(i, date, mediaFile);
    }

    @Override // co.ujet.android.commons.domain.chat.message.base.ChatMessage
    public boolean messageByEndUser() {
        return true;
    }

    private EndUserPhotoChatMessage(int i, Date date, MediaFile mediaFile) {
        super(i, date, mediaFile);
    }

    private EndUserPhotoChatMessage(int i, String str, Date date, MediaFile mediaFile, long j) {
        super(i, str, date, mediaFile, j);
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatMessage
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "photo");
            jSONObject.put("local_id", getLocalId());
            jSONObject.put("media_id", getMediaFile().getMediaId());
            return jSONObject;
        } catch (JSONException e) {
            getLogger().w(e, "failed convert photo message to json", new Object[0]);
            return jSONObject;
        }
    }

    public final String getThumbnailFilename() {
        return getMediaFile().getThumbnailFilename();
    }

    /* JADX INFO: compiled from: EndUserPhotoChatMessage.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J.\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0010"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/EndUserPhotoChatMessage$Companion;", "", "()V", "createPending", "Lco/ujet/android/commons/domain/chat/message/EndUserPhotoChatMessage;", "localId", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "mediaFile", "Lco/ujet/android/commons/domain/MediaFile;", "createSent", "sid", "", "messageIndex", "", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final EndUserPhotoChatMessage createPending(int localId, Date timestamp, MediaFile mediaFile) {
            Intrinsics.checkNotNullParameter(timestamp, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
            Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
            return new EndUserPhotoChatMessage(localId, timestamp, mediaFile, null);
        }

        public final EndUserPhotoChatMessage createSent(int localId, String sid, Date timestamp, MediaFile mediaFile, long messageIndex) {
            Intrinsics.checkNotNullParameter(sid, "sid");
            Intrinsics.checkNotNullParameter(timestamp, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
            Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
            return new EndUserPhotoChatMessage(localId, sid, timestamp, mediaFile, messageIndex, null);
        }
    }
}
