package com.urbanairship.messagecenter;

import androidx.annotation.VisibleForTesting;
import androidx.core.util.Consumer;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import com.urbanairship.UALog;
import com.urbanairship.analytics.data.BatchedQueryHelper;
import com.urbanairship.db.SuspendingBatchedQueryHelper;
import com.urbanairship.preferencecenter.data.PreferenceCenterConfig;
import com.urbanairship.util.Clock;
import com.urbanairship.util.DateUtils;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Dao
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\b!\u0018\u0000 P2\u00020\u0001:\u0001PB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\u0010H§@¢\u0006\u0002\u0010\u0011J\u0014\u0010\u0013\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015J\u0016\u0010\u0016\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0017H'J\u0016\u0010\u0018\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015H\u0017J\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017H\u0086@¢\u0006\u0002\u0010\u0011J\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017H§@¢\u0006\u0002\u0010\u0011J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017H\u0086@¢\u0006\u0002\u0010\u0011J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017H§@¢\u0006\u0002\u0010\u0011J\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001f\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010 J\u0018\u0010!\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\"\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010 J\u0018\u0010#\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\"\u001a\u00020\u0004H§@¢\u0006\u0002\u0010 J\u000e\u0010$\u001a\u00020%H\u0086@¢\u0006\u0002\u0010\u0011J\u0016\u0010&\u001a\u00020%2\u0006\u0010\u0003\u001a\u00020\u0004H§@¢\u0006\u0002\u0010 J\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040\u0017H\u0086@¢\u0006\u0002\u0010\u0011J\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040\u00172\u0006\u0010\u0003\u001a\u00020\u0004H§@¢\u0006\u0002\u0010 J\u0018\u0010)\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001f\u001a\u00020\u0004H§@¢\u0006\u0002\u0010 J\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017H\u0086@¢\u0006\u0002\u0010\u0011J\u0012\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00170,J\u001c\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00170,2\u0006\u0010\u0003\u001a\u00020\u0004H'J\u001c\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\u0006\u0010\u0003\u001a\u00020\u0004H§@¢\u0006\u0002\u0010 J\u000e\u0010/\u001a\u00020%H\u0086@¢\u0006\u0002\u0010\u0011J\u0016\u00100\u001a\u00020%2\u0006\u0010\u0003\u001a\u00020\u0004H§@¢\u0006\u0002\u0010 J\u0014\u00101\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017H\u0086@¢\u0006\u0002\u0010\u0011J\u001c\u00102\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\u0006\u0010\u0003\u001a\u00020\u0004H§@¢\u0006\u0002\u0010 J\u000e\u00103\u001a\u00020%H\u0086@¢\u0006\u0002\u0010\u0011J\u0016\u00104\u001a\u00020%2\u0006\u0010\u0003\u001a\u00020\u0004H§@¢\u0006\u0002\u0010 J\u0014\u00105\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017H\u0086@¢\u0006\u0002\u0010\u0011J\u0012\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00170,J\u001c\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00170,2\u0006\u0010\u0003\u001a\u00020\u0004H'J\u001c\u00108\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\u0006\u0010\u0003\u001a\u00020\u0004H§@¢\u0006\u0002\u0010 J\u0016\u00109\u001a\u00020\u00102\u0006\u0010:\u001a\u00020\u001aH\u0087@¢\u0006\u0002\u0010;J\u0016\u0010<\u001a\u00020\u00102\u0006\u0010:\u001a\u00020\u001aH§@¢\u0006\u0002\u0010;J\u001c\u0010=\u001a\u00020\u00102\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017H\u0086@¢\u0006\u0002\u0010?J\u001c\u0010@\u001a\u00020\u00102\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017H§@¢\u0006\u0002\u0010?J\u000e\u0010A\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J\u000e\u0010B\u001a\u00020\u0010H§@¢\u0006\u0002\u0010\u0011J\u001c\u0010C\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015H\u0086@¢\u0006\u0002\u0010DJ\u001c\u0010E\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015H§@¢\u0006\u0002\u0010DJ\u001c\u0010F\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015H\u0086@¢\u0006\u0002\u0010DJ\u001c\u0010G\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015H§@¢\u0006\u0002\u0010DJ\u001c\u0010H\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015H\u0086@¢\u0006\u0002\u0010DJ\u001c\u0010I\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015H§@¢\u0006\u0002\u0010DJ\u001c\u0010J\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015H\u0086@¢\u0006\u0002\u0010DJ\u001c\u0010K\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015H§@¢\u0006\u0002\u0010DJ\u0016\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010 J\u0016\u0010O\u001a\u00020M2\u0006\u0010\u001f\u001a\u00020\u0004H§@¢\u0006\u0002\u0010 R\u001a\u0010\u0003\u001a\u00020\u00048@X\u0081\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R$\u0010\b\u001a\u00020\t8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006Q"}, d2 = {"Lcom/urbanairship/messagecenter/MessageDao;", "", "()V", "currentTimestamp", "", "getCurrentTimestamp$urbanairship_message_center_release$annotations", "getCurrentTimestamp$urbanairship_message_center_release", "()Ljava/lang/String;", "queryClock", "Lcom/urbanairship/util/Clock;", "getQueryClock$urbanairship_message_center_release$annotations", "getQueryClock$urbanairship_message_center_release", "()Lcom/urbanairship/util/Clock;", "setQueryClock$urbanairship_message_center_release", "(Lcom/urbanairship/util/Clock;)V", "deleteAllMessages", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAllMessagesInternal", "deleteMessages", "messageIds", "", "deleteMessagesBatchInternal", "", "deleteMessagesInternal", "getLocallyDeletedMessages", "Lcom/urbanairship/messagecenter/MessageEntity;", "getLocallyDeletedMessagesInternal", "getLocallyReadMessages", "getLocallyReadMessagesInternal", "getMessage", PreferenceCenterConfig.KEY_ID, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMessageByUrl", "url", "getMessageByUrlInternal", "getMessageCount", "", "getMessageCountInternal", "getMessageIds", "getMessageIdsInternal", "getMessageInternal", "getMessages", "getMessagesFlow", "Lkotlinx/coroutines/flow/Flow;", "getMessagesFlowInternal", "getMessagesInternal", "getReadMessageCount", "getReadMessageCountInternal", "getReadMessages", "getReadMessagesInternal", "getUnreadMessageCount", "getUnreadMessageCountInternal", "getUnreadMessages", "getUnreadMessagesFlow", "getUnreadMessagesFlowInternal", "getUnreadMessagesInternal", "insert", MessageCenter.MESSAGE_DATA_SCHEME, "(Lcom/urbanairship/messagecenter/MessageEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertInternal", "insertMessages", "messages", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertMessagesInternal", "markAllMessagesDeleted", "markAllMessagesDeletedInternal", "markMessagesDeleted", "(Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markMessagesDeletedInternal", "markMessagesRead", "markMessagesReadInternal", "markMessagesReadOrigin", "markMessagesReadOriginInternal", "markMessagesUnread", "markMessagesUnreadInternal", "messageExists", "", "messageId", "messageExistsInternal", "Companion", "urbanairship-message-center_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class MessageDao {
    private static final Companion Companion = new Companion(null);
    private Clock queryClock;

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.MessageDao$deleteAllMessages$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return MessageDao.this.deleteAllMessages(this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.MessageDao$getLocallyDeletedMessages$1, reason: invalid class name and case insensitive filesystem */
    static final class C07471 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C07471(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return MessageDao.this.getLocallyDeletedMessages(this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.MessageDao$getLocallyReadMessages$1, reason: invalid class name and case insensitive filesystem */
    static final class C07491 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C07491(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return MessageDao.this.getLocallyReadMessages(this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.MessageDao$getMessage$1, reason: invalid class name and case insensitive filesystem */
    static final class C07511 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C07511(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return MessageDao.this.getMessage(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.MessageDao$getMessageByUrl$1, reason: invalid class name and case insensitive filesystem */
    static final class C07531 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C07531(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return MessageDao.this.getMessageByUrl(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.MessageDao$getMessageCount$1, reason: invalid class name and case insensitive filesystem */
    static final class C07551 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C07551(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return MessageDao.this.getMessageCount(this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.MessageDao$getMessageIds$1, reason: invalid class name and case insensitive filesystem */
    static final class C07571 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C07571(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return MessageDao.this.getMessageIds(this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.MessageDao$getMessages$1, reason: invalid class name and case insensitive filesystem */
    static final class C07591 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C07591(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return MessageDao.this.getMessages(this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.MessageDao$getReadMessageCount$1, reason: invalid class name and case insensitive filesystem */
    static final class C07621 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C07621(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return MessageDao.this.getReadMessageCount(this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.MessageDao$getReadMessages$1, reason: invalid class name and case insensitive filesystem */
    static final class C07641 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C07641(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return MessageDao.this.getReadMessages(this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.MessageDao$getUnreadMessageCount$1, reason: invalid class name and case insensitive filesystem */
    static final class C07661 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C07661(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return MessageDao.this.getUnreadMessageCount(this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.MessageDao$getUnreadMessages$1, reason: invalid class name and case insensitive filesystem */
    static final class C07681 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C07681(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return MessageDao.this.getUnreadMessages(this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.MessageDao$insert$1, reason: invalid class name and case insensitive filesystem */
    static final class C07711 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C07711(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return MessageDao.this.insert(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.MessageDao$insertMessages$1, reason: invalid class name and case insensitive filesystem */
    static final class C07731 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C07731(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return MessageDao.this.insertMessages(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.MessageDao$markAllMessagesDeleted$1, reason: invalid class name and case insensitive filesystem */
    static final class C07751 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C07751(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return MessageDao.this.markAllMessagesDeleted(this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.MessageDao$markMessagesDeleted$1, reason: invalid class name and case insensitive filesystem */
    static final class C07771 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C07771(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return MessageDao.this.markMessagesDeleted(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.MessageDao$markMessagesRead$1, reason: invalid class name and case insensitive filesystem */
    static final class C07791 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C07791(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return MessageDao.this.markMessagesRead(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.MessageDao$markMessagesReadOrigin$1, reason: invalid class name and case insensitive filesystem */
    static final class C07821 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C07821(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return MessageDao.this.markMessagesReadOrigin(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.MessageDao$markMessagesUnread$1, reason: invalid class name and case insensitive filesystem */
    static final class C07851 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C07851(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return MessageDao.this.markMessagesUnread(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.MessageDao$messageExists$1, reason: invalid class name and case insensitive filesystem */
    static final class C07881 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C07881(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return MessageDao.this.messageExists(null, this);
        }
    }

    @VisibleForTesting
    public static /* synthetic */ void getCurrentTimestamp$urbanairship_message_center_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getQueryClock$urbanairship_message_center_release$annotations() {
    }

    @Query("DELETE FROM richpush")
    @Transaction
    @Nullable
    public abstract Object deleteAllMessagesInternal(@NotNull Continuation<? super Unit> continuation);

    @Query("DELETE FROM richpush WHERE message_id IN (:messageIds)")
    public abstract void deleteMessagesBatchInternal(@NotNull List<String> messageIds);

    @Query("SELECT * FROM richpush WHERE deleted = 1")
    @Transaction
    @Nullable
    public abstract Object getLocallyDeletedMessagesInternal(@NotNull Continuation<? super List<MessageEntity>> continuation);

    @Query("SELECT * FROM richpush WHERE unread = 0 AND unread <> unread_orig")
    @Transaction
    @Nullable
    public abstract Object getLocallyReadMessagesInternal(@NotNull Continuation<? super List<MessageEntity>> continuation);

    @Query("SELECT * FROM richpush WHERE message_body_url = :url")
    @Transaction
    @Nullable
    public abstract Object getMessageByUrlInternal(@NotNull String str, @NotNull Continuation<? super MessageEntity> continuation);

    @Query("SELECT COUNT(*) FROM richpush WHERE (expiration_timestamp IS NULL OR datetime(expiration_timestamp) >= datetime(:currentTimestamp)) AND deleted = 0")
    @Transaction
    @Nullable
    public abstract Object getMessageCountInternal(@NotNull String str, @NotNull Continuation<? super Integer> continuation);

    @Query("SELECT message_id FROM richpush WHERE (expiration_timestamp IS NULL OR datetime(expiration_timestamp) >= datetime(:currentTimestamp)) AND deleted = 0")
    @Transaction
    @Nullable
    public abstract Object getMessageIdsInternal(@NotNull String str, @NotNull Continuation<? super List<String>> continuation);

    @Query("SELECT * FROM richpush WHERE message_id = :id")
    @Transaction
    @Nullable
    public abstract Object getMessageInternal(@NotNull String str, @NotNull Continuation<? super MessageEntity> continuation);

    @Query("SELECT * FROM richpush WHERE (expiration_timestamp IS NULL OR datetime(expiration_timestamp) >= datetime(:currentTimestamp)) AND deleted = 0")
    @Transaction
    @NotNull
    public abstract Flow<List<MessageEntity>> getMessagesFlowInternal(@NotNull String currentTimestamp);

    @Query("SELECT * FROM richpush WHERE (expiration_timestamp IS NULL OR datetime(expiration_timestamp) >= datetime(:currentTimestamp)) AND deleted = 0")
    @Transaction
    @Nullable
    public abstract Object getMessagesInternal(@NotNull String str, @NotNull Continuation<? super List<MessageEntity>> continuation);

    @Query("SELECT COUNT(*) FROM richpush WHERE unread = 0 AND (expiration_timestamp IS NULL OR datetime(expiration_timestamp) >= datetime(:currentTimestamp)) AND deleted = 0")
    @Transaction
    @Nullable
    public abstract Object getReadMessageCountInternal(@NotNull String str, @NotNull Continuation<? super Integer> continuation);

    @Query("SELECT * FROM richpush WHERE unread = 0 AND (expiration_timestamp IS NULL OR datetime(expiration_timestamp) >= datetime(:currentTimestamp)) AND deleted = 0")
    @Transaction
    @Nullable
    public abstract Object getReadMessagesInternal(@NotNull String str, @NotNull Continuation<? super List<MessageEntity>> continuation);

    @Query("SELECT COUNT(*) FROM richpush WHERE unread = 1 AND (expiration_timestamp IS NULL OR datetime(expiration_timestamp) >= datetime(:currentTimestamp)) AND deleted = 0")
    @Transaction
    @Nullable
    public abstract Object getUnreadMessageCountInternal(@NotNull String str, @NotNull Continuation<? super Integer> continuation);

    @Query("SELECT * FROM richpush WHERE unread = 1 AND (expiration_timestamp IS NULL OR datetime(expiration_timestamp) >= datetime(:currentTimestamp)) AND deleted = 0")
    @Transaction
    @NotNull
    public abstract Flow<List<MessageEntity>> getUnreadMessagesFlowInternal(@NotNull String currentTimestamp);

    @Query("SELECT * FROM richpush WHERE unread = 1 AND (expiration_timestamp IS NULL OR datetime(expiration_timestamp) >= datetime(:currentTimestamp)) AND deleted = 0")
    @Transaction
    @Nullable
    public abstract Object getUnreadMessagesInternal(@NotNull String str, @NotNull Continuation<? super List<MessageEntity>> continuation);

    @Insert(onConflict = 1)
    @Nullable
    public abstract Object insertInternal(@NotNull MessageEntity messageEntity, @NotNull Continuation<? super Unit> continuation);

    @Insert(onConflict = 1)
    @Nullable
    public abstract Object insertMessagesInternal(@NotNull List<MessageEntity> list, @NotNull Continuation<? super Unit> continuation);

    @Query("UPDATE richpush SET deleted = 1")
    @Transaction
    @Nullable
    public abstract Object markAllMessagesDeletedInternal(@NotNull Continuation<? super Unit> continuation);

    @Query("UPDATE richpush SET deleted = 1 WHERE message_id IN (:messageIds)")
    @Transaction
    @Nullable
    public abstract Object markMessagesDeletedInternal(@NotNull Set<String> set, @NotNull Continuation<? super Unit> continuation);

    @Query("UPDATE richpush SET unread = 0 WHERE message_id IN (:messageIds)")
    @Transaction
    @Nullable
    public abstract Object markMessagesReadInternal(@NotNull Set<String> set, @NotNull Continuation<? super Unit> continuation);

    @Query("UPDATE richpush SET unread_orig = 0 WHERE message_id IN (:messageIds)")
    @Transaction
    @Nullable
    public abstract Object markMessagesReadOriginInternal(@NotNull Set<String> set, @NotNull Continuation<? super Unit> continuation);

    @Query("UPDATE richpush SET unread = 1 WHERE message_id IN (:messageIds)")
    @Transaction
    @Nullable
    public abstract Object markMessagesUnreadInternal(@NotNull Set<String> set, @NotNull Continuation<? super Unit> continuation);

    @Query("SELECT EXISTS(SELECT 1 FROM richpush WHERE message_id = :id)")
    @Nullable
    public abstract Object messageExistsInternal(@NotNull String str, @NotNull Continuation<? super Boolean> continuation);

    public MessageDao() {
        Clock DEFAULT_CLOCK = Clock.DEFAULT_CLOCK;
        Intrinsics.checkNotNullExpressionValue(DEFAULT_CLOCK, "DEFAULT_CLOCK");
        this.queryClock = DEFAULT_CLOCK;
    }

    @NotNull
    /* JADX INFO: renamed from: getQueryClock$urbanairship_message_center_release, reason: from getter */
    public final Clock getQueryClock() {
        return this.queryClock;
    }

    public final void setQueryClock$urbanairship_message_center_release(@NotNull Clock clock) {
        Intrinsics.checkNotNullParameter(clock, "<set-?>");
        this.queryClock = clock;
    }

    @NotNull
    public final String getCurrentTimestamp$urbanairship_message_center_release() {
        String strCreateIso8601TimeStamp = DateUtils.createIso8601TimeStamp(this.queryClock.currentTimeMillis());
        Intrinsics.checkNotNullExpressionValue(strCreateIso8601TimeStamp, "createIso8601TimeStamp(...)");
        return strCreateIso8601TimeStamp;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @VisibleForTesting
    @Nullable
    public final Object insert(@NotNull MessageEntity messageEntity, @NotNull Continuation<? super Unit> continuation) {
        C07711 c07711;
        if (continuation instanceof C07711) {
            c07711 = (C07711) continuation;
            int i = c07711.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c07711.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c07711 = new C07711(continuation);
            }
        } else {
            c07711 = new C07711(continuation);
        }
        Object obj = c07711.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07711.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                c07711.label = 1;
                if (insertInternal(messageEntity, c07711) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.messagecenter.MessageDao.insert.2
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to insert message!";
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object insertMessages(@NotNull List<MessageEntity> list, @NotNull Continuation<? super Unit> continuation) {
        C07731 c07731;
        if (continuation instanceof C07731) {
            c07731 = (C07731) continuation;
            int i = c07731.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c07731.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c07731 = new C07731(continuation);
            }
        } else {
            c07731 = new C07731(continuation);
        }
        Object obj = c07731.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07731.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                c07731.label = 1;
                if (insertMessagesInternal(list, c07731) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.messagecenter.MessageDao.insertMessages.2
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to insert messages!";
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getMessage(@NotNull String str, @NotNull Continuation<? super MessageEntity> continuation) {
        C07511 c07511;
        if (continuation instanceof C07511) {
            c07511 = (C07511) continuation;
            int i = c07511.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c07511.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c07511 = new C07511(continuation);
            }
        } else {
            c07511 = new C07511(continuation);
        }
        Object messageInternal = c07511.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07511.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(messageInternal);
                c07511.label = 1;
                messageInternal = getMessageInternal(str, c07511);
                if (messageInternal == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(messageInternal);
            }
            return (MessageEntity) messageInternal;
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.messagecenter.MessageDao.getMessage.2
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to get message!";
                }
            });
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getMessageByUrl(@NotNull String str, @NotNull Continuation<? super MessageEntity> continuation) {
        C07531 c07531;
        if (continuation instanceof C07531) {
            c07531 = (C07531) continuation;
            int i = c07531.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c07531.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c07531 = new C07531(continuation);
            }
        } else {
            c07531 = new C07531(continuation);
        }
        Object messageByUrlInternal = c07531.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07531.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(messageByUrlInternal);
                c07531.label = 1;
                messageByUrlInternal = getMessageByUrlInternal(str, c07531);
                if (messageByUrlInternal == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(messageByUrlInternal);
            }
            return (MessageEntity) messageByUrlInternal;
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.messagecenter.MessageDao.getMessageByUrl.2
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to get message by url!";
                }
            });
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getMessages(@NotNull Continuation<? super List<MessageEntity>> continuation) {
        C07591 c07591;
        if (continuation instanceof C07591) {
            c07591 = (C07591) continuation;
            int i = c07591.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c07591.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c07591 = new C07591(continuation);
            }
        } else {
            c07591 = new C07591(continuation);
        }
        Object messagesInternal = c07591.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07591.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(messagesInternal);
                String currentTimestamp$urbanairship_message_center_release = getCurrentTimestamp$urbanairship_message_center_release();
                c07591.label = 1;
                messagesInternal = getMessagesInternal(currentTimestamp$urbanairship_message_center_release, c07591);
                if (messagesInternal == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(messagesInternal);
            }
            return (List) messagesInternal;
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.messagecenter.MessageDao.getMessages.2
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to get messages!";
                }
            });
            return CollectionsKt.emptyList();
        }
    }

    @NotNull
    public final Flow<List<MessageEntity>> getMessagesFlow() {
        try {
            return getMessagesFlowInternal(getCurrentTimestamp$urbanairship_message_center_release());
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.messagecenter.MessageDao.getMessagesFlow.1
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to get messages flow!";
                }
            });
            return FlowKt.emptyFlow();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getMessageCount(@NotNull Continuation<? super Integer> continuation) {
        C07551 c07551;
        int iIntValue;
        if (continuation instanceof C07551) {
            c07551 = (C07551) continuation;
            int i = c07551.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c07551.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c07551 = new C07551(continuation);
            }
        } else {
            c07551 = new C07551(continuation);
        }
        Object messageCountInternal = c07551.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07551.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(messageCountInternal);
                String currentTimestamp$urbanairship_message_center_release = getCurrentTimestamp$urbanairship_message_center_release();
                c07551.label = 1;
                messageCountInternal = getMessageCountInternal(currentTimestamp$urbanairship_message_center_release, c07551);
                if (messageCountInternal == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(messageCountInternal);
            }
            iIntValue = ((Number) messageCountInternal).intValue();
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.messagecenter.MessageDao.getMessageCount.2
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to get message count!";
                }
            });
            iIntValue = 0;
        }
        return Boxing.boxInt(iIntValue);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getReadMessages(@NotNull Continuation<? super List<MessageEntity>> continuation) {
        C07641 c07641;
        if (continuation instanceof C07641) {
            c07641 = (C07641) continuation;
            int i = c07641.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c07641.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c07641 = new C07641(continuation);
            }
        } else {
            c07641 = new C07641(continuation);
        }
        Object readMessagesInternal = c07641.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07641.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(readMessagesInternal);
                String currentTimestamp$urbanairship_message_center_release = getCurrentTimestamp$urbanairship_message_center_release();
                c07641.label = 1;
                readMessagesInternal = getReadMessagesInternal(currentTimestamp$urbanairship_message_center_release, c07641);
                if (readMessagesInternal == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(readMessagesInternal);
            }
            return (List) readMessagesInternal;
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.messagecenter.MessageDao.getReadMessages.2
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to get read messages!";
                }
            });
            return CollectionsKt.emptyList();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getReadMessageCount(@NotNull Continuation<? super Integer> continuation) {
        C07621 c07621;
        int iIntValue;
        if (continuation instanceof C07621) {
            c07621 = (C07621) continuation;
            int i = c07621.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c07621.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c07621 = new C07621(continuation);
            }
        } else {
            c07621 = new C07621(continuation);
        }
        Object readMessageCountInternal = c07621.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07621.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(readMessageCountInternal);
                String currentTimestamp$urbanairship_message_center_release = getCurrentTimestamp$urbanairship_message_center_release();
                c07621.label = 1;
                readMessageCountInternal = getReadMessageCountInternal(currentTimestamp$urbanairship_message_center_release, c07621);
                if (readMessageCountInternal == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(readMessageCountInternal);
            }
            iIntValue = ((Number) readMessageCountInternal).intValue();
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.messagecenter.MessageDao.getReadMessageCount.2
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to get read message count!";
                }
            });
            iIntValue = 0;
        }
        return Boxing.boxInt(iIntValue);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getUnreadMessages(@NotNull Continuation<? super List<MessageEntity>> continuation) {
        C07681 c07681;
        if (continuation instanceof C07681) {
            c07681 = (C07681) continuation;
            int i = c07681.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c07681.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c07681 = new C07681(continuation);
            }
        } else {
            c07681 = new C07681(continuation);
        }
        Object unreadMessagesInternal = c07681.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07681.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(unreadMessagesInternal);
                String currentTimestamp$urbanairship_message_center_release = getCurrentTimestamp$urbanairship_message_center_release();
                c07681.label = 1;
                unreadMessagesInternal = getUnreadMessagesInternal(currentTimestamp$urbanairship_message_center_release, c07681);
                if (unreadMessagesInternal == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(unreadMessagesInternal);
            }
            return (List) unreadMessagesInternal;
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.messagecenter.MessageDao.getUnreadMessages.2
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to get unread messages!";
                }
            });
            return CollectionsKt.emptyList();
        }
    }

    @NotNull
    public final Flow<List<MessageEntity>> getUnreadMessagesFlow() {
        try {
            return getUnreadMessagesFlowInternal(getCurrentTimestamp$urbanairship_message_center_release());
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.messagecenter.MessageDao.getUnreadMessagesFlow.1
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to get unread messages flow!";
                }
            });
            return FlowKt.emptyFlow();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getUnreadMessageCount(@NotNull Continuation<? super Integer> continuation) {
        C07661 c07661;
        int iIntValue;
        if (continuation instanceof C07661) {
            c07661 = (C07661) continuation;
            int i = c07661.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c07661.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c07661 = new C07661(continuation);
            }
        } else {
            c07661 = new C07661(continuation);
        }
        Object unreadMessageCountInternal = c07661.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07661.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(unreadMessageCountInternal);
                String currentTimestamp$urbanairship_message_center_release = getCurrentTimestamp$urbanairship_message_center_release();
                c07661.label = 1;
                unreadMessageCountInternal = getUnreadMessageCountInternal(currentTimestamp$urbanairship_message_center_release, c07661);
                if (unreadMessageCountInternal == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(unreadMessageCountInternal);
            }
            iIntValue = ((Number) unreadMessageCountInternal).intValue();
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.messagecenter.MessageDao.getUnreadMessageCount.2
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to get unread message count!";
                }
            });
            iIntValue = 0;
        }
        return Boxing.boxInt(iIntValue);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getMessageIds(@NotNull Continuation<? super List<String>> continuation) {
        C07571 c07571;
        if (continuation instanceof C07571) {
            c07571 = (C07571) continuation;
            int i = c07571.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c07571.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c07571 = new C07571(continuation);
            }
        } else {
            c07571 = new C07571(continuation);
        }
        Object messageIdsInternal = c07571.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07571.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(messageIdsInternal);
                String currentTimestamp$urbanairship_message_center_release = getCurrentTimestamp$urbanairship_message_center_release();
                c07571.label = 1;
                messageIdsInternal = getMessageIdsInternal(currentTimestamp$urbanairship_message_center_release, c07571);
                if (messageIdsInternal == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(messageIdsInternal);
            }
            return (List) messageIdsInternal;
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.messagecenter.MessageDao.getMessageIds.2
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to get message IDs!";
                }
            });
            return CollectionsKt.emptyList();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getLocallyReadMessages(@NotNull Continuation<? super List<MessageEntity>> continuation) {
        C07491 c07491;
        if (continuation instanceof C07491) {
            c07491 = (C07491) continuation;
            int i = c07491.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c07491.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c07491 = new C07491(continuation);
            }
        } else {
            c07491 = new C07491(continuation);
        }
        Object locallyReadMessagesInternal = c07491.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07491.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(locallyReadMessagesInternal);
                c07491.label = 1;
                locallyReadMessagesInternal = getLocallyReadMessagesInternal(c07491);
                if (locallyReadMessagesInternal == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(locallyReadMessagesInternal);
            }
            return (List) locallyReadMessagesInternal;
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.messagecenter.MessageDao.getLocallyReadMessages.2
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to get locally read messages!";
                }
            });
            return CollectionsKt.emptyList();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getLocallyDeletedMessages(@NotNull Continuation<? super List<MessageEntity>> continuation) {
        C07471 c07471;
        if (continuation instanceof C07471) {
            c07471 = (C07471) continuation;
            int i = c07471.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c07471.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c07471 = new C07471(continuation);
            }
        } else {
            c07471 = new C07471(continuation);
        }
        Object locallyDeletedMessagesInternal = c07471.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07471.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(locallyDeletedMessagesInternal);
                c07471.label = 1;
                locallyDeletedMessagesInternal = getLocallyDeletedMessagesInternal(c07471);
                if (locallyDeletedMessagesInternal == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(locallyDeletedMessagesInternal);
            }
            return (List) locallyDeletedMessagesInternal;
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.messagecenter.MessageDao.getLocallyDeletedMessages.2
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to get locally deleted messages!";
                }
            });
            return CollectionsKt.emptyList();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object markMessagesRead(@NotNull Set<String> set, @NotNull Continuation<? super Unit> continuation) {
        C07791 c07791;
        if (continuation instanceof C07791) {
            c07791 = (C07791) continuation;
            int i = c07791.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c07791.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c07791 = new C07791(continuation);
            }
        } else {
            c07791 = new C07791(continuation);
        }
        Object obj = c07791.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07791.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                SuspendingBatchedQueryHelper suspendingBatchedQueryHelper = SuspendingBatchedQueryHelper.INSTANCE;
                C07802 c07802 = new C07802(set, null);
                c07791.label = 1;
                if (suspendingBatchedQueryHelper.runBatched(set, c07802, c07791) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.messagecenter.MessageDao.markMessagesRead.3
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to mark messages as read!";
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.MessageDao$markMessagesRead$2, reason: invalid class name and case insensitive filesystem */
    static final class C07802 extends SuspendLambda implements Function2 {
        final /* synthetic */ Set $messageIds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07802(Set set, Continuation continuation) {
            super(2, continuation);
            this.$messageIds = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MessageDao.this.new C07802(this.$messageIds, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Set set, Continuation continuation) {
            return ((C07802) create(set, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MessageDao messageDao = MessageDao.this;
                Set<String> set = this.$messageIds;
                this.label = 1;
                if (messageDao.markMessagesReadInternal(set, this) == coroutine_suspended) {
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
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object markMessagesUnread(@NotNull Set<String> set, @NotNull Continuation<? super Unit> continuation) {
        C07851 c07851;
        if (continuation instanceof C07851) {
            c07851 = (C07851) continuation;
            int i = c07851.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c07851.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c07851 = new C07851(continuation);
            }
        } else {
            c07851 = new C07851(continuation);
        }
        Object obj = c07851.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07851.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                SuspendingBatchedQueryHelper suspendingBatchedQueryHelper = SuspendingBatchedQueryHelper.INSTANCE;
                C07862 c07862 = new C07862(set, null);
                c07851.label = 1;
                if (suspendingBatchedQueryHelper.runBatched(set, c07862, c07851) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.messagecenter.MessageDao.markMessagesUnread.3
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to mark messages as unread!";
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.MessageDao$markMessagesUnread$2, reason: invalid class name and case insensitive filesystem */
    static final class C07862 extends SuspendLambda implements Function2 {
        final /* synthetic */ Set $messageIds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07862(Set set, Continuation continuation) {
            super(2, continuation);
            this.$messageIds = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MessageDao.this.new C07862(this.$messageIds, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Set set, Continuation continuation) {
            return ((C07862) create(set, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MessageDao messageDao = MessageDao.this;
                Set<String> set = this.$messageIds;
                this.label = 1;
                if (messageDao.markMessagesUnreadInternal(set, this) == coroutine_suspended) {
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
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object markMessagesDeleted(@NotNull Set<String> set, @NotNull Continuation<? super Unit> continuation) {
        C07771 c07771;
        if (continuation instanceof C07771) {
            c07771 = (C07771) continuation;
            int i = c07771.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c07771.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c07771 = new C07771(continuation);
            }
        } else {
            c07771 = new C07771(continuation);
        }
        Object obj = c07771.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07771.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                SuspendingBatchedQueryHelper suspendingBatchedQueryHelper = SuspendingBatchedQueryHelper.INSTANCE;
                C07782 c07782 = new C07782(set, null);
                c07771.label = 1;
                if (suspendingBatchedQueryHelper.runBatched(set, c07782, c07771) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.messagecenter.MessageDao.markMessagesDeleted.3
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to mark messages as deleted!";
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.MessageDao$markMessagesDeleted$2, reason: invalid class name and case insensitive filesystem */
    static final class C07782 extends SuspendLambda implements Function2 {
        final /* synthetic */ Set $messageIds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07782(Set set, Continuation continuation) {
            super(2, continuation);
            this.$messageIds = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MessageDao.this.new C07782(this.$messageIds, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Set set, Continuation continuation) {
            return ((C07782) create(set, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MessageDao messageDao = MessageDao.this;
                Set<String> set = this.$messageIds;
                this.label = 1;
                if (messageDao.markMessagesDeletedInternal(set, this) == coroutine_suspended) {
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
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object markAllMessagesDeleted(@NotNull Continuation<? super Unit> continuation) {
        C07751 c07751;
        if (continuation instanceof C07751) {
            c07751 = (C07751) continuation;
            int i = c07751.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c07751.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c07751 = new C07751(continuation);
            }
        } else {
            c07751 = new C07751(continuation);
        }
        Object obj = c07751.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07751.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                c07751.label = 1;
                if (markAllMessagesDeletedInternal(c07751) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.messagecenter.MessageDao.markAllMessagesDeleted.2
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to mark messages as deleted!";
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object markMessagesReadOrigin(@NotNull Set<String> set, @NotNull Continuation<? super Unit> continuation) {
        C07821 c07821;
        if (continuation instanceof C07821) {
            c07821 = (C07821) continuation;
            int i = c07821.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c07821.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c07821 = new C07821(continuation);
            }
        } else {
            c07821 = new C07821(continuation);
        }
        Object obj = c07821.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07821.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                SuspendingBatchedQueryHelper suspendingBatchedQueryHelper = SuspendingBatchedQueryHelper.INSTANCE;
                C07832 c07832 = new C07832(set, null);
                c07821.label = 1;
                if (suspendingBatchedQueryHelper.runBatched(set, c07832, c07821) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.messagecenter.MessageDao.markMessagesReadOrigin.3
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to mark messages as read (origin)!";
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.MessageDao$markMessagesReadOrigin$2, reason: invalid class name and case insensitive filesystem */
    static final class C07832 extends SuspendLambda implements Function2 {
        final /* synthetic */ Set $messageIds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07832(Set set, Continuation continuation) {
            super(2, continuation);
            this.$messageIds = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MessageDao.this.new C07832(this.$messageIds, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Set set, Continuation continuation) {
            return ((C07832) create(set, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MessageDao messageDao = MessageDao.this;
                Set<String> set = this.$messageIds;
                this.label = 1;
                if (messageDao.markMessagesReadOriginInternal(set, this) == coroutine_suspended) {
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
    }

    public final void deleteMessages(@NotNull Set<String> messageIds) {
        Intrinsics.checkNotNullParameter(messageIds, "messageIds");
        try {
            deleteMessagesInternal(messageIds);
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.messagecenter.MessageDao.deleteMessages.1
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to delete messages!";
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object deleteAllMessages(@NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                anonymousClass1.label = 1;
                if (deleteAllMessagesInternal(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.messagecenter.MessageDao.deleteAllMessages.2
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to delete all messages!";
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object messageExists(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        C07881 c07881;
        boolean zBooleanValue;
        if (continuation instanceof C07881) {
            c07881 = (C07881) continuation;
            int i = c07881.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c07881.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c07881 = new C07881(continuation);
            }
        } else {
            c07881 = new C07881(continuation);
        }
        Object objMessageExistsInternal = c07881.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07881.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objMessageExistsInternal);
                c07881.label = 1;
                objMessageExistsInternal = messageExistsInternal(str, c07881);
                if (objMessageExistsInternal == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objMessageExistsInternal);
            }
            zBooleanValue = ((Boolean) objMessageExistsInternal).booleanValue();
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.messagecenter.MessageDao.messageExists.2
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to check if message exists!";
                }
            });
            zBooleanValue = false;
        }
        return Boxing.boxBoolean(zBooleanValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void deleteMessagesInternal$lambda$0(MessageDao this$0, List ids) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(ids, "ids");
        this$0.deleteMessagesBatchInternal(ids);
    }

    @Transaction
    public void deleteMessagesInternal(@NotNull Set<String> messageIds) {
        Intrinsics.checkNotNullParameter(messageIds, "messageIds");
        BatchedQueryHelper.runBatched(CollectionsKt.toList(messageIds), new Consumer() { // from class: com.urbanairship.messagecenter.MessageDao$$ExternalSyntheticLambda0
            public final void accept(Object obj) {
                MessageDao.deleteMessagesInternal$lambda$0(this.f$0, (List) obj);
            }
        });
    }

    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
