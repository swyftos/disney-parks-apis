package com.disney.wdpro.opp.dine.review;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/ReadyToProcessPaymentDataWrapper;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isReady", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "cardDetailsList", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "<init>", "(ZLjava/util/List;)V", "()Z", "getCardDetailsList", "()Ljava/util/List;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReadyToProcessPaymentDataWrapper {
    public static final int $stable = 8;

    @NotNull
    private final List<BasicCardDetails> cardDetailsList;
    private final boolean isReady;

    public ReadyToProcessPaymentDataWrapper(boolean z, @NotNull List<BasicCardDetails> list) {
        Intrinsics.checkNotNullParameter(list, "cardDetailsList");
        this.isReady = z;
        this.cardDetailsList = list;
    }

    @NotNull
    public final List<BasicCardDetails> getCardDetailsList() {
        return this.cardDetailsList;
    }

    /* JADX INFO: renamed from: isReady, reason: from getter */
    public final boolean getIsReady() {
        return this.isReady;
    }
}
