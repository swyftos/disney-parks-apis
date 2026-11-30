package co.ujet.android.clean.domain;

import co.ujet.android.clean.domain.inappivrcall.usecase.GetInAppIvrCallArgs;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ujet_basicRelease"}, k = 2, mv = {1, 8, 0})
public final class UseCaseHandlerKtxKt {
    public static void a(UseCaseHandler useCaseHandler, UseCase useCase, GetInAppIvrCallArgs.RequestValues requestValue, Function1 onSuccess) {
        UseCaseHandlerKtxKt$execute$2 onError = new Function0<Unit>() { // from class: co.ujet.android.clean.domain.UseCaseHandlerKtxKt$execute$2
            @Override // kotlin.jvm.functions.Function0
            public final /* bridge */ /* synthetic */ Unit invoke() {
                return Unit.INSTANCE;
            }
        };
        Intrinsics.checkNotNullParameter(useCaseHandler, "<this>");
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(requestValue, "requestValue");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        useCaseHandler.a(useCase, requestValue, new UseCaseHandlerKtxKt$execute$3(onSuccess, onError));
    }

    public static void a(UseCaseHandler useCaseHandler, UseCase useCase, ChooseLanguage.RequestValues requestValue, Function1 onSuccess) {
        UseCaseHandlerKtxKt$executeImmediate$2 onError = new Function0<Unit>() { // from class: co.ujet.android.clean.domain.UseCaseHandlerKtxKt$executeImmediate$2
            @Override // kotlin.jvm.functions.Function0
            public final /* bridge */ /* synthetic */ Unit invoke() {
                return Unit.INSTANCE;
            }
        };
        Intrinsics.checkNotNullParameter(useCaseHandler, "<this>");
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(requestValue, "requestValue");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        useCaseHandler.b(useCase, requestValue, new UseCaseHandlerKtxKt$executeImmediate$3(onSuccess, onError));
    }
}
