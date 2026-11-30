package p001yi0;

import ai0.s5;
import ai0.u4;
import ai0.x;
import android.content.Context;
import androidx.room.g0;
import com.salesforce.android.smi.database.room.CoreDatabase;
import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import com.salesforce.android.smi.network.data.domain.conversation.CoreConversation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.CoreConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.salesforce.android.smi.network.data.domain.participant.CoreParticipant;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditions;
import ii0.DatabaseConversation;
import ii0.DatabaseConversationEntry;
import ii0.DatabaseConversationEntryWithRelated;
import ii0.DatabaseConversationWithRelated;
import ii0.DatabaseDeployment;
import ii0.DatabaseParticipant;
import ii0.p;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import ji0.DatabaseConversationParticipantCrossRef;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ui0.ConversationInboundHighWatermarkUpdate;
import ui0.ConversationOutboundHighWatermarkUpdate;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 ,2\u00020\u0001:\u0001\u001dB!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u0011*\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014JN\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\t2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b \u0010!J\u001a\u0010\"\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0015\u001a\u00020\tH\u0096@¢\u0006\u0004\b\"\u0010#J:\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000b2\u0006\u0010%\u001a\u00020$2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010&\u001a\u0004\u0018\u00010\u00112\u0006\u0010(\u001a\u00020'H\u0096@¢\u0006\u0004\b)\u0010*J?\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u000b0+2\u0006\u0010%\u001a\u00020$2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010&\u001a\u0004\u0018\u00010\u00112\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b,\u0010-J\u001a\u0010.\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\tH\u0096@¢\u0006\u0004\b.\u0010#J\u001f\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110+2\u0006\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110+2\u0006\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b1\u00100J@\u00107\u001a\u00020$2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u00102\u001a\u00020\u00042\u001e\u00106\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e04\u0012\u0006\u0012\u0004\u0018\u000105\u0018\u000103H\u0096@¢\u0006\u0004\b7\u00108J@\u00109\u001a\u00020$2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u00102\u001a\u00020\u00042\u001e\u00106\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e04\u0012\u0006\u0012\u0004\u0018\u000105\u0018\u000103H\u0096@¢\u0006\u0004\b9\u00108J@\u0010<\u001a\u00020$2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010;\u001a\u00020:2\u001e\u00106\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e04\u0012\u0006\u0012\u0004\u0018\u000105\u0018\u000103H\u0096@¢\u0006\u0004\b<\u0010=J@\u0010?\u001a\u00020$2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010>\u001a\u00020\u00112\u001e\u00106\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e04\u0012\u0006\u0012\u0004\u0018\u000105\u0018\u000103H\u0096@¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010AR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b9\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010B\u001a\u0004\bE\u0010DR\u001a\u0010H\u001a\u00020\u0011*\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0011\u0010L\u001a\u00020I8F¢\u0006\u0006\u001a\u0004\bJ\u0010K¨\u0006M"}, d2 = {"Lyi0/f;", "Lxh0/d;", "Landroid/content/Context;", "context", "", "organizationId", "developerName", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/util/UUID;", "conversationId", "", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "preChatFields", "", "q", "(Ljava/util/UUID;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "value", "p", "(Ljava/lang/Long;J)J", "id", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "activeModalities", "Lcom/salesforce/android/smi/network/data/domain/participant/CoreParticipant;", "participants", "Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "termsAndConditions", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "a", "(Ljava/util/UUID;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", "i", "(Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "(Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "limit", "olderThanTimestamp", "", "sortedByActivityDescending", "l", "(ILjava/util/UUID;Ljava/lang/Long;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lln0/i;", "d", "(ILjava/util/UUID;Ljava/lang/Long;Z)Lln0/i;", "c", "j", "(Ljava/util/UUID;)Lln0/i;", "e", "entryId", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "transactionBlock", "f", "(Ljava/util/UUID;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/CoreConversationEntry;", "conversationEntry", "k", "(Ljava/util/UUID;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/CoreConversationEntry;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "endedAt", "g", "(Ljava/util/UUID;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "getDeveloperName", "o", "(Ljava/lang/Long;)J", "toNotNullMax", "Lcom/salesforce/android/smi/database/room/CoreDatabase;", "m", "()Lcom/salesforce/android/smi/database/room/CoreDatabase;", "coreDatabase", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInternalConversationStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 6 PagerFactory.kt\ncom/salesforce/android/smi/database/util/PagerFactoryKt\n*L\n1#1,266:1\n1#2:267\n49#3:268\n51#3:272\n49#3:294\n51#3:298\n49#3:320\n51#3:324\n49#3:325\n51#3:329\n49#3:330\n51#3:334\n46#4:269\n51#4:271\n46#4:295\n51#4:297\n46#4:321\n51#4:323\n46#4:326\n51#4:328\n46#4:331\n51#4:333\n105#5:270\n105#5:296\n105#5:322\n105#5:327\n105#5:332\n10#6,21:273\n19#6,2:299\n16#6,3:301\n15#6,16:304\n*S KotlinDebug\n*F\n+ 1 InternalConversationStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationStore\n*L\n116#1:268\n116#1:272\n125#1:294\n125#1:298\n146#1:320\n146#1:324\n161#1:325\n161#1:329\n165#1:330\n165#1:334\n116#1:269\n116#1:271\n125#1:295\n125#1:297\n146#1:321\n146#1:323\n161#1:326\n161#1:328\n165#1:331\n165#1:333\n116#1:270\n125#1:296\n146#1:322\n161#1:327\n165#1:332\n123#1:273,21\n144#1:299,2\n144#1:301,3\n144#1:304,16\n*E\n"})
public final class f implements xh0.d {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String organizationId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String developerName;

    /* JADX INFO: renamed from: yi0.f$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lyi0/f$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "organizationId", "developerName", "Lyi0/f;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lyi0/f;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final f a(Context context, String organizationId, String developerName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(organizationId, "organizationId");
            Intrinsics.checkNotNullParameter(developerName, "developerName");
            return new f(context, organizationId, developerName, null);
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationStore", f = "InternalConversationStore.kt", i = {}, l = {96}, m = "read", n = {}, s = {}, v = 1)
    static final class b extends ContinuationImpl {
        /* synthetic */ Object j;
        int l;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return f.this.h(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationStore", f = "InternalConversationStore.kt", i = {}, l = {154}, m = "readInboundHighWatermark", n = {}, s = {}, v = 1)
    static final class c extends ContinuationImpl {
        /* synthetic */ Object j;
        int l;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return f.this.c(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lln0/i;", "Lln0/j;", "collector", "", "collect", "(Lln0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class d implements ln0.i<Long> {
        final /* synthetic */ ln0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 InternalConversationStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationStore\n*L\n1#1,49:1\n50#2:50\n161#3:51\n*E\n"})
        public static final class a<T> implements ln0.j {
            final /* synthetic */ ln0.j a;

            /* JADX INFO: renamed from: yi0.f$d$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationStore$readInboundWatermarkAsFlow$$inlined$map$1$2", f = "InternalConversationStore.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0056a extends ContinuationImpl {
                /* synthetic */ Object j;
                int k;

                public C0056a(Continuation continuation) {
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
                C0056a c0056a;
                DatabaseConversationEntryWithRelated inboundHighWatermarkEntry;
                DatabaseConversationEntry conversationEntry;
                if (continuation instanceof C0056a) {
                    c0056a = (C0056a) continuation;
                    int i = c0056a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0056a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0056a = new C0056a(continuation);
                    }
                } else {
                    c0056a = new C0056a(continuation);
                }
                Object obj2 = c0056a.j;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0056a.k;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    ln0.j jVar = this.a;
                    DatabaseConversationWithRelated databaseConversationWithRelated = (DatabaseConversationWithRelated) CollectionsKt.firstOrNull((List) obj);
                    Long transcriptedTimestamp = (databaseConversationWithRelated == null || (inboundHighWatermarkEntry = databaseConversationWithRelated.getInboundHighWatermarkEntry()) == null || (conversationEntry = inboundHighWatermarkEntry.getConversationEntry()) == null) ? null : conversationEntry.getTranscriptedTimestamp();
                    c0056a.k = 1;
                    if (jVar.emit(transcriptedTimestamp, c0056a) == coroutine_suspended) {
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

        public d(ln0.i iVar) {
            this.a = iVar;
        }

        public Object collect(ln0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationStore", f = "InternalConversationStore.kt", i = {}, l = {105}, m = "readList", n = {}, s = {}, v = 1)
    static final class e extends ContinuationImpl {
        /* synthetic */ Object j;
        int l;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return f.this.l(0, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: yi0.f$f, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lln0/i;", "Lln0/j;", "collector", "", "collect", "(Lln0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class C0057f implements ln0.i<List<? extends Conversation>> {
        final /* synthetic */ ln0.i a;

        /* JADX INFO: renamed from: yi0.f$f$a */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 InternalConversationStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationStore\n*L\n1#1,49:1\n50#2:50\n116#3:51\n*E\n"})
        public static final class a<T> implements ln0.j {
            final /* synthetic */ ln0.j a;

            /* JADX INFO: renamed from: yi0.f$f$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationStore$readListAsFlow$$inlined$map$1$2", f = "InternalConversationStore.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0058a extends ContinuationImpl {
                /* synthetic */ Object j;
                int k;

                public C0058a(Continuation continuation) {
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
                C0058a c0058a;
                if (continuation instanceof C0058a) {
                    c0058a = (C0058a) continuation;
                    int i = c0058a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0058a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0058a = new C0058a(continuation);
                    }
                } else {
                    c0058a = new C0058a(continuation);
                }
                Object obj2 = c0058a.j;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0058a.k;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    ln0.j jVar = this.a;
                    List<Conversation> listC = ii0.j.c((List) obj);
                    c0058a.k = 1;
                    if (jVar.emit(listC, c0058a) == coroutine_suspended) {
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

        public C0057f(ln0.i iVar) {
            this.a = iVar;
        }

        public Object collect(ln0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lln0/i;", "Lln0/j;", "collector", "", "collect", "(Lln0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class g implements ln0.i<Long> {
        final /* synthetic */ ln0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 InternalConversationStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationStore\n*L\n1#1,49:1\n50#2:50\n165#3:51\n*E\n"})
        public static final class a<T> implements ln0.j {
            final /* synthetic */ ln0.j a;

            /* JADX INFO: renamed from: yi0.f$g$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationStore$readOutboundWatermarkAsFlow$$inlined$map$1$2", f = "InternalConversationStore.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0059a extends ContinuationImpl {
                /* synthetic */ Object j;
                int k;

                public C0059a(Continuation continuation) {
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
                C0059a c0059a;
                DatabaseConversationEntryWithRelated outboundHighWatermarkEntry;
                DatabaseConversationEntry conversationEntry;
                if (continuation instanceof C0059a) {
                    c0059a = (C0059a) continuation;
                    int i = c0059a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0059a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0059a = new C0059a(continuation);
                    }
                } else {
                    c0059a = new C0059a(continuation);
                }
                Object obj2 = c0059a.j;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0059a.k;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    ln0.j jVar = this.a;
                    DatabaseConversationWithRelated databaseConversationWithRelated = (DatabaseConversationWithRelated) CollectionsKt.firstOrNull((List) obj);
                    Long transcriptedTimestamp = (databaseConversationWithRelated == null || (outboundHighWatermarkEntry = databaseConversationWithRelated.getOutboundHighWatermarkEntry()) == null || (conversationEntry = outboundHighWatermarkEntry.getConversationEntry()) == null) ? null : conversationEntry.getTranscriptedTimestamp();
                    c0059a.k = 1;
                    if (jVar.emit(transcriptedTimestamp, c0059a) == coroutine_suspended) {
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

        public g(ln0.i iVar) {
            this.a = iVar;
        }

        public Object collect(ln0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationStore", f = "InternalConversationStore.kt", i = {0}, l = {63, 64}, m = "save", n = {"conversation"}, s = {"L$1"}, v = 1)
    static final class h extends ContinuationImpl {
        Object j;
        Object k;
        /* synthetic */ Object l;
        int n;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= Integer.MIN_VALUE;
            return f.this.a(null, null, null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Ljava/util/UUID;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationStore$save$4", f = "InternalConversationStore.kt", i = {0, 1, 1, 2, 3, 3, 4}, l = {70, 72, 79, 82, 83}, m = "invokeSuspend", n = {"conversation", "conversation", "existingConversation", "conversation", "conversation", "$this$invokeSuspend_u24lambda_u240_u241", "conversation"}, s = {"L$2", "L$1", "L$2", "L$1", "L$1", "L$2", "L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nInternalConversationStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationStore$save$4\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,266:1\n1#2:267\n1563#3:268\n1634#3,3:269\n*S KotlinDebug\n*F\n+ 1 InternalConversationStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationStore$save$4\n*L\n84#1:268\n84#1:269,3\n*E\n"})
    static final class i extends SuspendLambda implements Function1<Continuation<? super UUID>, Object> {
        Object j;
        Object k;
        Object l;
        int m;
        final /* synthetic */ Conversation n;
        final /* synthetic */ f o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(Conversation conversation, f fVar, Continuation<? super i> continuation) {
            super(1, continuation);
            this.n = conversation;
            this.o = fVar;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new i(this.n, this.o, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00f5  */
        /* JADX WARN: Code duplicated, block: B:40:0x011a A[PHI: r1 r4 r14
  0x011a: PHI (r1v7 com.salesforce.android.smi.network.data.domain.conversation.CoreConversation) = 
  (r1v6 com.salesforce.android.smi.network.data.domain.conversation.CoreConversation)
  (r1v17 com.salesforce.android.smi.network.data.domain.conversation.CoreConversation)
 binds: [B:38:0x0117, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE]
  0x011a: PHI (r4v3 yi0.f) = (r4v2 yi0.f), (r4v8 yi0.f) binds: [B:38:0x0117, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE]
  0x011a: PHI (r14v18 java.util.List<ii0.o>) = (r14v17 java.util.List<ii0.o>), (r14v25 java.util.List<ii0.o>) binds: [B:38:0x0117, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:43:0x0139 A[LOOP:0: B:41:0x0133->B:43:0x0139, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:47:0x015f  */
        public final Object invokeSuspend(Object obj) {
            CoreConversation coreConversation;
            Conversation conversation;
            f fVar;
            DatabaseConversation conversation2;
            DatabaseConversation databaseConversationA;
            f fVar2;
            DatabaseConversation databaseConversationL;
            List<DatabaseParticipant> listB;
            s5 s5VarQ;
            ArrayList arrayList;
            Iterator<T> it;
            CoreConversation coreConversation2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.m;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Conversation conversation3 = this.n;
                Intrinsics.checkNotNull(conversation3, "null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversation.CoreConversation");
                coreConversation = (CoreConversation) conversation3;
                f fVar3 = this.o;
                conversation = this.n;
                x xVarO = fVar3.m().o();
                UUID identifier = coreConversation.getIdentifier();
                this.j = fVar3;
                this.k = conversation;
                this.l = coreConversation;
                this.m = 1;
                Object objJ = xVarO.j(identifier, this);
                if (objJ != coroutine_suspended) {
                    fVar = fVar3;
                    obj = objJ;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                coreConversation = (CoreConversation) this.l;
                Conversation conversation4 = (Conversation) this.k;
                f fVar4 = (f) this.j;
                ResultKt.throwOnFailure(obj);
                conversation = conversation4;
                fVar = fVar4;
            } else {
                if (i == 2) {
                    DatabaseConversation databaseConversation = (DatabaseConversation) this.l;
                    CoreConversation coreConversation3 = (CoreConversation) this.k;
                    fVar = (f) this.j;
                    ResultKt.throwOnFailure(obj);
                    conversation2 = databaseConversation;
                    coreConversation = coreConversation3;
                    databaseConversationA = ii0.h.a(coreConversation);
                    if (conversation2 != null && (databaseConversationL = databaseConversationA.l(conversation2)) != null) {
                        databaseConversationA = databaseConversationL;
                    }
                    x xVarO2 = fVar.m().o();
                    this.j = fVar;
                    this.k = coreConversation;
                    this.l = null;
                    this.m = 3;
                    obj = xVarO2.e(databaseConversationA, this);
                    if (obj != coroutine_suspended) {
                        fVar2 = fVar;
                        ((Number) obj).longValue();
                        listB = p.b(coreConversation.getParticipants());
                        s5VarQ = fVar2.m().Q();
                        this.j = fVar2;
                        this.k = coreConversation;
                        this.l = listB;
                        this.m = 4;
                        if (s5VarQ.f(listB, this) != coroutine_suspended) {
                            gi0.k kVarR = fVar2.m().r();
                            List<DatabaseParticipant> list = listB;
                            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                            it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(new DatabaseConversationParticipantCrossRef(coreConversation.getIdentifier(), ((DatabaseParticipant) it.next()).getSubject()));
                            }
                            this.j = coreConversation;
                            this.k = null;
                            this.l = null;
                            this.m = 5;
                            obj = kVarR.f(arrayList, this);
                            if (obj != coroutine_suspended) {
                                coreConversation2 = coreConversation;
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 3) {
                    coreConversation = (CoreConversation) this.k;
                    fVar2 = (f) this.j;
                    ResultKt.throwOnFailure(obj);
                    ((Number) obj).longValue();
                    listB = p.b(coreConversation.getParticipants());
                    s5VarQ = fVar2.m().Q();
                    this.j = fVar2;
                    this.k = coreConversation;
                    this.l = listB;
                    this.m = 4;
                    if (s5VarQ.f(listB, this) != coroutine_suspended) {
                        gi0.k kVarR2 = fVar2.m().r();
                        List<DatabaseParticipant> list2 = listB;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new DatabaseConversationParticipantCrossRef(coreConversation.getIdentifier(), ((DatabaseParticipant) it.next()).getSubject()));
                        }
                        this.j = coreConversation;
                        this.k = null;
                        this.l = null;
                        this.m = 5;
                        obj = kVarR2.f(arrayList, this);
                        if (obj != coroutine_suspended) {
                            coreConversation2 = coreConversation;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 4) {
                    List<DatabaseParticipant> list3 = (List) this.l;
                    CoreConversation coreConversation4 = (CoreConversation) this.k;
                    fVar2 = (f) this.j;
                    ResultKt.throwOnFailure(obj);
                    listB = list3;
                    coreConversation = coreConversation4;
                    gi0.k kVarR3 = fVar2.m().r();
                    List<DatabaseParticipant> list4 = listB;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                    it = list4.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new DatabaseConversationParticipantCrossRef(coreConversation.getIdentifier(), ((DatabaseParticipant) it.next()).getSubject()));
                    }
                    this.j = coreConversation;
                    this.k = null;
                    this.l = null;
                    this.m = 5;
                    obj = kVarR3.f(arrayList, this);
                    if (obj != coroutine_suspended) {
                        coreConversation2 = coreConversation;
                    }
                    return coroutine_suspended;
                }
                if (i != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coreConversation2 = (CoreConversation) this.j;
                ResultKt.throwOnFailure(obj);
            }
            return coreConversation2.getIdentifier();
            DatabaseConversationWithRelated databaseConversationWithRelated = (DatabaseConversationWithRelated) obj;
            conversation2 = databaseConversationWithRelated != null ? databaseConversationWithRelated.getConversation() : null;
            u4 u4VarV = fVar.m().v();
            DatabaseDeployment databaseDeployment = new DatabaseDeployment(((CoreConversation) conversation).getDeveloperName(), fVar.getOrganizationId());
            this.j = fVar;
            this.k = coreConversation;
            this.l = conversation2;
            this.m = 2;
            if (u4VarV.b(databaseDeployment, this) != coroutine_suspended) {
                databaseConversationA = ii0.h.a(coreConversation);
                if (conversation2 != null) {
                    databaseConversationA = databaseConversationL;
                }
                x xVarO3 = fVar.m().o();
                this.j = fVar;
                this.k = coreConversation;
                this.l = null;
                this.m = 3;
                obj = xVarO3.e(databaseConversationA, this);
                if (obj != coroutine_suspended) {
                    fVar2 = fVar;
                    ((Number) obj).longValue();
                    listB = p.b(coreConversation.getParticipants());
                    s5VarQ = fVar2.m().Q();
                    this.j = fVar2;
                    this.k = coreConversation;
                    this.l = listB;
                    this.m = 4;
                    if (s5VarQ.f(listB, this) != coroutine_suspended) {
                        gi0.k kVarR4 = fVar2.m().r();
                        List<DatabaseParticipant> list5 = listB;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                        it = list5.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new DatabaseConversationParticipantCrossRef(coreConversation.getIdentifier(), ((DatabaseParticipant) it.next()).getSubject()));
                        }
                        this.j = coreConversation;
                        this.k = null;
                        this.l = null;
                        this.m = 5;
                        obj = kVarR4.f(arrayList, this);
                        if (obj != coroutine_suspended) {
                            coreConversation2 = coreConversation;
                            return coreConversation2.getIdentifier();
                        }
                    }
                }
            }
            return coroutine_suspended;
        }

        public final Object invoke(Continuation<? super UUID> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationStore$updateEndedAt$2", f = "InternalConversationStore.kt", i = {}, l = {210, 210}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nInternalConversationStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationStore$updateEndedAt$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,266:1\n1#2:267\n*E\n"})
    static final class j extends SuspendLambda implements Function1<Continuation<? super Integer>, Object> {
        Object j;
        int k;
        final /* synthetic */ UUID m;
        final /* synthetic */ long n;
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(UUID uuid, long j, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super j> continuation) {
            super(1, continuation);
            this.m = uuid;
            this.n = j;
            this.o = function1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return f.this.new j(this.m, this.n, this.o, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.k;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                x xVarO = f.this.m().o();
                UUID uuid = this.m;
                long j = this.n;
                this.k = 1;
                obj = xVarO.o(uuid, j, this);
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
            Function1<Continuation<? super Unit>, Object> function1 = this.o;
            ((Number) obj).intValue();
            if (function1 != null) {
                this.j = obj;
                this.k = 2;
                if (function1.invoke(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }

        public final Object invoke(Continuation<? super Integer> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationStore$updateInboundWatermark$2", f = "InternalConversationStore.kt", i = {}, l = {174, 174}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nInternalConversationStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationStore$updateInboundWatermark$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,266:1\n1#2:267\n*E\n"})
    static final class k extends SuspendLambda implements Function1<Continuation<? super Integer>, Object> {
        Object j;
        int k;
        final /* synthetic */ UUID l;
        final /* synthetic */ String m;
        final /* synthetic */ f n;
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(UUID uuid, String str, f fVar, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super k> continuation) {
            super(1, continuation);
            this.l = uuid;
            this.m = str;
            this.n = fVar;
            this.o = function1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new k(this.l, this.m, this.n, this.o, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.k;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ConversationInboundHighWatermarkUpdate conversationInboundHighWatermarkUpdate = new ConversationInboundHighWatermarkUpdate(this.l, this.m);
                x xVarO = this.n.m().o();
                this.k = 1;
                obj = xVarO.q(conversationInboundHighWatermarkUpdate, this);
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
            Function1<Continuation<? super Unit>, Object> function1 = this.o;
            ((Number) obj).intValue();
            if (function1 != null) {
                this.j = obj;
                this.k = 2;
                if (function1.invoke(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }

        public final Object invoke(Continuation<? super Integer> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationStore", f = "InternalConversationStore.kt", i = {}, l = {196}, m = "updateLastActivityTimestamp", n = {}, s = {}, v = 1)
    static final class l extends ContinuationImpl {
        /* synthetic */ Object j;
        int l;

        l(Continuation<? super l> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return f.this.k(null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationStore$updateLastActivityTimestamp$2$1", f = "InternalConversationStore.kt", i = {}, l = {197, 197}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nInternalConversationStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationStore$updateLastActivityTimestamp$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,266:1\n1#2:267\n*E\n"})
    static final class m extends SuspendLambda implements Function1<Continuation<? super Integer>, Object> {
        Object j;
        int k;
        final /* synthetic */ UUID m;
        final /* synthetic */ long n;
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(UUID uuid, long j, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super m> continuation) {
            super(1, continuation);
            this.m = uuid;
            this.n = j;
            this.o = function1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return f.this.new m(this.m, this.n, this.o, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.k;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                x xVarO = f.this.m().o();
                UUID uuid = this.m;
                long j = this.n;
                this.k = 1;
                obj = xVarO.p(uuid, j, this);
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
            Function1<Continuation<? super Unit>, Object> function1 = this.o;
            ((Number) obj).intValue();
            if (function1 != null) {
                this.j = obj;
                this.k = 2;
                if (function1.invoke(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }

        public final Object invoke(Continuation<? super Integer> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationStore$updateOutboundWatermark$2", f = "InternalConversationStore.kt", i = {}, l = {184, 184}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nInternalConversationStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationStore$updateOutboundWatermark$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,266:1\n1#2:267\n*E\n"})
    static final class n extends SuspendLambda implements Function1<Continuation<? super Integer>, Object> {
        Object j;
        int k;
        final /* synthetic */ UUID l;
        final /* synthetic */ String m;
        final /* synthetic */ f n;
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(UUID uuid, String str, f fVar, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super n> continuation) {
            super(1, continuation);
            this.l = uuid;
            this.m = str;
            this.n = fVar;
            this.o = function1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new n(this.l, this.m, this.n, this.o, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.k;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ConversationOutboundHighWatermarkUpdate conversationOutboundHighWatermarkUpdate = new ConversationOutboundHighWatermarkUpdate(this.l, this.m);
                x xVarO = this.n.m().o();
                this.k = 1;
                obj = xVarO.r(conversationOutboundHighWatermarkUpdate, this);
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
            Function1<Continuation<? super Unit>, Object> function1 = this.o;
            ((Number) obj).intValue();
            if (function1 != null) {
                this.j = obj;
                this.k = 2;
                if (function1.invoke(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }

        public final Object invoke(Continuation<? super Integer> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationStore$updatePreChatFields$2", f = "InternalConversationStore.kt", i = {2}, l = {229, 232, 238, 245}, m = "invokeSuspend", n = {"choiceList"}, s = {"L$3"}, v = 1)
    @SourceDebugExtension({"SMAP\nInternalConversationStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationStore$updatePreChatFields$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,266:1\n808#2,11:267\n1869#2,2:278\n*S KotlinDebug\n*F\n+ 1 InternalConversationStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationStore$updatePreChatFields$2\n*L\n235#1:267,11\n236#1:278,2\n*E\n"})
    static final class o extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object j;
        Object k;
        Object l;
        Object m;
        int n;
        final /* synthetic */ UUID p;
        final /* synthetic */ List<PreChatField> q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        o(UUID uuid, List<? extends PreChatField> list, Continuation<? super o> continuation) {
            super(1, continuation);
            this.p = uuid;
            this.q = list;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return f.this.new o(this.p, this.q, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:32:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:36:0x0109  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0109 -> B:27:0x00aa). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 271
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: yi0.f.o.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ f(Context context, String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, str2);
    }

    private final long o(Long l2) {
        return p(l2, Long.MAX_VALUE);
    }

    private final long p(Long l2, long j2) {
        return l2 != null ? l2.longValue() : j2;
    }

    private final Object q(UUID uuid, List<? extends PreChatField> list, Continuation<? super Unit> continuation) {
        Object objE = g0.e(m(), new o(uuid, list, null), continuation);
        return objE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objE : Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // xh0.d
    public Object a(UUID uuid, List<? extends Modality> list, List<CoreParticipant> list2, List<? extends PreChatField> list3, TermsAndConditions termsAndConditions, Continuation<? super Conversation> continuation) throws NoWhenBranchMatchedException {
        h hVar;
        Long lBoxLong;
        CoreConversation coreConversation;
        CoreConversation coreConversation2;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i2 = hVar.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hVar.n = i2 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object obj = hVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = hVar.n;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.developerName;
            boolean z = (list3 == null && termsAndConditions == null) ? false : true;
            if (z) {
                lBoxLong = Boxing.boxLong(new Date().getTime());
            } else {
                if (z) {
                    throw new NoWhenBranchMatchedException();
                }
                lBoxLong = null;
            }
            CoreConversation coreConversation3 = new CoreConversation(uuid, str, list2, null, null, null, null, list3, null, null, lBoxLong, termsAndConditions, 0, list, null, null, 54136, null);
            hVar.j = coreConversation3;
            hVar.k = coreConversation3;
            hVar.n = 1;
            if (i(coreConversation3, hVar) != coroutine_suspended) {
                coreConversation = coreConversation3;
                coreConversation2 = coreConversation;
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            CoreConversation coreConversation4 = (CoreConversation) hVar.j;
            ResultKt.throwOnFailure(obj);
            return coreConversation4;
        }
        coreConversation = (CoreConversation) hVar.k;
        coreConversation2 = (CoreConversation) hVar.j;
        ResultKt.throwOnFailure(obj);
        List<PreChatField> preChatFields = coreConversation.getPreChatFields();
        if (preChatFields != null) {
            UUID identifier = coreConversation.getIdentifier();
            hVar.j = coreConversation2;
            hVar.k = null;
            hVar.n = 2;
            if (q(identifier, preChatFields, hVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return coreConversation2;
    }

    @Override // xh0.d
    public Object b(UUID uuid, String str, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Integer> continuation) {
        return g0.e(m(), new n(uuid, str, this, function1, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // xh0.d
    public Object c(UUID uuid, Continuation<? super Long> continuation) {
        c cVar;
        DatabaseConversationEntryWithRelated inboundHighWatermarkEntry;
        DatabaseConversationEntry conversationEntry;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i2 = cVar.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.l = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objJ = cVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cVar.l;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objJ);
            x xVarO = m().o();
            cVar.l = 1;
            objJ = xVarO.j(uuid, cVar);
            if (objJ == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objJ);
        }
        DatabaseConversationWithRelated databaseConversationWithRelated = (DatabaseConversationWithRelated) objJ;
        if (databaseConversationWithRelated == null || (inboundHighWatermarkEntry = databaseConversationWithRelated.getInboundHighWatermarkEntry()) == null || (conversationEntry = inboundHighWatermarkEntry.getConversationEntry()) == null) {
            return null;
        }
        return conversationEntry.getTranscriptedTimestamp();
    }

    @Override // xh0.d
    public ln0.i<List<Conversation>> d(int limit, UUID conversationId, Long olderThanTimestamp, boolean sortedByActivityDescending) {
        return new C0057f(ln0.k.A(x.n(m().o(), limit, conversationId, o(olderThanTimestamp), sortedByActivityDescending, false, 16, null)));
    }

    @Override // xh0.d
    public ln0.i<Long> e(UUID id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new g(x.n(m().o(), 1, id, Long.MAX_VALUE, false, false, 24, null));
    }

    @Override // xh0.d
    public Object f(UUID uuid, String str, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Integer> continuation) {
        return g0.e(m(), new k(uuid, str, this, function1, null), continuation);
    }

    @Override // xh0.d
    public Object g(UUID uuid, long j2, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Integer> continuation) {
        return g0.e(m(), new j(uuid, j2, function1, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // xh0.d
    public Object h(UUID uuid, Continuation<? super Conversation> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i2 = bVar.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.l = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objJ = bVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = bVar.l;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objJ);
            x xVarO = m().o();
            bVar.l = 1;
            objJ = xVarO.j(uuid, bVar);
            if (objJ == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objJ);
        }
        DatabaseConversationWithRelated databaseConversationWithRelated = (DatabaseConversationWithRelated) objJ;
        if (databaseConversationWithRelated != null) {
            return ii0.j.b(databaseConversationWithRelated);
        }
        return null;
    }

    @Override // xh0.d
    public Object i(Conversation conversation, Continuation<? super UUID> continuation) {
        return g0.e(m(), new i(conversation, this, null), continuation);
    }

    @Override // xh0.d
    public ln0.i<Long> j(UUID id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new d(x.n(m().o(), 1, id, Long.MAX_VALUE, false, false, 24, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // xh0.d
    public Object k(UUID uuid, CoreConversationEntry coreConversationEntry, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Integer> continuation) {
        l lVar;
        int iIntValue;
        if (continuation instanceof l) {
            lVar = (l) continuation;
            int i2 = lVar.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lVar.l = i2 - Integer.MIN_VALUE;
            } else {
                lVar = new l(continuation);
            }
        } else {
            lVar = new l(continuation);
        }
        Object objE = lVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = lVar.l;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objE);
            Long transcriptedTimestamp = coreConversationEntry.getTranscriptedTimestamp();
            iIntValue = 0;
            if (transcriptedTimestamp != null) {
                long jLongValue = transcriptedTimestamp.longValue();
                EntryPayload payload = coreConversationEntry.getPayload();
                if ((payload instanceof EntryPayload.MessagePayload) || (payload instanceof EntryPayload.ParticipantChangedPayload)) {
                    CoreDatabase coreDatabaseM = m();
                    m mVar = new m(uuid, jLongValue, function1, null);
                    lVar.l = 1;
                    objE = g0.e(coreDatabaseM, mVar, lVar);
                    if (objE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Boxing.boxInt(iIntValue);
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objE);
        iIntValue = ((Number) objE).intValue();
        return Boxing.boxInt(iIntValue);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // xh0.d
    public Object l(int i2, UUID uuid, Long l2, boolean z, Continuation<? super List<? extends Conversation>> continuation) {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i3 = eVar.l;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                eVar.l = i3 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        e eVar2 = eVar;
        Object objL = eVar2.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = eVar2.l;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objL);
            x xVarO = m().o();
            long jO = o(l2);
            eVar2.l = 1;
            objL = x.l(xVarO, i2, uuid, jO, z, false, eVar2, 16, null);
            if (objL == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objL);
        }
        return ii0.j.c((List) objL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final CoreDatabase m() {
        return (CoreDatabase) CoreDatabase.INSTANCE.h(this.context);
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getOrganizationId() {
        return this.organizationId;
    }

    private f(Context context, String str, String str2) {
        this.context = context;
        this.organizationId = str;
        this.developerName = str2;
    }
}
