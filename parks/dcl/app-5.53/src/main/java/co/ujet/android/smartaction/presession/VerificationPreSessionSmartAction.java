package co.ujet.android.smartaction.presession;

import co.ujet.android.commons.libs.uson.SerializedName;
import co.ujet.android.smartaction.PreSessionSmartAction;
import co.ujet.android.smartaction.data.SmartActionType;
import co.ujet.android.smartaction.manager.SmartActionManager;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R$\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011¨\u0006\u0018"}, d2 = {"Lco/ujet/android/smartaction/presession/VerificationPreSessionSmartAction;", "Lco/ujet/android/smartaction/PreSessionSmartAction;", "<init>", "()V", "", "verified", "Z", "getVerified", "()Z", "n", "(Z)V", "", "notifiedAt", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "setNotifiedAt", "(Ljava/lang/String;)V", "endedAt", "j", "d", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "l", "e", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class VerificationPreSessionSmartAction extends PreSessionSmartAction {
    public final String a;

    @SerializedName("ended_at")
    private String endedAt;

    @SerializedName("notified_at")
    private String notifiedAt;

    @SerializedName(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS)
    private String status;

    @SerializedName("verified")
    private boolean verified;

    public VerificationPreSessionSmartAction() {
        Intrinsics.checkNotNullParameter("verificationCache.json", "cacheFilePath");
        this.a = "verificationCache.json";
    }

    @Override // co.ujet.android.smartaction.SmartAction
    public final SmartActionType a() {
        return SmartActionType.VERIFY;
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

    @Override // co.ujet.android.smartaction.PreSessionSmartAction
    public final boolean h() {
        String str = this.notifiedAt;
        return str != null && str.length() > 0;
    }

    @Override // co.ujet.android.smartaction.PreSessionSmartAction
    public final void i() {
        Lazy lazy = SmartActionManager.a;
        VerificationPreSessionSmartAction verificationPreSessionSmartAction = (VerificationPreSessionSmartAction) SmartActionManager.a(VerificationPreSessionSmartAction.class, this, this.a);
        this.verified = verificationPreSessionSmartAction != null ? verificationPreSessionSmartAction.verified : false;
        this.notifiedAt = verificationPreSessionSmartAction != null ? verificationPreSessionSmartAction.notifiedAt : null;
        this.endedAt = verificationPreSessionSmartAction != null ? verificationPreSessionSmartAction.endedAt : null;
        this.status = verificationPreSessionSmartAction != null ? verificationPreSessionSmartAction.status : null;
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
    public final boolean getVerified() {
        return this.verified;
    }

    public final void n() {
        this.verified = true;
    }

    public VerificationPreSessionSmartAction(int i) {
        Intrinsics.checkNotNullParameter("verificationCache.json", "cacheFilePath");
        this.a = "verificationCache.json";
    }

    @Override // co.ujet.android.smartaction.PreSessionSmartAction
    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "notifiedTime");
        this.notifiedAt = str;
    }
}
