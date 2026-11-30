package p001xi0;

import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.salesforce.android.smi.common.api.Result;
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
import d9.i0;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.k;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u00019B3\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0087@¢\u0006\u0004\b\u0017\u0010\u0016J/\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001d0\u00140\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ$\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u00140\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b!\u0010\u0016JO\u0010)\u001a\u00020(2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00020\u000e2.\u0010'\u001a*\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u00140$j\u0014\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u0014`&H\u0007¢\u0006\u0004\b)\u0010*J\u001e\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b+\u0010\u0016JL\u00102\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010-\u001a\u00020,2\b\b\u0002\u0010.\u001a\u00020,2\u001e\b\u0002\u00101\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020(00\u0012\u0006\u0012\u0004\u0018\u00010\u00010/H\u0086@¢\u0006\u0004\b2\u00103J>\u00107\u001a\u00020\u001a2\u0006\u00104\u001a\u00020%2\u0006\u00106\u001a\u0002052\u001c\u00101\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020(00\u0012\u0006\u0012\u0004\u0018\u00010\u00010/H\u0086@¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006C"}, d2 = {"Lxi0/d;", "", "Ljk0/e;", "restService", "Lxi0/j;", "sessionContextRepository", "Lxi0/h;", "fileRepository", "Lzi0/b;", "conversationEntryStore", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Ljk0/e;Lxi0/j;Lxi0/h;Lzi0/b;Lkotlinx/coroutines/l0;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "conversationEntry", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;", "g", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)Ljava/util/List;", "Lcom/salesforce/android/smi/common/api/Result;", "f", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "Ljava/util/UUID;", "conversationId", "", "pageSize", "Lpo0/i;", "Ld9/i0;", "h", "(Ljava/util/UUID;I)Lpo0/i;", "Ljava/io/File;", "m", "Lkotlinx/coroutines/p0;", "scope", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "files", "", "i", "(Lkotlinx/coroutines/p0;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Ljava/util/HashMap;)V", "j", "", "isDirty", "includeAttachments", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "transactionBlock", "k", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;ZZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entryId", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "status", "o", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ljk0/e;", "b", "Lxi0/j;", "c", "Lxi0/h;", "d", "Lzi0/b;", "e", "Lkotlinx/coroutines/l0;", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConversationEntryRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationEntryRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/ConversationEntryRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,295:1\n1#2:296\n1#2:303\n49#3:297\n51#3:301\n46#4:298\n51#4:300\n105#5:299\n2756#6:302\n1869#6,2:304\n*S KotlinDebug\n*F\n+ 1 ConversationEntryRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/ConversationEntryRepository\n*L\n214#1:303\n116#1:297\n116#1:301\n116#1:298\n116#1:300\n116#1:299\n214#1:302\n243#1:304,2\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String g;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final jk0.e restService;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final p001xi0.j sessionContextRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final p001xi0.h fileRepository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final zi0.b conversationEntryStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final l0 ioDispatcher;

    /* JADX INFO: renamed from: xi0.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lxi0/d$a;", "", "<init>", "()V", "Ljk0/e;", "restService", "Lxi0/j;", "sessionContextRepository", "Lxi0/h;", "fileRepository", "Lzi0/b;", "conversationEntryStore", "Lkotlinx/coroutines/l0;", "ioDispatcher", "Lxi0/d;", "a", "(Ljk0/e;Lxi0/j;Lxi0/h;Lzi0/b;Lkotlinx/coroutines/l0;)Lxi0/d;", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ d b(Companion companion, jk0.e eVar, p001xi0.j jVar, p001xi0.h hVar, zi0.b bVar, l0 l0Var, int i, Object obj) {
            if ((i & 16) != 0) {
                l0Var = g1.b();
            }
            return companion.a(eVar, jVar, hVar, bVar, l0Var);
        }

        @NotNull
        public final d a(@NotNull jk0.e restService, @NotNull p001xi0.j sessionContextRepository, @NotNull p001xi0.h fileRepository, @NotNull zi0.b conversationEntryStore, @NotNull l0 ioDispatcher) {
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
        Object o;
        /* synthetic */ Object p;
        int r;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return d.this.f(null, this);
        }
    }

    /* JADX INFO: renamed from: xi0.d$c, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lpo0/j;", "Lcom/salesforce/android/smi/common/api/Result;", "Ld9/i0;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "", "<anonymous>", "(Lpo0/j;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationEntryRepository$getPagedConversationEntriesFlow$1", f = "ConversationEntryRepository.kt", i = {0, 0}, l = {182, 200}, m = "invokeSuspend", n = {"$this$flow", "scope"}, s = {"L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nConversationEntryRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationEntryRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/ConversationEntryRepository$getPagedConversationEntriesFlow$1\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,295:1\n375#2:296\n*S KotlinDebug\n*F\n+ 1 ConversationEntryRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/ConversationEntryRepository$getPagedConversationEntriesFlow$1\n*L\n181#1:296\n*E\n"})
    static final class j extends SuspendLambda implements Function2<po0.j<? super Result<? extends i0<ConversationEntry>>>, Continuation<? super Unit>, Object> {
        Object o;
        int p;
        private /* synthetic */ Object q;
        final /* synthetic */ int s;
        final /* synthetic */ UUID t;

        /* JADX INFO: renamed from: xi0.d$c$a */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002.\u0010\b\u001a*\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00000\u0004j\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0000`\u0007H\n¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lcom/salesforce/android/smi/common/api/Result;", "Ld9/i0;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "result", "Ljava/util/HashMap;", "", "Ljava/io/File;", "Lkotlin/collections/HashMap;", "files", "<anonymous>", "(Lcom/salesforce/android/smi/common/api/Result;Ljava/util/HashMap;)Lcom/salesforce/android/smi/common/api/Result;"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationEntryRepository$getPagedConversationEntriesFlow$1$combinedFlow$1", f = "ConversationEntryRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function3<Result<? extends i0<ConversationEntry>>, HashMap<String, Result<? extends File>>, Continuation<? super Result<? extends i0<ConversationEntry>>>, Object> {
            int o;
            /* synthetic */ Object p;
            /* synthetic */ Object q;
            final /* synthetic */ d r;
            final /* synthetic */ p0 s;

            /* JADX INFO: renamed from: xi0.d$c$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "entries"}, k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationEntryRepository$getPagedConversationEntriesFlow$1$combinedFlow$1$1$1", f = "ConversationEntryRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            @SourceDebugExtension({"SMAP\nConversationEntryRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationEntryRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/ConversationEntryRepository$getPagedConversationEntriesFlow$1$combinedFlow$1$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,295:1\n1#2:296\n*E\n"})
            static final class C0062a extends SuspendLambda implements Function2<ConversationEntry, Continuation<? super ConversationEntry>, Object> {
                int o;
                /* synthetic */ Object p;
                final /* synthetic */ d q;
                final /* synthetic */ p0 r;
                final /* synthetic */ HashMap<String, Result<File>> s;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0062a(d dVar, p0 p0Var, HashMap<String, Result<File>> map, Continuation<? super C0062a> continuation) {
                    super(2, continuation);
                    this.q = dVar;
                    this.r = p0Var;
                    this.s = map;
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(ConversationEntry conversationEntry, Continuation<? super ConversationEntry> continuation) {
                    return create(conversationEntry, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0062a c0062a = new C0062a(this.q, this.r, this.s, continuation);
                    c0062a.p = obj;
                    return c0062a;
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.o != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    ConversationEntry conversationEntry = (ConversationEntry) this.p;
                    this.q.i(this.r, conversationEntry, this.s);
                    return conversationEntry;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, p0 p0Var, Continuation<? super a> continuation) {
                super(3, continuation);
                this.r = dVar;
                this.s = p0Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Result d(d dVar, p0 p0Var, HashMap map, i0 i0Var) {
                return new Result.Success(d9.l0.c(i0Var, new C0062a(dVar, p0Var, map, null)));
            }

            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Result<i0<ConversationEntry>> result, HashMap<String, Result<File>> map, Continuation<? super Result<i0<ConversationEntry>>> continuation) {
                a aVar = new a(this.r, this.s, continuation);
                aVar.p = result;
                aVar.q = map;
                return aVar.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Result result = (Result) this.p;
                final HashMap map = (HashMap) this.q;
                final d dVar = this.r;
                final p0 p0Var = this.s;
                return com.salesforce.android.smi.common.api.ResultKt.map(result, new Function1() { // from class: xi0.e
                    public final Object invoke(Object obj2) {
                        return d.j.a.d(dVar, p0Var, map, (i0) obj2);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: xi0.d$c$b */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final /* synthetic */ class b extends FunctionReferenceImpl implements Function5<UUID, Integer, Long, bk0.a, Continuation<? super Result<? extends List<? extends ConversationEntry>>>, Object>, SuspendFunction {
            b(Object obj) {
                super(5, obj, jk0.e.class, "getConversationEntries", "getConversationEntries(Ljava/util/UUID;ILjava/lang/Long;Lcom/salesforce/android/smi/network/api/rest/QueryDirection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            public final Object a(UUID uuid, int i, Long l, bk0.a aVar, Continuation<? super Result<? extends List<? extends ConversationEntry>>> continuation) {
                return ((jk0.e) ((CallableReference) this).receiver).E(uuid, i, l, aVar, continuation);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return a((UUID) obj, ((Number) obj2).intValue(), (Long) obj3, (bk0.a) obj4, (Continuation) obj5);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(int i, UUID uuid, Continuation<? super j> continuation) {
            super(2, continuation);
            this.s = i;
            this.t = uuid;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            j jVar = d.this.new j(this.s, this.t, continuation);
            jVar.q = obj;
            return jVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x007e, code lost:
        
            if (po0.k.x(r3, r9, r8) == r0) goto L16;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            p0 p0VarA;
            po0.j jVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            if (i != 0) {
                if (i == 1) {
                    p0VarA = (p0) this.o;
                    jVar = (po0.j) this.q;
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
            po0.j jVar2 = (po0.j) this.q;
            p0VarA = q0.a(getContext());
            Result.Loading loading = Result.Loading.INSTANCE;
            this.q = jVar2;
            this.o = p0VarA;
            this.p = 1;
            if (jVar2.emit(loading, this) != coroutine_suspended) {
                jVar = jVar2;
            }
            return coroutine_suspended;
            po0.i iVarM = k.m(d.this.conversationEntryStore.e(this.s, this.t, new b(d.this.restService)), d.this.fileRepository.g(), new a(d.this, p0VarA, null));
            this.q = null;
            this.o = null;
            this.p = 2;
        }

        public final Object invoke(po0.j<? super Result<i0<ConversationEntry>>> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: xi0.d$d, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationEntryRepository$loadAttachments$1$1", f = "ConversationEntryRepository.kt", i = {}, l = {217}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0063d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ FileAsset q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0063d(FileAsset fileAsset, Continuation<? super C0063d> continuation) {
            super(2, continuation);
            this.q = fileAsset;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new C0063d(this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                p001xi0.h hVar = d.this.fileRepository;
                FileAsset fileAsset = this.q;
                this.o = 1;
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
        Object o;
        /* synthetic */ Object p;
        int r;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return d.this.j(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationEntryRepository$save$4", f = "ConversationEntryRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    public static final class f extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int o;

        f(Continuation<? super f> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new f(continuation);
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationEntryRepository$save$5", f = "ConversationEntryRepository.kt", i = {}, l = {252, 254}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
        Object o;
        int p;
        final /* synthetic */ ConversationEntry r;
        final /* synthetic */ boolean s;
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> t;
        final /* synthetic */ boolean u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(ConversationEntry conversationEntry, boolean z, Function1<? super Continuation<? super Unit>, ? extends Object> function1, boolean z2, Continuation<? super g> continuation) {
            super(2, continuation);
            this.r = conversationEntry;
            this.s = z;
            this.t = function1;
            this.u = z2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new g(this.r, this.s, this.t, this.u, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zi0.b bVar = d.this.conversationEntryStore;
                ConversationEntry conversationEntry = this.r;
                boolean z = this.s;
                Function1<Continuation<? super Unit>, Object> function1 = this.t;
                this.p = 1;
                obj = bVar.d(conversationEntry, z, function1, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = this.o;
                ResultKt.throwOnFailure(obj);
                return obj2;
            }
            ResultKt.throwOnFailure(obj);
            boolean z2 = this.u;
            d dVar = d.this;
            ConversationEntry conversationEntry2 = this.r;
            if (z2) {
                this.o = obj;
                this.p = 2;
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
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationEntryRepository$saveAttachments$2", f = "ConversationEntryRepository.kt", i = {}, l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends Result<? extends File>>>, Object> {
        int o;
        final /* synthetic */ ConversationEntry q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(ConversationEntry conversationEntry, Continuation<? super h> continuation) {
            super(2, continuation);
            this.q = conversationEntry;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new h(this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            p001xi0.h hVar = d.this.fileRepository;
            List<? extends FileAsset> listG = d.this.g(this.q);
            this.o = 1;
            Object objI = hVar.i(listG, this);
            return objI == coroutine_suspended ? coroutine_suspended : objI;
        }

        public final Object invoke(p0 p0Var, Continuation<? super List<? extends Result<? extends File>>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\t\u0010\u0007J\u001c\u0010\u000e\u001a\u00020\r2\n\u0010\f\u001a\u00060\nj\u0002`\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"xi0/d$i", "Lxi0/c;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "i", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "response", "j", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", "k", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "", "b", "(Ljava/lang/Exception;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nConversationEntryRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationEntryRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/ConversationEntryRepository$sendConversationEntry$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,295:1\n1563#2:296\n1634#2,3:297\n*S KotlinDebug\n*F\n+ 1 ConversationEntryRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/ConversationEntryRepository$sendConversationEntry$2\n*L\n71#1:296\n71#1:297,3\n*E\n"})
    public static final class i extends c<ConversationEntry, ConversationEntry> {
        final /* synthetic */ ConversationEntry e;
        final /* synthetic */ d f;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationEntryRepository$sendConversationEntry$2", f = "ConversationEntryRepository.kt", i = {0}, l = {90, 92, 94}, m = "handleException", n = {"e"}, s = {"L$0"}, v = 1)
        static final class a extends ContinuationImpl {
            Object o;
            /* synthetic */ Object p;
            int r;

            a(Continuation<? super a> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.p = obj;
                this.r |= Integer.MIN_VALUE;
                return i.this.b(null, this);
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationEntryRepository$sendConversationEntry$2", f = "ConversationEntryRepository.kt", i = {0}, l = {72, 76}, m = "sendRequest", n = {"destination$iv$iv"}, s = {"L$1"}, v = 1)
        static final class b extends ContinuationImpl {
            Object o;
            Object p;
            Object q;
            Object r;
            Object s;
            /* synthetic */ Object t;
            int v;

            b(Continuation<? super b> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.t = obj;
                this.v |= Integer.MIN_VALUE;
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
        @Override // p001xi0.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object b(Exception exc, Continuation<? super Unit> continuation) {
            a aVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i = aVar.r;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.r = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            } else {
                aVar = new a(continuation);
            }
            Object obj = aVar.p;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = aVar.r;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                aVar.o = exc;
                aVar.r = 1;
                if (super.b(exc, aVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                exc = (Exception) aVar.o;
                ResultKt.throwOnFailure(obj);
            } else if (i2 == 2) {
                ResultKt.throwOnFailure(obj);
                zi0.b bVar = this.f.conversationEntryStore;
                String entryId = this.e.getEntryId();
                ConversationEntryStatus conversationEntryStatus = ConversationEntryStatus.Error;
                aVar.o = null;
                aVar.r = 3;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            if (exc instanceof NetworkError) {
                zi0.b bVar2 = this.f.conversationEntryStore;
                String entryId2 = this.e.getEntryId();
                String message = exc.getMessage();
                Integer numBoxInt = Boxing.boxInt(((NetworkError) exc).getCode());
                aVar.o = null;
                aVar.r = 2;
                if (bVar2.c(entryId2, message, numBoxInt, aVar) != coroutine_suspended) {
                    zi0.b bVar3 = this.f.conversationEntryStore;
                    String entryId3 = this.e.getEntryId();
                    ConversationEntryStatus conversationEntryStatus2 = ConversationEntryStatus.Error;
                    aVar.o = null;
                    aVar.r = 3;
                }
            } else {
                zi0.b bVar4 = this.f.conversationEntryStore;
                String entryId4 = this.e.getEntryId();
                ConversationEntryStatus conversationEntryStatus3 = ConversationEntryStatus.Error;
                aVar.o = null;
                aVar.r = 3;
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
        @Override // p001xi0.c
        public java.lang.Object i(kotlin.coroutines.Continuation<? super com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry> r10) {
            /*
                Method dump skipped, instruction units count: 306
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: xi0.d.i.i(kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // p001xi0.c
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Object f(ConversationEntry conversationEntry, Continuation<? super ConversationEntry> continuation) {
            return CoreConversationEntry.copy$default(new CoreConversationEntry(conversationEntry), null, null, null, null, null, null, null, 0L, ConversationEntryStatus.Sent, null, null, 1791, null);
        }

        @Override // p001xi0.c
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

    public /* synthetic */ d(jk0.e eVar, p001xi0.j jVar, p001xi0.h hVar, zi0.b bVar, l0 l0Var, DefaultConstructorMarker defaultConstructorMarker) {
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
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(@NotNull ConversationEntry conversationEntry, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation) {
        b bVar;
        d dVar;
        ConversationEntry conversationEntry2;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i2 = bVar.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.r = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        b bVar2 = bVar;
        Object objN = bVar2.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = bVar2.r;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objN);
                bVar2.o = conversationEntry;
                bVar2.r = 1;
                dVar = this;
                if (l(dVar, conversationEntry, false, true, null, bVar2, 10, null) != coroutine_suspended) {
                    conversationEntry2 = conversationEntry;
                }
                return coroutine_suspended;
            }
            if (i3 == 1) {
                conversationEntry2 = (ConversationEntry) bVar2.o;
                ResultKt.throwOnFailure(objN);
                dVar = this;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objN);
            }
            return (Result) objN;
            bVar2.o = null;
            bVar2.r = 2;
            objN = dVar.n(conversationEntry2, bVar2);
        } catch (Exception e2) {
            return new Result.Error(e2);
        }
    }

    @NotNull
    public final po0.i<Result<i0<ConversationEntry>>> h(@NotNull UUID conversationId, int pageSize) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return k.K(new j(pageSize, conversationId, null));
    }

    public final void i(@NotNull p0 scope, @NotNull ConversationEntry conversationEntry, @NotNull HashMap<String, Result<File>> files) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(conversationEntry, "conversationEntry");
        Intrinsics.checkNotNullParameter(files, "files");
        for (FileAsset fileAsset : g(conversationEntry)) {
            Result<File> result = files.get(fileAsset.getId());
            fileAsset.setFile(result != null ? (File) com.salesforce.android.smi.common.api.ResultKt.getData(result) : null);
            kotlinx.coroutines.i.d(scope, this.ioDispatcher, (r0) null, new C0063d(fileAsset, null), 2, (Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005b, code lost:
    
        if (r8 == r1) goto L25;
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(@NotNull ConversationEntry conversationEntry, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation) {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i2 = eVar.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar.r = i2 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objN = eVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = eVar.r;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    conversationEntry = (ConversationEntry) eVar.o;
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
            zi0.b bVar = this.conversationEntryStore;
            String entryId = conversationEntry.getEntryId();
            ConversationEntryStatus conversationEntryStatus = ConversationEntryStatus.Sending;
            eVar.o = conversationEntry;
            eVar.r = 1;
            if (bVar.a(entryId, conversationEntryStatus, eVar) == coroutine_suspended) {
            }
            return coroutine_suspended;
            eVar.o = null;
            eVar.r = 2;
            objN = n(conversationEntry, eVar);
        } catch (Exception e2) {
            return new Result.Error(e2);
        }
    }

    @Nullable
    public final Object k(@NotNull ConversationEntry conversationEntry, boolean z, boolean z2, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Continuation<? super String> continuation) {
        return kotlinx.coroutines.i.g(this.ioDispatcher, new g(conversationEntry, z, function1, z2, null), continuation);
    }

    @Nullable
    public final Object m(@NotNull ConversationEntry conversationEntry, @NotNull Continuation<? super List<? extends Result<? extends File>>> continuation) {
        return kotlinx.coroutines.i.g(this.ioDispatcher, new h(conversationEntry, null), continuation);
    }

    @Nullable
    public final Object n(@NotNull ConversationEntry conversationEntry, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation) {
        return new i(conversationEntry, this, this.ioDispatcher).d(continuation);
    }

    @Nullable
    public final Object o(@NotNull String str, @NotNull ConversationEntryStatus conversationEntryStatus, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Continuation<? super Integer> continuation) {
        return this.conversationEntryStore.b(str, conversationEntryStatus, function1, continuation);
    }

    private d(jk0.e eVar, p001xi0.j jVar, p001xi0.h hVar, zi0.b bVar, l0 l0Var) {
        this.restService = eVar;
        this.sessionContextRepository = jVar;
        this.fileRepository = hVar;
        this.conversationEntryStore = bVar;
        this.ioDispatcher = l0Var;
    }
}
