package com.disney.wdpro.facility.repository;

import com.disney.wdpro.facility.model.DynamicActionSheetItem;
import java.util.List;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface DynamicActionSheetRepository {
    @Nonnull
    List<DynamicActionSheetItem> getItems();
}
