package com.disney.wdpro.eservices_ui.olci.ui.adapters.model;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AdditionalInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionResponse;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PetPolicyInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CommonContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.Header;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.InformationSection;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PetPolicySection;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ReservationAddressSection;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortCommunicationSection;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortPinSection;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.SettlementDetailSection;
import javax.inject.Inject;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001Bç\u0001\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0010\u001a\u00020\t\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0015\u001a\u00020\t\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u001b\u001a\u00020\t\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\u0006\u0010\u001e\u001a\u00020\t\u0012\u0006\u0010\u001f\u001a\u00020\t\u0012\b\u0010 \u001a\u0004\u0018\u00010!¢\u0006\u0004\b\"\u0010#J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010@\u001a\u00020AH\u0016J\b\u0010B\u001a\u00020CH\u0016R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010%\"\u0004\b'\u0010(R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010%R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010%R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010-R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u00100\u001a\u0004\u0018\u0001018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0016\u00104\u001a\u0004\u0018\u0001058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0016\u00108\u001a\u0004\u0018\u0001098VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0016\u0010<\u001a\u0004\u0018\u00010=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006D"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/RequiredViewModel;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/OlciViewModel;", "arrivalDate", "", "arrivalTime", "arrivalTimeLabel", "defaultArrivalTime", "defaultArrivalTimeLabel", "hasPreselectedArrivalTime", "", "pinsCount", "", "pinsToSetCount", "pinsEstablished", "emailNotification", "mobileNotification", "editionEnabled", "notificationsTermsConditions", "", "notificationsTitle", "notificationsDescription", "magicBandsOptedOut", "serviceYouWayOptedIn", "additionalInfoConditions", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AdditionalInfo;", "olciStaticContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticContent;", "pinsNotSet", "sessionDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionResponse;", "showDpayView", "hasDpayCard", "petInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetPolicyInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIIZLjava/lang/String;Ljava/lang/String;ZLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZLjava/lang/Boolean;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AdditionalInfo;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticContent;ZLcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionResponse;ZZLcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetPolicyInfo;)V", "getArrivalDate", "()Ljava/lang/String;", "getArrivalTime", "setArrivalTime", "(Ljava/lang/String;)V", "getArrivalTimeLabel", "getDefaultArrivalTime", "getDefaultArrivalTimeLabel", "getNotificationsTermsConditions", "()Ljava/lang/CharSequence;", "getNotificationsTitle", "getNotificationsDescription", "header", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Header;", "getHeader", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Header;", "resortCommunicationSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortCommunicationSection;", "getResortCommunicationSection", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortCommunicationSection;", "commonContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CommonContent;", "getCommonContent", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CommonContent;", "informationSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/InformationSection;", "getInformationSection", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/InformationSection;", "getResortPinSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortPinSection;", "getReservationAddressSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationAddressSection;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class RequiredViewModel extends OlciViewModel {
    public static final int $stable = 8;

    @Nullable
    private final String arrivalDate;

    @Nullable
    private String arrivalTime;

    @Nullable
    private final String arrivalTimeLabel;

    @Nullable
    private final String defaultArrivalTime;

    @Nullable
    private final String defaultArrivalTimeLabel;
    private final boolean hasPreselectedArrivalTime;

    @Nullable
    private final CharSequence notificationsDescription;

    @Nullable
    private final CharSequence notificationsTermsConditions;

    @Nullable
    private final CharSequence notificationsTitle;

    @Nullable
    private final CheckInStaticContent olciStaticContent;

    /* JADX WARN: Multi-variable type inference failed */
    @Inject
    public RequiredViewModel(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, boolean z, int i, int i2, boolean z2, @Nullable String str6, @Nullable String str7, boolean z3, @Nullable CharSequence charSequence, @Nullable CharSequence charSequence2, @Nullable CharSequence charSequence3, boolean z4, @Nullable Boolean bool, @Nullable AdditionalInfo additionalInfo, @Nullable CheckInStaticContent checkInStaticContent, boolean z5, @Nullable PaymentSessionResponse paymentSessionResponse, boolean z6, boolean z7, @Nullable PetPolicyInfo petPolicyInfo) {
        ResortPinSection resortPinSection;
        PetPolicySection petPolicySection;
        SettlementDetailSection settlementDetailSection;
        super(str6, str7, z3, z4, bool, additionalInfo, (checkInStaticContent == null || (settlementDetailSection = checkInStaticContent.getSettlementDetailSection()) == null) ? new SettlementDetailSection(null, null, null, null, null, null, null, null, null, 511, null) : settlementDetailSection, (checkInStaticContent == null || (petPolicySection = checkInStaticContent.getPetPolicySection()) == null) ? new PetPolicySection(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0) : petPolicySection, i, i2, z2, z5, (checkInStaticContent == null || (resortPinSection = checkInStaticContent.getResortPinSection()) == null) ? new ResortPinSection(null, null, null, null, null, null, 63, null) : resortPinSection, paymentSessionResponse, z6, z7, petPolicyInfo);
        this.arrivalDate = str;
        this.arrivalTime = str2;
        this.arrivalTimeLabel = str3;
        this.defaultArrivalTime = str4;
        this.defaultArrivalTimeLabel = str5;
        this.hasPreselectedArrivalTime = z;
        this.notificationsTermsConditions = charSequence;
        this.notificationsTitle = charSequence2;
        this.notificationsDescription = charSequence3;
        this.olciStaticContent = checkInStaticContent;
    }

    @Nullable
    public String getArrivalDate() {
        return this.arrivalDate;
    }

    @Nullable
    public String getArrivalTime() {
        return this.arrivalTime;
    }

    @Nullable
    public String getArrivalTimeLabel() {
        return this.arrivalTimeLabel;
    }

    @Nullable
    public CommonContent getCommonContent() {
        CommonContent commonContent;
        CheckInStaticContent checkInStaticContent = this.olciStaticContent;
        return (checkInStaticContent == null || (commonContent = checkInStaticContent.getCommonContent()) == null) ? new CommonContent(null, null, null, null, 15, null) : commonContent;
    }

    @Nullable
    public String getDefaultArrivalTime() {
        return this.defaultArrivalTime;
    }

    @Nullable
    public String getDefaultArrivalTimeLabel() {
        return this.defaultArrivalTimeLabel;
    }

    @Nullable
    public Header getHeader() {
        Header header;
        CheckInStaticContent checkInStaticContent = this.olciStaticContent;
        return (checkInStaticContent == null || (header = checkInStaticContent.getHeader()) == null) ? new Header(null, null, null, null, 15, null) : header;
    }

    @Nullable
    public InformationSection getInformationSection() {
        InformationSection informationSection;
        CheckInStaticContent checkInStaticContent = this.olciStaticContent;
        return (checkInStaticContent == null || (informationSection = checkInStaticContent.getInformationSection()) == null) ? new InformationSection(null, null, null, null, 15, null) : informationSection;
    }

    @Nullable
    public CharSequence getNotificationsDescription() {
        return this.notificationsDescription;
    }

    @Nullable
    public CharSequence getNotificationsTermsConditions() {
        return this.notificationsTermsConditions;
    }

    @Nullable
    public CharSequence getNotificationsTitle() {
        return this.notificationsTitle;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.model.OlciViewModel
    @NotNull
    public ReservationAddressSection getReservationAddressSection() {
        ReservationAddressSection reservationAddressSection;
        CheckInStaticContent checkInStaticContent = this.olciStaticContent;
        return (checkInStaticContent == null || (reservationAddressSection = checkInStaticContent.getReservationAddressSection()) == null) ? new ReservationAddressSection(null, null, null, 7, null) : reservationAddressSection;
    }

    @Nullable
    public ResortCommunicationSection getResortCommunicationSection() {
        ResortCommunicationSection resortCommunicationSection;
        CheckInStaticContent checkInStaticContent = this.olciStaticContent;
        return (checkInStaticContent == null || (resortCommunicationSection = checkInStaticContent.getResortCommunicationSection()) == null) ? new ResortCommunicationSection(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null) : resortCommunicationSection;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.model.OlciViewModel
    @NotNull
    public ResortPinSection getResortPinSection() {
        ResortPinSection resortPinSection;
        CheckInStaticContent checkInStaticContent = this.olciStaticContent;
        return (checkInStaticContent == null || (resortPinSection = checkInStaticContent.getResortPinSection()) == null) ? new ResortPinSection(null, null, null, null, null, null, 63, null) : resortPinSection;
    }

    /* JADX INFO: renamed from: hasPreselectedArrivalTime, reason: from getter */
    public boolean getHasPreselectedArrivalTime() {
        return this.hasPreselectedArrivalTime;
    }

    public void setArrivalTime(@Nullable String str) {
        this.arrivalTime = str;
    }
}
