package com.disney.wdpro.eservices_ui.commons.checkout;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.m0;
import androidx.lifecycle.q;
import androidx.lifecycle.u1;
import androidx.lifecycle.x1;
import androidx.lifecycle.z1;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.eservices_ui.commons.R;
import com.disney.wdpro.eservices_ui.commons.component.ResortCommonsComponentProvider;
import com.disney.wdpro.eservices_ui.commons.data.dto.CheckoutDetails;
import com.disney.wdpro.eservices_ui.commons.data.dto.ContentElements;
import com.disney.wdpro.eservices_ui.commons.databinding.CheckoutViewBinding;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.commons.utils.ConversionUtilsKt;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.support.radial_spinner.f;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.k;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 T2\u00020\u0001:\u0002UTB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\u001bJ\u000f\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010\u001bJ\u000f\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\u001bJ\u0019\u0010$\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010\u001bJ\u000f\u0010'\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010\u001bJ\u000f\u0010(\u001a\u00020\fH\u0002¢\u0006\u0004\b(\u0010\u001bJ\u000f\u0010)\u001a\u00020\fH\u0002¢\u0006\u0004\b)\u0010\u001bJ\u000f\u0010*\u001a\u00020\fH\u0002¢\u0006\u0004\b*\u0010\u001bJ\u000f\u0010+\u001a\u00020\fH\u0002¢\u0006\u0004\b+\u0010\u001bJ\u000f\u0010,\u001a\u00020\fH\u0014¢\u0006\u0004\b,\u0010\u001bJ\u000f\u0010-\u001a\u00020\fH\u0014¢\u0006\u0004\b-\u0010\u001bJ\r\u0010.\u001a\u00020\f¢\u0006\u0004\b.\u0010\u001bJ\r\u00100\u001a\u00020/¢\u0006\u0004\b0\u00101J+\u00106\u001a\u00020\f2\b\u00103\u001a\u0004\u0018\u0001022\b\u00104\u001a\u0004\u0018\u00010/2\b\b\u0002\u00105\u001a\u00020/¢\u0006\u0004\b6\u00107J\u0015\u0010:\u001a\u00020\f2\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;R\"\u0010=\u001a\u00020<8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0018\u0010D\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010FR\u0018\u00104\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010GR\u0016\u00105\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010GR\u0018\u0010H\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010J\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010GR\u001d\u0010P\u001a\u0004\u0018\u00010K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0014\u0010R\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006V"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckOutView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$States;", "state", "", "handleStateChange", "(Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$States;)V", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$Events;", "event", "handleEventChange", "(Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$Events;)V", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$States$LoadedState;", "showLoadState", "(Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$States$LoadedState;)V", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ContentElements;", "contentElements", "initContent", "(Lcom/disney/wdpro/eservices_ui/commons/data/dto/ContentElements;)Lkotlin/Unit;", "initListeners", "()V", "setUpViewModel", "", "enable", "showBasic", "(Z)V", "hideCheckoutLoader", "showLoader", "showConfirmation", "showPostCheckOut", "(Lcom/disney/wdpro/eservices_ui/commons/data/dto/ContentElements;)V", "showTryAgain", "showError", "handleFocus", "handleFocusTryAgain", "focusOnLoadingView", "disableMainViewFocus", "onAttachedToWindow", "onDetachedFromWindow", "onPause", "", "getScreenTitle", "()Ljava/lang/String;", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "balance", "screenTitle", "setCheckoutInfo", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckOutView$CheckOutListener;", "checkOutListener", "setListener", "(Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckOutView$CheckOutListener;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory$resort_commons_release", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory$resort_commons_release", "(Landroidx/lifecycle/u1$c;)V", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "Ljava/lang/String;", "listener", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckOutView$CheckOutListener;", "checkoutLoaderReportTag", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel;", "viewModel", "Lcom/disney/wdpro/eservices_ui/commons/databinding/CheckoutViewBinding;", "binding", "Lcom/disney/wdpro/eservices_ui/commons/databinding/CheckoutViewBinding;", "Companion", "CheckOutListener", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckOutView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckOutView.kt\ncom/disney/wdpro/eservices_ui/commons/checkout/CheckOutView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewModelProviderGet.kt\nandroidx/lifecycle/ViewModelProviderGetKt\n*L\n1#1,465:1\n1#2:466\n29#3:467\n*S KotlinDebug\n*F\n+ 1 CheckOutView.kt\ncom/disney/wdpro/eservices_ui/commons/checkout/CheckOutView\n*L\n67#1:467\n*E\n"})
public final class CheckOutView extends LinearLayout {

