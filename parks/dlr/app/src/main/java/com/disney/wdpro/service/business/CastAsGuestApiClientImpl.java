package com.disney.wdpro.service.business;

import com.disney.wdpro.httpclient.k0;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.service.model.cag.AffiliatedGuestsResponse;
import com.disney.wdpro.service.model.cag.AssignCastEntitlement;
import com.disney.wdpro.service.model.cag.CastAsGuestDto;
import com.disney.wdpro.service.model.cag.ClaimableCast;
import com.disney.wdpro.service.model.cag.GuestIdsResponse;
import com.disney.wdpro.service.utils.Constants;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/disney/wdpro/service/business/CastAsGuestApiClientImpl;", "Lcom/disney/wdpro/service/business/CastAsGuestApiClient;", "Lcom/disney/wdpro/httpclient/y;", "httpApiClient", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "profileEnvironment", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/service/model/ProfileEnvironment;)V", "", "url", "Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Guest;", FriendsAndFamilyApiClientImpl.SEG_GUEST, "", "populateVisualId", "(Ljava/lang/String;Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Guest;)V", Constants.LAST_NAME, "visualId", "Lcom/disney/wdpro/service/model/cag/CastAsGuestDto;", "lookUpClaimableCastEntitlement", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/service/model/cag/CastAsGuestDto;", "pernr", "getAffiliationByPernr", "(Ljava/lang/String;)Lcom/disney/wdpro/service/model/cag/CastAsGuestDto;", "Lcom/disney/wdpro/service/model/cag/AssignCastEntitlement;", "assignCastEntitlement", "", "(Lcom/disney/wdpro/service/model/cag/AssignCastEntitlement;)Z", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "castAsGuestDto", "Lcom/disney/wdpro/service/model/cag/CastAsGuestDto;", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CastAsGuestApiClientImpl implements CastAsGuestApiClient {

    @NotNull
    public static final String XBAND_EXTERNAL_NUMBER = "xband-external-number";

    @Nullable
    private CastAsGuestDto castAsGuestDto;

    @NotNull
    private final y httpApiClient;

    @NotNull
    private final ProfileEnvironment profileEnvironment;

    @Inject
    public CastAsGuestApiClientImpl(@NotNull y yVar, @NotNull ProfileEnvironment profileEnvironment) {
        Intrinsics.checkNotNullParameter(yVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(profileEnvironment, "profileEnvironment");
        this.httpApiClient = yVar;
        this.profileEnvironment = profileEnvironment;
    }

    private final void populateVisualId(String url, AffiliatedGuestsResponse.Guest guest) throws IOException {
        GuestIdsResponse.GuestIdentifier[] guestIdentifiers = ((GuestIdsResponse) y.a.d(this.httpApiClient.c(this.profileEnvironment.getApimServiceBaseUrl(), GuestIdsResponse.class), (List) null, 1, (Object) null).f(url).d().m().i().c()).getGuestIdentifiers();
        Intrinsics.checkNotNull(guestIdentifiers);
        for (GuestIdsResponse.GuestIdentifier guestIdentifier : guestIdentifiers) {
            if (Intrinsics.areEqual(XBAND_EXTERNAL_NUMBER, guestIdentifier.getType())) {
                guest.setVisualId(guestIdentifier.getValue());
                return;
            }
        }
    }

    @Override // com.disney.wdpro.service.business.CastAsGuestApiClient
    public boolean assignCastEntitlement(@NotNull AssignCastEntitlement assignCastEntitlement) throws IOException {
        Intrinsics.checkNotNullParameter(assignCastEntitlement, "assignCastEntitlement");
        y.a.d(this.httpApiClient.d(this.profileEnvironment.getGamAssemblyServiceUrl(), Void.class), (List) null, 1, (Object) null).g("assign-cast-entitlement-guest").p(assignCastEntitlement).y(AssignCastEntitlement.INSTANCE.getDecoder()).d().m().i();
        return true;
    }

    @Override // com.disney.wdpro.service.business.CastAsGuestApiClient
    @NotNull
    public CastAsGuestDto getAffiliationByPernr(@NotNull String pernr) throws IOException {
        Intrinsics.checkNotNullParameter(pernr, "pernr");
        if (this.castAsGuestDto == null) {
            this.castAsGuestDto = new CastAsGuestDto();
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("affiliation-GuestDetails?affiliation_id_type=PERNR&affiliation_id_value=%s", Arrays.copyOf(new Object[]{pernr}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        AffiliatedGuestsResponse affiliatedGuestsResponse = (AffiliatedGuestsResponse) y.a.d(this.httpApiClient.c(this.profileEnvironment.getGamAssemblyServiceUrl(), AffiliatedGuestsResponse.class), (List) null, 1, (Object) null).f(str).d().m().i().c();
        CastAsGuestDto castAsGuestDto = this.castAsGuestDto;
        Intrinsics.checkNotNull(castAsGuestDto);
        castAsGuestDto.setAffiliatedGuests(affiliatedGuestsResponse.getGuests());
        CastAsGuestDto castAsGuestDto2 = this.castAsGuestDto;
        Intrinsics.checkNotNull(castAsGuestDto2);
        if (castAsGuestDto2.getAffiliatedGuests() != null) {
            CastAsGuestDto castAsGuestDto3 = this.castAsGuestDto;
            Intrinsics.checkNotNull(castAsGuestDto3);
            List<AffiliatedGuestsResponse.Guest> affiliatedGuests = castAsGuestDto3.getAffiliatedGuests();
            Intrinsics.checkNotNull(affiliatedGuests);
            for (AffiliatedGuestsResponse.Guest guest : affiliatedGuests) {
                if (Intrinsics.areEqual(AffiliatedGuestsResponse.Guest.SUBTYPE_PARTNER, guest.getSubType())) {
                    com.google.common.base.e eVarJ = com.google.common.base.e.j('/');
                    AffiliatedGuestsResponse.Links links = guest.getLinks();
                    Intrinsics.checkNotNull(links);
                    AffiliatedGuestsResponse.Link guest2 = links.getGuest();
                    Intrinsics.checkNotNull(guest2);
                    String href = guest2.getHref();
                    Intrinsics.checkNotNull(href);
                    String strU = eVarJ.u(href);
                    Intrinsics.checkNotNullExpressionValue(strU, "trimFrom(...)");
                    populateVisualId(strU, guest);
                    break;
                }
            }
        }
        CastAsGuestDto castAsGuestDto4 = this.castAsGuestDto;
        Intrinsics.checkNotNull(castAsGuestDto4);
        return castAsGuestDto4;
    }

    @Override // com.disney.wdpro.service.business.CastAsGuestApiClient
    @NotNull
    public CastAsGuestDto lookUpClaimableCastEntitlement(@NotNull String lastName, @NotNull String visualId) throws IOException {
        ClaimableCast.GuestLinks links;
        Intrinsics.checkNotNullParameter(lastName, Constants.LAST_NAME);
        Intrinsics.checkNotNullParameter(visualId, "visualId");
        this.castAsGuestDto = new CastAsGuestDto();
        String strF = k0.f(lastName);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("claimable-cast-entitlement?visual-id=%s&lastName=%s", Arrays.copyOf(new Object[]{visualId, strF}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ClaimableCast.Link assign = null;
        ClaimableCast claimableCast = (ClaimableCast) y.a.d(this.httpApiClient.c(this.profileEnvironment.getGamAssemblyServiceUrl(), ClaimableCast.class), (List) null, 1, (Object) null).f(str).d().m().i().c();
        CastAsGuestDto castAsGuestDto = this.castAsGuestDto;
        Intrinsics.checkNotNull(castAsGuestDto);
        castAsGuestDto.setClaimableCast(claimableCast);
        CastAsGuestDto castAsGuestDto2 = this.castAsGuestDto;
        Intrinsics.checkNotNull(castAsGuestDto2);
        castAsGuestDto2.setAtsCode(claimableCast.getAtsCode());
        ClaimableCast.Guest guest = claimableCast.getGuest();
        if (guest != null && (links = guest.getLinks()) != null) {
            assign = links.getAssign();
        }
        if (assign != null) {
            CastAsGuestDto castAsGuestDto3 = this.castAsGuestDto;
            Intrinsics.checkNotNull(castAsGuestDto3);
            castAsGuestDto3.setAssignStatus(true);
            if (claimableCast.getPernr() != null) {
                getAffiliationByPernr(claimableCast.getPernr());
            }
        } else {
            CastAsGuestDto castAsGuestDto4 = this.castAsGuestDto;
            Intrinsics.checkNotNull(castAsGuestDto4);
            castAsGuestDto4.setAssignStatus(false);
        }
        CastAsGuestDto castAsGuestDto5 = this.castAsGuestDto;
        Intrinsics.checkNotNull(castAsGuestDto5);
        return castAsGuestDto5;
    }
}
