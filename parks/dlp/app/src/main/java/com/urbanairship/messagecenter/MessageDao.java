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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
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
    static final class C05481 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05481(Continuation continuation) {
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
    static final class C05501 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05501(Continuation continuation) {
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
    static final class C05521 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05521(Continuation continuation) {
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
    static final class C05541 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05541(Continuation continuation) {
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
    static final class C05561 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05561(Continuation continuation) {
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
    static final class C05581 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05581(Continuation continuation) {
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
    static final class C05601 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05601(Continuation continuation) {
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
    static final class C05631 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05631(Continuation continuation) {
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
    static final class C05651 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05651(Continuation continuation) {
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
    static final class C05671 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05671(Continuation continuation) {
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
    static final class C05691 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05691(Continuation continuation) {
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
    static final class C05721 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05721(Continuation continuation) {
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
    static final class C05741 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05741(Continuation continuation) {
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
    static final class C05761 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05761(Continuation continuation) {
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
    static final class C05781 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05781(Continuation continuation) {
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
    static final class C05801 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05801(Continuation continuation) {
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
    static final class C05831 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05831(Continuation continuation) {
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
    static final class C05861 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05861(Continuation continuation) {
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
    static final class C05891 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05891(Continuation continuation) {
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
        C05721 c05721;
        if (continuation instanceof C05721) {
            c05721 = (C05721) continuation;
            int i = c05721.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05721.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05721 = new C05721(continuation);
            }
        } else {
            c05721 = new C05721(continuation);
        }
        Object obj = c05721.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05721.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                c05721.label = 1;
                if (insertInternal(messageEntity, c05721) == coroutine_suspended) {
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
        C05741 c05741;
        if (continuation instanceof C05741) {
            c05741 = (C05741) continuation;
            int i = c05741.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05741.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05741 = new C05741(continuation);
            }
        } else {
            c05741 = new C05741(continuation);
        }
        Object obj = c05741.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05741.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                c05741.label = 1;
                if (insertMessagesInternal(list, c05741) == coroutine_suspended) {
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
        C05521 c05521;
        if (continuation instanceof C05521) {
            c05521 = (C05521) continuation;
            int i = c05521.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05521.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05521 = new C05521(continuation);
            }
        } else {
            c05521 = new C05521(continuation);
        }
        Object messageInternal = c05521.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05521.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(messageInternal);
                c05521.label = 1;
                messageInternal = getMessageInternal(str, c05521);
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
        C05541 c05541;
        if (continuation instanceof C05541) {
            c05541 = (C05541) continuation;
            int i = c05541.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05541.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05541 = new C05541(continuation);
            }
        } else {
            c05541 = new C05541(continuation);
        }
        Object messageByUrlInternal = c05541.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05541.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(messageByUrlInternal);
                c05541.label = 1;
                messageByUrlInternal = getMessageByUrlInternal(str, c05541);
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
        C05601 c05601;
        if (continuation instanceof C05601) {
            c05601 = (C05601) continuation;
            int i = c05601.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05601.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05601 = new C05601(continuation);
            }
        } else {
            c05601 = new C05601(continuation);
        }
        Object messagesInternal = c05601.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05601.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(messagesInternal);
                String currentTimestamp$urbanairship_message_center_release = getCurrentTimestamp$urbanairship_message_center_release();
                c05601.label = 1;
                messagesInternal = getMessagesInternal(currentTimestamp$urbanairship_message_center_release, c05601);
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
        C05561 c05561;
        int iIntValue;
        if (continuation instanceof C05561) {
            c05561 = (C05561) continuation;
            int i = c05561.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05561.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05561 = new C05561(continuation);
            }
        } else {
            c05561 = new C05561(continuation);
        }
        Object messageCountInternal = c05561.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05561.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(messageCountInternal);
                String currentTimestamp$urbanairship_message_center_release = getCurrentTimestamp$urbanairship_message_center_release();
                c05561.label = 1;
                messageCountInternal = getMessageCountInternal(currentTimestamp$urbanairship_message_center_release, c05561);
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
        C05651 c05651;
        if (continuation instanceof C05651) {
            c05651 = (C05651) continuation;
            int i = c05651.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05651.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05651 = new C05651(continuation);
            }
        } else {
            c05651 = new C05651(continuation);
        }
        Object readMessagesInternal = c05651.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05651.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(readMessagesInternal);
                String currentTimestamp$urbanairship_message_center_release = getCurrentTimestamp$urbanairship_message_center_release();
                c05651.label = 1;
                readMessagesInternal = getReadMessagesInternal(currentTimestamp$urbanairship_message_center_release, c05651);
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
        C05631 c05631;
        int iIntValue;
        if (continuation instanceof C05631) {
            c05631 = (C05631) continuation;
            int i = c05631.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05631.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05631 = new C05631(continuation);
            }
        } else {
            c05631 = new C05631(continuation);
        }
        Object readMessageCountInternal = c05631.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05631.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(readMessageCountInternal);
                String currentTimestamp$urbanairship_message_center_release = getCurrentTimestamp$urbanairship_message_center_release();
                c05631.label = 1;
                readMessageCountInternal = getReadMessageCountInternal(currentTimestamp$urbanairship_message_center_release, c05631);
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
        C05691 c05691;
        if (continuation instanceof C05691) {
            c05691 = (C05691) continuation;
            int i = c05691.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05691.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05691 = new C05691(continuation);
            }
        } else {
            c05691 = new C05691(continuation);
        }
        Object unreadMessagesInternal = c05691.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05691.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(unreadMessagesInternal);
                String currentTimestamp$urbanairship_message_center_release = getCurrentTimestamp$urbanairship_message_center_release();
                c05691.label = 1;
                unreadMessagesInternal = getUnreadMessagesInternal(currentTimestamp$urbanairship_message_center_release, c05691);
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
        C05671 c05671;
        int iIntValue;
        if (continuation instanceof C05671) {
            c05671 = (C05671) continuation;
            int i = c05671.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05671.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05671 = new C05671(continuation);
            }
        } else {
            c05671 = new C05671(continuation);
        }
        Object unreadMessageCountInternal = c05671.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05671.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(unreadMessageCountInternal);
                String currentTimestamp$urbanairship_message_center_release = getCurrentTimestamp$urbanairship_message_center_release();
                c05671.label = 1;
                unreadMessageCountInternal = getUnreadMessageCountInternal(currentTimestamp$urbanairship_message_center_release, c05671);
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
        C05581 c05581;
        if (continuation instanceof C05581) {
            c05581 = (C05581) continuation;
            int i = c05581.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05581.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05581 = new C05581(continuation);
            }
        } else {
            c05581 = new C05581(continuation);
        }
        Object messageIdsInternal = c05581.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05581.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(messageIdsInternal);
                String currentTimestamp$urbanairship_message_center_release = getCurrentTimestamp$urbanairship_message_center_release();
                c05581.label = 1;
                messageIdsInternal = getMessageIdsInternal(currentTimestamp$urbanairship_message_center_release, c05581);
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
        C05501 c05501;
        if (continuation instanceof C05501) {
            c05501 = (C05501) continuation;
            int i = c05501.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05501.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05501 = new C05501(continuation);
            }
        } else {
            c05501 = new C05501(continuation);
        }
        Object locallyReadMessagesInternal = c05501.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05501.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(locallyReadMessagesInternal);
                c05501.label = 1;
                locallyReadMessagesInternal = getLocallyReadMessagesInternal(c05501);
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
        C05481 c05481;
        if (continuation instanceof C05481) {
            c05481 = (C05481) continuation;
            int i = c05481.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05481.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05481 = new C05481(continuation);
            }
        } else {
            c05481 = new C05481(continuation);
        }
        Object locallyDeletedMessagesInternal = c05481.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05481.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(locallyDeletedMessagesInternal);
                c05481.label = 1;
                locallyDeletedMessagesInternal = getLocallyDeletedMessagesInternal(c05481);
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
        C05801 c05801;
        if (continuation instanceof C05801) {
            c05801 = (C05801) continuation;
            int i = c05801.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05801.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05801 = new C05801(continuation);
            }
        } else {
            c05801 = new C05801(continuation);
        }
        Object obj = c05801.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05801.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                SuspendingBatchedQueryHelper suspendingBatchedQueryHelper = SuspendingBatchedQueryHelper.INSTANCE;
                C05812 c05812 = new C05812(set, null);
                c05801.label = 1;
                if (suspendingBatchedQueryHelper.runBatched(set, c05812, c05801) == coroutine_suspended) {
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
    static final class C05812 extends SuspendLambda implements Function2 {
        final /* synthetic */ Set $messageIds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05812(Set set, Continuation continuation) {
            super(2, continuation);
            this.$messageIds = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MessageDao.this.new C05812(this.$messageIds, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Set set, Continuation continuation) {
            return ((C05812) create(set, continuation)).invokeSuspend(Unit.INSTANCE);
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
        C05861 c05861;
        if (continuation instanceof C05861) {
            c05861 = (C05861) continuation;
            int i = c05861.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05861.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05861 = new C05861(continuation);
            }
        } else {
            c05861 = new C05861(continuation);
        }
        Object obj = c05861.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05861.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                SuspendingBatchedQueryHelper suspendingBatchedQueryHelper = SuspendingBatchedQueryHelper.INSTANCE;
                C05872 c05872 = new C05872(set, null);
                c05861.label = 1;
                if (suspendingBatchedQueryHelper.runBatched(set, c05872, c05861) == coroutine_suspended) {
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
    static final class C05872 extends SuspendLambda implements Function2 {
        final /* synthetic */ Set $messageIds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05872(Set set, Continuation continuation) {
            super(2, continuation);
            this.$messageIds = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MessageDao.this.new C05872(this.$messageIds, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Set set, Continuation continuation) {
            return ((C05872) create(set, continuation)).invokeSuspend(Unit.INSTANCE);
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
        C05781 c05781;
        if (continuation instanceof C05781) {
            c05781 = (C05781) continuation;
            int i = c05781.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05781.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05781 = new C05781(continuation);
            }
        } else {
            c05781 = new C05781(continuation);
        }
        Object obj = c05781.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05781.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                SuspendingBatchedQueryHelper suspendingBatchedQueryHelper = SuspendingBatchedQueryHelper.INSTANCE;
                C05792 c05792 = new C05792(set, null);
                c05781.label = 1;
                if (suspendingBatchedQueryHelper.runBatched(set, c05792, c05781) == coroutine_suspended) {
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
    static final class C05792 extends SuspendLambda implements Function2 {
        final /* synthetic */ Set $messageIds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05792(Set set, Continuation continuation) {
            super(2, continuation);
            this.$messageIds = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MessageDao.this.new C05792(this.$messageIds, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Set set, Continuation continuation) {
            return ((C05792) create(set, continuation)).invokeSuspend(Unit.INSTANCE);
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
        C05761 c05761;
        if (continuation instanceof C05761) {
            c05761 = (C05761) continuation;
            int i = c05761.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05761.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05761 = new C05761(continuation);
            }
        } else {
            c05761 = new C05761(continuation);
        }
        Object obj = c05761.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05761.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                c05761.label = 1;
                if (markAllMessagesDeletedInternal(c05761) == coroutine_suspended) {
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
        C05831 c05831;
        if (continuation instanceof C05831) {
            c05831 = (C05831) continuation;
            int i = c05831.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05831.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05831 = new C05831(continuation);
            }
        } else {
            c05831 = new C05831(continuation);
        }
        Object obj = c05831.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05831.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                SuspendingBatchedQueryHelper suspendingBatchedQueryHelper = SuspendingBatchedQueryHelper.INSTANCE;
                C05842 c05842 = new C05842(set, null);
                c05831.label = 1;
                if (suspendingBatchedQueryHelper.runBatched(set, c05842, c05831) == coroutine_suspended) {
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
    static final class C05842 extends SuspendLambda implements Function2 {
        final /* synthetic */ Set $messageIds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05842(Set set, Continuation continuation) {
            super(2, continuation);
            this.$messageIds = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MessageDao.this.new C05842(this.$messageIds, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Set set, Continuation continuation) {
            return ((C05842) create(set, continuation)).invokeSuspend(Unit.INSTANCE);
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
        C05891 c05891;
        boolean zBooleanValue;
        if (continuation instanceof C05891) {
            c05891 = (C05891) continuation;
            int i = c05891.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05891.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05891 = new C05891(continuation);
            }
        } else {
            c05891 = new C05891(continuation);
        }
        Object objMessageExistsInternal = c05891.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05891.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objMessageExistsInternal);
                c05891.label = 1;
                objMessageExistsInternal = messageExistsInternal(str, c05891);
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
