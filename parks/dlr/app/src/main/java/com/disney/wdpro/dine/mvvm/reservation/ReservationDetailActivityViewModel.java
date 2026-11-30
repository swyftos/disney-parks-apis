package com.disney.wdpro.dine.mvvm.reservation;

import androidx.lifecycle.r1;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/ReservationDetailActivityViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "navigatorProvider", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;)V", "", "requestCode", "resultCode", "", "onActivityResult", "(II)V", "Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationDetailActivityViewModel extends r1 {

    @NotNull
    private final NavigatorProvider navigatorProvider;

    @Inject
    public ReservationDetailActivityViewModel(@NotNull NavigatorProvider navigatorProvider) {
        Intrinsics.checkNotNullParameter(navigatorProvider, "navigatorProvider");
        this.navigatorProvider = navigatorProvider;
    }

    public final void onActivityResult(int requestCode, int resultCode) {
        if ((requestCode == 100 || requestCode == 100) && resultCode == -1) {
            this.navigatorProvider.finishNavigatorActivity();
        }
    }
}
