package com.disney.wdpro.profile_ui.lightbox;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.OneIDCallback;
import com.disney.id.android.OneIDError;
import com.disney.id.android.UpdateProfileCallbackData;
import com.disney.wdpro.dlog.DLog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LightBoxSession.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\bR6\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nj\u0004\u0018\u0001`\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R6\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nj\u0004\u0018\u0001`\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0011R0\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0017j\u0004\u0018\u0001`\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/profile_ui/lightbox/UpdateProfileCallbacks;", "Lcom/disney/id/android/OneIDCallback;", "Lcom/disney/id/android/UpdateProfileCallbackData;", "<init>", "()V", "updateProfileData", "", "onSuccess", "(Lcom/disney/id/android/UpdateProfileCallbackData;)V", "onFailure", "Lkotlin/Function1;", "Lcom/disney/wdpro/profile_ui/lightbox/UpdateProfileCallbackDataAction;", "onUpdateCallback", "Lkotlin/jvm/functions/Function1;", "getOnUpdateCallback", "()Lkotlin/jvm/functions/Function1;", "setOnUpdateCallback", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/disney/id/android/OneIDError;", "Lcom/disney/wdpro/profile_ui/lightbox/OneIdErrorAction;", "onErrorCallback", "getOnErrorCallback", "setOnErrorCallback", "Lkotlin/Function0;", "Lcom/disney/wdpro/profile_ui/lightbox/NoParamAction;", "onCloseCallback", "Lkotlin/jvm/functions/Function0;", "getOnCloseCallback", "()Lkotlin/jvm/functions/Function0;", "setOnCloseCallback", "(Lkotlin/jvm/functions/Function0;)V", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
final class UpdateProfileCallbacks implements OneIDCallback<UpdateProfileCallbackData> {
    private Function0<Unit> onCloseCallback;
    private Function1<? super OneIDError, Unit> onErrorCallback;
    private Function1<? super UpdateProfileCallbackData, Unit> onUpdateCallback;

    public final void setOnUpdateCallback(Function1<? super UpdateProfileCallbackData, Unit> function1) {
        this.onUpdateCallback = function1;
    }

    public final void setOnErrorCallback(Function1<? super OneIDError, Unit> function1) {
        this.onErrorCallback = function1;
    }

    public final void setOnCloseCallback(Function0<Unit> function0) {
        this.onCloseCallback = function0;
    }

    @Override // com.disney.id.android.OneIDCallback
    public void onSuccess(UpdateProfileCallbackData updateProfileData) {
        Intrinsics.checkNotNullParameter(updateProfileData, "updateProfileData");
        DLog.d("OneId UpdateProfileCallbacks onSuccess callback called " + updateProfileData, new Object[0]);
        Function1<? super UpdateProfileCallbackData, Unit> function1 = this.onUpdateCallback;
        if (function1 != null) {
            function1.invoke(updateProfileData);
        }
    }

    @Override // com.disney.id.android.OneIDCallback
    public void onFailure(UpdateProfileCallbackData updateProfileData) {
        Intrinsics.checkNotNullParameter(updateProfileData, "updateProfileData");
        DLog.d("OneId UpdateProfileCallbacks onFailure callback called " + updateProfileData, new Object[0]);
        OneIDError error = updateProfileData.getError();
        if (error != null) {
            if (Intrinsics.areEqual(error.getCode(), OneIDError.USER_CANCELLED)) {
                Function0<Unit> function0 = this.onCloseCallback;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            }
            Function1<? super OneIDError, Unit> function1 = this.onErrorCallback;
            if (function1 != null) {
                function1.invoke(error);
            }
        }
    }
}
