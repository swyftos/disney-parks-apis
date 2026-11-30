package com.onetrust.otpublishers.headless.UI.fragment;

import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "id", "", "isChecked", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
public final class s extends Lambda implements Function2<String, Boolean, Unit> {
    public final /* synthetic */ OTVendorListFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(OTVendorListFragment oTVendorListFragment) {
        super(2);
        this.a = oTVendorListFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public Unit invoke(String str, Boolean bool) {
        String id = str;
        boolean zBooleanValue = bool.booleanValue();
        Intrinsics.checkNotNullParameter(id, "id");
        OTVendorListFragment.a(this.a, id, zBooleanValue, OTVendorListMode.GENERAL);
        return Unit.INSTANCE;
    }
}
