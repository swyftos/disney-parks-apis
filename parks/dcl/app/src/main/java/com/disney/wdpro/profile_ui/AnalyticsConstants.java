package com.disney.wdpro.profile_ui;

import com.google.common.collect.Maps;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: AnalyticsConstants.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010'\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010&\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003RT\u0010\b\u001aB\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006* \u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tRT\u0010\n\u001aB\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006* \u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\tRT\u0010\u000b\u001aB\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006* \u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\tRT\u0010\f\u001aB\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006* \u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\tRT\u0010\r\u001aB\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006* \u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\tRT\u0010\u000e\u001aB\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006* \u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\tRT\u0010\u000f\u001aB\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006* \u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\tRT\u0010\u0010\u001aB\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006* \u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\tRT\u0010\u0011\u001aB\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006* \u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\tRT\u0010\u0012\u001aB\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006* \u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\tRT\u0010\u0013\u001aB\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006* \u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/profile_ui/AnalyticsConstants;", "", "<init>", "()V", "", "", "kotlin.jvm.PlatformType", "", "ACCOUNT_LINK_CATEGORY_CONTEXT_ENTRY", "Ljava/util/Map$Entry;", "PROFILE_LINK_CATEGORY_CONTEXT_ENTRY", "REG_LINK_CATEGORY_CONTEXT_ENTRY", "FINDER_LINK_CATEGORY_CONTEXT_ENTRY", "DASHBOARD_LINK_CATEGORY_CONTEXT_ENTRY", "SIGN_IN_LINK_CATEGORY_CONTEXT_ENTRY", "WELCOME_LINK_CATEGORY_CONTEXT_ENTRY", "ABOUT_LINK_CATEGORY_CONTEXT_ENTRY", "PW_LOCKOUT_LINK_CATEGORY_CONTEXT_ENTRY", "PW_SECURITY_LOCKOUT_LINK_CATEGORY_CONTEXT_ENTRY", "USER_ALERT_TITLE_MESSAGE_ENTRY", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AnalyticsConstants {
    public static final AnalyticsConstants INSTANCE = new AnalyticsConstants();

    @JvmField
    public static final Map.Entry<String, String> ACCOUNT_LINK_CATEGORY_CONTEXT_ENTRY = Maps.immutableEntry(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.LINK_CATEGORY_KEY, "Account");

    @JvmField
    public static final Map.Entry<String, String> PROFILE_LINK_CATEGORY_CONTEXT_ENTRY = Maps.immutableEntry(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.LINK_CATEGORY_KEY, "Profile");

    @JvmField
    public static final Map.Entry<String, String> REG_LINK_CATEGORY_CONTEXT_ENTRY = Maps.immutableEntry(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.LINK_CATEGORY_KEY, "Reg");

    @JvmField
    public static final Map.Entry<String, String> FINDER_LINK_CATEGORY_CONTEXT_ENTRY = Maps.immutableEntry(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.LINK_CATEGORY_KEY, "Finder");

    @JvmField
    public static final Map.Entry<String, String> DASHBOARD_LINK_CATEGORY_CONTEXT_ENTRY = Maps.immutableEntry(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.LINK_CATEGORY_KEY, "Dashboard");

    @JvmField
    public static final Map.Entry<String, String> SIGN_IN_LINK_CATEGORY_CONTEXT_ENTRY = Maps.immutableEntry(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.LINK_CATEGORY_KEY, "SignIn");

    @JvmField
    public static final Map.Entry<String, String> WELCOME_LINK_CATEGORY_CONTEXT_ENTRY = Maps.immutableEntry(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.LINK_CATEGORY_KEY, "Welcome");

    @JvmField
    public static final Map.Entry<String, String> ABOUT_LINK_CATEGORY_CONTEXT_ENTRY = Maps.immutableEntry(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.LINK_CATEGORY_KEY, "About");

    @JvmField
    public static final Map.Entry<String, String> PW_LOCKOUT_LINK_CATEGORY_CONTEXT_ENTRY = Maps.immutableEntry(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.LINK_CATEGORY_KEY, "PWLockout");

    @JvmField
    public static final Map.Entry<String, String> PW_SECURITY_LOCKOUT_LINK_CATEGORY_CONTEXT_ENTRY = Maps.immutableEntry(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.LINK_CATEGORY_KEY, "ResetPassword");

    @JvmField
    public static final Map.Entry<String, String> USER_ALERT_TITLE_MESSAGE_ENTRY = Maps.immutableEntry("alert.title", "Profile");

    private AnalyticsConstants() {
    }
}
