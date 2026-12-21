package com.adobe.marketing.mobile.services.ui.floatingbutton;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.platform.ComposeView;
import com.adobe.marketing.mobile.services.ui.FloatingButton;
import com.adobe.marketing.mobile.services.ui.Presentation;
import com.adobe.marketing.mobile.services.ui.PresentationDelegate;
import com.adobe.marketing.mobile.services.ui.PresentationUtilityProvider;
import com.adobe.marketing.mobile.services.ui.common.AEPPresentable;
import com.adobe.marketing.mobile.services.ui.common.AppLifecycleProvider;
import com.adobe.marketing.mobile.services.ui.common.PresentationStateManager;
import com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonScreenKt;
import com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonTestTags;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FloatingButtonPresentable.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0010\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0002H\u0016J\u001a\u0010\u0019\u001a\u00020\u00132\u0010\u0010\u001a\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001c0\u001bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonPresentable;", "Lcom/adobe/marketing/mobile/services/ui/common/AEPPresentable;", "Lcom/adobe/marketing/mobile/services/ui/FloatingButton;", FloatingButtonTestTags.FLOATING_BUTTON, "floatingButtonViewModel", "Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonViewModel;", "presentationDelegate", "Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;", "presentationUtilityProvider", "Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;", "appLifecycleProvider", "Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider;", "mainScope", "Lkotlinx/coroutines/CoroutineScope;", "(Lcom/adobe/marketing/mobile/services/ui/FloatingButton;Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonViewModel;Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider;Lkotlinx/coroutines/CoroutineScope;)V", "floatingButtonEventHandler", "com/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonPresentable$floatingButtonEventHandler$1", "Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonPresentable$floatingButtonEventHandler$1;", "gateDisplay", "", "getContent", "Landroidx/compose/ui/platform/ComposeView;", "activityContext", "Landroid/content/Context;", "getPresentation", "hasConflicts", "visiblePresentations", "", "Lcom/adobe/marketing/mobile/services/ui/Presentation;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FloatingButtonPresentable extends AEPPresentable<FloatingButton> {
    private final FloatingButton floatingButton;
    private final FloatingButtonPresentable$floatingButtonEventHandler$1 floatingButtonEventHandler;
    private final FloatingButtonViewModel floatingButtonViewModel;

    @Override // com.adobe.marketing.mobile.services.ui.common.AEPPresentable
    public boolean gateDisplay() {
        return false;
    }

    @Override // com.adobe.marketing.mobile.services.ui.common.AEPPresentable
    public boolean hasConflicts(List<? extends Presentation<?>> visiblePresentations) {
        Intrinsics.checkNotNullParameter(visiblePresentations, "visiblePresentations");
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonEventHandler, com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonPresentable$floatingButtonEventHandler$1] */
    public FloatingButtonPresentable(FloatingButton floatingButton, FloatingButtonViewModel floatingButtonViewModel, PresentationDelegate presentationDelegate, PresentationUtilityProvider presentationUtilityProvider, AppLifecycleProvider appLifecycleProvider, CoroutineScope coroutineScope) {
        super(floatingButton, presentationUtilityProvider, presentationDelegate, appLifecycleProvider, coroutineScope);
        Intrinsics.checkNotNullParameter(floatingButton, FloatingButtonTestTags.FLOATING_BUTTON);
        Intrinsics.checkNotNullParameter(floatingButtonViewModel, "floatingButtonViewModel");
        Intrinsics.checkNotNullParameter(presentationUtilityProvider, "presentationUtilityProvider");
        Intrinsics.checkNotNullParameter(appLifecycleProvider, "appLifecycleProvider");
        Intrinsics.checkNotNullParameter(coroutineScope, "mainScope");
        this.floatingButton = floatingButton;
        this.floatingButtonViewModel = floatingButtonViewModel;
        ?? r7 = new FloatingButtonEventHandler() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonPresentable$floatingButtonEventHandler$1
            @Override // com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonEventHandler
            public void updateGraphic(Bitmap graphic) {
                Intrinsics.checkNotNullParameter(graphic, "graphic");
                this.this$0.floatingButtonViewModel.onGraphicUpdate$core_phoneRelease(graphic);
            }
        };
        this.floatingButtonEventHandler = r7;
        floatingButton.setEventHandler$core_phoneRelease(r7);
        floatingButtonViewModel.onGraphicUpdate$core_phoneRelease(floatingButton.getSettings().getInitialGraphic());
    }

    @Override // com.adobe.marketing.mobile.services.ui.common.AEPPresentable
    public ComposeView getContent(Context activityContext) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        ComposeView composeView = new ComposeView(getThemedContext$core_phoneRelease(activityContext), (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(302621519, true, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonPresentable$getContent$1$1
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 11) != 2 || !composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(302621519, i, -1, "com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonPresentable.getContent.<anonymous>.<anonymous> (FloatingButtonPresentable.kt:65)");
                    }
                    PresentationStateManager presentationStateManager = this.this$0.getPresentationStateManager();
                    FloatingButtonSettings settings = this.this$0.floatingButton.getSettings();
                    FloatingButtonViewModel floatingButtonViewModel = this.this$0.floatingButtonViewModel;
                    final FloatingButtonPresentable floatingButtonPresentable = this.this$0;
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonPresentable$getContent$1$1.1
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m400invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m400invoke() {
                            floatingButtonPresentable.floatingButton.getEventListener().onTapDetected(floatingButtonPresentable);
                        }
                    };
                    final FloatingButtonPresentable floatingButtonPresentable2 = this.this$0;
                    FloatingButtonScreenKt.FloatingButtonScreen(presentationStateManager, settings, floatingButtonViewModel, function0, new Function1<Offset, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonPresentable$getContent$1$1.2
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m401invokek4lQ0M(((Offset) obj).unbox-impl());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
                        public final void m401invokek4lQ0M(long j) {
                            floatingButtonPresentable2.floatingButton.getEventListener().onPanDetected(floatingButtonPresentable2);
                        }
                    }, composer, MutableTransitionState.$stable | 576);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                composer.skipToGroupEnd();
            }
        }));
        return composeView;
    }

    @Override // com.adobe.marketing.mobile.services.ui.Presentable
    /* JADX INFO: renamed from: getPresentation, reason: from getter */
    public FloatingButton getFloatingButton() {
        return this.floatingButton;
    }
}
