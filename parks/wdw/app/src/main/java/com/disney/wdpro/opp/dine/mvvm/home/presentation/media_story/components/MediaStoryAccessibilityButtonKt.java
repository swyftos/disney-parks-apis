package com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components;

import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a7\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/e;", "modifier", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "text", "Lkotlin/Function0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onClick", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "enabled", "MediaStoryAccessibilityButton", "(Landroidx/compose/ui/e;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZLn1/m;II)V", "MediaStoryAccessibilityButtonPreview", "(Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaStoryAccessibilityButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaStoryAccessibilityButton.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MediaStoryAccessibilityButtonKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,61:1\n113#2:62\n113#2:63\n113#2:70\n113#2:71\n1282#3,6:64\n1282#3,6:72\n*S KotlinDebug\n*F\n+ 1 MediaStoryAccessibilityButton.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MediaStoryAccessibilityButtonKt\n*L\n33#1:62\n36#1:63\n45#1:70\n46#1:71\n58#1:64,6\n48#1:72,6\n*E\n"})
public final class MediaStoryAccessibilityButtonKt {
    public static final void MediaStoryAccessibilityButton(@Nullable androidx.compose.ui.e eVar, @NotNull final String str, @NotNull final Function0<Unit> function0, final boolean z, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        final androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        n1.m mVarA = mVar.A(-1775663707);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.t(z) ? 2048 : 1024;
        }
        if (mVarA.e((i3 & 1171) != 1170, i3 & 1)) {
            androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-1775663707, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryAccessibilityButton (MediaStoryAccessibilityButton.kt:30)");
            }
            float f = 0;
            eVar3 = eVar4;
            c1.j0.h(function0, p2.n(eVar4, x3.h.h(f)), z, (f0.m) null, (c1.g0) null, (x1) null, (androidx.compose.foundation.t) null, (c1.e0) null, p2.e(x3.h.h(f)), v1.v.e(-1790143864, true, new Function3() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.g
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MediaStoryAccessibilityButtonKt.MediaStoryAccessibilityButton$lambda$0(str, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, ((i3 >> 6) & 14) | 905969664 | ((i3 >> 3) & 896), 248);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.h
                public final Object invoke(Object obj, Object obj2) {
                    return MediaStoryAccessibilityButtonKt.MediaStoryAccessibilityButton$lambda$1(eVar3, str, function0, z, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaStoryAccessibilityButton$lambda$0(String str, f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$TextButton");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1790143864, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryAccessibilityButton.<anonymous> (MediaStoryAccessibilityButton.kt:37)");
            }
            n3.e0 e0VarB = n3.e0.b.b();
            g3 g3VarA = nq.b.a();
            long jI = x3.w.i(20);
            androidx.compose.ui.graphics.i0.a aVar = androidx.compose.ui.graphics.i0.b;
            long jA = aVar.a();
            androidx.compose.ui.e eVarC = androidx.compose.foundation.h.c(f2.m.b(p2.n(androidx.compose.ui.e.a, x3.h.h(16)), x3.h.h(10), (x1) null, false, 0L, 0L, 30, (Object) null), aVar.k(), o0.h.a(100));
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.d
                    public final Object invoke(Object obj) {
                        return MediaStoryAccessibilityButtonKt.MediaStoryAccessibilityButton$lambda$0$0$0((g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            oa.l(str, g3.u.c(eVarC, (Function1) objN), jA, jI, (n3.z) null, e0VarB, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3VarA, mVar, 200064, 0, 65488);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaStoryAccessibilityButton$lambda$0$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaStoryAccessibilityButton$lambda$1(androidx.compose.ui.e eVar, String str, Function0 function0, boolean z, int i, int i2, n1.m mVar, int i3) {
        MediaStoryAccessibilityButton(eVar, str, function0, z, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MediaStoryAccessibilityButtonPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(215691883);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(215691883, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryAccessibilityButtonPreview (MediaStoryAccessibilityButton.kt:54)");
            }
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.e
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            MediaStoryAccessibilityButton(null, "<", (Function0) objN, true, mVarA, 3504, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.f
                public final Object invoke(Object obj, Object obj2) {
                    return MediaStoryAccessibilityButtonKt.MediaStoryAccessibilityButtonPreview$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaStoryAccessibilityButtonPreview$lambda$1(int i, n1.m mVar, int i2) {
        MediaStoryAccessibilityButtonPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
