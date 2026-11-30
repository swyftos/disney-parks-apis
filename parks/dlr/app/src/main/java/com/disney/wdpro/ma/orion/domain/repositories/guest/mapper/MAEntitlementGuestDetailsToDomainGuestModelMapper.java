package com.disney.wdpro.ma.orion.domain.repositories.guest.mapper;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementGuestDetails;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b*\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/mapper/MAEntitlementGuestDetailsToDomainGuestModelMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "orionDestination", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$AdmissionType;", "toOrionAdmissionType", "(Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType;)Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$AdmissionType;", "input", "map", "(Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails;)Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "getOrionDestination", "()Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAEntitlementGuestDetailsToDomainGuestModelMapper implements ModelMapper<MAEntitlementGuestDetails, OrionGuestModel> {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionDestination orionDestination;

    @Inject
    public MAEntitlementGuestDetailsToDomainGuestModelMapper(@NotNull OrionDestination orionDestination, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(orionDestination, "orionDestination");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.orionDestination = orionDestination;
        this.crashHelper = oVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final OrionGuestModel.AdmissionType toOrionAdmissionType(MAEntitlementGuestDetails.MAEntitlementGuestTicketType mAEntitlementGuestTicketType) throws NoWhenBranchMatchedException {
        if (Intrinsics.areEqual(mAEntitlementGuestTicketType, MAEntitlementGuestDetails.MAEntitlementGuestTicketType.Special.INSTANCE)) {
            return OrionGuestModel.AdmissionType.SPECIAL_EVENT;
        }
        if (Intrinsics.areEqual(mAEntitlementGuestTicketType, MAEntitlementGuestDetails.MAEntitlementGuestTicketType.Ticket.INSTANCE)) {
            return OrionGuestModel.AdmissionType.TICKET;
        }
        if (Intrinsics.areEqual(mAEntitlementGuestTicketType, MAEntitlementGuestDetails.MAEntitlementGuestTicketType.Pass.INSTANCE)) {
            return OrionGuestModel.AdmissionType.PASS;
        }
        if (!(mAEntitlementGuestTicketType instanceof MAEntitlementGuestDetails.MAEntitlementGuestTicketType.Unknown) && mAEntitlementGuestTicketType != null) {
            throw new NoWhenBranchMatchedException();
        }
        this.crashHelper.recordHandledException(new IllegalStateException("Unrecognized ticket type " + mAEntitlementGuestTicketType));
        return OrionGuestModel.AdmissionType.TICKET;
    }

    @NotNull
    public final o getCrashHelper() {
        return this.crashHelper;
    }

    @NotNull
    public final OrionDestination getOrionDestination() {
        return this.orionDestination;
    }

    @NotNull
    public OrionGuestModel map(@NotNull MAEntitlementGuestDetails input) {
        Intrinsics.checkNotNullParameter(input, "input");
        MAImageCropStrategy mAImageCropStrategy = this.orionDestination == OrionDestination.DLR ? MAImageCropStrategy.NONE : MAImageCropStrategy.CIRCULAR;
        boolean zIsOwner = input.isOwner();
        String guestId = input.getGuestId();
        MAAssetType.MAImageAsset mAImageAsset = new MAAssetType.MAImageAsset(input.getAvatarImage(), mAImageCropStrategy);
        String firstName = input.getFirstName();
        if (firstName == null) {
            firstName = "";
        }
        String str = firstName;
        boolean zAreEqual = Intrinsics.areEqual(input.getGuestTicketType(), MAEntitlementGuestDetails.MAEntitlementGuestTicketType.Pass.INSTANCE);
        MAEntitlementGuestDetails.MAEntitlementGuestTicketType guestTicketType = input.getGuestTicketType();
        return new OrionGuestModel(zIsOwner, guestId, mAImageAsset, str, zAreEqual, guestTicketType != null ? toOrionAdmissionType(guestTicketType) : null, OrionGuestModel.GuestEligibilityState.Eligible.INSTANCE);
    }
}
