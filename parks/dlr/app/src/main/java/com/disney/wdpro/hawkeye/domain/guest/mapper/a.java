package com.disney.wdpro.hawkeye.domain.guest.mapper;

import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import fu.AbbreviatedGuest;
import fu.ImageAssets;
import fu.ProductMetaData;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest/mapper/a;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/hawkeye/domain/guest/repository/c$a;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;", "<init>", "()V", "input", "a", "(Lcom/disney/wdpro/hawkeye/domain/guest/repository/c$a;)Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAssignableGuestsResponseToAssignableGuestsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAssignableGuestsResponseToAssignableGuestsMapper.kt\ncom/disney/wdpro/hawkeye/domain/guest/mapper/HawkeyeAssignableGuestsResponseToAssignableGuestsMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,41:1\n1563#2:42\n1634#2,3:43\n*S KotlinDebug\n*F\n+ 1 HawkeyeAssignableGuestsResponseToAssignableGuestsMapper.kt\ncom/disney/wdpro/hawkeye/domain/guest/mapper/HawkeyeAssignableGuestsResponseToAssignableGuestsMapper\n*L\n19#1:42\n19#1:43,3\n*E\n"})
public final class a implements ModelMapper<com.disney.wdpro.hawkeye.domain.guest.repository.c.AssignableGuestResponseConfig, HawkeyeAssignableGuestsInfo> {
    @Inject
    public a() {
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public HawkeyeAssignableGuestsInfo map(@NotNull com.disney.wdpro.hawkeye.domain.guest.repository.c.AssignableGuestResponseConfig input) {
        List listEmptyList;
        ImageAssets imageInfo;
        String externalUrl;
        String strName;
        Intrinsics.checkNotNullParameter(input, "input");
        List<AbbreviatedGuest> listA = input.getAssignableResponse().a();
        if (listA != null) {
            List<AbbreviatedGuest> list = listA;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (AbbreviatedGuest abbreviatedGuest : list) {
                AbbreviatedGuest.EnumC0082a ticketType = abbreviatedGuest.getTicketType();
                if (ticketType == null || (strName = ticketType.name()) == null) {
                    strName = "OTHER";
                }
                HawkeyeAssignableGuestsInfo.c cVarValueOf = HawkeyeAssignableGuestsInfo.c.valueOf(strName);
                String id = abbreviatedGuest.getId();
                if (id == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                MAAssetType mAAssetType = input.b().get(abbreviatedGuest.getCharacterId());
                String characterId = abbreviatedGuest.getCharacterId();
                String str = characterId == null ? StringUtils.EMPTY : characterId;
                String displayName = abbreviatedGuest.getDisplayName();
                String str2 = displayName == null ? StringUtils.EMPTY : displayName;
                Boolean primary = abbreviatedGuest.getPrimary();
                boolean zBooleanValue = primary != null ? primary.booleanValue() : false;
                String ticketName = abbreviatedGuest.getTicketName();
                listEmptyList.add(new HawkeyeAssignableGuestsInfo.Guest(id, str, mAAssetType, str2, zBooleanValue, cVarValueOf, ticketName == null ? StringUtils.EMPTY : ticketName));
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        ProductMetaData productMetaData = input.getAssignableResponse().getProductMetaData();
        MAAssetType mAImageAsset = null;
        if (productMetaData != null && (imageInfo = productMetaData.getImageInfo()) != null && (externalUrl = imageInfo.getExternalUrl()) != null && externalUrl.length() > 0) {
            mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(externalUrl, (Integer) null, (Float) null, (MADrawableSpec) null, 14, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        }
        return new HawkeyeAssignableGuestsInfo(listEmptyList, mAImageAsset);
    }
}
