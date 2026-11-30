package com.salesforce.android.smi.remote.internal.dto.request;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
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
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import tk0.a;

/* JADX INFO: renamed from: com.salesforce.android.smi.remote.internal.dto.request.CreateConversationRequestJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R(\u0010\u001d\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019R \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0019R\u001e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/dto/request/CreateConversationRequestJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/remote/internal/dto/request/CreateConversationRequest;", "Lcom/squareup/moshi/q;", "moshi", "<init>", "(Lcom/squareup/moshi/q;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/i;", "reader", "fromJson", "(Lcom/squareup/moshi/i;)Lcom/salesforce/android/smi/remote/internal/dto/request/CreateConversationRequest;", "Lcom/squareup/moshi/o;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/o;Lcom/salesforce/android/smi/remote/internal/dto/request/CreateConversationRequest;)V", "Lcom/squareup/moshi/i$a;", "options", "Lcom/squareup/moshi/i$a;", "Ljava/util/UUID;", "uUIDAdapter", "Lcom/squareup/moshi/JsonAdapter;", "nullableStringAdapter", "", "", "nullableMapOfStringAnyAdapter", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "listOfModalityAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends JsonAdapter<CreateConversationRequest> {
    private volatile Constructor<CreateConversationRequest> constructorRef;
    private final JsonAdapter<List<Modality>> listOfModalityAdapter;
    private final JsonAdapter<Map<String, Object>> nullableMapOfStringAnyAdapter;
    private final JsonAdapter<String> nullableStringAdapter;
    private final i.a options;
    private final JsonAdapter<UUID> uUIDAdapter;

    public GeneratedJsonAdapter(q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "moshi");
        i.a aVarA = i.a.a(new String[]{"conversationId", "channelAddressIdentifier", "routingAttributes", "language", "conversationModes"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        JsonAdapter<UUID> jsonAdapterF = qVar.f(UUID.class, SetsKt.emptySet(), "conversationId");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF, "adapter(...)");
        this.uUIDAdapter = jsonAdapterF;
        JsonAdapter<String> jsonAdapterF2 = qVar.f(String.class, SetsKt.emptySet(), "channelAddressIdentifier");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF2, "adapter(...)");
        this.nullableStringAdapter = jsonAdapterF2;
        JsonAdapter<Map<String, Object>> jsonAdapterF3 = qVar.f(s.j(Map.class, new Type[]{String.class, Object.class}), SetsKt.emptySet(), "routingAttributes");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF3, "adapter(...)");
        this.nullableMapOfStringAnyAdapter = jsonAdapterF3;
        JsonAdapter<List<Modality>> jsonAdapterF4 = qVar.f(s.j(List.class, new Type[]{Modality.class}), SetsKt.emptySet(), "conversationModes");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF4, "adapter(...)");
        this.listOfModalityAdapter = jsonAdapterF4;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(47);
        sb.append("GeneratedJsonAdapter(");
        sb.append("CreateConversationRequest");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.f */
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public CreateConversationRequest m119fromJson(i reader) throws f, IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.b();
        UUID uuid = null;
        String str = null;
        Map map = null;
        String str2 = null;
        List list = null;
        int i = -1;
        while (reader.l()) {
            int iX = reader.X(this.options);
            if (iX == -1) {
                reader.i0();
                reader.j0();
            } else if (iX == 0) {
                uuid = (UUID) this.uUIDAdapter.fromJson(reader);
                if (uuid == null) {
                    f fVarX = a.x("conversationId", "conversationId", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarX, "unexpectedNull(...)");
                    throw fVarX;
                }
            } else if (iX == 1) {
                str = (String) this.nullableStringAdapter.fromJson(reader);
                i &= -3;
            } else if (iX == 2) {
                map = (Map) this.nullableMapOfStringAnyAdapter.fromJson(reader);
                i &= -5;
            } else if (iX == 3) {
                str2 = (String) this.nullableStringAdapter.fromJson(reader);
                i &= -9;
            } else if (iX == 4) {
                list = (List) this.listOfModalityAdapter.fromJson(reader);
                if (list == null) {
                    f fVarX2 = a.x("conversationModes", "conversationModes", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarX2, "unexpectedNull(...)");
                    throw fVarX2;
                }
                i &= -17;
            } else {
                continue;
            }
        }
        reader.i();
        if (i == -31) {
            String str3 = str2;
            Map map2 = map;
            String str4 = str;
            UUID uuid2 = uuid;
            if (uuid2 != null) {
                Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality>");
                return new CreateConversationRequest(uuid2, str4, map2, str3, list);
            }
            f fVarO = a.o("conversationId", "conversationId", reader);
            Intrinsics.checkNotNullExpressionValue(fVarO, "missingProperty(...)");
            throw fVarO;
        }
        String str5 = str2;
        Map map3 = map;
        String str6 = str;
        UUID uuid3 = uuid;
        Constructor<CreateConversationRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = CreateConversationRequest.class.getDeclaredConstructor(UUID.class, String.class, Map.class, String.class, List.class, Integer.TYPE, a.c);
            this.constructorRef = declaredConstructor;
            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
        }
        Constructor<CreateConversationRequest> constructor = declaredConstructor;
        if (uuid3 != null) {
            CreateConversationRequest createConversationRequestNewInstance = constructor.newInstance(uuid3, str6, map3, str5, list, Integer.valueOf(i), null);
            Intrinsics.checkNotNullExpressionValue(createConversationRequestNewInstance, "newInstance(...)");
            return createConversationRequestNewInstance;
        }
        f fVarO2 = a.o("conversationId", "conversationId", reader);
        Intrinsics.checkNotNullExpressionValue(fVarO2, "missingProperty(...)");
        throw fVarO2;
    }

    public void toJson(o writer, CreateConversationRequest value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.f();
        writer.B("conversationId");
        this.uUIDAdapter.toJson(writer, value_.getConversationId());
        writer.B("channelAddressIdentifier");
        this.nullableStringAdapter.toJson(writer, value_.getChannelAddressIdentifier());
        writer.B("routingAttributes");
        this.nullableMapOfStringAnyAdapter.toJson(writer, value_.getRoutingAttributes());
        writer.B("language");
        this.nullableStringAdapter.toJson(writer, value_.getLanguage());
        writer.B("conversationModes");
        this.listOfModalityAdapter.toJson(writer, value_.getConversationModes());
        writer.q();
    }
}
