package com.disney.commerce.hkdlcommercelib.features.checkout;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.extensions.NavigationXKt;
import com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipRoute;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.list.route.ProductDetailRoute;
import com.disney.commerce.hkdlcommercelib.features.scanner.ScannerTicketRoute;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherRoute;
import com.disney.hkdlcore.views.bases.route.IRoute;
import com.disney.hkdlcore.views.bases.route.IRouter;
import com.disney.hkdlcore.views.textIconList.TextIconListRoute;
import com.disney.hkdlcore.views.textInstruction.TextInstructionRoute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragmentRouter;", "Lcom/disney/hkdlcore/views/bases/route/IRouter;", "<init>", "()V", "Landroidx/navigation/n0;", "navController", "Lcom/disney/hkdlcore/views/bases/route/IRoute;", "route", C4Constants.LogDomain.DEFAULT, "(Landroidx/navigation/n0;Lcom/disney/hkdlcore/views/bases/route/IRoute;)Z", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class CheckoutFragmentRouter implements IRouter {
    public static final int $stable = 0;

    @Override // com.disney.hkdlcore.views.bases.route.IRouter
    public boolean route(androidx.navigation.n0 navController, IRoute route) {
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(route, "route");
        if (route instanceof MembershipRoute) {
            MembershipRoute membershipRoute = (MembershipRoute) route;
            CheckoutFragmentDirections.ActionCheckoutFragmentToMembershipFragment actionCheckoutFragmentToMembershipFragment = CheckoutFragmentDirections.actionCheckoutFragmentToMembershipFragment(membershipRoute.getListingId(), membershipRoute.isAppliedEntitlement());
            Intrinsics.checkNotNullExpressionValue(actionCheckoutFragmentToMembershipFragment, "actionCheckoutFragmentToMembershipFragment(...)");
            navController.N(actionCheckoutFragmentToMembershipFragment, NavigationXKt.popUpNavAnimationNormal$default(null, 1, null));
            return true;
        }
        boolean z = route instanceof VoucherRoute;
        String str = C4Constants.LogDomain.DEFAULT;
        if (z) {
            VoucherRoute voucherRoute = (VoucherRoute) route;
            if (voucherRoute.isVoucherEmpty()) {
                CheckoutFragmentDirections.ActionCheckoutFragmentToVoucherScanFragmentV2 actionCheckoutFragmentToVoucherScanFragmentV2 = CheckoutFragmentDirections.actionCheckoutFragmentToVoucherScanFragmentV2(voucherRoute.getListingId(), voucherRoute.getEntryPoint());
                Intrinsics.checkNotNullExpressionValue(actionCheckoutFragmentToVoucherScanFragmentV2, "actionCheckoutFragmentToVoucherScanFragmentV2(...)");
                navController.N(actionCheckoutFragmentToVoucherScanFragmentV2, NavigationXKt.popUpNavAnimationNormal$default(null, 1, null));
            } else {
                CheckoutFragmentDirections.ActionCheckoutFragmentToVoucherFragmentV2 actionCheckoutFragmentToVoucherFragmentV2 = CheckoutFragmentDirections.actionCheckoutFragmentToVoucherFragmentV2(voucherRoute.getListingId(), C4Constants.LogDomain.DEFAULT, voucherRoute.getEntryPoint(), false);
                Intrinsics.checkNotNullExpressionValue(actionCheckoutFragmentToVoucherFragmentV2, "actionCheckoutFragmentToVoucherFragmentV2(...)");
                navController.N(actionCheckoutFragmentToVoucherFragmentV2, NavigationXKt.popUpNavAnimationNormal$default(null, 1, null));
            }
            return true;
        }
        if (route instanceof TextIconListRoute) {
            TextIconListRoute textIconListRoute = (TextIconListRoute) route;
            CheckoutFragmentDirections.ActionCheckoutFragmentToTextIconListFragment actionCheckoutFragmentToTextIconListFragment = CheckoutFragmentDirections.actionCheckoutFragmentToTextIconListFragment(textIconListRoute.getListOfTripleTitleNameContent(), textIconListRoute.getTitle(), textIconListRoute.getMaintenanceDomain());
            Intrinsics.checkNotNullExpressionValue(actionCheckoutFragmentToTextIconListFragment, "actionCheckoutFragmentToTextIconListFragment(...)");
            navController.N(actionCheckoutFragmentToTextIconListFragment, NavigationXKt.popUpNavAnimationNormal$default(null, 1, null));
            return true;
        }
        if (route instanceof ProductDetailRoute) {
            ProductDetailRoute productDetailRoute = (ProductDetailRoute) route;
            String productId = productDetailRoute.getProductId();
            boolean zIsDirectEntry = productDetailRoute.isDirectEntry();
            String listingsId = productDetailRoute.getListingsId();
            String basketIds = productDetailRoute.getBasketIds();
            if (basketIds != null) {
                str = basketIds;
            }
            CheckoutFragmentDirections.ActionCheckoutFragmentToProductDetailFragment actionCheckoutFragmentToProductDetailFragment = CheckoutFragmentDirections.actionCheckoutFragmentToProductDetailFragment(productId, zIsDirectEntry, listingsId, str);
            Intrinsics.checkNotNullExpressionValue(actionCheckoutFragmentToProductDetailFragment, "actionCheckoutFragmentToProductDetailFragment(...)");
            navController.N(actionCheckoutFragmentToProductDetailFragment, NavigationXKt.popUpNavAnimationNormal$default(null, 1, null));
            return true;
        }
        if (route instanceof TextInstructionRoute) {
            TextInstructionRoute textInstructionRoute = (TextInstructionRoute) route;
            CheckoutFragmentDirections.ActionCheckoutFragmentToTextInstructionFragment actionCheckoutFragmentToTextInstructionFragment = CheckoutFragmentDirections.actionCheckoutFragmentToTextInstructionFragment(textInstructionRoute.getTitle(), textInstructionRoute.getContentUrl(), textInstructionRoute.getMaintenanceDomain());
            Intrinsics.checkNotNullExpressionValue(actionCheckoutFragmentToTextInstructionFragment, "actionCheckoutFragmentTo…tInstructionFragment(...)");
            navController.N(actionCheckoutFragmentToTextInstructionFragment, NavigationXKt.popUpNavAnimationNormal$default(null, 1, null));
            return true;
        }
        if (!(route instanceof ScannerTicketRoute)) {
            return false;
        }
        ScannerTicketRoute scannerTicketRoute = (ScannerTicketRoute) route;
        CheckoutFragmentDirections.ActionCheckoutFragmentToCameraTicketFragment actionCheckoutFragmentToCameraTicketFragment = CheckoutFragmentDirections.actionCheckoutFragmentToCameraTicketFragment(scannerTicketRoute.getScannerRegex(), scannerTicketRoute.getManualInputRegex(), scannerTicketRoute.getPoiLocationConfigUrl());
        Intrinsics.checkNotNullExpressionValue(actionCheckoutFragmentToCameraTicketFragment, "actionCheckoutFragmentToCameraTicketFragment(...)");
        navController.N(actionCheckoutFragmentToCameraTicketFragment, NavigationXKt.popUpNavAnimationNormal$default(null, 1, null));
        return true;
    }
}
