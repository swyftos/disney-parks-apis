package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.f;
import com.squareup.moshi.i;
import com.squareup.moshi.o;
import com.squareup.moshi.q;
import com.squareup.moshi.s;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import tk0.a;

/* JADX INFO: renamed from: com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message_StaticContentMessageJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R(\u0010\u001e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018R\"\u0010!\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0018R\u001c\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0018R\u001e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message_StaticContentMessageJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$StaticContentMessage;", "Lcom/squareup/moshi/q;", "moshi", "<init>", "(Lcom/squareup/moshi/q;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/i;", "reader", "fromJson", "(Lcom/squareup/moshi/i;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$StaticContentMessage;", "Lcom/squareup/moshi/o;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/o;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$StaticContentMessage;)V", "Lcom/squareup/moshi/i$a;", "options", "Lcom/squareup/moshi/i$a;", "stringAdapter", "Lcom/squareup/moshi/JsonAdapter;", "nullableStringAdapter", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat;", "staticContentFormatAdapter", "", "", "nullableMapOfStringAnyAdapter", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$SessionContextPayload;", "nullableListOfSessionContextPayloadAdapter", "", "nullableBooleanAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends JsonAdapter<Message.StaticContentMessage> {
    private volatile Constructor<Message.StaticContentMessage> constructorRef;
    private final JsonAdapter<Boolean> nullableBooleanAdapter;
    private final JsonAdapter<List<EntryPayload.SessionContextPayload>> nullableListOfSessionContextPayloadAdapter;
    private final JsonAdapter<Map<String, Object>> nullableMapOfStringAnyAdapter;
    private final JsonAdapter<String> nullableStringAdapter;
    private final i.a options;
    private final JsonAdapter<StaticContentFormat> staticContentFormatAdapter;
    private final JsonAdapter<String> stringAdapter;

    public GeneratedJsonAdapter(q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "moshi");
        i.a aVarA = i.a.a(new String[]{"id", "inReplyToMessageId", "staticContent", "channelAddressIdentifier", "routingAttributes", "language", "context", "isNewMessagingSession"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        JsonAdapter<String> jsonAdapterF = qVar.f(String.class, SetsKt.emptySet(), "id");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF, "adapter(...)");
        this.stringAdapter = jsonAdapterF;
        JsonAdapter<String> jsonAdapterF2 = qVar.f(String.class, SetsKt.emptySet(), "inReplyToMessageId");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF2, "adapter(...)");
        this.nullableStringAdapter = jsonAdapterF2;
        JsonAdapter<StaticContentFormat> jsonAdapterF3 = qVar.f(StaticContentFormat.class, SetsKt.emptySet(), "content");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF3, "adapter(...)");
        this.staticContentFormatAdapter = jsonAdapterF3;
        JsonAdapter<Map<String, Object>> jsonAdapterF4 = qVar.f(s.j(Map.class, new Type[]{String.class, Object.class}), SetsKt.emptySet(), "routingAttributes");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF4, "adapter(...)");
        this.nullableMapOfStringAnyAdapter = jsonAdapterF4;
        JsonAdapter<List<EntryPayload.SessionContextPayload>> jsonAdapterF5 = qVar.f(s.j(List.class, new Type[]{EntryPayload.SessionContextPayload.class}), SetsKt.emptySet(), "context");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF5, "adapter(...)");
        this.nullableListOfSessionContextPayloadAdapter = jsonAdapterF5;
        JsonAdapter<Boolean> jsonAdapterF6 = qVar.f(Boolean.class, SetsKt.emptySet(), "isNewMessagingSession");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF6, "adapter(...)");
        this.nullableBooleanAdapter = jsonAdapterF6;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(50);
        sb.append("GeneratedJsonAdapter(");
        sb.append("Message.StaticContentMessage");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.f */
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public Message.StaticContentMessage m67fromJson(i reader) throws f, IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Message.StaticContentMessage staticContentMessage;
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.b();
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
        while (reader.l()) {
            boolean z2 = z;
            switch (reader.X(this.options)) {
                case -1:
                    reader.i0();
                    reader.j0();
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(reader);
                    if (str == null) {
                        f fVarX = a.x("id", "id", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX, "unexpectedNull(...)");
                        throw fVarX;
                    }
                    break;
                case 1:
                    str2 = (String) this.nullableStringAdapter.fromJson(reader);
                    i &= -3;
                    break;
                case 2:
                    staticContentFormat = (StaticContentFormat) this.staticContentFormatAdapter.fromJson(reader);
                    if (staticContentFormat == null) {
                        f fVarX2 = a.x("content", "staticContent", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX2, "unexpectedNull(...)");
                        throw fVarX2;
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
        reader.i();
        if (i == -243) {
            StaticContentFormat staticContentFormat2 = staticContentFormat;
            String str5 = str2;
            String str6 = str;
            if (str6 == null) {
                f fVarO = a.o("id", "id", reader);
                Intrinsics.checkNotNullExpressionValue(fVarO, "missingProperty(...)");
                throw fVarO;
            }
            if (staticContentFormat2 == null) {
                f fVarO2 = a.o("content", "staticContent", reader);
                Intrinsics.checkNotNullExpressionValue(fVarO2, "missingProperty(...)");
                throw fVarO2;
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
                declaredConstructor = Message.StaticContentMessage.class.getDeclaredConstructor(String.class, String.class, StaticContentFormat.class, Message.class, String.class, Map.class, String.class, List.class, Integer.TYPE, a.c);
                this.constructorRef = declaredConstructor;
                Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
            }
            Constructor<Message.StaticContentMessage> constructor = declaredConstructor;
            if (str8 == null) {
                f fVarO3 = a.o("id", "id", reader);
                Intrinsics.checkNotNullExpressionValue(fVarO3, "missingProperty(...)");
                throw fVarO3;
            }
            if (staticContentFormat3 == null) {
                f fVarO4 = a.o("content", "staticContent", reader);
                Intrinsics.checkNotNullExpressionValue(fVarO4, "missingProperty(...)");
                throw fVarO4;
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

    public void toJson(o writer, Message.StaticContentMessage value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.f();
        writer.B("id");
        this.stringAdapter.toJson(writer, value_.getId());
        writer.B("inReplyToMessageId");
        this.nullableStringAdapter.toJson(writer, value_.getInReplyToMessageId());
        writer.B("staticContent");
        this.staticContentFormatAdapter.toJson(writer, value_.getContent());
        writer.B("channelAddressIdentifier");
        this.nullableStringAdapter.toJson(writer, value_.getChannelAddressIdentifier());
        writer.B("routingAttributes");
        this.nullableMapOfStringAnyAdapter.toJson(writer, value_.getRoutingAttributes());
        writer.B("language");
        this.nullableStringAdapter.toJson(writer, value_.getLanguage());
        writer.B("context");
        this.nullableListOfSessionContextPayloadAdapter.toJson(writer, value_.getContext());
        writer.B("isNewMessagingSession");
        this.nullableBooleanAdapter.toJson(writer, value_.getIsNewMessagingSession());
        writer.q();
    }
}
