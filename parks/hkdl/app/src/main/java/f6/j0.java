package f6;

import android.os.Handler;
import androidx.media3.exoplayer.h2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface j0 {
    h2[] createRenderers(Handler handler, c7.k0 k0Var, h6.u uVar, b7.h hVar, r6.b bVar);

    default h2 createSecondaryRenderer(h2 h2Var, Handler handler, c7.k0 k0Var, h6.u uVar, b7.h hVar, r6.b bVar) {
        return null;
    }
}
