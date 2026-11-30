package com.disney.wdpro.dash.dao;

import com.disney.wdpro.facility.dto.SearchSuggestionData;
import com.disney.wdpro.facility.model.SearchSuggestion;
import com.fasterxml.jackson.databind.module.SimpleModule;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0010\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dash/dao/x0;", "Lcom/disney/wdpro/dash/util/h;", "Lcom/disney/wdpro/facility/dto/SearchSuggestionData;", "<init>", "()V", "Lcom/fasterxml/jackson/databind/module/SimpleModule;", "module", "", "a", "(Lcom/fasterxml/jackson/databind/module/SimpleModule;)V", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class x0 extends com.disney.wdpro.dash.util.h<SearchSuggestionData> {
    public x0() {
        super(SearchSuggestionData.class);
    }

    @Override // com.disney.wdpro.dash.util.h
    public void a(@NotNull SimpleModule module) {
        Intrinsics.checkNotNullParameter(module, "module");
        module.addDeserializer(SearchSuggestion.class, new w0());
    }
}
