package com.disney.wdpro.sag.find_merchandise.presentation;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SafeBrowsingResponse;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0001\u0018\u0000 82\u00020\u0001:\u00018BW\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012!\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004\u0012#\b\u0002\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\u0004\b\f\u0010\rJ \u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J$\u0010\u0017\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u001a\u0010\u001c\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010\u001d\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J \u0010\u001e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 H\u0016J$\u0010!\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010\u001f\u001a\u0004\u0018\u00010$H\u0016J\"\u0010%\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010&\u001a\u00020\u0016H\u0016J\u001a\u0010'\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010(\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J$\u0010)\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016J\u001a\u0010-\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J(\u00100\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u00101\u001a\u00020\u00052\u0006\u00102\u001a\u000203H\u0016J \u00104\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000206H\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\t0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/disney/wdpro/sag/find_merchandise/presentation/HttpErrorInterceptingWebViewClient;", "Landroid/webkit/WebViewClient;", "delegate", "onHttpError", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", ServicesConstants.NAME, "statusCode", "", "onNetworkError", "errorCode", "<init>", "(Landroid/webkit/WebViewClient;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "onReceivedHttpError", "view", "Landroid/webkit/WebView;", "request", "Landroid/webkit/WebResourceRequest;", "errorResponse", "Landroid/webkit/WebResourceResponse;", "shouldOverrideUrlLoading", "", "onPageStarted", "url", "", "favicon", "Landroid/graphics/Bitmap;", "onPageFinished", "onPageCommitVisible", "onReceivedError", "error", "Landroid/webkit/WebResourceError;", "onReceivedSslError", "handler", "Landroid/webkit/SslErrorHandler;", "Landroid/net/http/SslError;", "doUpdateVisitedHistory", "isReload", "onLoadResource", "shouldInterceptRequest", "onFormResubmission", "dontResend", "Landroid/os/Message;", "resend", "onRenderProcessGone", "detail", "Landroid/webkit/RenderProcessGoneDetail;", "onSafeBrowsingHit", "threatType", "callback", "Landroid/webkit/SafeBrowsingResponse;", "onScaleChanged", "oldScale", "", "newScale", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class HttpErrorInterceptingWebViewClient extends WebViewClient {

    @NotNull
    private final WebViewClient delegate;

    @NotNull
    private final Function1<Integer, Unit> onHttpError;

    @NotNull
    private final Function1<Integer, Unit> onNetworkError;
    public static final int $stable = 8;

    @NotNull
    private static final IntRange HTTP_ERROR_RANGE = new IntRange(400, 599);

    /* JADX WARN: Multi-variable type inference failed */
    public HttpErrorInterceptingWebViewClient(@NotNull WebViewClient webViewClient, @NotNull Function1<? super Integer, Unit> function1, @NotNull Function1<? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(webViewClient, "delegate");
        Intrinsics.checkNotNullParameter(function1, "onHttpError");
        Intrinsics.checkNotNullParameter(function2, "onNetworkError");
        this.delegate = webViewClient;
        this.onHttpError = function1;
        this.onNetworkError = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReceivedError$lambda$0(WebView webView, HttpErrorInterceptingWebViewClient httpErrorInterceptingWebViewClient, WebResourceError webResourceError) {
        if (webView.isAttachedToWindow()) {
            httpErrorInterceptingWebViewClient.onNetworkError.invoke(Integer.valueOf(webResourceError.getErrorCode()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReceivedHttpError$lambda$0(WebView webView, HttpErrorInterceptingWebViewClient httpErrorInterceptingWebViewClient, WebResourceResponse webResourceResponse) {
        if (webView.isAttachedToWindow()) {
            httpErrorInterceptingWebViewClient.onHttpError.invoke(Integer.valueOf(webResourceResponse.getStatusCode()));
        }
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(@NotNull WebView view, @Nullable String url, boolean isReload) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.delegate.doUpdateVisitedHistory(view, url, isReload);
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(@NotNull WebView view, @Nullable Message dontResend, @Nullable Message resend) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.delegate.onFormResubmission(view, dontResend, resend);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(@NotNull WebView view, @Nullable String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.delegate.onLoadResource(view, url);
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(@NotNull WebView view, @Nullable String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.delegate.onPageCommitVisible(view, url);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(@NotNull WebView view, @Nullable String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.delegate.onPageFinished(view, url);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(@NotNull WebView view, @Nullable String url, @Nullable Bitmap favicon) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.delegate.onPageStarted(view, url, favicon);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(@NotNull final WebView view, @NotNull WebResourceRequest request, @NotNull final WebResourceError error) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(error, "error");
        this.delegate.onReceivedError(view, request, error);
        if (request.isForMainFrame()) {
            view.post(new Runnable() { // from class: com.disney.wdpro.sag.find_merchandise.presentation.m
                @Override // java.lang.Runnable
                public final void run() {
                    HttpErrorInterceptingWebViewClient.onReceivedError$lambda$0(view, this, error);
                }
            });
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(@NotNull final WebView view, @NotNull WebResourceRequest request, @NotNull final WebResourceResponse errorResponse) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(errorResponse, "errorResponse");
        this.delegate.onReceivedHttpError(view, request, errorResponse);
        if (request.isForMainFrame()) {
            IntRange intRange = HTTP_ERROR_RANGE;
            int first = intRange.getFirst();
            int last = intRange.getLast();
            int statusCode = errorResponse.getStatusCode();
            if (first > statusCode || statusCode > last) {
                return;
            }
            view.post(new Runnable() { // from class: com.disney.wdpro.sag.find_merchandise.presentation.k
                @Override // java.lang.Runnable
                public final void run() {
                    HttpErrorInterceptingWebViewClient.onReceivedHttpError$lambda$0(view, this, errorResponse);
                }
            });
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(@NotNull WebView view, @Nullable SslErrorHandler handler, @Nullable SslError error) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.delegate.onReceivedSslError(view, handler, error);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(@NotNull WebView view, @Nullable RenderProcessGoneDetail detail) {
        Intrinsics.checkNotNullParameter(view, "view");
        return this.delegate.onRenderProcessGone(view, detail);
    }

    @Override // android.webkit.WebViewClient
    public void onSafeBrowsingHit(@NotNull WebView view, @NotNull WebResourceRequest request, int threatType, @NotNull SafeBrowsingResponse callback) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.delegate.onSafeBrowsingHit(view, request, threatType, callback);
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(@NotNull WebView view, float oldScale, float newScale) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.delegate.onScaleChanged(view, oldScale, newScale);
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    public WebResourceResponse shouldInterceptRequest(@NotNull WebView view, @NotNull WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        return this.delegate.shouldInterceptRequest(view, request);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(@NotNull WebView view, @NotNull WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        return this.delegate.shouldOverrideUrlLoading(view, request);
    }

    public /* synthetic */ HttpErrorInterceptingWebViewClient(WebViewClient webViewClient, Function1 function1, Function1 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(webViewClient, function1, (i & 4) != 0 ? new Function1() { // from class: com.disney.wdpro.sag.find_merchandise.presentation.l
            public final Object invoke(Object obj) {
                return HttpErrorInterceptingWebViewClient._init_$lambda$0(((Integer) obj).intValue());
            }
        } : function2);
    }
}
