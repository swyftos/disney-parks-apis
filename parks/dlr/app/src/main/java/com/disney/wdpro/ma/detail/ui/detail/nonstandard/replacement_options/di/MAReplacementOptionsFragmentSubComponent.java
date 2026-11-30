package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.di;

import com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.MAReplacementOptionsFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/di/MAReplacementOptionsFragmentSubComponent;", "", "inject", "", "fragment", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsFragment;", "Builder", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public interface MAReplacementOptionsFragmentSubComponent {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/di/MAReplacementOptionsFragmentSubComponent$Builder;", "", "fragmentModule", "module", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/di/MAReplacementOptionsFragmentModule;", "build", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/di/MAReplacementOptionsFragmentSubComponent;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public interface Builder {
        @NotNull
        MAReplacementOptionsFragmentSubComponent build();

        @NotNull
        Builder fragmentModule(@NotNull MAReplacementOptionsFragmentModule module);
    }

    void inject(@NotNull MAReplacementOptionsFragment fragment);
}
