package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import com.squareup.moshi.internal.Util;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message_StaticContentMessageJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0018\u001a\u00020\nH\u0016J\u0010\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u001a\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u000e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00120\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message_StaticContentMessageJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$StaticContentMessage;", "moshi", "Lcom/squareup/moshi/Moshi;", "<init>", "(Lcom/squareup/moshi/Moshi;)V", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "", "nullableStringAdapter", "staticContentFormatAdapter", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat;", "nullableMapOfStringAnyAdapter", "", "", "nullableListOfSessionContextPayloadAdapter", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$SessionContextPayload;", "nullableBooleanAdapter", "", "constructorRef", "Ljava/lang/reflect/Constructor;", "toString", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends JsonAdapter<Message.StaticContentMessage> {

    @Nullable
    private volatile Constructor<Message.StaticContentMessage> constructorRef;

    @NotNull
    private final JsonAdapter<Boolean> nullableBooleanAdapter;

    @NotNull
    private final JsonAdapter<List<EntryPayload.SessionContextPayload>> nullableListOfSessionContextPayloadAdapter;

    @NotNull
    private final JsonAdapter<Map<String, Object>> nullableMapOfStringAnyAdapter;

    @NotNull
    private final JsonAdapter<String> nullableStringAdapter;

    @NotNull
    private final JsonReader.Options options;

    @NotNull
    private final JsonAdapter<StaticContentFormat> staticContentFormatAdapter;

    @NotNull
    private final JsonAdapter<String> stringAdapter;

    public GeneratedJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of(new String[]{"id", "inReplyToMessageId", "staticContent", "channelAddressIdentifier", "routingAttributes", "language", "context", "isNewMessagingSession"});
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(...)");
        this.options = optionsOf;
        JsonAdapter<String> jsonAdapterAdapter = moshi.adapter(String.class, SetsKt.emptySet(), "id");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        this.stringAdapter = jsonAdapterAdapter;
        JsonAdapter<String> jsonAdapterAdapter2 = moshi.adapter(String.class, SetsKt.emptySet(), "inReplyToMessageId");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "adapter(...)");
        this.nullableStringAdapter = jsonAdapterAdapter2;
        JsonAdapter<StaticContentFormat> jsonAdapterAdapter3 = moshi.adapter(StaticContentFormat.class, SetsKt.emptySet(), "content");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "adapter(...)");
        this.staticContentFormatAdapter = jsonAdapterAdapter3;
        JsonAdapter<Map<String, Object>> jsonAdapterAdapter4 = moshi.adapter(Types.newParameterizedType(Map.class, new Type[]{String.class, Object.class}), SetsKt.emptySet(), "routingAttributes");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "adapter(...)");
        this.nullableMapOfStringAnyAdapter = jsonAdapterAdapter4;
        JsonAdapter<List<EntryPayload.SessionContextPayload>> jsonAdapterAdapter5 = moshi.adapter(Types.newParameterizedType(List.class, new Type[]{EntryPayload.SessionContextPayload.class}), SetsKt.emptySet(), "context");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter5, "adapter(...)");
        this.nullableListOfSessionContextPayloadAdapter = jsonAdapterAdapter5;
        JsonAdapter<Boolean> jsonAdapterAdapter6 = moshi.adapter(Boolean.class, SetsKt.emptySet(), "isNewMessagingSession");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter6, "adapter(...)");
        this.nullableBooleanAdapter = jsonAdapterAdapter6;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(50);
        sb.append("GeneratedJsonAdapter(");
        sb.append("Message.StaticContentMessage");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.JsonDataException */
    @NotNull
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public Message.StaticContentMessage m309fromJson(@NotNull JsonReader reader) throws IllegalAccessException, NoSuchMethodException, JsonDataException, InstantiationException, InvocationTargetException {
        Message.StaticContentMessage staticContentMessage;
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        Boolean bool = null;
        boolean z = false;
        int i = -1;
        String str = null;
        String str2 = null;
        StaticContentFormat staticContentFormat = null;
        String str3 = null;
        Map map = null;
        String str4 = null;
        List list = null;
        while (reader.hasNext()) {
            boolean z2 = z;
            switch (reader.selectName(this.options)) {
                case -1:
                    reader.skipName();
                    reader.skipValue();
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(reader);
                    if (str == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("id", "id", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull;
                    }
                    break;
                case 1:
                    str2 = (String) this.nullableStringAdapter.fromJson(reader);
                    i &= -3;
                    break;
                case 2:
                    staticContentFormat = (StaticContentFormat) this.staticContentFormatAdapter.fromJson(reader);
                    if (staticContentFormat == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull2 = Util.unexpectedNull("content", "staticContent", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull2, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull2;
                    }
                    break;
                case 3:
                    str3 = (String) this.nullableStringAdapter.fromJson(reader);
                    i &= -17;
                    break;
                case 4:
                    map = (Map) this.nullableMapOfStringAnyAdapter.fromJson(reader);
                    i &= -33;
                    break;
                case 5:
                    str4 = (String) this.nullableStringAdapter.fromJson(reader);
                    i &= -65;
                    break;
                case 6:
                    list = (List) this.nullableListOfSessionContextPayloadAdapter.fromJson(reader);
                    i &= -129;
                    break;
                case 7:
                    bool = (Boolean) this.nullableBooleanAdapter.fromJson(reader);
                    z = true;
                    continue;
            }
            z = z2;
        }
        boolean z3 = z;
        reader.endObject();
        if (i == -243) {
            StaticContentFormat staticContentFormat2 = staticContentFormat;
            String str5 = str2;
            String str6 = str;
            if (str6 == null) {
                JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("id", "id", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(...)");
                throw jsonDataExceptionMissingProperty;
            }
            if (staticContentFormat2 == null) {
                JsonDataException jsonDataExceptionMissingProperty2 = Util.missingProperty("content", "staticContent", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty2, "missingProperty(...)");
                throw jsonDataExceptionMissingProperty2;
            }
            List list2 = list;
            staticContentMessage = new Message.StaticContentMessage(str6, str5, staticContentFormat2, null, str3, map, str4, list2, 8, null);
        } else {
            StaticContentFormat staticContentFormat3 = staticContentFormat;
            String str7 = str2;
            String str8 = str;
            List list3 = list;
            String str9 = str4;
            Map map2 = map;
            String str10 = str3;
            Constructor<Message.StaticContentMessage> declaredConstructor = this.constructorRef;
            if (declaredConstructor == null) {
                declaredConstructor = Message.StaticContentMessage.class.getDeclaredConstructor(String.class, String.class, StaticContentFormat.class, Message.class, String.class, Map.class, String.class, List.class, Integer.TYPE, Util.DEFAULT_CONSTRUCTOR_MARKER);
                this.constructorRef = declaredConstructor;
                Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
            }
            Constructor<Message.StaticContentMessage> constructor = declaredConstructor;
            if (str8 == null) {
                JsonDataException jsonDataExceptionMissingProperty3 = Util.missingProperty("id", "id", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty3, "missingProperty(...)");
                throw jsonDataExceptionMissingProperty3;
            }
            if (staticContentFormat3 == null) {
                JsonDataException jsonDataExceptionMissingProperty4 = Util.missingProperty("content", "staticContent", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty4, "missingProperty(...)");
                throw jsonDataExceptionMissingProperty4;
            }
            Message.StaticContentMessage staticContentMessageNewInstance = constructor.newInstance(str8, str7, staticContentFormat3, null, str10, map2, str9, list3, Integer.valueOf(i), null);
            Intrinsics.checkNotNullExpressionValue(staticContentMessageNewInstance, "newInstance(...)");
            staticContentMessage = staticContentMessageNewInstance;
        }
        if (z3) {
            staticContentMessage.setNewMessagingSession(bool);
        }
        return staticContentMessage;
    }

    public void toJson(@NotNull JsonWriter writer, @Nullable Message.StaticContentMessage value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("id");
        this.stringAdapter.toJson(writer, value_.getId());
        writer.name("inReplyToMessageId");
        this.nullableStringAdapter.toJson(writer, value_.getInReplyToMessageId());
        writer.name("staticContent");
        this.staticContentFormatAdapter.toJson(writer, value_.getContent());
        writer.name("channelAddressIdentifier");
        this.nullableStringAdapter.toJson(writer, value_.getChannelAddressIdentifier());
        writer.name("routingAttributes");
        this.nullableMapOfStringAnyAdapter.toJson(writer, value_.getRoutingAttributes());
        writer.name("language");
        this.nullableStringAdapter.toJson(writer, value_.getLanguage());
        writer.name("context");
        this.nullableListOfSessionContextPayloadAdapter.toJson(writer, value_.getContext());
        writer.name("isNewMessagingSession");
        this.nullableBooleanAdapter.toJson(writer, value_.getIsNewMessagingSession());
        writer.endObject();
    }
}
