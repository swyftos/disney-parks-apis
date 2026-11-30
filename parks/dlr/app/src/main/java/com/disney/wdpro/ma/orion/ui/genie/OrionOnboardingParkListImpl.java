package com.disney.wdpro.ma.orion.ui.genie;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie/OrionOnboardingParkListImpl;", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionOnboardingParkList;", "<init>", "()V", "parkList", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "setOrionParks", "", "parks", "getOrionParkList", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionOnboardingParkListImpl implements OrionOnboardingParkList {
    public static final int $stable = 8;

    @NotNull
    private List<OrionParkUiModel> parkList = CollectionsKt.emptyList();

    @Inject
    public OrionOnboardingParkListImpl() {
    }

    @Override // com.disney.wdpro.ma.orion.ui.genie.OrionOnboardingParkList
    @NotNull
    public List<OrionParkUiModel> getOrionParkList() {
        return this.parkList;
    }

    @Override // com.disney.wdpro.ma.orion.ui.genie.OrionOnboardingParkList
    public void setOrionParks(@NotNull List<OrionParkUiModel> parks) {
        Intrinsics.checkNotNullParameter(parks, "parks");
        this.parkList = parks;
    }
}
