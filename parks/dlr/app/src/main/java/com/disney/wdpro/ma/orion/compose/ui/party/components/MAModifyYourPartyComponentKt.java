package com.disney.wdpro.ma.orion.compose.ui.party.components;

import com.disney.wdpro.ma.orion.compose.models.party.MAModifyYourPartyScreen;
import com.disney.wdpro.ma.orion.compose.ui.common.loader.OrionVistaLoaderComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.common.screen.BlankScreenComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.party.screen.MAAllNotEligibleScreenComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.party.screen.MANoTicketsAndPassesScreenComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.party.screen.MAPartySelectionScreenComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.party.screen.MAUnableToContinueScreenComposableKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import n1.b3;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\"\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen;", "screenData", "", "MAModifyYourPartyComponent", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen;Ln1/m;II)V", "", "LOADER_TAG", "Ljava/lang/String;", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class MAModifyYourPartyComponentKt {

    @NotNull
    private static final String LOADER_TAG = "MAModifyYourPartyLoader";

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void MAModifyYourPartyComponent(@Nullable final androidx.compose.ui.e eVar, @NotNull final MAModifyYourPartyScreen mAModifyYourPartyScreen, @Nullable n1.m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        int i3;
        Intrinsics.checkNotNullParameter(mAModifyYourPartyScreen, "screenData");
        n1.m mVarA = mVar.A(1099565130);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(mAModifyYourPartyScreen) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                eVar = androidx.compose.ui.e.a;
            }
            androidx.compose.ui.e eVar2 = eVar;
            if (n1.w.P()) {
                n1.w.Y(1099565130, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.party.components.MAModifyYourPartyComponent (MAModifyYourPartyComponent.kt:28)");
            }
            if ((mAModifyYourPartyScreen instanceof MAModifyYourPartyScreen.ContentNotYetRetrievedScreen) || (mAModifyYourPartyScreen instanceof MAModifyYourPartyScreen.GuestRetrievalFailedScreen)) {
                mVarA.s(120142369);
                BlankScreenComposableKt.BlankScreenComposable(mVarA, 0);
                mVarA.q();
            } else if (mAModifyYourPartyScreen instanceof MAModifyYourPartyScreen.LoadingScreen) {
                mVarA.s(-570495451);
                OrionVistaLoaderComposableKt.OrionVistaLoaderComposable(LOADER_TAG, "MAModifyYourPartyComponent", eVar2, ((MAModifyYourPartyScreen.LoadingScreen) mAModifyYourPartyScreen).getText(), null, null, null, null, mVarA, ((i3 << 6) & 896) | 54, 240);
                mVarA.q();
            } else if (mAModifyYourPartyScreen instanceof MAModifyYourPartyScreen.AllNotEligibleScreen) {
                mVarA.s(120153010);
                MAAllNotEligibleScreenComposableKt.MAAllNotEligibleScreenComposable(eVar2, (MAModifyYourPartyScreen.AllNotEligibleScreen) mAModifyYourPartyScreen, mVarA, i3 & 126, 0);
                mVarA.q();
            } else if (mAModifyYourPartyScreen instanceof MAModifyYourPartyScreen.PartySelectionScreen) {
                mVarA.s(120156466);
                MAPartySelectionScreenComposableKt.MAPartySelectionScreenComposable(eVar2, (MAModifyYourPartyScreen.PartySelectionScreen) mAModifyYourPartyScreen, mVarA, i3 & 126, 0);
                mVarA.q();
            } else if (mAModifyYourPartyScreen instanceof MAModifyYourPartyScreen.EmptyPartyScreen) {
                mVarA.s(120159796);
                MAUnableToContinueScreenComposableKt.MAUnableToContinueScreenComposable(eVar2, (MAModifyYourPartyScreen.EmptyPartyScreen) mAModifyYourPartyScreen, mVarA, i3 & 126, 0);
                mVarA.q();
            } else {
                if (!(mAModifyYourPartyScreen instanceof MAModifyYourPartyScreen.NoTicketAndPassesScreen)) {
                    mVarA.s(120139674);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(120163414);
                MANoTicketsAndPassesScreenComposableKt.MANoTicketsAndPassesScreenComposable(eVar2, (MAModifyYourPartyScreen.NoTicketAndPassesScreen) mAModifyYourPartyScreen, mVarA, i3 & 126, 0);
                mVarA.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar = eVar2;
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.s
                public final Object invoke(Object obj, Object obj2) {
                    return MAModifyYourPartyComponentKt.MAModifyYourPartyComponent$lambda$0(eVar, mAModifyYourPartyScreen, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MAModifyYourPartyComponent$lambda$0(androidx.compose.ui.e eVar, MAModifyYourPartyScreen mAModifyYourPartyScreen, int i, int i2, n1.m mVar, int i3) throws NoWhenBranchMatchedException {
        MAModifyYourPartyComponent(eVar, mAModifyYourPartyScreen, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
