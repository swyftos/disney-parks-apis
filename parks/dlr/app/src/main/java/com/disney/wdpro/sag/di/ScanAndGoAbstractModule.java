package com.disney.wdpro.sag.di;

import com.disney.wdpro.sag.ScanAndGoActivity;
import com.disney.wdpro.sag.ScanAndGoCheckoutActivity;
import com.disney.wdpro.sag.analytics.payments.DPayAnalyticsServiceImpl;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.base.ScanAndGoBaseActivity;
import com.disney.wdpro.sag.base.ScanAndGoBaseFragment;
import com.disney.wdpro.sag.find_merchandise.FindMerchandiseActivity;
import com.disney.wdpro.sag.product_price.ProductPriceBottomDialogFragment;
import com.disney.wdpro.sag.scanner.ScannerActivity;
import com.disney.wdpro.sag.tutorial.ScanAndGoTutorialActivity;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'J\b\u0010\n\u001a\u00020\u000bH'J\b\u0010\f\u001a\u00020\rH'J\b\u0010\u000e\u001a\u00020\u000fH'J\b\u0010\u0010\u001a\u00020\u0011H'J\b\u0010\u0012\u001a\u00020\u0013H'J\b\u0010\u0014\u001a\u00020\u0015H'¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/sag/di/ScanAndGoAbstractModule;", "", "<init>", "()V", "contributesScanAndGoBaseActivity", "Lcom/disney/wdpro/sag/base/ScanAndGoBaseActivity;", "contributesScanAndGoActivity", "Lcom/disney/wdpro/sag/ScanAndGoActivity;", "contributesScannerActivity", "Lcom/disney/wdpro/sag/scanner/ScannerActivity;", "contributesScanAndGoCheckoutActivity", "Lcom/disney/wdpro/sag/ScanAndGoCheckoutActivity;", "contributesScanAndGoTutorialActivity", "Lcom/disney/wdpro/sag/tutorial/ScanAndGoTutorialActivity;", "contributesScanAndGoBaseFragment", "Lcom/disney/wdpro/sag/base/ScanAndGoBaseFragment;", "contributesProductPriceBottomDialogFragment", "Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogFragment;", "contributesDPayAnalyticsServiceImpl", "Lcom/disney/wdpro/sag/analytics/payments/DPayAnalyticsServiceImpl;", "contributesFindMerchandiseActivity", "Lcom/disney/wdpro/sag/find_merchandise/FindMerchandiseActivity;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public abstract class ScanAndGoAbstractModule {
    public static final int $stable = 0;

    @NotNull
    public abstract DPayAnalyticsServiceImpl contributesDPayAnalyticsServiceImpl();

    @NotNull
    public abstract FindMerchandiseActivity contributesFindMerchandiseActivity();

    @NotNull
    public abstract ProductPriceBottomDialogFragment contributesProductPriceBottomDialogFragment();

    @NotNull
    public abstract ScanAndGoActivity contributesScanAndGoActivity();

    @NotNull
    public abstract ScanAndGoBaseActivity contributesScanAndGoBaseActivity();

    @NotNull
    public abstract ScanAndGoBaseFragment contributesScanAndGoBaseFragment();

    @NotNull
    public abstract ScanAndGoCheckoutActivity contributesScanAndGoCheckoutActivity();

    @NotNull
    public abstract ScanAndGoTutorialActivity contributesScanAndGoTutorialActivity();

    @NotNull
    public abstract ScannerActivity contributesScannerActivity();
}
