package p000vh0;

import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.api.rest.QueryDirection;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntryStatus;
import com.salesforce.android.smi.network.data.domain.conversationEntry.CoreConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.NetworkError;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ChoicesFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import ln0.k;
import w8.i0;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u00019B3\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0087@¢\u0006\u0004\b\u0017\u0010\u0016J/\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001d0\u00140\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ$\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u00140\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b!\u0010\u0016JO\u0010)\u001a\u00020(2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00020\u000e2.\u0010'\u001a*\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u00140$j\u0014\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u0014`&H\u0007¢\u0006\u0004\b)\u0010*J\u001e\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b+\u0010\u0016JL\u00102\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010-\u001a\u00020,2\b\b\u0002\u0010.\u001a\u00020,2\u001e\b\u0002\u00101\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020(00\u0012\u0006\u0012\u0004\u0018\u00010\u00010/H\u0086@¢\u0006\u0004\b2\u00103J>\u00107\u001a\u00020\u001a2\u0006\u00104\u001a\u00020%2\u0006\u00106\u001a\u0002052\u001c\u00101\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020(00\u0012\u0006\u0012\u0004\u0018\u00010\u00010/H\u0086@¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006C"}, d2 = {"Lvh0/d;", "", "Lgj0/e;", "restService", "Lvh0/j;", "sessionContextRepository", "Lvh0/h;", "fileRepository", "Lxh0/b;", "conversationEntryStore", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Lgj0/e;Lvh0/j;Lvh0/h;Lxh0/b;Lkotlinx/coroutines/l0;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "conversationEntry", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;", "g", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)Ljava/util/List;", "Lcom/salesforce/android/smi/common/api/Result;", "f", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "Ljava/util/UUID;", "conversationId", "", "pageSize", "Lln0/i;", "Lw8/i0;", "h", "(Ljava/util/UUID;I)Lln0/i;", "Ljava/io/File;", "m", "Lkotlinx/coroutines/p0;", "scope", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "files", "", "i", "(Lkotlinx/coroutines/p0;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Ljava/util/HashMap;)V", "j", "", "isDirty", "includeAttachments", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "transactionBlock", "k", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;ZZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entryId", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "status", "o", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lgj0/e;", "b", "Lvh0/j;", "c", "Lvh0/h;", "d", "Lxh0/b;", "e", "Lkotlinx/coroutines/l0;", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConversationEntryRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationEntryRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/ConversationEntryRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,295:1\n1#2:296\n1#2:303\n49#3:297\n51#3:301\n46#4:298\n51#4:300\n105#5:299\n2756#6:302\n1869#6,2:304\n*S KotlinDebug\n*F\n+ 1 ConversationEntryRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/ConversationEntryRepository\n*L\n214#1:303\n116#1:297\n116#1:301\n116#1:298\n116#1:300\n116#1:299\n214#1:302\n243#1:304,2\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String g;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final gj0.e restService;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final p000vh0.j sessionContextRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final p000vh0.h fileRepository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final xh0.b conversationEntryStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final l0 ioDispatcher;

    /* JADX INFO: renamed from: vh0.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lvh0/d$a;", "", "<init>", "()V", "Lgj0/e;", "restService", "Lvh0/j;", "sessionContextRepository", "Lvh0/h;", "fileRepository", "Lxh0/b;", "conversationEntryStore", "Lkotlinx/coroutines/l0;", "ioDispatcher", "Lvh0/d;", "a", "(Lgj0/e;Lvh0/j;Lvh0/h;Lxh0/b;Lkotlinx/coroutines/l0;)Lvh0/d;", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ d b(Companion companion, gj0.e eVar, p000vh0.j jVar, p000vh0.h hVar, xh0.b bVar, l0 l0Var, int i, Object obj) {
            if ((i & 16) != 0) {
                l0Var = g1.b();
            }
            return companion.a(eVar, jVar, hVar, bVar, l0Var);
        }

        public final d a(gj0.e restService, p000vh0.j sessionContextRepository, p000vh0.h fileRepository, xh0.b conversationEntryStore, l0 ioDispatcher) {
            Intrinsics.checkNotNullParameter(restService, "restService");
            Intrinsics.checkNotNullParameter(sessionContextRepository, "sessionContextRepository");
            Intrinsics.checkNotNullParameter(fileRepository, "fileRepository");
            Intrinsics.checkNotNullParameter(conversationEntryStore, "conversationEntryStore");
            Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
            return new d(restService, sessionContextRepository, fileRepository, conversationEntryStore, ioDispatcher, null);
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationEntryRepository", f = "ConversationEntryRepository.kt", i = {0}, l = {53, 54}, m = "addConversationEntry", n = {"conversationEntry"}, s = {"L$0"}, v = 1)
    static final class b extends ContinuationImpl {
        Object j;
        /* synthetic */ Object k;
        int m;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return d.this.f(null, this);
        }
    }

    /* JADX INFO: renamed from: vh0.d$c, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lln0/j;", "Lcom/salesforce/android/smi/common/api/Result;", "Lw8/i0;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "", "<anonymous>", "(Lln0/j;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationEntryRepository$getPagedConversationEntriesFlow$1", f = "ConversationEntryRepository.kt", i = {0, 0}, l = {182, 200}, m = "invokeSuspend", n = {"$this$flow", "scope"}, s = {"L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nConversationEntryRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationEntryRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/ConversationEntryRepository$getPagedConversationEntriesFlow$1\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,295:1\n375#2:296\n*S KotlinDebug\n*F\n+ 1 ConversationEntryRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/ConversationEntryRepository$getPagedConversationEntriesFlow$1\n*L\n181#1:296\n*E\n"})
    static final class j extends SuspendLambda implements Function2<ln0.j<? super Result<? extends i0<ConversationEntry>>>, Continuation<? super Unit>, Object> {
        Object j;
        int k;
        private /* synthetic */ Object l;
        final /* synthetic */ int n;
        final /* synthetic */ UUID o;

        /* JADX INFO: renamed from: vh0.d$c$a */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002.\u0010\b\u001a*\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00000\u0004j\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0000`\u0007H\n¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lcom/salesforce/android/smi/common/api/Result;", "Lw8/i0;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "result", "Ljava/util/HashMap;", "", "Ljava/io/File;", "Lkotlin/collections/HashMap;", "files", "<anonymous>", "(Lcom/salesforce/android/smi/common/api/Result;Ljava/util/HashMap;)Lcom/salesforce/android/smi/common/api/Result;"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationEntryRepository$getPagedConversationEntriesFlow$1$combinedFlow$1", f = "ConversationEntryRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function3<Result<? extends i0<ConversationEntry>>, HashMap<String, Result<? extends File>>, Continuation<? super Result<? extends i0<ConversationEntry>>>, Object> {
            int j;
            /* synthetic */ Object k;
            /* synthetic */ Object l;
            final /* synthetic */ d m;
            final /* synthetic */ p0 n;

            /* JADX INFO: renamed from: vh0.d$c$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "entries"}, k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationEntryRepository$getPagedConversationEntriesFlow$1$combinedFlow$1$1$1", f = "ConversationEntryRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            @SourceDebugExtension({"SMAP\nConversationEntryRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationEntryRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/ConversationEntryRepository$getPagedConversationEntriesFlow$1$combinedFlow$1$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,295:1\n1#2:296\n*E\n"})
            static final class C0043a extends SuspendLambda implements Function2<ConversationEntry, Continuation<? super ConversationEntry>, Object> {
                int j;
                /* synthetic */ Object k;
                final /* synthetic */ d l;
                final /* synthetic */ p0 m;
                final /* synthetic */ HashMap<String, Result<File>> n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0043a(d dVar, p0 p0Var, HashMap<String, Result<File>> map, Continuation<? super C0043a> continuation) {
                    super(2, continuation);
                    this.l = dVar;
                    this.m = p0Var;
                    this.n = map;
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(ConversationEntry conversationEntry, Continuation<? super ConversationEntry> continuation) {
                    return create(conversationEntry, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0043a c0043a = new C0043a(this.l, this.m, this.n, continuation);
                    c0043a.k = obj;
                    return c0043a;
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.j != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    ConversationEntry conversationEntry = (ConversationEntry) this.k;
                    this.l.i(this.m, conversationEntry, this.n);
                    return conversationEntry;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, p0 p0Var, Continuation<? super a> continuation) {
                super(3, continuation);
                this.m = dVar;
                this.n = p0Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Result d(d dVar, p0 p0Var, HashMap map, i0 i0Var) {
                return new Result.Success(w8.l0.c(i0Var, new C0043a(dVar, p0Var, map, null)));
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Result<i0<ConversationEntry>> result, HashMap<String, Result<File>> map, Continuation<? super Result<i0<ConversationEntry>>> continuation) {
                a aVar = new a(this.m, this.n, continuation);
                aVar.k = result;
                aVar.l = map;
                return aVar.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Result result = (Result) this.k;
                final HashMap map = (HashMap) this.l;
                final d dVar = this.m;
                final p0 p0Var = this.n;
                return com.salesforce.android.smi.common.api.ResultKt.map(result, new Function1() { // from class: vh0.e
                    public final Object invoke(Object obj2) {
                        return d.j.a.d(dVar, p0Var, map, (i0) obj2);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: vh0.d$c$b */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final /* synthetic */ class b extends FunctionReferenceImpl implements Function5<UUID, Integer, Long, QueryDirection, Continuation<? super Result<? extends List<? extends ConversationEntry>>>, Object>, SuspendFunction {
            b(Object obj) {
                super(5, obj, gj0.e.class, "getConversationEntries", "getConversationEntries(Ljava/util/UUID;ILjava/lang/Long;Lcom/salesforce/android/smi/network/api/rest/QueryDirection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            public final Object a(UUID uuid, int i, Long l, QueryDirection queryDirection, Continuation<? super Result<? extends List<? extends ConversationEntry>>> continuation) {
                return ((gj0.e) ((CallableReference) this).receiver).C(uuid, i, l, queryDirection, continuation);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return a((UUID) obj, ((Number) obj2).intValue(), (Long) obj3, (QueryDirection) obj4, (Continuation) obj5);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(int i, UUID uuid, Continuation<? super j> continuation) {
            super(2, continuation);
            this.n = i;
            this.o = uuid;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            j jVar = d.this.new j(this.n, this.o, continuation);
            jVar.l = obj;
            return jVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x007e, code lost:
        
            if (ln0.k.x(r3, r9, r8) == r0) goto L16;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            p0 p0VarA;
            ln0.j jVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.k;
            if (i != 0) {
                if (i == 1) {
                    p0VarA = (p0) this.j;
                    jVar = (ln0.j) this.l;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            ln0.j jVar2 = (ln0.j) this.l;
            p0VarA = q0.a(getContext());
            Result.Loading loading = Result.Loading.INSTANCE;
            this.l = jVar2;
            this.j = p0VarA;
            this.k = 1;
            if (jVar2.emit(loading, this) != coroutine_suspended) {
                jVar = jVar2;
            }
            return coroutine_suspended;
            ln0.i iVarM = k.m(d.this.conversationEntryStore.e(this.n, this.o, new b(d.this.restService)), d.this.fileRepository.g(), new a(d.this, p0VarA, null));
            this.l = null;
            this.j = null;
            this.k = 2;
        }

        public final Object invoke(ln0.j<? super Result<i0<ConversationEntry>>> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: vh0.d$d, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationEntryRepository$loadAttachments$1$1", f = "ConversationEntryRepository.kt", i = {}, l = {217}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0044d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ FileAsset l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0044d(FileAsset fileAsset, Continuation<? super C0044d> continuation) {
            super(2, continuation);
            this.l = fileAsset;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new C0044d(this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                p000vh0.h hVar = d.this.fileRepository;
                FileAsset fileAsset = this.l;
                this.j = 1;
                if (hVar.h(fileAsset, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationEntryRepository", f = "ConversationEntryRepository.kt", i = {0}, l = {234, 235}, m = "resendConversationEntry", n = {"conversationEntry"}, s = {"L$0"}, v = 1)
    static final class e extends ContinuationImpl {
        Object j;
        /* synthetic */ Object k;
        int m;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return d.this.j(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationEntryRepository$save$4", f = "ConversationEntryRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    public static final class f extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int j;

        f(Continuation<? super f> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new f(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationEntryRepository$save$5", f = "ConversationEntryRepository.kt", i = {}, l = {252, 254}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
        Object j;
        int k;
        final /* synthetic */ ConversationEntry m;
        final /* synthetic */ boolean n;
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> o;
        final /* synthetic */ boolean p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(ConversationEntry conversationEntry, boolean z, Function1<? super Continuation<? super Unit>, ? extends Object> function1, boolean z2, Continuation<? super g> continuation) {
            super(2, continuation);
            this.m = conversationEntry;
            this.n = z;
            this.o = function1;
            this.p = z2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new g(this.m, this.n, this.o, this.p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.k;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                xh0.b bVar = d.this.conversationEntryStore;
                ConversationEntry conversationEntry = this.m;
                boolean z = this.n;
                Function1<Continuation<? super Unit>, Object> function1 = this.o;
                this.k = 1;
                obj = bVar.d(conversationEntry, z, function1, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = this.j;
                ResultKt.throwOnFailure(obj);
                return obj2;
            }
            ResultKt.throwOnFailure(obj);
            boolean z2 = this.p;
            d dVar = d.this;
            ConversationEntry conversationEntry2 = this.m;
            if (z2) {
                this.j = obj;
                this.k = 2;
                if (dVar.m(conversationEntry2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }

        public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "", "Lcom/salesforce/android/smi/common/api/Result;", "Ljava/io/File;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationEntryRepository$saveAttachments$2", f = "ConversationEntryRepository.kt", i = {}, l = {205}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends Result<? extends File>>>, Object> {
        int j;
        final /* synthetic */ ConversationEntry l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(ConversationEntry conversationEntry, Continuation<? super h> continuation) {
            super(2, continuation);
            this.l = conversationEntry;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new h(this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            p000vh0.h hVar = d.this.fileRepository;
            List<? extends FileAsset> listG = d.this.g(this.l);
            this.j = 1;
            Object objI = hVar.i(listG, this);
            return objI == coroutine_suspended ? coroutine_suspended : objI;
        }

        public final Object invoke(p0 p0Var, Continuation<? super List<? extends Result<? extends File>>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\t\u0010\u0007J\u001c\u0010\u000e\u001a\u00020\r2\n\u0010\f\u001a\u00060\nj\u0002`\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"vh0/d$i", "Lvh0/c;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "i", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "response", "j", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", "k", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "", "b", "(Ljava/lang/Exception;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nConversationEntryRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationEntryRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/ConversationEntryRepository$sendConversationEntry$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,295:1\n1563#2:296\n1634#2,3:297\n*S KotlinDebug\n*F\n+ 1 ConversationEntryRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/ConversationEntryRepository$sendConversationEntry$2\n*L\n71#1:296\n71#1:297,3\n*E\n"})
    public static final class i extends c<ConversationEntry, ConversationEntry> {
        final /* synthetic */ ConversationEntry e;
        final /* synthetic */ d f;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationEntryRepository$sendConversationEntry$2", f = "ConversationEntryRepository.kt", i = {0}, l = {90, 92, 94}, m = "handleException", n = {"e"}, s = {"L$0"}, v = 1)
        static final class a extends ContinuationImpl {
            Object j;
            /* synthetic */ Object k;
            int m;

            a(Continuation<? super a> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.k = obj;
                this.m |= Integer.MIN_VALUE;
                return i.this.b(null, this);
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationEntryRepository$sendConversationEntry$2", f = "ConversationEntryRepository.kt", i = {0}, l = {72, 76}, m = "sendRequest", n = {"destination$iv$iv"}, s = {"L$1"}, v = 1)
        static final class b extends ContinuationImpl {
            Object j;
            Object k;
            Object l;
            Object m;
            Object n;
            /* synthetic */ Object o;
            int q;

            b(Continuation<? super b> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.o = obj;
                this.q |= Integer.MIN_VALUE;
                return i.this.i(this);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(ConversationEntry conversationEntry, d dVar, l0 l0Var) {
            super(l0Var);
            this.e = conversationEntry;
            this.f = dVar;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x007b  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0091, code lost:
        
            if (r8.a(r7, r9, r0) == r1) goto L28;
         */
        @Override // p000vh0.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object b(Exception exc, Continuation<? super Unit> continuation) {
            a aVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i = aVar.m;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.m = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            } else {
                aVar = new a(continuation);
            }
            Object obj = aVar.k;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = aVar.m;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                aVar.j = exc;
                aVar.m = 1;
                if (super.b(exc, aVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                exc = (Exception) aVar.j;
                ResultKt.throwOnFailure(obj);
            } else if (i2 == 2) {
                ResultKt.throwOnFailure(obj);
                xh0.b bVar = this.f.conversationEntryStore;
                String entryId = this.e.getEntryId();
                ConversationEntryStatus conversationEntryStatus = ConversationEntryStatus.Error;
                aVar.j = null;
                aVar.m = 3;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            if (exc instanceof NetworkError) {
                xh0.b bVar2 = this.f.conversationEntryStore;
                String entryId2 = this.e.getEntryId();
                String message = exc.getMessage();
                Integer numBoxInt = Boxing.boxInt(((NetworkError) exc).getCode());
                aVar.j = null;
                aVar.m = 2;
                if (bVar2.c(entryId2, message, numBoxInt, aVar) != coroutine_suspended) {
                    xh0.b bVar3 = this.f.conversationEntryStore;
                    String entryId3 = this.e.getEntryId();
                    ConversationEntryStatus conversationEntryStatus2 = ConversationEntryStatus.Error;
                    aVar.j = null;
                    aVar.m = 3;
                }
            } else {
                xh0.b bVar4 = this.f.conversationEntryStore;
                String entryId4 = this.e.getEntryId();
                ConversationEntryStatus conversationEntryStatus3 = ConversationEntryStatus.Error;
                aVar.j = null;
                aVar.m = 3;
            }
            return coroutine_suspended;
        }

        /* JADX WARN: Code duplicated, block: B:23:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:25:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:28:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:32:0x00d9  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00c4 -> B:29:0x00c5). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00ce -> B:31:0x00cf). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p000vh0.c
        public java.lang.Object i(kotlin.coroutines.Continuation<? super com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry> r10) {
            /*
                Method dump skipped, instruction units count: 306
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: vh0.d.i.i(kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // p000vh0.c
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Object f(ConversationEntry conversationEntry, Continuation<? super ConversationEntry> continuation) {
            return CoreConversationEntry.copy$default(new CoreConversationEntry(conversationEntry), null, null, null, null, null, null, null, 0L, ConversationEntryStatus.Sent, null, null, 1791, null);
        }

        @Override // p000vh0.c
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Object g(ConversationEntry conversationEntry, Continuation<? super ConversationEntry> continuation) {
            return conversationEntry;
        }
    }

    static {
        String name = d.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        g = name;
    }

    public /* synthetic */ d(gj0.e eVar, p000vh0.j jVar, p000vh0.h hVar, xh0.b bVar, l0 l0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, jVar, hVar, bVar, l0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<FileAsset> g(ConversationEntry conversationEntry) {
        List<FileAsset> listListOf;
        EntryPayload payload = conversationEntry.getPayload();
        Message message = payload instanceof Message ? (Message) payload : null;
        MessageFormat content = message != null ? message.getContent() : null;
        if (content instanceof StaticContentFormat.AttachmentsFormat) {
            return ((StaticContentFormat.AttachmentsFormat) content).getAttachments();
        }
        if (!(content instanceof StaticContentFormat.RichLinkFormat)) {
            return content instanceof ChoicesFormat.CarouselFormat ? ((ChoicesFormat.CarouselFormat) content).getImages() : CollectionsKt.emptyList();
        }
        FileAsset.ImageAsset.RichLinkImage image = ((StaticContentFormat.RichLinkFormat) content).getImage();
        return (image == null || (listListOf = CollectionsKt.listOf(image)) == null) ? CollectionsKt.emptyList() : listListOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object l(d dVar, ConversationEntry conversationEntry, boolean z, boolean z2, Function1 function1, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        boolean z3 = z;
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        boolean z4 = z2;
        if ((i2 & 8) != 0) {
            function1 = new f(null);
        }
        return dVar.k(conversationEntry, z3, z4, function1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
    
        if (r12 == r0) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(ConversationEntry conversationEntry, Continuation<? super Result<? extends ConversationEntry>> continuation) {
        b bVar;
        d dVar;
        ConversationEntry conversationEntry2;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i2 = bVar.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.m = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        b bVar2 = bVar;
        Object objN = bVar2.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = bVar2.m;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objN);
                bVar2.j = conversationEntry;
                bVar2.m = 1;
                dVar = this;
                if (l(dVar, conversationEntry, false, true, null, bVar2, 10, null) != coroutine_suspended) {
                    conversationEntry2 = conversationEntry;
                }
                return coroutine_suspended;
            }
            if (i3 == 1) {
                conversationEntry2 = (ConversationEntry) bVar2.j;
                ResultKt.throwOnFailure(objN);
                dVar = this;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objN);
            }
            return (Result) objN;
            bVar2.j = null;
            bVar2.m = 2;
            objN = dVar.n(conversationEntry2, bVar2);
        } catch (Exception e2) {
            return new Result.Error(e2);
        }
    }

    public final ln0.i<Result<i0<ConversationEntry>>> h(UUID conversationId, int pageSize) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return k.J(new j(pageSize, conversationId, null));
    }

    public final void i(p0 scope, ConversationEntry conversationEntry, HashMap<String, Result<File>> files) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(conversationEntry, "conversationEntry");
        Intrinsics.checkNotNullParameter(files, "files");
        for (FileAsset fileAsset : g(conversationEntry)) {
            Result<File> result = files.get(fileAsset.getId());
            fileAsset.setFile(result != null ? (File) com.salesforce.android.smi.common.api.ResultKt.getData(result) : null);
            kotlinx.coroutines.i.d(scope, this.ioDispatcher, (r0) null, new C0044d(fileAsset, null), 2, (Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005b, code lost:
    
        if (r8 == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(ConversationEntry conversationEntry, Continuation<? super Result<? extends ConversationEntry>> continuation) {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i2 = eVar.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar.m = i2 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objN = eVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = eVar.m;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    conversationEntry = (ConversationEntry) eVar.j;
                    ResultKt.throwOnFailure(objN);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objN);
                }
                return (Result) objN;
            }
            ResultKt.throwOnFailure(objN);
            xh0.b bVar = this.conversationEntryStore;
            String entryId = conversationEntry.getEntryId();
            ConversationEntryStatus conversationEntryStatus = ConversationEntryStatus.Sending;
            eVar.j = conversationEntry;
            eVar.m = 1;
            if (bVar.a(entryId, conversationEntryStatus, eVar) == coroutine_suspended) {
            }
            return coroutine_suspended;
            eVar.j = null;
            eVar.m = 2;
            objN = n(conversationEntry, eVar);
        } catch (Exception e2) {
            return new Result.Error(e2);
        }
    }

    public final Object k(ConversationEntry conversationEntry, boolean z, boolean z2, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super String> continuation) {
        return kotlinx.coroutines.i.g(this.ioDispatcher, new g(conversationEntry, z, function1, z2, null), continuation);
    }

    public final Object m(ConversationEntry conversationEntry, Continuation<? super List<? extends Result<? extends File>>> continuation) {
        return kotlinx.coroutines.i.g(this.ioDispatcher, new h(conversationEntry, null), continuation);
    }

    public final Object n(ConversationEntry conversationEntry, Continuation<? super Result<? extends ConversationEntry>> continuation) {
        return new i(conversationEntry, this, this.ioDispatcher).d(continuation);
    }

    public final Object o(String str, ConversationEntryStatus conversationEntryStatus, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Integer> continuation) {
        return this.conversationEntryStore.b(str, conversationEntryStatus, function1, continuation);
    }

    private d(gj0.e eVar, p000vh0.j jVar, p000vh0.h hVar, xh0.b bVar, l0 l0Var) {
        this.restService = eVar;
        this.sessionContextRepository = jVar;
        this.fileRepository = hVar;
        this.conversationEntryStore = bVar;
        this.ioDispatcher = l0Var;
    }
}
