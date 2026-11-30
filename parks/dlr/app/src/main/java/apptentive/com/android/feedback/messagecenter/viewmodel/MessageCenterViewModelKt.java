package apptentive.com.android.feedback.messagecenter.viewmodel;

import apptentive.com.android.feedback.message.MessageCenterInteraction;
import apptentive.com.android.feedback.model.MessageCenterModel;
import apptentive.com.android.feedback.utils.StringUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"validateProfile", "", "email", "", "model", "Lapptentive/com/android/feedback/model/MessageCenterModel;", "apptentive-message-center_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class MessageCenterViewModelKt {
    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    public static final boolean validateProfile(@Nullable String str, @NotNull MessageCenterModel messageCenterModel) {
        boolean z;
        Intrinsics.checkNotNullParameter(messageCenterModel, "model");
        MessageCenterInteraction.Profile profile = messageCenterModel.getProfile();
        if ((profile != null ? Intrinsics.areEqual(profile.getRequire(), Boolean.TRUE) : false) && StringUtilsKt.validateEmail(str)) {
            return true;
        }
        MessageCenterInteraction.Profile profile2 = messageCenterModel.getProfile();
        if (profile2 != null ? Intrinsics.areEqual(profile2.getRequest(), Boolean.TRUE) : false) {
            MessageCenterInteraction.Profile profile3 = messageCenterModel.getProfile();
            if (profile3 != null ? Intrinsics.areEqual(profile3.getRequire(), Boolean.FALSE) : false) {
                if (str == null) {
                    z = false;
                } else {
                    if (str.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    return true;
                }
            }
        }
        MessageCenterInteraction.Profile profile4 = messageCenterModel.getProfile();
        return (profile4 != null ? Intrinsics.areEqual(profile4.getRequest(), Boolean.TRUE) : false) && StringUtilsKt.validateEmail(str);
    }
}
