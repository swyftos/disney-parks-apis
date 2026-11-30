package com.disney.wdpro.reservation_mods.manager;

import android.accounts.AuthenticatorException;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.reservation_mods.ReservationModsConfiguration;
import java.util.LinkedHashMap;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0019\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0014\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/reservation_mods/manager/CancelReservationManagerImpl;", "Lcom/disney/wdpro/reservation_mods/manager/CancelReservationManager;", "authManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "configuration", "Lcom/disney/wdpro/reservation_mods/ReservationModsConfiguration;", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/reservation_mods/ReservationModsConfiguration;)V", "getCookies", "Lcom/disney/wdpro/reservation_mods/manager/CancelReservationManager$CookiesEvent;", "refreshToken", "Lcom/disney/wdpro/reservation_mods/manager/CancelReservationManager$RefreshTokenEvent;", "getProfileToken", "", "tokenType", "Companion", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CancelReservationManagerImpl implements CancelReservationManager {

    @NotNull
    public static final String AUTH_TOKEN_COOKIE_NAME = "pep_oauth_token";

    @NotNull
    public static final String CONVERSATION_ID_NAME = "conversationID";

    @NotNull
    public static final String ENV_OVERRIDE_COOKIE_NAME = "appEnvOverride";

    @NotNull
    public static final String PROD_ENV = "production";

    @NotNull
    private AuthenticationManager authManager;

    @NotNull
    private ReservationModsConfiguration configuration;

    @Inject
    public CancelReservationManagerImpl(@NotNull AuthenticationManager authenticationManager, @NotNull ReservationModsConfiguration reservationModsConfiguration) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authManager");
        Intrinsics.checkNotNullParameter(reservationModsConfiguration, "configuration");
        this.authManager = authenticationManager;
        this.configuration = reservationModsConfiguration;
    }

    private final String getProfileToken(String tokenType) {
        if (!this.authManager.isUserAuthenticated()) {
            return null;
        }
        try {
            AuthenticationManager authenticationManager = this.authManager;
            if (tokenType == null) {
                tokenType = "";
            }
            return authenticationManager.getAuthToken(tokenType, authenticationManager.getUserSwid(), false);
        } catch (AuthenticatorException unused) {
            return null;
        }
    }

    @Override // com.disney.wdpro.reservation_mods.manager.CancelReservationManager
    @NotNull
    public CancelReservationManager.CookiesEvent getCookies() {
        String lowerCase;
        CancelReservationManager.CookiesEvent cookiesEvent = new CancelReservationManager.CookiesEvent();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            AuthenticationManager authenticationManager = this.authManager;
            linkedHashMap.put(AUTH_TOKEN_COOKIE_NAME, authenticationManager.getAuthToken("com.disney.android.guest", authenticationManager.getUserSwid(), false));
            linkedHashMap.put(CONVERSATION_ID_NAME, this.configuration.getConversationId());
            if (!StringsKt.equals("production", this.configuration.getEnvironmentName(), true)) {
                String environmentName = this.configuration.getEnvironmentName();
                if (environmentName != null) {
                    lowerCase = environmentName.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                linkedHashMap.put(ENV_OVERRIDE_COOKIE_NAME, lowerCase);
            }
            cookiesEvent.setResult(linkedHashMap);
            return cookiesEvent;
        } catch (AuthenticatorException unused) {
            cookiesEvent.setResult(false);
            return cookiesEvent;
        }
    }

    @Override // com.disney.wdpro.reservation_mods.manager.CancelReservationManager
    @NotNull
    public CancelReservationManager.RefreshTokenEvent refreshToken() {
        CancelReservationManager.RefreshTokenEvent refreshTokenEvent = new CancelReservationManager.RefreshTokenEvent();
        refreshTokenEvent.setResult(new CancelReservationManager.RefreshTokenInfo(this.authManager.isUserAuthenticated(), getProfileToken("com.disney.android.guest"), getProfileToken("com.disney.android.guest.refresh"), getProfileToken("com.disney.android.jwt")));
        return refreshTokenEvent;
    }
}
