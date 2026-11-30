package com.disney.wdpro.media_player_lib.banner.controller;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.media_player_lib.R$id;
import com.disney.wdpro.media_player_lib.banner.BannerController;
import com.disney.wdpro.media_player_lib.banner.BaseBanner;
import com.disney.wdpro.media_player_lib.banner.adapter.BaseBannerAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class IndicatorController implements BannerController {
    private BaseBanner<?> banner;
    private final int layoutRes;
    private View view;

    public IndicatorController(int i) {
        this.layoutRes = i;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public View getControllerView() {
        return this.view;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onAttached(BaseBanner banner) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        this.banner = banner;
        BannerController.Companion companion = BannerController.Companion;
        View viewInflate = LayoutInflater.from(banner.getContext()).inflate(this.layoutRes, (ViewGroup) banner, true);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.view = companion.getRealView(viewInflate);
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onDetach() {
        super.onDetach();
        this.banner = null;
        this.view = null;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onIndicatorChanged(int i, int i2) {
        BaseBannerAdapter adapter;
        TextView textView;
        BaseBanner<?> baseBanner = this.banner;
        if (baseBanner == null || (adapter = baseBanner.getAdapter()) == null) {
            return;
        }
        int realPosition = adapter.getRealPosition(i);
        int realTotalCount = adapter.getRealTotalCount();
        View view = this.view;
        if (view == null || (textView = (TextView) view.findViewById(R$id.banner_indicator)) == null) {
            return;
        }
        textView.setText((realPosition + 1) + " / " + realTotalCount);
    }
}
