package com.disney.wdpro.profile_ui.utils;

import android.content.Context;
import com.disney.wdpro.analytics.m;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes23.dex */
@Singleton
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0002\u0016\u0015B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/LoginAnalytics;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Landroid/content/Context;)V", "", "successEvent", "", "loginType", "isShowingPassword", "", "trackSignInEvent", "(ZIZ)V", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Landroid/content/Context;", "Companion", "LoginType", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LoginAnalytics {
    public static final int FINGERPRINT = 1;
    public static final int MANUAL = 0;

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final Context context;

    @Retention(RetentionPolicy.SOURCE)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/LoginAnalytics$LoginType;", "", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public @interface LoginType {
    }

    @Inject
    public LoginAnalytics(@NotNull com.disney.wdpro.analytics.k kVar, @NotNull AuthenticationManager authenticationManager, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(context, "context");
        this.analyticsHelper = kVar;
        this.authenticationManager = authenticationManager;
        this.context = context;
    }

    public final void trackSignInEvent(boolean successEvent, int loginType, boolean isShowingPassword) {
        String str = successEvent ? AnalyticsConstants.ACTION_SIGN_IN_COMPLETE : AnalyticsConstants.ACTION_SIGN_IN_UNSUCCESSFUL;
        String str2 = "Manual";
        if (loginType != 0 && loginType == 1) {
            str2 = AnalyticsConstants.LOGIN_TYPE_FINGERPRINT;
        }
        m.a aVarC = new m.a(str).c("link.category", AnalyticsConstants.SIGN_IN_LINK_CATEGORY).c(AnalyticsConstants.LOGIN_TYPE, str2).c(AnalyticsConstants.TOUCH_ID_ENABLED, "0");
        if (successEvent) {
            aVarC.c(AnalyticsConstants.PW_SHOWN, isShowingPassword ? AnalyticsConstants.CONTEXT_VALUE_ONE : "0");
            aVarC.c(AnalyticsConstants.LOGIN_COUNT, AnalyticsConstants.CONTEXT_VALUE_ONE);
            aVarC.c(AnalyticsConstants.GUEST_SWID, this.authenticationManager.getUserSwid());
        } else {
            aVarC.c(AnalyticsConstants.LOGIN_FAIL_COUNT, AnalyticsConstants.CONTEXT_VALUE_ONE);
        }
        this.analyticsHelper.l(aVarC.d());
    }
}
