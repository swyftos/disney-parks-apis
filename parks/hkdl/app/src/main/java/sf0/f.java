package sf0;

import android.content.Context;
import com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardReticleOverlayStrings;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class f<Self, Key> {
    private final Context a;
    private final HashMap b = new HashMap();

    public f(Context context) {
        this.a = context;
    }

    protected final Object a(Object obj, String str) {
        if (str != null) {
            this.b.put(obj, str);
        }
        return (BlinkCardReticleOverlayStrings.b) this;
    }

    protected final String b(int i) {
        return this.a.getString(i);
    }

    protected final String c(Object obj) {
        return (String) this.b.get(obj);
    }
}
