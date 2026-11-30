package com.disney.wdpro.glimmer.manager;

import android.accounts.AuthenticatorException;
import android.content.Context;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity;
import com.disney.wdpro.support.exception.ExceptionHandler;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class LoginTokenManager {
    public static final Companion Companion = new Companion(null);
    private static Integer accessTokenTtl;
    private static LoginTokenManager instance;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LoginTokenManager getInstance() {
            if (LoginTokenManager.instance == null) {
                synchronized (LoginTokenManager.class) {
                    try {
                        if (LoginTokenManager.instance == null) {
                            LoginTokenManager.instance = new LoginTokenManager();
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            LoginTokenManager loginTokenManager = LoginTokenManager.instance;
            Intrinsics.checkNotNull(loginTokenManager);
            return loginTokenManager;
        }
    }

    public final String getGuestToken(Context context, AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        try {
            if (!shouldRefreshNativeToken(context)) {
                return SharedPreferenceUtility.getString(context, HybridWebViewActivity.SP_ACCESS_TOKEN_KEY, "");
            }
            String authToken = authenticationManager.getAuthToken("com.disney.wdpro.android.mdx.guest", authenticationManager.getUserSwid(), false);
            SharedPreferenceUtility.putString(context, HybridWebViewActivity.SP_ACCESS_TOKEN_KEY, authToken);
            return authToken;
        } catch (AuthenticatorException e) {
            ExceptionHandler.authenticator(e).handleException();
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0021  */
    public final boolean shouldRefreshNativeToken(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        long jCurrentTimeMillis = System.currentTimeMillis() - SharedPreferenceUtility.getLong(context, HybridWebViewActivity.SP_TOKEN_START_TIME_KEY, -1L);
        Integer num = accessTokenTtl;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            if (num.intValue() <= 0) {
                accessTokenTtl = Integer.valueOf(SharedPreferenceUtility.getInt(context, HybridWebViewActivity.SP_TTL, 7776000));
            }
        } else {
            accessTokenTtl = Integer.valueOf(SharedPreferenceUtility.getInt(context, HybridWebViewActivity.SP_TTL, 7776000));
        }
        long j = jCurrentTimeMillis + ((long) 180000);
        Integer num2 = accessTokenTtl;
        Intrinsics.checkNotNull(num2);
        if (j < ((long) num2.intValue()) * 1000) {
            return false;
        }
        Integer num3 = accessTokenTtl;
        return num3 == null || num3.intValue() != 0;
    }
}
