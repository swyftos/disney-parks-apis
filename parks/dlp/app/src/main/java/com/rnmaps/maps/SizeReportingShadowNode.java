package com.rnmaps.maps;

import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.UIViewOperationQueue;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
public class SizeReportingShadowNode extends LayoutShadowNode {
    public void onCollectExtraUpdates(UIViewOperationQueue uIViewOperationQueue) {
        super/*com.facebook.react.uimanager.ReactShadowNodeImpl*/.onCollectExtraUpdates(uIViewOperationQueue);
        HashMap map = new HashMap();
        map.put("width", Float.valueOf(getLayoutWidth()));
        map.put("height", Float.valueOf(getLayoutHeight()));
        uIViewOperationQueue.enqueueUpdateExtraData(getReactTag(), map);
    }
}
