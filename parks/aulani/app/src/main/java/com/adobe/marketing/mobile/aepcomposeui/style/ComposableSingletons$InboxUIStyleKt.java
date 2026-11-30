package com.adobe.marketing.mobile.aepcomposeui.style;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.components.AepCircularProgressIndicatorKt;
import com.adobe.marketing.mobile.aepcomposeui.components.EmptyInboxKt;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepText;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: InboxUIStyle.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ComposableSingletons$InboxUIStyleKt {
    public static final ComposableSingletons$InboxUIStyleKt INSTANCE = new ComposableSingletons$InboxUIStyleKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f0lambda1 = ComposableLambdaKt.composableLambdaInstance(-568234129, false, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.style.ComposableSingletons$InboxUIStyleKt$lambda-1$1
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 11) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-568234129, i, -1, "com.adobe.marketing.mobile.aepcomposeui.style.ComposableSingletons$InboxUIStyleKt.lambda-1.<anonymous> (InboxUIStyle.kt:67)");
            }
            AepCircularProgressIndicatorKt.AepCircularProgressIndicator(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f1lambda2 = ComposableLambdaKt.composableLambdaInstance(862186811, false, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.style.ComposableSingletons$InboxUIStyleKt$lambda-2$1
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 11) != 2 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(862186811, i, -1, "com.adobe.marketing.mobile.aepcomposeui.style.ComposableSingletons$InboxUIStyleKt.lambda-2.<anonymous> (InboxUIStyle.kt:70)");
                }
                EmptyInboxKt.EmptyInbox(new AepText(AepUIConstants.DefaultAepInboxStyle.DEFAULT_INBOX_ERROR_MESSAGE), null, null, null, composer, 0, 14);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: getLambda-1$messaging_phoneRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m29getLambda1$messaging_phoneRelease() {
        return f0lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$messaging_phoneRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m30getLambda2$messaging_phoneRelease() {
        return f1lambda2;
    }
}
