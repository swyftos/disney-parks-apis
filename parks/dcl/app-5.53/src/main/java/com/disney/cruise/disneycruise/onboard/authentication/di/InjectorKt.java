package com.disney.cruise.disneycruise.onboard.authentication.di;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Injector.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u0007"}, d2 = {"commonsComponent", "Lcom/go/disney/disneycruise/onboard/di/DclOnBoardCommonsComponent;", "Landroidx/fragment/app/Fragment;", "getCommonsComponent", "(Landroidx/fragment/app/Fragment;)Lcom/go/disney/disneycruise/onboard/di/DclOnBoardCommonsComponent;", "Landroidx/appcompat/app/AppCompatActivity;", "(Landroidx/appcompat/app/AppCompatActivity;)Lcom/go/disney/disneycruise/onboard/di/DclOnBoardCommonsComponent;", "disney-dcl_release"}, k = 2, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class InjectorKt {
    public static final DclOnBoardCommonsComponent getCommonsComponent(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        DclOnBoardCommonsComponentProvider application = fragment.requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider");
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = application.getDclOnBoardCommonsComponent();
        Intrinsics.checkNotNullExpressionValue(dclOnBoardCommonsComponent, "getDclOnBoardCommonsComponent(...)");
        return dclOnBoardCommonsComponent;
    }

    public static final DclOnBoardCommonsComponent getCommonsComponent(AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<this>");
        DclOnBoardCommonsComponentProvider application = appCompatActivity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider");
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = application.getDclOnBoardCommonsComponent();
        Intrinsics.checkNotNullExpressionValue(dclOnBoardCommonsComponent, "getDclOnBoardCommonsComponent(...)");
        return dclOnBoardCommonsComponent;
    }
}
