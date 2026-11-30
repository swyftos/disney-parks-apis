package com.disney.id.android.network;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IdentityProviderService.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u001aR\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0080@¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"revokeRefreshToken", "Lcom/disney/id/android/network/NetworkResponse;", "", "Lcom/disney/id/android/network/NetworkErrorResponse;", "Lcom/disney/id/android/network/IdentityProviderService;", "transactionId", "", "conversationId", "reportingBase64", "clientId", "token", "(Lcom/disney/id/android/network/IdentityProviderService;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class IdentityProviderServiceKt {
    public static /* synthetic */ Object revokeRefreshToken$default(IdentityProviderService identityProviderService, String str, String str2, String str3, String str4, String str5, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return revokeRefreshToken(identityProviderService, str, str2, str3, str4, str5, continuation);
    }

    public static final Object revokeRefreshToken(IdentityProviderService identityProviderService, String str, String str2, String str3, String str4, String str5, Continuation<? super NetworkResponse<Unit, NetworkErrorResponse>> continuation) {
        return identityProviderService.revokeToken(str, str2, str3, str4, str5, "refresh_token", continuation);
    }
}
