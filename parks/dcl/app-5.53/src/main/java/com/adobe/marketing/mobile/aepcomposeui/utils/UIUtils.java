package com.adobe.marketing.mobile.aepcomposeui.utils;

import android.graphics.Bitmap;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.services.HttpConnecting;
import com.adobe.marketing.mobile.services.HttpMethod;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NetworkCallback;
import com.adobe.marketing.mobile.services.NetworkRequest;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.UrlUtils;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UIUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J-\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00062\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\b0\u000bø\u0001\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/utils/UIUtils;", "", "()V", "DOWNLOAD_TIMEOUT_SECS", "", "SELF_TAG", "", "downloadImage", "", "url", "completion", "Lkotlin/Function1;", "Lkotlin/Result;", "Landroid/graphics/Bitmap;", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@Instrumented
public final class UIUtils {
    private static final int DOWNLOAD_TIMEOUT_SECS = 10;
    public static final UIUtils INSTANCE = new UIUtils();
    private static final String SELF_TAG = "UIUtils";

    private UIUtils() {
    }

    public final void downloadImage(final String url, final Function1<? super Result<Bitmap>, Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        if (!UrlUtils.isValidUrl(url)) {
            Log.warning(AepUIConstants.LOG_TAG, SELF_TAG, "Failed to download image, the URL is null, empty or invalid.", new Object[0]);
            Result.Companion companion = Result.Companion;
            completion.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new Exception("Failed to download image, the URL is null or empty.")))));
        } else {
            ServiceProvider.getInstance().getNetworkService().connectAsync(new NetworkRequest(url, HttpMethod.GET, null, null, DOWNLOAD_TIMEOUT_SECS, DOWNLOAD_TIMEOUT_SECS), new NetworkCallback() { // from class: com.adobe.marketing.mobile.aepcomposeui.utils.UIUtils$$ExternalSyntheticLambda0
                @Override // com.adobe.marketing.mobile.services.NetworkCallback
                public final void call(HttpConnecting httpConnecting) {
                    UIUtils.downloadImage$lambda$1(url, completion, httpConnecting);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void downloadImage$lambda$1(String str, Function1 function1, HttpConnecting httpConnecting) {
        Intrinsics.checkNotNullParameter(function1, "$completion");
        try {
            if (httpConnecting == null) {
                Log.warning(AepUIConstants.LOG_TAG, SELF_TAG, "Failed to download image from url (" + str + "), received a null connection.", new Object[0]);
                Result.Companion companion = Result.Companion;
                function1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new Exception("Failed to download image from url (" + str + "), received a null connection.")))));
                return;
            }
            try {
                if (httpConnecting.getResponseCode() == 200) {
                    InputStream inputStream = httpConnecting.getInputStream();
                    try {
                        Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(inputStream);
                        if (bitmapDecodeStream == null) {
                            Log.warning(AepUIConstants.LOG_TAG, SELF_TAG, "Failed to download image from url (" + str + "), decode image from input stream failed.", new Object[0]);
                            Result.Companion companion2 = Result.Companion;
                            function1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new Exception("Failed to download image from url (" + str + "), decode image from input stream failed.")))));
                        } else {
                            function1.invoke(Result.box-impl(Result.constructor-impl(bitmapDecodeStream)));
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(inputStream, (Throwable) null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(inputStream, th);
                            throw th2;
                        }
                    }
                } else {
                    Log.debug(AepUIConstants.LOG_TAG, SELF_TAG, "Failed to download image from url (" + str + "). Response code was: " + httpConnecting.getResponseCode() + '.', new Object[0]);
                    Result.Companion companion3 = Result.Companion;
                    function1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new Exception("Failed to download image from url (" + str + "). Response code was: " + httpConnecting.getResponseCode() + '.')))));
                }
                httpConnecting.close();
            } catch (Exception e) {
                Log.warning(AepUIConstants.LOG_TAG, SELF_TAG, "Exception while processing image download: " + e.getLocalizedMessage(), new Object[0]);
                Result.Companion companion4 = Result.Companion;
                function1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(e))));
                httpConnecting.close();
            }
        } catch (Throwable th3) {
            httpConnecting.close();
            throw th3;
        }
    }
}
