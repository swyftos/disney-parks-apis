package gh0;

import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntryStatus;
import d9.i0;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.i;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001JB\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u001e\b\u0002\u0010\t\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006H¦@¢\u0006\u0004\b\u000b\u0010\fJ±\u0001\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u001d0\u00190\u001c2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2~\u0010\u001b\u001az\b\u0001\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0018\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u001a0\u00190\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011H&¢\u0006\u0004\b\u001e\u0010\u001fJ,\u0010#\u001a\u00020\r2\u0006\u0010 \u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010\n2\b\u0010\"\u001a\u0004\u0018\u00010\rH¦@¢\u0006\u0004\b#\u0010$J \u0010'\u001a\u00020\r2\u0006\u0010 \u001a\u00020\n2\u0006\u0010&\u001a\u00020%H¦@¢\u0006\u0004\b'\u0010(J>\u0010)\u001a\u00020\r2\u0006\u0010 \u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\u001c\u0010\t\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006H¦@¢\u0006\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lgh0/b;", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "result", "", "isDirty", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "transactionBlock", "", "d", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "pageSize", "Ljava/util/UUID;", "conversationId", "Lkotlin/Function5;", "Lkotlin/ParameterName;", "name", "limit", "", "timestamp", "Lii0/a;", "comparison", "Lcom/salesforce/android/smi/common/api/Result;", "", "getConversationEntries", "Lzm0/i;", "Ld9/i0;", "e", "(ILjava/util/UUID;Lkotlin/jvm/functions/Function5;)Lzm0/i;", "id", "message", "code", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "status", "a", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface b {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: gh0.b$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.salesforce.android.smi.database.ConversationEntryStore$save$1", f = "ConversationEntryStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        public static final class C0042a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            int o;

            C0042a(Continuation<? super C0042a> continuation) {
                super(1, continuation);
            }

            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C0042a(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }

            public final Object invoke(Continuation<? super Unit> continuation) {
                return create(continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object a(b bVar, ConversationEntry conversationEntry, boolean z, Function1 function1, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: save");
            }
            if ((i & 2) != 0) {
                z = true;
            }
            if ((i & 4) != 0) {
                function1 = new C0042a(null);
            }
            return bVar.d(conversationEntry, z, function1, continuation);
        }
    }

    @Nullable
    Object a(@NotNull String str, @NotNull ConversationEntryStatus conversationEntryStatus, @NotNull Continuation<? super Integer> continuation);

    @Nullable
    Object b(@NotNull String str, @NotNull ConversationEntryStatus conversationEntryStatus, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Continuation<? super Integer> continuation);

    @Nullable
    Object c(@NotNull String str, @Nullable String str2, @Nullable Integer num, @NotNull Continuation<? super Integer> continuation);

    @Nullable
    Object d(@NotNull ConversationEntry conversationEntry, boolean z, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Continuation<? super String> continuation);

    @NotNull
    i<Result<i0<ConversationEntry>>> e(int pageSize, @NotNull UUID conversationId, @NotNull Function5<? super UUID, ? super Integer, ? super Long, ? super ii0.a, ? super Continuation<? super Result<? extends List<? extends ConversationEntry>>>, ? extends Object> getConversationEntries);
}
