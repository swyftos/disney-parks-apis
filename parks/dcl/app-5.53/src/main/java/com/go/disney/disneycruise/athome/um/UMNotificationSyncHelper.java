package com.go.disney.disneycruise.athome.um;

import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.messaging.model.SubscriptionList;
import com.go.disney.disneycruise.athome.profile.di.DCLProfileModule;
import com.go.disney.disneycruise.athome.utils.UMUtils;
import com.go.disney.disneycruise.braze.BrazeUserAttribute;
import com.go.disney.disneycruise.cache.DclDataStorage;
import com.go.disney.disneycruise.notification.UniversalNotificationWrapper;
import com.go.disney.disneycruise.util.ResourceProvider;
import java.util.Collection;
import javax.inject.Inject;
import javax.inject.Named;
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
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.GlobalScope;

/* JADX INFO: compiled from: UMNotificationSyncHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/athome/um/UMNotificationSyncHelper;", "", "umManager", "Lcom/go/disney/disneycruise/athome/um/UMManager;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "universalNotificationWrapper", "Lcom/go/disney/disneycruise/notification/UniversalNotificationWrapper;", "dclDataStorage", "Lcom/go/disney/disneycruise/cache/DclDataStorage;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lcom/go/disney/disneycruise/athome/um/UMManager;Lcom/go/disney/disneycruise/util/ResourceProvider;Lcom/go/disney/disneycruise/notification/UniversalNotificationWrapper;Lcom/go/disney/disneycruise/cache/DclDataStorage;Lkotlinx/coroutines/CoroutineDispatcher;)V", "syncNotificationWithUMSubscriptionList", "", "userSwid", "", "syncBraze", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class UMNotificationSyncHelper {
    public static final int $stable = 8;
    private final DclDataStorage dclDataStorage;
    private final CoroutineDispatcher dispatcher;
    private final ResourceProvider resourceProvider;
    private final UMManager umManager;
    private final UniversalNotificationWrapper universalNotificationWrapper;

    @Inject
    public UMNotificationSyncHelper(UMManager uMManager, ResourceProvider resourceProvider, UniversalNotificationWrapper universalNotificationWrapper, DclDataStorage dclDataStorage, @Named(DCLProfileModule.IO_DISPATCHER) CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(uMManager, "umManager");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(universalNotificationWrapper, "universalNotificationWrapper");
        Intrinsics.checkNotNullParameter(dclDataStorage, "dclDataStorage");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "dispatcher");
        this.umManager = uMManager;
        this.resourceProvider = resourceProvider;
        this.universalNotificationWrapper = universalNotificationWrapper;
        this.dclDataStorage = dclDataStorage;
        this.dispatcher = coroutineDispatcher;
    }

    public final void syncNotificationWithUMSubscriptionList(String userSwid) {
        Intrinsics.checkNotNullParameter(userSwid, "userSwid");
        syncBraze(userSwid);
    }

    private final void syncBraze(String userSwid) {
        if (this.dclDataStorage.isFirstLogin(userSwid)) {
            this.universalNotificationWrapper.setUserAttribute(BrazeUserAttribute.RECOMMENDATIONS_AND_OFFERS_LIST.getKey(), "false");
        } else {
            BuildersKt.launch$default(GlobalScope.INSTANCE, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.um.UMNotificationSyncHelper$syncBraze$1, reason: invalid class name */
    /* JADX INFO: compiled from: UMNotificationSyncHelper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.um.UMNotificationSyncHelper$syncBraze$1", f = "UMNotificationSyncHelper.kt", i = {}, l = {DelegateType.OCI_CARD}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UMNotificationSyncHelper.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineDispatcher coroutineDispatcher = UMNotificationSyncHelper.this.dispatcher;
                    UMNotificationSyncHelper$syncBraze$1$umSubscriptionsList$1 uMNotificationSyncHelper$syncBraze$1$umSubscriptionsList$1 = new UMNotificationSyncHelper$syncBraze$1$umSubscriptionsList$1(UMNotificationSyncHelper.this, null);
                    this.label = 1;
                    obj = BuildersKt.withContext(coroutineDispatcher, uMNotificationSyncHelper$syncBraze$1$umSubscriptionsList$1, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Collection<SubscriptionList> collection = (Collection) obj;
                if (collection != null) {
                    UMNotificationSyncHelper.this.universalNotificationWrapper.setUserAttribute(BrazeUserAttribute.RECOMMENDATIONS_AND_OFFERS_LIST.getKey(), String.valueOf(UMUtils.INSTANCE.isRecommendationsAndOffersEnabled(collection)));
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            } catch (Exception unused) {
                DLog.e("Exception calling UMManager fetchNotificationPreferencesByTag function", new Object[0]);
            }
        }
    }
}
