package com.disney.wdpro.profile_ui.manager;

import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.service.business.CastAsGuestApiClient;
import com.disney.wdpro.service.model.CastAsGuest;
import com.disney.wdpro.service.model.CastGuestPass;
import com.disney.wdpro.service.model.cag.AffiliatedGuestsResponse;
import com.disney.wdpro.service.model.cag.AssignCastEntitlement;
import com.disney.wdpro.service.model.cag.CastAsGuestDto;
import com.disney.wdpro.service.model.cag.ClaimableCast;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0014\u0010\u0015\u001a\u0004\u0018\u00010\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\tH\u0002J\u0014\u0010\u0017\u001a\u0004\u0018\u00010\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManagerImpl;", "Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManager;", "castAsGuestApiClient", "Lcom/disney/wdpro/service/business/CastAsGuestApiClient;", "<init>", "(Lcom/disney/wdpro/service/business/CastAsGuestApiClient;)V", "getCastEntitlementEvent", "Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManager$ClaimableCastEntitlementEvent;", "lastName", "", "visualId", "getGuestByPernr", "Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManager$AffiliationsByPernrEvent;", "pernr", "assignCastEntitlement", "Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManager$AssignCastEntitlementEvent;", "Lcom/disney/wdpro/service/model/cag/AssignCastEntitlement;", "getCastAsGuest", "Lcom/disney/wdpro/service/model/CastAsGuest;", "castAsGuestDto", "Lcom/disney/wdpro/service/model/cag/CastAsGuestDto;", "getAtsGuestId", "atsGuestLink", "getAvatarId", "avatarLink", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCastAsGuestManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastAsGuestManagerImpl.kt\ncom/disney/wdpro/profile_ui/manager/CastAsGuestManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n1869#2,2:130\n1#3:132\n*S KotlinDebug\n*F\n+ 1 CastAsGuestManagerImpl.kt\ncom/disney/wdpro/profile_ui/manager/CastAsGuestManagerImpl\n*L\n91#1:130,2\n*E\n"})
public final class CastAsGuestManagerImpl implements CastAsGuestManager {

    @NotNull
    private static final String ATS_GUEST_PATH = "ats-guest/";

    @NotNull
    private static final String REGX_MATCH_ALL_WITH_GROUP_LAST_PATH = ".*/([^/?]+).*";

    @NotNull
    private final CastAsGuestApiClient castAsGuestApiClient;

    @Inject
    public CastAsGuestManagerImpl(@NotNull CastAsGuestApiClient castAsGuestApiClient) {
        Intrinsics.checkNotNullParameter(castAsGuestApiClient, "castAsGuestApiClient");
        this.castAsGuestApiClient = castAsGuestApiClient;
    }

    private final String getAtsGuestId(String atsGuestLink) {
        String strSubstringAfter;
        if (atsGuestLink != null) {
            String str = atsGuestLink.length() > 0 ? atsGuestLink : null;
            if (str != null && (strSubstringAfter = StringsKt.substringAfter(str, ATS_GUEST_PATH, "")) != null) {
                return strSubstringAfter;
            }
        }
        return atsGuestLink;
    }

    private final String getAvatarId(String avatarLink) {
        if (avatarLink != null) {
            return new Regex(REGX_MATCH_ALL_WITH_GROUP_LAST_PATH).replaceFirst(avatarLink, "$1");
        }
        return null;
    }

    private final CastAsGuest getCastAsGuest(CastAsGuestDto castAsGuestDto) {
        AffiliatedGuestsResponse.Link wdproAvatar;
        ClaimableCast.GuestLinks links;
        ClaimableCast.Link atsGuest;
        CastAsGuest castAsGuest = new CastAsGuest();
        ClaimableCast claimableCast = castAsGuestDto.getClaimableCast();
        if (claimableCast != null) {
            castAsGuest.setAssignStatus(castAsGuestDto.isAssignStatus());
            castAsGuest.setPernr(claimableCast.getPernr());
            castAsGuest.setGuestType(claimableCast.getGuestType());
            ClaimableCast.Guest guest = claimableCast.getGuest();
            castAsGuest.setAtsGuestId(getAtsGuestId((guest == null || (links = guest.getLinks()) == null || (atsGuest = links.getAtsGuest()) == null) ? null : atsGuest.getHref()));
        }
        castAsGuest.setAtsCode(castAsGuestDto.getAtsCode());
        ArrayList arrayList = new ArrayList();
        List<AffiliatedGuestsResponse.Guest> affiliatedGuests = castAsGuestDto.getAffiliatedGuests();
        if (affiliatedGuests != null) {
            for (AffiliatedGuestsResponse.Guest guest2 : affiliatedGuests) {
                String subType = guest2.getSubType();
                if (subType != null) {
                    int iHashCode = subType.hashCode();
                    if (iHashCode != -74946392) {
                        if (iHashCode != 68171192) {
                            if (iHashCode == 403216866 && subType.equals("PRIMARY")) {
                                castAsGuest.setPrimaryFirstName(guest2.getFirstName());
                                castAsGuest.setPrimaryLastName(guest2.getLastName());
                                List xbandId = guest2.getXbandId();
                                castAsGuest.setPrimaryXbandId(xbandId != null ? (String) CollectionsKt.getOrNull(xbandId, 0) : null);
                            }
                        } else if (subType.equals("GUEST")) {
                            CastGuestPass castGuestPass = new CastGuestPass();
                            castGuestPass.setEntitlementId(guest2.getEntitlementId());
                            castGuestPass.setMepSerialNo(guest2.getMepSerialNumber());
                            List xbandId2 = guest2.getXbandId();
                            castGuestPass.setXbandId(xbandId2 != null ? (String) CollectionsKt.getOrNull(xbandId2, 0) : null);
                            arrayList.add(castGuestPass);
                        }
                    } else if (subType.equals("PARTNER")) {
                        castAsGuest.setSpousePassStatus(true);
                        castAsGuest.setSecondaryFirstName(guest2.getFirstName());
                        castAsGuest.setSecondaryLastName(guest2.getLastName());
                        castAsGuest.setSpouseVisualId(guest2.getVisualId());
                        List xbandId3 = guest2.getXbandId();
                        castAsGuest.setSecondaryXbandId(xbandId3 != null ? (String) CollectionsKt.getOrNull(xbandId3, 0) : null);
                        AffiliatedGuestsResponse.Links links2 = guest2.getLinks();
                        castAsGuest.setWdproAvatarId(getAvatarId((links2 == null || (wdproAvatar = links2.getWdproAvatar()) == null) ? null : wdproAvatar.getHref()));
                    }
                }
            }
        }
        castAsGuest.setCastGuestPasses(CollectionsKt.sortedWith(arrayList, CastGuestPass.Companion.getCastGuestPassComparator()));
        return castAsGuest;
    }

