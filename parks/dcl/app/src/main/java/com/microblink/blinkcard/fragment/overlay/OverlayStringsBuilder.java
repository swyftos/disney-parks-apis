package com.microblink.blinkcard.fragment.overlay;

import android.content.Context;
import com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardReticleOverlayStrings;
import java.util.HashMap;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
