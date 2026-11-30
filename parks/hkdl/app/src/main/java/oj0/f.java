package oj0;

import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.ConversationEntryType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.participant.Participant;
import com.salesforce.android.smi.network.data.domain.participant.ParticipantRoleType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;
import ln0.c0;
import ln0.j0;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 $2\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\r\u0010\u000eR0\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u000fj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0010`\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R0\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u0015j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0016`\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001f8\u0006¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b$\u0010%R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001f8\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b'\u0010%¨\u0006)"}, d2 = {"Loj0/f;", "", "Lrh0/d;", "conversationClient", "<init>", "(Lrh0/d;)V", "", "subject", "", "e", "(Ljava/lang/String;)V", "Lkj0/a$d;", "progressIndicatorModel", "h", "(Lkj0/a$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/LinkedHashMap;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "Lkotlin/collections/LinkedHashMap;", "a", "Ljava/util/LinkedHashMap;", "sourceEntries", "Ljava/util/HashMap;", "Lkotlinx/coroutines/f2;", "Lkotlin/collections/HashMap;", "b", "Ljava/util/HashMap;", "timeoutJobs", "Lln0/c0;", "c", "Lln0/c0;", "timeoutFlow", "Lln0/i;", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "d", "Lln0/i;", "conversationFlow", "g", "()Lln0/i;", "queuePosition", "f", "progressIndicator", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProgressIndicatorManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,109:1\n32#2:110\n17#2:111\n19#2:115\n49#2:116\n51#2:120\n32#2:121\n17#2:122\n19#2:126\n49#2:127\n51#2:131\n32#2:132\n17#2:133\n19#2:137\n49#2:138\n51#2:142\n17#2:143\n19#2:147\n49#2:148\n51#2:152\n46#3:112\n51#3:114\n46#3:117\n51#3:119\n46#3:123\n51#3:125\n46#3:128\n51#3:130\n46#3:134\n51#3:136\n46#3:139\n51#3:141\n46#3:144\n51#3:146\n46#3:149\n51#3:151\n105#4:113\n105#4:118\n105#4:124\n105#4:129\n105#4:135\n105#4:140\n105#4:145\n105#4:150\n1#5:153\n375#6:154\n*S KotlinDebug\n*F\n+ 1 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager\n*L\n47#1:110\n47#1:111\n47#1:115\n48#1:116\n48#1:120\n51#1:121\n51#1:122\n51#1:126\n52#1:127\n52#1:131\n77#1:132\n77#1:133\n77#1:137\n78#1:138\n78#1:142\n85#1:143\n85#1:147\n87#1:148\n87#1:152\n47#1:112\n47#1:114\n48#1:117\n48#1:119\n51#1:123\n51#1:125\n52#1:128\n52#1:130\n77#1:134\n77#1:136\n78#1:139\n78#1:141\n85#1:144\n85#1:146\n87#1:149\n87#1:151\n47#1:113\n48#1:118\n51#1:124\n52#1:129\n77#1:135\n78#1:140\n85#1:145\n87#1:150\n39#1:154\n*E\n"})
public final class f {
    public static final int h = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final LinkedHashMap<String, ConversationEntry> sourceEntries;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final HashMap<String, f2> timeoutJobs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final c0<kj0.a.d> timeoutFlow;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ln0.i<Conversation> conversationFlow;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ln0.i<kj0.a.d> queuePosition;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ln0.i<kj0.a.d> progressIndicator;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkj0/a$d;", "queuePosition", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "conversation", "<anonymous>", "(Lkj0/a$d;Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;)Lkj0/a$d;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$queuePosition$2", f = "ProgressIndicatorManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nProgressIndicatorManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager$queuePosition$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,109:1\n774#2:110\n865#2,2:111\n*S KotlinDebug\n*F\n+ 1 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager$queuePosition$2\n*L\n58#1:110\n58#1:111,2\n*E\n"})
    static final class b extends SuspendLambda implements Function3<kj0.a.d, Conversation, Continuation<? super kj0.a.d>, Object> {
        int j;
        /* synthetic */ Object k;
        /* synthetic */ Object l;

