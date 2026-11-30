package com.disney.wdpro.opp.dine.review;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/CanUseNavLinkDataWrapper;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "available", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "cardTypeEnum", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "<init>", "(ZLcom/disney/wdpro/payments/models/enums/CardTypeEnum;)V", "getAvailable", "()Z", "getCardTypeEnum", "()Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CanUseNavLinkDataWrapper {
    public static final int $stable = 0;
    private final boolean available;

    @Nullable
    private final CardTypeEnum cardTypeEnum;

    public CanUseNavLinkDataWrapper(boolean z, @Nullable CardTypeEnum cardTypeEnum) {
        this.available = z;
        this.cardTypeEnum = cardTypeEnum;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final CardTypeEnum getCardTypeEnum() {
        return this.cardTypeEnum;
    }
}
