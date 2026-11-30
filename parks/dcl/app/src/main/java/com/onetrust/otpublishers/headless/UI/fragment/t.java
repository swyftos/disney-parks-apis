package com.onetrust.otpublishers.headless.UI.fragment;

import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "vendorId", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
public final class t extends Lambda implements Function1<String, Unit> {
    public final /* synthetic */ OTVendorListFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(OTVendorListFragment oTVendorListFragment) {
        super(1);
        this.a = oTVendorListFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public Unit invoke(String str) {
        String vendorId = str;
        Intrinsics.checkNotNullParameter(vendorId, "vendorId");
        OTVendorListFragment oTVendorListFragment = this.a;
        OTVendorListFragment.a aVar = OTVendorListFragment.n;
        oTVendorListFragment.a(vendorId, OTVendorListMode.GENERAL);
        return Unit.INSTANCE;
    }
}
