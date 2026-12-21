package co.ujet.android.commons.domain.chat.message;

import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import co.ujet.android.commons.R;
import co.ujet.android.commons.domain.MediaFile;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DocumentChatMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB/\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rB9\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0003H\u0007J\b\u0010\u0011\u001a\u00020\u0012H\u0016¨\u0006\u0013"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/DocumentChatMessage;", "Lco/ujet/android/commons/domain/chat/message/MediaChatMessage;", "localId", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "uploadMedia", "Lco/ujet/android/commons/domain/MediaFile;", "(ILjava/util/Date;Lco/ujet/android/commons/domain/MediaFile;)V", "sid", "", "messageIndex", "", "(ILjava/lang/String;Ljava/util/Date;Lco/ujet/android/commons/domain/MediaFile;J)V", "groupMessageId", "(ILjava/lang/String;Ljava/util/Date;Lco/ujet/android/commons/domain/MediaFile;JLjava/lang/Integer;)V", "getThumbnail", "toJson", "Lorg/json/JSONObject;", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class DocumentChatMessage extends MediaChatMessage {

    /* JADX INFO: compiled from: DocumentChatMessage.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MediaFile.Type.values().length];
            try {
                iArr[MediaFile.Type.Audio.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaFile.Type.Doc.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MediaFile.Type.Excel.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MediaFile.Type.PDF.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MediaFile.Type.PPT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MediaFile.Type.Video.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[MediaFile.Type.TXT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[MediaFile.Type.CSV.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DocumentChatMessage(int i, Date date, MediaFile mediaFile) {
        super(i, date, mediaFile);
        Intrinsics.checkNotNullParameter(date, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
        Intrinsics.checkNotNullParameter(mediaFile, "uploadMedia");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DocumentChatMessage(int i, String str, Date date, MediaFile mediaFile, long j) {
        super(i, str, date, mediaFile, j);
        Intrinsics.checkNotNullParameter(str, "sid");
        Intrinsics.checkNotNullParameter(date, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
        Intrinsics.checkNotNullParameter(mediaFile, "uploadMedia");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DocumentChatMessage(int i, String str, Date date, MediaFile mediaFile, long j, Integer num) {
        super(i, str, date, mediaFile, j, num);
        Intrinsics.checkNotNullParameter(str, "sid");
        Intrinsics.checkNotNullParameter(date, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
        Intrinsics.checkNotNullParameter(mediaFile, "uploadMedia");
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatMessage
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", getMediaFile().getType());
            jSONObject.put("local_id", getLocalId());
            jSONObject.put("media_id", getMediaFile().getMediaId());
            return jSONObject;
        } catch (JSONException e) {
            getLogger().w(e, "failed convert document message to json", new Object[0]);
            return jSONObject;
        }
    }

    public final int getThumbnail() {
        MediaFile.Type type = getMediaFile().getType();
        switch (type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                return R.drawable.ujet_file_audio;
            case 2:
                return R.drawable.ujet_file_doc;
            case 3:
                return R.drawable.ujet_file_excel;
            case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                return R.drawable.ujet_file_pdf;
            case 5:
                return R.drawable.ujet_file_ppt;
            case 6:
                return R.drawable.ujet_file_video;
            case 7:
            case 8:
                return R.drawable.ujet_file_txt;
            default:
                return R.drawable.ujet_file_generic;
        }
    }
}
