package x60;

import android.content.Context;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import bp.m;
import com.disney.wdpro.httpclient.f0;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import n60.e;
import qm.n;
import s60.SubscriptionList;
import u60.NotificationPreferenceResponseBody;
import u60.NotificationSelectionsResponseBody;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u000267BD\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0011\u0010\u000f\u001a\r\u0012\t\u0012\u00070\r¢\u0006\u0002\b\u000e0\f¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0014¢\u0006\u0004\b\u001d\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u001f\u0010\u000f\u001a\r\u0012\t\u0012\u00070\r¢\u0006\u0002\b\u000e0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010#R \u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020(0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00120$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010'R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00140$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010'R\u001d\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120%0,8F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020(0,8F¢\u0006\u0006\u001a\u0004\b0\u0010.R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\u00120,8F¢\u0006\u0006\u001a\u0004\b2\u0010.R\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020\u00140,8F¢\u0006\u0006\u001a\u0004\b4\u0010.¨\u00068"}, d2 = {"Lx60/a;", "Landroidx/lifecycle/r1;", "Landroid/content/Context;", "context", "Lt60/a;", "mobileNotificationApiClient", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "Lo60/a;", "analyticsCacheUiPreference", "Lqm/n;", "crashHelper", "", "Lq60/b;", "Lkotlin/jvm/JvmSuppressWildcards;", "subscriptionListsListeners", "<init>", "(Landroid/content/Context;Lt60/a;Lkotlinx/coroutines/l0;Lo60/a;Lqm/n;Ljava/util/Set;)V", "Ls60/d;", "uiSubscriptionList", "", "enabled", "", "Q", "(Ls60/d;Z)V", "M", "()V", "item", "checked", "R", "Landroid/content/Context;", "Lt60/a;", "Lkotlinx/coroutines/l0;", "Lo60/a;", "Lqm/n;", "Ljava/util/Set;", "Landroidx/lifecycle/r0;", "", "_subscriptionLists", "Landroidx/lifecycle/r0;", "Lx60/a$a;", "_error", "_errorItem", "_loading", "Landroidx/lifecycle/m0;", "P", "()Landroidx/lifecycle/m0;", "subscriptionLists", "getError", "error", "N", "errorItem", "O", "loading", "b", "a", "ref-unify-messaging-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSubscriptionListsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubscriptionListsViewModel.kt\ncom/disney/wdpro/ref_unify_messaging/ui/viewmodels/SubscriptionListsViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,148:1\n1869#2,2:149\n*S KotlinDebug\n*F\n+ 1 SubscriptionListsViewModel.kt\ncom/disney/wdpro/ref_unify_messaging/ui/viewmodels/SubscriptionListsViewModel\n*L\n116#1:149,2\n*E\n"})
public final class a extends r1 {
    private final r0<C0069a> _error;
    private final r0<s60.d> _errorItem;
    private final r0<Boolean> _loading;
    private final r0<List<s60.d>> _subscriptionLists;
    private final o60.a analyticsCacheUiPreference;
    private final Context context;
    private final l0 coroutineDispatcher;
    private final n crashHelper;
    private final t60.a mobileNotificationApiClient;
    private final Set<q60.b> subscriptionListsListeners;

