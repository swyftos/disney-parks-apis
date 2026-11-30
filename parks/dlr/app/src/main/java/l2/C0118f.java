package l2;

import ah0.d;
import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.ui.internal.screens.chatfeed.w;
import d9.d1;
import d9.l0;
import java.util.Date;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import zm0.i;
import zm0.j;
import zm0.k;

/* JADX INFO: renamed from: zi0.f, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u0018\u0010\f\u001a\u00020\t*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u0018\u0010\u0010\u001a\u00020\r*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u0018\u0010\u0014\u001a\u00020\u0011*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lah0/d;", "Lzm0/i;", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "conversationFlow", "Ld9/i0;", "Lui0/a;", "b", "(Lah0/d;Lzm0/i;)Lzm0/i;", "", "d", "(Lah0/d;)J", "openedTimestamp", "Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/w;", "c", "(Lah0/d;)Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/w;", "conversationSeparators", "Lzi0/c0;", "e", "(Lah0/d;)Lzi0/c0;", "throttled", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConversationClientExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationClientExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/ConversationClientExtKt\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,144:1\n32#2:145\n17#2:146\n19#2:150\n49#2:151\n51#2:155\n46#3:147\n51#3:149\n46#3:152\n51#3:154\n105#4:148\n105#4:153\n*S KotlinDebug\n*F\n+ 1 ConversationClientExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/ConversationClientExtKt\n*L\n33#1:145\n33#1:146\n33#1:150\n34#1:151\n34#1:155\n33#1:147\n33#1:149\n34#1:152\n34#1:154\n33#1:148\n34#1:153\n*E\n"})
public final class C0118f {

    /* JADX INFO: renamed from: zi0.f$a */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class a implements i<Object> {
        final /* synthetic */ i a;

        /* JADX INFO: renamed from: zi0.f$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n18#2:50\n32#2:51\n19#2:52\n*E\n"})
        public static final class C0109a<T> implements j {
            final /* synthetic */ j a;

            /* JADX INFO: renamed from: zi0.f$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.ConversationClientExtKt$conversationEntriesPagingData$$inlined$filterIsInstance$1$2", f = "ConversationClientExt.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0110a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0110a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return C0109a.this.emit(null, this);
                }
            }

            public C0109a(j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0110a c0110a;
                if (continuation instanceof C0110a) {
                    c0110a = (C0110a) continuation;
                    int i = c0110a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0110a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0110a = new C0110a(continuation);
                    }
                } else {
                    c0110a = new C0110a(continuation);
                }
                Object obj2 = c0110a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0110a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    j jVar = this.a;
                    if (obj instanceof Result.Success) {
                        c0110a.p = 1;
                        if (jVar.emit(obj, c0110a) == coroutine_suspended) {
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

        public a(i iVar) {
            this.a = iVar;
        }

        public Object collect(j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new C0109a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: zi0.f$b */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class b implements i<d9.i0<ConversationEntry>> {
        final /* synthetic */ i a;

        /* JADX INFO: renamed from: zi0.f$b$a */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ConversationClientExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/ConversationClientExtKt\n*L\n1#1,49:1\n50#2:50\n34#3:51\n*E\n"})
        public static final class a<T> implements j {
            final /* synthetic */ j a;

            /* JADX INFO: renamed from: zi0.f$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.ConversationClientExtKt$conversationEntriesPagingData$$inlined$map$1$2", f = "ConversationClientExt.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0111a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0111a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0111a c0111a;
                if (continuation instanceof C0111a) {
                    c0111a = (C0111a) continuation;
                    int i = c0111a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0111a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0111a = new C0111a(continuation);
                    }
                } else {
                    c0111a = new C0111a(continuation);
                }
                Object obj2 = c0111a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0111a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    j jVar = this.a;
                    Object data = ((Result.Success) obj).getData();
                    c0111a.p = 1;
                    if (jVar.emit(data, c0111a) == coroutine_suspended) {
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

        public b(i iVar) {
            this.a = iVar;
        }

        public Object collect(j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: zi0.f$c, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ld9/i0;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "pagingData", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "conversation", "Lui0/a;", "<anonymous>", "(Ld9/i0;Lcom/salesforce/android/smi/common/api/Result;)Ld9/i0;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.ConversationClientExtKt$conversationEntriesPagingData$2", f = "ConversationClientExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nConversationClientExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationClientExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/ConversationClientExtKt$conversationEntriesPagingData$2\n+ 2 PagingChatFeedEntryExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/PagingChatFeedEntryExtKt\n*L\n1#1,144:1\n17#2,3:145\n17#2,3:148\n*S KotlinDebug\n*F\n+ 1 ConversationClientExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/ConversationClientExtKt$conversationEntriesPagingData$2\n*L\n38#1:145,3\n41#1:148,3\n*E\n"})
    static final class i0 extends SuspendLambda implements Function3<d9.i0<ConversationEntry>, Result<? extends Conversation>, Continuation<? super d9.i0<ui0.a>>, Object> {
        int o;
        /* synthetic */ Object p;
        /* synthetic */ Object q;
        final /* synthetic */ d r;

        /* JADX INFO: renamed from: zi0.f$c$a */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "it", "Lui0/a;", "<anonymous>", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)Lui0/a;"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.ConversationClientExtKt$conversationEntriesPagingData$2$1", f = "ConversationClientExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<ConversationEntry, Continuation<? super ui0.a>, Object> {
            int o;
            /* synthetic */ Object p;

            a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ConversationEntry conversationEntry, Continuation<? super ui0.a> continuation) {
                return create(conversationEntry, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(continuation);
                aVar.p = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return g.b((ConversationEntry) this.p);
            }
        }

        /* JADX INFO: renamed from: zi0.f$c$b */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lui0/a;", "after", "before", "<anonymous>", "(Lui0/a;Lui0/a;)Lui0/a;"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.ConversationClientExtKt$conversationEntriesPagingData$2$invokeSuspend$$inlined$insertSeparatorsReversed$1", f = "ConversationClientExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nPagingChatFeedEntryExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingChatFeedEntryExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/PagingChatFeedEntryExtKt$insertSeparatorsReversed$1\n+ 2 ConversationClientExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/ConversationClientExtKt$conversationEntriesPagingData$2\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,42:1\n39#2:43\n1#3:44\n*E\n"})
        public static final class b extends SuspendLambda implements Function3<ui0.a, ui0.a, Continuation<? super ui0.a>, Object> {
            int o;
            /* synthetic */ Object p;
            /* synthetic */ Object q;
            final /* synthetic */ Result r;
            final /* synthetic */ d s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Continuation continuation, Result result, d dVar) {
                super(3, continuation);
                this.r = result;
                this.s = dVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ui0.a aVar, ui0.a aVar2, Continuation<? super ui0.a> continuation) {
                b bVar = new b(continuation, this.r, this.s);
                bVar.p = aVar;
                bVar.q = aVar2;
                return bVar.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ui0.a aVar = (ui0.a) this.p;
                ui0.a aVar2 = (ui0.a) this.q;
                Conversation conversation = (Conversation) com.salesforce.android.smi.common.api.ResultKt.getData(this.r);
                if (conversation != null) {
                    return C0118f.c(this.s).c(aVar2, aVar, conversation);
                }
                return null;
            }
        }

        /* JADX INFO: renamed from: zi0.f$c$c */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lui0/a;", "after", "before", "<anonymous>", "(Lui0/a;Lui0/a;)Lui0/a;"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.ConversationClientExtKt$conversationEntriesPagingData$2$invokeSuspend$$inlined$insertSeparatorsReversed$2", f = "ConversationClientExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nPagingChatFeedEntryExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingChatFeedEntryExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/PagingChatFeedEntryExtKt$insertSeparatorsReversed$1\n+ 2 ConversationClientExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/ConversationClientExtKt$conversationEntriesPagingData$2\n*L\n1#1,42:1\n42#2,5:43\n*E\n"})
        public static final class c extends SuspendLambda implements Function3<ui0.a, ui0.a, Continuation<? super ui0.a>, Object> {
            int o;
            /* synthetic */ Object p;
            /* synthetic */ Object q;
            final /* synthetic */ d r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Continuation continuation, d dVar) {
                super(3, continuation);
                this.r = dVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ui0.a aVar, ui0.a aVar2, Continuation<? super ui0.a> continuation) {
                c cVar = new c(continuation, this.r);
                cVar.p = aVar;
                cVar.q = aVar2;
                return cVar.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ui0.a aVar = (ui0.a) this.p;
                ui0.a aVar2 = (ui0.a) this.q;
                C0118f.c(this.r).a(aVar2 instanceof vi0.a.b ? (vi0.a.b) aVar2 : null, aVar instanceof vi0.a.b ? (vi0.a.b) aVar : null);
                return C0118f.c(this.r).b(aVar2, aVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i0(d dVar, Continuation<? super i0> continuation) {
            super(3, continuation);
            this.r = dVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(d9.i0<ConversationEntry> i0Var, Result<? extends Conversation> result, Continuation<? super d9.i0<ui0.a>> continuation) {
            i0 i0Var2 = new i0(this.r, continuation);
            i0Var2.p = i0Var;
            i0Var2.q = result;
            return i0Var2.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            d9.i0 i0Var = (d9.i0) this.p;
            Result result = (Result) this.q;
            d9.i0 i0VarC = l0.c(i0Var, new a(null));
            d dVar = this.r;
            d1 d1Var = d1.SOURCE_COMPLETE;
            return l0.a(l0.a(i0VarC, d1Var, new b(null, result, dVar)), d1Var, new c(null, this.r));
        }
    }

    @NotNull
    public static final i<d9.i0<ui0.a>> b(@NotNull d dVar, @NotNull i<? extends Result<? extends Conversation>> iVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(iVar, "conversationFlow");
        return k.L(new b(new a(d.a.a(dVar, 0, 1, (Object) null))), iVar, new i0(dVar, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w c(d dVar) {
        return new w(0, 0, 0, d(dVar), 7, null);
    }

    public static final long d(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        return new Date().getTime();
    }

    @NotNull
    public static final c0 e(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        return (c0) c0.INSTANCE.h(dVar);
    }
}
