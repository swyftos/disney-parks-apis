package com.disney.wdpro.commons.managers;

import android.content.Context;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.commons.R;
import com.disney.wdpro.dlog.DLog;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.threatmetrix.TrustDefenderMobile.ProfileNotifyV2;
import com.threatmetrix.TrustDefenderMobile.TrustDefenderMobile;
import java.util.UUID;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TrustDefenderManager.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/commons/managers/TrustDefenderManager;", "", "context", "Landroid/content/Context;", "trustDefenderMobile", "Lcom/threatmetrix/TrustDefenderMobile/TrustDefenderMobile;", "(Landroid/content/Context;Lcom/threatmetrix/TrustDefenderMobile/TrustDefenderMobile;)V", "getSessionID", "", "startProfiling", "", "tidyUp", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class TrustDefenderManager {
    private Context context;
    private TrustDefenderMobile trustDefenderMobile;

    @Inject
    public TrustDefenderManager(Context context, TrustDefenderMobile trustDefenderMobile) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(trustDefenderMobile, "trustDefenderMobile");
        this.context = context;
        this.trustDefenderMobile = trustDefenderMobile;
    }

    public final void startProfiling() {
        try {
            this.trustDefenderMobile.setCompletionNotifier(new ProfileNotifyV2() { // from class: com.disney.wdpro.commons.managers.TrustDefenderManager$$ExternalSyntheticLambda0
                public final void complete(TrustDefenderMobile.THMStatusCode tHMStatusCode) {
                    TrustDefenderManager.startProfiling$lambda$0(tHMStatusCode);
                }
            });
        } catch (InterruptedException e) {
            DLog.e("Could not start ThreatMetrix: TrustDefenderProfile", e);
        }
        this.trustDefenderMobile.setSessionID(UUID.randomUUID().toString());
        TrustDefenderMobile trustDefenderMobile = this.trustDefenderMobile;
        Context context = this.context;
        trustDefenderMobile.doProfileRequest(context, context.getString(R.string.threat_metrix_org_id));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startProfiling$lambda$0(TrustDefenderMobile.THMStatusCode tHMStatusCode) {
        DLog.i("ThreatMetrix: TrustDefenderMobile.THMStatusCode: " + tHMStatusCode, new Object[0]);
        if (tHMStatusCode == TrustDefenderMobile.THMStatusCode.THM_OK) {
            DLog.i("ThreatMetrix: TrustDefenderProfile Success", new Object[0]);
        }
    }

    public final String getSessionID() {
        String sessionID = this.trustDefenderMobile.getSessionID();
        Intrinsics.checkNotNullExpressionValue(sessionID, "trustDefenderMobile.sessionID");
        return sessionID;
    }

    public final void tidyUp() {
        this.trustDefenderMobile.tidyUp();
    }
}
