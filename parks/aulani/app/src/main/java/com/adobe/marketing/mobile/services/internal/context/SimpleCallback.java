package com.adobe.marketing.mobile.services.internal.context;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: SimpleCallback.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/services/internal/context/SimpleCallback;", "T", "", "call", "", AnalyticsConstants.ANALYTICS_REQUEST_FORMATTED_TIMESTAMP_KEY, "(Ljava/lang/Object;)V", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface SimpleCallback<T> {
    void call(T t);
}
