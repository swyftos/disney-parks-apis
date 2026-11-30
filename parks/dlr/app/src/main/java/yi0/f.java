package yi0;

import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.ConversationEntryType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.participant.Participant;
import com.salesforce.android.smi.network.data.domain.participant.ParticipantRoleType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.jetbrains.annotations.NotNull;
import zm0.c0;
import zm0.j0;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 $2\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\r\u0010\u000eR0\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u000fj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0010`\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R0\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u0015j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0016`\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001f8\u0006¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b$\u0010%R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001f8\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b'\u0010%¨\u0006)"}, d2 = {"Lyi0/f;", "", "Lah0/d;", "conversationClient", "<init>", "(Lah0/d;)V", "", "subject", "", "e", "(Ljava/lang/String;)V", "Lui0/a$d;", "progressIndicatorModel", "h", "(Lui0/a$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/LinkedHashMap;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "Lkotlin/collections/LinkedHashMap;", "a", "Ljava/util/LinkedHashMap;", "sourceEntries", "Ljava/util/HashMap;", "Lkotlinx/coroutines/f2;", "Lkotlin/collections/HashMap;", "b", "Ljava/util/HashMap;", "timeoutJobs", "Lzm0/c0;", "c", "Lzm0/c0;", "timeoutFlow", "Lzm0/i;", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "d", "Lzm0/i;", "conversationFlow", "g", "()Lzm0/i;", "queuePosition", "f", "progressIndicator", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProgressIndicatorManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,109:1\n32#2:110\n17#2:111\n19#2:115\n49#2:116\n51#2:120\n32#2:121\n17#2:122\n19#2:126\n49#2:127\n51#2:131\n32#2:132\n17#2:133\n19#2:137\n49#2:138\n51#2:142\n17#2:143\n19#2:147\n49#2:148\n51#2:152\n46#3:112\n51#3:114\n46#3:117\n51#3:119\n46#3:123\n51#3:125\n46#3:128\n51#3:130\n46#3:134\n51#3:136\n46#3:139\n51#3:141\n46#3:144\n51#3:146\n46#3:149\n51#3:151\n105#4:113\n105#4:118\n105#4:124\n105#4:129\n105#4:135\n105#4:140\n105#4:145\n105#4:150\n1#5:153\n375#6:154\n*S KotlinDebug\n*F\n+ 1 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager\n*L\n47#1:110\n47#1:111\n47#1:115\n48#1:116\n48#1:120\n51#1:121\n51#1:122\n51#1:126\n52#1:127\n52#1:131\n77#1:132\n77#1:133\n77#1:137\n78#1:138\n78#1:142\n85#1:143\n85#1:147\n87#1:148\n87#1:152\n47#1:112\n47#1:114\n48#1:117\n48#1:119\n51#1:123\n51#1:125\n52#1:128\n52#1:130\n77#1:134\n77#1:136\n78#1:139\n78#1:141\n85#1:144\n85#1:146\n87#1:149\n87#1:151\n47#1:113\n48#1:118\n51#1:124\n52#1:129\n77#1:135\n78#1:140\n85#1:145\n87#1:150\n39#1:154\n*E\n"})
public final class f {
    public static final int h = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final LinkedHashMap<String, ConversationEntry> sourceEntries;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final HashMap<String, f2> timeoutJobs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final c0<ui0.a.d> timeoutFlow;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final zm0.i<Conversation> conversationFlow;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final zm0.i<ui0.a.d> queuePosition;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final zm0.i<ui0.a.d> progressIndicator;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lui0/a$d;", "queuePosition", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "conversation", "<anonymous>", "(Lui0/a$d;Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;)Lui0/a$d;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$queuePosition$2", f = "ProgressIndicatorManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nProgressIndicatorManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager$queuePosition$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,109:1\n774#2:110\n865#2,2:111\n*S KotlinDebug\n*F\n+ 1 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager$queuePosition$2\n*L\n58#1:110\n58#1:111,2\n*E\n"})
    static final class b extends SuspendLambda implements Function3<ui0.a.d, Conversation, Continuation<? super ui0.a.d>, Object> {
        int o;
        /* synthetic */ Object p;
        /* synthetic */ Object q;

