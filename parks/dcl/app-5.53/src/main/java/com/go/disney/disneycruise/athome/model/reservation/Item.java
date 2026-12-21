package com.go.disney.disneycruise.athome.model.reservation;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class Item implements Serializable {

    @SerializedName("bookActivities")
    private ActivityBook bookActivities;

    @SerializedName("canViewActivities")
    private boolean canViewActivities;

    @SerializedName("canViewFlight")
    private boolean canViewFlight;

    @SerializedName("canViewHealthCard")
    private boolean canViewHealthCard;

    @SerializedName("canViewInsurance")
    private boolean canViewInsurance;

    @SerializedName("canViewKnowGo")
    private boolean canViewKnowGo;

    @SerializedName("celebrationRequests")
    private CelebrationRequest celebrationRequests;

    @SerializedName("childAmenities")
    private CelebrationRequest childAmenities;

    @SerializedName("closed")
    private boolean closed;

    @SerializedName("confirmationNumber")
    private String confirmationNumber;

    @SerializedName("dietaryRequests")
    private DietaryRequests dietaryRequests;

    @SerializedName("dineSeatingPreference")
    private DineSeatingPreference dineSeatingPreference;

    @SerializedName(AnalyticsConstants.END_DATE_REASON)
    private String endDate;

    @SerializedName("guests")
    private Guest[] guests;

    @SerializedName(AnalyticsConstants.EVENT_ID)
    private String id;

    @SerializedName("invoice")
    private Invoice invoice;

    @SerializedName("stateroom")
    private ItemStateroom itemStateroom;

    @SerializedName("links")
    private Link links;

    @SerializedName("magicBand")
    private MagicBand magicBand;

    @SerializedName("myOnlineCheckin")
    private MyOnlineCheckIn myOnlineCheckin;

    @SerializedName("onlineCheckin")
    private OnlineCheckIn onlineCheckin;

    @SerializedName("portArrival")
    private Content portArrivalModel;

    @SerializedName("prepaidGratuities")
    private PrepaidGratuities prepaidGratuities;

    @SerializedName("prohibitedItems")
    private ProhibitedItemsContent prohibitedItemsModel;

    @SerializedName("reservationType")
    private String reservationType;

    @SerializedName("sailingAsset")
    private ResAsset sailingAsset;

    @SerializedName("sailingId")
    private String sailingId;

    @SerializedName("specialRequestsOrServices")
    private SpecialRequestsOrServices specialRequestOrServices;

    @SerializedName(AnalyticsConstants.START_DATE_REASON)
    private String startDate;
    private int stateRoomItems;
    private int stateRoomPosition;

    @SerializedName("status")
    private String status;
    private int voyageHeaderItems;
    private int voyageHeaderPosition;

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setBookActivities(ActivityBook bookActivities) {
        this.bookActivities = bookActivities;
    }

    public ActivityBook getBookActivities() {
        return this.bookActivities;
    }

    public void setCanViewFlight(boolean canViewFlight) {
        this.canViewFlight = canViewFlight;
    }

    public boolean isCanViewFlight() {
        return this.canViewFlight;
    }

    public void setCanViewActivities(boolean canViewActivities) {
        this.canViewActivities = canViewActivities;
    }

    public boolean isCanViewActivities() {
        return this.canViewActivities;
    }

    public boolean isCanViewHealthCard() {
        return this.canViewHealthCard;
    }

    public void setCanViewKnowGo(boolean canViewKnowGo) {
        this.canViewKnowGo = canViewKnowGo;
    }

    public boolean isCanViewKnowGo() {
        return this.canViewKnowGo;
    }

    public void setCelebrationRequests(CelebrationRequest celebrationRequests) {
        this.celebrationRequests = celebrationRequests;
    }

    public CelebrationRequest getCelebrationRequests() {
        return this.celebrationRequests;
    }

    public void setChildAmenities(CelebrationRequest childAmenities) {
        this.childAmenities = childAmenities;
    }

    public CelebrationRequest getChildAmenities() {
        return this.childAmenities;
    }

    public void setClosed(boolean closed) {
        this.closed = closed;
    }

    public boolean isClosed() {
        return this.closed;
    }

    public void setConfirmationNumber(String confirmationNumber) {
        this.confirmationNumber = confirmationNumber;
    }

    public String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    public void setDietaryRequests(DietaryRequests dietaryRequests) {
        this.dietaryRequests = dietaryRequests;
    }

    public DietaryRequests getDietaryRequests() {
        return this.dietaryRequests;
    }

    public void setDineSeatingPreference(DineSeatingPreference dineSeatingPreference) {
        this.dineSeatingPreference = dineSeatingPreference;
    }

    public PrepaidGratuities getPrepaidGratuities() {
        return this.prepaidGratuities;
    }

    public void setPrepaidGratuities(PrepaidGratuities prepaidGratuities) {
        this.prepaidGratuities = prepaidGratuities;
    }

    public DineSeatingPreference getDineSeatingPreference() {
        return this.dineSeatingPreference;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getEndDate() {
        return this.endDate;
    }

    public void setGuests(Guest[] guests) {
        this.guests = guests;
    }

    public Guest[] getGuests() {
        return this.guests;
    }

    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }

    public Invoice getInvoice() {
        return this.invoice;
    }

    public void setLinks(Link links) {
        this.links = links;
    }

    public Link getLinks() {
        Link link = this.links;
        return link != null ? link : new Link();
    }

    public void setOnlineCheckin(OnlineCheckIn onlineCheckin) {
        this.onlineCheckin = onlineCheckin;
    }

    public OnlineCheckIn getOnlineCheckin() {
        return this.onlineCheckin;
    }

    public void setReservationType(String reservationType) {
        this.reservationType = reservationType;
    }

    public String getReservationType() {
        return this.reservationType;
    }

    public void setSailingAsset(ResAsset sailingAsset) {
        this.sailingAsset = sailingAsset;
    }

    public ResAsset getSailingAsset() {
        return this.sailingAsset;
    }

    public void setSailingId(String sailingId) {
        this.sailingId = sailingId;
    }

    public String getSailingId() {
        return this.sailingId;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getStartDate() {
        return this.startDate;
    }

    public void setItemStateroom(ItemStateroom itemStateroom) {
        this.itemStateroom = itemStateroom;
    }

    public ItemStateroom getItemStateroom() {
        ItemStateroom itemStateroom = this.itemStateroom;
        return itemStateroom != null ? itemStateroom : new ItemStateroom();
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return this.status;
    }

    public void setVoyageHeaderItems(int headerItems) {
        this.voyageHeaderItems = headerItems;
    }

    public int getVoyageHeaderItems() {
        return this.voyageHeaderItems;
    }

    public void setVoyageHeaderPosition(int headerPosition) {
        this.voyageHeaderPosition = headerPosition;
    }

    public int getVoyageHeaderPosition() {
        return this.voyageHeaderPosition;
    }

    public void setStateRoomItems(int stateroomItems) {
        this.stateRoomItems = stateroomItems;
    }

    public int getStateRoomItems() {
        return this.stateRoomItems;
    }

    public void setStateRoomPosition(int stateroomPosition) {
        this.stateRoomPosition = stateroomPosition;
    }

    public int getStateRoomPosition() {
        return this.stateRoomPosition;
    }

    public void voyageHeaderValues(int headerItems, int headerPosition, int stateroomItems) {
        this.voyageHeaderItems = headerItems;
        this.voyageHeaderPosition = headerPosition;
        this.stateRoomItems = stateroomItems;
    }

    public void stateRoomValues(int stateroomItems, int stateroomPosition) {
        this.stateRoomItems = stateroomItems;
        this.stateRoomPosition = stateroomPosition;
    }

    public MagicBand getMagicBand() {
        return this.magicBand;
    }

    public void setMagicBand(MagicBand magicBand) {
        this.magicBand = magicBand;
    }

    public boolean isCanViewInsurance() {
        return this.canViewInsurance;
    }

    public void setCanViewInsurance(boolean canViewInsurance) {
        this.canViewInsurance = canViewInsurance;
    }

    public SpecialRequestsOrServices getSpecialRequestOrServices() {
        return this.specialRequestOrServices;
    }

    public void setSpecialRequestOrServices(SpecialRequestsOrServices specialRequestOrServices) {
        this.specialRequestOrServices = specialRequestOrServices;
    }

    public ProhibitedItemsContent getProhibitedItemsModel() {
        return this.prohibitedItemsModel;
    }

    public void setProhibitedItemsModel(ProhibitedItemsContent prohibitedItemsModel) {
        this.prohibitedItemsModel = prohibitedItemsModel;
    }

    public MyOnlineCheckIn getMyOnlineCheckIn() {
        return this.myOnlineCheckin;
    }

    public void setMyOnlineCheckIn(MyOnlineCheckIn myOnlineCheckIn) {
        this.myOnlineCheckin = myOnlineCheckIn;
    }

    public void setProhibitedItemsModel(MyOnlineCheckIn myOnlineCheckin) {
        this.myOnlineCheckin = myOnlineCheckin;
    }

    public Content getPortArrivalModel() {
        return this.portArrivalModel;
    }

    public void setPortArrivalModel(Content portArrivalModel) {
        this.portArrivalModel = portArrivalModel;
    }
}
