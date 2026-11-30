package com.disney.commerce.hkdlcommercelib.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.base.BasePagerFragment;
import com.disney.commerce.hkdlcommercelib.features.base.BaseRecyclerViewFragment;
import com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment;
import com.disney.commerce.hkdlcommercelib.features.collectable.CollectableDetailFragment;
import com.disney.commerce.hkdlcommercelib.features.collectable.CollectableListFragment;
import com.disney.commerce.hkdlcommercelib.features.dpa.detail.DPASectionDetailFragment;
import com.disney.commerce.hkdlcommercelib.features.mypurchase.guest.GuestNamingFragment;
import com.disney.commerce.hkdlcommercelib.features.mypurchase.guest.GuestQRCodeFragment;
import com.disney.commerce.hkdlcommercelib.features.mypurchase.list.MyPurchaseListFragment;
import com.disney.commerce.hkdlcommercelib.features.mypurchase.list.MyPurchasePagerFragment;
import com.disney.commerce.hkdlcommercelib.features.mypurchase.record.DPAPurchaseRecordFragment;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment;
import com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment;
import com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryFragment;
import com.disney.commerce.hkdlcommercelib.features.scanner.ScannerTicketFragment;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragment;
import com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment;
import com.disney.commerce.hkdlcommercelib.features.voucher.manual.VoucherManualFragment;
import com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment;
import com.disney.commerce.hkdlcommercelib.view.collectable.CollectableRewardFragment;
import com.disney.commerce.hkdlcommercelib.view.genericpopup.GenericPopUpDialogFragment;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'J\b\u0010\n\u001a\u00020\u000bH'J\b\u0010\f\u001a\u00020\rH'J\b\u0010\u000e\u001a\u00020\u000fH'J\b\u0010\u0010\u001a\u00020\u0011H'J\b\u0010\u0012\u001a\u00020\u0013H'J\b\u0010\u0014\u001a\u00020\u0015H'J\b\u0010\u0016\u001a\u00020\u0017H'J\b\u0010\u0018\u001a\u00020\u0019H'J\b\u0010\u001a\u001a\u00020\u001bH'J\b\u0010\u001c\u001a\u00020\u001dH'J\b\u0010\u001e\u001a\u00020\u001fH'J\b\u0010 \u001a\u00020!H'J\b\u0010\"\u001a\u00020#H'J\b\u0010$\u001a\u00020%H'J\b\u0010&\u001a\u00020'H'J\b\u0010(\u001a\u00020)H'J\b\u0010*\u001a\u00020+H'J\b\u0010,\u001a\u00020-H'¨\u0006."}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/di/CommerceFragmentBuilderModule;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "contributesOnePlatformListFragment", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/OnePlatformListFragment;", "contributesProductDetailFragment", "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailFragment;", "contributesProductInformationSummaryFragment", "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryFragment;", "contributesVoucherFragment", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherFragment;", "contributesVoucherManualFragment", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/manual/VoucherManualFragment;", "contributesVoucherCameraFragment", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/camera/VoucherCameraFragment;", "contributesVoucherInfoFragment", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoFragment;", "contributesScannerTicketFragment", "Lcom/disney/commerce/hkdlcommercelib/features/scanner/ScannerTicketFragment;", "contributesGenericPopUpDialogFragment", "Lcom/disney/commerce/hkdlcommercelib/view/genericpopup/GenericPopUpDialogFragment;", "contributesDpaPurchaseRecordFragment", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/record/DPAPurchaseRecordFragment;", "contributesMyPurchaseListFragment", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/list/MyPurchaseListFragment;", "contributesMyPurchasePagerFragment", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/list/MyPurchasePagerFragment;", "contributesGuestNamingFragment", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/guest/GuestNamingFragment;", "contributesGuestQRCodeFragment", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/guest/GuestQRCodeFragment;", "contributesDpaSectionDetailFragment", "Lcom/disney/commerce/hkdlcommercelib/features/dpa/detail/DPASectionDetailFragment;", "contributesCollectableRewardFragment", "Lcom/disney/commerce/hkdlcommercelib/view/collectable/CollectableRewardFragment;", "contributesCollectableListFragment", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/CollectableListFragment;", "contributesCollectableDetailFragment", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/CollectableDetailFragment;", "contributesCheckoutFragment", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment;", "contributesBasePagerFragment", "Lcom/disney/commerce/hkdlcommercelib/features/base/BasePagerFragment;", "contributesBaseRecyclerViewFragment", "Lcom/disney/commerce/hkdlcommercelib/features/base/BaseRecyclerViewFragment;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class CommerceFragmentBuilderModule {
    public static final int $stable = 0;

    public abstract BasePagerFragment contributesBasePagerFragment();

    public abstract BaseRecyclerViewFragment contributesBaseRecyclerViewFragment();

    public abstract CheckoutFragment contributesCheckoutFragment();

    public abstract CollectableDetailFragment contributesCollectableDetailFragment();

    public abstract CollectableListFragment contributesCollectableListFragment();

    public abstract CollectableRewardFragment contributesCollectableRewardFragment();

    public abstract DPAPurchaseRecordFragment contributesDpaPurchaseRecordFragment();

    public abstract DPASectionDetailFragment contributesDpaSectionDetailFragment();

    public abstract GenericPopUpDialogFragment contributesGenericPopUpDialogFragment();

    public abstract GuestNamingFragment contributesGuestNamingFragment();

    public abstract GuestQRCodeFragment contributesGuestQRCodeFragment();

    public abstract MyPurchaseListFragment contributesMyPurchaseListFragment();

    public abstract MyPurchasePagerFragment contributesMyPurchasePagerFragment();

    public abstract OnePlatformListFragment contributesOnePlatformListFragment();

    public abstract ProductDetailFragment contributesProductDetailFragment();

    public abstract ProductInformationSummaryFragment contributesProductInformationSummaryFragment();

    public abstract ScannerTicketFragment contributesScannerTicketFragment();

    public abstract VoucherCameraFragment contributesVoucherCameraFragment();

    public abstract VoucherFragment contributesVoucherFragment();

    public abstract VoucherInfoFragment contributesVoucherInfoFragment();

    public abstract VoucherManualFragment contributesVoucherManualFragment();
}
