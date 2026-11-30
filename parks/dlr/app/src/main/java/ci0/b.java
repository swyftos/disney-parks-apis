package ci0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.StreamingToken;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.StreamingTokenMessageFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.StreamingTokenType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.StreamingTokenValidationResult;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0000*\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u0006*\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingToken;", "Lci0/a;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingToken;)Lci0/a;", "b", "(Lci0/a;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingToken;", "", "c", "(Ljava/util/List;)Ljava/util/List;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseStreamingToken.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseStreamingToken.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/streamingToken/DatabaseStreamingTokenKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n1617#2,9:81\n1869#2:90\n1870#2:92\n1626#2:93\n1068#2:94\n1#3:91\n*S KotlinDebug\n*F\n+ 1 DatabaseStreamingToken.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/streamingToken/DatabaseStreamingTokenKt\n*L\n79#1:81,9\n79#1:90\n79#1:92\n79#1:93\n79#1:94\n79#1:91\n*E\n"})
public final class b {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[StreamingTokenType.values().length];
            try {
                iArr[StreamingTokenType.MessageStreamingToken.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StreamingTokenType.StreamingTokenValidation.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: ci0.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 DatabaseStreamingToken.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/streamingToken/DatabaseStreamingTokenKt\n*L\n1#1,328:1\n79#2:329\n*E\n"})
    public static final class C0010b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((StreamingToken) t2).getSequenceNumber()), Integer.valueOf(((StreamingToken) t).getSequenceNumber()));
        }
    }

    @NotNull
    public static final ci0.a a(@NotNull StreamingToken streamingToken) {
        Intrinsics.checkNotNullParameter(streamingToken, "<this>");
        StreamingTokenType tokenType = streamingToken.getTokenType();
        int sequenceNumber = streamingToken.getSequenceNumber();
        long timestamp = streamingToken.getTimestamp();
        String targetMessageIdentifier = streamingToken.getTargetMessageIdentifier();
        int batchNumber = streamingToken.getBatchNumber();
        String turnId = streamingToken.getTurnId();
        StreamingToken.MessageStreamingToken messageStreamingToken = streamingToken instanceof StreamingToken.MessageStreamingToken ? (StreamingToken.MessageStreamingToken) streamingToken : null;
        StreamingTokenMessageFormat token = messageStreamingToken != null ? messageStreamingToken.getToken() : null;
        StreamingTokenMessageFormat.StreamingTextFormat streamingTextFormat = token instanceof StreamingTokenMessageFormat.StreamingTextFormat ? (StreamingTokenMessageFormat.StreamingTextFormat) token : null;
        String text = streamingTextFormat != null ? streamingTextFormat.getText() : null;
        StreamingToken.StreamingTokenValidation streamingTokenValidation = streamingToken instanceof StreamingToken.StreamingTokenValidation ? (StreamingToken.StreamingTokenValidation) streamingToken : null;
        return new ci0.a(tokenType, sequenceNumber, timestamp, targetMessageIdentifier, batchNumber, turnId, text, streamingTokenValidation != null ? streamingTokenValidation.getResult() : null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public static final StreamingToken b(@NotNull ci0.a aVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        int i = a.a[aVar.getTokenType().ordinal()];
        if (i == 1) {
            String text = aVar.getText();
            if (text != null) {
                return new StreamingToken.MessageStreamingToken(aVar.getSequenceNumber(), aVar.getTimestamp(), aVar.getTargetMessageIdentifier(), aVar.getBatchNumber(), aVar.getTurnId(), new StreamingTokenMessageFormat.StreamingTextFormat(text));
            }
            return null;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        StreamingTokenValidationResult streamingTokenValidationResult = aVar.getStreamingTokenValidationResult();
        if (streamingTokenValidationResult != null) {
            return new StreamingToken.StreamingTokenValidation(aVar.getSequenceNumber(), aVar.getTimestamp(), aVar.getTargetMessageIdentifier(), aVar.getBatchNumber(), aVar.getTurnId(), streamingTokenValidationResult);
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final List<StreamingToken> c(@NotNull List<ci0.a> list) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            StreamingToken streamingTokenB = b((ci0.a) it.next());
            if (streamingTokenB != null) {
                arrayList.add(streamingTokenB);
            }
        }
        return CollectionsKt.sortedWith(arrayList, new C0010b());
    }
}
