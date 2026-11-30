package com.disney.wdpro.ma.orion.ui.navigation.states;

import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.navigation.OrionPartySelectionNavData;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.OrionPartySelectionFragment;
import com.disney.wdpro.ma.support.navigation.MANavigationState;
import com.disney.wdpro.support.anim.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/states/OrionPartySelectionFragmentState;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationState;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/navigation/OrionPartySelectionNavData;", "config", "", "withAnimations", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/navigation/OrionPartySelectionNavData;Z)V", "getScreen", "()Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/aligator/c;", "navigator", "", "navigate", "(Lcom/disney/wdpro/aligator/c;)V", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/navigation/OrionPartySelectionNavData;", "getConfig", "()Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/navigation/OrionPartySelectionNavData;", "Z", "getWithAnimations", "()Z", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPartySelectionFragmentState implements MANavigationState<OrionNavigationScreenType> {
    public static final int $stable = 8;

    @NotNull
    private final OrionPartySelectionNavData config;
    private final boolean withAnimations;

    public OrionPartySelectionFragmentState(@NotNull OrionPartySelectionNavData orionPartySelectionNavData, boolean z) {
        Intrinsics.checkNotNullParameter(orionPartySelectionNavData, "config");
        this.config = orionPartySelectionNavData;
        this.withAnimations = z;
    }

    @NotNull
    public final OrionPartySelectionNavData getConfig() {
        return this.config;
    }

    public final boolean getWithAnimations() {
        return this.withAnimations;
    }

    public void navigate(@NotNull c navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        FragmentNavigationEntry.b bVarV = navigator.v(OrionPartySelectionFragment.INSTANCE.createNewInstance(this.config));
        if (this.withAnimations) {
            bVarV = bVarV.withAnimations(new e());
        }
        bVarV.navigate();
    }

    public /* bridge */ boolean shouldExcludeFromNavHistory() {
        return super.shouldExcludeFromNavHistory();
    }

    @NotNull
    /* JADX INFO: renamed from: getScreen, reason: merged with bridge method [inline-methods] */
    public OrionNavigationScreenType m516getScreen() {
        return OrionNavigationScreenType.CHOOSE_PARTY;
    }

    public /* synthetic */ OrionPartySelectionFragmentState(OrionPartySelectionNavData orionPartySelectionNavData, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(orionPartySelectionNavData, (i & 2) != 0 ? true : z);
    }
}
