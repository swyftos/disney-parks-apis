package com.disney.id.android;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.OneIDCallbackData;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;

/* JADX INFO: compiled from: OneIDCallback.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/id/android/OneIDCallback;", "T", "Lcom/disney/id/android/OneIDCallbackData;", "", "onFailure", "", Guest.DATA, "(Lcom/disney/id/android/OneIDCallbackData;)V", "onSuccess", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface OneIDCallback<T extends OneIDCallbackData> {
    void onFailure(T data);

    void onSuccess(T data);
}
