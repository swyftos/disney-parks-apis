package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.JSONUtils;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class StateMetadata {
    private static final String JSON_KEY_ENTRIES = "entries";
    private static final String LOG_SOURCE = "StateMetadata";
    private final JSONObject metadataPayload = new JSONObject();

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    StateMetadata(Map<String, StoreResponsePayload> map) {
        if (map == null) {
            Log.debug("Edge", LOG_SOURCE, "Cannot init StateMetadata, payloadMap is null.", new Object[0]);
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<StoreResponsePayload> it = map.values().iterator();
        while (it.hasNext()) {
            JSONObject jsonObject = it.next().toJsonObject();
            if (jsonObject != null) {
                jsonObject.remove("expiryDate");
                jSONArray.put(jsonObject);
            }
        }
        try {
            if (jSONArray.length() != 0) {
                this.metadataPayload.put(JSON_KEY_ENTRIES, jSONArray);
            }
        } catch (JSONException e) {
            Log.debug("Edge", LOG_SOURCE, "Could not add payload array to entries: %s", e.getLocalizedMessage());
        }
    }

    Map<String, Object> toObjectMap() {
        try {
            return JSONUtils.toMap(this.metadataPayload);
        } catch (JSONException e) {
            Log.debug("Edge", LOG_SOURCE, "Unable to create Object map for StateMetadata due to JSONException: %s", e.getLocalizedMessage());
            return null;
        }
    }
}
