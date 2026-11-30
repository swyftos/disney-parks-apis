package com.disney.wdpro.hawkeye.domain.media.mbp.mapper;

import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import fu.AssetState;
import fu.MBV3PersonalizedColorGroup;
import java.util.ArrayList;
import java.util.Iterator;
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

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/mapper/a;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lfu/b;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "<init>", "()V", "Lfu/v;", "personalizedColorGroup", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData$HawkeyeMbpPersonalizedColor;", "b", "(Lfu/v;)Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData$HawkeyeMbpPersonalizedColor;", "input", "a", "(Lfu/b;)Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAssetStateToMbpAssetsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAssetStateToMbpAssetsMapper.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/mapper/HawkeyeAssetStateToMbpAssetsMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,44:1\n1617#2,9:45\n1869#2:54\n1870#2:56\n1626#2:57\n1#3:55\n1#3:58\n*S KotlinDebug\n*F\n+ 1 HawkeyeAssetStateToMbpAssetsMapper.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/mapper/HawkeyeAssetStateToMbpAssetsMapper\n*L\n19#1:45,9\n19#1:54\n19#1:56\n19#1:57\n19#1:55\n*E\n"})
public final class a implements ModelMapper<AssetState, HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData> {
    @Inject
    public a() {
    }

    private final HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData.HawkeyeMbpPersonalizedColor b(MBV3PersonalizedColorGroup personalizedColorGroup) {
        Integer red_0 = personalizedColorGroup.getRed_0();
        if (red_0 != null) {
            int iIntValue = red_0.intValue();
            Integer green_0 = personalizedColorGroup.getGreen_0();
            if (green_0 != null) {
                int iIntValue2 = green_0.intValue();
                Integer blue_0 = personalizedColorGroup.getBlue_0();
                if (blue_0 != null) {
                    int iIntValue3 = blue_0.intValue();
                    Integer red_1 = personalizedColorGroup.getRed_1();
                    if (red_1 != null) {
                        int iIntValue4 = red_1.intValue();
                        Integer green_1 = personalizedColorGroup.getGreen_1();
                        if (green_1 != null) {
                            int iIntValue5 = green_1.intValue();
                            Integer blue_1 = personalizedColorGroup.getBlue_1();
                            if (blue_1 != null) {
                                int iIntValue6 = blue_1.intValue();
                                Integer red_2 = personalizedColorGroup.getRed_2();
                                if (red_2 != null) {
                                    int iIntValue7 = red_2.intValue();
                                    Integer green_2 = personalizedColorGroup.getGreen_2();
                                    if (green_2 != null) {
                                        int iIntValue8 = green_2.intValue();
                                        Integer blue_2 = personalizedColorGroup.getBlue_2();
                                        if (blue_2 != null) {
                                            return new HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData.HawkeyeMbpPersonalizedColor(iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue5, iIntValue6, iIntValue7, iIntValue8, blue_2.intValue());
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
    public HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData map(@NotNull AssetState input) {
        Map<String, String> mapC;
        Set<Map.Entry<String, String>> setEntrySet;
        Map map;
        Object obj;
        Intrinsics.checkNotNullParameter(input, "input");
        String mapInUse = input.getMapInUse();
        if (mapInUse == null) {
            mapInUse = "Unknown";
        }
        String version = input.getVersion();
        if (version != null && (mapC = input.c()) != null && (setEntrySet = mapC.entrySet()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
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
                MBV3PersonalizedColorGroup personalizedColorGroup = input.getPersonalizedColorGroup();
                return new HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData(mapInUse, version, map, personalizedColorGroup != null ? b(personalizedColorGroup) : null);
            }
        }
        return null;
    }
}
