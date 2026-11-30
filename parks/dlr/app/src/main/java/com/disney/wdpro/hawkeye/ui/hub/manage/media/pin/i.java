package com.disney.wdpro.hawkeye.ui.hub.manage.media.pin;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.ui.hub.manage.settings.analytics.HawkeyeSettingsModalAnalyticsData;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.support.hyperion.text.entry.MAHyperionTextField;
import com.disney.wdpro.ma.support.ma_loader.MAFullScreenLoaderConfig;
import com.disney.wdpro.ma.support.ma_loader.MALoaderExtensions;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import com.disney.wdpro.ma.view_commons.opacity.MAOpacitySpec;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import gu.q;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ww.HawkeyeManageViewGuestSelection;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u00ad\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\f\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\u0005J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R(\u00106\u001a\b\u0012\u0004\u0012\u000205048\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R(\u0010>\u001a\b\u0012\u0004\u0012\u00020=0<8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u001b\u0010R\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u0018\u0010T\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u001b\u0010Z\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010O\u001a\u0004\bX\u0010Y¨\u0006["}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/i;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderExtensions;", "Lgu/f;", "<init>", "()V", "", "r0", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k$c;", "state", "o0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k$c;)V", "com/disney/wdpro/hawkeye/ui/hub/manage/media/pin/i$a", "i0", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/i$a;", "x0", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderText", "Lcom/disney/wdpro/ma/support/ma_loader/MAFullScreenLoaderConfig;", "f0", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Lcom/disney/wdpro/ma/support/ma_loader/MAFullScreenLoaderConfig;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "g0", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k$a;", "event", "m0", "(Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "", "onBackPressed", "()Z", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "j0", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "e0", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "setDimensionTransformer$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "l0", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "c0", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper$hawkeye_ui_release", "(Lcom/disney/wdpro/analytics/o;)V", "Lwu/h;", "binding", "Lwu/h;", "managePinViewModel$delegate", "Lkotlin/Lazy;", "h0", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k;", "managePinViewModel", "Lvw/b;", "simpleMediaType", "Lvw/b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/l;", "sharedViewModel$delegate", "k0", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/l;", "sharedViewModel", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeManagePinFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeManagePinFragment.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/HawkeyeManagePinFragment\n+ 2 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,239:1\n10#2,3:240\n13#2:244\n10#3:243\n*S KotlinDebug\n*F\n+ 1 HawkeyeManagePinFragment.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/HawkeyeManagePinFragment\n*L\n68#1:240,3\n68#1:244\n68#1:243\n*E\n"})
public final class i extends Fragment implements MALoaderExtensions, gu.f, TraceFieldInterface {
    public static final int $stable = 8;
    public Trace _nr_trace;

    @Nullable
    private wu.h binding;

    @Inject
    public o crashHelper;

    @Inject
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;

    @Nullable
    private vw.b simpleMediaType;

    @Inject
    public MAViewModelFactory<k> viewModelFactory;

