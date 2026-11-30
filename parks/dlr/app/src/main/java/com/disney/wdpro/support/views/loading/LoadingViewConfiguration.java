package com.disney.wdpro.support.views.loading;

import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.support.views.loading.b, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0001\u0011Bk\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0084\u0001\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001e\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001f\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b \u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b!\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\"\u0010\u0014R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b#\u0010\u0014R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b$\u0010\u0014R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/disney/wdpro/support/views/loading/b;", "", "", "timeout", "", "errorIcon", "contentColor", "gradientColor1", "gradientColor2", "loadingText", "loadingIcon", "errorText", "retryText", "", ErrorBannerFragment.WITH_RETRY, "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "a", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/disney/wdpro/support/views/loading/b;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "I", "j", "Ljava/lang/String;", "d", "c", "f", "g", "h", "getLoadingIcon", "e", "i", "Z", "k", "()Z", "setWithRetry", "(Z)V", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LoadingViewConfiguration {
    private static final int DEFAULT_TIMEOUT = 5;

    @Nullable
    private final String contentColor;

    @Nullable
    private final String errorIcon;

    @Nullable
    private final String errorText;

    @Nullable
    private final String gradientColor1;

    @Nullable
    private final String gradientColor2;

    @Nullable
    private final String loadingIcon;

    @Nullable
    private final String loadingText;

    @Nullable
    private final String retryText;
    private final int timeout;
    private boolean withRetry;
    public static final int $stable = 8;

    public LoadingViewConfiguration(int i, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, boolean z) {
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

    public static /* synthetic */ LoadingViewConfiguration b(LoadingViewConfiguration loadingViewConfiguration, int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, int i2, Object obj) {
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
        return loadingViewConfiguration.a(i, str, str2, str3, str12, str13, str10, str11, str9, z2);
    }

    @NotNull
    public final LoadingViewConfiguration a(int timeout, @Nullable String errorIcon, @Nullable String contentColor, @Nullable String gradientColor1, @Nullable String gradientColor2, @Nullable String loadingText, @Nullable String loadingIcon, @Nullable String errorText, @Nullable String retryText, boolean withRetry) {
        return new LoadingViewConfiguration(timeout, errorIcon, contentColor, gradientColor1, gradientColor2, loadingText, loadingIcon, errorText, retryText, withRetry);
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getContentColor() {
        return this.contentColor;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getErrorIcon() {
        return this.errorIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getErrorText() {
        return this.errorText;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadingViewConfiguration)) {
            return false;
        }
        LoadingViewConfiguration loadingViewConfiguration = (LoadingViewConfiguration) other;
        return this.timeout == loadingViewConfiguration.timeout && Intrinsics.areEqual(this.errorIcon, loadingViewConfiguration.errorIcon) && Intrinsics.areEqual(this.contentColor, loadingViewConfiguration.contentColor) && Intrinsics.areEqual(this.gradientColor1, loadingViewConfiguration.gradientColor1) && Intrinsics.areEqual(this.gradientColor2, loadingViewConfiguration.gradientColor2) && Intrinsics.areEqual(this.loadingText, loadingViewConfiguration.loadingText) && Intrinsics.areEqual(this.loadingIcon, loadingViewConfiguration.loadingIcon) && Intrinsics.areEqual(this.errorText, loadingViewConfiguration.errorText) && Intrinsics.areEqual(this.retryText, loadingViewConfiguration.retryText) && this.withRetry == loadingViewConfiguration.withRetry;
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getGradientColor1() {
        return this.gradientColor1;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getGradientColor2() {
        return this.gradientColor2;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getLoadingText() {
        return this.loadingText;
    }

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
        return ((iHashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31) + Boolean.hashCode(this.withRetry);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getRetryText() {
        return this.retryText;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getTimeout() {
        return this.timeout;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getWithRetry() {
        return this.withRetry;
    }

    @NotNull
    public String toString() {
        return "LoadingViewConfiguration(timeout=" + this.timeout + ", errorIcon=" + this.errorIcon + ", contentColor=" + this.contentColor + ", gradientColor1=" + this.gradientColor1 + ", gradientColor2=" + this.gradientColor2 + ", loadingText=" + this.loadingText + ", loadingIcon=" + this.loadingIcon + ", errorText=" + this.errorText + ", retryText=" + this.retryText + ", withRetry=" + this.withRetry + ")";
    }

    public /* synthetic */ LoadingViewConfiguration(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 5 : i, str, str2, str3, str4, str5, str6, str7, str8, (i2 & 512) != 0 ? true : z);
    }
}
