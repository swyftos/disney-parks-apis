package com.adobe.marketing.mobile.assurance.internal;

import apptentive.com.android.feedback.notifications.NotificationUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/m0;", "", "Lcom/adobe/marketing/mobile/assurance/internal/f;", "error", "", "a", "(Lcom/adobe/marketing/mobile/assurance/internal/f;)V", "", "sessionUUID", NotificationUtils.KEY_TOKEN, "onSuccess", "(Ljava/lang/String;Ljava/lang/String;)V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface m0 {
    void a(@NotNull f error);

    void onSuccess(@NotNull String sessionUUID, @NotNull String token);
}
