package com.microblink.blinkcard.fragment.overlay;

import android.content.Context;
import com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardReticleOverlayStrings;
import java.util.HashMap;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class OverlayStringsBuilder<Self, Key> {
    private final HashMap IlIllIlIIl = new HashMap();
    private final Context llIIlIlIIl;

    public OverlayStringsBuilder(Context context) {
        this.llIIlIlIIl = context;
    }

    protected final String llIIlIlIIl(int i) {
        return this.llIIlIlIIl.getString(i);
    }

    protected final String llIIlIlIIl(Object obj) {
        return (String) this.IlIllIlIIl.get(obj);
    }

    protected final Object llIIlIlIIl(Object obj, String str) {
        if (str != null) {
            this.IlIllIlIIl.put(obj, str);
        }
        return (BlinkCardReticleOverlayStrings.Builder) this;
    }
}
