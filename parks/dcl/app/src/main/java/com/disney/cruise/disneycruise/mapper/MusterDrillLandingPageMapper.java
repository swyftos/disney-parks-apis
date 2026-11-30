package com.disney.cruise.disneycruise.mapper;

import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template;
import com.google.gson.JsonArray;
import com.inmobile.MMEConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MusterDrillLandingPageMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/disney/cruise/disneycruise/mapper/MusterDrillLandingPageMapper;", "", "<init>", "()V", "getTemplate", "Lcom/go/disney/disneycruise/onboard/data/futurecruisecontent/model/Template;", MMEConstants.ML_MODEL, "", "getLandingPage", "Lcom/google/gson/JsonArray;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMusterDrillLandingPageMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MusterDrillLandingPageMapper.kt\ncom/disney/cruise/disneycruise/mapper/MusterDrillLandingPageMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,29:1\n1#2:30\n*E\n"})
public final class MusterDrillLandingPageMapper {
    public final Template getTemplate(String model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Template template = new Template();
        template.setId(10104);
        template.setCode("00000038");
        template.setName(AnalyticsConstants.LANDING_PAGE_ENTITY_TYPE);
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(model);
        template.setSections(jsonArray);
        return template;
    }

    public final String getLandingPage(JsonArray model) {
        if (model != null && model.size() > 0) {
            String asString = model.get(0).getAsString();
            Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
            return asString;
        }
        return "";
    }
}
