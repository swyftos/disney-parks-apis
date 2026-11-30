package com.disney.wdpro.sag.data.service;

import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.net.SocketTimeoutException;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0007R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/sag/data/service/APPPaymentError;", "", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "isUnSuccessStatusException", "", "isSocketTimeOutException", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class APPPaymentError {
    public static final int $stable = 8;

    @Nullable
    private final Throwable throwable;

    public APPPaymentError(@Nullable Throwable th) {
        this.throwable = th;
    }

    public final boolean isSocketTimeOutException() {
        return this.throwable instanceof SocketTimeoutException;
    }

    public final boolean isUnSuccessStatusException() {
        j0 j0Var = this.throwable;
        return (j0Var instanceof j0) && j0Var.getStatusCode() == 500;
    }
}