        b(Continuation<? super b> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kj0.a.d dVar, Conversation conversation, Continuation<? super kj0.a.d> continuation) {
            b bVar = new b(continuation);
            bVar.k = dVar;
            bVar.l = conversation;
            return bVar.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kj0.a.d dVar = (kj0.a.d) this.k;
            List activeParticipants = ((Conversation) this.l).getActiveParticipants();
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
            return i2.b.f(dVar);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkj0/a$d;", "previous", "current", "<anonymous>", "(Lkj0/a$d;Lkj0/a$d;)Lkj0/a$d;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$queuePosition$3", f = "ProgressIndicatorManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function3<kj0.a.d, kj0.a.d, Continuation<? super kj0.a.d>, Object> {
        int j;
        /* synthetic */ Object k;
        /* synthetic */ Object l;

        c(Continuation<? super c> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kj0.a.d dVar, kj0.a.d dVar2, Continuation<? super kj0.a.d> continuation) {
            c cVar = new c(continuation);
            cVar.k = dVar;
            cVar.l = dVar2;
            return cVar.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kj0.a.d dVar = (kj0.a.d) this.k;
            kj0.a.d dVar2 = (kj0.a.d) this.l;
            boolean z = (dVar == null || dVar2.getTimestamp() != dVar.getTimestamp() || dVar.b()) ? false : true;
            if (z) {
                return dVar;
            }
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            return dVar2;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lln0/i;", "Lln0/j;", "collector", "", "collect", "(Lln0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class d implements ln0.i<kj0.a.d> {
        final /* synthetic */ ln0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager\n*L\n1#1,49:1\n18#2:50\n19#2:52\n85#3:51\n*E\n"})
        public static final class a<T> implements ln0.j {
            final /* synthetic */ ln0.j a;

            /* JADX INFO: renamed from: oj0.f$d$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$special$$inlined$filter$1$2", f = "ProgressIndicatorManager.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0027a extends ContinuationImpl {
                /* synthetic */ Object j;
                int k;

                public C0027a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.j = obj;
                    this.k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(ln0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0027a c0027a;
                if (continuation instanceof C0027a) {
                    c0027a = (C0027a) continuation;
                    int i = c0027a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0027a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0027a = new C0027a(continuation);
                    }
                } else {
                    c0027a = new C0027a(continuation);
                }
                Object obj2 = c0027a.j;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0027a.k;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    ln0.j jVar = this.a;
                    if (oj0.c.g(oj0.c.a, ((kj0.a.d) obj).getTimestamp(), 0L, 2, null)) {
                        c0027a.k = 1;
                        if (jVar.emit(obj, c0027a) == coroutine_suspended) {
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

        public d(ln0.i iVar) {
            this.a = iVar;
        }

        public Object collect(ln0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lln0/i;", "Lln0/j;", "collector", "", "collect", "(Lln0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class e implements ln0.i<Object> {
        final /* synthetic */ ln0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n18#2:50\n32#2:51\n19#2:52\n*E\n"})
        public static final class a<T> implements ln0.j {
            final /* synthetic */ ln0.j a;

            /* JADX INFO: renamed from: oj0.f$e$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$special$$inlined$filterIsInstance$1$2", f = "ProgressIndicatorManager.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0028a extends ContinuationImpl {
                /* synthetic */ Object j;
                int k;

                public C0028a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.j = obj;
                    this.k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(ln0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0028a c0028a;
                if (continuation instanceof C0028a) {
                    c0028a = (C0028a) continuation;
                    int i = c0028a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0028a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0028a = new C0028a(continuation);
                    }
                } else {
                    c0028a = new C0028a(continuation);
                }
                Object obj2 = c0028a.j;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0028a.k;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    ln0.j jVar = this.a;
                    if (obj instanceof Result.Success) {
                        c0028a.k = 1;
                        if (jVar.emit(obj, c0028a) == coroutine_suspended) {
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

        public e(ln0.i iVar) {
            this.a = iVar;
        }

        public Object collect(ln0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: oj0.f$f, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lln0/i;", "Lln0/j;", "collector", "", "collect", "(Lln0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class C0029f implements ln0.i<Object> {
        final /* synthetic */ ln0.i a;

        /* JADX INFO: renamed from: oj0.f$f$a */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n18#2:50\n32#2:51\n19#2:52\n*E\n"})
        public static final class a<T> implements ln0.j {
            final /* synthetic */ ln0.j a;

            /* JADX INFO: renamed from: oj0.f$f$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$special$$inlined$filterIsInstance$2$2", f = "ProgressIndicatorManager.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0030a extends ContinuationImpl {
                /* synthetic */ Object j;
                int k;

                public C0030a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.j = obj;
                    this.k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(ln0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0030a c0030a;
                if (continuation instanceof C0030a) {
                    c0030a = (C0030a) continuation;
                    int i = c0030a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0030a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0030a = new C0030a(continuation);
                    }
                } else {
                    c0030a = new C0030a(continuation);
                }
                Object obj2 = c0030a.j;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0030a.k;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    ln0.j jVar = this.a;
                    if (obj instanceof sh0.a.b.c) {
                        c0030a.k = 1;
                        if (jVar.emit(obj, c0030a) == coroutine_suspended) {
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

        public C0029f(ln0.i iVar) {
            this.a = iVar;
        }

        public Object collect(ln0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lln0/i;", "Lln0/j;", "collector", "", "collect", "(Lln0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class g implements ln0.i<Object> {
        final /* synthetic */ ln0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n18#2:50\n32#2:51\n19#2:52\n*E\n"})
        public static final class a<T> implements ln0.j {
            final /* synthetic */ ln0.j a;

            /* JADX INFO: renamed from: oj0.f$g$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$special$$inlined$filterIsInstance$3$2", f = "ProgressIndicatorManager.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0031a extends ContinuationImpl {
                /* synthetic */ Object j;
                int k;

                public C0031a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.j = obj;
                    this.k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(ln0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0031a c0031a;
                if (continuation instanceof C0031a) {
                    c0031a = (C0031a) continuation;
                    int i = c0031a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0031a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0031a = new C0031a(continuation);
                    }
                } else {
                    c0031a = new C0031a(continuation);
                }
                Object obj2 = c0031a.j;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0031a.k;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    ln0.j jVar = this.a;
                    if (obj instanceof sh0.a.b.b) {
                        c0031a.k = 1;
                        if (jVar.emit(obj, c0031a) == coroutine_suspended) {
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

        public g(ln0.i iVar) {
            this.a = iVar;
        }

        public Object collect(ln0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lln0/i;", "Lln0/j;", "collector", "", "collect", "(Lln0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class h implements ln0.i<Conversation> {
        final /* synthetic */ ln0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager\n*L\n1#1,49:1\n50#2:50\n48#3:51\n*E\n"})
        public static final class a<T> implements ln0.j {
            final /* synthetic */ ln0.j a;

            /* JADX INFO: renamed from: oj0.f$h$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$special$$inlined$map$1$2", f = "ProgressIndicatorManager.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0032a extends ContinuationImpl {
                /* synthetic */ Object j;
                int k;

                public C0032a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.j = obj;
                    this.k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(ln0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0032a c0032a;
                if (continuation instanceof C0032a) {
                    c0032a = (C0032a) continuation;
                    int i = c0032a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0032a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0032a = new C0032a(continuation);
                    }
                } else {
                    c0032a = new C0032a(continuation);
                }
                Object obj2 = c0032a.j;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0032a.k;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    ln0.j jVar = this.a;
                    Object data = ((Result.Success) obj).getData();
                    c0032a.k = 1;
                    if (jVar.emit(data, c0032a) == coroutine_suspended) {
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

        public h(ln0.i iVar) {
            this.a = iVar;
        }

        public Object collect(ln0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lln0/i;", "Lln0/j;", "collector", "", "collect", "(Lln0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class i implements ln0.i<kj0.a.d> {
        final /* synthetic */ ln0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n50#2:50\n53#3:51\n54#3,2:53\n1#4:52\n*E\n"})
        public static final class a<T> implements ln0.j {
            final /* synthetic */ ln0.j a;

            /* JADX INFO: renamed from: oj0.f$i$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$special$$inlined$map$2$2", f = "ProgressIndicatorManager.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0033a extends ContinuationImpl {
                /* synthetic */ Object j;
                int k;

                public C0033a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.j = obj;
                    this.k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(ln0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:26:0x0068  */
            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0033a c0033a;
                kj0.a.d dVarF;
                if (continuation instanceof C0033a) {
                    c0033a = (C0033a) continuation;
                    int i = c0033a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0033a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0033a = new C0033a(continuation);
                    }
                } else {
                    c0033a = new C0033a(continuation);
                }
                Object obj2 = c0033a.j;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0033a.k;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    ln0.j jVar = this.a;
                    sh0.a.b.c cVar = (sh0.a.b.c) obj;
                    EntryPayload.QueuePositionPayload payload = cVar.b().getPayload();
                    EntryPayload.QueuePositionPayload queuePositionPayload = payload instanceof EntryPayload.QueuePositionPayload ? payload : null;
                    if (queuePositionPayload != null) {
                        Integer numBoxInt = Boxing.boxInt(queuePositionPayload.getPosition());
                        if (numBoxInt.intValue() < 1) {
                            numBoxInt = null;
                        }
                        if (numBoxInt != null) {
                            dVarF = new kj0.a.d(cVar.b(), (List) null, 2, (DefaultConstructorMarker) null);
                        } else {
                            dVarF = i2.b.f(new kj0.a.d(cVar.b(), (List) null, 2, (DefaultConstructorMarker) null));
                        }
                    } else {
                        dVarF = i2.b.f(new kj0.a.d(cVar.b(), (List) null, 2, (DefaultConstructorMarker) null));
                    }
                    c0033a.k = 1;
                    if (jVar.emit(dVarF, c0033a) == coroutine_suspended) {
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

        public i(ln0.i iVar) {
            this.a = iVar;
        }

        public Object collect(ln0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lln0/i;", "Lln0/j;", "collector", "", "collect", "(Lln0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class j implements ln0.i<kj0.a.d> {
        final /* synthetic */ ln0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager\n*L\n1#1,49:1\n50#2:50\n79#3,5:51\n*E\n"})
        public static final class a<T> implements ln0.j {
            final /* synthetic */ ln0.j a;

            /* JADX INFO: renamed from: oj0.f$j$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$special$$inlined$map$3$2", f = "ProgressIndicatorManager.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0034a extends ContinuationImpl {
                /* synthetic */ Object j;
                int k;

                public C0034a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.j = obj;
                    this.k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(ln0.j jVar) {
                this.a = jVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) throws NoWhenBranchMatchedException {
                C0034a c0034a;
                List listEmptyList;
                if (continuation instanceof C0034a) {
                    c0034a = (C0034a) continuation;
                    int i = c0034a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0034a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0034a = new C0034a(continuation);
                    }
                } else {
                    c0034a = new C0034a(continuation);
                }
                Object obj2 = c0034a.j;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0034a.k;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    ln0.j jVar = this.a;
                    sh0.a.b.b bVar = (sh0.a.b.b) obj;
                    boolean z = bVar.b().getEntryType() != ConversationEntryType.TypingStoppedIndicator;
                    if (z) {
                        listEmptyList = CollectionsKt.listOf(bVar.b());
                    } else {
                        if (z) {
                            throw new NoWhenBranchMatchedException();
                        }
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    kj0.a.d dVar = new kj0.a.d(bVar.b(), listEmptyList);
                    c0034a.k = 1;
                    if (jVar.emit(dVar, c0034a) == coroutine_suspended) {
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

        public j(ln0.i iVar) {
            this.a = iVar;
        }

        public Object collect(ln0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lln0/i;", "Lln0/j;", "collector", "", "collect", "(Lln0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class k implements ln0.i<kj0.a.d> {
        final /* synthetic */ ln0.i a;
        final /* synthetic */ f b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n50#2:50\n88#3,14:51\n1563#4:65\n1634#4,3:66\n*S KotlinDebug\n*F\n+ 1 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager\n*L\n101#1:65\n101#1:66,3\n*E\n"})
        public static final class a<T> implements ln0.j {
            final /* synthetic */ ln0.j a;
            final /* synthetic */ f b;

            /* JADX INFO: renamed from: oj0.f$k$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$special$$inlined$map$4$2", f = "ProgressIndicatorManager.kt", i = {0, 0}, l = {54, 50}, m = "emit", n = {"progressIndicator", "subject"}, s = {"L$1", "L$2"}, v = 1)
            public static final class C0035a extends ContinuationImpl {
                /* synthetic */ Object j;
                int k;
                Object l;
                Object n;
                Object o;

                public C0035a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.j = obj;
                    this.k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(ln0.j jVar, f fVar) {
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
            */
            public final Object emit(Object obj, Continuation continuation) throws NoWhenBranchMatchedException {
                C0035a c0035a;
                ln0.j jVar;
                kj0.a.d dVar;
                String subject;
                ln0.j jVar2;
                ArrayList arrayList;
                Iterator<T> it;
                if (continuation instanceof C0035a) {
                    c0035a = (C0035a) continuation;
                    int i = c0035a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0035a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0035a = new C0035a(continuation);
                    }
                } else {
                    c0035a = new C0035a(continuation);
                }
                Object obj2 = c0035a.j;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0035a.k;
                if (i2 != 0) {
                    if (i2 == 1) {
                        subject = (String) c0035a.o;
                        dVar = (kj0.a.d) c0035a.n;
                        jVar2 = (ln0.j) c0035a.l;
                        ResultKt.throwOnFailure(obj2);
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj2);
                jVar = this.a;
                dVar = (kj0.a.d) obj;
                subject = dVar.getSender().getSubject();
                boolean zB = dVar.b();
                if (zB) {
                    f fVar = this.b;
                    c0035a.l = jVar;
                    c0035a.n = dVar;
                    c0035a.o = subject;
                    c0035a.k = 1;
                    if (fVar.h(dVar, c0035a) != coroutine_suspended) {
                        jVar2 = jVar;
                    }
                } else {
                    if (zB) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.b.e(subject);
                    this.b.sourceEntries.remove(subject);
                    List list = MapsKt.toList(this.b.sourceEntries);
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add((ConversationEntry) ((Pair) it.next()).getSecond());
                    }
                    kj0.a.d dVar2 = new kj0.a.d(dVar, arrayList);
                    c0035a.l = null;
                    c0035a.n = null;
                    c0035a.o = null;
                    c0035a.k = 2;
                }
                return coroutine_suspended;
                this.b.sourceEntries.put(subject, dVar);
                jVar = jVar2;
                List list2 = MapsKt.toList(this.b.sourceEntries);
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add((ConversationEntry) ((Pair) it.next()).getSecond());
                }
                kj0.a.d dVar3 = new kj0.a.d(dVar, arrayList);
                c0035a.l = null;
                c0035a.n = null;
                c0035a.o = null;
                c0035a.k = 2;
            }
        }

        public k(ln0.i iVar, f fVar) {
            this.a = iVar;
            this.b = fVar;
        }

        public Object collect(ln0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar, this.b), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$startTimeout$2", f = "ProgressIndicatorManager.kt", i = {}, l = {40, 41}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class l extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ kj0.a.d k;
        final /* synthetic */ f l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(kj0.a.d dVar, f fVar, Continuation<? super l> continuation) {
            super(2, continuation);
            this.k = dVar;
            this.l = fVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.k, this.l, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
        
            if (r7.emit(r1, r6) == r0) goto L19;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = this.k.c() ? 5000L : 120000L;
                this.j = 1;
                if (z0.b(j, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            c0 c0Var = this.l.timeoutFlow;
            kj0.a.d dVarF = i2.b.f(this.k);
            this.j = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public f(rh0.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "conversationClient");
        this.sourceEntries = new LinkedHashMap<>();
        this.timeoutJobs = new HashMap<>();
        ln0.i iVarB = j0.b(0, 0, (kn0.a) null, 7, (Object) null);
        this.timeoutFlow = iVarB;
        h hVar = new h(new e(dVar.a()));
        this.conversationFlow = hVar;
        this.queuePosition = ln0.k.A(ln0.k.Z(ln0.k.K(new i(new C0029f(dVar.o())), hVar, new b(null)), (Object) null, new c(null)));
        this.progressIndicator = new k(ln0.k.R(new ln0.i[]{new d(new j(new g(dVar.o()))), iVarB}), this);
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
    public final Object h(kj0.a.d dVar, Continuation<? super Unit> continuation) {
        String subject = dVar.getSender().getSubject();
        e(subject);
        this.timeoutJobs.put(subject, kotlinx.coroutines.i.d(q0.a(continuation.getContext()), (CoroutineContext) null, (r0) null, new l(dVar, this, null), 3, (Object) null));
        return Unit.INSTANCE;
    }

    public final ln0.i<kj0.a.d> f() {
        return this.progressIndicator;
    }

    public final ln0.i<kj0.a.d> g() {
        return this.queuePosition;
    }
}
