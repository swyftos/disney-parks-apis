package com.disney.wdpro.ma.orion.compose.ui.confirm;

import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.e;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAConfirmationImageLottieComposableKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAConfirmationImageLottieModel;", "confirmedImageLottieModel", "", "MAConfirmationImageLottieComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAConfirmationImageLottieModel;Ln1/m;II)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAConfirmationImageLottieComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAConfirmationImageLottieComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/confirm/MAConfirmationImageLottieComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,32:1\n113#2:33\n*S KotlinDebug\n*F\n+ 1 MAConfirmationImageLottieComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/confirm/MAConfirmationImageLottieComposableKt\n*L\n21#1:33\n*E\n"})
public final class MAConfirmationImageLottieComposableKt {
    public static final void MAConfirmationImageLottieComposable(@Nullable final e eVar, @NotNull final MAConfirmationImageLottieModel mAConfirmationImageLottieModel, @Nullable m mVar, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(mAConfirmationImageLottieModel, "confirmedImageLottieModel");
        m mVarA = mVar.A(-1802022691);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(mAConfirmationImageLottieModel) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                eVar = e.a;
            }
            if (w.P()) {
                w.Y(-1802022691, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.confirm.MAConfirmationImageLottieComposable (MAConfirmationImageLottieComposable.kt:16)");
            }
            MAAssetComposableKt.MAAssetComposable(i3.k(i3.h(eVar, 0.0f, 1, (Object) null), 0.0f, h.h(220), 1, (Object) null), mAConfirmationImageLottieModel.getImageAsset(), mAConfirmationImageLottieModel.getAccessibilityText(), x2.h.a.d(), mVarA, 3072, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: rz.d
                public final Object invoke(Object obj, Object obj2) {
                    return MAConfirmationImageLottieComposableKt.MAConfirmationImageLottieComposable$lambda$0(eVar, mAConfirmationImageLottieModel, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAConfirmationImageLottieComposable$lambda$0(e eVar, MAConfirmationImageLottieModel mAConfirmationImageLottieModel, int i, int i2, m mVar, int i3) {
        MAConfirmationImageLottieComposable(eVar, mAConfirmationImageLottieModel, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
