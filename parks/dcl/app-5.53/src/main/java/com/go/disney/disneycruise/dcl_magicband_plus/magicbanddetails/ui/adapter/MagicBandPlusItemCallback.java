package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.adapter;

import androidx.recyclerview.widget.DiffUtil;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.HawkeyeMagicBandPlusUiModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeMagicBandPlusAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/adapter/MagicBandPlusItemCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class MagicBandPlusItemCallback extends DiffUtil.ItemCallback<HawkeyeMagicBandPlusUiModel> {
    @Inject
    public MagicBandPlusItemCallback() {
    }

    public boolean areItemsTheSame(HawkeyeMagicBandPlusUiModel oldItem, HawkeyeMagicBandPlusUiModel newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(oldItem.getVid(), newItem.getVid());
    }

    public boolean areContentsTheSame(HawkeyeMagicBandPlusUiModel oldItem, HawkeyeMagicBandPlusUiModel newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return oldItem.hashCode() == newItem.hashCode();
    }
}
