package com.disney.wdpro.dinecheckin.services.checkin.model;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInRequest;", "Ljava/io/Serializable;", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "partyMix", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/PartyMixSelection;", CheckInServiceConstantsKt.PROPERTY_SELECTIONS, "", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/QuestionnaireSelections;", CheckInServiceConstantsKt.PROPERTY_CONTACT_INFO, "Lcom/disney/wdpro/dinecheckin/services/checkin/model/ContactInfo;", "checkInFlowEntryPoint", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;", "requesterId", "conflictingReservationId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/services/checkin/model/PartyMixSelection;Ljava/util/List;Lcom/disney/wdpro/dinecheckin/services/checkin/model/ContactInfo;Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;Ljava/lang/String;Ljava/lang/String;)V", "getFacilityId", "()Ljava/lang/String;", "getConfirmationNumber", "getPartyMix", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/PartyMixSelection;", "getSelections", "()Ljava/util/List;", "getContactInfo", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/ContactInfo;", "getCheckInFlowEntryPoint", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;", "getRequesterId", "getConflictingReservationId", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SubmitCheckInRequest implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private final CheckInFlowEntryPoint checkInFlowEntryPoint;

    @Nullable
    private final String confirmationNumber;

    @Nullable
    private final String conflictingReservationId;

    @NotNull
    private final ContactInfo contactInfo;

    @NotNull
    private final String facilityId;

    @NotNull
    private final PartyMixSelection partyMix;

    @NotNull
    private final String requesterId;

    @NotNull
    private final List<QuestionnaireSelections> selections;

    public SubmitCheckInRequest(@NotNull String str, @Nullable String str2, @NotNull PartyMixSelection partyMixSelection, @NotNull List<QuestionnaireSelections> list, @NotNull ContactInfo contactInfo, @NotNull CheckInFlowEntryPoint checkInFlowEntryPoint, @NotNull String str3, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
        Intrinsics.checkNotNullParameter(partyMixSelection, "partyMix");
        Intrinsics.checkNotNullParameter(list, CheckInServiceConstantsKt.PROPERTY_SELECTIONS);
        Intrinsics.checkNotNullParameter(contactInfo, CheckInServiceConstantsKt.PROPERTY_CONTACT_INFO);
        Intrinsics.checkNotNullParameter(checkInFlowEntryPoint, "checkInFlowEntryPoint");
        Intrinsics.checkNotNullParameter(str3, "requesterId");
        this.facilityId = str;
        this.confirmationNumber = str2;
        this.partyMix = partyMixSelection;
        this.selections = list;
        this.contactInfo = contactInfo;
        this.checkInFlowEntryPoint = checkInFlowEntryPoint;
        this.requesterId = str3;
        this.conflictingReservationId = str4;
    }

    @NotNull
    public final CheckInFlowEntryPoint getCheckInFlowEntryPoint() {
        return this.checkInFlowEntryPoint;
    }

    @Nullable
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @Nullable
    public final String getConflictingReservationId() {
        return this.conflictingReservationId;
    }

    @NotNull
    public final ContactInfo getContactInfo() {
        return this.contactInfo;
    }

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final PartyMixSelection getPartyMix() {
        return this.partyMix;
    }

    @NotNull
    public final String getRequesterId() {
        return this.requesterId;
    }

    @NotNull
    public final List<QuestionnaireSelections> getSelections() {
        return this.selections;
    }

    public /* synthetic */ SubmitCheckInRequest(String str, String str2, PartyMixSelection partyMixSelection, List list, ContactInfo contactInfo, CheckInFlowEntryPoint checkInFlowEntryPoint, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "" : str2, partyMixSelection, list, contactInfo, (i & 32) != 0 ? CheckInFlowEntryPoint.MOBILE_APP : checkInFlowEntryPoint, str3, (i & 128) != 0 ? null : str4);
    }
}
