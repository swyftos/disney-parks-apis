package com.disney.wdpro.ma.orion.compose.ui.terms_and_conditions;

import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MAErrorBannerComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.legal_policy.OrionLegalDetailsComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.legal_policy.OrionLegalPolicyUiModel;
import com.disney.wdpro.ma.orion.compose.ui.terms_and_conditions.OrionTermsAndConditionsComposableKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/OrionTermsAndConditionsUiState;", "state", "", "OrionTermsAndConditionsComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/OrionTermsAndConditionsUiState;Ln1/m;I)V", "Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/OrionTermsAndConditionsUiState$ContentRetrieved;", "TermsAndConditionsComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/OrionTermsAndConditionsUiState$ContentRetrieved;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionTermsAndConditionsComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTermsAndConditionsComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/OrionTermsAndConditionsComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,55:1\n1282#2,6:56\n*S KotlinDebug\n*F\n+ 1 OrionTermsAndConditionsComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/OrionTermsAndConditionsComposableKt\n*L\n51#1:56,6\n*E\n"})
public final class OrionTermsAndConditionsComposableKt {
    public static final void OrionTermsAndConditionsComposable(@Nullable final OrionTermsAndConditionsUiState orionTermsAndConditionsUiState, @Nullable m mVar, final int i) {
        int i2;
        m mVarA = mVar.A(515259198);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(orionTermsAndConditionsUiState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(515259198, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.terms_and_conditions.OrionTermsAndConditionsComposable (OrionTermsAndConditionsComposable.kt:30)");
            }
            if (Intrinsics.areEqual(orionTermsAndConditionsUiState, OrionTermsAndConditionsUiState.Initialized.INSTANCE)) {
                mVarA.s(-126220254);
                mVarA.q();
            } else if (orionTermsAndConditionsUiState instanceof OrionTermsAndConditionsUiState.ContentRetrieved) {
                mVarA.s(-126184511);
                TermsAndConditionsComposable((OrionTermsAndConditionsUiState.ContentRetrieved) orionTermsAndConditionsUiState, mVarA, i2 & 14);
                mVarA.q();
            } else if (orionTermsAndConditionsUiState instanceof OrionTermsAndConditionsUiState.Error) {
                mVarA.s(-126093774);
                MAErrorBannerComposableKt.MAErrorBannerComposable(((OrionTermsAndConditionsUiState.Error) orionTermsAndConditionsUiState).getErrorBannerConfig(), (e) null, mVarA, MABannerConfig.$stable, 2);
                mVarA.q();
            } else {
                mVarA.s(-125935550);
                mVarA.q();
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: m00.c
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTermsAndConditionsComposableKt.OrionTermsAndConditionsComposable$lambda$0(orionTermsAndConditionsUiState, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTermsAndConditionsComposable$lambda$0(OrionTermsAndConditionsUiState orionTermsAndConditionsUiState, int i, m mVar, int i2) {
        OrionTermsAndConditionsComposable(orionTermsAndConditionsUiState, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void TermsAndConditionsComposable(final OrionTermsAndConditionsUiState.ContentRetrieved contentRetrieved, m mVar, final int i) {
        int i2;
        m mVarA = mVar.A(-1076528202);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(contentRetrieved) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-1076528202, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.terms_and_conditions.TermsAndConditionsComposable (OrionTermsAndConditionsComposable.kt:47)");
            }
            OrionLegalPolicyUiModel screenContent = contentRetrieved.getScreenContent();
            boolean zP = mVarA.P(contentRetrieved);
            Object objN = mVarA.N();
            if (zP || objN == m.a.a()) {
                objN = new Function0() { // from class: m00.a
                    public final Object invoke() {
                        return OrionTermsAndConditionsComposableKt.TermsAndConditionsComposable$lambda$0$0(contentRetrieved);
                    }
                };
                mVarA.G(objN);
            }
            OrionLegalDetailsComposableKt.m303OrionLegalDetailsBottomSheetComposableww6aTOc(null, screenContent, (Function0) objN, i0.b.i(), mVarA, 3072, 1);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: m00.b
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTermsAndConditionsComposableKt.TermsAndConditionsComposable$lambda$1(contentRetrieved, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TermsAndConditionsComposable$lambda$0$0(OrionTermsAndConditionsUiState.ContentRetrieved contentRetrieved) {
        Function0<Unit> onModalDismissed = contentRetrieved.getOnModalDismissed();
        if (onModalDismissed != null) {
            onModalDismissed.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TermsAndConditionsComposable$lambda$1(OrionTermsAndConditionsUiState.ContentRetrieved contentRetrieved, int i, m mVar, int i2) {
        TermsAndConditionsComposable(contentRetrieved, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
