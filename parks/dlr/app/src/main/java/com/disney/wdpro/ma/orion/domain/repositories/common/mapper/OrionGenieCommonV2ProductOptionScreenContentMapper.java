package com.disney.wdpro.ma.orion.domain.repositories.common.mapper;

import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.orion.domain.repositories.common.model.OrionCommonScreenContent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0005H\u0086\u0002¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/common/mapper/OrionGenieCommonV2ProductOptionScreenContentMapper;", "", "<init>", "()V", "invoke", "", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/model/OrionCommonScreenContent$OrionGenieCommonV2ProductOptionScreenContent;", "optionsMap", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionGenieCommonV2ProductOptionScreenContent;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionCommonScreenContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionCommonScreenContentMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/common/mapper/OrionGenieCommonV2ProductOptionScreenContentMapper\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,81:1\n463#2:82\n413#2:83\n1252#3,4:84\n*S KotlinDebug\n*F\n+ 1 OrionCommonScreenContentMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/common/mapper/OrionGenieCommonV2ProductOptionScreenContentMapper\n*L\n73#1:82\n73#1:83\n73#1:84,4\n*E\n"})
public final class OrionGenieCommonV2ProductOptionScreenContentMapper {
    @Inject
    public OrionGenieCommonV2ProductOptionScreenContentMapper() {
    }

    @NotNull
    public final Map<String, OrionCommonScreenContent.OrionGenieCommonV2ProductOptionScreenContent> invoke(@NotNull Map<String, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent> optionsMap) {
        Intrinsics.checkNotNullParameter(optionsMap, "optionsMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(optionsMap.size()));
        Iterator<T> it = optionsMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), new OrionCommonScreenContent.OrionGenieCommonV2ProductOptionScreenContent(((OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent) entry.getValue()).getName(), ((OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent) entry.getValue()).getDescription(), ((OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent) entry.getValue()).getAsset()));
        }
        return linkedHashMap;
    }
}
