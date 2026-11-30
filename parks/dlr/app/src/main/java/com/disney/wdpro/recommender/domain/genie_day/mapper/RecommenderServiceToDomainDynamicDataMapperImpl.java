package com.disney.wdpro.recommender.domain.genie_day.mapper;

import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderDynamicDataKey;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderGenieDayDynamicDataValue;
import com.disney.wdpro.recommender.services.model.dynamic_data.RecommenderDynamicDataValue;
import java.util.ArrayList;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0005H\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderServiceToDomainDynamicDataMapperImpl;", "Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderServerToDomainDynamicDataMapper;", "<init>", "()V", "map", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderDynamicDataKey;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGenieDayDynamicDataValue;", "input", "", "Lcom/disney/wdpro/recommender/services/model/dynamic_data/RecommenderDynamicDataValue;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderServiceToDomainDynamicDataMapperImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderServiceToDomainDynamicDataMapperImpl.kt\ncom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderServiceToDomainDynamicDataMapperImpl\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 EnumUtil.kt\ncom/disney/wdpro/support/util/EnumUtilKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,25:1\n126#2:26\n153#2,2:27\n155#2:39\n4#3:29\n5#3:31\n6#3:33\n4#3:34\n5#3:36\n6#3:38\n1400#4:30\n1401#4:32\n1400#4:35\n1401#4:37\n*S KotlinDebug\n*F\n+ 1 RecommenderServiceToDomainDynamicDataMapperImpl.kt\ncom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderServiceToDomainDynamicDataMapperImpl\n*L\n15#1:26\n15#1:27,2\n15#1:39\n16#1:29\n16#1:31\n16#1:33\n18#1:34\n18#1:36\n18#1:38\n16#1:30\n16#1:32\n18#1:35\n18#1:37\n*E\n"})
public final class RecommenderServiceToDomainDynamicDataMapperImpl implements RecommenderServerToDomainDynamicDataMapper {
    public static final int $stable = 0;

    @Inject
    public RecommenderServiceToDomainDynamicDataMapperImpl() {
    }

    @NotNull
    public Map<RecommenderDynamicDataKey, RecommenderGenieDayDynamicDataValue> map(@NotNull Map<String, RecommenderDynamicDataValue> input) {
        Enum r8;
        Intrinsics.checkNotNullParameter(input, "input");
        ArrayList arrayList = new ArrayList(input.size());
        for (Map.Entry<String, RecommenderDynamicDataValue> entry : input.entrySet()) {
            String key = entry.getKey();
            Enum[] enumArr = (Enum[]) RecommenderDynamicDataKey.class.getEnumConstants();
            Enum r4 = null;
            if (enumArr == null) {
                r8 = null;
                break;
            }
            int length = enumArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    r8 = null;
                    break;
                }
                r8 = enumArr[i];
                if (StringsKt.equals(r8.name(), key, true)) {
                    break;
                }
                i++;
            }
            RecommenderDynamicDataKey recommenderDynamicDataKey = (RecommenderDynamicDataKey) r8;
            if (recommenderDynamicDataKey == null) {
                recommenderDynamicDataKey = RecommenderDynamicDataKey.UNKNOWN;
            }
            String string = entry.getValue().getType().toString();
            Enum[] enumArr2 = (Enum[]) RecommenderGenieDayDynamicDataValue.DynamicValueType.class.getEnumConstants();
            if (enumArr2 != null) {
                for (Enum r7 : enumArr2) {
                    if (StringsKt.equals(r7.name(), string, true)) {
                        r4 = r7;
                        break;
                    }
                }
            }
            RecommenderGenieDayDynamicDataValue.DynamicValueType dynamicValueType = (RecommenderGenieDayDynamicDataValue.DynamicValueType) r4;
            if (dynamicValueType == null) {
                dynamicValueType = RecommenderGenieDayDynamicDataValue.DynamicValueType.UNKNOWN;
            }
            String value = entry.getValue().getValue();
            if (value == null) {
                value = "";
            }
            arrayList.add(TuplesKt.to(recommenderDynamicDataKey, new RecommenderGenieDayDynamicDataValue(dynamicValueType, value)));
        }
        return MapsKt.toMap(arrayList);
    }
}
