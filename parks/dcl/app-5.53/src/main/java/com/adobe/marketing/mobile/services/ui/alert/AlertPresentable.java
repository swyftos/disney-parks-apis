package com.adobe.marketing.mobile.services.ui.alert;

import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import com.adobe.marketing.mobile.services.ui.Alert;
import com.adobe.marketing.mobile.services.ui.InAppMessage;
import com.adobe.marketing.mobile.services.ui.Presentation;
import com.adobe.marketing.mobile.services.ui.PresentationDelegate;
import com.adobe.marketing.mobile.services.ui.PresentationUtilityProvider;
import com.adobe.marketing.mobile.services.ui.alert.views.AlertScreenKt;
import com.adobe.marketing.mobile.services.ui.common.AEPPresentable;
import com.adobe.marketing.mobile.services.ui.common.AppLifecycleProvider;
import com.adobe.marketing.mobile.services.ui.common.PresentationStateManager;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AlertPresentable.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0002H\u0016J\u001a\u0010\u0016\u001a\u00020\u00102\u0010\u0010\u0017\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00190\u0018H\u0016R\u0011\u0010\u0003\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/alert/AlertPresentable;", "Lcom/adobe/marketing/mobile/services/ui/common/AEPPresentable;", "Lcom/adobe/marketing/mobile/services/ui/Alert;", NotificationUtils.BODY_PARSE, "presentationDelegate", "Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;", "presentationUtilityProvider", "Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;", "appLifecycleProvider", "Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider;", "mainScope", "Lkotlinx/coroutines/CoroutineScope;", "(Lcom/adobe/marketing/mobile/services/ui/Alert;Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider;Lkotlinx/coroutines/CoroutineScope;)V", "getAlert", "()Lcom/adobe/marketing/mobile/services/ui/Alert;", "gateDisplay", "", "getContent", "Landroidx/compose/ui/platform/ComposeView;", "activityContext", "Landroid/content/Context;", "getPresentation", "hasConflicts", "visiblePresentations", "", "Lcom/adobe/marketing/mobile/services/ui/Presentation;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAlertPresentable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertPresentable.kt\ncom/adobe/marketing/mobile/services/ui/alert/AlertPresentable\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,81:1\n1747#2,3:82\n*S KotlinDebug\n*F\n+ 1 AlertPresentable.kt\ncom/adobe/marketing/mobile/services/ui/alert/AlertPresentable\n*L\n78#1:82,3\n*E\n"})
public final class AlertPresentable extends AEPPresentable<Alert> {
    private final Alert alert;

    @Override // com.adobe.marketing.mobile.services.ui.common.AEPPresentable
    public boolean gateDisplay() {
        return false;
    }

    public final Alert getAlert() {
        return this.alert;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlertPresentable(Alert alert, PresentationDelegate presentationDelegate, PresentationUtilityProvider presentationUtilityProvider, AppLifecycleProvider appLifecycleProvider, CoroutineScope coroutineScope) {
        super(alert, presentationUtilityProvider, presentationDelegate, appLifecycleProvider, coroutineScope);
        Intrinsics.checkNotNullParameter(alert, NotificationUtils.BODY_PARSE);
        Intrinsics.checkNotNullParameter(presentationUtilityProvider, "presentationUtilityProvider");
        Intrinsics.checkNotNullParameter(appLifecycleProvider, "appLifecycleProvider");
        Intrinsics.checkNotNullParameter(coroutineScope, "mainScope");
        this.alert = alert;
    }

    @Override // com.adobe.marketing.mobile.services.ui.common.AEPPresentable
    public ComposeView getContent(Context activityContext) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        ComposeView composeView = new ComposeView(activityContext, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1228840351, true, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.alert.AlertPresentable$getContent$1$1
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
                        ComposerKt.traceEventStart(1228840351, i, -1, "com.adobe.marketing.mobile.services.ui.alert.AlertPresentable.getContent.<anonymous>.<anonymous> (AlertPresentable.kt:47)");
                    }
                    PresentationStateManager presentationStateManager = this.this$0.getPresentationStateManager();
                    AlertSettings settings = this.this$0.getAlert().getSettings();
                    final AlertPresentable alertPresentable = this.this$0;
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.alert.AlertPresentable$getContent$1$1.1
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m391invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m391invoke() {
                            alertPresentable.getAlert().getEventListener().onPositiveResponse(alertPresentable);
                            alertPresentable.dismiss();
                        }
                    };
                    final AlertPresentable alertPresentable2 = this.this$0;
                    Function0<Unit> function1 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.alert.AlertPresentable$getContent$1$1.2
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m392invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m392invoke() {
                            alertPresentable2.getAlert().getEventListener().onNegativeResponse(alertPresentable2);
                            alertPresentable2.dismiss();
                        }
                    };
                    final AlertPresentable alertPresentable3 = this.this$0;
                    AlertScreenKt.AlertScreen(presentationStateManager, settings, function0, function1, new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.alert.AlertPresentable$getContent$1$1.3
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m393invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m393invoke() {
                            alertPresentable3.dismiss();
                        }
                    }, composer, MutableTransitionState.$stable);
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
    /* JADX INFO: renamed from: getPresentation */
    public Alert getFloatingButton() {
        return this.alert;
    }

    @Override // com.adobe.marketing.mobile.services.ui.common.AEPPresentable
    public boolean hasConflicts(List<? extends Presentation<?>> visiblePresentations) {
        Intrinsics.checkNotNullParameter(visiblePresentations, "visiblePresentations");
        List<? extends Presentation<?>> list = visiblePresentations;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Presentation presentation = (Presentation) it.next();
            if ((presentation instanceof Alert) || (presentation instanceof InAppMessage)) {
                return true;
            }
        }
        return false;
    }
}
