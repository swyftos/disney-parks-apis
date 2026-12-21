package com.twilio.conversations.content;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.twilio.util.InternalUtilsKt;
import com.twilio.voice.EventKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Serializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/twilio/conversations/content/ContentActionSerializer;", "Lkotlinx/serialization/KSerializer;", "Lcom/twilio/conversations/content/ContentData$Action;", "<init>", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", EventKeys.VALUE_KEY, "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSerializers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Serializers.kt\ncom/twilio/conversations/content/ContentActionSerializer\n+ 2 Json.kt\nkotlinx/serialization/json/JsonKt\n*L\n1#1,90:1\n222#2:91\n222#2:92\n222#2:93\n*S KotlinDebug\n*F\n+ 1 Serializers.kt\ncom/twilio/conversations/content/ContentActionSerializer\n*L\n78#1:91\n81#1:92\n84#1:93\n*E\n"})
public final class ContentActionSerializer implements KSerializer<ContentData.Action> {
    public static final ContentActionSerializer INSTANCE = new ContentActionSerializer();
    private static final SerialDescriptor descriptor = JsonObject.Companion.serializer().getDescriptor();

    private ContentActionSerializer() {
    }

    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public Void serialize(Encoder encoder, ContentData.Action value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, EventKeys.VALUE_KEY);
        throw new IllegalStateException("Never used");
    }

    /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
    public ContentData.Action m2245deserialize(Decoder decoder) {
        JsonPrimitive jsonPrimitive;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        JsonObject jsonObject = (JsonObject) decoder.decodeSerializableValue(JsonObject.Companion.serializer());
        JsonElement jsonElement = (JsonElement) jsonObject.get(AnalyticsAttribute.TYPE_ATTRIBUTE);
        String content = (jsonElement == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? null : jsonPrimitive.getContent();
        if (content != null) {
            int iHashCode = content.hashCode();
            if (iHashCode != -697999912) {
                if (iHashCode != 84303) {
                    if (iHashCode == 40276826 && content.equals("PHONE_NUMBER")) {
                        Json json = InternalUtilsKt.getJson();
                        json.getSerializersModule();
                        return ContentData.Action.Phone.copy$default((ContentData.Action.Phone) json.decodeFromJsonElement(ContentData.Action.Phone.INSTANCE.serializer(), jsonObject), null, null, String.valueOf(jsonObject), 3, null);
                    }
                } else if (content.equals("URL")) {
                    Json json2 = InternalUtilsKt.getJson();
                    json2.getSerializersModule();
                    return ContentData.Action.Url.copy$default((ContentData.Action.Url) json2.decodeFromJsonElement(ContentData.Action.Url.INSTANCE.serializer(), jsonObject), null, null, String.valueOf(jsonObject), 3, null);
                }
            } else if (content.equals("QUICK_REPLY")) {
                Json json3 = InternalUtilsKt.getJson();
                json3.getSerializersModule();
                return ContentData.Action.Reply.copy$default((ContentData.Action.Reply) json3.decodeFromJsonElement(ContentData.Action.Reply.INSTANCE.serializer(), jsonObject), null, null, 0L, String.valueOf(jsonObject), 7, null);
            }
        }
        return new ContentData.Action.Other(String.valueOf(jsonObject));
    }
}
