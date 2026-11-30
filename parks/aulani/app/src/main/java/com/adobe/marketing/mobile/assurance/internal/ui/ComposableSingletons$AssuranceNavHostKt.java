package com.adobe.marketing.mobile.assurance.internal.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.navigation.NavBackStackEntry;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.ui.status.AssuranceStatusScreenKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AssuranceNavHost.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ComposableSingletons$AssuranceNavHostKt {
    public static final ComposableSingletons$AssuranceNavHostKt INSTANCE = new ComposableSingletons$AssuranceNavHostKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    public static Function3<NavBackStackEntry, Composer, Integer, Unit> f2lambda1 = ComposableLambdaKt.composableLambdaInstance(-1215153185, false, new Function3<NavBackStackEntry, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.ComposableSingletons$AssuranceNavHostKt$lambda-1$1
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((NavBackStackEntry) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(NavBackStackEntry navBackStackEntry, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(navBackStackEntry, "it");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1215153185, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.ComposableSingletons$AssuranceNavHostKt.lambda-1.<anonymous> (AssuranceNavHost.kt:65)");
            }
            AssuranceStatusScreenKt.AssuranceStatusScreen(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$assurance_phoneRelease, reason: not valid java name */
    public final Function3<NavBackStackEntry, Composer, Integer, Unit> m45getLambda1$assurance_phoneRelease() {
        return f2lambda1;
    }
}
