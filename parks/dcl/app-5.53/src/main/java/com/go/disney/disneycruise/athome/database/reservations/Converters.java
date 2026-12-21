package com.go.disney.disneycruise.athome.database.reservations;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.database.reservations.entities.SpecialRequestDescriptionEntity;
import com.go.disney.disneycruise.athome.model.reservation.ActivityBook;
import com.go.disney.disneycruise.athome.model.reservation.AvatarMedia;
import com.go.disney.disneycruise.athome.model.reservation.Balance;
import com.go.disney.disneycruise.athome.model.reservation.CelebrationRequest;
import com.go.disney.disneycruise.athome.model.reservation.Cost;
import com.go.disney.disneycruise.athome.model.reservation.CruiseHotel;
import com.go.disney.disneycruise.athome.model.reservation.DietaryRequests;
import com.go.disney.disneycruise.athome.model.reservation.DineSeatingPreference;
import com.go.disney.disneycruise.athome.model.reservation.Guest;
import com.go.disney.disneycruise.athome.model.reservation.Insurance;
import com.go.disney.disneycruise.athome.model.reservation.InvoiceStateRoom;
import com.go.disney.disneycruise.athome.model.reservation.Media;
import com.go.disney.disneycruise.athome.model.reservation.Name;
import com.go.disney.disneycruise.athome.model.reservation.OnlineCheckIn;
import com.go.disney.disneycruise.athome.model.reservation.PrepaidGratuities;
import com.go.disney.disneycruise.athome.model.reservation.Product;
import com.go.disney.disneycruise.athome.model.reservation.ResMap;
import com.go.disney.disneycruise.athome.model.reservation.ResShip;
import com.go.disney.disneycruise.athome.model.reservation.ReservationListEmptyCard;
import com.go.disney.disneycruise.athome.model.reservation.ReservationListTitle;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Converters.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0014\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007J\u0014\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0007J\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0007J\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u001fH\u0007J\u0014\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010!\u001a\u0004\u0018\u00010\u00052\b\u0010\"\u001a\u0004\u0018\u00010#H\u0007J\u0014\u0010$\u001a\u0004\u0018\u00010#2\b\u0010%\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010&\u001a\u0004\u0018\u00010\u00052\b\u0010'\u001a\u0004\u0018\u00010(H\u0007J\u0014\u0010)\u001a\u0004\u0018\u00010(2\b\u0010*\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010+\u001a\u0004\u0018\u00010\u00052\b\u0010,\u001a\u0004\u0018\u00010-H\u0007J\u0014\u0010.\u001a\u0004\u0018\u00010-2\b\u0010,\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010/\u001a\u0004\u0018\u00010\u00052\b\u00100\u001a\u0004\u0018\u000101H\u0007J\u0014\u00102\u001a\u0004\u0018\u0001012\b\u00103\u001a\u0004\u0018\u00010\u0005H\u0007J\u001a\u00104\u001a\u0004\u0018\u00010\u00052\u000e\u00105\u001a\n\u0012\u0004\u0012\u000207\u0018\u000106H\u0007J\u001a\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u0001062\b\u00109\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010:\u001a\u0004\u0018\u00010\u00052\b\u0010;\u001a\u0004\u0018\u00010<H\u0007J\u0014\u0010=\u001a\u0004\u0018\u00010<2\b\u0010>\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010?\u001a\u0004\u0018\u00010\u00052\b\u0010@\u001a\u0004\u0018\u00010AH\u0007J\u0014\u0010B\u001a\u0004\u0018\u00010A2\b\u0010C\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010D\u001a\u0004\u0018\u00010\u00052\b\u0010E\u001a\u0004\u0018\u00010FH\u0007J\u0014\u0010G\u001a\u0004\u0018\u00010F2\b\u0010H\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010I\u001a\u0004\u0018\u00010\u00052\b\u0010J\u001a\u0004\u0018\u00010KH\u0007J\u0014\u0010L\u001a\u0004\u0018\u00010K2\b\u0010M\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010N\u001a\u0004\u0018\u00010\u00052\b\u0010O\u001a\u0004\u0018\u00010PH\u0007J\u0014\u0010Q\u001a\u0004\u0018\u00010P2\b\u0010R\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010S\u001a\u0004\u0018\u00010\u00052\b\u0010T\u001a\u0004\u0018\u00010UH\u0007J\u0014\u0010V\u001a\u0004\u0018\u00010U2\b\u0010W\u001a\u0004\u0018\u00010\u0005H\u0007J\u001a\u0010X\u001a\u0004\u0018\u00010\u00052\u000e\u0010Y\u001a\n\u0012\u0004\u0012\u00020Z\u0018\u000106H\u0007J\u001a\u0010[\u001a\n\u0012\u0004\u0012\u00020Z\u0018\u0001062\b\u0010\\\u001a\u0004\u0018\u00010\u0005H\u0007J \u0010]\u001a\u0004\u0018\u00010\u00052\u0014\u0010^\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020`\u0018\u00010_H\u0007J \u0010a\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020`\u0018\u00010_2\b\u0010^\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010b\u001a\u0004\u0018\u00010\u00052\b\u0010c\u001a\u0004\u0018\u00010`H\u0007J\u0014\u0010d\u001a\u0004\u0018\u00010`2\b\u0010c\u001a\u0004\u0018\u00010\u0005H\u0007J\u001a\u0010e\u001a\n\u0012\u0004\u0012\u00020f\u0018\u0001062\b\u0010g\u001a\u0004\u0018\u00010\u0005H\u0007J\u001a\u0010h\u001a\u0004\u0018\u00010\u00052\u000e\u0010i\u001a\n\u0012\u0004\u0012\u00020f\u0018\u000106H\u0007J\u0014\u0010j\u001a\u0004\u0018\u00010\u00052\b\u0010k\u001a\u0004\u0018\u00010lH\u0007J\u0014\u0010m\u001a\u0004\u0018\u00010l2\b\u0010n\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010o\u001a\u0004\u0018\u00010\u00052\b\u0010p\u001a\u0004\u0018\u00010qH\u0007J\u0014\u0010r\u001a\u0004\u0018\u00010q2\b\u0010s\u001a\u0004\u0018\u00010\u0005H\u0007¨\u0006t"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/Converters;", "", "<init>", "()V", "fromMedia", "", OnBoardMetricsAnalyticsConstants.MEDIA, "Lcom/go/disney/disneycruise/athome/model/reservation/Media;", "stringToMedia", "mediaString", "fromAvatarMedia", "avatarMedia", "Lcom/go/disney/disneycruise/athome/model/reservation/AvatarMedia;", "stringToAvatarMedia", "avatarMediaString", "fromCost", "cost", "Lcom/go/disney/disneycruise/athome/model/reservation/Cost;", "stringToCost", "costString", "fromProduct", "product", "Lcom/go/disney/disneycruise/athome/model/reservation/Product;", "stringToProduct", "productString", "fromResShip", "resShip", "Lcom/go/disney/disneycruise/athome/model/reservation/ResShip;", "stringToResShip", "resShipString", "fromCelebrationRequest", "Lcom/go/disney/disneycruise/athome/model/reservation/CelebrationRequest;", "stringToCelebrationRequest", "fromDietaryRequests", "dietaryRequests", "Lcom/go/disney/disneycruise/athome/model/reservation/DietaryRequests;", "stringToDietaryRequests", "dietaryRequestsString", "fromDineSeatingPreference", "dineSeatingPreference", "Lcom/go/disney/disneycruise/athome/model/reservation/DineSeatingPreference;", "stringToDineSeatingPreference", "dineSeatingPreferenceString", "fromPrepaidGratuities", "prepaidGratuities", "Lcom/go/disney/disneycruise/athome/model/reservation/PrepaidGratuities;", "stringToPrepaidGratuities", "fromResMap", "resMap", "Lcom/go/disney/disneycruise/athome/model/reservation/ResMap;", "stringToResMap", "resMapString", "fromCruiseHotelList", "cruiseHotels", "", "Lcom/go/disney/disneycruise/athome/model/reservation/CruiseHotel;", "stringToCruiseHotelList", "cruiseHotelListString", "fromActivityBook", "activityBook", "Lcom/go/disney/disneycruise/athome/model/reservation/ActivityBook;", "stringToActivityBook", "activityBookString", "fromInsurance", "insurance", "Lcom/go/disney/disneycruise/athome/model/reservation/Insurance;", "stringToInsurance", "insuranceString", "fromBalance", AnalyticsConstants.BALANCE, "Lcom/go/disney/disneycruise/athome/model/reservation/Balance;", "stringToBalance", "balanceString", "fromInvoiceStateRoom", "invoiceStateRoom", "Lcom/go/disney/disneycruise/athome/model/reservation/InvoiceStateRoom;", "stringToInvoiceStateRoom", "invoiceStateRoomString", "fromOnlineCheckIn", "onlineCheckIn", "Lcom/go/disney/disneycruise/athome/model/reservation/OnlineCheckIn;", "stringToOnlineCheckIn", "onlineCheckInString", "fromName", AppMeasurementSdk.ConditionalUserProperty.NAME, "Lcom/go/disney/disneycruise/athome/model/reservation/Name;", "stringToName", "nameString", "fromGuestList", "guests", "Lcom/go/disney/disneycruise/athome/model/reservation/Guest;", "stringToGuestList", "guestString", "fromAssemblyButtonMap", "buttons", "", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "stringToAssemblyButtonMap", "fromAssemblyButton", "button", "stringToAssemblyButton", "stringToSpecialRequestEntity", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/SpecialRequestDescriptionEntity;", "specialRequestString", "fromSpecialRequest", "list", "fromReservationListTitle", "reservationListTitle", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListTitle;", "stringToReservationListTitle", "reservationListTitleString", "fromReservationListEmptyCard", "reservationListEmptyCard", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListEmptyCard;", "stringToReservationListEmptyCard", "reservationListEmptyCardString", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
@SourceDebugExtension({"SMAP\nConverters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Converters.kt\ncom/go/disney/disneycruise/athome/database/reservations/Converters\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,224:1\n1#2:225\n*E\n"})
public final class Converters {
    public static final int $stable = 0;

