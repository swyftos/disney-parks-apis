package co.ujet.android.commons.libs.graffiti.decoder;

import kotlin.Metadata;

/* JADX INFO: compiled from: DecodeOptions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004R\u001e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\f"}, d2 = {"Lco/ujet/android/commons/libs/graffiti/decoder/DecodeOptions;", "", "()V", "<set-?>", "", "resizeHeight", "getResizeHeight", "()I", "resizeWidth", "getResizeWidth", "setResize", "", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DecodeOptions {
    private int resizeHeight;
    private int resizeWidth;

    public final int getResizeWidth() {
        return this.resizeWidth;
    }

    public final int getResizeHeight() {
        return this.resizeHeight;
    }

    public final void setResize(int resizeWidth, int resizeHeight) {
        this.resizeWidth = resizeWidth;
        this.resizeHeight = resizeHeight;
    }
}