    /* JADX INFO: renamed from: managePinViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy managePinViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.pin.e
        public final Object invoke() {
            return i.q0(this.a);
        }
    });

    /* JADX INFO: renamed from: sharedViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy sharedViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.pin.f
        public final Object invoke() {
            return i.w0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/disney/wdpro/hawkeye/ui/hub/manage/media/pin/i$a", "Landroid/text/TextWatcher;", "", "p0", "", "p1", "p2", "p3", "", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable p0) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
            i.this.x0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class b implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        b(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    private final MAFullScreenLoaderConfig f0(TextWithAccessibility loaderText) {
        return new MAFullScreenLoaderConfig(g0(loaderText), new MAColorType.MAIntColor(-1), new MAOpacitySpec.MAOpacityAlphaPercentage(0.8f), 0, c0(), 8, (DefaultConstructorMarker) null);
    }

    private final MALoaderLayout.Config g0(TextWithAccessibility loaderText) {
        MALoaderLayout.Config.DescriptionConfig descriptionConfig = new MALoaderLayout.Config.DescriptionConfig(new MATextStyleConfig(loaderText, (Integer) null, (MATextStyleConfig.PaddingConfig) null, 6, (DefaultConstructorMarker) null), (MADimensionSpec) null, (MALoaderLayout.DescriptionPosition) null, (MALoaderLayout.ElapsedTimeMessage) null, 12, (DefaultConstructorMarker) null);
        return new MALoaderLayout.Config(e0(), new MALoaderLayout.LoaderType.Lottie(new MAAssetType.MALottieAsset.MALocalLottieAsset(gu.o.lottie_loader, MAAssetType.MAVideoLoopMode.LOOP), j0(), new MASize(new MADimensionSpec.MADimensionInDp(52.0f), new MADimensionSpec.MADimensionInDp(52.0f)), (MALoaderLayout.LoaderGravity) null, (MAPadding) null, (String) null, 56, (DefaultConstructorMarker) null), descriptionConfig);
    }

    private final k h0() {
        return (k) this.managePinViewModel.getValue();
    }

    private final a i0() {
        return new a();
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.l k0() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.l) this.sharedViewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void m0(MAConsumeOnceEvent<k.a> event) throws NoWhenBranchMatchedException {
        MAHyperionTextField mAHyperionTextField;
        MAHyperionTextField mAHyperionTextField2;
        k.a aVar = (k.a) event.getPayloadIfNotHandled();
        if (aVar != null) {
            if (aVar instanceof k.a.Loading) {
                showMAFullScreenLoader(this, f0(((k.a.Loading) aVar).getLoadingDescription()));
                return;
            }
            if (!(aVar instanceof k.a.Result)) {
                throw new NoWhenBranchMatchedException();
            }
            dismissMAFullScreenLoader(this);
            wu.h hVar = this.binding;
            if (hVar != null && (mAHyperionTextField2 = hVar.newPinTextField) != null) {
                mAHyperionTextField2.setText("");
            }
            wu.h hVar2 = this.binding;
            if (hVar2 != null && (mAHyperionTextField = hVar2.confirmNewPinTextField) != null) {
                mAHyperionTextField.setText("");
            }
            k.a.Result bVar = (k.a.Result) aVar;
            new p90.b(requireContext()).O(bVar.getPinResultMessage().getTitle()).C(bVar.getPinResultMessage().getMessage()).L(bVar.getPinResultMessage().getActionText(), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.pin.g
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    i.n0(this.a, dialogInterface, i);
                }
            }).r();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n0(i iVar, DialogInterface dialogInterface, int i) {
        iVar.h0().z();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void o0(k.c state) throws NoWhenBranchMatchedException {
        final wu.h hVar = this.binding;
        if (hVar != null) {
            if (state instanceof k.c.ContentLoaded) {
                k.c.ContentLoaded aVar = (k.c.ContentLoaded) state;
                hVar.pinTitleTv.setText(aVar.getPinViewTitle().getText());
                hVar.pinTitleTv.setContentDescription(aVar.getPinViewTitle().getAccessibilityText());
                hVar.pinRequirementsTv.setText(aVar.getPinRequirements().getText());
                hVar.pinRequirementsTv.setContentDescription(aVar.getPinRequirements().getAccessibilityText());
                hVar.newPinTextField.applyTransformation(new m((char) 0, 1, null));
                hVar.newPinTextField.setHintText(aVar.getNewPinFieldHint().getText());
                hVar.newPinTextField.setContentDescription(aVar.getNewPinFieldHint().getAccessibilityText());
                hVar.confirmNewPinTextField.applyTransformation(new m((char) 0, 1, null));
                hVar.confirmNewPinTextField.setHintText(aVar.getConfirmPinFieldHint().getText());
                hVar.confirmNewPinTextField.setContentDescription(aVar.getConfirmPinFieldHint().getAccessibilityText());
                hVar.newPinTextField.addOnTextChangeListener(i0());
                hVar.confirmNewPinTextField.addOnTextChangeListener(i0());
                x0();
                hVar.resetPinBtn.configure(new MAHyperionButton.Config(MAHyperionButton.Style.PRIMARY, new MATextStyleConfig(aVar.getResetPinCta(), Integer.valueOf(q.TWDCFont_Heavy_B1_W), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), (MAHyperionButton.Config.IconConfig) null, 4, (DefaultConstructorMarker) null));
                MAHyperionButton mAHyperionButton = hVar.resetPinBtn;
                Intrinsics.checkNotNullExpressionValue(mAHyperionButton, "resetPinBtn");
                ViewExtensionsKt.setOnDebouncedClickListener$default(mAHyperionButton, 0, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.pin.h
                    public final Object invoke() {
                        return i.p0(this.a, hVar);
                    }
                }, 1, (Object) null);
                hVar.disclaimerTv.setText(aVar.getPinDisclaimer().getText());
                hVar.disclaimerTv.setContentDescription(aVar.getPinDisclaimer().getAccessibilityText());
            } else {
                if (!Intrinsics.areEqual(state, k.c.b.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                Toast.makeText(getContext(), "Error retrieving the content", 1).show();
            }
        }
        k0().z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p0(i iVar, wu.h hVar) {
        iVar.h0().A(String.valueOf(hVar.newPinTextField.getText()), String.valueOf(hVar.confirmNewPinTextField.getText()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k q0(i iVar) {
        return (k) v1.d(iVar, iVar.l0()).a(k.class);
    }

    private final void r0() {
        k0().r().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.pin.a
            public final Object invoke(Object obj) {
                return i.s0(this.a, (HawkeyeManageViewGuestSelection) obj);
            }
        }));
        h0().getViewState().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.pin.b
            public final Object invoke(Object obj) {
                return i.t0(this.a, (k.c) obj);
            }
        }));
        h0().x().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.pin.c
            public final Object invoke(Object obj) {
                return i.u0(this.a, (MAConsumeOnceEvent) obj);
            }
        }));
        k0().v().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.pin.d
            public final Object invoke(Object obj) {
                return i.v0(this.a, (pu.b) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s0(i iVar, HawkeyeManageViewGuestSelection hawkeyeManageViewGuestSelection) {
        iVar.h0().y(hawkeyeManageViewGuestSelection.getGuest(), new HawkeyeSettingsModalAnalyticsData(iVar.k0().getNumberOfUsers(), iVar.k0().getPositionOfUser(), null, 4, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit t0(i iVar, k.c cVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(cVar);
        iVar.o0(cVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit u0(i iVar, MAConsumeOnceEvent mAConsumeOnceEvent) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(mAConsumeOnceEvent);
        iVar.m0(mAConsumeOnceEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v0(i iVar, pu.b bVar) {
        iVar.h0().w(bVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.l w0(i iVar) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.l) v1.c(iVar.requireParentFragment()).a(com.disney.wdpro.hawkeye.ui.hub.manage.l.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x0() {
        wu.h hVar = this.binding;
        if (hVar != null) {
            hVar.resetPinBtn.setEnabled(String.valueOf(hVar.newPinTextField.getText()).length() > 0 && String.valueOf(hVar.confirmNewPinTextField.getText()).length() > 0);
        }
    }

    @NotNull
    public final o c0() {
        o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> e0() {
        MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer = this.dimensionTransformer;
        if (mADimensionSpecTransformer != null) {
            return mADimensionSpecTransformer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dimensionTransformer");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory j0() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<k> l0() {
        MAViewModelFactory<k> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public boolean onBackPressed() {
        h0().onBackPressed();
        return false;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "HawkeyeManagePinFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "HawkeyeManagePinFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        wu.h hVarC = wu.h.c(inflater, container, false);
        this.binding = hVarC;
        ScrollView scrollViewB = hVarC != null ? hVarC.b() : null;
        TraceMachine.exitMethod();
        return scrollViewB;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        com.disney.wdpro.hawkeye.ui.di.c activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.di.HawkeyeMagicBandsAndMoreSubcomponentProvider");
        activity.v().g().a(this);
        r0();
    }
}
