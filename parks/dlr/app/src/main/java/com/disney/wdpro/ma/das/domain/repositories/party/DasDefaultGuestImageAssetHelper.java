package com.disney.wdpro.ma.das.domain.repositories.party;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.domain.R;
import com.disney.wdpro.ma.das.domain.model.DasGuestModel;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001e¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/party/DasDefaultGuestImageAssetHelper;", "Lcom/disney/wdpro/ma/das/domain/repositories/party/DasGuestImageAssetHelper;", "Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;", "avatarApiClient", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;Lcom/disney/wdpro/commons/n;)V", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "selectedCharacterId", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "getGuestAvatar", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "getPlaceHolder", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getPlaceHolderId", "()I", "Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;", "admissionType", "getAdmissionTypeIcon", "(Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;)Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;", "passIcon", "()Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;", "characterId", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getGuestAssetType", "(Ljava/lang/String;Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;)Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;", "Lcom/disney/wdpro/commons/n;", "Companion", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasGuestImageAssetHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasGuestImageAssetHelper.kt\ncom/disney/wdpro/ma/das/domain/repositories/party/DasDefaultGuestImageAssetHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,90:1\n295#2,2:91\n*S KotlinDebug\n*F\n+ 1 DasGuestImageAssetHelper.kt\ncom/disney/wdpro/ma/das/domain/repositories/party/DasDefaultGuestImageAssetHelper\n*L\n50#1:91,2\n*E\n"})
public final class DasDefaultGuestImageAssetHelper implements DasGuestImageAssetHelper {

    @NotNull
    private static final String HKDL_DESTINATION = "HKDL";
    private static final float PEPTASIA_AND_IMAGE_URL_SIZE_DP = 168.0f;

    @NotNull
    private final AvatarApiClient avatarApiClient;

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private static final MAImageAssetType.MAPeptasiaIcon TICKET_ICON = new MAImageAssetType.MAPeptasiaIcon("\ue0c2", 42.0f, new MAColorType.MAResourceColor(R.color.hyperion_color_slate_900));

    @NotNull
    private static final MAImageAssetType.MAPeptasiaIcon PASS_ICON = new MAImageAssetType.MAPeptasiaIcon("\ue0e6", 42.0f, new MAColorType.MAResourceColor(R.color.hyperion_color_slate_900));

    @NotNull
    private static final MAImageAssetType.MAPeptasiaIcon HKDL_MAGIC_ACCESS_ICON = new MAImageAssetType.MAPeptasiaIcon("\ue015", 42.0f, new MAColorType.MAResourceColor(R.color.hyperion_color_slate_900));

    @NotNull
    private static final MAImageAssetType.MAPeptasiaIcon SPECIAL_EVENT_TICKET_ICON = new MAImageAssetType.MAPeptasiaIcon("\ue144", 42.0f, new MAColorType.MAResourceColor(R.color.hyperion_color_slate_900));

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DasGuestModel.AdmissionType.values().length];
            try {
                iArr[DasGuestModel.AdmissionType.TICKET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DasGuestModel.AdmissionType.PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DasGuestModel.AdmissionType.SPECIAL_EVENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public DasDefaultGuestImageAssetHelper(@NotNull AvatarApiClient avatarApiClient, @NotNull n nVar) {
        Intrinsics.checkNotNullParameter(avatarApiClient, "avatarApiClient");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        this.avatarApiClient = avatarApiClient;
        this.parkAppConfiguration = nVar;
    }

    private final MAAssetType.MAImageAsset getAdmissionTypeIcon(DasGuestModel.AdmissionType admissionType) {
        int i = admissionType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[admissionType.ordinal()];
        if (i == 1) {
            return new MAAssetType.MAImageAsset(TICKET_ICON, MAImageCropStrategy.NONE);
        }
        if (i != 2) {
            return i != 3 ? new MAAssetType.MAImageAsset(TICKET_ICON, MAImageCropStrategy.NONE) : new MAAssetType.MAImageAsset(SPECIAL_EVENT_TICKET_ICON, MAImageCropStrategy.NONE);
        }
        return new MAAssetType.MAImageAsset(passIcon(), MAImageCropStrategy.NONE);
    }

    private final MAAssetType.MAImageAsset getGuestAvatar(String selectedCharacterId) {
        Object next;
        String imageAvatar;
        String str = selectedCharacterId + ";entityType=Avatar";
        List entries = this.avatarApiClient.retrieveAvatarsByMediaSync(Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE).getEntries();
        Intrinsics.checkNotNullExpressionValue(entries, "getEntries(...)");
        Iterator it = entries.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Avatar) next).getId(), str));
        Avatar avatar = (Avatar) next;
        return (avatar == null || (imageAvatar = avatar.getImageAvatar()) == null) ? getPlaceHolder() : new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(imageAvatar, Integer.valueOf(getPlaceHolderId()), Float.valueOf(PEPTASIA_AND_IMAGE_URL_SIZE_DP), (MADrawableSpec) null, 8, (DefaultConstructorMarker) null), MAImageCropStrategy.CIRCULAR);
    }

    private final MAAssetType.MAImageAsset getPlaceHolder() {
        return new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(getPlaceHolderId(), (Float) null, 2, (DefaultConstructorMarker) null), MAImageCropStrategy.CIRCULAR);
    }

    private final int getPlaceHolderId() {
        return R.drawable.avatar_placeholder;
    }

    private final MAImageAssetType.MAPeptasiaIcon passIcon() {
        return Intrinsics.areEqual(this.parkAppConfiguration.h(), HKDL_DESTINATION) ? HKDL_MAGIC_ACCESS_ICON : PASS_ICON;
    }

    @Override // com.disney.wdpro.ma.das.domain.repositories.party.DasGuestImageAssetHelper
    @NotNull
    public MAAssetType getGuestAssetType(@Nullable String characterId, @Nullable DasGuestModel.AdmissionType admissionType) {
        if (Intrinsics.areEqual(this.parkAppConfiguration.h(), HKDL_DESTINATION)) {
            if (admissionType == null) {
                admissionType = DasGuestModel.AdmissionType.TICKET;
            }
            return getAdmissionTypeIcon(admissionType);
        }
        if (characterId == null || characterId.length() == 0) {
            return admissionType != null ? getAdmissionTypeIcon(admissionType) : getPlaceHolder();
        }
        return getGuestAvatar(characterId);
    }
}
