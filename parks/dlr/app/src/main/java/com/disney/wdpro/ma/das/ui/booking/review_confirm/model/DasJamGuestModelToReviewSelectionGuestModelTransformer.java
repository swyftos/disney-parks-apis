package com.disney.wdpro.ma.das.ui.booking.review_confirm.model;

import com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamGuestModel;
import com.disney.wdpro.ma.das.ui.booking.review_confirm.config.DasReviewAndConfirmGuest;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/model/DasJamGuestModelToReviewSelectionGuestModelTransformer;", "", "<init>", "()V", "invoke", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/config/DasReviewAndConfirmGuest;", "domainModel", "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamGuestModel;", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DasJamGuestModelToReviewSelectionGuestModelTransformer {
    public static final int $stable = 0;

    @Inject
    public DasJamGuestModelToReviewSelectionGuestModelTransformer() {
    }

    @NotNull
    public final DasReviewAndConfirmGuest invoke(@NotNull DasJamGuestModel domainModel) {
        Intrinsics.checkNotNullParameter(domainModel, "domainModel");
        return new DasReviewAndConfirmGuest(domainModel.getUniqueId(), domainModel.getGuestImage(), domainModel.getDisplayedText());
    }
}
