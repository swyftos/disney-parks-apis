package com.disney.wdpro.facilityui.model;

import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/facilityui/model/FinderDetailShowTimeItem;", "Ljava/io/Serializable;", "<init>", "()V", "timeText", "", "getTimeText", "()Ljava/lang/String;", "setTimeText", "(Ljava/lang/String;)V", "isNextShowTime", "", "()Z", "setNextShowTime", "(Z)V", "isExpandShowTimeView", "setExpandShowTimeView", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class FinderDetailShowTimeItem implements Serializable {
    private boolean isExpandShowTimeView;
    private boolean isNextShowTime;
    private String timeText;

    public final String getTimeText() {
        return this.timeText;
    }

    /* JADX INFO: renamed from: isExpandShowTimeView, reason: from getter */
    public final boolean getIsExpandShowTimeView() {
        return this.isExpandShowTimeView;
    }

    /* JADX INFO: renamed from: isNextShowTime, reason: from getter */
    public final boolean getIsNextShowTime() {
        return this.isNextShowTime;
    }

    public final void setExpandShowTimeView(boolean z) {
        this.isExpandShowTimeView = z;
    }

    public final void setNextShowTime(boolean z) {
        this.isNextShowTime = z;
    }

    public final void setTimeText(String str) {
        this.timeText = str;
    }
}
