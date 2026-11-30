package hp;

import com.disney.wdpro.facility.dto.DpaModuleDTO;
import com.disney.wdpro.facility.dto.DscribeDeeplinkDTO;
import com.disney.wdpro.facility.dto.DscribeMediaDTO;
import com.disney.wdpro.facility.model.CardCTA;
import com.disney.wdpro.facility.model.DpaCardItem;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lhp/u0;", "Lcom/fasterxml/jackson/databind/JsonDeserializer;", "Lcom/disney/wdpro/facility/model/DpaCardItem;", "<init>", "()V", "Lcom/disney/wdpro/facility/dto/DpaModuleDTO;", "input", "b", "(Lcom/disney/wdpro/facility/dto/DpaModuleDTO;)Lcom/disney/wdpro/facility/model/DpaCardItem;", "Lcom/fasterxml/jackson/core/JsonParser;", "p", "Lcom/fasterxml/jackson/databind/DeserializationContext;", "ctxt", "a", "(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Lcom/disney/wdpro/facility/model/DpaCardItem;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBDisneyPremierAccessDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBDisneyPremierAccessDAO.kt\ncom/disney/wdpro/dash/dao/DpaCardDeserializer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,97:1\n1193#2,2:98\n1267#2,4:100\n1193#2,2:104\n1267#2,4:106\n*S KotlinDebug\n*F\n+ 1 CBDisneyPremierAccessDAO.kt\ncom/disney/wdpro/dash/dao/DpaCardDeserializer\n*L\n72#1:98,2\n72#1:100,4\n76#1:104,2\n76#1:106,4\n*E\n"})
public final class u0 extends JsonDeserializer<DpaCardItem> {
    private final DpaCardItem b(DpaModuleDTO input) {
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        String str;
        String str2;
        String str3;
        String str4 = input.id;
        DpaModuleDTO.DpaModuleConfigurationDTO configurations = input.getConfigurations();
        String str5 = configurations != null ? configurations.minappversion : null;
        DpaModuleDTO.DpaModuleConfigurationDTO configurations2 = input.getConfigurations();
        String str6 = configurations2 != null ? configurations2.analyticsListValue : null;
        DpaModuleDTO.DpaModuleConfigurationDTO configurations3 = input.getConfigurations();
        String str7 = configurations3 != null ? configurations3.visibletoall : null;
        DpaModuleDTO.DpaModuleConfigurationDTO configurations4 = input.getConfigurations();
        String str8 = configurations4 != null ? configurations4.templateId : null;
        DpaModuleDTO.DpaModuleSectionDTO sections = input.getSections();
        String str9 = sections != null ? sections.accessibilityCopy : null;
        DpaModuleDTO.DpaModuleSectionDTO sections2 = input.getSections();
        String str10 = sections2 != null ? sections2.title : null;
        DpaModuleDTO.DpaModuleSectionDTO sections3 = input.getSections();
        String str11 = sections3 != null ? sections3.subtitle : null;
        DpaModuleDTO.DpaModuleConfigurationDTO configurations5 = input.getConfigurations();
        String str12 = configurations5 != null ? configurations5.moduleOrderingId : null;
        List<DscribeDeeplinkDTO> deepLinks = input.getDeepLinks();
        if (deepLinks != null) {
            List<DscribeDeeplinkDTO> list = deepLinks;
            linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (DscribeDeeplinkDTO dscribeDeeplinkDTO : list) {
                String str13 = dscribeDeeplinkDTO.id;
                Pair pair = TuplesKt.to(str13, new CardCTA(null, dscribeDeeplinkDTO.href, str13, dscribeDeeplinkDTO.title, dscribeDeeplinkDTO.analyticsLinkId));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
        } else {
            linkedHashMap = null;
        }
        List<DscribeMediaDTO> media = input.getMedia();
        if (media != null) {
            List<DscribeMediaDTO> list2 = media;
            linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
            for (DscribeMediaDTO dscribeMediaDTO : list2) {
                Pair pair2 = TuplesKt.to(dscribeMediaDTO.id, dscribeMediaDTO.getUrl());
                linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
            }
        } else {
            linkedHashMap2 = null;
        }
        CardCTA cardCTA = linkedHashMap != null ? (CardCTA) linkedHashMap.get("primaryCta") : null;
        CardCTA cardCTA2 = linkedHashMap != null ? (CardCTA) linkedHashMap.get("secondaryCta") : null;
        CardCTA cardCTA3 = linkedHashMap != null ? (CardCTA) linkedHashMap.get("moduleCta") : null;
        String str14 = linkedHashMap2 != null ? (String) linkedHashMap2.get("cardGif") : null;
        if (linkedHashMap2 != null) {
            str = str11;
            String str15 = str14;
            str3 = (String) linkedHashMap2.get("cardImage");
            str2 = str15;
        } else {
            str = str11;
            str2 = str14;
            str3 = null;
        }
        return new DpaCardItem(str4, str5, str6, str7, str9, str10, str, cardCTA, cardCTA2, cardCTA3, str2, str3, str8, str12);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DpaCardItem deserialize(JsonParser p, DeserializationContext ctxt) {
        Intrinsics.checkNotNullParameter(p, "p");
        DpaModuleDTO dpaModuleDTO = (DpaModuleDTO) p.readValueAs(DpaModuleDTO.class);
        Intrinsics.checkNotNull(dpaModuleDTO);
        return b(dpaModuleDTO);
    }
}
