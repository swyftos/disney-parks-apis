package com.renderheads.AVPro.Video;

import android.os.Handler;
import androidx.media3.exoplayer.h2;
import b7.h;
import b7.i;
import c7.k0;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import f6.j0;
import h6.u;
import h6.v;
import r6.b;
import vk0.e;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class RenderersFactory_Opus implements j0 {
    private final j0 m_RenderersFactory;
    private final v m_Sink;

    public RenderersFactory_Opus(v vVar, j0 j0Var) {
        this.m_Sink = vVar;
        this.m_RenderersFactory = j0Var;
    }

    private String GetTrackTypeName(int i) {
        switch (i) {
            case OTResponseCode.NOT_INITIALIZED /* -2 */:
                return "TRACK_TYPE_NONE";
            case -1:
                return "TRACK_TYPE_UNKNOWN";
            case 0:
                return "TRACK_TYPE_DEFAULT";
            case 1:
                return "TRACK_TYPE_AUDIO";
            case 2:
                return "TRACK_TYPE_VIDEO";
            case 3:
                return "TRACK_TYPE_TEXT";
            case 4:
                return "TRACK_TYPE_IMAGE";
            case 5:
                return "TRACK_TYPE_METADATA";
            case 6:
                return "TRACK_TYPE_CAMERA_MOTION";
            default:
                if (i < 10000) {
                    return "UNKNOWN";
                }
                return "TRACK_TYPE_CUSTOM_BASE_" + i;
        }
    }

    public h2[] createRenderers(Handler handler, k0 k0Var, u uVar, h hVar, b bVar) {
        i[] iVarArrCreateRenderers = this.m_RenderersFactory.createRenderers(handler, k0Var, uVar, hVar, bVar);
        h2[] h2VarArr = new h2[iVarArrCreateRenderers.length + 1];
        int i = 0;
        for (i iVar : iVarArrCreateRenderers) {
            int iE = iVar.e();
            AVPLog.Debug("RenderersFactory_Opus.createRenderers - index: {0}, type: {1}, name: {2}", Integer.valueOf(i), GetTrackTypeName(iE), iVar.getName());
            if (iE == 3 && (iVar instanceof i)) {
                iVar.u0(true);
            }
            h2VarArr[i] = iVar;
            int i2 = i + 1;
            if (iE == 1) {
                e eVar = new e(this.m_Sink);
                AVPLog.Debug("RenderersFactory_Opus.createRenderers - index: {0}, type: {1}, name: {2}", Integer.valueOf(i2), GetTrackTypeName(iE), eVar.getName());
                h2VarArr[i2] = eVar;
                i += 2;
            } else {
                i = i2;
            }
        }
        return h2VarArr;
    }

    public /* bridge */ /* synthetic */ h2 createSecondaryRenderer(h2 h2Var, Handler handler, k0 k0Var, u uVar, h hVar, b bVar) {
        return super.createSecondaryRenderer(h2Var, handler, k0Var, uVar, hVar, bVar);
    }
}
