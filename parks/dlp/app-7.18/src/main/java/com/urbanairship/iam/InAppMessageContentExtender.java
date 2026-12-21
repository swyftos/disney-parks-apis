package com.urbanairship.iam;

import com.urbanairship.iam.content.InAppMessageDisplayContent;
import com.urbanairship.messagecenter.MessageCenter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/urbanairship/iam/InAppMessageContentExtender;", "", "extend", "Lcom/urbanairship/iam/content/InAppMessageDisplayContent;", MessageCenter.MESSAGE_DATA_SCHEME, "Lcom/urbanairship/iam/InAppMessage;", "urbanairship-automation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface InAppMessageContentExtender {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        @NotNull
        public static InAppMessageDisplayContent extend(@NotNull InAppMessageContentExtender inAppMessageContentExtender, @NotNull InAppMessage message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return InAppMessageContentExtender.super.extend(message);
        }
    }

    @NotNull
    default InAppMessageDisplayContent extend(@NotNull InAppMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return message.getDisplayContent();
    }
}
