package com.disney.id.android;

import android.content.Context;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.lightbox.LightboxActivity;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;

/* JADX INFO: compiled from: OneIDBiometricSupport.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J\"\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0003H&J\u001c\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u000e\u001a\u00020\u000bH&¨\u0006\u000f"}, d2 = {"Lcom/disney/id/android/BiometricSupport;", "", "encryptAfterAuthenticate", "", "lightboxActivity", "Lcom/disney/id/android/lightbox/LightboxActivity;", "plainText", "getBridgeBiometricResponse", "stateKeyToUse", "conversationID", "isBiometricEnabled", "", "context", "Landroid/content/Context;", "isOptedOut", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface BiometricSupport {
    String encryptAfterAuthenticate(LightboxActivity lightboxActivity, String plainText);

    String getBridgeBiometricResponse(LightboxActivity lightboxActivity, String stateKeyToUse, String conversationID);

    boolean isBiometricEnabled(Context context, String conversationID);

    boolean isOptedOut();

    /* JADX INFO: compiled from: OneIDBiometricSupport.kt */
    @Metadata(k = 3, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class DefaultImpls {
        public static /* synthetic */ boolean isBiometricEnabled$default(BiometricSupport biometricSupport, Context context, String str, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isBiometricEnabled");
            }
            if ((i & 2) != 0) {
                str = null;
            }
            return biometricSupport.isBiometricEnabled(context, str);
        }
    }
}
