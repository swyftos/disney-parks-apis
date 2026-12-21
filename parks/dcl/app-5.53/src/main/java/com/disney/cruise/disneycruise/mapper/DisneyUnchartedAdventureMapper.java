package com.disney.cruise.disneycruise.mapper;

import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template;
import com.google.gson.JsonArray;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DisneyUnchartedAdventureMapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/disney/cruise/disneycruise/mapper/DisneyUnchartedAdventureMapper;", "", "<init>", "()V", "getTemplate", "Lcom/go/disney/disneycruise/onboard/data/futurecruisecontent/model/Template;", "model", "", "getDisneyUnchartedAdventure", "Lcom/google/gson/JsonArray;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDisneyUnchartedAdventureMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyUnchartedAdventureMapper.kt\ncom/disney/cruise/disneycruise/mapper/DisneyUnchartedAdventureMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,31:1\n1#2:32\n*E\n"})
public final class DisneyUnchartedAdventureMapper {
    public final Template getTemplate(String model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Template template = new Template();
        template.setId(10106);
        template.setCode("00000038");
        template.setName("HomeScreenContent.DisneyUnchartedAdventure");
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(model);
        template.setSections(jsonArray);
        return template;
    }

    public final String getDisneyUnchartedAdventure(JsonArray model) {
        if (model != null && model.size() > 0) {
            String asString = model.get(0).getAsString();
            Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
            return asString;
        }
        return "";
    }
}
