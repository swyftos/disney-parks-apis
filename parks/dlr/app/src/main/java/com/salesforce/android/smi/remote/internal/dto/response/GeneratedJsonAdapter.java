package com.salesforce.android.smi.remote.internal.dto.response;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.ConversationEntryType;
import com.salesforce.android.smi.network.data.domain.participant.CoreParticipant;
import com.squareup.moshi.h;
import com.squareup.moshi.j;
import com.squareup.moshi.m;
import com.squareup.moshi.s;
import com.squareup.moshi.v;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mk0.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.salesforce.android.smi.remote.internal.dto.response.ConversationEntrySerializedPayloadResponseJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018R\u001e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/salesforce/android/smi/remote/internal/dto/response/ConversationEntrySerializedPayloadResponseJsonAdapter;", "Lcom/squareup/moshi/h;", "Lcom/salesforce/android/smi/remote/internal/dto/response/ConversationEntrySerializedPayloadResponse;", "Lcom/squareup/moshi/v;", "moshi", "<init>", "(Lcom/squareup/moshi/v;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/m;", "reader", "fromJson", "(Lcom/squareup/moshi/m;)Lcom/salesforce/android/smi/remote/internal/dto/response/ConversationEntrySerializedPayloadResponse;", "Lcom/squareup/moshi/s;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/s;Lcom/salesforce/android/smi/remote/internal/dto/response/ConversationEntrySerializedPayloadResponse;)V", "Lcom/squareup/moshi/m$a;", "options", "Lcom/squareup/moshi/m$a;", "stringAdapter", "Lcom/squareup/moshi/h;", "Lcom/salesforce/android/smi/network/data/domain/participant/CoreParticipant;", "coreParticipantAdapter", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "conversationEntryTypeAdapter", "", "longAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConversationEntrySerializedPayloadResponseJsonAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationEntrySerializedPayloadResponseJsonAdapter.kt\ncom/salesforce/android/smi/remote/internal/dto/response/ConversationEntrySerializedPayloadResponseJsonAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n1#2:151\n*E\n"})
public final class GeneratedJsonAdapter extends h<ConversationEntrySerializedPayloadResponse> {

    @Nullable
    private volatile Constructor<ConversationEntrySerializedPayloadResponse> constructorRef;

    @NotNull
    private final h<ConversationEntryType> conversationEntryTypeAdapter;

    @NotNull
    private final h<CoreParticipant> coreParticipantAdapter;

    @NotNull
    private final h<Long> longAdapter;

    @NotNull
    private final m.a options;

    @NotNull
    private final h<String> stringAdapter;

