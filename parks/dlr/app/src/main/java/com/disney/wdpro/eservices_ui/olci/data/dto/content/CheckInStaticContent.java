package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b@\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0097\b\u0018\u00002\u00020\u0001B£\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"B\t\b\u0016¢\u0006\u0004\b!\u0010#J\b\u0010`\u001a\u00020aH\u0016J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u0011\u0010p\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fHÆ\u0003JÃ\u0001\u0010q\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fHÆ\u0001J\u0013\u0010r\u001a\u00020a2\b\u0010s\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010t\u001a\u00020uHÖ\u0001J\t\u0010v\u001a\u00020wHÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_¨\u0006x"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticContent;", "", "commonContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CommonContent;", "header", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Header;", "informationSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/InformationSection;", "resortCommunicationSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortCommunicationSection;", "settlementDetailSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/SettlementDetailSection;", "resortPinSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortPinSection;", "setPinSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/SetPinSection;", "roomRequestSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestSection;", "reservationAddressSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationAddressSection;", "petPolicySection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicySection;", "reservationAddressModalSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationAddressModalSection;", "termsAndConditionsSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/TermsAndConditionsSection;", "errorContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorContent;", "checkedInContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckedInContent;", "arrivalTimeRange", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeRange;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CommonContent;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Header;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/InformationSection;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortCommunicationSection;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/SettlementDetailSection;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortPinSection;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/SetPinSection;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestSection;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationAddressSection;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicySection;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationAddressModalSection;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/TermsAndConditionsSection;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorContent;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckedInContent;Ljava/util/List;)V", "()V", "getCommonContent", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CommonContent;", "setCommonContent", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CommonContent;)V", "getHeader", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Header;", "setHeader", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Header;)V", "getInformationSection", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/InformationSection;", "setInformationSection", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/InformationSection;)V", "getResortCommunicationSection", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortCommunicationSection;", "setResortCommunicationSection", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortCommunicationSection;)V", "getSettlementDetailSection", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/SettlementDetailSection;", "setSettlementDetailSection", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/SettlementDetailSection;)V", "getResortPinSection", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortPinSection;", "setResortPinSection", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortPinSection;)V", "getSetPinSection", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/SetPinSection;", "setSetPinSection", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/SetPinSection;)V", "getRoomRequestSection", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestSection;", "setRoomRequestSection", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestSection;)V", "getReservationAddressSection", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationAddressSection;", "setReservationAddressSection", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationAddressSection;)V", "getPetPolicySection", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicySection;", "setPetPolicySection", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicySection;)V", "getReservationAddressModalSection", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationAddressModalSection;", "setReservationAddressModalSection", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationAddressModalSection;)V", "getTermsAndConditionsSection", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/TermsAndConditionsSection;", "setTermsAndConditionsSection", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/TermsAndConditionsSection;)V", "getErrorContent", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorContent;", "setErrorContent", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorContent;)V", "getCheckedInContent", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckedInContent;", "setCheckedInContent", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckedInContent;)V", "getArrivalTimeRange", "()Ljava/util/List;", "setArrivalTimeRange", "(Ljava/util/List;)V", "isNotSuccessfullyMapped", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class CheckInStaticContent {
    public static final int $stable = 8;

    @Nullable
    private List<ArrivalTimeRange> arrivalTimeRange;

    @Nullable
    private CheckedInContent checkedInContent;

    @Nullable
    private CommonContent commonContent;

    @Nullable
    private ErrorContent errorContent;

    @Nullable
    private Header header;

    @Nullable
    private InformationSection informationSection;

    @Nullable
    private PetPolicySection petPolicySection;

    @Nullable
    private ReservationAddressModalSection reservationAddressModalSection;

    @Nullable
    private ReservationAddressSection reservationAddressSection;

    @Nullable
    private ResortCommunicationSection resortCommunicationSection;

    @Nullable
    private ResortPinSection resortPinSection;

    @Nullable
    private RoomRequestSection roomRequestSection;

    @Nullable
    private SetPinSection setPinSection;

    @Nullable
    private SettlementDetailSection settlementDetailSection;

    @Nullable
    private TermsAndConditionsSection termsAndConditionsSection;

    public CheckInStaticContent(@Nullable CommonContent commonContent, @Nullable Header header, @Nullable InformationSection informationSection, @Nullable ResortCommunicationSection resortCommunicationSection, @Nullable SettlementDetailSection settlementDetailSection, @Nullable ResortPinSection resortPinSection, @Nullable SetPinSection setPinSection, @Nullable RoomRequestSection roomRequestSection, @Nullable ReservationAddressSection reservationAddressSection, @Nullable PetPolicySection petPolicySection, @Nullable ReservationAddressModalSection reservationAddressModalSection, @Nullable TermsAndConditionsSection termsAndConditionsSection, @Nullable ErrorContent errorContent, @Nullable CheckedInContent checkedInContent, @Nullable List<ArrivalTimeRange> list) {
        this.commonContent = commonContent;
        this.header = header;
        this.informationSection = informationSection;
        this.resortCommunicationSection = resortCommunicationSection;
        this.settlementDetailSection = settlementDetailSection;
        this.resortPinSection = resortPinSection;
        this.setPinSection = setPinSection;
        this.roomRequestSection = roomRequestSection;
        this.reservationAddressSection = reservationAddressSection;
        this.petPolicySection = petPolicySection;
        this.reservationAddressModalSection = reservationAddressModalSection;
        this.termsAndConditionsSection = termsAndConditionsSection;
        this.errorContent = errorContent;
        this.checkedInContent = checkedInContent;
        this.arrivalTimeRange = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckInStaticContent copy$default(CheckInStaticContent checkInStaticContent, CommonContent commonContent, Header header, InformationSection informationSection, ResortCommunicationSection resortCommunicationSection, SettlementDetailSection settlementDetailSection, ResortPinSection resortPinSection, SetPinSection setPinSection, RoomRequestSection roomRequestSection, ReservationAddressSection reservationAddressSection, PetPolicySection petPolicySection, ReservationAddressModalSection reservationAddressModalSection, TermsAndConditionsSection termsAndConditionsSection, ErrorContent errorContent, CheckedInContent checkedInContent, List list, int i, Object obj) {
        if (obj == null) {
            return checkInStaticContent.copy((i & 1) != 0 ? checkInStaticContent.getCommonContent() : commonContent, (i & 2) != 0 ? checkInStaticContent.getHeader() : header, (i & 4) != 0 ? checkInStaticContent.getInformationSection() : informationSection, (i & 8) != 0 ? checkInStaticContent.getResortCommunicationSection() : resortCommunicationSection, (i & 16) != 0 ? checkInStaticContent.getSettlementDetailSection() : settlementDetailSection, (i & 32) != 0 ? checkInStaticContent.getResortPinSection() : resortPinSection, (i & 64) != 0 ? checkInStaticContent.getSetPinSection() : setPinSection, (i & 128) != 0 ? checkInStaticContent.getRoomRequestSection() : roomRequestSection, (i & 256) != 0 ? checkInStaticContent.getReservationAddressSection() : reservationAddressSection, (i & 512) != 0 ? checkInStaticContent.getPetPolicySection() : petPolicySection, (i & 1024) != 0 ? checkInStaticContent.getReservationAddressModalSection() : reservationAddressModalSection, (i & 2048) != 0 ? checkInStaticContent.getTermsAndConditionsSection() : termsAndConditionsSection, (i & 4096) != 0 ? checkInStaticContent.getErrorContent() : errorContent, (i & 8192) != 0 ? checkInStaticContent.getCheckedInContent() : checkedInContent, (i & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? checkInStaticContent.getArrivalTimeRange() : list);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
    }

    @Nullable
    public final CommonContent component1() {
        return getCommonContent();
    }

    @Nullable
    public final PetPolicySection component10() {
        return getPetPolicySection();
    }

    @Nullable
    public final ReservationAddressModalSection component11() {
        return getReservationAddressModalSection();
    }

    @Nullable
    public final TermsAndConditionsSection component12() {
        return getTermsAndConditionsSection();
    }

    @Nullable
    public final ErrorContent component13() {
        return getErrorContent();
    }

    @Nullable
    public final CheckedInContent component14() {
        return getCheckedInContent();
    }

    @Nullable
    public final List<ArrivalTimeRange> component15() {
        return getArrivalTimeRange();
    }

    @Nullable
    public final Header component2() {
        return getHeader();
    }

    @Nullable
    public final InformationSection component3() {
        return getInformationSection();
    }

    @Nullable
    public final ResortCommunicationSection component4() {
        return getResortCommunicationSection();
    }

    @Nullable
    public final SettlementDetailSection component5() {
        return getSettlementDetailSection();
    }

    @Nullable
    public final ResortPinSection component6() {
        return getResortPinSection();
    }

    @Nullable
    public final SetPinSection component7() {
        return getSetPinSection();
    }

    @Nullable
    public final RoomRequestSection component8() {
        return getRoomRequestSection();
    }

    @Nullable
    public final ReservationAddressSection component9() {
        return getReservationAddressSection();
    }

    @NotNull
    public final CheckInStaticContent copy(@Nullable CommonContent commonContent, @Nullable Header header, @Nullable InformationSection informationSection, @Nullable ResortCommunicationSection resortCommunicationSection, @Nullable SettlementDetailSection settlementDetailSection, @Nullable ResortPinSection resortPinSection, @Nullable SetPinSection setPinSection, @Nullable RoomRequestSection roomRequestSection, @Nullable ReservationAddressSection reservationAddressSection, @Nullable PetPolicySection petPolicySection, @Nullable ReservationAddressModalSection reservationAddressModalSection, @Nullable TermsAndConditionsSection termsAndConditionsSection, @Nullable ErrorContent errorContent, @Nullable CheckedInContent checkedInContent, @Nullable List<ArrivalTimeRange> arrivalTimeRange) {
        return new CheckInStaticContent(commonContent, header, informationSection, resortCommunicationSection, settlementDetailSection, resortPinSection, setPinSection, roomRequestSection, reservationAddressSection, petPolicySection, reservationAddressModalSection, termsAndConditionsSection, errorContent, checkedInContent, arrivalTimeRange);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInStaticContent)) {
            return false;
        }
        CheckInStaticContent checkInStaticContent = (CheckInStaticContent) other;
        return Intrinsics.areEqual(getCommonContent(), checkInStaticContent.getCommonContent()) && Intrinsics.areEqual(getHeader(), checkInStaticContent.getHeader()) && Intrinsics.areEqual(getInformationSection(), checkInStaticContent.getInformationSection()) && Intrinsics.areEqual(getResortCommunicationSection(), checkInStaticContent.getResortCommunicationSection()) && Intrinsics.areEqual(getSettlementDetailSection(), checkInStaticContent.getSettlementDetailSection()) && Intrinsics.areEqual(getResortPinSection(), checkInStaticContent.getResortPinSection()) && Intrinsics.areEqual(getSetPinSection(), checkInStaticContent.getSetPinSection()) && Intrinsics.areEqual(getRoomRequestSection(), checkInStaticContent.getRoomRequestSection()) && Intrinsics.areEqual(getReservationAddressSection(), checkInStaticContent.getReservationAddressSection()) && Intrinsics.areEqual(getPetPolicySection(), checkInStaticContent.getPetPolicySection()) && Intrinsics.areEqual(getReservationAddressModalSection(), checkInStaticContent.getReservationAddressModalSection()) && Intrinsics.areEqual(getTermsAndConditionsSection(), checkInStaticContent.getTermsAndConditionsSection()) && Intrinsics.areEqual(getErrorContent(), checkInStaticContent.getErrorContent()) && Intrinsics.areEqual(getCheckedInContent(), checkInStaticContent.getCheckedInContent()) && Intrinsics.areEqual(getArrivalTimeRange(), checkInStaticContent.getArrivalTimeRange());
    }

    @Nullable
    public List<ArrivalTimeRange> getArrivalTimeRange() {
        return this.arrivalTimeRange;
    }

    @Nullable
    public CheckedInContent getCheckedInContent() {
        return this.checkedInContent;
    }

    @Nullable
    public CommonContent getCommonContent() {
        return this.commonContent;
    }

    @Nullable
    public ErrorContent getErrorContent() {
        return this.errorContent;
    }

    @Nullable
    public Header getHeader() {
        return this.header;
    }

    @Nullable
    public InformationSection getInformationSection() {
        return this.informationSection;
    }

    @Nullable
    public PetPolicySection getPetPolicySection() {
        return this.petPolicySection;
    }

    @Nullable
    public ReservationAddressModalSection getReservationAddressModalSection() {
        return this.reservationAddressModalSection;
    }

    @Nullable
    public ReservationAddressSection getReservationAddressSection() {
        return this.reservationAddressSection;
    }

    @Nullable
    public ResortCommunicationSection getResortCommunicationSection() {
        return this.resortCommunicationSection;
    }

    @Nullable
    public ResortPinSection getResortPinSection() {
        return this.resortPinSection;
    }

    @Nullable
    public RoomRequestSection getRoomRequestSection() {
        return this.roomRequestSection;
    }

    @Nullable
    public SetPinSection getSetPinSection() {
        return this.setPinSection;
    }

    @Nullable
    public SettlementDetailSection getSettlementDetailSection() {
        return this.settlementDetailSection;
    }

    @Nullable
    public TermsAndConditionsSection getTermsAndConditionsSection() {
        return this.termsAndConditionsSection;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((getCommonContent() == null ? 0 : getCommonContent().hashCode()) * 31) + (getHeader() == null ? 0 : getHeader().hashCode())) * 31) + (getInformationSection() == null ? 0 : getInformationSection().hashCode())) * 31) + (getResortCommunicationSection() == null ? 0 : getResortCommunicationSection().hashCode())) * 31) + (getSettlementDetailSection() == null ? 0 : getSettlementDetailSection().hashCode())) * 31) + (getResortPinSection() == null ? 0 : getResortPinSection().hashCode())) * 31) + (getSetPinSection() == null ? 0 : getSetPinSection().hashCode())) * 31) + (getRoomRequestSection() == null ? 0 : getRoomRequestSection().hashCode())) * 31) + (getReservationAddressSection() == null ? 0 : getReservationAddressSection().hashCode())) * 31) + (getPetPolicySection() == null ? 0 : getPetPolicySection().hashCode())) * 31) + (getReservationAddressModalSection() == null ? 0 : getReservationAddressModalSection().hashCode())) * 31) + (getTermsAndConditionsSection() == null ? 0 : getTermsAndConditionsSection().hashCode())) * 31) + (getErrorContent() == null ? 0 : getErrorContent().hashCode())) * 31) + (getCheckedInContent() == null ? 0 : getCheckedInContent().hashCode())) * 31) + (getArrivalTimeRange() != null ? getArrivalTimeRange().hashCode() : 0);
    }

    public boolean isNotSuccessfullyMapped() {
        return getCommonContent() == null || getHeader() == null || getInformationSection() == null || getResortCommunicationSection() == null || getSettlementDetailSection() == null || getResortPinSection() == null || getSetPinSection() == null || getRoomRequestSection() == null || getReservationAddressSection() == null || getReservationAddressModalSection() == null || getTermsAndConditionsSection() == null || getErrorContent() == null || getCheckedInContent() == null;
    }

    public void setArrivalTimeRange(@Nullable List<ArrivalTimeRange> list) {
        this.arrivalTimeRange = list;
    }

    public void setCheckedInContent(@Nullable CheckedInContent checkedInContent) {
        this.checkedInContent = checkedInContent;
    }

    public void setCommonContent(@Nullable CommonContent commonContent) {
        this.commonContent = commonContent;
    }

    public void setErrorContent(@Nullable ErrorContent errorContent) {
        this.errorContent = errorContent;
    }

    public void setHeader(@Nullable Header header) {
        this.header = header;
    }

    public void setInformationSection(@Nullable InformationSection informationSection) {
        this.informationSection = informationSection;
    }

    public void setPetPolicySection(@Nullable PetPolicySection petPolicySection) {
        this.petPolicySection = petPolicySection;
    }

    public void setReservationAddressModalSection(@Nullable ReservationAddressModalSection reservationAddressModalSection) {
        this.reservationAddressModalSection = reservationAddressModalSection;
    }

    public void setReservationAddressSection(@Nullable ReservationAddressSection reservationAddressSection) {
        this.reservationAddressSection = reservationAddressSection;
    }

    public void setResortCommunicationSection(@Nullable ResortCommunicationSection resortCommunicationSection) {
        this.resortCommunicationSection = resortCommunicationSection;
    }

    public void setResortPinSection(@Nullable ResortPinSection resortPinSection) {
        this.resortPinSection = resortPinSection;
    }

    public void setRoomRequestSection(@Nullable RoomRequestSection roomRequestSection) {
        this.roomRequestSection = roomRequestSection;
    }

    public void setSetPinSection(@Nullable SetPinSection setPinSection) {
        this.setPinSection = setPinSection;
    }

    public void setSettlementDetailSection(@Nullable SettlementDetailSection settlementDetailSection) {
        this.settlementDetailSection = settlementDetailSection;
    }

    public void setTermsAndConditionsSection(@Nullable TermsAndConditionsSection termsAndConditionsSection) {
        this.termsAndConditionsSection = termsAndConditionsSection;
    }

    @NotNull
    public String toString() {
        return "CheckInStaticContent(commonContent=" + getCommonContent() + ", header=" + getHeader() + ", informationSection=" + getInformationSection() + ", resortCommunicationSection=" + getResortCommunicationSection() + ", settlementDetailSection=" + getSettlementDetailSection() + ", resortPinSection=" + getResortPinSection() + ", setPinSection=" + getSetPinSection() + ", roomRequestSection=" + getRoomRequestSection() + ", reservationAddressSection=" + getReservationAddressSection() + ", petPolicySection=" + getPetPolicySection() + ", reservationAddressModalSection=" + getReservationAddressModalSection() + ", termsAndConditionsSection=" + getTermsAndConditionsSection() + ", errorContent=" + getErrorContent() + ", checkedInContent=" + getCheckedInContent() + ", arrivalTimeRange=" + getArrivalTimeRange() + ")";
    }

    public CheckInStaticContent() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }
}
