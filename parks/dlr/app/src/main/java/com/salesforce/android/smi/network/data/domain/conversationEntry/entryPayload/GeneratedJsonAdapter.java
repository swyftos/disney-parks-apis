package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import com.squareup.moshi.h;
import com.squareup.moshi.j;
import com.squareup.moshi.m;
import com.squareup.moshi.s;
import com.squareup.moshi.v;
import com.squareup.moshi.z;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import mk0.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message_StaticContentMessageJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R(\u0010\u001e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018R\"\u0010!\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0018R\u001c\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0018R\u001e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message_StaticContentMessageJsonAdapter;", "Lcom/squareup/moshi/h;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$StaticContentMessage;", "Lcom/squareup/moshi/v;", "moshi", "<init>", "(Lcom/squareup/moshi/v;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/m;", "reader", "fromJson", "(Lcom/squareup/moshi/m;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$StaticContentMessage;", "Lcom/squareup/moshi/s;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/s;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$StaticContentMessage;)V", "Lcom/squareup/moshi/m$a;", "options", "Lcom/squareup/moshi/m$a;", "stringAdapter", "Lcom/squareup/moshi/h;", "nullableStringAdapter", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat;", "staticContentFormatAdapter", "", "", "nullableMapOfStringAnyAdapter", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$SessionContextPayload;", "nullableListOfSessionContextPayloadAdapter", "", "nullableBooleanAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends h<Message.StaticContentMessage> {

    @Nullable
    private volatile Constructor<Message.StaticContentMessage> constructorRef;

    @NotNull
    private final h<Boolean> nullableBooleanAdapter;

    @NotNull
    private final h<List<EntryPayload.SessionContextPayload>> nullableListOfSessionContextPayloadAdapter;

    @NotNull
    private final h<Map<String, Object>> nullableMapOfStringAnyAdapter;

    @NotNull
    private final h<String> nullableStringAdapter;

    @NotNull
    private final m.a options;

    @NotNull
    private final h<StaticContentFormat> staticContentFormatAdapter;

    @NotNull
    private final h<String> stringAdapter;

    public GeneratedJsonAdapter(@NotNull v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "moshi");
        m.a aVarA = m.a.a(new String[]{"id", "inReplyToMessageId", "staticContent", "channelAddressIdentifier", "routingAttributes", "language", "context", "isNewMessagingSession"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        h<String> hVarF = vVar.f(String.class, SetsKt.emptySet(), "id");
        Intrinsics.checkNotNullExpressionValue(hVarF, "adapter(...)");
        this.stringAdapter = hVarF;
        h<String> hVarF2 = vVar.f(String.class, SetsKt.emptySet(), "inReplyToMessageId");
        Intrinsics.checkNotNullExpressionValue(hVarF2, "adapter(...)");
        this.nullableStringAdapter = hVarF2;
        h<StaticContentFormat> hVarF3 = vVar.f(StaticContentFormat.class, SetsKt.emptySet(), "content");
        Intrinsics.checkNotNullExpressionValue(hVarF3, "adapter(...)");
        this.staticContentFormatAdapter = hVarF3;
        h<Map<String, Object>> hVarF4 = vVar.f(z.j(Map.class, new Type[]{String.class, Object.class}), SetsKt.emptySet(), "routingAttributes");
        Intrinsics.checkNotNullExpressionValue(hVarF4, "adapter(...)");
        this.nullableMapOfStringAnyAdapter = hVarF4;
        h<List<EntryPayload.SessionContextPayload>> hVarF5 = vVar.f(z.j(List.class, new Type[]{EntryPayload.SessionContextPayload.class}), SetsKt.emptySet(), "context");
        Intrinsics.checkNotNullExpressionValue(hVarF5, "adapter(...)");
        this.nullableListOfSessionContextPayloadAdapter = hVarF5;
        h<Boolean> hVarF6 = vVar.f(Boolean.class, SetsKt.emptySet(), "isNewMessagingSession");
        Intrinsics.checkNotNullExpressionValue(hVarF6, "adapter(...)");
        this.nullableBooleanAdapter = hVarF6;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(50);
        sb.append("GeneratedJsonAdapter(");
        sb.append("Message.StaticContentMessage");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.j */
    @NotNull
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public Message.StaticContentMessage m310fromJson(@NotNull m reader) throws IllegalAccessException, j, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Message.StaticContentMessage staticContentMessage;
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.n();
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
        while (reader.D()) {
            boolean z2 = z;
            switch (reader.k0(this.options)) {
                case -1:
                    reader.r0();
                    reader.v0();
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(reader);
                    if (str == null) {
                        j jVarX = c.x("id", "id", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX, "unexpectedNull(...)");
                        throw jVarX;
                    }
                    break;
                case 1:
                    str2 = (String) this.nullableStringAdapter.fromJson(reader);
                    i &= -3;
                    break;
                case 2:
                    staticContentFormat = (StaticContentFormat) this.staticContentFormatAdapter.fromJson(reader);
                    if (staticContentFormat == null) {
                        j jVarX2 = c.x("content", "staticContent", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX2, "unexpectedNull(...)");
                        throw jVarX2;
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
        reader.u();
        if (i == -243) {
            StaticContentFormat staticContentFormat2 = staticContentFormat;
            String str5 = str2;
            String str6 = str;
            if (str6 == null) {
                j jVarO = c.o("id", "id", reader);
                Intrinsics.checkNotNullExpressionValue(jVarO, "missingProperty(...)");
                throw jVarO;
            }
            if (staticContentFormat2 == null) {
                j jVarO2 = c.o("content", "staticContent", reader);
                Intrinsics.checkNotNullExpressionValue(jVarO2, "missingProperty(...)");
                throw jVarO2;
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
                declaredConstructor = Message.StaticContentMessage.class.getDeclaredConstructor(String.class, String.class, StaticContentFormat.class, Message.class, String.class, Map.class, String.class, List.class, Integer.TYPE, c.c);
                this.constructorRef = declaredConstructor;
                Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
            }
            Constructor<Message.StaticContentMessage> constructor = declaredConstructor;
            if (str8 == null) {
                j jVarO3 = c.o("id", "id", reader);
                Intrinsics.checkNotNullExpressionValue(jVarO3, "missingProperty(...)");
                throw jVarO3;
            }
            if (staticContentFormat3 == null) {
                j jVarO4 = c.o("content", "staticContent", reader);
                Intrinsics.checkNotNullExpressionValue(jVarO4, "missingProperty(...)");
                throw jVarO4;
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

    public void toJson(@NotNull s writer, @Nullable Message.StaticContentMessage value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.q();
        writer.Q("id");
        this.stringAdapter.toJson(writer, value_.getId());
        writer.Q("inReplyToMessageId");
        this.nullableStringAdapter.toJson(writer, value_.getInReplyToMessageId());
        writer.Q("staticContent");
        this.staticContentFormatAdapter.toJson(writer, value_.getContent());
        writer.Q("channelAddressIdentifier");
        this.nullableStringAdapter.toJson(writer, value_.getChannelAddressIdentifier());
        writer.Q("routingAttributes");
        this.nullableMapOfStringAnyAdapter.toJson(writer, value_.getRoutingAttributes());
        writer.Q("language");
        this.nullableStringAdapter.toJson(writer, value_.getLanguage());
        writer.Q("context");
        this.nullableListOfSessionContextPayloadAdapter.toJson(writer, value_.getContext());
        writer.Q("isNewMessagingSession");
        this.nullableBooleanAdapter.toJson(writer, value_.getIsNewMessagingSession());
        writer.H();
    }
}
