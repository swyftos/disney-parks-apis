package com.disney.commerce.hkdlcommercelib.features.voucher;

import androidx.fragment.app.Fragment;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment;
import com.disney.commerce.hkdlcommercelib.features.voucher.manual.VoucherManualFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherFragmentAdapter;", "Landroidx/viewpager2/adapter/a;", "Landroidx/fragment/app/Fragment;", "fragment", "<init>", "(Landroidx/fragment/app/Fragment;)V", C4Constants.LogDomain.DEFAULT, "getItemCount", "()I", "position", "createFragment", "(I)Landroidx/fragment/app/Fragment;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class VoucherFragmentAdapter extends androidx.viewpager2.adapter.a {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherFragmentAdapter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public Fragment createFragment(int position) {
        if (position != 0) {
            return position != 1 ? new Fragment() : new VoucherManualFragment();
        }
        return new VoucherCameraFragment();
    }

    public int getItemCount() {
        return 2;
    }
}
