package com.disney.wdpro.dinecheckin.walkup;

import android.app.Activity;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/NavigatorProvider;", "", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "", "finishNavigatorActivity", "()Lkotlin/Unit;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface NavigatorProvider {
    @Nullable
    default Unit finishNavigatorActivity() {
        Activity activityH;
        com.disney.wdpro.aligator.c navigator = getNavigator();
        if (navigator == null || (activityH = navigator.h()) == null) {
            return null;
        }
        activityH.finish();
        return Unit.INSTANCE;
    }

    @Nullable
    com.disney.wdpro.aligator.c getNavigator();
}
