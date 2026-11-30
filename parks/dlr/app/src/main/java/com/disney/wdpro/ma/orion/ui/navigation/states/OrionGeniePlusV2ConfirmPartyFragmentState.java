package com.disney.wdpro.ma.orion.ui.navigation.states;

import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.navigation.OrionChangePartyGO2NavData;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2Fragment;
import com.disney.wdpro.ma.support.navigation.MANavigationState;
import com.disney.wdpro.support.anim.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/states/OrionGeniePlusV2ConfirmPartyFragmentState;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationState;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/OrionChangePartyGO2NavData;", "config", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/OrionChangePartyGO2NavData;)V", "getScreen", "()Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/aligator/c;", "navigator", "", "navigate", "(Lcom/disney/wdpro/aligator/c;)V", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/OrionChangePartyGO2NavData;", "getConfig", "()Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/OrionChangePartyGO2NavData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusV2ConfirmPartyFragmentState implements MANavigationState<OrionNavigationScreenType> {
    public static final int $stable = 8;

    @NotNull
    private final OrionChangePartyGO2NavData config;

    public OrionGeniePlusV2ConfirmPartyFragmentState(@NotNull OrionChangePartyGO2NavData orionChangePartyGO2NavData) {
        Intrinsics.checkNotNullParameter(orionChangePartyGO2NavData, "config");
        this.config = orionChangePartyGO2NavData;
    }

    @NotNull
    public final OrionChangePartyGO2NavData getConfig() {
        return this.config;
    }

    public void navigate(@NotNull c navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        FragmentNavigationEntry.b bVarV = navigator.v(OrionConfirmPartyGO2Fragment.INSTANCE.create(this.config));
        if (this.config.getCustomAnimations() != null) {
            bVarV.withAnimations(new e());
        }
        bVarV.navigate();
    }

    public /* bridge */ boolean shouldExcludeFromNavHistory() {
        return super.shouldExcludeFromNavHistory();
    }

    @NotNull
    /* JADX INFO: renamed from: getScreen, reason: merged with bridge method [inline-methods] */
    public OrionNavigationScreenType m508getScreen() {
        return OrionNavigationScreenType.GENIE_PLUS_CONFIRM_PARTY_V2;
    }
}
