package com.disney.wdpro.park.dashboard.module.onboarding;

import com.disney.wdpro.support.dashboard.OnboardingItem;
import com.disney.wdpro.support.dashboard.module.onboarding.ClientCardSource;
import com.disney.wdpro.support.dashboard.module.onboarding.GuestStage;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/park/dashboard/module/onboarding/k;", "Lcom/disney/wdpro/park/dashboard/module/onboarding/o;", "Lcom/disney/wdpro/park/dashboard/module/onboarding/b;", "cardModel", "Lcom/disney/wdpro/park/dashboard/module/onboarding/p;", "permissionModel", "Lcom/disney/wdpro/park/dashboard/module/onboarding/j;", "textModel", "", "startOptedIn", "Lcom/disney/wdpro/park/dashboard/module/onboarding/c;", "source", com.disney.wdpro.park.analytics.a.ON_PROPERTY, "", "startSubLevel", "<init>", "(Lcom/disney/wdpro/park/dashboard/module/onboarding/b;Lcom/disney/wdpro/park/dashboard/module/onboarding/p;Lcom/disney/wdpro/park/dashboard/module/onboarding/j;ZLcom/disney/wdpro/park/dashboard/module/onboarding/c;ZI)V", "i", "()Z", "j", "k", "f", "Lcom/disney/wdpro/support/dashboard/OnboardingItem;", "c", "()Lcom/disney/wdpro/support/dashboard/OnboardingItem;", "Lcom/disney/wdpro/park/dashboard/module/onboarding/b;", "Lcom/disney/wdpro/park/dashboard/module/onboarding/p;", "Lcom/disney/wdpro/park/dashboard/module/onboarding/j;", "Z", "Lcom/disney/wdpro/park/dashboard/module/onboarding/c;", "I", "Lcom/disney/wdpro/park/dashboard/module/onboarding/client/e;", "locationSource", "Lcom/disney/wdpro/park/dashboard/module/onboarding/client/e;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocationCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationCard.kt\ncom/disney/wdpro/park/dashboard/module/onboarding/LocationCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,87:1\n295#2,2:88\n1#3:90\n*S KotlinDebug\n*F\n+ 1 LocationCard.kt\ncom/disney/wdpro/park/dashboard/module/onboarding/LocationCard\n*L\n74#1:88,2\n*E\n"})
public final class k extends o {
    public static final int $stable = 8;

    @NotNull
    private final CardModel cardModel;

    @NotNull
    private final com.disney.wdpro.park.dashboard.module.onboarding.client.e locationSource;
    private final boolean onProperty;

    @NotNull
    private final PermissionModel permissionModel;

    @NotNull
    private final c source;
    private final boolean startOptedIn;
    private final int startSubLevel;

    @NotNull
    private final GuestStageTextModel textModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(@NotNull CardModel cardModel, @NotNull PermissionModel permissionModel, @NotNull GuestStageTextModel guestStageTextModel, boolean z, @NotNull c cVar, boolean z2, int i) {
        super(cardModel, permissionModel, guestStageTextModel, z, cVar);
        Intrinsics.checkNotNullParameter(cardModel, "cardModel");
        Intrinsics.checkNotNullParameter(permissionModel, "permissionModel");
        Intrinsics.checkNotNullParameter(guestStageTextModel, "textModel");
        Intrinsics.checkNotNullParameter(cVar, "source");
        this.cardModel = cardModel;
        this.permissionModel = permissionModel;
        this.textModel = guestStageTextModel;
        this.startOptedIn = z;
        this.source = cVar;
        this.onProperty = z2;
        this.startSubLevel = i;
        ClientCardSource clientCardSource = cVar.getClientCardSource();
        Intrinsics.checkNotNull(clientCardSource, "null cannot be cast to non-null type com.disney.wdpro.park.dashboard.module.onboarding.client.LocationSource");
        this.locationSource = (com.disney.wdpro.park.dashboard.module.onboarding.client.e) clientCardSource;
    }

    private final boolean i() {
        return GuestStage.valueOf(this.textModel.getGuestStage()) == GuestStage.DURING_VISIT && this.onProperty;
    }

    private final boolean j() {
        return this.locationSource.b() > this.startSubLevel;
    }

    private final boolean k() {
        if (i()) {
            return this.startSubLevel == 2;
        }
        return this.startSubLevel >= 1;
    }

    @Override // com.disney.wdpro.park.dashboard.module.onboarding.o, com.disney.wdpro.park.dashboard.module.onboarding.h
    @NotNull
    public OnboardingItem c() {
        Object next;
        if (i() && this.startSubLevel == 1) {
            Iterator<T> it = this.permissionModel.e().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((GuestStageTextModel) next).getGuestStage(), l.VISIT_LOCATION_BACKGROUND));
            GuestStageTextModel guestStageTextModel = (GuestStageTextModel) next;
            if (guestStageTextModel != null) {
                super.h(guestStageTextModel);
            }
        }
        j();
        return super.d(j());
    }

    @Override // com.disney.wdpro.park.dashboard.module.onboarding.o, com.disney.wdpro.park.dashboard.module.onboarding.h
    public boolean f() {
        return this.source.get_isEnabled() && !k();
    }
}
