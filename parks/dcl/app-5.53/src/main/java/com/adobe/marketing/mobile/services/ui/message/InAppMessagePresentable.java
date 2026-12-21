package com.adobe.marketing.mobile.services.ui.message;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import com.adobe.marketing.mobile.services.ui.Alert;
import com.adobe.marketing.mobile.services.ui.InAppMessage;
import com.adobe.marketing.mobile.services.ui.Presentable;
import com.adobe.marketing.mobile.services.ui.Presentation;
import com.adobe.marketing.mobile.services.ui.PresentationDelegate;
import com.adobe.marketing.mobile.services.ui.PresentationListener;
import com.adobe.marketing.mobile.services.ui.PresentationUtilityProvider;
import com.adobe.marketing.mobile.services.ui.common.AEPPresentable;
import com.adobe.marketing.mobile.services.ui.common.AppLifecycleProvider;
import com.adobe.marketing.mobile.services.ui.common.PresentationStateManager;
import com.adobe.marketing.mobile.services.ui.message.views.MessageKt;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: InAppMessagePresentable.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0016\u0010\u0015\u001a\u00020\u000f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0014J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0002H\u0016J\u0015\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#J\u001a\u0010$\u001a\u00020\u001a2\u0010\u0010%\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030'0&H\u0016R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/InAppMessagePresentable;", "Lcom/adobe/marketing/mobile/services/ui/common/AEPPresentable;", "Lcom/adobe/marketing/mobile/services/ui/InAppMessage;", "inAppMessage", "presentationDelegate", "Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;", "presentationUtilityProvider", "Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;", "appLifecycleProvider", "Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider;", "mainScope", "Lkotlinx/coroutines/CoroutineScope;", "(Lcom/adobe/marketing/mobile/services/ui/InAppMessage;Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider;Lkotlinx/coroutines/CoroutineScope;)V", "animationCompleteCallback", "Lkotlin/Function0;", "", "inAppMessageEventHandler", "Lcom/adobe/marketing/mobile/services/ui/message/DefaultInAppMessageEventHandler;", "applyWebViewSettings", "Landroid/webkit/WebView;", "webView", "awaitExitAnimation", "onAnimationComplete", "createWebViewClient", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageWebViewClient;", "gateDisplay", "", "getContent", "Landroidx/compose/ui/platform/ComposeView;", "activityContext", "Landroid/content/Context;", "getPresentation", "handleInAppUri", "uri", "", "handleInAppUri$core_phoneRelease", "hasConflicts", "visiblePresentations", "", "Lcom/adobe/marketing/mobile/services/ui/Presentation;", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nInAppMessagePresentable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InAppMessagePresentable.kt\ncom/adobe/marketing/mobile/services/ui/message/InAppMessagePresentable\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,201:1\n1747#2,3:202\n*S KotlinDebug\n*F\n+ 1 InAppMessagePresentable.kt\ncom/adobe/marketing/mobile/services/ui/message/InAppMessagePresentable\n*L\n135#1:202,3\n*E\n"})
public final class InAppMessagePresentable extends AEPPresentable<InAppMessage> {
    public static final String BASE_URL = "file:///android_asset/";
    private static final String LOG_SOURCE = "InAppMessagePresentable";
    public static final String TEXT_HTML_MIME_TYPE = "text/html";
    private Function0<Unit> animationCompleteCallback;
    private final InAppMessage inAppMessage;
    private final DefaultInAppMessageEventHandler inAppMessageEventHandler;
    private final PresentationDelegate presentationDelegate;
    private final PresentationUtilityProvider presentationUtilityProvider;

