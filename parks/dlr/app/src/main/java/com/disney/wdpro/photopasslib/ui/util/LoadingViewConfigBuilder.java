package com.disney.wdpro.photopasslib.ui.util;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0007\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0017\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0017\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0017\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001bR\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001bR\"\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0017\u001a\u0004\b(\u0010\u0019\"\u0004\b)\u0010\u001b¨\u0006*"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/util/LoadingViewConfigBuilder;", "", "", "timeout", "", "contentColor", "gradientColor1", "gradientColor2", "loadingText", "loadingIcon", "errorText", "errorIcon", "retryText", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/support/views/loading/b;", "build", "()Lcom/disney/wdpro/support/views/loading/b;", "I", "getTimeout", "()I", "setTimeout", "(I)V", "Ljava/lang/String;", "getContentColor", "()Ljava/lang/String;", "setContentColor", "(Ljava/lang/String;)V", "getGradientColor1", "setGradientColor1", "getGradientColor2", "setGradientColor2", "getLoadingText", "setLoadingText", "getLoadingIcon", "setLoadingIcon", "getErrorText", "setErrorText", "getErrorIcon", "setErrorIcon", "getRetryText", "setRetryText", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LoadingViewConfigBuilder {
    public static final int $stable = 8;

    @NotNull
    private String contentColor;

    @NotNull
    private String errorIcon;

    @NotNull
    private String errorText;

    @NotNull
    private String gradientColor1;

    @NotNull
    private String gradientColor2;

    @NotNull
    private String loadingIcon;

    @NotNull
    private String loadingText;

    @NotNull
    private String retryText;
    private int timeout;

    public LoadingViewConfigBuilder() {
        this(0, null, null, null, null, null, null, null, null, 511, null);
    }

    @NotNull
    public final com.disney.wdpro.support.views.loading.b build() {
        return new com.disney.wdpro.support.views.loading.b(this.timeout, this.errorIcon, this.contentColor, this.gradientColor1, this.gradientColor2, this.loadingText, this.loadingIcon, this.errorText, this.retryText, false, 512, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final String getContentColor() {
        return this.contentColor;
    }

    @NotNull
    public final String getErrorIcon() {
        return this.errorIcon;
    }

    @NotNull
    public final String getErrorText() {
        return this.errorText;
    }

    @NotNull
    public final String getGradientColor1() {
        return this.gradientColor1;
    }

    @NotNull
    public final String getGradientColor2() {
        return this.gradientColor2;
    }

    @NotNull
    public final String getLoadingIcon() {
        return this.loadingIcon;
    }

    @NotNull
    public final String getLoadingText() {
        return this.loadingText;
    }

    @NotNull
    public final String getRetryText() {
        return this.retryText;
    }

    public final int getTimeout() {
        return this.timeout;
    }

    public final void setContentColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.contentColor = str;
    }

    public final void setErrorIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorIcon = str;
    }

    public final void setErrorText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorText = str;
    }

    public final void setGradientColor1(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.gradientColor1 = str;
    }

    public final void setGradientColor2(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.gradientColor2 = str;
    }

    public final void setLoadingIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.loadingIcon = str;
    }

    public final void setLoadingText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.loadingText = str;
    }

    public final void setRetryText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.retryText = str;
    }

    public final void setTimeout(int i) {
        this.timeout = i;
    }

    public LoadingViewConfigBuilder(int i, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8) {
        Intrinsics.checkNotNullParameter(str, "contentColor");
        Intrinsics.checkNotNullParameter(str2, "gradientColor1");
        Intrinsics.checkNotNullParameter(str3, "gradientColor2");
        Intrinsics.checkNotNullParameter(str4, "loadingText");
        Intrinsics.checkNotNullParameter(str5, "loadingIcon");
        Intrinsics.checkNotNullParameter(str6, "errorText");
        Intrinsics.checkNotNullParameter(str7, "errorIcon");
        Intrinsics.checkNotNullParameter(str8, "retryText");
        this.timeout = i;
        this.contentColor = str;
        this.gradientColor1 = str2;
        this.gradientColor2 = str3;
        this.loadingText = str4;
        this.loadingIcon = str5;
        this.errorText = str6;
        this.errorIcon = str7;
        this.retryText = str8;
    }

    public /* synthetic */ LoadingViewConfigBuilder(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 60 : i, (i2 & 2) != 0 ? "FFFFFF" : str, (i2 & 4) != 0 ? "7843C7" : str2, (i2 & 8) != 0 ? "0B4BA1" : str3, (i2 & 16) != 0 ? "Loading Content..." : str4, (i2 & 32) != 0 ? "lottie_loader" : str5, (i2 & 64) != 0 ? "Unable to Load Content" : str6, (i2 & 128) != 0 ? "E240" : str7, (i2 & 256) != 0 ? "Try Again" : str8);
    }
}
