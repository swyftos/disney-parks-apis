package com.disney.wdpro.service.model.serializer;

import com.disney.wdpro.service.model.dining.AddOnProduct;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class AddOnProductSerializer implements JsonSerializer<List<AddOnProduct>> {
    public JsonElement serialize(List<AddOnProduct> list, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonArray jsonArray = new JsonArray();
        for (AddOnProduct addOnProduct : list) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("id", addOnProduct.getId());
            jsonObject.addProperty("quantity", Integer.valueOf(addOnProduct.getQuantity()));
            jsonArray.add(jsonObject);
        }
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.add("addOns", jsonArray);
        return jsonObject2;
    }
}