    @NotNull
    public static final String SCREEN_TITLE_FOLIO = "folio";

    @NotNull
    public static final String SCREEN_TITLE_RESERVATION_DETAILS = "reservationDetails";

    @Nullable
    private String balance;

    @NotNull
    private final CheckoutViewBinding binding;

    @NotNull
    private String checkoutLoaderReportTag;

    @Nullable
    private CheckOutListener listener;

    @Nullable
    private ResortItem resortItem;

    @Nullable
    private p0 scope;

    @NotNull
    private String screenTitle;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @Inject
    public u1.c viewModelFactory;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckOutView$CheckOutListener;", "", "onHideView", "", "onShowView", "onUpdateCheckOutClicked", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface CheckOutListener {
        void onHideView();

        void onShowView();

        void onUpdateCheckOutClicked();
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CheckoutViewModel.Origin.values().length];
            try {
                iArr[CheckoutViewModel.Origin.LOAD_CHECK_OUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CheckoutViewModel.Origin.UPDATE_CHECK_OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.checkout.CheckOutView$onAttachedToWindow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$States;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.checkout.CheckOutView$onAttachedToWindow$1", f = "CheckOutView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CheckoutViewModel.States, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = CheckOutView.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(CheckoutViewModel.States states, Continuation<? super Unit> continuation) {
            return create(states, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            CheckoutViewModel.States states = (CheckoutViewModel.States) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CheckOutView.this.handleStateChange(states);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.checkout.CheckOutView$onAttachedToWindow$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$Events;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.checkout.CheckOutView$onAttachedToWindow$2", f = "CheckOutView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CheckoutViewModel.Events, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = CheckOutView.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(CheckoutViewModel.Events events, Continuation<? super Unit> continuation) {
            return create(events, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            CheckoutViewModel.Events events = (CheckoutViewModel.Events) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CheckOutView.this.handleEventChange(events);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CheckOutView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void disableMainViewFocus() {
        clearFocus();
        sendAccessibilityEvent(65536);
        setImportantForAccessibility(2);
        setFocusable(0);
    }

    private final void focusOnLoadingView() {
        setImportantForAccessibility(1);
        setFocusable(1);
        requestFocus();
        sendAccessibilityEvent(8);
    }

    private final CheckoutViewModel getViewModel() {
        return (CheckoutViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleEventChange(CheckoutViewModel.Events event) throws NoWhenBranchMatchedException {
        if (event != null) {
            if (event instanceof CheckoutViewModel.Events.StarCheckoutButtonClicked) {
                showConfirmation();
                handleFocus();
                return;
            }
            String str = "UpdateCheckout";
            if (event instanceof CheckoutViewModel.Events.ConfirmationButtonClicked) {
                this.checkoutLoaderReportTag = "UpdateCheckout";
                showLoader();
                CheckOutListener checkOutListener = this.listener;
                if (checkOutListener != null) {
                    checkOutListener.onUpdateCheckOutClicked();
                }
                CheckoutViewModel viewModel = getViewModel();
                if (viewModel != null) {
                    ResortItem resortItem = this.resortItem;
                    String reservationNumber = resortItem != null ? resortItem.getReservationNumber() : null;
                    ResortItem resortItem2 = this.resortItem;
                    viewModel.updateCheckout(reservationNumber, resortItem2 != null ? resortItem2.getFacilityId() : null);
                    return;
                }
                return;
            }
            if (event instanceof CheckoutViewModel.Events.CancelButtonClicked) {
                showBasic(true);
                handleFocus();
                return;
            }
            if (!(event instanceof CheckoutViewModel.Events.TryAgainButtonClicked)) {
                throw new NoWhenBranchMatchedException();
            }
            CheckoutViewModel.Events.TryAgainButtonClicked tryAgainButtonClicked = (CheckoutViewModel.Events.TryAgainButtonClicked) event;
            CheckoutViewModel.Origin origin = tryAgainButtonClicked.getOrigin();
            int[] iArr = WhenMappings.$EnumSwitchMapping$0;
            int i = iArr[origin.ordinal()];
            if (i == 1) {
                str = "LoadCheckout";
            } else if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.checkoutLoaderReportTag = str;
            showLoader();
            int i2 = iArr[tryAgainButtonClicked.getOrigin().ordinal()];
            if (i2 == 1) {
                CheckoutViewModel viewModel2 = getViewModel();
                if (viewModel2 != null) {
                    viewModel2.loadData(this.resortItem, this.screenTitle, this.balance);
                    return;
                }
                return;
            }
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            CheckOutListener checkOutListener2 = this.listener;
            if (checkOutListener2 != null) {
                checkOutListener2.onUpdateCheckOutClicked();
            }
            CheckoutViewModel viewModel3 = getViewModel();
            if (viewModel3 != null) {
                ResortItem resortItem3 = this.resortItem;
                String reservationNumber2 = resortItem3 != null ? resortItem3.getReservationNumber() : null;
                ResortItem resortItem4 = this.resortItem;
                viewModel3.updateCheckout(reservationNumber2, resortItem4 != null ? resortItem4.getFacilityId() : null);
            }
        }
    }

    private final void handleFocus() {
        m0<CheckoutViewModel.Events> checkoutEventsLiveData;
        disableMainViewFocus();
        CheckoutViewBinding checkoutViewBinding = this.binding;
        CheckoutViewModel viewModel = getViewModel();
        CheckoutViewModel.Events events = (viewModel == null || (checkoutEventsLiveData = viewModel.getCheckoutEventsLiveData()) == null) ? null : (CheckoutViewModel.Events) checkoutEventsLiveData.getValue();
        if (events instanceof CheckoutViewModel.Events.TryAgainButtonClicked) {
            handleFocusTryAgain();
            return;
        }
        if (events instanceof CheckoutViewModel.Events.CancelButtonClicked) {
            checkoutViewBinding.checkOutBtnStart.requestFocus();
            checkoutViewBinding.checkOutBtnStart.sendAccessibilityEvent(8);
        } else if (events instanceof CheckoutViewModel.Events.ConfirmationButtonClicked) {
            checkoutViewBinding.checkOutTitle.requestFocus();
            checkoutViewBinding.checkOutTitle.sendAccessibilityEvent(8);
        } else if (events instanceof CheckoutViewModel.Events.StarCheckoutButtonClicked) {
            checkoutViewBinding.checkOutConfirmationTitle.requestFocus();
            checkoutViewBinding.checkOutConfirmationTitle.sendAccessibilityEvent(8);
        }
    }

    private final void handleFocusTryAgain() {
        m0<CheckoutViewModel.States> checkoutStatesLiveData;
        CheckoutViewBinding checkoutViewBinding = this.binding;
        CheckoutViewModel viewModel = getViewModel();
        CheckoutViewModel.States states = (viewModel == null || (checkoutStatesLiveData = viewModel.getCheckoutStatesLiveData()) == null) ? null : (CheckoutViewModel.States) checkoutStatesLiveData.getValue();
        if (states instanceof CheckoutViewModel.States.Error) {
            checkoutViewBinding.checkOutErrorDescription.requestFocus();
            checkoutViewBinding.checkOutErrorDescription.sendAccessibilityEvent(8);
        } else if (states instanceof CheckoutViewModel.States.UpdateError) {
            checkoutViewBinding.checkOutErrorDescription.requestFocus();
            checkoutViewBinding.checkOutErrorDescription.sendAccessibilityEvent(8);
        } else if (states instanceof CheckoutViewModel.States.LoadedState) {
            checkoutViewBinding.checkOutTitle.requestFocus();
            checkoutViewBinding.checkOutTitle.sendAccessibilityEvent(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleStateChange(CheckoutViewModel.States state) throws NoWhenBranchMatchedException {
        if (state instanceof CheckoutViewModel.States.Loading) {
            showLoader();
            focusOnLoadingView();
            return;
        }
        if (state instanceof CheckoutViewModel.States.LoadedState) {
            showLoadState((CheckoutViewModel.States.LoadedState) state);
            handleFocus();
            return;
        }
        if (state instanceof CheckoutViewModel.States.Error) {
            showError();
            handleFocus();
            return;
        }
        if (state instanceof CheckoutViewModel.States.Hidden) {
            hideCheckoutLoader();
            setVisibility(8);
            CheckOutListener checkOutListener = this.listener;
            if (checkOutListener != null) {
                checkOutListener.onHideView();
                return;
            }
            return;
        }
        if (!(state instanceof CheckoutViewModel.States.UpdateError)) {
            throw new NoWhenBranchMatchedException();
        }
        showTryAgain();
        handleFocus();
        CheckOutListener checkOutListener2 = this.listener;
        if (checkOutListener2 != null) {
            checkOutListener2.onShowView();
        }
    }

    private final void hideCheckoutLoader() {
        this.binding.checkOutLoader.stop();
        this.binding.checkOutLoader.setVisibility(8);
    }

    private final Unit initContent(ContentElements contentElements) {
        CheckoutViewBinding checkoutViewBinding = this.binding;
        if (contentElements == null) {
            return null;
        }
        checkoutViewBinding.checkOutTitle.setText(contentElements.getTitle());
        checkoutViewBinding.checkOutTitle.setContentDescription(contentElements.getTitleAccessibility());
        checkoutViewBinding.checkOutDescription.setText(contentElements.getDescription());
        checkoutViewBinding.checkOutDescription.setContentDescription(contentElements.getDescriptionAccessibility());
        checkoutViewBinding.checkOutBtnStart.setText(contentElements.getButtonText());
        checkoutViewBinding.checkOutBtnStart.setContentDescription(contentElements.getButtonTextAccessibility());
        checkoutViewBinding.checkOutConfirmationTitle.setText(contentElements.getConfirmationTitle());
        checkoutViewBinding.checkOutConfirmationTitle.setContentDescription(contentElements.getConfirmationTitleAccessibility());
        checkoutViewBinding.checkOutConfirmationSubtitle.setText(contentElements.getConfirmationSubtitle());
        checkoutViewBinding.checkOutConfirmationSubtitle.setContentDescription(contentElements.getConfirmationSubtitleAccessibility());
        String confirmationSubtitle = contentElements.getConfirmationSubtitle();
        if (confirmationSubtitle != null && confirmationSubtitle.length() != 0) {
            checkoutViewBinding.checkOutConfirmationSubtitle.setVisibility(0);
        }
        checkoutViewBinding.checkOutConfirmationBtnYes.setText(contentElements.getConfirmButtonText());
        checkoutViewBinding.checkOutConfirmationBtnYes.setContentDescription(contentElements.getConfirmButtonTextAccessibility());
        checkoutViewBinding.checkOutConfirmationBtnNo.setText(contentElements.getCancelButtonText());
        checkoutViewBinding.checkOutConfirmationBtnNo.setContentDescription(contentElements.getCancelButtonTextAccessibility());
        AppCompatTextView appCompatTextView = checkoutViewBinding.checkOutTitleIcon;
        String successIcon = contentElements.getSuccessIcon();
        appCompatTextView.setText(successIcon != null ? ConversionUtilsKt.iconToHex(successIcon) : null);
        checkoutViewBinding.checkOutErrorDescription.setText(contentElements.getErrorMessageText());
        checkoutViewBinding.checkOutErrorDescription.setContentDescription(contentElements.getErrorMessageTextAccessibility());
        checkoutViewBinding.checkOutRetryText.setText(contentElements.getRetryButtonText());
        checkoutViewBinding.checkOutRetryText.setContentDescription(GlueTextUtilKt.asEServicesGlueTextFormatted(getContext().getString(R.string.add_button_content_description), contentElements.getRetryButtonTextAccessibility()));
        return Unit.INSTANCE;
    }

    private final void initListeners() {
        CheckoutViewBinding checkoutViewBinding = this.binding;
        checkoutViewBinding.checkOutBtnStart.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.commons.checkout.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CheckOutView.initListeners$lambda$0$0(this.a, view);
            }
        });
        checkoutViewBinding.checkOutConfirmationBtnYes.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.commons.checkout.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CheckOutView.initListeners$lambda$0$1(this.a, view);
            }
        });
        checkoutViewBinding.checkOutConfirmationBtnNo.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.commons.checkout.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CheckOutView.initListeners$lambda$0$2(this.a, view);
            }
        });
        checkoutViewBinding.checkOutRetryGroup.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.commons.checkout.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CheckOutView.initListeners$lambda$0$3(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListeners$lambda$0$0(CheckOutView checkOutView, View view) {
        CheckoutViewModel viewModel = checkOutView.getViewModel();
        if (viewModel != null) {
            viewModel.onStartCheckoutButtonClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListeners$lambda$0$1(CheckOutView checkOutView, View view) {
        CheckoutViewModel viewModel = checkOutView.getViewModel();
        if (viewModel != null) {
            viewModel.onConfirmButtonClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListeners$lambda$0$2(CheckOutView checkOutView, View view) {
        CheckoutViewModel viewModel = checkOutView.getViewModel();
        if (viewModel != null) {
            viewModel.onCancelButtonClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListeners$lambda$0$3(CheckOutView checkOutView, View view) {
        CheckoutViewModel viewModel = checkOutView.getViewModel();
        if (viewModel != null) {
            viewModel.onTryAgainButtonClicked(checkOutView.resortItem, checkOutView.balance, checkOutView.screenTitle);
        }
    }

    public static /* synthetic */ void setCheckoutInfo$default(CheckOutView checkOutView, ResortItem resortItem, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = SCREEN_TITLE_FOLIO;
        }
        checkOutView.setCheckoutInfo(resortItem, str, str2);
    }

    private final void setUpViewModel() {
        String strAsEServicesGlueText = GlueTextUtilKt.asEServicesGlueText(getContext().getString(R.string.check_out_title));
        String strAsEServicesGlueText2 = GlueTextUtilKt.asEServicesGlueText(getContext().getString(R.string.check_out_error_description));
        CheckoutViewModel viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.setTitle$resort_commons_release(strAsEServicesGlueText);
        }
        CheckoutViewModel viewModel2 = getViewModel();
        if (viewModel2 != null) {
            viewModel2.setDescription$resort_commons_release(strAsEServicesGlueText2);
        }
    }

    private final void showBasic(boolean enable) {
        CheckoutViewBinding checkoutViewBinding = this.binding;
        checkoutViewBinding.checkOutTitleIcon.setVisibility(8);
        checkoutViewBinding.checkOutTitle.setVisibility(0);
        checkoutViewBinding.checkOutDescription.setVisibility(0);
        checkoutViewBinding.checkOutBtnStart.setVisibility(0);
        checkoutViewBinding.checkOutBtnStart.setEnabled(enable);
        checkoutViewBinding.checkOutConfirmationGroup.setVisibility(8);
        hideCheckoutLoader();
        checkoutViewBinding.checkOutErrorDescription.setVisibility(8);
        checkoutViewBinding.checkOutRetryGroup.setVisibility(8);
    }

    private final void showConfirmation() {
        CheckoutViewBinding checkoutViewBinding = this.binding;
        checkoutViewBinding.checkOutTitleIcon.setVisibility(8);
        checkoutViewBinding.checkOutTitle.setVisibility(0);
        checkoutViewBinding.checkOutDescription.setVisibility(0);
        checkoutViewBinding.checkOutBtnStart.setVisibility(8);
        checkoutViewBinding.checkOutConfirmationGroup.setVisibility(0);
        hideCheckoutLoader();
        checkoutViewBinding.checkOutErrorDescription.setVisibility(8);
        checkoutViewBinding.checkOutRetryGroup.setVisibility(8);
    }

    private final void showError() {
        CheckOutListener checkOutListener = this.listener;
        if (checkOutListener != null) {
            checkOutListener.onShowView();
        }
        setVisibility(0);
        CheckoutViewBinding checkoutViewBinding = this.binding;
        checkoutViewBinding.checkOutTitleIcon.setVisibility(8);
        hideCheckoutLoader();
        checkoutViewBinding.checkOutConfirmationGroup.setVisibility(8);
        checkoutViewBinding.checkOutTitle.setText(GlueTextUtilKt.asEServicesGlueText(getContext().getString(R.string.check_out_title)));
        checkoutViewBinding.checkOutTitle.setVisibility(0);
        checkoutViewBinding.checkOutDescription.setText(GlueTextUtilKt.asEServicesGlueText(getContext().getString(R.string.check_out_description)));
        checkoutViewBinding.checkOutBtnStart.setVisibility(8);
        checkoutViewBinding.checkOutDescription.setVisibility(0);
        checkoutViewBinding.checkOutErrorDescription.setText(GlueTextUtilKt.asEServicesGlueText(getContext().getString(R.string.check_out_error_description)));
        checkoutViewBinding.checkOutErrorDescription.setVisibility(0);
        checkoutViewBinding.checkOutRetryText.setText(GlueTextUtilKt.asEServicesGlueText(getContext().getString(R.string.check_out_retry_text)));
        checkoutViewBinding.checkOutRetryText.setContentDescription(GlueTextUtilKt.asEServicesGlueText(getContext().getString(R.string.check_out_retry_content_description)));
        checkoutViewBinding.checkOutRetryGroup.setVisibility(0);
    }

    private final void showLoadState(CheckoutViewModel.States.LoadedState state) {
        String checkoutSectionStatus;
        CheckOutListener checkOutListener = this.listener;
        if (checkOutListener != null) {
            checkOutListener.onShowView();
        }
        setVisibility(0);
        String lowerCase = null;
        lowerCase = null;
        if (state.getUpdatedCheckout()) {
            CheckoutDetails checkoutDetails = state.getCheckoutDetails();
            showPostCheckOut(checkoutDetails != null ? checkoutDetails.getContentElements() : null);
            return;
        }
        CheckoutDetails checkoutDetails2 = state.getCheckoutDetails();
        initContent(checkoutDetails2 != null ? checkoutDetails2.getContentElements() : null);
        CheckoutDetails checkoutDetails3 = state.getCheckoutDetails();
        if (checkoutDetails3 != null && (checkoutSectionStatus = checkoutDetails3.getCheckoutSectionStatus()) != null) {
            lowerCase = checkoutSectionStatus.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (lowerCase != null) {
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != -1537369595) {
                if (iHashCode != -1422950650) {
                    if (iHashCode == 270940796 && lowerCase.equals(CheckoutDetails.DISABLED)) {
                        showBasic(false);
                        return;
                    }
                } else if (lowerCase.equals(CheckoutDetails.ACTIVE)) {
                    showBasic(state.getIsAdult());
                    return;
                }
            } else if (lowerCase.equals(CheckoutDetails.POST_CHECKOUT)) {
                showPostCheckOut(state.getCheckoutDetails().getContentElements());
                return;
            }
        }
        showError();
    }

    private final void showLoader() {
        CheckoutViewBinding checkoutViewBinding = this.binding;
        checkoutViewBinding.checkOutTitleIcon.setVisibility(8);
        checkoutViewBinding.checkOutTitle.setVisibility(8);
        checkoutViewBinding.checkOutDescription.setVisibility(8);
        checkoutViewBinding.checkOutBtnStart.setVisibility(8);
        checkoutViewBinding.checkOutConfirmationGroup.setVisibility(8);
        checkoutViewBinding.checkOutErrorDescription.setVisibility(8);
        checkoutViewBinding.checkOutRetryGroup.setVisibility(8);
        checkoutViewBinding.checkOutLoader.i(new g((String) null, new i(GlueTextUtilKt.asEServicesGlueText(getContext().getString(R.string.checkout_loading_message)), (String) null, (Integer) null, 6, (DefaultConstructorMarker) null), h.SMALL, f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, 97, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a(this.checkoutLoaderReportTag, CheckOutView.class.getName(), t.c.ESERVICES, t.b.FULL, MapsKt.emptyMap()));
        checkoutViewBinding.checkOutLoader.u();
        checkoutViewBinding.checkOutLoader.setVisibility(0);
    }

    private final void showPostCheckOut(ContentElements contentElements) {
        CheckoutViewBinding checkoutViewBinding = this.binding;
        if (contentElements != null) {
            checkoutViewBinding.checkOutTitle.setText(contentElements.getSuccessTitle());
            checkoutViewBinding.checkOutTitle.setContentDescription(contentElements.getSuccessTitleAccessibility());
            checkoutViewBinding.checkOutDescription.setText(ConversionUtilsKt.stringToHtml(contentElements.getSuccessMessage()));
            checkoutViewBinding.checkOutDescription.setContentDescription(contentElements.getSuccessMessageAccessibility());
            AppCompatTextView appCompatTextView = checkoutViewBinding.checkOutTitleIcon;
            String successIcon = contentElements.getSuccessIcon();
            appCompatTextView.setText(successIcon != null ? ConversionUtilsKt.iconToHex(successIcon) : null);
        }
        checkoutViewBinding.checkOutTitleIcon.setVisibility(0);
        checkoutViewBinding.checkOutTitle.setVisibility(0);
        checkoutViewBinding.checkOutDescription.setVisibility(0);
        hideCheckoutLoader();
        checkoutViewBinding.checkOutBtnStart.setVisibility(8);
        checkoutViewBinding.checkOutConfirmationGroup.setVisibility(8);
        checkoutViewBinding.checkOutErrorDescription.setVisibility(8);
        checkoutViewBinding.checkOutRetryGroup.setVisibility(8);
    }

    private final void showTryAgain() {
        CheckoutViewBinding checkoutViewBinding = this.binding;
        checkoutViewBinding.checkOutTitleIcon.setVisibility(8);
        hideCheckoutLoader();
        checkoutViewBinding.checkOutConfirmationGroup.setVisibility(8);
        checkoutViewBinding.checkOutBtnStart.setVisibility(8);
        checkoutViewBinding.checkOutTitle.setVisibility(0);
        checkoutViewBinding.checkOutDescription.setVisibility(0);
        checkoutViewBinding.checkOutErrorDescription.setVisibility(0);
        checkoutViewBinding.checkOutRetryGroup.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CheckoutViewModel viewModel_delegate$lambda$0(CheckOutView checkOutView) {
        x1 x1VarA = z1.a(checkOutView);
        if (x1VarA != null) {
            return (CheckoutViewModel) new u1(x1VarA, checkOutView.getViewModelFactory$resort_commons_release()).c(Reflection.getOrCreateKotlinClass(CheckoutViewModel.class));
        }
        return null;
    }

    @NotNull
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final u1.c getViewModelFactory$resort_commons_release() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        m0<CheckoutViewModel.Events> checkoutEventsLiveData;
        zm0.i iVarA;
        zm0.i iVarU;
        m0<CheckoutViewModel.States> checkoutStatesLiveData;
        zm0.i iVarA2;
        zm0.i iVarU2;
        super.onAttachedToWindow();
        if (getViewModel() == null) {
            setVisibility(8);
            CheckOutListener checkOutListener = this.listener;
            if (checkOutListener != null) {
                checkOutListener.onHideView();
                return;
            }
            return;
        }
        this.scope = q0.a(b3.b((f2) null, 1, (Object) null).plus(g1.c()));
        CheckoutViewModel viewModel = getViewModel();
        if (viewModel != null && (checkoutStatesLiveData = viewModel.getCheckoutStatesLiveData()) != null && (iVarA2 = q.a(checkoutStatesLiveData)) != null && (iVarU2 = k.U(iVarA2, new AnonymousClass1(null))) != null) {
            p0 p0Var = this.scope;
            Intrinsics.checkNotNull(p0Var);
            k.P(iVarU2, p0Var);
        }
        CheckoutViewModel viewModel2 = getViewModel();
        if (viewModel2 != null && (checkoutEventsLiveData = viewModel2.getCheckoutEventsLiveData()) != null && (iVarA = q.a(checkoutEventsLiveData)) != null && (iVarU = k.U(iVarA, new AnonymousClass2(null))) != null) {
            p0 p0Var2 = this.scope;
            Intrinsics.checkNotNull(p0Var2);
            k.P(iVarU, p0Var2);
        }
        setUpViewModel();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.binding.checkOutLoader.stop();
        CheckoutViewModel viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.onCleanEvents();
        }
        p0 p0Var = this.scope;
        if (p0Var != null) {
            q0.f(p0Var, (CancellationException) null, 1, (Object) null);
        }
        this.scope = null;
    }

    public final void onPause() {
        CheckoutViewModel viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.onPause();
        }
    }

    public final void setCheckoutInfo(@Nullable ResortItem resortItem, @Nullable String balance, @NotNull String screenTitle) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        this.resortItem = resortItem;
        this.balance = balance;
        this.screenTitle = screenTitle;
        this.checkoutLoaderReportTag = "LoadCheckout";
        CheckoutViewModel viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.loadData(resortItem, screenTitle, balance);
        }
    }

    public final void setListener(@NotNull CheckOutListener checkOutListener) {
        Intrinsics.checkNotNullParameter(checkOutListener, "checkOutListener");
        this.listener = checkOutListener;
    }

    public final void setViewModelFactory$resort_commons_release(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CheckOutView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CheckOutView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.checkoutLoaderReportTag = "LoadCheckout";
        this.viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.eservices_ui.commons.checkout.e
            public final Object invoke() {
                return CheckOutView.viewModel_delegate$lambda$0(this.a);
            }
        });
        CheckoutViewBinding checkoutViewBindingInflate = CheckoutViewBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(checkoutViewBindingInflate, "inflate(...)");
        this.binding = checkoutViewBindingInflate;
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.commons.component.ResortCommonsComponentProvider");
        ((ResortCommonsComponentProvider) applicationContext).getResortCommonsComponent().inject(this);
        setOrientation(1);
        setVisibility(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.CheckOutView, 0, 0);
        try {
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.CheckOutView_screenTitle);
            this.screenTitle = string == null ? SCREEN_TITLE_FOLIO : string;
            typedArrayObtainStyledAttributes.recycle();
            initListeners();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public /* synthetic */ CheckOutView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
