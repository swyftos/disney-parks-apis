package com.disney.wdpro.dash.dao;

import android.content.Context;
import com.disney.wdpro.facility.dto.DscribeDeeplinkDTO;
import com.disney.wdpro.facility.dto.DscribeMediaDTO;
import com.disney.wdpro.facility.dto.FeaturedHappeningModuleDTO;
import com.disney.wdpro.facility.model.CardCTA;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FeaturedHappeningItem;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dash/dao/t0;", "Lcom/fasterxml/jackson/databind/JsonDeserializer;", "Lcom/disney/wdpro/facility/model/FeaturedHappeningItem;", "Lyn/l;", "facilityRepository", "Landroid/content/Context;", "context", "<init>", "(Lyn/l;Landroid/content/Context;)V", "Lcom/disney/wdpro/facility/dto/FeaturedHappeningModuleDTO;", "input", "c", "(Lcom/disney/wdpro/facility/dto/FeaturedHappeningModuleDTO;)Lcom/disney/wdpro/facility/model/FeaturedHappeningItem;", "", "facilityId", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/fasterxml/jackson/core/JsonParser;", "p", "Lcom/fasterxml/jackson/databind/DeserializationContext;", "ctxt", "b", "(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Lcom/disney/wdpro/facility/model/FeaturedHappeningItem;", "Lyn/l;", "Landroid/content/Context;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBFeatureHappeningDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBFeatureHappeningDAO.kt\ncom/disney/wdpro/dash/dao/FeaturedHappeningDeserializer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,110:1\n1193#2,2:111\n1267#2,4:113\n*S KotlinDebug\n*F\n+ 1 CBFeatureHappeningDAO.kt\ncom/disney/wdpro/dash/dao/FeaturedHappeningDeserializer\n*L\n92#1:111,2\n92#1:113,4\n*E\n"})
public final class t0 extends JsonDeserializer<FeaturedHappeningItem> {

    @NotNull
    private final Context context;

    @NotNull
    private final yn.l facilityRepository;

    public t0(@NotNull yn.l lVar, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(context, "context");
        this.facilityRepository = lVar;
        this.context = context;
    }

    private final String a(String facilityId) {
        return com.disney.wdpro.commons.deeplink.q.DETAIL.getLink() + "?facilityId=" + facilityId;
    }

    private final FeaturedHappeningItem c(FeaturedHappeningModuleDTO input) {
        LinkedHashMap linkedHashMap;
        DscribeMediaDTO dscribeMediaDTO;
        FeaturedHappeningModuleDTO.FeaturedHappeningSectionDTO sections = input.getSections();
        String url = null;
        String str = sections != null ? sections.facilityId : null;
        if (str != null) {
            Facility facilityFindWithId = this.facilityRepository.findWithId(str);
            if (facilityFindWithId == null) {
                return null;
            }
            FeaturedHappeningModuleDTO.FeaturedHappeningConfigurationDTO configurations = input.getConfigurations();
            return new FeaturedHappeningItem(configurations != null ? configurations.minappversion : null, str, facilityFindWithId.getName(), "", new CardCTA((JsonNode) null, a(str), "cardcta", this.context.getString(com.disney.wdpro.dash.f.learn_more)), (CardCTA) null, new CardCTA((JsonNode) null, a(str), "secondarycta", this.context.getString(com.disney.wdpro.dash.f.learn_more)), facilityFindWithId.getDetailImageUrl());
        }
        List deepLinks = input.getDeepLinks();
        if (deepLinks != null) {
            List<DscribeDeeplinkDTO> list = deepLinks;
            linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (DscribeDeeplinkDTO dscribeDeeplinkDTO : list) {
                String str2 = dscribeDeeplinkDTO.id;
                Pair pair = TuplesKt.to(str2, new CardCTA((JsonNode) null, dscribeDeeplinkDTO.href, str2, dscribeDeeplinkDTO.title));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
        } else {
            linkedHashMap = null;
        }
        FeaturedHappeningModuleDTO.FeaturedHappeningConfigurationDTO configurations2 = input.getConfigurations();
        String str3 = configurations2 != null ? configurations2.minappversion : null;
        FeaturedHappeningModuleDTO.FeaturedHappeningSectionDTO sections2 = input.getSections();
        String str4 = sections2 != null ? sections2.facilityId : null;
        FeaturedHappeningModuleDTO.FeaturedHappeningSectionDTO sections3 = input.getSections();
        String str5 = sections3 != null ? sections3.title : null;
        FeaturedHappeningModuleDTO.FeaturedHappeningSectionDTO sections4 = input.getSections();
        String str6 = sections4 != null ? sections4.subtitle : null;
        CardCTA cardCTA = linkedHashMap != null ? (CardCTA) linkedHashMap.get("cardcta") : null;
        CardCTA cardCTA2 = linkedHashMap != null ? (CardCTA) linkedHashMap.get("primarycta") : null;
        CardCTA cardCTA3 = linkedHashMap != null ? (CardCTA) linkedHashMap.get("secondarycta") : null;
        List media = input.getMedia();
        if (media != null && (dscribeMediaDTO = (DscribeMediaDTO) media.get(0)) != null) {
            url = dscribeMediaDTO.getUrl();
        }
        return new FeaturedHappeningItem(str3, str4, str5, str6, cardCTA, cardCTA2, cardCTA3, url);
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FeaturedHappeningItem deserialize(@NotNull JsonParser p, @Nullable DeserializationContext ctxt) {
        Intrinsics.checkNotNullParameter(p, "p");
        FeaturedHappeningModuleDTO featuredHappeningModuleDTO = (FeaturedHappeningModuleDTO) p.readValueAs(FeaturedHappeningModuleDTO.class);
        Intrinsics.checkNotNull(featuredHappeningModuleDTO);
        return c(featuredHappeningModuleDTO);
    }
}
