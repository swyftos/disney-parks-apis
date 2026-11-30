package com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components;

import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
public final class ComposableSingletons$MediaStoryAccessibilityNavigationKt {

    @NotNull
    public static final ComposableSingletons$MediaStoryAccessibilityNavigationKt INSTANCE = new ComposableSingletons$MediaStoryAccessibilityNavigationKt();

    /* JADX INFO: renamed from: lambda$-1107693731, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f4lambda$1107693731 = v1.v.c(-1107693731, false, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.a
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MediaStoryAccessibilityNavigationKt.lambda__1107693731$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-542049215, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f5lambda$542049215 = v1.v.c(-542049215, false, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.b
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MediaStoryAccessibilityNavigationKt.lambda__542049215$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1107693731$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1107693731, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.ComposableSingletons$MediaStoryAccessibilityNavigationKt.lambda$-1107693731.<anonymous> (MediaStoryAccessibilityNavigation.kt:71)");
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__542049215$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-542049215, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.ComposableSingletons$MediaStoryAccessibilityNavigationKt.lambda$-542049215.<anonymous> (MediaStoryAccessibilityNavigation.kt:90)");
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
    /* JADX INFO: renamed from: getLambda$-1107693731$opp_dine_ui_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m185getLambda$1107693731$opp_dine_ui_release() {
        return f4lambda$1107693731;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-542049215$opp_dine_ui_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m186getLambda$542049215$opp_dine_ui_release() {
        return f5lambda$542049215;
    }
}
