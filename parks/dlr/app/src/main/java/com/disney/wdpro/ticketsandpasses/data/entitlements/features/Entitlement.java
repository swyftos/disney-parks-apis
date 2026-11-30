package com.disney.wdpro.ticketsandpasses.data.entitlements.features;

import android.os.Parcelable;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Component;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ParkReservation;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ProductInstance;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.Category;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public interface Entitlement extends Parcelable, Serializable {

    public enum Type {
        ANNUAL_PASS,
        TICKET,
        DATED_THEME_TICKET,
        THEATRE_TICKET,
        TICKET_ORDER,
        WDW_ENTITLEMENT,
        MAIN_ENTRANCE_PASS
    }

    String getAlternateIdentifierSku();

    Category getCategory();

    List<Component> getComponents();

    String getDetailedName();

    List<ProductInstance.DiscountGroup> getDiscountGroups();

    List<String> getEntitlementAddOns();

    String getEntitlementDaysClassification();

    String getEntitlementId();

    String getEntitlementName();

    String getGuestId();

    String getOwnerId();

    List<ParkReservation> getParkReservations();

    String getProductInstanceId();

    String getProductTypeId();

    String getSku();

    String getStatus();

    Type getType();

    int getUseCount();

    boolean isAddToDeviceHidden();

    boolean isBundle();

    boolean isCertificate();

    boolean isDeletable();

    boolean isGrayOutBarcode();

    boolean isHideReassignTicket();

    boolean isModifiable();

    boolean isParkHopper();

    boolean isReservationNotRequired();

    boolean isReservationPending();

    boolean isReservationRequired();

    boolean isShared();

    boolean isTicketUsageHidden();

    boolean isTransferable();

    boolean isValidDatesHidden();
}
