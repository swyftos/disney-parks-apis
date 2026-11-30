package com.disney.wdpro.ma.detail.domain.repositories.details.mappers;

import com.disney.wdpro.itinerary_cache.model.contract.LineEntitlementDetailContract;
import com.disney.wdpro.ma.detail.domain.R;
import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsContentAccessor;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementGuestDetails;
import com.disney.wdpro.ma.detail.services.models.Entitlement;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementKind;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007H\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/DlrGuestToEntitlementGuestDetailsMapper;", "", "contentAccessor", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsContentAccessor;", "<init>", "(Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsContentAccessor;)V", "invoke", "", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementGuestDetails;", "entitlementDetailContract", "Lcom/disney/wdpro/itinerary_cache/model/contract/LineEntitlementDetailContract;", "guests", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nDlrGuestToEntitlementGuestDetailsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DlrGuestToEntitlementGuestDetailsMapper.kt\ncom/disney/wdpro/ma/detail/domain/repositories/details/mappers/DlrGuestToEntitlementGuestDetailsMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,98:1\n1563#2:99\n1634#2,3:100\n*S KotlinDebug\n*F\n+ 1 DlrGuestToEntitlementGuestDetailsMapper.kt\ncom/disney/wdpro/ma/detail/domain/repositories/details/mappers/DlrGuestToEntitlementGuestDetailsMapper\n*L\n54#1:99\n54#1:100,3\n*E\n"})
public final class DlrGuestToEntitlementGuestDetailsMapper {

    @NotNull
    private final PassDetailsContentAccessor contentAccessor;

    @Metadata(k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Entitlement.GuestType.values().length];
            try {
                iArr[Entitlement.GuestType.TICKET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Entitlement.GuestType.ANNUAL_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Entitlement.GuestType.SPECIAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Entitlement.GuestType.RESORT_GUEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public DlrGuestToEntitlementGuestDetailsMapper(@NotNull PassDetailsContentAccessor passDetailsContentAccessor) {
        Intrinsics.checkNotNullParameter(passDetailsContentAccessor, "contentAccessor");
        this.contentAccessor = passDetailsContentAccessor;
    }

    @NotNull
    public final List<EntitlementGuestDetails> invoke(@NotNull LineEntitlementDetailContract entitlementDetailContract, @NotNull List<? extends Guest> guests) {
        MAImageAssetType mAResourceImage;
        String lastName;
        Pair pair;
        Intrinsics.checkNotNullParameter(entitlementDetailContract, "entitlementDetailContract");
        Intrinsics.checkNotNullParameter(guests, "guests");
        MAImageAssetType mAPeptasiaIcon = new MAImageAssetType.MAPeptasiaIcon("\ue0e6", 42.0f, new MAColorType.MAResourceColor(R.color.hyperion_color_slate_900));
        MAImageAssetType mAPeptasiaIcon2 = new MAImageAssetType.MAPeptasiaIcon("\ue0c2", 42.0f, new MAColorType.MAResourceColor(R.color.hyperion_color_slate_900));
        MAImageAssetType mAPeptasiaIcon3 = new MAImageAssetType.MAPeptasiaIcon("\ue144", 42.0f, new MAColorType.MAResourceColor(R.color.hyperion_color_slate_900));
        MAImageAssetType mAPeptasiaIcon4 = new MAImageAssetType.MAPeptasiaIcon("\ue049", 42.0f, new MAColorType.MAResourceColor(R.color.hyperion_color_slate_900));
        List<? extends Guest> list = guests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Guest guest : list) {
            Entitlement.GuestType.Companion companion = Entitlement.GuestType.INSTANCE;
            Entitlement.GuestType guestTypeFrom = companion.from(guest.getGuestType());
            int i = guestTypeFrom == null ? -1 : WhenMappings.$EnumSwitchMapping$0[guestTypeFrom.ordinal()];
            if (i == 1) {
                mAResourceImage = mAPeptasiaIcon2;
            } else if (i == 2) {
                mAResourceImage = mAPeptasiaIcon;
            } else if (i != 3) {
                mAResourceImage = i != 4 ? new MAImageAssetType.MAResourceImage(R.drawable.avatar_placeholder, (Float) null, 2, (DefaultConstructorMarker) null) : mAPeptasiaIcon4;
            } else {
                mAResourceImage = mAPeptasiaIcon3;
            }
            String firstName = guest.getFirstName();
            if ((firstName == null || firstName.length() == 0) && (((lastName = guest.getLastName()) == null || lastName.length() == 0) && companion.from(guest.getGuestType()) == Entitlement.GuestType.RESORT_GUEST)) {
                pair = TuplesKt.to(this.contentAccessor.getUnknownResortGuestText(), "");
            } else {
                String firstName2 = guest.getFirstName();
                if (firstName2 == null) {
                    firstName2 = "";
                }
                String lastName2 = guest.getLastName();
                pair = TuplesKt.to(firstName2, lastName2 != null ? lastName2 : "");
            }
            String str = (String) pair.component1();
            String str2 = (String) pair.component2();
            String xid = guest.getXid();
            Intrinsics.checkNotNullExpressionValue(xid, "getXid(...)");
            String entitlementId = guest.getEntitlementId();
            Boolean modifiable = entitlementDetailContract.getModifiable();
            boolean zBooleanValue = modifiable != null ? modifiable.booleanValue() : false;
            Boolean cancellable = entitlementDetailContract.getCancellable();
            boolean zBooleanValue2 = cancellable != null ? cancellable.booleanValue() : false;
            Integer numValueOf = Integer.valueOf(guest.getRedemptionsRemaining());
            String xid2 = guest.getXid();
            String ownerId = entitlementDetailContract.getOwnerId();
            arrayList.add(new EntitlementGuestDetails(xid, str, str2, null, null, mAResourceImage, entitlementId, zBooleanValue, zBooleanValue2, numValueOf, Intrinsics.areEqual(xid2, ownerId != null ? StringsKt.removeSuffix(ownerId, ";type=xid") : null) && (entitlementDetailContract.getKind() == LineEntitlementKind.DAS || entitlementDetailContract.getKind() == LineEntitlementKind.FDS), guest.isRegistered()));
        }
        return CollectionsKt.sortedWith(arrayList, EntitlementGuestDetails.INSTANCE.getDlrComparator());
    }
}
