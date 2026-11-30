package com.disney.flutter.oneid_flutter.common;

import android.util.Log;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.Guest;
import com.disney.id.android.GuestCallbackData;
import com.disney.id.android.OneIDCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneIdDelegate.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/disney/flutter/oneid_flutter/common/OneIdDelegate;", "Lcom/disney/id/android/OneIDCallback;", "Lcom/disney/id/android/GuestCallbackData;", "<init>", "()V", "onSuccess", "", Guest.DATA, "onFailure", "oneid_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class OneIdDelegate implements OneIDCallback<GuestCallbackData> {
    @Override // com.disney.id.android.OneIDCallback
    public void onSuccess(GuestCallbackData data) {
        Intrinsics.checkNotNullParameter(data, Guest.DATA);
        Log.d(ConstantsKt.ONE_ID_TAG, "Fetched guest data");
    }

    @Override // com.disney.id.android.OneIDCallback
    public void onFailure(GuestCallbackData data) {
        Intrinsics.checkNotNullParameter(data, Guest.DATA);
        Log.d(ConstantsKt.ONE_ID_TAG, "Failure on fetching guest data");
    }
}
