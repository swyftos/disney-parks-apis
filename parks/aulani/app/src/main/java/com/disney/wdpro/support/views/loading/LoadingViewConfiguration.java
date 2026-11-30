package com.disney.wdpro.support.views.loading;

import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingViewConfiguration.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b!\b\u0086\b\u0018\u0000 .2\u00020\u0001:\u0001.Bi\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u000eHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J}\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010*\u001a\u00020\u000e2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\t\u0010-\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006/"}, d2 = {"Lcom/disney/wdpro/support/views/loading/LoadingViewConfiguration;", "", "timeout", "", "errorIcon", "", "contentColor", "gradientColor1", "gradientColor2", "loadingText", "loadingIcon", "errorText", "retryText", ErrorBannerFragment.WITH_RETRY, "", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getContentColor", "()Ljava/lang/String;", "getErrorIcon", "getErrorText", "getGradientColor1", "getGradientColor2", "getLoadingIcon", "getLoadingText", "getRetryText", "getTimeout", "()I", "getWithRetry", "()Z", "setWithRetry", "(Z)V", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class LoadingViewConfiguration {
    private static final int DEFAULT_TIMEOUT = 5;
    private final String contentColor;
    private final String errorIcon;
    private final String errorText;
    private final String gradientColor1;
    private final String gradientColor2;
    private final String loadingIcon;
    private final String loadingText;
    private final String retryText;
    private final int timeout;
    private boolean withRetry;

    public static /* synthetic */ LoadingViewConfiguration copy$default(LoadingViewConfiguration loadingViewConfiguration, int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = loadingViewConfiguration.timeout;
        }
        if ((i2 & 2) != 0) {
            str = loadingViewConfiguration.errorIcon;
        }
        if ((i2 & 4) != 0) {
            str2 = loadingViewConfiguration.contentColor;
        }
        if ((i2 & 8) != 0) {
            str3 = loadingViewConfiguration.gradientColor1;
        }
        if ((i2 & 16) != 0) {
            str4 = loadingViewConfiguration.gradientColor2;
        }
        if ((i2 & 32) != 0) {
            str5 = loadingViewConfiguration.loadingText;
        }
        if ((i2 & 64) != 0) {
            str6 = loadingViewConfiguration.loadingIcon;
        }
        if ((i2 & 128) != 0) {
            str7 = loadingViewConfiguration.errorText;
        }
        if ((i2 & 256) != 0) {
            str8 = loadingViewConfiguration.retryText;
        }
        if ((i2 & 512) != 0) {
            z = loadingViewConfiguration.withRetry;
        }
        String str9 = str8;
        boolean z2 = z;
        String str10 = str6;
        String str11 = str7;
        String str12 = str4;
        String str13 = str5;
        return loadingViewConfiguration.copy(i, str, str2, str3, str12, str13, str10, str11, str9, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTimeout() {
        return this.timeout;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getWithRetry() {
        return this.withRetry;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getErrorIcon() {
        return this.errorIcon;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContentColor() {
        return this.contentColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGradientColor1() {
        return this.gradientColor1;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGradientColor2() {
        return this.gradientColor2;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLoadingText() {
        return this.loadingText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLoadingIcon() {
        return this.loadingIcon;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getErrorText() {
        return this.errorText;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRetryText() {
        return this.retryText;
    }

    public final LoadingViewConfiguration copy(int timeout, String errorIcon, String contentColor, String gradientColor1, String gradientColor2, String loadingText, String loadingIcon, String errorText, String retryText, boolean withRetry) {
        return new LoadingViewConfiguration(timeout, errorIcon, contentColor, gradientColor1, gradientColor2, loadingText, loadingIcon, errorText, retryText, withRetry);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadingViewConfiguration)) {
            return false;
        }
        LoadingViewConfiguration loadingViewConfiguration = (LoadingViewConfiguration) other;
        return this.timeout == loadingViewConfiguration.timeout && Intrinsics.areEqual(this.errorIcon, loadingViewConfiguration.errorIcon) && Intrinsics.areEqual(this.contentColor, loadingViewConfiguration.contentColor) && Intrinsics.areEqual(this.gradientColor1, loadingViewConfiguration.gradientColor1) && Intrinsics.areEqual(this.gradientColor2, loadingViewConfiguration.gradientColor2) && Intrinsics.areEqual(this.loadingText, loadingViewConfiguration.loadingText) && Intrinsics.areEqual(this.loadingIcon, loadingViewConfiguration.loadingIcon) && Intrinsics.areEqual(this.errorText, loadingViewConfiguration.errorText) && Intrinsics.areEqual(this.retryText, loadingViewConfiguration.retryText) && this.withRetry == loadingViewConfiguration.withRetry;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public int hashCode() {
        int iHashCode = Integer.hashCode(this.timeout) * 31;
        String str = this.errorIcon;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.contentColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.gradientColor1;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.gradientColor2;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.loadingText;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.loadingIcon;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.errorText;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.retryText;
        int iHashCode9 = (iHashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31;
        boolean z = this.withRetry;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        return iHashCode9 + r3;
    }

    public String toString() {
        return "LoadingViewConfiguration(timeout=" + this.timeout + ", errorIcon=" + this.errorIcon + ", contentColor=" + this.contentColor + ", gradientColor1=" + this.gradientColor1 + ", gradientColor2=" + this.gradientColor2 + ", loadingText=" + this.loadingText + ", loadingIcon=" + this.loadingIcon + ", errorText=" + this.errorText + ", retryText=" + this.retryText + ", withRetry=" + this.withRetry + ')';
    }

    public LoadingViewConfiguration(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z) {
        this.timeout = i;
        this.errorIcon = str;
        this.contentColor = str2;
        this.gradientColor1 = str3;
        this.gradientColor2 = str4;
        this.loadingText = str5;
        this.loadingIcon = str6;
        this.errorText = str7;
        this.retryText = str8;
        this.withRetry = z;
    }

    public /* synthetic */ LoadingViewConfiguration(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 5 : i, str, str2, str3, str4, str5, str6, str7, str8, (i2 & 512) != 0 ? true : z);
    }

    public final int getTimeout() {
        return this.timeout;
    }

    public final String getErrorIcon() {
        return this.errorIcon;
    }

    public final String getContentColor() {
        return this.contentColor;
    }

    public final String getGradientColor1() {
        return this.gradientColor1;
    }

    public final String getGradientColor2() {
        return this.gradientColor2;
    }

    public final String getLoadingText() {
        return this.loadingText;
    }

    public final String getLoadingIcon() {
        return this.loadingIcon;
    }

    public final String getErrorText() {
        return this.errorText;
    }

    public final String getRetryText() {
        return this.retryText;
    }

    public final boolean getWithRetry() {
        return this.withRetry;
    }

    public final void setWithRetry(boolean z) {
        this.withRetry = z;
    }
}
