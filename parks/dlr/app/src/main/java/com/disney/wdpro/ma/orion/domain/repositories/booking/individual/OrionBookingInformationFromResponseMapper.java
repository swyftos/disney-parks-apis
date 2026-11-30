package com.disney.wdpro.ma.orion.domain.repositories.booking.individual;

import com.disney.wdpro.ma.orion.services.ea.models.response.AbbreviatedEntitlement;
import com.disney.wdpro.ma.orion.services.ea.models.response.AssignmentDetails;
import com.disney.wdpro.ma.orion.services.ea.models.response.Booking;
import com.disney.wdpro.ma.orion.services.ea.models.response.BookingResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.EntertainmentDetails;
import com.disney.wdpro.ma.orion.services.ea.models.response.MultiExperienceDetails;
import com.disney.wdpro.ma.orion.services.ea.models.response.Park;
import com.disney.wdpro.ma.orion.services.ea.models.response.SingleExperienceDetails;
import com.disney.wdpro.ma.orion.services.ea.models.response.UsageDetails;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002J\u000e\u0010\b\u001a\u0004\u0018\u00010\t*\u00020\nH\u0002J\f\u0010\u000b\u001a\u00020\f*\u00020\rH\u0002J\f\u0010\u000e\u001a\u00020\u000f*\u00020\u0010H\u0002J\f\u0010\u0011\u001a\u00020\u0012*\u00020\u0013H\u0002¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionBookingInformationFromResponseMapper;", "", "<init>", "()V", "invoke", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation;", "bookingResponse", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/BookingResponse;", "toOrionSingleExperienceDetails", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$OrionSingleExperienceDetails;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/SingleExperienceDetails;", "toAssignmentReason", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$OrionBookingDetails$OrionBookingAssignmentReason;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/AssignmentDetails$Reason;", "toOrionIndividualProduct", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$OrionBookingDetails$OrionIndividualBookingProduct;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/AssignmentDetails$Product;", "toOrionStatus", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$Entitlement$Status;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/UsageDetails$Status;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionBookingInformationFromResponseMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionBookingInformationFromResponseMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionBookingInformationFromResponseMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n1617#2,9:124\n1869#2:133\n1870#2:135\n1626#2:136\n1617#2,9:137\n1869#2:146\n1870#2:148\n1626#2:149\n1#3:134\n1#3:147\n*S KotlinDebug\n*F\n+ 1 OrionBookingInformationFromResponseMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionBookingInformationFromResponseMapper\n*L\n39#1:124,9\n39#1:133\n39#1:135\n39#1:136\n61#1:137,9\n61#1:146\n61#1:148\n61#1:149\n39#1:134\n61#1:147\n*E\n"})
public final class OrionBookingInformationFromResponseMapper {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[AssignmentDetails.Reason.values().length];
            try {
                iArr[AssignmentDetails.Reason.AUTO_RECOVERY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AssignmentDetails.Reason.RECOVERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AssignmentDetails.Reason.DISABILITY_ACCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AssignmentDetails.Reason.ADVANCED_DISABLILITY_ACCESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AssignmentDetails.Reason.RIDER_SWAP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AssignmentDetails.Reason.LOCATION_RETURN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AssignmentDetails.Reason.OTHER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AssignmentDetails.Product.values().length];
            try {
                iArr2[AssignmentDetails.Product.INDIVIDUAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[AssignmentDetails.Product.FLEX.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[AssignmentDetails.Product.DISABILITY_ACCESS_SERVICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[AssignmentDetails.Product.NON_STANDARD.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[AssignmentDetails.Product.GENIE_PLUS.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[UsageDetails.Status.values().length];
            try {
                iArr3[UsageDetails.Status.BOOKED.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[UsageDetails.Status.CANCELLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[UsageDetails.Status.EXPIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[UsageDetails.Status.REDEEMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[UsageDetails.Status.IN_QUEUE.ordinal()] = 5;
            } catch (NoSuchFieldError unused17) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    @Inject
    public OrionBookingInformationFromResponseMapper() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final OrionIndividualBookingInformation.OrionBookingDetails.OrionBookingAssignmentReason toAssignmentReason(AssignmentDetails.Reason reason) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[reason.ordinal()]) {
            case 1:
                return OrionIndividualBookingInformation.OrionBookingDetails.OrionBookingAssignmentReason.AUTO_RECOVERY;
            case 2:
                return OrionIndividualBookingInformation.OrionBookingDetails.OrionBookingAssignmentReason.RECOVERY;
            case 3:
                return OrionIndividualBookingInformation.OrionBookingDetails.OrionBookingAssignmentReason.DISABILITY_ACCESS;
            case 4:
                return OrionIndividualBookingInformation.OrionBookingDetails.OrionBookingAssignmentReason.ADVANCED_DISABLILITY_ACCESS;
            case 5:
                return OrionIndividualBookingInformation.OrionBookingDetails.OrionBookingAssignmentReason.RIDER_SWAP;
            case 6:
                return OrionIndividualBookingInformation.OrionBookingDetails.OrionBookingAssignmentReason.LOCATION_RETURN;
            case 7:
                return OrionIndividualBookingInformation.OrionBookingDetails.OrionBookingAssignmentReason.OTHER;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final OrionIndividualBookingInformation.OrionBookingDetails.OrionIndividualBookingProduct toOrionIndividualProduct(AssignmentDetails.Product product) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$1[product.ordinal()];
        if (i == 1) {
            return OrionIndividualBookingInformation.OrionBookingDetails.OrionIndividualBookingProduct.INDIVIDUAL;
        }
        if (i == 2) {
            return OrionIndividualBookingInformation.OrionBookingDetails.OrionIndividualBookingProduct.FLEX;
        }
        if (i == 3) {
            return OrionIndividualBookingInformation.OrionBookingDetails.OrionIndividualBookingProduct.DISABILITY_ACCESS_SERVICE;
        }
        if (i == 4) {
            return OrionIndividualBookingInformation.OrionBookingDetails.OrionIndividualBookingProduct.NON_STANDARD;
        }
        if (i == 5) {
            return OrionIndividualBookingInformation.OrionBookingDetails.OrionIndividualBookingProduct.GENIE_PLUS;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final OrionIndividualBookingInformation.OrionSingleExperienceDetails toOrionSingleExperienceDetails(SingleExperienceDetails singleExperienceDetails) {
        String parkId;
        EntertainmentDetails entertainmentDetails;
        String locationId;
        EntertainmentDetails entertainmentDetails2;
        LocalDateTime showStartDateTime;
        EntertainmentDetails entertainmentDetails3;
        LocalDateTime showEndDateTime;
        String experienceId = singleExperienceDetails.getExperienceId();
        if (experienceId == null || (parkId = singleExperienceDetails.getParkId()) == null || (entertainmentDetails = singleExperienceDetails.getEntertainmentDetails()) == null || (locationId = entertainmentDetails.getLocationId()) == null || (entertainmentDetails2 = singleExperienceDetails.getEntertainmentDetails()) == null || (showStartDateTime = entertainmentDetails2.getShowStartDateTime()) == null || (entertainmentDetails3 = singleExperienceDetails.getEntertainmentDetails()) == null || (showEndDateTime = entertainmentDetails3.getShowEndDateTime()) == null) {
            return null;
        }
        return new OrionIndividualBookingInformation.OrionSingleExperienceDetails(experienceId, parkId, locationId, showStartDateTime, showEndDateTime);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final OrionIndividualBookingInformation.Entitlement.Status toOrionStatus(UsageDetails.Status status) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$2[status.ordinal()];
        if (i == 1) {
            return OrionIndividualBookingInformation.Entitlement.Status.BOOKED;
        }
        if (i == 2) {
            return OrionIndividualBookingInformation.Entitlement.Status.CANCELLED;
        }
        if (i == 3) {
            return OrionIndividualBookingInformation.Entitlement.Status.EXPIRED;
        }
        if (i == 4) {
            return OrionIndividualBookingInformation.Entitlement.Status.REDEEMED;
        }
        if (i == 5) {
            return OrionIndividualBookingInformation.Entitlement.Status.IN_QUEUE;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0030  */
    @Nullable
    public final OrionIndividualBookingInformation invoke(@NotNull BookingResponse bookingResponse) {
        ArrayList arrayList;
        AssignmentDetails assignmentDetails;
        AssignmentDetails.Product product;
        OrionIndividualBookingInformation.OrionBookingDetails.OrionIndividualBookingProduct orionIndividualProduct;
        AssignmentDetails assignmentDetails2;
        AssignmentDetails.Reason reason;
        OrionIndividualBookingInformation.OrionBookingDetails.OrionBookingAssignmentReason assignmentReason;
        ArrayList arrayList2;
        List<Park> parks;
        List includedExperienceIds;
        List excludedExperienceIds;
        String guestId;
        UsageDetails usageDetails;
        UsageDetails.Status status;
        OrionIndividualBookingInformation.Entitlement.Status orionStatus;
        UsageDetails usageDetails2;
        Boolean redeemable;
        Boolean modifiable;
        OrionIndividualBookingInformation.Entitlement entitlement;
        Intrinsics.checkNotNullParameter(bookingResponse, "bookingResponse");
        Booking booking = bookingResponse.getBooking();
        if (booking == null) {
            return null;
        }
        List<AbbreviatedEntitlement> entitlements = booking.getEntitlements();
        if (entitlements != null) {
            ArrayList arrayList3 = new ArrayList();
            for (AbbreviatedEntitlement abbreviatedEntitlement : entitlements) {
                String id = abbreviatedEntitlement.getId();
                if (id == null || (guestId = abbreviatedEntitlement.getGuestId()) == null || (usageDetails = abbreviatedEntitlement.getUsageDetails()) == null || (status = usageDetails.getStatus()) == null || (orionStatus = toOrionStatus(status)) == null || (usageDetails2 = abbreviatedEntitlement.getUsageDetails()) == null || (redeemable = usageDetails2.getRedeemable()) == null) {
                    entitlement = null;
                } else {
                    boolean zBooleanValue = redeemable.booleanValue();
                    UsageDetails usageDetails3 = abbreviatedEntitlement.getUsageDetails();
                    if (usageDetails3 == null || (modifiable = usageDetails3.getModifiable()) == null) {
                        entitlement = null;
                    } else {
                        boolean zBooleanValue2 = modifiable.booleanValue();
                        UsageDetails usageDetails4 = abbreviatedEntitlement.getUsageDetails();
                        LocalDate validityStartDate = usageDetails4 != null ? usageDetails4.getValidityStartDate() : null;
                        UsageDetails usageDetails5 = abbreviatedEntitlement.getUsageDetails();
                        LocalDate validityEndDate = usageDetails5 != null ? usageDetails5.getValidityEndDate() : null;
                        UsageDetails usageDetails6 = abbreviatedEntitlement.getUsageDetails();
                        Integer usesAllowed = usageDetails6 != null ? usageDetails6.getUsesAllowed() : null;
                        UsageDetails usageDetails7 = abbreviatedEntitlement.getUsageDetails();
                        entitlement = new OrionIndividualBookingInformation.Entitlement(id, guestId, orionStatus, zBooleanValue, zBooleanValue2, validityStartDate, validityEndDate, usesAllowed, usageDetails7 != null ? usageDetails7.getUsesRemaining() : null);
                    }
                }
                if (entitlement != null) {
                    arrayList3.add(entitlement);
                }
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        if (arrayList == null || arrayList.isEmpty() || (assignmentDetails = booking.getAssignmentDetails()) == null || (product = assignmentDetails.getProduct()) == null || (orionIndividualProduct = toOrionIndividualProduct(product)) == null || (assignmentDetails2 = booking.getAssignmentDetails()) == null || (reason = assignmentDetails2.getReason()) == null || (assignmentReason = toAssignmentReason(reason)) == null) {
            return null;
        }
        AssignmentDetails assignmentDetails3 = booking.getAssignmentDetails();
        OrionIndividualBookingInformation.OrionBookingDetails orionBookingDetails = new OrionIndividualBookingInformation.OrionBookingDetails(orionIndividualProduct, assignmentReason, assignmentDetails3 != null ? assignmentDetails3.getOriginalExperienceId() : null);
        MultiExperienceDetails multiExperienceDetails = booking.getMultiExperienceDetails();
        if (multiExperienceDetails == null || (parks = multiExperienceDetails.getParks()) == null) {
            arrayList2 = null;
        } else {
            ArrayList arrayList4 = new ArrayList();
            for (Park park : parks) {
                String id2 = park.getId();
                OrionIndividualBookingInformation.OrionMultiExperienceDetails orionMultiExperienceDetails = (id2 == null || (includedExperienceIds = park.getIncludedExperienceIds()) == null || (excludedExperienceIds = park.getExcludedExperienceIds()) == null) ? null : new OrionIndividualBookingInformation.OrionMultiExperienceDetails(id2, includedExperienceIds, excludedExperienceIds);
                if (orionMultiExperienceDetails != null) {
                    arrayList4.add(orionMultiExperienceDetails);
                }
            }
            arrayList2 = arrayList4;
        }
        String id3 = booking.getId();
        if (id3 == null) {
            return null;
        }
        SingleExperienceDetails singleExperienceDetails = booking.getSingleExperienceDetails();
        return new OrionIndividualBookingInformation(id3, arrayList, orionBookingDetails, singleExperienceDetails != null ? toOrionSingleExperienceDetails(singleExperienceDetails) : null, arrayList2);
    }
}