    public final String fromMedia(Media media) {
        if (media != null) {
            return GsonInstrumentation.toJson(new Gson(), media);
        }
        return null;
    }

    public final Media stringToMedia(String mediaString) {
        if (mediaString != null) {
            return (Media) GsonInstrumentation.fromJson(new Gson(), mediaString, Media.class);
        }
        return null;
    }

    public final String fromAvatarMedia(AvatarMedia avatarMedia) {
        if (avatarMedia != null) {
            return GsonInstrumentation.toJson(new Gson(), avatarMedia);
        }
        return null;
    }

    public final AvatarMedia stringToAvatarMedia(String avatarMediaString) {
        if (avatarMediaString != null) {
            return (AvatarMedia) GsonInstrumentation.fromJson(new Gson(), avatarMediaString, AvatarMedia.class);
        }
        return null;
    }

    public final String fromCost(Cost cost) {
        if (cost != null) {
            return GsonInstrumentation.toJson(new Gson(), cost);
        }
        return null;
    }

    public final Cost stringToCost(String costString) {
        if (costString != null) {
            return (Cost) GsonInstrumentation.fromJson(new Gson(), costString, Cost.class);
        }
        return null;
    }

    public final String fromProduct(Product product) {
        if (product != null) {
            return GsonInstrumentation.toJson(new Gson(), product);
        }
        return null;
    }

