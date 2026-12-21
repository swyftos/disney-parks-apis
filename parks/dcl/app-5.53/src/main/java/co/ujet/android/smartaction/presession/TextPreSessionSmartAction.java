package co.ujet.android.smartaction.presession;

import co.ujet.android.commons.libs.uson.SerializedName;
import co.ujet.android.smartaction.PreSessionSmartAction;
import co.ujet.android.smartaction.data.SmartActionType;
import co.ujet.android.smartaction.manager.SmartActionManager;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\n¨\u0006\u0014"}, d2 = {"Lco/ujet/android/smartaction/presession/TextPreSessionSmartAction;", "Lco/ujet/android/smartaction/PreSessionSmartAction;", "<init>", "()V", "", MessagingConstants.ContentCard.UIKeys.TEXT, "Ljava/lang/String;", "m", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "notifiedAt", "k", "setNotifiedAt", "endedAt", "j", "d", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "l", "e", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class TextPreSessionSmartAction extends PreSessionSmartAction {
    public final String a;

    @SerializedName("ended_at")
    private String endedAt;

    @SerializedName("notified_at")
    private String notifiedAt;

    @SerializedName(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS)
    private String status;

    @SerializedName(MessagingConstants.ContentCard.UIKeys.TEXT)
    private String text;

    public TextPreSessionSmartAction() {
        Intrinsics.checkNotNullParameter("attachTextCache.json", "cacheFilePath");
        this.a = "attachTextCache.json";
        this.text = "";
    }

    @Override // co.ujet.android.smartaction.SmartAction
    public final SmartActionType a() {
        return SmartActionType.TEXT;
    }

    @Override // co.ujet.android.smartaction.PreSessionSmartAction
    public final void b() {
        Lazy lazy = SmartActionManager.a;
        SmartActionManager.a(this, this.a, (List) null);
    }

    @Override // co.ujet.android.smartaction.PreSessionSmartAction
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getA() {
        return this.a;
    }

    public final void d(String str) {
        this.endedAt = str;
    }

    public final void e(String str) {
        this.status = str;
    }

    public final void f(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    @Override // co.ujet.android.smartaction.PreSessionSmartAction
    public final boolean h() {
        String str = this.notifiedAt;
        return str != null && str.length() > 0;
    }

    @Override // co.ujet.android.smartaction.PreSessionSmartAction
    public final void i() {
        String str;
        Lazy lazy = SmartActionManager.a;
        TextPreSessionSmartAction textPreSessionSmartAction = (TextPreSessionSmartAction) SmartActionManager.a(TextPreSessionSmartAction.class, this, this.a);
        if (textPreSessionSmartAction == null || (str = textPreSessionSmartAction.text) == null) {
            str = "";
        }
        this.text = str;
        this.notifiedAt = textPreSessionSmartAction != null ? textPreSessionSmartAction.notifiedAt : null;
        this.endedAt = textPreSessionSmartAction != null ? textPreSessionSmartAction.endedAt : null;
        this.status = textPreSessionSmartAction != null ? textPreSessionSmartAction.status : null;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getEndedAt() {
        return this.endedAt;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getNotifiedAt() {
        return this.notifiedAt;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public TextPreSessionSmartAction(int i) {
        Intrinsics.checkNotNullParameter("attachTextCache.json", "cacheFilePath");
        this.a = "attachTextCache.json";
        this.text = "";
    }

    @Override // co.ujet.android.smartaction.PreSessionSmartAction
    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "notifiedTime");
        this.notifiedAt = str;
    }
}
