package com.disney.wdpro.eservices_ui.olci.ui.components;

import i1.ie;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Li1/ie;", "snackbarData", "", "CheckInErrorSnackBar", "(Li1/ie;Ln1/m;I)V", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInErrorSnackBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInErrorSnackBar.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInErrorSnackBarKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,19:1\n1282#2,6:20\n*S KotlinDebug\n*F\n+ 1 CheckInErrorSnackBar.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInErrorSnackBarKt\n*L\n15#1:20,6\n*E\n"})
public final class CheckInErrorSnackBarKt {
    public static final void CheckInErrorSnackBar(@NotNull final ie ieVar, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(ieVar, "snackbarData");
        n1.m mVarA = mVar.A(555448289);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(ieVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(555448289, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorSnackBar (CheckInErrorSnackBar.kt:10)");
            }
            String strB = ieVar.b().b();
            if (strB == null) {
                strB = "";
            }
            String str = strB;
            String message = ieVar.b().getMessage();
            boolean z = (i2 & 14) == 4;
            Object objN = mVarA.N();
            if (z || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.b2
                    public final Object invoke() {
                        return CheckInErrorSnackBarKt.CheckInErrorSnackBar$lambda$0$0(ieVar);
                    }
                };
                mVarA.G(objN);
            }
            CheckInErrorBannerKt.CheckInErrorBanner(str, null, message, (Function0) objN, "close warning", mVarA, 24576, 2);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.c2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInErrorSnackBarKt.CheckInErrorSnackBar$lambda$1(ieVar, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInErrorSnackBar$lambda$0$0(ie ieVar) {
        ieVar.a();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInErrorSnackBar$lambda$1(ie ieVar, int i, n1.m mVar, int i2) {
        CheckInErrorSnackBar(ieVar, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
