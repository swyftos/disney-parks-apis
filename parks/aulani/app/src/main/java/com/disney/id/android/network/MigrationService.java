package com.disney.id.android.network;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.OneIDRecoveryContext;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* JADX INFO: compiled from: MigrationService.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u0000 \r2\u00020\u0001:\u0001\rJH\u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0001\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\b\b\u0001\u0010\u0002\u001a\u00020\u000bH§@¢\u0006\u0002\u0010\f¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/id/android/network/MigrationService;", "", "migrateToken", "Lcom/disney/id/android/network/NetworkResponse;", "Lcom/disney/id/android/network/OrchestrationResponse;", "Lcom/disney/id/android/network/MigrationTokenResponseBody;", "Lcom/disney/id/android/network/NetworkError;", OneIDRecoveryContext.ACCESS_TOKEN, "", "clientId", "swid", "Lcom/disney/id/android/network/MigrateTokenRequestBody;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/network/MigrateTokenRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface MigrationService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @POST("{clientId}/exchange-legacy-token/swid/{swid}")
    Object migrateToken(@Header("Authorization") String str, @Path("clientId") String str2, @Path("swid") String str3, @Body MigrateTokenRequestBody migrateTokenRequestBody, Continuation<? super NetworkResponse<OrchestrationResponse<MigrationTokenResponseBody>, NetworkError>> continuation);

    /* JADX INFO: compiled from: MigrationService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/id/android/network/MigrationService$Companion;", "", "<init>", "()V", "CLIENT_ID", "", "SWID", "GET_MIGRATE_TOKEN_PATH", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String CLIENT_ID = "clientId";
        private static final String GET_MIGRATE_TOKEN_PATH = "{clientId}/exchange-legacy-token/swid/{swid}";
        private static final String SWID = "swid";

        private Companion() {
        }
    }
}
