package com.disney.wdpro.hybrid_framework.ui.manager;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.bridge.HybridConstant;
import com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007J.\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0011J<\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/ui/manager/HybridLoginManager;", "", "<init>", "()V", "isNativeTokenExpire", "", "context", "Landroid/content/Context;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "shouldRefreshNativeToken", "clearTokenAndTtl", "", "navigateToLogin", "navigator", "Lcom/disney/wdpro/aligator/Navigator;", "loginHybridUrl", "", "isSimplifiedChinese", "authzClientId", "authClientId", "navigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "Companion", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HybridLoginManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int DEFAULT_REFRESH_TTL = 7776000;
    private static final int DEFAULT_TOKEN_TIME = 180000;
    private static Integer accessTokenTtl;
    private static HybridLoginManager instance;
    private static boolean isLogoutReminderShow;
    private static Integer refreshTtl;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0011\u001a\u00020\u0010R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/ui/manager/HybridLoginManager$Companion;", "", "<init>", "()V", "refreshTtl", "", "Ljava/lang/Integer;", "accessTokenTtl", "DEFAULT_REFRESH_TTL", "DEFAULT_TOKEN_TIME", "isLogoutReminderShow", "", "()Z", "setLogoutReminderShow", "(Z)V", "instance", "Lcom/disney/wdpro/hybrid_framework/ui/manager/HybridLoginManager;", "getInstance", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HybridLoginManager getInstance() {
            if (HybridLoginManager.instance == null) {
                synchronized (HybridLoginManager.class) {
                    try {
                        if (HybridLoginManager.instance == null) {
                            HybridLoginManager.instance = new HybridLoginManager();
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            HybridLoginManager hybridLoginManager = HybridLoginManager.instance;
            Intrinsics.checkNotNull(hybridLoginManager);
            return hybridLoginManager;
        }

        public final boolean isLogoutReminderShow() {
            return HybridLoginManager.isLogoutReminderShow;
        }

        public final void setLogoutReminderShow(boolean z) {
            HybridLoginManager.isLogoutReminderShow = z;
        }
    }

    public final void clearTokenAndTtl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferenceUtility.putLong(context, HybridWebViewActivity.SP_TOKEN_START_TIME_KEY, 0L);
        SharedPreferenceUtility.putInt(context, HybridWebViewActivity.SP_REFRESH_TTL, 0);
        SharedPreferenceUtility.putInt(context, HybridWebViewActivity.SP_TTL, 0);
        SharedPreferenceUtility.putString(context, HybridWebViewActivity.SP_ACCESS_TOKEN_KEY, "");
        accessTokenTtl = 0;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0034  */
    public final boolean isNativeTokenExpire(Context context, AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        long j = SharedPreferenceUtility.getLong(context, HybridWebViewActivity.SP_TOKEN_START_TIME_KEY, -1L);
        if (j == -1) {
            SharedPreferenceUtility.putLong(context, HybridWebViewActivity.SP_TOKEN_START_TIME_KEY, System.currentTimeMillis());
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        Integer num = refreshTtl;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            if (num.intValue() <= 0) {
                refreshTtl = Integer.valueOf(SharedPreferenceUtility.getInt(context, HybridWebViewActivity.SP_REFRESH_TTL, DEFAULT_REFRESH_TTL));
            }
        } else {
            refreshTtl = Integer.valueOf(SharedPreferenceUtility.getInt(context, HybridWebViewActivity.SP_REFRESH_TTL, DEFAULT_REFRESH_TTL));
        }
        Integer num2 = refreshTtl;
        Intrinsics.checkNotNull(num2);
        if (jCurrentTimeMillis <= ((long) num2.intValue()) * 1000) {
            return false;
        }
        authenticationManager.logout();
        return true;
    }

    public final void navigateToLogin(Context context, Navigator navigator, String loginHybridUrl, boolean isSimplifiedChinese, String authzClientId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(loginHybridUrl, "loginHybridUrl");
        Intrinsics.checkNotNullParameter(authzClientId, "authzClientId");
        navigateToLogin(context, navigator, loginHybridUrl, isSimplifiedChinese, authzClientId, null);
    }

    public final void navigateToLogin(Context context, Navigator navigator, String loginHybridUrl, boolean isSimplifiedChinese, String authClientId, NavigationEntry navigationEntry) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(loginHybridUrl, "loginHybridUrl");
        Intrinsics.checkNotNullParameter(authClientId, "authClientId");
        Intent intent = new Intent(context, (Class<?>) HybridWebViewActivity.class);
        Bundle bundle = new Bundle();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(loginHybridUrl, Arrays.copyOf(new Object[]{isSimplifiedChinese ? "zh/" : "en/"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        builderBuildUpon.appendQueryParameter("sourceid", authClientId);
        bundle.putString(HybridConstant.HYBRID_URL_KEY, builderBuildUpon.toString());
        bundle.putBoolean(HybridConstant.HYBRID_IS_LOGIN, true);
        bundle.putBoolean(HybridConstant.HYBRID_FORM_RIGHT_ANIMATION, true);
        if (navigationEntry != null && (navigationEntry instanceof IntentNavigationEntry)) {
            bundle.putParcelable(HybridConstant.HYBRID_LOGIN_SUCCESS_NAVIGATOR_ENTRY, navigationEntry);
            bundle.putParcelable(HybridConstant.HYBRID_LOGIN_SUCCESS_NAVIGATOR_ENTRY_BUNDLE, ((Intent) ((IntentNavigationEntry) navigationEntry).getTarget()).getExtras());
        }
        intent.putExtras(bundle);
        IntentNavigationEntry.Builder builder = new IntentNavigationEntry.Builder(intent);
        Integer REQUEST_SIGNIN = BaseActivity.REQUEST_SIGNIN;
        Intrinsics.checkNotNullExpressionValue(REQUEST_SIGNIN, "REQUEST_SIGNIN");
        navigator.navigateTo((NavigationEntry) ((IntentNavigationEntry.Builder) builder.withRequestCode(REQUEST_SIGNIN.intValue()).withAnimations(new SlidingFromRightAnimation())).build());
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0021  */
    public final boolean shouldRefreshNativeToken(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        long jCurrentTimeMillis = System.currentTimeMillis() - SharedPreferenceUtility.getLong(context, HybridWebViewActivity.SP_TOKEN_START_TIME_KEY, -1L);
        Integer num = accessTokenTtl;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            if (num.intValue() <= 0) {
                accessTokenTtl = Integer.valueOf(SharedPreferenceUtility.getInt(context, HybridWebViewActivity.SP_TTL, DEFAULT_REFRESH_TTL));
            }
        } else {
            accessTokenTtl = Integer.valueOf(SharedPreferenceUtility.getInt(context, HybridWebViewActivity.SP_TTL, DEFAULT_REFRESH_TTL));
        }
        long j = jCurrentTimeMillis + ((long) DEFAULT_TOKEN_TIME);
        Integer num2 = accessTokenTtl;
        Intrinsics.checkNotNull(num2);
        if (j < ((long) num2.intValue()) * 1000) {
            return false;
        }
        Integer num3 = accessTokenTtl;
        return num3 == null || num3.intValue() != 0;
    }
}
