package co.ujet.android.clean.domain;

import co.ujet.android.clean.domain.inappivrcall.usecase.GetInAppIvrCallArgs;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ujet_basicRelease"}, k = 2, mv = {1, 8, 0})
public final class UseCaseHandlerKtxKt {
    public static void a(UseCaseHandler useCaseHandler, UseCase useCase, GetInAppIvrCallArgs.RequestValues requestValues, Function1 function1) {
        UseCaseHandlerKtxKt$execute$2 useCaseHandlerKtxKt$execute$2 = new Function0<Unit>() { // from class: co.ujet.android.clean.domain.UseCaseHandlerKtxKt$execute$2
            public final /* bridge */ /* synthetic */ Object invoke() {
                return Unit.INSTANCE;
            }
        };
        Intrinsics.checkNotNullParameter(useCaseHandler, "<this>");
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(requestValues, "requestValue");
        Intrinsics.checkNotNullParameter(function1, "onSuccess");
        Intrinsics.checkNotNullParameter(useCaseHandlerKtxKt$execute$2, "onError");
        useCaseHandler.a(useCase, requestValues, new UseCaseHandlerKtxKt$execute$3(function1, useCaseHandlerKtxKt$execute$2));
    }

    public static void a(UseCaseHandler useCaseHandler, UseCase useCase, ChooseLanguage.RequestValues requestValues, Function1 function1) {
        UseCaseHandlerKtxKt$executeImmediate$2 useCaseHandlerKtxKt$executeImmediate$2 = new Function0<Unit>() { // from class: co.ujet.android.clean.domain.UseCaseHandlerKtxKt$executeImmediate$2
            public final /* bridge */ /* synthetic */ Object invoke() {
                return Unit.INSTANCE;
            }
        };
        Intrinsics.checkNotNullParameter(useCaseHandler, "<this>");
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(requestValues, "requestValue");
        Intrinsics.checkNotNullParameter(function1, "onSuccess");
        Intrinsics.checkNotNullParameter(useCaseHandlerKtxKt$executeImmediate$2, "onError");
        useCaseHandler.b(useCase, requestValues, new UseCaseHandlerKtxKt$executeImmediate$3(function1, useCaseHandlerKtxKt$executeImmediate$2));
    }
}
