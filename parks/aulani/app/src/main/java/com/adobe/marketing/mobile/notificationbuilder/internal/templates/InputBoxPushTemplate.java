package com.adobe.marketing.mobile.notificationbuilder.internal.templates;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.notificationbuilder.internal.util.NotificationData;
import com.disney.id.android.Guest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InputBoxPushTemplate.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0016\u0010\r\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/InputBoxPushTemplate;", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/AEPPushTemplate;", Guest.DATA, "Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;", "(Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;)V", "feedbackImage", "", "getFeedbackImage$notificationbuilder_phoneRelease", "()Ljava/lang/String;", "feedbackText", "getFeedbackText$notificationbuilder_phoneRelease", "inputBoxReceiverName", "getInputBoxReceiverName$notificationbuilder_phoneRelease", "inputTextHint", "getInputTextHint$notificationbuilder_phoneRelease", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class InputBoxPushTemplate extends AEPPushTemplate {
    private final String feedbackImage;
    private final String feedbackText;
    private final String inputBoxReceiverName;
    private final String inputTextHint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputBoxPushTemplate(NotificationData notificationData) {
        super(notificationData, null);
        Intrinsics.checkNotNullParameter(notificationData, Guest.DATA);
        this.inputBoxReceiverName = notificationData.getRequiredString(PushTemplateConstants.PushPayloadKeys.INPUT_BOX_RECEIVER_NAME);
        this.inputTextHint = notificationData.getString(PushTemplateConstants.PushPayloadKeys.INPUT_BOX_HINT);
        this.feedbackText = notificationData.getString(PushTemplateConstants.PushPayloadKeys.INPUT_BOX_FEEDBACK_TEXT);
        this.feedbackImage = notificationData.getString(PushTemplateConstants.PushPayloadKeys.INPUT_BOX_FEEDBACK_IMAGE);
    }

    /* JADX INFO: renamed from: getInputBoxReceiverName$notificationbuilder_phoneRelease, reason: from getter */
    public final String getInputBoxReceiverName() {
        return this.inputBoxReceiverName;
    }

    /* JADX INFO: renamed from: getInputTextHint$notificationbuilder_phoneRelease, reason: from getter */
    public final String getInputTextHint() {
        return this.inputTextHint;
    }

    /* JADX INFO: renamed from: getFeedbackText$notificationbuilder_phoneRelease, reason: from getter */
    public final String getFeedbackText() {
        return this.feedbackText;
    }

    /* JADX INFO: renamed from: getFeedbackImage$notificationbuilder_phoneRelease, reason: from getter */
    public final String getFeedbackImage() {
        return this.feedbackImage;
    }
}
