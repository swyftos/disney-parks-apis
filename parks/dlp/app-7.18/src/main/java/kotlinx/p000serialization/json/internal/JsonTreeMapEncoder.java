package kotlinx.p000serialization.json.internal;

import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.p000serialization.json.Json;
import kotlinx.p000serialization.json.JsonArray;
import kotlinx.p000serialization.json.JsonArraySerializer;
import kotlinx.p000serialization.json.JsonElement;
import kotlinx.p000serialization.json.JsonObject;
import kotlinx.p000serialization.json.JsonObjectSerializer;
import kotlinx.p000serialization.json.JsonPrimitive;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
final class JsonTreeMapEncoder extends JsonTreeEncoder {
    private boolean isKey;
    private String tag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonTreeMapEncoder(Json json, Function1 function1) {
        super(json, function1);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(function1, "nodeConsumer");
        this.isKey = true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // kotlinx.p000serialization.json.internal.JsonTreeEncoder, kotlinx.p000serialization.json.internal.AbstractJsonTreeEncoder
    public void putElement(String str, JsonElement jsonElement) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(jsonElement, "element");
        if (this.isKey) {
            if (jsonElement instanceof JsonPrimitive) {
                this.tag = ((JsonPrimitive) jsonElement).getContent();
                this.isKey = false;
                return;
            } else {
                if (jsonElement instanceof JsonObject) {
                    throw JsonExceptionsKt.InvalidKeyKindException(JsonObjectSerializer.INSTANCE.getDescriptor());
                }
                if (!(jsonElement instanceof JsonArray)) {
                    throw new NoWhenBranchMatchedException();
                }
                throw JsonExceptionsKt.InvalidKeyKindException(JsonArraySerializer.INSTANCE.getDescriptor());
            }
        }
        Map content = getContent();
        String str2 = this.tag;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tag");
            str2 = null;
        }
        content.put(str2, jsonElement);
        this.isKey = true;
    }

    @Override // kotlinx.p000serialization.json.internal.JsonTreeEncoder, kotlinx.p000serialization.json.internal.AbstractJsonTreeEncoder
    public JsonElement getCurrent() {
        return new JsonObject(getContent());
    }
}
