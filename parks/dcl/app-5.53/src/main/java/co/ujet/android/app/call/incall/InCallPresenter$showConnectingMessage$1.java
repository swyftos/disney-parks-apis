package co.ujet.android.app.call.incall;

import android.text.TextUtils;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenu;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"co/ujet/android/app/call/incall/InCallPresenter$showConnectingMessage$1", "Lco/ujet/android/clean/domain/UseCase$UseCaseCallback;", "Lco/ujet/android/clean/domain/menu/usecase/GetSelectedMenu$ResponseValue;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class InCallPresenter$showConnectingMessage$1 implements UseCase.UseCaseCallback<GetSelectedMenu.ResponseValue> {
    public final /* synthetic */ InCallPresenter a;

    public InCallPresenter$showConnectingMessage$1(InCallPresenter inCallPresenter) {
        this.a = inCallPresenter;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b  */
    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
    public final void a(Object obj) {
        boolean z;
        GetSelectedMenu.ResponseValue responseValue = (GetSelectedMenu.ResponseValue) obj;
        Intrinsics.checkNotNullParameter(responseValue, "response");
        this.a.r = true;
        String recordingOption = responseValue.a.getRecordingOption();
        if (TextUtils.isEmpty(recordingOption)) {
            z = false;
        } else {
            String strO0 = this.a.d.o0();
            if (Intrinsics.areEqual("record_always", recordingOption) || (Intrinsics.areEqual("record_ask_user", recordingOption) && Intrinsics.areEqual(strO0, "recording_permission_granted"))) {
                z = true;
            } else {
                z = false;
            }
        }
        if (this.a.d.isActive()) {
            this.a.d.y(z);
            this.a.d.f(false);
            this.a.d.p(true);
        }
        InCallPresenter inCallPresenter = this.a;
        inCallPresenter.s = InCallPresenter.a(inCallPresenter, responseValue.a);
    }

    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
    public final void onError() {
        if (this.a.d.isActive()) {
            this.a.d.f(true);
            this.a.d.p(false);
        }
    }
}