    public final Product stringToProduct(String productString) {
        if (productString != null) {
            return (Product) GsonInstrumentation.fromJson(new Gson(), productString, Product.class);
        }
        return null;
    }

    public final String fromResShip(ResShip resShip) {
        if (resShip != null) {
            return GsonInstrumentation.toJson(new Gson(), resShip);
        }
        return null;
    }

    public final ResShip stringToResShip(String resShipString) {
        if (resShipString != null) {
            return (ResShip) GsonInstrumentation.fromJson(new Gson(), resShipString, ResShip.class);
        }
        return null;
    }

    public final String fromCelebrationRequest(CelebrationRequest resShip) {
        if (resShip != null) {
            return GsonInstrumentation.toJson(new Gson(), resShip);
        }
        return null;
    }

    public final CelebrationRequest stringToCelebrationRequest(String resShipString) {
        if (resShipString != null) {
            return (CelebrationRequest) GsonInstrumentation.fromJson(new Gson(), resShipString, CelebrationRequest.class);
        }
        return null;
    }

    public final String fromDietaryRequests(DietaryRequests dietaryRequests) {
        if (dietaryRequests != null) {
            return GsonInstrumentation.toJson(new Gson(), dietaryRequests);
        }
        return null;
    }

    public final DietaryRequests stringToDietaryRequests(String dietaryRequestsString) {
        if (dietaryRequestsString != null) {
            return (DietaryRequests) GsonInstrumentation.fromJson(new Gson(), dietaryRequestsString, DietaryRequests.class);
        }
        return null;
    }

    public final String fromDineSeatingPreference(DineSeatingPreference dineSeatingPreference) {
        if (dineSeatingPreference != null) {
            return GsonInstrumentation.toJson(new Gson(), dineSeatingPreference);
        }
        return null;
    }

    public final DineSeatingPreference stringToDineSeatingPreference(String dineSeatingPreferenceString) {
        if (dineSeatingPreferenceString != null) {
            return (DineSeatingPreference) GsonInstrumentation.fromJson(new Gson(), dineSeatingPreferenceString, DineSeatingPreference.class);
        }
        return null;
    }

