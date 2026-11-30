package com.disney.wdpro.ref_unify_messaging.manager;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ref_unify_messaging.model.SubscriptionList;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import e60.NotificationPreferenceDTO;
import e60.NotificationPreferenceInfoDTO;
import e60.NotificationPreferenceResponseBody;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\b\u0016\u0018\u0000 #2\u00020\u0001:\u0001$BL\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0011\u0010\u0011\u001a\r\u0012\t\u0012\u00070\u000f¢\u0006\u0002\b\u00100\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001a\u001a\u00020\u00142\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0004¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001fR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010 R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010!R\u001f\u0010\u0011\u001a\r\u0012\t\u0012\u00070\u000f¢\u0006\u0002\b\u00100\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\"¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ref_unify_messaging/manager/a;", "", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Ld60/a;", "mobileNotificationApiClient", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "La60/a;", "analyticsCacheUiPreference", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "", "Lc60/b;", "Lkotlin/jvm/JvmSuppressWildcards;", "subscriptionListsListeners", "<init>", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/httpclient/authentication/f;Ld60/a;Lkotlinx/coroutines/l0;La60/a;Lcom/disney/wdpro/analytics/o;Ljava/util/Set;)V", "", "d", "()V", "", "Le60/b;", "notificationPreferences", "e", "(Ljava/util/List;)V", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Ld60/a;", "Lkotlinx/coroutines/l0;", "La60/a;", "Lcom/disney/wdpro/analytics/o;", "Ljava/util/Set;", "Companion", "a", "ref-unify-messaging-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSubscriptionListsManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubscriptionListsManager.kt\ncom/disney/wdpro/ref_unify_messaging/manager/SubscriptionListsManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,96:1\n1563#2:97\n1634#2,3:98\n1869#2,2:101\n*S KotlinDebug\n*F\n+ 1 SubscriptionListsManager.kt\ncom/disney/wdpro/ref_unify_messaging/manager/SubscriptionListsManager\n*L\n80#1:97\n80#1:98,3\n89#1:101,2\n*E\n"})
public class a {

    @NotNull
    public static final String LIST_ID = "{listServiceId}";

    @NotNull
    public static final String LIST_SERVICE_HOST = "{listServiceHost}";

    @NotNull
    public static final String LOCALE = "locale";

    @NotNull
    public static final String SWID = "{swid}";

    @NotNull
    private final a60.a analyticsCacheUiPreference;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final l0 coroutineDispatcher;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final LiveConfigurations liveConfigurations;

    @NotNull
    private final d60.a mobileNotificationApiClient;

    @NotNull
    private final Set<c60.b> subscriptionListsListeners;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.ref_unify_messaging.manager.SubscriptionListsManager$fetchSubscriptions$1", f = "SubscriptionListsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            NotificationPreferenceInfoDTO notificationInfo;
            List<NotificationPreferenceDTO> listA;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            a aVar = a.this;
            try {
                Result.Companion companion = Result.Companion;
                NotificationPreferenceResponseBody notificationPreferenceResponseBody = (NotificationPreferenceResponseBody) aVar.mobileNotificationApiClient.a().c();
                Unit unit = null;
                List<Object> listA2 = notificationPreferenceResponseBody != null ? notificationPreferenceResponseBody.a() : null;
                if (listA2 != null && !listA2.isEmpty()) {
                    throw new Exception("mobileNotificationApiClient.getMobileNotificationPreferences returned errors.");
                }
                if (notificationPreferenceResponseBody != null && (notificationInfo = notificationPreferenceResponseBody.getNotificationInfo()) != null && (listA = notificationInfo.a()) != null) {
                    aVar.analyticsCacheUiPreference.b(listA);
                    aVar.e(listA);
                    unit = Unit.INSTANCE;
                }
                obj2 = Result.constructor-impl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            a aVar2 = a.this;
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                aVar2.crashHelper.recordHandledException(new Exception(th2));
                th2.getMessage();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public a(@NotNull LiveConfigurations liveConfigurations, @NotNull f fVar, @NotNull d60.a aVar, @NotNull l0 l0Var, @NotNull a60.a aVar2, @NotNull o oVar, @NotNull Set<c60.b> set) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(aVar, "mobileNotificationApiClient");
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(aVar2, "analyticsCacheUiPreference");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(set, "subscriptionListsListeners");
        this.liveConfigurations = liveConfigurations;
        this.authenticationManager = fVar;
        this.mobileNotificationApiClient = aVar;
        this.coroutineDispatcher = l0Var;
        this.analyticsCacheUiPreference = aVar2;
        this.crashHelper = oVar;
        this.subscriptionListsListeners = set;
    }

    public void d() {
        String publicList;
        ExperienceInfo.PushNotificationsServiceConfig mobileNotificationServiceConfig = this.liveConfigurations.getMobileNotificationServiceConfig();
        if (this.authenticationManager.isUserAuthenticated()) {
            i.d(q0.a(this.coroutineDispatcher), (CoroutineContext) null, (r0) null, new b(null), 3, (Object) null);
        } else {
            if (mobileNotificationServiceConfig == null || (publicList = mobileNotificationServiceConfig.getPublicList()) == null) {
                return;
            }
            List<NotificationPreferenceDTO> listListOf = CollectionsKt.listOf(new NotificationPreferenceDTO(publicList, publicList, "", "", "", true, true));
            this.analyticsCacheUiPreference.b(listListOf);
            e(listListOf);
        }
    }

    protected final void e(@NotNull List<NotificationPreferenceDTO> notificationPreferences) {
        Intrinsics.checkNotNullParameter(notificationPreferences, "notificationPreferences");
        List<NotificationPreferenceDTO> list = notificationPreferences;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (NotificationPreferenceDTO notificationPreferenceDTO : list) {
            arrayList.add(new SubscriptionList(notificationPreferenceDTO.getId(), notificationPreferenceDTO.getName(), notificationPreferenceDTO.getDisplayName(), notificationPreferenceDTO.getDescription(), notificationPreferenceDTO.getIsGuestSelected()));
        }
        Iterator<T> it = this.subscriptionListsListeners.iterator();
        while (it.hasNext()) {
            ((c60.b) it.next()).d(arrayList);
        }
        arrayList.toString();
    }
}