    /* JADX INFO: renamed from: x60.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lx60/a$a;", "", "Lx60/a$b;", "type", "Landroid/content/Context;", "context", "<init>", "(Lx60/a$b;Landroid/content/Context;)V", "", "b", "()Ljava/lang/String;", "a", "", "d", "()Z", "Lx60/a$b;", "c", "()Lx60/a$b;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "ref-unify-messaging-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0069a {
        private final Context context;
        private final b type;

        /* JADX INFO: renamed from: x60.a$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class C0070a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[b.values().length];
                try {
                    iArr[b.FETCH_FAILED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[b.UPDATE_FAILED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public C0069a(b bVar, Context context) {
            Intrinsics.checkNotNullParameter(bVar, "type");
            Intrinsics.checkNotNullParameter(context, "context");
            this.type = bVar;
            this.context = context;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public String a() throws NoWhenBranchMatchedException {
            String string;
            int i = C0070a.$EnumSwitchMapping$0[this.type.ordinal()];
            if (i == 1) {
                string = this.context.getString(e.subscription_list_fetch_error_message);
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                string = this.context.getString(e.subscription_list_update_error_message);
            }
            return m.a(string);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public String b() throws NoWhenBranchMatchedException {
            int i = C0070a.$EnumSwitchMapping$0[this.type.ordinal()];
            if (i == 1 || i == 2) {
                return m.a(this.context.getString(e.subscription_list_generic_error_title));
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final b getType() {
            return this.type;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public boolean d() throws NoWhenBranchMatchedException {
            int i = C0070a.$EnumSwitchMapping$0[this.type.ordinal()];
            if (i == 1) {
                return true;
            }
            if (i == 2) {
                return false;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lx60/a$b;", "", "<init>", "(Ljava/lang/String;I)V", "FETCH_FAILED", "UPDATE_FAILED", "ref-unify-messaging-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        FETCH_FAILED,
        UPDATE_FAILED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ref_unify_messaging.ui.viewmodels.SubscriptionListsViewModel$fetchSubscriptions$1", f = "SubscriptionListsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nSubscriptionListsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubscriptionListsViewModel.kt\ncom/disney/wdpro/ref_unify_messaging/ui/viewmodels/SubscriptionListsViewModel$fetchSubscriptions$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,148:1\n1563#2:149\n1634#2,3:150\n1056#2:153\n*S KotlinDebug\n*F\n+ 1 SubscriptionListsViewModel.kt\ncom/disney/wdpro/ref_unify_messaging/ui/viewmodels/SubscriptionListsViewModel$fetchSubscriptions$1\n*L\n58#1:149\n58#1:150,3\n62#1:153\n*E\n"})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new c(continuation);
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
                f0<NotificationPreferenceResponseBody> f0VarA = aVar.mobileNotificationApiClient.a();
                NotificationPreferenceResponseBody notificationPreferenceResponseBody = f0VarA != null ? (NotificationPreferenceResponseBody) f0VarA.c() : null;
                List<Object> listA = notificationPreferenceResponseBody != null ? notificationPreferenceResponseBody.a() : null;
                if (listA != null && !listA.isEmpty()) {
                    throw new Exception("mobileNotificationApiClient.getMobileNotificationPreferences returned errors.");
                }
                if (notificationPreferenceResponseBody != null) {
                    notificationPreferenceResponseBody.b();
                }
                aVar._loading.postValue(Boxing.boxBoolean(false));
                obj2 = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            a aVar2 = a.this;
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                aVar2.crashHelper.recordHandledException(new Exception("Error calling mobileNotificationApiClient.getMobileNotificationPreferences: " + th2.getMessage()));
                aVar2._error.postValue(new C0069a(b.FETCH_FAILED, aVar2.context));
                aVar2._loading.postValue(Boxing.boxBoolean(false));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ref_unify_messaging.ui.viewmodels.SubscriptionListsViewModel$setSubscriptionListEnabled$1", f = "SubscriptionListsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $checked;
        final /* synthetic */ s60.d $item;
        int label;
        final /* synthetic */ a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(boolean z, a aVar, s60.d dVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$checked = z;
            this.this$0 = aVar;
            this.$item = dVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.$checked, this.this$0, this.$item, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            f0<NotificationSelectionsResponseBody> f0VarB;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z = this.$checked;
            a aVar = this.this$0;
            s60.d dVar = this.$item;
            try {
                Result.Companion companion = Result.Companion;
                if (z) {
                    f0VarB = aVar.mobileNotificationApiClient.b(dVar.getId(), true);
                    aVar.analyticsCacheUiPreference.a(dVar.getId(), dVar.getName());
                } else {
                    f0VarB = aVar.mobileNotificationApiClient.b(dVar.getId(), false);
                    aVar.analyticsCacheUiPreference.g(dVar.getId());
                }
                NotificationSelectionsResponseBody notificationSelectionsResponseBody = (NotificationSelectionsResponseBody) f0VarB.c();
                List<Object> listA = notificationSelectionsResponseBody != null ? notificationSelectionsResponseBody.a() : null;
                if (listA != null && !listA.isEmpty()) {
                    throw new Exception("mobileNotificationApiClient.updateMobileNotificationPreferences returned errors.");
                }
                aVar._loading.postValue(Boxing.boxBoolean(false));
                aVar.Q(dVar, z);
                obj2 = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            a aVar2 = this.this$0;
            s60.d dVar2 = this.$item;
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                aVar2.crashHelper.recordHandledException(new Exception("Error calling mobileNotificationApiClient.updateMobileNotificationPreferences: " + th2.getMessage()));
                aVar2._errorItem.postValue(dVar2);
                aVar2._error.postValue(new C0069a(b.UPDATE_FAILED, aVar2.context));
                aVar2._loading.postValue(Boxing.boxBoolean(false));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public a(Context context, t60.a aVar, l0 l0Var, o60.a aVar2, n nVar, Set<q60.b> set) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "mobileNotificationApiClient");
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(aVar2, "analyticsCacheUiPreference");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        Intrinsics.checkNotNullParameter(set, "subscriptionListsListeners");
        this.context = context;
        this.mobileNotificationApiClient = aVar;
        this.coroutineDispatcher = l0Var;
        this.analyticsCacheUiPreference = aVar2;
        this.crashHelper = nVar;
        this.subscriptionListsListeners = set;
        this._subscriptionLists = new r0<>();
        this._error = new r0<>();
        this._errorItem = new r0<>();
        this._loading = new r0<>(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q(s60.d uiSubscriptionList, boolean enabled) {
        SubscriptionList subscriptionList = new SubscriptionList(uiSubscriptionList.getId(), uiSubscriptionList.getName(), uiSubscriptionList.getDisplayName(), uiSubscriptionList.getDescription(), enabled);
        Iterator<T> it = this.subscriptionListsListeners.iterator();
        while (it.hasNext()) {
            ((q60.b) it.next()).d(CollectionsKt.listOf(subscriptionList));
        }
    }

    public final void M() {
        this._loading.setValue(Boolean.TRUE);
        i.d(s1.a(this), this.coroutineDispatcher, (kotlinx.coroutines.r0) null, new c(null), 2, (Object) null);
    }

    public final m0<s60.d> N() {
        return this._errorItem;
    }

    public final m0<Boolean> O() {
        return this._loading;
    }

    public final m0<List<s60.d>> P() {
        return this._subscriptionLists;
    }

    public final void R(s60.d item, boolean checked) {
        Intrinsics.checkNotNullParameter(item, "item");
        this._loading.setValue(Boolean.TRUE);
        i.d(s1.a(this), this.coroutineDispatcher, (kotlinx.coroutines.r0) null, new d(checked, this, item, null), 2, (Object) null);
    }

    public final m0<C0069a> getError() {
        return this._error;
    }
}
