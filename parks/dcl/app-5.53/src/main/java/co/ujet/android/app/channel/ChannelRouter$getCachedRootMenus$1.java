package co.ujet.android.app.channel;

import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.menu.usecase.GetMenus;
import co.ujet.android.clean.entity.menu.Menu;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"co/ujet/android/app/channel/ChannelRouter$getCachedRootMenus$1", "Lco/ujet/android/clean/domain/UseCase$UseCaseCallback;", "Lco/ujet/android/clean/domain/menu/usecase/GetMenus$ResponseValue;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ChannelRouter$getCachedRootMenus$1 implements UseCase.UseCaseCallback<GetMenus.ResponseValue> {
    public final /* synthetic */ ChannelRouter a;

    public ChannelRouter$getCachedRootMenus$1(ChannelRouter channelRouter) {
        this.a = channelRouter;
    }

    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
    public final void a(Object obj) {
        Menu[] menuArr;
        Menu menu;
        GetMenus.ResponseValue responseValue = (GetMenus.ResponseValue) obj;
        Intrinsics.checkNotNullParameter(responseValue, "response");
        ChannelRouter channelRouter = this.a;
        boolean z = responseValue.b;
        channelRouter.u = z;
        boolean z2 = false;
        if (z && (menuArr = responseValue.a) != null && (menu = (Menu) ArraysKt.getOrNull(menuArr, 0)) != null && menu.isLeafMenu()) {
            z2 = true;
        }
        channelRouter.t = z2;
    }

    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
    public final void onError() {
        this.a.u = false;
    }
}
