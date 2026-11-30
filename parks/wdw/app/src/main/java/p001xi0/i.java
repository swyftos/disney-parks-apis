package p001xi0;

import android.content.Context;
import android.os.Build;
import com.salesforce.android.smi.multimedia.common.api.MultimediaClient;
import com.salesforce.android.smi.multimedia.common.api.session.MultimediaSession;
import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.conversation.ConversationUpdateOperation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.ModalityConnection;
import com.salesforce.android.smi.network.data.domain.participant.Participant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zi0.d;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001\u0014B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0018\u001a\n \u0016*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u001c\u0010\u001b\u001a\n \u0016*\u0004\u0018\u00010\u00190\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006$"}, d2 = {"Lxi0/i;", "", "Landroid/content/Context;", "context", "Lcom/salesforce/android/smi/multimedia/common/api/MultimediaClient;", "multimediaClient", "Lzi0/d;", "conversationStore", "<init>", "(Landroid/content/Context;Lcom/salesforce/android/smi/multimedia/common/api/MultimediaClient;Lzi0/d;)V", "Ljava/util/UUID;", "conversationId", "Lcom/salesforce/android/smi/network/data/domain/participant/Participant;", "b", "(Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "conversationEntry", "", "c", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lzi0/d;", "kotlin.jvm.PlatformType", "Landroid/content/Context;", "appContext", "Ljava/util/logging/Logger;", "Ljava/util/logging/Logger;", "logger", "", "d", "Z", "telecomSupported", "e", "Lcom/salesforce/android/smi/multimedia/common/api/MultimediaClient;", "voiceSupported", "f", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModalityConnectionRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalityConnectionRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/ModalityConnectionRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,90:1\n808#2,11:91\n543#2,6:102\n295#2,2:108\n*S KotlinDebug\n*F\n+ 1 ModalityConnectionRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/ModalityConnectionRepository\n*L\n48#1:91,11\n49#1:102,6\n80#1:108,2\n*E\n"})
public final class i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final d conversationStore;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Context appContext;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Logger logger;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean telecomSupported;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private final MultimediaClient voiceSupported;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ModalityConnectionRepository", f = "ModalityConnectionRepository.kt", i = {}, l = {80}, m = "activeVoiceParticipant", n = {}, s = {}, v = 1)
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
            return i.this.b(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ModalityConnectionRepository", f = "ModalityConnectionRepository.kt", i = {}, l = {41}, m = "update", n = {}, s = {}, v = 1)
    static final class c extends ContinuationImpl {
        Object o;
        Object p;
        Object q;
        /* synthetic */ Object r;
        int t;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return i.this.c(null, this);
        }
    }

    public i(@NotNull Context context, @Nullable MultimediaClient multimediaClient, @NotNull d dVar) {
        boolean zHasSystemFeature;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dVar, "conversationStore");
        this.conversationStore = dVar;
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext;
        Logger logger = Logger.getLogger("ModalityRepo");
        this.logger = logger;
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                zHasSystemFeature = applicationContext.getPackageManager().hasSystemFeature("android.software.telecom");
                logger.log(Level.INFO, "telecomSupported: System feature check FEATURE_TELECOM: " + zHasSystemFeature);
            } else {
                logger.log(Level.INFO, "telecomSupported: true");
                zHasSystemFeature = true;
            }
        } catch (Exception e) {
            this.logger.log(Level.WARNING, "telecomSupported check failed", (Throwable) e);
            zHasSystemFeature = false;
        }
        this.telecomSupported = zHasSystemFeature;
        this.voiceSupported = (multimediaClient == null || !zHasSystemFeature) ? null : multimediaClient;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(UUID uuid, Continuation<? super Participant> continuation) {
        b bVar;
        List<Participant> activeParticipants;
        Object next;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.q = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objH = bVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.q;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objH);
                d dVar = this.conversationStore;
                bVar.q = 1;
                objH = dVar.h(uuid, bVar);
                if (objH == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objH);
            }
            Conversation conversation = (Conversation) objH;
            if (conversation == null || (activeParticipants = conversation.getActiveParticipants()) == null) {
                return null;
            }
            Iterator<T> it = activeParticipants.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (!((Participant) next).isLocal()) {
                    return (Participant) next;
                }
            }
            next = null;
            return (Participant) next;
        } catch (Exception e) {
            this.logger.log(Level.WARNING, "Failed to resolve display name from participants", (Throwable) e);
            return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:55:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object c(@NotNull ConversationEntry conversationEntry, @NotNull Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        c cVar;
        Object objPrevious;
        StateFlow currentSessionFlow;
        MultimediaSession multimediaSession;
        UUID uuid;
        ModalityConnection modalityConnection;
        MultimediaClient multimediaClient;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.t;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.t = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.t;
        String str = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            EntryPayload payload = conversationEntry.getPayload();
            if (payload instanceof EntryPayload.ModalityConnectionPayload) {
                UUID conversationId = conversationEntry.getConversationId();
                ModalityConnection modalityConnection2 = ((EntryPayload.ModalityConnectionPayload) payload).getModalityConnection();
                if (!(modalityConnection2 instanceof ModalityConnection.VoiceModalityConnection)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.logger.log(Level.INFO, "Creating new multimedia session");
                MultimediaClient multimediaClient2 = this.voiceSupported;
                if (multimediaClient2 != null) {
                    cVar.o = multimediaClient2;
                    cVar.p = modalityConnection2;
                    cVar.q = conversationId;
                    cVar.t = 1;
                    Object objB = b(conversationId, cVar);
                    if (objB == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objB;
                    uuid = conversationId;
                    modalityConnection = modalityConnection2;
                    multimediaClient = multimediaClient2;
                }
            } else if (payload instanceof EntryPayload.ConversationUpdatedPayload) {
                List<ConversationUpdateOperation> updates = ((EntryPayload.ConversationUpdatedPayload) payload).getUpdates();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : updates) {
                    if (obj2 instanceof ConversationUpdateOperation.ModalityUpdate) {
                        arrayList.add(obj2);
                    }
                }
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                } while (((ConversationUpdateOperation.ModalityUpdate) objPrevious).getActiveModalities().contains(Modality.Voice));
                if (((ConversationUpdateOperation.ModalityUpdate) objPrevious) != null) {
                    this.logger.log(Level.INFO, "Modality changed to messaging. Clear pre-existing multimedia session.");
                    MultimediaClient multimediaClient3 = this.voiceSupported;
                    if (multimediaClient3 != null && (currentSessionFlow = multimediaClient3.getCurrentSessionFlow()) != null && (multimediaSession = (MultimediaSession) currentSessionFlow.getValue()) != null) {
                        multimediaSession.end();
                        str = Unit.INSTANCE;
                    }
                    if (str == null) {
                        this.logger.log(Level.INFO, "Modality changed to voice.");
                    }
                } else {
                    this.logger.log(Level.INFO, "Modality changed to voice.");
                }
            } else {
                this.logger.log(Level.WARNING, "Received unknown entry for creating a multimedia session.");
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        uuid = (UUID) cVar.q;
        modalityConnection = (ModalityConnection) cVar.p;
        multimediaClient = (MultimediaClient) cVar.o;
        ResultKt.throwOnFailure(obj);
        Participant participant = (Participant) obj;
        multimediaClient.create(modalityConnection, uuid, participant != null ? participant.getDisplayName() : null);
        return Unit.INSTANCE;
    }
}
