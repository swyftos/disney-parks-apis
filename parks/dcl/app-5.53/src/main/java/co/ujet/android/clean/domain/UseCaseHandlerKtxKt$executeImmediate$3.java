package co.ujet.android.clean.domain;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"co/ujet/android/clean/domain/UseCaseHandlerKtxKt$executeImmediate$3", "Lco/ujet/android/clean/domain/UseCase$UseCaseCallback;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class UseCaseHandlerKtxKt$executeImmediate$3 implements UseCase.UseCaseCallback<UseCase.ResponseValue> {
    public final /* synthetic */ Function1 a;
    public final /* synthetic */ Function0 b;

    public UseCaseHandlerKtxKt$executeImmediate$3(Function1 function1, Function0 function0) {
        this.a = function1;
        this.b = function0;
    }

    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
    public final void a(Object obj) {
        UseCase.ResponseValue responseValue = (UseCase.ResponseValue) obj;
        Intrinsics.checkNotNullParameter(responseValue, "response");
        this.a.invoke(responseValue);
    }

    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
    public final void onError() {
        this.b.invoke();
    }
}
