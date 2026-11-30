package com.disney.wdpro.ma.das.ui.navigation.states;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.ma.das.ui.booking.legal.DasLegalFragment;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenType;
import com.disney.wdpro.ma.support.navigation.MANavigationState;
import com.disney.wdpro.support.anim.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/navigation/states/DasImportantDetailsState;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationState;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenType;", "<init>", "()V", "getScreen", "()Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenType;", "Lcom/disney/wdpro/aligator/c;", "navigator", "", "navigate", "(Lcom/disney/wdpro/aligator/c;)V", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DasImportantDetailsState implements MANavigationState<DasNavigationScreenType> {
    public static final int $stable = 0;

    public void navigate(@NotNull c navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        navigator.v(new DasLegalFragment()).withAnimations(new e()).navigate();
    }

    public /* bridge */ boolean shouldExcludeFromNavHistory() {
        return super.shouldExcludeFromNavHistory();
    }

    @NotNull
    /* JADX INFO: renamed from: getScreen, reason: merged with bridge method [inline-methods] */
    public DasNavigationScreenType m190getScreen() {
        return DasNavigationScreenType.IMPORTANT_DETAILS;
    }
}
