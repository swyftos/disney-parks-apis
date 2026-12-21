package apptentive.com.android.feedback.messagecenter.interaction;

import androidx.annotation.Keep;
import apptentive.com.android.feedback.engagement.interactions.InteractionData;
import apptentive.com.android.feedback.engagement.interactions.InteractionTypeConverter;
import apptentive.com.android.feedback.message.MessageCenterInteraction;
import apptentive.com.android.util.MapExtensionsKt;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageCenterInteractionTypeConverter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Keep
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b*\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002J\u001a\u0010\f\u001a\u00020\r*\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002J\u001a\u0010\u000e\u001a\u00020\u000f*\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002J\u001a\u0010\u0010\u001a\u00020\u0011*\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002J\u001a\u0010\u0012\u001a\u00020\u0013*\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002J\u001a\u0010\u0014\u001a\u00020\u0015*\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002J\u001a\u0010\u0016\u001a\u00020\u0017*\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002J\u001a\u0010\u0018\u001a\u00020\u0019*\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002¨\u0006\u001a"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/interaction/MessageCenterInteractionTypeConverter;", "Lapptentive/com/android/feedback/engagement/interactions/InteractionTypeConverter;", "Lapptentive/com/android/feedback/message/MessageCenterInteraction;", "()V", "convert", "data", "Lapptentive/com/android/feedback/engagement/interactions/InteractionData;", "toAutomatedMessage", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$AutomatedMessage;", "", "", "", "toComposer", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$Composer;", "toErrorMessage", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$ErrorMessage;", "toGreeting", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$Greeting;", "toProfile", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$Profile;", "toProfileEdit", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$Profile$Edit;", "toProfileInitial", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$Profile$Initial;", "toStatus", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$Status;", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MessageCenterInteractionTypeConverter implements InteractionTypeConverter<MessageCenterInteraction> {
    @Override // apptentive.com.android.feedback.engagement.interactions.InteractionTypeConverter
    public MessageCenterInteraction convert(InteractionData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Map<String, ?> configuration = data.getConfiguration();
        String id = data.getId();
        String strOptString$default = MapExtensionsKt.optString$default(configuration, "title", null, 2, null);
        String strOptString$default2 = MapExtensionsKt.optString$default(configuration, "branding", null, 2, null);
        Map<String, ? extends Object> mapOptMap$default = MapExtensionsKt.optMap$default(configuration, "composer", null, 2, null);
        MessageCenterInteraction.Composer composer = mapOptMap$default != null ? toComposer(mapOptMap$default) : null;
        Map<String, ? extends Object> mapOptMap$default2 = MapExtensionsKt.optMap$default(configuration, "greeting", null, 2, null);
        MessageCenterInteraction.Greeting greeting = mapOptMap$default2 != null ? toGreeting(mapOptMap$default2) : null;
        Map<String, ? extends Object> mapOptMap$default3 = MapExtensionsKt.optMap$default(configuration, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, null, 2, null);
        MessageCenterInteraction.Status status = mapOptMap$default3 != null ? toStatus(mapOptMap$default3) : null;
        Map<String, ? extends Object> mapOptMap$default4 = MapExtensionsKt.optMap$default(configuration, "automated_message", null, 2, null);
        MessageCenterInteraction.AutomatedMessage automatedMessage = mapOptMap$default4 != null ? toAutomatedMessage(mapOptMap$default4) : null;
        Map<String, ? extends Object> mapOptMap$default5 = MapExtensionsKt.optMap$default(configuration, "error_messages", null, 2, null);
        MessageCenterInteraction.ErrorMessage errorMessage = mapOptMap$default5 != null ? toErrorMessage(mapOptMap$default5) : null;
        Map<String, ? extends Object> mapOptMap$default6 = MapExtensionsKt.optMap$default(configuration, "profile", null, 2, null);
        return new MessageCenterInteraction(id, strOptString$default, strOptString$default2, composer, greeting, status, automatedMessage, errorMessage, mapOptMap$default6 != null ? toProfile(mapOptMap$default6) : null);
    }

    private final MessageCenterInteraction.Composer toComposer(Map<String, ? extends Object> map) {
        return new MessageCenterInteraction.Composer(MapExtensionsKt.optString$default(map, "title", null, 2, null), MapExtensionsKt.optString$default(map, "hint_text", null, 2, null), MapExtensionsKt.optString$default(map, "send_button", null, 2, null), MapExtensionsKt.optString$default(map, "send_start", null, 2, null), MapExtensionsKt.optString$default(map, "send_ok", null, 2, null), MapExtensionsKt.optString$default(map, "send_fail", null, 2, null), MapExtensionsKt.optString$default(map, "close_text", null, 2, null), MapExtensionsKt.optString$default(map, "close_confirm_body", null, 2, null), MapExtensionsKt.optString$default(map, "close_discard_button", null, 2, null), MapExtensionsKt.optString$default(map, "close_cancel_button", null, 2, null));
    }

    private final MessageCenterInteraction.Greeting toGreeting(Map<String, ? extends Object> map) {
        return new MessageCenterInteraction.Greeting(MapExtensionsKt.optString$default(map, "title", null, 2, null), MapExtensionsKt.optString$default(map, "body", null, 2, null), MapExtensionsKt.optString$default(map, "image_url", null, 2, null));
    }

    private final MessageCenterInteraction.ErrorMessage toErrorMessage(Map<String, ? extends Object> map) {
        return new MessageCenterInteraction.ErrorMessage(MapExtensionsKt.optString$default(map, "http_error_body", null, 2, null), MapExtensionsKt.optString$default(map, "network_error_body", null, 2, null));
    }

    private final MessageCenterInteraction.Status toStatus(Map<String, ? extends Object> map) {
        return new MessageCenterInteraction.Status(MapExtensionsKt.optString$default(map, "body", null, 2, null));
    }

    private final MessageCenterInteraction.AutomatedMessage toAutomatedMessage(Map<String, ? extends Object> map) {
        return new MessageCenterInteraction.AutomatedMessage(MapExtensionsKt.optString$default(map, "body", null, 2, null));
    }

    private final MessageCenterInteraction.Profile toProfile(Map<String, ? extends Object> map) {
        Boolean boolValueOf = Boolean.valueOf(MapExtensionsKt.optBoolean$default(map, "request", false, 2, null));
        Boolean boolValueOf2 = Boolean.valueOf(MapExtensionsKt.optBoolean$default(map, "require", false, 2, null));
        Map<String, ? extends Object> mapOptMap$default = MapExtensionsKt.optMap$default(map, "initial", null, 2, null);
        MessageCenterInteraction.Profile.Initial profileInitial = mapOptMap$default != null ? toProfileInitial(mapOptMap$default) : null;
        Map<String, ? extends Object> mapOptMap$default2 = MapExtensionsKt.optMap$default(map, "edit", null, 2, null);
        return new MessageCenterInteraction.Profile(boolValueOf, boolValueOf2, profileInitial, mapOptMap$default2 != null ? toProfileEdit(mapOptMap$default2) : null);
    }

    private final MessageCenterInteraction.Profile.Initial toProfileInitial(Map<String, ? extends Object> map) {
        return new MessageCenterInteraction.Profile.Initial(MapExtensionsKt.optString$default(map, "title", null, 2, null), MapExtensionsKt.optString$default(map, "name_hint", null, 2, null), MapExtensionsKt.optString$default(map, "email_hint", null, 2, null), MapExtensionsKt.optString$default(map, "skip_button", null, 2, null), MapExtensionsKt.optString$default(map, "save_button", null, 2, null), MapExtensionsKt.optString$default(map, "email_explanation", null, 2, null));
    }

    private final MessageCenterInteraction.Profile.Edit toProfileEdit(Map<String, ? extends Object> map) {
        return new MessageCenterInteraction.Profile.Edit(MapExtensionsKt.optString$default(map, "title", null, 2, null), MapExtensionsKt.optString$default(map, "name_hint", null, 2, null), MapExtensionsKt.optString$default(map, "email_hint", null, 2, null), MapExtensionsKt.optString$default(map, "skip_button", null, 2, null), MapExtensionsKt.optString$default(map, "save_button", null, 2, null), MapExtensionsKt.optString$default(map, "email_explanation", null, 2, null));
    }
}
