package com.disney.wdpro.dine.mvvm.booking.confirm.review;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.r;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.dine.mvvm.booking.DineSearchActivity;
import com.disney.wdpro.dine.mvvm.booking.confirm.BookingConfirmActivityViewModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.DineConfirmAdapter;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.DineConfirmRecyclerModelWrapper;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.ReviewConflictItemDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductDecorator;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.LoaderViewBinder;
import com.disney.wdpro.dine.mvvm.common.model.AnimationKt;
import com.disney.wdpro.dine.mvvm.common.view.BackKeyListener;
import com.disney.wdpro.dine.mvvm.common.view.HorizontalMarginItemDecoration;
import com.disney.wdpro.dine.mvvm.common.view.KDineBaseFragment;
import com.disney.wdpro.dine.mvvm.common.view.ext.FragmentExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.RecyclerViewExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.dine.mvvm.dpay.PaymentDpayWidgetListener;
import com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsModel;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiConfirmFormFragmentBinding;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.ext.ViewModelExtKt;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.paymentsui.constants.PaymentDisplayType;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.widget.Loader;
import java.util.ArrayList;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0006\u008f\u0001\u0092\u0001\u0095\u0001\u0018\u0000 \u009f\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u009f\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0005J\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0014\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010!J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b#\u0010!J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b$\u0010!J!\u0010%\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b%\u0010\u0015J!\u0010&\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b&\u0010\u0015J\u0019\u0010)\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010-\u001a\u00020\u00062\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J-\u00104\u001a\u0004\u0018\u0001032\u0006\u00100\u001a\u00020/2\b\u00102\u001a\u0004\u0018\u0001012\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b4\u00105J\u0019\u00106\u001a\u00020\u00062\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b6\u0010.J!\u00108\u001a\u00020\u00062\u0006\u00107\u001a\u0002032\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u00062\u0006\u0010:\u001a\u00020+H\u0016¢\u0006\u0004\b;\u0010.J\u000f\u0010<\u001a\u00020\u0006H\u0016¢\u0006\u0004\b<\u0010\u0005J7\u0010B\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\u00112\u0006\u0010?\u001a\u00020\u00112\u0006\u0010@\u001a\u00020\u00112\u0006\u0010A\u001a\u00020\bH\u0016¢\u0006\u0004\bB\u0010CJ\u001f\u0010G\u001a\u00020\u00062\u000e\u0010F\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010DH\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\rH\u0016¢\u0006\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\"\u0010O\u001a\u00020N8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010V\u001a\u00020U8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010]\u001a\u00020\\8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR(\u0010e\u001a\b\u0012\u0004\u0012\u00020d0c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR(\u0010l\u001a\b\u0012\u0004\u0012\u00020k0c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bl\u0010f\u001a\u0004\bm\u0010h\"\u0004\bn\u0010jR(\u0010p\u001a\b\u0012\u0004\u0012\u00020o0c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bp\u0010f\u001a\u0004\bq\u0010h\"\u0004\br\u0010jR\u001b\u0010w\u001a\u00020d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010vR\u001b\u0010{\u001a\u00020k8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010t\u001a\u0004\by\u0010zR\u001b\u0010\u007f\u001a\u00020o8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b|\u0010t\u001a\u0004\b}\u0010~R \u0010\u0084\u0001\u001a\u00030\u0080\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0081\u0001\u0010t\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001a\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001a\u0010\u0089\u0001\u001a\u00030\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001a\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001a\u0010\u008e\u0001\u001a\u00030\u008b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008d\u0001R\u0018\u0010\u0090\u0001\u001a\u00030\u008f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0018\u0010\u0093\u0001\u001a\u00030\u0092\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0018\u0010\u0096\u0001\u001a\u00030\u0095\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0017\u0010\u009a\u0001\u001a\u00020K8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001a\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009b\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001¨\u0006 \u0001"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmFragment;", "Lcom/disney/wdpro/dine/mvvm/common/view/KDineBaseFragment;", "Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayWidgetListener;", "Lcom/disney/wdpro/dine/mvvm/common/view/BackKeyListener;", "<init>", "()V", "", "onInitialLoadingState", "", "resultCode", "onLoginResult", "(Ljava/lang/Integer;)V", "onProfileLoadedState", "", "enabled", "onBookActionEnabledChanged", "(Ljava/lang/Boolean;)V", "", "title", "message", "onLoadErrorState", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/DineConfirmRecyclerModelWrapper;", "modelWrapper", "onRecyclerModelWrapperUpdated", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/DineConfirmRecyclerModelWrapper;)V", "Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsModel;", "specialRequestsModel", "onSaveSpecialRequests", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsModel;)V", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder$LoaderRecyclerModel;", "loaderRecyclerModel", "onOrderSubmitted", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder$LoaderRecyclerModel;)V", "onRetryOrderSubmitted", "animateBookNowButton", "showLoader", "onSubmitOrderFailState", "onProcessCardFailState", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState;", "state", "onConfirmStateChanged", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onDestroyView", "sessionId", DineCrashHelper.DINE_APP_CLIENT_ID, "accessToken", "hmac", "paymentFragmentContainerId", "populatePaymentWidgetFragment", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "", "Lcom/disney/wdpro/payments/models/FraudParameter;", "guestFraudParameters", "onReadyToProcessWidgetFragment", "([Lcom/disney/wdpro/payments/models/FraudParameter;)V", "isBackPressHandled", "()Z", "Lcom/disney/wdpro/dine/ui/databinding/DineUiConfirmFormFragmentBinding;", "_binding", "Lcom/disney/wdpro/dine/ui/databinding/DineUiConfirmFormFragmentBinding;", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "headerActions", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "getHeaderActions", "()Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "setHeaderActions", "(Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/DineConfirmAdapter;", "dineConfirmAdapter", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/DineConfirmAdapter;", "getDineConfirmAdapter", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/DineConfirmAdapter;", "setDineConfirmAdapter", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/DineConfirmAdapter;)V", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDecorator;", "addOnSummaryProductDecorator", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDecorator;", "getAddOnSummaryProductDecorator", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDecorator;", "setAddOnSummaryProductDecorator", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDecorator;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/BookingConfirmActivityViewModel;", "activityViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getActivityViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setActivityViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmViewModel;", "bookingConfirmViewModelFactory", "getBookingConfirmViewModelFactory", "setBookingConfirmViewModelFactory", "Lcom/disney/wdpro/dine/mvvm/common/viewmodel/CommonActivityViewModel;", "commonActivityViewModelFactory", "getCommonActivityViewModelFactory", "setCommonActivityViewModelFactory", "activityViewModel$delegate", "Lkotlin/Lazy;", "getActivityViewModel", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/BookingConfirmActivityViewModel;", "activityViewModel", "bookingConfirmViewModel$delegate", "getBookingConfirmViewModel", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmViewModel;", "bookingConfirmViewModel", "commonActivityViewModel$delegate", "getCommonActivityViewModel", "()Lcom/disney/wdpro/dine/mvvm/common/viewmodel/CommonActivityViewModel;", "commonActivityViewModel", "Lcom/disney/wdpro/dine/mvvm/common/view/HorizontalMarginItemDecoration;", "horizontalMarginItemDecoration$delegate", "getHorizontalMarginItemDecoration", "()Lcom/disney/wdpro/dine/mvvm/common/view/HorizontalMarginItemDecoration;", "horizontalMarginItemDecoration", "Lcom/disney/wdpro/support/recyclerview/fade/c;", "fadeRecyclerViewItems", "Lcom/disney/wdpro/support/recyclerview/fade/c;", "", "submitAnimationDuration", "J", "Landroid/animation/ObjectAnimator;", "bookNowButtonExitAnimator", "Landroid/animation/ObjectAnimator;", "bookNowButtonEnterAnimator", "com/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmFragment$bookNowErrorBannerListener$1", "bookNowErrorBannerListener", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmFragment$bookNowErrorBannerListener$1;", "com/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmFragment$bookNowProcessCardErrorBannerListener$1", "bookNowProcessCardErrorBannerListener", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmFragment$bookNowProcessCardErrorBannerListener$1;", "com/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmFragment$getAuthErrorListener$1", "getAuthErrorListener", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmFragment$getAuthErrorListener$1;", "getBinding", "()Lcom/disney/wdpro/dine/ui/databinding/DineUiConfirmFormFragmentBinding;", "binding", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "getPaymentFragment", "()Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "paymentFragment", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBookingConfirmFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookingConfirmFragment.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n+ 4 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,331:1\n41#2,2:332\n29#2:334\n43#2:335\n41#2,2:336\n29#2:338\n43#2:339\n41#2,2:340\n29#2:342\n43#2:343\n41#2,2:344\n29#2:346\n43#2:347\n41#2,2:348\n29#2:350\n43#2:351\n19#2,3:352\n22#2:356\n13#2,3:357\n16#2:361\n19#2,3:362\n22#2:366\n19#3:355\n19#3:365\n13#4:360\n*S KotlinDebug\n*F\n+ 1 BookingConfirmFragment.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmFragment\n*L\n124#1:332,2\n124#1:334\n124#1:335\n125#1:336,2\n125#1:338\n125#1:339\n126#1:340,2\n126#1:342\n126#1:343\n127#1:344,2\n127#1:346\n127#1:347\n128#1:348,2\n128#1:350\n128#1:351\n71#1:352,3\n71#1:356\n75#1:357,3\n75#1:361\n79#1:362,3\n79#1:366\n71#1:355\n79#1:365\n75#1:360\n*E\n"})
public final class BookingConfirmFragment extends KDineBaseFragment implements PaymentDpayWidgetListener, BackKeyListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String PAYMENT_FRAGMENT_TAG = "PaymentFragment";

    @Nullable
    private DineUiConfirmFormFragmentBinding _binding;

    @Inject
    public com.disney.wdpro.fnb.commons.k<BookingConfirmActivityViewModel> activityViewModelFactory;

    @Inject
    public AddOnSummaryProductDecorator addOnSummaryProductDecorator;
    private ObjectAnimator bookNowButtonEnterAnimator;
    private ObjectAnimator bookNowButtonExitAnimator;

    @Inject
    public com.disney.wdpro.fnb.commons.k<BookingConfirmViewModel> bookingConfirmViewModelFactory;

    @Inject
    public com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> commonActivityViewModelFactory;

    @Inject
    public DineConfirmAdapter dineConfirmAdapter;
    private com.disney.wdpro.support.recyclerview.fade.c fadeRecyclerViewItems;

    @Inject
    public HeaderActions headerActions;
    private long submitAnimationDuration;

    /* JADX INFO: renamed from: activityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy activityViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.a
        public final Object invoke() {
            return BookingConfirmFragment.activityViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: bookingConfirmViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy bookingConfirmViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.b
        public final Object invoke() {
            return BookingConfirmFragment.bookingConfirmViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: commonActivityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy commonActivityViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.c
        public final Object invoke() {
            return BookingConfirmFragment.commonActivityViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: horizontalMarginItemDecoration$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy horizontalMarginItemDecoration = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.d
        public final Object invoke() {
            return BookingConfirmFragment.horizontalMarginItemDecoration_delegate$lambda$0(this.a);
        }
    });

    @NotNull
    private final BookingConfirmFragment$bookNowErrorBannerListener$1 bookNowErrorBannerListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmFragment$bookNowErrorBannerListener$1
        public void onErrorBannerDismiss(String tag) {
            r activity = this.this$0.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }

        public void onErrorBannerRetry(String tag) {
            this.this$0.getBookingConfirmViewModel().onConfirmRetry();
        }
    };

    @NotNull
    private final BookingConfirmFragment$bookNowProcessCardErrorBannerListener$1 bookNowProcessCardErrorBannerListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmFragment$bookNowProcessCardErrorBannerListener$1
        public void onErrorBannerDismiss(String tag) {
        }

        public void onErrorBannerRetry(String tag) {
            this.this$0.getBookingConfirmViewModel().onConfirmRetry();
        }
    };

    @NotNull
    private final BookingConfirmFragment$getAuthErrorListener$1 getAuthErrorListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmFragment$getAuthErrorListener$1
        public void onErrorBannerDismiss(String tag) {
            r activity = this.this$0.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }

        public void onErrorBannerRetry(String tag) {
        }
    };

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmFragment$Companion;", "", "<init>", "()V", "PAYMENT_FRAGMENT_TAG", "", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "withAnimation", "", "noPush", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ FragmentNavigationEntry createNavigationEntry$default(Companion companion, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                z2 = true;
            }
            return companion.createNavigationEntry(z, z2);
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(boolean withAnimation, boolean noPush) {
            FragmentNavigationEntry.b bVarWithLoginCheck = new FragmentNavigationEntry.b(new BookingConfirmFragment()).withLoginCheck();
            if (noPush) {
                bVarWithLoginCheck.m();
            }
            if (withAnimation) {
                bVarWithLoginCheck.withAnimations(new com.disney.wdpro.support.anim.e());
            }
            FragmentNavigationEntry fragmentNavigationEntryK = bVarWithLoginCheck.k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BookingConfirmActivityViewModel activityViewModel_delegate$lambda$0(BookingConfirmFragment bookingConfirmFragment) {
        r rVarRequireActivity = bookingConfirmFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (BookingConfirmActivityViewModel) v1.f(rVarRequireActivity, bookingConfirmFragment.getActivityViewModelFactory()).a(BookingConfirmActivityViewModel.class);
    }

    private final void animateBookNowButton(final LoaderViewBinder.LoaderRecyclerModel loaderRecyclerModel) {
        ObjectAnimator objectAnimator = this.bookNowButtonExitAnimator;
        ObjectAnimator objectAnimator2 = null;
        if (objectAnimator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookNowButtonExitAnimator");
            objectAnimator = null;
        }
        objectAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmFragment.animateBookNowButton.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                BookingConfirmFragment.this.showLoader(loaderRecyclerModel);
                HyperionButton hyperionButton = BookingConfirmFragment.this.getBinding().btnDineBookReservation;
                if (hyperionButton != null) {
                    ViewExtensionsKt.setAsGone(hyperionButton);
                }
            }
        });
        ObjectAnimator objectAnimator3 = this.bookNowButtonExitAnimator;
        if (objectAnimator3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookNowButtonExitAnimator");
        } else {
            objectAnimator2 = objectAnimator3;
        }
        objectAnimator2.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BookingConfirmViewModel bookingConfirmViewModel_delegate$lambda$0(BookingConfirmFragment bookingConfirmFragment) {
        return (BookingConfirmViewModel) v1.d(bookingConfirmFragment, bookingConfirmFragment.getBookingConfirmViewModelFactory()).a(BookingConfirmViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CommonActivityViewModel commonActivityViewModel_delegate$lambda$0(BookingConfirmFragment bookingConfirmFragment) {
        r rVarRequireActivity = bookingConfirmFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (CommonActivityViewModel) v1.f(rVarRequireActivity, bookingConfirmFragment.getCommonActivityViewModelFactory()).a(CommonActivityViewModel.class);
    }

    private final BookingConfirmActivityViewModel getActivityViewModel() {
        return (BookingConfirmActivityViewModel) this.activityViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DineUiConfirmFormFragmentBinding getBinding() {
        DineUiConfirmFormFragmentBinding dineUiConfirmFormFragmentBinding = this._binding;
        Intrinsics.checkNotNull(dineUiConfirmFormFragmentBinding);
        return dineUiConfirmFormFragmentBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BookingConfirmViewModel getBookingConfirmViewModel() {
        return (BookingConfirmViewModel) this.bookingConfirmViewModel.getValue();
    }

    private final CommonActivityViewModel getCommonActivityViewModel() {
        return (CommonActivityViewModel) this.commonActivityViewModel.getValue();
    }

    private final HorizontalMarginItemDecoration getHorizontalMarginItemDecoration() {
        return (HorizontalMarginItemDecoration) this.horizontalMarginItemDecoration.getValue();
    }

    private final PaymentFragment getPaymentFragment() {
        PaymentFragment paymentFragmentO0 = getParentFragmentManager().o0(PAYMENT_FRAGMENT_TAG);
        if (paymentFragmentO0 instanceof PaymentFragment) {
            return paymentFragmentO0;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HorizontalMarginItemDecoration horizontalMarginItemDecoration_delegate$lambda$0(BookingConfirmFragment bookingConfirmFragment) {
        return new HorizontalMarginItemDecoration(bookingConfirmFragment.getResources().getDimensionPixelOffset(R.dimen.margin_normal), HorizontalMarginItemDecoration.FilterType.EXCLUDE, SetsKt.setOf(ReviewConflictItemDA.ViewHolder.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$5(BookingConfirmFragment bookingConfirmFragment, View view) {
        BookingConfirmViewModel.onConfirmSelected$default(bookingConfirmFragment.getBookingConfirmViewModel(), false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onBookActionEnabledChanged(Boolean enabled) {
        getBinding().btnDineBookReservation.setEnabled(enabled != null ? enabled.booleanValue() : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onConfirmStateChanged(BookingConfirmState state) {
        if (state instanceof BookingConfirmState.InitialLoading) {
            onInitialLoadingState();
            return;
        }
        if (state instanceof BookingConfirmState.ProfileLoaded) {
            return;
        }
        if (state instanceof BookingConfirmState.ProfileLoadError) {
            BookingConfirmState.ProfileLoadError profileLoadError = (BookingConfirmState.ProfileLoadError) state;
            onLoadErrorState(profileLoadError.getTitle(), profileLoadError.getMessage());
            return;
        }
        if (state instanceof BookingConfirmState.GetAuthLoaded) {
            onProfileLoadedState();
            return;
        }
        if (state instanceof BookingConfirmState.GetAuthError) {
            BookingConfirmState.GetAuthError getAuthError = (BookingConfirmState.GetAuthError) state;
            onLoadErrorState(getAuthError.getTitle(), getAuthError.getMessage());
            return;
        }
        if (state instanceof BookingConfirmState.SubmitOrderLoading) {
            onOrderSubmitted(((BookingConfirmState.SubmitOrderLoading) state).getLoaderRecyclerModel());
            return;
        }
        if (state instanceof BookingConfirmState.RetrySubmitOrderLoading) {
            onRetryOrderSubmitted(((BookingConfirmState.RetrySubmitOrderLoading) state).getLoaderRecyclerModel());
            return;
        }
        if (state instanceof BookingConfirmState.SubmitOrderFail) {
            BookingConfirmState.SubmitOrderFail submitOrderFail = (BookingConfirmState.SubmitOrderFail) state;
            onSubmitOrderFailState(submitOrderFail.getTitle(), submitOrderFail.getMessage());
        } else if (state instanceof BookingConfirmState.ProcessCardError) {
            BookingConfirmState.ProcessCardError processCardError = (BookingConfirmState.ProcessCardError) state;
            onProcessCardFailState(processCardError.getTitle(), processCardError.getMessage());
        }
    }

    private final void onInitialLoadingState() {
        com.disney.wdpro.support.recyclerview.fade.c cVar = this.fadeRecyclerViewItems;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fadeRecyclerViewItems");
            cVar = null;
        }
        cVar.a(CollectionsKt.emptyList(), true, true);
        Loader loader = getBinding().progressLoader;
        Intrinsics.checkNotNullExpressionValue(loader, "progressLoader");
        ViewExtensionsKt.setAsVisible(loader);
    }

    private final void onLoadErrorState(String title, String message) {
        com.disney.wdpro.support.recyclerview.fade.c cVar = this.fadeRecyclerViewItems;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fadeRecyclerViewItems");
            cVar = null;
        }
        cVar.b();
        Loader loader = getBinding().progressLoader;
        Intrinsics.checkNotNullExpressionValue(loader, "progressLoader");
        ViewExtensionsKt.setAsGone(loader);
        FragmentExtensionsKt.showBanner(this, message, this.getAuthErrorListener, false, title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLoginResult(Integer resultCode) {
        getBookingConfirmViewModel().onLoginResult();
    }

    private final void onOrderSubmitted(LoaderViewBinder.LoaderRecyclerModel loaderRecyclerModel) {
        com.disney.wdpro.support.dialog.c.e();
        animateBookNowButton(loaderRecyclerModel);
    }

    private final void onProcessCardFailState(final String title, final String message) {
        r activity = getActivity();
        if (activity != null) {
            activity.setResult(DineSearchActivity.BOOKING_FAILURE_RESULT_CODE);
        }
        ObjectAnimator objectAnimator = this.bookNowButtonEnterAnimator;
        ObjectAnimator objectAnimator2 = null;
        if (objectAnimator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookNowButtonEnterAnimator");
            objectAnimator = null;
        }
        objectAnimator.removeAllListeners();
        ObjectAnimator objectAnimator3 = this.bookNowButtonEnterAnimator;
        if (objectAnimator3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookNowButtonEnterAnimator");
            objectAnimator3 = null;
        }
        objectAnimator3.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmFragment.onProcessCardFailState.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                BookingConfirmFragment.this.getDineConfirmAdapter().hideLoader();
                com.disney.wdpro.support.recyclerview.fade.c cVar = BookingConfirmFragment.this.fadeRecyclerViewItems;
                if (cVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fadeRecyclerViewItems");
                    cVar = null;
                }
                cVar.b();
                BookingConfirmFragment bookingConfirmFragment = BookingConfirmFragment.this;
                FragmentExtensionsKt.showBanner(bookingConfirmFragment, message, bookingConfirmFragment.bookNowProcessCardErrorBannerListener, false, title);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                HyperionButton hyperionButton = BookingConfirmFragment.this.getBinding().btnDineBookReservation;
                if (hyperionButton != null) {
                    ViewExtensionsKt.setAsVisible(hyperionButton);
                }
            }
        });
        ObjectAnimator objectAnimator4 = this.bookNowButtonExitAnimator;
        if (objectAnimator4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookNowButtonExitAnimator");
            objectAnimator4 = null;
        }
        if (objectAnimator4.isRunning()) {
            ObjectAnimator objectAnimator5 = this.bookNowButtonExitAnimator;
            if (objectAnimator5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bookNowButtonExitAnimator");
                objectAnimator5 = null;
            }
            objectAnimator5.cancel();
        }
        ObjectAnimator objectAnimator6 = this.bookNowButtonEnterAnimator;
        if (objectAnimator6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookNowButtonEnterAnimator");
        } else {
            objectAnimator2 = objectAnimator6;
        }
        objectAnimator2.start();
    }

    private final void onProfileLoadedState() {
        com.disney.wdpro.support.recyclerview.fade.c cVar = this.fadeRecyclerViewItems;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fadeRecyclerViewItems");
            cVar = null;
        }
        cVar.b();
        Loader loader = getBinding().progressLoader;
        Intrinsics.checkNotNullExpressionValue(loader, "progressLoader");
        ViewExtensionsKt.setAsGone(loader);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRecyclerModelWrapperUpdated(DineConfirmRecyclerModelWrapper modelWrapper) {
        if (modelWrapper != null) {
            getDineConfirmAdapter().updateModelWrapper(modelWrapper);
        }
    }

    private final void onRetryOrderSubmitted(LoaderViewBinder.LoaderRecyclerModel loaderRecyclerModel) {
        com.disney.wdpro.support.dialog.c.e();
        animateBookNowButton(loaderRecyclerModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSaveSpecialRequests(SpecialRequestsModel specialRequestsModel) {
        getBookingConfirmViewModel().onSaveSpecialRequests$dine_ui_release(specialRequestsModel);
    }

    private final void onSubmitOrderFailState(final String title, final String message) {
        r activity = getActivity();
        if (activity != null) {
            activity.setResult(DineSearchActivity.BOOKING_FAILURE_RESULT_CODE);
        }
        ObjectAnimator objectAnimator = this.bookNowButtonEnterAnimator;
        ObjectAnimator objectAnimator2 = null;
        if (objectAnimator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookNowButtonEnterAnimator");
            objectAnimator = null;
        }
        objectAnimator.removeAllListeners();
        ObjectAnimator objectAnimator3 = this.bookNowButtonEnterAnimator;
        if (objectAnimator3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookNowButtonEnterAnimator");
            objectAnimator3 = null;
        }
        objectAnimator3.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmFragment.onSubmitOrderFailState.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                BookingConfirmFragment.this.getDineConfirmAdapter().hideLoader();
                com.disney.wdpro.support.recyclerview.fade.c cVar = BookingConfirmFragment.this.fadeRecyclerViewItems;
                if (cVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fadeRecyclerViewItems");
                    cVar = null;
                }
                cVar.b();
                BookingConfirmFragment bookingConfirmFragment = BookingConfirmFragment.this;
                FragmentExtensionsKt.showBanner(bookingConfirmFragment, message, bookingConfirmFragment.bookNowErrorBannerListener, false, title);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                HyperionButton hyperionButton = BookingConfirmFragment.this.getBinding().btnDineBookReservation;
                if (hyperionButton != null) {
                    ViewExtensionsKt.setAsVisible(hyperionButton);
                }
            }
        });
        ObjectAnimator objectAnimator4 = this.bookNowButtonExitAnimator;
        if (objectAnimator4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookNowButtonExitAnimator");
            objectAnimator4 = null;
        }
        if (objectAnimator4.isRunning()) {
            ObjectAnimator objectAnimator5 = this.bookNowButtonExitAnimator;
            if (objectAnimator5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bookNowButtonExitAnimator");
                objectAnimator5 = null;
            }
            objectAnimator5.cancel();
        }
        ObjectAnimator objectAnimator6 = this.bookNowButtonEnterAnimator;
        if (objectAnimator6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookNowButtonEnterAnimator");
        } else {
            objectAnimator2 = objectAnimator6;
        }
        objectAnimator2.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLoader(LoaderViewBinder.LoaderRecyclerModel loaderRecyclerModel) {
        getDineConfirmAdapter().showLoader(loaderRecyclerModel);
        getBinding().confirmFormRecyclerView.smoothScrollToPosition(getDineConfirmAdapter().getItemCount());
        ArrayList arrayList = new ArrayList();
        if (getDineConfirmAdapter().getLoaderIndex() != -1) {
            arrayList.add(Integer.valueOf(getDineConfirmAdapter().getLoaderIndex()));
        }
        com.disney.wdpro.support.recyclerview.fade.c cVar = this.fadeRecyclerViewItems;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fadeRecyclerViewItems");
            cVar = null;
        }
        cVar.a(arrayList, true, true);
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<BookingConfirmActivityViewModel> getActivityViewModelFactory() {
        com.disney.wdpro.fnb.commons.k<BookingConfirmActivityViewModel> kVar = this.activityViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("activityViewModelFactory");
        return null;
    }

    @NotNull
    public final AddOnSummaryProductDecorator getAddOnSummaryProductDecorator() {
        AddOnSummaryProductDecorator addOnSummaryProductDecorator = this.addOnSummaryProductDecorator;
        if (addOnSummaryProductDecorator != null) {
            return addOnSummaryProductDecorator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("addOnSummaryProductDecorator");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<BookingConfirmViewModel> getBookingConfirmViewModelFactory() {
        com.disney.wdpro.fnb.commons.k<BookingConfirmViewModel> kVar = this.bookingConfirmViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bookingConfirmViewModelFactory");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> getCommonActivityViewModelFactory() {
        com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> kVar = this.commonActivityViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commonActivityViewModelFactory");
        return null;
    }

    @NotNull
    public final DineConfirmAdapter getDineConfirmAdapter() {
        DineConfirmAdapter dineConfirmAdapter = this.dineConfirmAdapter;
        if (dineConfirmAdapter != null) {
            return dineConfirmAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dineConfirmAdapter");
        return null;
    }

    @NotNull
    public final HeaderActions getHeaderActions() {
        HeaderActions headerActions = this.headerActions;
        if (headerActions != null) {
            return headerActions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerActions");
        return null;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.view.BackKeyListener
    public boolean isBackPressHandled() {
        return getBookingConfirmViewModel().isBackPressHandled();
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        SingleLiveEventMediator<BookingConfirmState> confirmStateLiveData$dine_ui_release = getBookingConfirmViewModel().getConfirmStateLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, confirmStateLiveData$dine_ui_release);
        confirmStateLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmFragment$onActivityCreated$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onConfirmStateChanged((BookingConfirmState) t);
            }
        });
        r0<Boolean> bookActionEnabledLiveData$dine_ui_release = getBookingConfirmViewModel().getBookActionEnabledLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, bookActionEnabledLiveData$dine_ui_release);
        bookActionEnabledLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmFragment$onActivityCreated$$inlined$reObserve$2
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onBookActionEnabledChanged((Boolean) t);
            }
        });
        r0<DineConfirmRecyclerModelWrapper> recyclerModelWrapperLiveData$dine_ui_release = getBookingConfirmViewModel().getRecyclerModelWrapperLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, recyclerModelWrapperLiveData$dine_ui_release);
        recyclerModelWrapperLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmFragment$onActivityCreated$$inlined$reObserve$3
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onRecyclerModelWrapperUpdated((DineConfirmRecyclerModelWrapper) t);
            }
        });
        r0<SpecialRequestsModel> saveSpecialRequestsLiveData$dine_ui_release = getActivityViewModel().getSaveSpecialRequestsLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, saveSpecialRequestsLiveData$dine_ui_release);
        saveSpecialRequestsLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmFragment$onActivityCreated$$inlined$reObserve$4
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onSaveSpecialRequests((SpecialRequestsModel) t);
            }
        });
        m0<Integer> loginResultLiveData$dine_ui_release = getCommonActivityViewModel().getLoginResultLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, loginResultLiveData$dine_ui_release);
        loginResultLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmFragment$onActivityCreated$$inlined$reObserve$5
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onLoginResult((Integer) t);
            }
        });
        RecyclerView recyclerView = getBinding().confirmFormRecyclerView;
        recyclerView.setAdapter(getDineConfirmAdapter());
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        Intrinsics.checkNotNull(recyclerView);
        RecyclerViewExtensionsKt.reAddItemDecoration(recyclerView, getHorizontalMarginItemDecoration());
        RecyclerViewExtensionsKt.reAddItemDecoration(recyclerView, getAddOnSummaryProductDecorator());
        this.fadeRecyclerViewItems = new com.disney.wdpro.support.recyclerview.fade.c(getBinding().confirmFormRecyclerView, getDineConfirmAdapter());
        Loader loader = getBinding().progressLoader;
        Intrinsics.checkNotNullExpressionValue(loader, "progressLoader");
        ViewExtensionsKt.setAsGone(loader);
        getBinding().btnDineBookReservation.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BookingConfirmFragment.onActivityCreated$lambda$5(this.a, view);
            }
        });
        getHeaderActions().showTitle(true);
        getHeaderActions().updateTitle(getString(R.string.dine_booking_form_title));
        if (savedInstanceState == null) {
            getBookingConfirmViewModel().startFlow(this, getActivityViewModel().getPaymentDpayWidgetHandler());
        } else {
            getBookingConfirmViewModel().onRestore$dine_ui_release(savedInstanceState);
        }
        if (getBookingConfirmViewModel().isPrepaymentRequired()) {
            HyperionButton hyperionButton = getBinding().btnDineBookReservation;
            Context context = getContext();
            hyperionButton.setText(context != null ? context.getString(R.string.dine_booking_form_book_reservations_preypament) : null);
        }
        com.disney.wdpro.support.util.b.g(getBinding().btnDineBookReservation, ((Object) getBinding().btnDineBookReservation.getText()) + StringUtils.COMMA_SPACE_DELIMITER);
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getLifecycle().a(getBookingConfirmViewModel());
        this.submitAnimationDuration = getResources().getInteger(R.integer.dine_ui_confirm_fragment_submit_animation_duration);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DineUiConfirmFormFragmentBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    @Override // com.disney.wdpro.commons.f
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // com.disney.wdpro.dine.mvvm.dpay.PaymentDpayWidgetListener
    public void onReadyToProcessWidgetFragment(@Nullable FraudParameter[] guestFraudParameters) {
        PaymentFragment paymentFragment = getPaymentFragment();
        if (paymentFragment != null) {
            if (guestFraudParameters != null) {
                if (!(guestFraudParameters.length == 0)) {
                    paymentFragment.processCards((FraudParameter[]) Arrays.copyOf(guestFraudParameters, guestFraudParameters.length));
                    return;
                }
            }
            paymentFragment.processCards(new FraudParameter[0]);
        }
    }

    @Override // com.disney.wdpro.commons.f
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        getBookingConfirmViewModel().onSaveInstance$dine_ui_release(outState);
        super.onSaveInstanceState(outState);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        HyperionButton hyperionButton = getBinding().btnDineBookReservation;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "btnDineBookReservation");
        this.bookNowButtonExitAnimator = AnimationKt.objectAnimatorTranslateY(hyperionButton, 0.0f, 100.0f, this.submitAnimationDuration);
        HyperionButton hyperionButton2 = getBinding().btnDineBookReservation;
        Intrinsics.checkNotNullExpressionValue(hyperionButton2, "btnDineBookReservation");
        this.bookNowButtonEnterAnimator = AnimationKt.objectAnimatorTranslateY(hyperionButton2, 100.0f, 0.0f, this.submitAnimationDuration);
    }

    @Override // com.disney.wdpro.dine.mvvm.dpay.PaymentDpayWidgetListener
    public void populatePaymentWidgetFragment(@NotNull String sessionId, @NotNull String clientId, @NotNull String accessToken, @NotNull String hmac, int paymentFragmentContainerId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(clientId, DineCrashHelper.DINE_APP_CLIENT_ID);
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(hmac, "hmac");
        try {
            getParentFragmentManager().r().w(paymentFragmentContainerId, PaymentFragment.Companion.newInstance$default(PaymentFragment.Companion, sessionId, clientId, accessToken, hmac, true, false, (PaymentDisplayType) null, false, (String) null, (DpayAnalyticsService) null, true, 992, (Object) null), PAYMENT_FRAGMENT_TAG).m();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public final void setActivityViewModelFactory(@NotNull com.disney.wdpro.fnb.commons.k<BookingConfirmActivityViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.activityViewModelFactory = kVar;
    }

    public final void setAddOnSummaryProductDecorator(@NotNull AddOnSummaryProductDecorator addOnSummaryProductDecorator) {
        Intrinsics.checkNotNullParameter(addOnSummaryProductDecorator, "<set-?>");
        this.addOnSummaryProductDecorator = addOnSummaryProductDecorator;
    }

    public final void setBookingConfirmViewModelFactory(@NotNull com.disney.wdpro.fnb.commons.k<BookingConfirmViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.bookingConfirmViewModelFactory = kVar;
    }

    public final void setCommonActivityViewModelFactory(@NotNull com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.commonActivityViewModelFactory = kVar;
    }

    public final void setDineConfirmAdapter(@NotNull DineConfirmAdapter dineConfirmAdapter) {
        Intrinsics.checkNotNullParameter(dineConfirmAdapter, "<set-?>");
        this.dineConfirmAdapter = dineConfirmAdapter;
    }

    public final void setHeaderActions(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.headerActions = headerActions;
    }
}