    public GeneratedJsonAdapter(@NotNull v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "moshi");
        m.a aVarA = m.a.a(new String[]{"senderDisplayName", "sender", "entryPayload", "entryType", "identifier", "clientTimestamp", "transcriptedTimestamp"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        h<String> hVarF = vVar.f(String.class, SetsKt.emptySet(), "senderDisplayName");
        Intrinsics.checkNotNullExpressionValue(hVarF, "adapter(...)");
        this.stringAdapter = hVarF;
        h<CoreParticipant> hVarF2 = vVar.f(CoreParticipant.class, SetsKt.emptySet(), "sender");
        Intrinsics.checkNotNullExpressionValue(hVarF2, "adapter(...)");
        this.coreParticipantAdapter = hVarF2;
        h<ConversationEntryType> hVarF3 = vVar.f(ConversationEntryType.class, SetsKt.emptySet(), "entryType");
        Intrinsics.checkNotNullExpressionValue(hVarF3, "adapter(...)");
        this.conversationEntryTypeAdapter = hVarF3;
        h<Long> hVarF4 = vVar.f(Long.TYPE, SetsKt.emptySet(), "clientTimestamp");
        Intrinsics.checkNotNullExpressionValue(hVarF4, "adapter(...)");
        this.longAdapter = hVarF4;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("GeneratedJsonAdapter(");
        sb.append("ConversationEntrySerializedPayloadResponse");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.j */
    @NotNull
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public ConversationEntrySerializedPayloadResponse m376fromJson(@NotNull m reader) throws j {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.n();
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
            if (!reader.D()) {
                CoreParticipant coreParticipant2 = coreParticipant;
                reader.u();
                if (str4 == null) {
                    j jVarO = c.o("senderDisplayName", "senderDisplayName", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarO, "missingProperty(...)");
                    throw jVarO;
                }
                if (coreParticipant2 == null) {
                    j jVarO2 = c.o("sender", "sender", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarO2, "missingProperty(...)");
                    throw jVarO2;
                }
                if (str2 == null) {
                    j jVarO3 = c.o("payload", "entryPayload", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarO3, "missingProperty(...)");
                    throw jVarO3;
                }
                if (conversationEntryType == null) {
                    j jVarO4 = c.o("entryType", "entryType", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarO4, "missingProperty(...)");
                    throw jVarO4;
                }
                if (str3 == null) {
                    j jVarO5 = c.o("identifier", "identifier", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarO5, "missingProperty(...)");
                    throw jVarO5;
                }
                if (l3 == null) {
                    j jVarO6 = c.o("clientTimestamp", "clientTimestamp", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarO6, "missingProperty(...)");
                    throw jVarO6;
                }
                long jLongValue = l3.longValue();
                if (l4 != null) {
                    return new ConversationEntrySerializedPayloadResponse(str4, coreParticipant2, str2, conversationEntryType, str3, jLongValue, l4.longValue(), null, 128, null);
                }
                j jVarO7 = c.o("timestamp", "transcriptedTimestamp", reader);
                Intrinsics.checkNotNullExpressionValue(jVarO7, "missingProperty(...)");
                throw jVarO7;
            }
            CoreParticipant coreParticipant3 = coreParticipant;
            switch (reader.k0(this.options)) {
                case -1:
                    reader.r0();
                    reader.v0();
                    l = l3;
                    l2 = l4;
                    str = str4;
                    coreParticipant = coreParticipant3;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(reader);
                    if (str == null) {
                        j jVarX = c.x("senderDisplayName", "senderDisplayName", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX, "unexpectedNull(...)");
                        throw jVarX;
                    }
                    l = l3;
                    l2 = l4;
                    coreParticipant = coreParticipant3;
                    break;
                    break;
                case 1:
                    CoreParticipant coreParticipant4 = (CoreParticipant) this.coreParticipantAdapter.fromJson(reader);
                    if (coreParticipant4 == null) {
                        j jVarX2 = c.x("sender", "sender", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX2, "unexpectedNull(...)");
                        throw jVarX2;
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
                        j jVarX3 = c.x("payload", "entryPayload", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX3, "unexpectedNull(...)");
                        throw jVarX3;
                    }
                    l = l3;
                    l2 = l4;
                    str = str4;
                    coreParticipant = coreParticipant3;
                    break;
                case 3:
                    conversationEntryType = (ConversationEntryType) this.conversationEntryTypeAdapter.fromJson(reader);
                    if (conversationEntryType == null) {
                        j jVarX4 = c.x("entryType", "entryType", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX4, "unexpectedNull(...)");
                        throw jVarX4;
                    }
                    l = l3;
                    l2 = l4;
                    str = str4;
                    coreParticipant = coreParticipant3;
                    break;
                case 4:
                    str3 = (String) this.stringAdapter.fromJson(reader);
                    if (str3 == null) {
                        j jVarX5 = c.x("identifier", "identifier", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX5, "unexpectedNull(...)");
                        throw jVarX5;
                    }
                    l = l3;
                    l2 = l4;
                    str = str4;
                    coreParticipant = coreParticipant3;
                    break;
                case 5:
                    l = (Long) this.longAdapter.fromJson(reader);
                    if (l == null) {
                        j jVarX6 = c.x("clientTimestamp", "clientTimestamp", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX6, "unexpectedNull(...)");
                        throw jVarX6;
                    }
                    l2 = l4;
                    str = str4;
                    coreParticipant = coreParticipant3;
                    break;
                case 6:
                    l2 = (Long) this.longAdapter.fromJson(reader);
                    if (l2 == null) {
                        j jVarX7 = c.x("timestamp", "transcriptedTimestamp", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX7, "unexpectedNull(...)");
                        throw jVarX7;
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

    public void toJson(@NotNull s writer, @Nullable ConversationEntrySerializedPayloadResponse value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.q();
        writer.Q("senderDisplayName");
        this.stringAdapter.toJson(writer, value_.getSenderDisplayName());
        writer.Q("sender");
        this.coreParticipantAdapter.toJson(writer, value_.getSender());
        writer.Q("entryPayload");
        this.stringAdapter.toJson(writer, value_.getPayload());
        writer.Q("entryType");
        this.conversationEntryTypeAdapter.toJson(writer, value_.getEntryType());
        writer.Q("identifier");
        this.stringAdapter.toJson(writer, value_.getIdentifier());
        writer.Q("clientTimestamp");
        this.longAdapter.toJson(writer, Long.valueOf(value_.getClientTimestamp()));
        writer.Q("transcriptedTimestamp");
        this.longAdapter.toJson(writer, Long.valueOf(value_.getTimestamp()));
        writer.H();
    }
}
