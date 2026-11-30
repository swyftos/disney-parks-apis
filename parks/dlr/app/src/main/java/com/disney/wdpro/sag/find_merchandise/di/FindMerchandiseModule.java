package com.disney.wdpro.sag.find_merchandise.di;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.find_merchandise.FindMerchandiseActivity;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/find_merchandise/di/FindMerchandiseModule;", "", "Lcom/disney/wdpro/sag/find_merchandise/FindMerchandiseActivity;", "findMerchandiseActivity", "<init>", "(Lcom/disney/wdpro/sag/find_merchandise/FindMerchandiseActivity;)V", "Lcom/disney/wdpro/aligator/c;", "provideNavigator", "()Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/sag/find_merchandise/FindMerchandiseActivity;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class FindMerchandiseModule {
    public static final int $stable = 8;

    @NotNull
    private final FindMerchandiseActivity findMerchandiseActivity;

    public FindMerchandiseModule(@NotNull FindMerchandiseActivity findMerchandiseActivity) {
        Intrinsics.checkNotNullParameter(findMerchandiseActivity, "findMerchandiseActivity");
        this.findMerchandiseActivity = findMerchandiseActivity;
    }

    @NotNull
    public final c provideNavigator() {
        FindMerchandiseActivity findMerchandiseActivity = this.findMerchandiseActivity;
        Intrinsics.checkNotNull(findMerchandiseActivity, "null cannot be cast to non-null type com.disney.wdpro.sag.common.NavigationProvider");
        return findMerchandiseActivity.getNavigator();
    }
}
