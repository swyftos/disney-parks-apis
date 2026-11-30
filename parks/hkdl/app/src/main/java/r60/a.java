package r60;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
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
import qm.n;
import s60.SubscriptionList;
import u60.NotificationPreferenceDTO;
import u60.NotificationPreferenceResponseBody;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\b\u0016\u0018\u0000 #2\u00020\u0001:\u0001$BL\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0011\u0010\u0011\u001a\r\u0012\t\u0012\u00070\u000f¢\u0006\u0002\b\u00100\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001a\u001a\u00020\u00142\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0004¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001fR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010 R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010!R\u001f\u0010\u0011\u001a\r\u0012\t\u0012\u00070\u000f¢\u0006\u0002\b\u00100\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\"¨\u0006%"}, d2 = {"Lr60/a;", "", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lt60/a;", "mobileNotificationApiClient", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "Lo60/a;", "analyticsCacheUiPreference", "Lqm/n;", "crashHelper", "", "Lq60/b;", "Lkotlin/jvm/JvmSuppressWildcards;", "subscriptionListsListeners", "<init>", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lt60/a;Lkotlinx/coroutines/l0;Lo60/a;Lqm/n;Ljava/util/Set;)V", "", "c", "()V", "", "Lu60/a;", "notificationPreferences", "d", "(Ljava/util/List;)V", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lt60/a;", "Lkotlinx/coroutines/l0;", "Lo60/a;", "Lqm/n;", "Ljava/util/Set;", "Companion", "a", "ref-unify-messaging-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSubscriptionListsManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubscriptionListsManager.kt\ncom/disney/wdpro/ref_unify_messaging/manager/SubscriptionListsManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,96:1\n1563#2:97\n1634#2,3:98\n1869#2,2:101\n*S KotlinDebug\n*F\n+ 1 SubscriptionListsManager.kt\ncom/disney/wdpro/ref_unify_messaging/manager/SubscriptionListsManager\n*L\n80#1:97\n80#1:98,3\n89#1:101,2\n*E\n"})
public class a {
    private final o60.a analyticsCacheUiPreference;
    private final AuthenticationManager authenticationManager;
    private final l0 coroutineDispatcher;
    private final n crashHelper;
    private final LiveConfigurations liveConfigurations;
    private final t60.a mobileNotificationApiClient;
    private final Set<q60.b> subscriptionListsListeners;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ref_unify_messaging.manager.SubscriptionListsManager$fetchSubscriptions$1", f = "SubscriptionListsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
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
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            a aVar = a.this;
            try {
                Result.Companion companion = Result.Companion;
                NotificationPreferenceResponseBody notificationPreferenceResponseBody = (NotificationPreferenceResponseBody) aVar.mobileNotificationApiClient.a().c();
                List<Object> listA = notificationPreferenceResponseBody != null ? notificationPreferenceResponseBody.a() : null;
                if (listA != null && !listA.isEmpty()) {
                    throw new Exception("mobileNotificationApiClient.getMobileNotificationPreferences returned errors.");
                }
                if (notificationPreferenceResponseBody != null) {
                    notificationPreferenceResponseBody.b();
                }
                obj2 = Result.constructor-impl((Object) null);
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
    public a(LiveConfigurations liveConfigurations, AuthenticationManager authenticationManager, t60.a aVar, l0 l0Var, o60.a aVar2, n nVar, Set<q60.b> set) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(aVar, "mobileNotificationApiClient");
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(aVar2, "analyticsCacheUiPreference");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        Intrinsics.checkNotNullParameter(set, "subscriptionListsListeners");
        this.liveConfigurations = liveConfigurations;
        this.authenticationManager = authenticationManager;
        this.mobileNotificationApiClient = aVar;
        this.coroutineDispatcher = l0Var;
        this.analyticsCacheUiPreference = aVar2;
        this.crashHelper = nVar;
        this.subscriptionListsListeners = set;
    }

    public void c() {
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
            d(listListOf);
        }
    }

    protected final void d(List<NotificationPreferenceDTO> notificationPreferences) {
        Intrinsics.checkNotNullParameter(notificationPreferences, "notificationPreferences");
        List<NotificationPreferenceDTO> list = notificationPreferences;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (NotificationPreferenceDTO notificationPreferenceDTO : list) {
            arrayList.add(new SubscriptionList(notificationPreferenceDTO.getId(), notificationPreferenceDTO.getName(), notificationPreferenceDTO.getDisplayName(), notificationPreferenceDTO.getDescription(), notificationPreferenceDTO.getIsGuestSelected()));
        }
        Iterator<T> it = this.subscriptionListsListeners.iterator();
        while (it.hasNext()) {
            ((q60.b) it.next()).d(arrayList);
        }
        arrayList.toString();
    }
}