    @Override // com.disney.wdpro.profile_ui.manager.CastAsGuestManager
    @NotNull
    public CastAsGuestManager.AssignCastEntitlementEvent assignCastEntitlement(@NotNull AssignCastEntitlement assignCastEntitlement) {
        Intrinsics.checkNotNullParameter(assignCastEntitlement, "assignCastEntitlement");
        CastAsGuestManager.AssignCastEntitlementEvent assignCastEntitlementEvent = new CastAsGuestManager.AssignCastEntitlementEvent();
        try {
            assignCastEntitlementEvent.setResult(this.castAsGuestApiClient.assignCastEntitlement(assignCastEntitlement));
            return assignCastEntitlementEvent;
        } catch (IOException e) {
            assignCastEntitlementEvent.setException(e);
            return assignCastEntitlementEvent;
        } catch (Exception e2) {
            assignCastEntitlementEvent.setException(e2);
            return assignCastEntitlementEvent;
        } catch (j0 e3) {
            assignCastEntitlementEvent.setException(e3);
            return assignCastEntitlementEvent;
        }
    }

    @Override // com.disney.wdpro.profile_ui.manager.CastAsGuestManager
    @NotNull
    public CastAsGuestManager.ClaimableCastEntitlementEvent getCastEntitlementEvent(@NotNull String lastName, @NotNull String visualId) {
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(visualId, "visualId");
        CastAsGuestManager.ClaimableCastEntitlementEvent claimableCastEntitlementEvent = new CastAsGuestManager.ClaimableCastEntitlementEvent();
        try {
            claimableCastEntitlementEvent.setResult(getCastAsGuest(this.castAsGuestApiClient.lookUpClaimableCastEntitlement(lastName, visualId)));
            return claimableCastEntitlementEvent;
        } catch (IOException e) {
            claimableCastEntitlementEvent.setException(e);
            return claimableCastEntitlementEvent;
        } catch (j0 e2) {
            int statusCode = e2.getStatusCode();
            if (statusCode == 400) {
                claimableCastEntitlementEvent.setNameIdMismatch(true);
            } else if (statusCode == 404) {
                claimableCastEntitlementEvent.setPassNotFound(true);
            } else if (statusCode == 409) {
                claimableCastEntitlementEvent.setInvalidId(true);
            }
            claimableCastEntitlementEvent.setException(e2);
            return claimableCastEntitlementEvent;
        } catch (Exception e3) {
            claimableCastEntitlementEvent.setException(e3);
            return claimableCastEntitlementEvent;
        }
    }

    @Override // com.disney.wdpro.profile_ui.manager.CastAsGuestManager
    @NotNull
    public CastAsGuestManager.AffiliationsByPernrEvent getGuestByPernr(@NotNull String pernr) {
        Intrinsics.checkNotNullParameter(pernr, "pernr");
        CastAsGuestManager.AffiliationsByPernrEvent affiliationsByPernrEvent = new CastAsGuestManager.AffiliationsByPernrEvent();
        try {
            affiliationsByPernrEvent.setResult(getCastAsGuest(this.castAsGuestApiClient.getAffiliationByPernr(pernr)));
            return affiliationsByPernrEvent;
        } catch (IOException e) {
            affiliationsByPernrEvent.setException(e);
            return affiliationsByPernrEvent;
        } catch (Exception e2) {
            affiliationsByPernrEvent.setException(e2);
            return affiliationsByPernrEvent;
        } catch (j0 e3) {
            affiliationsByPernrEvent.setException(e3);
            return affiliationsByPernrEvent;
        }
    }
}
