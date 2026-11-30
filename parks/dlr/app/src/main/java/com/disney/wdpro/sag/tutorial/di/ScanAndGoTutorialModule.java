package com.disney.wdpro.sag.tutorial.di;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.NavigationProvider;
import com.disney.wdpro.sag.tutorial.ScanAndGoTutorialActivity;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/tutorial/di/ScanAndGoTutorialModule;", "", "tutorialActivity", "Lcom/disney/wdpro/sag/tutorial/ScanAndGoTutorialActivity;", "<init>", "(Lcom/disney/wdpro/sag/tutorial/ScanAndGoTutorialActivity;)V", "provideNavigator", "Lcom/disney/wdpro/sag/common/NavigationProvider;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoTutorialModule {
    public static final int $stable = 8;

    @NotNull
    private final ScanAndGoTutorialActivity tutorialActivity;

    public ScanAndGoTutorialModule(@NotNull ScanAndGoTutorialActivity scanAndGoTutorialActivity) {
        Intrinsics.checkNotNullParameter(scanAndGoTutorialActivity, "tutorialActivity");
        this.tutorialActivity = scanAndGoTutorialActivity;
    }

    @NotNull
    public final NavigationProvider provideNavigator() {
        return this.tutorialActivity;
    }
}
