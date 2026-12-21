package com.go.disney.disneycruise.onboard.pin.di;

import android.content.ComponentCallbacks2;
import androidx.fragment.app.Fragment;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Injector.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"pinComponent", "Lcom/go/disney/disneycruise/onboard/pin/di/DclOnBoardPinComponent;", "Landroidx/fragment/app/Fragment;", "getPinComponent", "(Landroidx/fragment/app/Fragment;)Lcom/go/disney/disneycruise/onboard/pin/di/DclOnBoardPinComponent;", "dcl-onboard-pin_release"}, k = 2, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class InjectorKt {
    public static final DclOnBoardPinComponent getPinComponent(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        ComponentCallbacks2 application = fragment.requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.pin.di.DclOnBoardPinComponentProvider");
        return ((DclOnBoardPinComponentProvider) application).getDclOnboardPinComponent();
    }
}
