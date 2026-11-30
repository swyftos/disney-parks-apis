package com.disney.wdpro.tangram.support;

import android.view.View;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.RouteData;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR&\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/tangram/support/NavigationHandle;", "Lcom/disney/wdpro/tangram/support/CellClickHandle;", "Lkotlin/Function2;", "Landroid/view/View;", "Lcom/disney/wdpro/tangram/config/model/RouteData;", "", "method", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "targetView", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "baseData", "", "eventType", "onClickHandle", "(Landroid/view/View;Lcom/disney/wdpro/tangram/config/model/BaseData;I)Z", "Lkotlin/jvm/functions/Function2;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NavigationHandle implements CellClickHandle {
    private final Function2 method;

    public NavigationHandle(Function2 method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.method = method;
    }

    @Override // com.disney.wdpro.tangram.support.CellClickHandle
    public boolean onClickHandle(View targetView, BaseData baseData, int eventType) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        RouteData andFillRoute = baseData != null ? baseData.getAndFillRoute() : null;
        if (andFillRoute != null && true == andFillRoute.isInvalid()) {
            return false;
        }
        Function2 function2 = this.method;
        if (andFillRoute == null) {
            return false;
        }
        return ((Boolean) function2.invoke(targetView, andFillRoute)).booleanValue();
    }
}
