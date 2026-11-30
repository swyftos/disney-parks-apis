package com.disney.wdpro.android.mdx.hawkeye.navigation;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionFragment;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.support.anim.g;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingIntentLauncher;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkingEntitlement;
import com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingConfirmFriendsAndFamilyFragment;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJJ\u0010\u0014\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00120\u0011j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012`\u00132\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/android/mdx/hawkeye/navigation/a;", "Loy/a;", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager;", "linkManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/commons/n;Landroid/content/Context;)V", "", "vid", "", "guestIds", "mediaType", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/commons/n;", "Landroid/content/Context;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements oy.a {

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final Context context;

    @NotNull
    private final KLinkManager linkManager;

    @NotNull
    private final n parkAppConfiguration;

    /* JADX INFO: renamed from: com.disney.wdpro.android.mdx.hawkeye.navigation.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.android.mdx.hawkeye.navigation.HawkeyeTicketsAndPassesNavigationProvider", f = "HawkeyeTicketsAndPassesNavigationProvider.kt", i = {0, 0, 0}, l = {33}, m = "getNavigationEntry", n = {"vid", "guestIds", "mediaType"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class C0007a extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C0007a(Continuation<? super C0007a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.a(null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkingEntitlement;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkingEntitlement;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.android.mdx.hawkeye.navigation.HawkeyeTicketsAndPassesNavigationProvider$getNavigationEntry$entitleInfo$1", f = "HawkeyeTicketsAndPassesNavigationProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super LinkingEntitlement>, Object> {
        final /* synthetic */ String $vid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$vid = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new b(this.$vid, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String userSwid = a.this.authenticationManager.getUserSwid();
            if (userSwid == null) {
                return null;
            }
            a aVar = a.this;
            return aVar.linkManager.fetchEntitlementInfo(userSwid, this.$vid).getValidatedEntitlement();
        }

        public final Object invoke(p0 p0Var, Continuation<? super LinkingEntitlement> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public a(@NotNull KLinkManager kLinkManager, @NotNull AuthenticationManager authenticationManager, @NotNull n nVar, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(kLinkManager, "linkManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(context, "context");
        this.linkManager = kLinkManager;
        this.authenticationManager = authenticationManager;
        this.parkAppConfiguration = nVar;
        this.context = context;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public Object a(@NotNull String str, @Nullable List<String> list, @Nullable String str2, @NotNull Continuation<? super Result<? extends NavigationEntry<?>>> continuation) {
        C0007a c0007a;
        if (continuation instanceof C0007a) {
            c0007a = (C0007a) continuation;
            int i = c0007a.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0007a.label = i - Integer.MIN_VALUE;
            } else {
                c0007a = new C0007a(continuation);
            }
        } else {
            c0007a = new C0007a(continuation);
        }
        Object objG = c0007a.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0007a.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            l0 l0VarB = g1.b();
            b bVar = new b(str, null);
            c0007a.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c0007a.L$1 = list;
            c0007a.L$2 = SpillingKt.nullOutSpilledVariable(str2);
            c0007a.label = 1;
            objG = i.g(l0VarB, bVar, c0007a);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) c0007a.L$1;
            ResultKt.throwOnFailure(objG);
        }
        LinkingEntitlement linkingEntitlement = (LinkingEntitlement) objG;
        EntitlementLinkingIntentLauncher.LinkingActivityIntentBuilder linkingActivityIntentBuilderWithAlphaNumericKeyboard = new EntitlementLinkingIntentLauncher.LinkingActivityIntentBuilder(this.context).withAlphaNumericKeyboard();
        if (Intrinsics.areEqual(this.parkAppConfiguration.h(), DestinationCode.WDW.getDestinationCode())) {
            linkingActivityIntentBuilderWithAlphaNumericKeyboard.withFriendsAndFamilyAssign().withRoomTicketsLinkingFeature();
        }
        return linkingEntitlement != null ? new Result.Success(new IntentNavigationEntry.b(linkingActivityIntentBuilderWithAlphaNumericKeyboard.withStartingClass(KEntitlementLinkingConfirmFriendsAndFamilyFragment.class).withEntitlement(linkingEntitlement).withGuestIds(list != null ? OrionReviewSelectionFragment.Companion.toArrayList(list) : null).withScannerFlow(false).build()).w(d.STACK).withAnimations(new g()).withLoginCheck().v(1).o().m()) : new Result.Failure(new Exception("Entitlement Info is null"));
    }
}
