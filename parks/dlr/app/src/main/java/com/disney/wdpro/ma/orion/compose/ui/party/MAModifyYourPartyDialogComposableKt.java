package com.disney.wdpro.ma.orion.compose.ui.party;

import com.disney.wdpro.ma.orion.compose.ui.party.MAModifyYourPartyDialogComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.review.alert_dialog.ExperienceExpiredModel;
import com.disney.wdpro.ma.orion.compose.ui.review.alert_dialog.OfferExpiredDialogKt;
import com.disney.wdpro.ma.orion.compose.ui.review.alert_dialog.ShowDialog;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/party/MAModifyYourPartyDialogState;", "dialogState", "", "MAModifyYourPartyDialogComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/party/MAModifyYourPartyDialogState;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class MAModifyYourPartyDialogComposableKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void MAModifyYourPartyDialogComposable(@Nullable final MAModifyYourPartyDialogState mAModifyYourPartyDialogState, @Nullable m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        m mVarA = mVar.A(-184704206);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? mVarA.changed(mAModifyYourPartyDialogState) : mVarA.P(mAModifyYourPartyDialogState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-184704206, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.party.MAModifyYourPartyDialogComposable (MAModifyYourPartyDialogComposable.kt:22)");
            }
            if (mAModifyYourPartyDialogState == null) {
                mVarA.s(-669776876);
            } else {
                mVarA.s(-669776875);
                if (mAModifyYourPartyDialogState instanceof MAModifyYourPartyDialogState.DialogWithDismiss) {
                    mVarA.s(564821174);
                    MAModifyYourPartyDialogState.DialogWithDismiss dialogWithDismiss = (MAModifyYourPartyDialogState.DialogWithDismiss) mAModifyYourPartyDialogState;
                    OfferExpiredDialogKt.ExperienceExpiredDialog(null, new ExperienceExpiredModel(dialogWithDismiss.getTitle(), dialogWithDismiss.getMessage(), dialogWithDismiss.getBtnText(), new ShowDialog(true), false, false, null, dialogWithDismiss.getOnBtnClick(), null, 368, null), mVarA, 0, 1);
                    mVarA.q();
                } else {
                    if (!Intrinsics.areEqual(mAModifyYourPartyDialogState, MAModifyYourPartyDialogState.NoDialog.INSTANCE)) {
                        mVarA.s(-1921444101);
                        mVarA.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA.s(565231180);
                    mVarA.q();
                }
            }
            mVarA.q();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: e00.b
                public final Object invoke(Object obj, Object obj2) {
                    return MAModifyYourPartyDialogComposableKt.MAModifyYourPartyDialogComposable$lambda$1(mAModifyYourPartyDialogState, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MAModifyYourPartyDialogComposable$lambda$1(MAModifyYourPartyDialogState mAModifyYourPartyDialogState, int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        MAModifyYourPartyDialogComposable(mAModifyYourPartyDialogState, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
