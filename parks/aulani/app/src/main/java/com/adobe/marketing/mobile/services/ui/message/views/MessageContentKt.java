package com.adobe.marketing.mobile.services.ui.message.views;

import android.content.Context;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceConstants;
import com.adobe.marketing.mobile.services.ui.message.DefaultInAppMessageEventHandler;
import com.adobe.marketing.mobile.services.ui.message.InAppMessageSettings;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageContent.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aG\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u00010\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0007H\u0001¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"MessageContent", "", "modifier", "Landroidx/compose/ui/Modifier;", "inAppMessageSettings", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;", "onHeightReceived", "Lkotlin/Function1;", "", "onCreated", "Landroid/webkit/WebView;", "(Landroidx/compose/ui/Modifier;Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class MessageContentKt {
    public static final void MessageContent(final Modifier modifier, final InAppMessageSettings inAppMessageSettings, final Function1<? super String, Unit> function1, final Function1<? super WebView, Unit> function2, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(inAppMessageSettings, "inAppMessageSettings");
        Intrinsics.checkNotNullParameter(function1, "onHeightReceived");
        Intrinsics.checkNotNullParameter(function2, "onCreated");
        Composer composerStartRestartGroup = composer.startRestartGroup(-581754426);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-581754426, i, -1, "com.adobe.marketing.mobile.services.ui.message.views.MessageContent (MessageContent.kt:36)");
        }
        AndroidView_androidKt.AndroidView(new Function1<Context, WebView>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageContentKt.MessageContent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public final WebView invoke(Context context) {
                Intrinsics.checkNotNullParameter(context, "it");
                WebView webView = new WebView(context);
                Function1<String, Unit> function3 = function1;
                Function1<WebView, Unit> function4 = function2;
                InAppMessageSettings inAppMessageSettings2 = inAppMessageSettings;
                Log.debug(ServiceConstants.LOG_TAG, "MessageContent", "Creating MessageContent", new Object[0]);
                webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                webView.addJavascriptInterface(new DefaultInAppMessageEventHandler.WebViewJavascriptInterface(function3), "inAppContentHeightHandler");
                function4.invoke(webView);
                webView.loadDataWithBaseURL("file:///android_asset/", inAppMessageSettings2.getContent(), "text/html", StandardCharsets.UTF_8.name(), null);
                return webView;
            }
        }, TestTagKt.testTag(ClipKt.clip(modifier, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(inAppMessageSettings.getCornerRadius()))), MessageTestTags.MESSAGE_CONTENT), (Function1) null, composerStartRestartGroup, 0, 4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageContentKt.MessageContent.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i2) {
                MessageContentKt.MessageContent(modifier, inAppMessageSettings, function1, function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }
}
