package com.disney.wdpro.ma.orion.domain.repositories.tipboard.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkEligibilityGuest;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.AbbreviatedGuest;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/mapper/GuestToOrionParkEligibilityGuestMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/AbbreviatedGuest;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkEligibilityGuest;", "<init>", "()V", "map", "input", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GuestToOrionParkEligibilityGuestMapper implements ModelMapper<AbbreviatedGuest, OrionParkEligibilityGuest> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AbbreviatedGuest.TicketType.values().length];
            try {
                iArr[AbbreviatedGuest.TicketType.TICKET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbbreviatedGuest.TicketType.PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbbreviatedGuest.TicketType.SPECIAL_EVENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbbreviatedGuest.TicketType.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public GuestToOrionParkEligibilityGuestMapper() {
    }

    @NotNull
    public OrionParkEligibilityGuest map(@NotNull AbbreviatedGuest input) {
        OrionParkEligibilityGuest.TicketType ticketType;
        Intrinsics.checkNotNullParameter(input, "input");
        String id = input.getId();
        String displayName = input.getDisplayName();
        String firstName = input.getFirstName();
        String lastName = input.getLastName();
        String characterId = input.getCharacterId();
        Boolean primary = input.getPrimary();
        String passNumber = input.getPassNumber();
        AbbreviatedGuest.TicketType ticketType2 = input.getTicketType();
        int i = ticketType2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[ticketType2.ordinal()];
        if (i == 1) {
            ticketType = OrionParkEligibilityGuest.TicketType.TICKET;
        } else if (i == 2) {
            ticketType = OrionParkEligibilityGuest.TicketType.PASS;
        } else if (i != 3) {
            ticketType = i != 4 ? OrionParkEligibilityGuest.TicketType.OTHER : OrionParkEligibilityGuest.TicketType.OTHER;
        } else {
            ticketType = OrionParkEligibilityGuest.TicketType.SPECIAL_EVENT;
        }
        return new OrionParkEligibilityGuest(id, displayName, firstName, lastName, characterId, primary, passNumber, ticketType);
    }
}
