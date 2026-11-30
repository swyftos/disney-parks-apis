package com.salesforce.android.smi.remote.internal.dto.response;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.ConversationEntryType;
import com.salesforce.android.smi.network.data.domain.participant.CoreParticipant;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.internal.Util;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.salesforce.android.smi.remote.internal.dto.response.ConversationEntrySerializedPayloadResponseJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0013\u001a\u00020\nH\u0016J\u0010\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/dto/response/ConversationEntrySerializedPayloadResponseJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/remote/internal/dto/response/ConversationEntrySerializedPayloadResponse;", "moshi", "Lcom/squareup/moshi/Moshi;", "<init>", "(Lcom/squareup/moshi/Moshi;)V", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "", "coreParticipantAdapter", "Lcom/salesforce/android/smi/network/data/domain/participant/CoreParticipant;", "conversationEntryTypeAdapter", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "longAdapter", "", "constructorRef", "Ljava/lang/reflect/Constructor;", "toString", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConversationEntrySerializedPayloadResponseJsonAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationEntrySerializedPayloadResponseJsonAdapter.kt\ncom/salesforce/android/smi/remote/internal/dto/response/ConversationEntrySerializedPayloadResponseJsonAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n1#2:151\n*E\n"})
public final class GeneratedJsonAdapter extends JsonAdapter<ConversationEntrySerializedPayloadResponse> {

    @Nullable
    private volatile Constructor<ConversationEntrySerializedPayloadResponse> constructorRef;

    @NotNull
    private final JsonAdapter<ConversationEntryType> conversationEntryTypeAdapter;

    @NotNull
    private final JsonAdapter<CoreParticipant> coreParticipantAdapter;

    @NotNull
    private final JsonAdapter<Long> longAdapter;

    @NotNull
    private final JsonReader.Options options;

    @NotNull
    private final JsonAdapter<String> stringAdapter;

