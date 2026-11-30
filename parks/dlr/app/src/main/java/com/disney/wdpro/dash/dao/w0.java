package com.disney.wdpro.dash.dao;

import com.disney.wdpro.facility.dto.DscribeDeeplinkDTO;
import com.disney.wdpro.facility.dto.SearchSuggestionDTO;
import com.disney.wdpro.facility.model.SearchSuggestion;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dash/dao/w0;", "Lcom/fasterxml/jackson/databind/JsonDeserializer;", "Lcom/disney/wdpro/facility/model/SearchSuggestion;", "<init>", "()V", "Lcom/disney/wdpro/facility/dto/SearchSuggestionDTO;", "input", "b", "(Lcom/disney/wdpro/facility/dto/SearchSuggestionDTO;)Lcom/disney/wdpro/facility/model/SearchSuggestion;", "Lcom/fasterxml/jackson/core/JsonParser;", "p", "Lcom/fasterxml/jackson/databind/DeserializationContext;", "ctxt", "a", "(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Lcom/disney/wdpro/facility/model/SearchSuggestion;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class w0 extends JsonDeserializer<SearchSuggestion> {
    private final SearchSuggestion b(SearchSuggestionDTO input) {
        SearchSuggestionDTO.SearchSuggestionSectionDTO sections = input.getSections();
        String str = null;
        String str2 = sections != null ? sections.searchterm : null;
        SearchSuggestionDTO.SearchSuggestionSectionDTO sections2 = input.getSections();
        String str3 = sections2 != null ? sections2.title : null;
        SearchSuggestionDTO.SuggestionConfigurationDTO configurations = input.getConfigurations();
        String str4 = configurations != null ? configurations.minappversion : null;
        List deepLinks = input.getDeepLinks();
        DscribeDeeplinkDTO dscribeDeeplinkDTO = deepLinks != null ? (DscribeDeeplinkDTO) CollectionsKt.getOrNull(deepLinks, 0) : null;
        if (dscribeDeeplinkDTO != null) {
            str = dscribeDeeplinkDTO.href;
            str3 = dscribeDeeplinkDTO.title;
        }
        return new SearchSuggestion(str2, str3, str4, str);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SearchSuggestion deserialize(@NotNull JsonParser p, @Nullable DeserializationContext ctxt) {
        Intrinsics.checkNotNullParameter(p, "p");
        SearchSuggestionDTO searchSuggestionDTO = (SearchSuggestionDTO) p.readValueAs(SearchSuggestionDTO.class);
        Intrinsics.checkNotNull(searchSuggestionDTO);
        return b(searchSuggestionDTO);
    }
}
