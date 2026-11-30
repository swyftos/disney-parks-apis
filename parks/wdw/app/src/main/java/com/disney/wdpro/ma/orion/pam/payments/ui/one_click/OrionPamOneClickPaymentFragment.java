package com.disney.wdpro.ma.orion.pam.payments.ui.one_click;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.f0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporter;
import com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporterImpl;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickPaymentScreenContent;
import com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentBtnFeedViewModel;
import com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentsActivityEventsListenerFragment;
import com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentsSheetActivity;
import com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentsSheetActivityKt;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.button.OrionPamPaymentBtnFragment;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.common.OrionPamOneClickCommonDialog;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di.OrionPamOneClickFragmentSubComponent;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di.OrionPamOneClickPaymentFragmentModule;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di.OrionPamOneClickPaymentViewsModule;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.legal.OrionPamOneClickLegalViewModel;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.CustomNestedScrollView;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.OrionPamOneClickCheckoutViewWrapper;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.OrionPamOneClickInlineLoaderViewWrapper;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.legal.OrionPamOneClickLegalTermsViewWrapper;
import com.disney.wdpro.ma.orion.payments.R;
import com.disney.wdpro.ma.orion.payments.pam.databinding.FragmentOrionPamOneClickPaymentBinding;
import com.disney.wdpro.ma.orion.payments.pam.databinding.LayoutOrionPamOneClickCheckoutBinding;
import com.disney.wdpro.ma.orion.payments.pam.databinding.LayoutOrionPamOneClickCheckoutScreenBinding;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.extensions.MATextViewExtensions;
import com.disney.wdpro.ma.view_commons.modal.MABottomSheetActivity;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0086\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u0000 £\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002£\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\u0006J-\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u00020\u00072\u0006\u0010)\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b,\u0010\u0006J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0007H\u0016¢\u0006\u0004\b0\u0010\u0006J\u000f\u00101\u001a\u00020\u0007H\u0016¢\u0006\u0004\b1\u0010\u0006J\u000f\u00102\u001a\u00020\u0007H\u0016¢\u0006\u0004\b2\u0010\u0006J\u0017\u00105\u001a\u00020\u00072\u0006\u00104\u001a\u000203H\u0007¢\u0006\u0004\b5\u00106R(\u00109\u001a\b\u0012\u0004\u0012\u000208078\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001b\u0010C\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR(\u0010E\u001a\b\u0012\u0004\u0012\u00020D078\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bE\u0010:\u001a\u0004\bF\u0010<\"\u0004\bG\u0010>R\u001b\u0010K\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010@\u001a\u0004\bI\u0010JR\"\u0010M\u001a\u00020L8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010T\u001a\u00020S8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010[\u001a\u00020Z8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010b\u001a\u00020a8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010i\u001a\u00020h8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010p\u001a\u00020o8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\"\u0010w\u001a\u00020v8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R&\u0010~\u001a\u00020}8\u0000@\u0000X\u0081.¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R*\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001a\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001c\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001c\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001c\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001c\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001c\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0018\u0010\u009f\u0001\u001a\u00030\u0091\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0018\u0010¢\u0001\u001a\u00030\u0094\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b \u0001\u0010¡\u0001¨\u0006¤\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickPaymentFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/view_commons/extensions/MATextViewExtensions;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsActivityEventsListenerFragment;", "Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$MABottomSheetDismissListener;", "<init>", "()V", "", "initViews", "injectDependencies", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetConfiguration;", "paymentConfig", "initViewModel", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetConfiguration;)V", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$OneClickPaymentEvent;", "event", "handleOneClickPaymentEvent", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$OneClickPaymentEvent;)V", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState;", "state", "handleState", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState;)V", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getFallbackErrorIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$LoadedState;", "populateCheckoutView", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$LoadedState;)V", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$VMTimerState;", "handleTimerState", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$VMTimerState;)V", "bookingFailureDialogAction", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsActivityEventsListenerFragment$BackResult;", "onBackPressed", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsActivityEventsListenerFragment$BackResult;", "onBottomSheetDismissed", "onResume", "onPause", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginDataEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$orion_pam_payments_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_pam_payments_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "oneClickViewModel$delegate", "Lkotlin/Lazy;", "getOneClickViewModel", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel;", "oneClickViewModel", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/legal/OrionPamOneClickLegalViewModel;", "legalTermsViewModelFactory", "getLegalTermsViewModelFactory$orion_pam_payments_release", "setLegalTermsViewModelFactory$orion_pam_payments_release", "legalTermsViewModel$delegate", "getLegalTermsViewModel", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/legal/OrionPamOneClickLegalViewModel;", "legalTermsViewModel", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/button/OrionPamPaymentBtnFragment;", "paymentBtnFragment", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/button/OrionPamPaymentBtnFragment;", "getPaymentBtnFragment$orion_pam_payments_release", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/button/OrionPamPaymentBtnFragment;", "setPaymentBtnFragment$orion_pam_payments_release", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/button/OrionPamPaymentBtnFragment;)V", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/view/OrionPamOneClickCheckoutViewWrapper;", "checkoutView", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/view/OrionPamOneClickCheckoutViewWrapper;", "getCheckoutView$orion_pam_payments_release", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/view/OrionPamOneClickCheckoutViewWrapper;", "setCheckoutView$orion_pam_payments_release", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/view/OrionPamOneClickCheckoutViewWrapper;)V", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/view/OrionPamOneClickInlineLoaderViewWrapper;", "inlineLoaderView", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/view/OrionPamOneClickInlineLoaderViewWrapper;", "getInlineLoaderView$orion_pam_payments_release", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/view/OrionPamOneClickInlineLoaderViewWrapper;", "setInlineLoaderView$orion_pam_payments_release", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/view/OrionPamOneClickInlineLoaderViewWrapper;)V", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/view/legal/OrionPamOneClickLegalTermsViewWrapper;", "legalTermsView", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/view/legal/OrionPamOneClickLegalTermsViewWrapper;", "getLegalTermsView$orion_pam_payments_release", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/view/legal/OrionPamOneClickLegalTermsViewWrapper;", "setLegalTermsView$orion_pam_payments_release", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/view/legal/OrionPamOneClickLegalTermsViewWrapper;)V", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine;", "transitionStateMachine", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine;", "getTransitionStateMachine$orion_pam_payments_release", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine;", "setTransitionStateMachine$orion_pam_payments_release", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine;)V", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/squareup/otto/StickyEventBus;", "getBus$orion_pam_payments_release", "()Lcom/squareup/otto/StickyEventBus;", "setBus$orion_pam_payments_release", "(Lcom/squareup/otto/StickyEventBus;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "universalCheckoutDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "getUniversalCheckoutDataManager$orion_pam_payments_release", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "setUniversalCheckoutDataManager$orion_pam_payments_release", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter;", "orionPamNewRelicReporter", "Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter;", "getOrionPamNewRelicReporter$orion_pam_payments_release", "()Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter;", "setOrionPamNewRelicReporter$orion_pam_payments_release", "(Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter;)V", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager$orion_pam_payments_release", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "setAuthenticationManager$orion_pam_payments_release", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel;", "paymentFeedViewModel", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel;", "Landroidx/fragment/app/l;", "currentDialog", "Landroidx/fragment/app/l;", "Lcom/disney/wdpro/ma/orion/payments/pam/databinding/FragmentOrionPamOneClickPaymentBinding;", "_binding", "Lcom/disney/wdpro/ma/orion/payments/pam/databinding/FragmentOrionPamOneClickPaymentBinding;", "Lcom/disney/wdpro/ma/orion/payments/pam/databinding/LayoutOrionPamOneClickCheckoutScreenBinding;", "_layoutBinding", "Lcom/disney/wdpro/ma/orion/payments/pam/databinding/LayoutOrionPamOneClickCheckoutScreenBinding;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/SupportedCardList;", "cards", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/SupportedCardList;", "", "newRelicOrderId", "Ljava/lang/String;", "getBinding", "()Lcom/disney/wdpro/ma/orion/payments/pam/databinding/FragmentOrionPamOneClickPaymentBinding;", "binding", "getLayoutBinding", "()Lcom/disney/wdpro/ma/orion/payments/pam/databinding/LayoutOrionPamOneClickCheckoutScreenBinding;", "layoutBinding", "Companion", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionPamOneClickPaymentFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamOneClickPaymentFragment.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickPaymentFragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 6 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,580:1\n9#2,4:581\n257#3,2:585\n257#3,2:587\n257#3,2:589\n257#3,2:591\n257#3,2:593\n257#3,2:595\n1#4:597\n10#5,3:598\n13#5:602\n10#5,3:603\n13#5:607\n10#6:601\n10#6:606\n*S KotlinDebug\n*F\n+ 1 OrionPamOneClickPaymentFragment.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickPaymentFragment\n*L\n164#1:581,4\n279#1:585,2\n289#1:587,2\n317#1:589,2\n349#1:591,2\n381#1:593,2\n382#1:595,2\n102#1:598,3\n102#1:602\n109#1:603,3\n109#1:607\n102#1:601\n109#1:606\n*E\n"})
public final class OrionPamOneClickPaymentFragment extends Fragment implements MATextViewExtensions, OrionPamPaymentsActivityEventsListenerFragment, MABottomSheetActivity.MABottomSheetDismissListener, TraceFieldInterface {

