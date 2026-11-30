package com.disney.wdpro.ma.detail.ui.detail.di;

import com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.di.MAReplacementOptionsFragmentSubComponent;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/di/DetailsActivitySubComponent;", "", "getStandardDetailsFragmentSubComponentBuilder", "Lcom/disney/wdpro/ma/detail/ui/detail/di/MAStandardPassDetailsFragmentSubComponent$Builder;", "getNonStandardFragmentSubcomponentBuilder", "Lcom/disney/wdpro/ma/detail/ui/detail/di/MANonStandardPassDetailsFragmentSubComponent$Builder;", "getReplacementOptionsFragmentSubcomponentBuilder", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/di/MAReplacementOptionsFragmentSubComponent$Builder;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DetailsActivitySubComponent {
    MANonStandardPassDetailsFragmentSubComponent.Builder getNonStandardFragmentSubcomponentBuilder();

    MAReplacementOptionsFragmentSubComponent.Builder getReplacementOptionsFragmentSubcomponentBuilder();

    MAStandardPassDetailsFragmentSubComponent.Builder getStandardDetailsFragmentSubComponentBuilder();
}
