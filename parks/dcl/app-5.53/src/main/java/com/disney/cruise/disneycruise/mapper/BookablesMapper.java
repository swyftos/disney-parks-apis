package com.disney.cruise.disneycruise.mapper;

import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.home.HomeScreenContent;
import com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BookablesMapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/cruise/disneycruise/mapper/BookablesMapper;", "", "<init>", "()V", "getTemplate", "Lcom/go/disney/disneycruise/onboard/data/futurecruisecontent/model/Template;", "model", "", "getBookable", "Lcom/go/disney/disneycruise/home/HomeScreenContent$Bookables;", "Lcom/google/gson/JsonArray;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nBookablesMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookablesMapper.kt\ncom/disney/cruise/disneycruise/mapper/BookablesMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,35:1\n1#2:36\n*E\n"})
public final class BookablesMapper {
    public final Template getTemplate(String model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Template template = new Template();
        template.setId(10102);
        template.setCode("00000038");
        template.setName("HomeScreenContent.Bookables");
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(model);
        template.setSections(jsonArray);
        return template;
    }

    public final HomeScreenContent.Bookables getBookable(JsonArray model) {
        if (model != null && model.size() > 0) {
            Object objFromJson = GsonInstrumentation.fromJson(new Gson(), model.get(0).getAsString(), HomeScreenContent.Bookables.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (HomeScreenContent.Bookables) objFromJson;
        }
        return new HomeScreenContent.Bookables("", new ArrayList());
    }
}