    @NotNull
    private static final String CREDIT_CARD = "Credit Card";

    @NotNull
    private static final String DPAY_FRAGMENT_TAG = "DPAY_FRAGMENT_TAG";

    @NotNull
    private static final String PAYMENTS = "Payments";

    @NotNull
    public static final String PAYMENT_SHEET_RESULT_BOOKING_FAILURE = "PAYMENT_SHEET_RESULT_BOOKING_FAILURE";

    @NotNull
    public static final String PAYMENT_SHEET_RESULT_TIMER_EXPIRED = "PAYMENT_SHEET_RESULT_TIMER_EXPIRED";

    @NotNull
    private static final String REDEMPTION = "Redemption Card";

    @NotNull
    public static final String TAG = "ONCE_CLICK_PAYMENT";

    @NotNull
    private static final String TIMER_DIALOG_TAG = "TIMER_DIALOG_TAG";

    @Nullable
    private FragmentOrionPamOneClickPaymentBinding _binding;

    @Nullable
    private LayoutOrionPamOneClickCheckoutScreenBinding _layoutBinding;
    public Trace _nr_trace;

    @Inject
    public AuthenticationManager authenticationManager;

    @Inject
    public StickyEventBus bus;

    @Nullable
    private SupportedCardList cards;

    @Inject
    public OrionPamOneClickCheckoutViewWrapper checkoutView;

    @Nullable
    private androidx.fragment.app.l currentDialog;

    @Inject
    public OrionPamOneClickInlineLoaderViewWrapper inlineLoaderView;

    @Inject
    public OrionPamOneClickLegalTermsViewWrapper legalTermsView;

    @Inject
    public MAViewModelFactory<OrionPamOneClickLegalViewModel> legalTermsViewModelFactory;

    @Nullable
    private String newRelicOrderId;

    @Inject
    public OrionPamNewRelicReporter orionPamNewRelicReporter;

    @Inject
    public OrionPamPaymentBtnFragment paymentBtnFragment;
    private OrionPamPaymentBtnFeedViewModel paymentFeedViewModel;

    @Inject
    public OrionPamOneClickTransitionStateMachine transitionStateMachine;

    @Inject
    public UniversalCheckoutDataManager universalCheckoutDataManager;

