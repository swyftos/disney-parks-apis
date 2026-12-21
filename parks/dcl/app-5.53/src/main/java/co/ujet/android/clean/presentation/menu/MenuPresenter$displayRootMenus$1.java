package co.ujet.android.clean.presentation.menu;

import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.domain.menu.usecase.GetMenus;
import co.ujet.android.clean.entity.menu.Menu;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"co/ujet/android/clean/presentation/menu/MenuPresenter$displayRootMenus$1", "Lco/ujet/android/clean/domain/UseCase$UseCaseCallback;", "Lco/ujet/android/clean/domain/menu/usecase/GetMenus$ResponseValue;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class MenuPresenter$displayRootMenus$1 implements UseCase.UseCaseCallback<GetMenus.ResponseValue> {
    public final /* synthetic */ MenuPresenter a;

    public MenuPresenter$displayRootMenus$1(MenuPresenter menuPresenter) {
        this.a = menuPresenter;
    }

    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
    public final void a(Object obj) {
        GetMenus.ResponseValue responseValue = (GetMenus.ResponseValue) obj;
        Intrinsics.checkNotNullParameter(responseValue, "response");
        Menu[] menuArr = responseValue.a;
        if (responseValue.b) {
            Intrinsics.checkNotNullExpressionValue(menuArr, "response.menus");
            if (!(menuArr.length == 0)) {
                MenuPresenter menuPresenter = this.a;
                Menu menu = menuArr[0];
                Intrinsics.checkNotNullExpressionValue(menu, "menus[0]");
                menuPresenter.a(menu);
            } else if (this.a.d.isActive()) {
                this.a.d.K0();
            }
        } else {
            MenuPresenter menuPresenter2 = this.a;
            Intrinsics.checkNotNullExpressionValue(menuArr, "menus");
            menuPresenter2.t = menuArr;
            menuPresenter2.a(false);
        }
        MenuPresenter menuPresenter3 = this.a;
        if (menuPresenter3.b.c != null) {
            menuPresenter3.h.a(menuPresenter3.i, new GetCompany.RequestValues(true), new MenuPresenter$getCompanyForceUpdated$1(menuPresenter3));
        }
    }

    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
    public final void onError() {
        if (this.a.d.isActive()) {
            this.a.d.W0();
            this.a.d.finish();
        }
    }
}