    public final String fromPrepaidGratuities(PrepaidGratuities prepaidGratuities) {
        if (prepaidGratuities != null) {
            return GsonInstrumentation.toJson(new Gson(), prepaidGratuities);
        }
        return null;
    }

    public final PrepaidGratuities stringToPrepaidGratuities(String prepaidGratuities) {
        if (prepaidGratuities != null) {
            return (PrepaidGratuities) GsonInstrumentation.fromJson(new Gson(), prepaidGratuities, PrepaidGratuities.class);
        }
        return null;
    }

    public final String fromResMap(ResMap resMap) {
        if (resMap != null) {
            return GsonInstrumentation.toJson(new Gson(), resMap);
        }
        return null;
    }

    public final ResMap stringToResMap(String resMapString) {
        if (resMapString != null) {
            return (ResMap) GsonInstrumentation.fromJson(new Gson(), resMapString, ResMap.class);
        }
        return null;
    }

    public final String fromCruiseHotelList(List<? extends CruiseHotel> cruiseHotels) {
        Type type = new TypeToken<List<? extends CruiseHotel>>() { // from class: com.go.disney.disneycruise.athome.database.reservations.Converters$fromCruiseHotelList$type$1
        }.getType();
        if (cruiseHotels != null) {
            return GsonInstrumentation.toJson(new Gson(), cruiseHotels, type);
        }
        return null;
    }

    public final List<CruiseHotel> stringToCruiseHotelList(String cruiseHotelListString) {
        return (List) GsonInstrumentation.fromJson(new Gson(), cruiseHotelListString, new TypeToken<List<? extends CruiseHotel>>() { // from class: com.go.disney.disneycruise.athome.database.reservations.Converters$stringToCruiseHotelList$type$1
        }.getType());
    }

    public final String fromActivityBook(ActivityBook activityBook) {
        if (activityBook != null) {
            return GsonInstrumentation.toJson(new Gson(), activityBook);
        }
        return null;
    }

    public final ActivityBook stringToActivityBook(String activityBookString) {
        return (ActivityBook) GsonInstrumentation.fromJson(new Gson(), activityBookString, ActivityBook.class);
    }

    public final String fromInsurance(Insurance insurance) {
        if (insurance != null) {
            return GsonInstrumentation.toJson(new Gson(), insurance);
        }
        return null;
    }

    public final Insurance stringToInsurance(String insuranceString) {
        return (Insurance) GsonInstrumentation.fromJson(new Gson(), insuranceString, Insurance.class);
    }

    public final String fromBalance(Balance balance) {
        if (balance != null) {
            return GsonInstrumentation.toJson(new Gson(), balance);
        }
        return null;
    }

    public final Balance stringToBalance(String balanceString) {
        return (Balance) GsonInstrumentation.fromJson(new Gson(), balanceString, Balance.class);
    }

    public final String fromInvoiceStateRoom(InvoiceStateRoom invoiceStateRoom) {
        if (invoiceStateRoom != null) {
            return GsonInstrumentation.toJson(new Gson(), invoiceStateRoom);
        }
        return null;
    }

    public final InvoiceStateRoom stringToInvoiceStateRoom(String invoiceStateRoomString) {
        return (InvoiceStateRoom) GsonInstrumentation.fromJson(new Gson(), invoiceStateRoomString, InvoiceStateRoom.class);
    }

    public final String fromOnlineCheckIn(OnlineCheckIn onlineCheckIn) {
        if (onlineCheckIn != null) {
            return GsonInstrumentation.toJson(new Gson(), onlineCheckIn);
        }
        return null;
    }

    public final OnlineCheckIn stringToOnlineCheckIn(String onlineCheckInString) {
        return (OnlineCheckIn) GsonInstrumentation.fromJson(new Gson(), onlineCheckInString, OnlineCheckIn.class);
    }

    public final String fromName(Name name) {
        if (name != null) {
            return GsonInstrumentation.toJson(new Gson(), name);
        }
        return null;
    }

    public final Name stringToName(String nameString) {
        return (Name) GsonInstrumentation.fromJson(new Gson(), nameString, Name.class);
    }

    public final String fromGuestList(List<? extends Guest> guests) {
        Type type = new TypeToken<List<? extends Guest>>() { // from class: com.go.disney.disneycruise.athome.database.reservations.Converters$fromGuestList$type$1
        }.getType();
        if (guests != null) {
            return GsonInstrumentation.toJson(new Gson(), guests, type);
        }
        return null;
    }