    @Inject
    public MAViewModelFactory<OrionPamOneClickViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: oneClickViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy oneClickViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.g
        public final Object invoke() {
            return OrionPamOneClickPaymentFragment.oneClickViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: legalTermsViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy legalTermsViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.h
        public final Object invoke() {
            return OrionPamOneClickPaymentFragment.legalTermsViewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickPaymentFragment$Companion;", "", "<init>", "()V", OrionPamOneClickPaymentFragment.DPAY_FRAGMENT_TAG, "", OrionPamOneClickPaymentFragment.TIMER_DIALOG_TAG, "REDEMPTION", "CREDIT_CARD", "PAYMENTS", OrionPamOneClickPaymentFragment.PAYMENT_SHEET_RESULT_TIMER_EXPIRED, OrionPamOneClickPaymentFragment.PAYMENT_SHEET_RESULT_BOOKING_FAILURE, "TAG", "createInstance", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickPaymentFragment;", "configuration", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetConfiguration;", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OrionPamOneClickPaymentFragment createInstance(@NotNull OrionPamPaymentsSheetActivity.PaymentSheetConfiguration configuration) {
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            Objects.toString(configuration);
            OrionPamOneClickPaymentFragment orionPamOneClickPaymentFragment = new OrionPamOneClickPaymentFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionPamPaymentsSheetActivityKt.PAYMENT_SHEET_CONFIGURATION_ARGS, configuration);
            orionPamOneClickPaymentFragment.setArguments(bundle);
            return orionPamOneClickPaymentFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickPaymentFragment$initViewModel$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickPaymentFragment$initViewModel$1", f = "OrionPamOneClickPaymentFragment.kt", i = {}, l = {241}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionPamOneClickPaymentFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionPamPaymentBtnFeedViewModel orionPamPaymentBtnFeedViewModel = OrionPamOneClickPaymentFragment.this.paymentFeedViewModel;
                if (orionPamPaymentBtnFeedViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentFeedViewModel");
                    orionPamPaymentBtnFeedViewModel = null;
                }
                po0.i<MAConsumeOnceEvent<OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent>> paymentEventsFlow = orionPamPaymentBtnFeedViewModel.getPaymentEventsFlow();
                final OrionPamOneClickPaymentFragment orionPamOneClickPaymentFragment = OrionPamOneClickPaymentFragment.this;
                po0.j jVar = new po0.j() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickPaymentFragment.initViewModel.1.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((MAConsumeOnceEvent<OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(MAConsumeOnceEvent<OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent> mAConsumeOnceEvent, Continuation<? super Unit> continuation) {
                        OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent paymentBtnEvent = (OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent) mAConsumeOnceEvent.getPayloadIfNotHandled();
                        if (paymentBtnEvent != null) {
                            orionPamOneClickPaymentFragment.getOneClickViewModel().onPaymentBtnEvent(paymentBtnEvent);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (paymentEventsFlow.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickPaymentFragment$initViewModel$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickPaymentFragment$initViewModel$2", f = "OrionPamOneClickPaymentFragment.kt", i = {}, l = {251}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionPamOneClickPaymentFragment.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                po0.i<OrionPamOneClickViewModel.ScreenState> screenState = OrionPamOneClickPaymentFragment.this.getOneClickViewModel().getScreenState();
                final OrionPamOneClickPaymentFragment orionPamOneClickPaymentFragment = OrionPamOneClickPaymentFragment.this;
                po0.j jVar = new po0.j() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickPaymentFragment.initViewModel.2.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((OrionPamOneClickViewModel.ScreenState) obj2, (Continuation<? super Unit>) continuation);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final Object emit(OrionPamOneClickViewModel.ScreenState screenState2, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                        orionPamOneClickPaymentFragment.handleState(screenState2);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (screenState.collect(jVar, this) == coroutine_suspended) {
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

    private final void bookingFailureDialogAction() {
        Intent intent = new Intent();
        intent.putExtra(PAYMENT_SHEET_RESULT_BOOKING_FAILURE, true);
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            activity.setResult(-1, intent);
        }
        androidx.fragment.app.r activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    private final FragmentOrionPamOneClickPaymentBinding getBinding() {
        FragmentOrionPamOneClickPaymentBinding fragmentOrionPamOneClickPaymentBinding = this._binding;
        Intrinsics.checkNotNull(fragmentOrionPamOneClickPaymentBinding);
        return fragmentOrionPamOneClickPaymentBinding;
    }

    private final MAAssetType getFallbackErrorIcon() {
        return new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue240", 0.0f, new MAColorType.MAHexColor("#DD3700"), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
    }

    private final LayoutOrionPamOneClickCheckoutScreenBinding getLayoutBinding() {
        LayoutOrionPamOneClickCheckoutScreenBinding layoutOrionPamOneClickCheckoutScreenBinding = this._layoutBinding;
        Intrinsics.checkNotNull(layoutOrionPamOneClickCheckoutScreenBinding);
        return layoutOrionPamOneClickCheckoutScreenBinding;
    }

    private final OrionPamOneClickLegalViewModel getLegalTermsViewModel() {
        return (OrionPamOneClickLegalViewModel) this.legalTermsViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OrionPamOneClickViewModel getOneClickViewModel() {
        return (OrionPamOneClickViewModel) this.oneClickViewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleOneClickPaymentEvent(OrionPamOneClickViewModel.OneClickPaymentEvent event) throws NoWhenBranchMatchedException {
        Objects.toString(event);
        if (event instanceof OrionPamOneClickViewModel.OneClickPaymentEvent.PaymentError) {
            FrameLayout frameLayout = getBinding().processingPaymentOverlay;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "processingPaymentOverlay");
            frameLayout.setVisibility(8);
            getBinding().processingPaymentLoader.stop();
            OrionPamOneClickViewModel.OneClickPaymentEvent.PaymentError paymentError = (OrionPamOneClickViewModel.OneClickPaymentEvent.PaymentError) event;
            if (paymentError.getLocation() == Location.ONTARIO) {
                getTransitionStateMachine$orion_pam_payments_release().onBackPressed();
            }
            Objects.toString(paymentError.getMessage());
            getCheckoutView$orion_pam_payments_release().showPaymentError(paymentError.getIcon(), paymentError.getMessage(), paymentError.getErrorType());
            return;
        }
        if (event instanceof OrionPamOneClickViewModel.OneClickPaymentEvent.PaymentProcessedSuccessfully) {
            FrameLayout frameLayout2 = getBinding().processingPaymentOverlay;
            Intrinsics.checkNotNullExpressionValue(frameLayout2, "processingPaymentOverlay");
            frameLayout2.setVisibility(8);
            getBinding().processingPaymentLoader.stop();
            androidx.fragment.app.r activity = getActivity();
            if (activity != null) {
                activity.setResult(-1);
            }
            androidx.fragment.app.r activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
                return;
            }
            return;
        }
        if (!(event instanceof OrionPamOneClickViewModel.OneClickPaymentEvent.ProcessingPayment)) {
            if (!(event instanceof OrionPamOneClickViewModel.OneClickPaymentEvent.UpdateAuthToken)) {
                throw new NoWhenBranchMatchedException();
            }
            getPaymentBtnFragment$orion_pam_payments_release().updateAuthz(((OrionPamOneClickViewModel.OneClickPaymentEvent.UpdateAuthToken) event).getNewToken());
            getPaymentBtnFragment$orion_pam_payments_release().processCard(new FraudParameter[0]);
            return;
        }
        getBinding().processingPaymentLoader.stop();
        OrionPamOneClickViewModel.OneClickPaymentEvent.ProcessingPayment processingPayment = (OrionPamOneClickViewModel.OneClickPaymentEvent.ProcessingPayment) event;
        getBinding().processingPaymentLoader.i(new com.disney.wdpro.support.radial_spinner.g((String) null, new com.disney.wdpro.support.radial_spinner.i(processingPayment.getLoaderDescription().getText(), processingPayment.getLoaderDescription().getAccessibilityText(), (Integer) null, 4, (DefaultConstructorMarker) null), com.disney.wdpro.support.radial_spinner.h.LARGE, (com.disney.wdpro.support.radial_spinner.f) null, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, 105, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("OrionPamOneClickPaymentProcessingLoader", Reflection.getOrCreateKotlinClass(OrionPamOneClickPaymentFragment.class).getSimpleName(), com.disney.wdpro.analytics.t.c.MA, com.disney.wdpro.analytics.t.b.FULL, (Map) null, 16, (DefaultConstructorMarker) null));
        getBinding().processingPaymentLoader.u();
        FrameLayout frameLayout3 = getBinding().processingPaymentOverlay;
        Intrinsics.checkNotNullExpressionValue(frameLayout3, "processingPaymentOverlay");
        frameLayout3.setVisibility(0);
        getPaymentBtnFragment$orion_pam_payments_release().processCard(new FraudParameter[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleState(final OrionPamOneClickViewModel.ScreenState state) throws NoWhenBranchMatchedException {
        state.getClass();
        if (Intrinsics.areEqual(state, OrionPamOneClickViewModel.ScreenState.InitialState.INSTANCE)) {
            return;
        }
        if (state instanceof OrionPamOneClickViewModel.ScreenState.LoadedState) {
            OrionPamOneClickViewModel.ScreenState.LoadedState loadedState = (OrionPamOneClickViewModel.ScreenState.LoadedState) state;
            this.cards = loadedState.getSupportedCards();
            populateCheckoutView(loadedState);
            getTransitionStateMachine$orion_pam_payments_release().executeTransitionToState(new OrionPamOneClickTransitionStateMachine.TransitionState.Checkout(loadedState.getScreenTitle()));
            return;
        }
        OrionPamPaymentBtnFeedViewModel orionPamPaymentBtnFeedViewModel = null;
        if (state instanceof OrionPamOneClickViewModel.ScreenState.UpdatePaymentHeader) {
            OrionPamOneClickViewModel.ScreenState.UpdatePaymentHeader updatePaymentHeader = (OrionPamOneClickViewModel.ScreenState.UpdatePaymentHeader) state;
            updatePaymentHeader.getText();
            getBinding().paymentSheetTitle.setText(updatePaymentHeader.getText());
            TextSwitcher textSwitcher = getBinding().paymentSheetTitle;
            Intrinsics.checkNotNullExpressionValue(textSwitcher, "paymentSheetTitle");
            textSwitcher.setVisibility(0);
            if (StringsKt.contains$default(updatePaymentHeader.getText(), PAYMENTS, false, 2, (Object) null)) {
                getCheckoutView$orion_pam_payments_release().smoothScrollToBottom(false);
                return;
            } else if (StringsKt.contains$default(updatePaymentHeader.getText(), REDEMPTION, false, 2, (Object) null) || StringsKt.contains$default(updatePaymentHeader.getText(), CREDIT_CARD, false, 2, (Object) null)) {
                getBinding().checkoutContentContainerSv.setScrollEnabled(true);
                return;
            } else {
                getCheckoutView$orion_pam_payments_release().smoothScrollToBottom(true);
                return;
            }
        }
        if (state instanceof OrionPamOneClickViewModel.ScreenState.LoadingPaymentInformation) {
            OrionPamOneClickViewModel.ScreenState.LoadingPaymentInformation loadingPaymentInformation = (OrionPamOneClickViewModel.ScreenState.LoadingPaymentInformation) state;
            getInlineLoaderView$orion_pam_payments_release().configure(loadingPaymentInformation.getLoaderText());
            getPaymentBtnFragment$orion_pam_payments_release().initialize(new OrionPamPaymentBtnFragment.SessionConfig(loadingPaymentInformation.getPaymentSession().getAuthenticationToken(), loadingPaymentInformation.getPaymentSession().getHmacToken(), loadingPaymentInformation.getPaymentSession().getHmacVersion(), loadingPaymentInformation.getPaymentSession().getClientId(), loadingPaymentInformation.getPaymentSession().getSessionToken()));
            getChildFragmentManager().r().w(R.id.oneClickPurchaseFragment, getPaymentBtnFragment$orion_pam_payments_release(), DPAY_FRAGMENT_TAG).k();
            return;
        }
        if (state instanceof OrionPamOneClickViewModel.ScreenState.ContentError) {
            Objects.toString(((OrionPamOneClickViewModel.ScreenState.ContentError) state).getMessage());
            getBinding().paymentSheetTitle.setText("Purchase");
            TextSwitcher textSwitcher2 = getBinding().paymentSheetTitle;
            Intrinsics.checkNotNullExpressionValue(textSwitcher2, "paymentSheetTitle");
            textSwitcher2.setVisibility(0);
            View view = getBinding().titleDivider;
            Intrinsics.checkNotNullExpressionValue(view, "titleDivider");
            view.setVisibility(0);
            OrionPamOneClickCheckoutViewWrapper checkoutView$orion_pam_payments_release = getCheckoutView$orion_pam_payments_release();
            MAAssetType fallbackErrorIcon = getFallbackErrorIcon();
            String string = getResources().getString(R.string.orion_payment_general_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            checkoutView$orion_pam_payments_release.showNoContentError(fallbackErrorIcon, new TextWithAccessibility(string, (String) null, 2, (DefaultConstructorMarker) null));
            return;
        }
        if (state instanceof OrionPamOneClickViewModel.ScreenState.Error) {
            OrionPamOneClickViewModel.ScreenState.Error error = (OrionPamOneClickViewModel.ScreenState.Error) state;
            Objects.toString(error.getMessage());
            OrionPamOneClickCheckoutViewWrapper.showPaymentError$default(getCheckoutView$orion_pam_payments_release(), error.getIcon(), error.getMessage(), null, 4, null);
            this.cards = error.getLoadedState().getSupportedCards();
            populateCheckoutView(error.getLoadedState());
            getTransitionStateMachine$orion_pam_payments_release().executeTransitionToState(new OrionPamOneClickTransitionStateMachine.TransitionState.Checkout(error.getLoadedState().getScreenTitle()));
            return;
        }
        if (state instanceof OrionPamOneClickViewModel.ScreenState.SessionLoadingFailure) {
            OrionPamOneClickViewModel.ScreenState.SessionLoadingFailure sessionLoadingFailure = (OrionPamOneClickViewModel.ScreenState.SessionLoadingFailure) state;
            getCheckoutView$orion_pam_payments_release().showSessionLoadError(sessionLoadingFailure.getBannerState());
            getTransitionStateMachine$orion_pam_payments_release().executeTransitionToState(new OrionPamOneClickTransitionStateMachine.TransitionState.Checkout(sessionLoadingFailure.getHeader()));
            return;
        }
        if (state instanceof OrionPamOneClickViewModel.ScreenState.RetryPaymentScreen) {
            OrionPamPaymentBtnFeedViewModel orionPamPaymentBtnFeedViewModel2 = this.paymentFeedViewModel;
            if (orionPamPaymentBtnFeedViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentFeedViewModel");
            } else {
                orionPamPaymentBtnFeedViewModel = orionPamPaymentBtnFeedViewModel2;
            }
            orionPamPaymentBtnFeedViewModel.restartDPaySession();
            getCheckoutView$orion_pam_payments_release().hideSessionLoadError();
            return;
        }
        if (state instanceof OrionPamOneClickViewModel.ScreenState.TermsAndConditions) {
            OrionPamOneClickViewModel.ScreenState.TermsAndConditions termsAndConditions = (OrionPamOneClickViewModel.ScreenState.TermsAndConditions) state;
            OrionPamOneClickLegalViewModel.LegalTermsViewContent legalTermsViewContentInit = getLegalTermsViewModel().init(termsAndConditions.getLocation(), termsAndConditions.getAgreementCtaAction());
            if (legalTermsViewContentInit != null) {
                getLegalTermsView$orion_pam_payments_release().submitItems(legalTermsViewContentInit.getViewItems());
                getTransitionStateMachine$orion_pam_payments_release().executeTransitionToState(new OrionPamOneClickTransitionStateMachine.TransitionState.TermsAndConditions(termsAndConditions.getLocation(), legalTermsViewContentInit.getScreenTitle()));
                return;
            }
            return;
        }
        if (state instanceof OrionPamOneClickViewModel.ScreenState.BookingFailure) {
            OrionPamOneClickPaymentScreenContent.OrderReviewDialog dialogContent = ((OrionPamOneClickViewModel.ScreenState.BookingFailure) state).getDialogContent();
            if (dialogContent == null || dialogContent.getTitle().getText().length() == 0 || dialogContent.getDescription().getText().length() == 0 || dialogContent.getCta().getText().length() == 0) {
                return;
            }
            new OrionPamOneClickCommonDialog(dialogContent.getTitle(), dialogContent.getDescription(), dialogContent.getCta(), new Function0() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.e
                public final Object invoke() {
                    return OrionPamOneClickPaymentFragment.handleState$lambda$1$0(state, this);
                }
            }, 0, 16, null).show(requireActivity().getSupportFragmentManager(), "bookingFailureTag");
            return;
        }
        if (state instanceof OrionPamOneClickViewModel.ScreenState.AddPaymentScreen) {
            getCheckoutView$orion_pam_payments_release().showExpandedDPayView();
            getTransitionStateMachine$orion_pam_payments_release().executeTransitionToState(new OrionPamOneClickTransitionStateMachine.TransitionState.Checkout(TextWithAccessibility.Companion.empty()));
        } else {
            if (!(state instanceof OrionPamOneClickViewModel.ScreenState.IsViewCompact)) {
                throw new NoWhenBranchMatchedException();
            }
            OrionPamOneClickViewModel.ScreenState.IsViewCompact isViewCompact = (OrionPamOneClickViewModel.ScreenState.IsViewCompact) state;
            isViewCompact.isCompact();
            if (isViewCompact.isCompact()) {
                getBinding().backBT.setVisibility(8);
                getCheckoutView$orion_pam_payments_release().showMADPayView();
            } else {
                getBinding().backBT.setVisibility(0);
                getCheckoutView$orion_pam_payments_release().showExpandedDPayView();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleState$lambda$1$0(OrionPamOneClickViewModel.ScreenState screenState, OrionPamOneClickPaymentFragment orionPamOneClickPaymentFragment) {
        Function0<Unit> startOverAction = ((OrionPamOneClickViewModel.ScreenState.BookingFailure) screenState).getStartOverAction();
        if (startOverAction != null) {
            startOverAction.invoke();
        }
        orionPamOneClickPaymentFragment.bookingFailureDialogAction();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleTimerState(OrionPamOneClickViewModel.VMTimerState state) throws NoWhenBranchMatchedException {
        if (!(state instanceof OrionPamOneClickViewModel.VMTimerState.Warning)) {
            if (!(state instanceof OrionPamOneClickViewModel.VMTimerState.Expired)) {
                throw new NoWhenBranchMatchedException();
            }
            onBackPressed();
        } else {
            OrionPamOneClickViewModel.VMTimerState.Warning warning = (OrionPamOneClickViewModel.VMTimerState.Warning) state;
            androidx.fragment.app.l lVarBuild = warning.getDialogFactoryBuilder().withSecondsUntilExpiry(warning.getSecondsUntilExpiry()).build();
            this.currentDialog = lVarBuild;
            if (lVarBuild != null) {
                lVarBuild.show(getParentFragmentManager(), TIMER_DIALOG_TAG);
            }
        }
    }

    private final void initViewModel(OrionPamPaymentsSheetActivity.PaymentSheetConfiguration paymentConfig) {
        Objects.toString(paymentConfig);
        this.paymentFeedViewModel = (OrionPamPaymentBtnFeedViewModel) v1.e(requireActivity()).a(OrionPamPaymentBtnFeedViewModel.class);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass2(null), 3, (Object) null);
        getOneClickViewModel().getVmTimerState().observe(getViewLifecycleOwner(), new OrionPamOneClickPaymentFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.c
            public final Object invoke(Object obj) {
                return OrionPamOneClickPaymentFragment.initViewModel$lambda$0(this.a, (OrionPamOneClickViewModel.VMTimerState) obj);
            }
        }));
        getOneClickViewModel().getPaymentProcessEvents().observe(getViewLifecycleOwner(), new OrionPamOneClickPaymentFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.d
            public final Object invoke(Object obj) {
                return OrionPamOneClickPaymentFragment.initViewModel$lambda$1(this.a, (MAConsumeOnceEvent) obj);
            }
        }));
        Objects.toString(paymentConfig);
        if (Intrinsics.areEqual(paymentConfig.getShowLoadingError(), Boolean.FALSE)) {
            getOneClickViewModel().init(paymentConfig);
        } else {
            getOneClickViewModel().onPaymentBtnEvent(new OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.SessionLoadingError(new Throwable("Guest canceled log in.")));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit initViewModel$lambda$0(OrionPamOneClickPaymentFragment orionPamOneClickPaymentFragment, OrionPamOneClickViewModel.VMTimerState vMTimerState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(vMTimerState);
        orionPamOneClickPaymentFragment.handleTimerState(vMTimerState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit initViewModel$lambda$1(OrionPamOneClickPaymentFragment orionPamOneClickPaymentFragment, MAConsumeOnceEvent mAConsumeOnceEvent) throws NoWhenBranchMatchedException {
        OrionPamOneClickViewModel.OneClickPaymentEvent oneClickPaymentEvent = (OrionPamOneClickViewModel.OneClickPaymentEvent) mAConsumeOnceEvent.getPayloadIfNotHandled();
        if (oneClickPaymentEvent != null) {
            orionPamOneClickPaymentFragment.handleOneClickPaymentEvent(oneClickPaymentEvent);
        }
        return Unit.INSTANCE;
    }

    @SuppressLint({"InflateParams"})
    private final void initViews() {
        getBinding().paymentSheetTitle.setFactory(new ViewSwitcher.ViewFactory() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.f
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                return OrionPamOneClickPaymentFragment.initViews$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View initViews$lambda$0(OrionPamOneClickPaymentFragment orionPamOneClickPaymentFragment) {
        return LayoutInflater.from(orionPamOneClickPaymentFragment.getContext()).inflate(R.layout.layout_orion_one_click_title_tv, (ViewGroup) null);
    }

    private final void injectDependencies() {
        OrionPamPaymentsSheetActivity orionPamPaymentsSheetActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionPamPaymentsSheetActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentsSheetActivity");
        OrionPamOneClickFragmentSubComponent.Builder orionPamOneClickUiSubComponentBuilder = orionPamPaymentsSheetActivityRequireActivity.getPaymentsSubComponent$orion_pam_payments_release().getOrionPamOneClickUiSubComponentBuilder();
        CustomNestedScrollView customNestedScrollView = getBinding().checkoutContentContainerSv;
        LayoutOrionPamOneClickCheckoutBinding layoutOrionPamOneClickCheckoutBinding = getLayoutBinding().checkoutLayout;
        Intrinsics.checkNotNullExpressionValue(layoutOrionPamOneClickCheckoutBinding, "checkoutLayout");
        VistaRadialLoader vistaRadialLoader = getLayoutBinding().loaderLayout;
        Intrinsics.checkNotNullExpressionValue(vistaRadialLoader, "loaderLayout");
        RecyclerView recyclerView = getBinding().termsAndConditionsRv;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "termsAndConditionsRv");
        TextSwitcher textSwitcher = getBinding().paymentSheetTitle;
        Intrinsics.checkNotNullExpressionValue(textSwitcher, "paymentSheetTitle");
        View view = getBinding().titleDivider;
        Intrinsics.checkNotNullExpressionValue(view, "titleDivider");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        OrionPamOneClickFragmentSubComponent.Builder builderViewsModule = orionPamOneClickUiSubComponentBuilder.viewsModule(new OrionPamOneClickPaymentViewsModule(customNestedScrollView, layoutOrionPamOneClickCheckoutBinding, vistaRadialLoader, recyclerView, textSwitcher, view, childFragmentManager));
        OrionPamPaymentNavigatorProvider orionPamPaymentNavigatorProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionPamPaymentNavigatorProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamPaymentNavigatorProvider");
        builderViewsModule.paymentFragmentModule(new OrionPamOneClickPaymentFragmentModule(orionPamPaymentNavigatorProviderRequireActivity.getNavigator())).build().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionPamOneClickLegalViewModel legalTermsViewModel_delegate$lambda$0(OrionPamOneClickPaymentFragment orionPamOneClickPaymentFragment) {
        return (OrionPamOneClickLegalViewModel) v1.d(orionPamOneClickPaymentFragment, orionPamOneClickPaymentFragment.getLegalTermsViewModelFactory$orion_pam_payments_release()).a(OrionPamOneClickLegalViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(OrionPamOneClickPaymentFragment orionPamOneClickPaymentFragment, View view) {
        if (orionPamOneClickPaymentFragment.getPaymentBtnFragment$orion_pam_payments_release().onBackPressed()) {
            return;
        }
        OrionPamNewRelicReporter orionPamNewRelicReporter$orion_pam_payments_release = orionPamOneClickPaymentFragment.getOrionPamNewRelicReporter$orion_pam_payments_release();
        OrionPamNewRelicReporterImpl.Companion.AttributeType attributeType = OrionPamNewRelicReporterImpl.Companion.AttributeType.DISMISS;
        String str = orionPamOneClickPaymentFragment.newRelicOrderId;
        if (str == null) {
            str = "";
        }
        String userSwid = orionPamOneClickPaymentFragment.getAuthenticationManager$orion_pam_payments_release().getUserSwid();
        orionPamNewRelicReporter$orion_pam_payments_release.reportEvent(attributeType, "OneClick has been dismissed.", new OrionPamNewRelicReporter.ReportData(str, userSwid != null ? userSwid : ""), f0.a(orionPamOneClickPaymentFragment));
        androidx.fragment.app.r activity = orionPamOneClickPaymentFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionPamOneClickViewModel oneClickViewModel_delegate$lambda$0(OrionPamOneClickPaymentFragment orionPamOneClickPaymentFragment) {
        return (OrionPamOneClickViewModel) v1.d(orionPamOneClickPaymentFragment, orionPamOneClickPaymentFragment.getViewModelFactory$orion_pam_payments_release()).a(OrionPamOneClickViewModel.class);
    }

    private final void populateCheckoutView(OrionPamOneClickViewModel.ScreenState.LoadedState state) {
        getCheckoutView$orion_pam_payments_release().populateView(new OrionPamOneClickCheckoutViewWrapper.Configuration(state.getContactInformation(), state.getCardSection(), state.getPriceBreakDownSection(), state.getSponsoredCard(), state.getDifferentPaymentMethodCta(), state.getSupportedCards(), state instanceof OrionPamOneClickViewModel.ScreenState.LoadedState.NotOntarioState ? ((OrionPamOneClickViewModel.ScreenState.LoadedState.NotOntarioState) state).getDisclaimer() : null, state.getPurchaseCta(), new Function0() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.b
            public final Object invoke() {
                return OrionPamOneClickPaymentFragment.populateCheckoutView$lambda$0(this.a);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit populateCheckoutView$lambda$0(OrionPamOneClickPaymentFragment orionPamOneClickPaymentFragment) {
        orionPamOneClickPaymentFragment.getOneClickViewModel().onPaymentBtnEvent(OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.GuestReadyToPay.INSTANCE);
        return Unit.INSTANCE;
    }

    @NotNull
    public final AuthenticationManager getAuthenticationManager$orion_pam_payments_release() {
        AuthenticationManager authenticationManager = this.authenticationManager;
        if (authenticationManager != null) {
            return authenticationManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationManager");
        return null;
    }

    @NotNull
    public final StickyEventBus getBus$orion_pam_payments_release() {
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            return stickyEventBus;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bus");
        return null;
    }

    @NotNull
    public final OrionPamOneClickCheckoutViewWrapper getCheckoutView$orion_pam_payments_release() {
        OrionPamOneClickCheckoutViewWrapper orionPamOneClickCheckoutViewWrapper = this.checkoutView;
        if (orionPamOneClickCheckoutViewWrapper != null) {
            return orionPamOneClickCheckoutViewWrapper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("checkoutView");
        return null;
    }

    @NotNull
    public final OrionPamOneClickInlineLoaderViewWrapper getInlineLoaderView$orion_pam_payments_release() {
        OrionPamOneClickInlineLoaderViewWrapper orionPamOneClickInlineLoaderViewWrapper = this.inlineLoaderView;
        if (orionPamOneClickInlineLoaderViewWrapper != null) {
            return orionPamOneClickInlineLoaderViewWrapper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("inlineLoaderView");
        return null;
    }

    @NotNull
    public final OrionPamOneClickLegalTermsViewWrapper getLegalTermsView$orion_pam_payments_release() {
        OrionPamOneClickLegalTermsViewWrapper orionPamOneClickLegalTermsViewWrapper = this.legalTermsView;
        if (orionPamOneClickLegalTermsViewWrapper != null) {
            return orionPamOneClickLegalTermsViewWrapper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("legalTermsView");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionPamOneClickLegalViewModel> getLegalTermsViewModelFactory$orion_pam_payments_release() {
        MAViewModelFactory<OrionPamOneClickLegalViewModel> mAViewModelFactory = this.legalTermsViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("legalTermsViewModelFactory");
        return null;
    }

    @NotNull
    public final OrionPamNewRelicReporter getOrionPamNewRelicReporter$orion_pam_payments_release() {
        OrionPamNewRelicReporter orionPamNewRelicReporter = this.orionPamNewRelicReporter;
        if (orionPamNewRelicReporter != null) {
            return orionPamNewRelicReporter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("orionPamNewRelicReporter");
        return null;
    }

    @NotNull
    public final OrionPamPaymentBtnFragment getPaymentBtnFragment$orion_pam_payments_release() {
        OrionPamPaymentBtnFragment orionPamPaymentBtnFragment = this.paymentBtnFragment;
        if (orionPamPaymentBtnFragment != null) {
            return orionPamPaymentBtnFragment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("paymentBtnFragment");
        return null;
    }

    @NotNull
    public final OrionPamOneClickTransitionStateMachine getTransitionStateMachine$orion_pam_payments_release() {
        OrionPamOneClickTransitionStateMachine orionPamOneClickTransitionStateMachine = this.transitionStateMachine;
        if (orionPamOneClickTransitionStateMachine != null) {
            return orionPamOneClickTransitionStateMachine;
        }
        Intrinsics.throwUninitializedPropertyAccessException("transitionStateMachine");
        return null;
    }

    @NotNull
    public final UniversalCheckoutDataManager getUniversalCheckoutDataManager$orion_pam_payments_release() {
        UniversalCheckoutDataManager universalCheckoutDataManager = this.universalCheckoutDataManager;
        if (universalCheckoutDataManager != null) {
            return universalCheckoutDataManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutDataManager");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionPamOneClickViewModel> getViewModelFactory$orion_pam_payments_release() {
        MAViewModelFactory<OrionPamOneClickViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentsActivityEventsListenerFragment
    @NotNull
    public OrionPamPaymentsActivityEventsListenerFragment.BackResult onBackPressed() {
        Integer numValueOf = Integer.valueOf(getLegalTermsView$orion_pam_payments_release().getItemCount());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            getPaymentBtnFragment$orion_pam_payments_release().onBackPressed();
            getLegalTermsView$orion_pam_payments_release().submitItems(CollectionsKt.emptyList());
            getOneClickViewModel().resetScreenState();
        } else {
            if (getPaymentBtnFragment$orion_pam_payments_release().onBackPressed()) {
                getPaymentBtnFragment$orion_pam_payments_release().onBackPressed();
                return OrionPamPaymentsActivityEventsListenerFragment.BackResult.CONSUMED;
            }
            androidx.fragment.app.r activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
        return getTransitionStateMachine$orion_pam_payments_release().onBackPressed();
    }

    public void onBottomSheetDismissed() {
        getOneClickViewModel().onClose();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionPamOneClickPaymentFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionPamOneClickPaymentFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentOrionPamOneClickPaymentBinding.inflate(inflater, container, false);
        this._layoutBinding = getBinding().checkoutIncludedLayout;
        FrameLayout root = getBinding().getRoot();
        TraceMachine.exitMethod();
        return root;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
        this._layoutBinding = null;
    }

    @Subscribe
    public final void onLoginEvent(@NotNull ProfileManager.LoginDataEvent loginDataEvent) {
        Intrinsics.checkNotNullParameter(loginDataEvent, "loginDataEvent");
        getUniversalCheckoutDataManager$orion_pam_payments_release().setJwt((String) null);
        if (loginDataEvent.isSuccess()) {
            getUniversalCheckoutDataManager$orion_pam_payments_release().fetchJwtToken();
        }
    }

    public void onPause() {
        super.onPause();
        getBus$orion_pam_payments_release().unregister(this);
    }

    public void onResume() {
        super.onResume();
        getBus$orion_pam_payments_release().register(this);
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(OrionPamPaymentsSheetActivityKt.PAYMENT_SHEET_CONFIGURATION_ARGS, OrionPamPaymentsSheetActivity.PaymentSheetConfiguration.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(OrionPamPaymentsSheetActivityKt.PAYMENT_SHEET_CONFIGURATION_ARGS);
                if (!(parcelable2 instanceof OrionPamPaymentsSheetActivity.PaymentSheetConfiguration)) {
                    parcelable2 = null;
                }
                parcelable = (OrionPamPaymentsSheetActivity.PaymentSheetConfiguration) parcelable2;
            }
            OrionPamPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration = (OrionPamPaymentsSheetActivity.PaymentSheetConfiguration) parcelable;
            if (paymentSheetConfiguration != null) {
                injectDependencies();
                initViews();
                initViewModel(paymentSheetConfiguration);
                this.newRelicOrderId = paymentSheetConfiguration.getOrderId();
            }
        }
        getBinding().checkoutIncludedLayout.checkoutLayout.purchaseButton.configure(new MAHyperionButton.Config(MAHyperionButton.Style.TRANSACTIONAL, new MATextStyleConfig(TextWithAccessibility.Companion.toAccessibilityText("Purchase", "Purchase"), Integer.valueOf(R.style.TWDCFont_Heavy_B1), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), (MAHyperionButton.Config.IconConfig) null, 4, (DefaultConstructorMarker) null));
        getBinding().backBT.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OrionPamOneClickPaymentFragment.onViewCreated$lambda$1(this.a, view2);
            }
        });
    }

    public final void setAuthenticationManager$orion_pam_payments_release(@NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "<set-?>");
        this.authenticationManager = authenticationManager;
    }

    public final void setBus$orion_pam_payments_release(@NotNull StickyEventBus stickyEventBus) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "<set-?>");
        this.bus = stickyEventBus;
    }

    public final void setCheckoutView$orion_pam_payments_release(@NotNull OrionPamOneClickCheckoutViewWrapper orionPamOneClickCheckoutViewWrapper) {
        Intrinsics.checkNotNullParameter(orionPamOneClickCheckoutViewWrapper, "<set-?>");
        this.checkoutView = orionPamOneClickCheckoutViewWrapper;
    }

    public final void setInlineLoaderView$orion_pam_payments_release(@NotNull OrionPamOneClickInlineLoaderViewWrapper orionPamOneClickInlineLoaderViewWrapper) {
        Intrinsics.checkNotNullParameter(orionPamOneClickInlineLoaderViewWrapper, "<set-?>");
        this.inlineLoaderView = orionPamOneClickInlineLoaderViewWrapper;
    }

    public final void setLegalTermsView$orion_pam_payments_release(@NotNull OrionPamOneClickLegalTermsViewWrapper orionPamOneClickLegalTermsViewWrapper) {
        Intrinsics.checkNotNullParameter(orionPamOneClickLegalTermsViewWrapper, "<set-?>");
        this.legalTermsView = orionPamOneClickLegalTermsViewWrapper;
    }

    public final void setLegalTermsViewModelFactory$orion_pam_payments_release(@NotNull MAViewModelFactory<OrionPamOneClickLegalViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.legalTermsViewModelFactory = mAViewModelFactory;
    }

    public final void setOrionPamNewRelicReporter$orion_pam_payments_release(@NotNull OrionPamNewRelicReporter orionPamNewRelicReporter) {
        Intrinsics.checkNotNullParameter(orionPamNewRelicReporter, "<set-?>");
        this.orionPamNewRelicReporter = orionPamNewRelicReporter;
    }

    public final void setPaymentBtnFragment$orion_pam_payments_release(@NotNull OrionPamPaymentBtnFragment orionPamPaymentBtnFragment) {
        Intrinsics.checkNotNullParameter(orionPamPaymentBtnFragment, "<set-?>");
        this.paymentBtnFragment = orionPamPaymentBtnFragment;
    }

    public /* bridge */ void setTextAndContentDescription(@NotNull TextView textView, @NotNull TextWithAccessibility textWithAccessibility) {
        super.setTextAndContentDescription(textView, textWithAccessibility);
    }

    public final void setTransitionStateMachine$orion_pam_payments_release(@NotNull OrionPamOneClickTransitionStateMachine orionPamOneClickTransitionStateMachine) {
        Intrinsics.checkNotNullParameter(orionPamOneClickTransitionStateMachine, "<set-?>");
        this.transitionStateMachine = orionPamOneClickTransitionStateMachine;
    }

    public final void setUniversalCheckoutDataManager$orion_pam_payments_release(@NotNull UniversalCheckoutDataManager universalCheckoutDataManager) {
        Intrinsics.checkNotNullParameter(universalCheckoutDataManager, "<set-?>");
        this.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public final void setViewModelFactory$orion_pam_payments_release(@NotNull MAViewModelFactory<OrionPamOneClickViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
