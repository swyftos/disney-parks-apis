package com.go.disney.disneycruise.data.content.model;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class Ship implements Serializable {

    @SerializedName("images")
    private Map<Integer, ShipDeck> decks;

    @SerializedName("maxDecks")
    private String maxDecks;

    @SerializedName("minDecks")
    private String minDecks;

    @SerializedName(AppMeasurementSdk.ConditionalUserProperty.NAME)
    private String name;

    public String getName() {
        return this.name;
    }

    public String getMaxDecks() {
        return this.maxDecks;
    }

    public String getMinDecks() {
        return this.minDecks;
    }

    public List<ShipDeck> getDecks() {
        final ArrayList arrayList = new ArrayList();
        Map<Integer, ShipDeck> map = this.decks;
        if (map != null) {
            map.forEach(new BiConsumer() { // from class: com.go.disney.disneycruise.data.content.model.Ship$$ExternalSyntheticLambda0
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    Ship.$r8$lambda$Z1PKopCr1TRifP_WXBQGIAFWOzQ(arrayList, (Integer) obj, (ShipDeck) obj2);
                }
            });
        }
        return arrayList;
    }

    public static /* synthetic */ void $r8$lambda$Z1PKopCr1TRifP_WXBQGIAFWOzQ(List list, Integer num, ShipDeck shipDeck) {
        shipDeck.setNumber(num.intValue());
        list.add(shipDeck);
    }

    public boolean isNullOrEmpty() {
        String str = this.name;
        if (str == null || this.maxDecks == null || this.minDecks == null || this.decks == null) {
            return true;
        }
        return str.isEmpty() && this.maxDecks.isEmpty() && this.minDecks.isEmpty() && this.decks.isEmpty();
    }
}
