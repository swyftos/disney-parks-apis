package com.go.disney.disneycruise.onboard.feature.paymentmethod.view;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.DclActivity;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.onboard.feature.R;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.di.DclPaymentMethodComponent;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.di.DclPaymentMethodComponentProvider;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodActivityViewModel;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: compiled from: PaymentMethodActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0001.B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0010H\u0002J\u0006\u0010\u0014\u001a\u00020\u0010J\b\u0010\u0015\u001a\u00020\u0010H\u0002J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J,\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\u001eH\u0016J \u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u001e2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(H\u0016J\u001a\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\b\u0010,\u001a\u00020\u0010H\u0016J\b\u0010-\u001a\u00020\u0010H\u0016R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodActivity;", "Lcom/go/disney/disneycruise/app/DclActivity;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$OnPaymentReadyListener;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "viewModel", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentMethodActivityViewModel;", "paymentMethodModifyFragment", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodModifyFragment;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initHeaderView", "setTitle", "switchRoute", "setPageTitle", "title", "", "onAppliedAmountChange", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "onCanModifyAmount", "canModify", "", "onCardsProcessed", "processed", "cards", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "error", "", "canRetry", "onReadyToProcess", "ready", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "onSessionLoaded", "loaded", "sessionNeedsExtending", "onCameraRequest", "Companion", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaymentMethodActivity extends DclActivity implements PaymentFragment.OnPaymentReadyListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String PATH = "path";
    private PaymentMethodModifyFragment paymentMethodModifyFragment;
    private PaymentMethodActivityViewModel viewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @JvmStatic
    public static final NavigationEntry<?> getNavigationEntry(Context context, Uri uri) {
        return INSTANCE.getNavigationEntry(context, uri);
    }

    @Override // com.disney.wdpro.commons.navigation.NavigationExecutor
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.OnPaymentReadyListener
    public void canUseNavLink(boolean z, CardTypeEnum cardTypeEnum) {
        PaymentFragment.OnPaymentReadyListener.DefaultImpls.canUseNavLink(this, z, cardTypeEnum);
    }

    public void displayErrorMessage(String str) {
        PaymentFragment.OnPaymentReadyListener.DefaultImpls.displayErrorMessage(this, str);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.OnPaymentReadyListener
    public void isViewCompact(boolean z) {
        PaymentFragment.OnPaymentReadyListener.DefaultImpls.isViewCompact(this, z);
    }

    @Override // com.disney.wdpro.paymentsui.utils.DpayListener
    public void onError(String str, String str2, Throwable th) {
        PaymentFragment.OnPaymentReadyListener.DefaultImpls.onError(this, str, str2, th);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.OnPaymentReadyListener
    public void onLoading(boolean z) {
        PaymentFragment.OnPaymentReadyListener.DefaultImpls.onLoading(this, z);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.OnPaymentReadyListener
    public void onOneClickPaymentEvent(DisplayCard displayCard) {
        PaymentFragment.OnPaymentReadyListener.DefaultImpls.onOneClickPaymentEvent(this, displayCard);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.OnPaymentReadyListener
    public void onTimerStarted(double d) {
        PaymentFragment.OnPaymentReadyListener.DefaultImpls.onTimerStarted(this, d);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.OnPaymentReadyListener
    public void onUserEvent(PaymentsAnalyticsEvent paymentsAnalyticsEvent) {
        PaymentFragment.OnPaymentReadyListener.DefaultImpls.onUserEvent(this, paymentsAnalyticsEvent);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.OnPaymentReadyListener
    public void trackAction(PaymentsAnalyticsEvent paymentsAnalyticsEvent, Map<String, String> map) {
        PaymentFragment.OnPaymentReadyListener.DefaultImpls.trackAction(this, paymentsAnalyticsEvent, map);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.OnPaymentReadyListener
    public void updatePaymentHeader(String str) {
        PaymentFragment.OnPaymentReadyListener.DefaultImpls.updatePaymentHeader(this, str);
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }

    @Override // com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        DclPaymentMethodComponent dclPaymentMethodComponentProvideDclPaymentMethodComponent;
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        DclPaymentMethodComponentProvider dclPaymentMethodComponentProvider = application instanceof DclPaymentMethodComponentProvider ? (DclPaymentMethodComponentProvider) application : null;
        if (dclPaymentMethodComponentProvider != null && (dclPaymentMethodComponentProvideDclPaymentMethodComponent = dclPaymentMethodComponentProvider.provideDclPaymentMethodComponent()) != null) {
            dclPaymentMethodComponentProvideDclPaymentMethodComponent.inject(this);
        }
        this.viewModel = (PaymentMethodActivityViewModel) new ViewModelProvider(this).get(PaymentMethodActivityViewModel.class);
        initHeaderView();
        switchRoute();
        setTitle();
    }

    private final void initHeaderView() {
        showHeader(0);
        getHeaderView().setUpNavigationButtonAsCloseButton(getIntent().getBooleanExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, true));
        getHeaderView().setUpNavigationButtonEnabled(true);
        getHeaderView().setOnUpNavigationButtonClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onBackPressed();
            }
        });
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodActivity$setTitle$1, reason: invalid class name */
    /* JADX INFO: compiled from: PaymentMethodActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodActivity$setTitle$1", f = "PaymentMethodActivity.kt", i = {}, l = {EACTags.DISPLAY_IMAGE}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentMethodActivity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodActivity$setTitle$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PaymentMethodActivity.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "title", "Lkotlin/Pair;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodActivity$setTitle$1$1", f = "PaymentMethodActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nPaymentMethodActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentMethodActivity.kt\ncom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodActivity$setTitle$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,183:1\n1#2:184\n*E\n"})
        static final class C01621 extends SuspendLambda implements Function2<Pair<? extends String, ? extends String>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PaymentMethodActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01621(PaymentMethodActivity paymentMethodActivity, Continuation<? super C01621> continuation) {
                super(2, continuation);
                this.this$0 = paymentMethodActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01621 c01621 = new C01621(this.this$0, continuation);
                c01621.L$0 = obj;
                return c01621;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Pair<? extends String, ? extends String> pair, Continuation<? super Unit> continuation) {
                return invoke2((Pair<String, String>) pair, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(Pair<String, String> pair, Continuation<? super Unit> continuation) {
                return ((C01621) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String str;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Pair pair = (Pair) this.L$0;
                if (pair != null && (str = (String) pair.getFirst()) != null) {
                    this.this$0.updateTitle(str);
                }
                PaymentMethodActivity paymentMethodActivity = this.this$0;
                Resources resources = paymentMethodActivity.getResources();
                int i = R$string.accessibility_label_comma_separate_heading;
                String str2 = pair != null ? (String) pair.getSecond() : null;
                if (str2 == null) {
                    str2 = "";
                }
                paymentMethodActivity.setTitleAccessibility(resources.getString(i, str2));
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PaymentMethodActivityViewModel paymentMethodActivityViewModel = PaymentMethodActivity.this.viewModel;
                if (paymentMethodActivityViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentMethodActivityViewModel = null;
                }
                Flow<Pair<String, String>> pageTitle = paymentMethodActivityViewModel.getPageTitle();
                C01621 c01621 = new C01621(PaymentMethodActivity.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(pageTitle, c01621, this) == coroutine_suspended) {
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
    }

    public final void setTitle() {
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenCreated(new AnonymousClass1(null));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void switchRoute() {
        Intent intent = getIntent();
        Fragment fragment = null;
        String stringExtra = intent != null ? intent.getStringExtra(PATH) : null;
        if (stringExtra != null) {
            switch (stringExtra.hashCode()) {
                case -1490475034:
                    if (stringExtra.equals("more/my_account/payment-method/modify")) {
                        String string = getString(R.string.modify_payment);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        setPageTitle(string);
                        PaymentMethodModifyFragment paymentMethodModifyFragmentNewInstance = PaymentMethodModifyFragment.INSTANCE.newInstance();
                        this.paymentMethodModifyFragment = paymentMethodModifyFragmentNewInstance;
                        if (paymentMethodModifyFragmentNewInstance == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("paymentMethodModifyFragment");
                        } else {
                            fragment = paymentMethodModifyFragmentNewInstance;
                        }
                        addFragment(fragment);
                        return;
                    }
                    break;
                case -975743880:
                    if (stringExtra.equals("more/my_account/payment-method/pay-for")) {
                        String string2 = getString(R.string.pay_for);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        setPageTitle(string2);
                        addFragment(PaymentRichTextScreenFragment.INSTANCE.newInstance("more/my_account/payment-method/pay-for"));
                        return;
                    }
                    break;
                case -528872598:
                    if (stringExtra.equals("more/my_account/payment-method/faq")) {
                        String string3 = getString(R.string.frequently_asked_questions);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        setPageTitle(string3);
                        addFragment(PaymentMethodFAQFragment.INSTANCE.newInstance());
                        return;
                    }
                    break;
                case -397672174:
                    if (stringExtra.equals("more/my_account/payment-method/charging-privileges")) {
                        String string4 = getString(R.string.charging_privileges);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        setPageTitle(string4);
                        addFragment(PaymentRichTextScreenFragment.INSTANCE.newInstance("more/my_account/payment-method/charging-privileges"));
                        return;
                    }
                    break;
            }
        }
        String string5 = getString(R.string.payment_method);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        setPageTitle(string5);
        addFragment(PaymentMethodFragment.INSTANCE.newInstance());
    }

    private final void setPageTitle(String title) {
        PaymentMethodActivityViewModel paymentMethodActivityViewModel = this.viewModel;
        if (paymentMethodActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentMethodActivityViewModel = null;
        }
        paymentMethodActivityViewModel.setPageTitle(new Pair<>(title, title));
    }

    /* JADX INFO: compiled from: PaymentMethodActivity.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodActivity$Companion;", "", "<init>", "()V", "PATH", "", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "isStack", "", "presentation", "getPresentation", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final NavigationEntry<?> getNavigationEntry(Context context, Uri uri) {
            NavigationEntry.CustomAnimations customAnimations;
            String str;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            String presentation = getPresentation(uri);
            boolean zIsStack = isStack(presentation);
            if (zIsStack) {
                customAnimations = new NavigationEntry.CustomAnimations(R$anim.pull_up_from_bottom, R$anim.do_nothing);
            } else {
                customAnimations = new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left, R$anim.slide_in_from_left, R$anim.slide_out_to_right);
            }
            Intent intent = new Intent(context, (Class<?>) PaymentMethodActivity.class);
            String host = uri.getHost();
            if (host != null) {
                str = host + uri.getPath();
            } else {
                str = null;
            }
            intent.putExtra(PaymentMethodActivity.PATH, str);
            intent.putExtra("presentation", presentation);
            intent.putExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, zIsStack);
            NavigationEntry<Intent> navigationEntryBuild2 = new IntentNavigationEntry.Builder(intent).withAnimations(customAnimations).build2();
            Intrinsics.checkNotNullExpressionValue(navigationEntryBuild2, "build(...)");
            return navigationEntryBuild2;
        }

        private final boolean isStack(String presentation) {
            return Intrinsics.areEqual(presentation, "stack");
        }

        private final String getPresentation(Uri uri) {
            String queryParameter = uri.getQueryParameter("presentation");
            return queryParameter == null ? "stack" : queryParameter;
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.OnPaymentReadyListener
    public void onAppliedAmountChange(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        PaymentMethodModifyFragment paymentMethodModifyFragment = this.paymentMethodModifyFragment;
        if (paymentMethodModifyFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentMethodModifyFragment");
            paymentMethodModifyFragment = null;
        }
        paymentMethodModifyFragment.onAppliedAmountChange(card);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.OnPaymentReadyListener
    public void onCanModifyAmount(boolean canModify) {
        PaymentMethodModifyFragment paymentMethodModifyFragment = this.paymentMethodModifyFragment;
        if (paymentMethodModifyFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentMethodModifyFragment");
            paymentMethodModifyFragment = null;
        }
        paymentMethodModifyFragment.onCanModifyAmount(canModify);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.OnPaymentReadyListener
    public void onCardsProcessed(boolean processed, ProcessedCards cards, Throwable error, boolean canRetry) {
        PaymentMethodModifyFragment paymentMethodModifyFragment = this.paymentMethodModifyFragment;
        if (paymentMethodModifyFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentMethodModifyFragment");
            paymentMethodModifyFragment = null;
        }
        paymentMethodModifyFragment.onCardsProcessed(processed, cards, error, canRetry);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.OnPaymentReadyListener
    public void onReadyToProcess(boolean ready, List<BasicCardDetails> cards) {
        PaymentMethodModifyFragment paymentMethodModifyFragment = this.paymentMethodModifyFragment;
        if (paymentMethodModifyFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentMethodModifyFragment");
            paymentMethodModifyFragment = null;
        }
        paymentMethodModifyFragment.onReadyToProcess(ready, cards);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.OnPaymentReadyListener
    public void onSessionLoaded(boolean loaded, Throwable error) {
        PaymentMethodModifyFragment paymentMethodModifyFragment = this.paymentMethodModifyFragment;
        if (paymentMethodModifyFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentMethodModifyFragment");
            paymentMethodModifyFragment = null;
        }
        paymentMethodModifyFragment.onSessionLoaded(loaded, error);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.OnPaymentReadyListener
    public void sessionNeedsExtending() {
        PaymentMethodModifyFragment paymentMethodModifyFragment = this.paymentMethodModifyFragment;
        if (paymentMethodModifyFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentMethodModifyFragment");
            paymentMethodModifyFragment = null;
        }
        paymentMethodModifyFragment.sessionNeedsExtending();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.OnPaymentReadyListener
    public void onCameraRequest() {
        PaymentMethodModifyFragment paymentMethodModifyFragment = this.paymentMethodModifyFragment;
        if (paymentMethodModifyFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentMethodModifyFragment");
            paymentMethodModifyFragment = null;
        }
        paymentMethodModifyFragment.onCameraRequest();
    }
}
