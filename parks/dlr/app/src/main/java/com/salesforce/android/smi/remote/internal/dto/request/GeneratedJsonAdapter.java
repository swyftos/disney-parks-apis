package com.salesforce.android.smi.remote.internal.dto.request;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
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
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import mk0.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.salesforce.android.smi.remote.internal.dto.request.CreateConversationRequestJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R(\u0010\u001d\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019R \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0019R\u001e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/dto/request/CreateConversationRequestJsonAdapter;", "Lcom/squareup/moshi/h;", "Lcom/salesforce/android/smi/remote/internal/dto/request/CreateConversationRequest;", "Lcom/squareup/moshi/v;", "moshi", "<init>", "(Lcom/squareup/moshi/v;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/m;", "reader", "fromJson", "(Lcom/squareup/moshi/m;)Lcom/salesforce/android/smi/remote/internal/dto/request/CreateConversationRequest;", "Lcom/squareup/moshi/s;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/s;Lcom/salesforce/android/smi/remote/internal/dto/request/CreateConversationRequest;)V", "Lcom/squareup/moshi/m$a;", "options", "Lcom/squareup/moshi/m$a;", "Ljava/util/UUID;", "uUIDAdapter", "Lcom/squareup/moshi/h;", "nullableStringAdapter", "", "", "nullableMapOfStringAnyAdapter", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "listOfModalityAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends h<CreateConversationRequest> {

    @Nullable
    private volatile Constructor<CreateConversationRequest> constructorRef;

    @NotNull
    private final h<List<Modality>> listOfModalityAdapter;

    @NotNull
    private final h<Map<String, Object>> nullableMapOfStringAnyAdapter;

    @NotNull
    private final h<String> nullableStringAdapter;

    @NotNull
    private final m.a options;

    @NotNull
    private final h<UUID> uUIDAdapter;

    public GeneratedJsonAdapter(@NotNull v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "moshi");
        m.a aVarA = m.a.a(new String[]{"conversationId", "channelAddressIdentifier", "routingAttributes", "language", "conversationModes"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        h<UUID> hVarF = vVar.f(UUID.class, SetsKt.emptySet(), "conversationId");
        Intrinsics.checkNotNullExpressionValue(hVarF, "adapter(...)");
        this.uUIDAdapter = hVarF;
        h<String> hVarF2 = vVar.f(String.class, SetsKt.emptySet(), "channelAddressIdentifier");
        Intrinsics.checkNotNullExpressionValue(hVarF2, "adapter(...)");
        this.nullableStringAdapter = hVarF2;
        h<Map<String, Object>> hVarF3 = vVar.f(z.j(Map.class, new Type[]{String.class, Object.class}), SetsKt.emptySet(), "routingAttributes");
        Intrinsics.checkNotNullExpressionValue(hVarF3, "adapter(...)");
        this.nullableMapOfStringAnyAdapter = hVarF3;
        h<List<Modality>> hVarF4 = vVar.f(z.j(List.class, new Type[]{Modality.class}), SetsKt.emptySet(), "conversationModes");
        Intrinsics.checkNotNullExpressionValue(hVarF4, "adapter(...)");
        this.listOfModalityAdapter = hVarF4;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(47);
        sb.append("GeneratedJsonAdapter(");
        sb.append("CreateConversationRequest");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.j */
    @NotNull
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public CreateConversationRequest m362fromJson(@NotNull m reader) throws IllegalAccessException, j, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.n();
        UUID uuid = null;
        String str = null;
        Map map = null;
        String str2 = null;
        List list = null;
        int i = -1;
        while (reader.D()) {
            int iK0 = reader.k0(this.options);
            if (iK0 == -1) {
                reader.r0();
                reader.v0();
            } else if (iK0 == 0) {
                uuid = (UUID) this.uUIDAdapter.fromJson(reader);
                if (uuid == null) {
                    j jVarX = c.x("conversationId", "conversationId", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarX, "unexpectedNull(...)");
                    throw jVarX;
                }
            } else if (iK0 == 1) {
                str = (String) this.nullableStringAdapter.fromJson(reader);
                i &= -3;
            } else if (iK0 == 2) {
                map = (Map) this.nullableMapOfStringAnyAdapter.fromJson(reader);
                i &= -5;
            } else if (iK0 == 3) {
                str2 = (String) this.nullableStringAdapter.fromJson(reader);
                i &= -9;
            } else if (iK0 == 4) {
                list = (List) this.listOfModalityAdapter.fromJson(reader);
                if (list == null) {
                    j jVarX2 = c.x("conversationModes", "conversationModes", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarX2, "unexpectedNull(...)");
                    throw jVarX2;
                }
                i &= -17;
            } else {
                continue;
            }
        }
        reader.u();
        if (i == -31) {
            String str3 = str2;
            Map map2 = map;
            String str4 = str;
            UUID uuid2 = uuid;
            if (uuid2 != null) {
                Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality>");
                return new CreateConversationRequest(uuid2, str4, map2, str3, list);
            }
            j jVarO = c.o("conversationId", "conversationId", reader);
            Intrinsics.checkNotNullExpressionValue(jVarO, "missingProperty(...)");
            throw jVarO;
        }
        String str5 = str2;
        Map map3 = map;
        String str6 = str;
        UUID uuid3 = uuid;
        Constructor<CreateConversationRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = CreateConversationRequest.class.getDeclaredConstructor(UUID.class, String.class, Map.class, String.class, List.class, Integer.TYPE, c.c);
            this.constructorRef = declaredConstructor;
            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
        }
        Constructor<CreateConversationRequest> constructor = declaredConstructor;
        if (uuid3 != null) {
            CreateConversationRequest createConversationRequestNewInstance = constructor.newInstance(uuid3, str6, map3, str5, list, Integer.valueOf(i), null);
            Intrinsics.checkNotNullExpressionValue(createConversationRequestNewInstance, "newInstance(...)");
            return createConversationRequestNewInstance;
        }
        j jVarO2 = c.o("conversationId", "conversationId", reader);
        Intrinsics.checkNotNullExpressionValue(jVarO2, "missingProperty(...)");
        throw jVarO2;
    }

    public void toJson(@NotNull s writer, @Nullable CreateConversationRequest value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.q();
        writer.Q("conversationId");
        this.uUIDAdapter.toJson(writer, value_.getConversationId());
        writer.Q("channelAddressIdentifier");
        this.nullableStringAdapter.toJson(writer, value_.getChannelAddressIdentifier());
        writer.Q("routingAttributes");
        this.nullableMapOfStringAnyAdapter.toJson(writer, value_.getRoutingAttributes());
        writer.Q("language");
        this.nullableStringAdapter.toJson(writer, value_.getLanguage());
        writer.Q("conversationModes");
        this.listOfModalityAdapter.toJson(writer, value_.getConversationModes());
        writer.H();
    }
}
