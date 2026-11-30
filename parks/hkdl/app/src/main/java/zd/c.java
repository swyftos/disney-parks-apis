package zd;

import android.content.Context;
import ie.l;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class c implements b {
    @Override // zd.b
    public a a(Context context) {
        return (context == null || l.f(context) != 0.0f) ? a.STANDARD_MOTION : a.REDUCED_MOTION;
    }
}
