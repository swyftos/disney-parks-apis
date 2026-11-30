package com.renderheads.AVPro.Video;

import android.content.Context;
import android.os.Handler;
import androidx.media3.common.audio.l;
import androidx.media3.common.audio.p;
import androidx.media3.exoplayer.h2;
import b7.i;
import c7.k;
import c7.k0;
import f6.h;
import f6.j0;
import h6.b;
import h6.s0;
import h6.u;
import h6.u0;
import h6.v;
import h6.x0;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class RenderersFactory_CustomDefault implements j0 {
    private boolean m_AudioPassthrough;
    private MediaCodecSelector_Custom m_CodecSelector;
    private Context m_Context;
    private v m_CustomAudioSink;
    private h m_DefaultRenderersFactory;
    private int m_ExtensionRenderersMode;
    private PanAudioProcessor m_PanAudioProcessor;
    private boolean m_PreferSoftware;
    private p m_SonicAudioProcessor;
    private k0 m_VideoRendererEventListener;
    private ZeroingAudioProcessor m_ZeroAudioProcessor;
    private int m_iUnityAudioSampleRate;

    public RenderersFactory_CustomDefault(Context context, int i, boolean z, boolean z2, int i2, int i3, AudioInfoListener audioInfoListener, k0 k0Var, boolean z3) {
        this.m_PreferSoftware = z;
        this.m_AudioPassthrough = z2;
        this.m_iUnityAudioSampleRate = i2;
        this.m_CodecSelector = new MediaCodecSelector_Custom(z);
        this.m_VideoRendererEventListener = k0Var;
        this.m_Context = context;
        this.m_ExtensionRenderersMode = i;
        h hVarO = new h(context).o(i);
        this.m_DefaultRenderersFactory = hVarO;
        if (hVarO != null) {
            if (z3) {
                hVarO.l();
            } else {
                hVarO.k();
            }
        }
        CreateAudioProcessingChain(context, z2, i2, i3, audioInfoListener);
    }

    private ZeroingAudioProcessor CreateZeroAudioProcessor(int i, int i2) {
        ZeroingAudioProcessor zeroingAudioProcessor = new ZeroingAudioProcessor(i, new ZeroingAudioProcessor.AudioBufferSink() { // from class: com.renderheads.AVPro.Video.RenderersFactory_CustomDefault.1
        });
        zeroingAudioProcessor.SetOutputSampleRate(i2);
        return zeroingAudioProcessor;
    }

    public void CreateAudioProcessingChain(Context context, boolean z, int i, int i2, AudioInfoListener audioInfoListener) {
        int i3;
        l[] lVarArr = new l[z ? 4 : 3];
        PanAudioProcessor panAudioProcessor = new PanAudioProcessor(audioInfoListener);
        this.m_PanAudioProcessor = panAudioProcessor;
        lVarArr[0] = panAudioProcessor;
        if (z) {
            ZeroingAudioProcessor zeroingAudioProcessorCreateZeroAudioProcessor = CreateZeroAudioProcessor(i2, i);
            this.m_ZeroAudioProcessor = zeroingAudioProcessorCreateZeroAudioProcessor;
            lVarArr[1] = zeroingAudioProcessorCreateZeroAudioProcessor;
            i3 = 2;
        } else {
            i3 = 1;
        }
        lVarArr[i3] = new x0();
        p pVar = new p();
        this.m_SonicAudioProcessor = pVar;
        lVarArr[i3 + 1] = pVar;
        this.m_CustomAudioSink = new s0.f().h(b.f(context)).j(lVarArr).l(false).g();
    }

    public int GetAudioBufferedSampleCount() {
        ZeroingAudioProcessor zeroingAudioProcessor = this.m_ZeroAudioProcessor;
        if (zeroingAudioProcessor != null) {
            return zeroingAudioProcessor.GetAudioBufferedSampleCount();
        }
        return 0;
    }

    public float[] GrabAudio(int i, int i2) {
        ZeroingAudioProcessor zeroingAudioProcessor = this.m_ZeroAudioProcessor;
        if (zeroingAudioProcessor != null) {
            return zeroingAudioProcessor.PullAudioFromBuffer(i, i2);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    /* JADX WARN: Instruction removed from duplicated block: B:19:0x0045, please report this as an issue */
    public h2[] createRenderers(Handler handler, k0 k0Var, u uVar, b7.h hVar, r6.b bVar) {
        i iVar;
        Handler handler2 = handler;
        h2[] h2VarArrCreateRenderers = this.m_DefaultRenderersFactory.createRenderers(handler2, this.m_VideoRendererEventListener, uVar, hVar, bVar);
        if (!this.m_PreferSoftware && this.m_CustomAudioSink == null) {
            return h2VarArrCreateRenderers;
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(h2VarArrCreateRenderers));
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            int iE = ((h2) arrayList.get(i)).e();
            if (iE != 1) {
                if (iE != 2 || !this.m_PreferSoftware) {
                    AVPLog.Debug("Adding renderer of type: " + iE, new Object[0]);
                    iVar = (h2) arrayList.get(i);
                    if (iE == 3 && (iVar instanceof i)) {
                        iVar.u0(true);
                    }
                    arrayList2.add(iVar);
                }
            } else if (this.m_CustomAudioSink == null) {
                AVPLog.Debug("Adding renderer of type: " + iE, new Object[0]);
                iVar = (h2) arrayList.get(i);
                if (iE == 3) {
                    iVar.u0(true);
                }
                arrayList2.add(iVar);
            }
        }
        if (this.m_CustomAudioSink != null) {
            u0 u0Var = new u0(this.m_Context, this.m_CodecSelector, true, handler2, uVar, this.m_CustomAudioSink);
            handler2 = handler2;
            arrayList2.add(u0Var);
        }
        if (this.m_PreferSoftware) {
            Handler handler3 = handler2;
            handler2 = handler3;
            arrayList2.add(new k(this.m_Context, this.m_CodecSelector, 5000L, false, handler3, this.m_VideoRendererEventListener, 50));
        }
        if (this.m_ExtensionRenderersMode != 0) {
            int size = arrayList2.size();
            if (this.m_ExtensionRenderersMode == 2) {
                size--;
            }
            try {
                arrayList2.add(size, (h2) Class.forName("com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer").getConstructor(Boolean.TYPE, Long.TYPE, Handler.class, k0.class, Integer.TYPE).newInstance(Boolean.TRUE, 5000, handler2, this.m_VideoRendererEventListener, 50));
            } catch (ClassNotFoundException unused) {
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating VP9 extension", e);
            }
        }
        return (h2[]) arrayList2.toArray(new h2[arrayList2.size()]);
    }

    public /* bridge */ /* synthetic */ h2 createSecondaryRenderer(h2 h2Var, Handler handler, k0 k0Var, u uVar, b7.h hVar, r6.b bVar) {
        return super.createSecondaryRenderer(h2Var, handler, k0Var, uVar, hVar, bVar);
    }

    public void setAudioPan(float f) {
        PanAudioProcessor panAudioProcessor = this.m_PanAudioProcessor;
        if (panAudioProcessor != null) {
            panAudioProcessor.setPan(f);
        }
    }
}
