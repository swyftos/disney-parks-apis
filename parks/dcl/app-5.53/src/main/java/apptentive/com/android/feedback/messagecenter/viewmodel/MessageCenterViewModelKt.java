package apptentive.com.android.feedback.messagecenter.viewmodel;

import androidx.core.util.PatternsCompat;
import apptentive.com.android.feedback.message.MessageCenterInteraction;
import apptentive.com.android.feedback.model.MessageCenterModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageCenterViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"validateProfile", "", "email", "", "model", "Lapptentive/com/android/feedback/model/MessageCenterModel;", "apptentive-message-center_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class MessageCenterViewModelKt {
    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    public static final boolean validateProfile(String str, MessageCenterModel messageCenterModel) {
        boolean z;
        Intrinsics.checkNotNullParameter(messageCenterModel, "model");
        MessageCenterInteraction.Profile profile = messageCenterModel.getProfile();
        if ((profile != null ? Intrinsics.areEqual(profile.getRequire(), Boolean.TRUE) : false) && PatternsCompat.EMAIL_ADDRESS.matcher(String.valueOf(str)).matches()) {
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
        return (profile4 != null ? Intrinsics.areEqual(profile4.getRequest(), Boolean.TRUE) : false) && PatternsCompat.EMAIL_ADDRESS.matcher(String.valueOf(str)).matches();
    }
}
