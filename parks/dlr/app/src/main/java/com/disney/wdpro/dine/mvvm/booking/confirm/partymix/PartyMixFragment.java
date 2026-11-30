package com.disney.wdpro.dine.mvvm.booking.confirm.partymix;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.dine.mvvm.common.actions.ScreenAction;
import com.disney.wdpro.dine.mvvm.common.actions.ScreenActionHandler;
import com.disney.wdpro.dine.mvvm.common.view.KDineBaseFragment;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.FragmentPartyMixBinding;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.ext.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.widget.Loader;
import com.disney.wdpro.support.widget.StepperNumberPicker;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 X2\u00020\u0001:\u0001XB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u0019\u0010\u0012\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J!\u0010\u0018\u001a\u00020\u00172\b\b\u0001\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010\u0003J\u0019\u0010)\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J-\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010,\u001a\u00020+2\b\u0010.\u001a\u0004\u0018\u00010-2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b0\u00101J\u0019\u00102\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b2\u0010*J\u000f\u00103\u001a\u00020\u0004H\u0016¢\u0006\u0004\b3\u0010\u0003J\u000f\u00104\u001a\u00020\u0004H\u0016¢\u0006\u0004\b4\u0010\u0003R\u0018\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R(\u0010A\u001a\b\u0012\u0004\u0012\u00020@0?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0016\u0010G\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010I\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010HR\u0016\u0010J\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010HR\u001b\u0010O\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010S\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010W\u001a\u0002058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bU\u0010V¨\u0006Y"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixFragment;", "Lcom/disney/wdpro/dine/mvvm/common/view/KDineBaseFragment;", "<init>", "()V", "", "init", "setupPartySizeView", "setupAdultsPartySizeView", "setupChildrenPartySizeView", "setupInfantsPartySizeView", "Landroid/os/CountDownTimer;", "timer", "infantsStartCountdownTimer", "(Landroid/os/CountDownTimer;)V", "infantsStopCountdownTimer", "childrenStartCountdownTimer", "childrenStopCountdownTimer", "adultsStartCountdownTimer", "adultsStopCountdownTimer", "setupButtons", "", "textToAnnounce", "person", "Landroid/view/View$AccessibilityDelegate;", "getAccessibilityDelegateToAnnounceText", "(II)Landroid/view/View$AccessibilityDelegate;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixState;", "state", "onStateChanged", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixState;)V", "", "enabled", "onNextActionEnabledChanged", "(Ljava/lang/Boolean;)V", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;", "onScreenAction", "(Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;)V", "showLoader", "hideLoader", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "onPause", "onDestroyView", "Lcom/disney/wdpro/dine/ui/databinding/FragmentPartyMixBinding;", "_binding", "Lcom/disney/wdpro/dine/ui/databinding/FragmentPartyMixBinding;", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "headerActions", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "getHeaderActions", "()Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "setHeaderActions", "(Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixViewModel;", "partyMixViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getPartyMixViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setPartyMixViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "partySizeAdultCountDownTimer", "Landroid/os/CountDownTimer;", "partySizeInfantCountDownTimer", "partySizeChildrenCountDownTimer", "partyMixFragmentViewModel$delegate", "Lkotlin/Lazy;", "getPartyMixFragmentViewModel", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixViewModel;", "partyMixFragmentViewModel", "savedState", "Landroid/os/Bundle;", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenActionHandler;", "screenActionHandler", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenActionHandler;", "getBinding", "()Lcom/disney/wdpro/dine/ui/databinding/FragmentPartyMixBinding;", "binding", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPartyMixFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartyMixFragment.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,433:1\n41#2,2:434\n29#2:436\n43#2:437\n41#2,2:438\n29#2:440\n43#2:441\n41#2,2:442\n29#2:444\n43#2:445\n13#2,3:446\n16#2:450\n13#3:449\n*S KotlinDebug\n*F\n+ 1 PartyMixFragment.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixFragment\n*L\n70#1:434,2\n70#1:436\n70#1:437\n71#1:438,2\n71#1:440\n71#1:441\n72#1:442,2\n72#1:444\n72#1:445\n51#1:446,3\n51#1:450\n51#1:449\n*E\n"})
public final class PartyMixFragment extends KDineBaseFragment {
    private static final int ADULT = 1;

