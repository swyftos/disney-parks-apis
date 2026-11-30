package co.ujet.android.common.util;

import android.content.Context;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.menu.usecase.SaveSelectedMenu;
import co.ujet.android.internal.Injection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"co/ujet/android/common/util/ApiRequestUtil$saveSelectedMenu$1", "Lco/ujet/android/clean/domain/UseCase$UseCaseCallback;", "Lco/ujet/android/clean/domain/menu/usecase/SaveSelectedMenu$ResponseValue;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ApiRequestUtil$saveSelectedMenu$1 implements UseCase.UseCaseCallback<SaveSelectedMenu.ResponseValue> {
    public final /* synthetic */ Context a;

    public ApiRequestUtil$saveSelectedMenu$1(Context context) {
        this.a = context;
    }

    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
    public final void a(Object obj) {
        SaveSelectedMenu.ResponseValue response = (SaveSelectedMenu.ResponseValue) obj;
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
    public final void onError() {
        Injection.k(this.a).c = true;
    }
}
