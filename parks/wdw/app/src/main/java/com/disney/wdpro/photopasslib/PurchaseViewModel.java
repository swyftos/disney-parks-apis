package com.disney.wdpro.photopasslib;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.bookingservices.model.Currency;
import com.disney.wdpro.bookingservices.model.PhotopassCheckoutBody;
import com.disney.wdpro.bookingservices.model.PolicyItem;
import com.disney.wdpro.bookingservices.model.Price;
import com.disney.wdpro.commercecheckout.ui.activities.CheckoutLauncher;
import com.disney.wdpro.commercecheckout.ui.config.CheckoutConfig;
import com.disney.wdpro.commercecheckout.ui.config.ExitCtaAction;
import com.disney.wdpro.commercecheckout.ui.factory.ConfirmationPresenterSection;
import com.disney.wdpro.commercecheckout.ui.factory.ReviewAndPurchasePresenterSection;
import com.disney.wdpro.commercecheckout.ui.fragments.AnalyticsConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.ConfirmationConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.WdwCommerceCheckoutResourceProvider;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.model.AccessTokenStatus;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.dto.CBAnalytics;
import com.disney.wdpro.photopass.services.dto.CBCommerceCheckoutConfig;
import com.disney.wdpro.photopass.services.dto.CBConfirmationPurchaseConfig;
import com.disney.wdpro.photopass.services.dto.CBErrorMessage;
import com.disney.wdpro.photopass.services.dto.CBExitPurchaseAnalytics;
import com.disney.wdpro.photopass.services.dto.CBLoadingScreen;
import com.disney.wdpro.photopass.services.dto.CBPurchaseFlow;
import com.disney.wdpro.photopass.services.dto.CBPurchaseScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBReviewPurchaseSections;
import com.disney.wdpro.photopass.services.dto.CBText;
import com.disney.wdpro.photopass.services.model.LexVASDiscountGroupSTD;
import com.disney.wdpro.photopass.services.model.LexVASDiscountGroupSTDNames;
import com.disney.wdpro.photopass.services.model.LexVASDiscountGroupSTDNamesDesc;
import com.disney.wdpro.photopass.services.model.LexVASPoliciesOneHundredConditions;
import com.disney.wdpro.photopass.services.model.LexVASTicket;
import com.disney.wdpro.photopasscommons.ext.m;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.common.ext.PurchaseStringExtKt;
import com.disney.wdpro.photopasslib.lal.loadingscreen.presentation.ui.models.LoadingScreenUIData;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.repository.LexVASManager;
import com.google.common.base.p;
import com.google.common.base.y;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010$\u001a\u00020\u000f2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J-\u0010+\u001a\u00020\u000f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010*\u001a\u00020)2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b.\u0010/J!\u00104\u001a\u00020\u000f2\b\u00101\u001a\u0004\u0018\u0001002\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J-\u00107\u001a\u00020\u000f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010*\u001a\u0002062\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u0002092\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002¢\u0006\u0004\b<\u0010=J\u0011\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010D\u001a\u00020C2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bD\u0010EJ\u001f\u0010G\u001a\u00020F2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\bG\u0010HJ!\u0010I\u001a\u00020'2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020\u000f¢\u0006\u0004\bK\u0010LJ%\u0010M\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bM\u0010NJ\r\u0010P\u001a\u00020O¢\u0006\u0004\bP\u0010QJ\u0015\u0010T\u001a\u00020\u000f2\u0006\u0010S\u001a\u00020R¢\u0006\u0004\bT\u0010UJ\r\u0010V\u001a\u00020\u000f¢\u0006\u0004\bV\u0010LR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010WR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010XR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010YR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010ZR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010[R\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020]0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020R0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010_R\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00130\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010_R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020b0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010_R\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020'0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010_R\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020R0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010_R\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020R0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010_R\u0017\u0010j\u001a\b\u0012\u0004\u0012\u00020]0g8F¢\u0006\u0006\u001a\u0004\bh\u0010iR\u0017\u0010l\u001a\b\u0012\u0004\u0012\u00020R0g8F¢\u0006\u0006\u001a\u0004\bk\u0010iR\u0017\u0010n\u001a\b\u0012\u0004\u0012\u00020\u00130g8F¢\u0006\u0006\u001a\u0004\bm\u0010iR\u0017\u0010o\u001a\b\u0012\u0004\u0012\u00020b0g8F¢\u0006\u0006\u001a\u0004\bM\u0010iR\u0017\u0010q\u001a\b\u0012\u0004\u0012\u00020'0g8F¢\u0006\u0006\u001a\u0004\bp\u0010iR\u0017\u0010s\u001a\b\u0012\u0004\u0012\u00020R0g8F¢\u0006\u0006\u001a\u0004\br\u0010iR\u0017\u0010S\u001a\b\u0012\u0004\u0012\u00020R0g8F¢\u0006\u0006\u001a\u0004\bt\u0010i¨\u0006u"}, d2 = {"Lcom/disney/wdpro/photopasslib/PurchaseViewModel;", "Landroidx/lifecycle/r1;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContextLegacy", "Lcom/disney/wdpro/photopasslib/repository/LexVASManager;", "lexVasManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "oauthManager", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBPurchaseScreenDocument;", "purchaseDocument", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "photoPassServicesConfig", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lcom/disney/wdpro/photopasslib/repository/LexVASManager;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;)V", "", "executeLexVasTicketRequest", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopass/services/model/LexVASTicket;", "state", "manageLexVasResponse", "(Lcom/disney/wdpro/photopasscommons/ext/m;)V", "lexVASTicket", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/bookingservices/model/PhotopassCheckoutBody;", "buildTicketBody", "(Lcom/disney/wdpro/photopass/services/model/LexVASTicket;Landroid/content/Context;)Lcom/disney/wdpro/bookingservices/model/PhotopassCheckoutBody;", "Lcom/disney/wdpro/commercecheckout/ui/fragments/ReviewAndPurchaseConfiguration;", "buildReviewPurchaseConfiguration", "()Lcom/disney/wdpro/commercecheckout/ui/fragments/ReviewAndPurchaseConfiguration;", "Lcom/disney/wdpro/photopass/services/dto/CBReviewPurchaseSections;", "cbReviewPurchaseSections", "Lcom/disney/wdpro/commercecheckout/ui/fragments/ReviewAndPurchaseConfiguration$Builder;", "reviewAndPurchaseConfiguration", "validateAddReviewPurchaseConfig", "(Lcom/disney/wdpro/photopass/services/dto/CBReviewPurchaseSections;Lcom/disney/wdpro/commercecheckout/ui/fragments/ReviewAndPurchaseConfiguration$Builder;)V", "", "", "sectionList", "Lcom/disney/wdpro/commercecheckout/ui/factory/ReviewAndPurchasePresenterSection;", "section", "validateToAddSectionReviewPurchaseConfig", "(Ljava/util/List;Lcom/disney/wdpro/commercecheckout/ui/factory/ReviewAndPurchasePresenterSection;Lcom/disney/wdpro/commercecheckout/ui/fragments/ReviewAndPurchaseConfiguration$Builder;)V", "Lcom/disney/wdpro/commercecheckout/ui/fragments/ConfirmationConfiguration;", "buildConfirmationConfiguration", "()Lcom/disney/wdpro/commercecheckout/ui/fragments/ConfirmationConfiguration;", "Lcom/disney/wdpro/photopass/services/dto/CBConfirmationPurchaseConfig;", "confirmationPurchaseConfig", "Lcom/disney/wdpro/commercecheckout/ui/fragments/ConfirmationConfiguration$Builder;", "confirmationConfigurationBuilder", "validateAddConfirmationPurchaseConfig", "(Lcom/disney/wdpro/photopass/services/dto/CBConfirmationPurchaseConfig;Lcom/disney/wdpro/commercecheckout/ui/fragments/ConfirmationConfiguration$Builder;)V", "Lcom/disney/wdpro/commercecheckout/ui/factory/ConfirmationPresenterSection;", "validateToAddSectionConfirmationConfig", "(Ljava/util/List;Lcom/disney/wdpro/commercecheckout/ui/factory/ConfirmationPresenterSection;Lcom/disney/wdpro/commercecheckout/ui/fragments/ConfirmationConfiguration$Builder;)V", "Lcom/disney/wdpro/commercecheckout/ui/fragments/modules/providers/CommerceCheckoutResourceProvider;", "buildCommerceCheckoutProvider", "(Landroid/content/Context;Lcom/disney/wdpro/photopass/services/model/LexVASTicket;)Lcom/disney/wdpro/commercecheckout/ui/fragments/modules/providers/CommerceCheckoutResourceProvider;", "getLoadingMessages", "()Ljava/util/List;", "Lcom/disney/wdpro/commercecheckout/ui/fragments/AnalyticsConfiguration;", "getAnalyticsConfiguration", "()Lcom/disney/wdpro/commercecheckout/ui/fragments/AnalyticsConfiguration;", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "exitNavigation", "Lcom/disney/wdpro/commercecheckout/ui/config/ExitCtaAction;", "buildExitCtaAction", "(Lcom/disney/wdpro/aligator/IntentNavigationEntry;)Lcom/disney/wdpro/commercecheckout/ui/config/ExitCtaAction;", "Lcom/disney/wdpro/commercecheckout/ui/config/CheckoutConfig;", "buildCheckoutConfig", "(Landroid/content/Context;Lcom/disney/wdpro/photopass/services/model/LexVASTicket;)Lcom/disney/wdpro/commercecheckout/ui/config/CheckoutConfig;", "buildProductString", "(Lcom/disney/wdpro/photopass/services/model/LexVASTicket;Landroid/content/Context;)Ljava/lang/String;", "fetchPurchaseScreenInfo", "()V", "getNativeCheckoutIntent", "(Lcom/disney/wdpro/photopass/services/model/LexVASTicket;Landroid/content/Context;Lcom/disney/wdpro/aligator/IntentNavigationEntry;)V", "Lkotlinx/coroutines/f2;", "fetchLexVasTicket", "()Lkotlinx/coroutines/f2;", "", "logged", "setLogged", "(Z)V", "checkLoginBeforePayment", "Lkotlin/coroutines/CoroutineContext;", "Lcom/disney/wdpro/photopasslib/repository/LexVASManager;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/photopasslib/lal/loadingscreen/presentation/ui/models/LoadingScreenUIData;", "_LoadingScreenUIData", "Landroidx/lifecycle/r0;", "_showLoader", "_lexVasTicket", "Landroid/content/Intent;", "_nativeCheckoutIntent", "_messageFailureLexVasResponse", "_onLoginRequired", "_logged", "Landroidx/lifecycle/m0;", "getLoadingScreenUIData", "()Landroidx/lifecycle/m0;", "loadingScreenUIData", "getShowLoader", "showLoader", "getLexVasTicket", "lexVasTicket", "nativeCheckoutIntent", "getMessageFailureLexVasResponse", "messageFailureLexVasResponse", "getOnLoginRequired", "onLoginRequired", "getLogged", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPurchaseViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PurchaseViewModel.kt\ncom/disney/wdpro/photopasslib/PurchaseViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,319:1\n295#2,2:320\n295#2,2:322\n*S KotlinDebug\n*F\n+ 1 PurchaseViewModel.kt\ncom/disney/wdpro/photopasslib/PurchaseViewModel\n*L\n220#1:320,2\n246#1:322,2\n*E\n"})
public final class PurchaseViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<LoadingScreenUIData> _LoadingScreenUIData;

    @NotNull
    private final r0<LexVASTicket> _lexVasTicket;

    @NotNull
    private final r0<Boolean> _logged;

    @NotNull
    private final r0<String> _messageFailureLexVasResponse;

    @NotNull
    private final r0<Intent> _nativeCheckoutIntent;

    @NotNull
    private final r0<Boolean> _onLoginRequired;

    @NotNull
    private final r0<Boolean> _showLoader;

    @NotNull
    private final CoroutineContext coroutineContextLegacy;

    @NotNull
    private final LexVASManager lexVasManager;

    @NotNull
    private AuthenticationManager oauthManager;

    @NotNull
    private final PhotoPassServicesConfig photoPassServicesConfig;

    @NotNull
    private final CBPhotoPassDocumentRepository<CBPurchaseScreenDocument> purchaseDocument;

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.PurchaseViewModel$checkLoginBeforePayment$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.PurchaseViewModel$checkLoginBeforePayment$1", f = "PurchaseViewModel.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.PurchaseViewModel$checkLoginBeforePayment$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.PurchaseViewModel$checkLoginBeforePayment$1$1", f = "PurchaseViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00001 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ PurchaseViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00001(PurchaseViewModel purchaseViewModel, Continuation<? super C00001> continuation) {
                super(2, continuation);
                this.this$0 = purchaseViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00001(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String authToken = this.this$0.oauthManager.getAuthToken("com.disney.android.guest", this.this$0.oauthManager.getUserSwid(), false);
                AccessTokenStatus accessTokenStatus = this.this$0.oauthManager.getAccessTokenStatus(authToken);
                if (accessTokenStatus == null || !accessTokenStatus.isHighTrust()) {
                    this.this$0._onLoginRequired.postValue(Boxing.boxBoolean(true));
                } else if (y.b(this.this$0.oauthManager.getUserSwid()) && y.b(authToken)) {
                    this.this$0._onLoginRequired.postValue(Boxing.boxBoolean(true));
                } else {
                    this.this$0._onLoginRequired.postValue(Boxing.boxBoolean(false));
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PurchaseViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineContext coroutineContext = PurchaseViewModel.this.coroutineContextLegacy;
                C00001 c00001 = new C00001(PurchaseViewModel.this, null);
                this.label = 1;
                if (i.g(coroutineContext, c00001, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.PurchaseViewModel$executeLexVasTicketRequest$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.PurchaseViewModel$executeLexVasTicketRequest$2", f = "PurchaseViewModel.kt", i = {0}, l = {136}, m = "invokeSuspend", n = {"lexVasTicket"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PurchaseViewModel.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            PurchaseViewModel purchaseViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                w0 w0VarB = i.b(s1.a(PurchaseViewModel.this), PurchaseViewModel.this.coroutineContextLegacy, (kotlinx.coroutines.r0) null, new PurchaseViewModel$executeLexVasTicketRequest$2$lexVasTicket$1(PurchaseViewModel.this, null), 2, (Object) null);
                PurchaseViewModel purchaseViewModel2 = PurchaseViewModel.this;
                this.L$0 = SpillingKt.nullOutSpilledVariable(w0VarB);
                this.L$1 = purchaseViewModel2;
                this.label = 1;
                obj = w0VarB.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                purchaseViewModel = purchaseViewModel2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                purchaseViewModel = (PurchaseViewModel) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            purchaseViewModel.manageLexVasResponse((m) obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.PurchaseViewModel$fetchLexVasTicket$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.PurchaseViewModel$fetchLexVasTicket$1", f = "PurchaseViewModel.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00431 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00431(Continuation<? super C00431> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PurchaseViewModel.this.new C00431(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PurchaseViewModel.this.fetchPurchaseScreenInfo();
                PurchaseViewModel.this._showLoader.setValue(Boxing.boxBoolean(true));
                PurchaseViewModel purchaseViewModel = PurchaseViewModel.this;
                this.label = 1;
                if (purchaseViewModel.executeLexVasTicketRequest(this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public PurchaseViewModel(@NotNull CoroutineContext coroutineContext, @NotNull LexVASManager lexVASManager, @NotNull AuthenticationManager authenticationManager, @NotNull CBPhotoPassDocumentRepository<CBPurchaseScreenDocument> cBPhotoPassDocumentRepository, @NotNull PhotoPassServicesConfig photoPassServicesConfig) {
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContextLegacy");
        Intrinsics.checkNotNullParameter(lexVASManager, "lexVasManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "oauthManager");
        Intrinsics.checkNotNullParameter(cBPhotoPassDocumentRepository, "purchaseDocument");
        Intrinsics.checkNotNullParameter(photoPassServicesConfig, "photoPassServicesConfig");
        this.coroutineContextLegacy = coroutineContext;
        this.lexVasManager = lexVASManager;
        this.oauthManager = authenticationManager;
        this.purchaseDocument = cBPhotoPassDocumentRepository;
        this.photoPassServicesConfig = photoPassServicesConfig;
        this._LoadingScreenUIData = new r0<>();
        this._showLoader = new r0<>();
        this._lexVasTicket = new r0<>();
        this._nativeCheckoutIntent = new r0<>();
        this._messageFailureLexVasResponse = new r0<>();
        this._onLoginRequired = new r0<>();
        this._logged = new r0<>();
    }

    private final CheckoutConfig buildCheckoutConfig(Context context, LexVASTicket lexVASTicket) {
        CheckoutConfig checkoutConfigBuild = new CheckoutConfig.Builder().setReviewAndPurchaseConfiguration(buildReviewPurchaseConfiguration()).setConfirmationConfiguration(buildConfirmationConfiguration()).setCheckoutBody(buildTicketBody(lexVASTicket, context)).setCommerceCheckoutResourceProvider(buildCommerceCheckoutProvider(context, lexVASTicket)).setAnalyticsConfiguration(getAnalyticsConfiguration()).build();
        Intrinsics.checkNotNullExpressionValue(checkoutConfigBuild, "build(...)");
        return checkoutConfigBuild;
    }

    private final CommerceCheckoutResourceProvider buildCommerceCheckoutProvider(Context context, LexVASTicket lexVASTicket) {
        String reviewAndPurchaseTitle;
        String congratulationsSubheader;
        String putchaseButtonText;
        CBPurchaseFlow lalPurchaseFlow;
        CBCommerceCheckoutConfig commerceCheckoutConfig;
        CBPurchaseFlow lalPurchaseFlow2;
        CBCommerceCheckoutConfig commerceCheckoutConfig2;
        String importantDetailsHeader;
        CBPurchaseFlow lalPurchaseFlow3;
        CBCommerceCheckoutConfig commerceCheckoutConfig3;
        Boolean confirmationFinePrintDeltaDefault;
        CBPurchaseFlow lalPurchaseFlow4;
        CBCommerceCheckoutConfig commerceCheckoutConfig4;
        CBPurchaseFlow lalPurchaseFlow5;
        CBCommerceCheckoutConfig commerceCheckoutConfig5;
        Boolean showDeliveryMethodDescription;
        CBPurchaseFlow lalPurchaseFlow6;
        CBCommerceCheckoutConfig commerceCheckoutConfig6;
        CBPurchaseFlow lalPurchaseFlow7;
        CBCommerceCheckoutConfig commerceCheckoutConfig7;
        CBPurchaseFlow lalPurchaseFlow8;
        CBCommerceCheckoutConfig commerceCheckoutConfig8;
        Boolean showRefundableDisclaimer;
        LexVASDiscountGroupSTDNamesDesc wdproMobileSubCaption;
        LexVASDiscountGroupSTDNamesDesc wdproMobileCaption;
        LexVASDiscountGroupSTDNamesDesc wdproMobileName;
        CBPurchaseFlow lalPurchaseFlow9;
        CBCommerceCheckoutConfig commerceCheckoutConfig9;
        LexVASDiscountGroupSTD lexVASDiscountGroupSTD = (LexVASDiscountGroupSTD) CollectionsKt.firstOrNull(lexVASTicket.getDiscountGroups().getSTD_GST());
        String termsAndConditionsCheck = null;
        LexVASDiscountGroupSTDNames names = lexVASDiscountGroupSTD != null ? lexVASDiscountGroupSTD.getNames() : null;
        CommerceCheckoutResourceProvider.Builder commerceResourceProvider = WdwCommerceCheckoutResourceProvider.getCommerceResourceProvider(context);
        CBPurchaseScreenDocument document = this.purchaseDocument.getDocument();
        String str = "";
        if (document == null || (lalPurchaseFlow9 = document.getLalPurchaseFlow()) == null || (commerceCheckoutConfig9 = lalPurchaseFlow9.getCommerceCheckoutConfig()) == null || (reviewAndPurchaseTitle = commerceCheckoutConfig9.getReviewAndPurchaseTitle()) == null) {
            reviewAndPurchaseTitle = "";
        }
        CommerceCheckoutResourceProvider.Builder photopassSummaryDescription = commerceResourceProvider.setReviewAndPurchaseTitle(reviewAndPurchaseTitle).setPhotopassSummaryTitle((names == null || (wdproMobileName = names.getWdproMobileName()) == null) ? null : wdproMobileName.getText()).setPhotopassSummaryTagline((names == null || (wdproMobileCaption = names.getWdproMobileCaption()) == null) ? null : wdproMobileCaption.getText()).setPhotopassSummaryDescription((names == null || (wdproMobileSubCaption = names.getWdproMobileSubCaption()) == null) ? null : wdproMobileSubCaption.getText());
        CBPurchaseScreenDocument document2 = this.purchaseDocument.getDocument();
        CommerceCheckoutResourceProvider.Builder showRefundableDisclaimer2 = photopassSummaryDescription.setShowRefundableDisclaimer((document2 == null || (lalPurchaseFlow8 = document2.getLalPurchaseFlow()) == null || (commerceCheckoutConfig8 = lalPurchaseFlow8.getCommerceCheckoutConfig()) == null || (showRefundableDisclaimer = commerceCheckoutConfig8.getShowRefundableDisclaimer()) == null) ? false : showRefundableDisclaimer.booleanValue());
        CBPurchaseScreenDocument document3 = this.purchaseDocument.getDocument();
        String congratulationsText = (document3 == null || (lalPurchaseFlow7 = document3.getLalPurchaseFlow()) == null || (commerceCheckoutConfig7 = lalPurchaseFlow7.getCommerceCheckoutConfig()) == null) ? null : commerceCheckoutConfig7.getCongratulationsText();
        CommerceCheckoutResourceProvider.Builder congratulationsText2 = showRefundableDisclaimer2.setCongratulationsText(congratulationsText + PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(context.getString(R.string.purchase_extra_text)));
        CBPurchaseScreenDocument document4 = this.purchaseDocument.getDocument();
        if (document4 == null || (lalPurchaseFlow6 = document4.getLalPurchaseFlow()) == null || (commerceCheckoutConfig6 = lalPurchaseFlow6.getCommerceCheckoutConfig()) == null || (congratulationsSubheader = commerceCheckoutConfig6.getCongratulationsSubheader()) == null) {
            congratulationsSubheader = "";
        }
        CommerceCheckoutResourceProvider.Builder congratulationsSubheader2 = congratulationsText2.setCongratulationsSubheader(congratulationsSubheader);
        CBPurchaseScreenDocument document5 = this.purchaseDocument.getDocument();
        boolean zBooleanValue = true;
        CommerceCheckoutResourceProvider.Builder showDeliveryMethodDescription2 = congratulationsSubheader2.setShowDeliveryMethodDescription((document5 == null || (lalPurchaseFlow5 = document5.getLalPurchaseFlow()) == null || (commerceCheckoutConfig5 = lalPurchaseFlow5.getCommerceCheckoutConfig()) == null || (showDeliveryMethodDescription = commerceCheckoutConfig5.getShowDeliveryMethodDescription()) == null) ? true : showDeliveryMethodDescription.booleanValue());
        CBPurchaseScreenDocument document6 = this.purchaseDocument.getDocument();
        if (document6 == null || (lalPurchaseFlow4 = document6.getLalPurchaseFlow()) == null || (commerceCheckoutConfig4 = lalPurchaseFlow4.getCommerceCheckoutConfig()) == null || (putchaseButtonText = commerceCheckoutConfig4.getPutchaseButtonText()) == null) {
            putchaseButtonText = "";
        }
        CommerceCheckoutResourceProvider.Builder purchaseButtonText = showDeliveryMethodDescription2.setPurchaseButtonText(putchaseButtonText);
        CBPurchaseScreenDocument document7 = this.purchaseDocument.getDocument();
        if (document7 != null && (lalPurchaseFlow3 = document7.getLalPurchaseFlow()) != null && (commerceCheckoutConfig3 = lalPurchaseFlow3.getCommerceCheckoutConfig()) != null && (confirmationFinePrintDeltaDefault = commerceCheckoutConfig3.getConfirmationFinePrintDeltaDefault()) != null) {
            zBooleanValue = confirmationFinePrintDeltaDefault.booleanValue();
        }
        CommerceCheckoutResourceProvider.Builder loadingMessages = purchaseButtonText.setConfirmationFinePrintDeltaDefault(zBooleanValue).setLoadingMessages(getLoadingMessages());
        CBPurchaseScreenDocument document8 = this.purchaseDocument.getDocument();
        if (document8 != null && (lalPurchaseFlow2 = document8.getLalPurchaseFlow()) != null && (commerceCheckoutConfig2 = lalPurchaseFlow2.getCommerceCheckoutConfig()) != null && (importantDetailsHeader = commerceCheckoutConfig2.getImportantDetailsHeader()) != null) {
            str = importantDetailsHeader;
        }
        CommerceCheckoutResourceProvider.Builder importantDetailsHeader2 = loadingMessages.setImportantDetailsHeader(str);
        CBPurchaseScreenDocument document9 = this.purchaseDocument.getDocument();
        if (document9 != null && (lalPurchaseFlow = document9.getLalPurchaseFlow()) != null && (commerceCheckoutConfig = lalPurchaseFlow.getCommerceCheckoutConfig()) != null) {
            termsAndConditionsCheck = commerceCheckoutConfig.getTermsAndConditionsCheck();
        }
        CommerceCheckoutResourceProvider commerceCheckoutResourceProviderBuild = importantDetailsHeader2.setTermsAndConditionsCheck(termsAndConditionsCheck + PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(context.getString(R.string.purchase_extra_text))).build();
        Intrinsics.checkNotNullExpressionValue(commerceCheckoutResourceProviderBuild, "build(...)");
        return commerceCheckoutResourceProviderBuild;
    }

    private final ConfirmationConfiguration buildConfirmationConfiguration() {
        List<String> listEmptyList;
        CBPurchaseFlow lalPurchaseFlow;
        CBCommerceCheckoutConfig commerceCheckoutConfig;
        CBPurchaseFlow lalPurchaseFlow2;
        CBCommerceCheckoutConfig commerceCheckoutConfig2;
        CBConfirmationPurchaseConfig confirmationPurchaseConfig;
        CBPurchaseScreenDocument document = this.purchaseDocument.getDocument();
        if (document == null || (lalPurchaseFlow2 = document.getLalPurchaseFlow()) == null || (commerceCheckoutConfig2 = lalPurchaseFlow2.getCommerceCheckoutConfig()) == null || (confirmationPurchaseConfig = commerceCheckoutConfig2.getConfirmationPurchaseConfig()) == null || (listEmptyList = confirmationPurchaseConfig.getConfirmationSections()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        ConfirmationConfiguration.Builder builder = new ConfirmationConfiguration.Builder();
        validateToAddSectionConfirmationConfig(listEmptyList, ConfirmationPresenterSection.PHOTOPASS_SUMMARY, builder);
        validateToAddSectionConfirmationConfig(listEmptyList, ConfirmationPresenterSection.ORDER_PENDING, builder);
        validateToAddSectionConfirmationConfig(listEmptyList, ConfirmationPresenterSection.CONGRATULATIONS, builder);
        validateToAddSectionConfirmationConfig(listEmptyList, ConfirmationPresenterSection.TICKET_INSTRUCTIONS, builder);
        validateToAddSectionConfirmationConfig(listEmptyList, ConfirmationPresenterSection.PRICE_AND_PAYMENT_INFO, builder);
        validateToAddSectionConfirmationConfig(listEmptyList, ConfirmationPresenterSection.LEAVE_A_LEGACY_EXIT_CTA, builder);
        CBPurchaseScreenDocument document2 = this.purchaseDocument.getDocument();
        validateAddConfirmationPurchaseConfig((document2 == null || (lalPurchaseFlow = document2.getLalPurchaseFlow()) == null || (commerceCheckoutConfig = lalPurchaseFlow.getCommerceCheckoutConfig()) == null) ? null : commerceCheckoutConfig.getConfirmationPurchaseConfig(), builder);
        ConfirmationConfiguration confirmationConfigurationBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(confirmationConfigurationBuild, "build(...)");
        return confirmationConfigurationBuild;
    }

    private final ExitCtaAction buildExitCtaAction(IntentNavigationEntry exitNavigation) {
        String action;
        CBExitPurchaseAnalytics exitPurchaseCTA;
        CBAnalytics analytics;
        ExitCtaAction.Builder builder = new ExitCtaAction.Builder();
        CBPurchaseScreenDocument document = this.purchaseDocument.getDocument();
        if (document == null || (exitPurchaseCTA = document.getExitPurchaseCTA()) == null || (analytics = exitPurchaseCTA.getAnalytics()) == null || (action = analytics.getAction()) == null) {
            action = AnalyticsTrackActions.ACTION_LEAVE_MEMORY;
        }
        ExitCtaAction exitCtaActionBuild = builder.setActionForAnalytics(action).setNavigationEntry(exitNavigation).build();
        Intrinsics.checkNotNullExpressionValue(exitCtaActionBuild, "build(...)");
        return exitCtaActionBuild;
    }

    private final String buildProductString(LexVASTicket lexVASTicket, Context context) {
        StringBuilder sb = new StringBuilder();
        if (lexVASTicket != null && !lexVASTicket.getDiscountGroups().getSTD_GST().isEmpty()) {
            LexVASDiscountGroupSTD lexVASDiscountGroupSTD = (LexVASDiscountGroupSTD) lexVASTicket.getDiscountGroups().getSTD_GST().get(0);
            p pVarE = p.e(new Price(Currency.USD, new BigDecimal(String.valueOf(lexVASDiscountGroupSTD.getTotal()))));
            Intrinsics.checkNotNullExpressionValue(pVarE, "of(...)");
            int size = lexVASTicket.getDiscountGroups().getSTD_GST().size();
            String allAgesATSCode = PurchaseStringExtKt.getAllAgesATSCode(lexVASDiscountGroupSTD);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = context.getString(R.string.purchase_product_string_analytics_value_format);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{allAgesATSCode, Integer.valueOf(size), ((Price) pVarE.c()).getValue()}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    private final ReviewAndPurchaseConfiguration buildReviewPurchaseConfiguration() {
        List<String> listEmptyList;
        CBPurchaseFlow lalPurchaseFlow;
        CBCommerceCheckoutConfig commerceCheckoutConfig;
        CBPurchaseFlow lalPurchaseFlow2;
        CBCommerceCheckoutConfig commerceCheckoutConfig2;
        CBReviewPurchaseSections reviewPurchaseConfig;
        Boolean withResidencyValidation;
        CBPurchaseFlow lalPurchaseFlow3;
        CBCommerceCheckoutConfig commerceCheckoutConfig3;
        CBReviewPurchaseSections reviewPurchaseConfig2;
        Boolean withAssignTickets;
        CBPurchaseFlow lalPurchaseFlow4;
        CBCommerceCheckoutConfig commerceCheckoutConfig4;
        CBReviewPurchaseSections reviewPurchaseConfig3;
        CBPurchaseScreenDocument document = this.purchaseDocument.getDocument();
        if (document == null || (lalPurchaseFlow4 = document.getLalPurchaseFlow()) == null || (commerceCheckoutConfig4 = lalPurchaseFlow4.getCommerceCheckoutConfig()) == null || (reviewPurchaseConfig3 = commerceCheckoutConfig4.getReviewPurchaseConfig()) == null || (listEmptyList = reviewPurchaseConfig3.getReviewPurchaseSections()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        ReviewAndPurchaseConfiguration.Builder builder = new ReviewAndPurchaseConfiguration.Builder();
        CBPurchaseScreenDocument document2 = this.purchaseDocument.getDocument();
        boolean zBooleanValue = true;
        builder.withAssignTickets((document2 == null || (lalPurchaseFlow3 = document2.getLalPurchaseFlow()) == null || (commerceCheckoutConfig3 = lalPurchaseFlow3.getCommerceCheckoutConfig()) == null || (reviewPurchaseConfig2 = commerceCheckoutConfig3.getReviewPurchaseConfig()) == null || (withAssignTickets = reviewPurchaseConfig2.getWithAssignTickets()) == null) ? true : withAssignTickets.booleanValue());
        CBPurchaseScreenDocument document3 = this.purchaseDocument.getDocument();
        if (document3 != null && (lalPurchaseFlow2 = document3.getLalPurchaseFlow()) != null && (commerceCheckoutConfig2 = lalPurchaseFlow2.getCommerceCheckoutConfig()) != null && (reviewPurchaseConfig = commerceCheckoutConfig2.getReviewPurchaseConfig()) != null && (withResidencyValidation = reviewPurchaseConfig.getWithResidencyValidation()) != null) {
            zBooleanValue = withResidencyValidation.booleanValue();
        }
        builder.withResidencyValidation(zBooleanValue);
        validateToAddSectionReviewPurchaseConfig(listEmptyList, ReviewAndPurchasePresenterSection.PHOTOPASS_SUMMARY, builder);
        validateToAddSectionReviewPurchaseConfig(listEmptyList, ReviewAndPurchasePresenterSection.PAYMENT_WIDGET, builder);
        validateToAddSectionReviewPurchaseConfig(listEmptyList, ReviewAndPurchasePresenterSection.TOTAL, builder);
        CBPurchaseScreenDocument document4 = this.purchaseDocument.getDocument();
        validateAddReviewPurchaseConfig((document4 == null || (lalPurchaseFlow = document4.getLalPurchaseFlow()) == null || (commerceCheckoutConfig = lalPurchaseFlow.getCommerceCheckoutConfig()) == null) ? null : commerceCheckoutConfig.getReviewPurchaseConfig(), builder);
        ReviewAndPurchaseConfiguration reviewAndPurchaseConfigurationBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(reviewAndPurchaseConfigurationBuild, "build(...)");
        return reviewAndPurchaseConfigurationBuild;
    }

    private final PhotopassCheckoutBody buildTicketBody(LexVASTicket lexVASTicket, Context context) {
        LexVASDiscountGroupSTD lexVASDiscountGroupSTD = (LexVASDiscountGroupSTD) lexVASTicket.getDiscountGroups().getSTD_GST().get(0);
        LexVASPoliciesOneHundredConditions disneyMemoryProductMobilePolicy = lexVASTicket.getPolicies().getDisneyMemoryProductMobilePolicy();
        PolicyItem policyItem = new PolicyItem(disneyMemoryProductMobilePolicy.getName(), disneyMemoryProductMobilePolicy.getDescriptions().getDisneyMemoryProductMobileDescription().getText(), CollectionsKt.emptyList());
        String contextId = this.photoPassServicesConfig.getParkAffiliation().getContextId();
        String productInstanceId = lexVASDiscountGroupSTD.getProductInstanceId();
        Intrinsics.checkNotNull(contextId);
        String category = lexVASTicket.getCategory();
        Currency currency = Currency.USD;
        PhotopassCheckoutBody.TicketOrderItem ticketOrderItem = new PhotopassCheckoutBody.TicketOrderItem(productInstanceId, contextId, category, (String) null, new Price(currency, new BigDecimal(String.valueOf(lexVASDiscountGroupSTD.getTotal()))), new Price(currency, new BigDecimal(String.valueOf(lexVASDiscountGroupSTD.getTax()))), CollectionsKt.listOf(policyItem));
        PhotopassCheckoutBody.AnalyticsContextData analyticsContextData = new PhotopassCheckoutBody.AnalyticsContextData(buildProductString(lexVASTicket, context), new HashMap(), new HashMap());
        String storeId = this.photoPassServicesConfig.getParkAffiliation().getStoreId();
        String destinationId = lexVASTicket.getDestinationId();
        Intrinsics.checkNotNull(storeId);
        return new PhotopassCheckoutBody(destinationId, false, storeId, CollectionsKt.listOf(ticketOrderItem), analyticsContextData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object executeLexVasTicketRequest(Continuation<? super Unit> continuation) {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass2(null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    private final AnalyticsConfiguration getAnalyticsConfiguration() {
        String str;
        CBExitPurchaseAnalytics exitPurchaseCTA;
        CBAnalytics analytics;
        Map data;
        CBPurchaseScreenDocument document = this.purchaseDocument.getDocument();
        if (document == null || (exitPurchaseCTA = document.getExitPurchaseCTA()) == null || (analytics = exitPurchaseCTA.getAnalytics()) == null || (data = analytics.getData()) == null || (str = (String) data.get("link.category")) == null) {
            str = AnalyticsTrackActions.PHOTOPASS_AR_PLUS;
        }
        return new AnalyticsConfiguration(str, "content/photopass/ARplus/Legacy/", false);
    }

    private final List<String> getLoadingMessages() {
        String loadingMessageTextPurchasing;
        CBPurchaseFlow lalPurchaseFlow;
        CBCommerceCheckoutConfig commerceCheckoutConfig;
        String loadingMessageVerifyingOrder;
        CBPurchaseFlow lalPurchaseFlow2;
        CBCommerceCheckoutConfig commerceCheckoutConfig2;
        ArrayList arrayList = new ArrayList();
        CBPurchaseScreenDocument document = this.purchaseDocument.getDocument();
        String str = "";
        if (document == null || (lalPurchaseFlow2 = document.getLalPurchaseFlow()) == null || (commerceCheckoutConfig2 = lalPurchaseFlow2.getCommerceCheckoutConfig()) == null || (loadingMessageTextPurchasing = commerceCheckoutConfig2.getLoadingMessageTextPurchasing()) == null) {
            loadingMessageTextPurchasing = "";
        }
        arrayList.add(loadingMessageTextPurchasing);
        CBPurchaseScreenDocument document2 = this.purchaseDocument.getDocument();
        if (document2 != null && (lalPurchaseFlow = document2.getLalPurchaseFlow()) != null && (commerceCheckoutConfig = lalPurchaseFlow.getCommerceCheckoutConfig()) != null && (loadingMessageVerifyingOrder = commerceCheckoutConfig.getLoadingMessageVerifyingOrder()) != null) {
            str = loadingMessageVerifyingOrder;
        }
        arrayList.add(str);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void manageLexVasResponse(m<LexVASTicket> state) {
        if (state instanceof m.c) {
            this._lexVasTicket.postValue((LexVASTicket) ((m.c) state).a());
            return;
        }
        if (state instanceof m.a) {
            m.a aVar = (m.a) state;
            Throwable thA = aVar.a();
            if (thA != null) {
                thA.getMessage();
            }
            this._showLoader.setValue(Boolean.FALSE);
            r0<String> r0Var = this._messageFailureLexVasResponse;
            Throwable thA2 = aVar.a();
            r0Var.setValue(thA2 != null ? thA2.getMessage() : null);
        }
    }

    private final void validateAddConfirmationPurchaseConfig(CBConfirmationPurchaseConfig confirmationPurchaseConfig, ConfirmationConfiguration.Builder confirmationConfigurationBuilder) {
        if (confirmationPurchaseConfig != null ? Intrinsics.areEqual(confirmationPurchaseConfig.getWithResetEntryPoint(), Boolean.TRUE) : false) {
            confirmationConfigurationBuilder.withResetEntryPoint();
        }
    }

    private final void validateAddReviewPurchaseConfig(CBReviewPurchaseSections cbReviewPurchaseSections, ReviewAndPurchaseConfiguration.Builder reviewAndPurchaseConfiguration) {
        if (cbReviewPurchaseSections != null ? Intrinsics.areEqual(cbReviewPurchaseSections.getWithResetEntryPoint(), Boolean.TRUE) : false) {
            reviewAndPurchaseConfiguration.withResetEntryPoint();
        }
        if (cbReviewPurchaseSections != null ? Intrinsics.areEqual(cbReviewPurchaseSections.getWithResetFlowEnabled(), Boolean.TRUE) : false) {
            reviewAndPurchaseConfiguration.withResetFlowEnabled();
        }
        if (cbReviewPurchaseSections != null ? Intrinsics.areEqual(cbReviewPurchaseSections.getWithErrorBannerRetryButton(), Boolean.TRUE) : false) {
            reviewAndPurchaseConfiguration.withErrorBannerRetryButton();
        }
    }

    private final void validateToAddSectionConfirmationConfig(List<String> sectionList, ConfirmationPresenterSection section, ConfirmationConfiguration.Builder confirmationConfigurationBuilder) {
        Object next;
        Iterator<T> it = sectionList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual((String) next, section.name()));
        CharSequence charSequence = (CharSequence) next;
        if (charSequence == null || StringsKt.isBlank(charSequence)) {
            return;
        }
        confirmationConfigurationBuilder.addSection(section);
    }

    private final void validateToAddSectionReviewPurchaseConfig(List<String> sectionList, ReviewAndPurchasePresenterSection section, ReviewAndPurchaseConfiguration.Builder reviewAndPurchaseConfiguration) {
        Object next;
        Iterator<T> it = sectionList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual((String) next, section.name()));
        CharSequence charSequence = (CharSequence) next;
        if (charSequence == null || StringsKt.isBlank(charSequence)) {
            return;
        }
        reviewAndPurchaseConfiguration.addSection(section);
    }

    public final void checkLoginBeforePayment() {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @NotNull
    public final f2 fetchLexVasTicket() {
        return i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00431(null), 3, (Object) null);
    }

    public final void fetchPurchaseScreenInfo() {
        CBLoadingScreen loadingScreen;
        CBErrorMessage errorMessage;
        CBLoadingScreen loadingScreen2;
        CBPurchaseScreenDocument document = this.purchaseDocument.getDocument();
        if (document != null) {
            r0<LoadingScreenUIData> r0Var = this._LoadingScreenUIData;
            CBPurchaseFlow lalPurchaseFlow = document.getLalPurchaseFlow();
            CBText body = null;
            CBText title = (lalPurchaseFlow == null || (loadingScreen2 = lalPurchaseFlow.getLoadingScreen()) == null) ? null : loadingScreen2.getTitle();
            CBPurchaseFlow lalPurchaseFlow2 = document.getLalPurchaseFlow();
            if (lalPurchaseFlow2 != null && (loadingScreen = lalPurchaseFlow2.getLoadingScreen()) != null && (errorMessage = loadingScreen.getErrorMessage()) != null) {
                body = errorMessage.getBody();
            }
            r0Var.setValue(new LoadingScreenUIData(title, body));
        }
    }

    @NotNull
    public final m0<LexVASTicket> getLexVasTicket() {
        return this._lexVasTicket;
    }

    @NotNull
    public final m0<LoadingScreenUIData> getLoadingScreenUIData() {
        return this._LoadingScreenUIData;
    }

    @NotNull
    public final m0<Boolean> getLogged() {
        return this._logged;
    }

    @NotNull
    public final m0<String> getMessageFailureLexVasResponse() {
        return this._messageFailureLexVasResponse;
    }

    @NotNull
    public final m0<Intent> getNativeCheckoutIntent() {
        return this._nativeCheckoutIntent;
    }

    @NotNull
    public final m0<Boolean> getOnLoginRequired() {
        return this._onLoginRequired;
    }

    @NotNull
    public final m0<Boolean> getShowLoader() {
        return this._showLoader;
    }

    public final void setLogged(boolean logged) {
        this._logged.setValue(Boolean.valueOf(logged));
    }

    public final void getNativeCheckoutIntent(@NotNull LexVASTicket lexVASTicket, @NotNull Context context, @NotNull IntentNavigationEntry exitNavigation) {
        Intrinsics.checkNotNullParameter(lexVASTicket, "lexVASTicket");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(exitNavigation, "exitNavigation");
        this._showLoader.setValue(Boolean.FALSE);
        this._nativeCheckoutIntent.setValue(new CheckoutLauncher(context, buildCheckoutConfig(context, lexVASTicket), buildExitCtaAction(exitNavigation)).buildCheckoutIntent());
    }
}
