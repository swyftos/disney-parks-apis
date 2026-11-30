package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper;

import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/n;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductStatus;", "newStatus", "Lbs/c;", "a", "(Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductStatus;)Lbs/c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class n {
    public static final int $stable = 0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HawkeyeProduct.HawkeyeProductStatus.values().length];
            try {
                iArr[HawkeyeProduct.HawkeyeProductStatus.ACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HawkeyeProduct.HawkeyeProductStatus.INACTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HawkeyeProduct.HawkeyeProductStatus.LOST_OR_STOLEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HawkeyeProduct.HawkeyeProductStatus.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public n() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final bs.c a(@NotNull HawkeyeProduct.HawkeyeProductStatus newStatus) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(newStatus, "newStatus");
        int i = a.$EnumSwitchMapping$0[newStatus.ordinal()];
        if (i == 1) {
            return bs.c.ACTIVATED;
        }
        if (i == 2) {
            return bs.c.DEACTIVATED;
        }
        if (i == 3) {
            return bs.c.LOST_STOLEN;
        }
        if (i == 4) {
            return bs.c.UNKNOWN;
        }
        throw new NoWhenBranchMatchedException();
    }
}