        b(Continuation<? super b> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ui0.a.d dVar, Conversation conversation, Continuation<? super ui0.a.d> continuation) {
            b bVar = new b(continuation);
            bVar.p = dVar;
            bVar.q = conversation;
            return bVar.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ui0.a.d dVar = (ui0.a.d) this.p;
            List activeParticipants = ((Conversation) this.q).getActiveParticipants();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : activeParticipants) {
                if (((Participant) obj2).getRoleType() == ParticipantRoleType.Agent) {
                    arrayList.add(obj2);
                }
            }
            boolean zIsEmpty = arrayList.isEmpty();
            if (zIsEmpty) {
                return dVar;
            }
            if (zIsEmpty) {
                throw new NoWhenBranchMatchedException();
            }
            return l2.b.f(dVar);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lui0/a$d;", "previous", "current", "<anonymous>", "(Lui0/a$d;Lui0/a$d;)Lui0/a$d;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$queuePosition$3", f = "ProgressIndicatorManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function3<ui0.a.d, ui0.a.d, Continuation<? super ui0.a.d>, Object> {
        int o;
        /* synthetic */ Object p;
        /* synthetic */ Object q;

        c(Continuation<? super c> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ui0.a.d dVar, ui0.a.d dVar2, Continuation<? super ui0.a.d> continuation) {
            c cVar = new c(continuation);
            cVar.p = dVar;
            cVar.q = dVar2;
            return cVar.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ui0.a.d dVar = (ui0.a.d) this.p;
            ui0.a.d dVar2 = (ui0.a.d) this.q;
            boolean z = (dVar == null || dVar2.getTimestamp() != dVar.getTimestamp() || dVar.getIsActive()) ? false : true;
            if (z) {
                return dVar;
            }
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            return dVar2;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class d implements zm0.i<ui0.a.d> {
        final /* synthetic */ zm0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager\n*L\n1#1,49:1\n18#2:50\n19#2:52\n85#3:51\n*E\n"})
        public static final class a<T> implements zm0.j {
            final /* synthetic */ zm0.j a;

            /* JADX INFO: renamed from: yi0.f$d$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$special$$inlined$filter$1$2", f = "ProgressIndicatorManager.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0099a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0099a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(zm0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0099a c0099a;
                if (continuation instanceof C0099a) {
                    c0099a = (C0099a) continuation;
                    int i = c0099a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0099a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0099a = new C0099a(continuation);
                    }
                } else {
                    c0099a = new C0099a(continuation);
                }
                Object obj2 = c0099a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0099a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    zm0.j jVar = this.a;
                    if (yi0.c.g(yi0.c.a, ((ui0.a.d) obj).getTimestamp(), 0L, 2, null)) {
                        c0099a.p = 1;
                        if (jVar.emit(obj, c0099a) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public d(zm0.i iVar) {
            this.a = iVar;
        }

        public Object collect(zm0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class e implements zm0.i<Object> {
        final /* synthetic */ zm0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n18#2:50\n32#2:51\n19#2:52\n*E\n"})
        public static final class a<T> implements zm0.j {
            final /* synthetic */ zm0.j a;

            /* JADX INFO: renamed from: yi0.f$e$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$special$$inlined$filterIsInstance$1$2", f = "ProgressIndicatorManager.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0100a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0100a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(zm0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0100a c0100a;
                if (continuation instanceof C0100a) {
                    c0100a = (C0100a) continuation;
                    int i = c0100a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0100a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0100a = new C0100a(continuation);
                    }
                } else {
                    c0100a = new C0100a(continuation);
                }
                Object obj2 = c0100a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0100a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    zm0.j jVar = this.a;
                    if (obj instanceof Result.Success) {
                        c0100a.p = 1;
                        if (jVar.emit(obj, c0100a) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public e(zm0.i iVar) {
            this.a = iVar;
        }

        public Object collect(zm0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: yi0.f$f, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class C0101f implements zm0.i<Object> {
        final /* synthetic */ zm0.i a;

        /* JADX INFO: renamed from: yi0.f$f$a */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n18#2:50\n32#2:51\n19#2:52\n*E\n"})
        public static final class a<T> implements zm0.j {
            final /* synthetic */ zm0.j a;

            /* JADX INFO: renamed from: yi0.f$f$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$special$$inlined$filterIsInstance$2$2", f = "ProgressIndicatorManager.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0102a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0102a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(zm0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0102a c0102a;
                if (continuation instanceof C0102a) {
                    c0102a = (C0102a) continuation;
                    int i = c0102a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0102a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0102a = new C0102a(continuation);
                    }
                } else {
                    c0102a = new C0102a(continuation);
                }
                Object obj2 = c0102a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0102a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    zm0.j jVar = this.a;
                    if (obj instanceof bh0.a.b.c) {
                        c0102a.p = 1;
                        if (jVar.emit(obj, c0102a) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public C0101f(zm0.i iVar) {
            this.a = iVar;
        }

        public Object collect(zm0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class g implements zm0.i<Object> {
        final /* synthetic */ zm0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n18#2:50\n32#2:51\n19#2:52\n*E\n"})
        public static final class a<T> implements zm0.j {
            final /* synthetic */ zm0.j a;

            /* JADX INFO: renamed from: yi0.f$g$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$special$$inlined$filterIsInstance$3$2", f = "ProgressIndicatorManager.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0103a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0103a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(zm0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0103a c0103a;
                if (continuation instanceof C0103a) {
                    c0103a = (C0103a) continuation;
                    int i = c0103a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0103a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0103a = new C0103a(continuation);
                    }
                } else {
                    c0103a = new C0103a(continuation);
                }
                Object obj2 = c0103a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0103a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    zm0.j jVar = this.a;
                    if (obj instanceof bh0.a.b.b) {
                        c0103a.p = 1;
                        if (jVar.emit(obj, c0103a) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public g(zm0.i iVar) {
            this.a = iVar;
        }

        public Object collect(zm0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class h implements zm0.i<Conversation> {
        final /* synthetic */ zm0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager\n*L\n1#1,49:1\n50#2:50\n48#3:51\n*E\n"})
        public static final class a<T> implements zm0.j {
            final /* synthetic */ zm0.j a;

            /* JADX INFO: renamed from: yi0.f$h$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$special$$inlined$map$1$2", f = "ProgressIndicatorManager.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0104a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0104a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(zm0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0104a c0104a;
                if (continuation instanceof C0104a) {
                    c0104a = (C0104a) continuation;
                    int i = c0104a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0104a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0104a = new C0104a(continuation);
                    }
                } else {
                    c0104a = new C0104a(continuation);
                }
                Object obj2 = c0104a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0104a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    zm0.j jVar = this.a;
                    Object data = ((Result.Success) obj).getData();
                    c0104a.p = 1;
                    if (jVar.emit(data, c0104a) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public h(zm0.i iVar) {
            this.a = iVar;
        }

        public Object collect(zm0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class i implements zm0.i<ui0.a.d> {
        final /* synthetic */ zm0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n50#2:50\n53#3:51\n54#3,2:53\n1#4:52\n*E\n"})
        public static final class a<T> implements zm0.j {
            final /* synthetic */ zm0.j a;

            /* JADX INFO: renamed from: yi0.f$i$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$special$$inlined$map$2$2", f = "ProgressIndicatorManager.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0105a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0105a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(zm0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:26:0x0068  */
            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0105a c0105a;
                ui0.a.d dVarF;
                if (continuation instanceof C0105a) {
                    c0105a = (C0105a) continuation;
                    int i = c0105a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0105a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0105a = new C0105a(continuation);
                    }
                } else {
                    c0105a = new C0105a(continuation);
                }
                Object obj2 = c0105a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0105a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    zm0.j jVar = this.a;
                    bh0.a.b.c cVar = (bh0.a.b.c) obj;
                    EntryPayload.QueuePositionPayload payload = cVar.b().getPayload();
                    EntryPayload.QueuePositionPayload queuePositionPayload = payload instanceof EntryPayload.QueuePositionPayload ? payload : null;
                    if (queuePositionPayload != null) {
                        Integer numBoxInt = Boxing.boxInt(queuePositionPayload.getPosition());
                        if (numBoxInt.intValue() < 1) {
                            numBoxInt = null;
                        }
                        if (numBoxInt != null) {
                            dVarF = new ui0.a.d(cVar.b(), null, 2, null);
                        } else {
                            dVarF = l2.b.f(new ui0.a.d(cVar.b(), null, 2, null));
                        }
                    } else {
                        dVarF = l2.b.f(new ui0.a.d(cVar.b(), null, 2, null));
                    }
                    c0105a.p = 1;
                    if (jVar.emit(dVarF, c0105a) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public i(zm0.i iVar) {
            this.a = iVar;
        }

        public Object collect(zm0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class j implements zm0.i<ui0.a.d> {
        final /* synthetic */ zm0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager\n*L\n1#1,49:1\n50#2:50\n79#3,5:51\n*E\n"})
        public static final class a<T> implements zm0.j {
            final /* synthetic */ zm0.j a;

            /* JADX INFO: renamed from: yi0.f$j$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$special$$inlined$map$3$2", f = "ProgressIndicatorManager.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0106a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0106a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(zm0.j jVar) {
                this.a = jVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) throws NoWhenBranchMatchedException {
                C0106a c0106a;
                List listEmptyList;
                if (continuation instanceof C0106a) {
                    c0106a = (C0106a) continuation;
                    int i = c0106a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0106a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0106a = new C0106a(continuation);
                    }
                } else {
                    c0106a = new C0106a(continuation);
                }
                Object obj2 = c0106a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0106a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    zm0.j jVar = this.a;
                    bh0.a.b.b bVar = (bh0.a.b.b) obj;
                    boolean z = bVar.b().getEntryType() != ConversationEntryType.TypingStoppedIndicator;
                    if (z) {
                        listEmptyList = CollectionsKt.listOf(bVar.b());
                    } else {
                        if (z) {
                            throw new NoWhenBranchMatchedException();
                        }
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    ui0.a.d dVar = new ui0.a.d(bVar.b(), listEmptyList);
                    c0106a.p = 1;
                    if (jVar.emit(dVar, c0106a) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public j(zm0.i iVar) {
            this.a = iVar;
        }

        public Object collect(zm0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class k implements zm0.i<ui0.a.d> {
        final /* synthetic */ zm0.i a;
        final /* synthetic */ f b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n50#2:50\n88#3,14:51\n1563#4:65\n1634#4,3:66\n*S KotlinDebug\n*F\n+ 1 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager\n*L\n101#1:65\n101#1:66,3\n*E\n"})
        public static final class a<T> implements zm0.j {
            final /* synthetic */ zm0.j a;
            final /* synthetic */ f b;

            /* JADX INFO: renamed from: yi0.f$k$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$special$$inlined$map$4$2", f = "ProgressIndicatorManager.kt", i = {0, 0}, l = {54, 50}, m = "emit", n = {"progressIndicator", "subject"}, s = {"L$1", "L$2"}, v = 1)
            public static final class C0107a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;
                Object q;
                Object s;
                Object t;

                public C0107a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(zm0.j jVar, f fVar) {
                this.a = jVar;
                this.b = fVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Code duplicated, block: B:28:0x00a9 A[LOOP:0: B:26:0x00a3->B:28:0x00a9, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:30:0x00cb, code lost:
            
                if (r8.emit(r6, r0) == r1) goto L31;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) throws kotlin.NoWhenBranchMatchedException {
                /*
                    Method dump skipped, instruction units count: 215
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: yi0.f.k.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public k(zm0.i iVar, f fVar) {
            this.a = iVar;
            this.b = fVar;
        }

        public Object collect(zm0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar, this.b), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$startTimeout$2", f = "ProgressIndicatorManager.kt", i = {}, l = {JPAKEParticipant.STATE_ROUND_2_VALIDATED, 41}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class l extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ ui0.a.d p;
        final /* synthetic */ f q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(ui0.a.d dVar, f fVar, Continuation<? super l> continuation) {
            super(2, continuation);
            this.p = dVar;
            this.q = fVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.p, this.q, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
        
            if (r7.emit(r1, r6) == r0) goto L19;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L4d
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L38
            L1e:
                kotlin.ResultKt.throwOnFailure(r7)
                ui0.a$d r7 = r6.p
                boolean r7 = r7.c()
                if (r7 == 0) goto L2c
                r4 = 5000(0x1388, double:2.4703E-320)
                goto L2f
            L2c:
                r4 = 120000(0x1d4c0, double:5.9288E-319)
            L2f:
                r6.o = r3
                java.lang.Object r7 = kotlinx.coroutines.z0.b(r4, r6)
                if (r7 != r0) goto L38
                goto L4c
            L38:
                yi0.f r7 = r6.q
                zm0.c0 r7 = yi0.f.c(r7)
                ui0.a$d r1 = r6.p
                ui0.a$d r1 = l2.b.f(r1)
                r6.o = r2
                java.lang.Object r6 = r7.emit(r1, r6)
                if (r6 != r0) goto L4d
            L4c:
                return r0
            L4d:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: yi0.f.l.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public f(@NotNull ah0.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "conversationClient");
        this.sourceEntries = new LinkedHashMap<>();
        this.timeoutJobs = new HashMap<>();
        zm0.i iVarB = j0.b(0, 0, (ym0.a) null, 7, (Object) null);
        this.timeoutFlow = iVarB;
        h hVar = new h(new e(dVar.a()));
        this.conversationFlow = hVar;
        this.queuePosition = zm0.k.A(zm0.k.b0(zm0.k.L(new i(new C0101f(dVar.o())), hVar, new b(null)), (Object) null, new c(null)));
        this.progressIndicator = new k(zm0.k.S(new zm0.i[]{new d(new j(new g(dVar.o()))), iVarB}), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(String subject) {
        f2 f2Var = this.timeoutJobs.get(subject);
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
            Unit unit = Unit.INSTANCE;
        }
        this.timeoutJobs.remove(subject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object h(ui0.a.d dVar, Continuation<? super Unit> continuation) {
        String subject = dVar.getSender().getSubject();
        e(subject);
        this.timeoutJobs.put(subject, kotlinx.coroutines.i.d(q0.a(continuation.getContext()), (CoroutineContext) null, (r0) null, new l(dVar, this, null), 3, (Object) null));
        return Unit.INSTANCE;
    }

    @NotNull
    public final zm0.i<ui0.a.d> f() {
        return this.progressIndicator;
    }

    @NotNull
    public final zm0.i<ui0.a.d> g() {
        return this.queuePosition;
    }
}
