package com.disney.wdpro.flutter.park.badging;

import com.disney.wdpro.dash.dash_secure.g;
import com.disney.wdpro.flutter.park.dao.CBNotificationsDAO;
import com.disney.wdpro.flutter.park.models.MessageStateDTO;
import com.disney.wdpro.flutter.park.models.NotificationDTO;
import com.disney.wdpro.flutter.park.models.NotificationItemDTO;
import com.disney.wdpro.flutter.park.models.NotificationListingDTO;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import q70.a;
import q70.h;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002BU\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ\u0017\u0010!\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u0019H\u0016¢\u0006\u0004\b!\u0010\u001dJ\u000f\u0010\"\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\"\u0010\u0016J\u000f\u0010#\u001a\u00020\u0014H\u0016¢\u0006\u0004\b#\u0010\u0016J\u000f\u0010$\u001a\u00020\u0014H\u0016¢\u0006\u0004\b$\u0010\u0016J\u000f\u0010%\u001a\u00020\u0014H\u0016¢\u0006\u0004\b%\u0010\u0016J\u000f\u0010&\u001a\u00020\u0014H\u0016¢\u0006\u0004\b&\u0010\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010'R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010'R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010)R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00062"}, d2 = {"Lcom/disney/wdpro/flutter/park/badging/NotificationCenterBadgeManagerImpl;", "Lcom/disney/wdpro/flutter/park/badging/NotificationCenterBadgeManager;", "Lcom/disney/wdpro/dash/dash_secure/g;", "Lhp/h;", "Lcom/disney/wdpro/flutter/park/models/NotificationListingDTO;", "userNotificationsDao", "Lcom/disney/wdpro/flutter/park/dao/CBNotificationsDAO;", "notificationsDao", "Lcom/disney/wdpro/flutter/park/models/NotificationDTO;", "privateNotificationsDao", "Lcom/disney/wdpro/flutter/park/models/MessageStateDTO;", "messageStateDao", "Lq70/h;", "badgeCounterRepository", "Lcom/disney/wdpro/dash/dash_secure/h;", "dashSecureManager", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "<init>", "(Lhp/h;Lcom/disney/wdpro/flutter/park/dao/CBNotificationsDAO;Lhp/h;Lhp/h;Lq70/h;Lcom/disney/wdpro/dash/dash_secure/h;Lkotlinx/coroutines/l0;)V", "", "internalReloadNotificationIdsCache", "()V", "internalClearNotificationIdsCache", "internalUpdateBadgeDisplay", "", "messageId", "", "hasDashDocument", "(Ljava/lang/String;)Z", "hasDashSecureDocument", "isMessageRead", "notificationId", "notificationIdsCacheContains", "updateBadgeDisplay", "reloadUserNotificationIdsCache", "onDatabaseAvailable", "onDatabaseRemoved", "onFailedDatabaseInitialization", "Lhp/h;", "Lcom/disney/wdpro/flutter/park/dao/CBNotificationsDAO;", "Lq70/h;", "Lkotlinx/coroutines/l0;", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lkotlinx/coroutines/p0;", "", "Lcom/disney/wdpro/flutter/park/models/NotificationItemDTO;", "userNotificationIdsCache", "Ljava/util/List;", "flutter-park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationCenterBadgeManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationCenterBadgeManagerImpl.kt\ncom/disney/wdpro/flutter/park/badging/NotificationCenterBadgeManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,140:1\n1761#2,3:141\n1563#2:144\n1634#2,3:145\n1869#2,2:148\n*S KotlinDebug\n*F\n+ 1 NotificationCenterBadgeManagerImpl.kt\ncom/disney/wdpro/flutter/park/badging/NotificationCenterBadgeManagerImpl\n*L\n45#1:141,3\n80#1:144\n80#1:145,3\n94#1:148,2\n*E\n"})
public final class NotificationCenterBadgeManagerImpl implements NotificationCenterBadgeManager, g {
    private final h badgeCounterRepository;
    private final l0 coroutineDispatcher;
    private final p0 coroutineScope;
    private final hp.h<MessageStateDTO> messageStateDao;
    private final CBNotificationsDAO notificationsDao;
    private final hp.h<NotificationDTO> privateNotificationsDao;
    private List<NotificationItemDTO> userNotificationIdsCache;
    private final hp.h<NotificationListingDTO> userNotificationsDao;

    /* JADX INFO: renamed from: com.disney.wdpro.flutter.park.badging.NotificationCenterBadgeManagerImpl$onDatabaseAvailable$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.flutter.park.badging.NotificationCenterBadgeManagerImpl$onDatabaseAvailable$1", f = "NotificationCenterBadgeManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NotificationCenterBadgeManagerImpl.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            NotificationCenterBadgeManagerImpl.this.internalReloadNotificationIdsCache();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.flutter.park.badging.NotificationCenterBadgeManagerImpl$onDatabaseRemoved$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.flutter.park.badging.NotificationCenterBadgeManagerImpl$onDatabaseRemoved$1", f = "NotificationCenterBadgeManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02981 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C02981(Continuation<? super C02981> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NotificationCenterBadgeManagerImpl.this.new C02981(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            NotificationCenterBadgeManagerImpl.this.internalClearNotificationIdsCache();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.flutter.park.badging.NotificationCenterBadgeManagerImpl$onFailedDatabaseInitialization$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.flutter.park.badging.NotificationCenterBadgeManagerImpl$onFailedDatabaseInitialization$1", f = "NotificationCenterBadgeManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02991 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C02991(Continuation<? super C02991> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NotificationCenterBadgeManagerImpl.this.new C02991(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            NotificationCenterBadgeManagerImpl.this.internalClearNotificationIdsCache();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.flutter.park.badging.NotificationCenterBadgeManagerImpl$reloadUserNotificationIdsCache$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.flutter.park.badging.NotificationCenterBadgeManagerImpl$reloadUserNotificationIdsCache$1", f = "NotificationCenterBadgeManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C03001 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C03001(Continuation<? super C03001> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NotificationCenterBadgeManagerImpl.this.new C03001(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            NotificationCenterBadgeManagerImpl.this.internalReloadNotificationIdsCache();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.flutter.park.badging.NotificationCenterBadgeManagerImpl$updateBadgeDisplay$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.flutter.park.badging.NotificationCenterBadgeManagerImpl$updateBadgeDisplay$1", f = "NotificationCenterBadgeManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C03011 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C03011(Continuation<? super C03011> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NotificationCenterBadgeManagerImpl.this.new C03011(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            NotificationCenterBadgeManagerImpl.this.internalUpdateBadgeDisplay();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public NotificationCenterBadgeManagerImpl(hp.h<NotificationListingDTO> hVar, CBNotificationsDAO cBNotificationsDAO, hp.h<NotificationDTO> hVar2, hp.h<MessageStateDTO> hVar3, h hVar4, com.disney.wdpro.dash.dash_secure.h hVar5, @Named("ioDispatcher") l0 l0Var) {
        Intrinsics.checkNotNullParameter(hVar, "userNotificationsDao");
        Intrinsics.checkNotNullParameter(cBNotificationsDAO, "notificationsDao");
        Intrinsics.checkNotNullParameter(hVar2, "privateNotificationsDao");
        Intrinsics.checkNotNullParameter(hVar3, "messageStateDao");
        Intrinsics.checkNotNullParameter(hVar4, "badgeCounterRepository");
        Intrinsics.checkNotNullParameter(hVar5, "dashSecureManager");
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        this.userNotificationsDao = hVar;
        this.notificationsDao = cBNotificationsDAO;
        this.privateNotificationsDao = hVar2;
        this.messageStateDao = hVar3;
        this.badgeCounterRepository = hVar4;
        this.coroutineDispatcher = l0Var;
        this.coroutineScope = q0.a(l0Var);
        this.userNotificationIdsCache = CollectionsKt.emptyList();
        hVar5.a(this);
    }

    private final boolean hasDashDocument(String messageId) {
        dp.g<NotificationDTO> notification = this.notificationsDao.getNotification(messageId);
        return (notification != null ? (NotificationDTO) CollectionsKt.firstOrNull(notification) : null) != null;
    }

    private final boolean hasDashSecureDocument(String messageId) {
        dp.g<NotificationDTO> gVarD = this.privateNotificationsDao.d(messageId);
        return (gVarD != null ? (NotificationDTO) CollectionsKt.firstOrNull(gVarD) : null) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void internalClearNotificationIdsCache() {
        this.userNotificationIdsCache = CollectionsKt.emptyList();
        internalUpdateBadgeDisplay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void internalReloadNotificationIdsCache() {
        List<NotificationItemDTO> listEmptyList;
        NotificationListingDTO notificationListingDTO;
        List<NotificationItemDTO> list;
        dp.g<NotificationListingDTO> gVarC = this.userNotificationsDao.c();
        if (gVarC == null || (notificationListingDTO = (NotificationListingDTO) CollectionsKt.firstOrNull(gVarC)) == null || (list = notificationListingDTO.getList()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            List<NotificationItemDTO> list2 = list;
            listEmptyList = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                listEmptyList.add(new NotificationItemDTO(((NotificationItemDTO) it.next()).getId()));
            }
        }
        this.userNotificationIdsCache = listEmptyList;
        internalUpdateBadgeDisplay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void internalUpdateBadgeDisplay() {
        Iterator<T> it = this.userNotificationIdsCache.iterator();
        int i = 0;
        while (it.hasNext()) {
            String id = ((NotificationItemDTO) it.next()).getId();
            if (id != null && (hasDashDocument(id) || hasDashSecureDocument(id))) {
                if (!isMessageRead(id)) {
                    i++;
                }
            }
        }
        this.badgeCounterRepository.c(new a("BADGE_IN_NOTIFICATION_CENTER", i, (String) null, 4, (DefaultConstructorMarker) null));
    }

    private final boolean isMessageRead(String messageId) {
        dp.g<MessageStateDTO> gVarD = this.messageStateDao.d(messageId);
        MessageStateDTO messageStateDTO = gVarD != null ? (MessageStateDTO) CollectionsKt.firstOrNull(gVarD) : null;
        return messageStateDTO != null && messageStateDTO.getStatus().isRead();
    }

    @Override // com.disney.wdpro.flutter.park.badging.NotificationCenterBadgeManager
    public boolean notificationIdsCacheContains(String notificationId) {
        Intrinsics.checkNotNullParameter(notificationId, "notificationId");
        List<NotificationItemDTO> list = this.userNotificationIdsCache;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((NotificationItemDTO) it.next()).getId(), notificationId)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.disney.wdpro.dash.dash_secure.g
    public void onDatabaseAvailable() {
        i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @Override // com.disney.wdpro.dash.dash_secure.g
    public void onDatabaseRemoved() {
        i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new C02981(null), 3, (Object) null);
    }

    @Override // com.disney.wdpro.dash.dash_secure.g
    public void onFailedDatabaseInitialization() {
        i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new C02991(null), 3, (Object) null);
    }

    @Override // com.disney.wdpro.flutter.park.badging.NotificationCenterBadgeManager
    public void reloadUserNotificationIdsCache() {
        i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new C03001(null), 3, (Object) null);
    }

    @Override // com.disney.wdpro.flutter.park.badging.NotificationCenterBadgeManager
    public void updateBadgeDisplay() {
        i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new C03011(null), 3, (Object) null);
    }
}
