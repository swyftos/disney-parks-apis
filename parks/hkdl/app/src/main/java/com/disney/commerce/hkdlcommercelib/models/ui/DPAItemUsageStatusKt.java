package com.disney.commerce.hkdlcommercelib.models.ui;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.models.ui.EmptyStatus;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0002¨\u0006\u0007"}, d2 = {"displayName", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/ui/DPAItemUsageStatus;", "context", "Landroid/content/Context;", "emptyStatus", "Lcom/disney/hkdlcore/models/ui/EmptyStatus;", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DPAItemUsageStatusKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DPAItemUsageStatus.values().length];
            try {
                iArr[DPAItemUsageStatus.available.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final String displayName(DPAItemUsageStatus dPAItemUsageStatus, Context context) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(dPAItemUsageStatus, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (WhenMappings.$EnumSwitchMapping$0[dPAItemUsageStatus.ordinal()] == 1) {
            return ViewKt.localize(context, "my_purchases_available");
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final EmptyStatus emptyStatus(DPAItemUsageStatus dPAItemUsageStatus) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(dPAItemUsageStatus, "<this>");
        if (WhenMappings.$EnumSwitchMapping$0[dPAItemUsageStatus.ordinal()] == 1) {
            return EmptyStatus.MyPurchaseEmpty;
        }
        throw new NoWhenBranchMatchedException();
    }
}
