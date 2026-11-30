package com.disney.wdpro.service.dto;

import com.disney.wdpro.service.business.APIConstants;
import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class ItineraryDTO {
    private Map<String, AssetDTO> assets;
    private String destinationId;
    private Map<String, FriendDTO> friends;
    private List<ItemDTO> items;
    private String loggedInGuestId;
    private boolean onboardingPartyToday;
    private Map<String, ProfileDTO> profiles;

    public static class AddOnsDTO {
        private List<GroupDTO> groups;
        private TotalDTO totals;

        public class GroupDTO {
            private String id;
            private List<ProductDTO> items;
            private String name;

            public GroupDTO() {
            }

            public String getId() {
                return this.id;
            }

            public List<ProductDTO> getItems() {
                return this.items;
            }

            public String getName() {
                return this.name;
            }
        }

        public class ProductDTO {
            private String asset;
            private int quantity;
            private double unitPrice;

            public ProductDTO() {
            }

            public String getAsset() {
                return this.asset;
            }

            public int getQuantity() {
                return this.quantity;
            }

            public double getUnitPrice() {
                return this.unitPrice;
            }
        }

        public class TotalDTO {
            private Double amount;
            private Integer quantity;

            public TotalDTO() {
            }

            public Double getAmount() {
                return this.amount;
            }

            public Integer getQuantity() {
                return this.quantity;
            }
        }

        public List<GroupDTO> getGroups() {
            return this.groups;
        }

        public TotalDTO getTotals() {
            return this.totals;
        }
    }

    public static class AllergyDTO {
        private p<String> code = p.a();

        public p<String> getCode() {
            return this.code;
        }
    }

    public static class AssetDTO {
        private String id;
        private String name;
        private p<String> land = p.a();
        private p<String> location = p.a();
        private p<String> resortArea = p.a();
        private p<String> resortAreaName = p.a();
        private p<String> standardCheckInTime = p.a();
        private p<String> standardCheckOutTime = p.a();
        private p<String> code = p.a();
        private p<String> facility = p.a();
        private p<String> diningEvent = p.a();
        private p<MediaDTO> media = p.a();
        private p<List<Error>> errors = p.a();
        private p<String> contentId = p.a();

        public p<String> getCode() {
            return this.code;
        }

        public p<String> getContentId() {
            return this.contentId;
        }

        public p<String> getDineEvent() {
            return this.diningEvent;
        }

        public p<List<Error>> getErrors() {
            return this.errors;
        }

        public p<String> getFacility() {
            return this.facility;
        }

        public String getId() {
            return this.id;
        }

        public p<String> getLand() {
            return this.land;
        }

        public p<String> getLocation() {
            return this.location;
        }

        public p<MediaDTO> getMedia() {
            return this.media;
        }

        public String getName() {
            return this.name;
        }

        public p<String> getResortArea() {
            return this.resortArea;
        }

        public p<String> getResortAreaName() {
            return this.resortAreaName;
        }

        public p<String> getStandardCheckInTime() {
            return this.standardCheckInTime;
        }

        public p<String> getStandardCheckOutTime() {
            return this.standardCheckOutTime;
        }
    }

    public static class BoardingGroupDTO {
        private int id;
        private p<String> name = p.a();
        private String type;

        public int getId() {
            return this.id;
        }

        public p<String> getName() {
            return this.name;
        }

        public String getType() {
            return this.type;
        }
    }

    public static final class DineInnerItemDTO {
        private p<String> ageGroup = p.a();
        private p<Integer> quantity = p.a();
        private p<Float> total = p.a();
        private p<Float> subTotal = p.a();

        public p<String> getAgeGroup() {
            return this.ageGroup;
        }

        public p<Integer> getQuantity() {
            return this.quantity;
        }

        public p<Float> getSubTotal() {
            return this.subTotal;
        }

        public p<Float> getTotal() {
            return this.total;
        }
    }

    public static class Error {
        private p<String> typeId = p.a();
        private p<String> message = p.a();
        private p<String> systemErrorCode = p.a();
    }

    public static final class FeaturesDTO {
        private String type;
        private ValidityDTO validity;

        public String getType() {
            return this.type;
        }

        public ValidityDTO getValidity() {
            return this.validity;
        }
    }

    public static class ItemAssetDTO {
        private String content;
        private boolean excluded;
        private boolean original;
        private p<String> location = p.a();
        private p<String> land = p.a();

        public String getContent() {
            return this.content;
        }

        public p<String> getLand() {
            return this.land;
        }

        public p<String> getLocation() {
            return this.location;
        }

        public boolean isExcluded() {
            return this.excluded;
        }

        public boolean isOriginal() {
            return this.original;
        }
    }

    public static class ItemDTO {
        private boolean allDay;
        private boolean balanceDue;
        private boolean batched;
        private boolean cancellable;
        private boolean creditCardGuaranteed;
        private boolean externalConfirmationNumber;
        private boolean hasAllergies;
        private boolean hasDME;
        private boolean hasSpecialRequests;
        private String id;
        private boolean manageable;
        private boolean mobileOrderAvailable;
        private boolean modifiable;
        private boolean multiDay;
        private boolean multipleExperiences;
        private boolean multipleParks;
        private boolean overrideTimes;
        private boolean recommendation;
        private String type;

        @SerializedName("asset")
        private p<String> assetId = p.a();
        private p<String> confirmationNumber = p.a();
        private p<String> reservationNumber = p.a();
        private p<String> travelPlanId = p.a();
        private p<PreOrderDTO> preOrder = p.a();
        private p<AddOnsDTO> addOns = p.a();
        private p<String> mealPeriod = p.a();
        private p<String> ownerId = p.a();
        private p<String> entitlementName = p.a();
        private p<Date> startDateTime = p.a();
        private p<Date> endDateTime = p.a();
        private p<String> status = p.a();
        private p<String> kind = p.a();
        private p<String> subType = p.a();
        private p<List<GuestDTO>> guests = p.a();
        private p<List<ItemAssetDTO>> assets = p.a();
        private p<Map<String, LinkDTO>> links = p.a();
        private p<PartyMixDTO> partyMix = p.a();
        private p<OlciEligibilityDTO> olciEligibility = p.a();
        private p<List<AccommodationDTO>> accommodations = p.a();
        private p<String> facility = p.a();
        private p<String> description = p.a();
        private p<String> productName = p.a();
        private p<String> reservationType = p.a();
        private p<String> displayStartDate = p.a();
        private p<String> displayStartTime = p.a();
        private p<String> displayEndDate = p.a();
        private p<String> displayEndTime = p.a();
        private p<String> showStartTime = p.a();
        private p<String> operationalDay = p.a();
        private p<String> slot = p.a();
        private p<List<FeaturesDTO>> features = p.a();

        @SerializedName("prepaid")
        private p<PrepaidDTO> prepaidDTO = p.a();

        @SerializedName("specialRequests")
        private p<List<SpecialRequestDTO>> specialRequestsDTO = p.a();

        @SerializedName(APIConstants.UrlParams.ALLERGIES)
        private p<List<AllergyDTO>> allergiesDTO = p.a();
        private p<BoardingGroupDTO> boardingGroup = p.a();
        private p<Integer> lineWaitTime = p.a();
        private p<String> expectedSummoningTime = p.a();
        private p<Boolean> redeemWithBarcode = p.a();
        private p<Boolean> waterparkAccessEligible = p.a();
        private p<Boolean> experienceEndsBeforeParkClose = p.a();
        private p<Date> showStartDateTime = p.a();
        private p<Date> showEndDateTime = p.a();

        public p<List<AccommodationDTO>> getAccommodations() {
            return this.accommodations;
        }

        public p<AddOnsDTO> getAddOnsDTO() {
            return this.addOns;
        }

        public p<List<AllergyDTO>> getAllergiesDTO() {
            return this.allergiesDTO;
        }

        public p<String> getAssetId() {
            return this.assetId;
        }

        public p<List<ItemAssetDTO>> getAssets() {
            return this.assets;
        }

        public p<BoardingGroupDTO> getBoardingGroup() {
            return this.boardingGroup;
        }

        public p<String> getConfirmationNumber() {
            return this.confirmationNumber;
        }

        public p<String> getDescription() {
            return this.description;
        }

        public p<String> getDisplayEndDate() {
            return this.displayEndDate;
        }

        public p<String> getDisplayEndTime() {
            return this.displayEndTime;
        }

        public p<String> getDisplayStartDate() {
            return this.displayStartDate;
        }

        public p<String> getDisplayStartTime() {
            return this.displayStartTime;
        }

        public p<Date> getEndDateTime() {
            return this.endDateTime;
        }

        public p<String> getEntitlementName() {
            return this.entitlementName;
        }

        public p<String> getExpectedSummoningTime() {
            return this.expectedSummoningTime;
        }

        public p<Boolean> getExperienceEndsBeforeParkClose() {
            return this.experienceEndsBeforeParkClose;
        }

        public p<String> getFacility() {
            return this.facility;
        }

        public p<List<FeaturesDTO>> getFeatures() {
            return this.features;
        }

        public p<List<GuestDTO>> getGuests() {
            return this.guests;
        }

        public boolean getHasAllergies() {
            return this.hasAllergies;
        }

        public boolean getHasSpecialRequests() {
            return this.hasSpecialRequests;
        }

        public String getId() {
            return this.id;
        }

        public p<String> getKind() {
            return this.kind;
        }

        public p<Integer> getLineWaitTime() {
            return this.lineWaitTime;
        }

        public p<Map<String, LinkDTO>> getLinks() {
            return this.links;
        }

        public p<String> getMealPeriod() {
            return this.mealPeriod;
        }

        public p<OlciEligibilityDTO> getOlciEligibility() {
            return this.olciEligibility;
        }

        public p<String> getOperationalDay() {
            return this.operationalDay;
        }

        public p<String> getOwnerId() {
            return this.ownerId;
        }

        public p<PartyMixDTO> getPartyMixDTO() {
            return this.partyMix;
        }

        public p<PreOrderDTO> getPreOrderDTO() {
            return this.preOrder;
        }

        public p<PrepaidDTO> getPrepaidDTO() {
            return this.prepaidDTO;
        }

        public p<String> getProductName() {
            return this.productName;
        }

        public p<Boolean> getRedeemWithBarcode() {
            return this.redeemWithBarcode;
        }

        public p<String> getReservationNumber() {
            return this.reservationNumber;
        }

        public p<String> getReservationType() {
            return this.reservationType;
        }

        public p<Date> getShowEndDateTime() {
            return this.showEndDateTime;
        }

        public p<Date> getShowStartDateTime() {
            return this.showStartDateTime;
        }

        public p<String> getShowStartTime() {
            return this.showStartTime;
        }

        public p<String> getSlot() {
            return this.slot;
        }

        public p<List<SpecialRequestDTO>> getSpecialRequestsDTO() {
            return this.specialRequestsDTO;
        }

        public p<Date> getStartDateTime() {
            return this.startDateTime;
        }

        public p<String> getStatus() {
            return this.status;
        }

        public p<String> getSubType() {
            return this.subType;
        }

        public p<String> getTravelPlanId() {
            return this.travelPlanId;
        }

        public String getType() {
            return this.type;
        }

        public p<Boolean> getWaterparkAccessEligible() {
            return this.waterparkAccessEligible;
        }

        public boolean hasDME() {
            return this.hasDME;
        }

        public boolean hasMultiDay() {
            return this.multiDay;
        }

        public boolean hasMultipleExperiences() {
            return this.multipleExperiences;
        }

        public boolean hasMultipleParks() {
            return this.multipleParks;
        }

        public boolean hasOverrideTimes() {
            return this.overrideTimes;
        }

        public boolean isAllDay() {
            return this.allDay;
        }

        public boolean isBalanceDue() {
            return this.balanceDue;
        }

        public boolean isBatched() {
            return this.batched;
        }

        public boolean isCancellable() {
            return this.cancellable;
        }

        public boolean isCreditCardGuaranteed() {
            return this.creditCardGuaranteed;
        }

        public boolean isExternalConfirmationNumber() {
            return this.externalConfirmationNumber;
        }

        public boolean isManageable() {
            return this.manageable;
        }

        public boolean isMobileOrderAvailable() {
            return this.mobileOrderAvailable;
        }

        public boolean isModifiable() {
            return this.modifiable;
        }

        public boolean isRecommendation() {
            return this.recommendation;
        }
    }

    public static class MediaDTO {
        private p<SingleMediaDTO> small = p.a();
        private p<SingleMediaDTO> large = p.a();

        public p<SingleMediaDTO> getLarge() {
            return this.large;
        }

        public p<SingleMediaDTO> getSmall() {
            return this.small;
        }
    }

    public static class PreOrderDTO {
        private p<Boolean> eligible = p.a();

        public p<Boolean> isEligible() {
            return this.eligible;
        }
    }

    public static final class PrepaidDTO {
        private p<String> currency = p.a();
        private p<Float> subTotal = p.a();
        private p<Float> tax = p.a();
        private p<Float> gratuity = p.a();
        private p<Float> total = p.a();
        private p<List<DineInnerItemDTO>> items = p.a();

        public p<String> getCurrency() {
            return this.currency;
        }

        public p<Float> getGratuity() {
            return this.gratuity;
        }

        public p<List<DineInnerItemDTO>> getItems() {
            return this.items;
        }

        public p<Float> getSubTotal() {
            return this.subTotal;
        }

        public p<Float> getTax() {
            return this.tax;
        }

        public p<Float> getTotal() {
            return this.total;
        }
    }

    public static class SingleMediaDTO {
        private String title;
        private String url;

        public String getTitle() {
            return this.title;
        }

        public String getUrl() {
            return this.url;
        }
    }

    public static final class SpecialRequestDTO {
        private p<String> code = p.a();
        private p<String> name = p.a();
        private p<String> type = p.a();

        public p<String> getCode() {
            return this.code;
        }

        public p<String> getName() {
            return this.name;
        }

        public p<String> getType() {
            return this.type;
        }
    }

    public static final class ValidityDTO {
        private p<String> to = p.a();
        private p<String> from = p.a();

        public p<String> getEndDateTime() {
            return this.to;
        }

        public p<String> getStartDateTime() {
            return this.from;
        }
    }

    public Map<String, AssetDTO> getAssets() {
        return this.assets;
    }

    public String getDestinationId() {
        return this.destinationId;
    }

    public Map<String, FriendDTO> getFriends() {
        return this.friends;
    }

    public List<ItemDTO> getItems() {
        return this.items;
    }

    public String getLoggedInGuestId() {
        return this.loggedInGuestId;
    }

    public Map<String, ProfileDTO> getProfiles() {
        return this.profiles;
    }

    public boolean isOnboardingPartyToday() {
        return this.onboardingPartyToday;
    }
}
