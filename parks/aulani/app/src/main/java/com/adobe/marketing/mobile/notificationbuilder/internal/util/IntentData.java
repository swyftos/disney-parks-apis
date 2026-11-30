package com.adobe.marketing.mobile.notificationbuilder.internal.util;

import android.os.Bundle;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.lightbox.LightboxActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: IntentData.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0017\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u0003H\u0016J\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0002\u0010\u0010J\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0002\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/IntentData;", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;", "extras", "Landroid/os/Bundle;", LightboxActivity.ACTION_NAME_EXTRA, "", "(Landroid/os/Bundle;Ljava/lang/String;)V", "getActionName", "()Ljava/lang/String;", "getBoolean", "", "key", "(Ljava/lang/String;)Ljava/lang/Boolean;", "getBundle", "getInteger", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "getLong", "", "(Ljava/lang/String;)Ljava/lang/Long;", "getString", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class IntentData implements NotificationData {
    private final String actionName;
    private final Bundle extras;

    public IntentData(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(bundle, "extras");
        this.extras = bundle;
        this.actionName = str;
    }

    public final String getActionName() {
        return this.actionName;
    }

    @Override // com.adobe.marketing.mobile.notificationbuilder.internal.util.NotificationData
    public String getRequiredString(String str) {
        return NotificationData.DefaultImpls.getRequiredString(this, str);
    }

    @Override // com.adobe.marketing.mobile.notificationbuilder.internal.util.NotificationData
    public String getString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.extras.getString(key);
    }

    @Override // com.adobe.marketing.mobile.notificationbuilder.internal.util.NotificationData
    public Integer getInteger(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = this.extras.getString(key);
        if (string != null) {
            return StringsKt.toIntOrNull(string);
        }
        return null;
    }

    @Override // com.adobe.marketing.mobile.notificationbuilder.internal.util.NotificationData
    public Boolean getBoolean(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = this.extras.getString(key);
        if (string != null) {
            return Boolean.valueOf(Boolean.parseBoolean(string));
        }
        return null;
    }

    @Override // com.adobe.marketing.mobile.notificationbuilder.internal.util.NotificationData
    public Long getLong(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = this.extras.getString(key);
        if (string != null) {
            return StringsKt.toLongOrNull(string);
        }
        return null;
    }

    @Override // com.adobe.marketing.mobile.notificationbuilder.internal.util.NotificationData
    /* JADX INFO: renamed from: getBundle, reason: from getter */
    public Bundle getExtras() {
        return this.extras;
    }
}
