package com.disney.wdpro.support.interceptors;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.disney.wdpro.commons.utils.ActivityManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.HttpStatusCodeMessageEntity;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanBannerFragment;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/support/interceptors/Http429ErrorCodeInterceptor;", "Lokhttp3/Interceptor;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "showSpecialHttpErrorBanner", "", "httpSpecialStatusCode", "", "request", "Lokhttp3/Request;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Http429ErrorCodeInterceptor implements Interceptor {
    private final ACPUtils acpUtils;

    @Inject
    public Http429ErrorCodeInterceptor(ACPUtils acpUtils) {
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        this.acpUtils = acpUtils;
    }

    private final void showSpecialHttpErrorBanner(int httpSpecialStatusCode, Request request) {
        Object next;
        List<HttpStatusCodeMessageEntity> statusCodeMessage = this.acpUtils.getStatusCodeMessage();
        List<HttpStatusCodeMessageEntity> list = statusCodeMessage;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<T> it = statusCodeMessage.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((HttpStatusCodeMessageEntity) next).getStatusCode(), String.valueOf(httpSpecialStatusCode)));
        HttpStatusCodeMessageEntity httpStatusCodeMessageEntity = (HttpStatusCodeMessageEntity) next;
        Object objCurrentActivity = ActivityManager.getInstance().currentActivity();
        if (!(objCurrentActivity instanceof FragmentActivity) || httpStatusCodeMessageEntity == null || TextUtils.isEmpty(httpStatusCodeMessageEntity.getMessage())) {
            return;
        }
        List<String> whiteList = httpStatusCodeMessageEntity.getWhiteList();
        if (!whiteList.isEmpty()) {
            List<String> list2 = whiteList;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (StringsKt.contains$default((CharSequence) request.url().toString(), (CharSequence) it2.next(), false, 2, (Object) null)) {
                        if (httpSpecialStatusCode != 429) {
                            break;
                        } else {
                            return;
                        }
                    }
                }
            }
        }
        FragmentActivity fragmentActivity = (FragmentActivity) objCurrentActivity;
        MulanBanner.from(httpStatusCodeMessageEntity.getMessage(), MulanBannerFragment.HTTP_ERROR_STATUS_CODE_BANNER_TAG, fragmentActivity).setBannerType(MulanBanner.BannerType.ERROR).setAutoCancelTime(2000).cancelable().build().showAllowingStateLoss(fragmentActivity.getSupportFragmentManager(), MulanBannerFragment.HTTP_ERROR_STATUS_CODE_BANNER_TAG);
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Response responseProceed = chain.proceed(request);
        showSpecialHttpErrorBanner(responseProceed.code(), request);
        return responseProceed;
    }
}
