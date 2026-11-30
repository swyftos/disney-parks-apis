package com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components;

import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
public final class ComposableSingletons$MobileOrderMediaStoryScreenKt {

    @NotNull
    public static final ComposableSingletons$MobileOrderMediaStoryScreenKt INSTANCE = new ComposableSingletons$MobileOrderMediaStoryScreenKt();

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$1545464179 = v1.v.c(1545464179, false, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.c
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MobileOrderMediaStoryScreenKt.lambda_1545464179$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1545464179$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1545464179, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.ComposableSingletons$MobileOrderMediaStoryScreenKt.lambda$1545464179.<anonymous> (MobileOrderMediaStoryScreen.kt:259)");
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> getLambda$1545464179$opp_dine_ui_release() {
        return lambda$1545464179;
    }
}
