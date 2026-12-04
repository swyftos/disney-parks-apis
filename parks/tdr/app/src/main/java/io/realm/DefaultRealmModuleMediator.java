package io.realm;

import io.realm.annotations.RealmModule;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.apis.form.PremierAccessCheckBeforeRequest;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV8;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationUpdateResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferPreparationResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityConditionResponseV7;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityFilterResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityScheduleResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassUpdateReasonResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.GetEntryRequestOfferHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.HolidayMasterResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.InformationResponseV4;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.MobileOrderAvailableTicketResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.MobileOrderGetOrderResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.OnlineCheckinGroupRegistrationResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.OnlineCheckinGroupResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ParkConditionResponseV3;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupInvitationResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupListResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAtmResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoCvsResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetKeyResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetPhotosResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoMasterResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoNewImageResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutAuthorizeResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoYamatoResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassBookOfferResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassCancelEntitlementResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassSelectionTimeResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.RecommendFoodsResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.RegisterDeviceResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionBookOfferResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionCancelEntitlementResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionSelectionTimeResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SpotlightResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassAvailableFacilityResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassBookResponseV3;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassOfferResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassSelectionTimeResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.TicketGroupResponseV3;
import jp.tokyodisneyresort.portalapp.domain.data.Accessibility;
import jp.tokyodisneyresort.portalapp.domain.data.Actor;
import jp.tokyodisneyresort.portalapp.domain.data.Announcement;
import jp.tokyodisneyresort.portalapp.domain.data.Area;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionEffect;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionType;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.AvailablePark;
import jp.tokyodisneyresort.portalapp.domain.data.Avatar;
import jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2;
import jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2;
import jp.tokyodisneyresort.portalapp.domain.data.CharacterSpecify;
import jp.tokyodisneyresort.portalapp.domain.data.ChildDetail;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentEffect;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingHour;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentType;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferFastPass;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferOption;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestTicketStatusInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EventProgram;
import jp.tokyodisneyresort.portalapp.domain.data.EventProgramType;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityFilter;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityScheduleAnnotaion;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassReSelectionFacility;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableGroup;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingSchedule;
import jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoom;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRoute;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRouteStep;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomOption;
import jp.tokyodisneyresort.portalapp.domain.data.HotelSpot;
import jp.tokyodisneyresort.portalapp.domain.data.InformationV4;
import jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterByCategory;
import jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterV4;
import jp.tokyodisneyresort.portalapp.domain.data.MeetingPlace;
import jp.tokyodisneyresort.portalapp.domain.data.MobileOrderAvailableInfo;
import jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo;
import jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation;
import jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelRoom;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignMember;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinNotice;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver;
import jp.tokyodisneyresort.portalapp.domain.data.ParkAreaCoordinateV2;
import jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar;
import jp.tokyodisneyresort.portalapp.domain.data.ParkOutArea;
import jp.tokyodisneyresort.portalapp.domain.data.ParkScheduleV2;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoCareerCharSet;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoFacility;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryShippingAddress;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderItem;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentResult;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPrice;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoProduct;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterByCategoryV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessOfferOption;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassCancelEntitlement;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMaster;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterByCategory;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassOffer;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPrice;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceInfo;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceRange;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsSalesFacility;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantCategory;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantOption;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantPrice;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantType;
import jp.tokyodisneyresort.portalapp.domain.data.Restriction;
import jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionOffer;
import jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.SeatImage;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpotType;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.domain.data.ShopCategory;
import jp.tokyodisneyresort.portalapp.domain.data.ShopConditionOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.ShopProduct;
import jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.ShowRestaurantReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.SpecifiedUseDate;
import jp.tokyodisneyresort.portalapp.domain.data.Spotlight;
import jp.tokyodisneyresort.portalapp.domain.data.SpotlightBanner;
import jp.tokyodisneyresort.portalapp.domain.data.SpotlightButton;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassAvailableSlot;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCancelEntitlement;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassHourlyAvailability;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMaster;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.Station;
import jp.tokyodisneyresort.portalapp.domain.data.Suspension;
import jp.tokyodisneyresort.portalapp.domain.data.SuspensionAnnotaion;
import jp.tokyodisneyresort.portalapp.domain.data.Tag;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketSaleCondition;
import jp.tokyodisneyresort.portalapp.domain.data.TicketStatus;
import jp.tokyodisneyresort.portalapp.domain.data.TicketUsedStatusResponseV3;
import jp.tokyodisneyresort.portalapp.domain.data.TimeDivision;
import jp.tokyodisneyresort.portalapp.domain.data.UpdateTicketGroupUseDate;
import jp.tokyodisneyresort.portalapp.domain.data.Url;
import jp.tokyodisneyresort.portalapp.domain.data.Venue;
import jp.tokyodisneyresort.portalapp.domain.data.ViewingLocation;
import jp.tokyodisneyresort.portalapp.domain.realm.AuthRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.AvatarImageRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.ETagRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.LastModifiedRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.LatestLatLng;
import jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo;
import jp.tokyodisneyresort.portalapp.domain.realm.PushNotificationNewsRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmDouble;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmInt;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmLong;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@RealmModule
class DefaultRealmModuleMediator extends io.realm.internal.p {
    private static final Set<Class<? extends Z>> a;

    static {
        HashSet hashSet = new HashSet(236);
        hashSet.add(RealmString.class);
        hashSet.add(RealmLong.class);
        hashSet.add(RealmInt.class);
        hashSet.add(RealmDouble.class);
        hashSet.add(UserInfoRealmObject.class);
        hashSet.add(SmartKeyRealmObject.class);
        hashSet.add(RadioNodeTokenRealmObject.class);
        hashSet.add(PushNotificationNewsRealmObject.class);
        hashSet.add(OnlineCheckInNoticeInfo.class);
        hashSet.add(NewsRealmObject.class);
        hashSet.add(LatestLatLng.class);
        hashSet.add(LastModifiedRealmObject.class);
        hashSet.add(ETagRealmObject.class);
        hashSet.add(AvatarImageRealmObject.class);
        hashSet.add(AuthRealmObject.class);
        hashSet.add(ViewingLocation.class);
        hashSet.add(Venue.class);
        hashSet.add(Url.class);
        hashSet.add(UpdateTicketGroupUseDate.class);
        hashSet.add(TimeDivision.class);
        hashSet.add(TicketUsedStatusResponseV3.class);
        hashSet.add(TicketStatus.class);
        hashSet.add(TicketSaleCondition.class);
        hashSet.add(TicketReservationV2.class);
        hashSet.add(TicketInfoV7.class);
        hashSet.add(TicketGroupV3.class);
        hashSet.add(TicketGroupTicketV3.class);
        hashSet.add(Tag.class);
        hashSet.add(SuspensionAnnotaion.class);
        hashSet.add(Suspension.class);
        hashSet.add(Station.class);
        hashSet.add(StandbyPassSelectionTime.class);
        hashSet.add(StandbyPassMaster.class);
        hashSet.add(StandbyPassHourlyAvailability.class);
        hashSet.add(StandbyPassCategory.class);
        hashSet.add(StandbyPassCancelEntitlement.class);
        hashSet.add(StandbyPassAvailableSlot.class);
        hashSet.add(StandbyPassAvailableFacility.class);
        hashSet.add(SpotlightButton.class);
        hashSet.add(SpotlightBanner.class);
        hashSet.add(Spotlight.class);
        hashSet.add(SpecifiedUseDate.class);
        hashSet.add(SnapPhotoOperatingV5.class);
        hashSet.add(SnapPhotoConditionV5.class);
        hashSet.add(SnapPhoto.class);
        hashSet.add(ShowRestaurantReservationV2.class);
        hashSet.add(ShowReservationV2.class);
        hashSet.add(ShopProduct.class);
        hashSet.add(ShopConditionV5.class);
        hashSet.add(ShopConditionOperatingV5.class);
        hashSet.add(ShopCategory.class);
        hashSet.add(Shop.class);
        hashSet.add(ServiceSpotType.class);
        hashSet.add(ServiceSpot.class);
        hashSet.add(SeatImage.class);
        hashSet.add(SbpAttractionSelectionTime.class);
        hashSet.add(SbpAttractionOffer.class);
        hashSet.add(Restriction.class);
        hashSet.add(RestaurantType.class);
        hashSet.add(RestaurantReservationV2.class);
        hashSet.add(RestaurantPrice.class);
        hashSet.add(RestaurantOption.class);
        hashSet.add(RestaurantOperatingV5.class);
        hashSet.add(RestaurantConditionV5.class);
        hashSet.add(RestaurantCategory.class);
        hashSet.add(Restaurant.class);
        hashSet.add(RecommendFoodsSalesFacility.class);
        hashSet.add(RecommendFoodsPriceRange.class);
        hashSet.add(RecommendFoodsPriceInfo.class);
        hashSet.add(RecommendFoodsPrice.class);
        hashSet.add(RecommendFoodsInfo.class);
        hashSet.add(ProgramReservationV2.class);
        hashSet.add(PriorityPassSelectionTime.class);
        hashSet.add(PriorityPassOffer.class);
        hashSet.add(PriorityPassMasterByCategory.class);
        hashSet.add(PriorityPassMaster.class);
        hashSet.add(PriorityPassCancelEntitlement.class);
        hashSet.add(PremierAccessSelectionTime.class);
        hashSet.add(PremierAccessOfferOption.class);
        hashSet.add(PremierAccessMasterV3.class);
        hashSet.add(PremierAccessMasterByCategoryV2.class);
        hashSet.add(PremierAccessEntitlementV2.class);
        hashSet.add(PremierAccessContentV3.class);
        hashSet.add(PremierAccessAvailableFacility.class);
        hashSet.add(PhotoShippingAddress.class);
        hashSet.add(PhotoProduct.class);
        hashSet.add(PhotoPrice.class);
        hashSet.add(PhotoPaymentResult.class);
        hashSet.add(PhotoPaymentConvenienceStore.class);
        hashSet.add(PhotoOrderItem.class);
        hashSet.add(PhotoOrderHistory.class);
        hashSet.add(PhotoImageV2.class);
        hashSet.add(PhotoHistoryShippingAddress.class);
        hashSet.add(PhotoHistoryBillingAddress.class);
        hashSet.add(PhotoFacility.class);
        hashSet.add(PhotoDeliveryTimeBand.class);
        hashSet.add(PhotoCareerCharSet.class);
        hashSet.add(PhotoBillingAddress.class);
        hashSet.add(PartyGroupMember.class);
        hashSet.add(PartyGroup.class);
        hashSet.add(ParkScheduleV2.class);
        hashSet.add(ParkOutArea.class);
        hashSet.add(ParkOperationCalendar.class);
        hashSet.add(ParkAreaCoordinateV2.class);
        hashSet.add(OnlineCheckinReserver.class);
        hashSet.add(OnlineCheckinNotice.class);
        hashSet.add(OnlineCheckinGuide.class);
        hashSet.add(OnlineCheckinGroup.class);
        hashSet.add(OnlineCheckinAssignedMember.class);
        hashSet.add(OnlineCheckinAssignMember.class);
        hashSet.add(NehopsHotelRoom.class);
        hashSet.add(NehopsHotelReservation.class);
        hashSet.add(MobileOrderOrderInfo.class);
        hashSet.add(MobileOrderAvailableInfo.class);
        hashSet.add(MeetingPlace.class);
        hashSet.add(MeasureMasterV4.class);
        hashSet.add(MeasureMasterByCategory.class);
        hashSet.add(InformationV4.class);
        hashSet.add(HotelSpot.class);
        hashSet.add(HotelRoomOption.class);
        hashSet.add(HotelRoomGuideRouteStep.class);
        hashSet.add(HotelRoomGuideRoute.class);
        hashSet.add(HotelRoom.class);
        hashSet.add(HotelReservationV2.class);
        hashSet.add(GuideTourReservationV2.class);
        hashSet.add(GreetingSchedule.class);
        hashSet.add(GreetingReservationV2.class);
        hashSet.add(GreetingOperatingV5.class);
        hashSet.add(GreetingOperatingHour.class);
        hashSet.add(GreetingConditionV5.class);
        hashSet.add(Greeting.class);
        hashSet.add(FutureMultiAssignedMember.class);
        hashSet.add(FutureMultiAssignableMember.class);
        hashSet.add(FutureMultiAssignableGroup.class);
        hashSet.add(FutureMultiAssignUser.class);
        hashSet.add(FastPassStandardV2.class);
        hashSet.add(FastPassStandardEntitlementV2.class);
        hashSet.add(FastPassReSelectionFacility.class);
        hashSet.add(FastPassNonStandardV3.class);
        hashSet.add(FastPassNonStandardEntitlementV3.class);
        hashSet.add(FastPassNonStandardAvailableFacility.class);
        hashSet.add(FastPassAvailableFacility.class);
        hashSet.add(FacilityScheduleAnnotaion.class);
        hashSet.add(FacilityFilterGroup.class);
        hashSet.add(FacilityFilter.class);
        hashSet.add(EventProgramType.class);
        hashSet.add(EventProgram.class);
        hashSet.add(EntryRequestTicketStatusInfo.class);
        hashSet.add(EntryRequestSeatTypeInfo.class);
        hashSet.add(EntryRequestOfferOption.class);
        hashSet.add(EntryRequestOfferHistoryV2.class);
        hashSet.add(EntryRequestOfferHistoryTicketInfo.class);
        hashSet.add(EntryRequestOfferFastPass.class);
        hashSet.add(EntryRequestMasterV2.class);
        hashSet.add(EntryRequestFacilityV2.class);
        hashSet.add(EntryRequestFacilityStage.class);
        hashSet.add(EntryRequestFacilityMaster.class);
        hashSet.add(EntryRequestAreaInfo.class);
        hashSet.add(EntertainmentType.class);
        hashSet.add(EntertainmentSchedule.class);
        hashSet.add(EntertainmentOperatingV7.class);
        hashSet.add(EntertainmentOperatingHour.class);
        hashSet.add(EntertainmentEffect.class);
        hashSet.add(EntertainmentConditionV7.class);
        hashSet.add(Entertainment.class);
        hashSet.add(ChildDetail.class);
        hashSet.add(CharacterSpecify.class);
        hashSet.add(CameramanOperatingV2.class);
        hashSet.add(CameramanConditionV2.class);
        hashSet.add(BbqReservationV2.class);
        hashSet.add(Avatar.class);
        hashSet.add(AvailablePark.class);
        hashSet.add(AttractionV2.class);
        hashSet.add(AttractionType.class);
        hashSet.add(AttractionEffect.class);
        hashSet.add(AttractionConditionV7.class);
        hashSet.add(AttractionConditionOperatingV5.class);
        hashSet.add(Area.class);
        hashSet.add(Announcement.class);
        hashSet.add(Actor.class);
        hashSet.add(Accessibility.class);
        hashSet.add(TicketGroupResponseV3.class);
        hashSet.add(StandbyPassSelectionTimeResponse.class);
        hashSet.add(StandbyPassOfferResponse.class);
        hashSet.add(StandbyPassBookResponseV3.class);
        hashSet.add(StandbyPassAvailableFacilityResponse.class);
        hashSet.add(SpotlightResponse.class);
        hashSet.add(SbpAttractionSelectionTimeResponse.class);
        hashSet.add(SbpAttractionOffersResponse.class);
        hashSet.add(SbpAttractionCancelEntitlementResponse.class);
        hashSet.add(SbpAttractionBookOfferResponse.class);
        hashSet.add(ReservationHistoriesResponseV2.class);
        hashSet.add(RegisterDeviceResponse.class);
        hashSet.add(RecommendFoodsResponse.class);
        hashSet.add(PriorityPassSelectionTimeResponse.class);
        hashSet.add(PriorityPassOffersResponse.class);
        hashSet.add(PriorityPassCancelEntitlementResponse.class);
        hashSet.add(PriorityPassBookOfferResponseV2.class);
        hashSet.add(PhotoYamatoResponse.class);
        hashSet.add(PhotoOrderResponse.class);
        hashSet.add(PhotoOrderRegistResponse.class);
        hashSet.add(PhotoOrderCheckoutResponse.class);
        hashSet.add(PhotoOrderCheckoutAuthorizeResponse.class);
        hashSet.add(PhotoOrderAuthorizeResponse.class);
        hashSet.add(PhotoNewImageResponse.class);
        hashSet.add(PhotoMasterResponse.class);
        hashSet.add(PhotoGetPhotosResponseV2.class);
        hashSet.add(PhotoGetKeyResponse.class);
        hashSet.add(PhotoCvsResponse.class);
        hashSet.add(PhotoAtmResponse.class);
        hashSet.add(PhotoAddressResponse.class);
        hashSet.add(PartyGroupResponse.class);
        hashSet.add(PartyGroupListResponse.class);
        hashSet.add(PartyGroupInvitationResponse.class);
        hashSet.add(ParkConditionResponseV3.class);
        hashSet.add(OnlineCheckinGroupResponse.class);
        hashSet.add(OnlineCheckinGroupRegistrationResponse.class);
        hashSet.add(MobileOrderGetOrderResponse.class);
        hashSet.add(MobileOrderAvailableTicketResponse.class);
        hashSet.add(InformationResponseV4.class);
        hashSet.add(HolidayMasterResponse.class);
        hashSet.add(GetEntryRequestOfferHistoriesResponseV2.class);
        hashSet.add(FutureMultiAssignResponse.class);
        hashSet.add(FastPassUpdateReasonResponse.class);
        hashSet.add(FastPassEntitlementResponseV6.class);
        hashSet.add(FacilitySuspensionResponse.class);
        hashSet.add(FacilityScheduleResponse.class);
        hashSet.add(FacilityFilterResponse.class);
        hashSet.add(FacilityConditionResponseV7.class);
        hashSet.add(FacilitiesResponseV4.class);
        hashSet.add(EntryRequestOfferResponseV2.class);
        hashSet.add(EntryRequestOfferPreparationResponse.class);
        hashSet.add(CreditCardResponse.class);
        hashSet.add(ApplicationUpdateResponse.class);
        hashSet.add(ApplicationGeneralMasterResponseV8.class);
        hashSet.add(PremierAccessCheckBeforeRequest.class);
        a = Collections.unmodifiableSet(hashSet);
    }

    DefaultRealmModuleMediator() {
    }

    @Override // io.realm.internal.p
    public <E extends Z> E c(M m, E e, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        Class<?> superclass = e instanceof io.realm.internal.o ? e.getClass().getSuperclass() : e.getClass();
        if (superclass.equals(RealmString.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), (RealmString) e, z, map, set));
        }
        if (superclass.equals(RealmLong.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmLongRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmLongRealmProxy.a) m.Y().h(RealmLong.class), (RealmLong) e, z, map, set));
        }
        if (superclass.equals(RealmInt.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmIntRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmIntRealmProxy.a) m.Y().h(RealmInt.class), (RealmInt) e, z, map, set));
        }
        if (superclass.equals(RealmDouble.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmDoubleRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmDoubleRealmProxy.a) m.Y().h(RealmDouble.class), (RealmDouble) e, z, map, set));
        }
        if (superclass.equals(UserInfoRealmObject.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_UserInfoRealmObjectRealmProxy.mn(m, (jp_tokyodisneyresort_portalapp_domain_realm_UserInfoRealmObjectRealmProxy.a) m.Y().h(UserInfoRealmObject.class), (UserInfoRealmObject) e, z, map, set));
        }
        if (superclass.equals(SmartKeyRealmObject.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_SmartKeyRealmObjectRealmProxy.Vn(m, (jp_tokyodisneyresort_portalapp_domain_realm_SmartKeyRealmObjectRealmProxy.a) m.Y().h(SmartKeyRealmObject.class), (SmartKeyRealmObject) e, z, map, set));
        }
        if (superclass.equals(RadioNodeTokenRealmObject.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_RadioNodeTokenRealmObjectRealmProxy.gn(m, (jp_tokyodisneyresort_portalapp_domain_realm_RadioNodeTokenRealmObjectRealmProxy.a) m.Y().h(RadioNodeTokenRealmObject.class), (RadioNodeTokenRealmObject) e, z, map, set));
        }
        if (superclass.equals(PushNotificationNewsRealmObject.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_PushNotificationNewsRealmObjectRealmProxy.mn(m, (jp_tokyodisneyresort_portalapp_domain_realm_PushNotificationNewsRealmObjectRealmProxy.a) m.Y().h(PushNotificationNewsRealmObject.class), (PushNotificationNewsRealmObject) e, z, map, set));
        }
        if (superclass.equals(OnlineCheckInNoticeInfo.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy.jn(m, (jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy.a) m.Y().h(OnlineCheckInNoticeInfo.class), (OnlineCheckInNoticeInfo) e, z, map, set));
        }
        if (superclass.equals(NewsRealmObject.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_NewsRealmObjectRealmProxy.sn(m, (jp_tokyodisneyresort_portalapp_domain_realm_NewsRealmObjectRealmProxy.a) m.Y().h(NewsRealmObject.class), (NewsRealmObject) e, z, map, set));
        }
        if (superclass.equals(LatestLatLng.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_LatestLatLngRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_realm_LatestLatLngRealmProxy.a) m.Y().h(LatestLatLng.class), (LatestLatLng) e, z, map, set));
        }
        if (superclass.equals(LastModifiedRealmObject.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_LastModifiedRealmObjectRealmProxy.fn(m, (jp_tokyodisneyresort_portalapp_domain_realm_LastModifiedRealmObjectRealmProxy.a) m.Y().h(LastModifiedRealmObject.class), (LastModifiedRealmObject) e, z, map, set));
        }
        if (superclass.equals(ETagRealmObject.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_ETagRealmObjectRealmProxy.fn(m, (jp_tokyodisneyresort_portalapp_domain_realm_ETagRealmObjectRealmProxy.a) m.Y().h(ETagRealmObject.class), (ETagRealmObject) e, z, map, set));
        }
        if (superclass.equals(AvatarImageRealmObject.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_AvatarImageRealmObjectRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_realm_AvatarImageRealmObjectRealmProxy.a) m.Y().h(AvatarImageRealmObject.class), (AvatarImageRealmObject) e, z, map, set));
        }
        if (superclass.equals(AuthRealmObject.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_AuthRealmObjectRealmProxy.in(m, (jp_tokyodisneyresort_portalapp_domain_realm_AuthRealmObjectRealmProxy.a) m.Y().h(AuthRealmObject.class), (AuthRealmObject) e, z, map, set));
        }
        if (superclass.equals(ViewingLocation.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.an(m, (jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.a) m.Y().h(ViewingLocation.class), (ViewingLocation) e, z, map, set));
        }
        if (superclass.equals(Venue.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy.an(m, (jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy.a) m.Y().h(Venue.class), (Venue) e, z, map, set));
        }
        if (superclass.equals(Url.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_UrlRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_UrlRealmProxy.a) m.Y().h(Url.class), (Url) e, z, map, set));
        }
        if (superclass.equals(UpdateTicketGroupUseDate.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_UpdateTicketGroupUseDateRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_UpdateTicketGroupUseDateRealmProxy.a) m.Y().h(UpdateTicketGroupUseDate.class), (UpdateTicketGroupUseDate) e, z, map, set));
        }
        if (superclass.equals(TimeDivision.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_TimeDivisionRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_data_TimeDivisionRealmProxy.a) m.Y().h(TimeDivision.class), (TimeDivision) e, z, map, set));
        }
        if (superclass.equals(TicketUsedStatusResponseV3.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy.hn(m, (jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy.a) m.Y().h(TicketUsedStatusResponseV3.class), (TicketUsedStatusResponseV3) e, z, map, set));
        }
        if (superclass.equals(TicketStatus.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy.a) m.Y().h(TicketStatus.class), (TicketStatus) e, z, map, set));
        }
        if (superclass.equals(TicketSaleCondition.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy.a) m.Y().h(TicketSaleCondition.class), (TicketSaleCondition) e, z, map, set));
        }
        if (superclass.equals(TicketReservationV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy.on(m, (jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy.a) m.Y().h(TicketReservationV2.class), (TicketReservationV2) e, z, map, set));
        }
        if (superclass.equals(TicketInfoV7.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy.to(m, (jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy.a) m.Y().h(TicketInfoV7.class), (TicketInfoV7) e, z, map, set));
        }
        if (superclass.equals(TicketGroupV3.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy.a) m.Y().h(TicketGroupV3.class), (TicketGroupV3) e, z, map, set));
        }
        if (superclass.equals(TicketGroupTicketV3.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy.fn(m, (jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy.a) m.Y().h(TicketGroupTicketV3.class), (TicketGroupTicketV3) e, z, map, set));
        }
        if (superclass.equals(Tag.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.an(m, (jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.a) m.Y().h(Tag.class), (Tag) e, z, map, set));
        }
        if (superclass.equals(SuspensionAnnotaion.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy.a) m.Y().h(SuspensionAnnotaion.class), (SuspensionAnnotaion) e, z, map, set));
        }
        if (superclass.equals(Suspension.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.a) m.Y().h(Suspension.class), (Suspension) e, z, map, set));
        }
        if (superclass.equals(Station.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy.kn(m, (jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy.a) m.Y().h(Station.class), (Station) e, z, map, set));
        }
        if (superclass.equals(StandbyPassSelectionTime.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy.a) m.Y().h(StandbyPassSelectionTime.class), (StandbyPassSelectionTime) e, z, map, set));
        }
        if (superclass.equals(StandbyPassMaster.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy.a) m.Y().h(StandbyPassMaster.class), (StandbyPassMaster) e, z, map, set));
        }
        if (superclass.equals(StandbyPassHourlyAvailability.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassHourlyAvailabilityRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_StandbyPassHourlyAvailabilityRealmProxy.a) m.Y().h(StandbyPassHourlyAvailability.class), (StandbyPassHourlyAvailability) e, z, map, set));
        }
        if (superclass.equals(StandbyPassCategory.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy.a) m.Y().h(StandbyPassCategory.class), (StandbyPassCategory) e, z, map, set));
        }
        if (superclass.equals(StandbyPassCancelEntitlement.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCancelEntitlementRealmProxy.an(m, (jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCancelEntitlementRealmProxy.a) m.Y().h(StandbyPassCancelEntitlement.class), (StandbyPassCancelEntitlement) e, z, map, set));
        }
        if (superclass.equals(StandbyPassAvailableSlot.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableSlotRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableSlotRealmProxy.a) m.Y().h(StandbyPassAvailableSlot.class), (StandbyPassAvailableSlot) e, z, map, set));
        }
        if (superclass.equals(StandbyPassAvailableFacility.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableFacilityRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableFacilityRealmProxy.a) m.Y().h(StandbyPassAvailableFacility.class), (StandbyPassAvailableFacility) e, z, map, set));
        }
        if (superclass.equals(SpotlightButton.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy.a) m.Y().h(SpotlightButton.class), (SpotlightButton) e, z, map, set));
        }
        if (superclass.equals(SpotlightBanner.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy.a) m.Y().h(SpotlightBanner.class), (SpotlightBanner) e, z, map, set));
        }
        if (superclass.equals(Spotlight.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy.gn(m, (jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy.a) m.Y().h(Spotlight.class), (Spotlight) e, z, map, set));
        }
        if (superclass.equals(SpecifiedUseDate.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy.a) m.Y().h(SpecifiedUseDate.class), (SpecifiedUseDate) e, z, map, set));
        }
        if (superclass.equals(SnapPhotoOperatingV5.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy.gn(m, (jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy.a) m.Y().h(SnapPhotoOperatingV5.class), (SnapPhotoOperatingV5) e, z, map, set));
        }
        if (superclass.equals(SnapPhotoConditionV5.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.in(m, (jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.a) m.Y().h(SnapPhotoConditionV5.class), (SnapPhotoConditionV5) e, z, map, set));
        }
        if (superclass.equals(SnapPhoto.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy.ln(m, (jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy.a) m.Y().h(SnapPhoto.class), (SnapPhoto) e, z, map, set));
        }
        if (superclass.equals(ShowRestaurantReservationV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ShowRestaurantReservationV2RealmProxy.tn(m, (jp_tokyodisneyresort_portalapp_domain_data_ShowRestaurantReservationV2RealmProxy.a) m.Y().h(ShowRestaurantReservationV2.class), (ShowRestaurantReservationV2) e, z, map, set));
        }
        if (superclass.equals(ShowReservationV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy.tn(m, (jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy.a) m.Y().h(ShowReservationV2.class), (ShowReservationV2) e, z, map, set));
        }
        if (superclass.equals(ShopProduct.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.an(m, (jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.a) m.Y().h(ShopProduct.class), (ShopProduct) e, z, map, set));
        }
        if (superclass.equals(ShopConditionV5.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.ln(m, (jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.a) m.Y().h(ShopConditionV5.class), (ShopConditionV5) e, z, map, set));
        }
        if (superclass.equals(ShopConditionOperatingV5.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy.in(m, (jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy.a) m.Y().h(ShopConditionOperatingV5.class), (ShopConditionOperatingV5) e, z, map, set));
        }
        if (superclass.equals(ShopCategory.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.an(m, (jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.a) m.Y().h(ShopCategory.class), (ShopCategory) e, z, map, set));
        }
        if (superclass.equals(Shop.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.sn(m, (jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.a) m.Y().h(Shop.class), (Shop) e, z, map, set));
        }
        if (superclass.equals(ServiceSpotType.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy.a) m.Y().h(ServiceSpotType.class), (ServiceSpotType) e, z, map, set));
        }
        if (superclass.equals(ServiceSpot.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.on(m, (jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.a) m.Y().h(ServiceSpot.class), (ServiceSpot) e, z, map, set));
        }
        if (superclass.equals(SeatImage.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy.a) m.Y().h(SeatImage.class), (SeatImage) e, z, map, set));
        }
        if (superclass.equals(SbpAttractionSelectionTime.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.kn(m, (jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.a) m.Y().h(SbpAttractionSelectionTime.class), (SbpAttractionSelectionTime) e, z, map, set));
        }
        if (superclass.equals(SbpAttractionOffer.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionOfferRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionOfferRealmProxy.a) m.Y().h(SbpAttractionOffer.class), (SbpAttractionOffer) e, z, map, set));
        }
        if (superclass.equals(Restriction.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.a) m.Y().h(Restriction.class), (Restriction) e, z, map, set));
        }
        if (superclass.equals(RestaurantType.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy.a) m.Y().h(RestaurantType.class), (RestaurantType) e, z, map, set));
        }
        if (superclass.equals(RestaurantReservationV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy.sn(m, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy.a) m.Y().h(RestaurantReservationV2.class), (RestaurantReservationV2) e, z, map, set));
        }
        if (superclass.equals(RestaurantPrice.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.a) m.Y().h(RestaurantPrice.class), (RestaurantPrice) e, z, map, set));
        }
        if (superclass.equals(RestaurantOption.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy.an(m, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy.a) m.Y().h(RestaurantOption.class), (RestaurantOption) e, z, map, set));
        }
        if (superclass.equals(RestaurantOperatingV5.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RestaurantOperatingV5RealmProxy.in(m, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantOperatingV5RealmProxy.a) m.Y().h(RestaurantOperatingV5.class), (RestaurantOperatingV5) e, z, map, set));
        }
        if (superclass.equals(RestaurantConditionV5.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.ln(m, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.a) m.Y().h(RestaurantConditionV5.class), (RestaurantConditionV5) e, z, map, set));
        }
        if (superclass.equals(RestaurantCategory.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.a) m.Y().h(RestaurantCategory.class), (RestaurantCategory) e, z, map, set));
        }
        if (superclass.equals(Restaurant.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.wn(m, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.a) m.Y().h(Restaurant.class), (Restaurant) e, z, map, set));
        }
        if (superclass.equals(RecommendFoodsSalesFacility.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy.a) m.Y().h(RecommendFoodsSalesFacility.class), (RecommendFoodsSalesFacility) e, z, map, set));
        }
        if (superclass.equals(RecommendFoodsPriceRange.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy.a) m.Y().h(RecommendFoodsPriceRange.class), (RecommendFoodsPriceRange) e, z, map, set));
        }
        if (superclass.equals(RecommendFoodsPriceInfo.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy.hn(m, (jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy.a) m.Y().h(RecommendFoodsPriceInfo.class), (RecommendFoodsPriceInfo) e, z, map, set));
        }
        if (superclass.equals(RecommendFoodsPrice.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.a) m.Y().h(RecommendFoodsPrice.class), (RecommendFoodsPrice) e, z, map, set));
        }
        if (superclass.equals(RecommendFoodsInfo.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy.in(m, (jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy.a) m.Y().h(RecommendFoodsInfo.class), (RecommendFoodsInfo) e, z, map, set));
        }
        if (superclass.equals(ProgramReservationV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy.nn(m, (jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy.a) m.Y().h(ProgramReservationV2.class), (ProgramReservationV2) e, z, map, set));
        }
        if (superclass.equals(PriorityPassSelectionTime.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.in(m, (jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.a) m.Y().h(PriorityPassSelectionTime.class), (PriorityPassSelectionTime) e, z, map, set));
        }
        if (superclass.equals(PriorityPassOffer.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassOfferRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_PriorityPassOfferRealmProxy.a) m.Y().h(PriorityPassOffer.class), (PriorityPassOffer) e, z, map, set));
        }
        if (superclass.equals(PriorityPassMasterByCategory.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy.a) m.Y().h(PriorityPassMasterByCategory.class), (PriorityPassMasterByCategory) e, z, map, set));
        }
        if (superclass.equals(PriorityPassMaster.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy.a) m.Y().h(PriorityPassMaster.class), (PriorityPassMaster) e, z, map, set));
        }
        if (superclass.equals(PriorityPassCancelEntitlement.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassCancelEntitlementRealmProxy.an(m, (jp_tokyodisneyresort_portalapp_domain_data_PriorityPassCancelEntitlementRealmProxy.a) m.Y().h(PriorityPassCancelEntitlement.class), (PriorityPassCancelEntitlement) e, z, map, set));
        }
        if (superclass.equals(PremierAccessSelectionTime.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy.gn(m, (jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy.a) m.Y().h(PremierAccessSelectionTime.class), (PremierAccessSelectionTime) e, z, map, set));
        }
        if (superclass.equals(PremierAccessOfferOption.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy.a) m.Y().h(PremierAccessOfferOption.class), (PremierAccessOfferOption) e, z, map, set));
        }
        if (superclass.equals(PremierAccessMasterV3.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy.a) m.Y().h(PremierAccessMasterV3.class), (PremierAccessMasterV3) e, z, map, set));
        }
        if (superclass.equals(PremierAccessMasterByCategoryV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy.a) m.Y().h(PremierAccessMasterByCategoryV2.class), (PremierAccessMasterByCategoryV2) e, z, map, set));
        }
        if (superclass.equals(PremierAccessEntitlementV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy.a) m.Y().h(PremierAccessEntitlementV2.class), (PremierAccessEntitlementV2) e, z, map, set));
        }
        if (superclass.equals(PremierAccessContentV3.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy.qn(m, (jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy.a) m.Y().h(PremierAccessContentV3.class), (PremierAccessContentV3) e, z, map, set));
        }
        if (superclass.equals(PremierAccessAvailableFacility.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy.a) m.Y().h(PremierAccessAvailableFacility.class), (PremierAccessAvailableFacility) e, z, map, set));
        }
        if (superclass.equals(PhotoShippingAddress.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoShippingAddressRealmProxy.in(m, (jp_tokyodisneyresort_portalapp_domain_data_PhotoShippingAddressRealmProxy.a) m.Y().h(PhotoShippingAddress.class), (PhotoShippingAddress) e, z, map, set));
        }
        if (superclass.equals(PhotoProduct.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy.a) m.Y().h(PhotoProduct.class), (PhotoProduct) e, z, map, set));
        }
        if (superclass.equals(PhotoPrice.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy.a) m.Y().h(PhotoPrice.class), (PhotoPrice) e, z, map, set));
        }
        if (superclass.equals(PhotoPaymentResult.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy.a) m.Y().h(PhotoPaymentResult.class), (PhotoPaymentResult) e, z, map, set));
        }
        if (superclass.equals(PhotoPaymentConvenienceStore.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy.a) m.Y().h(PhotoPaymentConvenienceStore.class), (PhotoPaymentConvenienceStore) e, z, map, set));
        }
        if (superclass.equals(PhotoOrderItem.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy.a) m.Y().h(PhotoOrderItem.class), (PhotoOrderItem) e, z, map, set));
        }
        if (superclass.equals(PhotoOrderHistory.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy.qn(m, (jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy.a) m.Y().h(PhotoOrderHistory.class), (PhotoOrderHistory) e, z, map, set));
        }
        if (superclass.equals(PhotoImageV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy.tn(m, (jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy.a) m.Y().h(PhotoImageV2.class), (PhotoImageV2) e, z, map, set));
        }
        if (superclass.equals(PhotoHistoryShippingAddress.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy.in(m, (jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy.a) m.Y().h(PhotoHistoryShippingAddress.class), (PhotoHistoryShippingAddress) e, z, map, set));
        }
        if (superclass.equals(PhotoHistoryBillingAddress.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy.jn(m, (jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy.a) m.Y().h(PhotoHistoryBillingAddress.class), (PhotoHistoryBillingAddress) e, z, map, set));
        }
        if (superclass.equals(PhotoFacility.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy.a) m.Y().h(PhotoFacility.class), (PhotoFacility) e, z, map, set));
        }
        if (superclass.equals(PhotoDeliveryTimeBand.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy.a) m.Y().h(PhotoDeliveryTimeBand.class), (PhotoDeliveryTimeBand) e, z, map, set));
        }
        if (superclass.equals(PhotoCareerCharSet.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy.a) m.Y().h(PhotoCareerCharSet.class), (PhotoCareerCharSet) e, z, map, set));
        }
        if (superclass.equals(PhotoBillingAddress.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoBillingAddressRealmProxy.jn(m, (jp_tokyodisneyresort_portalapp_domain_data_PhotoBillingAddressRealmProxy.a) m.Y().h(PhotoBillingAddress.class), (PhotoBillingAddress) e, z, map, set));
        }
        if (superclass.equals(PartyGroupMember.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy.jn(m, (jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy.a) m.Y().h(PartyGroupMember.class), (PartyGroupMember) e, z, map, set));
        }
        if (superclass.equals(PartyGroup.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.a) m.Y().h(PartyGroup.class), (PartyGroup) e, z, map, set));
        }
        if (superclass.equals(ParkScheduleV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy.a) m.Y().h(ParkScheduleV2.class), (ParkScheduleV2) e, z, map, set));
        }
        if (superclass.equals(ParkOutArea.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.a) m.Y().h(ParkOutArea.class), (ParkOutArea) e, z, map, set));
        }
        if (superclass.equals(ParkOperationCalendar.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ParkOperationCalendarRealmProxy.jn(m, (jp_tokyodisneyresort_portalapp_domain_data_ParkOperationCalendarRealmProxy.a) m.Y().h(ParkOperationCalendar.class), (ParkOperationCalendar) e, z, map, set));
        }
        if (superclass.equals(ParkAreaCoordinateV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ParkAreaCoordinateV2RealmProxy.fn(m, (jp_tokyodisneyresort_portalapp_domain_data_ParkAreaCoordinateV2RealmProxy.a) m.Y().h(ParkAreaCoordinateV2.class), (ParkAreaCoordinateV2) e, z, map, set));
        }
        if (superclass.equals(OnlineCheckinReserver.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy.gn(m, (jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy.a) m.Y().h(OnlineCheckinReserver.class), (OnlineCheckinReserver) e, z, map, set));
        }
        if (superclass.equals(OnlineCheckinNotice.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinNoticeRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinNoticeRealmProxy.a) m.Y().h(OnlineCheckinNotice.class), (OnlineCheckinNotice) e, z, map, set));
        }
        if (superclass.equals(OnlineCheckinGuide.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy.gn(m, (jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy.a) m.Y().h(OnlineCheckinGuide.class), (OnlineCheckinGuide) e, z, map, set));
        }
        if (superclass.equals(OnlineCheckinGroup.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy.fn(m, (jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy.a) m.Y().h(OnlineCheckinGroup.class), (OnlineCheckinGroup) e, z, map, set));
        }
        if (superclass.equals(OnlineCheckinAssignedMember.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.in(m, (jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.a) m.Y().h(OnlineCheckinAssignedMember.class), (OnlineCheckinAssignedMember) e, z, map, set));
        }
        if (superclass.equals(OnlineCheckinAssignMember.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignMemberRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignMemberRealmProxy.a) m.Y().h(OnlineCheckinAssignMember.class), (OnlineCheckinAssignMember) e, z, map, set));
        }
        if (superclass.equals(NehopsHotelRoom.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy.a) m.Y().h(NehopsHotelRoom.class), (NehopsHotelRoom) e, z, map, set));
        }
        if (superclass.equals(NehopsHotelReservation.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy.pn(m, (jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy.a) m.Y().h(NehopsHotelReservation.class), (NehopsHotelReservation) e, z, map, set));
        }
        if (superclass.equals(MobileOrderOrderInfo.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy.a) m.Y().h(MobileOrderOrderInfo.class), (MobileOrderOrderInfo) e, z, map, set));
        }
        if (superclass.equals(MobileOrderAvailableInfo.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy.fn(m, (jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy.a) m.Y().h(MobileOrderAvailableInfo.class), (MobileOrderAvailableInfo) e, z, map, set));
        }
        if (superclass.equals(MeetingPlace.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy.an(m, (jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy.a) m.Y().h(MeetingPlace.class), (MeetingPlace) e, z, map, set));
        }
        if (superclass.equals(MeasureMasterV4.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy.a) m.Y().h(MeasureMasterV4.class), (MeasureMasterV4) e, z, map, set));
        }
        if (superclass.equals(MeasureMasterByCategory.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy.a) m.Y().h(MeasureMasterByCategory.class), (MeasureMasterByCategory) e, z, map, set));
        }
        if (superclass.equals(InformationV4.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy.a) m.Y().h(InformationV4.class), (InformationV4) e, z, map, set));
        }
        if (superclass.equals(HotelSpot.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.kn(m, (jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.a) m.Y().h(HotelSpot.class), (HotelSpot) e, z, map, set));
        }
        if (superclass.equals(HotelRoomOption.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy.an(m, (jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy.a) m.Y().h(HotelRoomOption.class), (HotelRoomOption) e, z, map, set));
        }
        if (superclass.equals(HotelRoomGuideRouteStep.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy.hn(m, (jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy.a) m.Y().h(HotelRoomGuideRouteStep.class), (HotelRoomGuideRouteStep) e, z, map, set));
        }
        if (superclass.equals(HotelRoomGuideRoute.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy.a) m.Y().h(HotelRoomGuideRoute.class), (HotelRoomGuideRoute) e, z, map, set));
        }
        if (superclass.equals(HotelRoom.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy.a) m.Y().h(HotelRoom.class), (HotelRoom) e, z, map, set));
        }
        if (superclass.equals(HotelReservationV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy.sn(m, (jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy.a) m.Y().h(HotelReservationV2.class), (HotelReservationV2) e, z, map, set));
        }
        if (superclass.equals(GuideTourReservationV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy.pn(m, (jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy.a) m.Y().h(GuideTourReservationV2.class), (GuideTourReservationV2) e, z, map, set));
        }
        if (superclass.equals(GreetingSchedule.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.a) m.Y().h(GreetingSchedule.class), (GreetingSchedule) e, z, map, set));
        }
        if (superclass.equals(GreetingReservationV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_GreetingReservationV2RealmProxy.qn(m, (jp_tokyodisneyresort_portalapp_domain_data_GreetingReservationV2RealmProxy.a) m.Y().h(GreetingReservationV2.class), (GreetingReservationV2) e, z, map, set));
        }
        if (superclass.equals(GreetingOperatingV5.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy.in(m, (jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy.a) m.Y().h(GreetingOperatingV5.class), (GreetingOperatingV5) e, z, map, set));
        }
        if (superclass.equals(GreetingOperatingHour.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.fn(m, (jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.a) m.Y().h(GreetingOperatingHour.class), (GreetingOperatingHour) e, z, map, set));
        }
        if (superclass.equals(GreetingConditionV5.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.kn(m, (jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.a) m.Y().h(GreetingConditionV5.class), (GreetingConditionV5) e, z, map, set));
        }
        if (superclass.equals(Greeting.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy.on(m, (jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy.a) m.Y().h(Greeting.class), (Greeting) e, z, map, set));
        }
        if (superclass.equals(FutureMultiAssignedMember.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy.gn(m, (jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy.a) m.Y().h(FutureMultiAssignedMember.class), (FutureMultiAssignedMember) e, z, map, set));
        }
        if (superclass.equals(FutureMultiAssignableMember.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy.hn(m, (jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy.a) m.Y().h(FutureMultiAssignableMember.class), (FutureMultiAssignableMember) e, z, map, set));
        }
        if (superclass.equals(FutureMultiAssignableGroup.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy.a) m.Y().h(FutureMultiAssignableGroup.class), (FutureMultiAssignableGroup) e, z, map, set));
        }
        if (superclass.equals(FutureMultiAssignUser.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy.gn(m, (jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy.a) m.Y().h(FutureMultiAssignUser.class), (FutureMultiAssignUser) e, z, map, set));
        }
        if (superclass.equals(FastPassStandardV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.hn(m, (jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.a) m.Y().h(FastPassStandardV2.class), (FastPassStandardV2) e, z, map, set));
        }
        if (superclass.equals(FastPassStandardEntitlementV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy.a) m.Y().h(FastPassStandardEntitlementV2.class), (FastPassStandardEntitlementV2) e, z, map, set));
        }
        if (superclass.equals(FastPassReSelectionFacility.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FastPassReSelectionFacilityRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_data_FastPassReSelectionFacilityRealmProxy.a) m.Y().h(FastPassReSelectionFacility.class), (FastPassReSelectionFacility) e, z, map, set));
        }
        if (superclass.equals(FastPassNonStandardV3.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.mn(m, (jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.a) m.Y().h(FastPassNonStandardV3.class), (FastPassNonStandardV3) e, z, map, set));
        }
        if (superclass.equals(FastPassNonStandardEntitlementV3.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy.in(m, (jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy.a) m.Y().h(FastPassNonStandardEntitlementV3.class), (FastPassNonStandardEntitlementV3) e, z, map, set));
        }
        if (superclass.equals(FastPassNonStandardAvailableFacility.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy.a) m.Y().h(FastPassNonStandardAvailableFacility.class), (FastPassNonStandardAvailableFacility) e, z, map, set));
        }
        if (superclass.equals(FastPassAvailableFacility.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy.a) m.Y().h(FastPassAvailableFacility.class), (FastPassAvailableFacility) e, z, map, set));
        }
        if (superclass.equals(FacilityScheduleAnnotaion.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.a) m.Y().h(FacilityScheduleAnnotaion.class), (FacilityScheduleAnnotaion) e, z, map, set));
        }
        if (superclass.equals(FacilityFilterGroup.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy.fn(m, (jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy.a) m.Y().h(FacilityFilterGroup.class), (FacilityFilterGroup) e, z, map, set));
        }
        if (superclass.equals(FacilityFilter.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy.gn(m, (jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy.a) m.Y().h(FacilityFilter.class), (FacilityFilter) e, z, map, set));
        }
        if (superclass.equals(EventProgramType.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy.a) m.Y().h(EventProgramType.class), (EventProgramType) e, z, map, set));
        }
        if (superclass.equals(EventProgram.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.a) m.Y().h(EventProgram.class), (EventProgram) e, z, map, set));
        }
        if (superclass.equals(EntryRequestTicketStatusInfo.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestTicketStatusInfoRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_EntryRequestTicketStatusInfoRealmProxy.a) m.Y().h(EntryRequestTicketStatusInfo.class), (EntryRequestTicketStatusInfo) e, z, map, set));
        }
        if (superclass.equals(EntryRequestSeatTypeInfo.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy.hn(m, (jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy.a) m.Y().h(EntryRequestSeatTypeInfo.class), (EntryRequestSeatTypeInfo) e, z, map, set));
        }
        if (superclass.equals(EntryRequestOfferOption.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy.a) m.Y().h(EntryRequestOfferOption.class), (EntryRequestOfferOption) e, z, map, set));
        }
        if (superclass.equals(EntryRequestOfferHistoryV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy.Qn(m, (jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy.a) m.Y().h(EntryRequestOfferHistoryV2.class), (EntryRequestOfferHistoryV2) e, z, map, set));
        }
        if (superclass.equals(EntryRequestOfferHistoryTicketInfo.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy.a) m.Y().h(EntryRequestOfferHistoryTicketInfo.class), (EntryRequestOfferHistoryTicketInfo) e, z, map, set));
        }
        if (superclass.equals(EntryRequestOfferFastPass.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy.a) m.Y().h(EntryRequestOfferFastPass.class), (EntryRequestOfferFastPass) e, z, map, set));
        }
        if (superclass.equals(EntryRequestMasterV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy.a) m.Y().h(EntryRequestMasterV2.class), (EntryRequestMasterV2) e, z, map, set));
        }
        if (superclass.equals(EntryRequestFacilityV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityV2RealmProxy.tn(m, (jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityV2RealmProxy.a) m.Y().h(EntryRequestFacilityV2.class), (EntryRequestFacilityV2) e, z, map, set));
        }
        if (superclass.equals(EntryRequestFacilityStage.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy.ln(m, (jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy.a) m.Y().h(EntryRequestFacilityStage.class), (EntryRequestFacilityStage) e, z, map, set));
        }
        if (superclass.equals(EntryRequestFacilityMaster.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy.En(m, (jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy.a) m.Y().h(EntryRequestFacilityMaster.class), (EntryRequestFacilityMaster) e, z, map, set));
        }
        if (superclass.equals(EntryRequestAreaInfo.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy.a) m.Y().h(EntryRequestAreaInfo.class), (EntryRequestAreaInfo) e, z, map, set));
        }
        if (superclass.equals(EntertainmentType.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy.a) m.Y().h(EntertainmentType.class), (EntertainmentType) e, z, map, set));
        }
        if (superclass.equals(EntertainmentSchedule.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.hn(m, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.a) m.Y().h(EntertainmentSchedule.class), (EntertainmentSchedule) e, z, map, set));
        }
        if (superclass.equals(EntertainmentOperatingV7.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy.ln(m, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy.a) m.Y().h(EntertainmentOperatingV7.class), (EntertainmentOperatingV7) e, z, map, set));
        }
        if (superclass.equals(EntertainmentOperatingHour.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.a) m.Y().h(EntertainmentOperatingHour.class), (EntertainmentOperatingHour) e, z, map, set));
        }
        if (superclass.equals(EntertainmentEffect.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.an(m, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.a) m.Y().h(EntertainmentEffect.class), (EntertainmentEffect) e, z, map, set));
        }
        if (superclass.equals(EntertainmentConditionV7.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.gn(m, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.a) m.Y().h(EntertainmentConditionV7.class), (EntertainmentConditionV7) e, z, map, set));
        }
        if (superclass.equals(Entertainment.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.vn(m, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.a) m.Y().h(Entertainment.class), (Entertainment) e, z, map, set));
        }
        if (superclass.equals(ChildDetail.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy.a) m.Y().h(ChildDetail.class), (ChildDetail) e, z, map, set));
        }
        if (superclass.equals(CharacterSpecify.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy.a) m.Y().h(CharacterSpecify.class), (CharacterSpecify) e, z, map, set));
        }
        if (superclass.equals(CameramanOperatingV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy.hn(m, (jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy.a) m.Y().h(CameramanOperatingV2.class), (CameramanOperatingV2) e, z, map, set));
        }
        if (superclass.equals(CameramanConditionV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.fn(m, (jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.a) m.Y().h(CameramanConditionV2.class), (CameramanConditionV2) e, z, map, set));
        }
        if (superclass.equals(BbqReservationV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy.qn(m, (jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy.a) m.Y().h(BbqReservationV2.class), (BbqReservationV2) e, z, map, set));
        }
        if (superclass.equals(Avatar.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_AvatarRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_AvatarRealmProxy.a) m.Y().h(Avatar.class), (Avatar) e, z, map, set));
        }
        if (superclass.equals(AvailablePark.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy.a) m.Y().h(AvailablePark.class), (AvailablePark) e, z, map, set));
        }
        if (superclass.equals(AttractionV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy.qn(m, (jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy.a) m.Y().h(AttractionV2.class), (AttractionV2) e, z, map, set));
        }
        if (superclass.equals(AttractionType.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy.an(m, (jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy.a) m.Y().h(AttractionType.class), (AttractionType) e, z, map, set));
        }
        if (superclass.equals(AttractionEffect.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.an(m, (jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.a) m.Y().h(AttractionEffect.class), (AttractionEffect) e, z, map, set));
        }
        if (superclass.equals(AttractionConditionV7.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.qn(m, (jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.a) m.Y().h(AttractionConditionV7.class), (AttractionConditionV7) e, z, map, set));
        }
        if (superclass.equals(AttractionConditionOperatingV5.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy.in(m, (jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy.a) m.Y().h(AttractionConditionOperatingV5.class), (AttractionConditionOperatingV5) e, z, map, set));
        }
        if (superclass.equals(Area.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.a) m.Y().h(Area.class), (Area) e, z, map, set));
        }
        if (superclass.equals(Announcement.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.a) m.Y().h(Announcement.class), (Announcement) e, z, map, set));
        }
        if (superclass.equals(Actor.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy.a) m.Y().h(Actor.class), (Actor) e, z, map, set));
        }
        if (superclass.equals(Accessibility.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.a) m.Y().h(Accessibility.class), (Accessibility) e, z, map, set));
        }
        if (superclass.equals(TicketGroupResponseV3.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_TicketGroupResponseV3RealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_TicketGroupResponseV3RealmProxy.a) m.Y().h(TicketGroupResponseV3.class), (TicketGroupResponseV3) e, z, map, set));
        }
        if (superclass.equals(StandbyPassSelectionTimeResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassSelectionTimeResponseRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassSelectionTimeResponseRealmProxy.a) m.Y().h(StandbyPassSelectionTimeResponse.class), (StandbyPassSelectionTimeResponse) e, z, map, set));
        }
        if (superclass.equals(StandbyPassOfferResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassOfferResponseRealmProxy.gn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassOfferResponseRealmProxy.a) m.Y().h(StandbyPassOfferResponse.class), (StandbyPassOfferResponse) e, z, map, set));
        }
        if (superclass.equals(StandbyPassBookResponseV3.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassBookResponseV3RealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassBookResponseV3RealmProxy.a) m.Y().h(StandbyPassBookResponseV3.class), (StandbyPassBookResponseV3) e, z, map, set));
        }
        if (superclass.equals(StandbyPassAvailableFacilityResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassAvailableFacilityResponseRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassAvailableFacilityResponseRealmProxy.a) m.Y().h(StandbyPassAvailableFacilityResponse.class), (StandbyPassAvailableFacilityResponse) e, z, map, set));
        }
        if (superclass.equals(SpotlightResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_SpotlightResponseRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_SpotlightResponseRealmProxy.a) m.Y().h(SpotlightResponse.class), (SpotlightResponse) e, z, map, set));
        }
        if (superclass.equals(SbpAttractionSelectionTimeResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionSelectionTimeResponseRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionSelectionTimeResponseRealmProxy.a) m.Y().h(SbpAttractionSelectionTimeResponse.class), (SbpAttractionSelectionTimeResponse) e, z, map, set));
        }
        if (superclass.equals(SbpAttractionOffersResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionOffersResponseRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionOffersResponseRealmProxy.a) m.Y().h(SbpAttractionOffersResponse.class), (SbpAttractionOffersResponse) e, z, map, set));
        }
        if (superclass.equals(SbpAttractionCancelEntitlementResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionCancelEntitlementResponseRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionCancelEntitlementResponseRealmProxy.a) m.Y().h(SbpAttractionCancelEntitlementResponse.class), (SbpAttractionCancelEntitlementResponse) e, z, map, set));
        }
        if (superclass.equals(SbpAttractionBookOfferResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionBookOfferResponseRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionBookOfferResponseRealmProxy.a) m.Y().h(SbpAttractionBookOfferResponse.class), (SbpAttractionBookOfferResponse) e, z, map, set));
        }
        if (superclass.equals(ReservationHistoriesResponseV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_ReservationHistoriesResponseV2RealmProxy.kn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_ReservationHistoriesResponseV2RealmProxy.a) m.Y().h(ReservationHistoriesResponseV2.class), (ReservationHistoriesResponseV2) e, z, map, set));
        }
        if (superclass.equals(RegisterDeviceResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_RegisterDeviceResponseRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_RegisterDeviceResponseRealmProxy.a) m.Y().h(RegisterDeviceResponse.class), (RegisterDeviceResponse) e, z, map, set));
        }
        if (superclass.equals(RecommendFoodsResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_RecommendFoodsResponseRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_RecommendFoodsResponseRealmProxy.a) m.Y().h(RecommendFoodsResponse.class), (RecommendFoodsResponse) e, z, map, set));
        }
        if (superclass.equals(PriorityPassSelectionTimeResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassSelectionTimeResponseRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassSelectionTimeResponseRealmProxy.a) m.Y().h(PriorityPassSelectionTimeResponse.class), (PriorityPassSelectionTimeResponse) e, z, map, set));
        }
        if (superclass.equals(PriorityPassOffersResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassOffersResponseRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassOffersResponseRealmProxy.a) m.Y().h(PriorityPassOffersResponse.class), (PriorityPassOffersResponse) e, z, map, set));
        }
        if (superclass.equals(PriorityPassCancelEntitlementResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassCancelEntitlementResponseRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassCancelEntitlementResponseRealmProxy.a) m.Y().h(PriorityPassCancelEntitlementResponse.class), (PriorityPassCancelEntitlementResponse) e, z, map, set));
        }
        if (superclass.equals(PriorityPassBookOfferResponseV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassBookOfferResponseV2RealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassBookOfferResponseV2RealmProxy.a) m.Y().h(PriorityPassBookOfferResponseV2.class), (PriorityPassBookOfferResponseV2) e, z, map, set));
        }
        if (superclass.equals(PhotoYamatoResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy.a) m.Y().h(PhotoYamatoResponse.class), (PhotoYamatoResponse) e, z, map, set));
        }
        if (superclass.equals(PhotoOrderResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderResponseRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderResponseRealmProxy.a) m.Y().h(PhotoOrderResponse.class), (PhotoOrderResponse) e, z, map, set));
        }
        if (superclass.equals(PhotoOrderRegistResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderRegistResponseRealmProxy.hn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderRegistResponseRealmProxy.a) m.Y().h(PhotoOrderRegistResponse.class), (PhotoOrderRegistResponse) e, z, map, set));
        }
        if (superclass.equals(PhotoOrderCheckoutResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutResponseRealmProxy.gn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutResponseRealmProxy.a) m.Y().h(PhotoOrderCheckoutResponse.class), (PhotoOrderCheckoutResponse) e, z, map, set));
        }
        if (superclass.equals(PhotoOrderCheckoutAuthorizeResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutAuthorizeResponseRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutAuthorizeResponseRealmProxy.a) m.Y().h(PhotoOrderCheckoutAuthorizeResponse.class), (PhotoOrderCheckoutAuthorizeResponse) e, z, map, set));
        }
        if (superclass.equals(PhotoOrderAuthorizeResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderAuthorizeResponseRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderAuthorizeResponseRealmProxy.a) m.Y().h(PhotoOrderAuthorizeResponse.class), (PhotoOrderAuthorizeResponse) e, z, map, set));
        }
        if (superclass.equals(PhotoNewImageResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoNewImageResponseRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoNewImageResponseRealmProxy.a) m.Y().h(PhotoNewImageResponse.class), (PhotoNewImageResponse) e, z, map, set));
        }
        if (superclass.equals(PhotoMasterResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoMasterResponseRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoMasterResponseRealmProxy.a) m.Y().h(PhotoMasterResponse.class), (PhotoMasterResponse) e, z, map, set));
        }
        if (superclass.equals(PhotoGetPhotosResponseV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetPhotosResponseV2RealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetPhotosResponseV2RealmProxy.a) m.Y().h(PhotoGetPhotosResponseV2.class), (PhotoGetPhotosResponseV2) e, z, map, set));
        }
        if (superclass.equals(PhotoGetKeyResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetKeyResponseRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetKeyResponseRealmProxy.a) m.Y().h(PhotoGetKeyResponse.class), (PhotoGetKeyResponse) e, z, map, set));
        }
        if (superclass.equals(PhotoCvsResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy.a) m.Y().h(PhotoCvsResponse.class), (PhotoCvsResponse) e, z, map, set));
        }
        if (superclass.equals(PhotoAtmResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy.a) m.Y().h(PhotoAtmResponse.class), (PhotoAtmResponse) e, z, map, set));
        }
        if (superclass.equals(PhotoAddressResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAddressResponseRealmProxy.fn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAddressResponseRealmProxy.a) m.Y().h(PhotoAddressResponse.class), (PhotoAddressResponse) e, z, map, set));
        }
        if (superclass.equals(PartyGroupResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupResponseRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupResponseRealmProxy.a) m.Y().h(PartyGroupResponse.class), (PartyGroupResponse) e, z, map, set));
        }
        if (superclass.equals(PartyGroupListResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupListResponseRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupListResponseRealmProxy.a) m.Y().h(PartyGroupListResponse.class), (PartyGroupListResponse) e, z, map, set));
        }
        if (superclass.equals(PartyGroupInvitationResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupInvitationResponseRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupInvitationResponseRealmProxy.a) m.Y().h(PartyGroupInvitationResponse.class), (PartyGroupInvitationResponse) e, z, map, set));
        }
        if (superclass.equals(ParkConditionResponseV3.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_ParkConditionResponseV3RealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_ParkConditionResponseV3RealmProxy.a) m.Y().h(ParkConditionResponseV3.class), (ParkConditionResponseV3) e, z, map, set));
        }
        if (superclass.equals(OnlineCheckinGroupResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupResponseRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupResponseRealmProxy.a) m.Y().h(OnlineCheckinGroupResponse.class), (OnlineCheckinGroupResponse) e, z, map, set));
        }
        if (superclass.equals(OnlineCheckinGroupRegistrationResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupRegistrationResponseRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupRegistrationResponseRealmProxy.a) m.Y().h(OnlineCheckinGroupRegistrationResponse.class), (OnlineCheckinGroupRegistrationResponse) e, z, map, set));
        }
        if (superclass.equals(MobileOrderGetOrderResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderGetOrderResponseRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderGetOrderResponseRealmProxy.a) m.Y().h(MobileOrderGetOrderResponse.class), (MobileOrderGetOrderResponse) e, z, map, set));
        }
        if (superclass.equals(MobileOrderAvailableTicketResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderAvailableTicketResponseRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderAvailableTicketResponseRealmProxy.a) m.Y().h(MobileOrderAvailableTicketResponse.class), (MobileOrderAvailableTicketResponse) e, z, map, set));
        }
        if (superclass.equals(InformationResponseV4.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_InformationResponseV4RealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_InformationResponseV4RealmProxy.a) m.Y().h(InformationResponseV4.class), (InformationResponseV4) e, z, map, set));
        }
        if (superclass.equals(HolidayMasterResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_HolidayMasterResponseRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_HolidayMasterResponseRealmProxy.a) m.Y().h(HolidayMasterResponse.class), (HolidayMasterResponse) e, z, map, set));
        }
        if (superclass.equals(GetEntryRequestOfferHistoriesResponseV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_GetEntryRequestOfferHistoriesResponseV2RealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_GetEntryRequestOfferHistoriesResponseV2RealmProxy.a) m.Y().h(GetEntryRequestOfferHistoriesResponseV2.class), (GetEntryRequestOfferHistoriesResponseV2) e, z, map, set));
        }
        if (superclass.equals(FutureMultiAssignResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_FutureMultiAssignResponseRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_FutureMultiAssignResponseRealmProxy.a) m.Y().h(FutureMultiAssignResponse.class), (FutureMultiAssignResponse) e, z, map, set));
        }
        if (superclass.equals(FastPassUpdateReasonResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassUpdateReasonResponseRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassUpdateReasonResponseRealmProxy.a) m.Y().h(FastPassUpdateReasonResponse.class), (FastPassUpdateReasonResponse) e, z, map, set));
        }
        if (superclass.equals(FastPassEntitlementResponseV6.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassEntitlementResponseV6RealmProxy.hn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassEntitlementResponseV6RealmProxy.a) m.Y().h(FastPassEntitlementResponseV6.class), (FastPassEntitlementResponseV6) e, z, map, set));
        }
        if (superclass.equals(FacilitySuspensionResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitySuspensionResponseRealmProxy.gn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitySuspensionResponseRealmProxy.a) m.Y().h(FacilitySuspensionResponse.class), (FacilitySuspensionResponse) e, z, map, set));
        }
        if (superclass.equals(FacilityScheduleResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityScheduleResponseRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityScheduleResponseRealmProxy.a) m.Y().h(FacilityScheduleResponse.class), (FacilityScheduleResponse) e, z, map, set));
        }
        if (superclass.equals(FacilityFilterResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityFilterResponseRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityFilterResponseRealmProxy.a) m.Y().h(FacilityFilterResponse.class), (FacilityFilterResponse) e, z, map, set));
        }
        if (superclass.equals(FacilityConditionResponseV7.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityConditionResponseV7RealmProxy.gn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityConditionResponseV7RealmProxy.a) m.Y().h(FacilityConditionResponseV7.class), (FacilityConditionResponseV7) e, z, map, set));
        }
        if (superclass.equals(FacilitiesResponseV4.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitiesResponseV4RealmProxy.jn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitiesResponseV4RealmProxy.a) m.Y().h(FacilitiesResponseV4.class), (FacilitiesResponseV4) e, z, map, set));
        }
        if (superclass.equals(EntryRequestOfferResponseV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferResponseV2RealmProxy.in(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferResponseV2RealmProxy.a) m.Y().h(EntryRequestOfferResponseV2.class), (EntryRequestOfferResponseV2) e, z, map, set));
        }
        if (superclass.equals(EntryRequestOfferPreparationResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferPreparationResponseRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferPreparationResponseRealmProxy.a) m.Y().h(EntryRequestOfferPreparationResponse.class), (EntryRequestOfferPreparationResponse) e, z, map, set));
        }
        if (superclass.equals(CreditCardResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_CreditCardResponseRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_CreditCardResponseRealmProxy.a) m.Y().h(CreditCardResponse.class), (CreditCardResponse) e, z, map, set));
        }
        if (superclass.equals(ApplicationUpdateResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationUpdateResponseRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationUpdateResponseRealmProxy.a) m.Y().h(ApplicationUpdateResponse.class), (ApplicationUpdateResponse) e, z, map, set));
        }
        if (superclass.equals(ApplicationGeneralMasterResponseV8.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationGeneralMasterResponseV8RealmProxy.fn(m, (jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationGeneralMasterResponseV8RealmProxy.a) m.Y().h(ApplicationGeneralMasterResponseV8.class), (ApplicationGeneralMasterResponseV8) e, z, map, set));
        }
        if (superclass.equals(PremierAccessCheckBeforeRequest.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy.a) m.Y().h(PremierAccessCheckBeforeRequest.class), (PremierAccessCheckBeforeRequest) e, z, map, set));
        }
        throw io.realm.internal.p.i(superclass);
    }

    @Override // io.realm.internal.p
    public io.realm.internal.c d(Class<? extends Z> cls, OsSchemaInfo osSchemaInfo) {
        io.realm.internal.p.a(cls);
        if (cls.equals(RealmString.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(RealmLong.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmLongRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(RealmInt.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmIntRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(RealmDouble.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmDoubleRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(UserInfoRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_UserInfoRealmObjectRealmProxy.nn(osSchemaInfo);
        }
        if (cls.equals(SmartKeyRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_SmartKeyRealmObjectRealmProxy.Wn(osSchemaInfo);
        }
        if (cls.equals(RadioNodeTokenRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_RadioNodeTokenRealmObjectRealmProxy.hn(osSchemaInfo);
        }
        if (cls.equals(PushNotificationNewsRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_PushNotificationNewsRealmObjectRealmProxy.nn(osSchemaInfo);
        }
        if (cls.equals(OnlineCheckInNoticeInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy.kn(osSchemaInfo);
        }
        if (cls.equals(NewsRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_NewsRealmObjectRealmProxy.tn(osSchemaInfo);
        }
        if (cls.equals(LatestLatLng.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_LatestLatLngRealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(LastModifiedRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_LastModifiedRealmObjectRealmProxy.gn(osSchemaInfo);
        }
        if (cls.equals(ETagRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_ETagRealmObjectRealmProxy.gn(osSchemaInfo);
        }
        if (cls.equals(AvatarImageRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_AvatarImageRealmObjectRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(AuthRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_AuthRealmObjectRealmProxy.jn(osSchemaInfo);
        }
        if (cls.equals(ViewingLocation.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.bn(osSchemaInfo);
        }
        if (cls.equals(Venue.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy.bn(osSchemaInfo);
        }
        if (cls.equals(Url.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_UrlRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(UpdateTicketGroupUseDate.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_UpdateTicketGroupUseDateRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(TimeDivision.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TimeDivisionRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(TicketUsedStatusResponseV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy.in(osSchemaInfo);
        }
        if (cls.equals(TicketStatus.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(TicketSaleCondition.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(TicketReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy.pn(osSchemaInfo);
        }
        if (cls.equals(TicketInfoV7.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy.uo(osSchemaInfo);
        }
        if (cls.equals(TicketGroupV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(TicketGroupTicketV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy.gn(osSchemaInfo);
        }
        if (cls.equals(Tag.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.bn(osSchemaInfo);
        }
        if (cls.equals(SuspensionAnnotaion.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(Suspension.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(Station.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy.ln(osSchemaInfo);
        }
        if (cls.equals(StandbyPassSelectionTime.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(StandbyPassMaster.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(StandbyPassHourlyAvailability.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_StandbyPassHourlyAvailabilityRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(StandbyPassCategory.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(StandbyPassCancelEntitlement.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCancelEntitlementRealmProxy.bn(osSchemaInfo);
        }
        if (cls.equals(StandbyPassAvailableSlot.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableSlotRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(StandbyPassAvailableFacility.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableFacilityRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(SpotlightButton.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(SpotlightBanner.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(Spotlight.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy.hn(osSchemaInfo);
        }
        if (cls.equals(SpecifiedUseDate.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(SnapPhotoOperatingV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy.hn(osSchemaInfo);
        }
        if (cls.equals(SnapPhotoConditionV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.jn(osSchemaInfo);
        }
        if (cls.equals(SnapPhoto.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy.mn(osSchemaInfo);
        }
        if (cls.equals(ShowRestaurantReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ShowRestaurantReservationV2RealmProxy.un(osSchemaInfo);
        }
        if (cls.equals(ShowReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy.un(osSchemaInfo);
        }
        if (cls.equals(ShopProduct.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.bn(osSchemaInfo);
        }
        if (cls.equals(ShopConditionV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.mn(osSchemaInfo);
        }
        if (cls.equals(ShopConditionOperatingV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy.jn(osSchemaInfo);
        }
        if (cls.equals(ShopCategory.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.bn(osSchemaInfo);
        }
        if (cls.equals(Shop.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.tn(osSchemaInfo);
        }
        if (cls.equals(ServiceSpotType.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(ServiceSpot.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.pn(osSchemaInfo);
        }
        if (cls.equals(SeatImage.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(SbpAttractionSelectionTime.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.ln(osSchemaInfo);
        }
        if (cls.equals(SbpAttractionOffer.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionOfferRealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(Restriction.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.en(osSchemaInfo);
        }
        if (cls.equals(RestaurantType.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy.en(osSchemaInfo);
        }
        if (cls.equals(RestaurantReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy.tn(osSchemaInfo);
        }
        if (cls.equals(RestaurantPrice.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.en(osSchemaInfo);
        }
        if (cls.equals(RestaurantOption.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy.bn(osSchemaInfo);
        }
        if (cls.equals(RestaurantOperatingV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestaurantOperatingV5RealmProxy.jn(osSchemaInfo);
        }
        if (cls.equals(RestaurantConditionV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.mn(osSchemaInfo);
        }
        if (cls.equals(RestaurantCategory.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(Restaurant.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.xn(osSchemaInfo);
        }
        if (cls.equals(RecommendFoodsSalesFacility.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(RecommendFoodsPriceRange.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(RecommendFoodsPriceInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy.in(osSchemaInfo);
        }
        if (cls.equals(RecommendFoodsPrice.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(RecommendFoodsInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy.jn(osSchemaInfo);
        }
        if (cls.equals(ProgramReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy.on(osSchemaInfo);
        }
        if (cls.equals(PriorityPassSelectionTime.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.jn(osSchemaInfo);
        }
        if (cls.equals(PriorityPassOffer.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PriorityPassOfferRealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(PriorityPassMasterByCategory.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(PriorityPassMaster.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(PriorityPassCancelEntitlement.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PriorityPassCancelEntitlementRealmProxy.bn(osSchemaInfo);
        }
        if (cls.equals(PremierAccessSelectionTime.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy.hn(osSchemaInfo);
        }
        if (cls.equals(PremierAccessOfferOption.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy.en(osSchemaInfo);
        }
        if (cls.equals(PremierAccessMasterV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(PremierAccessMasterByCategoryV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy.en(osSchemaInfo);
        }
        if (cls.equals(PremierAccessEntitlementV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(PremierAccessContentV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy.rn(osSchemaInfo);
        }
        if (cls.equals(PremierAccessAvailableFacility.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(PhotoShippingAddress.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoShippingAddressRealmProxy.jn(osSchemaInfo);
        }
        if (cls.equals(PhotoProduct.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(PhotoPrice.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(PhotoPaymentResult.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy.en(osSchemaInfo);
        }
        if (cls.equals(PhotoPaymentConvenienceStore.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy.en(osSchemaInfo);
        }
        if (cls.equals(PhotoOrderItem.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(PhotoOrderHistory.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy.rn(osSchemaInfo);
        }
        if (cls.equals(PhotoImageV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy.un(osSchemaInfo);
        }
        if (cls.equals(PhotoHistoryShippingAddress.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy.jn(osSchemaInfo);
        }
        if (cls.equals(PhotoHistoryBillingAddress.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy.kn(osSchemaInfo);
        }
        if (cls.equals(PhotoFacility.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(PhotoDeliveryTimeBand.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy.en(osSchemaInfo);
        }
        if (cls.equals(PhotoCareerCharSet.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy.en(osSchemaInfo);
        }
        if (cls.equals(PhotoBillingAddress.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoBillingAddressRealmProxy.kn(osSchemaInfo);
        }
        if (cls.equals(PartyGroupMember.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy.kn(osSchemaInfo);
        }
        if (cls.equals(PartyGroup.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.en(osSchemaInfo);
        }
        if (cls.equals(ParkScheduleV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(ParkOutArea.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(ParkOperationCalendar.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ParkOperationCalendarRealmProxy.kn(osSchemaInfo);
        }
        if (cls.equals(ParkAreaCoordinateV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ParkAreaCoordinateV2RealmProxy.gn(osSchemaInfo);
        }
        if (cls.equals(OnlineCheckinReserver.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy.hn(osSchemaInfo);
        }
        if (cls.equals(OnlineCheckinNotice.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinNoticeRealmProxy.en(osSchemaInfo);
        }
        if (cls.equals(OnlineCheckinGuide.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy.hn(osSchemaInfo);
        }
        if (cls.equals(OnlineCheckinGroup.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy.gn(osSchemaInfo);
        }
        if (cls.equals(OnlineCheckinAssignedMember.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.jn(osSchemaInfo);
        }
        if (cls.equals(OnlineCheckinAssignMember.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignMemberRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(NehopsHotelRoom.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy.en(osSchemaInfo);
        }
        if (cls.equals(NehopsHotelReservation.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy.qn(osSchemaInfo);
        }
        if (cls.equals(MobileOrderOrderInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(MobileOrderAvailableInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy.gn(osSchemaInfo);
        }
        if (cls.equals(MeetingPlace.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy.bn(osSchemaInfo);
        }
        if (cls.equals(MeasureMasterV4.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(MeasureMasterByCategory.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(InformationV4.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy.en(osSchemaInfo);
        }
        if (cls.equals(HotelSpot.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.ln(osSchemaInfo);
        }
        if (cls.equals(HotelRoomOption.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy.bn(osSchemaInfo);
        }
        if (cls.equals(HotelRoomGuideRouteStep.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy.in(osSchemaInfo);
        }
        if (cls.equals(HotelRoomGuideRoute.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy.en(osSchemaInfo);
        }
        if (cls.equals(HotelRoom.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(HotelReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy.tn(osSchemaInfo);
        }
        if (cls.equals(GuideTourReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy.qn(osSchemaInfo);
        }
        if (cls.equals(GreetingSchedule.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(GreetingReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_GreetingReservationV2RealmProxy.rn(osSchemaInfo);
        }
        if (cls.equals(GreetingOperatingV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy.jn(osSchemaInfo);
        }
        if (cls.equals(GreetingOperatingHour.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.gn(osSchemaInfo);
        }
        if (cls.equals(GreetingConditionV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.ln(osSchemaInfo);
        }
        if (cls.equals(Greeting.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy.pn(osSchemaInfo);
        }
        if (cls.equals(FutureMultiAssignedMember.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy.hn(osSchemaInfo);
        }
        if (cls.equals(FutureMultiAssignableMember.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy.in(osSchemaInfo);
        }
        if (cls.equals(FutureMultiAssignableGroup.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(FutureMultiAssignUser.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy.hn(osSchemaInfo);
        }
        if (cls.equals(FastPassStandardV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.in(osSchemaInfo);
        }
        if (cls.equals(FastPassStandardEntitlementV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy.en(osSchemaInfo);
        }
        if (cls.equals(FastPassReSelectionFacility.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FastPassReSelectionFacilityRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(FastPassNonStandardV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.nn(osSchemaInfo);
        }
        if (cls.equals(FastPassNonStandardEntitlementV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy.jn(osSchemaInfo);
        }
        if (cls.equals(FastPassNonStandardAvailableFacility.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(FastPassAvailableFacility.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(FacilityScheduleAnnotaion.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(FacilityFilterGroup.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy.gn(osSchemaInfo);
        }
        if (cls.equals(FacilityFilter.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy.hn(osSchemaInfo);
        }
        if (cls.equals(EventProgramType.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(EventProgram.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(EntryRequestTicketStatusInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestTicketStatusInfoRealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(EntryRequestSeatTypeInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy.in(osSchemaInfo);
        }
        if (cls.equals(EntryRequestOfferOption.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy.en(osSchemaInfo);
        }
        if (cls.equals(EntryRequestOfferHistoryV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy.Rn(osSchemaInfo);
        }
        if (cls.equals(EntryRequestOfferHistoryTicketInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(EntryRequestOfferFastPass.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(EntryRequestMasterV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(EntryRequestFacilityV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityV2RealmProxy.un(osSchemaInfo);
        }
        if (cls.equals(EntryRequestFacilityStage.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy.mn(osSchemaInfo);
        }
        if (cls.equals(EntryRequestFacilityMaster.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy.Fn(osSchemaInfo);
        }
        if (cls.equals(EntryRequestAreaInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy.en(osSchemaInfo);
        }
        if (cls.equals(EntertainmentType.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(EntertainmentSchedule.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.in(osSchemaInfo);
        }
        if (cls.equals(EntertainmentOperatingV7.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy.mn(osSchemaInfo);
        }
        if (cls.equals(EntertainmentOperatingHour.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(EntertainmentEffect.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.bn(osSchemaInfo);
        }
        if (cls.equals(EntertainmentConditionV7.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.hn(osSchemaInfo);
        }
        if (cls.equals(Entertainment.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.wn(osSchemaInfo);
        }
        if (cls.equals(ChildDetail.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(CharacterSpecify.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(CameramanOperatingV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy.in(osSchemaInfo);
        }
        if (cls.equals(CameramanConditionV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.gn(osSchemaInfo);
        }
        if (cls.equals(BbqReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy.rn(osSchemaInfo);
        }
        if (cls.equals(Avatar.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AvatarRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(AvailablePark.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy.en(osSchemaInfo);
        }
        if (cls.equals(AttractionV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy.rn(osSchemaInfo);
        }
        if (cls.equals(AttractionType.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy.bn(osSchemaInfo);
        }
        if (cls.equals(AttractionEffect.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.bn(osSchemaInfo);
        }
        if (cls.equals(AttractionConditionV7.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.rn(osSchemaInfo);
        }
        if (cls.equals(AttractionConditionOperatingV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy.jn(osSchemaInfo);
        }
        if (cls.equals(Area.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(Announcement.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(Actor.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(Accessibility.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(TicketGroupResponseV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_TicketGroupResponseV3RealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(StandbyPassSelectionTimeResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassSelectionTimeResponseRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(StandbyPassOfferResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassOfferResponseRealmProxy.hn(osSchemaInfo);
        }
        if (cls.equals(StandbyPassBookResponseV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassBookResponseV3RealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(StandbyPassAvailableFacilityResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassAvailableFacilityResponseRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(SpotlightResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_SpotlightResponseRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(SbpAttractionSelectionTimeResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionSelectionTimeResponseRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(SbpAttractionOffersResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionOffersResponseRealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(SbpAttractionCancelEntitlementResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionCancelEntitlementResponseRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(SbpAttractionBookOfferResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionBookOfferResponseRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(ReservationHistoriesResponseV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_ReservationHistoriesResponseV2RealmProxy.ln(osSchemaInfo);
        }
        if (cls.equals(RegisterDeviceResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_RegisterDeviceResponseRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(RecommendFoodsResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_RecommendFoodsResponseRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(PriorityPassSelectionTimeResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassSelectionTimeResponseRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(PriorityPassOffersResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassOffersResponseRealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(PriorityPassCancelEntitlementResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassCancelEntitlementResponseRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(PriorityPassBookOfferResponseV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassBookOfferResponseV2RealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(PhotoYamatoResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy.en(osSchemaInfo);
        }
        if (cls.equals(PhotoOrderResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderResponseRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(PhotoOrderRegistResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderRegistResponseRealmProxy.in(osSchemaInfo);
        }
        if (cls.equals(PhotoOrderCheckoutResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutResponseRealmProxy.hn(osSchemaInfo);
        }
        if (cls.equals(PhotoOrderCheckoutAuthorizeResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutAuthorizeResponseRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(PhotoOrderAuthorizeResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderAuthorizeResponseRealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(PhotoNewImageResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoNewImageResponseRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(PhotoMasterResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoMasterResponseRealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(PhotoGetPhotosResponseV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetPhotosResponseV2RealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(PhotoGetKeyResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetKeyResponseRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(PhotoCvsResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy.en(osSchemaInfo);
        }
        if (cls.equals(PhotoAtmResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(PhotoAddressResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAddressResponseRealmProxy.gn(osSchemaInfo);
        }
        if (cls.equals(PartyGroupResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupResponseRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(PartyGroupListResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupListResponseRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(PartyGroupInvitationResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupInvitationResponseRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(ParkConditionResponseV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_ParkConditionResponseV3RealmProxy.en(osSchemaInfo);
        }
        if (cls.equals(OnlineCheckinGroupResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupResponseRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(OnlineCheckinGroupRegistrationResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupRegistrationResponseRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(MobileOrderGetOrderResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderGetOrderResponseRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(MobileOrderAvailableTicketResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderAvailableTicketResponseRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(InformationResponseV4.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_InformationResponseV4RealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(HolidayMasterResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_HolidayMasterResponseRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(GetEntryRequestOfferHistoriesResponseV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_GetEntryRequestOfferHistoriesResponseV2RealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(FutureMultiAssignResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_FutureMultiAssignResponseRealmProxy.en(osSchemaInfo);
        }
        if (cls.equals(FastPassUpdateReasonResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassUpdateReasonResponseRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(FastPassEntitlementResponseV6.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassEntitlementResponseV6RealmProxy.in(osSchemaInfo);
        }
        if (cls.equals(FacilitySuspensionResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitySuspensionResponseRealmProxy.hn(osSchemaInfo);
        }
        if (cls.equals(FacilityScheduleResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityScheduleResponseRealmProxy.fn(osSchemaInfo);
        }
        if (cls.equals(FacilityFilterResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityFilterResponseRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(FacilityConditionResponseV7.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityConditionResponseV7RealmProxy.hn(osSchemaInfo);
        }
        if (cls.equals(FacilitiesResponseV4.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitiesResponseV4RealmProxy.kn(osSchemaInfo);
        }
        if (cls.equals(EntryRequestOfferResponseV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferResponseV2RealmProxy.jn(osSchemaInfo);
        }
        if (cls.equals(EntryRequestOfferPreparationResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferPreparationResponseRealmProxy.dn(osSchemaInfo);
        }
        if (cls.equals(CreditCardResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_CreditCardResponseRealmProxy.en(osSchemaInfo);
        }
        if (cls.equals(ApplicationUpdateResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationUpdateResponseRealmProxy.cn(osSchemaInfo);
        }
        if (cls.equals(ApplicationGeneralMasterResponseV8.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationGeneralMasterResponseV8RealmProxy.gn(osSchemaInfo);
        }
        if (cls.equals(PremierAccessCheckBeforeRequest.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy.fn(osSchemaInfo);
        }
        throw io.realm.internal.p.i(cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.realm.internal.p
    public <E extends Z> E e(E e, int i, Map<Z, io.realm.internal.o.a<Z>> map) {
        Class<? super Object> superclass = e.getClass().getSuperclass();
        if (superclass.equals(RealmString.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn((RealmString) e, 0, i, map));
        }
        if (superclass.equals(RealmLong.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmLongRealmProxy.dn((RealmLong) e, 0, i, map));
        }
        if (superclass.equals(RealmInt.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmIntRealmProxy.dn((RealmInt) e, 0, i, map));
        }
        if (superclass.equals(RealmDouble.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmDoubleRealmProxy.dn((RealmDouble) e, 0, i, map));
        }
        if (superclass.equals(UserInfoRealmObject.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_UserInfoRealmObjectRealmProxy.on((UserInfoRealmObject) e, 0, i, map));
        }
        if (superclass.equals(SmartKeyRealmObject.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_SmartKeyRealmObjectRealmProxy.Xn((SmartKeyRealmObject) e, 0, i, map));
        }
        if (superclass.equals(RadioNodeTokenRealmObject.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_RadioNodeTokenRealmObjectRealmProxy.in((RadioNodeTokenRealmObject) e, 0, i, map));
        }
        if (superclass.equals(PushNotificationNewsRealmObject.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_PushNotificationNewsRealmObjectRealmProxy.on((PushNotificationNewsRealmObject) e, 0, i, map));
        }
        if (superclass.equals(OnlineCheckInNoticeInfo.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy.ln((OnlineCheckInNoticeInfo) e, 0, i, map));
        }
        if (superclass.equals(NewsRealmObject.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_NewsRealmObjectRealmProxy.un((NewsRealmObject) e, 0, i, map));
        }
        if (superclass.equals(LatestLatLng.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_LatestLatLngRealmProxy.gn((LatestLatLng) e, 0, i, map));
        }
        if (superclass.equals(LastModifiedRealmObject.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_LastModifiedRealmObjectRealmProxy.hn((LastModifiedRealmObject) e, 0, i, map));
        }
        if (superclass.equals(ETagRealmObject.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_ETagRealmObjectRealmProxy.hn((ETagRealmObject) e, 0, i, map));
        }
        if (superclass.equals(AvatarImageRealmObject.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_AvatarImageRealmObjectRealmProxy.en((AvatarImageRealmObject) e, 0, i, map));
        }
        if (superclass.equals(AuthRealmObject.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_realm_AuthRealmObjectRealmProxy.kn((AuthRealmObject) e, 0, i, map));
        }
        if (superclass.equals(ViewingLocation.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.cn((ViewingLocation) e, 0, i, map));
        }
        if (superclass.equals(Venue.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy.cn((Venue) e, 0, i, map));
        }
        if (superclass.equals(Url.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_UrlRealmProxy.en((Url) e, 0, i, map));
        }
        if (superclass.equals(UpdateTicketGroupUseDate.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_UpdateTicketGroupUseDateRealmProxy.en((UpdateTicketGroupUseDate) e, 0, i, map));
        }
        if (superclass.equals(TimeDivision.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_TimeDivisionRealmProxy.dn((TimeDivision) e, 0, i, map));
        }
        if (superclass.equals(TicketUsedStatusResponseV3.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy.jn((TicketUsedStatusResponseV3) e, 0, i, map));
        }
        if (superclass.equals(TicketStatus.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy.en((TicketStatus) e, 0, i, map));
        }
        if (superclass.equals(TicketSaleCondition.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy.en((TicketSaleCondition) e, 0, i, map));
        }
        if (superclass.equals(TicketReservationV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy.qn((TicketReservationV2) e, 0, i, map));
        }
        if (superclass.equals(TicketInfoV7.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy.vo((TicketInfoV7) e, 0, i, map));
        }
        if (superclass.equals(TicketGroupV3.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy.gn((TicketGroupV3) e, 0, i, map));
        }
        if (superclass.equals(TicketGroupTicketV3.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy.hn((TicketGroupTicketV3) e, 0, i, map));
        }
        if (superclass.equals(Tag.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.cn((Tag) e, 0, i, map));
        }
        if (superclass.equals(SuspensionAnnotaion.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy.dn((SuspensionAnnotaion) e, 0, i, map));
        }
        if (superclass.equals(Suspension.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.gn((Suspension) e, 0, i, map));
        }
        if (superclass.equals(Station.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy.mn((Station) e, 0, i, map));
        }
        if (superclass.equals(StandbyPassSelectionTime.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy.dn((StandbyPassSelectionTime) e, 0, i, map));
        }
        if (superclass.equals(StandbyPassMaster.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy.dn((StandbyPassMaster) e, 0, i, map));
        }
        if (superclass.equals(StandbyPassHourlyAvailability.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassHourlyAvailabilityRealmProxy.en((StandbyPassHourlyAvailability) e, 0, i, map));
        }
        if (superclass.equals(StandbyPassCategory.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy.en((StandbyPassCategory) e, 0, i, map));
        }
        if (superclass.equals(StandbyPassCancelEntitlement.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCancelEntitlementRealmProxy.cn((StandbyPassCancelEntitlement) e, 0, i, map));
        }
        if (superclass.equals(StandbyPassAvailableSlot.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableSlotRealmProxy.en((StandbyPassAvailableSlot) e, 0, i, map));
        }
        if (superclass.equals(StandbyPassAvailableFacility.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableFacilityRealmProxy.en((StandbyPassAvailableFacility) e, 0, i, map));
        }
        if (superclass.equals(SpotlightButton.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy.gn((SpotlightButton) e, 0, i, map));
        }
        if (superclass.equals(SpotlightBanner.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy.en((SpotlightBanner) e, 0, i, map));
        }
        if (superclass.equals(Spotlight.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy.in((Spotlight) e, 0, i, map));
        }
        if (superclass.equals(SpecifiedUseDate.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy.en((SpecifiedUseDate) e, 0, i, map));
        }
        if (superclass.equals(SnapPhotoOperatingV5.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy.in((SnapPhotoOperatingV5) e, 0, i, map));
        }
        if (superclass.equals(SnapPhotoConditionV5.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.kn((SnapPhotoConditionV5) e, 0, i, map));
        }
        if (superclass.equals(SnapPhoto.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy.nn((SnapPhoto) e, 0, i, map));
        }
        if (superclass.equals(ShowRestaurantReservationV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ShowRestaurantReservationV2RealmProxy.vn((ShowRestaurantReservationV2) e, 0, i, map));
        }
        if (superclass.equals(ShowReservationV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy.vn((ShowReservationV2) e, 0, i, map));
        }
        if (superclass.equals(ShopProduct.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.cn((ShopProduct) e, 0, i, map));
        }
        if (superclass.equals(ShopConditionV5.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.nn((ShopConditionV5) e, 0, i, map));
        }
        if (superclass.equals(ShopConditionOperatingV5.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy.kn((ShopConditionOperatingV5) e, 0, i, map));
        }
        if (superclass.equals(ShopCategory.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.cn((ShopCategory) e, 0, i, map));
        }
        if (superclass.equals(Shop.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.un((Shop) e, 0, i, map));
        }
        if (superclass.equals(ServiceSpotType.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy.en((ServiceSpotType) e, 0, i, map));
        }
        if (superclass.equals(ServiceSpot.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.qn((ServiceSpot) e, 0, i, map));
        }
        if (superclass.equals(SeatImage.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy.en((SeatImage) e, 0, i, map));
        }
        if (superclass.equals(SbpAttractionSelectionTime.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.mn((SbpAttractionSelectionTime) e, 0, i, map));
        }
        if (superclass.equals(SbpAttractionOffer.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionOfferRealmProxy.gn((SbpAttractionOffer) e, 0, i, map));
        }
        if (superclass.equals(Restriction.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.fn((Restriction) e, 0, i, map));
        }
        if (superclass.equals(RestaurantType.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy.fn((RestaurantType) e, 0, i, map));
        }
        if (superclass.equals(RestaurantReservationV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy.un((RestaurantReservationV2) e, 0, i, map));
        }
        if (superclass.equals(RestaurantPrice.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.fn((RestaurantPrice) e, 0, i, map));
        }
        if (superclass.equals(RestaurantOption.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy.cn((RestaurantOption) e, 0, i, map));
        }
        if (superclass.equals(RestaurantOperatingV5.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RestaurantOperatingV5RealmProxy.kn((RestaurantOperatingV5) e, 0, i, map));
        }
        if (superclass.equals(RestaurantConditionV5.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.nn((RestaurantConditionV5) e, 0, i, map));
        }
        if (superclass.equals(RestaurantCategory.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.en((RestaurantCategory) e, 0, i, map));
        }
        if (superclass.equals(Restaurant.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.yn((Restaurant) e, 0, i, map));
        }
        if (superclass.equals(RecommendFoodsSalesFacility.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy.dn((RecommendFoodsSalesFacility) e, 0, i, map));
        }
        if (superclass.equals(RecommendFoodsPriceRange.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy.en((RecommendFoodsPriceRange) e, 0, i, map));
        }
        if (superclass.equals(RecommendFoodsPriceInfo.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy.jn((RecommendFoodsPriceInfo) e, 0, i, map));
        }
        if (superclass.equals(RecommendFoodsPrice.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.dn((RecommendFoodsPrice) e, 0, i, map));
        }
        if (superclass.equals(RecommendFoodsInfo.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy.kn((RecommendFoodsInfo) e, 0, i, map));
        }
        if (superclass.equals(ProgramReservationV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy.pn((ProgramReservationV2) e, 0, i, map));
        }
        if (superclass.equals(PriorityPassSelectionTime.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.kn((PriorityPassSelectionTime) e, 0, i, map));
        }
        if (superclass.equals(PriorityPassOffer.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassOfferRealmProxy.gn((PriorityPassOffer) e, 0, i, map));
        }
        if (superclass.equals(PriorityPassMasterByCategory.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy.en((PriorityPassMasterByCategory) e, 0, i, map));
        }
        if (superclass.equals(PriorityPassMaster.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy.dn((PriorityPassMaster) e, 0, i, map));
        }
        if (superclass.equals(PriorityPassCancelEntitlement.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassCancelEntitlementRealmProxy.cn((PriorityPassCancelEntitlement) e, 0, i, map));
        }
        if (superclass.equals(PremierAccessSelectionTime.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy.in((PremierAccessSelectionTime) e, 0, i, map));
        }
        if (superclass.equals(PremierAccessOfferOption.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy.fn((PremierAccessOfferOption) e, 0, i, map));
        }
        if (superclass.equals(PremierAccessMasterV3.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy.dn((PremierAccessMasterV3) e, 0, i, map));
        }
        if (superclass.equals(PremierAccessMasterByCategoryV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy.fn((PremierAccessMasterByCategoryV2) e, 0, i, map));
        }
        if (superclass.equals(PremierAccessEntitlementV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy.gn((PremierAccessEntitlementV2) e, 0, i, map));
        }
        if (superclass.equals(PremierAccessContentV3.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy.sn((PremierAccessContentV3) e, 0, i, map));
        }
        if (superclass.equals(PremierAccessAvailableFacility.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy.en((PremierAccessAvailableFacility) e, 0, i, map));
        }
        if (superclass.equals(PhotoShippingAddress.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoShippingAddressRealmProxy.kn((PhotoShippingAddress) e, 0, i, map));
        }
        if (superclass.equals(PhotoProduct.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy.gn((PhotoProduct) e, 0, i, map));
        }
        if (superclass.equals(PhotoPrice.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy.gn((PhotoPrice) e, 0, i, map));
        }
        if (superclass.equals(PhotoPaymentResult.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy.fn((PhotoPaymentResult) e, 0, i, map));
        }
        if (superclass.equals(PhotoPaymentConvenienceStore.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy.fn((PhotoPaymentConvenienceStore) e, 0, i, map));
        }
        if (superclass.equals(PhotoOrderItem.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy.gn((PhotoOrderItem) e, 0, i, map));
        }
        if (superclass.equals(PhotoOrderHistory.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy.sn((PhotoOrderHistory) e, 0, i, map));
        }
        if (superclass.equals(PhotoImageV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy.vn((PhotoImageV2) e, 0, i, map));
        }
        if (superclass.equals(PhotoHistoryShippingAddress.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy.kn((PhotoHistoryShippingAddress) e, 0, i, map));
        }
        if (superclass.equals(PhotoHistoryBillingAddress.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy.ln((PhotoHistoryBillingAddress) e, 0, i, map));
        }
        if (superclass.equals(PhotoFacility.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy.en((PhotoFacility) e, 0, i, map));
        }
        if (superclass.equals(PhotoDeliveryTimeBand.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy.fn((PhotoDeliveryTimeBand) e, 0, i, map));
        }
        if (superclass.equals(PhotoCareerCharSet.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy.fn((PhotoCareerCharSet) e, 0, i, map));
        }
        if (superclass.equals(PhotoBillingAddress.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PhotoBillingAddressRealmProxy.ln((PhotoBillingAddress) e, 0, i, map));
        }
        if (superclass.equals(PartyGroupMember.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy.ln((PartyGroupMember) e, 0, i, map));
        }
        if (superclass.equals(PartyGroup.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.fn((PartyGroup) e, 0, i, map));
        }
        if (superclass.equals(ParkScheduleV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy.gn((ParkScheduleV2) e, 0, i, map));
        }
        if (superclass.equals(ParkOutArea.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.dn((ParkOutArea) e, 0, i, map));
        }
        if (superclass.equals(ParkOperationCalendar.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ParkOperationCalendarRealmProxy.ln((ParkOperationCalendar) e, 0, i, map));
        }
        if (superclass.equals(ParkAreaCoordinateV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ParkAreaCoordinateV2RealmProxy.hn((ParkAreaCoordinateV2) e, 0, i, map));
        }
        if (superclass.equals(OnlineCheckinReserver.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy.in((OnlineCheckinReserver) e, 0, i, map));
        }
        if (superclass.equals(OnlineCheckinNotice.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinNoticeRealmProxy.fn((OnlineCheckinNotice) e, 0, i, map));
        }
        if (superclass.equals(OnlineCheckinGuide.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy.in((OnlineCheckinGuide) e, 0, i, map));
        }
        if (superclass.equals(OnlineCheckinGroup.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy.hn((OnlineCheckinGroup) e, 0, i, map));
        }
        if (superclass.equals(OnlineCheckinAssignedMember.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.kn((OnlineCheckinAssignedMember) e, 0, i, map));
        }
        if (superclass.equals(OnlineCheckinAssignMember.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignMemberRealmProxy.dn((OnlineCheckinAssignMember) e, 0, i, map));
        }
        if (superclass.equals(NehopsHotelRoom.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy.fn((NehopsHotelRoom) e, 0, i, map));
        }
        if (superclass.equals(NehopsHotelReservation.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy.rn((NehopsHotelReservation) e, 0, i, map));
        }
        if (superclass.equals(MobileOrderOrderInfo.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy.gn((MobileOrderOrderInfo) e, 0, i, map));
        }
        if (superclass.equals(MobileOrderAvailableInfo.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy.hn((MobileOrderAvailableInfo) e, 0, i, map));
        }
        if (superclass.equals(MeetingPlace.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy.cn((MeetingPlace) e, 0, i, map));
        }
        if (superclass.equals(MeasureMasterV4.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy.dn((MeasureMasterV4) e, 0, i, map));
        }
        if (superclass.equals(MeasureMasterByCategory.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy.gn((MeasureMasterByCategory) e, 0, i, map));
        }
        if (superclass.equals(InformationV4.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy.fn((InformationV4) e, 0, i, map));
        }
        if (superclass.equals(HotelSpot.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.mn((HotelSpot) e, 0, i, map));
        }
        if (superclass.equals(HotelRoomOption.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy.cn((HotelRoomOption) e, 0, i, map));
        }
        if (superclass.equals(HotelRoomGuideRouteStep.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy.jn((HotelRoomGuideRouteStep) e, 0, i, map));
        }
        if (superclass.equals(HotelRoomGuideRoute.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy.fn((HotelRoomGuideRoute) e, 0, i, map));
        }
        if (superclass.equals(HotelRoom.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy.gn((HotelRoom) e, 0, i, map));
        }
        if (superclass.equals(HotelReservationV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy.un((HotelReservationV2) e, 0, i, map));
        }
        if (superclass.equals(GuideTourReservationV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy.rn((GuideTourReservationV2) e, 0, i, map));
        }
        if (superclass.equals(GreetingSchedule.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.gn((GreetingSchedule) e, 0, i, map));
        }
        if (superclass.equals(GreetingReservationV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_GreetingReservationV2RealmProxy.sn((GreetingReservationV2) e, 0, i, map));
        }
        if (superclass.equals(GreetingOperatingV5.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy.kn((GreetingOperatingV5) e, 0, i, map));
        }
        if (superclass.equals(GreetingOperatingHour.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.hn((GreetingOperatingHour) e, 0, i, map));
        }
        if (superclass.equals(GreetingConditionV5.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.mn((GreetingConditionV5) e, 0, i, map));
        }
        if (superclass.equals(Greeting.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy.qn((Greeting) e, 0, i, map));
        }
        if (superclass.equals(FutureMultiAssignedMember.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy.in((FutureMultiAssignedMember) e, 0, i, map));
        }
        if (superclass.equals(FutureMultiAssignableMember.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy.jn((FutureMultiAssignableMember) e, 0, i, map));
        }
        if (superclass.equals(FutureMultiAssignableGroup.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy.en((FutureMultiAssignableGroup) e, 0, i, map));
        }
        if (superclass.equals(FutureMultiAssignUser.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy.in((FutureMultiAssignUser) e, 0, i, map));
        }
        if (superclass.equals(FastPassStandardV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.jn((FastPassStandardV2) e, 0, i, map));
        }
        if (superclass.equals(FastPassStandardEntitlementV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy.fn((FastPassStandardEntitlementV2) e, 0, i, map));
        }
        if (superclass.equals(FastPassReSelectionFacility.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FastPassReSelectionFacilityRealmProxy.dn((FastPassReSelectionFacility) e, 0, i, map));
        }
        if (superclass.equals(FastPassNonStandardV3.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.on((FastPassNonStandardV3) e, 0, i, map));
        }
        if (superclass.equals(FastPassNonStandardEntitlementV3.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy.kn((FastPassNonStandardEntitlementV3) e, 0, i, map));
        }
        if (superclass.equals(FastPassNonStandardAvailableFacility.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy.gn((FastPassNonStandardAvailableFacility) e, 0, i, map));
        }
        if (superclass.equals(FastPassAvailableFacility.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy.dn((FastPassAvailableFacility) e, 0, i, map));
        }
        if (superclass.equals(FacilityScheduleAnnotaion.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.dn((FacilityScheduleAnnotaion) e, 0, i, map));
        }
        if (superclass.equals(FacilityFilterGroup.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy.hn((FacilityFilterGroup) e, 0, i, map));
        }
        if (superclass.equals(FacilityFilter.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy.in((FacilityFilter) e, 0, i, map));
        }
        if (superclass.equals(EventProgramType.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy.dn((EventProgramType) e, 0, i, map));
        }
        if (superclass.equals(EventProgram.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.gn((EventProgram) e, 0, i, map));
        }
        if (superclass.equals(EntryRequestTicketStatusInfo.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestTicketStatusInfoRealmProxy.gn((EntryRequestTicketStatusInfo) e, 0, i, map));
        }
        if (superclass.equals(EntryRequestSeatTypeInfo.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy.jn((EntryRequestSeatTypeInfo) e, 0, i, map));
        }
        if (superclass.equals(EntryRequestOfferOption.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy.fn((EntryRequestOfferOption) e, 0, i, map));
        }
        if (superclass.equals(EntryRequestOfferHistoryV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy.Sn((EntryRequestOfferHistoryV2) e, 0, i, map));
        }
        if (superclass.equals(EntryRequestOfferHistoryTicketInfo.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy.en((EntryRequestOfferHistoryTicketInfo) e, 0, i, map));
        }
        if (superclass.equals(EntryRequestOfferFastPass.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy.dn((EntryRequestOfferFastPass) e, 0, i, map));
        }
        if (superclass.equals(EntryRequestMasterV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy.en((EntryRequestMasterV2) e, 0, i, map));
        }
        if (superclass.equals(EntryRequestFacilityV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityV2RealmProxy.vn((EntryRequestFacilityV2) e, 0, i, map));
        }
        if (superclass.equals(EntryRequestFacilityStage.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy.nn((EntryRequestFacilityStage) e, 0, i, map));
        }
        if (superclass.equals(EntryRequestFacilityMaster.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy.Gn((EntryRequestFacilityMaster) e, 0, i, map));
        }
        if (superclass.equals(EntryRequestAreaInfo.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy.fn((EntryRequestAreaInfo) e, 0, i, map));
        }
        if (superclass.equals(EntertainmentType.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy.en((EntertainmentType) e, 0, i, map));
        }
        if (superclass.equals(EntertainmentSchedule.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.jn((EntertainmentSchedule) e, 0, i, map));
        }
        if (superclass.equals(EntertainmentOperatingV7.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy.nn((EntertainmentOperatingV7) e, 0, i, map));
        }
        if (superclass.equals(EntertainmentOperatingHour.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.gn((EntertainmentOperatingHour) e, 0, i, map));
        }
        if (superclass.equals(EntertainmentEffect.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.cn((EntertainmentEffect) e, 0, i, map));
        }
        if (superclass.equals(EntertainmentConditionV7.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.in((EntertainmentConditionV7) e, 0, i, map));
        }
        if (superclass.equals(Entertainment.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.xn((Entertainment) e, 0, i, map));
        }
        if (superclass.equals(ChildDetail.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy.en((ChildDetail) e, 0, i, map));
        }
        if (superclass.equals(CharacterSpecify.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy.en((CharacterSpecify) e, 0, i, map));
        }
        if (superclass.equals(CameramanOperatingV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy.jn((CameramanOperatingV2) e, 0, i, map));
        }
        if (superclass.equals(CameramanConditionV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.hn((CameramanConditionV2) e, 0, i, map));
        }
        if (superclass.equals(BbqReservationV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy.sn((BbqReservationV2) e, 0, i, map));
        }
        if (superclass.equals(Avatar.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_AvatarRealmProxy.en((Avatar) e, 0, i, map));
        }
        if (superclass.equals(AvailablePark.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy.fn((AvailablePark) e, 0, i, map));
        }
        if (superclass.equals(AttractionV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy.sn((AttractionV2) e, 0, i, map));
        }
        if (superclass.equals(AttractionType.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy.cn((AttractionType) e, 0, i, map));
        }
        if (superclass.equals(AttractionEffect.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.cn((AttractionEffect) e, 0, i, map));
        }
        if (superclass.equals(AttractionConditionV7.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.sn((AttractionConditionV7) e, 0, i, map));
        }
        if (superclass.equals(AttractionConditionOperatingV5.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy.kn((AttractionConditionOperatingV5) e, 0, i, map));
        }
        if (superclass.equals(Area.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.en((Area) e, 0, i, map));
        }
        if (superclass.equals(Announcement.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.dn((Announcement) e, 0, i, map));
        }
        if (superclass.equals(Actor.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy.dn((Actor) e, 0, i, map));
        }
        if (superclass.equals(Accessibility.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.dn((Accessibility) e, 0, i, map));
        }
        if (superclass.equals(TicketGroupResponseV3.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_TicketGroupResponseV3RealmProxy.dn((TicketGroupResponseV3) e, 0, i, map));
        }
        if (superclass.equals(StandbyPassSelectionTimeResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassSelectionTimeResponseRealmProxy.dn((StandbyPassSelectionTimeResponse) e, 0, i, map));
        }
        if (superclass.equals(StandbyPassOfferResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassOfferResponseRealmProxy.in((StandbyPassOfferResponse) e, 0, i, map));
        }
        if (superclass.equals(StandbyPassBookResponseV3.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassBookResponseV3RealmProxy.dn((StandbyPassBookResponseV3) e, 0, i, map));
        }
        if (superclass.equals(StandbyPassAvailableFacilityResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassAvailableFacilityResponseRealmProxy.dn((StandbyPassAvailableFacilityResponse) e, 0, i, map));
        }
        if (superclass.equals(SpotlightResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_SpotlightResponseRealmProxy.dn((SpotlightResponse) e, 0, i, map));
        }
        if (superclass.equals(SbpAttractionSelectionTimeResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionSelectionTimeResponseRealmProxy.dn((SbpAttractionSelectionTimeResponse) e, 0, i, map));
        }
        if (superclass.equals(SbpAttractionOffersResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionOffersResponseRealmProxy.gn((SbpAttractionOffersResponse) e, 0, i, map));
        }
        if (superclass.equals(SbpAttractionCancelEntitlementResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionCancelEntitlementResponseRealmProxy.dn((SbpAttractionCancelEntitlementResponse) e, 0, i, map));
        }
        if (superclass.equals(SbpAttractionBookOfferResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionBookOfferResponseRealmProxy.en((SbpAttractionBookOfferResponse) e, 0, i, map));
        }
        if (superclass.equals(ReservationHistoriesResponseV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_ReservationHistoriesResponseV2RealmProxy.mn((ReservationHistoriesResponseV2) e, 0, i, map));
        }
        if (superclass.equals(RegisterDeviceResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_RegisterDeviceResponseRealmProxy.dn((RegisterDeviceResponse) e, 0, i, map));
        }
        if (superclass.equals(RecommendFoodsResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_RecommendFoodsResponseRealmProxy.dn((RecommendFoodsResponse) e, 0, i, map));
        }
        if (superclass.equals(PriorityPassSelectionTimeResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassSelectionTimeResponseRealmProxy.en((PriorityPassSelectionTimeResponse) e, 0, i, map));
        }
        if (superclass.equals(PriorityPassOffersResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassOffersResponseRealmProxy.gn((PriorityPassOffersResponse) e, 0, i, map));
        }
        if (superclass.equals(PriorityPassCancelEntitlementResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassCancelEntitlementResponseRealmProxy.dn((PriorityPassCancelEntitlementResponse) e, 0, i, map));
        }
        if (superclass.equals(PriorityPassBookOfferResponseV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassBookOfferResponseV2RealmProxy.en((PriorityPassBookOfferResponseV2) e, 0, i, map));
        }
        if (superclass.equals(PhotoYamatoResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy.fn((PhotoYamatoResponse) e, 0, i, map));
        }
        if (superclass.equals(PhotoOrderResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderResponseRealmProxy.dn((PhotoOrderResponse) e, 0, i, map));
        }
        if (superclass.equals(PhotoOrderRegistResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderRegistResponseRealmProxy.jn((PhotoOrderRegistResponse) e, 0, i, map));
        }
        if (superclass.equals(PhotoOrderCheckoutResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutResponseRealmProxy.in((PhotoOrderCheckoutResponse) e, 0, i, map));
        }
        if (superclass.equals(PhotoOrderCheckoutAuthorizeResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutAuthorizeResponseRealmProxy.en((PhotoOrderCheckoutAuthorizeResponse) e, 0, i, map));
        }
        if (superclass.equals(PhotoOrderAuthorizeResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderAuthorizeResponseRealmProxy.gn((PhotoOrderAuthorizeResponse) e, 0, i, map));
        }
        if (superclass.equals(PhotoNewImageResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoNewImageResponseRealmProxy.en((PhotoNewImageResponse) e, 0, i, map));
        }
        if (superclass.equals(PhotoMasterResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoMasterResponseRealmProxy.gn((PhotoMasterResponse) e, 0, i, map));
        }
        if (superclass.equals(PhotoGetPhotosResponseV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetPhotosResponseV2RealmProxy.en((PhotoGetPhotosResponseV2) e, 0, i, map));
        }
        if (superclass.equals(PhotoGetKeyResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetKeyResponseRealmProxy.en((PhotoGetKeyResponse) e, 0, i, map));
        }
        if (superclass.equals(PhotoCvsResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy.fn((PhotoCvsResponse) e, 0, i, map));
        }
        if (superclass.equals(PhotoAtmResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy.gn((PhotoAtmResponse) e, 0, i, map));
        }
        if (superclass.equals(PhotoAddressResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAddressResponseRealmProxy.hn((PhotoAddressResponse) e, 0, i, map));
        }
        if (superclass.equals(PartyGroupResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupResponseRealmProxy.dn((PartyGroupResponse) e, 0, i, map));
        }
        if (superclass.equals(PartyGroupListResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupListResponseRealmProxy.dn((PartyGroupListResponse) e, 0, i, map));
        }
        if (superclass.equals(PartyGroupInvitationResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupInvitationResponseRealmProxy.dn((PartyGroupInvitationResponse) e, 0, i, map));
        }
        if (superclass.equals(ParkConditionResponseV3.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_ParkConditionResponseV3RealmProxy.fn((ParkConditionResponseV3) e, 0, i, map));
        }
        if (superclass.equals(OnlineCheckinGroupResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupResponseRealmProxy.dn((OnlineCheckinGroupResponse) e, 0, i, map));
        }
        if (superclass.equals(OnlineCheckinGroupRegistrationResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupRegistrationResponseRealmProxy.dn((OnlineCheckinGroupRegistrationResponse) e, 0, i, map));
        }
        if (superclass.equals(MobileOrderGetOrderResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderGetOrderResponseRealmProxy.dn((MobileOrderGetOrderResponse) e, 0, i, map));
        }
        if (superclass.equals(MobileOrderAvailableTicketResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderAvailableTicketResponseRealmProxy.dn((MobileOrderAvailableTicketResponse) e, 0, i, map));
        }
        if (superclass.equals(InformationResponseV4.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_InformationResponseV4RealmProxy.en((InformationResponseV4) e, 0, i, map));
        }
        if (superclass.equals(HolidayMasterResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_HolidayMasterResponseRealmProxy.dn((HolidayMasterResponse) e, 0, i, map));
        }
        if (superclass.equals(GetEntryRequestOfferHistoriesResponseV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_GetEntryRequestOfferHistoriesResponseV2RealmProxy.dn((GetEntryRequestOfferHistoriesResponseV2) e, 0, i, map));
        }
        if (superclass.equals(FutureMultiAssignResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_FutureMultiAssignResponseRealmProxy.fn((FutureMultiAssignResponse) e, 0, i, map));
        }
        if (superclass.equals(FastPassUpdateReasonResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassUpdateReasonResponseRealmProxy.dn((FastPassUpdateReasonResponse) e, 0, i, map));
        }
        if (superclass.equals(FastPassEntitlementResponseV6.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassEntitlementResponseV6RealmProxy.jn((FastPassEntitlementResponseV6) e, 0, i, map));
        }
        if (superclass.equals(FacilitySuspensionResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitySuspensionResponseRealmProxy.in((FacilitySuspensionResponse) e, 0, i, map));
        }
        if (superclass.equals(FacilityScheduleResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityScheduleResponseRealmProxy.gn((FacilityScheduleResponse) e, 0, i, map));
        }
        if (superclass.equals(FacilityFilterResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityFilterResponseRealmProxy.dn((FacilityFilterResponse) e, 0, i, map));
        }
        if (superclass.equals(FacilityConditionResponseV7.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityConditionResponseV7RealmProxy.in((FacilityConditionResponseV7) e, 0, i, map));
        }
        if (superclass.equals(FacilitiesResponseV4.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitiesResponseV4RealmProxy.ln((FacilitiesResponseV4) e, 0, i, map));
        }
        if (superclass.equals(EntryRequestOfferResponseV2.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferResponseV2RealmProxy.kn((EntryRequestOfferResponseV2) e, 0, i, map));
        }
        if (superclass.equals(EntryRequestOfferPreparationResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferPreparationResponseRealmProxy.en((EntryRequestOfferPreparationResponse) e, 0, i, map));
        }
        if (superclass.equals(CreditCardResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_CreditCardResponseRealmProxy.fn((CreditCardResponse) e, 0, i, map));
        }
        if (superclass.equals(ApplicationUpdateResponse.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationUpdateResponseRealmProxy.dn((ApplicationUpdateResponse) e, 0, i, map));
        }
        if (superclass.equals(ApplicationGeneralMasterResponseV8.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationGeneralMasterResponseV8RealmProxy.hn((ApplicationGeneralMasterResponseV8) e, 0, i, map));
        }
        if (superclass.equals(PremierAccessCheckBeforeRequest.class)) {
            return (E) superclass.cast(jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy.gn((PremierAccessCheckBeforeRequest) e, 0, i, map));
        }
        throw io.realm.internal.p.i(superclass);
    }

    @Override // io.realm.internal.p
    public Class<? extends Z> g(String str) {
        io.realm.internal.p.b(str);
        if (str.equals("RealmString")) {
            return RealmString.class;
        }
        if (str.equals("RealmLong")) {
            return RealmLong.class;
        }
        if (str.equals("RealmInt")) {
            return RealmInt.class;
        }
        if (str.equals("RealmDouble")) {
            return RealmDouble.class;
        }
        if (str.equals("UserInfoRealmObject")) {
            return UserInfoRealmObject.class;
        }
        if (str.equals("SmartKeyRealmObject")) {
            return SmartKeyRealmObject.class;
        }
        if (str.equals("RadioNodeTokenRealmObject")) {
            return RadioNodeTokenRealmObject.class;
        }
        if (str.equals("PushNotificationNewsRealmObject")) {
            return PushNotificationNewsRealmObject.class;
        }
        if (str.equals("OnlineCheckInNoticeInfo")) {
            return OnlineCheckInNoticeInfo.class;
        }
        if (str.equals("NewsRealmObject")) {
            return NewsRealmObject.class;
        }
        if (str.equals("LatestLatLng")) {
            return LatestLatLng.class;
        }
        if (str.equals("LastModifiedRealmObject")) {
            return LastModifiedRealmObject.class;
        }
        if (str.equals("ETagRealmObject")) {
            return ETagRealmObject.class;
        }
        if (str.equals("AvatarImageRealmObject")) {
            return AvatarImageRealmObject.class;
        }
        if (str.equals("AuthRealmObject")) {
            return AuthRealmObject.class;
        }
        if (str.equals("ViewingLocation")) {
            return ViewingLocation.class;
        }
        if (str.equals("Venue")) {
            return Venue.class;
        }
        if (str.equals("Url")) {
            return Url.class;
        }
        if (str.equals("UpdateTicketGroupUseDate")) {
            return UpdateTicketGroupUseDate.class;
        }
        if (str.equals("TimeDivision")) {
            return TimeDivision.class;
        }
        if (str.equals("TicketUsedStatusResponseV3")) {
            return TicketUsedStatusResponseV3.class;
        }
        if (str.equals("TicketStatus")) {
            return TicketStatus.class;
        }
        if (str.equals("TicketSaleCondition")) {
            return TicketSaleCondition.class;
        }
        if (str.equals("TicketReservationV2")) {
            return TicketReservationV2.class;
        }
        if (str.equals("TicketInfoV7")) {
            return TicketInfoV7.class;
        }
        if (str.equals("TicketGroupV3")) {
            return TicketGroupV3.class;
        }
        if (str.equals("TicketGroupTicketV3")) {
            return TicketGroupTicketV3.class;
        }
        if (str.equals("Tag")) {
            return Tag.class;
        }
        if (str.equals("SuspensionAnnotaion")) {
            return SuspensionAnnotaion.class;
        }
        if (str.equals("Suspension")) {
            return Suspension.class;
        }
        if (str.equals("Station")) {
            return Station.class;
        }
        if (str.equals("StandbyPassSelectionTime")) {
            return StandbyPassSelectionTime.class;
        }
        if (str.equals("StandbyPassMaster")) {
            return StandbyPassMaster.class;
        }
        if (str.equals("StandbyPassHourlyAvailability")) {
            return StandbyPassHourlyAvailability.class;
        }
        if (str.equals("StandbyPassCategory")) {
            return StandbyPassCategory.class;
        }
        if (str.equals("StandbyPassCancelEntitlement")) {
            return StandbyPassCancelEntitlement.class;
        }
        if (str.equals("StandbyPassAvailableSlot")) {
            return StandbyPassAvailableSlot.class;
        }
        if (str.equals("StandbyPassAvailableFacility")) {
            return StandbyPassAvailableFacility.class;
        }
        if (str.equals("SpotlightButton")) {
            return SpotlightButton.class;
        }
        if (str.equals("SpotlightBanner")) {
            return SpotlightBanner.class;
        }
        if (str.equals("Spotlight")) {
            return Spotlight.class;
        }
        if (str.equals("SpecifiedUseDate")) {
            return SpecifiedUseDate.class;
        }
        if (str.equals("SnapPhotoOperatingV5")) {
            return SnapPhotoOperatingV5.class;
        }
        if (str.equals("SnapPhotoConditionV5")) {
            return SnapPhotoConditionV5.class;
        }
        if (str.equals("SnapPhoto")) {
            return SnapPhoto.class;
        }
        if (str.equals("ShowRestaurantReservationV2")) {
            return ShowRestaurantReservationV2.class;
        }
        if (str.equals("ShowReservationV2")) {
            return ShowReservationV2.class;
        }
        if (str.equals("ShopProduct")) {
            return ShopProduct.class;
        }
        if (str.equals("ShopConditionV5")) {
            return ShopConditionV5.class;
        }
        if (str.equals("ShopConditionOperatingV5")) {
            return ShopConditionOperatingV5.class;
        }
        if (str.equals("ShopCategory")) {
            return ShopCategory.class;
        }
        if (str.equals("Shop")) {
            return Shop.class;
        }
        if (str.equals("ServiceSpotType")) {
            return ServiceSpotType.class;
        }
        if (str.equals("ServiceSpot")) {
            return ServiceSpot.class;
        }
        if (str.equals("SeatImage")) {
            return SeatImage.class;
        }
        if (str.equals("SbpAttractionSelectionTime")) {
            return SbpAttractionSelectionTime.class;
        }
        if (str.equals("SbpAttractionOffer")) {
            return SbpAttractionOffer.class;
        }
        if (str.equals("Restriction")) {
            return Restriction.class;
        }
        if (str.equals("RestaurantType")) {
            return RestaurantType.class;
        }
        if (str.equals("RestaurantReservationV2")) {
            return RestaurantReservationV2.class;
        }
        if (str.equals("RestaurantPrice")) {
            return RestaurantPrice.class;
        }
        if (str.equals("RestaurantOption")) {
            return RestaurantOption.class;
        }
        if (str.equals("RestaurantOperatingV5")) {
            return RestaurantOperatingV5.class;
        }
        if (str.equals("RestaurantConditionV5")) {
            return RestaurantConditionV5.class;
        }
        if (str.equals("RestaurantCategory")) {
            return RestaurantCategory.class;
        }
        if (str.equals("Restaurant")) {
            return Restaurant.class;
        }
        if (str.equals("RecommendFoodsSalesFacility")) {
            return RecommendFoodsSalesFacility.class;
        }
        if (str.equals("RecommendFoodsPriceRange")) {
            return RecommendFoodsPriceRange.class;
        }
        if (str.equals("RecommendFoodsPriceInfo")) {
            return RecommendFoodsPriceInfo.class;
        }
        if (str.equals("RecommendFoodsPrice")) {
            return RecommendFoodsPrice.class;
        }
        if (str.equals("RecommendFoodsInfo")) {
            return RecommendFoodsInfo.class;
        }
        if (str.equals("ProgramReservationV2")) {
            return ProgramReservationV2.class;
        }
        if (str.equals("PriorityPassSelectionTime")) {
            return PriorityPassSelectionTime.class;
        }
        if (str.equals("PriorityPassOffer")) {
            return PriorityPassOffer.class;
        }
        if (str.equals("PriorityPassMasterByCategory")) {
            return PriorityPassMasterByCategory.class;
        }
        if (str.equals("PriorityPassMaster")) {
            return PriorityPassMaster.class;
        }
        if (str.equals("PriorityPassCancelEntitlement")) {
            return PriorityPassCancelEntitlement.class;
        }
        if (str.equals("PremierAccessSelectionTime")) {
            return PremierAccessSelectionTime.class;
        }
        if (str.equals("PremierAccessOfferOption")) {
            return PremierAccessOfferOption.class;
        }
        if (str.equals("PremierAccessMasterV3")) {
            return PremierAccessMasterV3.class;
        }
        if (str.equals("PremierAccessMasterByCategoryV2")) {
            return PremierAccessMasterByCategoryV2.class;
        }
        if (str.equals("PremierAccessEntitlementV2")) {
            return PremierAccessEntitlementV2.class;
        }
        if (str.equals("PremierAccessContentV3")) {
            return PremierAccessContentV3.class;
        }
        if (str.equals("PremierAccessAvailableFacility")) {
            return PremierAccessAvailableFacility.class;
        }
        if (str.equals("PhotoShippingAddress")) {
            return PhotoShippingAddress.class;
        }
        if (str.equals("PhotoProduct")) {
            return PhotoProduct.class;
        }
        if (str.equals("PhotoPrice")) {
            return PhotoPrice.class;
        }
        if (str.equals("PhotoPaymentResult")) {
            return PhotoPaymentResult.class;
        }
        if (str.equals("PhotoPaymentConvenienceStore")) {
            return PhotoPaymentConvenienceStore.class;
        }
        if (str.equals("PhotoOrderItem")) {
            return PhotoOrderItem.class;
        }
        if (str.equals("PhotoOrderHistory")) {
            return PhotoOrderHistory.class;
        }
        if (str.equals("PhotoImageV2")) {
            return PhotoImageV2.class;
        }
        if (str.equals("PhotoHistoryShippingAddress")) {
            return PhotoHistoryShippingAddress.class;
        }
        if (str.equals("PhotoHistoryBillingAddress")) {
            return PhotoHistoryBillingAddress.class;
        }
        if (str.equals("PhotoFacility")) {
            return PhotoFacility.class;
        }
        if (str.equals("PhotoDeliveryTimeBand")) {
            return PhotoDeliveryTimeBand.class;
        }
        if (str.equals("PhotoCareerCharSet")) {
            return PhotoCareerCharSet.class;
        }
        if (str.equals("PhotoBillingAddress")) {
            return PhotoBillingAddress.class;
        }
        if (str.equals("PartyGroupMember")) {
            return PartyGroupMember.class;
        }
        if (str.equals("PartyGroup")) {
            return PartyGroup.class;
        }
        if (str.equals("ParkScheduleV2")) {
            return ParkScheduleV2.class;
        }
        if (str.equals("ParkOutArea")) {
            return ParkOutArea.class;
        }
        if (str.equals("ParkOperationCalendar")) {
            return ParkOperationCalendar.class;
        }
        if (str.equals("ParkAreaCoordinateV2")) {
            return ParkAreaCoordinateV2.class;
        }
        if (str.equals("OnlineCheckinReserver")) {
            return OnlineCheckinReserver.class;
        }
        if (str.equals("OnlineCheckinNotice")) {
            return OnlineCheckinNotice.class;
        }
        if (str.equals("OnlineCheckinGuide")) {
            return OnlineCheckinGuide.class;
        }
        if (str.equals("OnlineCheckinGroup")) {
            return OnlineCheckinGroup.class;
        }
        if (str.equals("OnlineCheckinAssignedMember")) {
            return OnlineCheckinAssignedMember.class;
        }
        if (str.equals("OnlineCheckinAssignMember")) {
            return OnlineCheckinAssignMember.class;
        }
        if (str.equals("NehopsHotelRoom")) {
            return NehopsHotelRoom.class;
        }
        if (str.equals("NehopsHotelReservation")) {
            return NehopsHotelReservation.class;
        }
        if (str.equals("MobileOrderOrderInfo")) {
            return MobileOrderOrderInfo.class;
        }
        if (str.equals("MobileOrderAvailableInfo")) {
            return MobileOrderAvailableInfo.class;
        }
        if (str.equals("MeetingPlace")) {
            return MeetingPlace.class;
        }
        if (str.equals("MeasureMasterV4")) {
            return MeasureMasterV4.class;
        }
        if (str.equals("MeasureMasterByCategory")) {
            return MeasureMasterByCategory.class;
        }
        if (str.equals("InformationV4")) {
            return InformationV4.class;
        }
        if (str.equals("HotelSpot")) {
            return HotelSpot.class;
        }
        if (str.equals("HotelRoomOption")) {
            return HotelRoomOption.class;
        }
        if (str.equals("HotelRoomGuideRouteStep")) {
            return HotelRoomGuideRouteStep.class;
        }
        if (str.equals("HotelRoomGuideRoute")) {
            return HotelRoomGuideRoute.class;
        }
        if (str.equals("HotelRoom")) {
            return HotelRoom.class;
        }
        if (str.equals("HotelReservationV2")) {
            return HotelReservationV2.class;
        }
        if (str.equals("GuideTourReservationV2")) {
            return GuideTourReservationV2.class;
        }
        if (str.equals("GreetingSchedule")) {
            return GreetingSchedule.class;
        }
        if (str.equals("GreetingReservationV2")) {
            return GreetingReservationV2.class;
        }
        if (str.equals("GreetingOperatingV5")) {
            return GreetingOperatingV5.class;
        }
        if (str.equals("GreetingOperatingHour")) {
            return GreetingOperatingHour.class;
        }
        if (str.equals("GreetingConditionV5")) {
            return GreetingConditionV5.class;
        }
        if (str.equals("Greeting")) {
            return Greeting.class;
        }
        if (str.equals("FutureMultiAssignedMember")) {
            return FutureMultiAssignedMember.class;
        }
        if (str.equals("FutureMultiAssignableMember")) {
            return FutureMultiAssignableMember.class;
        }
        if (str.equals("FutureMultiAssignableGroup")) {
            return FutureMultiAssignableGroup.class;
        }
        if (str.equals("FutureMultiAssignUser")) {
            return FutureMultiAssignUser.class;
        }
        if (str.equals("FastPassStandardV2")) {
            return FastPassStandardV2.class;
        }
        if (str.equals("FastPassStandardEntitlementV2")) {
            return FastPassStandardEntitlementV2.class;
        }
        if (str.equals("FastPassReSelectionFacility")) {
            return FastPassReSelectionFacility.class;
        }
        if (str.equals("FastPassNonStandardV3")) {
            return FastPassNonStandardV3.class;
        }
        if (str.equals("FastPassNonStandardEntitlementV3")) {
            return FastPassNonStandardEntitlementV3.class;
        }
        if (str.equals("FastPassNonStandardAvailableFacility")) {
            return FastPassNonStandardAvailableFacility.class;
        }
        if (str.equals("FastPassAvailableFacility")) {
            return FastPassAvailableFacility.class;
        }
        if (str.equals("FacilityScheduleAnnotaion")) {
            return FacilityScheduleAnnotaion.class;
        }
        if (str.equals("FacilityFilterGroup")) {
            return FacilityFilterGroup.class;
        }
        if (str.equals("FacilityFilter")) {
            return FacilityFilter.class;
        }
        if (str.equals("EventProgramType")) {
            return EventProgramType.class;
        }
        if (str.equals("EventProgram")) {
            return EventProgram.class;
        }
        if (str.equals("EntryRequestTicketStatusInfo")) {
            return EntryRequestTicketStatusInfo.class;
        }
        if (str.equals("EntryRequestSeatTypeInfo")) {
            return EntryRequestSeatTypeInfo.class;
        }
        if (str.equals("EntryRequestOfferOption")) {
            return EntryRequestOfferOption.class;
        }
        if (str.equals("EntryRequestOfferHistoryV2")) {
            return EntryRequestOfferHistoryV2.class;
        }
        if (str.equals("EntryRequestOfferHistoryTicketInfo")) {
            return EntryRequestOfferHistoryTicketInfo.class;
        }
        if (str.equals("EntryRequestOfferFastPass")) {
            return EntryRequestOfferFastPass.class;
        }
        if (str.equals("EntryRequestMasterV2")) {
            return EntryRequestMasterV2.class;
        }
        if (str.equals("EntryRequestFacilityV2")) {
            return EntryRequestFacilityV2.class;
        }
        if (str.equals("EntryRequestFacilityStage")) {
            return EntryRequestFacilityStage.class;
        }
        if (str.equals("EntryRequestFacilityMaster")) {
            return EntryRequestFacilityMaster.class;
        }
        if (str.equals("EntryRequestAreaInfo")) {
            return EntryRequestAreaInfo.class;
        }
        if (str.equals("EntertainmentType")) {
            return EntertainmentType.class;
        }
        if (str.equals("EntertainmentSchedule")) {
            return EntertainmentSchedule.class;
        }
        if (str.equals("EntertainmentOperatingV7")) {
            return EntertainmentOperatingV7.class;
        }
        if (str.equals("EntertainmentOperatingHour")) {
            return EntertainmentOperatingHour.class;
        }
        if (str.equals("EntertainmentEffect")) {
            return EntertainmentEffect.class;
        }
        if (str.equals("EntertainmentConditionV7")) {
            return EntertainmentConditionV7.class;
        }
        if (str.equals("Entertainment")) {
            return Entertainment.class;
        }
        if (str.equals("ChildDetail")) {
            return ChildDetail.class;
        }
        if (str.equals("CharacterSpecify")) {
            return CharacterSpecify.class;
        }
        if (str.equals("CameramanOperatingV2")) {
            return CameramanOperatingV2.class;
        }
        if (str.equals("CameramanConditionV2")) {
            return CameramanConditionV2.class;
        }
        if (str.equals("BbqReservationV2")) {
            return BbqReservationV2.class;
        }
        if (str.equals("Avatar")) {
            return Avatar.class;
        }
        if (str.equals("AvailablePark")) {
            return AvailablePark.class;
        }
        if (str.equals("AttractionV2")) {
            return AttractionV2.class;
        }
        if (str.equals("AttractionType")) {
            return AttractionType.class;
        }
        if (str.equals("AttractionEffect")) {
            return AttractionEffect.class;
        }
        if (str.equals("AttractionConditionV7")) {
            return AttractionConditionV7.class;
        }
        if (str.equals("AttractionConditionOperatingV5")) {
            return AttractionConditionOperatingV5.class;
        }
        if (str.equals("Area")) {
            return Area.class;
        }
        if (str.equals("Announcement")) {
            return Announcement.class;
        }
        if (str.equals("Actor")) {
            return Actor.class;
        }
        if (str.equals("Accessibility")) {
            return Accessibility.class;
        }
        if (str.equals("TicketGroupResponseV3")) {
            return TicketGroupResponseV3.class;
        }
        if (str.equals("StandbyPassSelectionTimeResponse")) {
            return StandbyPassSelectionTimeResponse.class;
        }
        if (str.equals("StandbyPassOfferResponse")) {
            return StandbyPassOfferResponse.class;
        }
        if (str.equals("StandbyPassBookResponseV3")) {
            return StandbyPassBookResponseV3.class;
        }
        if (str.equals("StandbyPassAvailableFacilityResponse")) {
            return StandbyPassAvailableFacilityResponse.class;
        }
        if (str.equals("SpotlightResponse")) {
            return SpotlightResponse.class;
        }
        if (str.equals("SbpAttractionSelectionTimeResponse")) {
            return SbpAttractionSelectionTimeResponse.class;
        }
        if (str.equals("SbpAttractionOffersResponse")) {
            return SbpAttractionOffersResponse.class;
        }
        if (str.equals("SbpAttractionCancelEntitlementResponse")) {
            return SbpAttractionCancelEntitlementResponse.class;
        }
        if (str.equals("SbpAttractionBookOfferResponse")) {
            return SbpAttractionBookOfferResponse.class;
        }
        if (str.equals("ReservationHistoriesResponseV2")) {
            return ReservationHistoriesResponseV2.class;
        }
        if (str.equals("RegisterDeviceResponse")) {
            return RegisterDeviceResponse.class;
        }
        if (str.equals("RecommendFoodsResponse")) {
            return RecommendFoodsResponse.class;
        }
        if (str.equals("PriorityPassSelectionTimeResponse")) {
            return PriorityPassSelectionTimeResponse.class;
        }
        if (str.equals("PriorityPassOffersResponse")) {
            return PriorityPassOffersResponse.class;
        }
        if (str.equals("PriorityPassCancelEntitlementResponse")) {
            return PriorityPassCancelEntitlementResponse.class;
        }
        if (str.equals("PriorityPassBookOfferResponseV2")) {
            return PriorityPassBookOfferResponseV2.class;
        }
        if (str.equals("PhotoYamatoResponse")) {
            return PhotoYamatoResponse.class;
        }
        if (str.equals("PhotoOrderResponse")) {
            return PhotoOrderResponse.class;
        }
        if (str.equals("PhotoOrderRegistResponse")) {
            return PhotoOrderRegistResponse.class;
        }
        if (str.equals("PhotoOrderCheckoutResponse")) {
            return PhotoOrderCheckoutResponse.class;
        }
        if (str.equals("PhotoOrderCheckoutAuthorizeResponse")) {
            return PhotoOrderCheckoutAuthorizeResponse.class;
        }
        if (str.equals("PhotoOrderAuthorizeResponse")) {
            return PhotoOrderAuthorizeResponse.class;
        }
        if (str.equals("PhotoNewImageResponse")) {
            return PhotoNewImageResponse.class;
        }
        if (str.equals("PhotoMasterResponse")) {
            return PhotoMasterResponse.class;
        }
        if (str.equals("PhotoGetPhotosResponseV2")) {
            return PhotoGetPhotosResponseV2.class;
        }
        if (str.equals("PhotoGetKeyResponse")) {
            return PhotoGetKeyResponse.class;
        }
        if (str.equals("PhotoCvsResponse")) {
            return PhotoCvsResponse.class;
        }
        if (str.equals("PhotoAtmResponse")) {
            return PhotoAtmResponse.class;
        }
        if (str.equals("PhotoAddressResponse")) {
            return PhotoAddressResponse.class;
        }
        if (str.equals("PartyGroupResponse")) {
            return PartyGroupResponse.class;
        }
        if (str.equals("PartyGroupListResponse")) {
            return PartyGroupListResponse.class;
        }
        if (str.equals("PartyGroupInvitationResponse")) {
            return PartyGroupInvitationResponse.class;
        }
        if (str.equals("ParkConditionResponseV3")) {
            return ParkConditionResponseV3.class;
        }
        if (str.equals("OnlineCheckinGroupResponse")) {
            return OnlineCheckinGroupResponse.class;
        }
        if (str.equals("OnlineCheckinGroupRegistrationResponse")) {
            return OnlineCheckinGroupRegistrationResponse.class;
        }
        if (str.equals("MobileOrderGetOrderResponse")) {
            return MobileOrderGetOrderResponse.class;
        }
        if (str.equals("MobileOrderAvailableTicketResponse")) {
            return MobileOrderAvailableTicketResponse.class;
        }
        if (str.equals("InformationResponseV4")) {
            return InformationResponseV4.class;
        }
        if (str.equals("HolidayMasterResponse")) {
            return HolidayMasterResponse.class;
        }
        if (str.equals("GetEntryRequestOfferHistoriesResponseV2")) {
            return GetEntryRequestOfferHistoriesResponseV2.class;
        }
        if (str.equals("FutureMultiAssignResponse")) {
            return FutureMultiAssignResponse.class;
        }
        if (str.equals("FastPassUpdateReasonResponse")) {
            return FastPassUpdateReasonResponse.class;
        }
        if (str.equals("FastPassEntitlementResponseV6")) {
            return FastPassEntitlementResponseV6.class;
        }
        if (str.equals("FacilitySuspensionResponse")) {
            return FacilitySuspensionResponse.class;
        }
        if (str.equals("FacilityScheduleResponse")) {
            return FacilityScheduleResponse.class;
        }
        if (str.equals("FacilityFilterResponse")) {
            return FacilityFilterResponse.class;
        }
        if (str.equals("FacilityConditionResponseV7")) {
            return FacilityConditionResponseV7.class;
        }
        if (str.equals("FacilitiesResponseV4")) {
            return FacilitiesResponseV4.class;
        }
        if (str.equals("EntryRequestOfferResponseV2")) {
            return EntryRequestOfferResponseV2.class;
        }
        if (str.equals("EntryRequestOfferPreparationResponse")) {
            return EntryRequestOfferPreparationResponse.class;
        }
        if (str.equals("CreditCardResponse")) {
            return CreditCardResponse.class;
        }
        if (str.equals("ApplicationUpdateResponse")) {
            return ApplicationUpdateResponse.class;
        }
        if (str.equals("ApplicationGeneralMasterResponseV8")) {
            return ApplicationGeneralMasterResponseV8.class;
        }
        if (str.equals("PremierAccessCheckBeforeRequest")) {
            return PremierAccessCheckBeforeRequest.class;
        }
        throw io.realm.internal.p.j(str);
    }

    @Override // io.realm.internal.p
    public Map<Class<? extends Z>, OsObjectSchemaInfo> h() {
        HashMap map = new HashMap(236);
        map.put(RealmString.class, jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.fn());
        map.put(RealmLong.class, jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmLongRealmProxy.fn());
        map.put(RealmInt.class, jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmIntRealmProxy.fn());
        map.put(RealmDouble.class, jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmDoubleRealmProxy.fn());
        map.put(UserInfoRealmObject.class, jp_tokyodisneyresort_portalapp_domain_realm_UserInfoRealmObjectRealmProxy.qn());
        map.put(SmartKeyRealmObject.class, jp_tokyodisneyresort_portalapp_domain_realm_SmartKeyRealmObjectRealmProxy.Zn());
        map.put(RadioNodeTokenRealmObject.class, jp_tokyodisneyresort_portalapp_domain_realm_RadioNodeTokenRealmObjectRealmProxy.kn());
        map.put(PushNotificationNewsRealmObject.class, jp_tokyodisneyresort_portalapp_domain_realm_PushNotificationNewsRealmObjectRealmProxy.qn());
        map.put(OnlineCheckInNoticeInfo.class, jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy.nn());
        map.put(NewsRealmObject.class, jp_tokyodisneyresort_portalapp_domain_realm_NewsRealmObjectRealmProxy.wn());
        map.put(LatestLatLng.class, jp_tokyodisneyresort_portalapp_domain_realm_LatestLatLngRealmProxy.in());
        map.put(LastModifiedRealmObject.class, jp_tokyodisneyresort_portalapp_domain_realm_LastModifiedRealmObjectRealmProxy.jn());
        map.put(ETagRealmObject.class, jp_tokyodisneyresort_portalapp_domain_realm_ETagRealmObjectRealmProxy.jn());
        map.put(AvatarImageRealmObject.class, jp_tokyodisneyresort_portalapp_domain_realm_AvatarImageRealmObjectRealmProxy.gn());
        map.put(AuthRealmObject.class, jp_tokyodisneyresort_portalapp_domain_realm_AuthRealmObjectRealmProxy.mn());
        map.put(ViewingLocation.class, jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.en());
        map.put(Venue.class, jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy.en());
        map.put(Url.class, jp_tokyodisneyresort_portalapp_domain_data_UrlRealmProxy.gn());
        map.put(UpdateTicketGroupUseDate.class, jp_tokyodisneyresort_portalapp_domain_data_UpdateTicketGroupUseDateRealmProxy.gn());
        map.put(TimeDivision.class, jp_tokyodisneyresort_portalapp_domain_data_TimeDivisionRealmProxy.fn());
        map.put(TicketUsedStatusResponseV3.class, jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy.ln());
        map.put(TicketStatus.class, jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy.gn());
        map.put(TicketSaleCondition.class, jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy.gn());
        map.put(TicketReservationV2.class, jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy.sn());
        map.put(TicketInfoV7.class, jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy.xo());
        map.put(TicketGroupV3.class, jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy.in());
        map.put(TicketGroupTicketV3.class, jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy.jn());
        map.put(Tag.class, jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.en());
        map.put(SuspensionAnnotaion.class, jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy.fn());
        map.put(Suspension.class, jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.in());
        map.put(Station.class, jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy.on());
        map.put(StandbyPassSelectionTime.class, jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy.fn());
        map.put(StandbyPassMaster.class, jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy.fn());
        map.put(StandbyPassHourlyAvailability.class, jp_tokyodisneyresort_portalapp_domain_data_StandbyPassHourlyAvailabilityRealmProxy.gn());
        map.put(StandbyPassCategory.class, jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy.gn());
        map.put(StandbyPassCancelEntitlement.class, jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCancelEntitlementRealmProxy.en());
        map.put(StandbyPassAvailableSlot.class, jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableSlotRealmProxy.gn());
        map.put(StandbyPassAvailableFacility.class, jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableFacilityRealmProxy.gn());
        map.put(SpotlightButton.class, jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy.in());
        map.put(SpotlightBanner.class, jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy.gn());
        map.put(Spotlight.class, jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy.kn());
        map.put(SpecifiedUseDate.class, jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy.gn());
        map.put(SnapPhotoOperatingV5.class, jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy.kn());
        map.put(SnapPhotoConditionV5.class, jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.mn());
        map.put(SnapPhoto.class, jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy.pn());
        map.put(ShowRestaurantReservationV2.class, jp_tokyodisneyresort_portalapp_domain_data_ShowRestaurantReservationV2RealmProxy.xn());
        map.put(ShowReservationV2.class, jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy.xn());
        map.put(ShopProduct.class, jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.en());
        map.put(ShopConditionV5.class, jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.pn());
        map.put(ShopConditionOperatingV5.class, jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy.mn());
        map.put(ShopCategory.class, jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.en());
        map.put(Shop.class, jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.wn());
        map.put(ServiceSpotType.class, jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy.gn());
        map.put(ServiceSpot.class, jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.sn());
        map.put(SeatImage.class, jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy.gn());
        map.put(SbpAttractionSelectionTime.class, jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.on());
        map.put(SbpAttractionOffer.class, jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionOfferRealmProxy.in());
        map.put(Restriction.class, jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.hn());
        map.put(RestaurantType.class, jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy.hn());
        map.put(RestaurantReservationV2.class, jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy.wn());
        map.put(RestaurantPrice.class, jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.hn());
        map.put(RestaurantOption.class, jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy.en());
        map.put(RestaurantOperatingV5.class, jp_tokyodisneyresort_portalapp_domain_data_RestaurantOperatingV5RealmProxy.mn());
        map.put(RestaurantConditionV5.class, jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.pn());
        map.put(RestaurantCategory.class, jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.gn());
        map.put(Restaurant.class, jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.An());
        map.put(RecommendFoodsSalesFacility.class, jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy.fn());
        map.put(RecommendFoodsPriceRange.class, jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy.gn());
        map.put(RecommendFoodsPriceInfo.class, jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy.ln());
        map.put(RecommendFoodsPrice.class, jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.fn());
        map.put(RecommendFoodsInfo.class, jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy.mn());
        map.put(ProgramReservationV2.class, jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy.rn());
        map.put(PriorityPassSelectionTime.class, jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.mn());
        map.put(PriorityPassOffer.class, jp_tokyodisneyresort_portalapp_domain_data_PriorityPassOfferRealmProxy.in());
        map.put(PriorityPassMasterByCategory.class, jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy.gn());
        map.put(PriorityPassMaster.class, jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy.fn());
        map.put(PriorityPassCancelEntitlement.class, jp_tokyodisneyresort_portalapp_domain_data_PriorityPassCancelEntitlementRealmProxy.en());
        map.put(PremierAccessSelectionTime.class, jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy.kn());
        map.put(PremierAccessOfferOption.class, jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy.hn());
        map.put(PremierAccessMasterV3.class, jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy.fn());
        map.put(PremierAccessMasterByCategoryV2.class, jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy.hn());
        map.put(PremierAccessEntitlementV2.class, jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy.in());
        map.put(PremierAccessContentV3.class, jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy.un());
        map.put(PremierAccessAvailableFacility.class, jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy.gn());
        map.put(PhotoShippingAddress.class, jp_tokyodisneyresort_portalapp_domain_data_PhotoShippingAddressRealmProxy.mn());
        map.put(PhotoProduct.class, jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy.in());
        map.put(PhotoPrice.class, jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy.in());
        map.put(PhotoPaymentResult.class, jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy.hn());
        map.put(PhotoPaymentConvenienceStore.class, jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy.hn());
        map.put(PhotoOrderItem.class, jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy.in());
        map.put(PhotoOrderHistory.class, jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy.un());
        map.put(PhotoImageV2.class, jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy.xn());
        map.put(PhotoHistoryShippingAddress.class, jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy.mn());
        map.put(PhotoHistoryBillingAddress.class, jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy.nn());
        map.put(PhotoFacility.class, jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy.gn());
        map.put(PhotoDeliveryTimeBand.class, jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy.hn());
        map.put(PhotoCareerCharSet.class, jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy.hn());
        map.put(PhotoBillingAddress.class, jp_tokyodisneyresort_portalapp_domain_data_PhotoBillingAddressRealmProxy.nn());
        map.put(PartyGroupMember.class, jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy.nn());
        map.put(PartyGroup.class, jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.hn());
        map.put(ParkScheduleV2.class, jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy.in());
        map.put(ParkOutArea.class, jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.fn());
        map.put(ParkOperationCalendar.class, jp_tokyodisneyresort_portalapp_domain_data_ParkOperationCalendarRealmProxy.nn());
        map.put(ParkAreaCoordinateV2.class, jp_tokyodisneyresort_portalapp_domain_data_ParkAreaCoordinateV2RealmProxy.jn());
        map.put(OnlineCheckinReserver.class, jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy.kn());
        map.put(OnlineCheckinNotice.class, jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinNoticeRealmProxy.hn());
        map.put(OnlineCheckinGuide.class, jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy.kn());
        map.put(OnlineCheckinGroup.class, jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy.jn());
        map.put(OnlineCheckinAssignedMember.class, jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.mn());
        map.put(OnlineCheckinAssignMember.class, jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignMemberRealmProxy.fn());
        map.put(NehopsHotelRoom.class, jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy.hn());
        map.put(NehopsHotelReservation.class, jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy.tn());
        map.put(MobileOrderOrderInfo.class, jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy.in());
        map.put(MobileOrderAvailableInfo.class, jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy.jn());
        map.put(MeetingPlace.class, jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy.en());
        map.put(MeasureMasterV4.class, jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy.fn());
        map.put(MeasureMasterByCategory.class, jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy.in());
        map.put(InformationV4.class, jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy.hn());
        map.put(HotelSpot.class, jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.on());
        map.put(HotelRoomOption.class, jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy.en());
        map.put(HotelRoomGuideRouteStep.class, jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy.ln());
        map.put(HotelRoomGuideRoute.class, jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy.hn());
        map.put(HotelRoom.class, jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy.in());
        map.put(HotelReservationV2.class, jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy.wn());
        map.put(GuideTourReservationV2.class, jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy.tn());
        map.put(GreetingSchedule.class, jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.in());
        map.put(GreetingReservationV2.class, jp_tokyodisneyresort_portalapp_domain_data_GreetingReservationV2RealmProxy.un());
        map.put(GreetingOperatingV5.class, jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy.mn());
        map.put(GreetingOperatingHour.class, jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.jn());
        map.put(GreetingConditionV5.class, jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.on());
        map.put(Greeting.class, jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy.sn());
        map.put(FutureMultiAssignedMember.class, jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy.kn());
        map.put(FutureMultiAssignableMember.class, jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy.ln());
        map.put(FutureMultiAssignableGroup.class, jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy.gn());
        map.put(FutureMultiAssignUser.class, jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy.kn());
        map.put(FastPassStandardV2.class, jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.ln());
        map.put(FastPassStandardEntitlementV2.class, jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy.hn());
        map.put(FastPassReSelectionFacility.class, jp_tokyodisneyresort_portalapp_domain_data_FastPassReSelectionFacilityRealmProxy.fn());
        map.put(FastPassNonStandardV3.class, jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.qn());
        map.put(FastPassNonStandardEntitlementV3.class, jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy.mn());
        map.put(FastPassNonStandardAvailableFacility.class, jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy.in());
        map.put(FastPassAvailableFacility.class, jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy.fn());
        map.put(FacilityScheduleAnnotaion.class, jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.fn());
        map.put(FacilityFilterGroup.class, jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy.jn());
        map.put(FacilityFilter.class, jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy.kn());
        map.put(EventProgramType.class, jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy.fn());
        map.put(EventProgram.class, jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.in());
        map.put(EntryRequestTicketStatusInfo.class, jp_tokyodisneyresort_portalapp_domain_data_EntryRequestTicketStatusInfoRealmProxy.in());
        map.put(EntryRequestSeatTypeInfo.class, jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy.ln());
        map.put(EntryRequestOfferOption.class, jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy.hn());
        map.put(EntryRequestOfferHistoryV2.class, jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy.Un());
        map.put(EntryRequestOfferHistoryTicketInfo.class, jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy.gn());
        map.put(EntryRequestOfferFastPass.class, jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy.fn());
        map.put(EntryRequestMasterV2.class, jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy.gn());
        map.put(EntryRequestFacilityV2.class, jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityV2RealmProxy.xn());
        map.put(EntryRequestFacilityStage.class, jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy.pn());
        map.put(EntryRequestFacilityMaster.class, jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy.In());
        map.put(EntryRequestAreaInfo.class, jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy.hn());
        map.put(EntertainmentType.class, jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy.gn());
        map.put(EntertainmentSchedule.class, jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.ln());
        map.put(EntertainmentOperatingV7.class, jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy.pn());
        map.put(EntertainmentOperatingHour.class, jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.in());
        map.put(EntertainmentEffect.class, jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.en());
        map.put(EntertainmentConditionV7.class, jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.kn());
        map.put(Entertainment.class, jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.zn());
        map.put(ChildDetail.class, jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy.gn());
        map.put(CharacterSpecify.class, jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy.gn());
        map.put(CameramanOperatingV2.class, jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy.ln());
        map.put(CameramanConditionV2.class, jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.jn());
        map.put(BbqReservationV2.class, jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy.un());
        map.put(Avatar.class, jp_tokyodisneyresort_portalapp_domain_data_AvatarRealmProxy.gn());
        map.put(AvailablePark.class, jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy.hn());
        map.put(AttractionV2.class, jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy.un());
        map.put(AttractionType.class, jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy.en());
        map.put(AttractionEffect.class, jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.en());
        map.put(AttractionConditionV7.class, jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.un());
        map.put(AttractionConditionOperatingV5.class, jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy.mn());
        map.put(Area.class, jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.gn());
        map.put(Announcement.class, jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.fn());
        map.put(Actor.class, jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy.fn());
        map.put(Accessibility.class, jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.fn());
        map.put(TicketGroupResponseV3.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_TicketGroupResponseV3RealmProxy.fn());
        map.put(StandbyPassSelectionTimeResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassSelectionTimeResponseRealmProxy.fn());
        map.put(StandbyPassOfferResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassOfferResponseRealmProxy.kn());
        map.put(StandbyPassBookResponseV3.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassBookResponseV3RealmProxy.fn());
        map.put(StandbyPassAvailableFacilityResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassAvailableFacilityResponseRealmProxy.fn());
        map.put(SpotlightResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_SpotlightResponseRealmProxy.fn());
        map.put(SbpAttractionSelectionTimeResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionSelectionTimeResponseRealmProxy.fn());
        map.put(SbpAttractionOffersResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionOffersResponseRealmProxy.in());
        map.put(SbpAttractionCancelEntitlementResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionCancelEntitlementResponseRealmProxy.fn());
        map.put(SbpAttractionBookOfferResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionBookOfferResponseRealmProxy.gn());
        map.put(ReservationHistoriesResponseV2.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_ReservationHistoriesResponseV2RealmProxy.on());
        map.put(RegisterDeviceResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_RegisterDeviceResponseRealmProxy.fn());
        map.put(RecommendFoodsResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_RecommendFoodsResponseRealmProxy.fn());
        map.put(PriorityPassSelectionTimeResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassSelectionTimeResponseRealmProxy.gn());
        map.put(PriorityPassOffersResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassOffersResponseRealmProxy.in());
        map.put(PriorityPassCancelEntitlementResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassCancelEntitlementResponseRealmProxy.fn());
        map.put(PriorityPassBookOfferResponseV2.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassBookOfferResponseV2RealmProxy.gn());
        map.put(PhotoYamatoResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy.hn());
        map.put(PhotoOrderResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderResponseRealmProxy.fn());
        map.put(PhotoOrderRegistResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderRegistResponseRealmProxy.ln());
        map.put(PhotoOrderCheckoutResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutResponseRealmProxy.kn());
        map.put(PhotoOrderCheckoutAuthorizeResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutAuthorizeResponseRealmProxy.gn());
        map.put(PhotoOrderAuthorizeResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderAuthorizeResponseRealmProxy.in());
        map.put(PhotoNewImageResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoNewImageResponseRealmProxy.gn());
        map.put(PhotoMasterResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoMasterResponseRealmProxy.in());
        map.put(PhotoGetPhotosResponseV2.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetPhotosResponseV2RealmProxy.gn());
        map.put(PhotoGetKeyResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetKeyResponseRealmProxy.gn());
        map.put(PhotoCvsResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy.hn());
        map.put(PhotoAtmResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy.in());
        map.put(PhotoAddressResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAddressResponseRealmProxy.jn());
        map.put(PartyGroupResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupResponseRealmProxy.fn());
        map.put(PartyGroupListResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupListResponseRealmProxy.fn());
        map.put(PartyGroupInvitationResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupInvitationResponseRealmProxy.fn());
        map.put(ParkConditionResponseV3.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_ParkConditionResponseV3RealmProxy.hn());
        map.put(OnlineCheckinGroupResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupResponseRealmProxy.fn());
        map.put(OnlineCheckinGroupRegistrationResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupRegistrationResponseRealmProxy.fn());
        map.put(MobileOrderGetOrderResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderGetOrderResponseRealmProxy.fn());
        map.put(MobileOrderAvailableTicketResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderAvailableTicketResponseRealmProxy.fn());
        map.put(InformationResponseV4.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_InformationResponseV4RealmProxy.gn());
        map.put(HolidayMasterResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_HolidayMasterResponseRealmProxy.fn());
        map.put(GetEntryRequestOfferHistoriesResponseV2.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_GetEntryRequestOfferHistoriesResponseV2RealmProxy.fn());
        map.put(FutureMultiAssignResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_FutureMultiAssignResponseRealmProxy.hn());
        map.put(FastPassUpdateReasonResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassUpdateReasonResponseRealmProxy.fn());
        map.put(FastPassEntitlementResponseV6.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassEntitlementResponseV6RealmProxy.ln());
        map.put(FacilitySuspensionResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitySuspensionResponseRealmProxy.kn());
        map.put(FacilityScheduleResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityScheduleResponseRealmProxy.in());
        map.put(FacilityFilterResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityFilterResponseRealmProxy.fn());
        map.put(FacilityConditionResponseV7.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityConditionResponseV7RealmProxy.kn());
        map.put(FacilitiesResponseV4.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitiesResponseV4RealmProxy.nn());
        map.put(EntryRequestOfferResponseV2.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferResponseV2RealmProxy.mn());
        map.put(EntryRequestOfferPreparationResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferPreparationResponseRealmProxy.gn());
        map.put(CreditCardResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_CreditCardResponseRealmProxy.hn());
        map.put(ApplicationUpdateResponse.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationUpdateResponseRealmProxy.fn());
        map.put(ApplicationGeneralMasterResponseV8.class, jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationGeneralMasterResponseV8RealmProxy.jn());
        map.put(PremierAccessCheckBeforeRequest.class, jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy.in());
        return map;
    }

    @Override // io.realm.internal.p
    public Set<Class<? extends Z>> k() {
        return a;
    }

    @Override // io.realm.internal.p
    public String n(Class<? extends Z> cls) {
        io.realm.internal.p.a(cls);
        if (cls.equals(RealmString.class)) {
            return "RealmString";
        }
        if (cls.equals(RealmLong.class)) {
            return "RealmLong";
        }
        if (cls.equals(RealmInt.class)) {
            return "RealmInt";
        }
        if (cls.equals(RealmDouble.class)) {
            return "RealmDouble";
        }
        if (cls.equals(UserInfoRealmObject.class)) {
            return "UserInfoRealmObject";
        }
        if (cls.equals(SmartKeyRealmObject.class)) {
            return "SmartKeyRealmObject";
        }
        if (cls.equals(RadioNodeTokenRealmObject.class)) {
            return "RadioNodeTokenRealmObject";
        }
        if (cls.equals(PushNotificationNewsRealmObject.class)) {
            return "PushNotificationNewsRealmObject";
        }
        if (cls.equals(OnlineCheckInNoticeInfo.class)) {
            return "OnlineCheckInNoticeInfo";
        }
        if (cls.equals(NewsRealmObject.class)) {
            return "NewsRealmObject";
        }
        if (cls.equals(LatestLatLng.class)) {
            return "LatestLatLng";
        }
        if (cls.equals(LastModifiedRealmObject.class)) {
            return "LastModifiedRealmObject";
        }
        if (cls.equals(ETagRealmObject.class)) {
            return "ETagRealmObject";
        }
        if (cls.equals(AvatarImageRealmObject.class)) {
            return "AvatarImageRealmObject";
        }
        if (cls.equals(AuthRealmObject.class)) {
            return "AuthRealmObject";
        }
        if (cls.equals(ViewingLocation.class)) {
            return "ViewingLocation";
        }
        if (cls.equals(Venue.class)) {
            return "Venue";
        }
        if (cls.equals(Url.class)) {
            return "Url";
        }
        if (cls.equals(UpdateTicketGroupUseDate.class)) {
            return "UpdateTicketGroupUseDate";
        }
        if (cls.equals(TimeDivision.class)) {
            return "TimeDivision";
        }
        if (cls.equals(TicketUsedStatusResponseV3.class)) {
            return "TicketUsedStatusResponseV3";
        }
        if (cls.equals(TicketStatus.class)) {
            return "TicketStatus";
        }
        if (cls.equals(TicketSaleCondition.class)) {
            return "TicketSaleCondition";
        }
        if (cls.equals(TicketReservationV2.class)) {
            return "TicketReservationV2";
        }
        if (cls.equals(TicketInfoV7.class)) {
            return "TicketInfoV7";
        }
        if (cls.equals(TicketGroupV3.class)) {
            return "TicketGroupV3";
        }
        if (cls.equals(TicketGroupTicketV3.class)) {
            return "TicketGroupTicketV3";
        }
        if (cls.equals(Tag.class)) {
            return "Tag";
        }
        if (cls.equals(SuspensionAnnotaion.class)) {
            return "SuspensionAnnotaion";
        }
        if (cls.equals(Suspension.class)) {
            return "Suspension";
        }
        if (cls.equals(Station.class)) {
            return "Station";
        }
        if (cls.equals(StandbyPassSelectionTime.class)) {
            return "StandbyPassSelectionTime";
        }
        if (cls.equals(StandbyPassMaster.class)) {
            return "StandbyPassMaster";
        }
        if (cls.equals(StandbyPassHourlyAvailability.class)) {
            return "StandbyPassHourlyAvailability";
        }
        if (cls.equals(StandbyPassCategory.class)) {
            return "StandbyPassCategory";
        }
        if (cls.equals(StandbyPassCancelEntitlement.class)) {
            return "StandbyPassCancelEntitlement";
        }
        if (cls.equals(StandbyPassAvailableSlot.class)) {
            return "StandbyPassAvailableSlot";
        }
        if (cls.equals(StandbyPassAvailableFacility.class)) {
            return "StandbyPassAvailableFacility";
        }
        if (cls.equals(SpotlightButton.class)) {
            return "SpotlightButton";
        }
        if (cls.equals(SpotlightBanner.class)) {
            return "SpotlightBanner";
        }
        if (cls.equals(Spotlight.class)) {
            return "Spotlight";
        }
        if (cls.equals(SpecifiedUseDate.class)) {
            return "SpecifiedUseDate";
        }
        if (cls.equals(SnapPhotoOperatingV5.class)) {
            return "SnapPhotoOperatingV5";
        }
        if (cls.equals(SnapPhotoConditionV5.class)) {
            return "SnapPhotoConditionV5";
        }
        if (cls.equals(SnapPhoto.class)) {
            return "SnapPhoto";
        }
        if (cls.equals(ShowRestaurantReservationV2.class)) {
            return "ShowRestaurantReservationV2";
        }
        if (cls.equals(ShowReservationV2.class)) {
            return "ShowReservationV2";
        }
        if (cls.equals(ShopProduct.class)) {
            return "ShopProduct";
        }
        if (cls.equals(ShopConditionV5.class)) {
            return "ShopConditionV5";
        }
        if (cls.equals(ShopConditionOperatingV5.class)) {
            return "ShopConditionOperatingV5";
        }
        if (cls.equals(ShopCategory.class)) {
            return "ShopCategory";
        }
        if (cls.equals(Shop.class)) {
            return "Shop";
        }
        if (cls.equals(ServiceSpotType.class)) {
            return "ServiceSpotType";
        }
        if (cls.equals(ServiceSpot.class)) {
            return "ServiceSpot";
        }
        if (cls.equals(SeatImage.class)) {
            return "SeatImage";
        }
        if (cls.equals(SbpAttractionSelectionTime.class)) {
            return "SbpAttractionSelectionTime";
        }
        if (cls.equals(SbpAttractionOffer.class)) {
            return "SbpAttractionOffer";
        }
        if (cls.equals(Restriction.class)) {
            return "Restriction";
        }
        if (cls.equals(RestaurantType.class)) {
            return "RestaurantType";
        }
        if (cls.equals(RestaurantReservationV2.class)) {
            return "RestaurantReservationV2";
        }
        if (cls.equals(RestaurantPrice.class)) {
            return "RestaurantPrice";
        }
        if (cls.equals(RestaurantOption.class)) {
            return "RestaurantOption";
        }
        if (cls.equals(RestaurantOperatingV5.class)) {
            return "RestaurantOperatingV5";
        }
        if (cls.equals(RestaurantConditionV5.class)) {
            return "RestaurantConditionV5";
        }
        if (cls.equals(RestaurantCategory.class)) {
            return "RestaurantCategory";
        }
        if (cls.equals(Restaurant.class)) {
            return "Restaurant";
        }
        if (cls.equals(RecommendFoodsSalesFacility.class)) {
            return "RecommendFoodsSalesFacility";
        }
        if (cls.equals(RecommendFoodsPriceRange.class)) {
            return "RecommendFoodsPriceRange";
        }
        if (cls.equals(RecommendFoodsPriceInfo.class)) {
            return "RecommendFoodsPriceInfo";
        }
        if (cls.equals(RecommendFoodsPrice.class)) {
            return "RecommendFoodsPrice";
        }
        if (cls.equals(RecommendFoodsInfo.class)) {
            return "RecommendFoodsInfo";
        }
        if (cls.equals(ProgramReservationV2.class)) {
            return "ProgramReservationV2";
        }
        if (cls.equals(PriorityPassSelectionTime.class)) {
            return "PriorityPassSelectionTime";
        }
        if (cls.equals(PriorityPassOffer.class)) {
            return "PriorityPassOffer";
        }
        if (cls.equals(PriorityPassMasterByCategory.class)) {
            return "PriorityPassMasterByCategory";
        }
        if (cls.equals(PriorityPassMaster.class)) {
            return "PriorityPassMaster";
        }
        if (cls.equals(PriorityPassCancelEntitlement.class)) {
            return "PriorityPassCancelEntitlement";
        }
        if (cls.equals(PremierAccessSelectionTime.class)) {
            return "PremierAccessSelectionTime";
        }
        if (cls.equals(PremierAccessOfferOption.class)) {
            return "PremierAccessOfferOption";
        }
        if (cls.equals(PremierAccessMasterV3.class)) {
            return "PremierAccessMasterV3";
        }
        if (cls.equals(PremierAccessMasterByCategoryV2.class)) {
            return "PremierAccessMasterByCategoryV2";
        }
        if (cls.equals(PremierAccessEntitlementV2.class)) {
            return "PremierAccessEntitlementV2";
        }
        if (cls.equals(PremierAccessContentV3.class)) {
            return "PremierAccessContentV3";
        }
        if (cls.equals(PremierAccessAvailableFacility.class)) {
            return "PremierAccessAvailableFacility";
        }
        if (cls.equals(PhotoShippingAddress.class)) {
            return "PhotoShippingAddress";
        }
        if (cls.equals(PhotoProduct.class)) {
            return "PhotoProduct";
        }
        if (cls.equals(PhotoPrice.class)) {
            return "PhotoPrice";
        }
        if (cls.equals(PhotoPaymentResult.class)) {
            return "PhotoPaymentResult";
        }
        if (cls.equals(PhotoPaymentConvenienceStore.class)) {
            return "PhotoPaymentConvenienceStore";
        }
        if (cls.equals(PhotoOrderItem.class)) {
            return "PhotoOrderItem";
        }
        if (cls.equals(PhotoOrderHistory.class)) {
            return "PhotoOrderHistory";
        }
        if (cls.equals(PhotoImageV2.class)) {
            return "PhotoImageV2";
        }
        if (cls.equals(PhotoHistoryShippingAddress.class)) {
            return "PhotoHistoryShippingAddress";
        }
        if (cls.equals(PhotoHistoryBillingAddress.class)) {
            return "PhotoHistoryBillingAddress";
        }
        if (cls.equals(PhotoFacility.class)) {
            return "PhotoFacility";
        }
        if (cls.equals(PhotoDeliveryTimeBand.class)) {
            return "PhotoDeliveryTimeBand";
        }
        if (cls.equals(PhotoCareerCharSet.class)) {
            return "PhotoCareerCharSet";
        }
        if (cls.equals(PhotoBillingAddress.class)) {
            return "PhotoBillingAddress";
        }
        if (cls.equals(PartyGroupMember.class)) {
            return "PartyGroupMember";
        }
        if (cls.equals(PartyGroup.class)) {
            return "PartyGroup";
        }
        if (cls.equals(ParkScheduleV2.class)) {
            return "ParkScheduleV2";
        }
        if (cls.equals(ParkOutArea.class)) {
            return "ParkOutArea";
        }
        if (cls.equals(ParkOperationCalendar.class)) {
            return "ParkOperationCalendar";
        }
        if (cls.equals(ParkAreaCoordinateV2.class)) {
            return "ParkAreaCoordinateV2";
        }
        if (cls.equals(OnlineCheckinReserver.class)) {
            return "OnlineCheckinReserver";
        }
        if (cls.equals(OnlineCheckinNotice.class)) {
            return "OnlineCheckinNotice";
        }
        if (cls.equals(OnlineCheckinGuide.class)) {
            return "OnlineCheckinGuide";
        }
        if (cls.equals(OnlineCheckinGroup.class)) {
            return "OnlineCheckinGroup";
        }
        if (cls.equals(OnlineCheckinAssignedMember.class)) {
            return "OnlineCheckinAssignedMember";
        }
        if (cls.equals(OnlineCheckinAssignMember.class)) {
            return "OnlineCheckinAssignMember";
        }
        if (cls.equals(NehopsHotelRoom.class)) {
            return "NehopsHotelRoom";
        }
        if (cls.equals(NehopsHotelReservation.class)) {
            return "NehopsHotelReservation";
        }
        if (cls.equals(MobileOrderOrderInfo.class)) {
            return "MobileOrderOrderInfo";
        }
        if (cls.equals(MobileOrderAvailableInfo.class)) {
            return "MobileOrderAvailableInfo";
        }
        if (cls.equals(MeetingPlace.class)) {
            return "MeetingPlace";
        }
        if (cls.equals(MeasureMasterV4.class)) {
            return "MeasureMasterV4";
        }
        if (cls.equals(MeasureMasterByCategory.class)) {
            return "MeasureMasterByCategory";
        }
        if (cls.equals(InformationV4.class)) {
            return "InformationV4";
        }
        if (cls.equals(HotelSpot.class)) {
            return "HotelSpot";
        }
        if (cls.equals(HotelRoomOption.class)) {
            return "HotelRoomOption";
        }
        if (cls.equals(HotelRoomGuideRouteStep.class)) {
            return "HotelRoomGuideRouteStep";
        }
        if (cls.equals(HotelRoomGuideRoute.class)) {
            return "HotelRoomGuideRoute";
        }
        if (cls.equals(HotelRoom.class)) {
            return "HotelRoom";
        }
        if (cls.equals(HotelReservationV2.class)) {
            return "HotelReservationV2";
        }
        if (cls.equals(GuideTourReservationV2.class)) {
            return "GuideTourReservationV2";
        }
        if (cls.equals(GreetingSchedule.class)) {
            return "GreetingSchedule";
        }
        if (cls.equals(GreetingReservationV2.class)) {
            return "GreetingReservationV2";
        }
        if (cls.equals(GreetingOperatingV5.class)) {
            return "GreetingOperatingV5";
        }
        if (cls.equals(GreetingOperatingHour.class)) {
            return "GreetingOperatingHour";
        }
        if (cls.equals(GreetingConditionV5.class)) {
            return "GreetingConditionV5";
        }
        if (cls.equals(Greeting.class)) {
            return "Greeting";
        }
        if (cls.equals(FutureMultiAssignedMember.class)) {
            return "FutureMultiAssignedMember";
        }
        if (cls.equals(FutureMultiAssignableMember.class)) {
            return "FutureMultiAssignableMember";
        }
        if (cls.equals(FutureMultiAssignableGroup.class)) {
            return "FutureMultiAssignableGroup";
        }
        if (cls.equals(FutureMultiAssignUser.class)) {
            return "FutureMultiAssignUser";
        }
        if (cls.equals(FastPassStandardV2.class)) {
            return "FastPassStandardV2";
        }
        if (cls.equals(FastPassStandardEntitlementV2.class)) {
            return "FastPassStandardEntitlementV2";
        }
        if (cls.equals(FastPassReSelectionFacility.class)) {
            return "FastPassReSelectionFacility";
        }
        if (cls.equals(FastPassNonStandardV3.class)) {
            return "FastPassNonStandardV3";
        }
        if (cls.equals(FastPassNonStandardEntitlementV3.class)) {
            return "FastPassNonStandardEntitlementV3";
        }
        if (cls.equals(FastPassNonStandardAvailableFacility.class)) {
            return "FastPassNonStandardAvailableFacility";
        }
        if (cls.equals(FastPassAvailableFacility.class)) {
            return "FastPassAvailableFacility";
        }
        if (cls.equals(FacilityScheduleAnnotaion.class)) {
            return "FacilityScheduleAnnotaion";
        }
        if (cls.equals(FacilityFilterGroup.class)) {
            return "FacilityFilterGroup";
        }
        if (cls.equals(FacilityFilter.class)) {
            return "FacilityFilter";
        }
        if (cls.equals(EventProgramType.class)) {
            return "EventProgramType";
        }
        if (cls.equals(EventProgram.class)) {
            return "EventProgram";
        }
        if (cls.equals(EntryRequestTicketStatusInfo.class)) {
            return "EntryRequestTicketStatusInfo";
        }
        if (cls.equals(EntryRequestSeatTypeInfo.class)) {
            return "EntryRequestSeatTypeInfo";
        }
        if (cls.equals(EntryRequestOfferOption.class)) {
            return "EntryRequestOfferOption";
        }
        if (cls.equals(EntryRequestOfferHistoryV2.class)) {
            return "EntryRequestOfferHistoryV2";
        }
        if (cls.equals(EntryRequestOfferHistoryTicketInfo.class)) {
            return "EntryRequestOfferHistoryTicketInfo";
        }
        if (cls.equals(EntryRequestOfferFastPass.class)) {
            return "EntryRequestOfferFastPass";
        }
        if (cls.equals(EntryRequestMasterV2.class)) {
            return "EntryRequestMasterV2";
        }
        if (cls.equals(EntryRequestFacilityV2.class)) {
            return "EntryRequestFacilityV2";
        }
        if (cls.equals(EntryRequestFacilityStage.class)) {
            return "EntryRequestFacilityStage";
        }
        if (cls.equals(EntryRequestFacilityMaster.class)) {
            return "EntryRequestFacilityMaster";
        }
        if (cls.equals(EntryRequestAreaInfo.class)) {
            return "EntryRequestAreaInfo";
        }
        if (cls.equals(EntertainmentType.class)) {
            return "EntertainmentType";
        }
        if (cls.equals(EntertainmentSchedule.class)) {
            return "EntertainmentSchedule";
        }
        if (cls.equals(EntertainmentOperatingV7.class)) {
            return "EntertainmentOperatingV7";
        }
        if (cls.equals(EntertainmentOperatingHour.class)) {
            return "EntertainmentOperatingHour";
        }
        if (cls.equals(EntertainmentEffect.class)) {
            return "EntertainmentEffect";
        }
        if (cls.equals(EntertainmentConditionV7.class)) {
            return "EntertainmentConditionV7";
        }
        if (cls.equals(Entertainment.class)) {
            return "Entertainment";
        }
        if (cls.equals(ChildDetail.class)) {
            return "ChildDetail";
        }
        if (cls.equals(CharacterSpecify.class)) {
            return "CharacterSpecify";
        }
        if (cls.equals(CameramanOperatingV2.class)) {
            return "CameramanOperatingV2";
        }
        if (cls.equals(CameramanConditionV2.class)) {
            return "CameramanConditionV2";
        }
        if (cls.equals(BbqReservationV2.class)) {
            return "BbqReservationV2";
        }
        if (cls.equals(Avatar.class)) {
            return "Avatar";
        }
        if (cls.equals(AvailablePark.class)) {
            return "AvailablePark";
        }
        if (cls.equals(AttractionV2.class)) {
            return "AttractionV2";
        }
        if (cls.equals(AttractionType.class)) {
            return "AttractionType";
        }
        if (cls.equals(AttractionEffect.class)) {
            return "AttractionEffect";
        }
        if (cls.equals(AttractionConditionV7.class)) {
            return "AttractionConditionV7";
        }
        if (cls.equals(AttractionConditionOperatingV5.class)) {
            return "AttractionConditionOperatingV5";
        }
        if (cls.equals(Area.class)) {
            return "Area";
        }
        if (cls.equals(Announcement.class)) {
            return "Announcement";
        }
        if (cls.equals(Actor.class)) {
            return "Actor";
        }
        if (cls.equals(Accessibility.class)) {
            return "Accessibility";
        }
        if (cls.equals(TicketGroupResponseV3.class)) {
            return "TicketGroupResponseV3";
        }
        if (cls.equals(StandbyPassSelectionTimeResponse.class)) {
            return "StandbyPassSelectionTimeResponse";
        }
        if (cls.equals(StandbyPassOfferResponse.class)) {
            return "StandbyPassOfferResponse";
        }
        if (cls.equals(StandbyPassBookResponseV3.class)) {
            return "StandbyPassBookResponseV3";
        }
        if (cls.equals(StandbyPassAvailableFacilityResponse.class)) {
            return "StandbyPassAvailableFacilityResponse";
        }
        if (cls.equals(SpotlightResponse.class)) {
            return "SpotlightResponse";
        }
        if (cls.equals(SbpAttractionSelectionTimeResponse.class)) {
            return "SbpAttractionSelectionTimeResponse";
        }
        if (cls.equals(SbpAttractionOffersResponse.class)) {
            return "SbpAttractionOffersResponse";
        }
        if (cls.equals(SbpAttractionCancelEntitlementResponse.class)) {
            return "SbpAttractionCancelEntitlementResponse";
        }
        if (cls.equals(SbpAttractionBookOfferResponse.class)) {
            return "SbpAttractionBookOfferResponse";
        }
        if (cls.equals(ReservationHistoriesResponseV2.class)) {
            return "ReservationHistoriesResponseV2";
        }
        if (cls.equals(RegisterDeviceResponse.class)) {
            return "RegisterDeviceResponse";
        }
        if (cls.equals(RecommendFoodsResponse.class)) {
            return "RecommendFoodsResponse";
        }
        if (cls.equals(PriorityPassSelectionTimeResponse.class)) {
            return "PriorityPassSelectionTimeResponse";
        }
        if (cls.equals(PriorityPassOffersResponse.class)) {
            return "PriorityPassOffersResponse";
        }
        if (cls.equals(PriorityPassCancelEntitlementResponse.class)) {
            return "PriorityPassCancelEntitlementResponse";
        }
        if (cls.equals(PriorityPassBookOfferResponseV2.class)) {
            return "PriorityPassBookOfferResponseV2";
        }
        if (cls.equals(PhotoYamatoResponse.class)) {
            return "PhotoYamatoResponse";
        }
        if (cls.equals(PhotoOrderResponse.class)) {
            return "PhotoOrderResponse";
        }
        if (cls.equals(PhotoOrderRegistResponse.class)) {
            return "PhotoOrderRegistResponse";
        }
        if (cls.equals(PhotoOrderCheckoutResponse.class)) {
            return "PhotoOrderCheckoutResponse";
        }
        if (cls.equals(PhotoOrderCheckoutAuthorizeResponse.class)) {
            return "PhotoOrderCheckoutAuthorizeResponse";
        }
        if (cls.equals(PhotoOrderAuthorizeResponse.class)) {
            return "PhotoOrderAuthorizeResponse";
        }
        if (cls.equals(PhotoNewImageResponse.class)) {
            return "PhotoNewImageResponse";
        }
        if (cls.equals(PhotoMasterResponse.class)) {
            return "PhotoMasterResponse";
        }
        if (cls.equals(PhotoGetPhotosResponseV2.class)) {
            return "PhotoGetPhotosResponseV2";
        }
        if (cls.equals(PhotoGetKeyResponse.class)) {
            return "PhotoGetKeyResponse";
        }
        if (cls.equals(PhotoCvsResponse.class)) {
            return "PhotoCvsResponse";
        }
        if (cls.equals(PhotoAtmResponse.class)) {
            return "PhotoAtmResponse";
        }
        if (cls.equals(PhotoAddressResponse.class)) {
            return "PhotoAddressResponse";
        }
        if (cls.equals(PartyGroupResponse.class)) {
            return "PartyGroupResponse";
        }
        if (cls.equals(PartyGroupListResponse.class)) {
            return "PartyGroupListResponse";
        }
        if (cls.equals(PartyGroupInvitationResponse.class)) {
            return "PartyGroupInvitationResponse";
        }
        if (cls.equals(ParkConditionResponseV3.class)) {
            return "ParkConditionResponseV3";
        }
        if (cls.equals(OnlineCheckinGroupResponse.class)) {
            return "OnlineCheckinGroupResponse";
        }
        if (cls.equals(OnlineCheckinGroupRegistrationResponse.class)) {
            return "OnlineCheckinGroupRegistrationResponse";
        }
        if (cls.equals(MobileOrderGetOrderResponse.class)) {
            return "MobileOrderGetOrderResponse";
        }
        if (cls.equals(MobileOrderAvailableTicketResponse.class)) {
            return "MobileOrderAvailableTicketResponse";
        }
        if (cls.equals(InformationResponseV4.class)) {
            return "InformationResponseV4";
        }
        if (cls.equals(HolidayMasterResponse.class)) {
            return "HolidayMasterResponse";
        }
        if (cls.equals(GetEntryRequestOfferHistoriesResponseV2.class)) {
            return "GetEntryRequestOfferHistoriesResponseV2";
        }
        if (cls.equals(FutureMultiAssignResponse.class)) {
            return "FutureMultiAssignResponse";
        }
        if (cls.equals(FastPassUpdateReasonResponse.class)) {
            return "FastPassUpdateReasonResponse";
        }
        if (cls.equals(FastPassEntitlementResponseV6.class)) {
            return "FastPassEntitlementResponseV6";
        }
        if (cls.equals(FacilitySuspensionResponse.class)) {
            return "FacilitySuspensionResponse";
        }
        if (cls.equals(FacilityScheduleResponse.class)) {
            return "FacilityScheduleResponse";
        }
        if (cls.equals(FacilityFilterResponse.class)) {
            return "FacilityFilterResponse";
        }
        if (cls.equals(FacilityConditionResponseV7.class)) {
            return "FacilityConditionResponseV7";
        }
        if (cls.equals(FacilitiesResponseV4.class)) {
            return "FacilitiesResponseV4";
        }
        if (cls.equals(EntryRequestOfferResponseV2.class)) {
            return "EntryRequestOfferResponseV2";
        }
        if (cls.equals(EntryRequestOfferPreparationResponse.class)) {
            return "EntryRequestOfferPreparationResponse";
        }
        if (cls.equals(CreditCardResponse.class)) {
            return "CreditCardResponse";
        }
        if (cls.equals(ApplicationUpdateResponse.class)) {
            return "ApplicationUpdateResponse";
        }
        if (cls.equals(ApplicationGeneralMasterResponseV8.class)) {
            return "ApplicationGeneralMasterResponseV8";
        }
        if (cls.equals(PremierAccessCheckBeforeRequest.class)) {
            return "PremierAccessCheckBeforeRequest";
        }
        throw io.realm.internal.p.i(cls);
    }

    @Override // io.realm.internal.p
    public boolean p(Class<? extends Z> cls) {
        return SmartKeyRealmObject.class.isAssignableFrom(cls) || PushNotificationNewsRealmObject.class.isAssignableFrom(cls) || OnlineCheckInNoticeInfo.class.isAssignableFrom(cls) || NewsRealmObject.class.isAssignableFrom(cls) || TimeDivision.class.isAssignableFrom(cls) || TicketReservationV2.class.isAssignableFrom(cls) || Tag.class.isAssignableFrom(cls) || Station.class.isAssignableFrom(cls) || SnapPhotoConditionV5.class.isAssignableFrom(cls) || SnapPhoto.class.isAssignableFrom(cls) || ShowRestaurantReservationV2.class.isAssignableFrom(cls) || ShowReservationV2.class.isAssignableFrom(cls) || ShopProduct.class.isAssignableFrom(cls) || ShopConditionV5.class.isAssignableFrom(cls) || ShopCategory.class.isAssignableFrom(cls) || Shop.class.isAssignableFrom(cls) || ServiceSpotType.class.isAssignableFrom(cls) || ServiceSpot.class.isAssignableFrom(cls) || Restriction.class.isAssignableFrom(cls) || RestaurantType.class.isAssignableFrom(cls) || RestaurantReservationV2.class.isAssignableFrom(cls) || RestaurantConditionV5.class.isAssignableFrom(cls) || RestaurantCategory.class.isAssignableFrom(cls) || Restaurant.class.isAssignableFrom(cls) || ProgramReservationV2.class.isAssignableFrom(cls) || ParkOutArea.class.isAssignableFrom(cls) || ParkAreaCoordinateV2.class.isAssignableFrom(cls) || OnlineCheckinNotice.class.isAssignableFrom(cls) || OnlineCheckinGuide.class.isAssignableFrom(cls) || OnlineCheckinGroup.class.isAssignableFrom(cls) || NehopsHotelReservation.class.isAssignableFrom(cls) || InformationV4.class.isAssignableFrom(cls) || HotelSpot.class.isAssignableFrom(cls) || HotelReservationV2.class.isAssignableFrom(cls) || GuideTourReservationV2.class.isAssignableFrom(cls) || GreetingSchedule.class.isAssignableFrom(cls) || GreetingReservationV2.class.isAssignableFrom(cls) || GreetingConditionV5.class.isAssignableFrom(cls) || Greeting.class.isAssignableFrom(cls) || EventProgramType.class.isAssignableFrom(cls) || EventProgram.class.isAssignableFrom(cls) || EntertainmentType.class.isAssignableFrom(cls) || EntertainmentSchedule.class.isAssignableFrom(cls) || EntertainmentEffect.class.isAssignableFrom(cls) || EntertainmentConditionV7.class.isAssignableFrom(cls) || Entertainment.class.isAssignableFrom(cls) || BbqReservationV2.class.isAssignableFrom(cls) || Avatar.class.isAssignableFrom(cls) || AttractionV2.class.isAssignableFrom(cls) || AttractionType.class.isAssignableFrom(cls) || AttractionEffect.class.isAssignableFrom(cls) || AttractionConditionV7.class.isAssignableFrom(cls) || Area.class.isAssignableFrom(cls) || Announcement.class.isAssignableFrom(cls) || Actor.class.isAssignableFrom(cls) || Accessibility.class.isAssignableFrom(cls);
    }

    @Override // io.realm.internal.p
    public long q(M m, Z z, Map<Z, Long> map) {
        Class<?> superclass = z instanceof io.realm.internal.o ? z.getClass().getSuperclass() : z.getClass();
        if (superclass.equals(RealmString.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, (RealmString) z, map);
        }
        if (superclass.equals(RealmLong.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmLongRealmProxy.gn(m, (RealmLong) z, map);
        }
        if (superclass.equals(RealmInt.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmIntRealmProxy.gn(m, (RealmInt) z, map);
        }
        if (superclass.equals(RealmDouble.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmDoubleRealmProxy.gn(m, (RealmDouble) z, map);
        }
        if (superclass.equals(UserInfoRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_UserInfoRealmObjectRealmProxy.rn(m, (UserInfoRealmObject) z, map);
        }
        if (superclass.equals(SmartKeyRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_SmartKeyRealmObjectRealmProxy.ao(m, (SmartKeyRealmObject) z, map);
        }
        if (superclass.equals(RadioNodeTokenRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_RadioNodeTokenRealmObjectRealmProxy.ln(m, (RadioNodeTokenRealmObject) z, map);
        }
        if (superclass.equals(PushNotificationNewsRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_PushNotificationNewsRealmObjectRealmProxy.rn(m, (PushNotificationNewsRealmObject) z, map);
        }
        if (superclass.equals(OnlineCheckInNoticeInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy.on(m, (OnlineCheckInNoticeInfo) z, map);
        }
        if (superclass.equals(NewsRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_NewsRealmObjectRealmProxy.xn(m, (NewsRealmObject) z, map);
        }
        if (superclass.equals(LatestLatLng.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_LatestLatLngRealmProxy.jn(m, (LatestLatLng) z, map);
        }
        if (superclass.equals(LastModifiedRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_LastModifiedRealmObjectRealmProxy.kn(m, (LastModifiedRealmObject) z, map);
        }
        if (superclass.equals(ETagRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_ETagRealmObjectRealmProxy.kn(m, (ETagRealmObject) z, map);
        }
        if (superclass.equals(AvatarImageRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_AvatarImageRealmObjectRealmProxy.hn(m, (AvatarImageRealmObject) z, map);
        }
        if (superclass.equals(AuthRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_AuthRealmObjectRealmProxy.nn(m, (AuthRealmObject) z, map);
        }
        if (superclass.equals(ViewingLocation.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.fn(m, (ViewingLocation) z, map);
        }
        if (superclass.equals(Venue.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy.fn(m, (Venue) z, map);
        }
        if (superclass.equals(Url.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_UrlRealmProxy.hn(m, (Url) z, map);
        }
        if (superclass.equals(UpdateTicketGroupUseDate.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_UpdateTicketGroupUseDateRealmProxy.hn(m, (UpdateTicketGroupUseDate) z, map);
        }
        if (superclass.equals(TimeDivision.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TimeDivisionRealmProxy.gn(m, (TimeDivision) z, map);
        }
        if (superclass.equals(TicketUsedStatusResponseV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy.mn(m, (TicketUsedStatusResponseV3) z, map);
        }
        if (superclass.equals(TicketStatus.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy.hn(m, (TicketStatus) z, map);
        }
        if (superclass.equals(TicketSaleCondition.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy.hn(m, (TicketSaleCondition) z, map);
        }
        if (superclass.equals(TicketReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy.tn(m, (TicketReservationV2) z, map);
        }
        if (superclass.equals(TicketInfoV7.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy.yo(m, (TicketInfoV7) z, map);
        }
        if (superclass.equals(TicketGroupV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy.jn(m, (TicketGroupV3) z, map);
        }
        if (superclass.equals(TicketGroupTicketV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy.kn(m, (TicketGroupTicketV3) z, map);
        }
        if (superclass.equals(Tag.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.fn(m, (Tag) z, map);
        }
        if (superclass.equals(SuspensionAnnotaion.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy.gn(m, (SuspensionAnnotaion) z, map);
        }
        if (superclass.equals(Suspension.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.jn(m, (Suspension) z, map);
        }
        if (superclass.equals(Station.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy.pn(m, (Station) z, map);
        }
        if (superclass.equals(StandbyPassSelectionTime.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy.gn(m, (StandbyPassSelectionTime) z, map);
        }
        if (superclass.equals(StandbyPassMaster.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy.gn(m, (StandbyPassMaster) z, map);
        }
        if (superclass.equals(StandbyPassHourlyAvailability.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_StandbyPassHourlyAvailabilityRealmProxy.hn(m, (StandbyPassHourlyAvailability) z, map);
        }
        if (superclass.equals(StandbyPassCategory.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy.hn(m, (StandbyPassCategory) z, map);
        }
        if (superclass.equals(StandbyPassCancelEntitlement.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCancelEntitlementRealmProxy.fn(m, (StandbyPassCancelEntitlement) z, map);
        }
        if (superclass.equals(StandbyPassAvailableSlot.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableSlotRealmProxy.hn(m, (StandbyPassAvailableSlot) z, map);
        }
        if (superclass.equals(StandbyPassAvailableFacility.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableFacilityRealmProxy.hn(m, (StandbyPassAvailableFacility) z, map);
        }
        if (superclass.equals(SpotlightButton.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy.jn(m, (SpotlightButton) z, map);
        }
        if (superclass.equals(SpotlightBanner.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy.hn(m, (SpotlightBanner) z, map);
        }
        if (superclass.equals(Spotlight.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy.ln(m, (Spotlight) z, map);
        }
        if (superclass.equals(SpecifiedUseDate.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy.hn(m, (SpecifiedUseDate) z, map);
        }
        if (superclass.equals(SnapPhotoOperatingV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy.ln(m, (SnapPhotoOperatingV5) z, map);
        }
        if (superclass.equals(SnapPhotoConditionV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.nn(m, (SnapPhotoConditionV5) z, map);
        }
        if (superclass.equals(SnapPhoto.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy.qn(m, (SnapPhoto) z, map);
        }
        if (superclass.equals(ShowRestaurantReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ShowRestaurantReservationV2RealmProxy.yn(m, (ShowRestaurantReservationV2) z, map);
        }
        if (superclass.equals(ShowReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy.yn(m, (ShowReservationV2) z, map);
        }
        if (superclass.equals(ShopProduct.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.fn(m, (ShopProduct) z, map);
        }
        if (superclass.equals(ShopConditionV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.qn(m, (ShopConditionV5) z, map);
        }
        if (superclass.equals(ShopConditionOperatingV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy.nn(m, (ShopConditionOperatingV5) z, map);
        }
        if (superclass.equals(ShopCategory.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.fn(m, (ShopCategory) z, map);
        }
        if (superclass.equals(Shop.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.xn(m, (Shop) z, map);
        }
        if (superclass.equals(ServiceSpotType.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy.hn(m, (ServiceSpotType) z, map);
        }
        if (superclass.equals(ServiceSpot.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.tn(m, (ServiceSpot) z, map);
        }
        if (superclass.equals(SeatImage.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy.hn(m, (SeatImage) z, map);
        }
        if (superclass.equals(SbpAttractionSelectionTime.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.pn(m, (SbpAttractionSelectionTime) z, map);
        }
        if (superclass.equals(SbpAttractionOffer.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionOfferRealmProxy.jn(m, (SbpAttractionOffer) z, map);
        }
        if (superclass.equals(Restriction.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.in(m, (Restriction) z, map);
        }
        if (superclass.equals(RestaurantType.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy.in(m, (RestaurantType) z, map);
        }
        if (superclass.equals(RestaurantReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy.xn(m, (RestaurantReservationV2) z, map);
        }
        if (superclass.equals(RestaurantPrice.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.in(m, (RestaurantPrice) z, map);
        }
        if (superclass.equals(RestaurantOption.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy.fn(m, (RestaurantOption) z, map);
        }
        if (superclass.equals(RestaurantOperatingV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestaurantOperatingV5RealmProxy.nn(m, (RestaurantOperatingV5) z, map);
        }
        if (superclass.equals(RestaurantConditionV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.qn(m, (RestaurantConditionV5) z, map);
        }
        if (superclass.equals(RestaurantCategory.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.hn(m, (RestaurantCategory) z, map);
        }
        if (superclass.equals(Restaurant.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.Bn(m, (Restaurant) z, map);
        }
        if (superclass.equals(RecommendFoodsSalesFacility.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy.gn(m, (RecommendFoodsSalesFacility) z, map);
        }
        if (superclass.equals(RecommendFoodsPriceRange.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy.hn(m, (RecommendFoodsPriceRange) z, map);
        }
        if (superclass.equals(RecommendFoodsPriceInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy.mn(m, (RecommendFoodsPriceInfo) z, map);
        }
        if (superclass.equals(RecommendFoodsPrice.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.gn(m, (RecommendFoodsPrice) z, map);
        }
        if (superclass.equals(RecommendFoodsInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy.nn(m, (RecommendFoodsInfo) z, map);
        }
        if (superclass.equals(ProgramReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy.sn(m, (ProgramReservationV2) z, map);
        }
        if (superclass.equals(PriorityPassSelectionTime.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.nn(m, (PriorityPassSelectionTime) z, map);
        }
        if (superclass.equals(PriorityPassOffer.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PriorityPassOfferRealmProxy.jn(m, (PriorityPassOffer) z, map);
        }
        if (superclass.equals(PriorityPassMasterByCategory.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy.hn(m, (PriorityPassMasterByCategory) z, map);
        }
        if (superclass.equals(PriorityPassMaster.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy.gn(m, (PriorityPassMaster) z, map);
        }
        if (superclass.equals(PriorityPassCancelEntitlement.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PriorityPassCancelEntitlementRealmProxy.fn(m, (PriorityPassCancelEntitlement) z, map);
        }
        if (superclass.equals(PremierAccessSelectionTime.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy.ln(m, (PremierAccessSelectionTime) z, map);
        }
        if (superclass.equals(PremierAccessOfferOption.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy.in(m, (PremierAccessOfferOption) z, map);
        }
        if (superclass.equals(PremierAccessMasterV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy.gn(m, (PremierAccessMasterV3) z, map);
        }
        if (superclass.equals(PremierAccessMasterByCategoryV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy.in(m, (PremierAccessMasterByCategoryV2) z, map);
        }
        if (superclass.equals(PremierAccessEntitlementV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy.jn(m, (PremierAccessEntitlementV2) z, map);
        }
        if (superclass.equals(PremierAccessContentV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy.vn(m, (PremierAccessContentV3) z, map);
        }
        if (superclass.equals(PremierAccessAvailableFacility.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy.hn(m, (PremierAccessAvailableFacility) z, map);
        }
        if (superclass.equals(PhotoShippingAddress.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoShippingAddressRealmProxy.nn(m, (PhotoShippingAddress) z, map);
        }
        if (superclass.equals(PhotoProduct.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy.jn(m, (PhotoProduct) z, map);
        }
        if (superclass.equals(PhotoPrice.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy.jn(m, (PhotoPrice) z, map);
        }
        if (superclass.equals(PhotoPaymentResult.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy.in(m, (PhotoPaymentResult) z, map);
        }
        if (superclass.equals(PhotoPaymentConvenienceStore.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy.in(m, (PhotoPaymentConvenienceStore) z, map);
        }
        if (superclass.equals(PhotoOrderItem.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy.jn(m, (PhotoOrderItem) z, map);
        }
        if (superclass.equals(PhotoOrderHistory.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy.vn(m, (PhotoOrderHistory) z, map);
        }
        if (superclass.equals(PhotoImageV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy.yn(m, (PhotoImageV2) z, map);
        }
        if (superclass.equals(PhotoHistoryShippingAddress.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy.nn(m, (PhotoHistoryShippingAddress) z, map);
        }
        if (superclass.equals(PhotoHistoryBillingAddress.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy.on(m, (PhotoHistoryBillingAddress) z, map);
        }
        if (superclass.equals(PhotoFacility.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy.hn(m, (PhotoFacility) z, map);
        }
        if (superclass.equals(PhotoDeliveryTimeBand.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy.in(m, (PhotoDeliveryTimeBand) z, map);
        }
        if (superclass.equals(PhotoCareerCharSet.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy.in(m, (PhotoCareerCharSet) z, map);
        }
        if (superclass.equals(PhotoBillingAddress.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoBillingAddressRealmProxy.on(m, (PhotoBillingAddress) z, map);
        }
        if (superclass.equals(PartyGroupMember.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy.on(m, (PartyGroupMember) z, map);
        }
        if (superclass.equals(PartyGroup.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.in(m, (PartyGroup) z, map);
        }
        if (superclass.equals(ParkScheduleV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy.jn(m, (ParkScheduleV2) z, map);
        }
        if (superclass.equals(ParkOutArea.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.gn(m, (ParkOutArea) z, map);
        }
        if (superclass.equals(ParkOperationCalendar.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ParkOperationCalendarRealmProxy.on(m, (ParkOperationCalendar) z, map);
        }
        if (superclass.equals(ParkAreaCoordinateV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ParkAreaCoordinateV2RealmProxy.kn(m, (ParkAreaCoordinateV2) z, map);
        }
        if (superclass.equals(OnlineCheckinReserver.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy.ln(m, (OnlineCheckinReserver) z, map);
        }
        if (superclass.equals(OnlineCheckinNotice.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinNoticeRealmProxy.in(m, (OnlineCheckinNotice) z, map);
        }
        if (superclass.equals(OnlineCheckinGuide.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy.ln(m, (OnlineCheckinGuide) z, map);
        }
        if (superclass.equals(OnlineCheckinGroup.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy.kn(m, (OnlineCheckinGroup) z, map);
        }
        if (superclass.equals(OnlineCheckinAssignedMember.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.nn(m, (OnlineCheckinAssignedMember) z, map);
        }
        if (superclass.equals(OnlineCheckinAssignMember.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignMemberRealmProxy.gn(m, (OnlineCheckinAssignMember) z, map);
        }
        if (superclass.equals(NehopsHotelRoom.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy.in(m, (NehopsHotelRoom) z, map);
        }
        if (superclass.equals(NehopsHotelReservation.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy.un(m, (NehopsHotelReservation) z, map);
        }
        if (superclass.equals(MobileOrderOrderInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy.jn(m, (MobileOrderOrderInfo) z, map);
        }
        if (superclass.equals(MobileOrderAvailableInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy.kn(m, (MobileOrderAvailableInfo) z, map);
        }
        if (superclass.equals(MeetingPlace.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy.fn(m, (MeetingPlace) z, map);
        }
        if (superclass.equals(MeasureMasterV4.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy.gn(m, (MeasureMasterV4) z, map);
        }
        if (superclass.equals(MeasureMasterByCategory.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy.jn(m, (MeasureMasterByCategory) z, map);
        }
        if (superclass.equals(InformationV4.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy.in(m, (InformationV4) z, map);
        }
        if (superclass.equals(HotelSpot.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.pn(m, (HotelSpot) z, map);
        }
        if (superclass.equals(HotelRoomOption.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy.fn(m, (HotelRoomOption) z, map);
        }
        if (superclass.equals(HotelRoomGuideRouteStep.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy.mn(m, (HotelRoomGuideRouteStep) z, map);
        }
        if (superclass.equals(HotelRoomGuideRoute.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy.in(m, (HotelRoomGuideRoute) z, map);
        }
        if (superclass.equals(HotelRoom.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy.jn(m, (HotelRoom) z, map);
        }
        if (superclass.equals(HotelReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy.xn(m, (HotelReservationV2) z, map);
        }
        if (superclass.equals(GuideTourReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy.un(m, (GuideTourReservationV2) z, map);
        }
        if (superclass.equals(GreetingSchedule.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.jn(m, (GreetingSchedule) z, map);
        }
        if (superclass.equals(GreetingReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_GreetingReservationV2RealmProxy.vn(m, (GreetingReservationV2) z, map);
        }
        if (superclass.equals(GreetingOperatingV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy.nn(m, (GreetingOperatingV5) z, map);
        }
        if (superclass.equals(GreetingOperatingHour.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.kn(m, (GreetingOperatingHour) z, map);
        }
        if (superclass.equals(GreetingConditionV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.pn(m, (GreetingConditionV5) z, map);
        }
        if (superclass.equals(Greeting.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy.tn(m, (Greeting) z, map);
        }
        if (superclass.equals(FutureMultiAssignedMember.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy.ln(m, (FutureMultiAssignedMember) z, map);
        }
        if (superclass.equals(FutureMultiAssignableMember.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy.mn(m, (FutureMultiAssignableMember) z, map);
        }
        if (superclass.equals(FutureMultiAssignableGroup.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy.hn(m, (FutureMultiAssignableGroup) z, map);
        }
        if (superclass.equals(FutureMultiAssignUser.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy.ln(m, (FutureMultiAssignUser) z, map);
        }
        if (superclass.equals(FastPassStandardV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.mn(m, (FastPassStandardV2) z, map);
        }
        if (superclass.equals(FastPassStandardEntitlementV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy.in(m, (FastPassStandardEntitlementV2) z, map);
        }
        if (superclass.equals(FastPassReSelectionFacility.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FastPassReSelectionFacilityRealmProxy.gn(m, (FastPassReSelectionFacility) z, map);
        }
        if (superclass.equals(FastPassNonStandardV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.rn(m, (FastPassNonStandardV3) z, map);
        }
        if (superclass.equals(FastPassNonStandardEntitlementV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy.nn(m, (FastPassNonStandardEntitlementV3) z, map);
        }
        if (superclass.equals(FastPassNonStandardAvailableFacility.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy.jn(m, (FastPassNonStandardAvailableFacility) z, map);
        }
        if (superclass.equals(FastPassAvailableFacility.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy.gn(m, (FastPassAvailableFacility) z, map);
        }
        if (superclass.equals(FacilityScheduleAnnotaion.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.gn(m, (FacilityScheduleAnnotaion) z, map);
        }
        if (superclass.equals(FacilityFilterGroup.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy.kn(m, (FacilityFilterGroup) z, map);
        }
        if (superclass.equals(FacilityFilter.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy.ln(m, (FacilityFilter) z, map);
        }
        if (superclass.equals(EventProgramType.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy.gn(m, (EventProgramType) z, map);
        }
        if (superclass.equals(EventProgram.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.jn(m, (EventProgram) z, map);
        }
        if (superclass.equals(EntryRequestTicketStatusInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestTicketStatusInfoRealmProxy.jn(m, (EntryRequestTicketStatusInfo) z, map);
        }
        if (superclass.equals(EntryRequestSeatTypeInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy.mn(m, (EntryRequestSeatTypeInfo) z, map);
        }
        if (superclass.equals(EntryRequestOfferOption.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy.in(m, (EntryRequestOfferOption) z, map);
        }
        if (superclass.equals(EntryRequestOfferHistoryV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy.Vn(m, (EntryRequestOfferHistoryV2) z, map);
        }
        if (superclass.equals(EntryRequestOfferHistoryTicketInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy.hn(m, (EntryRequestOfferHistoryTicketInfo) z, map);
        }
        if (superclass.equals(EntryRequestOfferFastPass.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy.gn(m, (EntryRequestOfferFastPass) z, map);
        }
        if (superclass.equals(EntryRequestMasterV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy.hn(m, (EntryRequestMasterV2) z, map);
        }
        if (superclass.equals(EntryRequestFacilityV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityV2RealmProxy.yn(m, (EntryRequestFacilityV2) z, map);
        }
        if (superclass.equals(EntryRequestFacilityStage.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy.qn(m, (EntryRequestFacilityStage) z, map);
        }
        if (superclass.equals(EntryRequestFacilityMaster.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy.Jn(m, (EntryRequestFacilityMaster) z, map);
        }
        if (superclass.equals(EntryRequestAreaInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy.in(m, (EntryRequestAreaInfo) z, map);
        }
        if (superclass.equals(EntertainmentType.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy.hn(m, (EntertainmentType) z, map);
        }
        if (superclass.equals(EntertainmentSchedule.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.mn(m, (EntertainmentSchedule) z, map);
        }
        if (superclass.equals(EntertainmentOperatingV7.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy.qn(m, (EntertainmentOperatingV7) z, map);
        }
        if (superclass.equals(EntertainmentOperatingHour.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.jn(m, (EntertainmentOperatingHour) z, map);
        }
        if (superclass.equals(EntertainmentEffect.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.fn(m, (EntertainmentEffect) z, map);
        }
        if (superclass.equals(EntertainmentConditionV7.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.ln(m, (EntertainmentConditionV7) z, map);
        }
        if (superclass.equals(Entertainment.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.An(m, (Entertainment) z, map);
        }
        if (superclass.equals(ChildDetail.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy.hn(m, (ChildDetail) z, map);
        }
        if (superclass.equals(CharacterSpecify.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy.hn(m, (CharacterSpecify) z, map);
        }
        if (superclass.equals(CameramanOperatingV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy.mn(m, (CameramanOperatingV2) z, map);
        }
        if (superclass.equals(CameramanConditionV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.kn(m, (CameramanConditionV2) z, map);
        }
        if (superclass.equals(BbqReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy.vn(m, (BbqReservationV2) z, map);
        }
        if (superclass.equals(Avatar.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AvatarRealmProxy.hn(m, (Avatar) z, map);
        }
        if (superclass.equals(AvailablePark.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy.in(m, (AvailablePark) z, map);
        }
        if (superclass.equals(AttractionV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy.vn(m, (AttractionV2) z, map);
        }
        if (superclass.equals(AttractionType.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy.fn(m, (AttractionType) z, map);
        }
        if (superclass.equals(AttractionEffect.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.fn(m, (AttractionEffect) z, map);
        }
        if (superclass.equals(AttractionConditionV7.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.vn(m, (AttractionConditionV7) z, map);
        }
        if (superclass.equals(AttractionConditionOperatingV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy.nn(m, (AttractionConditionOperatingV5) z, map);
        }
        if (superclass.equals(Area.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.hn(m, (Area) z, map);
        }
        if (superclass.equals(Announcement.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.gn(m, (Announcement) z, map);
        }
        if (superclass.equals(Actor.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy.gn(m, (Actor) z, map);
        }
        if (superclass.equals(Accessibility.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.gn(m, (Accessibility) z, map);
        }
        if (superclass.equals(TicketGroupResponseV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_TicketGroupResponseV3RealmProxy.gn(m, (TicketGroupResponseV3) z, map);
        }
        if (superclass.equals(StandbyPassSelectionTimeResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassSelectionTimeResponseRealmProxy.gn(m, (StandbyPassSelectionTimeResponse) z, map);
        }
        if (superclass.equals(StandbyPassOfferResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassOfferResponseRealmProxy.ln(m, (StandbyPassOfferResponse) z, map);
        }
        if (superclass.equals(StandbyPassBookResponseV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassBookResponseV3RealmProxy.gn(m, (StandbyPassBookResponseV3) z, map);
        }
        if (superclass.equals(StandbyPassAvailableFacilityResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassAvailableFacilityResponseRealmProxy.gn(m, (StandbyPassAvailableFacilityResponse) z, map);
        }
        if (superclass.equals(SpotlightResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_SpotlightResponseRealmProxy.gn(m, (SpotlightResponse) z, map);
        }
        if (superclass.equals(SbpAttractionSelectionTimeResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionSelectionTimeResponseRealmProxy.gn(m, (SbpAttractionSelectionTimeResponse) z, map);
        }
        if (superclass.equals(SbpAttractionOffersResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionOffersResponseRealmProxy.jn(m, (SbpAttractionOffersResponse) z, map);
        }
        if (superclass.equals(SbpAttractionCancelEntitlementResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionCancelEntitlementResponseRealmProxy.gn(m, (SbpAttractionCancelEntitlementResponse) z, map);
        }
        if (superclass.equals(SbpAttractionBookOfferResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionBookOfferResponseRealmProxy.hn(m, (SbpAttractionBookOfferResponse) z, map);
        }
        if (superclass.equals(ReservationHistoriesResponseV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_ReservationHistoriesResponseV2RealmProxy.pn(m, (ReservationHistoriesResponseV2) z, map);
        }
        if (superclass.equals(RegisterDeviceResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_RegisterDeviceResponseRealmProxy.gn(m, (RegisterDeviceResponse) z, map);
        }
        if (superclass.equals(RecommendFoodsResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_RecommendFoodsResponseRealmProxy.gn(m, (RecommendFoodsResponse) z, map);
        }
        if (superclass.equals(PriorityPassSelectionTimeResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassSelectionTimeResponseRealmProxy.hn(m, (PriorityPassSelectionTimeResponse) z, map);
        }
        if (superclass.equals(PriorityPassOffersResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassOffersResponseRealmProxy.jn(m, (PriorityPassOffersResponse) z, map);
        }
        if (superclass.equals(PriorityPassCancelEntitlementResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassCancelEntitlementResponseRealmProxy.gn(m, (PriorityPassCancelEntitlementResponse) z, map);
        }
        if (superclass.equals(PriorityPassBookOfferResponseV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassBookOfferResponseV2RealmProxy.hn(m, (PriorityPassBookOfferResponseV2) z, map);
        }
        if (superclass.equals(PhotoYamatoResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy.in(m, (PhotoYamatoResponse) z, map);
        }
        if (superclass.equals(PhotoOrderResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderResponseRealmProxy.gn(m, (PhotoOrderResponse) z, map);
        }
        if (superclass.equals(PhotoOrderRegistResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderRegistResponseRealmProxy.mn(m, (PhotoOrderRegistResponse) z, map);
        }
        if (superclass.equals(PhotoOrderCheckoutResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutResponseRealmProxy.ln(m, (PhotoOrderCheckoutResponse) z, map);
        }
        if (superclass.equals(PhotoOrderCheckoutAuthorizeResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutAuthorizeResponseRealmProxy.hn(m, (PhotoOrderCheckoutAuthorizeResponse) z, map);
        }
        if (superclass.equals(PhotoOrderAuthorizeResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderAuthorizeResponseRealmProxy.jn(m, (PhotoOrderAuthorizeResponse) z, map);
        }
        if (superclass.equals(PhotoNewImageResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoNewImageResponseRealmProxy.hn(m, (PhotoNewImageResponse) z, map);
        }
        if (superclass.equals(PhotoMasterResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoMasterResponseRealmProxy.jn(m, (PhotoMasterResponse) z, map);
        }
        if (superclass.equals(PhotoGetPhotosResponseV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetPhotosResponseV2RealmProxy.hn(m, (PhotoGetPhotosResponseV2) z, map);
        }
        if (superclass.equals(PhotoGetKeyResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetKeyResponseRealmProxy.hn(m, (PhotoGetKeyResponse) z, map);
        }
        if (superclass.equals(PhotoCvsResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy.in(m, (PhotoCvsResponse) z, map);
        }
        if (superclass.equals(PhotoAtmResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy.jn(m, (PhotoAtmResponse) z, map);
        }
        if (superclass.equals(PhotoAddressResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAddressResponseRealmProxy.kn(m, (PhotoAddressResponse) z, map);
        }
        if (superclass.equals(PartyGroupResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupResponseRealmProxy.gn(m, (PartyGroupResponse) z, map);
        }
        if (superclass.equals(PartyGroupListResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupListResponseRealmProxy.gn(m, (PartyGroupListResponse) z, map);
        }
        if (superclass.equals(PartyGroupInvitationResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupInvitationResponseRealmProxy.gn(m, (PartyGroupInvitationResponse) z, map);
        }
        if (superclass.equals(ParkConditionResponseV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_ParkConditionResponseV3RealmProxy.in(m, (ParkConditionResponseV3) z, map);
        }
        if (superclass.equals(OnlineCheckinGroupResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupResponseRealmProxy.gn(m, (OnlineCheckinGroupResponse) z, map);
        }
        if (superclass.equals(OnlineCheckinGroupRegistrationResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupRegistrationResponseRealmProxy.gn(m, (OnlineCheckinGroupRegistrationResponse) z, map);
        }
        if (superclass.equals(MobileOrderGetOrderResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderGetOrderResponseRealmProxy.gn(m, (MobileOrderGetOrderResponse) z, map);
        }
        if (superclass.equals(MobileOrderAvailableTicketResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderAvailableTicketResponseRealmProxy.gn(m, (MobileOrderAvailableTicketResponse) z, map);
        }
        if (superclass.equals(InformationResponseV4.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_InformationResponseV4RealmProxy.hn(m, (InformationResponseV4) z, map);
        }
        if (superclass.equals(HolidayMasterResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_HolidayMasterResponseRealmProxy.gn(m, (HolidayMasterResponse) z, map);
        }
        if (superclass.equals(GetEntryRequestOfferHistoriesResponseV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_GetEntryRequestOfferHistoriesResponseV2RealmProxy.gn(m, (GetEntryRequestOfferHistoriesResponseV2) z, map);
        }
        if (superclass.equals(FutureMultiAssignResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_FutureMultiAssignResponseRealmProxy.in(m, (FutureMultiAssignResponse) z, map);
        }
        if (superclass.equals(FastPassUpdateReasonResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassUpdateReasonResponseRealmProxy.gn(m, (FastPassUpdateReasonResponse) z, map);
        }
        if (superclass.equals(FastPassEntitlementResponseV6.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassEntitlementResponseV6RealmProxy.mn(m, (FastPassEntitlementResponseV6) z, map);
        }
        if (superclass.equals(FacilitySuspensionResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitySuspensionResponseRealmProxy.ln(m, (FacilitySuspensionResponse) z, map);
        }
        if (superclass.equals(FacilityScheduleResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityScheduleResponseRealmProxy.jn(m, (FacilityScheduleResponse) z, map);
        }
        if (superclass.equals(FacilityFilterResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityFilterResponseRealmProxy.gn(m, (FacilityFilterResponse) z, map);
        }
        if (superclass.equals(FacilityConditionResponseV7.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityConditionResponseV7RealmProxy.ln(m, (FacilityConditionResponseV7) z, map);
        }
        if (superclass.equals(FacilitiesResponseV4.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitiesResponseV4RealmProxy.on(m, (FacilitiesResponseV4) z, map);
        }
        if (superclass.equals(EntryRequestOfferResponseV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferResponseV2RealmProxy.nn(m, (EntryRequestOfferResponseV2) z, map);
        }
        if (superclass.equals(EntryRequestOfferPreparationResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferPreparationResponseRealmProxy.hn(m, (EntryRequestOfferPreparationResponse) z, map);
        }
        if (superclass.equals(CreditCardResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_CreditCardResponseRealmProxy.in(m, (CreditCardResponse) z, map);
        }
        if (superclass.equals(ApplicationUpdateResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationUpdateResponseRealmProxy.gn(m, (ApplicationUpdateResponse) z, map);
        }
        if (superclass.equals(ApplicationGeneralMasterResponseV8.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationGeneralMasterResponseV8RealmProxy.kn(m, (ApplicationGeneralMasterResponseV8) z, map);
        }
        if (superclass.equals(PremierAccessCheckBeforeRequest.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy.jn(m, (PremierAccessCheckBeforeRequest) z, map);
        }
        throw io.realm.internal.p.i(superclass);
    }

    @Override // io.realm.internal.p
    public void r(M m, Collection<? extends Z> collection) {
        Object obj;
        Iterator<? extends Z> it = collection.iterator();
        HashMap map = new HashMap(collection.size());
        if (it.hasNext()) {
            Z next = it.next();
            Class<?> superclass = next instanceof io.realm.internal.o ? next.getClass().getSuperclass() : next.getClass();
            Object obj2 = TicketStatus.class;
            Object obj3 = TicketUsedStatusResponseV3.class;
            Object obj4 = TimeDivision.class;
            Object obj5 = UpdateTicketGroupUseDate.class;
            Object obj6 = Url.class;
            Object obj7 = Venue.class;
            Object obj8 = ViewingLocation.class;
            Object obj9 = AuthRealmObject.class;
            if (superclass.equals(RealmString.class)) {
                obj = AvatarImageRealmObject.class;
                jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, (RealmString) next, map);
            } else {
                obj = AvatarImageRealmObject.class;
                if (superclass.equals(RealmLong.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmLongRealmProxy.gn(m, (RealmLong) next, map);
                } else if (superclass.equals(RealmInt.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmIntRealmProxy.gn(m, (RealmInt) next, map);
                } else if (superclass.equals(RealmDouble.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmDoubleRealmProxy.gn(m, (RealmDouble) next, map);
                } else if (superclass.equals(UserInfoRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_UserInfoRealmObjectRealmProxy.rn(m, (UserInfoRealmObject) next, map);
                } else if (superclass.equals(SmartKeyRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_SmartKeyRealmObjectRealmProxy.ao(m, (SmartKeyRealmObject) next, map);
                } else if (superclass.equals(RadioNodeTokenRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_RadioNodeTokenRealmObjectRealmProxy.ln(m, (RadioNodeTokenRealmObject) next, map);
                } else if (superclass.equals(PushNotificationNewsRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_PushNotificationNewsRealmObjectRealmProxy.rn(m, (PushNotificationNewsRealmObject) next, map);
                } else if (superclass.equals(OnlineCheckInNoticeInfo.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy.on(m, (OnlineCheckInNoticeInfo) next, map);
                } else if (superclass.equals(NewsRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_NewsRealmObjectRealmProxy.xn(m, (NewsRealmObject) next, map);
                } else if (superclass.equals(LatestLatLng.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_LatestLatLngRealmProxy.jn(m, (LatestLatLng) next, map);
                } else if (superclass.equals(LastModifiedRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_LastModifiedRealmObjectRealmProxy.kn(m, (LastModifiedRealmObject) next, map);
                } else if (superclass.equals(ETagRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_ETagRealmObjectRealmProxy.kn(m, (ETagRealmObject) next, map);
                } else if (superclass.equals(obj)) {
                    obj = obj;
                    jp_tokyodisneyresort_portalapp_domain_realm_AvatarImageRealmObjectRealmProxy.hn(m, (AvatarImageRealmObject) next, map);
                } else if (superclass.equals(obj9)) {
                    obj = obj;
                    obj9 = obj9;
                    jp_tokyodisneyresort_portalapp_domain_realm_AuthRealmObjectRealmProxy.nn(m, (AuthRealmObject) next, map);
                } else if (superclass.equals(obj8)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.fn(m, (ViewingLocation) next, map);
                } else if (superclass.equals(obj7)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy.fn(m, (Venue) next, map);
                } else if (superclass.equals(obj6)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    jp_tokyodisneyresort_portalapp_domain_data_UrlRealmProxy.hn(m, (Url) next, map);
                } else if (superclass.equals(obj5)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    jp_tokyodisneyresort_portalapp_domain_data_UpdateTicketGroupUseDateRealmProxy.hn(m, (UpdateTicketGroupUseDate) next, map);
                } else if (superclass.equals(obj4)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    jp_tokyodisneyresort_portalapp_domain_data_TimeDivisionRealmProxy.gn(m, (TimeDivision) next, map);
                } else if (superclass.equals(obj3)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy.mn(m, (TicketUsedStatusResponseV3) next, map);
                } else if (superclass.equals(obj2)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy.hn(m, (TicketStatus) next, map);
                } else if (superclass.equals(TicketSaleCondition.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy.hn(m, (TicketSaleCondition) next, map);
                } else if (superclass.equals(TicketReservationV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy.tn(m, (TicketReservationV2) next, map);
                } else if (superclass.equals(TicketInfoV7.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy.yo(m, (TicketInfoV7) next, map);
                } else if (superclass.equals(TicketGroupV3.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy.jn(m, (TicketGroupV3) next, map);
                } else if (superclass.equals(TicketGroupTicketV3.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy.kn(m, (TicketGroupTicketV3) next, map);
                } else if (superclass.equals(Tag.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.fn(m, (Tag) next, map);
                } else if (superclass.equals(SuspensionAnnotaion.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy.gn(m, (SuspensionAnnotaion) next, map);
                } else if (superclass.equals(Suspension.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.jn(m, (Suspension) next, map);
                } else if (superclass.equals(Station.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy.pn(m, (Station) next, map);
                } else if (superclass.equals(StandbyPassSelectionTime.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy.gn(m, (StandbyPassSelectionTime) next, map);
                } else if (superclass.equals(StandbyPassMaster.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy.gn(m, (StandbyPassMaster) next, map);
                } else if (superclass.equals(StandbyPassHourlyAvailability.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassHourlyAvailabilityRealmProxy.hn(m, (StandbyPassHourlyAvailability) next, map);
                } else if (superclass.equals(StandbyPassCategory.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy.hn(m, (StandbyPassCategory) next, map);
                } else if (superclass.equals(StandbyPassCancelEntitlement.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCancelEntitlementRealmProxy.fn(m, (StandbyPassCancelEntitlement) next, map);
                } else if (superclass.equals(StandbyPassAvailableSlot.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableSlotRealmProxy.hn(m, (StandbyPassAvailableSlot) next, map);
                } else if (superclass.equals(StandbyPassAvailableFacility.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableFacilityRealmProxy.hn(m, (StandbyPassAvailableFacility) next, map);
                } else if (superclass.equals(SpotlightButton.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy.jn(m, (SpotlightButton) next, map);
                } else if (superclass.equals(SpotlightBanner.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy.hn(m, (SpotlightBanner) next, map);
                } else if (superclass.equals(Spotlight.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy.ln(m, (Spotlight) next, map);
                } else if (superclass.equals(SpecifiedUseDate.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy.hn(m, (SpecifiedUseDate) next, map);
                } else if (superclass.equals(SnapPhotoOperatingV5.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy.ln(m, (SnapPhotoOperatingV5) next, map);
                } else if (superclass.equals(SnapPhotoConditionV5.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.nn(m, (SnapPhotoConditionV5) next, map);
                } else if (superclass.equals(SnapPhoto.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy.qn(m, (SnapPhoto) next, map);
                } else if (superclass.equals(ShowRestaurantReservationV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ShowRestaurantReservationV2RealmProxy.yn(m, (ShowRestaurantReservationV2) next, map);
                } else if (superclass.equals(ShowReservationV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy.yn(m, (ShowReservationV2) next, map);
                } else if (superclass.equals(ShopProduct.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.fn(m, (ShopProduct) next, map);
                } else if (superclass.equals(ShopConditionV5.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.qn(m, (ShopConditionV5) next, map);
                } else if (superclass.equals(ShopConditionOperatingV5.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy.nn(m, (ShopConditionOperatingV5) next, map);
                } else if (superclass.equals(ShopCategory.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.fn(m, (ShopCategory) next, map);
                } else if (superclass.equals(Shop.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.xn(m, (Shop) next, map);
                } else if (superclass.equals(ServiceSpotType.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy.hn(m, (ServiceSpotType) next, map);
                } else if (superclass.equals(ServiceSpot.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.tn(m, (ServiceSpot) next, map);
                } else if (superclass.equals(SeatImage.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy.hn(m, (SeatImage) next, map);
                } else if (superclass.equals(SbpAttractionSelectionTime.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.pn(m, (SbpAttractionSelectionTime) next, map);
                } else if (superclass.equals(SbpAttractionOffer.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionOfferRealmProxy.jn(m, (SbpAttractionOffer) next, map);
                } else if (superclass.equals(Restriction.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.in(m, (Restriction) next, map);
                } else if (superclass.equals(RestaurantType.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy.in(m, (RestaurantType) next, map);
                } else if (superclass.equals(RestaurantReservationV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy.xn(m, (RestaurantReservationV2) next, map);
                } else if (superclass.equals(RestaurantPrice.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.in(m, (RestaurantPrice) next, map);
                } else if (superclass.equals(RestaurantOption.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy.fn(m, (RestaurantOption) next, map);
                } else if (superclass.equals(RestaurantOperatingV5.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantOperatingV5RealmProxy.nn(m, (RestaurantOperatingV5) next, map);
                } else if (superclass.equals(RestaurantConditionV5.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.qn(m, (RestaurantConditionV5) next, map);
                } else if (superclass.equals(RestaurantCategory.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.hn(m, (RestaurantCategory) next, map);
                } else if (superclass.equals(Restaurant.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.Bn(m, (Restaurant) next, map);
                } else if (superclass.equals(RecommendFoodsSalesFacility.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy.gn(m, (RecommendFoodsSalesFacility) next, map);
                } else if (superclass.equals(RecommendFoodsPriceRange.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy.hn(m, (RecommendFoodsPriceRange) next, map);
                } else if (superclass.equals(RecommendFoodsPriceInfo.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy.mn(m, (RecommendFoodsPriceInfo) next, map);
                } else if (superclass.equals(RecommendFoodsPrice.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.gn(m, (RecommendFoodsPrice) next, map);
                } else if (superclass.equals(RecommendFoodsInfo.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy.nn(m, (RecommendFoodsInfo) next, map);
                } else if (superclass.equals(ProgramReservationV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy.sn(m, (ProgramReservationV2) next, map);
                } else if (superclass.equals(PriorityPassSelectionTime.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.nn(m, (PriorityPassSelectionTime) next, map);
                } else if (superclass.equals(PriorityPassOffer.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PriorityPassOfferRealmProxy.jn(m, (PriorityPassOffer) next, map);
                } else if (superclass.equals(PriorityPassMasterByCategory.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy.hn(m, (PriorityPassMasterByCategory) next, map);
                } else if (superclass.equals(PriorityPassMaster.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy.gn(m, (PriorityPassMaster) next, map);
                } else if (superclass.equals(PriorityPassCancelEntitlement.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PriorityPassCancelEntitlementRealmProxy.fn(m, (PriorityPassCancelEntitlement) next, map);
                } else if (superclass.equals(PremierAccessSelectionTime.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy.ln(m, (PremierAccessSelectionTime) next, map);
                } else if (superclass.equals(PremierAccessOfferOption.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy.in(m, (PremierAccessOfferOption) next, map);
                } else if (superclass.equals(PremierAccessMasterV3.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy.gn(m, (PremierAccessMasterV3) next, map);
                } else if (superclass.equals(PremierAccessMasterByCategoryV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy.in(m, (PremierAccessMasterByCategoryV2) next, map);
                } else if (superclass.equals(PremierAccessEntitlementV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy.jn(m, (PremierAccessEntitlementV2) next, map);
                } else if (superclass.equals(PremierAccessContentV3.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy.vn(m, (PremierAccessContentV3) next, map);
                } else if (superclass.equals(PremierAccessAvailableFacility.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy.hn(m, (PremierAccessAvailableFacility) next, map);
                } else if (superclass.equals(PhotoShippingAddress.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoShippingAddressRealmProxy.nn(m, (PhotoShippingAddress) next, map);
                } else if (superclass.equals(PhotoProduct.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy.jn(m, (PhotoProduct) next, map);
                } else if (superclass.equals(PhotoPrice.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy.jn(m, (PhotoPrice) next, map);
                } else if (superclass.equals(PhotoPaymentResult.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy.in(m, (PhotoPaymentResult) next, map);
                } else if (superclass.equals(PhotoPaymentConvenienceStore.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy.in(m, (PhotoPaymentConvenienceStore) next, map);
                } else if (superclass.equals(PhotoOrderItem.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy.jn(m, (PhotoOrderItem) next, map);
                } else if (superclass.equals(PhotoOrderHistory.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy.vn(m, (PhotoOrderHistory) next, map);
                } else if (superclass.equals(PhotoImageV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy.yn(m, (PhotoImageV2) next, map);
                } else if (superclass.equals(PhotoHistoryShippingAddress.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy.nn(m, (PhotoHistoryShippingAddress) next, map);
                } else if (superclass.equals(PhotoHistoryBillingAddress.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy.on(m, (PhotoHistoryBillingAddress) next, map);
                } else if (superclass.equals(PhotoFacility.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy.hn(m, (PhotoFacility) next, map);
                } else if (superclass.equals(PhotoDeliveryTimeBand.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy.in(m, (PhotoDeliveryTimeBand) next, map);
                } else if (superclass.equals(PhotoCareerCharSet.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy.in(m, (PhotoCareerCharSet) next, map);
                } else if (superclass.equals(PhotoBillingAddress.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoBillingAddressRealmProxy.on(m, (PhotoBillingAddress) next, map);
                } else if (superclass.equals(PartyGroupMember.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy.on(m, (PartyGroupMember) next, map);
                } else if (superclass.equals(PartyGroup.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.in(m, (PartyGroup) next, map);
                } else if (superclass.equals(ParkScheduleV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy.jn(m, (ParkScheduleV2) next, map);
                } else if (superclass.equals(ParkOutArea.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.gn(m, (ParkOutArea) next, map);
                } else if (superclass.equals(ParkOperationCalendar.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ParkOperationCalendarRealmProxy.on(m, (ParkOperationCalendar) next, map);
                } else if (superclass.equals(ParkAreaCoordinateV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ParkAreaCoordinateV2RealmProxy.kn(m, (ParkAreaCoordinateV2) next, map);
                } else if (superclass.equals(OnlineCheckinReserver.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy.ln(m, (OnlineCheckinReserver) next, map);
                } else if (superclass.equals(OnlineCheckinNotice.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinNoticeRealmProxy.in(m, (OnlineCheckinNotice) next, map);
                } else if (superclass.equals(OnlineCheckinGuide.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy.ln(m, (OnlineCheckinGuide) next, map);
                } else if (superclass.equals(OnlineCheckinGroup.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy.kn(m, (OnlineCheckinGroup) next, map);
                } else if (superclass.equals(OnlineCheckinAssignedMember.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.nn(m, (OnlineCheckinAssignedMember) next, map);
                } else if (superclass.equals(OnlineCheckinAssignMember.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignMemberRealmProxy.gn(m, (OnlineCheckinAssignMember) next, map);
                } else if (superclass.equals(NehopsHotelRoom.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy.in(m, (NehopsHotelRoom) next, map);
                } else if (superclass.equals(NehopsHotelReservation.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy.un(m, (NehopsHotelReservation) next, map);
                } else if (superclass.equals(MobileOrderOrderInfo.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy.jn(m, (MobileOrderOrderInfo) next, map);
                } else if (superclass.equals(MobileOrderAvailableInfo.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy.kn(m, (MobileOrderAvailableInfo) next, map);
                } else if (superclass.equals(MeetingPlace.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy.fn(m, (MeetingPlace) next, map);
                } else if (superclass.equals(MeasureMasterV4.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy.gn(m, (MeasureMasterV4) next, map);
                } else if (superclass.equals(MeasureMasterByCategory.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy.jn(m, (MeasureMasterByCategory) next, map);
                } else if (superclass.equals(InformationV4.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy.in(m, (InformationV4) next, map);
                } else if (superclass.equals(HotelSpot.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.pn(m, (HotelSpot) next, map);
                } else if (superclass.equals(HotelRoomOption.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy.fn(m, (HotelRoomOption) next, map);
                } else if (superclass.equals(HotelRoomGuideRouteStep.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy.mn(m, (HotelRoomGuideRouteStep) next, map);
                } else if (superclass.equals(HotelRoomGuideRoute.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy.in(m, (HotelRoomGuideRoute) next, map);
                } else if (superclass.equals(HotelRoom.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy.jn(m, (HotelRoom) next, map);
                } else if (superclass.equals(HotelReservationV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy.xn(m, (HotelReservationV2) next, map);
                } else if (superclass.equals(GuideTourReservationV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy.un(m, (GuideTourReservationV2) next, map);
                } else if (superclass.equals(GreetingSchedule.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.jn(m, (GreetingSchedule) next, map);
                } else if (superclass.equals(GreetingReservationV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_GreetingReservationV2RealmProxy.vn(m, (GreetingReservationV2) next, map);
                } else if (superclass.equals(GreetingOperatingV5.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy.nn(m, (GreetingOperatingV5) next, map);
                } else if (superclass.equals(GreetingOperatingHour.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.kn(m, (GreetingOperatingHour) next, map);
                } else if (superclass.equals(GreetingConditionV5.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.pn(m, (GreetingConditionV5) next, map);
                } else if (superclass.equals(Greeting.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy.tn(m, (Greeting) next, map);
                } else if (superclass.equals(FutureMultiAssignedMember.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy.ln(m, (FutureMultiAssignedMember) next, map);
                } else if (superclass.equals(FutureMultiAssignableMember.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy.mn(m, (FutureMultiAssignableMember) next, map);
                } else if (superclass.equals(FutureMultiAssignableGroup.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy.hn(m, (FutureMultiAssignableGroup) next, map);
                } else if (superclass.equals(FutureMultiAssignUser.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy.ln(m, (FutureMultiAssignUser) next, map);
                } else if (superclass.equals(FastPassStandardV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.mn(m, (FastPassStandardV2) next, map);
                } else if (superclass.equals(FastPassStandardEntitlementV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy.in(m, (FastPassStandardEntitlementV2) next, map);
                } else if (superclass.equals(FastPassReSelectionFacility.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassReSelectionFacilityRealmProxy.gn(m, (FastPassReSelectionFacility) next, map);
                } else if (superclass.equals(FastPassNonStandardV3.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.rn(m, (FastPassNonStandardV3) next, map);
                } else if (superclass.equals(FastPassNonStandardEntitlementV3.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy.nn(m, (FastPassNonStandardEntitlementV3) next, map);
                } else if (superclass.equals(FastPassNonStandardAvailableFacility.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy.jn(m, (FastPassNonStandardAvailableFacility) next, map);
                } else if (superclass.equals(FastPassAvailableFacility.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy.gn(m, (FastPassAvailableFacility) next, map);
                } else if (superclass.equals(FacilityScheduleAnnotaion.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.gn(m, (FacilityScheduleAnnotaion) next, map);
                } else if (superclass.equals(FacilityFilterGroup.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy.kn(m, (FacilityFilterGroup) next, map);
                } else if (superclass.equals(FacilityFilter.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy.ln(m, (FacilityFilter) next, map);
                } else if (superclass.equals(EventProgramType.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy.gn(m, (EventProgramType) next, map);
                } else if (superclass.equals(EventProgram.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.jn(m, (EventProgram) next, map);
                } else if (superclass.equals(EntryRequestTicketStatusInfo.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestTicketStatusInfoRealmProxy.jn(m, (EntryRequestTicketStatusInfo) next, map);
                } else if (superclass.equals(EntryRequestSeatTypeInfo.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy.mn(m, (EntryRequestSeatTypeInfo) next, map);
                } else if (superclass.equals(EntryRequestOfferOption.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy.in(m, (EntryRequestOfferOption) next, map);
                } else if (superclass.equals(EntryRequestOfferHistoryV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy.Vn(m, (EntryRequestOfferHistoryV2) next, map);
                } else if (superclass.equals(EntryRequestOfferHistoryTicketInfo.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy.hn(m, (EntryRequestOfferHistoryTicketInfo) next, map);
                } else if (superclass.equals(EntryRequestOfferFastPass.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy.gn(m, (EntryRequestOfferFastPass) next, map);
                } else if (superclass.equals(EntryRequestMasterV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy.hn(m, (EntryRequestMasterV2) next, map);
                } else if (superclass.equals(EntryRequestFacilityV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityV2RealmProxy.yn(m, (EntryRequestFacilityV2) next, map);
                } else if (superclass.equals(EntryRequestFacilityStage.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy.qn(m, (EntryRequestFacilityStage) next, map);
                } else if (superclass.equals(EntryRequestFacilityMaster.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy.Jn(m, (EntryRequestFacilityMaster) next, map);
                } else if (superclass.equals(EntryRequestAreaInfo.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy.in(m, (EntryRequestAreaInfo) next, map);
                } else if (superclass.equals(EntertainmentType.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy.hn(m, (EntertainmentType) next, map);
                } else if (superclass.equals(EntertainmentSchedule.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.mn(m, (EntertainmentSchedule) next, map);
                } else if (superclass.equals(EntertainmentOperatingV7.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy.qn(m, (EntertainmentOperatingV7) next, map);
                } else if (superclass.equals(EntertainmentOperatingHour.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.jn(m, (EntertainmentOperatingHour) next, map);
                } else if (superclass.equals(EntertainmentEffect.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.fn(m, (EntertainmentEffect) next, map);
                } else if (superclass.equals(EntertainmentConditionV7.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.ln(m, (EntertainmentConditionV7) next, map);
                } else if (superclass.equals(Entertainment.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.An(m, (Entertainment) next, map);
                } else if (superclass.equals(ChildDetail.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy.hn(m, (ChildDetail) next, map);
                } else if (superclass.equals(CharacterSpecify.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy.hn(m, (CharacterSpecify) next, map);
                } else if (superclass.equals(CameramanOperatingV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy.mn(m, (CameramanOperatingV2) next, map);
                } else if (superclass.equals(CameramanConditionV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.kn(m, (CameramanConditionV2) next, map);
                } else if (superclass.equals(BbqReservationV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy.vn(m, (BbqReservationV2) next, map);
                } else if (superclass.equals(Avatar.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_AvatarRealmProxy.hn(m, (Avatar) next, map);
                } else if (superclass.equals(AvailablePark.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy.in(m, (AvailablePark) next, map);
                } else if (superclass.equals(AttractionV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy.vn(m, (AttractionV2) next, map);
                } else if (superclass.equals(AttractionType.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy.fn(m, (AttractionType) next, map);
                } else if (superclass.equals(AttractionEffect.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.fn(m, (AttractionEffect) next, map);
                } else if (superclass.equals(AttractionConditionV7.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.vn(m, (AttractionConditionV7) next, map);
                } else if (superclass.equals(AttractionConditionOperatingV5.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy.nn(m, (AttractionConditionOperatingV5) next, map);
                } else if (superclass.equals(Area.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.hn(m, (Area) next, map);
                } else if (superclass.equals(Announcement.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.gn(m, (Announcement) next, map);
                } else if (superclass.equals(Actor.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy.gn(m, (Actor) next, map);
                } else if (superclass.equals(Accessibility.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.gn(m, (Accessibility) next, map);
                } else if (superclass.equals(TicketGroupResponseV3.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_TicketGroupResponseV3RealmProxy.gn(m, (TicketGroupResponseV3) next, map);
                } else if (superclass.equals(StandbyPassSelectionTimeResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassSelectionTimeResponseRealmProxy.gn(m, (StandbyPassSelectionTimeResponse) next, map);
                } else if (superclass.equals(StandbyPassOfferResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassOfferResponseRealmProxy.ln(m, (StandbyPassOfferResponse) next, map);
                } else if (superclass.equals(StandbyPassBookResponseV3.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassBookResponseV3RealmProxy.gn(m, (StandbyPassBookResponseV3) next, map);
                } else if (superclass.equals(StandbyPassAvailableFacilityResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassAvailableFacilityResponseRealmProxy.gn(m, (StandbyPassAvailableFacilityResponse) next, map);
                } else if (superclass.equals(SpotlightResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_SpotlightResponseRealmProxy.gn(m, (SpotlightResponse) next, map);
                } else if (superclass.equals(SbpAttractionSelectionTimeResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionSelectionTimeResponseRealmProxy.gn(m, (SbpAttractionSelectionTimeResponse) next, map);
                } else if (superclass.equals(SbpAttractionOffersResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionOffersResponseRealmProxy.jn(m, (SbpAttractionOffersResponse) next, map);
                } else if (superclass.equals(SbpAttractionCancelEntitlementResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionCancelEntitlementResponseRealmProxy.gn(m, (SbpAttractionCancelEntitlementResponse) next, map);
                } else if (superclass.equals(SbpAttractionBookOfferResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionBookOfferResponseRealmProxy.hn(m, (SbpAttractionBookOfferResponse) next, map);
                } else if (superclass.equals(ReservationHistoriesResponseV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_ReservationHistoriesResponseV2RealmProxy.pn(m, (ReservationHistoriesResponseV2) next, map);
                } else if (superclass.equals(RegisterDeviceResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_RegisterDeviceResponseRealmProxy.gn(m, (RegisterDeviceResponse) next, map);
                } else if (superclass.equals(RecommendFoodsResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_RecommendFoodsResponseRealmProxy.gn(m, (RecommendFoodsResponse) next, map);
                } else if (superclass.equals(PriorityPassSelectionTimeResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassSelectionTimeResponseRealmProxy.hn(m, (PriorityPassSelectionTimeResponse) next, map);
                } else if (superclass.equals(PriorityPassOffersResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassOffersResponseRealmProxy.jn(m, (PriorityPassOffersResponse) next, map);
                } else if (superclass.equals(PriorityPassCancelEntitlementResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassCancelEntitlementResponseRealmProxy.gn(m, (PriorityPassCancelEntitlementResponse) next, map);
                } else if (superclass.equals(PriorityPassBookOfferResponseV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassBookOfferResponseV2RealmProxy.hn(m, (PriorityPassBookOfferResponseV2) next, map);
                } else if (superclass.equals(PhotoYamatoResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy.in(m, (PhotoYamatoResponse) next, map);
                } else if (superclass.equals(PhotoOrderResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderResponseRealmProxy.gn(m, (PhotoOrderResponse) next, map);
                } else if (superclass.equals(PhotoOrderRegistResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderRegistResponseRealmProxy.mn(m, (PhotoOrderRegistResponse) next, map);
                } else if (superclass.equals(PhotoOrderCheckoutResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutResponseRealmProxy.ln(m, (PhotoOrderCheckoutResponse) next, map);
                } else if (superclass.equals(PhotoOrderCheckoutAuthorizeResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutAuthorizeResponseRealmProxy.hn(m, (PhotoOrderCheckoutAuthorizeResponse) next, map);
                } else if (superclass.equals(PhotoOrderAuthorizeResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderAuthorizeResponseRealmProxy.jn(m, (PhotoOrderAuthorizeResponse) next, map);
                } else if (superclass.equals(PhotoNewImageResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoNewImageResponseRealmProxy.hn(m, (PhotoNewImageResponse) next, map);
                } else if (superclass.equals(PhotoMasterResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoMasterResponseRealmProxy.jn(m, (PhotoMasterResponse) next, map);
                } else if (superclass.equals(PhotoGetPhotosResponseV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetPhotosResponseV2RealmProxy.hn(m, (PhotoGetPhotosResponseV2) next, map);
                } else if (superclass.equals(PhotoGetKeyResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetKeyResponseRealmProxy.hn(m, (PhotoGetKeyResponse) next, map);
                } else if (superclass.equals(PhotoCvsResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy.in(m, (PhotoCvsResponse) next, map);
                } else if (superclass.equals(PhotoAtmResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy.jn(m, (PhotoAtmResponse) next, map);
                } else if (superclass.equals(PhotoAddressResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAddressResponseRealmProxy.kn(m, (PhotoAddressResponse) next, map);
                } else if (superclass.equals(PartyGroupResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupResponseRealmProxy.gn(m, (PartyGroupResponse) next, map);
                } else if (superclass.equals(PartyGroupListResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupListResponseRealmProxy.gn(m, (PartyGroupListResponse) next, map);
                } else if (superclass.equals(PartyGroupInvitationResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupInvitationResponseRealmProxy.gn(m, (PartyGroupInvitationResponse) next, map);
                } else if (superclass.equals(ParkConditionResponseV3.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_ParkConditionResponseV3RealmProxy.in(m, (ParkConditionResponseV3) next, map);
                } else if (superclass.equals(OnlineCheckinGroupResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupResponseRealmProxy.gn(m, (OnlineCheckinGroupResponse) next, map);
                } else if (superclass.equals(OnlineCheckinGroupRegistrationResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupRegistrationResponseRealmProxy.gn(m, (OnlineCheckinGroupRegistrationResponse) next, map);
                } else if (superclass.equals(MobileOrderGetOrderResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderGetOrderResponseRealmProxy.gn(m, (MobileOrderGetOrderResponse) next, map);
                } else if (superclass.equals(MobileOrderAvailableTicketResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderAvailableTicketResponseRealmProxy.gn(m, (MobileOrderAvailableTicketResponse) next, map);
                } else if (superclass.equals(InformationResponseV4.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_InformationResponseV4RealmProxy.hn(m, (InformationResponseV4) next, map);
                } else if (superclass.equals(HolidayMasterResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_HolidayMasterResponseRealmProxy.gn(m, (HolidayMasterResponse) next, map);
                } else if (superclass.equals(GetEntryRequestOfferHistoriesResponseV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_GetEntryRequestOfferHistoriesResponseV2RealmProxy.gn(m, (GetEntryRequestOfferHistoriesResponseV2) next, map);
                } else if (superclass.equals(FutureMultiAssignResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FutureMultiAssignResponseRealmProxy.in(m, (FutureMultiAssignResponse) next, map);
                } else if (superclass.equals(FastPassUpdateReasonResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassUpdateReasonResponseRealmProxy.gn(m, (FastPassUpdateReasonResponse) next, map);
                } else if (superclass.equals(FastPassEntitlementResponseV6.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassEntitlementResponseV6RealmProxy.mn(m, (FastPassEntitlementResponseV6) next, map);
                } else if (superclass.equals(FacilitySuspensionResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitySuspensionResponseRealmProxy.ln(m, (FacilitySuspensionResponse) next, map);
                } else if (superclass.equals(FacilityScheduleResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityScheduleResponseRealmProxy.jn(m, (FacilityScheduleResponse) next, map);
                } else if (superclass.equals(FacilityFilterResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityFilterResponseRealmProxy.gn(m, (FacilityFilterResponse) next, map);
                } else if (superclass.equals(FacilityConditionResponseV7.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityConditionResponseV7RealmProxy.ln(m, (FacilityConditionResponseV7) next, map);
                } else if (superclass.equals(FacilitiesResponseV4.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitiesResponseV4RealmProxy.on(m, (FacilitiesResponseV4) next, map);
                } else if (superclass.equals(EntryRequestOfferResponseV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferResponseV2RealmProxy.nn(m, (EntryRequestOfferResponseV2) next, map);
                } else if (superclass.equals(EntryRequestOfferPreparationResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferPreparationResponseRealmProxy.hn(m, (EntryRequestOfferPreparationResponse) next, map);
                } else if (superclass.equals(CreditCardResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_CreditCardResponseRealmProxy.in(m, (CreditCardResponse) next, map);
                } else if (superclass.equals(ApplicationUpdateResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationUpdateResponseRealmProxy.gn(m, (ApplicationUpdateResponse) next, map);
                } else if (superclass.equals(ApplicationGeneralMasterResponseV8.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationGeneralMasterResponseV8RealmProxy.kn(m, (ApplicationGeneralMasterResponseV8) next, map);
                } else {
                    if (!superclass.equals(PremierAccessCheckBeforeRequest.class)) {
                        obj = obj;
                        obj9 = obj9;
                        obj8 = obj8;
                        obj7 = obj7;
                        obj6 = obj6;
                        obj5 = obj5;
                        obj4 = obj4;
                        obj3 = obj3;
                        obj2 = obj2;
                        throw io.realm.internal.p.i(superclass);
                    }
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy.jn(m, (PremierAccessCheckBeforeRequest) next, map);
                }
            }
            if (it.hasNext()) {
                if (superclass.equals(RealmString.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(RealmLong.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmLongRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(RealmInt.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmIntRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(RealmDouble.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmDoubleRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(UserInfoRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_UserInfoRealmObjectRealmProxy.sn(m, it, map);
                    return;
                }
                if (superclass.equals(SmartKeyRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_SmartKeyRealmObjectRealmProxy.bo(m, it, map);
                    return;
                }
                if (superclass.equals(RadioNodeTokenRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_RadioNodeTokenRealmObjectRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(PushNotificationNewsRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_PushNotificationNewsRealmObjectRealmProxy.sn(m, it, map);
                    return;
                }
                if (superclass.equals(OnlineCheckInNoticeInfo.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy.pn(m, it, map);
                    return;
                }
                if (superclass.equals(NewsRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_NewsRealmObjectRealmProxy.yn(m, it, map);
                    return;
                }
                if (superclass.equals(LatestLatLng.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_LatestLatLngRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(LastModifiedRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_LastModifiedRealmObjectRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(ETagRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_ETagRealmObjectRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(obj)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_AvatarImageRealmObjectRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(obj9)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_AuthRealmObjectRealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(obj8)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.gn(m, it, map);
                    return;
                }
                if (superclass.equals(obj7)) {
                    jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy.gn(m, it, map);
                    return;
                }
                if (superclass.equals(obj6)) {
                    jp_tokyodisneyresort_portalapp_domain_data_UrlRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(obj5)) {
                    jp_tokyodisneyresort_portalapp_domain_data_UpdateTicketGroupUseDateRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(obj4)) {
                    jp_tokyodisneyresort_portalapp_domain_data_TimeDivisionRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(obj3)) {
                    jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy.nn(m, it, map);
                    return;
                }
                if (superclass.equals(obj2)) {
                    jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(TicketSaleCondition.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(TicketReservationV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy.un(m, it, map);
                    return;
                }
                if (superclass.equals(TicketInfoV7.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy.zo(m, it, map);
                    return;
                }
                if (superclass.equals(TicketGroupV3.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(TicketGroupTicketV3.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(Tag.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.gn(m, it, map);
                    return;
                }
                if (superclass.equals(SuspensionAnnotaion.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(Suspension.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(Station.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy.qn(m, it, map);
                    return;
                }
                if (superclass.equals(StandbyPassSelectionTime.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(StandbyPassMaster.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(StandbyPassHourlyAvailability.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassHourlyAvailabilityRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(StandbyPassCategory.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(StandbyPassCancelEntitlement.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCancelEntitlementRealmProxy.gn(m, it, map);
                    return;
                }
                if (superclass.equals(StandbyPassAvailableSlot.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableSlotRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(StandbyPassAvailableFacility.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableFacilityRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(SpotlightButton.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(SpotlightBanner.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(Spotlight.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(SpecifiedUseDate.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(SnapPhotoOperatingV5.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(SnapPhotoConditionV5.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(SnapPhoto.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy.rn(m, it, map);
                    return;
                }
                if (superclass.equals(ShowRestaurantReservationV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ShowRestaurantReservationV2RealmProxy.zn(m, it, map);
                    return;
                }
                if (superclass.equals(ShowReservationV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy.zn(m, it, map);
                    return;
                }
                if (superclass.equals(ShopProduct.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.gn(m, it, map);
                    return;
                }
                if (superclass.equals(ShopConditionV5.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.rn(m, it, map);
                    return;
                }
                if (superclass.equals(ShopConditionOperatingV5.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(ShopCategory.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.gn(m, it, map);
                    return;
                }
                if (superclass.equals(Shop.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.yn(m, it, map);
                    return;
                }
                if (superclass.equals(ServiceSpotType.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(ServiceSpot.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.un(m, it, map);
                    return;
                }
                if (superclass.equals(SeatImage.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(SbpAttractionSelectionTime.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.qn(m, it, map);
                    return;
                }
                if (superclass.equals(SbpAttractionOffer.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionOfferRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(Restriction.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(RestaurantType.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(RestaurantReservationV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy.yn(m, it, map);
                    return;
                }
                if (superclass.equals(RestaurantPrice.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(RestaurantOption.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy.gn(m, it, map);
                    return;
                }
                if (superclass.equals(RestaurantOperatingV5.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantOperatingV5RealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(RestaurantConditionV5.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.rn(m, it, map);
                    return;
                }
                if (superclass.equals(RestaurantCategory.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(Restaurant.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.Cn(m, it, map);
                    return;
                }
                if (superclass.equals(RecommendFoodsSalesFacility.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(RecommendFoodsPriceRange.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(RecommendFoodsPriceInfo.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy.nn(m, it, map);
                    return;
                }
                if (superclass.equals(RecommendFoodsPrice.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(RecommendFoodsInfo.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(ProgramReservationV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy.tn(m, it, map);
                    return;
                }
                if (superclass.equals(PriorityPassSelectionTime.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(PriorityPassOffer.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PriorityPassOfferRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(PriorityPassMasterByCategory.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(PriorityPassMaster.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(PriorityPassCancelEntitlement.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PriorityPassCancelEntitlementRealmProxy.gn(m, it, map);
                    return;
                }
                if (superclass.equals(PremierAccessSelectionTime.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(PremierAccessOfferOption.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(PremierAccessMasterV3.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(PremierAccessMasterByCategoryV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(PremierAccessEntitlementV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(PremierAccessContentV3.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy.wn(m, it, map);
                    return;
                }
                if (superclass.equals(PremierAccessAvailableFacility.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoShippingAddress.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoShippingAddressRealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoProduct.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoPrice.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoPaymentResult.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoPaymentConvenienceStore.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoOrderItem.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoOrderHistory.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy.wn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoImageV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy.zn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoHistoryShippingAddress.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoHistoryBillingAddress.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy.pn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoFacility.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoDeliveryTimeBand.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoCareerCharSet.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoBillingAddress.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoBillingAddressRealmProxy.pn(m, it, map);
                    return;
                }
                if (superclass.equals(PartyGroupMember.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy.pn(m, it, map);
                    return;
                }
                if (superclass.equals(PartyGroup.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(ParkScheduleV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(ParkOutArea.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(ParkOperationCalendar.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ParkOperationCalendarRealmProxy.pn(m, it, map);
                    return;
                }
                if (superclass.equals(ParkAreaCoordinateV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ParkAreaCoordinateV2RealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(OnlineCheckinReserver.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(OnlineCheckinNotice.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinNoticeRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(OnlineCheckinGuide.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(OnlineCheckinGroup.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(OnlineCheckinAssignedMember.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(OnlineCheckinAssignMember.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignMemberRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(NehopsHotelRoom.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(NehopsHotelReservation.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy.vn(m, it, map);
                    return;
                }
                if (superclass.equals(MobileOrderOrderInfo.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(MobileOrderAvailableInfo.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(MeetingPlace.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy.gn(m, it, map);
                    return;
                }
                if (superclass.equals(MeasureMasterV4.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(MeasureMasterByCategory.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(InformationV4.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(HotelSpot.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.qn(m, it, map);
                    return;
                }
                if (superclass.equals(HotelRoomOption.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy.gn(m, it, map);
                    return;
                }
                if (superclass.equals(HotelRoomGuideRouteStep.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy.nn(m, it, map);
                    return;
                }
                if (superclass.equals(HotelRoomGuideRoute.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(HotelRoom.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(HotelReservationV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy.yn(m, it, map);
                    return;
                }
                if (superclass.equals(GuideTourReservationV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy.vn(m, it, map);
                    return;
                }
                if (superclass.equals(GreetingSchedule.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(GreetingReservationV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_GreetingReservationV2RealmProxy.wn(m, it, map);
                    return;
                }
                if (superclass.equals(GreetingOperatingV5.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(GreetingOperatingHour.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(GreetingConditionV5.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.qn(m, it, map);
                    return;
                }
                if (superclass.equals(Greeting.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy.un(m, it, map);
                    return;
                }
                if (superclass.equals(FutureMultiAssignedMember.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(FutureMultiAssignableMember.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy.nn(m, it, map);
                    return;
                }
                if (superclass.equals(FutureMultiAssignableGroup.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(FutureMultiAssignUser.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(FastPassStandardV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.nn(m, it, map);
                    return;
                }
                if (superclass.equals(FastPassStandardEntitlementV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(FastPassReSelectionFacility.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassReSelectionFacilityRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(FastPassNonStandardV3.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.sn(m, it, map);
                    return;
                }
                if (superclass.equals(FastPassNonStandardEntitlementV3.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(FastPassNonStandardAvailableFacility.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(FastPassAvailableFacility.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(FacilityScheduleAnnotaion.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(FacilityFilterGroup.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(FacilityFilter.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(EventProgramType.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(EventProgram.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestTicketStatusInfo.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestTicketStatusInfoRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestSeatTypeInfo.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy.nn(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestOfferOption.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestOfferHistoryV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy.Wn(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestOfferHistoryTicketInfo.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestOfferFastPass.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestMasterV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestFacilityV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityV2RealmProxy.zn(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestFacilityStage.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy.rn(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestFacilityMaster.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy.Kn(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestAreaInfo.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(EntertainmentType.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(EntertainmentSchedule.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.nn(m, it, map);
                    return;
                }
                if (superclass.equals(EntertainmentOperatingV7.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy.rn(m, it, map);
                    return;
                }
                if (superclass.equals(EntertainmentOperatingHour.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(EntertainmentEffect.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.gn(m, it, map);
                    return;
                }
                if (superclass.equals(EntertainmentConditionV7.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(Entertainment.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.Bn(m, it, map);
                    return;
                }
                if (superclass.equals(ChildDetail.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(CharacterSpecify.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(CameramanOperatingV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy.nn(m, it, map);
                    return;
                }
                if (superclass.equals(CameramanConditionV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(BbqReservationV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy.wn(m, it, map);
                    return;
                }
                if (superclass.equals(Avatar.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_AvatarRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(AvailablePark.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(AttractionV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy.wn(m, it, map);
                    return;
                }
                if (superclass.equals(AttractionType.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy.gn(m, it, map);
                    return;
                }
                if (superclass.equals(AttractionEffect.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.gn(m, it, map);
                    return;
                }
                if (superclass.equals(AttractionConditionV7.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.wn(m, it, map);
                    return;
                }
                if (superclass.equals(AttractionConditionOperatingV5.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(Area.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(Announcement.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(Actor.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(Accessibility.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(TicketGroupResponseV3.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_TicketGroupResponseV3RealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(StandbyPassSelectionTimeResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassSelectionTimeResponseRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(StandbyPassOfferResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassOfferResponseRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(StandbyPassBookResponseV3.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassBookResponseV3RealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(StandbyPassAvailableFacilityResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassAvailableFacilityResponseRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(SpotlightResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_SpotlightResponseRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(SbpAttractionSelectionTimeResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionSelectionTimeResponseRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(SbpAttractionOffersResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionOffersResponseRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(SbpAttractionCancelEntitlementResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionCancelEntitlementResponseRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(SbpAttractionBookOfferResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionBookOfferResponseRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(ReservationHistoriesResponseV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_ReservationHistoriesResponseV2RealmProxy.qn(m, it, map);
                    return;
                }
                if (superclass.equals(RegisterDeviceResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_RegisterDeviceResponseRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(RecommendFoodsResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_RecommendFoodsResponseRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(PriorityPassSelectionTimeResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassSelectionTimeResponseRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(PriorityPassOffersResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassOffersResponseRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(PriorityPassCancelEntitlementResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassCancelEntitlementResponseRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(PriorityPassBookOfferResponseV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassBookOfferResponseV2RealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoYamatoResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoOrderResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderResponseRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoOrderRegistResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderRegistResponseRealmProxy.nn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoOrderCheckoutResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutResponseRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoOrderCheckoutAuthorizeResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutAuthorizeResponseRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoOrderAuthorizeResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderAuthorizeResponseRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoNewImageResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoNewImageResponseRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoMasterResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoMasterResponseRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoGetPhotosResponseV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetPhotosResponseV2RealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoGetKeyResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetKeyResponseRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoCvsResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoAtmResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoAddressResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAddressResponseRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(PartyGroupResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupResponseRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(PartyGroupListResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupListResponseRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(PartyGroupInvitationResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupInvitationResponseRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(ParkConditionResponseV3.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_ParkConditionResponseV3RealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(OnlineCheckinGroupResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupResponseRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(OnlineCheckinGroupRegistrationResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupRegistrationResponseRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(MobileOrderGetOrderResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderGetOrderResponseRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(MobileOrderAvailableTicketResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderAvailableTicketResponseRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(InformationResponseV4.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_InformationResponseV4RealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(HolidayMasterResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_HolidayMasterResponseRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(GetEntryRequestOfferHistoriesResponseV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_GetEntryRequestOfferHistoriesResponseV2RealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(FutureMultiAssignResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FutureMultiAssignResponseRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(FastPassUpdateReasonResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassUpdateReasonResponseRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(FastPassEntitlementResponseV6.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassEntitlementResponseV6RealmProxy.nn(m, it, map);
                    return;
                }
                if (superclass.equals(FacilitySuspensionResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitySuspensionResponseRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(FacilityScheduleResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityScheduleResponseRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(FacilityFilterResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityFilterResponseRealmProxy.hn(m, it, map);
                    return;
                }
                if (superclass.equals(FacilityConditionResponseV7.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityConditionResponseV7RealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(FacilitiesResponseV4.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitiesResponseV4RealmProxy.pn(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestOfferResponseV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferResponseV2RealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestOfferPreparationResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferPreparationResponseRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(CreditCardResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_CreditCardResponseRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(ApplicationUpdateResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationUpdateResponseRealmProxy.hn(m, it, map);
                } else if (superclass.equals(ApplicationGeneralMasterResponseV8.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationGeneralMasterResponseV8RealmProxy.ln(m, it, map);
                } else {
                    if (!superclass.equals(PremierAccessCheckBeforeRequest.class)) {
                        throw io.realm.internal.p.i(superclass);
                    }
                    jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy.kn(m, it, map);
                }
            }
        }
    }

    @Override // io.realm.internal.p
    public long s(M m, Z z, Map<Z, Long> map) {
        Class<?> superclass = z instanceof io.realm.internal.o ? z.getClass().getSuperclass() : z.getClass();
        if (superclass.equals(RealmString.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, (RealmString) z, map);
        }
        if (superclass.equals(RealmLong.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmLongRealmProxy.in(m, (RealmLong) z, map);
        }
        if (superclass.equals(RealmInt.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmIntRealmProxy.in(m, (RealmInt) z, map);
        }
        if (superclass.equals(RealmDouble.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmDoubleRealmProxy.in(m, (RealmDouble) z, map);
        }
        if (superclass.equals(UserInfoRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_UserInfoRealmObjectRealmProxy.tn(m, (UserInfoRealmObject) z, map);
        }
        if (superclass.equals(SmartKeyRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_SmartKeyRealmObjectRealmProxy.co(m, (SmartKeyRealmObject) z, map);
        }
        if (superclass.equals(RadioNodeTokenRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_RadioNodeTokenRealmObjectRealmProxy.nn(m, (RadioNodeTokenRealmObject) z, map);
        }
        if (superclass.equals(PushNotificationNewsRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_PushNotificationNewsRealmObjectRealmProxy.tn(m, (PushNotificationNewsRealmObject) z, map);
        }
        if (superclass.equals(OnlineCheckInNoticeInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy.qn(m, (OnlineCheckInNoticeInfo) z, map);
        }
        if (superclass.equals(NewsRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_NewsRealmObjectRealmProxy.zn(m, (NewsRealmObject) z, map);
        }
        if (superclass.equals(LatestLatLng.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_LatestLatLngRealmProxy.ln(m, (LatestLatLng) z, map);
        }
        if (superclass.equals(LastModifiedRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_LastModifiedRealmObjectRealmProxy.mn(m, (LastModifiedRealmObject) z, map);
        }
        if (superclass.equals(ETagRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_ETagRealmObjectRealmProxy.mn(m, (ETagRealmObject) z, map);
        }
        if (superclass.equals(AvatarImageRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_AvatarImageRealmObjectRealmProxy.jn(m, (AvatarImageRealmObject) z, map);
        }
        if (superclass.equals(AuthRealmObject.class)) {
            return jp_tokyodisneyresort_portalapp_domain_realm_AuthRealmObjectRealmProxy.pn(m, (AuthRealmObject) z, map);
        }
        if (superclass.equals(ViewingLocation.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.hn(m, (ViewingLocation) z, map);
        }
        if (superclass.equals(Venue.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy.hn(m, (Venue) z, map);
        }
        if (superclass.equals(Url.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_UrlRealmProxy.jn(m, (Url) z, map);
        }
        if (superclass.equals(UpdateTicketGroupUseDate.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_UpdateTicketGroupUseDateRealmProxy.jn(m, (UpdateTicketGroupUseDate) z, map);
        }
        if (superclass.equals(TimeDivision.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TimeDivisionRealmProxy.in(m, (TimeDivision) z, map);
        }
        if (superclass.equals(TicketUsedStatusResponseV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy.on(m, (TicketUsedStatusResponseV3) z, map);
        }
        if (superclass.equals(TicketStatus.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy.jn(m, (TicketStatus) z, map);
        }
        if (superclass.equals(TicketSaleCondition.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy.jn(m, (TicketSaleCondition) z, map);
        }
        if (superclass.equals(TicketReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy.vn(m, (TicketReservationV2) z, map);
        }
        if (superclass.equals(TicketInfoV7.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy.Ao(m, (TicketInfoV7) z, map);
        }
        if (superclass.equals(TicketGroupV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy.ln(m, (TicketGroupV3) z, map);
        }
        if (superclass.equals(TicketGroupTicketV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy.mn(m, (TicketGroupTicketV3) z, map);
        }
        if (superclass.equals(Tag.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.hn(m, (Tag) z, map);
        }
        if (superclass.equals(SuspensionAnnotaion.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy.in(m, (SuspensionAnnotaion) z, map);
        }
        if (superclass.equals(Suspension.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, (Suspension) z, map);
        }
        if (superclass.equals(Station.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy.rn(m, (Station) z, map);
        }
        if (superclass.equals(StandbyPassSelectionTime.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy.in(m, (StandbyPassSelectionTime) z, map);
        }
        if (superclass.equals(StandbyPassMaster.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy.in(m, (StandbyPassMaster) z, map);
        }
        if (superclass.equals(StandbyPassHourlyAvailability.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_StandbyPassHourlyAvailabilityRealmProxy.jn(m, (StandbyPassHourlyAvailability) z, map);
        }
        if (superclass.equals(StandbyPassCategory.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy.jn(m, (StandbyPassCategory) z, map);
        }
        if (superclass.equals(StandbyPassCancelEntitlement.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCancelEntitlementRealmProxy.hn(m, (StandbyPassCancelEntitlement) z, map);
        }
        if (superclass.equals(StandbyPassAvailableSlot.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableSlotRealmProxy.jn(m, (StandbyPassAvailableSlot) z, map);
        }
        if (superclass.equals(StandbyPassAvailableFacility.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableFacilityRealmProxy.jn(m, (StandbyPassAvailableFacility) z, map);
        }
        if (superclass.equals(SpotlightButton.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy.ln(m, (SpotlightButton) z, map);
        }
        if (superclass.equals(SpotlightBanner.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy.jn(m, (SpotlightBanner) z, map);
        }
        if (superclass.equals(Spotlight.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy.nn(m, (Spotlight) z, map);
        }
        if (superclass.equals(SpecifiedUseDate.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy.jn(m, (SpecifiedUseDate) z, map);
        }
        if (superclass.equals(SnapPhotoOperatingV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy.nn(m, (SnapPhotoOperatingV5) z, map);
        }
        if (superclass.equals(SnapPhotoConditionV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.pn(m, (SnapPhotoConditionV5) z, map);
        }
        if (superclass.equals(SnapPhoto.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy.sn(m, (SnapPhoto) z, map);
        }
        if (superclass.equals(ShowRestaurantReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ShowRestaurantReservationV2RealmProxy.An(m, (ShowRestaurantReservationV2) z, map);
        }
        if (superclass.equals(ShowReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy.An(m, (ShowReservationV2) z, map);
        }
        if (superclass.equals(ShopProduct.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.hn(m, (ShopProduct) z, map);
        }
        if (superclass.equals(ShopConditionV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.sn(m, (ShopConditionV5) z, map);
        }
        if (superclass.equals(ShopConditionOperatingV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy.pn(m, (ShopConditionOperatingV5) z, map);
        }
        if (superclass.equals(ShopCategory.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.hn(m, (ShopCategory) z, map);
        }
        if (superclass.equals(Shop.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.zn(m, (Shop) z, map);
        }
        if (superclass.equals(ServiceSpotType.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy.jn(m, (ServiceSpotType) z, map);
        }
        if (superclass.equals(ServiceSpot.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.vn(m, (ServiceSpot) z, map);
        }
        if (superclass.equals(SeatImage.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy.jn(m, (SeatImage) z, map);
        }
        if (superclass.equals(SbpAttractionSelectionTime.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.rn(m, (SbpAttractionSelectionTime) z, map);
        }
        if (superclass.equals(SbpAttractionOffer.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionOfferRealmProxy.ln(m, (SbpAttractionOffer) z, map);
        }
        if (superclass.equals(Restriction.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.kn(m, (Restriction) z, map);
        }
        if (superclass.equals(RestaurantType.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy.kn(m, (RestaurantType) z, map);
        }
        if (superclass.equals(RestaurantReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy.zn(m, (RestaurantReservationV2) z, map);
        }
        if (superclass.equals(RestaurantPrice.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.kn(m, (RestaurantPrice) z, map);
        }
        if (superclass.equals(RestaurantOption.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy.hn(m, (RestaurantOption) z, map);
        }
        if (superclass.equals(RestaurantOperatingV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestaurantOperatingV5RealmProxy.pn(m, (RestaurantOperatingV5) z, map);
        }
        if (superclass.equals(RestaurantConditionV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.sn(m, (RestaurantConditionV5) z, map);
        }
        if (superclass.equals(RestaurantCategory.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.jn(m, (RestaurantCategory) z, map);
        }
        if (superclass.equals(Restaurant.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.Dn(m, (Restaurant) z, map);
        }
        if (superclass.equals(RecommendFoodsSalesFacility.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy.in(m, (RecommendFoodsSalesFacility) z, map);
        }
        if (superclass.equals(RecommendFoodsPriceRange.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy.jn(m, (RecommendFoodsPriceRange) z, map);
        }
        if (superclass.equals(RecommendFoodsPriceInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy.on(m, (RecommendFoodsPriceInfo) z, map);
        }
        if (superclass.equals(RecommendFoodsPrice.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.in(m, (RecommendFoodsPrice) z, map);
        }
        if (superclass.equals(RecommendFoodsInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy.pn(m, (RecommendFoodsInfo) z, map);
        }
        if (superclass.equals(ProgramReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy.un(m, (ProgramReservationV2) z, map);
        }
        if (superclass.equals(PriorityPassSelectionTime.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.pn(m, (PriorityPassSelectionTime) z, map);
        }
        if (superclass.equals(PriorityPassOffer.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PriorityPassOfferRealmProxy.ln(m, (PriorityPassOffer) z, map);
        }
        if (superclass.equals(PriorityPassMasterByCategory.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy.jn(m, (PriorityPassMasterByCategory) z, map);
        }
        if (superclass.equals(PriorityPassMaster.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy.in(m, (PriorityPassMaster) z, map);
        }
        if (superclass.equals(PriorityPassCancelEntitlement.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PriorityPassCancelEntitlementRealmProxy.hn(m, (PriorityPassCancelEntitlement) z, map);
        }
        if (superclass.equals(PremierAccessSelectionTime.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy.nn(m, (PremierAccessSelectionTime) z, map);
        }
        if (superclass.equals(PremierAccessOfferOption.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy.kn(m, (PremierAccessOfferOption) z, map);
        }
        if (superclass.equals(PremierAccessMasterV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy.in(m, (PremierAccessMasterV3) z, map);
        }
        if (superclass.equals(PremierAccessMasterByCategoryV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy.kn(m, (PremierAccessMasterByCategoryV2) z, map);
        }
        if (superclass.equals(PremierAccessEntitlementV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy.ln(m, (PremierAccessEntitlementV2) z, map);
        }
        if (superclass.equals(PremierAccessContentV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy.xn(m, (PremierAccessContentV3) z, map);
        }
        if (superclass.equals(PremierAccessAvailableFacility.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy.jn(m, (PremierAccessAvailableFacility) z, map);
        }
        if (superclass.equals(PhotoShippingAddress.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoShippingAddressRealmProxy.pn(m, (PhotoShippingAddress) z, map);
        }
        if (superclass.equals(PhotoProduct.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy.ln(m, (PhotoProduct) z, map);
        }
        if (superclass.equals(PhotoPrice.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy.ln(m, (PhotoPrice) z, map);
        }
        if (superclass.equals(PhotoPaymentResult.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy.kn(m, (PhotoPaymentResult) z, map);
        }
        if (superclass.equals(PhotoPaymentConvenienceStore.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy.kn(m, (PhotoPaymentConvenienceStore) z, map);
        }
        if (superclass.equals(PhotoOrderItem.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy.ln(m, (PhotoOrderItem) z, map);
        }
        if (superclass.equals(PhotoOrderHistory.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy.xn(m, (PhotoOrderHistory) z, map);
        }
        if (superclass.equals(PhotoImageV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy.An(m, (PhotoImageV2) z, map);
        }
        if (superclass.equals(PhotoHistoryShippingAddress.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy.pn(m, (PhotoHistoryShippingAddress) z, map);
        }
        if (superclass.equals(PhotoHistoryBillingAddress.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy.qn(m, (PhotoHistoryBillingAddress) z, map);
        }
        if (superclass.equals(PhotoFacility.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy.jn(m, (PhotoFacility) z, map);
        }
        if (superclass.equals(PhotoDeliveryTimeBand.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy.kn(m, (PhotoDeliveryTimeBand) z, map);
        }
        if (superclass.equals(PhotoCareerCharSet.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy.kn(m, (PhotoCareerCharSet) z, map);
        }
        if (superclass.equals(PhotoBillingAddress.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PhotoBillingAddressRealmProxy.qn(m, (PhotoBillingAddress) z, map);
        }
        if (superclass.equals(PartyGroupMember.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy.qn(m, (PartyGroupMember) z, map);
        }
        if (superclass.equals(PartyGroup.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.kn(m, (PartyGroup) z, map);
        }
        if (superclass.equals(ParkScheduleV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy.ln(m, (ParkScheduleV2) z, map);
        }
        if (superclass.equals(ParkOutArea.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.in(m, (ParkOutArea) z, map);
        }
        if (superclass.equals(ParkOperationCalendar.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ParkOperationCalendarRealmProxy.qn(m, (ParkOperationCalendar) z, map);
        }
        if (superclass.equals(ParkAreaCoordinateV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ParkAreaCoordinateV2RealmProxy.mn(m, (ParkAreaCoordinateV2) z, map);
        }
        if (superclass.equals(OnlineCheckinReserver.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy.nn(m, (OnlineCheckinReserver) z, map);
        }
        if (superclass.equals(OnlineCheckinNotice.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinNoticeRealmProxy.kn(m, (OnlineCheckinNotice) z, map);
        }
        if (superclass.equals(OnlineCheckinGuide.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy.nn(m, (OnlineCheckinGuide) z, map);
        }
        if (superclass.equals(OnlineCheckinGroup.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy.mn(m, (OnlineCheckinGroup) z, map);
        }
        if (superclass.equals(OnlineCheckinAssignedMember.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.pn(m, (OnlineCheckinAssignedMember) z, map);
        }
        if (superclass.equals(OnlineCheckinAssignMember.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignMemberRealmProxy.in(m, (OnlineCheckinAssignMember) z, map);
        }
        if (superclass.equals(NehopsHotelRoom.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy.kn(m, (NehopsHotelRoom) z, map);
        }
        if (superclass.equals(NehopsHotelReservation.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy.wn(m, (NehopsHotelReservation) z, map);
        }
        if (superclass.equals(MobileOrderOrderInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy.ln(m, (MobileOrderOrderInfo) z, map);
        }
        if (superclass.equals(MobileOrderAvailableInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy.mn(m, (MobileOrderAvailableInfo) z, map);
        }
        if (superclass.equals(MeetingPlace.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy.hn(m, (MeetingPlace) z, map);
        }
        if (superclass.equals(MeasureMasterV4.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy.in(m, (MeasureMasterV4) z, map);
        }
        if (superclass.equals(MeasureMasterByCategory.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy.ln(m, (MeasureMasterByCategory) z, map);
        }
        if (superclass.equals(InformationV4.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy.kn(m, (InformationV4) z, map);
        }
        if (superclass.equals(HotelSpot.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.rn(m, (HotelSpot) z, map);
        }
        if (superclass.equals(HotelRoomOption.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy.hn(m, (HotelRoomOption) z, map);
        }
        if (superclass.equals(HotelRoomGuideRouteStep.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy.on(m, (HotelRoomGuideRouteStep) z, map);
        }
        if (superclass.equals(HotelRoomGuideRoute.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy.kn(m, (HotelRoomGuideRoute) z, map);
        }
        if (superclass.equals(HotelRoom.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy.ln(m, (HotelRoom) z, map);
        }
        if (superclass.equals(HotelReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy.zn(m, (HotelReservationV2) z, map);
        }
        if (superclass.equals(GuideTourReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy.wn(m, (GuideTourReservationV2) z, map);
        }
        if (superclass.equals(GreetingSchedule.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.ln(m, (GreetingSchedule) z, map);
        }
        if (superclass.equals(GreetingReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_GreetingReservationV2RealmProxy.xn(m, (GreetingReservationV2) z, map);
        }
        if (superclass.equals(GreetingOperatingV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy.pn(m, (GreetingOperatingV5) z, map);
        }
        if (superclass.equals(GreetingOperatingHour.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.mn(m, (GreetingOperatingHour) z, map);
        }
        if (superclass.equals(GreetingConditionV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.rn(m, (GreetingConditionV5) z, map);
        }
        if (superclass.equals(Greeting.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy.vn(m, (Greeting) z, map);
        }
        if (superclass.equals(FutureMultiAssignedMember.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy.nn(m, (FutureMultiAssignedMember) z, map);
        }
        if (superclass.equals(FutureMultiAssignableMember.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy.on(m, (FutureMultiAssignableMember) z, map);
        }
        if (superclass.equals(FutureMultiAssignableGroup.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy.jn(m, (FutureMultiAssignableGroup) z, map);
        }
        if (superclass.equals(FutureMultiAssignUser.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy.nn(m, (FutureMultiAssignUser) z, map);
        }
        if (superclass.equals(FastPassStandardV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.on(m, (FastPassStandardV2) z, map);
        }
        if (superclass.equals(FastPassStandardEntitlementV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy.kn(m, (FastPassStandardEntitlementV2) z, map);
        }
        if (superclass.equals(FastPassReSelectionFacility.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FastPassReSelectionFacilityRealmProxy.in(m, (FastPassReSelectionFacility) z, map);
        }
        if (superclass.equals(FastPassNonStandardV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.tn(m, (FastPassNonStandardV3) z, map);
        }
        if (superclass.equals(FastPassNonStandardEntitlementV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy.pn(m, (FastPassNonStandardEntitlementV3) z, map);
        }
        if (superclass.equals(FastPassNonStandardAvailableFacility.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy.ln(m, (FastPassNonStandardAvailableFacility) z, map);
        }
        if (superclass.equals(FastPassAvailableFacility.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy.in(m, (FastPassAvailableFacility) z, map);
        }
        if (superclass.equals(FacilityScheduleAnnotaion.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.in(m, (FacilityScheduleAnnotaion) z, map);
        }
        if (superclass.equals(FacilityFilterGroup.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy.mn(m, (FacilityFilterGroup) z, map);
        }
        if (superclass.equals(FacilityFilter.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy.nn(m, (FacilityFilter) z, map);
        }
        if (superclass.equals(EventProgramType.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy.in(m, (EventProgramType) z, map);
        }
        if (superclass.equals(EventProgram.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.ln(m, (EventProgram) z, map);
        }
        if (superclass.equals(EntryRequestTicketStatusInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestTicketStatusInfoRealmProxy.ln(m, (EntryRequestTicketStatusInfo) z, map);
        }
        if (superclass.equals(EntryRequestSeatTypeInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy.on(m, (EntryRequestSeatTypeInfo) z, map);
        }
        if (superclass.equals(EntryRequestOfferOption.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy.kn(m, (EntryRequestOfferOption) z, map);
        }
        if (superclass.equals(EntryRequestOfferHistoryV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy.Xn(m, (EntryRequestOfferHistoryV2) z, map);
        }
        if (superclass.equals(EntryRequestOfferHistoryTicketInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy.jn(m, (EntryRequestOfferHistoryTicketInfo) z, map);
        }
        if (superclass.equals(EntryRequestOfferFastPass.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy.in(m, (EntryRequestOfferFastPass) z, map);
        }
        if (superclass.equals(EntryRequestMasterV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy.jn(m, (EntryRequestMasterV2) z, map);
        }
        if (superclass.equals(EntryRequestFacilityV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityV2RealmProxy.An(m, (EntryRequestFacilityV2) z, map);
        }
        if (superclass.equals(EntryRequestFacilityStage.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy.sn(m, (EntryRequestFacilityStage) z, map);
        }
        if (superclass.equals(EntryRequestFacilityMaster.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy.Ln(m, (EntryRequestFacilityMaster) z, map);
        }
        if (superclass.equals(EntryRequestAreaInfo.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy.kn(m, (EntryRequestAreaInfo) z, map);
        }
        if (superclass.equals(EntertainmentType.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy.jn(m, (EntertainmentType) z, map);
        }
        if (superclass.equals(EntertainmentSchedule.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.on(m, (EntertainmentSchedule) z, map);
        }
        if (superclass.equals(EntertainmentOperatingV7.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy.sn(m, (EntertainmentOperatingV7) z, map);
        }
        if (superclass.equals(EntertainmentOperatingHour.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.ln(m, (EntertainmentOperatingHour) z, map);
        }
        if (superclass.equals(EntertainmentEffect.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.hn(m, (EntertainmentEffect) z, map);
        }
        if (superclass.equals(EntertainmentConditionV7.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.nn(m, (EntertainmentConditionV7) z, map);
        }
        if (superclass.equals(Entertainment.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.Cn(m, (Entertainment) z, map);
        }
        if (superclass.equals(ChildDetail.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy.jn(m, (ChildDetail) z, map);
        }
        if (superclass.equals(CharacterSpecify.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy.jn(m, (CharacterSpecify) z, map);
        }
        if (superclass.equals(CameramanOperatingV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy.on(m, (CameramanOperatingV2) z, map);
        }
        if (superclass.equals(CameramanConditionV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.mn(m, (CameramanConditionV2) z, map);
        }
        if (superclass.equals(BbqReservationV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy.xn(m, (BbqReservationV2) z, map);
        }
        if (superclass.equals(Avatar.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AvatarRealmProxy.jn(m, (Avatar) z, map);
        }
        if (superclass.equals(AvailablePark.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy.kn(m, (AvailablePark) z, map);
        }
        if (superclass.equals(AttractionV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy.xn(m, (AttractionV2) z, map);
        }
        if (superclass.equals(AttractionType.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy.hn(m, (AttractionType) z, map);
        }
        if (superclass.equals(AttractionEffect.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.hn(m, (AttractionEffect) z, map);
        }
        if (superclass.equals(AttractionConditionV7.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.xn(m, (AttractionConditionV7) z, map);
        }
        if (superclass.equals(AttractionConditionOperatingV5.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy.pn(m, (AttractionConditionOperatingV5) z, map);
        }
        if (superclass.equals(Area.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.jn(m, (Area) z, map);
        }
        if (superclass.equals(Announcement.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.in(m, (Announcement) z, map);
        }
        if (superclass.equals(Actor.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy.in(m, (Actor) z, map);
        }
        if (superclass.equals(Accessibility.class)) {
            return jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.in(m, (Accessibility) z, map);
        }
        if (superclass.equals(TicketGroupResponseV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_TicketGroupResponseV3RealmProxy.in(m, (TicketGroupResponseV3) z, map);
        }
        if (superclass.equals(StandbyPassSelectionTimeResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassSelectionTimeResponseRealmProxy.in(m, (StandbyPassSelectionTimeResponse) z, map);
        }
        if (superclass.equals(StandbyPassOfferResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassOfferResponseRealmProxy.nn(m, (StandbyPassOfferResponse) z, map);
        }
        if (superclass.equals(StandbyPassBookResponseV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassBookResponseV3RealmProxy.in(m, (StandbyPassBookResponseV3) z, map);
        }
        if (superclass.equals(StandbyPassAvailableFacilityResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassAvailableFacilityResponseRealmProxy.in(m, (StandbyPassAvailableFacilityResponse) z, map);
        }
        if (superclass.equals(SpotlightResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_SpotlightResponseRealmProxy.in(m, (SpotlightResponse) z, map);
        }
        if (superclass.equals(SbpAttractionSelectionTimeResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionSelectionTimeResponseRealmProxy.in(m, (SbpAttractionSelectionTimeResponse) z, map);
        }
        if (superclass.equals(SbpAttractionOffersResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionOffersResponseRealmProxy.ln(m, (SbpAttractionOffersResponse) z, map);
        }
        if (superclass.equals(SbpAttractionCancelEntitlementResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionCancelEntitlementResponseRealmProxy.in(m, (SbpAttractionCancelEntitlementResponse) z, map);
        }
        if (superclass.equals(SbpAttractionBookOfferResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionBookOfferResponseRealmProxy.jn(m, (SbpAttractionBookOfferResponse) z, map);
        }
        if (superclass.equals(ReservationHistoriesResponseV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_ReservationHistoriesResponseV2RealmProxy.rn(m, (ReservationHistoriesResponseV2) z, map);
        }
        if (superclass.equals(RegisterDeviceResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_RegisterDeviceResponseRealmProxy.in(m, (RegisterDeviceResponse) z, map);
        }
        if (superclass.equals(RecommendFoodsResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_RecommendFoodsResponseRealmProxy.in(m, (RecommendFoodsResponse) z, map);
        }
        if (superclass.equals(PriorityPassSelectionTimeResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassSelectionTimeResponseRealmProxy.jn(m, (PriorityPassSelectionTimeResponse) z, map);
        }
        if (superclass.equals(PriorityPassOffersResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassOffersResponseRealmProxy.ln(m, (PriorityPassOffersResponse) z, map);
        }
        if (superclass.equals(PriorityPassCancelEntitlementResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassCancelEntitlementResponseRealmProxy.in(m, (PriorityPassCancelEntitlementResponse) z, map);
        }
        if (superclass.equals(PriorityPassBookOfferResponseV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassBookOfferResponseV2RealmProxy.jn(m, (PriorityPassBookOfferResponseV2) z, map);
        }
        if (superclass.equals(PhotoYamatoResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy.kn(m, (PhotoYamatoResponse) z, map);
        }
        if (superclass.equals(PhotoOrderResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderResponseRealmProxy.in(m, (PhotoOrderResponse) z, map);
        }
        if (superclass.equals(PhotoOrderRegistResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderRegistResponseRealmProxy.on(m, (PhotoOrderRegistResponse) z, map);
        }
        if (superclass.equals(PhotoOrderCheckoutResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutResponseRealmProxy.nn(m, (PhotoOrderCheckoutResponse) z, map);
        }
        if (superclass.equals(PhotoOrderCheckoutAuthorizeResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutAuthorizeResponseRealmProxy.jn(m, (PhotoOrderCheckoutAuthorizeResponse) z, map);
        }
        if (superclass.equals(PhotoOrderAuthorizeResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderAuthorizeResponseRealmProxy.ln(m, (PhotoOrderAuthorizeResponse) z, map);
        }
        if (superclass.equals(PhotoNewImageResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoNewImageResponseRealmProxy.jn(m, (PhotoNewImageResponse) z, map);
        }
        if (superclass.equals(PhotoMasterResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoMasterResponseRealmProxy.ln(m, (PhotoMasterResponse) z, map);
        }
        if (superclass.equals(PhotoGetPhotosResponseV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetPhotosResponseV2RealmProxy.jn(m, (PhotoGetPhotosResponseV2) z, map);
        }
        if (superclass.equals(PhotoGetKeyResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetKeyResponseRealmProxy.jn(m, (PhotoGetKeyResponse) z, map);
        }
        if (superclass.equals(PhotoCvsResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy.kn(m, (PhotoCvsResponse) z, map);
        }
        if (superclass.equals(PhotoAtmResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy.ln(m, (PhotoAtmResponse) z, map);
        }
        if (superclass.equals(PhotoAddressResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAddressResponseRealmProxy.mn(m, (PhotoAddressResponse) z, map);
        }
        if (superclass.equals(PartyGroupResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupResponseRealmProxy.in(m, (PartyGroupResponse) z, map);
        }
        if (superclass.equals(PartyGroupListResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupListResponseRealmProxy.in(m, (PartyGroupListResponse) z, map);
        }
        if (superclass.equals(PartyGroupInvitationResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupInvitationResponseRealmProxy.in(m, (PartyGroupInvitationResponse) z, map);
        }
        if (superclass.equals(ParkConditionResponseV3.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_ParkConditionResponseV3RealmProxy.kn(m, (ParkConditionResponseV3) z, map);
        }
        if (superclass.equals(OnlineCheckinGroupResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupResponseRealmProxy.in(m, (OnlineCheckinGroupResponse) z, map);
        }
        if (superclass.equals(OnlineCheckinGroupRegistrationResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupRegistrationResponseRealmProxy.in(m, (OnlineCheckinGroupRegistrationResponse) z, map);
        }
        if (superclass.equals(MobileOrderGetOrderResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderGetOrderResponseRealmProxy.in(m, (MobileOrderGetOrderResponse) z, map);
        }
        if (superclass.equals(MobileOrderAvailableTicketResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderAvailableTicketResponseRealmProxy.in(m, (MobileOrderAvailableTicketResponse) z, map);
        }
        if (superclass.equals(InformationResponseV4.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_InformationResponseV4RealmProxy.jn(m, (InformationResponseV4) z, map);
        }
        if (superclass.equals(HolidayMasterResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_HolidayMasterResponseRealmProxy.in(m, (HolidayMasterResponse) z, map);
        }
        if (superclass.equals(GetEntryRequestOfferHistoriesResponseV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_GetEntryRequestOfferHistoriesResponseV2RealmProxy.in(m, (GetEntryRequestOfferHistoriesResponseV2) z, map);
        }
        if (superclass.equals(FutureMultiAssignResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_FutureMultiAssignResponseRealmProxy.kn(m, (FutureMultiAssignResponse) z, map);
        }
        if (superclass.equals(FastPassUpdateReasonResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassUpdateReasonResponseRealmProxy.in(m, (FastPassUpdateReasonResponse) z, map);
        }
        if (superclass.equals(FastPassEntitlementResponseV6.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassEntitlementResponseV6RealmProxy.on(m, (FastPassEntitlementResponseV6) z, map);
        }
        if (superclass.equals(FacilitySuspensionResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitySuspensionResponseRealmProxy.nn(m, (FacilitySuspensionResponse) z, map);
        }
        if (superclass.equals(FacilityScheduleResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityScheduleResponseRealmProxy.ln(m, (FacilityScheduleResponse) z, map);
        }
        if (superclass.equals(FacilityFilterResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityFilterResponseRealmProxy.in(m, (FacilityFilterResponse) z, map);
        }
        if (superclass.equals(FacilityConditionResponseV7.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityConditionResponseV7RealmProxy.nn(m, (FacilityConditionResponseV7) z, map);
        }
        if (superclass.equals(FacilitiesResponseV4.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitiesResponseV4RealmProxy.qn(m, (FacilitiesResponseV4) z, map);
        }
        if (superclass.equals(EntryRequestOfferResponseV2.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferResponseV2RealmProxy.pn(m, (EntryRequestOfferResponseV2) z, map);
        }
        if (superclass.equals(EntryRequestOfferPreparationResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferPreparationResponseRealmProxy.jn(m, (EntryRequestOfferPreparationResponse) z, map);
        }
        if (superclass.equals(CreditCardResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_CreditCardResponseRealmProxy.kn(m, (CreditCardResponse) z, map);
        }
        if (superclass.equals(ApplicationUpdateResponse.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationUpdateResponseRealmProxy.in(m, (ApplicationUpdateResponse) z, map);
        }
        if (superclass.equals(ApplicationGeneralMasterResponseV8.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationGeneralMasterResponseV8RealmProxy.mn(m, (ApplicationGeneralMasterResponseV8) z, map);
        }
        if (superclass.equals(PremierAccessCheckBeforeRequest.class)) {
            return jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy.ln(m, (PremierAccessCheckBeforeRequest) z, map);
        }
        throw io.realm.internal.p.i(superclass);
    }

    @Override // io.realm.internal.p
    public void t(M m, Collection<? extends Z> collection) {
        Object obj;
        Iterator<? extends Z> it = collection.iterator();
        HashMap map = new HashMap(collection.size());
        if (it.hasNext()) {
            Z next = it.next();
            Class<?> superclass = next instanceof io.realm.internal.o ? next.getClass().getSuperclass() : next.getClass();
            Object obj2 = TicketStatus.class;
            Object obj3 = TicketUsedStatusResponseV3.class;
            Object obj4 = TimeDivision.class;
            Object obj5 = UpdateTicketGroupUseDate.class;
            Object obj6 = Url.class;
            Object obj7 = Venue.class;
            Object obj8 = ViewingLocation.class;
            Object obj9 = AuthRealmObject.class;
            if (superclass.equals(RealmString.class)) {
                obj = AvatarImageRealmObject.class;
                jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, (RealmString) next, map);
            } else {
                obj = AvatarImageRealmObject.class;
                if (superclass.equals(RealmLong.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmLongRealmProxy.in(m, (RealmLong) next, map);
                } else if (superclass.equals(RealmInt.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmIntRealmProxy.in(m, (RealmInt) next, map);
                } else if (superclass.equals(RealmDouble.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmDoubleRealmProxy.in(m, (RealmDouble) next, map);
                } else if (superclass.equals(UserInfoRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_UserInfoRealmObjectRealmProxy.tn(m, (UserInfoRealmObject) next, map);
                } else if (superclass.equals(SmartKeyRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_SmartKeyRealmObjectRealmProxy.co(m, (SmartKeyRealmObject) next, map);
                } else if (superclass.equals(RadioNodeTokenRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_RadioNodeTokenRealmObjectRealmProxy.nn(m, (RadioNodeTokenRealmObject) next, map);
                } else if (superclass.equals(PushNotificationNewsRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_PushNotificationNewsRealmObjectRealmProxy.tn(m, (PushNotificationNewsRealmObject) next, map);
                } else if (superclass.equals(OnlineCheckInNoticeInfo.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy.qn(m, (OnlineCheckInNoticeInfo) next, map);
                } else if (superclass.equals(NewsRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_NewsRealmObjectRealmProxy.zn(m, (NewsRealmObject) next, map);
                } else if (superclass.equals(LatestLatLng.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_LatestLatLngRealmProxy.ln(m, (LatestLatLng) next, map);
                } else if (superclass.equals(LastModifiedRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_LastModifiedRealmObjectRealmProxy.mn(m, (LastModifiedRealmObject) next, map);
                } else if (superclass.equals(ETagRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_ETagRealmObjectRealmProxy.mn(m, (ETagRealmObject) next, map);
                } else if (superclass.equals(obj)) {
                    obj = obj;
                    jp_tokyodisneyresort_portalapp_domain_realm_AvatarImageRealmObjectRealmProxy.jn(m, (AvatarImageRealmObject) next, map);
                } else if (superclass.equals(obj9)) {
                    obj = obj;
                    obj9 = obj9;
                    jp_tokyodisneyresort_portalapp_domain_realm_AuthRealmObjectRealmProxy.pn(m, (AuthRealmObject) next, map);
                } else if (superclass.equals(obj8)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.hn(m, (ViewingLocation) next, map);
                } else if (superclass.equals(obj7)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy.hn(m, (Venue) next, map);
                } else if (superclass.equals(obj6)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    jp_tokyodisneyresort_portalapp_domain_data_UrlRealmProxy.jn(m, (Url) next, map);
                } else if (superclass.equals(obj5)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    jp_tokyodisneyresort_portalapp_domain_data_UpdateTicketGroupUseDateRealmProxy.jn(m, (UpdateTicketGroupUseDate) next, map);
                } else if (superclass.equals(obj4)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    jp_tokyodisneyresort_portalapp_domain_data_TimeDivisionRealmProxy.in(m, (TimeDivision) next, map);
                } else if (superclass.equals(obj3)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy.on(m, (TicketUsedStatusResponseV3) next, map);
                } else if (superclass.equals(obj2)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy.jn(m, (TicketStatus) next, map);
                } else if (superclass.equals(TicketSaleCondition.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy.jn(m, (TicketSaleCondition) next, map);
                } else if (superclass.equals(TicketReservationV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy.vn(m, (TicketReservationV2) next, map);
                } else if (superclass.equals(TicketInfoV7.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy.Ao(m, (TicketInfoV7) next, map);
                } else if (superclass.equals(TicketGroupV3.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy.ln(m, (TicketGroupV3) next, map);
                } else if (superclass.equals(TicketGroupTicketV3.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy.mn(m, (TicketGroupTicketV3) next, map);
                } else if (superclass.equals(Tag.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.hn(m, (Tag) next, map);
                } else if (superclass.equals(SuspensionAnnotaion.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy.in(m, (SuspensionAnnotaion) next, map);
                } else if (superclass.equals(Suspension.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, (Suspension) next, map);
                } else if (superclass.equals(Station.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy.rn(m, (Station) next, map);
                } else if (superclass.equals(StandbyPassSelectionTime.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy.in(m, (StandbyPassSelectionTime) next, map);
                } else if (superclass.equals(StandbyPassMaster.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy.in(m, (StandbyPassMaster) next, map);
                } else if (superclass.equals(StandbyPassHourlyAvailability.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassHourlyAvailabilityRealmProxy.jn(m, (StandbyPassHourlyAvailability) next, map);
                } else if (superclass.equals(StandbyPassCategory.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy.jn(m, (StandbyPassCategory) next, map);
                } else if (superclass.equals(StandbyPassCancelEntitlement.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCancelEntitlementRealmProxy.hn(m, (StandbyPassCancelEntitlement) next, map);
                } else if (superclass.equals(StandbyPassAvailableSlot.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableSlotRealmProxy.jn(m, (StandbyPassAvailableSlot) next, map);
                } else if (superclass.equals(StandbyPassAvailableFacility.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableFacilityRealmProxy.jn(m, (StandbyPassAvailableFacility) next, map);
                } else if (superclass.equals(SpotlightButton.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy.ln(m, (SpotlightButton) next, map);
                } else if (superclass.equals(SpotlightBanner.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy.jn(m, (SpotlightBanner) next, map);
                } else if (superclass.equals(Spotlight.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy.nn(m, (Spotlight) next, map);
                } else if (superclass.equals(SpecifiedUseDate.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy.jn(m, (SpecifiedUseDate) next, map);
                } else if (superclass.equals(SnapPhotoOperatingV5.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy.nn(m, (SnapPhotoOperatingV5) next, map);
                } else if (superclass.equals(SnapPhotoConditionV5.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.pn(m, (SnapPhotoConditionV5) next, map);
                } else if (superclass.equals(SnapPhoto.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy.sn(m, (SnapPhoto) next, map);
                } else if (superclass.equals(ShowRestaurantReservationV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ShowRestaurantReservationV2RealmProxy.An(m, (ShowRestaurantReservationV2) next, map);
                } else if (superclass.equals(ShowReservationV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy.An(m, (ShowReservationV2) next, map);
                } else if (superclass.equals(ShopProduct.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.hn(m, (ShopProduct) next, map);
                } else if (superclass.equals(ShopConditionV5.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.sn(m, (ShopConditionV5) next, map);
                } else if (superclass.equals(ShopConditionOperatingV5.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy.pn(m, (ShopConditionOperatingV5) next, map);
                } else if (superclass.equals(ShopCategory.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.hn(m, (ShopCategory) next, map);
                } else if (superclass.equals(Shop.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.zn(m, (Shop) next, map);
                } else if (superclass.equals(ServiceSpotType.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy.jn(m, (ServiceSpotType) next, map);
                } else if (superclass.equals(ServiceSpot.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.vn(m, (ServiceSpot) next, map);
                } else if (superclass.equals(SeatImage.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy.jn(m, (SeatImage) next, map);
                } else if (superclass.equals(SbpAttractionSelectionTime.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.rn(m, (SbpAttractionSelectionTime) next, map);
                } else if (superclass.equals(SbpAttractionOffer.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionOfferRealmProxy.ln(m, (SbpAttractionOffer) next, map);
                } else if (superclass.equals(Restriction.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.kn(m, (Restriction) next, map);
                } else if (superclass.equals(RestaurantType.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy.kn(m, (RestaurantType) next, map);
                } else if (superclass.equals(RestaurantReservationV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy.zn(m, (RestaurantReservationV2) next, map);
                } else if (superclass.equals(RestaurantPrice.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.kn(m, (RestaurantPrice) next, map);
                } else if (superclass.equals(RestaurantOption.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy.hn(m, (RestaurantOption) next, map);
                } else if (superclass.equals(RestaurantOperatingV5.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantOperatingV5RealmProxy.pn(m, (RestaurantOperatingV5) next, map);
                } else if (superclass.equals(RestaurantConditionV5.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.sn(m, (RestaurantConditionV5) next, map);
                } else if (superclass.equals(RestaurantCategory.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.jn(m, (RestaurantCategory) next, map);
                } else if (superclass.equals(Restaurant.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.Dn(m, (Restaurant) next, map);
                } else if (superclass.equals(RecommendFoodsSalesFacility.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy.in(m, (RecommendFoodsSalesFacility) next, map);
                } else if (superclass.equals(RecommendFoodsPriceRange.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy.jn(m, (RecommendFoodsPriceRange) next, map);
                } else if (superclass.equals(RecommendFoodsPriceInfo.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy.on(m, (RecommendFoodsPriceInfo) next, map);
                } else if (superclass.equals(RecommendFoodsPrice.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.in(m, (RecommendFoodsPrice) next, map);
                } else if (superclass.equals(RecommendFoodsInfo.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy.pn(m, (RecommendFoodsInfo) next, map);
                } else if (superclass.equals(ProgramReservationV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy.un(m, (ProgramReservationV2) next, map);
                } else if (superclass.equals(PriorityPassSelectionTime.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.pn(m, (PriorityPassSelectionTime) next, map);
                } else if (superclass.equals(PriorityPassOffer.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PriorityPassOfferRealmProxy.ln(m, (PriorityPassOffer) next, map);
                } else if (superclass.equals(PriorityPassMasterByCategory.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy.jn(m, (PriorityPassMasterByCategory) next, map);
                } else if (superclass.equals(PriorityPassMaster.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy.in(m, (PriorityPassMaster) next, map);
                } else if (superclass.equals(PriorityPassCancelEntitlement.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PriorityPassCancelEntitlementRealmProxy.hn(m, (PriorityPassCancelEntitlement) next, map);
                } else if (superclass.equals(PremierAccessSelectionTime.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy.nn(m, (PremierAccessSelectionTime) next, map);
                } else if (superclass.equals(PremierAccessOfferOption.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy.kn(m, (PremierAccessOfferOption) next, map);
                } else if (superclass.equals(PremierAccessMasterV3.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy.in(m, (PremierAccessMasterV3) next, map);
                } else if (superclass.equals(PremierAccessMasterByCategoryV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy.kn(m, (PremierAccessMasterByCategoryV2) next, map);
                } else if (superclass.equals(PremierAccessEntitlementV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy.ln(m, (PremierAccessEntitlementV2) next, map);
                } else if (superclass.equals(PremierAccessContentV3.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy.xn(m, (PremierAccessContentV3) next, map);
                } else if (superclass.equals(PremierAccessAvailableFacility.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy.jn(m, (PremierAccessAvailableFacility) next, map);
                } else if (superclass.equals(PhotoShippingAddress.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoShippingAddressRealmProxy.pn(m, (PhotoShippingAddress) next, map);
                } else if (superclass.equals(PhotoProduct.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy.ln(m, (PhotoProduct) next, map);
                } else if (superclass.equals(PhotoPrice.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy.ln(m, (PhotoPrice) next, map);
                } else if (superclass.equals(PhotoPaymentResult.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy.kn(m, (PhotoPaymentResult) next, map);
                } else if (superclass.equals(PhotoPaymentConvenienceStore.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy.kn(m, (PhotoPaymentConvenienceStore) next, map);
                } else if (superclass.equals(PhotoOrderItem.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy.ln(m, (PhotoOrderItem) next, map);
                } else if (superclass.equals(PhotoOrderHistory.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy.xn(m, (PhotoOrderHistory) next, map);
                } else if (superclass.equals(PhotoImageV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy.An(m, (PhotoImageV2) next, map);
                } else if (superclass.equals(PhotoHistoryShippingAddress.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy.pn(m, (PhotoHistoryShippingAddress) next, map);
                } else if (superclass.equals(PhotoHistoryBillingAddress.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy.qn(m, (PhotoHistoryBillingAddress) next, map);
                } else if (superclass.equals(PhotoFacility.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy.jn(m, (PhotoFacility) next, map);
                } else if (superclass.equals(PhotoDeliveryTimeBand.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy.kn(m, (PhotoDeliveryTimeBand) next, map);
                } else if (superclass.equals(PhotoCareerCharSet.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy.kn(m, (PhotoCareerCharSet) next, map);
                } else if (superclass.equals(PhotoBillingAddress.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoBillingAddressRealmProxy.qn(m, (PhotoBillingAddress) next, map);
                } else if (superclass.equals(PartyGroupMember.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy.qn(m, (PartyGroupMember) next, map);
                } else if (superclass.equals(PartyGroup.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.kn(m, (PartyGroup) next, map);
                } else if (superclass.equals(ParkScheduleV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy.ln(m, (ParkScheduleV2) next, map);
                } else if (superclass.equals(ParkOutArea.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.in(m, (ParkOutArea) next, map);
                } else if (superclass.equals(ParkOperationCalendar.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ParkOperationCalendarRealmProxy.qn(m, (ParkOperationCalendar) next, map);
                } else if (superclass.equals(ParkAreaCoordinateV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ParkAreaCoordinateV2RealmProxy.mn(m, (ParkAreaCoordinateV2) next, map);
                } else if (superclass.equals(OnlineCheckinReserver.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy.nn(m, (OnlineCheckinReserver) next, map);
                } else if (superclass.equals(OnlineCheckinNotice.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinNoticeRealmProxy.kn(m, (OnlineCheckinNotice) next, map);
                } else if (superclass.equals(OnlineCheckinGuide.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy.nn(m, (OnlineCheckinGuide) next, map);
                } else if (superclass.equals(OnlineCheckinGroup.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy.mn(m, (OnlineCheckinGroup) next, map);
                } else if (superclass.equals(OnlineCheckinAssignedMember.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.pn(m, (OnlineCheckinAssignedMember) next, map);
                } else if (superclass.equals(OnlineCheckinAssignMember.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignMemberRealmProxy.in(m, (OnlineCheckinAssignMember) next, map);
                } else if (superclass.equals(NehopsHotelRoom.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy.kn(m, (NehopsHotelRoom) next, map);
                } else if (superclass.equals(NehopsHotelReservation.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy.wn(m, (NehopsHotelReservation) next, map);
                } else if (superclass.equals(MobileOrderOrderInfo.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy.ln(m, (MobileOrderOrderInfo) next, map);
                } else if (superclass.equals(MobileOrderAvailableInfo.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy.mn(m, (MobileOrderAvailableInfo) next, map);
                } else if (superclass.equals(MeetingPlace.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy.hn(m, (MeetingPlace) next, map);
                } else if (superclass.equals(MeasureMasterV4.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy.in(m, (MeasureMasterV4) next, map);
                } else if (superclass.equals(MeasureMasterByCategory.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy.ln(m, (MeasureMasterByCategory) next, map);
                } else if (superclass.equals(InformationV4.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy.kn(m, (InformationV4) next, map);
                } else if (superclass.equals(HotelSpot.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.rn(m, (HotelSpot) next, map);
                } else if (superclass.equals(HotelRoomOption.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy.hn(m, (HotelRoomOption) next, map);
                } else if (superclass.equals(HotelRoomGuideRouteStep.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy.on(m, (HotelRoomGuideRouteStep) next, map);
                } else if (superclass.equals(HotelRoomGuideRoute.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy.kn(m, (HotelRoomGuideRoute) next, map);
                } else if (superclass.equals(HotelRoom.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy.ln(m, (HotelRoom) next, map);
                } else if (superclass.equals(HotelReservationV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy.zn(m, (HotelReservationV2) next, map);
                } else if (superclass.equals(GuideTourReservationV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy.wn(m, (GuideTourReservationV2) next, map);
                } else if (superclass.equals(GreetingSchedule.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.ln(m, (GreetingSchedule) next, map);
                } else if (superclass.equals(GreetingReservationV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_GreetingReservationV2RealmProxy.xn(m, (GreetingReservationV2) next, map);
                } else if (superclass.equals(GreetingOperatingV5.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy.pn(m, (GreetingOperatingV5) next, map);
                } else if (superclass.equals(GreetingOperatingHour.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.mn(m, (GreetingOperatingHour) next, map);
                } else if (superclass.equals(GreetingConditionV5.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.rn(m, (GreetingConditionV5) next, map);
                } else if (superclass.equals(Greeting.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy.vn(m, (Greeting) next, map);
                } else if (superclass.equals(FutureMultiAssignedMember.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy.nn(m, (FutureMultiAssignedMember) next, map);
                } else if (superclass.equals(FutureMultiAssignableMember.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy.on(m, (FutureMultiAssignableMember) next, map);
                } else if (superclass.equals(FutureMultiAssignableGroup.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy.jn(m, (FutureMultiAssignableGroup) next, map);
                } else if (superclass.equals(FutureMultiAssignUser.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy.nn(m, (FutureMultiAssignUser) next, map);
                } else if (superclass.equals(FastPassStandardV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.on(m, (FastPassStandardV2) next, map);
                } else if (superclass.equals(FastPassStandardEntitlementV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy.kn(m, (FastPassStandardEntitlementV2) next, map);
                } else if (superclass.equals(FastPassReSelectionFacility.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassReSelectionFacilityRealmProxy.in(m, (FastPassReSelectionFacility) next, map);
                } else if (superclass.equals(FastPassNonStandardV3.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.tn(m, (FastPassNonStandardV3) next, map);
                } else if (superclass.equals(FastPassNonStandardEntitlementV3.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy.pn(m, (FastPassNonStandardEntitlementV3) next, map);
                } else if (superclass.equals(FastPassNonStandardAvailableFacility.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy.ln(m, (FastPassNonStandardAvailableFacility) next, map);
                } else if (superclass.equals(FastPassAvailableFacility.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy.in(m, (FastPassAvailableFacility) next, map);
                } else if (superclass.equals(FacilityScheduleAnnotaion.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.in(m, (FacilityScheduleAnnotaion) next, map);
                } else if (superclass.equals(FacilityFilterGroup.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy.mn(m, (FacilityFilterGroup) next, map);
                } else if (superclass.equals(FacilityFilter.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy.nn(m, (FacilityFilter) next, map);
                } else if (superclass.equals(EventProgramType.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy.in(m, (EventProgramType) next, map);
                } else if (superclass.equals(EventProgram.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.ln(m, (EventProgram) next, map);
                } else if (superclass.equals(EntryRequestTicketStatusInfo.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestTicketStatusInfoRealmProxy.ln(m, (EntryRequestTicketStatusInfo) next, map);
                } else if (superclass.equals(EntryRequestSeatTypeInfo.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy.on(m, (EntryRequestSeatTypeInfo) next, map);
                } else if (superclass.equals(EntryRequestOfferOption.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy.kn(m, (EntryRequestOfferOption) next, map);
                } else if (superclass.equals(EntryRequestOfferHistoryV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy.Xn(m, (EntryRequestOfferHistoryV2) next, map);
                } else if (superclass.equals(EntryRequestOfferHistoryTicketInfo.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy.jn(m, (EntryRequestOfferHistoryTicketInfo) next, map);
                } else if (superclass.equals(EntryRequestOfferFastPass.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy.in(m, (EntryRequestOfferFastPass) next, map);
                } else if (superclass.equals(EntryRequestMasterV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy.jn(m, (EntryRequestMasterV2) next, map);
                } else if (superclass.equals(EntryRequestFacilityV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityV2RealmProxy.An(m, (EntryRequestFacilityV2) next, map);
                } else if (superclass.equals(EntryRequestFacilityStage.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy.sn(m, (EntryRequestFacilityStage) next, map);
                } else if (superclass.equals(EntryRequestFacilityMaster.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy.Ln(m, (EntryRequestFacilityMaster) next, map);
                } else if (superclass.equals(EntryRequestAreaInfo.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy.kn(m, (EntryRequestAreaInfo) next, map);
                } else if (superclass.equals(EntertainmentType.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy.jn(m, (EntertainmentType) next, map);
                } else if (superclass.equals(EntertainmentSchedule.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.on(m, (EntertainmentSchedule) next, map);
                } else if (superclass.equals(EntertainmentOperatingV7.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy.sn(m, (EntertainmentOperatingV7) next, map);
                } else if (superclass.equals(EntertainmentOperatingHour.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.ln(m, (EntertainmentOperatingHour) next, map);
                } else if (superclass.equals(EntertainmentEffect.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.hn(m, (EntertainmentEffect) next, map);
                } else if (superclass.equals(EntertainmentConditionV7.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.nn(m, (EntertainmentConditionV7) next, map);
                } else if (superclass.equals(Entertainment.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.Cn(m, (Entertainment) next, map);
                } else if (superclass.equals(ChildDetail.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy.jn(m, (ChildDetail) next, map);
                } else if (superclass.equals(CharacterSpecify.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy.jn(m, (CharacterSpecify) next, map);
                } else if (superclass.equals(CameramanOperatingV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy.on(m, (CameramanOperatingV2) next, map);
                } else if (superclass.equals(CameramanConditionV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.mn(m, (CameramanConditionV2) next, map);
                } else if (superclass.equals(BbqReservationV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy.xn(m, (BbqReservationV2) next, map);
                } else if (superclass.equals(Avatar.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_AvatarRealmProxy.jn(m, (Avatar) next, map);
                } else if (superclass.equals(AvailablePark.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy.kn(m, (AvailablePark) next, map);
                } else if (superclass.equals(AttractionV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy.xn(m, (AttractionV2) next, map);
                } else if (superclass.equals(AttractionType.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy.hn(m, (AttractionType) next, map);
                } else if (superclass.equals(AttractionEffect.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.hn(m, (AttractionEffect) next, map);
                } else if (superclass.equals(AttractionConditionV7.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.xn(m, (AttractionConditionV7) next, map);
                } else if (superclass.equals(AttractionConditionOperatingV5.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy.pn(m, (AttractionConditionOperatingV5) next, map);
                } else if (superclass.equals(Area.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.jn(m, (Area) next, map);
                } else if (superclass.equals(Announcement.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.in(m, (Announcement) next, map);
                } else if (superclass.equals(Actor.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy.in(m, (Actor) next, map);
                } else if (superclass.equals(Accessibility.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.in(m, (Accessibility) next, map);
                } else if (superclass.equals(TicketGroupResponseV3.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_TicketGroupResponseV3RealmProxy.in(m, (TicketGroupResponseV3) next, map);
                } else if (superclass.equals(StandbyPassSelectionTimeResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassSelectionTimeResponseRealmProxy.in(m, (StandbyPassSelectionTimeResponse) next, map);
                } else if (superclass.equals(StandbyPassOfferResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassOfferResponseRealmProxy.nn(m, (StandbyPassOfferResponse) next, map);
                } else if (superclass.equals(StandbyPassBookResponseV3.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassBookResponseV3RealmProxy.in(m, (StandbyPassBookResponseV3) next, map);
                } else if (superclass.equals(StandbyPassAvailableFacilityResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassAvailableFacilityResponseRealmProxy.in(m, (StandbyPassAvailableFacilityResponse) next, map);
                } else if (superclass.equals(SpotlightResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_SpotlightResponseRealmProxy.in(m, (SpotlightResponse) next, map);
                } else if (superclass.equals(SbpAttractionSelectionTimeResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionSelectionTimeResponseRealmProxy.in(m, (SbpAttractionSelectionTimeResponse) next, map);
                } else if (superclass.equals(SbpAttractionOffersResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionOffersResponseRealmProxy.ln(m, (SbpAttractionOffersResponse) next, map);
                } else if (superclass.equals(SbpAttractionCancelEntitlementResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionCancelEntitlementResponseRealmProxy.in(m, (SbpAttractionCancelEntitlementResponse) next, map);
                } else if (superclass.equals(SbpAttractionBookOfferResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionBookOfferResponseRealmProxy.jn(m, (SbpAttractionBookOfferResponse) next, map);
                } else if (superclass.equals(ReservationHistoriesResponseV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_ReservationHistoriesResponseV2RealmProxy.rn(m, (ReservationHistoriesResponseV2) next, map);
                } else if (superclass.equals(RegisterDeviceResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_RegisterDeviceResponseRealmProxy.in(m, (RegisterDeviceResponse) next, map);
                } else if (superclass.equals(RecommendFoodsResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_RecommendFoodsResponseRealmProxy.in(m, (RecommendFoodsResponse) next, map);
                } else if (superclass.equals(PriorityPassSelectionTimeResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassSelectionTimeResponseRealmProxy.jn(m, (PriorityPassSelectionTimeResponse) next, map);
                } else if (superclass.equals(PriorityPassOffersResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassOffersResponseRealmProxy.ln(m, (PriorityPassOffersResponse) next, map);
                } else if (superclass.equals(PriorityPassCancelEntitlementResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassCancelEntitlementResponseRealmProxy.in(m, (PriorityPassCancelEntitlementResponse) next, map);
                } else if (superclass.equals(PriorityPassBookOfferResponseV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassBookOfferResponseV2RealmProxy.jn(m, (PriorityPassBookOfferResponseV2) next, map);
                } else if (superclass.equals(PhotoYamatoResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy.kn(m, (PhotoYamatoResponse) next, map);
                } else if (superclass.equals(PhotoOrderResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderResponseRealmProxy.in(m, (PhotoOrderResponse) next, map);
                } else if (superclass.equals(PhotoOrderRegistResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderRegistResponseRealmProxy.on(m, (PhotoOrderRegistResponse) next, map);
                } else if (superclass.equals(PhotoOrderCheckoutResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutResponseRealmProxy.nn(m, (PhotoOrderCheckoutResponse) next, map);
                } else if (superclass.equals(PhotoOrderCheckoutAuthorizeResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutAuthorizeResponseRealmProxy.jn(m, (PhotoOrderCheckoutAuthorizeResponse) next, map);
                } else if (superclass.equals(PhotoOrderAuthorizeResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderAuthorizeResponseRealmProxy.ln(m, (PhotoOrderAuthorizeResponse) next, map);
                } else if (superclass.equals(PhotoNewImageResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoNewImageResponseRealmProxy.jn(m, (PhotoNewImageResponse) next, map);
                } else if (superclass.equals(PhotoMasterResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoMasterResponseRealmProxy.ln(m, (PhotoMasterResponse) next, map);
                } else if (superclass.equals(PhotoGetPhotosResponseV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetPhotosResponseV2RealmProxy.jn(m, (PhotoGetPhotosResponseV2) next, map);
                } else if (superclass.equals(PhotoGetKeyResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetKeyResponseRealmProxy.jn(m, (PhotoGetKeyResponse) next, map);
                } else if (superclass.equals(PhotoCvsResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy.kn(m, (PhotoCvsResponse) next, map);
                } else if (superclass.equals(PhotoAtmResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy.ln(m, (PhotoAtmResponse) next, map);
                } else if (superclass.equals(PhotoAddressResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAddressResponseRealmProxy.mn(m, (PhotoAddressResponse) next, map);
                } else if (superclass.equals(PartyGroupResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupResponseRealmProxy.in(m, (PartyGroupResponse) next, map);
                } else if (superclass.equals(PartyGroupListResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupListResponseRealmProxy.in(m, (PartyGroupListResponse) next, map);
                } else if (superclass.equals(PartyGroupInvitationResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupInvitationResponseRealmProxy.in(m, (PartyGroupInvitationResponse) next, map);
                } else if (superclass.equals(ParkConditionResponseV3.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_ParkConditionResponseV3RealmProxy.kn(m, (ParkConditionResponseV3) next, map);
                } else if (superclass.equals(OnlineCheckinGroupResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupResponseRealmProxy.in(m, (OnlineCheckinGroupResponse) next, map);
                } else if (superclass.equals(OnlineCheckinGroupRegistrationResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupRegistrationResponseRealmProxy.in(m, (OnlineCheckinGroupRegistrationResponse) next, map);
                } else if (superclass.equals(MobileOrderGetOrderResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderGetOrderResponseRealmProxy.in(m, (MobileOrderGetOrderResponse) next, map);
                } else if (superclass.equals(MobileOrderAvailableTicketResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderAvailableTicketResponseRealmProxy.in(m, (MobileOrderAvailableTicketResponse) next, map);
                } else if (superclass.equals(InformationResponseV4.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_InformationResponseV4RealmProxy.jn(m, (InformationResponseV4) next, map);
                } else if (superclass.equals(HolidayMasterResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_HolidayMasterResponseRealmProxy.in(m, (HolidayMasterResponse) next, map);
                } else if (superclass.equals(GetEntryRequestOfferHistoriesResponseV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_GetEntryRequestOfferHistoriesResponseV2RealmProxy.in(m, (GetEntryRequestOfferHistoriesResponseV2) next, map);
                } else if (superclass.equals(FutureMultiAssignResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FutureMultiAssignResponseRealmProxy.kn(m, (FutureMultiAssignResponse) next, map);
                } else if (superclass.equals(FastPassUpdateReasonResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassUpdateReasonResponseRealmProxy.in(m, (FastPassUpdateReasonResponse) next, map);
                } else if (superclass.equals(FastPassEntitlementResponseV6.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassEntitlementResponseV6RealmProxy.on(m, (FastPassEntitlementResponseV6) next, map);
                } else if (superclass.equals(FacilitySuspensionResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitySuspensionResponseRealmProxy.nn(m, (FacilitySuspensionResponse) next, map);
                } else if (superclass.equals(FacilityScheduleResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityScheduleResponseRealmProxy.ln(m, (FacilityScheduleResponse) next, map);
                } else if (superclass.equals(FacilityFilterResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityFilterResponseRealmProxy.in(m, (FacilityFilterResponse) next, map);
                } else if (superclass.equals(FacilityConditionResponseV7.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityConditionResponseV7RealmProxy.nn(m, (FacilityConditionResponseV7) next, map);
                } else if (superclass.equals(FacilitiesResponseV4.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitiesResponseV4RealmProxy.qn(m, (FacilitiesResponseV4) next, map);
                } else if (superclass.equals(EntryRequestOfferResponseV2.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferResponseV2RealmProxy.pn(m, (EntryRequestOfferResponseV2) next, map);
                } else if (superclass.equals(EntryRequestOfferPreparationResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferPreparationResponseRealmProxy.jn(m, (EntryRequestOfferPreparationResponse) next, map);
                } else if (superclass.equals(CreditCardResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_CreditCardResponseRealmProxy.kn(m, (CreditCardResponse) next, map);
                } else if (superclass.equals(ApplicationUpdateResponse.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationUpdateResponseRealmProxy.in(m, (ApplicationUpdateResponse) next, map);
                } else if (superclass.equals(ApplicationGeneralMasterResponseV8.class)) {
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationGeneralMasterResponseV8RealmProxy.mn(m, (ApplicationGeneralMasterResponseV8) next, map);
                } else {
                    if (!superclass.equals(PremierAccessCheckBeforeRequest.class)) {
                        obj = obj;
                        obj9 = obj9;
                        obj8 = obj8;
                        obj7 = obj7;
                        obj6 = obj6;
                        obj5 = obj5;
                        obj4 = obj4;
                        obj3 = obj3;
                        obj2 = obj2;
                        throw io.realm.internal.p.i(superclass);
                    }
                    obj = obj;
                    obj9 = obj9;
                    obj8 = obj8;
                    obj7 = obj7;
                    obj6 = obj6;
                    obj5 = obj5;
                    obj4 = obj4;
                    obj3 = obj3;
                    obj2 = obj2;
                    jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy.ln(m, (PremierAccessCheckBeforeRequest) next, map);
                }
            }
            if (it.hasNext()) {
                if (superclass.equals(RealmString.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(RealmLong.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmLongRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(RealmInt.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmIntRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(RealmDouble.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmDoubleRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(UserInfoRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_UserInfoRealmObjectRealmProxy.un(m, it, map);
                    return;
                }
                if (superclass.equals(SmartKeyRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_SmartKeyRealmObjectRealmProxy.eo(m, it, map);
                    return;
                }
                if (superclass.equals(RadioNodeTokenRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_RadioNodeTokenRealmObjectRealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(PushNotificationNewsRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_PushNotificationNewsRealmObjectRealmProxy.un(m, it, map);
                    return;
                }
                if (superclass.equals(OnlineCheckInNoticeInfo.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy.rn(m, it, map);
                    return;
                }
                if (superclass.equals(NewsRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_NewsRealmObjectRealmProxy.An(m, it, map);
                    return;
                }
                if (superclass.equals(LatestLatLng.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_LatestLatLngRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(LastModifiedRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_LastModifiedRealmObjectRealmProxy.nn(m, it, map);
                    return;
                }
                if (superclass.equals(ETagRealmObject.class)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_ETagRealmObjectRealmProxy.nn(m, it, map);
                    return;
                }
                if (superclass.equals(obj)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_AvatarImageRealmObjectRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(obj9)) {
                    jp_tokyodisneyresort_portalapp_domain_realm_AuthRealmObjectRealmProxy.qn(m, it, map);
                    return;
                }
                if (superclass.equals(obj8)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(obj7)) {
                    jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(obj6)) {
                    jp_tokyodisneyresort_portalapp_domain_data_UrlRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(obj5)) {
                    jp_tokyodisneyresort_portalapp_domain_data_UpdateTicketGroupUseDateRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(obj4)) {
                    jp_tokyodisneyresort_portalapp_domain_data_TimeDivisionRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(obj3)) {
                    jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy.pn(m, it, map);
                    return;
                }
                if (superclass.equals(obj2)) {
                    jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(TicketSaleCondition.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(TicketReservationV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy.wn(m, it, map);
                    return;
                }
                if (superclass.equals(TicketInfoV7.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy.Bo(m, it, map);
                    return;
                }
                if (superclass.equals(TicketGroupV3.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(TicketGroupTicketV3.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy.nn(m, it, map);
                    return;
                }
                if (superclass.equals(Tag.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(SuspensionAnnotaion.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(Suspension.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(Station.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy.sn(m, it, map);
                    return;
                }
                if (superclass.equals(StandbyPassSelectionTime.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(StandbyPassMaster.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(StandbyPassHourlyAvailability.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassHourlyAvailabilityRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(StandbyPassCategory.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(StandbyPassCancelEntitlement.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCancelEntitlementRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(StandbyPassAvailableSlot.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableSlotRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(StandbyPassAvailableFacility.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableFacilityRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(SpotlightButton.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(SpotlightBanner.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(Spotlight.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(SpecifiedUseDate.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(SnapPhotoOperatingV5.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(SnapPhotoConditionV5.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.qn(m, it, map);
                    return;
                }
                if (superclass.equals(SnapPhoto.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy.tn(m, it, map);
                    return;
                }
                if (superclass.equals(ShowRestaurantReservationV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ShowRestaurantReservationV2RealmProxy.Bn(m, it, map);
                    return;
                }
                if (superclass.equals(ShowReservationV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy.Bn(m, it, map);
                    return;
                }
                if (superclass.equals(ShopProduct.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(ShopConditionV5.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.tn(m, it, map);
                    return;
                }
                if (superclass.equals(ShopConditionOperatingV5.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy.qn(m, it, map);
                    return;
                }
                if (superclass.equals(ShopCategory.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(Shop.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.An(m, it, map);
                    return;
                }
                if (superclass.equals(ServiceSpotType.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(ServiceSpot.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.wn(m, it, map);
                    return;
                }
                if (superclass.equals(SeatImage.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(SbpAttractionSelectionTime.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.sn(m, it, map);
                    return;
                }
                if (superclass.equals(SbpAttractionOffer.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionOfferRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(Restriction.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(RestaurantType.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(RestaurantReservationV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy.An(m, it, map);
                    return;
                }
                if (superclass.equals(RestaurantPrice.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(RestaurantOption.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(RestaurantOperatingV5.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantOperatingV5RealmProxy.qn(m, it, map);
                    return;
                }
                if (superclass.equals(RestaurantConditionV5.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.tn(m, it, map);
                    return;
                }
                if (superclass.equals(RestaurantCategory.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(Restaurant.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.En(m, it, map);
                    return;
                }
                if (superclass.equals(RecommendFoodsSalesFacility.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(RecommendFoodsPriceRange.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(RecommendFoodsPriceInfo.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy.pn(m, it, map);
                    return;
                }
                if (superclass.equals(RecommendFoodsPrice.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(RecommendFoodsInfo.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy.qn(m, it, map);
                    return;
                }
                if (superclass.equals(ProgramReservationV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy.vn(m, it, map);
                    return;
                }
                if (superclass.equals(PriorityPassSelectionTime.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.qn(m, it, map);
                    return;
                }
                if (superclass.equals(PriorityPassOffer.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PriorityPassOfferRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(PriorityPassMasterByCategory.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(PriorityPassMaster.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(PriorityPassCancelEntitlement.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PriorityPassCancelEntitlementRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(PremierAccessSelectionTime.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(PremierAccessOfferOption.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(PremierAccessMasterV3.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(PremierAccessMasterByCategoryV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(PremierAccessEntitlementV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(PremierAccessContentV3.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy.yn(m, it, map);
                    return;
                }
                if (superclass.equals(PremierAccessAvailableFacility.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoShippingAddress.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoShippingAddressRealmProxy.qn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoProduct.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoPrice.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoPaymentResult.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoPaymentConvenienceStore.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoOrderItem.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoOrderHistory.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy.yn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoImageV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy.Bn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoHistoryShippingAddress.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy.qn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoHistoryBillingAddress.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy.rn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoFacility.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoDeliveryTimeBand.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoCareerCharSet.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoBillingAddress.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PhotoBillingAddressRealmProxy.rn(m, it, map);
                    return;
                }
                if (superclass.equals(PartyGroupMember.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy.rn(m, it, map);
                    return;
                }
                if (superclass.equals(PartyGroup.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(ParkScheduleV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(ParkOutArea.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(ParkOperationCalendar.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ParkOperationCalendarRealmProxy.rn(m, it, map);
                    return;
                }
                if (superclass.equals(ParkAreaCoordinateV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ParkAreaCoordinateV2RealmProxy.nn(m, it, map);
                    return;
                }
                if (superclass.equals(OnlineCheckinReserver.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(OnlineCheckinNotice.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinNoticeRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(OnlineCheckinGuide.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(OnlineCheckinGroup.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy.nn(m, it, map);
                    return;
                }
                if (superclass.equals(OnlineCheckinAssignedMember.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.qn(m, it, map);
                    return;
                }
                if (superclass.equals(OnlineCheckinAssignMember.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignMemberRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(NehopsHotelRoom.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(NehopsHotelReservation.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy.xn(m, it, map);
                    return;
                }
                if (superclass.equals(MobileOrderOrderInfo.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(MobileOrderAvailableInfo.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy.nn(m, it, map);
                    return;
                }
                if (superclass.equals(MeetingPlace.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(MeasureMasterV4.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(MeasureMasterByCategory.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(InformationV4.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(HotelSpot.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.sn(m, it, map);
                    return;
                }
                if (superclass.equals(HotelRoomOption.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(HotelRoomGuideRouteStep.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy.pn(m, it, map);
                    return;
                }
                if (superclass.equals(HotelRoomGuideRoute.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(HotelRoom.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(HotelReservationV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy.An(m, it, map);
                    return;
                }
                if (superclass.equals(GuideTourReservationV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy.xn(m, it, map);
                    return;
                }
                if (superclass.equals(GreetingSchedule.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(GreetingReservationV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_GreetingReservationV2RealmProxy.yn(m, it, map);
                    return;
                }
                if (superclass.equals(GreetingOperatingV5.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy.qn(m, it, map);
                    return;
                }
                if (superclass.equals(GreetingOperatingHour.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.nn(m, it, map);
                    return;
                }
                if (superclass.equals(GreetingConditionV5.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.sn(m, it, map);
                    return;
                }
                if (superclass.equals(Greeting.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy.wn(m, it, map);
                    return;
                }
                if (superclass.equals(FutureMultiAssignedMember.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(FutureMultiAssignableMember.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy.pn(m, it, map);
                    return;
                }
                if (superclass.equals(FutureMultiAssignableGroup.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(FutureMultiAssignUser.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(FastPassStandardV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.pn(m, it, map);
                    return;
                }
                if (superclass.equals(FastPassStandardEntitlementV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(FastPassReSelectionFacility.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassReSelectionFacilityRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(FastPassNonStandardV3.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.un(m, it, map);
                    return;
                }
                if (superclass.equals(FastPassNonStandardEntitlementV3.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy.qn(m, it, map);
                    return;
                }
                if (superclass.equals(FastPassNonStandardAvailableFacility.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(FastPassAvailableFacility.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(FacilityScheduleAnnotaion.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(FacilityFilterGroup.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy.nn(m, it, map);
                    return;
                }
                if (superclass.equals(FacilityFilter.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(EventProgramType.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(EventProgram.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestTicketStatusInfo.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestTicketStatusInfoRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestSeatTypeInfo.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy.pn(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestOfferOption.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestOfferHistoryV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy.Yn(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestOfferHistoryTicketInfo.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestOfferFastPass.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestMasterV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestFacilityV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityV2RealmProxy.Bn(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestFacilityStage.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy.tn(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestFacilityMaster.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy.Mn(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestAreaInfo.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(EntertainmentType.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(EntertainmentSchedule.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.pn(m, it, map);
                    return;
                }
                if (superclass.equals(EntertainmentOperatingV7.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy.tn(m, it, map);
                    return;
                }
                if (superclass.equals(EntertainmentOperatingHour.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(EntertainmentEffect.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(EntertainmentConditionV7.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(Entertainment.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.Dn(m, it, map);
                    return;
                }
                if (superclass.equals(ChildDetail.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(CharacterSpecify.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(CameramanOperatingV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy.pn(m, it, map);
                    return;
                }
                if (superclass.equals(CameramanConditionV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.nn(m, it, map);
                    return;
                }
                if (superclass.equals(BbqReservationV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy.yn(m, it, map);
                    return;
                }
                if (superclass.equals(Avatar.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_AvatarRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(AvailablePark.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(AttractionV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy.yn(m, it, map);
                    return;
                }
                if (superclass.equals(AttractionType.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(AttractionEffect.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.in(m, it, map);
                    return;
                }
                if (superclass.equals(AttractionConditionV7.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.yn(m, it, map);
                    return;
                }
                if (superclass.equals(AttractionConditionOperatingV5.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy.qn(m, it, map);
                    return;
                }
                if (superclass.equals(Area.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(Announcement.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(Actor.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(Accessibility.class)) {
                    jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(TicketGroupResponseV3.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_TicketGroupResponseV3RealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(StandbyPassSelectionTimeResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassSelectionTimeResponseRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(StandbyPassOfferResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassOfferResponseRealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(StandbyPassBookResponseV3.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassBookResponseV3RealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(StandbyPassAvailableFacilityResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassAvailableFacilityResponseRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(SpotlightResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_SpotlightResponseRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(SbpAttractionSelectionTimeResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionSelectionTimeResponseRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(SbpAttractionOffersResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionOffersResponseRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(SbpAttractionCancelEntitlementResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionCancelEntitlementResponseRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(SbpAttractionBookOfferResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionBookOfferResponseRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(ReservationHistoriesResponseV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_ReservationHistoriesResponseV2RealmProxy.sn(m, it, map);
                    return;
                }
                if (superclass.equals(RegisterDeviceResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_RegisterDeviceResponseRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(RecommendFoodsResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_RecommendFoodsResponseRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(PriorityPassSelectionTimeResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassSelectionTimeResponseRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(PriorityPassOffersResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassOffersResponseRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(PriorityPassCancelEntitlementResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassCancelEntitlementResponseRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(PriorityPassBookOfferResponseV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassBookOfferResponseV2RealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoYamatoResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoOrderResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderResponseRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoOrderRegistResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderRegistResponseRealmProxy.pn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoOrderCheckoutResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutResponseRealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoOrderCheckoutAuthorizeResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutAuthorizeResponseRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoOrderAuthorizeResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderAuthorizeResponseRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoNewImageResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoNewImageResponseRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoMasterResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoMasterResponseRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoGetPhotosResponseV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetPhotosResponseV2RealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoGetKeyResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetKeyResponseRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoCvsResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoAtmResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(PhotoAddressResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAddressResponseRealmProxy.nn(m, it, map);
                    return;
                }
                if (superclass.equals(PartyGroupResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupResponseRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(PartyGroupListResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupListResponseRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(PartyGroupInvitationResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupInvitationResponseRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(ParkConditionResponseV3.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_ParkConditionResponseV3RealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(OnlineCheckinGroupResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupResponseRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(OnlineCheckinGroupRegistrationResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupRegistrationResponseRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(MobileOrderGetOrderResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderGetOrderResponseRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(MobileOrderAvailableTicketResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderAvailableTicketResponseRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(InformationResponseV4.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_InformationResponseV4RealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(HolidayMasterResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_HolidayMasterResponseRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(GetEntryRequestOfferHistoriesResponseV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_GetEntryRequestOfferHistoriesResponseV2RealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(FutureMultiAssignResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FutureMultiAssignResponseRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(FastPassUpdateReasonResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassUpdateReasonResponseRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(FastPassEntitlementResponseV6.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassEntitlementResponseV6RealmProxy.pn(m, it, map);
                    return;
                }
                if (superclass.equals(FacilitySuspensionResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitySuspensionResponseRealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(FacilityScheduleResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityScheduleResponseRealmProxy.mn(m, it, map);
                    return;
                }
                if (superclass.equals(FacilityFilterResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityFilterResponseRealmProxy.jn(m, it, map);
                    return;
                }
                if (superclass.equals(FacilityConditionResponseV7.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityConditionResponseV7RealmProxy.on(m, it, map);
                    return;
                }
                if (superclass.equals(FacilitiesResponseV4.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitiesResponseV4RealmProxy.rn(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestOfferResponseV2.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferResponseV2RealmProxy.qn(m, it, map);
                    return;
                }
                if (superclass.equals(EntryRequestOfferPreparationResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferPreparationResponseRealmProxy.kn(m, it, map);
                    return;
                }
                if (superclass.equals(CreditCardResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_CreditCardResponseRealmProxy.ln(m, it, map);
                    return;
                }
                if (superclass.equals(ApplicationUpdateResponse.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationUpdateResponseRealmProxy.jn(m, it, map);
                } else if (superclass.equals(ApplicationGeneralMasterResponseV8.class)) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationGeneralMasterResponseV8RealmProxy.nn(m, it, map);
                } else {
                    if (!superclass.equals(PremierAccessCheckBeforeRequest.class)) {
                        throw io.realm.internal.p.i(superclass);
                    }
                    jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy.mn(m, it, map);
                }
            }
        }
    }

    @Override // io.realm.internal.p
    public <E extends Z> boolean u(Class<E> cls) {
        if (cls.equals(RealmString.class) || cls.equals(RealmLong.class) || cls.equals(RealmInt.class) || cls.equals(RealmDouble.class) || cls.equals(UserInfoRealmObject.class) || cls.equals(SmartKeyRealmObject.class) || cls.equals(RadioNodeTokenRealmObject.class) || cls.equals(PushNotificationNewsRealmObject.class) || cls.equals(OnlineCheckInNoticeInfo.class) || cls.equals(NewsRealmObject.class) || cls.equals(LatestLatLng.class) || cls.equals(LastModifiedRealmObject.class) || cls.equals(ETagRealmObject.class) || cls.equals(AvatarImageRealmObject.class) || cls.equals(AuthRealmObject.class) || cls.equals(ViewingLocation.class) || cls.equals(Venue.class) || cls.equals(Url.class) || cls.equals(UpdateTicketGroupUseDate.class) || cls.equals(TimeDivision.class) || cls.equals(TicketUsedStatusResponseV3.class) || cls.equals(TicketStatus.class) || cls.equals(TicketSaleCondition.class) || cls.equals(TicketReservationV2.class) || cls.equals(TicketInfoV7.class) || cls.equals(TicketGroupV3.class) || cls.equals(TicketGroupTicketV3.class) || cls.equals(Tag.class) || cls.equals(SuspensionAnnotaion.class) || cls.equals(Suspension.class) || cls.equals(Station.class) || cls.equals(StandbyPassSelectionTime.class) || cls.equals(StandbyPassMaster.class) || cls.equals(StandbyPassHourlyAvailability.class) || cls.equals(StandbyPassCategory.class) || cls.equals(StandbyPassCancelEntitlement.class) || cls.equals(StandbyPassAvailableSlot.class) || cls.equals(StandbyPassAvailableFacility.class) || cls.equals(SpotlightButton.class) || cls.equals(SpotlightBanner.class) || cls.equals(Spotlight.class) || cls.equals(SpecifiedUseDate.class) || cls.equals(SnapPhotoOperatingV5.class) || cls.equals(SnapPhotoConditionV5.class) || cls.equals(SnapPhoto.class) || cls.equals(ShowRestaurantReservationV2.class) || cls.equals(ShowReservationV2.class) || cls.equals(ShopProduct.class) || cls.equals(ShopConditionV5.class) || cls.equals(ShopConditionOperatingV5.class) || cls.equals(ShopCategory.class) || cls.equals(Shop.class) || cls.equals(ServiceSpotType.class) || cls.equals(ServiceSpot.class) || cls.equals(SeatImage.class) || cls.equals(SbpAttractionSelectionTime.class) || cls.equals(SbpAttractionOffer.class) || cls.equals(Restriction.class) || cls.equals(RestaurantType.class) || cls.equals(RestaurantReservationV2.class) || cls.equals(RestaurantPrice.class) || cls.equals(RestaurantOption.class) || cls.equals(RestaurantOperatingV5.class) || cls.equals(RestaurantConditionV5.class) || cls.equals(RestaurantCategory.class) || cls.equals(Restaurant.class) || cls.equals(RecommendFoodsSalesFacility.class) || cls.equals(RecommendFoodsPriceRange.class) || cls.equals(RecommendFoodsPriceInfo.class) || cls.equals(RecommendFoodsPrice.class) || cls.equals(RecommendFoodsInfo.class) || cls.equals(ProgramReservationV2.class) || cls.equals(PriorityPassSelectionTime.class) || cls.equals(PriorityPassOffer.class) || cls.equals(PriorityPassMasterByCategory.class) || cls.equals(PriorityPassMaster.class) || cls.equals(PriorityPassCancelEntitlement.class) || cls.equals(PremierAccessSelectionTime.class) || cls.equals(PremierAccessOfferOption.class) || cls.equals(PremierAccessMasterV3.class) || cls.equals(PremierAccessMasterByCategoryV2.class) || cls.equals(PremierAccessEntitlementV2.class) || cls.equals(PremierAccessContentV3.class) || cls.equals(PremierAccessAvailableFacility.class) || cls.equals(PhotoShippingAddress.class) || cls.equals(PhotoProduct.class) || cls.equals(PhotoPrice.class) || cls.equals(PhotoPaymentResult.class) || cls.equals(PhotoPaymentConvenienceStore.class) || cls.equals(PhotoOrderItem.class) || cls.equals(PhotoOrderHistory.class) || cls.equals(PhotoImageV2.class) || cls.equals(PhotoHistoryShippingAddress.class) || cls.equals(PhotoHistoryBillingAddress.class) || cls.equals(PhotoFacility.class) || cls.equals(PhotoDeliveryTimeBand.class) || cls.equals(PhotoCareerCharSet.class) || cls.equals(PhotoBillingAddress.class) || cls.equals(PartyGroupMember.class) || cls.equals(PartyGroup.class) || cls.equals(ParkScheduleV2.class) || cls.equals(ParkOutArea.class) || cls.equals(ParkOperationCalendar.class) || cls.equals(ParkAreaCoordinateV2.class) || cls.equals(OnlineCheckinReserver.class) || cls.equals(OnlineCheckinNotice.class) || cls.equals(OnlineCheckinGuide.class) || cls.equals(OnlineCheckinGroup.class) || cls.equals(OnlineCheckinAssignedMember.class) || cls.equals(OnlineCheckinAssignMember.class) || cls.equals(NehopsHotelRoom.class) || cls.equals(NehopsHotelReservation.class) || cls.equals(MobileOrderOrderInfo.class) || cls.equals(MobileOrderAvailableInfo.class) || cls.equals(MeetingPlace.class) || cls.equals(MeasureMasterV4.class) || cls.equals(MeasureMasterByCategory.class) || cls.equals(InformationV4.class) || cls.equals(HotelSpot.class) || cls.equals(HotelRoomOption.class) || cls.equals(HotelRoomGuideRouteStep.class) || cls.equals(HotelRoomGuideRoute.class) || cls.equals(HotelRoom.class) || cls.equals(HotelReservationV2.class) || cls.equals(GuideTourReservationV2.class) || cls.equals(GreetingSchedule.class) || cls.equals(GreetingReservationV2.class) || cls.equals(GreetingOperatingV5.class) || cls.equals(GreetingOperatingHour.class) || cls.equals(GreetingConditionV5.class) || cls.equals(Greeting.class) || cls.equals(FutureMultiAssignedMember.class) || cls.equals(FutureMultiAssignableMember.class) || cls.equals(FutureMultiAssignableGroup.class) || cls.equals(FutureMultiAssignUser.class) || cls.equals(FastPassStandardV2.class) || cls.equals(FastPassStandardEntitlementV2.class) || cls.equals(FastPassReSelectionFacility.class) || cls.equals(FastPassNonStandardV3.class) || cls.equals(FastPassNonStandardEntitlementV3.class) || cls.equals(FastPassNonStandardAvailableFacility.class) || cls.equals(FastPassAvailableFacility.class) || cls.equals(FacilityScheduleAnnotaion.class) || cls.equals(FacilityFilterGroup.class) || cls.equals(FacilityFilter.class) || cls.equals(EventProgramType.class) || cls.equals(EventProgram.class) || cls.equals(EntryRequestTicketStatusInfo.class) || cls.equals(EntryRequestSeatTypeInfo.class) || cls.equals(EntryRequestOfferOption.class) || cls.equals(EntryRequestOfferHistoryV2.class) || cls.equals(EntryRequestOfferHistoryTicketInfo.class) || cls.equals(EntryRequestOfferFastPass.class) || cls.equals(EntryRequestMasterV2.class) || cls.equals(EntryRequestFacilityV2.class) || cls.equals(EntryRequestFacilityStage.class) || cls.equals(EntryRequestFacilityMaster.class) || cls.equals(EntryRequestAreaInfo.class) || cls.equals(EntertainmentType.class) || cls.equals(EntertainmentSchedule.class) || cls.equals(EntertainmentOperatingV7.class) || cls.equals(EntertainmentOperatingHour.class) || cls.equals(EntertainmentEffect.class) || cls.equals(EntertainmentConditionV7.class) || cls.equals(Entertainment.class) || cls.equals(ChildDetail.class) || cls.equals(CharacterSpecify.class) || cls.equals(CameramanOperatingV2.class) || cls.equals(CameramanConditionV2.class) || cls.equals(BbqReservationV2.class) || cls.equals(Avatar.class) || cls.equals(AvailablePark.class) || cls.equals(AttractionV2.class) || cls.equals(AttractionType.class) || cls.equals(AttractionEffect.class) || cls.equals(AttractionConditionV7.class) || cls.equals(AttractionConditionOperatingV5.class) || cls.equals(Area.class) || cls.equals(Announcement.class) || cls.equals(Actor.class) || cls.equals(Accessibility.class) || cls.equals(TicketGroupResponseV3.class) || cls.equals(StandbyPassSelectionTimeResponse.class) || cls.equals(StandbyPassOfferResponse.class) || cls.equals(StandbyPassBookResponseV3.class) || cls.equals(StandbyPassAvailableFacilityResponse.class) || cls.equals(SpotlightResponse.class) || cls.equals(SbpAttractionSelectionTimeResponse.class) || cls.equals(SbpAttractionOffersResponse.class) || cls.equals(SbpAttractionCancelEntitlementResponse.class) || cls.equals(SbpAttractionBookOfferResponse.class) || cls.equals(ReservationHistoriesResponseV2.class) || cls.equals(RegisterDeviceResponse.class) || cls.equals(RecommendFoodsResponse.class) || cls.equals(PriorityPassSelectionTimeResponse.class) || cls.equals(PriorityPassOffersResponse.class) || cls.equals(PriorityPassCancelEntitlementResponse.class) || cls.equals(PriorityPassBookOfferResponseV2.class) || cls.equals(PhotoYamatoResponse.class) || cls.equals(PhotoOrderResponse.class) || cls.equals(PhotoOrderRegistResponse.class) || cls.equals(PhotoOrderCheckoutResponse.class) || cls.equals(PhotoOrderCheckoutAuthorizeResponse.class) || cls.equals(PhotoOrderAuthorizeResponse.class) || cls.equals(PhotoNewImageResponse.class) || cls.equals(PhotoMasterResponse.class) || cls.equals(PhotoGetPhotosResponseV2.class) || cls.equals(PhotoGetKeyResponse.class) || cls.equals(PhotoCvsResponse.class) || cls.equals(PhotoAtmResponse.class) || cls.equals(PhotoAddressResponse.class) || cls.equals(PartyGroupResponse.class) || cls.equals(PartyGroupListResponse.class) || cls.equals(PartyGroupInvitationResponse.class) || cls.equals(ParkConditionResponseV3.class) || cls.equals(OnlineCheckinGroupResponse.class) || cls.equals(OnlineCheckinGroupRegistrationResponse.class) || cls.equals(MobileOrderGetOrderResponse.class) || cls.equals(MobileOrderAvailableTicketResponse.class) || cls.equals(InformationResponseV4.class) || cls.equals(HolidayMasterResponse.class) || cls.equals(GetEntryRequestOfferHistoriesResponseV2.class) || cls.equals(FutureMultiAssignResponse.class) || cls.equals(FastPassUpdateReasonResponse.class) || cls.equals(FastPassEntitlementResponseV6.class) || cls.equals(FacilitySuspensionResponse.class) || cls.equals(FacilityScheduleResponse.class) || cls.equals(FacilityFilterResponse.class) || cls.equals(FacilityConditionResponseV7.class) || cls.equals(FacilitiesResponseV4.class) || cls.equals(EntryRequestOfferResponseV2.class) || cls.equals(EntryRequestOfferPreparationResponse.class) || cls.equals(CreditCardResponse.class) || cls.equals(ApplicationUpdateResponse.class) || cls.equals(ApplicationGeneralMasterResponseV8.class) || cls.equals(PremierAccessCheckBeforeRequest.class)) {
            return false;
        }
        throw io.realm.internal.p.i(cls);
    }

    @Override // io.realm.internal.p
    public <E extends Z> E v(Class<E> cls, Object obj, io.realm.internal.q qVar, io.realm.internal.c cVar, boolean z, List<String> list) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        try {
            dVar.g((AbstractC1477a) obj, qVar, cVar, z, list);
            io.realm.internal.p.a(cls);
            if (cls.equals(RealmString.class)) {
                E eCast = cls.cast(new jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy());
                dVar.a();
                return eCast;
            }
            if (cls.equals(RealmLong.class)) {
                E eCast2 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmLongRealmProxy());
                dVar.a();
                return eCast2;
            }
            if (cls.equals(RealmInt.class)) {
                E eCast3 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmIntRealmProxy());
                dVar.a();
                return eCast3;
            }
            if (cls.equals(RealmDouble.class)) {
                E eCast4 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmDoubleRealmProxy());
                dVar.a();
                return eCast4;
            }
            if (cls.equals(UserInfoRealmObject.class)) {
                E eCast5 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_realm_UserInfoRealmObjectRealmProxy());
                dVar.a();
                return eCast5;
            }
            if (cls.equals(SmartKeyRealmObject.class)) {
                E eCast6 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_realm_SmartKeyRealmObjectRealmProxy());
                dVar.a();
                return eCast6;
            }
            if (cls.equals(RadioNodeTokenRealmObject.class)) {
                E eCast7 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_realm_RadioNodeTokenRealmObjectRealmProxy());
                dVar.a();
                return eCast7;
            }
            if (cls.equals(PushNotificationNewsRealmObject.class)) {
                E eCast8 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_realm_PushNotificationNewsRealmObjectRealmProxy());
                dVar.a();
                return eCast8;
            }
            if (cls.equals(OnlineCheckInNoticeInfo.class)) {
                E eCast9 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy());
                dVar.a();
                return eCast9;
            }
            if (cls.equals(NewsRealmObject.class)) {
                E eCast10 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_realm_NewsRealmObjectRealmProxy());
                dVar.a();
                return eCast10;
            }
            if (cls.equals(LatestLatLng.class)) {
                E eCast11 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_realm_LatestLatLngRealmProxy());
                dVar.a();
                return eCast11;
            }
            if (cls.equals(LastModifiedRealmObject.class)) {
                E eCast12 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_realm_LastModifiedRealmObjectRealmProxy());
                dVar.a();
                return eCast12;
            }
            if (cls.equals(ETagRealmObject.class)) {
                E eCast13 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_realm_ETagRealmObjectRealmProxy());
                dVar.a();
                return eCast13;
            }
            if (cls.equals(AvatarImageRealmObject.class)) {
                E eCast14 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_realm_AvatarImageRealmObjectRealmProxy());
                dVar.a();
                return eCast14;
            }
            if (cls.equals(AuthRealmObject.class)) {
                E eCast15 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_realm_AuthRealmObjectRealmProxy());
                dVar.a();
                return eCast15;
            }
            if (cls.equals(ViewingLocation.class)) {
                E eCast16 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy());
                dVar.a();
                return eCast16;
            }
            if (cls.equals(Venue.class)) {
                E eCast17 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy());
                dVar.a();
                return eCast17;
            }
            if (cls.equals(Url.class)) {
                E eCast18 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_UrlRealmProxy());
                dVar.a();
                return eCast18;
            }
            if (cls.equals(UpdateTicketGroupUseDate.class)) {
                E eCast19 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_UpdateTicketGroupUseDateRealmProxy());
                dVar.a();
                return eCast19;
            }
            if (cls.equals(TimeDivision.class)) {
                E eCast20 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_TimeDivisionRealmProxy());
                dVar.a();
                return eCast20;
            }
            if (cls.equals(TicketUsedStatusResponseV3.class)) {
                E eCast21 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy());
                dVar.a();
                return eCast21;
            }
            if (cls.equals(TicketStatus.class)) {
                E eCast22 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy());
                dVar.a();
                return eCast22;
            }
            if (cls.equals(TicketSaleCondition.class)) {
                E eCast23 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy());
                dVar.a();
                return eCast23;
            }
            if (cls.equals(TicketReservationV2.class)) {
                E eCast24 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy());
                dVar.a();
                return eCast24;
            }
            if (cls.equals(TicketInfoV7.class)) {
                E eCast25 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy());
                dVar.a();
                return eCast25;
            }
            if (cls.equals(TicketGroupV3.class)) {
                E eCast26 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy());
                dVar.a();
                return eCast26;
            }
            if (cls.equals(TicketGroupTicketV3.class)) {
                E eCast27 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy());
                dVar.a();
                return eCast27;
            }
            if (cls.equals(Tag.class)) {
                E eCast28 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy());
                dVar.a();
                return eCast28;
            }
            if (cls.equals(SuspensionAnnotaion.class)) {
                E eCast29 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy());
                dVar.a();
                return eCast29;
            }
            if (cls.equals(Suspension.class)) {
                E eCast30 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy());
                dVar.a();
                return eCast30;
            }
            if (cls.equals(Station.class)) {
                E eCast31 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy());
                dVar.a();
                return eCast31;
            }
            if (cls.equals(StandbyPassSelectionTime.class)) {
                E eCast32 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy());
                dVar.a();
                return eCast32;
            }
            if (cls.equals(StandbyPassMaster.class)) {
                E eCast33 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy());
                dVar.a();
                return eCast33;
            }
            if (cls.equals(StandbyPassHourlyAvailability.class)) {
                E eCast34 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_StandbyPassHourlyAvailabilityRealmProxy());
                dVar.a();
                return eCast34;
            }
            if (cls.equals(StandbyPassCategory.class)) {
                E eCast35 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy());
                dVar.a();
                return eCast35;
            }
            if (cls.equals(StandbyPassCancelEntitlement.class)) {
                E eCast36 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCancelEntitlementRealmProxy());
                dVar.a();
                return eCast36;
            }
            if (cls.equals(StandbyPassAvailableSlot.class)) {
                E eCast37 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableSlotRealmProxy());
                dVar.a();
                return eCast37;
            }
            if (cls.equals(StandbyPassAvailableFacility.class)) {
                E eCast38 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableFacilityRealmProxy());
                dVar.a();
                return eCast38;
            }
            if (cls.equals(SpotlightButton.class)) {
                E eCast39 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy());
                dVar.a();
                return eCast39;
            }
            if (cls.equals(SpotlightBanner.class)) {
                E eCast40 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy());
                dVar.a();
                return eCast40;
            }
            if (cls.equals(Spotlight.class)) {
                E eCast41 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy());
                dVar.a();
                return eCast41;
            }
            if (cls.equals(SpecifiedUseDate.class)) {
                E eCast42 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy());
                dVar.a();
                return eCast42;
            }
            if (cls.equals(SnapPhotoOperatingV5.class)) {
                E eCast43 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy());
                dVar.a();
                return eCast43;
            }
            if (cls.equals(SnapPhotoConditionV5.class)) {
                E eCast44 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy());
                dVar.a();
                return eCast44;
            }
            if (cls.equals(SnapPhoto.class)) {
                E eCast45 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy());
                dVar.a();
                return eCast45;
            }
            if (cls.equals(ShowRestaurantReservationV2.class)) {
                E eCast46 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_ShowRestaurantReservationV2RealmProxy());
                dVar.a();
                return eCast46;
            }
            if (cls.equals(ShowReservationV2.class)) {
                E eCast47 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy());
                dVar.a();
                return eCast47;
            }
            if (cls.equals(ShopProduct.class)) {
                E eCast48 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy());
                dVar.a();
                return eCast48;
            }
            if (cls.equals(ShopConditionV5.class)) {
                E eCast49 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy());
                dVar.a();
                return eCast49;
            }
            if (cls.equals(ShopConditionOperatingV5.class)) {
                E eCast50 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy());
                dVar.a();
                return eCast50;
            }
            if (cls.equals(ShopCategory.class)) {
                E eCast51 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy());
                dVar.a();
                return eCast51;
            }
            if (cls.equals(Shop.class)) {
                E eCast52 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy());
                dVar.a();
                return eCast52;
            }
            if (cls.equals(ServiceSpotType.class)) {
                E eCast53 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy());
                dVar.a();
                return eCast53;
            }
            if (cls.equals(ServiceSpot.class)) {
                E eCast54 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy());
                dVar.a();
                return eCast54;
            }
            if (cls.equals(SeatImage.class)) {
                E eCast55 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy());
                dVar.a();
                return eCast55;
            }
            if (cls.equals(SbpAttractionSelectionTime.class)) {
                E eCast56 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy());
                dVar.a();
                return eCast56;
            }
            if (cls.equals(SbpAttractionOffer.class)) {
                E eCast57 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionOfferRealmProxy());
                dVar.a();
                return eCast57;
            }
            if (cls.equals(Restriction.class)) {
                E eCast58 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy());
                dVar.a();
                return eCast58;
            }
            if (cls.equals(RestaurantType.class)) {
                E eCast59 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy());
                dVar.a();
                return eCast59;
            }
            if (cls.equals(RestaurantReservationV2.class)) {
                E eCast60 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy());
                dVar.a();
                return eCast60;
            }
            if (cls.equals(RestaurantPrice.class)) {
                E eCast61 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy());
                dVar.a();
                return eCast61;
            }
            if (cls.equals(RestaurantOption.class)) {
                E eCast62 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy());
                dVar.a();
                return eCast62;
            }
            if (cls.equals(RestaurantOperatingV5.class)) {
                E eCast63 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_RestaurantOperatingV5RealmProxy());
                dVar.a();
                return eCast63;
            }
            if (cls.equals(RestaurantConditionV5.class)) {
                E eCast64 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy());
                dVar.a();
                return eCast64;
            }
            if (cls.equals(RestaurantCategory.class)) {
                E eCast65 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy());
                dVar.a();
                return eCast65;
            }
            if (cls.equals(Restaurant.class)) {
                E eCast66 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy());
                dVar.a();
                return eCast66;
            }
            if (cls.equals(RecommendFoodsSalesFacility.class)) {
                E eCast67 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy());
                dVar.a();
                return eCast67;
            }
            if (cls.equals(RecommendFoodsPriceRange.class)) {
                E eCast68 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy());
                dVar.a();
                return eCast68;
            }
            if (cls.equals(RecommendFoodsPriceInfo.class)) {
                E eCast69 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy());
                dVar.a();
                return eCast69;
            }
            if (cls.equals(RecommendFoodsPrice.class)) {
                E eCast70 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy());
                dVar.a();
                return eCast70;
            }
            if (cls.equals(RecommendFoodsInfo.class)) {
                E eCast71 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy());
                dVar.a();
                return eCast71;
            }
            if (cls.equals(ProgramReservationV2.class)) {
                E eCast72 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy());
                dVar.a();
                return eCast72;
            }
            if (cls.equals(PriorityPassSelectionTime.class)) {
                E eCast73 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy());
                dVar.a();
                return eCast73;
            }
            if (cls.equals(PriorityPassOffer.class)) {
                E eCast74 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PriorityPassOfferRealmProxy());
                dVar.a();
                return eCast74;
            }
            if (cls.equals(PriorityPassMasterByCategory.class)) {
                E eCast75 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy());
                dVar.a();
                return eCast75;
            }
            if (cls.equals(PriorityPassMaster.class)) {
                E eCast76 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy());
                dVar.a();
                return eCast76;
            }
            if (cls.equals(PriorityPassCancelEntitlement.class)) {
                E eCast77 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PriorityPassCancelEntitlementRealmProxy());
                dVar.a();
                return eCast77;
            }
            if (cls.equals(PremierAccessSelectionTime.class)) {
                E eCast78 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy());
                dVar.a();
                return eCast78;
            }
            if (cls.equals(PremierAccessOfferOption.class)) {
                E eCast79 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy());
                dVar.a();
                return eCast79;
            }
            if (cls.equals(PremierAccessMasterV3.class)) {
                E eCast80 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy());
                dVar.a();
                return eCast80;
            }
            if (cls.equals(PremierAccessMasterByCategoryV2.class)) {
                E eCast81 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy());
                dVar.a();
                return eCast81;
            }
            if (cls.equals(PremierAccessEntitlementV2.class)) {
                E eCast82 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy());
                dVar.a();
                return eCast82;
            }
            if (cls.equals(PremierAccessContentV3.class)) {
                E eCast83 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy());
                dVar.a();
                return eCast83;
            }
            if (cls.equals(PremierAccessAvailableFacility.class)) {
                E eCast84 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy());
                dVar.a();
                return eCast84;
            }
            if (cls.equals(PhotoShippingAddress.class)) {
                E eCast85 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PhotoShippingAddressRealmProxy());
                dVar.a();
                return eCast85;
            }
            if (cls.equals(PhotoProduct.class)) {
                E eCast86 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy());
                dVar.a();
                return eCast86;
            }
            if (cls.equals(PhotoPrice.class)) {
                E eCast87 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy());
                dVar.a();
                return eCast87;
            }
            if (cls.equals(PhotoPaymentResult.class)) {
                E eCast88 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy());
                dVar.a();
                return eCast88;
            }
            if (cls.equals(PhotoPaymentConvenienceStore.class)) {
                E eCast89 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy());
                dVar.a();
                return eCast89;
            }
            if (cls.equals(PhotoOrderItem.class)) {
                E eCast90 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy());
                dVar.a();
                return eCast90;
            }
            if (cls.equals(PhotoOrderHistory.class)) {
                E eCast91 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy());
                dVar.a();
                return eCast91;
            }
            if (cls.equals(PhotoImageV2.class)) {
                E eCast92 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy());
                dVar.a();
                return eCast92;
            }
            if (cls.equals(PhotoHistoryShippingAddress.class)) {
                E eCast93 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy());
                dVar.a();
                return eCast93;
            }
            if (cls.equals(PhotoHistoryBillingAddress.class)) {
                E eCast94 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy());
                dVar.a();
                return eCast94;
            }
            if (cls.equals(PhotoFacility.class)) {
                E eCast95 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy());
                dVar.a();
                return eCast95;
            }
            if (cls.equals(PhotoDeliveryTimeBand.class)) {
                E eCast96 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy());
                dVar.a();
                return eCast96;
            }
            if (cls.equals(PhotoCareerCharSet.class)) {
                E eCast97 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy());
                dVar.a();
                return eCast97;
            }
            if (cls.equals(PhotoBillingAddress.class)) {
                E eCast98 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PhotoBillingAddressRealmProxy());
                dVar.a();
                return eCast98;
            }
            if (cls.equals(PartyGroupMember.class)) {
                E eCast99 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy());
                dVar.a();
                return eCast99;
            }
            if (cls.equals(PartyGroup.class)) {
                E eCast100 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy());
                dVar.a();
                return eCast100;
            }
            if (cls.equals(ParkScheduleV2.class)) {
                E eCast101 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy());
                dVar.a();
                return eCast101;
            }
            if (cls.equals(ParkOutArea.class)) {
                E eCast102 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy());
                dVar.a();
                return eCast102;
            }
            if (cls.equals(ParkOperationCalendar.class)) {
                E eCast103 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_ParkOperationCalendarRealmProxy());
                dVar.a();
                return eCast103;
            }
            if (cls.equals(ParkAreaCoordinateV2.class)) {
                E eCast104 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_ParkAreaCoordinateV2RealmProxy());
                dVar.a();
                return eCast104;
            }
            if (cls.equals(OnlineCheckinReserver.class)) {
                E eCast105 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy());
                dVar.a();
                return eCast105;
            }
            if (cls.equals(OnlineCheckinNotice.class)) {
                E eCast106 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinNoticeRealmProxy());
                dVar.a();
                return eCast106;
            }
            if (cls.equals(OnlineCheckinGuide.class)) {
                E eCast107 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy());
                dVar.a();
                return eCast107;
            }
            if (cls.equals(OnlineCheckinGroup.class)) {
                E eCast108 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy());
                dVar.a();
                return eCast108;
            }
            if (cls.equals(OnlineCheckinAssignedMember.class)) {
                E eCast109 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy());
                dVar.a();
                return eCast109;
            }
            if (cls.equals(OnlineCheckinAssignMember.class)) {
                E eCast110 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignMemberRealmProxy());
                dVar.a();
                return eCast110;
            }
            if (cls.equals(NehopsHotelRoom.class)) {
                E eCast111 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy());
                dVar.a();
                return eCast111;
            }
            if (cls.equals(NehopsHotelReservation.class)) {
                E eCast112 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy());
                dVar.a();
                return eCast112;
            }
            if (cls.equals(MobileOrderOrderInfo.class)) {
                E eCast113 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy());
                dVar.a();
                return eCast113;
            }
            if (cls.equals(MobileOrderAvailableInfo.class)) {
                E eCast114 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy());
                dVar.a();
                return eCast114;
            }
            if (cls.equals(MeetingPlace.class)) {
                E eCast115 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy());
                dVar.a();
                return eCast115;
            }
            if (cls.equals(MeasureMasterV4.class)) {
                E eCast116 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy());
                dVar.a();
                return eCast116;
            }
            if (cls.equals(MeasureMasterByCategory.class)) {
                E eCast117 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy());
                dVar.a();
                return eCast117;
            }
            if (cls.equals(InformationV4.class)) {
                E eCast118 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy());
                dVar.a();
                return eCast118;
            }
            if (cls.equals(HotelSpot.class)) {
                E eCast119 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy());
                dVar.a();
                return eCast119;
            }
            if (cls.equals(HotelRoomOption.class)) {
                E eCast120 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy());
                dVar.a();
                return eCast120;
            }
            if (cls.equals(HotelRoomGuideRouteStep.class)) {
                E eCast121 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy());
                dVar.a();
                return eCast121;
            }
            if (cls.equals(HotelRoomGuideRoute.class)) {
                E eCast122 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy());
                dVar.a();
                return eCast122;
            }
            if (cls.equals(HotelRoom.class)) {
                E eCast123 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy());
                dVar.a();
                return eCast123;
            }
            if (cls.equals(HotelReservationV2.class)) {
                E eCast124 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy());
                dVar.a();
                return eCast124;
            }
            if (cls.equals(GuideTourReservationV2.class)) {
                E eCast125 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy());
                dVar.a();
                return eCast125;
            }
            if (cls.equals(GreetingSchedule.class)) {
                E eCast126 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy());
                dVar.a();
                return eCast126;
            }
            if (cls.equals(GreetingReservationV2.class)) {
                E eCast127 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_GreetingReservationV2RealmProxy());
                dVar.a();
                return eCast127;
            }
            if (cls.equals(GreetingOperatingV5.class)) {
                E eCast128 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy());
                dVar.a();
                return eCast128;
            }
            if (cls.equals(GreetingOperatingHour.class)) {
                E eCast129 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy());
                dVar.a();
                return eCast129;
            }
            if (cls.equals(GreetingConditionV5.class)) {
                E eCast130 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy());
                dVar.a();
                return eCast130;
            }
            if (cls.equals(Greeting.class)) {
                E eCast131 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy());
                dVar.a();
                return eCast131;
            }
            if (cls.equals(FutureMultiAssignedMember.class)) {
                E eCast132 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy());
                dVar.a();
                return eCast132;
            }
            if (cls.equals(FutureMultiAssignableMember.class)) {
                E eCast133 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy());
                dVar.a();
                return eCast133;
            }
            if (cls.equals(FutureMultiAssignableGroup.class)) {
                E eCast134 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy());
                dVar.a();
                return eCast134;
            }
            if (cls.equals(FutureMultiAssignUser.class)) {
                E eCast135 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy());
                dVar.a();
                return eCast135;
            }
            if (cls.equals(FastPassStandardV2.class)) {
                E eCast136 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy());
                dVar.a();
                return eCast136;
            }
            if (cls.equals(FastPassStandardEntitlementV2.class)) {
                E eCast137 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy());
                dVar.a();
                return eCast137;
            }
            if (cls.equals(FastPassReSelectionFacility.class)) {
                E eCast138 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_FastPassReSelectionFacilityRealmProxy());
                dVar.a();
                return eCast138;
            }
            if (cls.equals(FastPassNonStandardV3.class)) {
                E eCast139 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy());
                dVar.a();
                return eCast139;
            }
            if (cls.equals(FastPassNonStandardEntitlementV3.class)) {
                E eCast140 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy());
                dVar.a();
                return eCast140;
            }
            if (cls.equals(FastPassNonStandardAvailableFacility.class)) {
                E eCast141 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy());
                dVar.a();
                return eCast141;
            }
            if (cls.equals(FastPassAvailableFacility.class)) {
                E eCast142 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy());
                dVar.a();
                return eCast142;
            }
            if (cls.equals(FacilityScheduleAnnotaion.class)) {
                E eCast143 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy());
                dVar.a();
                return eCast143;
            }
            if (cls.equals(FacilityFilterGroup.class)) {
                E eCast144 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy());
                dVar.a();
                return eCast144;
            }
            if (cls.equals(FacilityFilter.class)) {
                E eCast145 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy());
                dVar.a();
                return eCast145;
            }
            if (cls.equals(EventProgramType.class)) {
                E eCast146 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy());
                dVar.a();
                return eCast146;
            }
            if (cls.equals(EventProgram.class)) {
                E eCast147 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy());
                dVar.a();
                return eCast147;
            }
            if (cls.equals(EntryRequestTicketStatusInfo.class)) {
                E eCast148 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestTicketStatusInfoRealmProxy());
                dVar.a();
                return eCast148;
            }
            if (cls.equals(EntryRequestSeatTypeInfo.class)) {
                E eCast149 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy());
                dVar.a();
                return eCast149;
            }
            if (cls.equals(EntryRequestOfferOption.class)) {
                E eCast150 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy());
                dVar.a();
                return eCast150;
            }
            if (cls.equals(EntryRequestOfferHistoryV2.class)) {
                E eCast151 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy());
                dVar.a();
                return eCast151;
            }
            if (cls.equals(EntryRequestOfferHistoryTicketInfo.class)) {
                E eCast152 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy());
                dVar.a();
                return eCast152;
            }
            if (cls.equals(EntryRequestOfferFastPass.class)) {
                E eCast153 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy());
                dVar.a();
                return eCast153;
            }
            if (cls.equals(EntryRequestMasterV2.class)) {
                E eCast154 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy());
                dVar.a();
                return eCast154;
            }
            if (cls.equals(EntryRequestFacilityV2.class)) {
                E eCast155 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityV2RealmProxy());
                dVar.a();
                return eCast155;
            }
            if (cls.equals(EntryRequestFacilityStage.class)) {
                E eCast156 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy());
                dVar.a();
                return eCast156;
            }
            if (cls.equals(EntryRequestFacilityMaster.class)) {
                E eCast157 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy());
                dVar.a();
                return eCast157;
            }
            if (cls.equals(EntryRequestAreaInfo.class)) {
                E eCast158 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy());
                dVar.a();
                return eCast158;
            }
            if (cls.equals(EntertainmentType.class)) {
                E eCast159 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy());
                dVar.a();
                return eCast159;
            }
            if (cls.equals(EntertainmentSchedule.class)) {
                E eCast160 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy());
                dVar.a();
                return eCast160;
            }
            if (cls.equals(EntertainmentOperatingV7.class)) {
                E eCast161 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy());
                dVar.a();
                return eCast161;
            }
            if (cls.equals(EntertainmentOperatingHour.class)) {
                E eCast162 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy());
                dVar.a();
                return eCast162;
            }
            if (cls.equals(EntertainmentEffect.class)) {
                E eCast163 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy());
                dVar.a();
                return eCast163;
            }
            if (cls.equals(EntertainmentConditionV7.class)) {
                E eCast164 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy());
                dVar.a();
                return eCast164;
            }
            if (cls.equals(Entertainment.class)) {
                E eCast165 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy());
                dVar.a();
                return eCast165;
            }
            if (cls.equals(ChildDetail.class)) {
                E eCast166 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy());
                dVar.a();
                return eCast166;
            }
            if (cls.equals(CharacterSpecify.class)) {
                E eCast167 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy());
                dVar.a();
                return eCast167;
            }
            if (cls.equals(CameramanOperatingV2.class)) {
                E eCast168 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy());
                dVar.a();
                return eCast168;
            }
            if (cls.equals(CameramanConditionV2.class)) {
                E eCast169 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy());
                dVar.a();
                return eCast169;
            }
            if (cls.equals(BbqReservationV2.class)) {
                E eCast170 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy());
                dVar.a();
                return eCast170;
            }
            if (cls.equals(Avatar.class)) {
                E eCast171 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_AvatarRealmProxy());
                dVar.a();
                return eCast171;
            }
            if (cls.equals(AvailablePark.class)) {
                E eCast172 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy());
                dVar.a();
                return eCast172;
            }
            if (cls.equals(AttractionV2.class)) {
                E eCast173 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy());
                dVar.a();
                return eCast173;
            }
            if (cls.equals(AttractionType.class)) {
                E eCast174 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy());
                dVar.a();
                return eCast174;
            }
            if (cls.equals(AttractionEffect.class)) {
                E eCast175 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy());
                dVar.a();
                return eCast175;
            }
            if (cls.equals(AttractionConditionV7.class)) {
                E eCast176 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy());
                dVar.a();
                return eCast176;
            }
            if (cls.equals(AttractionConditionOperatingV5.class)) {
                E eCast177 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy());
                dVar.a();
                return eCast177;
            }
            if (cls.equals(Area.class)) {
                E eCast178 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy());
                dVar.a();
                return eCast178;
            }
            if (cls.equals(Announcement.class)) {
                E eCast179 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy());
                dVar.a();
                return eCast179;
            }
            if (cls.equals(Actor.class)) {
                E eCast180 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy());
                dVar.a();
                return eCast180;
            }
            if (cls.equals(Accessibility.class)) {
                E eCast181 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy());
                dVar.a();
                return eCast181;
            }
            if (cls.equals(TicketGroupResponseV3.class)) {
                E eCast182 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_TicketGroupResponseV3RealmProxy());
                dVar.a();
                return eCast182;
            }
            if (cls.equals(StandbyPassSelectionTimeResponse.class)) {
                E eCast183 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassSelectionTimeResponseRealmProxy());
                dVar.a();
                return eCast183;
            }
            if (cls.equals(StandbyPassOfferResponse.class)) {
                E eCast184 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassOfferResponseRealmProxy());
                dVar.a();
                return eCast184;
            }
            if (cls.equals(StandbyPassBookResponseV3.class)) {
                E eCast185 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassBookResponseV3RealmProxy());
                dVar.a();
                return eCast185;
            }
            if (cls.equals(StandbyPassAvailableFacilityResponse.class)) {
                E eCast186 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassAvailableFacilityResponseRealmProxy());
                dVar.a();
                return eCast186;
            }
            if (cls.equals(SpotlightResponse.class)) {
                E eCast187 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_SpotlightResponseRealmProxy());
                dVar.a();
                return eCast187;
            }
            if (cls.equals(SbpAttractionSelectionTimeResponse.class)) {
                E eCast188 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionSelectionTimeResponseRealmProxy());
                dVar.a();
                return eCast188;
            }
            if (cls.equals(SbpAttractionOffersResponse.class)) {
                E eCast189 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionOffersResponseRealmProxy());
                dVar.a();
                return eCast189;
            }
            if (cls.equals(SbpAttractionCancelEntitlementResponse.class)) {
                E eCast190 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionCancelEntitlementResponseRealmProxy());
                dVar.a();
                return eCast190;
            }
            if (cls.equals(SbpAttractionBookOfferResponse.class)) {
                E eCast191 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionBookOfferResponseRealmProxy());
                dVar.a();
                return eCast191;
            }
            if (cls.equals(ReservationHistoriesResponseV2.class)) {
                E eCast192 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_ReservationHistoriesResponseV2RealmProxy());
                dVar.a();
                return eCast192;
            }
            if (cls.equals(RegisterDeviceResponse.class)) {
                E eCast193 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_RegisterDeviceResponseRealmProxy());
                dVar.a();
                return eCast193;
            }
            if (cls.equals(RecommendFoodsResponse.class)) {
                E eCast194 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_RecommendFoodsResponseRealmProxy());
                dVar.a();
                return eCast194;
            }
            if (cls.equals(PriorityPassSelectionTimeResponse.class)) {
                E eCast195 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassSelectionTimeResponseRealmProxy());
                dVar.a();
                return eCast195;
            }
            if (cls.equals(PriorityPassOffersResponse.class)) {
                E eCast196 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassOffersResponseRealmProxy());
                dVar.a();
                return eCast196;
            }
            if (cls.equals(PriorityPassCancelEntitlementResponse.class)) {
                E eCast197 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassCancelEntitlementResponseRealmProxy());
                dVar.a();
                return eCast197;
            }
            if (cls.equals(PriorityPassBookOfferResponseV2.class)) {
                E eCast198 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassBookOfferResponseV2RealmProxy());
                dVar.a();
                return eCast198;
            }
            if (cls.equals(PhotoYamatoResponse.class)) {
                E eCast199 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy());
                dVar.a();
                return eCast199;
            }
            if (cls.equals(PhotoOrderResponse.class)) {
                E eCast200 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderResponseRealmProxy());
                dVar.a();
                return eCast200;
            }
            if (cls.equals(PhotoOrderRegistResponse.class)) {
                E eCast201 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderRegistResponseRealmProxy());
                dVar.a();
                return eCast201;
            }
            if (cls.equals(PhotoOrderCheckoutResponse.class)) {
                E eCast202 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutResponseRealmProxy());
                dVar.a();
                return eCast202;
            }
            if (cls.equals(PhotoOrderCheckoutAuthorizeResponse.class)) {
                E eCast203 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutAuthorizeResponseRealmProxy());
                dVar.a();
                return eCast203;
            }
            if (cls.equals(PhotoOrderAuthorizeResponse.class)) {
                E eCast204 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderAuthorizeResponseRealmProxy());
                dVar.a();
                return eCast204;
            }
            if (cls.equals(PhotoNewImageResponse.class)) {
                E eCast205 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoNewImageResponseRealmProxy());
                dVar.a();
                return eCast205;
            }
            if (cls.equals(PhotoMasterResponse.class)) {
                E eCast206 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoMasterResponseRealmProxy());
                dVar.a();
                return eCast206;
            }
            if (cls.equals(PhotoGetPhotosResponseV2.class)) {
                E eCast207 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetPhotosResponseV2RealmProxy());
                dVar.a();
                return eCast207;
            }
            if (cls.equals(PhotoGetKeyResponse.class)) {
                E eCast208 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetKeyResponseRealmProxy());
                dVar.a();
                return eCast208;
            }
            if (cls.equals(PhotoCvsResponse.class)) {
                E eCast209 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy());
                dVar.a();
                return eCast209;
            }
            if (cls.equals(PhotoAtmResponse.class)) {
                E eCast210 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy());
                dVar.a();
                return eCast210;
            }
            if (cls.equals(PhotoAddressResponse.class)) {
                E eCast211 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAddressResponseRealmProxy());
                dVar.a();
                return eCast211;
            }
            if (cls.equals(PartyGroupResponse.class)) {
                E eCast212 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupResponseRealmProxy());
                dVar.a();
                return eCast212;
            }
            if (cls.equals(PartyGroupListResponse.class)) {
                E eCast213 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupListResponseRealmProxy());
                dVar.a();
                return eCast213;
            }
            if (cls.equals(PartyGroupInvitationResponse.class)) {
                E eCast214 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupInvitationResponseRealmProxy());
                dVar.a();
                return eCast214;
            }
            if (cls.equals(ParkConditionResponseV3.class)) {
                E eCast215 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_ParkConditionResponseV3RealmProxy());
                dVar.a();
                return eCast215;
            }
            if (cls.equals(OnlineCheckinGroupResponse.class)) {
                E eCast216 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupResponseRealmProxy());
                dVar.a();
                return eCast216;
            }
            if (cls.equals(OnlineCheckinGroupRegistrationResponse.class)) {
                E eCast217 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupRegistrationResponseRealmProxy());
                dVar.a();
                return eCast217;
            }
            if (cls.equals(MobileOrderGetOrderResponse.class)) {
                E eCast218 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderGetOrderResponseRealmProxy());
                dVar.a();
                return eCast218;
            }
            if (cls.equals(MobileOrderAvailableTicketResponse.class)) {
                E eCast219 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderAvailableTicketResponseRealmProxy());
                dVar.a();
                return eCast219;
            }
            if (cls.equals(InformationResponseV4.class)) {
                E eCast220 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_InformationResponseV4RealmProxy());
                dVar.a();
                return eCast220;
            }
            if (cls.equals(HolidayMasterResponse.class)) {
                E eCast221 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_HolidayMasterResponseRealmProxy());
                dVar.a();
                return eCast221;
            }
            if (cls.equals(GetEntryRequestOfferHistoriesResponseV2.class)) {
                E eCast222 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_GetEntryRequestOfferHistoriesResponseV2RealmProxy());
                dVar.a();
                return eCast222;
            }
            if (cls.equals(FutureMultiAssignResponse.class)) {
                E eCast223 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_FutureMultiAssignResponseRealmProxy());
                dVar.a();
                return eCast223;
            }
            if (cls.equals(FastPassUpdateReasonResponse.class)) {
                E eCast224 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassUpdateReasonResponseRealmProxy());
                dVar.a();
                return eCast224;
            }
            if (cls.equals(FastPassEntitlementResponseV6.class)) {
                E eCast225 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassEntitlementResponseV6RealmProxy());
                dVar.a();
                return eCast225;
            }
            if (cls.equals(FacilitySuspensionResponse.class)) {
                E eCast226 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitySuspensionResponseRealmProxy());
                dVar.a();
                return eCast226;
            }
            if (cls.equals(FacilityScheduleResponse.class)) {
                E eCast227 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityScheduleResponseRealmProxy());
                dVar.a();
                return eCast227;
            }
            if (cls.equals(FacilityFilterResponse.class)) {
                E eCast228 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityFilterResponseRealmProxy());
                dVar.a();
                return eCast228;
            }
            if (cls.equals(FacilityConditionResponseV7.class)) {
                E eCast229 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityConditionResponseV7RealmProxy());
                dVar.a();
                return eCast229;
            }
            if (cls.equals(FacilitiesResponseV4.class)) {
                E eCast230 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitiesResponseV4RealmProxy());
                dVar.a();
                return eCast230;
            }
            if (cls.equals(EntryRequestOfferResponseV2.class)) {
                E eCast231 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferResponseV2RealmProxy());
                dVar.a();
                return eCast231;
            }
            if (cls.equals(EntryRequestOfferPreparationResponse.class)) {
                E eCast232 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferPreparationResponseRealmProxy());
                dVar.a();
                return eCast232;
            }
            if (cls.equals(CreditCardResponse.class)) {
                E eCast233 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_CreditCardResponseRealmProxy());
                dVar.a();
                return eCast233;
            }
            if (cls.equals(ApplicationUpdateResponse.class)) {
                E eCast234 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationUpdateResponseRealmProxy());
                dVar.a();
                return eCast234;
            }
            if (cls.equals(ApplicationGeneralMasterResponseV8.class)) {
                E eCast235 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationGeneralMasterResponseV8RealmProxy());
                dVar.a();
                return eCast235;
            }
            if (!cls.equals(PremierAccessCheckBeforeRequest.class)) {
                throw io.realm.internal.p.i(cls);
            }
            E eCast236 = cls.cast(new jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy());
            dVar.a();
            return eCast236;
        } catch (Throwable th) {
            dVar.a();
            throw th;
        }
    }

    @Override // io.realm.internal.p
    public boolean w() {
        return true;
    }

    @Override // io.realm.internal.p
    public <E extends Z> void x(M m, E e, E e2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        Class<? super Object> superclass = e2.getClass().getSuperclass();
        if (superclass.equals(RealmString.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString");
        }
        if (superclass.equals(RealmLong.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmLong");
        }
        if (superclass.equals(RealmInt.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmInt");
        }
        if (superclass.equals(RealmDouble.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmDouble");
        }
        if (superclass.equals(UserInfoRealmObject.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject");
        }
        if (superclass.equals(SmartKeyRealmObject.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject");
        }
        if (superclass.equals(RadioNodeTokenRealmObject.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject");
        }
        if (superclass.equals(PushNotificationNewsRealmObject.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.realm.PushNotificationNewsRealmObject");
        }
        if (superclass.equals(OnlineCheckInNoticeInfo.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo");
        }
        if (superclass.equals(NewsRealmObject.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject");
        }
        if (superclass.equals(LatestLatLng.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.realm.LatestLatLng");
        }
        if (superclass.equals(LastModifiedRealmObject.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.realm.LastModifiedRealmObject");
        }
        if (superclass.equals(ETagRealmObject.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.realm.ETagRealmObject");
        }
        if (superclass.equals(AvatarImageRealmObject.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.realm.AvatarImageRealmObject");
        }
        if (superclass.equals(AuthRealmObject.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.realm.AuthRealmObject");
        }
        if (superclass.equals(ViewingLocation.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.ViewingLocation");
        }
        if (superclass.equals(Venue.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.Venue");
        }
        if (superclass.equals(Url.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.Url");
        }
        if (superclass.equals(UpdateTicketGroupUseDate.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.UpdateTicketGroupUseDate");
        }
        if (superclass.equals(TimeDivision.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.TimeDivision");
        }
        if (superclass.equals(TicketUsedStatusResponseV3.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.TicketUsedStatusResponseV3");
        }
        if (superclass.equals(TicketStatus.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.TicketStatus");
        }
        if (superclass.equals(TicketSaleCondition.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.TicketSaleCondition");
        }
        if (superclass.equals(TicketReservationV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2");
        }
        if (superclass.equals(TicketInfoV7.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7");
        }
        if (superclass.equals(TicketGroupV3.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3");
        }
        if (superclass.equals(TicketGroupTicketV3.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3");
        }
        if (superclass.equals(Tag.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.Tag");
        }
        if (superclass.equals(SuspensionAnnotaion.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.SuspensionAnnotaion");
        }
        if (superclass.equals(Suspension.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.Suspension");
        }
        if (superclass.equals(Station.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.Station");
        }
        if (superclass.equals(StandbyPassSelectionTime.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.StandbyPassSelectionTime");
        }
        if (superclass.equals(StandbyPassMaster.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMaster");
        }
        if (superclass.equals(StandbyPassHourlyAvailability.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.StandbyPassHourlyAvailability");
        }
        if (superclass.equals(StandbyPassCategory.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory");
        }
        if (superclass.equals(StandbyPassCancelEntitlement.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCancelEntitlement");
        }
        if (superclass.equals(StandbyPassAvailableSlot.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.StandbyPassAvailableSlot");
        }
        if (superclass.equals(StandbyPassAvailableFacility.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.StandbyPassAvailableFacility");
        }
        if (superclass.equals(SpotlightButton.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.SpotlightButton");
        }
        if (superclass.equals(SpotlightBanner.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.SpotlightBanner");
        }
        if (superclass.equals(Spotlight.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.Spotlight");
        }
        if (superclass.equals(SpecifiedUseDate.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.SpecifiedUseDate");
        }
        if (superclass.equals(SnapPhotoOperatingV5.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoOperatingV5");
        }
        if (superclass.equals(SnapPhotoConditionV5.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5");
        }
        if (superclass.equals(SnapPhoto.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto");
        }
        if (superclass.equals(ShowRestaurantReservationV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.ShowRestaurantReservationV2");
        }
        if (superclass.equals(ShowReservationV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2");
        }
        if (superclass.equals(ShopProduct.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.ShopProduct");
        }
        if (superclass.equals(ShopConditionV5.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5");
        }
        if (superclass.equals(ShopConditionOperatingV5.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.ShopConditionOperatingV5");
        }
        if (superclass.equals(ShopCategory.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.ShopCategory");
        }
        if (superclass.equals(Shop.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.Shop");
        }
        if (superclass.equals(ServiceSpotType.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.ServiceSpotType");
        }
        if (superclass.equals(ServiceSpot.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot");
        }
        if (superclass.equals(SeatImage.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.SeatImage");
        }
        if (superclass.equals(SbpAttractionSelectionTime.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime");
        }
        if (superclass.equals(SbpAttractionOffer.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionOffer");
        }
        if (superclass.equals(Restriction.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.Restriction");
        }
        if (superclass.equals(RestaurantType.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.RestaurantType");
        }
        if (superclass.equals(RestaurantReservationV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2");
        }
        if (superclass.equals(RestaurantPrice.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.RestaurantPrice");
        }
        if (superclass.equals(RestaurantOption.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.RestaurantOption");
        }
        if (superclass.equals(RestaurantOperatingV5.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.RestaurantOperatingV5");
        }
        if (superclass.equals(RestaurantConditionV5.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5");
        }
        if (superclass.equals(RestaurantCategory.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.RestaurantCategory");
        }
        if (superclass.equals(Restaurant.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.Restaurant");
        }
        if (superclass.equals(RecommendFoodsSalesFacility.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsSalesFacility");
        }
        if (superclass.equals(RecommendFoodsPriceRange.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceRange");
        }
        if (superclass.equals(RecommendFoodsPriceInfo.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceInfo");
        }
        if (superclass.equals(RecommendFoodsPrice.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPrice");
        }
        if (superclass.equals(RecommendFoodsInfo.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo");
        }
        if (superclass.equals(ProgramReservationV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2");
        }
        if (superclass.equals(PriorityPassSelectionTime.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime");
        }
        if (superclass.equals(PriorityPassOffer.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PriorityPassOffer");
        }
        if (superclass.equals(PriorityPassMasterByCategory.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterByCategory");
        }
        if (superclass.equals(PriorityPassMaster.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMaster");
        }
        if (superclass.equals(PriorityPassCancelEntitlement.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PriorityPassCancelEntitlement");
        }
        if (superclass.equals(PremierAccessSelectionTime.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PremierAccessSelectionTime");
        }
        if (superclass.equals(PremierAccessOfferOption.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PremierAccessOfferOption");
        }
        if (superclass.equals(PremierAccessMasterV3.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3");
        }
        if (superclass.equals(PremierAccessMasterByCategoryV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterByCategoryV2");
        }
        if (superclass.equals(PremierAccessEntitlementV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2");
        }
        if (superclass.equals(PremierAccessContentV3.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3");
        }
        if (superclass.equals(PremierAccessAvailableFacility.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PremierAccessAvailableFacility");
        }
        if (superclass.equals(PhotoShippingAddress.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress");
        }
        if (superclass.equals(PhotoProduct.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PhotoProduct");
        }
        if (superclass.equals(PhotoPrice.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PhotoPrice");
        }
        if (superclass.equals(PhotoPaymentResult.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentResult");
        }
        if (superclass.equals(PhotoPaymentConvenienceStore.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore");
        }
        if (superclass.equals(PhotoOrderItem.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderItem");
        }
        if (superclass.equals(PhotoOrderHistory.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory");
        }
        if (superclass.equals(PhotoImageV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2");
        }
        if (superclass.equals(PhotoHistoryShippingAddress.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryShippingAddress");
        }
        if (superclass.equals(PhotoHistoryBillingAddress.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress");
        }
        if (superclass.equals(PhotoFacility.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PhotoFacility");
        }
        if (superclass.equals(PhotoDeliveryTimeBand.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand");
        }
        if (superclass.equals(PhotoCareerCharSet.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PhotoCareerCharSet");
        }
        if (superclass.equals(PhotoBillingAddress.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress");
        }
        if (superclass.equals(PartyGroupMember.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember");
        }
        if (superclass.equals(PartyGroup.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.PartyGroup");
        }
        if (superclass.equals(ParkScheduleV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.ParkScheduleV2");
        }
        if (superclass.equals(ParkOutArea.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.ParkOutArea");
        }
        if (superclass.equals(ParkOperationCalendar.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar");
        }
        if (superclass.equals(ParkAreaCoordinateV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.ParkAreaCoordinateV2");
        }
        if (superclass.equals(OnlineCheckinReserver.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver");
        }
        if (superclass.equals(OnlineCheckinNotice.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinNotice");
        }
        if (superclass.equals(OnlineCheckinGuide.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide");
        }
        if (superclass.equals(OnlineCheckinGroup.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup");
        }
        if (superclass.equals(OnlineCheckinAssignedMember.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember");
        }
        if (superclass.equals(OnlineCheckinAssignMember.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignMember");
        }
        if (superclass.equals(NehopsHotelRoom.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelRoom");
        }
        if (superclass.equals(NehopsHotelReservation.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation");
        }
        if (superclass.equals(MobileOrderOrderInfo.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo");
        }
        if (superclass.equals(MobileOrderAvailableInfo.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.MobileOrderAvailableInfo");
        }
        if (superclass.equals(MeetingPlace.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.MeetingPlace");
        }
        if (superclass.equals(MeasureMasterV4.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterV4");
        }
        if (superclass.equals(MeasureMasterByCategory.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterByCategory");
        }
        if (superclass.equals(InformationV4.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.InformationV4");
        }
        if (superclass.equals(HotelSpot.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.HotelSpot");
        }
        if (superclass.equals(HotelRoomOption.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.HotelRoomOption");
        }
        if (superclass.equals(HotelRoomGuideRouteStep.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRouteStep");
        }
        if (superclass.equals(HotelRoomGuideRoute.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRoute");
        }
        if (superclass.equals(HotelRoom.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.HotelRoom");
        }
        if (superclass.equals(HotelReservationV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2");
        }
        if (superclass.equals(GuideTourReservationV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2");
        }
        if (superclass.equals(GreetingSchedule.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.GreetingSchedule");
        }
        if (superclass.equals(GreetingReservationV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.GreetingReservationV2");
        }
        if (superclass.equals(GreetingOperatingV5.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingV5");
        }
        if (superclass.equals(GreetingOperatingHour.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour");
        }
        if (superclass.equals(GreetingConditionV5.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5");
        }
        if (superclass.equals(Greeting.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.Greeting");
        }
        if (superclass.equals(FutureMultiAssignedMember.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember");
        }
        if (superclass.equals(FutureMultiAssignableMember.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember");
        }
        if (superclass.equals(FutureMultiAssignableGroup.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableGroup");
        }
        if (superclass.equals(FutureMultiAssignUser.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser");
        }
        if (superclass.equals(FastPassStandardV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2");
        }
        if (superclass.equals(FastPassStandardEntitlementV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2");
        }
        if (superclass.equals(FastPassReSelectionFacility.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.FastPassReSelectionFacility");
        }
        if (superclass.equals(FastPassNonStandardV3.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3");
        }
        if (superclass.equals(FastPassNonStandardEntitlementV3.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3");
        }
        if (superclass.equals(FastPassNonStandardAvailableFacility.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardAvailableFacility");
        }
        if (superclass.equals(FastPassAvailableFacility.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.FastPassAvailableFacility");
        }
        if (superclass.equals(FacilityScheduleAnnotaion.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.FacilityScheduleAnnotaion");
        }
        if (superclass.equals(FacilityFilterGroup.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup");
        }
        if (superclass.equals(FacilityFilter.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.FacilityFilter");
        }
        if (superclass.equals(EventProgramType.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.EventProgramType");
        }
        if (superclass.equals(EventProgram.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.EventProgram");
        }
        if (superclass.equals(EntryRequestTicketStatusInfo.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.EntryRequestTicketStatusInfo");
        }
        if (superclass.equals(EntryRequestSeatTypeInfo.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo");
        }
        if (superclass.equals(EntryRequestOfferOption.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferOption");
        }
        if (superclass.equals(EntryRequestOfferHistoryV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2");
        }
        if (superclass.equals(EntryRequestOfferHistoryTicketInfo.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo");
        }
        if (superclass.equals(EntryRequestOfferFastPass.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferFastPass");
        }
        if (superclass.equals(EntryRequestMasterV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2");
        }
        if (superclass.equals(EntryRequestFacilityV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2");
        }
        if (superclass.equals(EntryRequestFacilityStage.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage");
        }
        if (superclass.equals(EntryRequestFacilityMaster.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster");
        }
        if (superclass.equals(EntryRequestAreaInfo.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo");
        }
        if (superclass.equals(EntertainmentType.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.EntertainmentType");
        }
        if (superclass.equals(EntertainmentSchedule.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule");
        }
        if (superclass.equals(EntertainmentOperatingV7.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7");
        }
        if (superclass.equals(EntertainmentOperatingHour.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingHour");
        }
        if (superclass.equals(EntertainmentEffect.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.EntertainmentEffect");
        }
        if (superclass.equals(EntertainmentConditionV7.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7");
        }
        if (superclass.equals(Entertainment.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.Entertainment");
        }
        if (superclass.equals(ChildDetail.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.ChildDetail");
        }
        if (superclass.equals(CharacterSpecify.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.CharacterSpecify");
        }
        if (superclass.equals(CameramanOperatingV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2");
        }
        if (superclass.equals(CameramanConditionV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2");
        }
        if (superclass.equals(BbqReservationV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2");
        }
        if (superclass.equals(Avatar.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.Avatar");
        }
        if (superclass.equals(AvailablePark.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.AvailablePark");
        }
        if (superclass.equals(AttractionV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.AttractionV2");
        }
        if (superclass.equals(AttractionType.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.AttractionType");
        }
        if (superclass.equals(AttractionEffect.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.AttractionEffect");
        }
        if (superclass.equals(AttractionConditionV7.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7");
        }
        if (superclass.equals(AttractionConditionOperatingV5.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5");
        }
        if (superclass.equals(Area.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.Area");
        }
        if (superclass.equals(Announcement.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.Announcement");
        }
        if (superclass.equals(Actor.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.Actor");
        }
        if (superclass.equals(Accessibility.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.data.Accessibility");
        }
        if (superclass.equals(TicketGroupResponseV3.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.TicketGroupResponseV3");
        }
        if (superclass.equals(StandbyPassSelectionTimeResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassSelectionTimeResponse");
        }
        if (superclass.equals(StandbyPassOfferResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassOfferResponse");
        }
        if (superclass.equals(StandbyPassBookResponseV3.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassBookResponseV3");
        }
        if (superclass.equals(StandbyPassAvailableFacilityResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassAvailableFacilityResponse");
        }
        if (superclass.equals(SpotlightResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.SpotlightResponse");
        }
        if (superclass.equals(SbpAttractionSelectionTimeResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionSelectionTimeResponse");
        }
        if (superclass.equals(SbpAttractionOffersResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse");
        }
        if (superclass.equals(SbpAttractionCancelEntitlementResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionCancelEntitlementResponse");
        }
        if (superclass.equals(SbpAttractionBookOfferResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionBookOfferResponse");
        }
        if (superclass.equals(ReservationHistoriesResponseV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2");
        }
        if (superclass.equals(RegisterDeviceResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.RegisterDeviceResponse");
        }
        if (superclass.equals(RecommendFoodsResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.RecommendFoodsResponse");
        }
        if (superclass.equals(PriorityPassSelectionTimeResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassSelectionTimeResponse");
        }
        if (superclass.equals(PriorityPassOffersResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse");
        }
        if (superclass.equals(PriorityPassCancelEntitlementResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassCancelEntitlementResponse");
        }
        if (superclass.equals(PriorityPassBookOfferResponseV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassBookOfferResponseV2");
        }
        if (superclass.equals(PhotoYamatoResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoYamatoResponse");
        }
        if (superclass.equals(PhotoOrderResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderResponse");
        }
        if (superclass.equals(PhotoOrderRegistResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse");
        }
        if (superclass.equals(PhotoOrderCheckoutResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutResponse");
        }
        if (superclass.equals(PhotoOrderCheckoutAuthorizeResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutAuthorizeResponse");
        }
        if (superclass.equals(PhotoOrderAuthorizeResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse");
        }
        if (superclass.equals(PhotoNewImageResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoNewImageResponse");
        }
        if (superclass.equals(PhotoMasterResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoMasterResponse");
        }
        if (superclass.equals(PhotoGetPhotosResponseV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetPhotosResponseV2");
        }
        if (superclass.equals(PhotoGetKeyResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetKeyResponse");
        }
        if (superclass.equals(PhotoCvsResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoCvsResponse");
        }
        if (superclass.equals(PhotoAtmResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAtmResponse");
        }
        if (superclass.equals(PhotoAddressResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse");
        }
        if (superclass.equals(PartyGroupResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupResponse");
        }
        if (superclass.equals(PartyGroupListResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupListResponse");
        }
        if (superclass.equals(PartyGroupInvitationResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupInvitationResponse");
        }
        if (superclass.equals(ParkConditionResponseV3.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.ParkConditionResponseV3");
        }
        if (superclass.equals(OnlineCheckinGroupResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.OnlineCheckinGroupResponse");
        }
        if (superclass.equals(OnlineCheckinGroupRegistrationResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.OnlineCheckinGroupRegistrationResponse");
        }
        if (superclass.equals(MobileOrderGetOrderResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.MobileOrderGetOrderResponse");
        }
        if (superclass.equals(MobileOrderAvailableTicketResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.MobileOrderAvailableTicketResponse");
        }
        if (superclass.equals(InformationResponseV4.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.InformationResponseV4");
        }
        if (superclass.equals(HolidayMasterResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.HolidayMasterResponse");
        }
        if (superclass.equals(GetEntryRequestOfferHistoriesResponseV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.GetEntryRequestOfferHistoriesResponseV2");
        }
        if (superclass.equals(FutureMultiAssignResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse");
        }
        if (superclass.equals(FastPassUpdateReasonResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassUpdateReasonResponse");
        }
        if (superclass.equals(FastPassEntitlementResponseV6.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6");
        }
        if (superclass.equals(FacilitySuspensionResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse");
        }
        if (superclass.equals(FacilityScheduleResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityScheduleResponse");
        }
        if (superclass.equals(FacilityFilterResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityFilterResponse");
        }
        if (superclass.equals(FacilityConditionResponseV7.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityConditionResponseV7");
        }
        if (superclass.equals(FacilitiesResponseV4.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4");
        }
        if (superclass.equals(EntryRequestOfferResponseV2.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2");
        }
        if (superclass.equals(EntryRequestOfferPreparationResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferPreparationResponse");
        }
        if (superclass.equals(CreditCardResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse");
        }
        if (superclass.equals(ApplicationUpdateResponse.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationUpdateResponse");
        }
        if (superclass.equals(ApplicationGeneralMasterResponseV8.class)) {
            throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV8");
        }
        if (!superclass.equals(PremierAccessCheckBeforeRequest.class)) {
            throw io.realm.internal.p.i(superclass);
        }
        throw io.realm.internal.p.l("jp.tokyodisneyresort.portalapp.domain.apis.form.PremierAccessCheckBeforeRequest");
    }
}