    @NotNull
    private static final String ARG_IS_FROM_SEATING_AREA = "ArgIsFromSeatingArea";
    private static final int CHILDREN = 3;
    private static final long COUNTDOWN_INTERVAL = 10;
    private static final long COUNTDOWN_TIME = 100;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int INFANT = 2;

    @Nullable
    private FragmentPartyMixBinding _binding;

    @Inject
    public HeaderActions headerActions;

    /* JADX INFO: renamed from: partyMixFragmentViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy partyMixFragmentViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.partymix.b
        public final Object invoke() {
            return PartyMixFragment.partyMixFragmentViewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<PartyMixViewModel> partyMixViewModelFactory;
    private CountDownTimer partySizeAdultCountDownTimer;
    private CountDownTimer partySizeChildrenCountDownTimer;
    private CountDownTimer partySizeInfantCountDownTimer;

    @Nullable
    private Bundle savedState;
    private ScreenActionHandler screenActionHandler;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u000eH\u0007J$\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixFragment$Companion;", "", "<init>", "()V", "COUNTDOWN_TIME", "", "COUNTDOWN_INTERVAL", "ADULT", "", "INFANT", DineConstants.KEY_TYPE_PERSON_CHILDREN, "ARG_IS_FROM_SEATING_AREA", "", "newInstance", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixFragment;", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "withAnimation", "", "noPush", "isFromSeatingArea", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPartyMixFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartyMixFragment.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,433:1\n1#2:434\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ FragmentNavigationEntry createNavigationEntry$default(Companion companion, boolean z, boolean z2, boolean z3, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                z2 = true;
            }
            if ((i & 4) != 0) {
                z3 = false;
            }
            return companion.createNavigationEntry(z, z2, z3);
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(boolean withAnimation, boolean noPush, boolean isFromSeatingArea) {
            Bundle bundle = new Bundle();
            bundle.putBoolean(PartyMixFragment.ARG_IS_FROM_SEATING_AREA, isFromSeatingArea);
            PartyMixFragment partyMixFragment = new PartyMixFragment();
            partyMixFragment.setArguments(bundle);
            FragmentNavigationEntry.b bVar = new FragmentNavigationEntry.b(partyMixFragment);
            if (noPush) {
                bVar.m();
            }
            if (withAnimation) {
                bVar.withAnimations(new com.disney.wdpro.support.anim.e());
            }
            FragmentNavigationEntry fragmentNavigationEntryK = bVar.k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        @JvmStatic
        @NotNull
        public final PartyMixFragment newInstance() {
            PartyMixFragment partyMixFragment = new PartyMixFragment();
            partyMixFragment.setArguments(new Bundle());
            return partyMixFragment;
        }

        private Companion() {
        }
    }

    private final void adultsStartCountdownTimer(CountDownTimer timer) {
        if (timer != null) {
            adultsStopCountdownTimer(timer);
            timer.start();
        }
    }

    private final void adultsStopCountdownTimer(CountDownTimer timer) {
        if (timer != null) {
            timer.cancel();
        }
    }

    private final void childrenStartCountdownTimer(CountDownTimer timer) {
        if (timer != null) {
            childrenStopCountdownTimer(timer);
            timer.start();
        }
    }

    private final void childrenStopCountdownTimer(CountDownTimer timer) {
        if (timer != null) {
            timer.cancel();
        }
    }

    private final View.AccessibilityDelegate getAccessibilityDelegateToAnnounceText(final int textToAnnounce, final int person) {
        return new View.AccessibilityDelegate() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.partymix.PartyMixFragment.getAccessibilityDelegateToAnnounceText.1
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                int i = person;
                if (i == 1) {
                    PartyMixFragment partyMixFragment = this;
                    info.setContentDescription(partyMixFragment.getString(textToAnnounce, new Object[]{partyMixFragment.getString(R.string.dine_adult_party_size), Integer.valueOf(this.getBinding().snpDinePartyMixAdultsPartySize.getValue())}));
                } else if (i == 2) {
                    PartyMixFragment partyMixFragment2 = this;
                    info.setContentDescription(partyMixFragment2.getString(textToAnnounce, new Object[]{partyMixFragment2.getString(R.string.dine_infant_party_size), Integer.valueOf(this.getBinding().snpDinePartyMixInfantsPartySize.getValue())}));
                } else {
                    if (i != 3) {
                        return;
                    }
                    PartyMixFragment partyMixFragment3 = this;
                    info.setContentDescription(partyMixFragment3.getString(textToAnnounce, new Object[]{partyMixFragment3.getString(R.string.dine_children_party_size), Integer.valueOf(this.getBinding().snpDinePartyMixChildrenPartySize.getValue())}));
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentPartyMixBinding getBinding() {
        FragmentPartyMixBinding fragmentPartyMixBinding = this._binding;
        Intrinsics.checkNotNull(fragmentPartyMixBinding);
        return fragmentPartyMixBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PartyMixViewModel getPartyMixFragmentViewModel() {
        return (PartyMixViewModel) this.partyMixFragmentViewModel.getValue();
    }

    private final void hideLoader() {
        Loader loader = getBinding().dinePartyMixProgressLoader;
        Intrinsics.checkNotNullExpressionValue(loader, "dinePartyMixProgressLoader");
        ViewExtensionsKt.setAsGone(loader);
    }

    private final void infantsStartCountdownTimer(CountDownTimer timer) {
        if (timer != null) {
            infantsStopCountdownTimer(timer);
            timer.start();
        }
    }

    private final void infantsStopCountdownTimer(CountDownTimer timer) {
        if (timer != null) {
            timer.cancel();
        }
    }

    private final void init() {
        getHeaderActions().updateTitle(getString(R.string.dine_party_mix_title));
        getBinding().dinePartyMixSubheadingTv.setText(getString(R.string.dine_party_mix_sub_heading));
        setupPartySizeView();
        setupButtons();
    }

    @JvmStatic
    @NotNull
    public static final PartyMixFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onNextActionEnabledChanged(Boolean enabled) {
        getBinding().dinePartyMixNextBtn.setEnabled(enabled != null ? enabled.booleanValue() : false);
        if (enabled != null) {
            boolean zBooleanValue = enabled.booleanValue();
            getBinding().snpDinePartyMixInfantsPartySize.setPlusButtonEnabled(!zBooleanValue);
            getBinding().snpDinePartyMixAdultsPartySize.setPlusButtonEnabled(!zBooleanValue);
            getBinding().snpDinePartyMixChildrenPartySize.setPlusButtonEnabled(!zBooleanValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onScreenAction(ScreenAction state) {
        if (state != null) {
            ScreenActionHandler screenActionHandler = this.screenActionHandler;
            if (screenActionHandler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenActionHandler");
                screenActionHandler = null;
            }
            screenActionHandler.post(state);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onStateChanged(PartyMixState state) {
        if (state instanceof PartyMixState.InitialLoading) {
            showLoader();
            return;
        }
        if (state instanceof PartyMixState.ProfileLoaded) {
            hideLoader();
            return;
        }
        if (state instanceof PartyMixState.ProfileLoadError) {
            hideLoader();
            return;
        }
        if (state instanceof PartyMixState.SubmitParticipantsLoading) {
            showLoader();
        } else if (state instanceof PartyMixState.RetrySubmitParticipantsLoading) {
            showLoader();
        } else if (state instanceof PartyMixState.SubmitParticipantsFail) {
            hideLoader();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PartyMixViewModel partyMixFragmentViewModel_delegate$lambda$0(PartyMixFragment partyMixFragment) {
        return (PartyMixViewModel) v1.d(partyMixFragment, partyMixFragment.getPartyMixViewModelFactory()).a(PartyMixViewModel.class);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.disney.wdpro.dine.view.DineSearchStepperNumberPicker, com.disney.wdpro.dine.view.DineStepperNumberPicker, com.disney.wdpro.support.widget.StepperNumberPicker] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void setupAdultsPartySizeView() {
        ?? r0 = getBinding().snpDinePartyMixAdultsPartySize;
        if (r0 != 0) {
            androidx.core.widget.i.n(r0.getDisplayText(), R.style.TWDCFont_Roman_B1_Black);
            r0.setDisplayText(getString(R.string.dine_adult_party_size));
            r0.setMaxValueSupported(20);
            r0.setMinValueSupported(1);
            r0.setValue(1);
            r0.getDisplayText().setTextAlignment(2);
            r0.setDefaultValue(1);
            getPartyMixFragmentViewModel().setAdultPartySize(1);
            r0.setMinusButtonClickListener(new StepperNumberPicker.b() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.partymix.e
                public final void onMinusButtonClicked() {
                    PartyMixFragment.setupAdultsPartySizeView$lambda$0$0(this.a);
                }
            });
            r0.setPlusButtonClickListener(new StepperNumberPicker.c() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.partymix.f
                public final void onPlusButtonClicked() {
                    PartyMixFragment.setupAdultsPartySizeView$lambda$0$1(this.a);
                }
            });
            View viewFindViewById = r0.findViewById(R.id.plus_button);
            if (viewFindViewById != null) {
                viewFindViewById.setAccessibilityDelegate(getAccessibilityDelegateToAnnounceText(R.string.dine_accessibility_party_mix_size_plus_button, 1));
            }
            View viewFindViewById2 = r0.findViewById(R.id.minus_button);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setAccessibilityDelegate(getAccessibilityDelegateToAnnounceText(R.string.dine_accessibility_party_mix_size_minus_button, 1));
            }
        }
        this.partySizeAdultCountDownTimer = new CountDownTimer() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.partymix.PartyMixFragment.setupAdultsPartySizeView.2
            {
                super(PartyMixFragment.COUNTDOWN_TIME, PartyMixFragment.COUNTDOWN_INTERVAL);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                if (PartyMixFragment.this.getView() == null || PartyMixFragment.this.getBinding().snpDinePartyMixAdultsPartySize == null) {
                    return;
                }
                PartyMixFragment.this.getPartyMixFragmentViewModel().onAdultPartySizeChanged(PartyMixFragment.this.getBinding().snpDinePartyMixAdultsPartySize.getValue());
            }

            @Override // android.os.CountDownTimer
            public void onTick(long tick) {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupAdultsPartySizeView$lambda$0$0(PartyMixFragment partyMixFragment) {
        CountDownTimer countDownTimer = partyMixFragment.partySizeAdultCountDownTimer;
        if (countDownTimer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partySizeAdultCountDownTimer");
            countDownTimer = null;
        }
        partyMixFragment.adultsStartCountdownTimer(countDownTimer);
        StepperNumberPicker stepperNumberPicker = partyMixFragment.getBinding().snpDinePartyMixAdultsPartySize;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = partyMixFragment.getString(R.string.dine_accessibility_party_mix_size_minus_button);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CharSequence charSequence = String.format(string, Arrays.copyOf(new Object[]{partyMixFragment.getString(R.string.dine_adult_party_size), Integer.valueOf(partyMixFragment.getBinding().snpDinePartyMixAdultsPartySize.getValue())}, 2));
        Intrinsics.checkNotNullExpressionValue(charSequence, "format(...)");
        stepperNumberPicker.announceForAccessibility(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupAdultsPartySizeView$lambda$0$1(PartyMixFragment partyMixFragment) {
        CountDownTimer countDownTimer = partyMixFragment.partySizeAdultCountDownTimer;
        if (countDownTimer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partySizeAdultCountDownTimer");
            countDownTimer = null;
        }
        partyMixFragment.adultsStartCountdownTimer(countDownTimer);
        StepperNumberPicker stepperNumberPicker = partyMixFragment.getBinding().snpDinePartyMixAdultsPartySize;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = partyMixFragment.getString(R.string.dine_accessibility_party_mix_size_plus_button);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CharSequence charSequence = String.format(string, Arrays.copyOf(new Object[]{partyMixFragment.getString(R.string.dine_adult_party_size), Integer.valueOf(partyMixFragment.getBinding().snpDinePartyMixAdultsPartySize.getValue())}, 2));
        Intrinsics.checkNotNullExpressionValue(charSequence, "format(...)");
        stepperNumberPicker.announceForAccessibility(charSequence);
    }

    private final void setupButtons() {
        HyperionButton hyperionButton = getBinding().dinePartyMixNextBtn;
        hyperionButton.setTypeface(com.disney.wdpro.support.font.a.d(hyperionButton.getContext()));
        hyperionButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.partymix.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PartyMixFragment.setupButtons$lambda$0$0(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupButtons$lambda$0$0(PartyMixFragment partyMixFragment, View view) {
        PartyMixViewModel.onNextClicked$default(partyMixFragment.getPartyMixFragmentViewModel(), false, 1, null);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.disney.wdpro.dine.view.DineSearchStepperNumberPicker, com.disney.wdpro.dine.view.DineStepperNumberPicker, com.disney.wdpro.support.widget.StepperNumberPicker] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void setupChildrenPartySizeView() {
        ?? r0 = getBinding().snpDinePartyMixChildrenPartySize;
        if (r0 != 0) {
            androidx.core.widget.i.n(r0.getDisplayText(), R.style.TWDCFont_Roman_B1_Black);
            r0.setDisplayText(getString(R.string.dine_children_party_size));
            r0.setDefaultValue(0);
            r0.setMaxValueSupported(20);
            r0.setMinValueSupported(0);
            r0.getDisplayText().setTextAlignment(2);
            r0.setMinusButtonClickListener(new StepperNumberPicker.b() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.partymix.c
                public final void onMinusButtonClicked() {
                    PartyMixFragment.setupChildrenPartySizeView$lambda$0$0(this.a);
                }
            });
            r0.setPlusButtonClickListener(new StepperNumberPicker.c() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.partymix.d
                public final void onPlusButtonClicked() {
                    PartyMixFragment.setupChildrenPartySizeView$lambda$0$1(this.a);
                }
            });
            View viewFindViewById = r0.findViewById(R.id.plus_button);
            if (viewFindViewById != null) {
                viewFindViewById.setAccessibilityDelegate(getAccessibilityDelegateToAnnounceText(R.string.dine_accessibility_party_mix_size_plus_button, 3));
            }
            View viewFindViewById2 = r0.findViewById(R.id.minus_button);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setAccessibilityDelegate(getAccessibilityDelegateToAnnounceText(R.string.dine_accessibility_party_mix_size_minus_button, 3));
            }
        }
        this.partySizeInfantCountDownTimer = new CountDownTimer() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.partymix.PartyMixFragment.setupChildrenPartySizeView.2
            {
                super(PartyMixFragment.COUNTDOWN_TIME, PartyMixFragment.COUNTDOWN_INTERVAL);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                if (PartyMixFragment.this.getView() == null || PartyMixFragment.this.getBinding().snpDinePartyMixChildrenPartySize == null) {
                    return;
                }
                PartyMixFragment.this.getPartyMixFragmentViewModel().onChildrenPartySizeChanged(PartyMixFragment.this.getBinding().snpDinePartyMixChildrenPartySize.getValue());
            }

            @Override // android.os.CountDownTimer
            public void onTick(long tick) {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupChildrenPartySizeView$lambda$0$0(PartyMixFragment partyMixFragment) {
        CountDownTimer countDownTimer = partyMixFragment.partySizeInfantCountDownTimer;
        if (countDownTimer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partySizeInfantCountDownTimer");
            countDownTimer = null;
        }
        partyMixFragment.childrenStartCountdownTimer(countDownTimer);
        StepperNumberPicker stepperNumberPicker = partyMixFragment.getBinding().snpDinePartyMixChildrenPartySize;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = partyMixFragment.getString(R.string.dine_accessibility_party_mix_size_minus_button);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CharSequence charSequence = String.format(string, Arrays.copyOf(new Object[]{partyMixFragment.getString(R.string.dine_children_party_size), Integer.valueOf(partyMixFragment.getBinding().snpDinePartyMixChildrenPartySize.getValue())}, 2));
        Intrinsics.checkNotNullExpressionValue(charSequence, "format(...)");
        stepperNumberPicker.announceForAccessibility(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupChildrenPartySizeView$lambda$0$1(PartyMixFragment partyMixFragment) {
        CountDownTimer countDownTimer = partyMixFragment.partySizeInfantCountDownTimer;
        if (countDownTimer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partySizeInfantCountDownTimer");
            countDownTimer = null;
        }
        partyMixFragment.childrenStartCountdownTimer(countDownTimer);
        StepperNumberPicker stepperNumberPicker = partyMixFragment.getBinding().snpDinePartyMixChildrenPartySize;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = partyMixFragment.getString(R.string.dine_accessibility_party_mix_size_plus_button);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CharSequence charSequence = String.format(string, Arrays.copyOf(new Object[]{partyMixFragment.getString(R.string.dine_children_party_size), Integer.valueOf(partyMixFragment.getBinding().snpDinePartyMixChildrenPartySize.getValue())}, 2));
        Intrinsics.checkNotNullExpressionValue(charSequence, "format(...)");
        stepperNumberPicker.announceForAccessibility(charSequence);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.disney.wdpro.dine.view.DineSearchStepperNumberPicker, com.disney.wdpro.dine.view.DineStepperNumberPicker, com.disney.wdpro.support.widget.StepperNumberPicker] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void setupInfantsPartySizeView() {
        ?? r0 = getBinding().snpDinePartyMixInfantsPartySize;
        if (r0 != 0) {
            androidx.core.widget.i.n(r0.getDisplayText(), R.style.TWDCFont_Roman_B1_Black);
            r0.setDisplayText(getString(R.string.dine_infant_party_size));
            r0.setDefaultValue(0);
            r0.setMaxValueSupported(20);
            r0.setMinValueSupported(0);
            r0.getDisplayText().setTextAlignment(2);
            r0.setMinusButtonClickListener(new StepperNumberPicker.b() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.partymix.g
                public final void onMinusButtonClicked() {
                    PartyMixFragment.setupInfantsPartySizeView$lambda$0$0(this.a);
                }
            });
            r0.setPlusButtonClickListener(new StepperNumberPicker.c() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.partymix.h
                public final void onPlusButtonClicked() {
                    PartyMixFragment.setupInfantsPartySizeView$lambda$0$1(this.a);
                }
            });
            View viewFindViewById = r0.findViewById(R.id.plus_button);
            if (viewFindViewById != null) {
                viewFindViewById.setAccessibilityDelegate(getAccessibilityDelegateToAnnounceText(R.string.dine_accessibility_party_mix_size_plus_button, 2));
            }
            View viewFindViewById2 = r0.findViewById(R.id.minus_button);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setAccessibilityDelegate(getAccessibilityDelegateToAnnounceText(R.string.dine_accessibility_party_mix_size_minus_button, 2));
            }
        }
        this.partySizeChildrenCountDownTimer = new CountDownTimer() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.partymix.PartyMixFragment.setupInfantsPartySizeView.2
            {
                super(PartyMixFragment.COUNTDOWN_TIME, PartyMixFragment.COUNTDOWN_INTERVAL);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                if (PartyMixFragment.this.getView() == null || PartyMixFragment.this.getBinding().snpDinePartyMixInfantsPartySize == null) {
                    return;
                }
                PartyMixFragment.this.getPartyMixFragmentViewModel().onInfantsPartySizeChanged(PartyMixFragment.this.getBinding().snpDinePartyMixInfantsPartySize.getValue());
            }

            @Override // android.os.CountDownTimer
            public void onTick(long tick) {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupInfantsPartySizeView$lambda$0$0(PartyMixFragment partyMixFragment) {
        CountDownTimer countDownTimer = partyMixFragment.partySizeChildrenCountDownTimer;
        if (countDownTimer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partySizeChildrenCountDownTimer");
            countDownTimer = null;
        }
        partyMixFragment.infantsStartCountdownTimer(countDownTimer);
        StepperNumberPicker stepperNumberPicker = partyMixFragment.getBinding().snpDinePartyMixInfantsPartySize;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = partyMixFragment.getString(R.string.dine_accessibility_party_mix_size_minus_button);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CharSequence charSequence = String.format(string, Arrays.copyOf(new Object[]{partyMixFragment.getString(R.string.dine_infant_party_size), Integer.valueOf(partyMixFragment.getBinding().snpDinePartyMixInfantsPartySize.getValue())}, 2));
        Intrinsics.checkNotNullExpressionValue(charSequence, "format(...)");
        stepperNumberPicker.announceForAccessibility(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupInfantsPartySizeView$lambda$0$1(PartyMixFragment partyMixFragment) {
        CountDownTimer countDownTimer = partyMixFragment.partySizeChildrenCountDownTimer;
        if (countDownTimer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partySizeChildrenCountDownTimer");
            countDownTimer = null;
        }
        partyMixFragment.infantsStartCountdownTimer(countDownTimer);
        StepperNumberPicker stepperNumberPicker = partyMixFragment.getBinding().snpDinePartyMixInfantsPartySize;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = partyMixFragment.getString(R.string.dine_accessibility_party_mix_size_plus_button);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CharSequence charSequence = String.format(string, Arrays.copyOf(new Object[]{partyMixFragment.getString(R.string.dine_infant_party_size), Integer.valueOf(partyMixFragment.getBinding().snpDinePartyMixInfantsPartySize.getValue())}, 2));
        Intrinsics.checkNotNullExpressionValue(charSequence, "format(...)");
        stepperNumberPicker.announceForAccessibility(charSequence);
    }

    private final void setupPartySizeView() {
        setupAdultsPartySizeView();
        setupInfantsPartySizeView();
        setupChildrenPartySizeView();
    }

    private final void showLoader() {
        Loader loader = getBinding().dinePartyMixProgressLoader;
        Intrinsics.checkNotNullExpressionValue(loader, "dinePartyMixProgressLoader");
        ViewExtensionsKt.setAsVisible(loader);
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

    @NotNull
    public final k<PartyMixViewModel> getPartyMixViewModelFactory() {
        k<PartyMixViewModel> kVar = this.partyMixViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("partyMixViewModelFactory");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.screenActionHandler = new ScreenActionHandler(this, null, null);
        SingleLiveEventMediator<PartyMixState> partyMixStateLiveData$dine_ui_release = getPartyMixFragmentViewModel().getPartyMixStateLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, partyMixStateLiveData$dine_ui_release);
        partyMixStateLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.partymix.PartyMixFragment$onActivityCreated$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onStateChanged((PartyMixState) t);
            }
        });
        r0<Boolean> nextActionEnabledLiveData$dine_ui_release = getPartyMixFragmentViewModel().getNextActionEnabledLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, nextActionEnabledLiveData$dine_ui_release);
        nextActionEnabledLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.partymix.PartyMixFragment$onActivityCreated$$inlined$reObserve$2
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onNextActionEnabledChanged((Boolean) t);
            }
        });
        m0<ScreenAction> screenActionsLiveData = getPartyMixFragmentViewModel().getScreenActionsLiveData();
        ViewModelExtKt.unObserve(this, screenActionsLiveData);
        screenActionsLiveData.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.partymix.PartyMixFragment$onActivityCreated$$inlined$reObserve$3
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onScreenAction((ScreenAction) t);
            }
        });
        init();
        if (savedInstanceState == null) {
            savedInstanceState = this.savedState;
        }
        if (savedInstanceState != null) {
            getPartyMixFragmentViewModel().onRestore$dine_ui_release(savedInstanceState);
            if (savedInstanceState.containsKey(PartyMixViewModel.ADULT_PARTY_SIZE_KEY)) {
                getBinding().snpDinePartyMixAdultsPartySize.setValue(savedInstanceState.getInt(PartyMixViewModel.ADULT_PARTY_SIZE_KEY));
            }
            if (savedInstanceState.containsKey(PartyMixViewModel.CHILDREN_PARTY_SIZE_KEY)) {
                getBinding().snpDinePartyMixChildrenPartySize.setValue(savedInstanceState.getInt(PartyMixViewModel.CHILDREN_PARTY_SIZE_KEY));
            }
            if (savedInstanceState.containsKey(PartyMixViewModel.INFANTS_PARTY_SIZE_KEY)) {
                getBinding().snpDinePartyMixInfantsPartySize.setValue(savedInstanceState.getInt(PartyMixViewModel.INFANTS_PARTY_SIZE_KEY));
            }
        } else {
            PartyMixViewModel partyMixFragmentViewModel = getPartyMixFragmentViewModel();
            Bundle arguments = getArguments();
            boolean z = false;
            if (arguments != null && arguments.getBoolean(ARG_IS_FROM_SEATING_AREA)) {
                z = true;
            }
            partyMixFragmentViewModel.startFlow(z);
        }
        this.savedState = null;
        getPartyMixFragmentViewModel().trackStatePartyMix();
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getLifecycle().a(getPartyMixFragmentViewModel());
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentPartyMixBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    @Override // com.disney.wdpro.commons.f
    public void onDestroyView() {
        super.onDestroyView();
        this.savedState = getPartyMixFragmentViewModel().saveState();
        this._binding = null;
    }

    @Override // com.disney.wdpro.commons.f
    public void onPause() {
        CountDownTimer countDownTimer = this.partySizeAdultCountDownTimer;
        CountDownTimer countDownTimer2 = null;
        if (countDownTimer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partySizeAdultCountDownTimer");
            countDownTimer = null;
        }
        adultsStopCountdownTimer(countDownTimer);
        CountDownTimer countDownTimer3 = this.partySizeChildrenCountDownTimer;
        if (countDownTimer3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partySizeChildrenCountDownTimer");
            countDownTimer3 = null;
        }
        childrenStopCountdownTimer(countDownTimer3);
        CountDownTimer countDownTimer4 = this.partySizeInfantCountDownTimer;
        if (countDownTimer4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partySizeInfantCountDownTimer");
        } else {
            countDownTimer2 = countDownTimer4;
        }
        infantsStopCountdownTimer(countDownTimer2);
        super.onPause();
    }

    public final void setHeaderActions(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.headerActions = headerActions;
    }

    public final void setPartyMixViewModelFactory(@NotNull k<PartyMixViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.partyMixViewModelFactory = kVar;
    }
}