    public GeneratedJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of(new String[]{"senderDisplayName", "sender", "entryPayload", "entryType", "identifier", "clientTimestamp", "transcriptedTimestamp"});
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(...)");
        this.options = optionsOf;
        JsonAdapter<String> jsonAdapterAdapter = moshi.adapter(String.class, SetsKt.emptySet(), "senderDisplayName");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        this.stringAdapter = jsonAdapterAdapter;
        JsonAdapter<CoreParticipant> jsonAdapterAdapter2 = moshi.adapter(CoreParticipant.class, SetsKt.emptySet(), "sender");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "adapter(...)");
        this.coreParticipantAdapter = jsonAdapterAdapter2;
        JsonAdapter<ConversationEntryType> jsonAdapterAdapter3 = moshi.adapter(ConversationEntryType.class, SetsKt.emptySet(), "entryType");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "adapter(...)");
        this.conversationEntryTypeAdapter = jsonAdapterAdapter3;
        JsonAdapter<Long> jsonAdapterAdapter4 = moshi.adapter(Long.TYPE, SetsKt.emptySet(), "clientTimestamp");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "adapter(...)");
        this.longAdapter = jsonAdapterAdapter4;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("GeneratedJsonAdapter(");
        sb.append("ConversationEntrySerializedPayloadResponse");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.JsonDataException */
    @NotNull
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public ConversationEntrySerializedPayloadResponse m375fromJson(@NotNull JsonReader reader) throws JsonDataException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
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
            if (!reader.hasNext()) {
                CoreParticipant coreParticipant2 = coreParticipant;
                reader.endObject();
                if (str4 == null) {
                    JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("senderDisplayName", "senderDisplayName", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(...)");
                    throw jsonDataExceptionMissingProperty;
                }
                if (coreParticipant2 == null) {
                    JsonDataException jsonDataExceptionMissingProperty2 = Util.missingProperty("sender", "sender", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty2, "missingProperty(...)");
                    throw jsonDataExceptionMissingProperty2;
                }
                if (str2 == null) {
                    JsonDataException jsonDataExceptionMissingProperty3 = Util.missingProperty("payload", "entryPayload", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty3, "missingProperty(...)");
                    throw jsonDataExceptionMissingProperty3;
                }
                if (conversationEntryType == null) {
                    JsonDataException jsonDataExceptionMissingProperty4 = Util.missingProperty("entryType", "entryType", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty4, "missingProperty(...)");
                    throw jsonDataExceptionMissingProperty4;
                }
                if (str3 == null) {
                    JsonDataException jsonDataExceptionMissingProperty5 = Util.missingProperty("identifier", "identifier", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty5, "missingProperty(...)");
                    throw jsonDataExceptionMissingProperty5;
                }
                if (l3 == null) {
                    JsonDataException jsonDataExceptionMissingProperty6 = Util.missingProperty("clientTimestamp", "clientTimestamp", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty6, "missingProperty(...)");
                    throw jsonDataExceptionMissingProperty6;
                }
                long jLongValue = l3.longValue();
                if (l4 != null) {
                    return new ConversationEntrySerializedPayloadResponse(str4, coreParticipant2, str2, conversationEntryType, str3, jLongValue, l4.longValue(), null, 128, null);
                }
                JsonDataException jsonDataExceptionMissingProperty7 = Util.missingProperty("timestamp", "transcriptedTimestamp", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty7, "missingProperty(...)");
                throw jsonDataExceptionMissingProperty7;
            }
            CoreParticipant coreParticipant3 = coreParticipant;
            switch (reader.selectName(this.options)) {
                case -1:
                    reader.skipName();
                    reader.skipValue();
                    l = l3;
                    l2 = l4;
                    str = str4;
                    coreParticipant = coreParticipant3;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(reader);
                    if (str == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("senderDisplayName", "senderDisplayName", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull;
                    }
                    l = l3;
                    l2 = l4;
                    coreParticipant = coreParticipant3;
                    break;
                    break;
                case 1:
                    CoreParticipant coreParticipant4 = (CoreParticipant) this.coreParticipantAdapter.fromJson(reader);
                    if (coreParticipant4 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull2 = Util.unexpectedNull("sender", "sender", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull2, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull2;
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
                        JsonDataException jsonDataExceptionUnexpectedNull3 = Util.unexpectedNull("payload", "entryPayload", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull3, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull3;
                    }
                    l = l3;
                    l2 = l4;
                    str = str4;
                    coreParticipant = coreParticipant3;
                    break;
                case 3:
                    conversationEntryType = (ConversationEntryType) this.conversationEntryTypeAdapter.fromJson(reader);
                    if (conversationEntryType == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull4 = Util.unexpectedNull("entryType", "entryType", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull4, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull4;
                    }
                    l = l3;
                    l2 = l4;
                    str = str4;
                    coreParticipant = coreParticipant3;
                    break;
                case 4:
                    str3 = (String) this.stringAdapter.fromJson(reader);
                    if (str3 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull5 = Util.unexpectedNull("identifier", "identifier", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull5, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull5;
                    }
                    l = l3;
                    l2 = l4;
                    str = str4;
                    coreParticipant = coreParticipant3;
                    break;
                case 5:
                    l = (Long) this.longAdapter.fromJson(reader);
                    if (l == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull6 = Util.unexpectedNull("clientTimestamp", "clientTimestamp", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull6, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull6;
                    }
                    l2 = l4;
                    str = str4;
                    coreParticipant = coreParticipant3;
                    break;
                case 6:
                    l2 = (Long) this.longAdapter.fromJson(reader);
                    if (l2 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull7 = Util.unexpectedNull("timestamp", "transcriptedTimestamp", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull7, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull7;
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

    public void toJson(@NotNull JsonWriter writer, @Nullable ConversationEntrySerializedPayloadResponse value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("senderDisplayName");
        this.stringAdapter.toJson(writer, value_.getSenderDisplayName());
        writer.name("sender");
        this.coreParticipantAdapter.toJson(writer, value_.getSender());
        writer.name("entryPayload");
        this.stringAdapter.toJson(writer, value_.getPayload());
        writer.name("entryType");
        this.conversationEntryTypeAdapter.toJson(writer, value_.getEntryType());
        writer.name("identifier");
        this.stringAdapter.toJson(writer, value_.getIdentifier());
        writer.name("clientTimestamp");
        this.longAdapter.toJson(writer, Long.valueOf(value_.getClientTimestamp()));
        writer.name("transcriptedTimestamp");
        this.longAdapter.toJson(writer, Long.valueOf(value_.getTimestamp()));
        writer.endObject();
    }
}
