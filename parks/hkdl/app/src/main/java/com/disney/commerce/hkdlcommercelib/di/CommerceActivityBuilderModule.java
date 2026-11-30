package com.disney.commerce.hkdlcommercelib.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity;
import com.disney.commerce.hkdlcommercelib.features.collectable.CollectableActivity;
import com.disney.commerce.hkdlcommercelib.features.mypurchase.MyPurchaseActivity;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.OnePlatformActivity;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'J\b\u0010\n\u001a\u00020\u000bH'¨\u0006\f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/di/CommerceActivityBuilderModule;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "contributesOnePlatformActivity", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/OnePlatformActivity;", "contributesMyPurchaseActivity", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseActivity;", "contributesCollectableActivity", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/CollectableActivity;", "contributesWebPaymentActivity", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/webview/WebPaymentActivity;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class CommerceActivityBuilderModule {
    public static final int $stable = 0;

    public abstract CollectableActivity contributesCollectableActivity();

    public abstract MyPurchaseActivity contributesMyPurchaseActivity();

    public abstract OnePlatformActivity contributesOnePlatformActivity();

    public abstract WebPaymentActivity contributesWebPaymentActivity();
}
