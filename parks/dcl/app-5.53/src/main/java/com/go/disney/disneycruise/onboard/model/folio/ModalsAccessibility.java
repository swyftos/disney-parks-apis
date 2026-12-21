package com.go.disney.disneycruise.onboard.model.folio;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.ContentAlert;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModalsAccessibility.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/folio/ModalsAccessibility;", "", "errorPin", "Lcom/go/disney/disneycruise/common/model/ContentAlert;", "guestService", "makeAppointment", "<init>", "(Lcom/go/disney/disneycruise/common/model/ContentAlert;Lcom/go/disney/disneycruise/common/model/ContentAlert;Lcom/go/disney/disneycruise/common/model/ContentAlert;)V", "getErrorPin", "()Lcom/go/disney/disneycruise/common/model/ContentAlert;", "setErrorPin", "(Lcom/go/disney/disneycruise/common/model/ContentAlert;)V", "getGuestService", "setGuestService", "getMakeAppointment", "setMakeAppointment", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ModalsAccessibility {
    private ContentAlert errorPin;
    private ContentAlert guestService;
    private ContentAlert makeAppointment;

    public ModalsAccessibility() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ModalsAccessibility copy$default(ModalsAccessibility modalsAccessibility, ContentAlert contentAlert, ContentAlert contentAlert2, ContentAlert contentAlert3, int i, Object obj) {
        if ((i & 1) != 0) {
            contentAlert = modalsAccessibility.errorPin;
        }
        if ((i & 2) != 0) {
            contentAlert2 = modalsAccessibility.guestService;
        }
        if ((i & 4) != 0) {
            contentAlert3 = modalsAccessibility.makeAppointment;
        }
        return modalsAccessibility.copy(contentAlert, contentAlert2, contentAlert3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ContentAlert getErrorPin() {
        return this.errorPin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContentAlert getGuestService() {
        return this.guestService;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ContentAlert getMakeAppointment() {
        return this.makeAppointment;
    }

    public final ModalsAccessibility copy(ContentAlert errorPin, ContentAlert guestService, ContentAlert makeAppointment) {
        return new ModalsAccessibility(errorPin, guestService, makeAppointment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModalsAccessibility)) {
            return false;
        }
        ModalsAccessibility modalsAccessibility = (ModalsAccessibility) other;
        return Intrinsics.areEqual(this.errorPin, modalsAccessibility.errorPin) && Intrinsics.areEqual(this.guestService, modalsAccessibility.guestService) && Intrinsics.areEqual(this.makeAppointment, modalsAccessibility.makeAppointment);
    }

    public int hashCode() {
        ContentAlert contentAlert = this.errorPin;
        int iHashCode = (contentAlert == null ? 0 : contentAlert.hashCode()) * 31;
        ContentAlert contentAlert2 = this.guestService;
        int iHashCode2 = (iHashCode + (contentAlert2 == null ? 0 : contentAlert2.hashCode())) * 31;
        ContentAlert contentAlert3 = this.makeAppointment;
        return iHashCode2 + (contentAlert3 != null ? contentAlert3.hashCode() : 0);
    }

    public String toString() {
        return "ModalsAccessibility(errorPin=" + this.errorPin + ", guestService=" + this.guestService + ", makeAppointment=" + this.makeAppointment + ")";
    }

    public ModalsAccessibility(ContentAlert contentAlert, ContentAlert contentAlert2, ContentAlert contentAlert3) {
        this.errorPin = contentAlert;
        this.guestService = contentAlert2;
        this.makeAppointment = contentAlert3;
    }

    public /* synthetic */ ModalsAccessibility(ContentAlert contentAlert, ContentAlert contentAlert2, ContentAlert contentAlert3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : contentAlert, (i & 2) != 0 ? null : contentAlert2, (i & 4) != 0 ? null : contentAlert3);
    }

    public final ContentAlert getErrorPin() {
        return this.errorPin;
    }

    public final void setErrorPin(ContentAlert contentAlert) {
        this.errorPin = contentAlert;
    }

    public final ContentAlert getGuestService() {
        return this.guestService;
    }

    public final void setGuestService(ContentAlert contentAlert) {
        this.guestService = contentAlert;
    }

    public final ContentAlert getMakeAppointment() {
        return this.makeAppointment;
    }

    public final void setMakeAppointment(ContentAlert contentAlert) {
        this.makeAppointment = contentAlert;
    }
}
