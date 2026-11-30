package com.disney.wdpro.tangram.support;

import android.view.View;
import com.disney.wdpro.tangram.config.model.BaseData;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/tangram/support/CellTrackHandle;", "", "onTrackHandle", "", "targetView", "Landroid/view/View;", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "eventType", "Lcom/disney/wdpro/tangram/support/TrackEventsSupport$TrackType;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface CellTrackHandle {
    boolean onTrackHandle(View targetView, BaseData baseData, TrackEventsSupport.TrackType eventType);
}
