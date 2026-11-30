package com.disney.wdpro.flutter.park.badging;

import com.disney.wdpro.dash.couchbase.n;
import com.disney.wdpro.dash.util.d;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \"2\u00020\u0001:\u0001\"B/\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u001d\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001dR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/disney/wdpro/flutter/park/badging/NotificationCenterDocumentsChangeListener;", "Lcom/disney/wdpro/dash/couchbase/n;", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/flutter/park/badging/NotificationCenterBadgeManager;", "notificationCenterBadgeManager", "Lcom/disney/wdpro/dash/util/d;", "cbAuthStorage", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "<init>", "(Ljavax/inject/Provider;Ljavax/inject/Provider;Lkotlinx/coroutines/l0;)V", "", "fullDocId", "", "isNotificationStateDocIdInUserNotificationIdsCache", "(Ljava/lang/String;)Z", "isPublicNotificationContentDocIdInUserNotificationIdsCache", "isPrivateNotificationContentDocIdInUserNotificationIdsCache", "docId", "isNotificationsListingDoc", "isNotificationStateDoc", "(Ljava/lang/String;)Ljava/lang/String;", "isPublicNotificationContentDoc", "isPrivateNotificationContentDoc", "", "documentIds", "", "collectionChanged", "(Ljava/util/List;)V", "Ljavax/inject/Provider;", "Lkotlinx/coroutines/l0;", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lkotlinx/coroutines/p0;", "Companion", "flutter-park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NotificationCenterDocumentsChangeListener implements n {

    @NotNull
    public static final String EXP_CHANNEL_NAME = "exp";

    @NotNull
    public static final String MESSAGE_LISTING_DOC_NAME = "notifications";

    @NotNull
    public static final String MESSAGE_STATE_CHANNEL_NAME = "userdata";

    @NotNull
    public static final String NOTIFICATION_CENTER_PUBLIC_CHANNEL_NAME = "notification-center";

    @NotNull
    private final Provider<d> cbAuthStorage;

    @NotNull
    private final l0 coroutineDispatcher;

    @NotNull
    private final p0 coroutineScope;

    @NotNull
    private final Provider<NotificationCenterBadgeManager> notificationCenterBadgeManager;

    /* JADX INFO: renamed from: com.disney.wdpro.flutter.park.badging.NotificationCenterDocumentsChangeListener$collectionChanged$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.flutter.park.badging.NotificationCenterDocumentsChangeListener$collectionChanged$1", f = "NotificationCenterDocumentsChangeListener.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $documentIds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(List<String> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$documentIds = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NotificationCenterDocumentsChangeListener.this.new AnonymousClass1(this.$documentIds, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (((d) NotificationCenterDocumentsChangeListener.this.cbAuthStorage.get()).b().get()) {
                boolean zIsPrivateNotificationContentDocIdInUserNotificationIdsCache = false;
                for (String str : this.$documentIds) {
                    if (!NotificationCenterDocumentsChangeListener.this.isNotificationsListingDoc(str)) {
                        zIsPrivateNotificationContentDocIdInUserNotificationIdsCache = (NotificationCenterDocumentsChangeListener.this.isNotificationStateDocIdInUserNotificationIdsCache(str) || NotificationCenterDocumentsChangeListener.this.isPublicNotificationContentDocIdInUserNotificationIdsCache(str)) ? true : NotificationCenterDocumentsChangeListener.this.isPrivateNotificationContentDocIdInUserNotificationIdsCache(str);
                        if (zIsPrivateNotificationContentDocIdInUserNotificationIdsCache) {
                            break;
                        }
                    } else {
                        ((NotificationCenterBadgeManager) NotificationCenterDocumentsChangeListener.this.notificationCenterBadgeManager.get()).reloadUserNotificationIdsCache();
                    }
                }
                if (zIsPrivateNotificationContentDocIdInUserNotificationIdsCache) {
                    ((NotificationCenterBadgeManager) NotificationCenterDocumentsChangeListener.this.notificationCenterBadgeManager.get()).updateBadgeDisplay();
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public NotificationCenterDocumentsChangeListener(@NotNull Provider<NotificationCenterBadgeManager> provider, @NotNull Provider<d> provider2, @Named("ioDispatcher") @NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(provider, "notificationCenterBadgeManager");
        Intrinsics.checkNotNullParameter(provider2, "cbAuthStorage");
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        this.notificationCenterBadgeManager = provider;
        this.cbAuthStorage = provider2;
        this.coroutineDispatcher = l0Var;
        this.coroutineScope = q0.a(l0Var);
    }

    private final String isNotificationStateDoc(String docId) {
        MatchGroup matchGroup;
        MatchResult matchResultFind$default = Regex.find$default(new Regex("\\{.+\\}\\.[a-z]+\\.userdata\\..+\\..+\\.(.+)"), docId, 0, 2, (Object) null);
        if (matchResultFind$default == null || (matchGroup = matchResultFind$default.getGroups().get(1)) == null) {
            return null;
        }
        return matchGroup.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isNotificationStateDocIdInUserNotificationIdsCache(String fullDocId) {
        String strIsNotificationStateDoc = isNotificationStateDoc(fullDocId);
        if (strIsNotificationStateDoc != null) {
            return ((NotificationCenterBadgeManager) this.notificationCenterBadgeManager.get()).notificationIdsCacheContains(strIsNotificationStateDoc);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isNotificationsListingDoc(String docId) {
        return new Regex("\\{.+\\}\\.[a-z]+\\.exp\\..+\\..+\\.notifications").matches(docId);
    }

    private final String isPrivateNotificationContentDoc(String docId) {
        MatchGroup matchGroup;
        MatchResult matchResultFind$default = Regex.find$default(new Regex("[a-z]+\\.exp\\..+\\..+\\.(.+)"), docId, 0, 2, (Object) null);
        if (matchResultFind$default == null || (matchGroup = matchResultFind$default.getGroups().get(1)) == null) {
            return null;
        }
        return matchGroup.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isPrivateNotificationContentDocIdInUserNotificationIdsCache(String fullDocId) {
        String strIsPrivateNotificationContentDoc = isPrivateNotificationContentDoc(fullDocId);
        if (strIsPrivateNotificationContentDoc != null) {
            return ((NotificationCenterBadgeManager) this.notificationCenterBadgeManager.get()).notificationIdsCacheContains(strIsPrivateNotificationContentDoc);
        }
        return false;
    }

    private final String isPublicNotificationContentDoc(String docId) {
        MatchGroup matchGroup;
        MatchResult matchResultFind$default = Regex.find$default(new Regex("[a-z]+\\.notification-center\\..+\\..+\\.(.+)"), docId, 0, 2, (Object) null);
        if (matchResultFind$default == null || (matchGroup = matchResultFind$default.getGroups().get(1)) == null) {
            return null;
        }
        return matchGroup.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isPublicNotificationContentDocIdInUserNotificationIdsCache(String fullDocId) {
        String strIsPublicNotificationContentDoc = isPublicNotificationContentDoc(fullDocId);
        if (strIsPublicNotificationContentDoc != null) {
            return ((NotificationCenterBadgeManager) this.notificationCenterBadgeManager.get()).notificationIdsCacheContains(strIsPublicNotificationContentDoc);
        }
        return false;
    }

    public void collectionChanged(@NotNull List<String> documentIds) {
        Intrinsics.checkNotNullParameter(documentIds, "documentIds");
        i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new AnonymousClass1(documentIds, null), 3, (Object) null);
    }
}
