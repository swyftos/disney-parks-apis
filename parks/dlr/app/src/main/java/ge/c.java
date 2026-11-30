package ge;

import android.content.Context;
import pe.l;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class c implements b {
    @Override // ge.b
    public a a(Context context) {
        return (context == null || l.f(context) != 0.0f) ? a.STANDARD_MOTION : a.REDUCED_MOTION;
    }
}
