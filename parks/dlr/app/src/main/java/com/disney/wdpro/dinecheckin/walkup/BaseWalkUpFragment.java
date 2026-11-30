package com.disney.wdpro.dinecheckin.walkup;

import android.os.Bundle;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment;
import com.disney.wdpro.service.business.DestinationCode;
import javax.inject.Inject;
import jm.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\bR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/BaseWalkUpFragment;", "Lcom/disney/wdpro/dinecheckin/common/BaseDineCheckInFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "Lcom/disney/wdpro/aligator/c$b;", "navigationListener", "Lcom/disney/wdpro/aligator/c$b;", "getNavigationListener", "()Lcom/disney/wdpro/aligator/c$b;", "setNavigationListener", "(Lcom/disney/wdpro/aligator/c$b;)V", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "setNavigator", "(Lcom/disney/wdpro/aligator/c;)V", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/service/business/DestinationCode;", "getDestinationCode", "()Lcom/disney/wdpro/service/business/DestinationCode;", "setDestinationCode", "(Lcom/disney/wdpro/service/business/DestinationCode;)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseWalkUpFragment extends BaseDineCheckInFragment {
    public static final int $stable = 8;

    @Inject
    public DestinationCode destinationCode;

    @Inject
    public com.disney.wdpro.aligator.c.b navigationListener;

    @Nullable
    private com.disney.wdpro.aligator.c navigator;

    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void denied(@NotNull f fVar) {
        super.denied(fVar);
    }

    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void deniedPermanently(@NotNull f fVar) {
        super.deniedPermanently(fVar);
    }

    @NotNull
    public final DestinationCode getDestinationCode() {
        DestinationCode destinationCode = this.destinationCode;
        if (destinationCode != null) {
            return destinationCode;
        }
        Intrinsics.throwUninitializedPropertyAccessException("destinationCode");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.aligator.c.b getNavigationListener() {
        com.disney.wdpro.aligator.c.b bVar = this.navigationListener;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationListener");
        return null;
    }

    @Nullable
    protected final com.disney.wdpro.aligator.c getNavigator() {
        return this.navigator;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.navigator = new com.disney.wdpro.aligator.c(this, savedInstanceState, R.id.fragment_container, getNavigationListener());
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        com.disney.wdpro.aligator.c cVar = this.navigator;
        if (cVar != null) {
            cVar.s(outState);
        }
    }

    public final void setDestinationCode(@NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(destinationCode, "<set-?>");
        this.destinationCode = destinationCode;
    }

    public final void setNavigationListener(@NotNull com.disney.wdpro.aligator.c.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.navigationListener = bVar;
    }

    protected final void setNavigator(@Nullable com.disney.wdpro.aligator.c cVar) {
        this.navigator = cVar;
    }
}
