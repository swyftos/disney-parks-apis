package com.disney.wdpro.ticket_sales_base_lib.business.checkout.models;

import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNameMap;
import com.google.common.base.p;
import com.google.common.base.y;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import edu.umd.cs.findbugs.annotations.SuppressWarnings;
import java.io.Serializable;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes20.dex */
@SuppressWarnings(justification = "The fields in this class are written using gson.", value = {"UWF_UNWRITTEN_FIELD", "NP_NULL_PARAM_DEREF"})
public final class TicketEntitlementImpl implements TicketEntitlement, Serializable {
    private static final long serialVersionUID = 1;
    private String barcodeId;
    private String guestName;
    private String participantId;
    private TicketNames ticketNames;

    public static class TicketEntitlementDeserializer implements JsonDeserializer<TicketEntitlementImpl> {
        private static final String BARCODE_ID_KEY = "barcodeId";
        private static final String GUEST_KEY = "guest";
        private static final String GUEST_NAME_KEY = "guestName";
        private static final String PARTICIPANT_ID_KEY = "participantId";
        private static final String TICKET_NAMES_KEY = "ticketNames";
        private static final String VISUALID_KEY = "visualId";

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
        /* JADX WARN: Code duplicated, block: B:24:0x0074  */
        /* JADX WARN: Code duplicated, block: B:25:0x007e  */
        /* JADX WARN: Code duplicated, block: B:28:0x0087  */
        /* JADX WARN: Code duplicated, block: B:31:0x009b  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a2  */
        /* JADX WARN: Instruction removed from duplicated block: B:33:0x00a2, please report this as an issue */
        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public TicketEntitlementImpl m71deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            String guestName;
            Guest guest;
            String str;
            String asString;
            String asString2;
            TicketNames ticketNames;
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            if (asJsonObject.has(GUEST_NAME_KEY)) {
                guestName = asJsonObject.get(GUEST_NAME_KEY).getAsString();
            } else {
                guestName = (!asJsonObject.has(GUEST_KEY) || (guest = (Guest) jsonDeserializationContext.deserialize(asJsonObject.get(GUEST_KEY), Guest.class)) == null) ? null : guest.getGuestName();
            }
            if (!y.b(guestName)) {
                guestName = guestName.substring(0, Math.min(guestName.length(), 56));
            }
            String str2 = guestName;
            if (!asJsonObject.has(BARCODE_ID_KEY)) {
                if (asJsonObject.has(VISUALID_KEY)) {
                    asString = asJsonObject.get(VISUALID_KEY).getAsString();
                } else {
                    str = null;
                }
                if (asJsonObject.has(PARTICIPANT_ID_KEY)) {
                    asString2 = asJsonObject.get(PARTICIPANT_ID_KEY).getAsString();
                } else {
                    asString2 = null;
                }
                ticketNames = asJsonObject.has(TICKET_NAMES_KEY) ? (TicketNames) jsonDeserializationContext.deserialize(asJsonObject.getAsJsonObject(TICKET_NAMES_KEY), TicketNames.class) : null;
                if (!y.b(str)) {
                    return new TicketEntitlementImpl(str, str2, asString2, ticketNames);
                }
                throw new JsonParseException("barcodeId = " + str);
            }
            asString = asJsonObject.get(BARCODE_ID_KEY).getAsString();
            str = asString;
            if (asJsonObject.has(PARTICIPANT_ID_KEY)) {
                asString2 = asJsonObject.get(PARTICIPANT_ID_KEY).getAsString();
            } else {
                asString2 = null;
            }
            ticketNames = asJsonObject.has(TICKET_NAMES_KEY) ? (TicketNames) jsonDeserializationContext.deserialize(asJsonObject.getAsJsonObject(TICKET_NAMES_KEY), TicketNames.class) : null;
            if (!y.b(str)) {
                return new TicketEntitlementImpl(str, str2, asString2, ticketNames);
            }
            throw new JsonParseException("barcodeId = " + str);
        }
    }

    public static class TicketNames implements Serializable {
        private static final long serialVersionUID = 1;
        private DisplayNameMap.DisplayName wdproMobileCaption;
        private DisplayNameMap.DisplayName wdproMobileName;
        private DisplayNameMap.DisplayName wdproMobileSubCaption;

        public DisplayNameMap.DisplayName getMobileCaption() {
            return this.wdproMobileCaption;
        }

        public DisplayNameMap.DisplayName getMobileName() {
            return this.wdproMobileName;
        }

        public DisplayNameMap.DisplayName getMobileSubCaption() {
            return this.wdproMobileSubCaption;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TicketEntitlement)) {
            return false;
        }
        TicketEntitlement ticketEntitlement = (TicketEntitlement) obj;
        String str = this.barcodeId;
        if (str != null) {
            return str.equals(ticketEntitlement.getBarcodeId());
        }
        return ticketEntitlement.getBarcodeId() == null;
    }

    @Override // com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketEntitlement
    public String getBarcodeId() {
        return this.barcodeId;
    }

    @Override // com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketEntitlement
    public String getGuestName() {
        return this.guestName;
    }

    @Override // com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketEntitlement
    public String getParticipantId() {
        return this.participantId;
    }

    @Override // com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketEntitlement
    public p<DisplayNameMap.DisplayName> getTicketCaption() {
        TicketNames ticketNames = this.ticketNames;
        return ticketNames != null ? p.b(ticketNames.getMobileCaption()) : p.a();
    }

    @Override // com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketEntitlement
    public p<DisplayNameMap.DisplayName> getTicketName() {
        TicketNames ticketNames = this.ticketNames;
        return ticketNames != null ? p.b(ticketNames.getMobileName()) : p.a();
    }

    @Override // com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketEntitlement
    public p<DisplayNameMap.DisplayName> getTicketSubCaption() {
        TicketNames ticketNames = this.ticketNames;
        return ticketNames != null ? p.b(ticketNames.getMobileSubCaption()) : p.a();
    }

    public int hashCode() {
        String str = this.barcodeId;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    private TicketEntitlementImpl(String str, String str2, String str3, TicketNames ticketNames) {
        this.barcodeId = str;
        this.guestName = str2;
        this.participantId = str3;
        this.ticketNames = ticketNames;
    }
}
