package com.disney.wdpro.opp.dine.data.services.order.moo.model.promos;

import com.disney.wdpro.opp.dine.data.services.order.moo.model.OrderTotalAffiliationItem;
import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B9\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u0016\u001a\u00020\u0005R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0010R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/OrderTotalPromoDetails;", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/OppMooBasePromotion;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/PromoDetails;", "applies", "", "errorCode", "", "errorMessage", "isNewPromotion", "affiliations", "", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderTotalAffiliationItem;", "<init>", "(ZLjava/lang/String;Ljava/lang/String;ZLjava/util/List;)V", "getApplies", "()Z", "getErrorCode", "()Ljava/lang/String;", "getErrorMessage", "getAffiliations", "()Ljava/util/List;", "isApplicable", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrderTotalPromoDetails extends OppMooBasePromotion implements OppSerializable, PromoDetails {
    public static final int $stable = 8;

    @Nullable
    private final List<OrderTotalAffiliationItem> affiliations;
    private final boolean applies;

    @NotNull
    private final String errorCode;

    @NotNull
    private final String errorMessage;
    private final boolean isNewPromotion;

    private OrderTotalPromoDetails(boolean z, String str, String str2, boolean z2, List<OrderTotalAffiliationItem> list) {
        this.applies = z;
        this.errorCode = str;
        this.errorMessage = str2;
        this.isNewPromotion = z2;
        this.affiliations = list;
    }

    @Nullable
    public final List<OrderTotalAffiliationItem> getAffiliations() {
        return this.affiliations;
    }

    public final boolean getApplies() {
        return this.applies;
    }

    @NotNull
    public final String getErrorCode() {
        return this.errorCode;
    }

    @NotNull
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final boolean isApplicable() {
        return this.applies;
    }

    /* JADX INFO: renamed from: isNewPromotion, reason: from getter */
    public final boolean getIsNewPromotion() {
        return this.isNewPromotion;
    }
}
