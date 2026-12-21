package com.go.disney.disneycruise.athome.um;

import com.disney.messaging.mobile.android.lib.model.errors.BusinessError;
import com.disney.messaging.mobile.android.lib.model.guest.Subscription;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.messaging.DclUnifyMessaging;
import com.go.disney.disneycruise.athome.messaging.model.SubscriptionList;
import com.go.disney.disneycruise.athome.utils.UMUtils;
import com.go.disney.disneycruise.braze.BrazeNewRelicAnalytics;
import com.go.disney.disneycruise.cache.DclDataStorage;
import com.google.common.collect.Lists;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import javax.inject.Inject;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.GlobalScope;

/* JADX INFO: compiled from: UMManagerImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f2\u0006\u0010\u0016\u001a\u00020\u0011H\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f2\u0006\u0010\u0016\u001a\u00020\u0011H\u0016J\u0014\u0010\u0018\u001a\u00020\u00192\n\u0010\u001a\u001a\u00060\u001bj\u0002`\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u0019H\u0016J\b\u0010\u001e\u001a\u00020\u0019H\u0016J\b\u0010\u001f\u001a\u00020\u0019H\u0002J\u0010\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/go/disney/disneycruise/athome/um/UMManagerImpl;", "Lcom/go/disney/disneycruise/athome/um/UMManager;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "dclUnifyMessaging", "Lcom/go/disney/disneycruise/athome/messaging/DclUnifyMessaging;", "dclDataStorage", "Lcom/go/disney/disneycruise/cache/DclDataStorage;", "brazeNewRelicAnalytics", "Lcom/go/disney/disneycruise/braze/BrazeNewRelicAnalytics;", "bus", "Lcom/squareup/otto/StickyEventBus;", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/go/disney/disneycruise/athome/messaging/DclUnifyMessaging;Lcom/go/disney/disneycruise/cache/DclDataStorage;Lcom/go/disney/disneycruise/braze/BrazeNewRelicAnalytics;Lcom/squareup/otto/StickyEventBus;)V", "fetchNotificationPreferencesByTag", "Ljava/util/concurrent/Future;", "", "Lcom/go/disney/disneycruise/athome/messaging/model/SubscriptionList;", "tag", "", "enableSubscriptionList", "", "subscriptionList", "disableSubscriptionList", "trackRequestUMFailed", "", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "subscribeToSwidRecipientLists", "unsubscribeSwid", "disableListsOnFirstLogin", "onUMSubscriptionListChanged", "dclSubscriptionListsEvent", "Lcom/go/disney/disneycruise/athome/um/DclSubscriptionListsEvent;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class UMManagerImpl implements UMManager {
    public static final int $stable = 8;
    private final AuthenticationManager authenticationManager;
    private final BrazeNewRelicAnalytics brazeNewRelicAnalytics;
    private final StickyEventBus bus;
    private final DclDataStorage dclDataStorage;
    private final DclUnifyMessaging dclUnifyMessaging;

    @Inject
    public UMManagerImpl(AuthenticationManager authenticationManager, DclUnifyMessaging dclUnifyMessaging, DclDataStorage dclDataStorage, BrazeNewRelicAnalytics brazeNewRelicAnalytics, StickyEventBus stickyEventBus) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(dclUnifyMessaging, "dclUnifyMessaging");
        Intrinsics.checkNotNullParameter(dclDataStorage, "dclDataStorage");
        Intrinsics.checkNotNullParameter(brazeNewRelicAnalytics, "brazeNewRelicAnalytics");
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        this.authenticationManager = authenticationManager;
        this.dclUnifyMessaging = dclUnifyMessaging;
        this.dclDataStorage = dclDataStorage;
        this.brazeNewRelicAnalytics = brazeNewRelicAnalytics;
        this.bus = stickyEventBus;
        stickyEventBus.register(this);
    }

    @Override // com.go.disney.disneycruise.athome.um.UMManager
    public Future<Collection<SubscriptionList>> fetchNotificationPreferencesByTag(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        try {
            Collection<SubscriptionList> collectionFetchAllListDataByTag = this.dclUnifyMessaging.fetchAllListDataByTag(this.authenticationManager.getUserSwid(), tag, true);
            ArrayList arrayListNewArrayList = Lists.newArrayList();
            Intrinsics.checkNotNullExpressionValue(arrayListNewArrayList, "newArrayList(...)");
            for (SubscriptionList subscriptionList : collectionFetchAllListDataByTag) {
                if (CollectionsUtils.isNullOrEmpty(subscriptionList.getProperties())) {
                    SubscriptionList subscriptionListFetchListData = this.dclUnifyMessaging.fetchListData(this.authenticationManager.getUserSwid(), subscriptionList.getId());
                    Intrinsics.checkNotNull(subscriptionListFetchListData);
                    arrayListNewArrayList.add(subscriptionListFetchListData);
                } else {
                    Intrinsics.checkNotNull(subscriptionList);
                    arrayListNewArrayList.add(subscriptionList);
                }
            }
            ListenableFuture listenableFutureImmediateFuture = Futures.immediateFuture(arrayListNewArrayList);
            Intrinsics.checkNotNullExpressionValue(listenableFutureImmediateFuture, "immediateFuture(...)");
            return listenableFutureImmediateFuture;
        } catch (Exception e) {
            trackRequestUMFailed(e);
            ListenableFuture listenableFutureImmediateFailedFuture = Futures.immediateFailedFuture(e);
            Intrinsics.checkNotNullExpressionValue(listenableFutureImmediateFailedFuture, "immediateFailedFuture(...)");
            return listenableFutureImmediateFailedFuture;
        }
    }

    @Override // com.go.disney.disneycruise.athome.um.UMManager
    public Future<Boolean> enableSubscriptionList(SubscriptionList subscriptionList) {
        Intrinsics.checkNotNullParameter(subscriptionList, "subscriptionList");
        try {
            this.dclUnifyMessaging.enableList(this.authenticationManager.getUserSwid(), subscriptionList.getId(), subscriptionList.getName());
            ListenableFuture listenableFutureImmediateFuture = Futures.immediateFuture(Boolean.TRUE);
            Intrinsics.checkNotNull(listenableFutureImmediateFuture);
            return listenableFutureImmediateFuture;
        } catch (Exception e) {
            trackRequestUMFailed(e);
            ListenableFuture listenableFutureImmediateFailedFuture = Futures.immediateFailedFuture(e);
            Intrinsics.checkNotNull(listenableFutureImmediateFailedFuture);
            return listenableFutureImmediateFailedFuture;
        }
    }

    @Override // com.go.disney.disneycruise.athome.um.UMManager
    public Future<Boolean> disableSubscriptionList(SubscriptionList subscriptionList) {
        Intrinsics.checkNotNullParameter(subscriptionList, "subscriptionList");
        try {
            this.dclUnifyMessaging.disableList(this.authenticationManager.getUserSwid(), subscriptionList.getId());
            ListenableFuture listenableFutureImmediateFuture = Futures.immediateFuture(Boolean.FALSE);
            Intrinsics.checkNotNull(listenableFutureImmediateFuture);
            return listenableFutureImmediateFuture;
        } catch (Exception e) {
            trackRequestUMFailed(e);
            ListenableFuture listenableFutureImmediateFailedFuture = Futures.immediateFailedFuture(e);
            Intrinsics.checkNotNull(listenableFutureImmediateFailedFuture);
            return listenableFutureImmediateFailedFuture;
        }
    }

    private final void trackRequestUMFailed(Exception exception) {
        String str;
        if (exception instanceof BusinessError) {
            if (((BusinessError) exception).isNotFound()) {
                str = "404";
            } else {
                str = "";
            }
            this.brazeNewRelicAnalytics.trackRequestUMFailed(str, String.valueOf(exception.getMessage()));
        }
    }

    @Override // com.go.disney.disneycruise.athome.um.UMManager
    public void subscribeToSwidRecipientLists() {
        this.dclUnifyMessaging.subscribeToSwidRecipientLists(this.authenticationManager.getUserSwid());
    }

    @Override // com.go.disney.disneycruise.athome.um.UMManager
    public void unsubscribeSwid() {
        this.dclUnifyMessaging.unsubscribeSwid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void disableListsOnFirstLogin() {
        String userSwid;
        if (this.authenticationManager.isUserAuthenticated() && (userSwid = this.authenticationManager.getUserSwid()) != null && this.dclDataStorage.isFirstLogin(userSwid)) {
            disableSubscriptionList(new SubscriptionList.Builder(UMUtils.RECOMMENDATIONS_AND_OFFERS_LIST, null, null, null).build());
            this.dclDataStorage.addSwidToSharedPreferences(userSwid);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.um.UMManagerImpl$onUMSubscriptionListChanged$1, reason: invalid class name */
    /* JADX INFO: compiled from: UMManagerImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.um.UMManagerImpl$onUMSubscriptionListChanged$1", f = "UMManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DclSubscriptionListsEvent $dclSubscriptionListsEvent;
        int label;
        final /* synthetic */ UMManagerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(DclSubscriptionListsEvent dclSubscriptionListsEvent, UMManagerImpl uMManagerImpl, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$dclSubscriptionListsEvent = dclSubscriptionListsEvent;
            this.this$0 = uMManagerImpl;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$dclSubscriptionListsEvent, this.this$0, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Iterator it = ((List) this.$dclSubscriptionListsEvent.getPayload()).iterator();
            while (it.hasNext()) {
                if (UMUtils.RECOMMENDATIONS_AND_OFFERS_LIST.equals(((Subscription) it.next()).getRecipientListId())) {
                    this.this$0.disableListsOnFirstLogin();
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Subscribe
    public final void onUMSubscriptionListChanged(DclSubscriptionListsEvent dclSubscriptionListsEvent) {
        Intrinsics.checkNotNullParameter(dclSubscriptionListsEvent, "dclSubscriptionListsEvent");
        BuildersKt.launch$default(GlobalScope.INSTANCE, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(dclSubscriptionListsEvent, this, null), 3, (Object) null);
    }
}
