package com.disney.wdpro.ma.das.ui.navigation.states;

import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.ma.das.ui.booking.primary_selection.navigation.DasPrimarySelectionNavData;
import com.disney.wdpro.ma.das.ui.booking.primary_selection.ui.DasPrimarySelectionFragment;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenType;
import com.disney.wdpro.ma.support.navigation.MANavigationState;
import com.disney.wdpro.support.anim.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/navigation/states/DasSelectPrimaryFragmentState;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationState;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenType;", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/navigation/DasPrimarySelectionNavData;", "navData", "", "withAnimation", "<init>", "(Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/navigation/DasPrimarySelectionNavData;Z)V", "getScreen", "()Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenType;", "Lcom/disney/wdpro/aligator/c;", "navigator", "", "navigate", "(Lcom/disney/wdpro/aligator/c;)V", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/navigation/DasPrimarySelectionNavData;", "Z", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DasSelectPrimaryFragmentState implements MANavigationState<DasNavigationScreenType> {
    public static final int $stable = 8;

    @NotNull
    private final DasPrimarySelectionNavData navData;
    private final boolean withAnimation;

    public DasSelectPrimaryFragmentState(@NotNull DasPrimarySelectionNavData dasPrimarySelectionNavData, boolean z) {
        Intrinsics.checkNotNullParameter(dasPrimarySelectionNavData, "navData");
        this.navData = dasPrimarySelectionNavData;
        this.withAnimation = z;
    }

    public void navigate(@NotNull c navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        FragmentNavigationEntry.b bVarV = navigator.v(DasPrimarySelectionFragment.INSTANCE.newInstance(this.navData));
        if (this.withAnimation) {
            bVarV.withAnimations(new e());
        }
        bVarV.navigate();
    }

    public /* bridge */ boolean shouldExcludeFromNavHistory() {
        return super.shouldExcludeFromNavHistory();
    }

    @NotNull
    /* JADX INFO: renamed from: getScreen, reason: merged with bridge method [inline-methods] */
    public DasNavigationScreenType m193getScreen() {
        return DasNavigationScreenType.SELECT_PRIMARY;
    }
}
