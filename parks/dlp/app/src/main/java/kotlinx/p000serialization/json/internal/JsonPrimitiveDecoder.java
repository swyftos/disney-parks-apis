package kotlinx.p000serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.p000serialization.descriptors.SerialDescriptor;
import kotlinx.p000serialization.json.Json;
import kotlinx.p000serialization.json.JsonElement;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes6.dex */
final class JsonPrimitiveDecoder extends AbstractJsonTreeDecoder {
    private final JsonElement value;

    @Override // kotlinx.p000serialization.encoding.CompositeDecoder
    public int decodeElementIndex(SerialDescriptor serialDescriptor) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "descriptor");
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonPrimitiveDecoder(Json json, JsonElement jsonElement) {
        super(json, jsonElement, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(jsonElement, "value");
        this.value = jsonElement;
        pushTag(TreeJsonEncoderKt.PRIMITIVE_TAG);
    }

    @Override // kotlinx.p000serialization.json.internal.AbstractJsonTreeDecoder
    public JsonElement getValue() {
        return this.value;
    }

    @Override // kotlinx.p000serialization.json.internal.AbstractJsonTreeDecoder
    protected JsonElement currentElement(String str) {
        Intrinsics.checkNotNullParameter(str, "tag");
        if (str != TreeJsonEncoderKt.PRIMITIVE_TAG) {
            throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag");
        }
        return getValue();
    }
}
