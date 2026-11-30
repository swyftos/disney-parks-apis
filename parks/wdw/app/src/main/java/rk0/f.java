package rk0;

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
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.jetbrains.annotations.NotNull;
import po0.c0;
import po0.j0;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 $2\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\r\u0010\u000eR0\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u000fj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0010`\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R0\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u0015j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0016`\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001f8\u0006¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b$\u0010%R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001f8\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b'\u0010%¨\u0006)"}, d2 = {"Lrk0/f;", "", "Lti0/d;", "conversationClient", "<init>", "(Lti0/d;)V", "", "subject", "", "e", "(Ljava/lang/String;)V", "Lnk0/a$d;", "progressIndicatorModel", "h", "(Lnk0/a$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/LinkedHashMap;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "Lkotlin/collections/LinkedHashMap;", "a", "Ljava/util/LinkedHashMap;", "sourceEntries", "Ljava/util/HashMap;", "Lkotlinx/coroutines/f2;", "Lkotlin/collections/HashMap;", "b", "Ljava/util/HashMap;", "timeoutJobs", "Lpo0/c0;", "c", "Lpo0/c0;", "timeoutFlow", "Lpo0/i;", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "d", "Lpo0/i;", "conversationFlow", "g", "()Lpo0/i;", "queuePosition", "f", "progressIndicator", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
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
    private final c0<nk0.a.d> timeoutFlow;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final po0.i<Conversation> conversationFlow;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final po0.i<nk0.a.d> queuePosition;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final po0.i<nk0.a.d> progressIndicator;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lnk0/a$d;", "queuePosition", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "conversation", "<anonymous>", "(Lnk0/a$d;Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;)Lnk0/a$d;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$queuePosition$2", f = "ProgressIndicatorManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nProgressIndicatorManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager$queuePosition$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,109:1\n774#2:110\n865#2,2:111\n*S KotlinDebug\n*F\n+ 1 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager$queuePosition$2\n*L\n58#1:110\n58#1:111,2\n*E\n"})
    static final class b extends SuspendLambda implements Function3<nk0.a.d, Conversation, Continuation<? super nk0.a.d>, Object> {
        int o;
        /* synthetic */ Object p;
        /* synthetic */ Object q;

        b(Continuation<? super b> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(nk0.a.d dVar, Conversation conversation, Continuation<? super nk0.a.d> continuation) {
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
            nk0.a.d dVar = (nk0.a.d) this.p;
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

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lnk0/a$d;", "previous", "current", "<anonymous>", "(Lnk0/a$d;Lnk0/a$d;)Lnk0/a$d;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$queuePosition$3", f = "ProgressIndicatorManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function3<nk0.a.d, nk0.a.d, Continuation<? super nk0.a.d>, Object> {
        int o;
        /* synthetic */ Object p;
        /* synthetic */ Object q;

        c(Continuation<? super c> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(nk0.a.d dVar, nk0.a.d dVar2, Continuation<? super nk0.a.d> continuation) {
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
            nk0.a.d dVar = (nk0.a.d) this.p;
            nk0.a.d dVar2 = (nk0.a.d) this.q;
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

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", "", "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class d implements po0.i<nk0.a.d> {
        final /* synthetic */ po0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager\n*L\n1#1,49:1\n18#2:50\n19#2:52\n85#3:51\n*E\n"})
        public static final class a<T> implements po0.j {
            final /* synthetic */ po0.j a;

            /* JADX INFO: renamed from: rk0.f$d$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$special$$inlined$filter$1$2", f = "ProgressIndicatorManager.kt", i = {}, l = {JPAKEParticipant.STATE_KEY_CALCULATED}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0042a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0042a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(po0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0042a c0042a;
                if (continuation instanceof C0042a) {
                    c0042a = (C0042a) continuation;
                    int i = c0042a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0042a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0042a = new C0042a(continuation);
                    }
                } else {
                    c0042a = new C0042a(continuation);
                }
                Object obj2 = c0042a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0042a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    po0.j jVar = this.a;
                    if (rk0.c.g(rk0.c.a, ((nk0.a.d) obj).getTimestamp(), 0L, 2, null)) {
                        c0042a.p = 1;
                        if (jVar.emit(obj, c0042a) == coroutine_suspended) {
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

        public d(po0.i iVar) {
            this.a = iVar;
        }

        public Object collect(po0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", "", "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class e implements po0.i<Object> {
        final /* synthetic */ po0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n18#2:50\n32#2:51\n19#2:52\n*E\n"})
        public static final class a<T> implements po0.j {
            final /* synthetic */ po0.j a;

            /* JADX INFO: renamed from: rk0.f$e$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$special$$inlined$filterIsInstance$1$2", f = "ProgressIndicatorManager.kt", i = {}, l = {JPAKEParticipant.STATE_KEY_CALCULATED}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0043a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0043a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(po0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0043a c0043a;
                if (continuation instanceof C0043a) {
                    c0043a = (C0043a) continuation;
                    int i = c0043a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0043a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0043a = new C0043a(continuation);
                    }
                } else {
                    c0043a = new C0043a(continuation);
                }
                Object obj2 = c0043a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0043a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    po0.j jVar = this.a;
                    if (obj instanceof Result.Success) {
                        c0043a.p = 1;
                        if (jVar.emit(obj, c0043a) == coroutine_suspended) {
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

        public e(po0.i iVar) {
            this.a = iVar;
        }

        public Object collect(po0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: rk0.f$f, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", "", "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class C0044f implements po0.i<Object> {
        final /* synthetic */ po0.i a;

        /* JADX INFO: renamed from: rk0.f$f$a */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n18#2:50\n32#2:51\n19#2:52\n*E\n"})
        public static final class a<T> implements po0.j {
            final /* synthetic */ po0.j a;

            /* JADX INFO: renamed from: rk0.f$f$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$special$$inlined$filterIsInstance$2$2", f = "ProgressIndicatorManager.kt", i = {}, l = {JPAKEParticipant.STATE_KEY_CALCULATED}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0045a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0045a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(po0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0045a c0045a;
                if (continuation instanceof C0045a) {
                    c0045a = (C0045a) continuation;
                    int i = c0045a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0045a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0045a = new C0045a(continuation);
                    }
                } else {
                    c0045a = new C0045a(continuation);
                }
                Object obj2 = c0045a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0045a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    po0.j jVar = this.a;
                    if (obj instanceof ui0.a.b.c) {
                        c0045a.p = 1;
                        if (jVar.emit(obj, c0045a) == coroutine_suspended) {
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

        public C0044f(po0.i iVar) {
            this.a = iVar;
        }

        public Object collect(po0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", "", "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class g implements po0.i<Object> {
        final /* synthetic */ po0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n18#2:50\n32#2:51\n19#2:52\n*E\n"})
        public static final class a<T> implements po0.j {
            final /* synthetic */ po0.j a;

            /* JADX INFO: renamed from: rk0.f$g$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$special$$inlined$filterIsInstance$3$2", f = "ProgressIndicatorManager.kt", i = {}, l = {JPAKEParticipant.STATE_KEY_CALCULATED}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0046a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0046a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(po0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0046a c0046a;
                if (continuation instanceof C0046a) {
                    c0046a = (C0046a) continuation;
                    int i = c0046a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0046a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0046a = new C0046a(continuation);
                    }
                } else {
                    c0046a = new C0046a(continuation);
                }
                Object obj2 = c0046a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0046a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    po0.j jVar = this.a;
                    if (obj instanceof ui0.a.b.b) {
                        c0046a.p = 1;
                        if (jVar.emit(obj, c0046a) == coroutine_suspended) {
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

        public g(po0.i iVar) {
            this.a = iVar;
        }

        public Object collect(po0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", "", "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class h implements po0.i<Conversation> {
        final /* synthetic */ po0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager\n*L\n1#1,49:1\n50#2:50\n48#3:51\n*E\n"})
        public static final class a<T> implements po0.j {
            final /* synthetic */ po0.j a;

            /* JADX INFO: renamed from: rk0.f$h$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$special$$inlined$map$1$2", f = "ProgressIndicatorManager.kt", i = {}, l = {JPAKEParticipant.STATE_KEY_CALCULATED}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0047a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0047a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(po0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0047a c0047a;
                if (continuation instanceof C0047a) {
                    c0047a = (C0047a) continuation;
                    int i = c0047a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0047a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0047a = new C0047a(continuation);
                    }
                } else {
                    c0047a = new C0047a(continuation);
                }
                Object obj2 = c0047a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0047a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    po0.j jVar = this.a;
                    Object data = ((Result.Success) obj).getData();
                    c0047a.p = 1;
                    if (jVar.emit(data, c0047a) == coroutine_suspended) {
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

        public h(po0.i iVar) {
            this.a = iVar;
        }

        public Object collect(po0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", "", "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class i implements po0.i<nk0.a.d> {
        final /* synthetic */ po0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n50#2:50\n53#3:51\n54#3,2:53\n1#4:52\n*E\n"})
        public static final class a<T> implements po0.j {
            final /* synthetic */ po0.j a;

            /* JADX INFO: renamed from: rk0.f$i$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$special$$inlined$map$2$2", f = "ProgressIndicatorManager.kt", i = {}, l = {JPAKEParticipant.STATE_KEY_CALCULATED}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0048a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0048a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(po0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:26:0x0068  */
            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0048a c0048a;
                nk0.a.d dVarF;
                if (continuation instanceof C0048a) {
                    c0048a = (C0048a) continuation;
                    int i = c0048a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0048a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0048a = new C0048a(continuation);
                    }
                } else {
                    c0048a = new C0048a(continuation);
                }
                Object obj2 = c0048a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0048a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    po0.j jVar = this.a;
                    ui0.a.b.c cVar = (ui0.a.b.c) obj;
                    EntryPayload.QueuePositionPayload payload = cVar.b().getPayload();
                    EntryPayload.QueuePositionPayload queuePositionPayload = payload instanceof EntryPayload.QueuePositionPayload ? payload : null;
                    if (queuePositionPayload != null) {
                        Integer numBoxInt = Boxing.boxInt(queuePositionPayload.getPosition());
                        if (numBoxInt.intValue() < 1) {
                            numBoxInt = null;
                        }
                        if (numBoxInt != null) {
                            dVarF = new nk0.a.d(cVar.b(), (List) null, 2, (DefaultConstructorMarker) null);
                        } else {
                            dVarF = l2.b.f(new nk0.a.d(cVar.b(), (List) null, 2, (DefaultConstructorMarker) null));
                        }
                    } else {
                        dVarF = l2.b.f(new nk0.a.d(cVar.b(), (List) null, 2, (DefaultConstructorMarker) null));
                    }
                    c0048a.p = 1;
                    if (jVar.emit(dVarF, c0048a) == coroutine_suspended) {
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

        public i(po0.i iVar) {
            this.a = iVar;
        }

        public Object collect(po0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", "", "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class j implements po0.i<nk0.a.d> {
        final /* synthetic */ po0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager\n*L\n1#1,49:1\n50#2:50\n79#3,5:51\n*E\n"})
        public static final class a<T> implements po0.j {
            final /* synthetic */ po0.j a;

            /* JADX INFO: renamed from: rk0.f$j$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$special$$inlined$map$3$2", f = "ProgressIndicatorManager.kt", i = {}, l = {JPAKEParticipant.STATE_KEY_CALCULATED}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0049a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0049a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(po0.j jVar) {
                this.a = jVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) throws NoWhenBranchMatchedException {
                C0049a c0049a;
                List listEmptyList;
                if (continuation instanceof C0049a) {
                    c0049a = (C0049a) continuation;
                    int i = c0049a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0049a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0049a = new C0049a(continuation);
                    }
                } else {
                    c0049a = new C0049a(continuation);
                }
                Object obj2 = c0049a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0049a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    po0.j jVar = this.a;
                    ui0.a.b.b bVar = (ui0.a.b.b) obj;
                    boolean z = bVar.b().getEntryType() != ConversationEntryType.TypingStoppedIndicator;
                    if (z) {
                        listEmptyList = CollectionsKt.listOf(bVar.b());
                    } else {
                        if (z) {
                            throw new NoWhenBranchMatchedException();
                        }
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    nk0.a.d dVar = new nk0.a.d(bVar.b(), listEmptyList);
                    c0049a.p = 1;
                    if (jVar.emit(dVar, c0049a) == coroutine_suspended) {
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

        public j(po0.i iVar) {
            this.a = iVar;
        }

        public Object collect(po0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", "", "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class k implements po0.i<nk0.a.d> {
        final /* synthetic */ po0.i a;
        final /* synthetic */ f b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n50#2:50\n88#3,14:51\n1563#4:65\n1634#4,3:66\n*S KotlinDebug\n*F\n+ 1 ProgressIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ProgressIndicatorManager\n*L\n101#1:65\n101#1:66,3\n*E\n"})
        public static final class a<T> implements po0.j {
            final /* synthetic */ po0.j a;
            final /* synthetic */ f b;

            /* JADX INFO: renamed from: rk0.f$k$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$special$$inlined$map$4$2", f = "ProgressIndicatorManager.kt", i = {0, 0}, l = {54, JPAKEParticipant.STATE_KEY_CALCULATED}, m = "emit", n = {"progressIndicator", "subject"}, s = {"L$1", "L$2"}, v = 1)
            public static final class C0050a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;
                Object q;
                Object s;
                Object t;

                public C0050a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(po0.j jVar, f fVar) {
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
                C0050a c0050a;
                po0.j jVar;
                nk0.a.d dVar;
                String subject;
                po0.j jVar2;
                ArrayList arrayList;
                Iterator<T> it;
                if (continuation instanceof C0050a) {
                    c0050a = (C0050a) continuation;
                    int i = c0050a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0050a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0050a = new C0050a(continuation);
                    }
                } else {
                    c0050a = new C0050a(continuation);
                }
                Object obj2 = c0050a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0050a.p;
                if (i2 != 0) {
                    if (i2 == 1) {
                        subject = (String) c0050a.t;
                        dVar = (nk0.a.d) c0050a.s;
                        jVar2 = (po0.j) c0050a.q;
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
                dVar = (nk0.a.d) obj;
                subject = dVar.getSender().getSubject();
                boolean zB = dVar.b();
                if (zB) {
                    f fVar = this.b;
                    c0050a.q = jVar;
                    c0050a.s = dVar;
                    c0050a.t = subject;
                    c0050a.p = 1;
                    if (fVar.h(dVar, c0050a) != coroutine_suspended) {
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
                    nk0.a.d dVar2 = new nk0.a.d(dVar, arrayList);
                    c0050a.q = null;
                    c0050a.s = null;
                    c0050a.t = null;
                    c0050a.p = 2;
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
                nk0.a.d dVar3 = new nk0.a.d(dVar, arrayList);
                c0050a.q = null;
                c0050a.s = null;
                c0050a.t = null;
                c0050a.p = 2;
            }
        }

        public k(po0.i iVar, f fVar) {
            this.a = iVar;
            this.b = fVar;
        }

        public Object collect(po0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar, this.b), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager$startTimeout$2", f = "ProgressIndicatorManager.kt", i = {}, l = {JPAKEParticipant.STATE_ROUND_2_VALIDATED, 41}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class l extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ nk0.a.d p;
        final /* synthetic */ f q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(nk0.a.d dVar, f fVar, Continuation<? super l> continuation) {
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
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = this.p.c() ? 5000L : 120000L;
                this.o = 1;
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
            c0 c0Var = this.q.timeoutFlow;
            nk0.a.d dVarF = l2.b.f(this.p);
            this.o = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public f(@NotNull ti0.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "conversationClient");
        this.sourceEntries = new LinkedHashMap<>();
        this.timeoutJobs = new HashMap<>();
        po0.i iVarB = j0.b(0, 0, (oo0.a) null, 7, (Object) null);
        this.timeoutFlow = iVarB;
        h hVar = new h(new e(dVar.a()));
        this.conversationFlow = hVar;
        this.queuePosition = po0.k.A(po0.k.b0(po0.k.L(new i(new C0044f(dVar.o())), hVar, new b(null)), (Object) null, new c(null)));
        this.progressIndicator = new k(po0.k.S(new po0.i[]{new d(new j(new g(dVar.o()))), iVarB}), this);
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
    public final Object h(nk0.a.d dVar, Continuation<? super Unit> continuation) {
        String subject = dVar.getSender().getSubject();
        e(subject);
        this.timeoutJobs.put(subject, kotlinx.coroutines.i.d(q0.a(continuation.getContext()), (CoroutineContext) null, (r0) null, new l(dVar, this, null), 3, (Object) null));
        return Unit.INSTANCE;
    }

    @NotNull
    public final po0.i<nk0.a.d> f() {
        return this.progressIndicator;
    }

    @NotNull
    public final po0.i<nk0.a.d> g() {
        return this.queuePosition;
    }
}
