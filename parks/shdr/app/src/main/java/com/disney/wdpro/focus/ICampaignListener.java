package com.disney.wdpro.focus;

import android.app.Activity;
import android.content.Context;
import com.disney.wdpro.popup.model.CampaignInfo;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface ICampaignListener {
    void onCampaignClick(Activity activity, String str, String str2, Map map);

    void onCampaignFailed(Context context, CampaignInfo campaignInfo);

    void onCampaignStart(Activity activity, CampaignInfo campaignInfo);
}
