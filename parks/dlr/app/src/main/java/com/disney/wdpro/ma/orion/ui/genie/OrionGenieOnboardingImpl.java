package com.disney.wdpro.ma.orion.ui.genie;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboardingImpl;", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "orionOnboardingParkList", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionOnboardingParkList;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/genie/OrionOnboardingParkList;)V", "isOnboardedToday", "", "isParkOnboarded", "parkId", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGenieOnboarding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGenieOnboarding.kt\ncom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboardingImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n295#2,2:38\n1#3:40\n*S KotlinDebug\n*F\n+ 1 OrionGenieOnboarding.kt\ncom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboardingImpl\n*L\n29#1:38,2\n*E\n"})
public final class OrionGenieOnboardingImpl implements OrionGenieOnboarding {
    public static final int $stable = 8;

    @NotNull
    private final OrionOnboardingParkList orionOnboardingParkList;

    @Inject
    public OrionGenieOnboardingImpl(@NotNull OrionOnboardingParkList orionOnboardingParkList) {
        Intrinsics.checkNotNullParameter(orionOnboardingParkList, "orionOnboardingParkList");
        this.orionOnboardingParkList = orionOnboardingParkList;
    }

    @Override // com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding
    public boolean isOnboardedToday() {
        Object next;
        Iterator<T> it = this.orionOnboardingParkList.getOrionParkList().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((OrionParkUiModel) next).isOnboarded());
        OrionParkUiModel orionParkUiModel = (OrionParkUiModel) next;
        if (orionParkUiModel != null) {
            return orionParkUiModel.isOnboardedToday();
        }
        return false;
    }

    @Override // com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding
    public boolean isParkOnboarded(@NotNull String parkId) {
        Object obj;
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Iterator<T> it = this.orionOnboardingParkList.getOrionParkList().iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((OrionParkUiModel) next).getParkId(), StringsKt.substringBefore$default(parkId, ";", (String) null, 2, (Object) null))) {
                obj = next;
                break;
            }
        }
        OrionParkUiModel orionParkUiModel = (OrionParkUiModel) obj;
        if (orionParkUiModel != null) {
            return orionParkUiModel.isOnboarded();
        }
        return false;
    }
}
