package com.disney.cruise.disneycruise.db.converters;

import com.disney.cruise.disneycruise.model.BookableCta;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
@Instrumented
public class CtaTypeConverter {
    public static String ctaListToString(List<BookableCta> bookableCtas) {
        return GsonInstrumentation.toJson(new Gson(), bookableCtas);
    }

    public static List<BookableCta> stringToCtaList(String object) {
        return (List) GsonInstrumentation.fromJson(new Gson(), object, new TypeToken<List<BookableCta>>() { // from class: com.disney.cruise.disneycruise.db.converters.CtaTypeConverter.1
        }.getType());
    }
}
