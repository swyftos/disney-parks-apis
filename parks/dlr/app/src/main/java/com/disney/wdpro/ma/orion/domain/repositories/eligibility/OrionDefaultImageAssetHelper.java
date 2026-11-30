package com.disney.wdpro.ma.orion.domain.repositories.eligibility;

import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.ma.orion.domain.R;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\rH\u0002J\u001a\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\u000fH\u0002J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u000fH\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\u0012\u0010\u001a\u001a\u00020\u00122\b\b\u0002\u0010\u001b\u001a\u00020\u000fH\u0002J\b\u0010\u001c\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionDefaultImageAssetHelper;", "Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionImageAssetHelper;", "avatarApiClient", "Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;", "orionDestination", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "<init>", "(Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;)V", "getGuestAssetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "orionAdmissionType", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$AdmissionType;", "selectedCharacterId", "", "isCastIssuedPass", "", "(Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$AdmissionType;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGuestAvatar", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "getPeptasiaIcon", "peptasiaText", "isTypeTicket", "getPlaceHolder", "usesAdmissionTypeIcons", "getPlaceHolderId", "", "getTicketPeptasiaIcon", "isTicketType", "isParkUsingAdmissionTypeIcons", "Companion", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionImageAssetHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionImageAssetHelper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionDefaultImageAssetHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,105:1\n295#2,2:106\n*S KotlinDebug\n*F\n+ 1 OrionImageAssetHelper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionDefaultImageAssetHelper\n*L\n58#1:106,2\n*E\n"})
public final class OrionDefaultImageAssetHelper implements OrionImageAssetHelper {
    private static final float DLR_PEPTASIA_AND_IMAGE_URL_SIZE_DP = 42.0f;
    private static final float PEPTASIA_AND_IMAGE_URL_SIZE_DP = 168.0f;
    private static final float WDW_PEPTASIA_AND_IMAGE_URL_SIZE_DP = 56.0f;

    @NotNull
    private final AvatarApiClient avatarApiClient;

    @NotNull
    private final OrionDestination orionDestination;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionDestination.values().length];
            try {
                iArr[OrionDestination.WDW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionDestination.DLR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrionDestination.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public OrionDefaultImageAssetHelper(@NotNull AvatarApiClient avatarApiClient, @NotNull OrionDestination orionDestination) {
        Intrinsics.checkNotNullParameter(avatarApiClient, "avatarApiClient");
        Intrinsics.checkNotNullParameter(orionDestination, "orionDestination");
        this.avatarApiClient = avatarApiClient;
        this.orionDestination = orionDestination;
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
        return (avatar == null || (imageAvatar = avatar.getImageAvatar()) == null) ? getPlaceHolder(false) : new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(imageAvatar, Integer.valueOf(getPlaceHolderId()), Float.valueOf(PEPTASIA_AND_IMAGE_URL_SIZE_DP), (MADrawableSpec) null, 8, (DefaultConstructorMarker) null), MAImageCropStrategy.CIRCULAR);
    }

    private final MAAssetType.MAImageAsset getPeptasiaIcon(String peptasiaText, boolean isTypeTicket) {
        return new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon(peptasiaText, isTypeTicket ? DLR_PEPTASIA_AND_IMAGE_URL_SIZE_DP : WDW_PEPTASIA_AND_IMAGE_URL_SIZE_DP, new MAColorType.MAResourceColor(R.color.hyperion_color_slate_900)), MAImageCropStrategy.NONE);
    }

    static /* synthetic */ MAAssetType.MAImageAsset getPeptasiaIcon$default(OrionDefaultImageAssetHelper orionDefaultImageAssetHelper, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return orionDefaultImageAssetHelper.getPeptasiaIcon(str, z);
    }

    private final MAAssetType.MAImageAsset getPlaceHolder(boolean usesAdmissionTypeIcons) {
        return usesAdmissionTypeIcons ? getTicketPeptasiaIcon$default(this, false, 1, null) : new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(getPlaceHolderId(), (Float) null, 2, (DefaultConstructorMarker) null), MAImageCropStrategy.CIRCULAR);
    }

    private final int getPlaceHolderId() {
        return R.drawable.avatar_placeholder;
    }

    private final MAAssetType.MAImageAsset getTicketPeptasiaIcon(boolean isTicketType) {
        return getPeptasiaIcon("\ue0c2", isTicketType);
    }

    static /* synthetic */ MAAssetType.MAImageAsset getTicketPeptasiaIcon$default(OrionDefaultImageAssetHelper orionDefaultImageAssetHelper, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return orionDefaultImageAssetHelper.getTicketPeptasiaIcon(z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final boolean isParkUsingAdmissionTypeIcons() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[this.orionDestination.ordinal()];
        if (i == 1) {
            return false;
        }
        if (i == 2) {
            return true;
        }
        if (i == 3) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionImageAssetHelper
    @Nullable
    public Object getGuestAssetType(@Nullable OrionGuestModel.AdmissionType admissionType, @Nullable String str, boolean z, @NotNull Continuation<? super MAAssetType> continuation) {
        if (str != null && str.length() != 0) {
            return getGuestAvatar(str);
        }
        if (z) {
            return getPeptasiaIcon$default(this, "\ue0d4", false, 2, null);
        }
        if (admissionType == OrionGuestModel.AdmissionType.PASS && !z) {
            return getPeptasiaIcon$default(this, "\ue0e6", false, 2, null);
        }
        if (admissionType != OrionGuestModel.AdmissionType.TICKET || z) {
            return (admissionType != OrionGuestModel.AdmissionType.SPECIAL_EVENT || z) ? getPlaceHolder(isParkUsingAdmissionTypeIcons()) : getPeptasiaIcon$default(this, "\ue144", false, 2, null);
        }
        return getTicketPeptasiaIcon(true);
    }
}
