package com.disney.wdpro.dine.mvvm.common.navigation;

import android.app.Activity;
import com.disney.wdpro.aligator.c;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "", "finishNavigatorActivity", "()Lkotlin/Unit;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface NavigatorProvider {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        @Nullable
        public static Unit finishNavigatorActivity(@NotNull NavigatorProvider navigatorProvider) {
            return NavigatorProvider.super.finishNavigatorActivity();
        }
    }

    @Nullable
    default Unit finishNavigatorActivity() {
        Activity activityH;
        c navigator = getNavigator();
        if (navigator == null || (activityH = navigator.h()) == null) {
            return null;
        }
        activityH.finish();
        return Unit.INSTANCE;
    }

    @Nullable
    c getNavigator();
}
