package com.disney.wdpro.hawkeye.domain.guest.mapper;

import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import su.s;
import su.y;

/* JADX INFO: loaded from: classes33.dex */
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
        s sVarA;
        String strB;
        String strName;
        Intrinsics.checkNotNullParameter(input, "input");
        List listA = input.getAssignableResponse().a();
        if (listA != null) {
            List<su.a> list = listA;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (su.a aVar : list) {
                su.a.a aVarF = aVar.f();
                if (aVarF == null || (strName = aVarF.name()) == null) {
                    strName = "OTHER";
                }
                HawkeyeAssignableGuestsInfo.c cVarValueOf = HawkeyeAssignableGuestsInfo.c.valueOf(strName);
                String strC = aVar.c();
                if (strC == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                MAAssetType mAAssetType = input.b().get(aVar.a());
                String strA = aVar.a();
                String str = strA == null ? "" : strA;
                String strB2 = aVar.b();
                String str2 = strB2 == null ? "" : strB2;
                Boolean boolD = aVar.d();
                boolean zBooleanValue = boolD != null ? boolD.booleanValue() : false;
                String strE = aVar.e();
                listEmptyList.add(new HawkeyeAssignableGuestsInfo.Guest(strC, str, mAAssetType, str2, zBooleanValue, cVarValueOf, strE == null ? "" : strE));
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        y yVarB = input.getAssignableResponse().b();
        MAAssetType mAImageAsset = null;
        if (yVarB != null && (sVarA = yVarB.a()) != null && (strB = sVarA.b()) != null && strB.length() > 0) {
            mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(strB, (Integer) null, (Float) null, (MADrawableSpec) null, 14, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        }
        return new HawkeyeAssignableGuestsInfo(listEmptyList, mAImageAsset);
    }
}
