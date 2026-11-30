package com.disney.wdpr_digital_key_plugin.utils;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.disney.wdpro.digital_key_core.utils.Error;
import com.disney.wdpro.digital_key_core.utils.ErrorCodeUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ExceptionUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0018\u0010\u0003\u001a\u00020\u00022\u0010\u0010\u0004\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0005¨\u0006\u0006"}, d2 = {"getError", "Lcom/disney/wdpro/digital_key_core/utils/Error;", "Lcom/disney/wdpr_digital_key_plugin/utils/ApiExceptionWrapper;", "getApiExceptionWrapper", "exception", "", "wdpr_digital_key_plugin_release"}, k = 2, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ExceptionUtilsKt {
    public static final Error getError(ApiExceptionWrapper apiExceptionWrapper) {
        Integer statusCode;
        Intrinsics.checkNotNullParameter(apiExceptionWrapper, "<this>");
        String message = apiExceptionWrapper.getMessage();
        if (message != null && StringsKt.contains$default(message, "TimeoutException", false, 2, (Object) null)) {
            return new Error(ErrorCodeUtils.ERROR_CODE_G_1, true, null, 4, null);
        }
        if (apiExceptionWrapper.getApiResponse().getStatusCode() == null) {
            return new Error(ErrorCodeUtils.ERROR_CODE_C_0, true, null, 4, null);
        }
        Integer statusCode2 = apiExceptionWrapper.getApiResponse().getStatusCode();
        if ((statusCode2 == null || statusCode2.intValue() != 200) && ((statusCode = apiExceptionWrapper.getApiResponse().getStatusCode()) == null || statusCode.intValue() != 0)) {
            return new Error(ErrorCodeUtils.ERROR_CODE_G + apiExceptionWrapper.getApiResponse().getStatusCode(), true, null, 4, null);
        }
        return new Error(ErrorCodeUtils.ERROR_CODE_C_0, true, null, 4, null);
    }

    public static final ApiExceptionWrapper getApiExceptionWrapper(Map<?, ?> map) {
        Object obj = map != null ? map.get(MessagingConstants.Inbox.UIKeys.MESSAGE) : null;
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map != null ? map.get("apiResponse") : null;
        HashMap map2 = obj2 instanceof HashMap ? (HashMap) obj2 : null;
        Object obj3 = map2 != null ? map2.get("statusCode") : null;
        Integer num = obj3 instanceof Integer ? (Integer) obj3 : null;
        Object obj4 = map2 != null ? map2.get("body") : null;
        return new ApiExceptionWrapper(new ApiResponseWrapper(obj4 instanceof String ? (String) obj4 : null, num), str);
    }
}
