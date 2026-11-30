package com.disney.wdpro.hawkeye.domain.media.mbp.mapper;

import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.v;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/mapper/a;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lsu/b;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "<init>", "()V", "Lsu/v;", "personalizedColorGroup", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData$HawkeyeMbpPersonalizedColor;", "b", "(Lsu/v;)Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData$HawkeyeMbpPersonalizedColor;", "input", "a", "(Lsu/b;)Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAssetStateToMbpAssetsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAssetStateToMbpAssetsMapper.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/mapper/HawkeyeAssetStateToMbpAssetsMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,44:1\n1617#2,9:45\n1869#2:54\n1870#2:56\n1626#2:57\n1#3:55\n1#3:58\n*S KotlinDebug\n*F\n+ 1 HawkeyeAssetStateToMbpAssetsMapper.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/mapper/HawkeyeAssetStateToMbpAssetsMapper\n*L\n19#1:45,9\n19#1:54\n19#1:56\n19#1:57\n19#1:55\n*E\n"})
public final class a implements ModelMapper<su.b, HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData> {
    @Inject
    public a() {
    }

    private final HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData.HawkeyeMbpPersonalizedColor b(v personalizedColorGroup) {
        Integer numG = personalizedColorGroup.g();
        if (numG != null) {
            int iIntValue = numG.intValue();
            Integer numD = personalizedColorGroup.d();
            if (numD != null) {
                int iIntValue2 = numD.intValue();
                Integer numA = personalizedColorGroup.a();
                if (numA != null) {
                    int iIntValue3 = numA.intValue();
                    Integer numH = personalizedColorGroup.h();
                    if (numH != null) {
                        int iIntValue4 = numH.intValue();
                        Integer numE = personalizedColorGroup.e();
                        if (numE != null) {
                            int iIntValue5 = numE.intValue();
                            Integer numB = personalizedColorGroup.b();
                            if (numB != null) {
                                int iIntValue6 = numB.intValue();
                                Integer numI = personalizedColorGroup.i();
                                if (numI != null) {
                                    int iIntValue7 = numI.intValue();
                                    Integer numF = personalizedColorGroup.f();
                                    if (numF != null) {
                                        int iIntValue8 = numF.intValue();
                                        Integer numC = personalizedColorGroup.c();
                                        if (numC != null) {
                                            return new HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData.HawkeyeMbpPersonalizedColor(iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue5, iIntValue6, iIntValue7, iIntValue8, numC.intValue());
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData map(@NotNull su.b input) {
        Map mapC;
        Set<Map.Entry> setEntrySet;
        Map map;
        Object obj;
        Intrinsics.checkNotNullParameter(input, "input");
        String strA = input.a();
        if (strA == null) {
            strA = "Unknown";
        }
        String strD = input.d();
        if (strD != null && (mapC = input.c()) != null && (setEntrySet = mapC.entrySet()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : setEntrySet) {
                try {
                    Result.Companion companion = Result.Companion;
                    obj = Result.constructor-impl(TuplesKt.to(Integer.valueOf(Integer.parseInt((String) entry.getKey())), entry.getValue()));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                Pair pair = (Pair) obj;
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList != null && (map = MapsKt.toMap(arrayList)) != null) {
                v vVarB = input.b();
                return new HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData(strA, strD, map, vVarB != null ? b(vVarB) : null);
            }
        }
        return null;
    }
}
