package co.ujet.android.common.util;

import android.content.Context;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.menu.usecase.GetMenus;
import co.ujet.android.internal.Injection;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/common/util/ApiRequestUtil;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ApiRequestUtil {
    public static final UseCaseHandler a = Injection.d();

    public static void a(Context context, final Function1 function1, final Function0 function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "onSuccess");
        Intrinsics.checkNotNullParameter(function0, "onError");
        GetMenus.RequestValues requestValues = new GetMenus.RequestValues(true, Injection.m(context).c, false);
        UseCaseHandler useCaseHandler = a;
        Intrinsics.checkNotNullParameter(context, "context");
        useCaseHandler.a(new GetMenus(Injection.k(context), Injection.i(context)), requestValues, new UseCase.UseCaseCallback<GetMenus.ResponseValue>() { // from class: co.ujet.android.common.util.ApiRequestUtil$getForceUpdatedRootMenus$1
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                GetMenus.ResponseValue responseValue = (GetMenus.ResponseValue) obj;
                Intrinsics.checkNotNullParameter(responseValue, "response");
                function1.invoke(responseValue);
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
                function0.invoke();
            }
        });
    }
}
