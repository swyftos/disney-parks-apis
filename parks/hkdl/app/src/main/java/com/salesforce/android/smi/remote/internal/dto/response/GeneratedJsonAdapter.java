package com.salesforce.android.smi.remote.internal.dto.response;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.ConversationEntryType;
import com.salesforce.android.smi.network.data.domain.participant.CoreParticipant;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.f;
import com.squareup.moshi.i;
import com.squareup.moshi.o;
import com.squareup.moshi.q;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import tk0.a;

/* JADX INFO: renamed from: com.salesforce.android.smi.remote.internal.dto.response.ConversationEntrySerializedPayloadResponseJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018R\u001e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/salesforce/android/smi/remote/internal/dto/response/ConversationEntrySerializedPayloadResponseJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/remote/internal/dto/response/ConversationEntrySerializedPayloadResponse;", "Lcom/squareup/moshi/q;", "moshi", "<init>", "(Lcom/squareup/moshi/q;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/i;", "reader", "fromJson", "(Lcom/squareup/moshi/i;)Lcom/salesforce/android/smi/remote/internal/dto/response/ConversationEntrySerializedPayloadResponse;", "Lcom/squareup/moshi/o;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/o;Lcom/salesforce/android/smi/remote/internal/dto/response/ConversationEntrySerializedPayloadResponse;)V", "Lcom/squareup/moshi/i$a;", "options", "Lcom/squareup/moshi/i$a;", "stringAdapter", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/network/data/domain/participant/CoreParticipant;", "coreParticipantAdapter", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "conversationEntryTypeAdapter", "", "longAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConversationEntrySerializedPayloadResponseJsonAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationEntrySerializedPayloadResponseJsonAdapter.kt\ncom/salesforce/android/smi/remote/internal/dto/response/ConversationEntrySerializedPayloadResponseJsonAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n1#2:151\n*E\n"})
public final class GeneratedJsonAdapter extends JsonAdapter<ConversationEntrySerializedPayloadResponse> {
    private volatile Constructor<ConversationEntrySerializedPayloadResponse> constructorRef;
    private final JsonAdapter<ConversationEntryType> conversationEntryTypeAdapter;
    private final JsonAdapter<CoreParticipant> coreParticipantAdapter;
    private final JsonAdapter<Long> longAdapter;
    private final i.a options;
    private final JsonAdapter<String> stringAdapter;

    public GeneratedJsonAdapter(q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "moshi");
        i.a aVarA = i.a.a(new String[]{"senderDisplayName", "sender", "entryPayload", "entryType", "identifier", "clientTimestamp", "transcriptedTimestamp"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        JsonAdapter<String> jsonAdapterF = qVar.f(String.class, SetsKt.emptySet(), "senderDisplayName");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF, "adapter(...)");
        this.stringAdapter = jsonAdapterF;
        JsonAdapter<CoreParticipant> jsonAdapterF2 = qVar.f(CoreParticipant.class, SetsKt.emptySet(), "sender");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF2, "adapter(...)");
        this.coreParticipantAdapter = jsonAdapterF2;
        JsonAdapter<ConversationEntryType> jsonAdapterF3 = qVar.f(ConversationEntryType.class, SetsKt.emptySet(), "entryType");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF3, "adapter(...)");
        this.conversationEntryTypeAdapter = jsonAdapterF3;
        JsonAdapter<Long> jsonAdapterF4 = qVar.f(Long.TYPE, SetsKt.emptySet(), "clientTimestamp");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF4, "adapter(...)");
        this.longAdapter = jsonAdapterF4;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("GeneratedJsonAdapter(");
        sb.append("ConversationEntrySerializedPayloadResponse");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.f */
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public ConversationEntrySerializedPayloadResponse m133fromJson(i reader) throws f {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.b();
        Long l = null;
        Long l2 = null;
        String str = null;
        CoreParticipant coreParticipant = null;
        String str2 = null;
        ConversationEntryType conversationEntryType = null;
        String str3 = null;
        while (true) {
            Long l3 = l;
            Long l4 = l2;
            String str4 = str;
            if (!reader.l()) {
                CoreParticipant coreParticipant2 = coreParticipant;
                reader.i();
                if (str4 == null) {
                    f fVarO = a.o("senderDisplayName", "senderDisplayName", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarO, "missingProperty(...)");
                    throw fVarO;
                }
                if (coreParticipant2 == null) {
                    f fVarO2 = a.o("sender", "sender", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarO2, "missingProperty(...)");
                    throw fVarO2;
                }
                if (str2 == null) {
                    f fVarO3 = a.o("payload", "entryPayload", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarO3, "missingProperty(...)");
                    throw fVarO3;
                }
                if (conversationEntryType == null) {
                    f fVarO4 = a.o("entryType", "entryType", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarO4, "missingProperty(...)");
                    throw fVarO4;
                }
                if (str3 == null) {
                    f fVarO5 = a.o("identifier", "identifier", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarO5, "missingProperty(...)");
                    throw fVarO5;
                }
                if (l3 == null) {
                    f fVarO6 = a.o("clientTimestamp", "clientTimestamp", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarO6, "missingProperty(...)");
                    throw fVarO6;
                }
                long jLongValue = l3.longValue();
                if (l4 != null) {
                    return new ConversationEntrySerializedPayloadResponse(str4, coreParticipant2, str2, conversationEntryType, str3, jLongValue, l4.longValue(), null, 128, null);
                }
                f fVarO7 = a.o("timestamp", "transcriptedTimestamp", reader);
                Intrinsics.checkNotNullExpressionValue(fVarO7, "missingProperty(...)");
                throw fVarO7;
            }
            CoreParticipant coreParticipant3 = coreParticipant;
            switch (reader.X(this.options)) {
                case -1:
                    reader.i0();
                    reader.j0();
                    l = l3;
                    l2 = l4;
                    str = str4;
                    coreParticipant = coreParticipant3;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(reader);
                    if (str == null) {
                        f fVarX = a.x("senderDisplayName", "senderDisplayName", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX, "unexpectedNull(...)");
                        throw fVarX;
                    }
                    l = l3;
                    l2 = l4;
                    coreParticipant = coreParticipant3;
                    break;
                    break;
                case 1:
                    CoreParticipant coreParticipant4 = (CoreParticipant) this.coreParticipantAdapter.fromJson(reader);
                    if (coreParticipant4 == null) {
                        f fVarX2 = a.x("sender", "sender", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX2, "unexpectedNull(...)");
                        throw fVarX2;
                    }
                    coreParticipant = coreParticipant4;
                    l = l3;
                    l2 = l4;
                    str = str4;
                    break;
                    break;
                case 2:
                    str2 = (String) this.stringAdapter.fromJson(reader);
                    if (str2 == null) {
                        f fVarX3 = a.x("payload", "entryPayload", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX3, "unexpectedNull(...)");
                        throw fVarX3;
                    }
                    l = l3;
                    l2 = l4;
                    str = str4;
                    coreParticipant = coreParticipant3;
                    break;
                case 3:
                    conversationEntryType = (ConversationEntryType) this.conversationEntryTypeAdapter.fromJson(reader);
                    if (conversationEntryType == null) {
                        f fVarX4 = a.x("entryType", "entryType", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX4, "unexpectedNull(...)");
                        throw fVarX4;
                    }
                    l = l3;
                    l2 = l4;
                    str = str4;
                    coreParticipant = coreParticipant3;
                    break;
                case 4:
                    str3 = (String) this.stringAdapter.fromJson(reader);
                    if (str3 == null) {
                        f fVarX5 = a.x("identifier", "identifier", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX5, "unexpectedNull(...)");
                        throw fVarX5;
                    }
                    l = l3;
                    l2 = l4;
                    str = str4;
                    coreParticipant = coreParticipant3;
                    break;
                case 5:
                    l = (Long) this.longAdapter.fromJson(reader);
                    if (l == null) {
                        f fVarX6 = a.x("clientTimestamp", "clientTimestamp", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX6, "unexpectedNull(...)");
                        throw fVarX6;
                    }
                    l2 = l4;
                    str = str4;
                    coreParticipant = coreParticipant3;
                    break;
                case 6:
                    l2 = (Long) this.longAdapter.fromJson(reader);
                    if (l2 == null) {
                        f fVarX7 = a.x("timestamp", "transcriptedTimestamp", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX7, "unexpectedNull(...)");
                        throw fVarX7;
                    }
                    l = l3;
                    str = str4;
                    coreParticipant = coreParticipant3;
                    break;
                    break;
                default:
                    l = l3;
                    l2 = l4;
                    str = str4;
                    coreParticipant = coreParticipant3;
                    break;
            }
        }
    }

    public void toJson(o writer, ConversationEntrySerializedPayloadResponse value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.f();
        writer.B("senderDisplayName");
        this.stringAdapter.toJson(writer, value_.getSenderDisplayName());
        writer.B("sender");
        this.coreParticipantAdapter.toJson(writer, value_.getSender());
        writer.B("entryPayload");
        this.stringAdapter.toJson(writer, value_.getPayload());
        writer.B("entryType");
        this.conversationEntryTypeAdapter.toJson(writer, value_.getEntryType());
        writer.B("identifier");
        this.stringAdapter.toJson(writer, value_.getIdentifier());
        writer.B("clientTimestamp");
        this.longAdapter.toJson(writer, Long.valueOf(value_.getClientTimestamp()));
        writer.B("transcriptedTimestamp");
        this.longAdapter.toJson(writer, Long.valueOf(value_.getTimestamp()));
        writer.q();
    }
}
