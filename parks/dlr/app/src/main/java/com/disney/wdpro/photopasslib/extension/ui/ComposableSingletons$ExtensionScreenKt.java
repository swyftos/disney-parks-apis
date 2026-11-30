package com.disney.wdpro.photopasslib.extension.ui;

import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.graphics.i0;
import com.disney.wdpro.photopass.services.dto.CBAnalytics;
import com.disney.wdpro.photopass.services.dto.CBLinkedText;
import com.disney.wdpro.photopass.services.model.ExtensionEligibility;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import i1.p7;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtensionScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtensionScreen.kt\ncom/disney/wdpro/photopasslib/extension/ui/ComposableSingletons$ExtensionScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,377:1\n1282#2,6:378\n1282#2,6:384\n1282#2,6:390\n1282#2,6:396\n*S KotlinDebug\n*F\n+ 1 ExtensionScreen.kt\ncom/disney/wdpro/photopasslib/extension/ui/ComposableSingletons$ExtensionScreenKt\n*L\n370#1:378,6\n371#1:384,6\n372#1:390,6\n373#1:396,6\n*E\n"})
public final class ComposableSingletons$ExtensionScreenKt {

    @NotNull
    public static final ComposableSingletons$ExtensionScreenKt INSTANCE = new ComposableSingletons$ExtensionScreenKt();

    /* JADX INFO: renamed from: lambda$-1663126487, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f0lambda$1663126487 = v1.v.c(-1663126487, false, new Function2() { // from class: com.disney.wdpro.photopasslib.extension.ui.e
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$ExtensionScreenKt.lambda__1663126487$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$609829783 = v1.v.c(609829783, false, new Function2() { // from class: com.disney.wdpro.photopasslib.extension.ui.f
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$ExtensionScreenKt.lambda_609829783$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit lambda_609829783$lambda$0(n1.m mVar, int i) throws NoWhenBranchMatchedException {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(609829783, i, -1, "com.disney.wdpro.photopasslib.extension.ui.ComposableSingletons$ExtensionScreenKt.lambda$609829783.<anonymous> (ExtensionScreen.kt:357)");
            }
            ExtensionScreenUiData extensionScreenUiData = new ExtensionScreenUiData(CollectionsKt.emptyList(), "Error", "Disney PhotoPass photos expire 45 days after the photo was taken.", null, "Photo Extension", "Success!");
            com.disney.wdpro.photopasscommons.ext.m.c cVar = new com.disney.wdpro.photopasscommons.ext.m.c(new ExtensionEligibility(true, true));
            Object objN = mVar.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.extension.ui.a
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.extension.ui.b
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$ExtensionScreenKt.lambda_609829783$lambda$0$1$0((CBAnalytics) obj);
                    }
                };
                mVar.G(objN2);
            }
            Function1 function1 = (Function1) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.photopasslib.extension.ui.c
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$ExtensionScreenKt.lambda_609829783$lambda$0$2$0((CBLinkedText) obj);
                    }
                };
                mVar.G(objN3);
            }
            Function1 function2 = (Function1) objN3;
            Object objN4 = mVar.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.extension.ui.d
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$ExtensionScreenKt.lambda_609829783$lambda$0$3$0((ExtensionEligibility) obj);
                    }
                };
                mVar.G(objN4);
            }
            ExtensionScreenKt.ExtensionScreen(extensionScreenUiData, cVar, null, "Photo Extension", function0, function1, function2, (Function1) objN4, null, mVar, 14380416, 256);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_609829783$lambda$0$1$0(CBAnalytics cBAnalytics) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_609829783$lambda$0$2$0(CBLinkedText cBLinkedText) {
        Intrinsics.checkNotNullParameter(cBLinkedText, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair lambda_609829783$lambda$0$3$0(ExtensionEligibility extensionEligibility) {
        Intrinsics.checkNotNullParameter(extensionEligibility, "<unused var>");
        return TuplesKt.to((Object) null, ExtensionButtonState.ENABLED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1663126487$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1663126487, i, -1, "com.disney.wdpro.photopasslib.extension.ui.ComposableSingletons$ExtensionScreenKt.lambda$-1663126487.<anonymous> (ExtensionScreen.kt:124)");
            }
            p7.d(e3.d.c(R.drawable.ic_close_helper_title, mVar, 0), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.extension_navigation_close_button, mVar, 0)), i3.r(androidx.compose.ui.e.a, e3.e.a(R.dimen.pp_toolbar_close_icon_size, mVar, 0)), i0.b.j(), mVar, 3072, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-1663126487$photopass_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m217getLambda$1663126487$photopass_release() {
        return f0lambda$1663126487;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> getLambda$609829783$photopass_release() {
        return lambda$609829783;
    }
}
