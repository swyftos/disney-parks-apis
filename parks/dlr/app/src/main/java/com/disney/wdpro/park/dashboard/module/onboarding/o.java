package com.disney.wdpro.park.dashboard.module.onboarding;

import com.disney.wdpro.support.dashboard.OnboardingItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/park/dashboard/module/onboarding/o;", "Lcom/disney/wdpro/park/dashboard/module/onboarding/h;", "Lcom/disney/wdpro/park/dashboard/module/onboarding/b;", "cardModel", "Lcom/disney/wdpro/park/dashboard/module/onboarding/p;", "permissionModel", "Lcom/disney/wdpro/park/dashboard/module/onboarding/j;", "textModel", "", "startOptedIn", "Lcom/disney/wdpro/park/dashboard/module/onboarding/c;", "source", "<init>", "(Lcom/disney/wdpro/park/dashboard/module/onboarding/b;Lcom/disney/wdpro/park/dashboard/module/onboarding/p;Lcom/disney/wdpro/park/dashboard/module/onboarding/j;ZLcom/disney/wdpro/park/dashboard/module/onboarding/c;)V", "f", "()Z", "Lcom/disney/wdpro/support/dashboard/OnboardingItem;", "c", "()Lcom/disney/wdpro/support/dashboard/OnboardingItem;", "Lcom/disney/wdpro/park/dashboard/module/onboarding/b;", "Lcom/disney/wdpro/park/dashboard/module/onboarding/p;", "Lcom/disney/wdpro/park/dashboard/module/onboarding/j;", "Z", "Lcom/disney/wdpro/park/dashboard/module/onboarding/c;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class o extends h {
    public static final int $stable = 8;

    @NotNull
    private final CardModel cardModel;

    @NotNull
    private final PermissionModel permissionModel;

    @NotNull
    private final c source;
    private final boolean startOptedIn;

    @NotNull
    private final GuestStageTextModel textModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(@NotNull CardModel cardModel, @NotNull PermissionModel permissionModel, @NotNull GuestStageTextModel guestStageTextModel, boolean z, @NotNull c cVar) {
        super(cardModel, permissionModel, guestStageTextModel);
        Intrinsics.checkNotNullParameter(cardModel, "cardModel");
        Intrinsics.checkNotNullParameter(permissionModel, "permissionModel");
        Intrinsics.checkNotNullParameter(guestStageTextModel, "textModel");
        Intrinsics.checkNotNullParameter(cVar, "source");
        this.cardModel = cardModel;
        this.permissionModel = permissionModel;
        this.textModel = guestStageTextModel;
        this.startOptedIn = z;
        this.source = cVar;
    }

    @Override // com.disney.wdpro.park.dashboard.module.onboarding.h
    @NotNull
    public OnboardingItem c() {
        return d(this.source.get_isOptedIn());
    }

    @Override // com.disney.wdpro.park.dashboard.module.onboarding.h
    public boolean f() {
        return this.source.get_isEnabled() && !this.startOptedIn;
    }
}
