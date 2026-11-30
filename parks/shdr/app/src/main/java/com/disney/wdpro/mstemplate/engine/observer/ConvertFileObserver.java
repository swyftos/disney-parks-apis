package com.disney.wdpro.mstemplate.engine.observer;

import androidx.core.app.NotificationCompat;
import com.disney.wdpro.mstemplate.engine.util.IConvertManager;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001a\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/mstemplate/engine/observer/ConvertFileObserver;", "", "<init>", "()V", "onConvertProgress", "", NotificationCompat.CATEGORY_PROGRESS, "", "onConvertFinish", "convertParam", "Lcom/disney/wdpro/mstemplate/engine/util/IConvertManager$ConvertParam;", "convertSuccess", "", "onConvertCancel", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ConvertFileObserver {
    public void onConvertCancel() {
    }

    public void onConvertFinish(IConvertManager.ConvertParam convertParam, boolean convertSuccess) {
    }

    public void onConvertProgress(float progress) {
    }
}
