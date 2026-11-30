package com.disney.wdpro.glimmer.di;

import com.disney.wdpro.glimmer.ui.binding.GlimmerBindingTicketsActivity;
import com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity;
import com.disney.wdpro.glimmer.widget.CustomVideoPlayView;
import com.disney.wdpro.glimmer.widget.GlimmerEntryView;
import com.disney.wdpro.glimmer.widget.GlimmerSeekBarControlView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface GlimmerComponent {
    void inject(GlimmerBindingTicketsActivity glimmerBindingTicketsActivity);

    void inject(GlimmerMainActivity glimmerMainActivity);

    void inject(CustomVideoPlayView customVideoPlayView);

    void inject(GlimmerEntryView glimmerEntryView);

    void inject(GlimmerSeekBarControlView glimmerSeekBarControlView);
}
