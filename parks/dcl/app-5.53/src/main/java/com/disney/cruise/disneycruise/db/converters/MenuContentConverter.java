package com.disney.cruise.disneycruise.db.converters;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.feature.menu.model.MenuHeroImage;
import com.disney.cruise.disneycruise.feature.menu.model.MultiplePricing;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: MenuContentConverter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007J\u001a\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0007J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007J\u0014\u0010\r\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0007¨\u0006\u000f"}, d2 = {"Lcom/disney/cruise/disneycruise/db/converters/MenuContentConverter;", "", "<init>", "()V", "fromMultiplePricingString", "", "Lcom/disney/cruise/disneycruise/feature/menu/model/MultiplePricing;", "value", "", "fromMultiplePricingList", "list", "fromMenuHeroImageString", "Lcom/disney/cruise/disneycruise/feature/menu/model/MenuHeroImage;", "fromMenuHeroImageObject", "menuHeroImage", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class MenuContentConverter {
    public final List<MultiplePricing> fromMultiplePricingString(String value) {
        if (value == null) {
            return CollectionsKt.emptyList();
        }
        return (List) GsonInstrumentation.fromJson(new Gson(), value, new TypeToken<List<? extends MultiplePricing>>() { // from class: com.disney.cruise.disneycruise.db.converters.MenuContentConverter$fromMultiplePricingString$listType$1
        }.getType());
    }

    public final String fromMultiplePricingList(List<MultiplePricing> list) {
        if (list == null) {
            return "";
        }
        return GsonInstrumentation.toJson(new Gson(), list);
    }

    public final MenuHeroImage fromMenuHeroImageString(String value) {
        if (value == null) {
            return null;
        }
        return (MenuHeroImage) GsonInstrumentation.fromJson(new Gson(), value, new TypeToken<MenuHeroImage>() { // from class: com.disney.cruise.disneycruise.db.converters.MenuContentConverter$fromMenuHeroImageString$listType$1
        }.getType());
    }

    public final String fromMenuHeroImageObject(MenuHeroImage menuHeroImage) {
        if (menuHeroImage == null) {
            return "";
        }
        return GsonInstrumentation.toJson(new Gson(), menuHeroImage);
    }
}
