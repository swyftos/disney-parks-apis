package p000hi0;

import android.content.Context;
import androidx.room.g0;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.salesforce.android.smi.database.room.CoreDatabase;
import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import com.salesforce.android.smi.network.data.domain.conversation.CoreConversation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.CoreConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.salesforce.android.smi.network.data.domain.participant.CoreParticipant;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditions;
import di0.ConversationInboundHighWatermarkUpdate;
import di0.ConversationOutboundHighWatermarkUpdate;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import jh0.u5;
import jh0.v4;
import jh0.y;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rh0.DatabaseConversation;
import rh0.DatabaseConversationEntry;
import rh0.DatabaseConversationEntryWithRelated;
import rh0.DatabaseConversationWithRelated;
import rh0.DatabaseDeployment;
import rh0.DatabaseParticipant;
import rh0.p;
import sh0.DatabaseConversationParticipantCrossRef;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 ,2\u00020\u0001:\u0001\u001dB!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u0011*\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014JN\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\t2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b \u0010!J\u001a\u0010\"\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0015\u001a\u00020\tH\u0096@¢\u0006\u0004\b\"\u0010#J:\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000b2\u0006\u0010%\u001a\u00020$2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010&\u001a\u0004\u0018\u00010\u00112\u0006\u0010(\u001a\u00020'H\u0096@¢\u0006\u0004\b)\u0010*J?\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u000b0+2\u0006\u0010%\u001a\u00020$2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010&\u001a\u0004\u0018\u00010\u00112\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b,\u0010-J\u001a\u0010.\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\tH\u0096@¢\u0006\u0004\b.\u0010#J\u001f\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110+2\u0006\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110+2\u0006\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b1\u00100J@\u00107\u001a\u00020$2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u00102\u001a\u00020\u00042\u001e\u00106\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e04\u0012\u0006\u0012\u0004\u0018\u000105\u0018\u000103H\u0096@¢\u0006\u0004\b7\u00108J@\u00109\u001a\u00020$2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u00102\u001a\u00020\u00042\u001e\u00106\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e04\u0012\u0006\u0012\u0004\u0018\u000105\u0018\u000103H\u0096@¢\u0006\u0004\b9\u00108J@\u0010<\u001a\u00020$2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010;\u001a\u00020:2\u001e\u00106\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e04\u0012\u0006\u0012\u0004\u0018\u000105\u0018\u000103H\u0096@¢\u0006\u0004\b<\u0010=J@\u0010?\u001a\u00020$2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010>\u001a\u00020\u00112\u001e\u00106\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e04\u0012\u0006\u0012\u0004\u0018\u000105\u0018\u000103H\u0096@¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010AR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b9\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010B\u001a\u0004\bE\u0010DR\u001a\u0010H\u001a\u00020\u0011*\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0011\u0010L\u001a\u00020I8F¢\u0006\u0006\u001a\u0004\bJ\u0010K¨\u0006M"}, d2 = {"Lhi0/f;", "Lgh0/d;", "Landroid/content/Context;", "context", "", "organizationId", "developerName", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/util/UUID;", "conversationId", "", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "preChatFields", "", "q", "(Ljava/util/UUID;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "value", "p", "(Ljava/lang/Long;J)J", "id", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "activeModalities", "Lcom/salesforce/android/smi/network/data/domain/participant/CoreParticipant;", "participants", "Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "termsAndConditions", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "a", "(Ljava/util/UUID;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", "i", "(Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "(Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "limit", "olderThanTimestamp", "", "sortedByActivityDescending", "l", "(ILjava/util/UUID;Ljava/lang/Long;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzm0/i;", "d", "(ILjava/util/UUID;Ljava/lang/Long;Z)Lzm0/i;", "c", "j", "(Ljava/util/UUID;)Lzm0/i;", "e", "entryId", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "transactionBlock", "f", "(Ljava/util/UUID;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/CoreConversationEntry;", "conversationEntry", "k", "(Ljava/util/UUID;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/CoreConversationEntry;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "endedAt", "g", "(Ljava/util/UUID;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "getDeveloperName", "o", "(Ljava/lang/Long;)J", "toNotNullMax", "Lcom/salesforce/android/smi/database/room/CoreDatabase;", "m", "()Lcom/salesforce/android/smi/database/room/CoreDatabase;", "coreDatabase", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInternalConversationStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 6 PagerFactory.kt\ncom/salesforce/android/smi/database/util/PagerFactoryKt\n*L\n1#1,266:1\n1#2:267\n49#3:268\n51#3:272\n49#3:294\n51#3:298\n49#3:320\n51#3:324\n49#3:325\n51#3:329\n49#3:330\n51#3:334\n46#4:269\n51#4:271\n46#4:295\n51#4:297\n46#4:321\n51#4:323\n46#4:326\n51#4:328\n46#4:331\n51#4:333\n105#5:270\n105#5:296\n105#5:322\n105#5:327\n105#5:332\n10#6,21:273\n19#6,2:299\n16#6,3:301\n15#6,16:304\n*S KotlinDebug\n*F\n+ 1 InternalConversationStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationStore\n*L\n116#1:268\n116#1:272\n125#1:294\n125#1:298\n146#1:320\n146#1:324\n161#1:325\n161#1:329\n165#1:330\n165#1:334\n116#1:269\n116#1:271\n125#1:295\n125#1:297\n146#1:321\n146#1:323\n161#1:326\n161#1:328\n165#1:331\n165#1:333\n116#1:270\n125#1:296\n146#1:322\n161#1:327\n165#1:332\n123#1:273,21\n144#1:299,2\n144#1:301,3\n144#1:304,16\n*E\n"})
public final class f implements gh0.d {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String organizationId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final String developerName;

    /* JADX INFO: renamed from: hi0.f$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lhi0/f$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "organizationId", "developerName", "Lhi0/f;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lhi0/f;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final f a(@NotNull Context context, @NotNull String organizationId, @NotNull String developerName) {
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
        /* synthetic */ Object o;
        int q;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return f.this.h(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationStore", f = "InternalConversationStore.kt", i = {}, l = {154}, m = "readInboundHighWatermark", n = {}, s = {}, v = 1)
    static final class c extends ContinuationImpl {
        /* synthetic */ Object o;
        int q;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return f.this.c(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class d implements zm0.i<Long> {
        final /* synthetic */ zm0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 InternalConversationStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationStore\n*L\n1#1,49:1\n50#2:50\n161#3:51\n*E\n"})
        public static final class a<T> implements zm0.j {
            final /* synthetic */ zm0.j a;

            /* JADX INFO: renamed from: hi0.f$d$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationStore$readInboundWatermarkAsFlow$$inlined$map$1$2", f = "InternalConversationStore.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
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

            public a(zm0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0049a c0049a;
                DatabaseConversationEntryWithRelated inboundHighWatermarkEntry;
                DatabaseConversationEntry conversationEntry;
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
                    zm0.j jVar = this.a;
                    DatabaseConversationWithRelated databaseConversationWithRelated = (DatabaseConversationWithRelated) CollectionsKt.firstOrNull((List) obj);
                    Long transcriptedTimestamp = (databaseConversationWithRelated == null || (inboundHighWatermarkEntry = databaseConversationWithRelated.getInboundHighWatermarkEntry()) == null || (conversationEntry = inboundHighWatermarkEntry.getConversationEntry()) == null) ? null : conversationEntry.getTranscriptedTimestamp();
                    c0049a.p = 1;
                    if (jVar.emit(transcriptedTimestamp, c0049a) == coroutine_suspended) {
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

        public d(zm0.i iVar) {
            this.a = iVar;
        }

        public Object collect(zm0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationStore", f = "InternalConversationStore.kt", i = {}, l = {OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_CONSENT_EXPIRED}, m = "readList", n = {}, s = {}, v = 1)
    static final class e extends ContinuationImpl {
        /* synthetic */ Object o;
        int q;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return f.this.l(0, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: hi0.f$f, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class C0050f implements zm0.i<List<? extends Conversation>> {
        final /* synthetic */ zm0.i a;

        /* JADX INFO: renamed from: hi0.f$f$a */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 InternalConversationStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationStore\n*L\n1#1,49:1\n50#2:50\n116#3:51\n*E\n"})
        public static final class a<T> implements zm0.j {
            final /* synthetic */ zm0.j a;

            /* JADX INFO: renamed from: hi0.f$f$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationStore$readListAsFlow$$inlined$map$1$2", f = "InternalConversationStore.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0051a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0051a(Continuation continuation) {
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
                C0051a c0051a;
                if (continuation instanceof C0051a) {
                    c0051a = (C0051a) continuation;
                    int i = c0051a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0051a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0051a = new C0051a(continuation);
                    }
                } else {
                    c0051a = new C0051a(continuation);
                }
                Object obj2 = c0051a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0051a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    zm0.j jVar = this.a;
                    List<Conversation> listC = rh0.j.c((List) obj);
                    c0051a.p = 1;
                    if (jVar.emit(listC, c0051a) == coroutine_suspended) {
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

        public C0050f(zm0.i iVar) {
            this.a = iVar;
        }

        public Object collect(zm0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class g implements zm0.i<Long> {
        final /* synthetic */ zm0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 InternalConversationStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationStore\n*L\n1#1,49:1\n50#2:50\n165#3:51\n*E\n"})
        public static final class a<T> implements zm0.j {
            final /* synthetic */ zm0.j a;

            /* JADX INFO: renamed from: hi0.f$g$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationStore$readOutboundWatermarkAsFlow$$inlined$map$1$2", f = "InternalConversationStore.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0052a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0052a(Continuation continuation) {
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
                C0052a c0052a;
                DatabaseConversationEntryWithRelated outboundHighWatermarkEntry;
                DatabaseConversationEntry conversationEntry;
                if (continuation instanceof C0052a) {
                    c0052a = (C0052a) continuation;
                    int i = c0052a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0052a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0052a = new C0052a(continuation);
                    }
                } else {
                    c0052a = new C0052a(continuation);
                }
                Object obj2 = c0052a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0052a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    zm0.j jVar = this.a;
                    DatabaseConversationWithRelated databaseConversationWithRelated = (DatabaseConversationWithRelated) CollectionsKt.firstOrNull((List) obj);
                    Long transcriptedTimestamp = (databaseConversationWithRelated == null || (outboundHighWatermarkEntry = databaseConversationWithRelated.getOutboundHighWatermarkEntry()) == null || (conversationEntry = outboundHighWatermarkEntry.getConversationEntry()) == null) ? null : conversationEntry.getTranscriptedTimestamp();
                    c0052a.p = 1;
                    if (jVar.emit(transcriptedTimestamp, c0052a) == coroutine_suspended) {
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

        public g(zm0.i iVar) {
            this.a = iVar;
        }

        public Object collect(zm0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationStore", f = "InternalConversationStore.kt", i = {0}, l = {63, 64}, m = "save", n = {"conversation"}, s = {"L$1"}, v = 1)
    static final class h extends ContinuationImpl {
        Object o;
        Object p;
        /* synthetic */ Object q;
        int s;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return f.this.a(null, null, null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Ljava/util/UUID;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationStore$save$4", f = "InternalConversationStore.kt", i = {0, 1, 1, 2, 3, 3, 4}, l = {70, 72, 79, 82, 83}, m = "invokeSuspend", n = {"conversation", "conversation", "existingConversation", "conversation", "conversation", "$this$invokeSuspend_u24lambda_u240_u241", "conversation"}, s = {"L$2", "L$1", "L$2", "L$1", "L$1", "L$2", "L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nInternalConversationStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationStore$save$4\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,266:1\n1#2:267\n1563#3:268\n1634#3,3:269\n*S KotlinDebug\n*F\n+ 1 InternalConversationStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationStore$save$4\n*L\n84#1:268\n84#1:269,3\n*E\n"})
    static final class i extends SuspendLambda implements Function1<Continuation<? super UUID>, Object> {
        Object o;
        Object p;
        Object q;
        int r;
        final /* synthetic */ Conversation s;
        final /* synthetic */ f t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(Conversation conversation, f fVar, Continuation<? super i> continuation) {
            super(1, continuation);
            this.s = conversation;
            this.t = fVar;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new i(this.s, this.t, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00f5  */
        /* JADX WARN: Code duplicated, block: B:40:0x011a A[PHI: r1 r4 r14
  0x011a: PHI (r1v7 com.salesforce.android.smi.network.data.domain.conversation.CoreConversation) = 
  (r1v6 com.salesforce.android.smi.network.data.domain.conversation.CoreConversation)
  (r1v17 com.salesforce.android.smi.network.data.domain.conversation.CoreConversation)
 binds: [B:38:0x0117, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE]
  0x011a: PHI (r4v3 hi0.f) = (r4v2 hi0.f), (r4v8 hi0.f) binds: [B:38:0x0117, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE]
  0x011a: PHI (r14v18 java.util.List<rh0.o>) = (r14v17 java.util.List<rh0.o>), (r14v25 java.util.List<rh0.o>) binds: [B:38:0x0117, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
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
            List<DatabaseParticipant> listA;
            u5 u5VarR;
            ArrayList arrayList;
            Iterator<T> it;
            CoreConversation coreConversation2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.r;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Conversation conversation3 = this.s;
                Intrinsics.checkNotNull(conversation3, "null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversation.CoreConversation");
                coreConversation = (CoreConversation) conversation3;
                f fVar3 = this.t;
                conversation = this.s;
                y yVarP = fVar3.m().p();
                UUID identifier = coreConversation.getIdentifier();
                this.o = fVar3;
                this.p = conversation;
                this.q = coreConversation;
                this.r = 1;
                Object objJ = yVarP.j(identifier, this);
                if (objJ != coroutine_suspended) {
                    fVar = fVar3;
                    obj = objJ;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                coreConversation = (CoreConversation) this.q;
                Conversation conversation4 = (Conversation) this.p;
                f fVar4 = (f) this.o;
                ResultKt.throwOnFailure(obj);
                conversation = conversation4;
                fVar = fVar4;
            } else {
                if (i == 2) {
                    DatabaseConversation databaseConversation = (DatabaseConversation) this.q;
                    CoreConversation coreConversation3 = (CoreConversation) this.p;
                    fVar = (f) this.o;
                    ResultKt.throwOnFailure(obj);
                    conversation2 = databaseConversation;
                    coreConversation = coreConversation3;
                    databaseConversationA = rh0.h.a(coreConversation);
                    if (conversation2 != null && (databaseConversationL = databaseConversationA.l(conversation2)) != null) {
                        databaseConversationA = databaseConversationL;
                    }
                    y yVarP2 = fVar.m().p();
                    this.o = fVar;
                    this.p = coreConversation;
                    this.q = null;
                    this.r = 3;
                    obj = yVarP2.e(databaseConversationA, this);
                    if (obj != coroutine_suspended) {
                        fVar2 = fVar;
                        ((Number) obj).longValue();
                        listA = p.a(coreConversation.getParticipants());
                        u5VarR = fVar2.m().R();
                        this.o = fVar2;
                        this.p = coreConversation;
                        this.q = listA;
                        this.r = 4;
                        if (u5VarR.f(listA, this) != coroutine_suspended) {
                            ph0.k kVarS = fVar2.m().s();
                            List<DatabaseParticipant> list = listA;
                            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                            it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(new DatabaseConversationParticipantCrossRef(coreConversation.getIdentifier(), ((DatabaseParticipant) it.next()).getSubject()));
                            }
                            this.o = coreConversation;
                            this.p = null;
                            this.q = null;
                            this.r = 5;
                            obj = kVarS.f(arrayList, this);
                            if (obj != coroutine_suspended) {
                                coreConversation2 = coreConversation;
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 3) {
                    coreConversation = (CoreConversation) this.p;
                    fVar2 = (f) this.o;
                    ResultKt.throwOnFailure(obj);
                    ((Number) obj).longValue();
                    listA = p.a(coreConversation.getParticipants());
                    u5VarR = fVar2.m().R();
                    this.o = fVar2;
                    this.p = coreConversation;
                    this.q = listA;
                    this.r = 4;
                    if (u5VarR.f(listA, this) != coroutine_suspended) {
                        ph0.k kVarS2 = fVar2.m().s();
                        List<DatabaseParticipant> list2 = listA;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new DatabaseConversationParticipantCrossRef(coreConversation.getIdentifier(), ((DatabaseParticipant) it.next()).getSubject()));
                        }
                        this.o = coreConversation;
                        this.p = null;
                        this.q = null;
                        this.r = 5;
                        obj = kVarS2.f(arrayList, this);
                        if (obj != coroutine_suspended) {
                            coreConversation2 = coreConversation;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 4) {
                    List<DatabaseParticipant> list3 = (List) this.q;
                    CoreConversation coreConversation4 = (CoreConversation) this.p;
                    fVar2 = (f) this.o;
                    ResultKt.throwOnFailure(obj);
                    listA = list3;
                    coreConversation = coreConversation4;
                    ph0.k kVarS3 = fVar2.m().s();
                    List<DatabaseParticipant> list4 = listA;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                    it = list4.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new DatabaseConversationParticipantCrossRef(coreConversation.getIdentifier(), ((DatabaseParticipant) it.next()).getSubject()));
                    }
                    this.o = coreConversation;
                    this.p = null;
                    this.q = null;
                    this.r = 5;
                    obj = kVarS3.f(arrayList, this);
                    if (obj != coroutine_suspended) {
                        coreConversation2 = coreConversation;
                    }
                    return coroutine_suspended;
                }
                if (i != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coreConversation2 = (CoreConversation) this.o;
                ResultKt.throwOnFailure(obj);
            }
            return coreConversation2.getIdentifier();
            DatabaseConversationWithRelated databaseConversationWithRelated = (DatabaseConversationWithRelated) obj;
            conversation2 = databaseConversationWithRelated != null ? databaseConversationWithRelated.getConversation() : null;
            v4 v4VarW = fVar.m().w();
            DatabaseDeployment databaseDeployment = new DatabaseDeployment(((CoreConversation) conversation).getDeveloperName(), fVar.getOrganizationId());
            this.o = fVar;
            this.p = coreConversation;
            this.q = conversation2;
            this.r = 2;
            if (v4VarW.b(databaseDeployment, this) != coroutine_suspended) {
                databaseConversationA = rh0.h.a(coreConversation);
                if (conversation2 != null) {
                    databaseConversationA = databaseConversationL;
                }
                y yVarP3 = fVar.m().p();
                this.o = fVar;
                this.p = coreConversation;
                this.q = null;
                this.r = 3;
                obj = yVarP3.e(databaseConversationA, this);
                if (obj != coroutine_suspended) {
                    fVar2 = fVar;
                    ((Number) obj).longValue();
                    listA = p.a(coreConversation.getParticipants());
                    u5VarR = fVar2.m().R();
                    this.o = fVar2;
                    this.p = coreConversation;
                    this.q = listA;
                    this.r = 4;
                    if (u5VarR.f(listA, this) != coroutine_suspended) {
                        ph0.k kVarS4 = fVar2.m().s();
                        List<DatabaseParticipant> list5 = listA;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                        it = list5.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new DatabaseConversationParticipantCrossRef(coreConversation.getIdentifier(), ((DatabaseParticipant) it.next()).getSubject()));
                        }
                        this.o = coreConversation;
                        this.p = null;
                        this.q = null;
                        this.r = 5;
                        obj = kVarS4.f(arrayList, this);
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
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationStore$updateEndedAt$2", f = "InternalConversationStore.kt", i = {}, l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nInternalConversationStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationStore$updateEndedAt$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,266:1\n1#2:267\n*E\n"})
    static final class j extends SuspendLambda implements Function1<Continuation<? super Integer>, Object> {
        Object o;
        int p;
        final /* synthetic */ UUID r;
        final /* synthetic */ long s;
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(UUID uuid, long j, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super j> continuation) {
            super(1, continuation);
            this.r = uuid;
            this.s = j;
            this.t = function1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return f.this.new j(this.r, this.s, this.t, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                y yVarP = f.this.m().p();
                UUID uuid = this.r;
                long j = this.s;
                this.p = 1;
                obj = yVarP.o(uuid, j, this);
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
            Function1<Continuation<? super Unit>, Object> function1 = this.t;
            ((Number) obj).intValue();
            if (function1 != null) {
                this.o = obj;
                this.p = 2;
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
        Object o;
        int p;
        final /* synthetic */ UUID q;
        final /* synthetic */ String r;
        final /* synthetic */ f s;
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(UUID uuid, String str, f fVar, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super k> continuation) {
            super(1, continuation);
            this.q = uuid;
            this.r = str;
            this.s = fVar;
            this.t = function1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new k(this.q, this.r, this.s, this.t, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ConversationInboundHighWatermarkUpdate conversationInboundHighWatermarkUpdate = new ConversationInboundHighWatermarkUpdate(this.q, this.r);
                y yVarP = this.s.m().p();
                this.p = 1;
                obj = yVarP.q(conversationInboundHighWatermarkUpdate, this);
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
            Function1<Continuation<? super Unit>, Object> function1 = this.t;
            ((Number) obj).intValue();
            if (function1 != null) {
                this.o = obj;
                this.p = 2;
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
        /* synthetic */ Object o;
        int q;

        l(Continuation<? super l> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return f.this.k(null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationStore$updateLastActivityTimestamp$2$1", f = "InternalConversationStore.kt", i = {}, l = {197, 197}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nInternalConversationStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationStore$updateLastActivityTimestamp$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,266:1\n1#2:267\n*E\n"})
    static final class m extends SuspendLambda implements Function1<Continuation<? super Integer>, Object> {
        Object o;
        int p;
        final /* synthetic */ UUID r;
        final /* synthetic */ long s;
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(UUID uuid, long j, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super m> continuation) {
            super(1, continuation);
            this.r = uuid;
            this.s = j;
            this.t = function1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return f.this.new m(this.r, this.s, this.t, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                y yVarP = f.this.m().p();
                UUID uuid = this.r;
                long j = this.s;
                this.p = 1;
                obj = yVarP.p(uuid, j, this);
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
            Function1<Continuation<? super Unit>, Object> function1 = this.t;
            ((Number) obj).intValue();
            if (function1 != null) {
                this.o = obj;
                this.p = 2;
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
        Object o;
        int p;
        final /* synthetic */ UUID q;
        final /* synthetic */ String r;
        final /* synthetic */ f s;
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(UUID uuid, String str, f fVar, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super n> continuation) {
            super(1, continuation);
            this.q = uuid;
            this.r = str;
            this.s = fVar;
            this.t = function1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new n(this.q, this.r, this.s, this.t, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ConversationOutboundHighWatermarkUpdate conversationOutboundHighWatermarkUpdate = new ConversationOutboundHighWatermarkUpdate(this.q, this.r);
                y yVarP = this.s.m().p();
                this.p = 1;
                obj = yVarP.r(conversationOutboundHighWatermarkUpdate, this);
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
            Function1<Continuation<? super Unit>, Object> function1 = this.t;
            ((Number) obj).intValue();
            if (function1 != null) {
                this.o = obj;
                this.p = 2;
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
        Object o;
        Object p;
        Object q;
        Object r;
        int s;
        final /* synthetic */ UUID u;
        final /* synthetic */ List<PreChatField> v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        o(UUID uuid, List<? extends PreChatField> list, Continuation<? super o> continuation) {
            super(1, continuation);
            this.u = uuid;
            this.v = list;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return f.this.new o(this.u, this.v, continuation);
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
            throw new UnsupportedOperationException("Method not decompiled: hi0.f.o.invokeSuspend(java.lang.Object):java.lang.Object");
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
    @Override // gh0.d
    @Nullable
    public Object a(@NotNull UUID uuid, @NotNull List<? extends Modality> list, @NotNull List<CoreParticipant> list2, @Nullable List<? extends PreChatField> list3, @Nullable TermsAndConditions termsAndConditions, @NotNull Continuation<? super Conversation> continuation) throws NoWhenBranchMatchedException {
        h hVar;
        Long lBoxLong;
        CoreConversation coreConversation;
        CoreConversation coreConversation2;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i2 = hVar.s;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hVar.s = i2 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object obj = hVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = hVar.s;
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
            hVar.o = coreConversation3;
            hVar.p = coreConversation3;
            hVar.s = 1;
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
            CoreConversation coreConversation4 = (CoreConversation) hVar.o;
            ResultKt.throwOnFailure(obj);
            return coreConversation4;
        }
        coreConversation = (CoreConversation) hVar.p;
        coreConversation2 = (CoreConversation) hVar.o;
        ResultKt.throwOnFailure(obj);
        List<PreChatField> preChatFields = coreConversation.getPreChatFields();
        if (preChatFields != null) {
            UUID identifier = coreConversation.getIdentifier();
            hVar.o = coreConversation2;
            hVar.p = null;
            hVar.s = 2;
            if (q(identifier, preChatFields, hVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return coreConversation2;
    }

    @Override // gh0.d
    @Nullable
    public Object b(@NotNull UUID uuid, @NotNull String str, @Nullable Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Continuation<? super Integer> continuation) {
        return g0.e(m(), new n(uuid, str, this, function1, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // gh0.d
    @Nullable
    public Object c(@NotNull UUID uuid, @NotNull Continuation<? super Long> continuation) {
        c cVar;
        DatabaseConversationEntryWithRelated inboundHighWatermarkEntry;
        DatabaseConversationEntry conversationEntry;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i2 = cVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.q = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objJ = cVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cVar.q;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objJ);
            y yVarP = m().p();
            cVar.q = 1;
            objJ = yVarP.j(uuid, cVar);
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

    @Override // gh0.d
    @NotNull
    public zm0.i<List<Conversation>> d(int limit, @Nullable UUID conversationId, @Nullable Long olderThanTimestamp, boolean sortedByActivityDescending) {
        return new C0050f(zm0.k.A(y.n(m().p(), limit, conversationId, o(olderThanTimestamp), sortedByActivityDescending, false, 16, null)));
    }

    @Override // gh0.d
    @NotNull
    public zm0.i<Long> e(@NotNull UUID id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new g(y.n(m().p(), 1, id, Long.MAX_VALUE, false, false, 24, null));
    }

    @Override // gh0.d
    @Nullable
    public Object f(@NotNull UUID uuid, @NotNull String str, @Nullable Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Continuation<? super Integer> continuation) {
        return g0.e(m(), new k(uuid, str, this, function1, null), continuation);
    }

    @Override // gh0.d
    @Nullable
    public Object g(@NotNull UUID uuid, long j2, @Nullable Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Continuation<? super Integer> continuation) {
        return g0.e(m(), new j(uuid, j2, function1, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // gh0.d
    @Nullable
    public Object h(@NotNull UUID uuid, @NotNull Continuation<? super Conversation> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i2 = bVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.q = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objJ = bVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = bVar.q;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objJ);
            y yVarP = m().p();
            bVar.q = 1;
            objJ = yVarP.j(uuid, bVar);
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
            return rh0.j.b(databaseConversationWithRelated);
        }
        return null;
    }

    @Override // gh0.d
    @Nullable
    public Object i(@NotNull Conversation conversation, @NotNull Continuation<? super UUID> continuation) {
        return g0.e(m(), new i(conversation, this, null), continuation);
    }

    @Override // gh0.d
    @NotNull
    public zm0.i<Long> j(@NotNull UUID id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new d(y.n(m().p(), 1, id, Long.MAX_VALUE, false, false, 24, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // gh0.d
    @Nullable
    public Object k(@NotNull UUID uuid, @NotNull CoreConversationEntry coreConversationEntry, @Nullable Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Continuation<? super Integer> continuation) {
        l lVar;
        int iIntValue;
        if (continuation instanceof l) {
            lVar = (l) continuation;
            int i2 = lVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lVar.q = i2 - Integer.MIN_VALUE;
            } else {
                lVar = new l(continuation);
            }
        } else {
            lVar = new l(continuation);
        }
        Object objE = lVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = lVar.q;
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
                    lVar.q = 1;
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
    @Override // gh0.d
    @Nullable
    public Object l(int i2, @Nullable UUID uuid, @Nullable Long l2, boolean z, @NotNull Continuation<? super List<? extends Conversation>> continuation) {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i3 = eVar.q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                eVar.q = i3 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        e eVar2 = eVar;
        Object objL = eVar2.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = eVar2.q;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objL);
            y yVarP = m().p();
            long jO = o(l2);
            eVar2.q = 1;
            objL = y.l(yVarP, i2, uuid, jO, z, false, eVar2, 16, null);
            if (objL == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objL);
        }
        return rh0.j.c((List) objL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final CoreDatabase m() {
        return (CoreDatabase) CoreDatabase.INSTANCE.j(this.context);
    }

    @NotNull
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
