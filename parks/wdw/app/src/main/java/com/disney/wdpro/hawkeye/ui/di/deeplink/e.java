package com.disney.wdpro.hawkeye.ui.di.deeplink;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.deeplink.c0;
import com.disney.wdpro.eservices_ui.key.utils.KeyAnalyticsUtilsKt;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.hawkeye.ui.HawkeyeContainerActivity;
import com.disney.wdpro.hawkeye.ui.link.assignAdmission.HawkeyeAssignAdmissionActivity;
import com.disney.wdpro.hawkeye.ui.link.assignGuest.HawkeyeAssignGuestActivity;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.List;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ;\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/di/deeplink/e;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "isDeepLinkEnabled", "Landroid/net/Uri;", "uri", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "h", "(Landroid/content/Context;ZLandroid/net/Uri;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "", "swid", "Loy/a;", "alternateNavigation", "f", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;ZLoy/a;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "g", "(Landroid/content/Context;Z)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "e", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;Z)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Liv/a;", "isEnabledUseCase", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/commons/deeplink/c0;", "i", "(Landroid/content/Context;Liv/a;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Loy/a;)Lcom/disney/wdpro/commons/deeplink/c0;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.di.deeplink.HawkeyeDeepLinkNavigationModule$getAssignNavigationEntry$1", f = "HawkeyeDeepLinkNavigationModule.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super IntentNavigationEntry>, Object> {
        final /* synthetic */ oy.a $alternateNavigation;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $visualId;
        final /* synthetic */ List<String> $xid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(oy.a aVar, String str, List<String> list, Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$alternateNavigation = aVar;
            this.$visualId = str;
            this.$xid = list;
            this.$context = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$alternateNavigation, this.$visualId, this.$xid, this.$context, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                oy.a aVar = this.$alternateNavigation;
                String str = this.$visualId;
                List<String> list = this.$xid;
                this.label = 1;
                obj = aVar.a(str, list, (String) null, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                Object data = success.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.disney.wdpro.aligator.IntentNavigationEntry");
                return (IntentNavigationEntry) data;
            }
            if (!(success instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            Intent intent = new Intent("com.disney.wdpro.LINK_MB");
            intent.putExtra("Error", "Something went wrong while linking MB");
            d6.a.b(this.$context).d(intent);
            return null;
        }

        public final Object invoke(p0 p0Var, Continuation<? super IntentNavigationEntry> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final IntentNavigationEntry e(Context context, Uri uri, String swid, boolean isDeepLinkEnabled) {
        String queryParameter;
        String queryParameter2;
        if (!isDeepLinkEnabled || swid == null || swid.length() == 0 || (queryParameter = uri.getQueryParameter("productId")) == null || (queryParameter2 = uri.getQueryParameter("externalNumber")) == null) {
            return null;
        }
        return HawkeyeAssignAdmissionActivity.Companion.b(context, new HawkeyeAssignAdmissionActivity.AssignAdmissionParams(swid, queryParameter, HawkeyeAssignAdmissionActivity.b.MANAGE, (HawkeyeAssignableGuestsInfo) null, queryParameter2, (String) null, false, 64, (DefaultConstructorMarker) null));
    }

    private final IntentNavigationEntry f(Context context, Uri uri, String swid, boolean isDeepLinkEnabled, oy.a alternateNavigation) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        List listSplit$default;
        if (!isDeepLinkEnabled || swid == null || swid.length() == 0 || (queryParameter = uri.getQueryParameter("visualId")) == null || (queryParameter2 = uri.getQueryParameter("displayVisualId")) == null || (queryParameter3 = uri.getQueryParameter("guestIds")) == null || (listSplit$default = StringsKt.split$default(queryParameter3, new String[]{KeyAnalyticsUtilsKt.AFFILIATIONS_SEPARATOR}, false, 0, 6, (Object) null)) == null) {
            return null;
        }
        String queryParameter4 = uri.getQueryParameter("productId");
        String queryParameter5 = uri.getQueryParameter("productCategory");
        if (queryParameter5 != null && Intrinsics.areEqual(queryParameter5, "BAND")) {
            return (IntentNavigationEntry) i.f((CoroutineContext) null, new a(alternateNavigation, queryParameter, listSplit$default, context, null), 1, (Object) null);
        }
        if (queryParameter5 == null || !Intrinsics.areEqual(queryParameter5, "BAND_PLUS") || queryParameter4 == null) {
            return null;
        }
        return new IntentNavigationEntry.b(HawkeyeAssignGuestActivity.Companion.a(context, new HawkeyeAssignGuestActivity.AssignGuestParams(swid, queryParameter, queryParameter2, queryParameter4, listSplit$default))).w(com.disney.wdpro.aligator.d.STACK).withLoginCheck().m();
    }

    private final IntentNavigationEntry g(Context context, boolean isDeepLinkEnabled) {
        if (isDeepLinkEnabled) {
            return HawkeyeContainerActivity.Companion.b(HawkeyeContainerActivity.INSTANCE, context, HawkeyeContainerActivity.Companion.EnumC0000a.NAVIGATE_TO_MAGIC_BAND_AND_MORE, null, 4, null);
        }
        return null;
    }

    private final IntentNavigationEntry h(Context context, boolean isDeepLinkEnabled, Uri uri) {
        if (!isDeepLinkEnabled) {
            return null;
        }
        String queryParameter = uri.getQueryParameter("category");
        String queryParameter2 = uri.getQueryParameter("publicId");
        return HawkeyeContainerActivity.INSTANCE.a(context, HawkeyeContainerActivity.Companion.EnumC0000a.NAVIGATE_TO_MANAGE_DETAILS, new HawkeyeContainerActivity.ManageParams(uri.getQueryParameter("guestId"), queryParameter, queryParameter2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry j(e eVar, Context context, iv.a aVar, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        return eVar.g(context, aVar.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry k(e eVar, Context context, AuthenticationManager authenticationManager, iv.a aVar, oy.a aVar2, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        return eVar.f(context, uri, authenticationManager.getUserSwid(), aVar.a(), aVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry l(e eVar, Context context, iv.a aVar, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        return eVar.h(context, aVar.a(), uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry m(e eVar, Context context, AuthenticationManager authenticationManager, iv.a aVar, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        return eVar.e(context, uri, authenticationManager.getUserSwid(), aVar.a());
    }

    @Singleton
    @NotNull
    public final c0 i(@NotNull final Context context, @NotNull final iv.a isEnabledUseCase, @NotNull final AuthenticationManager authenticationManager, @NotNull final oy.a alternateNavigation) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(isEnabledUseCase, "isEnabledUseCase");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(alternateNavigation, "alternateNavigation");
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        bVar.register(uy.c.MAGIC_BANDS_AND_MORE.getLink(), new Function1() { // from class: com.disney.wdpro.hawkeye.ui.di.deeplink.a
            public final Object invoke(Object obj) {
                return e.j(this.a, context, isEnabledUseCase, (Uri) obj);
            }
        });
        bVar.register(uy.c.ASSIGN.getLink(), new Function1() { // from class: com.disney.wdpro.hawkeye.ui.di.deeplink.b
            public final Object invoke(Object obj) {
                return e.k(this.a, context, authenticationManager, isEnabledUseCase, alternateNavigation, (Uri) obj);
            }
        });
        bVar.register(uy.c.MANAGE_DETAILS_SCREEN.getLink(), new Function1() { // from class: com.disney.wdpro.hawkeye.ui.di.deeplink.c
            public final Object invoke(Object obj) {
                return e.l(this.a, context, isEnabledUseCase, (Uri) obj);
            }
        });
        bVar.register(uy.c.ASSIGN_ADMISSION.getLink(), new Function1() { // from class: com.disney.wdpro.hawkeye.ui.di.deeplink.d
            public final Object invoke(Object obj) {
                return e.m(this.a, context, authenticationManager, isEnabledUseCase, (Uri) obj);
            }
        });
        return bVar;
    }
}
