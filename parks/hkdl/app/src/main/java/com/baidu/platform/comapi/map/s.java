package com.baidu.platform.comapi.map;

import android.content.Context;
import android.view.SurfaceView;
import com.baidu.platform.comapi.util.EglConfigUtils;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class s {

    public enum a {
        OPENGL_ES,
        VULKAN,
        AUTO
    }

    public static r a(SurfaceView surfaceView, a aVar, boolean z, Context context) {
        e eVar = new e(surfaceView);
        eVar.a(3);
        int i = !z ? 0 : 4;
        try {
            if (EglConfigUtils.isSupportConfig(8, 8, 8, 8, 24, 8, z ? 1 : 0, i)) {
                eVar.a(8, 8, 8, 8, 24, 8, z ? 1 : 0, i);
            } else {
                eVar.a(true);
            }
        } catch (IllegalArgumentException unused) {
            eVar.a(true);
        }
        eVar.b(true);
        return eVar;
    }
}
