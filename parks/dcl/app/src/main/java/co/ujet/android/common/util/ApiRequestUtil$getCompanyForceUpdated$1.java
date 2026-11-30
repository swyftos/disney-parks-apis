package co.ujet.android.common.util;

import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"co/ujet/android/common/util/ApiRequestUtil$getCompanyForceUpdated$1", "Lco/ujet/android/clean/domain/UseCase$UseCaseCallback;", "Lco/ujet/android/clean/domain/company/usecase/GetCompany$ResponseValue;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ApiRequestUtil$getCompanyForceUpdated$1 implements UseCase.UseCaseCallback<GetCompany.ResponseValue> {
    public final /* synthetic */ Function1 a;
    public final /* synthetic */ Function0 b;

    public ApiRequestUtil$getCompanyForceUpdated$1(Function1 function1, Function0 function0) {
        this.a = function1;
        this.b = function0;
    }

    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
    public final void a(Object obj) {
        GetCompany.ResponseValue response = (GetCompany.ResponseValue) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        this.a.invoke(response);
    }

    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
    public final void onError() {
        this.b.invoke();
    }
}
