package kotlinx.p000serialization.json.internal;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.p000serialization.descriptors.SerialDescriptor;
import kotlinx.p000serialization.json.Json;
import kotlinx.p000serialization.json.JsonElement;
import kotlinx.p000serialization.json.JsonElementKt;
import kotlinx.p000serialization.json.JsonObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
final class JsonTreeMapDecoder extends JsonTreeDecoder {
    private final List keys;
    private int position;
    private final int size;
    private final JsonObject value;

    @Override // kotlinx.p000serialization.json.internal.JsonTreeDecoder, kotlinx.p000serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.p000serialization.internal.TaggedDecoder, kotlinx.p000serialization.encoding.CompositeDecoder
    public void endStructure(SerialDescriptor serialDescriptor) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "descriptor");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonTreeMapDecoder(Json json, JsonObject jsonObject) {
        super(json, jsonObject, null, null, 12, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(jsonObject, "value");
        this.value = jsonObject;
        List list = CollectionsKt.toList(getValue().keySet());
        this.keys = list;
        this.size = list.size() * 2;
        this.position = -1;
    }

    @Override // kotlinx.p000serialization.json.internal.JsonTreeDecoder, kotlinx.p000serialization.json.internal.AbstractJsonTreeDecoder
    public JsonObject getValue() {
        return this.value;
    }

    @Override // kotlinx.p000serialization.json.internal.JsonTreeDecoder, kotlinx.p000serialization.internal.NamedValueDecoder
    protected String elementName(SerialDescriptor serialDescriptor, int i) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "descriptor");
        return (String) this.keys.get(i / 2);
    }

    @Override // kotlinx.p000serialization.json.internal.JsonTreeDecoder, kotlinx.p000serialization.encoding.CompositeDecoder
    public int decodeElementIndex(SerialDescriptor serialDescriptor) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "descriptor");
        int i = this.position;
        if (i >= this.size - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.position = i2;
        return i2;
    }

    @Override // kotlinx.p000serialization.json.internal.JsonTreeDecoder, kotlinx.p000serialization.json.internal.AbstractJsonTreeDecoder
    protected JsonElement currentElement(String str) {
        Intrinsics.checkNotNullParameter(str, "tag");
        return this.position % 2 == 0 ? JsonElementKt.JsonPrimitive(str) : (JsonElement) MapsKt.getValue(getValue(), str);
    }
}
