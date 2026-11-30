package apptentive.com.android.feedback.messagecenter.interaction;

import androidx.annotation.Keep;
import apptentive.com.android.feedback.engagement.interactions.InteractionData;
import apptentive.com.android.feedback.engagement.interactions.InteractionTypeConverter;
import apptentive.com.android.feedback.message.MessageCenterInteraction;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import fb.h;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Keep
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b*\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002J\u001a\u0010\f\u001a\u00020\r*\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002J\u001a\u0010\u000e\u001a\u00020\u000f*\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002J\u001a\u0010\u0010\u001a\u00020\u0011*\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002J\u001a\u0010\u0012\u001a\u00020\u0013*\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002J\u001a\u0010\u0014\u001a\u00020\u0015*\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002J\u001a\u0010\u0016\u001a\u00020\u0017*\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002J\u001a\u0010\u0018\u001a\u00020\u0019*\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002¨\u0006\u001a"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/interaction/MessageCenterInteractionTypeConverter;", "Lapptentive/com/android/feedback/engagement/interactions/InteractionTypeConverter;", "Lapptentive/com/android/feedback/message/MessageCenterInteraction;", "()V", "convert", "data", "Lapptentive/com/android/feedback/engagement/interactions/InteractionData;", "toAutomatedMessage", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$AutomatedMessage;", "", "", "", "toComposer", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$Composer;", "toErrorMessage", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$ErrorMessage;", "toGreeting", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$Greeting;", "toProfile", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$Profile;", "toProfileEdit", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$Profile$Edit;", "toProfileInitial", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$Profile$Initial;", "toStatus", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$Status;", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MessageCenterInteractionTypeConverter implements InteractionTypeConverter<MessageCenterInteraction> {
    private final MessageCenterInteraction.AutomatedMessage toAutomatedMessage(Map<String, ? extends Object> map) {
        return new MessageCenterInteraction.AutomatedMessage(h.l(map, NotificationUtils.BODY_DEFAULT, null, 2, null));
    }

    private final MessageCenterInteraction.Composer toComposer(Map<String, ? extends Object> map) {
        return new MessageCenterInteraction.Composer(h.l(map, NotificationUtils.TITLE_DEFAULT, null, 2, null), h.l(map, "hint_text", null, 2, null), h.l(map, "send_button", null, 2, null), h.l(map, "send_start", null, 2, null), h.l(map, "send_ok", null, 2, null), h.l(map, "send_fail", null, 2, null), h.l(map, "close_text", null, 2, null), h.l(map, "close_confirm_body", null, 2, null), h.l(map, "close_discard_button", null, 2, null), h.l(map, "close_cancel_button", null, 2, null));
    }

    private final MessageCenterInteraction.ErrorMessage toErrorMessage(Map<String, ? extends Object> map) {
        return new MessageCenterInteraction.ErrorMessage(h.l(map, "http_error_body", null, 2, null), h.l(map, "network_error_body", null, 2, null));
    }

    private final MessageCenterInteraction.Greeting toGreeting(Map<String, ? extends Object> map) {
        return new MessageCenterInteraction.Greeting(h.l(map, NotificationUtils.TITLE_DEFAULT, null, 2, null), h.l(map, NotificationUtils.BODY_DEFAULT, null, 2, null), h.l(map, "image_url", null, 2, null));
    }

    private final MessageCenterInteraction.Profile toProfile(Map<String, ? extends Object> map) {
        Boolean boolValueOf = Boolean.valueOf(h.e(map, "request", false, 2, null));
        Boolean boolValueOf2 = Boolean.valueOf(h.e(map, "require", false, 2, null));
        Map<String, ? extends Object> mapJ = h.j(map, "initial", null, 2, null);
        MessageCenterInteraction.Profile.Initial profileInitial = mapJ != null ? toProfileInitial(mapJ) : null;
        Map<String, ? extends Object> mapJ2 = h.j(map, "edit", null, 2, null);
        return new MessageCenterInteraction.Profile(boolValueOf, boolValueOf2, profileInitial, mapJ2 != null ? toProfileEdit(mapJ2) : null);
    }

    private final MessageCenterInteraction.Profile.Edit toProfileEdit(Map<String, ? extends Object> map) {
        return new MessageCenterInteraction.Profile.Edit(h.l(map, NotificationUtils.TITLE_DEFAULT, null, 2, null), h.l(map, "name_hint", null, 2, null), h.l(map, "email_hint", null, 2, null), h.l(map, "skip_button", null, 2, null), h.l(map, "save_button", null, 2, null), h.l(map, "email_explanation", null, 2, null));
    }

    private final MessageCenterInteraction.Profile.Initial toProfileInitial(Map<String, ? extends Object> map) {
        return new MessageCenterInteraction.Profile.Initial(h.l(map, NotificationUtils.TITLE_DEFAULT, null, 2, null), h.l(map, "name_hint", null, 2, null), h.l(map, "email_hint", null, 2, null), h.l(map, "skip_button", null, 2, null), h.l(map, "save_button", null, 2, null), h.l(map, "email_explanation", null, 2, null));
    }

    private final MessageCenterInteraction.Status toStatus(Map<String, ? extends Object> map) {
        return new MessageCenterInteraction.Status(h.l(map, NotificationUtils.BODY_DEFAULT, null, 2, null));
    }

    @Override // apptentive.com.android.feedback.engagement.interactions.InteractionTypeConverter
    @NotNull
    public MessageCenterInteraction convert(@NotNull InteractionData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Map<String, ?> configuration = data.getConfiguration();
        String id2 = data.getId();
        String strL = h.l(configuration, NotificationUtils.TITLE_DEFAULT, null, 2, null);
        String strL2 = h.l(configuration, "branding", null, 2, null);
        Map<String, ? extends Object> mapJ = h.j(configuration, "composer", null, 2, null);
        MessageCenterInteraction.Composer composer = mapJ != null ? toComposer(mapJ) : null;
        Map<String, ? extends Object> mapJ2 = h.j(configuration, "greeting", null, 2, null);
        MessageCenterInteraction.Greeting greeting = mapJ2 != null ? toGreeting(mapJ2) : null;
        Map<String, ? extends Object> mapJ3 = h.j(configuration, "status", null, 2, null);
        MessageCenterInteraction.Status status = mapJ3 != null ? toStatus(mapJ3) : null;
        Map<String, ? extends Object> mapJ4 = h.j(configuration, "automated_message", null, 2, null);
        MessageCenterInteraction.AutomatedMessage automatedMessage = mapJ4 != null ? toAutomatedMessage(mapJ4) : null;
        Map<String, ? extends Object> mapJ5 = h.j(configuration, "error_messages", null, 2, null);
        MessageCenterInteraction.ErrorMessage errorMessage = mapJ5 != null ? toErrorMessage(mapJ5) : null;
        Map<String, ? extends Object> mapJ6 = h.j(configuration, "profile", null, 2, null);
        return new MessageCenterInteraction(id2, strL, strL2, composer, greeting, status, automatedMessage, errorMessage, mapJ6 != null ? toProfile(mapJ6) : null);
    }
}
