package com.disney.wdpro.dine.mvvm.specialrequests.adapter;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestsAdapter;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "map", "<init>", "(Ljava/util/Map;)V", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestsRecyclerModelWrapper;", "model", "", "updateModel", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestsRecyclerModelWrapper;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpecialRequestsAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialRequestsAdapter.kt\ncom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestsAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,28:1\n1#2:29\n*E\n"})
public final class SpecialRequestsAdapter extends com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpecialRequestsAdapter(@NotNull Map<Integer, ? extends com.disney.wdpro.commons.adapter.c<?, ?>> map) {
        super(map);
        Intrinsics.checkNotNullParameter(map, "map");
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void updateModel(@NotNull SpecialRequestsRecyclerModelWrapper model) {
        Intrinsics.checkNotNullParameter(model, "model");
        List<T> list = this.items;
        list.clear();
        DietaryRequestsHeaderDescriptionRecyclerModel dietaryRequestsHeaderDescriptionRecyclerModel = model.getDietaryRequestsHeaderDescriptionRecyclerModel();
        if (dietaryRequestsHeaderDescriptionRecyclerModel != null) {
            list.add(dietaryRequestsHeaderDescriptionRecyclerModel);
        }
        DietaryRequestsRecyclerModel dietaryRequestsRecyclerModel = model.getDietaryRequestsRecyclerModel();
        if (dietaryRequestsRecyclerModel != null) {
            list.add(dietaryRequestsRecyclerModel);
        }
        AccessibilityRequestsHeaderDescriptionRecyclerModel accessibilityRequestsHeaderDescriptionRecyclerModel = model.getAccessibilityRequestsHeaderDescriptionRecyclerModel();
        if (accessibilityRequestsHeaderDescriptionRecyclerModel != null) {
            list.add(accessibilityRequestsHeaderDescriptionRecyclerModel);
        }
        AccessibilityRequestsRecyclerModel accessibilityRequestsRecyclerModel = model.getAccessibilityRequestsRecyclerModel();
        if (accessibilityRequestsRecyclerModel != null) {
            list.add(accessibilityRequestsRecyclerModel);
        }
        list.add(model.getAboutSpecialRequestsRecyclerModel());
        list.add(model.getLearnMoreRecyclerModel());
        notifyDataSetChanged();
    }
}
