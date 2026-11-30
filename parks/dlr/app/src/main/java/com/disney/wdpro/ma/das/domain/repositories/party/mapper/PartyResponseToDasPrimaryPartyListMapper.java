package com.disney.wdpro.ma.das.domain.repositories.party.mapper;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.domain.model.DasGuestModel;
import com.disney.wdpro.ma.das.domain.model.DasParties;
import com.disney.wdpro.ma.das.domain.model.DasPrimaryParty;
import com.disney.wdpro.ma.das.domain.repositories.party.DasGuestImageAssetHelper;
import com.disney.wdpro.ma.das.services.models.response.Guest;
import com.disney.wdpro.ma.das.services.models.response.Party;
import com.disney.wdpro.ma.das.services.models.response.PartyResponse;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0002\u0014\u0013B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/party/mapper/PartyResponseToDasPrimaryPartyListMapper;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/domain/repositories/party/DasGuestImageAssetHelper;", "imageAssetHelper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/das/domain/repositories/party/DasGuestImageAssetHelper;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/das/services/models/response/Guest$TicketType;", "Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;", "toAdmissionType", "(Lcom/disney/wdpro/ma/das/services/models/response/Guest$TicketType;)Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;", "Lcom/disney/wdpro/ma/das/services/models/response/PartyResponse;", "partyResponse", "Lcom/disney/wdpro/ma/das/domain/model/DasParties;", "invoke", "(Lcom/disney/wdpro/ma/das/services/models/response/PartyResponse;)Lcom/disney/wdpro/ma/das/domain/model/DasParties;", "Lcom/disney/wdpro/ma/das/domain/repositories/party/DasGuestImageAssetHelper;", "Lcom/disney/wdpro/analytics/o;", "Companion", "DasTicketTypeOtherException", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPartyResponseToDasPrimaryPartyListMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartyResponseToDasPrimaryPartyListMapper.kt\ncom/disney/wdpro/ma/das/domain/repositories/party/mapper/PartyResponseToDasPrimaryPartyListMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1563#2:77\n1634#2,2:78\n1617#2,9:80\n1869#2:89\n1870#2:91\n1626#2:92\n1636#2:93\n1#3:90\n*S KotlinDebug\n*F\n+ 1 PartyResponseToDasPrimaryPartyListMapper.kt\ncom/disney/wdpro/ma/das/domain/repositories/party/mapper/PartyResponseToDasPrimaryPartyListMapper\n*L\n23#1:77\n23#1:78,2\n36#1:80,9\n36#1:89\n36#1:91\n36#1:92\n23#1:93\n36#1:90\n*E\n"})
public final class PartyResponseToDasPrimaryPartyListMapper {
    private static final int DEFAULT_GUEST_SELECTION_LIMIT = 5;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final DasGuestImageAssetHelper imageAssetHelper;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/party/mapper/PartyResponseToDasPrimaryPartyListMapper$DasTicketTypeOtherException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DasTicketTypeOtherException extends Exception {
        public DasTicketTypeOtherException() {
            super("TicketType for Guest from service is OTHER!  The AdmissionType and the PartyResponseToDasPrimaryPartyListMapper may need to be updated!");
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Guest.TicketType.values().length];
            try {
                iArr[Guest.TicketType.TICKET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Guest.TicketType.PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Guest.TicketType.SPECIAL_EVENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Guest.TicketType.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public PartyResponseToDasPrimaryPartyListMapper(@NotNull DasGuestImageAssetHelper dasGuestImageAssetHelper, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(dasGuestImageAssetHelper, "imageAssetHelper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.imageAssetHelper = dasGuestImageAssetHelper;
        this.crashHelper = oVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final DasGuestModel.AdmissionType toAdmissionType(Guest.TicketType ticketType) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[ticketType.ordinal()];
        if (i == 1) {
            return DasGuestModel.AdmissionType.TICKET;
        }
        if (i == 2) {
            return DasGuestModel.AdmissionType.PASS;
        }
        if (i == 3) {
            return DasGuestModel.AdmissionType.SPECIAL_EVENT;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        this.crashHelper.recordHandledException(new DasTicketTypeOtherException());
        return DasGuestModel.AdmissionType.TICKET;
    }

    @NotNull
    public final DasParties invoke(@NotNull PartyResponse partyResponse) {
        List listEmptyList;
        List listEmptyList2;
        String name;
        DasGuestModel dasGuestModel;
        Guest.TicketType ticketType;
        Intrinsics.checkNotNullParameter(partyResponse, "partyResponse");
        String bookingGuestId = partyResponse.getBookingGuestId();
        List parties = partyResponse.getParties();
        if (parties != null) {
            List<Party> list = parties;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Party party : list) {
                Guest primaryGuest = party.getPrimaryGuest();
                String id = primaryGuest != null ? primaryGuest.getId() : null;
                if (id == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                Guest primaryGuest2 = party.getPrimaryGuest();
                String name2 = primaryGuest2 != null ? primaryGuest2.getName() : null;
                if (name2 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                Guest primaryGuest3 = party.getPrimaryGuest();
                String characterId = primaryGuest3 != null ? primaryGuest3.getCharacterId() : null;
                Guest primaryGuest4 = party.getPrimaryGuest();
                DasGuestModel.AdmissionType admissionType = (primaryGuest4 == null || (ticketType = primaryGuest4.getTicketType()) == null) ? null : toAdmissionType(ticketType);
                MAAssetType guestAssetType = this.imageAssetHelper.getGuestAssetType(characterId, admissionType);
                Guest primaryGuest5 = party.getPrimaryGuest();
                DasGuestModel dasGuestModel2 = new DasGuestModel(id, guestAssetType, name2, true, Intrinsics.areEqual(primaryGuest5 != null ? primaryGuest5.getId() : null, bookingGuestId), admissionType);
                List<Guest> linkedGuests = party.getLinkedGuests();
                if (linkedGuests != null) {
                    listEmptyList2 = new ArrayList();
                    for (Guest guest : linkedGuests) {
                        String id2 = guest.getId();
                        if (id2 == null || (name = guest.getName()) == null) {
                            dasGuestModel = null;
                        } else {
                            Guest.TicketType ticketType2 = guest.getTicketType();
                            DasGuestModel.AdmissionType admissionType2 = ticketType2 != null ? this.toAdmissionType(ticketType2) : null;
                            dasGuestModel = new DasGuestModel(id2, this.imageAssetHelper.getGuestAssetType(guest.getCharacterId(), admissionType2), name, false, Intrinsics.areEqual(guest.getId(), bookingGuestId), admissionType2);
                        }
                        if (dasGuestModel != null) {
                            listEmptyList2.add(dasGuestModel);
                        }
                        this = this;
                    }
                } else {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                Integer selectionLimit = party.getSelectionLimit();
                listEmptyList.add(new DasPrimaryParty(dasGuestModel2, listEmptyList2, selectionLimit != null ? selectionLimit.intValue() : 5));
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        String bookingGuestId2 = partyResponse.getBookingGuestId();
        if (bookingGuestId2 != null) {
            return new DasParties(bookingGuestId2, listEmptyList);
        }
        throw new IllegalArgumentException("Required value was null.");
    }
}
