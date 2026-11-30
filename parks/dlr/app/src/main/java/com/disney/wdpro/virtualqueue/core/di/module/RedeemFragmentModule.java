package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.common.PicassoUtils;
import com.disney.wdpro.virtualqueue.ui.redeem.BarcodeAdapter;
import com.disney.wdpro.virtualqueue.ui.redeem.QRCodeHelper;
import com.disney.wdpro.virtualqueue.ui.redeem.RedeemAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0001¢\u0006\u0002\b\u000eJ\u0015\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005H\u0001¢\u0006\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/di/module/RedeemFragmentModule;", "", "<init>", "()V", "providesBarcodeAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/redeem/BarcodeAdapter$Factory;", "picassoUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "facilityUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "qrCodeHelper", "Lcom/disney/wdpro/virtualqueue/ui/redeem/QRCodeHelper;", "providesBarcodeAdapterFactory$virtual_queue_lib_release", "providesRedeemAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/redeem/RedeemAdapter$Factory;", "barcodeAdapterFactory", "providesRedeemAdapterFactory$virtual_queue_lib_release", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RedeemFragmentModule {
    public static final int $stable = 0;

    @NotNull
    public final BarcodeAdapter.Factory providesBarcodeAdapterFactory$virtual_queue_lib_release(@NotNull PicassoUtils picassoUtils, @NotNull LinkedGuestUtils linkedGuestUtils, @NotNull FacilityUtils facilityUtils, @NotNull QRCodeHelper qrCodeHelper) {
        Intrinsics.checkNotNullParameter(picassoUtils, "picassoUtils");
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "linkedGuestUtils");
        Intrinsics.checkNotNullParameter(facilityUtils, "facilityUtils");
        Intrinsics.checkNotNullParameter(qrCodeHelper, "qrCodeHelper");
        return new BarcodeAdapter.Factory(picassoUtils, linkedGuestUtils, facilityUtils, qrCodeHelper);
    }

    @NotNull
    public final RedeemAdapter.Factory providesRedeemAdapterFactory$virtual_queue_lib_release(@NotNull BarcodeAdapter.Factory barcodeAdapterFactory) {
        Intrinsics.checkNotNullParameter(barcodeAdapterFactory, "barcodeAdapterFactory");
        return new RedeemAdapter.Factory(barcodeAdapterFactory);
    }
}
