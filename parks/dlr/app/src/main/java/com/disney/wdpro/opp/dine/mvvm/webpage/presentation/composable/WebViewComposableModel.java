package com.disney.wdpro.opp.dine.mvvm.webpage.presentation.composable;

import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007\u0012\u001c\u0010\u000b\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\u0019\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J\u001f\u0010\u001a\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\f0\u0007HÆ\u0003Jk\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00072\u001e\b\u0002\u0010\u000b\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\f0\u0007HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R%\u0010\u0006\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R'\u0010\u000b\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006!"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/webpage/presentation/composable/WebViewComposableModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "url", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "baseUrl", "content", "shouldOverrideUrlLoading", "Lkotlin/Function2;", "Landroid/webkit/WebView;", "Landroid/webkit/WebResourceRequest;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onPageFinished", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "getUrl", "()Ljava/lang/String;", "getBaseUrl", "getContent", "getShouldOverrideUrlLoading", "()Lkotlin/jvm/functions/Function2;", "getOnPageFinished", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WebViewComposableModel {
    public static final int $stable = 0;

    @Nullable
    private final String baseUrl;

    @Nullable
    private final String content;

    @NotNull
    private final Function2<WebView, String, Unit> onPageFinished;

    @NotNull
    private final Function2<WebView, WebResourceRequest, Boolean> shouldOverrideUrlLoading;

    @Nullable
    private final String url;

    /* JADX WARN: Multi-variable type inference failed */
    public WebViewComposableModel(@Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull Function2<? super WebView, ? super WebResourceRequest, Boolean> function2, @NotNull Function2<? super WebView, ? super String, Unit> function3) {
        Intrinsics.checkNotNullParameter(function2, "shouldOverrideUrlLoading");
        Intrinsics.checkNotNullParameter(function3, "onPageFinished");
        this.url = str;
        this.baseUrl = str2;
        this.content = str3;
        this.shouldOverrideUrlLoading = function2;
        this.onPageFinished = function3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WebViewComposableModel copy$default(WebViewComposableModel webViewComposableModel, String str, String str2, String str3, Function2 function2, Function2 function3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = webViewComposableModel.url;
        }
        if ((i & 2) != 0) {
            str2 = webViewComposableModel.baseUrl;
        }
        if ((i & 4) != 0) {
            str3 = webViewComposableModel.content;
        }
        if ((i & 8) != 0) {
            function2 = webViewComposableModel.shouldOverrideUrlLoading;
        }
        if ((i & 16) != 0) {
            function3 = webViewComposableModel.onPageFinished;
        }
        Function2 function4 = function3;
        String str4 = str3;
        return webViewComposableModel.copy(str, str2, str4, function2, function4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final Function2<WebView, WebResourceRequest, Boolean> component4() {
        return this.shouldOverrideUrlLoading;
    }

    @NotNull
    public final Function2<WebView, String, Unit> component5() {
        return this.onPageFinished;
    }

    @NotNull
    public final WebViewComposableModel copy(@Nullable String url, @Nullable String baseUrl, @Nullable String content, @NotNull Function2<? super WebView, ? super WebResourceRequest, Boolean> shouldOverrideUrlLoading, @NotNull Function2<? super WebView, ? super String, Unit> onPageFinished) {
        Intrinsics.checkNotNullParameter(shouldOverrideUrlLoading, "shouldOverrideUrlLoading");
        Intrinsics.checkNotNullParameter(onPageFinished, "onPageFinished");
        return new WebViewComposableModel(url, baseUrl, content, shouldOverrideUrlLoading, onPageFinished);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebViewComposableModel)) {
            return false;
        }
        WebViewComposableModel webViewComposableModel = (WebViewComposableModel) other;
        return Intrinsics.areEqual(this.url, webViewComposableModel.url) && Intrinsics.areEqual(this.baseUrl, webViewComposableModel.baseUrl) && Intrinsics.areEqual(this.content, webViewComposableModel.content) && Intrinsics.areEqual(this.shouldOverrideUrlLoading, webViewComposableModel.shouldOverrideUrlLoading) && Intrinsics.areEqual(this.onPageFinished, webViewComposableModel.onPageFinished);
    }

    @Nullable
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final Function2<WebView, String, Unit> getOnPageFinished() {
        return this.onPageFinished;
    }

    @NotNull
    public final Function2<WebView, WebResourceRequest, Boolean> getShouldOverrideUrlLoading() {
        return this.shouldOverrideUrlLoading;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.baseUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.content;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.shouldOverrideUrlLoading.hashCode()) * 31) + this.onPageFinished.hashCode();
    }

    @NotNull
    public String toString() {
        return "WebViewComposableModel(url=" + this.url + ", baseUrl=" + this.baseUrl + ", content=" + this.content + ", shouldOverrideUrlLoading=" + this.shouldOverrideUrlLoading + ", onPageFinished=" + this.onPageFinished + ")";
    }

    public /* synthetic */ WebViewComposableModel(String str, String str2, String str3, Function2 function2, Function2 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, function2, function3);
    }
}
