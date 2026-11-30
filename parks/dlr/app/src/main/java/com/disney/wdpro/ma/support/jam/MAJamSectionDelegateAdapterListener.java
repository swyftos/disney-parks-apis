package com.disney.wdpro.ma.support.jam;

import com.disney.wdpro.ma.support.jam.models.MAJamConflictResolution;
import com.disney.wdpro.ma.support.jam.models.MAJamSection;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0016\u0010\t\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapterListener;", "GuestModelType", "", "onResolveButtonClicked", "", "section", "Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;", "resolution", "Lcom/disney/wdpro/ma/support/jam/models/MAJamConflictResolution;", "onRemoveSectionClicked", "ma-jam_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAJamSectionDelegateAdapterListener<GuestModelType> {
    void onRemoveSectionClicked(@NotNull MAJamSection<? extends GuestModelType> section);

    void onResolveButtonClicked(@NotNull MAJamSection<? extends GuestModelType> section, @NotNull MAJamConflictResolution resolution);
}