    public final List<Guest> stringToGuestList(String guestString) {
        return (List) GsonInstrumentation.fromJson(new Gson(), guestString, new TypeToken<List<? extends Guest>>() { // from class: com.go.disney.disneycruise.athome.database.reservations.Converters$stringToGuestList$type$1
        }.getType());
    }

    public final String fromAssemblyButtonMap(Map<String, AssemblyButtonModel> buttons) {
        Type type = new TypeToken<Map<String, ? extends AssemblyButtonModel>>() { // from class: com.go.disney.disneycruise.athome.database.reservations.Converters$fromAssemblyButtonMap$type$1
        }.getType();
        if (buttons != null) {
            return GsonInstrumentation.toJson(new Gson(), buttons, type);
        }
        return null;
    }

    public final Map<String, AssemblyButtonModel> stringToAssemblyButtonMap(String buttons) {
        return (Map) GsonInstrumentation.fromJson(new Gson(), buttons, new TypeToken<Map<String, ? extends AssemblyButtonModel>>() { // from class: com.go.disney.disneycruise.athome.database.reservations.Converters$stringToAssemblyButtonMap$type$1
        }.getType());
    }

    public final String fromAssemblyButton(AssemblyButtonModel button) {
        Type type = new TypeToken<AssemblyButtonModel>() { // from class: com.go.disney.disneycruise.athome.database.reservations.Converters$fromAssemblyButton$type$1
        }.getType();
        if (button != null) {
            return GsonInstrumentation.toJson(new Gson(), button, type);
        }
        return null;
    }

    public final AssemblyButtonModel stringToAssemblyButton(String button) {
        return (AssemblyButtonModel) GsonInstrumentation.fromJson(new Gson(), button, new TypeToken<AssemblyButtonModel>() { // from class: com.go.disney.disneycruise.athome.database.reservations.Converters$stringToAssemblyButton$type$1
        }.getType());
    }

    public final List<SpecialRequestDescriptionEntity> stringToSpecialRequestEntity(String specialRequestString) {
        return (List) GsonInstrumentation.fromJson(new Gson(), specialRequestString, new TypeToken<List<? extends SpecialRequestDescriptionEntity>>() { // from class: com.go.disney.disneycruise.athome.database.reservations.Converters$stringToSpecialRequestEntity$type$1
        }.getType());
    }

    public final String fromSpecialRequest(List<SpecialRequestDescriptionEntity> list) {
        Type type = new TypeToken<List<? extends SpecialRequestDescriptionEntity>>() { // from class: com.go.disney.disneycruise.athome.database.reservations.Converters$fromSpecialRequest$type$1
        }.getType();
        if (list != null) {
            return GsonInstrumentation.toJson(new Gson(), list, type);
        }
        return null;
    }

    public final String fromReservationListTitle(ReservationListTitle reservationListTitle) {
        Type type = new TypeToken<ReservationListTitle>() { // from class: com.go.disney.disneycruise.athome.database.reservations.Converters$fromReservationListTitle$type$1
        }.getType();
        if (reservationListTitle != null) {
            return GsonInstrumentation.toJson(new Gson(), reservationListTitle, type);
        }
        return null;
    }

    public final ReservationListTitle stringToReservationListTitle(String reservationListTitleString) {
        Type type = new TypeToken<ReservationListTitle>() { // from class: com.go.disney.disneycruise.athome.database.reservations.Converters$stringToReservationListTitle$type$1
        }.getType();
        if (reservationListTitleString != null) {
            return (ReservationListTitle) GsonInstrumentation.fromJson(new Gson(), reservationListTitleString, type);
        }
        return null;
    }

    public final String fromReservationListEmptyCard(ReservationListEmptyCard reservationListEmptyCard) {
        Type type = new TypeToken<ReservationListEmptyCard>() { // from class: com.go.disney.disneycruise.athome.database.reservations.Converters$fromReservationListEmptyCard$type$1
        }.getType();
        if (reservationListEmptyCard != null) {
            return GsonInstrumentation.toJson(new Gson(), reservationListEmptyCard, type);
        }
        return null;
    }

    public final ReservationListEmptyCard stringToReservationListEmptyCard(String reservationListEmptyCardString) {
        ReservationListEmptyCard reservationListEmptyCard = reservationListEmptyCardString != null ? (ReservationListEmptyCard) GsonInstrumentation.fromJson(new Gson(), reservationListEmptyCardString, new TypeToken<ReservationListEmptyCard>() { // from class: com.go.disney.disneycruise.athome.database.reservations.Converters$stringToReservationListEmptyCard$type$1
        }.getType()) : null;
        System.out.println((Object) ("res: " + reservationListEmptyCard));
        return reservationListEmptyCard;
    }
}
