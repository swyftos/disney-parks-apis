package com.disney.wdpro.ma.orion.payments.ui.one_click;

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
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.ma.orion.payments.R;
import com.disney.wdpro.ma.orion.payments.data.content.OrionOneClickPaymentScreenContent;
import com.disney.wdpro.ma.orion.payments.databinding.FragmentOrionOneClickPaymentBinding;
import com.disney.wdpro.ma.orion.payments.databinding.LayoutOrionOneClickCheckoutBinding;
import com.disney.wdpro.ma.orion.payments.databinding.LayoutOrionOneClickCheckoutScreenBinding;
import com.disney.wdpro.ma.orion.payments.ui.OrionPaymentBtnFeedViewModel;
import com.disney.wdpro.ma.orion.payments.ui.OrionPaymentsActivityEventsListenerFragment;
import com.disney.wdpro.ma.orion.payments.ui.OrionPaymentsSheetActivity;
import com.disney.wdpro.ma.orion.payments.ui.OrionPaymentsSheetActivityKt;
import com.disney.wdpro.ma.orion.payments.ui.one_click.button.OrionPaymentBtnFragment;
import com.disney.wdpro.ma.orion.payments.ui.one_click.common.OrionOneClickCommonDialog;
import com.disney.wdpro.ma.orion.payments.ui.one_click.di.OneClickFragmentSubComponent;
import com.disney.wdpro.ma.orion.payments.ui.one_click.di.OrionOneClickPaymentFragmentModule;
import com.disney.wdpro.ma.orion.payments.ui.one_click.di.OrionOneClickPaymentViewsModule;
import com.disney.wdpro.ma.orion.payments.ui.one_click.legal.OrionOneClickLegalViewModel;
import com.disney.wdpro.ma.orion.payments.ui.one_click.view.OrionOneClickCheckoutViewWrapper;
import com.disney.wdpro.ma.orion.payments.ui.one_click.view.OrionOneClickInlineLoaderViewWrapper;
import com.disney.wdpro.ma.orion.payments.ui.one_click.view.legal.OrionOneClickLegalTermsViewWrapper;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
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
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u008f\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u008f\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\u0006J-\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u00020\u00072\u0006\u0010)\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b,\u0010\u0006J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0007H\u0016¢\u0006\u0004\b0\u0010\u0006J\u000f\u00101\u001a\u00020\u0007H\u0016¢\u0006\u0004\b1\u0010\u0006J\u000f\u00102\u001a\u00020\u0007H\u0016¢\u0006\u0004\b2\u0010\u0006J\u0017\u00105\u001a\u00020\u00072\u0006\u00104\u001a\u000203H\u0007¢\u0006\u0004\b5\u00106R(\u00109\u001a\b\u0012\u0004\u0012\u000208078\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001b\u0010C\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR(\u0010E\u001a\b\u0012\u0004\u0012\u00020D078\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bE\u0010:\u001a\u0004\bF\u0010<\"\u0004\bG\u0010>R\u001b\u0010K\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010@\u001a\u0004\bI\u0010JR\"\u0010M\u001a\u00020L8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010T\u001a\u00020S8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010[\u001a\u00020Z8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010b\u001a\u00020a8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010i\u001a\u00020h8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010p\u001a\u00020o8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\"\u0010w\u001a\u00020v8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R\u0016\u0010~\u001a\u00020}8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001c\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001c\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001c\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0018\u0010\u008b\u0001\u001a\u00030\u0083\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0018\u0010\u008e\u0001\u001a\u00030\u0086\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001¨\u0006\u0090\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickPaymentFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/view_commons/extensions/MATextViewExtensions;", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsActivityEventsListenerFragment;", "Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$MABottomSheetDismissListener;", "<init>", "()V", MAAnalyticsSList.EMPTY, "initViews", "injectDependencies", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration;", "paymentConfig", "initViewModel", "(Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration;)V", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$OneClickPaymentEvent;", "event", "handleOneClickPaymentEvent", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$OneClickPaymentEvent;)V", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState;", "state", "handleState", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState;)V", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getFallbackErrorIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState$LoadedState;", "populateCheckoutView", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState$LoadedState;)V", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$VMTimerState;", "handleTimerState", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$VMTimerState;)V", "expiredTimerDialogAction", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsActivityEventsListenerFragment$BackResult;", "onBackPressed", "()Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsActivityEventsListenerFragment$BackResult;", "onBottomSheetDismissed", "onResume", "onPause", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginDataEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$orion_payments_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_payments_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "oneClickViewModel$delegate", "Lkotlin/Lazy;", "getOneClickViewModel", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel;", "oneClickViewModel", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/legal/OrionOneClickLegalViewModel;", "legalTermsViewModelFactory", "getLegalTermsViewModelFactory$orion_payments_release", "setLegalTermsViewModelFactory$orion_payments_release", "legalTermsViewModel$delegate", "getLegalTermsViewModel", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/legal/OrionOneClickLegalViewModel;", "legalTermsViewModel", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/button/OrionPaymentBtnFragment;", "paymentBtnFragment", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/button/OrionPaymentBtnFragment;", "getPaymentBtnFragment$orion_payments_release", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/button/OrionPaymentBtnFragment;", "setPaymentBtnFragment$orion_payments_release", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/button/OrionPaymentBtnFragment;)V", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/view/OrionOneClickCheckoutViewWrapper;", "checkoutView", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/view/OrionOneClickCheckoutViewWrapper;", "getCheckoutView$orion_payments_release", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/view/OrionOneClickCheckoutViewWrapper;", "setCheckoutView$orion_payments_release", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/view/OrionOneClickCheckoutViewWrapper;)V", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/view/OrionOneClickInlineLoaderViewWrapper;", "inlineLoaderView", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/view/OrionOneClickInlineLoaderViewWrapper;", "getInlineLoaderView$orion_payments_release", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/view/OrionOneClickInlineLoaderViewWrapper;", "setInlineLoaderView$orion_payments_release", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/view/OrionOneClickInlineLoaderViewWrapper;)V", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/view/legal/OrionOneClickLegalTermsViewWrapper;", "legalTermsView", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/view/legal/OrionOneClickLegalTermsViewWrapper;", "getLegalTermsView$orion_payments_release", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/view/legal/OrionOneClickLegalTermsViewWrapper;", "setLegalTermsView$orion_payments_release", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/view/legal/OrionOneClickLegalTermsViewWrapper;)V", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine;", "transitionStateMachine", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine;", "getTransitionStateMachine$orion_payments_release", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine;", "setTransitionStateMachine$orion_payments_release", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine;)V", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/squareup/otto/StickyEventBus;", "getBus$orion_payments_release", "()Lcom/squareup/otto/StickyEventBus;", "setBus$orion_payments_release", "(Lcom/squareup/otto/StickyEventBus;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "universalCheckoutDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "getUniversalCheckoutDataManager$orion_payments_release", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "setUniversalCheckoutDataManager$orion_payments_release", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;)V", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel;", "paymentFeedViewModel", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel;", "Landroidx/fragment/app/l;", "currentDialog", "Landroidx/fragment/app/l;", "Lcom/disney/wdpro/ma/orion/payments/databinding/FragmentOrionOneClickPaymentBinding;", "_binding", "Lcom/disney/wdpro/ma/orion/payments/databinding/FragmentOrionOneClickPaymentBinding;", "Lcom/disney/wdpro/ma/orion/payments/databinding/LayoutOrionOneClickCheckoutScreenBinding;", "_layoutBinding", "Lcom/disney/wdpro/ma/orion/payments/databinding/LayoutOrionOneClickCheckoutScreenBinding;", "getBinding", "()Lcom/disney/wdpro/ma/orion/payments/databinding/FragmentOrionOneClickPaymentBinding;", "binding", "getLayoutBinding", "()Lcom/disney/wdpro/ma/orion/payments/databinding/LayoutOrionOneClickCheckoutScreenBinding;", "layoutBinding", "Companion", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionOneClickPaymentFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionOneClickPaymentFragment.kt\ncom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickPaymentFragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 6 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,412:1\n9#2,4:413\n257#3,2:417\n257#3,2:419\n257#3,2:421\n257#3,2:423\n257#3,2:425\n1#4:427\n10#5,3:428\n13#5:432\n10#5,3:433\n13#5:437\n10#6:431\n10#6:436\n*S KotlinDebug\n*F\n+ 1 OrionOneClickPaymentFragment.kt\ncom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickPaymentFragment\n*L\n137#1:413,4\n200#1:417,2\n208#1:419,2\n234#1:421,2\n274#1:423,2\n275#1:425,2\n85#1:428,3\n85#1:432\n92#1:433,3\n92#1:437\n85#1:431\n92#1:436\n*E\n"})
public final class OrionOneClickPaymentFragment extends Fragment implements MATextViewExtensions, OrionPaymentsActivityEventsListenerFragment, MABottomSheetActivity.MABottomSheetDismissListener, TraceFieldInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String DPAY_FRAGMENT_TAG = "DPAY_FRAGMENT_TAG";

    @NotNull
    public static final String PAYMENT_SHEET_RESULT_TIMER_EXPIRED = "PAYMENT_SHEET_RESULT_TIMER_EXPIRED";

    @NotNull
    public static final String TAG = "ONCE_CLICK_PAYMENT";

    @NotNull
    private static final String TIMER_DIALOG_TAG = "TIMER_DIALOG_TAG";

    @Nullable
    private FragmentOrionOneClickPaymentBinding _binding;

    @Nullable
    private LayoutOrionOneClickCheckoutScreenBinding _layoutBinding;
    public Trace _nr_trace;

    @Inject
    public StickyEventBus bus;

    @Inject
    public OrionOneClickCheckoutViewWrapper checkoutView;

    @Nullable
    private androidx.fragment.app.l currentDialog;

    @Inject
    public OrionOneClickInlineLoaderViewWrapper inlineLoaderView;

    @Inject
    public OrionOneClickLegalTermsViewWrapper legalTermsView;

    @Inject
    public MAViewModelFactory<OrionOneClickLegalViewModel> legalTermsViewModelFactory;

    @Inject
    public OrionPaymentBtnFragment paymentBtnFragment;
    private OrionPaymentBtnFeedViewModel paymentFeedViewModel;

    @Inject
    public OrionOneClickTransitionStateMachine transitionStateMachine;

    @Inject
    public UniversalCheckoutDataManager universalCheckoutDataManager;

    @Inject
    public MAViewModelFactory<OrionOneClickViewModel> viewModelFactory;

    /* JADX INFO: renamed from: oneClickViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy oneClickViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.f
        public final Object invoke() {
            return OrionOneClickPaymentFragment.oneClickViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: legalTermsViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy legalTermsViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.g
        public final Object invoke() {
            return OrionOneClickPaymentFragment.legalTermsViewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickPaymentFragment$Companion;", MAAnalyticsSList.EMPTY, "<init>", "()V", OrionOneClickPaymentFragment.DPAY_FRAGMENT_TAG, MAAnalyticsSList.EMPTY, OrionOneClickPaymentFragment.TIMER_DIALOG_TAG, OrionOneClickPaymentFragment.PAYMENT_SHEET_RESULT_TIMER_EXPIRED, "TAG", "createInstance", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickPaymentFragment;", "configuration", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration;", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OrionOneClickPaymentFragment createInstance(@NotNull OrionPaymentsSheetActivity.PaymentSheetConfiguration configuration) {
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            OrionOneClickPaymentFragment orionOneClickPaymentFragment = new OrionOneClickPaymentFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionPaymentsSheetActivityKt.PAYMENT_SHEET_CONFIGURATION_ARGS, configuration);
            orionOneClickPaymentFragment.setArguments(bundle);
            return orionOneClickPaymentFragment;
        }

        private Companion() {
        }
    }

    private final void expiredTimerDialogAction() {
        getOneClickViewModel().expiredTimerDeleteBasket();
        Intent intent = new Intent();
        intent.putExtra(PAYMENT_SHEET_RESULT_TIMER_EXPIRED, true);
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            activity.setResult(-1, intent);
        }
        androidx.fragment.app.r activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    private final FragmentOrionOneClickPaymentBinding getBinding() {
        FragmentOrionOneClickPaymentBinding fragmentOrionOneClickPaymentBinding = this._binding;
        Intrinsics.checkNotNull(fragmentOrionOneClickPaymentBinding);
        return fragmentOrionOneClickPaymentBinding;
    }

    private final MAAssetType getFallbackErrorIcon() {
        return new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue240", 0.0f, new MAColorType.MAHexColor("#DD3700"), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
    }

    private final LayoutOrionOneClickCheckoutScreenBinding getLayoutBinding() {
        LayoutOrionOneClickCheckoutScreenBinding layoutOrionOneClickCheckoutScreenBinding = this._layoutBinding;
        Intrinsics.checkNotNull(layoutOrionOneClickCheckoutScreenBinding);
        return layoutOrionOneClickCheckoutScreenBinding;
    }

    private final OrionOneClickLegalViewModel getLegalTermsViewModel() {
        return (OrionOneClickLegalViewModel) this.legalTermsViewModel.getValue();
    }

    private final OrionOneClickViewModel getOneClickViewModel() {
        return (OrionOneClickViewModel) this.oneClickViewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleOneClickPaymentEvent(OrionOneClickViewModel.OneClickPaymentEvent event) throws NoWhenBranchMatchedException {
        if (event instanceof OrionOneClickViewModel.OneClickPaymentEvent.PaymentError) {
            FrameLayout frameLayout = getBinding().processingPaymentOverlay;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "processingPaymentOverlay");
            frameLayout.setVisibility(8);
            getBinding().processingPaymentLoader.stop();
            OrionOneClickViewModel.OneClickPaymentEvent.PaymentError paymentError = (OrionOneClickViewModel.OneClickPaymentEvent.PaymentError) event;
            if (paymentError.getLocation() == Location.ONTARIO) {
                getTransitionStateMachine$orion_payments_release().onBackPressed();
            }
            getCheckoutView$orion_payments_release().showPaymentError(paymentError.getIcon(), paymentError.getMessage(), paymentError.getErrorType());
            return;
        }
        if (event instanceof OrionOneClickViewModel.OneClickPaymentEvent.PaymentProcessedSuccessfully) {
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
        if (!(event instanceof OrionOneClickViewModel.OneClickPaymentEvent.ProcessingPayment)) {
            if (!(event instanceof OrionOneClickViewModel.OneClickPaymentEvent.UpdateAuthToken)) {
                throw new NoWhenBranchMatchedException();
            }
            getPaymentBtnFragment$orion_payments_release().updateAuthz(((OrionOneClickViewModel.OneClickPaymentEvent.UpdateAuthToken) event).getNewToken());
            getPaymentBtnFragment$orion_payments_release().processCard(new FraudParameter[0]);
            return;
        }
        getBinding().processingPaymentLoader.stop();
        OrionOneClickViewModel.OneClickPaymentEvent.ProcessingPayment processingPayment = (OrionOneClickViewModel.OneClickPaymentEvent.ProcessingPayment) event;
        getBinding().processingPaymentLoader.i(new com.disney.wdpro.support.radial_spinner.g((String) null, new com.disney.wdpro.support.radial_spinner.i(processingPayment.getLoaderDescription().getText(), processingPayment.getLoaderDescription().getAccessibilityText(), (Integer) null, 4, (DefaultConstructorMarker) null), com.disney.wdpro.support.radial_spinner.h.LARGE, (com.disney.wdpro.support.radial_spinner.f) null, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, 105, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("OrionOneClickPaymentProcessingLoader", Reflection.getOrCreateKotlinClass(OrionOneClickPaymentFragment.class).getSimpleName(), com.disney.wdpro.analytics.t.c.MA, com.disney.wdpro.analytics.t.b.FULL, (Map) null, 16, (DefaultConstructorMarker) null));
        getBinding().processingPaymentLoader.u();
        FrameLayout frameLayout3 = getBinding().processingPaymentOverlay;
        Intrinsics.checkNotNullExpressionValue(frameLayout3, "processingPaymentOverlay");
        frameLayout3.setVisibility(0);
        getPaymentBtnFragment$orion_payments_release().processCard(new FraudParameter[0]);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleState(OrionOneClickViewModel.ScreenState state) throws NoWhenBranchMatchedException {
        Objects.toString(state);
        if (state instanceof OrionOneClickViewModel.ScreenState.LoadedState) {
            OrionOneClickViewModel.ScreenState.LoadedState loadedState = (OrionOneClickViewModel.ScreenState.LoadedState) state;
            populateCheckoutView(loadedState);
            getTransitionStateMachine$orion_payments_release().executeTransitionToState(new OrionOneClickTransitionStateMachine.TransitionState.Checkout(loadedState.getScreenTitle()));
            return;
        }
        if (state instanceof OrionOneClickViewModel.ScreenState.LoadingPaymentInformation) {
            OrionOneClickViewModel.ScreenState.LoadingPaymentInformation loadingPaymentInformation = (OrionOneClickViewModel.ScreenState.LoadingPaymentInformation) state;
            getInlineLoaderView$orion_payments_release().configure(loadingPaymentInformation.getLoaderText());
            getPaymentBtnFragment$orion_payments_release().initialize(new OrionPaymentBtnFragment.SessionConfig(loadingPaymentInformation.getPaymentSession().getAuthenticationToken(), loadingPaymentInformation.getPaymentSession().getHmacToken(), loadingPaymentInformation.getPaymentSession().getHmacVersion(), loadingPaymentInformation.getPaymentSession().getClientId(), loadingPaymentInformation.getPaymentSession().getSessionToken()));
            getChildFragmentManager().r().w(R.id.oneClickPurchaseFragment, getPaymentBtnFragment$orion_payments_release(), DPAY_FRAGMENT_TAG).k();
            return;
        }
        if (state instanceof OrionOneClickViewModel.ScreenState.ContentError) {
            getBinding().paymentSheetTitle.setText("Purchase");
            TextSwitcher textSwitcher = getBinding().paymentSheetTitle;
            Intrinsics.checkNotNullExpressionValue(textSwitcher, "paymentSheetTitle");
            textSwitcher.setVisibility(0);
            View view = getBinding().titleDivider;
            Intrinsics.checkNotNullExpressionValue(view, "titleDivider");
            view.setVisibility(0);
            OrionOneClickCheckoutViewWrapper checkoutView$orion_payments_release = getCheckoutView$orion_payments_release();
            MAAssetType fallbackErrorIcon = getFallbackErrorIcon();
            String string = getResources().getString(R.string.orion_payment_general_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            checkoutView$orion_payments_release.showNoContentError(fallbackErrorIcon, new TextWithAccessibility(string, (String) null, 2, (DefaultConstructorMarker) null));
            return;
        }
        if (state instanceof OrionOneClickViewModel.ScreenState.Error) {
            OrionOneClickViewModel.ScreenState.Error error = (OrionOneClickViewModel.ScreenState.Error) state;
            OrionOneClickCheckoutViewWrapper.showPaymentError$default(getCheckoutView$orion_payments_release(), error.getIcon(), error.getMessage(), null, 4, null);
            return;
        }
        if (state instanceof OrionOneClickViewModel.ScreenState.TermsAndConditions) {
            OrionOneClickViewModel.ScreenState.TermsAndConditions termsAndConditions = (OrionOneClickViewModel.ScreenState.TermsAndConditions) state;
            OrionOneClickLegalViewModel.LegalTermsViewContent legalTermsViewContentInit = getLegalTermsViewModel().init(termsAndConditions.getLocation(), termsAndConditions.getAgreementCtaAction());
            if (legalTermsViewContentInit != null) {
                getLegalTermsView$orion_payments_release().submitItems(legalTermsViewContentInit.getViewItems());
                getTransitionStateMachine$orion_payments_release().executeTransitionToState(new OrionOneClickTransitionStateMachine.TransitionState.TermsAndConditions(termsAndConditions.getLocation(), legalTermsViewContentInit.getScreenTitle()));
                return;
            }
            return;
        }
        if (!(state instanceof OrionOneClickViewModel.ScreenState.BookingFailure)) {
            throw new NoWhenBranchMatchedException();
        }
        OrionOneClickPaymentScreenContent.OrderReviewDialog dialogContent = ((OrionOneClickViewModel.ScreenState.BookingFailure) state).getDialogContent();
        if (dialogContent == null || dialogContent.getTitle().getText().length() == 0 || dialogContent.getDescription().getText().length() == 0 || dialogContent.getCta().getText().length() == 0) {
            return;
        }
        new OrionOneClickCommonDialog(dialogContent.getTitle(), dialogContent.getDescription(), dialogContent.getCta(), new Function0() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.h
            public final Object invoke() {
                return OrionOneClickPaymentFragment.handleState$lambda$1$0(this.a);
            }
        }, 0, 16, null).show(requireActivity().getSupportFragmentManager(), "bookingFailureTag");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleState$lambda$1$0(OrionOneClickPaymentFragment orionOneClickPaymentFragment) {
        androidx.fragment.app.r activity = orionOneClickPaymentFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleTimerState(OrionOneClickViewModel.VMTimerState state) throws NoWhenBranchMatchedException {
        if (state instanceof OrionOneClickViewModel.VMTimerState.Warning) {
            OrionOneClickViewModel.VMTimerState.Warning warning = (OrionOneClickViewModel.VMTimerState.Warning) state;
            androidx.fragment.app.l lVarBuild = warning.getDialogFactoryBuilder().withSecondsUntilExpiry(warning.getSecondsUntilExpiry()).build();
            this.currentDialog = lVarBuild;
            if (lVarBuild != null) {
                lVarBuild.show(getParentFragmentManager(), TIMER_DIALOG_TAG);
                return;
            }
            return;
        }
        if (!(state instanceof OrionOneClickViewModel.VMTimerState.Expired)) {
            throw new NoWhenBranchMatchedException();
        }
        androidx.fragment.app.l lVar = this.currentDialog;
        if (lVar != null) {
            lVar.dismiss();
        }
        ((OrionOneClickViewModel.VMTimerState.Expired) state).getDialogFactoryBuilder().addButtonAction(new Function0() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.i
            public final Object invoke() {
                return OrionOneClickPaymentFragment.handleTimerState$lambda$0(this.a);
            }
        }).build().show(getParentFragmentManager(), TIMER_DIALOG_TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleTimerState$lambda$0(OrionOneClickPaymentFragment orionOneClickPaymentFragment) {
        orionOneClickPaymentFragment.expiredTimerDialogAction();
        return Unit.INSTANCE;
    }

    private final void initViewModel(OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentConfig) {
        OrionPaymentBtnFeedViewModel orionPaymentBtnFeedViewModel = (OrionPaymentBtnFeedViewModel) v1.e(requireActivity()).a(OrionPaymentBtnFeedViewModel.class);
        this.paymentFeedViewModel = orionPaymentBtnFeedViewModel;
        if (orionPaymentBtnFeedViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentFeedViewModel");
            orionPaymentBtnFeedViewModel = null;
        }
        orionPaymentBtnFeedViewModel.getPaymentEventsLiveData().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.a
            public final void onChanged(Object obj) {
                OrionOneClickPaymentFragment.initViewModel$lambda$0(this.a, (MAConsumeOnceEvent) obj);
            }
        });
        getOneClickViewModel().getScreenState().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.b
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                OrionOneClickPaymentFragment.initViewModel$lambda$1(this.a, (OrionOneClickViewModel.ScreenState) obj);
            }
        });
        getOneClickViewModel().getVmTimerState().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.c
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                OrionOneClickPaymentFragment.initViewModel$lambda$2(this.a, (OrionOneClickViewModel.VMTimerState) obj);
            }
        });
        getOneClickViewModel().getPaymentProcessEvents().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.d
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                OrionOneClickPaymentFragment.initViewModel$lambda$3(this.a, (MAConsumeOnceEvent) obj);
            }
        });
        getOneClickViewModel().init(paymentConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViewModel$lambda$0(OrionOneClickPaymentFragment orionOneClickPaymentFragment, MAConsumeOnceEvent mAConsumeOnceEvent) {
        OrionPaymentBtnFeedViewModel.PaymentBtnEvent paymentBtnEvent = (OrionPaymentBtnFeedViewModel.PaymentBtnEvent) mAConsumeOnceEvent.getPayloadIfNotHandled();
        if (paymentBtnEvent != null) {
            orionOneClickPaymentFragment.getOneClickViewModel().onPaymentBtnEvent(paymentBtnEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void initViewModel$lambda$1(OrionOneClickPaymentFragment orionOneClickPaymentFragment, OrionOneClickViewModel.ScreenState screenState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(screenState);
        orionOneClickPaymentFragment.handleState(screenState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void initViewModel$lambda$2(OrionOneClickPaymentFragment orionOneClickPaymentFragment, OrionOneClickViewModel.VMTimerState vMTimerState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(vMTimerState);
        orionOneClickPaymentFragment.handleTimerState(vMTimerState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void initViewModel$lambda$3(OrionOneClickPaymentFragment orionOneClickPaymentFragment, MAConsumeOnceEvent mAConsumeOnceEvent) throws NoWhenBranchMatchedException {
        OrionOneClickViewModel.OneClickPaymentEvent oneClickPaymentEvent = (OrionOneClickViewModel.OneClickPaymentEvent) mAConsumeOnceEvent.getPayloadIfNotHandled();
        if (oneClickPaymentEvent != null) {
            orionOneClickPaymentFragment.handleOneClickPaymentEvent(oneClickPaymentEvent);
        }
    }

    @SuppressLint({"InflateParams"})
    private final void initViews() {
        getBinding().paymentSheetTitle.setFactory(new ViewSwitcher.ViewFactory() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.e
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                return OrionOneClickPaymentFragment.initViews$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View initViews$lambda$0(OrionOneClickPaymentFragment orionOneClickPaymentFragment) {
        return LayoutInflater.from(orionOneClickPaymentFragment.getContext()).inflate(R.layout.layout_orion_one_click_title_tv, (ViewGroup) null);
    }

    private final void injectDependencies() {
        OrionPaymentsSheetActivity orionPaymentsSheetActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionPaymentsSheetActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.payments.ui.OrionPaymentsSheetActivity");
        OneClickFragmentSubComponent.Builder oneClickUiSubComponentBuilder = orionPaymentsSheetActivityRequireActivity.getPaymentsSubComponent$orion_payments_release().getOneClickUiSubComponentBuilder();
        NestedScrollView nestedScrollView = getBinding().checkoutContentContainerSv;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "checkoutContentContainerSv");
        LayoutOrionOneClickCheckoutBinding layoutOrionOneClickCheckoutBinding = getLayoutBinding().checkoutLayout;
        Intrinsics.checkNotNullExpressionValue(layoutOrionOneClickCheckoutBinding, "checkoutLayout");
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
        OneClickFragmentSubComponent.Builder builderViewsModule = oneClickUiSubComponentBuilder.viewsModule(new OrionOneClickPaymentViewsModule(nestedScrollView, layoutOrionOneClickCheckoutBinding, vistaRadialLoader, recyclerView, textSwitcher, view, childFragmentManager));
        OrionPaymentNavigatorProvider orionPaymentNavigatorProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionPaymentNavigatorProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.payments.ui.one_click.OrionPaymentNavigatorProvider");
        builderViewsModule.paymentFragmentModule(new OrionOneClickPaymentFragmentModule(orionPaymentNavigatorProviderRequireActivity.getNavigator())).build().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionOneClickLegalViewModel legalTermsViewModel_delegate$lambda$0(OrionOneClickPaymentFragment orionOneClickPaymentFragment) {
        return (OrionOneClickLegalViewModel) v1.d(orionOneClickPaymentFragment, orionOneClickPaymentFragment.getLegalTermsViewModelFactory$orion_payments_release()).a(OrionOneClickLegalViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionOneClickViewModel oneClickViewModel_delegate$lambda$0(OrionOneClickPaymentFragment orionOneClickPaymentFragment) {
        return (OrionOneClickViewModel) v1.d(orionOneClickPaymentFragment, orionOneClickPaymentFragment.getViewModelFactory$orion_payments_release()).a(OrionOneClickViewModel.class);
    }

    private final void populateCheckoutView(OrionOneClickViewModel.ScreenState.LoadedState state) {
        getCheckoutView$orion_payments_release().populateView(new OrionOneClickCheckoutViewWrapper.Configuration(state.getContactInformation(), state.getCardSection(), state.getPriceBreakDownSection(), state.getSponsoredCard(), state.getDifferentPaymentMethodCta(), state.getSupportedCards(), state instanceof OrionOneClickViewModel.ScreenState.LoadedState.NotOntarioState ? ((OrionOneClickViewModel.ScreenState.LoadedState.NotOntarioState) state).getDisclaimer() : null));
    }

    @NotNull
    public final StickyEventBus getBus$orion_payments_release() {
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            return stickyEventBus;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bus");
        return null;
    }

    @NotNull
    public final OrionOneClickCheckoutViewWrapper getCheckoutView$orion_payments_release() {
        OrionOneClickCheckoutViewWrapper orionOneClickCheckoutViewWrapper = this.checkoutView;
        if (orionOneClickCheckoutViewWrapper != null) {
            return orionOneClickCheckoutViewWrapper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("checkoutView");
        return null;
    }

    @NotNull
    public final OrionOneClickInlineLoaderViewWrapper getInlineLoaderView$orion_payments_release() {
        OrionOneClickInlineLoaderViewWrapper orionOneClickInlineLoaderViewWrapper = this.inlineLoaderView;
        if (orionOneClickInlineLoaderViewWrapper != null) {
            return orionOneClickInlineLoaderViewWrapper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("inlineLoaderView");
        return null;
    }

    @NotNull
    public final OrionOneClickLegalTermsViewWrapper getLegalTermsView$orion_payments_release() {
        OrionOneClickLegalTermsViewWrapper orionOneClickLegalTermsViewWrapper = this.legalTermsView;
        if (orionOneClickLegalTermsViewWrapper != null) {
            return orionOneClickLegalTermsViewWrapper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("legalTermsView");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionOneClickLegalViewModel> getLegalTermsViewModelFactory$orion_payments_release() {
        MAViewModelFactory<OrionOneClickLegalViewModel> mAViewModelFactory = this.legalTermsViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("legalTermsViewModelFactory");
        return null;
    }

    @NotNull
    public final OrionPaymentBtnFragment getPaymentBtnFragment$orion_payments_release() {
        OrionPaymentBtnFragment orionPaymentBtnFragment = this.paymentBtnFragment;
        if (orionPaymentBtnFragment != null) {
            return orionPaymentBtnFragment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("paymentBtnFragment");
        return null;
    }

    @NotNull
    public final OrionOneClickTransitionStateMachine getTransitionStateMachine$orion_payments_release() {
        OrionOneClickTransitionStateMachine orionOneClickTransitionStateMachine = this.transitionStateMachine;
        if (orionOneClickTransitionStateMachine != null) {
            return orionOneClickTransitionStateMachine;
        }
        Intrinsics.throwUninitializedPropertyAccessException("transitionStateMachine");
        return null;
    }

    @NotNull
    public final UniversalCheckoutDataManager getUniversalCheckoutDataManager$orion_payments_release() {
        UniversalCheckoutDataManager universalCheckoutDataManager = this.universalCheckoutDataManager;
        if (universalCheckoutDataManager != null) {
            return universalCheckoutDataManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutDataManager");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionOneClickViewModel> getViewModelFactory$orion_payments_release() {
        MAViewModelFactory<OrionOneClickViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.ma.orion.payments.ui.OrionPaymentsActivityEventsListenerFragment
    @NotNull
    public OrionPaymentsActivityEventsListenerFragment.BackResult onBackPressed() {
        getLegalTermsView$orion_payments_release().getItemCount();
        getLegalTermsView$orion_payments_release().submitItems(CollectionsKt.emptyList());
        return getTransitionStateMachine$orion_payments_release().onBackPressed();
    }

    public void onBottomSheetDismissed() {
        getOneClickViewModel().onClose();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionOneClickPaymentFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionOneClickPaymentFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentOrionOneClickPaymentBinding.inflate(inflater, container, false);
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
        getUniversalCheckoutDataManager$orion_payments_release().setJwt((String) null);
        if (loginDataEvent.isSuccess()) {
            getUniversalCheckoutDataManager$orion_payments_release().fetchJwtToken();
        }
    }

    public void onPause() {
        super.onPause();
        getBus$orion_payments_release().unregister(this);
    }

    public void onResume() {
        super.onResume();
        getBus$orion_payments_release().register(this);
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
                parcelable = (Parcelable) arguments.getParcelable(OrionPaymentsSheetActivityKt.PAYMENT_SHEET_CONFIGURATION_ARGS, OrionPaymentsSheetActivity.PaymentSheetConfiguration.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(OrionPaymentsSheetActivityKt.PAYMENT_SHEET_CONFIGURATION_ARGS);
                if (!(parcelable2 instanceof OrionPaymentsSheetActivity.PaymentSheetConfiguration)) {
                    parcelable2 = null;
                }
                parcelable = (OrionPaymentsSheetActivity.PaymentSheetConfiguration) parcelable2;
            }
            OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration = (OrionPaymentsSheetActivity.PaymentSheetConfiguration) parcelable;
            if (paymentSheetConfiguration != null) {
                injectDependencies();
                initViews();
                initViewModel(paymentSheetConfiguration);
            }
        }
    }

    public final void setBus$orion_payments_release(@NotNull StickyEventBus stickyEventBus) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "<set-?>");
        this.bus = stickyEventBus;
    }

    public final void setCheckoutView$orion_payments_release(@NotNull OrionOneClickCheckoutViewWrapper orionOneClickCheckoutViewWrapper) {
        Intrinsics.checkNotNullParameter(orionOneClickCheckoutViewWrapper, "<set-?>");
        this.checkoutView = orionOneClickCheckoutViewWrapper;
    }

    public final void setInlineLoaderView$orion_payments_release(@NotNull OrionOneClickInlineLoaderViewWrapper orionOneClickInlineLoaderViewWrapper) {
        Intrinsics.checkNotNullParameter(orionOneClickInlineLoaderViewWrapper, "<set-?>");
        this.inlineLoaderView = orionOneClickInlineLoaderViewWrapper;
    }

    public final void setLegalTermsView$orion_payments_release(@NotNull OrionOneClickLegalTermsViewWrapper orionOneClickLegalTermsViewWrapper) {
        Intrinsics.checkNotNullParameter(orionOneClickLegalTermsViewWrapper, "<set-?>");
        this.legalTermsView = orionOneClickLegalTermsViewWrapper;
    }

    public final void setLegalTermsViewModelFactory$orion_payments_release(@NotNull MAViewModelFactory<OrionOneClickLegalViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.legalTermsViewModelFactory = mAViewModelFactory;
    }

    public final void setPaymentBtnFragment$orion_payments_release(@NotNull OrionPaymentBtnFragment orionPaymentBtnFragment) {
        Intrinsics.checkNotNullParameter(orionPaymentBtnFragment, "<set-?>");
        this.paymentBtnFragment = orionPaymentBtnFragment;
    }

    public /* bridge */ void setTextAndContentDescription(@NotNull TextView textView, @NotNull TextWithAccessibility textWithAccessibility) {
        super.setTextAndContentDescription(textView, textWithAccessibility);
    }

    public final void setTransitionStateMachine$orion_payments_release(@NotNull OrionOneClickTransitionStateMachine orionOneClickTransitionStateMachine) {
        Intrinsics.checkNotNullParameter(orionOneClickTransitionStateMachine, "<set-?>");
        this.transitionStateMachine = orionOneClickTransitionStateMachine;
    }

    public final void setUniversalCheckoutDataManager$orion_payments_release(@NotNull UniversalCheckoutDataManager universalCheckoutDataManager) {
        Intrinsics.checkNotNullParameter(universalCheckoutDataManager, "<set-?>");
        this.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public final void setViewModelFactory$orion_payments_release(@NotNull MAViewModelFactory<OrionOneClickViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