    @Override // com.adobe.marketing.mobile.services.ui.common.AEPPresentable
    public boolean gateDisplay() {
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InAppMessagePresentable(InAppMessage inAppMessage, PresentationDelegate presentationDelegate, PresentationUtilityProvider presentationUtilityProvider, AppLifecycleProvider appLifecycleProvider, CoroutineScope coroutineScope) {
        super(inAppMessage, presentationUtilityProvider, presentationDelegate, appLifecycleProvider, coroutineScope);
        Intrinsics.checkNotNullParameter(inAppMessage, "inAppMessage");
        Intrinsics.checkNotNullParameter(presentationUtilityProvider, "presentationUtilityProvider");
        Intrinsics.checkNotNullParameter(appLifecycleProvider, "appLifecycleProvider");
        Intrinsics.checkNotNullParameter(coroutineScope, "mainScope");
        this.inAppMessage = inAppMessage;
        this.presentationDelegate = presentationDelegate;
        this.presentationUtilityProvider = presentationUtilityProvider;
        DefaultInAppMessageEventHandler defaultInAppMessageEventHandler = new DefaultInAppMessageEventHandler(new LinkedHashMap(), coroutineScope);
        this.inAppMessageEventHandler = defaultInAppMessageEventHandler;
        inAppMessage.setEventHandler$core_phoneRelease(defaultInAppMessageEventHandler);
    }

    @Override // com.adobe.marketing.mobile.services.ui.Presentable
    /* JADX INFO: renamed from: getPresentation, reason: from getter */
    public InAppMessage getInAppMessage() {
        return this.inAppMessage;
    }

    @Override // com.adobe.marketing.mobile.services.ui.common.AEPPresentable
    public ComposeView getContent(Context activityContext) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        ComposeView composeView = new ComposeView(activityContext, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        composeView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-2139146386, true, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.InAppMessagePresentable$getContent$1$1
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
                        ComposerKt.traceEventStart(-2139146386, i, -1, "com.adobe.marketing.mobile.services.ui.message.InAppMessagePresentable.getContent.<anonymous>.<anonymous> (InAppMessagePresentable.kt:85)");
                    }
                    PresentationStateManager presentationStateManager = this.this$0.getPresentationStateManager();
                    InAppMessageSettings settings = this.this$0.inAppMessage.getSettings();
                    final InAppMessagePresentable inAppMessagePresentable = this.this$0;
                    Function1<WebView, Unit> function1 = new Function1<WebView, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.InAppMessagePresentable$getContent$1$1.1
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((WebView) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(WebView webView) {
                            Intrinsics.checkNotNullParameter(webView, "it");
                            inAppMessagePresentable.applyWebViewSettings(webView);
                            inAppMessagePresentable.inAppMessageEventHandler.onNewWebView$core_phoneRelease(webView);
                        }
                    };
                    final InAppMessagePresentable inAppMessagePresentable2 = this.this$0;
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.InAppMessagePresentable$getContent$1$1.2
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m415invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m415invoke() {
                            if (inAppMessagePresentable2.getState() != Presentable.State.DETACHED) {
                                return;
                            }
                            Function0 function2 = inAppMessagePresentable2.animationCompleteCallback;
                            if (function2 != null) {
                                function2.invoke();
                            }
                            inAppMessagePresentable2.animationCompleteCallback = null;
                        }
                    };
                    final InAppMessagePresentable inAppMessagePresentable3 = this.this$0;
                    Function0<Unit> function2 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.InAppMessagePresentable$getContent$1$1.3
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m416invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m416invoke() {
                            inAppMessagePresentable3.inAppMessage.getEventListener().onBackPressed(inAppMessagePresentable3);
                            inAppMessagePresentable3.dismiss();
                        }
                    };
                    final InAppMessagePresentable inAppMessagePresentable4 = this.this$0;
                    MessageKt.MessageScreen(presentationStateManager, settings, function1, function0, function2, new Function1<InAppMessageSettings.MessageGesture, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.InAppMessagePresentable$getContent$1$1.4
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((InAppMessageSettings.MessageGesture) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(InAppMessageSettings.MessageGesture messageGesture) {
                            Intrinsics.checkNotNullParameter(messageGesture, "gesture");
                            inAppMessagePresentable4.dismiss();
                            String str = inAppMessagePresentable4.inAppMessage.getSettings().getGestureMap().get(messageGesture);
                            if (str != null) {
                                inAppMessagePresentable4.handleInAppUri$core_phoneRelease(str);
                            }
                        }
                    }, composer, MutableTransitionState.$stable | 64);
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

    @Override // com.adobe.marketing.mobile.services.ui.common.AEPPresentable
    protected void awaitExitAnimation(Function0<Unit> onAnimationComplete) {
        Intrinsics.checkNotNullParameter(onAnimationComplete, "onAnimationComplete");
        this.animationCompleteCallback = onAnimationComplete;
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
            if ((presentation instanceof InAppMessage) || (presentation instanceof Alert)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WebView applyWebViewSettings(WebView webView) {
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setDomStorageEnabled(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
        settings.setDefaultTextEncodingName(StandardCharsets.UTF_8.name());
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setDatabaseEnabled(true);
        webView.setVerticalScrollBarEnabled(this.inAppMessage.getSettings().getGestureMap().isEmpty());
        webView.setHorizontalScrollBarEnabled(this.inAppMessage.getSettings().getGestureMap().isEmpty());
        webView.setScrollbarFadingEnabled(true);
        webView.setScrollBarStyle(0);
        webView.setBackgroundColor(0);
        webView.setWebViewClient(createWebViewClient());
        return webView;
    }

    private final InAppMessageWebViewClient createWebViewClient() {
        return new InAppMessageWebViewClient(this.inAppMessage.getSettings(), this.presentationUtilityProvider, new Function1<String, Boolean>() { // from class: com.adobe.marketing.mobile.services.ui.message.InAppMessagePresentable.createWebViewClient.1
            {
                super(1);
            }

            public final Boolean invoke(String str) {
                Intrinsics.checkNotNullParameter(str, "url");
                return Boolean.valueOf(InAppMessagePresentable.this.handleInAppUri$core_phoneRelease(str));
            }
        });
    }

    public final boolean handleInAppUri$core_phoneRelease(String uri) {
        PresentationDelegate presentationDelegate;
        Intrinsics.checkNotNullParameter(uri, "uri");
        boolean z = this.inAppMessage.getEventListener().onUrlLoading(this, uri) || this.presentationUtilityProvider.openUri(uri);
        if (z && (presentationDelegate = this.presentationDelegate) != null) {
            presentationDelegate.onContentLoaded(this, new PresentationListener.PresentationContent.UrlContent(uri));
        }
        return z;
    }
}
