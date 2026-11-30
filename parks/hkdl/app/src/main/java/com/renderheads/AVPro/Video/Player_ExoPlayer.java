package com.renderheads.AVPro.Video;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import androidx.media3.common.StreamKey;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import androidx.media3.exoplayer.j1;
import androidx.media3.exoplayer.offline.DownloadRequest;
import androidx.media3.exoplayer.offline.f;
import androidx.media3.exoplayer.rtsp.RtspMediaSource;
import androidx.media3.exoplayer.scheduler.Requirements;
import androidx.media3.exoplayer.smoothstreaming.SsMediaSource;
import androidx.media3.exoplayer.trackselection.u;
import androidx.media3.exoplayer.upstream.i;
import androidx.media3.exoplayer.upstream.j;
import androidx.media3.exoplayer.upstream.k;
import b6.c;
import c6.g;
import c6.m;
import c6.n;
import c6.s;
import c7.k0;
import c7.t;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import com.twobigears.audio360.AudioEngine;
import com.twobigears.audio360.ChannelMap;
import com.twobigears.audio360.EngineInitSettings;
import com.twobigears.audio360.SpatDecoderQueue;
import com.twobigears.audio360.TBQuat;
import com.twobigears.audio360.TBVector;
import d6.p;
import d6.r;
import g6.b;
import g6.s1;
import h6.v;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import l6.a0;
import l6.j0;
import m6.d;
import org.json.JSONObject;
import s6.h;
import s6.q;
import s7.e;
import s7.o;
import x5.e0;
import x5.f0;
import x5.g0;
import x5.h0;
import x5.m0;
import x5.x;
import x5.y;
import x5.z;
import z5.t0;
import z6.b0;
import z6.d0;
import z6.l0;
import z6.l1;
import z6.w0;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
public class Player_ExoPlayer extends Player_Base implements z.d, l0, j0, t, AudioInfoListener, f.d, k0, b {
    private static final int Caching_Cached = 2;
    private static final int Caching_Caching = 1;
    private static final int Caching_Failed = 3;
    private static final int Caching_NotCached = 0;
    private static final int Caching_Paused = 4;
    private static final int Caching_StoppedState_NotStopped = 0;
    private static final int Caching_StoppedState_Paused = 2;
    private static final int Caching_StoppedState_Stopped = 1;
    private static ChannelMap[] m_ChannelMap;
    private static c s_DatabaseProvider;
    private static f s_DownloadManager;
    private static n.b s_HttpDataSourceFactory_ForDownload;
    private static r s_SimpleCache;
    private static int s_iCacheReferenceCount;
    private final int TIMELINE_CHANGE_REASON_PLAYLIST_CHANGED;
    private final int TIMELINE_CHANGE_REASON_SOURCE_UPDATE;
    private AudioEngine m_AudioEngine;
    private int m_AudioSubsystem;
    private i m_BandwidthMeter;
    private AVProDrmSessionManagerProvider m_DrmSessionManagerProvider;
    private androidx.media3.exoplayer.util.a m_EventLogger;
    private ExoPlayer m_ExoPlayer;
    private int m_ForcedFileFormat;
    private long m_LastAbsoluteTime;
    private long m_LastPresentationTimeNS;
    private LimitedAdaptiveTrackSelection.Factory m_LimitedAdaptiveTrackSelectionFactory;
    private j1 m_LoadControl;
    private Handler m_MainHandler;
    private d0 m_MediaSource;
    RenderersFactory_CustomDefault m_RenderersFactory;
    private v m_Sink;
    private SpatDecoderQueue m_Spat;
    private List<y5.a> m_TextCues;
    private final Object m_TextCues_LOCK;
    private Deque<TimedMetadata> m_TimedMetadataDeque;
    private f0 m_TrackSelectionOverride;
    private androidx.media3.exoplayer.trackselection.n m_TrackSelector;
    private String m_UserAgent;
    private LimitedAdaptiveTrackSelection.VideoStreamLimiter m_VideoStreamLimiter;
    private androidx.media3.common.a m_Video_Format;
    private AtomicBoolean m_bCreatedExoPlayer;
    private AtomicBoolean m_bCreatingExoPlayer;
    private boolean m_bDebugLogStateChange;
    private boolean m_bFocusEnabled;
    private boolean m_bIsPlaying;
    private boolean m_bPositionTrackingEnabled;
    private boolean m_bPreferSoftwareDecoder;
    private int m_iAudio360ChannelIndex;
    private int m_iMaxCacheFileSize;
    private int m_iMaxCacheSize;
    private int m_iMaxHeight;
    private int m_iMaxWidth;
    private int m_iPeakBitrateBps;
    private int m_iUnityAudioSampleRate;

    public final class CustomLoadErrorHandlingPolicy extends j {
        public boolean m_bIsHttpError = true;

        public final int getMinimumLoadableRetryCount(int i) {
            if (this.m_bIsHttpError) {
                return Integer.MAX_VALUE;
            }
            return super.getMinimumLoadableRetryCount(i);
        }

        public final long getRetryDelayMsFor(k.c cVar) {
            this.m_bIsHttpError = cVar.c instanceof s;
            return super.getRetryDelayMsFor(cVar);
        }

        public /* bridge */ /* synthetic */ void onLoadTaskConcluded(long j) {
            super/*androidx.media3.exoplayer.upstream.k*/.onLoadTaskConcluded(j);
        }
    }

    public Player_ExoPlayer(int i, boolean z) {
        super(i, z);
        this.m_VideoStreamLimiter = new LimitedAdaptiveTrackSelection.VideoStreamLimiter();
        this.m_bCreatingExoPlayer = new AtomicBoolean(false);
        this.m_bCreatedExoPlayer = new AtomicBoolean(false);
        this.m_DrmSessionManagerProvider = new AVProDrmSessionManagerProvider();
        this.m_AudioSubsystem = 0;
        this.m_bFocusEnabled = false;
        this.m_bPositionTrackingEnabled = false;
        this.m_bDebugLogStateChange = false;
        this.m_TextCues_LOCK = new Object();
        this.m_TextCues = null;
        this.m_LastPresentationTimeNS = 0L;
        this.TIMELINE_CHANGE_REASON_PLAYLIST_CHANGED = 0;
        this.TIMELINE_CHANGE_REASON_SOURCE_UPDATE = 1;
        this.m_TimedMetadataDeque = new ConcurrentLinkedDeque();
        this.m_Video_Format = null;
        if (m_ChannelMap == null) {
            initChannelMap();
        }
    }

    private g.a BuildDataSourceFactory(boolean z, boolean z2, boolean z3, Map<String, String> map) {
        AVPLog.Debug("BuildDataSourceFactory called | bIsHttp = " + z + " | useCache = " + z2 + " | httpHeaderMap = " + map, new Object[0]);
        g.a aVarBuildHttpDataSourceFactory = z ? BuildHttpDataSourceFactory(z3, map) : new m(this.m_Context, this.m_UserAgent);
        i iVar = null;
        if (!z2 || !z) {
            Context context = this.m_Context;
            if (z3 && z) {
                iVar = this.m_BandwidthMeter;
            }
            return new m(context, iVar, aVarBuildHttpDataSourceFactory);
        }
        f fVar = s_DownloadManager;
        if (fVar != null) {
            fVar.e(this);
        }
        Context context2 = this.m_Context;
        r rVar = s_SimpleCache;
        long j = this.m_iMaxCacheFileSize;
        if (z3 && z) {
            iVar = this.m_BandwidthMeter;
        }
        return new CacheDataSourceFactory(context2, rVar, j, iVar, aVarBuildHttpDataSourceFactory);
    }

    private g.a BuildHttpDataSourceFactory(boolean z, Map<String, String> map) {
        n.b bVarF = new n.b().g(this.m_UserAgent).b(true).f(z ? this.m_BandwidthMeter : null);
        if (this.m_bUltraBuild && map != null && !map.isEmpty()) {
            AVPLog.Debug("BuildHttpDataSourceFactory : httpHeaderMap = " + map.toString(), new Object[0]);
            bVarF.d(map);
            String str = map.get(Constants.Network.USER_AGENT_HEADER);
            if (str != null && !str.isEmpty()) {
                bVarF.g(str);
            }
        }
        return bVarF;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0101  */
    /* JADX WARN: Code duplicated, block: B:42:0x017e  */
    /* JADX WARN: Code duplicated, block: B:82:0x025d A[PHI: r0 r3 r11
  0x025d: PHI (r0v16 com.renderheads.AVPro.Video.AVProDrmSessionManagerProvider) = 
  (r0v15 com.renderheads.AVPro.Video.AVProDrmSessionManagerProvider)
  (r0v18 com.renderheads.AVPro.Video.AVProDrmSessionManagerProvider)
 binds: [B:81:0x025b, B:71:0x020d] A[DONT_GENERATE, DONT_INLINE]
  0x025d: PHI (r3v19 z6.w0$b) = (r3v18 z6.w0$b), (r3v22 z6.w0$b) binds: [B:81:0x025b, B:71:0x020d] A[DONT_GENERATE, DONT_INLINE]
  0x025d: PHI (r11v4 android.net.Uri) = (r11v2 android.net.Uri), (r11v6 android.net.Uri) binds: [B:81:0x025b, B:71:0x020d] A[DONT_GENERATE, DONT_INLINE]] */
    private d0 BuildMediaSource(String str, long j, String str2, boolean z, List<StreamKey> list, boolean z2) {
        w0 w0VarJ;
        String str3;
        w0.b bVar;
        AVProDrmSessionManagerProvider aVProDrmSessionManagerProvider;
        w0 w0VarJ2;
        AVPLog.Debug("filePath: {0}", str);
        Uri uri = Uri.parse(str);
        int iB0 = t0.B0(uri);
        int i = this.m_ForcedFileFormat;
        if (i == 1) {
            iB0 = 2;
        } else if (i == 2) {
            iB0 = 0;
        } else if (i == 3) {
            iB0 = 1;
        }
        String lowerCase = str.toLowerCase();
        AVPLog.Debug("BuildMediaSource: type = " + iB0, new Object[0]);
        if (iB0 != 4) {
            w0VarJ = null;
        } else if (lowerCase.startsWith("rtmp://") || lowerCase.startsWith("rtsp://")) {
            AVPLog.Info("Video Loading: RTSP/RTMP", new Object[0]);
            if (z2) {
                w0VarJ2 = new RtspMediaSource.Factory().k(z2).i(x5.r.b(uri));
            } else {
                w0.b bVarM = new w0.b(BuildDataSourceFactory(true, false, false, GetStringAsMap(str2, this.m_KeyServerAuthToken)), new e7.n()).m(new CustomLoadErrorHandlingPolicy());
                AVProDrmSessionManagerProvider aVProDrmSessionManagerProvider2 = this.m_DrmSessionManagerProvider;
                if (aVProDrmSessionManagerProvider2 != null) {
                    bVarM.l(aVProDrmSessionManagerProvider2);
                }
                w0VarJ2 = bVarM.j(x5.r.b(uri));
            }
            w0VarJ = w0VarJ2;
            this.m_bIsStream = true;
        } else if (lowerCase.startsWith("jar:") || lowerCase.contains(".zip!") || lowerCase.contains(".obb!")) {
            try {
                int iLastIndexOf = str.lastIndexOf("/assets/");
                if (iLastIndexOf != -1) {
                    String strSubstring = str.substring(iLastIndexOf + 8);
                    AVPLog.Debug("strippedLowerFilepath = " + strSubstring, new Object[0]);
                    AssetFileDescriptor assetFileDescriptorOpenFd = this.m_Context.getAssets().openFd(strSubstring);
                    if (assetFileDescriptorOpenFd != null) {
                        assetFileDescriptorOpenFd.close();
                        Uri uri2 = Uri.parse("assets:///" + strSubstring);
                        AVPLog.Debug("uri = " + uri2 + " | fileOffset = " + j, new Object[0]);
                        e7.n nVar = new e7.n();
                        nVar.p(16);
                        AVPLog.Info("Video Loading: jar|zip|obb", new Object[0]);
                        w0VarJ = new w0.b(new DataSourceFactory_Asset(j, this.m_Context), nVar).l(this.m_DrmSessionManagerProvider).j(x5.r.b(uri2));
                    } else {
                        w0VarJ = null;
                    }
                } else {
                    w0VarJ = null;
                }
            } catch (Exception unused) {
            }
            if (w0VarJ == null) {
                e7.n nVar2 = new e7.n();
                nVar2.p(16);
                AVPLog.Info("Video Loading: jar|zip|obb from failed asset section", new Object[0]);
                w0VarJ = new w0.b(new DataSourceFactory_Jar(str, j), nVar2).l(this.m_DrmSessionManagerProvider).j(x5.r.b(uri));
            }
        } else {
            w0VarJ = null;
        }
        if (w0VarJ != null) {
            return w0VarJ;
        }
        boolean z3 = lowerCase.startsWith("http://") || lowerCase.startsWith("https://");
        this.m_bIsStream = z3;
        if (iB0 == 0) {
            AVPLog.Debug("BuildMediaSource: CONTENT_TYPE_DASH path ", new Object[0]);
            x5.r.c cVarF = new x5.r.c().i(uri).e("application/dash+xml").f(list);
            cVarF.g(Arrays.asList(new x5.r.k.a(uri).i()));
            return new DashMediaSource.Factory(BuildDataSourceFactory(this.m_bIsStream, z, true, GetStringAsMap(str2, this.m_KeyServerAuthToken))).n(this.m_DrmSessionManagerProvider).o(new CustomLoadErrorHandlingPolicy()).j(false).i(cVarF.a());
        }
        if (iB0 == 1) {
            AVPLog.Debug("BuildMediaSource: CONTENT_TYPE_SS path ", new Object[0]);
            x5.r.c cVarF2 = new x5.r.c().i(uri).e("application/vnd.ms-sstr+xml").f(list);
            cVarF2.g(Arrays.asList(new x5.r.k.a(uri).i()));
            return new SsMediaSource.Factory(BuildDataSourceFactory(this.m_bIsStream, z, true, GetStringAsMap(str2, this.m_KeyServerAuthToken))).m(this.m_DrmSessionManagerProvider).n(new CustomLoadErrorHandlingPolicy()).j(false).i(cVarF2.a());
        }
        if (iB0 == 2) {
            AVPLog.Debug("BuildMediaSource: CONTENT_TYPE_HLS path ", new Object[0]);
            x5.r.c cVarF3 = new x5.r.c().i(uri).e("application/x-mpegURL").f(list);
            cVarF3.g(Arrays.asList(new x5.r.k.a(uri).i()));
            x5.r rVarA = cVarF3.a();
            HlsMediaSource.Factory factoryN = new HlsMediaSource.Factory(BuildDataSourceFactory(this.m_bIsStream, z, true, GetStringAsMap(str2, this.m_KeyServerAuthToken))).o(new d(0, false)).p(new CustomLoadErrorHandlingPolicy()).n(this.m_DrmSessionManagerProvider);
            if (this.m_bUltraBuild && (str3 = this.m_OverrideDecryptionKey) != null && !str3.isEmpty()) {
                factoryN.q(new AESHlsPlaylistParserFactory(this.m_OverrideDecryptionKey));
            }
            factoryN.j(false);
            return factoryN.i(rVarA);
        }
        if (iB0 == 3) {
            if (z2) {
                return new RtspMediaSource.Factory().k(z2).i(x5.r.b(uri));
            }
            z6.r rVarU = new z6.r(BuildDataSourceFactory(z3, z, true, GetStringAsMap(str2, this.m_KeyServerAuthToken))).u(new CustomLoadErrorHandlingPolicy());
            AVProDrmSessionManagerProvider aVProDrmSessionManagerProvider3 = this.m_DrmSessionManagerProvider;
            if (aVProDrmSessionManagerProvider3 != null) {
                rVarU.t(aVProDrmSessionManagerProvider3);
            }
            return rVarU.g(x5.r.b(uri));
        }
        if (iB0 != 4) {
            throw new IllegalStateException("Unsupported type: " + iB0);
        }
        AVPLog.Debug("BuildMediaSource: CONTENT_TYPE_OTHER path ", new Object[0]);
        String scheme = uri.getScheme();
        AVPLog.Debug("scheme = " + scheme, new Object[0]);
        if (j <= 0 || !(TextUtils.isEmpty(scheme) || "file".equals(scheme))) {
            if (str.startsWith("file:/")) {
                uri = Uri.parse(uri.getPath());
            }
            g.a aVarBuildDataSourceFactory = BuildDataSourceFactory(this.m_bIsStream, z, true, GetStringAsMap(str2, this.m_KeyServerAuthToken));
            e7.n nVar3 = new e7.n();
            nVar3.p(16);
            LogInstrumentation.i("AVProVideo", "Video Loading: TYPE_OTHER : No file offset | uri = " + uri);
            bVar = new w0.b(aVarBuildDataSourceFactory, nVar3);
            if (this.m_bIsStream) {
                bVar.m(new CustomLoadErrorHandlingPolicy());
            }
            aVProDrmSessionManagerProvider = this.m_DrmSessionManagerProvider;
            if (aVProDrmSessionManagerProvider != null) {
                bVar.l(aVProDrmSessionManagerProvider);
            }
        } else {
            AVPLog.Debug("Local file with offset", new Object[0]);
            if (str.startsWith("file:/")) {
                uri = Uri.parse(uri.getPath());
            }
            DataSourceFactory_File dataSourceFactory_File = new DataSourceFactory_File(j);
            e7.n nVar4 = new e7.n();
            nVar4.p(16);
            LogInstrumentation.i("AVProVideo", "Video Loading: TYPE_OTHER : File offset : local file");
            bVar = new w0.b(dataSourceFactory_File, nVar4);
            aVProDrmSessionManagerProvider = this.m_DrmSessionManagerProvider;
            if (aVProDrmSessionManagerProvider != null) {
                bVar.l(aVProDrmSessionManagerProvider);
            }
        }
        bVar.b(false);
        return bVar.j(x5.r.b(uri));
    }

    private double[] CalculateBufferedTimeRangeForPeriod() {
        x5.d0.b bVarF;
        double[] dArr = this.m_aGetBufferedTimeRangesResult;
        dArr[0] = 0.0d;
        dArr[1] = 0.0d;
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer == null) {
            return dArr;
        }
        x5.d0 d0VarT = exoPlayer.T();
        if (d0VarT.q()) {
            return this.m_aGetBufferedTimeRangesResult;
        }
        int iW = this.m_ExoPlayer.w();
        long jN = (iW <= -1 || iW >= d0VarT.i() || (bVarF = d0VarT.f(iW, new x5.d0.b())) == null) ? 0L : bVarF.n();
        long jG0 = this.m_bIsStream ? this.m_ExoPlayer.g0() : 0L;
        double[] dArr2 = this.m_aGetBufferedTimeRangesResult;
        dArr2[0] = (jG0 - jN) * 0.001d;
        dArr2[1] = (this.m_ExoPlayer.E() - jG0) * 0.001d;
        return this.m_aGetBufferedTimeRangesResult;
    }

    private double[] CalculateSeekableTimeRangeForPeriod() {
        x5.d0.b bVarF;
        double[] dArr = this.m_aGetSeekableTimeRangesResult;
        dArr[0] = 0.0d;
        dArr[1] = 0.0d;
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer == null) {
            return dArr;
        }
        x5.d0 d0VarT = exoPlayer.T();
        if (d0VarT.q()) {
            return this.m_aGetSeekableTimeRangesResult;
        }
        x5.d0.c cVarN = d0VarT.n(this.m_ExoPlayer.j0(), new x5.d0.c());
        if (!cVarN.h) {
            return this.m_aGetSeekableTimeRangesResult;
        }
        int iW = this.m_ExoPlayer.w();
        long j = 0;
        if (iW > -1 && iW < d0VarT.i() && (bVarF = d0VarT.f(iW, new x5.d0.b())) != null) {
            j = -bVarF.o();
        }
        double[] dArr2 = this.m_aGetSeekableTimeRangesResult;
        dArr2[0] = j * 1.0E-6d;
        dArr2[1] = cVarN.m * 1.0E-6d;
        return dArr2;
    }

    private void CancelAndRemoveDownload(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        String path = Uri.parse(str).getPath();
        f fVar = s_DownloadManager;
        if (fVar != null) {
            fVar.t(path, 1);
            s_DownloadManager.p(path);
        }
        r rVar = s_SimpleCache;
        if (rVar != null) {
            rVar.c(path);
        }
    }

    private boolean ClearTrackSelectionForRenderType(u.a aVar, int i, int i2) {
        if (aVar != null && i2 != -1) {
            for (int i3 = 0; i3 < aVar.d(); i3++) {
                if (this.m_ExoPlayer.X(i3) == i) {
                    l1 l1VarF = aVar.f(i3);
                    if (i2 < l1VarF.a) {
                        e0 e0VarB = l1VarF.b(i2);
                        if (e0VarB != null) {
                            AVPLog.Debug("ClearTrackSelectionForRenderType : iRenderType = " + i + " | iTrackIndex = " + i2, new Object[0]);
                            this.m_TrackSelectionOverride = null;
                            ExoPlayer exoPlayer = this.m_ExoPlayer;
                            exoPlayer.d0(exoPlayer.q().a().W(i, true).K(e0VarB).J());
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x00b1 A[PHI: r0 r2
  0x00b1: PHI (r0v5 boolean) = (r0v4 boolean), (r0v54 boolean) binds: [B:10:0x0021, B:28:0x00ac] A[DONT_GENERATE, DONT_INLINE]
  0x00b1: PHI (r2v1 int) = (r2v0 int), (r2v25 int) binds: [B:10:0x0021, B:28:0x00ac] A[DONT_GENERATE, DONT_INLINE]] */
    public void CreateExoPlayer(int i, int i2, int i3, boolean z, boolean z2) {
        boolean z3;
        int i4;
        int i5;
        int i6;
        AudioEngine audioEngine;
        if (this.m_bCreatedExoPlayer.get()) {
            return;
        }
        boolean z4 = this.m_ExoPlayer == null;
        int i7 = i;
        if (z4) {
            int i8 = i7;
            z3 = z4;
            i4 = i8;
        } else {
            if (i7 == 3 && !this.m_bUltraBuild) {
                i7 = 0;
            }
            AVPLog.Debug("CreateExoPlayer: Previous audio subsystem = " + this.m_iAudioSubsystem + " | new audio subsystem = " + i7 + " | current 360 channels = " + this.m_iAudio360ChannelIndex + " | new 360 channels = " + i2, new Object[0]);
            if (this.m_iAudioSubsystem != i7 || this.m_iAudio360ChannelIndex != i2) {
                AVPLog.Debug("CreateExoPlayer: Forcing a re-create", new Object[0]);
                this.m_ExoPlayer.f0();
                this.m_ExoPlayer.O(this.m_EventLogger);
                this.m_ExoPlayer.J(this);
                this.m_ExoPlayer.e((t) null);
                this.m_ExoPlayer.stop();
                this.m_ExoPlayer.release();
                this.m_ExoPlayer = null;
                if (this.m_Sink != null) {
                    this.m_Sink = null;
                }
                if (i7 != 3 && (audioEngine = this.m_AudioEngine) != null) {
                    audioEngine.destroySpatDecoderQueue(this.m_Spat);
                    this.m_AudioEngine.delete();
                    this.m_Spat = null;
                    this.m_AudioEngine = null;
                    this.m_bPositionTrackingEnabled = false;
                    this.m_bFocusEnabled = false;
                }
                z4 = true;
            }
            if (this.m_bPreferSoftwareDecoder != z) {
                i4 = i7;
                z3 = true;
            } else {
                int i9 = i7;
                z3 = z4;
                i4 = i9;
            }
        }
        if (!z3) {
            this.m_iAudioSubsystem = i4;
            this.m_iAudio360ChannelIndex = i2;
            this.m_bPreferSoftwareDecoder = z;
            return;
        }
        if (this.m_RenderersFactory == null || this.m_iAudioSubsystem != i4) {
            AVPLog.Debug("CreateExoPlayer: Making renderers factory : audioSubsystem = " + i4 + " | m_iUnityAudioSampleRate = " + this.m_iUnityAudioSampleRate + " | preferSoftwareDecoder = " + z, new Object[0]);
            i5 = i4;
            i6 = 3;
            this.m_RenderersFactory = new RenderersFactory_CustomDefault(this.m_Context, 1, z, i4 == 1, this.m_iUnityAudioSampleRate, this.m_iPlayerIndex, this, this, z2);
        } else {
            i5 = i4;
            i6 = 3;
        }
        f6.j0 renderersFactory_Opus = this.m_RenderersFactory;
        if (this.m_bUltraBuild && i5 == i6) {
            if (this.m_AudioEngine == null) {
                EngineInitSettings engineInitSettings = new EngineInitSettings();
                engineInitSettings.getAudioSettings().setBufferSize(Defaults.RESPONSE_BODY_LIMIT);
                engineInitSettings.getAudioSettings().setSampleRate(48000.0f);
                engineInitSettings.getMemorySettings().setSpatQueueSizePerChannel(8192);
                AudioEngine audioEngineCreate = AudioEngine.create(engineInitSettings, this.m_Context);
                this.m_AudioEngine = audioEngineCreate;
                this.m_Spat = audioEngineCreate.createSpatDecoderQueue();
                this.m_bPositionTrackingEnabled = false;
                this.m_bFocusEnabled = false;
            }
            try {
                double outputLatencyMs = this.m_AudioEngine.getOutputLatencyMs();
                double d = outputLatencyMs - ((double) i3);
                this.m_Sink = new vk0.a(this.m_Spat, getChannelMap(i2), d);
                LogInstrumentation.i("AVProVideo", "Facebook360 audio: Engine latency = " + (-outputLatencyMs) + " | Passed in latency = " + i3 + " | Final latency set = " + (-d));
            } catch (Exception unused) {
                AVPLog.Debug("Failed to initialise Facebook360 audio sink", new Object[0]);
            } catch (NoClassDefFoundError unused2) {
                AVPLog.Error("Failed to initialise Facebook360 audio sink", new Object[0]);
            }
            renderersFactory_Opus = new RenderersFactory_Opus(this.m_Sink, this.m_RenderersFactory);
        }
        x5.c cVarA = new x5.c.d().c(1).b(i6).a();
        ExoPlayer.b bVarO = new ExoPlayer.b(this.m_Context, renderersFactory_Opus).t(this.m_TrackSelector).q(this.m_LoadControl).o(this.m_BandwidthMeter);
        z5.i iVar = z5.i.a;
        this.m_ExoPlayer = bVarO.m(new s1(iVar)).n(cVarA, false).p(iVar).l();
        AVPLog.Debug("CreateExoPlayer: Post make ExoPlayer object", new Object[0]);
        if (this.m_ExoPlayer != null) {
            AVPLog.Info("CREATED new ExoPlayer object", new Object[0]);
            this.m_DrmSessionManagerProvider.m_DrmSessionManager = buildDrmSessionManager(UUID.randomUUID(), Boolean.TRUE, "", "");
            this.m_ExoPlayer.e0(this);
            this.m_ExoPlayer.e(this);
        }
        this.m_iAudioSubsystem = i5;
        this.m_iAudio360ChannelIndex = i2;
        this.m_bPreferSoftwareDecoder = z;
        if (this.m_ExoPlayer != null) {
            this.m_bCreatedExoPlayer.set(true);
        }
        this.m_bCreatingExoPlayer.set(false);
    }

    private void DebugPrintVideoTrackVariantInfo() {
        if (this.m_lVideoTrackVariantsInfo != null) {
            for (int i = 0; i < this.m_lVideoTrackVariantsInfo.size(); i++) {
                Player_Base.VideoTrackVariants videoTrackVariants = this.m_lVideoTrackVariantsInfo.get(i);
                AVPLog.Debug("Video Track " + i, new Object[0]);
                int i2 = 0;
                while (i2 < videoTrackVariants.m_lVariantsForReturn.size()) {
                    Player_Base.Variant variant = (i2 <= -1 || i2 >= videoTrackVariants.m_lVariantsForReturn.size()) ? null : (Player_Base.Variant) videoTrackVariants.m_lVariantsForReturn.get(i2);
                    AVPLog.Debug("\tVariant : " + ((int) variant.m_Variant.m_aPart2[0]) + " x " + ((int) variant.m_Variant.m_aPart2[1]) + " at " + ((int) variant.m_Variant.m_aPart2[2]) + "/" + ((int) variant.m_Variant.m_aPart2[3]) + "bps @ " + ((float) variant.m_Variant.m_aPart2[4]) + "fps", new Object[0]);
                    i2++;
                }
            }
        }
    }

    private void DoReadyStateSetup() {
        androidx.media3.common.a aVarN = this.m_ExoPlayer.N();
        if (aVarN == null) {
            aVarN = this.m_Video_Format;
        }
        androidx.media3.common.a aVarH0 = this.m_ExoPlayer.h0();
        AVPLog.Debug("DoReadyStateSetup : videoFormat = " + aVarN + " | audioFormat = " + aVarH0, new Object[0]);
        if (aVarN == null) {
            if (aVarH0 != null) {
                float f = aVarH0.z;
                this.m_fSourceVideoFrameRate = f;
                this.m_DisplayRate_FrameRate = f;
                this.m_iSourceAudioBitrate = aVarH0.j;
                this.m_SourceAudioId = aVarH0.a;
                this.m_bSourceHasVideo = false;
                this.m_bSourceHasAudio = true;
                this.m_Width = 0;
                this.m_Height = 0;
                this.m_CodecString = "";
                this.m_DurationMs = this.m_ExoPlayer.getDuration();
                this.m_VideoState = this.m_ExoPlayer.r() ? 5 : 6;
                AVPLog.Debug("DoReadyStateSetup : m_VideoState = ".concat(this.m_ExoPlayer.r() ? "VideoState_Playing" : "VideoState_Stopped"), new Object[0]);
                this.m_bVideo_AcceptCommands.set(true);
                AVPLog.Info("DoReadyStateSetup : Audio : m_bVideo_AcceptCommands.set( true )", new Object[0]);
                return;
            }
            return;
        }
        this.m_bSourceHasVideo = true;
        float f2 = aVarN.z;
        this.m_fSourceVideoFrameRate = f2;
        this.m_iSourceVideoBitrate = aVarN.j;
        this.m_SourceVideoId = aVarN.a;
        if (f2 > 0.0f) {
            this.m_DisplayRate_FrameRate = f2;
        }
        if (aVarH0 != null) {
            this.m_bSourceHasAudio = true;
            this.m_iSourceAudioBitrate = aVarH0.j;
            this.m_SourceAudioId = aVarH0.a;
        }
        this.m_DurationMs = this.m_ExoPlayer.getDuration();
        AVPLog.Debug("videoFormat.rotationDegrees = " + aVarN.A + " | videoFormat.pixelWidthHeightRatio = " + aVarN.B, new Object[0]);
        int i = aVarN.A;
        boolean z = i == 90 || i == 270;
        SignalResolutionChange(z ? aVarN.w : (int) (aVarN.v * aVarN.B), z ? (int) (aVarN.v * aVarN.B) : aVarN.w, i, aVarN.k);
        this.m_VideoState = this.m_ExoPlayer.r() ? 5 : 6;
        AVPLog.Debug("DoReadyStateSetup : m_VideoState = ".concat(this.m_ExoPlayer.r() ? "VideoState_Playing" : "VideoState_Stopped"), new Object[0]);
        this.m_bVideoTracksDirty_Internal.set(true);
        AVPLog.Debug("DoReadyStateSetup : Video : m_bVideoTracksDirty_Internal.set( true )", new Object[0]);
    }

    private androidx.media3.exoplayer.offline.c GetDownloadForId(String str) {
        androidx.media3.exoplayer.offline.c cVarE;
        if (str != null) {
            try {
                f fVar = s_DownloadManager;
                h hVarF = fVar != null ? fVar.f() : null;
                if (hVarF != null && (cVarE = hVarF.e(str)) != null) {
                    return cVarE;
                }
            } catch (IOException e) {
                LogInstrumentation.e("AVProVideo", "Failed to get download status for id: " + str + " with exception: " + e.getMessage());
            }
        }
        return null;
    }

    private static Map<String, String> GetJsonAsMap(String str) {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            return map;
        } catch (Exception e) {
            throw new RuntimeException("Couldn't parse json:" + str, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void LogDownloadHelper(androidx.media3.exoplayer.offline.d dVar, String str) {
        AVPLog.Debug("AddMediaToCache() : onPrepared called : starting download with id = " + str, new Object[0]);
        for (int i = 0; i < dVar.u(); i++) {
            u.a aVarT = dVar.t(i);
            for (int i2 = 0; i2 < aVarT.d(); i2++) {
                AVPLog.Debug("  Renderer:" + i2 + " [", new Object[0]);
                l1 l1VarF = aVarT.f(i2);
                for (int i3 = 0; i3 < l1VarF.a; i3++) {
                    e0 e0VarB = l1VarF.b(i3);
                    AVPLog.Debug("    Group:" + i3 + ", adaptive_supported=" + PlayerEventListener.getAdaptiveSupportString(e0VarB.a, aVarT.a(i2, i3, false)) + " [", new Object[0]);
                    for (int i4 = 0; i4 < e0VarB.a; i4++) {
                        String strE0 = t0.e0(aVarT.g(i2, i3, i4));
                        androidx.media3.common.a aVarA = e0VarB.a(i4);
                        StringBuilder sb = new StringBuilder("      [] Track:");
                        sb.append(i4);
                        sb.append(", ");
                        sb.append(androidx.media3.common.a.h(aVarA));
                        sb.append(", supported=");
                        sb.append(strE0);
                        sb.append(", stereo_mode = ");
                        sb.append(aVarA.D);
                        sb.append(", colorInfo = ");
                        x5.g gVar = aVarA.E;
                        String string = "NOT AVAILABLE";
                        sb.append(gVar != null ? gVar.toString() : "NOT AVAILABLE");
                        sb.append(", codecs = ");
                        String str2 = aVarA.k;
                        if (str2 != null) {
                            string = str2.toString();
                        }
                        sb.append(string);
                        AVPLog.Debug(sb.toString(), new Object[0]);
                    }
                    AVPLog.Debug("    ]", new Object[0]);
                }
                AVPLog.Debug("  ]", new Object[0]);
            }
        }
    }

    private boolean SetTrackSelectionForRenderType(u.a aVar, int i, int i2) {
        boolean z;
        boolean z2;
        if (aVar != null && i2 != -1) {
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            for (int i4 = 0; i4 < aVar.d(); i4++) {
                if (this.m_ExoPlayer.X(i4) == i) {
                    l1 l1VarF = aVar.f(i4);
                    AVPLog.Debug("SetTrackSelectionForRenderType: iRenderType = " + i + " |  trackGroups.length = " + l1VarF.a, new Object[0]);
                    for (int i5 = 0; i5 < l1VarF.a; i5++) {
                        e0 e0VarB = l1VarF.b(i5);
                        arrayList.clear();
                        boolean z3 = true;
                        if ((i == 2 || i == 1) && e0VarB.a == 1) {
                            arrayList.add(0);
                            z = false;
                            z2 = true;
                        } else {
                            z2 = false;
                            z = true;
                        }
                        if (z) {
                            int i6 = 0;
                            while (i6 < e0VarB.a) {
                                boolean z4 = z3;
                                if (aVar.g(i4, i5, i6) == 4) {
                                    arrayList.add(Integer.valueOf(i6));
                                    z2 = z4;
                                }
                                i6++;
                                z3 = z4;
                            }
                        }
                        boolean z5 = z3;
                        if (z2) {
                            if (i3 == i2) {
                                this.m_TrackSelectionOverride = new f0(e0VarB, arrayList);
                                AVPLog.Debug("SetTrackSelectionForRenderType: iRenderType = " + i + " | Setting track to index = " + i2 + " | m_TrackSelectionOverride.getType() = " + this.m_TrackSelectionOverride.a() + " | aTracks = " + arrayList.toString(), new Object[0]);
                                return z5;
                            }
                            i3++;
                        }
                    }
                }
            }
        }
        return false;
    }

    private void UpdateLiveFlagForTimeline(x5.d0 d0Var) {
        x5.d0.c cVarN;
        if (d0Var == null || (cVarN = d0Var.n(this.m_ExoPlayer.j0(), new x5.d0.c())) == null) {
            return;
        }
        this.m_bIsLive = cVarN.f();
        AVPLog.Debug("UpdateLiveFlagForTimeline : m_bIsLive = " + this.m_bIsLive, new Object[0]);
    }

    private boolean UpdatePreferredVideoResolutionAndBitrate() {
        u.a aVarO;
        int i;
        int i2;
        int i3;
        if (this.m_ExoPlayer == null || (aVarO = this.m_TrackSelector.o()) == null) {
            return false;
        }
        boolean z = this.m_iMaxWidth > 0 && this.m_iMaxHeight > 0;
        for (int i4 = 0; i4 < aVarO.d(); i4++) {
            if (this.m_ExoPlayer.X(i4) == 2) {
                l1 l1VarF = aVarO.f(i4);
                ArrayList arrayList = new ArrayList();
                e0 e0VarB = l1VarF.b(this.m_iCurrentVideoTrackIndex);
                int i5 = Integer.MAX_VALUE;
                int i6 = -1;
                for (int i7 = 0; i7 < e0VarB.a; i7++) {
                    androidx.media3.common.a aVarA = e0VarB.a(i7);
                    int i8 = aVarA.v;
                    if (i8 > 0 && (i = aVarA.w) > 0) {
                        if ((z || this.m_iPeakBitrateBps <= 0) && (i2 = i8 * i) < i5) {
                            i6 = i7;
                            i5 = i2;
                        }
                        if (aVarO.g(i4, this.m_iCurrentVideoTrackIndex, i7) == 4 && ((!z || (aVarA.v <= this.m_iMaxWidth && aVarA.w <= this.m_iMaxHeight)) && ((i3 = this.m_iPeakBitrateBps) <= 0 || aVarA.j <= i3))) {
                            arrayList.add(Integer.valueOf(i7));
                        }
                    }
                }
                if (i6 > -1 && arrayList.size() == 0) {
                    arrayList.add(Integer.valueOf(i6));
                }
                this.m_TrackSelectionOverride = new f0(e0VarB, arrayList);
                ExoPlayer exoPlayer = this.m_ExoPlayer;
                exoPlayer.d0(exoPlayer.q().a().W(2, false).S(this.m_TrackSelectionOverride).J());
            }
        }
        return true;
    }

    private boolean _IsPlaying() {
        if (this.m_ExoPlayer == null) {
            return false;
        }
        if (this.m_VideoState == 5) {
            return true;
        }
        if (IsSeeking() && this.m_ExoPlayer.r()) {
            return true;
        }
        return this.m_VideoState == 4 && this.m_ExoPlayer.r();
    }

    private l6.h buildDrmSessionManager(UUID uuid, Boolean bool, String str, String str2) {
        return new l6.h.b().d(bool.booleanValue()).b((Map) null).a(this);
    }

    private ChannelMap getChannelMap(int i) {
        if (m_ChannelMap == null) {
            initChannelMap();
        }
        if (i >= 0) {
            ChannelMap[] channelMapArr = m_ChannelMap;
            if (i < channelMapArr.length) {
                return channelMapArr[i];
            }
        }
        return ChannelMap.TBE_8_2;
    }

    private void initChannelMap() {
        try {
            ChannelMap[] channelMapArr = new ChannelMap[29];
            m_ChannelMap = channelMapArr;
            channelMapArr[0] = ChannelMap.TBE_8_2;
            m_ChannelMap[1] = ChannelMap.TBE_8;
            m_ChannelMap[2] = ChannelMap.TBE_6_2;
            m_ChannelMap[3] = ChannelMap.TBE_6;
            m_ChannelMap[4] = ChannelMap.TBE_4_2;
            m_ChannelMap[5] = ChannelMap.TBE_4;
            m_ChannelMap[6] = ChannelMap.TBE_8_PAIR0;
            m_ChannelMap[7] = ChannelMap.TBE_8_PAIR1;
            m_ChannelMap[8] = ChannelMap.TBE_8_PAIR2;
            m_ChannelMap[9] = ChannelMap.TBE_8_PAIR3;
            m_ChannelMap[10] = ChannelMap.TBE_CHANNEL0;
            m_ChannelMap[11] = ChannelMap.TBE_CHANNEL1;
            m_ChannelMap[12] = ChannelMap.TBE_CHANNEL2;
            m_ChannelMap[13] = ChannelMap.TBE_CHANNEL3;
            m_ChannelMap[14] = ChannelMap.TBE_CHANNEL4;
            m_ChannelMap[15] = ChannelMap.TBE_CHANNEL5;
            m_ChannelMap[16] = ChannelMap.TBE_CHANNEL6;
            m_ChannelMap[17] = ChannelMap.TBE_CHANNEL7;
            m_ChannelMap[18] = ChannelMap.HEADLOCKED_STEREO;
            m_ChannelMap[19] = ChannelMap.HEADLOCKED_CHANNEL0;
            m_ChannelMap[20] = ChannelMap.HEADLOCKED_CHANNEL1;
            m_ChannelMap[21] = ChannelMap.AMBIX_4;
            m_ChannelMap[22] = ChannelMap.AMBIX_4_2;
            m_ChannelMap[23] = ChannelMap.AMBIX_9;
            m_ChannelMap[24] = ChannelMap.AMBIX_9_2;
            m_ChannelMap[25] = ChannelMap.AMBIX_16;
            m_ChannelMap[26] = ChannelMap.AMBIX_16_2;
            m_ChannelMap[27] = ChannelMap.MONO;
            m_ChannelMap[28] = ChannelMap.STEREO;
        } catch (NoClassDefFoundError unused) {
            AVPLog.Error("Failed to initialise channel map", new Object[0]);
        }
    }

    public static void largeLog(String str, String str2) {
        if (str2.length() > 4000) {
            str2.substring(0, 4000);
            largeLog(str, str2.substring(4000));
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void AddMediaToCache(String str, String str2, double d, int i, int i2) {
        AddMediaToCache(str, str2, d, i, i2, -1.0d, -1, -1);
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean CanPlay() {
        int i = this.m_VideoState;
        return i == 0 || i == 6 || i == 7 || i == 5 || i == 8;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void CancelDownloadOfMediaToCache(String str) {
        if (this.m_bUltraBuild) {
            AVPLog.Debug("CancelDownloadOfMediaToCache() called: url = " + str, new Object[0]);
            CancelAndRemoveDownload(str);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void CloseVideoOnPlayer() {
        AVPLog.Debug("CloseVideo: CloseVideoOnPlayer() called | m_VideoState = " + this.m_VideoState, new Object[0]);
        if (this.m_VideoState != -1) {
            this.m_LastAbsoluteTime = 0L;
            _stop();
            f fVar = s_DownloadManager;
            if (fVar != null) {
                fVar.q(this);
            }
            ExoPlayer exoPlayer = this.m_ExoPlayer;
            if (exoPlayer != null) {
                exoPlayer.g((Surface) null);
                Manager.DestroySurface(this.m_iPlayerIndex);
            }
            this.m_bCreatingExoPlayer.set(false);
            this.m_bCreatedExoPlayer.set(false);
            this.m_MediaSource = null;
            this.m_TrackSelectionOverride = null;
            this.m_VideoState = -1;
            AVPLog.Debug("CloseVideoOnPlayer : m_VideoState = VideoState_Unknown", new Object[0]);
            this.m_bIsPlaying = false;
            this.m_LastPresentationTimeNS = 0L;
        }
        this.m_iCurrentOpenCloseCommand.set(-1);
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void DeinitializeVideoPlayer() {
        int i;
        r rVar;
        if (this.m_bUltraBuild && (i = s_iCacheReferenceCount) > 0 && (rVar = s_SimpleCache) != null) {
            int i2 = i - 1;
            s_iCacheReferenceCount = i2;
            if (i2 == 0) {
                rVar.A();
                s_SimpleCache = null;
                f fVar = s_DownloadManager;
                if (fVar != null) {
                    fVar.o();
                    s_DownloadManager = null;
                }
                if (s_HttpDataSourceFactory_ForDownload != null) {
                    s_HttpDataSourceFactory_ForDownload = null;
                }
            }
        }
        this.m_TrackSelector = null;
        this.m_MediaSource = null;
        this.m_TrackSelectionOverride = null;
        if (this.m_ExoPlayer != null) {
            AVPLog.Debug("Player_ExoPlayer.DeinitializeVideoPlayer - Releasing surface", new Object[0]);
            this.m_ExoPlayer.g((Surface) null);
        }
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.J(this);
            this.m_ExoPlayer.t(this);
            this.m_ExoPlayer.stop();
            this.m_ExoPlayer.release();
            this.m_ExoPlayer = null;
        }
        this.m_bCreatingExoPlayer.set(false);
        this.m_bCreatedExoPlayer.set(false);
        AudioEngine audioEngine = this.m_AudioEngine;
        if (audioEngine != null) {
            if (this.m_Sink != null) {
                this.m_Sink = null;
            }
            audioEngine.destroySpatDecoderQueue(this.m_Spat);
            this.m_AudioEngine.delete();
            this.m_Spat = null;
            this.m_AudioEngine = null;
            this.m_bPositionTrackingEnabled = false;
            this.m_bFocusEnabled = false;
        }
        System.gc();
        AVPLog.Debug("Player_ExoPlayer.DeinitializeVideoPlayer - END", new Object[0]);
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public int GetAudioBufferedSampleCount() {
        RenderersFactory_CustomDefault renderersFactory_CustomDefault = this.m_RenderersFactory;
        if (renderersFactory_CustomDefault != null) {
            return renderersFactory_CustomDefault.GetAudioBufferedSampleCount();
        }
        return 0;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public float GetBufferingProgressPercent() {
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer == null) {
            return 0.0f;
        }
        float fH = exoPlayer.H();
        this.m_fBufferingProgressPercent = fH;
        return fH;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    @Override // com.renderheads.AVPro.Video.Player_Base
    public double[] GetCachedMediaStatus(String str) {
        androidx.media3.exoplayer.offline.c cVarGetDownloadForId;
        double[] dArr = this.m_aCachedStatusReturn;
        dArr[0] = 0.0d;
        dArr[1] = 0.0d;
        if (!this.m_bUltraBuild) {
            return dArr;
        }
        if ((str.startsWith("http://") || str.startsWith("https://")) && (cVarGetDownloadForId = GetDownloadForId(Uri.parse(str).getPath())) != null) {
            int i = cVarGetDownloadForId.b;
            if (i == 0) {
                this.m_aCachedStatusReturn[0] = 1.0d;
            } else if (i == 1) {
                int i2 = cVarGetDownloadForId.f;
                if (i2 == 0) {
                    this.m_aCachedStatusReturn[0] = 1.0d;
                } else if (i2 != 2) {
                    this.m_aCachedStatusReturn[0] = 0.0d;
                } else {
                    this.m_aCachedStatusReturn[0] = 4.0d;
                }
            } else if (i == 2) {
                this.m_aCachedStatusReturn[0] = 1.0d;
            } else if (i == 3) {
                this.m_aCachedStatusReturn[0] = 2.0d;
            } else if (i == 4) {
                this.m_aCachedStatusReturn[0] = 3.0d;
            } else if (i == 5) {
                this.m_aCachedStatusReturn[0] = 0.0d;
            } else if (i == 7) {
                this.m_aCachedStatusReturn[0] = 1.0d;
            }
            this.m_aCachedStatusReturn[1] = cVarGetDownloadForId.b();
        }
        return this.m_aCachedStatusReturn;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public double GetCurrentAbsoluteTimestamp() {
        long currentPosition;
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer == null || exoPlayer.i0() == 1) {
            return 0.0d;
        }
        if (this.m_ExoPlayer.i0() == 2) {
            currentPosition = this.m_LastAbsoluteTime;
        } else {
            x5.d0 d0VarT = this.m_ExoPlayer.T();
            if (d0VarT == null) {
                System.out.println("[AVProVideoTimestampTest] timeline is null");
                return 0.0d;
            }
            int iJ0 = this.m_ExoPlayer.j0();
            if (d0VarT.p() <= iJ0) {
                return 0.0d;
            }
            x5.d0.c cVar = new x5.d0.c();
            currentPosition = cVar.f == -9223372036854775807L ? 0L : d0VarT.n(iJ0, cVar).f + this.m_ExoPlayer.getCurrentPosition();
            this.m_LastAbsoluteTime = currentPosition;
        }
        return currentPosition * 0.001d;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public double GetCurrentTimeS() {
        x5.d0.b bVarF;
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer == null) {
            return 0.0d;
        }
        x5.d0 d0VarT = exoPlayer.T();
        int iW = d0VarT != null ? this.m_ExoPlayer.w() : -1;
        long jN = 0;
        if (iW > -1 && iW < d0VarT.i() && (bVarF = d0VarT.f(iW, new x5.d0.b())) != null) {
            jN = bVarF.n();
        }
        return (this.m_ExoPlayer.getCurrentPosition() - jN) * 0.001d;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public long GetEstimatedBandwidthUsed() {
        i iVar = this.m_BandwidthMeter;
        if (iVar == null) {
            return 0L;
        }
        return iVar.b();
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public float[] GrabAudio(int i, int i2) {
        RenderersFactory_CustomDefault renderersFactory_CustomDefault = this.m_RenderersFactory;
        if (renderersFactory_CustomDefault != null) {
            return renderersFactory_CustomDefault.GrabAudio(i, i2);
        }
        return null;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean InitialisePlayer(final boolean z, final int i, final int i2, final int i3, int i4, boolean z2, int i5, int i6, int i7, int i8, double d, float f, float f2, final boolean z3, boolean z4) {
        String str;
        Context context = this.m_Context;
        if (context == null) {
            return false;
        }
        try {
            str = this.m_Context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str = "?";
        }
        String str2 = "AVProMobileVideo/" + str + " (Linux;Android " + Build.VERSION.RELEASE + ") ExoPlayerLib/1.8.0";
        this.m_UserAgent = str2;
        AVPLog.Debug(str2, new Object[0]);
        this.m_iMaxCacheSize = 262144000;
        this.m_iMaxCacheFileSize = 104857600;
        if (this.m_bUltraBuild) {
            if (s_SimpleCache == null) {
                s_DatabaseProvider = new c(this.m_Context);
                s_SimpleCache = new r(new File(this.m_Context.getExternalCacheDir(), "AVProMediaCache"), new p(), s_DatabaseProvider);
                s_HttpDataSourceFactory_ForDownload = new n.b().g(this.m_UserAgent);
                s_DownloadManager = new f(this.m_Context, s_DatabaseProvider, s_SimpleCache, s_HttpDataSourceFactory_ForDownload, new q());
                AVPLog.Debug("DownloadManager: Resuming all downloads", new Object[0]);
                s_DownloadManager.r();
            }
            s_iCacheReferenceCount++;
        }
        this.m_BandwidthMeter = z2 ? new i.b(this.m_Context).c(2147483647L).a() : i.n(this.m_Context);
        this.m_DrmSessionManagerProvider.m_DrmSessionManager = buildDrmSessionManager(UUID.randomUUID(), Boolean.TRUE, "", "");
        this.m_MainHandler = new Handler(this.m_Context.getMainLooper());
        LimitedAdaptiveTrackSelection.Factory factory = new LimitedAdaptiveTrackSelection.Factory(z5.i.a);
        this.m_LimitedAdaptiveTrackSelectionFactory = factory;
        factory.m_VideoStreamLimiter = this.m_VideoStreamLimiter;
        this.m_TrackSelector = new androidx.media3.exoplayer.trackselection.n(this.m_Context, this.m_LimitedAdaptiveTrackSelectionFactory);
        this.m_TrackSelectionOverride = null;
        AVPLog.Debug("iMinBufferMs: {0}, iMaxBufferMs: {1}, iBufferForPlaybackMs: {2}, iBufferForPlaybackAfterRebufferMs: {3}, prioritiseTimeOverSize: {4}", Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Boolean.valueOf(z4));
        androidx.media3.exoplayer.d.a aVar = new androidx.media3.exoplayer.d.a();
        aVar.b(i5, i6, i7, i8);
        aVar.c(z4);
        this.m_LoadControl = aVar.a();
        this.m_EventLogger = new PlayerEventLogger("AVPEventLogger", this);
        this.m_bPreferSoftwareDecoder = z;
        this.m_iUnityAudioSampleRate = i4;
        this.m_AudioSubsystem = i;
        this.m_iPeakBitrateBps = (int) d;
        this.m_iMaxWidth = (int) f;
        this.m_iMaxHeight = (int) f2;
        SetSetting_AudioSubsystem(i);
        SetSetting_Audio360ChannelIndex(i2);
        SetSetting_Audio360LatencyMS(i3);
        SetSetting_ForceEnableMediaCodecAsynchronousQueueing(z3);
        if (this.m_ExoPlayer == null && !this.m_bCreatingExoPlayer.get()) {
            this.m_bCreatingExoPlayer.set(true);
            ((Activity) this.m_Context).runOnUiThread(new Runnable() { // from class: com.renderheads.AVPro.Video.Player_ExoPlayer.1
                @Override // java.lang.Runnable
                public final void run() {
                    Player_ExoPlayer.this.CreateExoPlayer(i, i2, i3, z, z3);
                }
            });
        }
        return true;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void InternalUpdateAudioTrackInfoNew(int i) {
        androidx.media3.common.a aVarA;
        if (i >= 0) {
            Player_Base.TrackInfoForReturn[] trackInfoForReturnArr = this.m_aAudioTrackInfo;
            if (i >= trackInfoForReturnArr.length) {
                return;
            }
            trackInfoForReturnArr[i].m_aPart1[0] = null;
            trackInfoForReturnArr[i].m_aPart1[1] = null;
            double[] dArr = trackInfoForReturnArr[i].m_aPart2;
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
            if (this.m_ExoPlayer == null || i >= this.m_iNumberAudioTracks) {
                AVPLog.Debug("GetAudioTrackInfoNew: m_iNumberAudioTracks = " + this.m_iNumberAudioTracks, new Object[0]);
                return;
            }
            u.a aVarO = this.m_TrackSelector.o();
            if (aVarO == null) {
                AVPLog.Debug("GetAudioTrackInfoNew: mappedTrackInfo = NULL", new Object[0]);
                return;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < aVarO.d(); i3++) {
                if (this.m_ExoPlayer.X(i3) == 1) {
                    l1 l1VarF = aVarO.f(i3);
                    for (int i4 = 0; i4 < l1VarF.a; i4++) {
                        e0 e0VarB = l1VarF.b(i4);
                        for (int i5 = 0; i5 < e0VarB.a; i5++) {
                            if (i2 == i && (aVarA = e0VarB.a(i5)) != null) {
                                try {
                                    byte[][] bArr = this.m_aAudioTrackInfo[i].m_aPart1;
                                    String str = aVarA.b;
                                    bArr[0] = str != null ? str.getBytes("UTF-16LE") : null;
                                    byte[][] bArr2 = this.m_aAudioTrackInfo[i].m_aPart1;
                                    String str2 = aVarA.d;
                                    bArr2[1] = str2 != null ? str2.getBytes("UTF-16LE") : null;
                                } catch (UnsupportedEncodingException e) {
                                    AVPLog.Debug("[AVProVideo] : GetAudioTrackInfoNew : getBytes has thrown an exception : {0}", e.toString());
                                }
                                double[] dArr2 = this.m_aAudioTrackInfo[i].m_aPart2;
                                dArr2[0] = 1.0d;
                                int i6 = aVarA.j;
                                dArr2[1] = i6 > -1 ? i6 : 0.0d;
                                dArr2[2] = aVarA.H;
                                dArr2[3] = aVarA.G;
                                AVPLog.Verbose("GetAudioTrackInfoNew: format = " + aVarA.toString(), new Object[0]);
                                AVPLog.Verbose("GetAudioTrackInfoNew: uid = " + i + " | format.label = " + aVarA.b + " | format.language = " + aVarA.d + " | estimatedDataRate = " + this.m_aAudioTrackInfo[i].m_aPart2[1] + " | sampleRate = " + this.m_aAudioTrackInfo[i].m_aPart2[2] + " | channelCount = " + this.m_aAudioTrackInfo[i].m_aPart2[3], new Object[0]);
                                return;
                            }
                            i2++;
                        }
                    }
                }
            }
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void InternalUpdateTextTrackInfoNew(int i) {
        androidx.media3.common.a aVarA;
        if (i >= 0) {
            Player_Base.TrackInfoForReturn[] trackInfoForReturnArr = this.m_aTextTrackInfo;
            if (i >= trackInfoForReturnArr.length) {
                return;
            }
            trackInfoForReturnArr[i].m_aPart1[0] = null;
            trackInfoForReturnArr[i].m_aPart1[1] = null;
            double[] dArr = trackInfoForReturnArr[i].m_aPart2;
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
            if (this.m_ExoPlayer == null || i >= this.m_iNumberTextTracks) {
                AVPLog.Debug("GetTextTrackInfoNew: m_iNumberTextTracks = " + this.m_iNumberTextTracks, new Object[0]);
                return;
            }
            u.a aVarO = this.m_TrackSelector.o();
            if (aVarO == null) {
                AVPLog.Debug("GetTextTrackInfoNew: mappedTrackInfo = NULL", new Object[0]);
                return;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < aVarO.d(); i3++) {
                if (this.m_ExoPlayer.X(i3) == 3) {
                    l1 l1VarF = aVarO.f(i3);
                    for (int i4 = 0; i4 < l1VarF.a; i4++) {
                        e0 e0VarB = l1VarF.b(i4);
                        for (int i5 = 0; i5 < e0VarB.a; i5++) {
                            if (aVarO.g(i3, i4, i5) == 4) {
                                if (i2 == i && (aVarA = e0VarB.a(i5)) != null) {
                                    try {
                                        byte[][] bArr = this.m_aTextTrackInfo[i].m_aPart1;
                                        String str = aVarA.b;
                                        bArr[0] = str != null ? str.getBytes("UTF-16LE") : null;
                                        byte[][] bArr2 = this.m_aTextTrackInfo[i].m_aPart1;
                                        String str2 = aVarA.d;
                                        bArr2[1] = str2 != null ? str2.getBytes("UTF-16LE") : null;
                                    } catch (UnsupportedEncodingException e) {
                                        AVPLog.Debug("[AVProVideo] : GetTextTrackInfoNew : getBytes has thrown an exception : {0}", e.toString());
                                    }
                                    double[] dArr2 = this.m_aTextTrackInfo[i].m_aPart2;
                                    dArr2[0] = 1.0d;
                                    int i6 = aVarA.j;
                                    dArr2[1] = i6 > -1 ? i6 : 0.0d;
                                    AVPLog.Verbose("GetTextTrackInfoNew: format = " + aVarA.toString(), new Object[0]);
                                    AVPLog.Verbose("GetTextTrackInfoNew: uid = " + i + " | format.label = " + aVarA.b + " | format.language = " + aVarA.d + " | estimatedDataRate = " + this.m_aTextTrackInfo[i].m_aPart2[1], new Object[0]);
                                    return;
                                }
                                i2++;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void InternalUpdateVideoTrackInfoNew(int i) {
        int i2;
        int i3;
        androidx.media3.common.a aVar;
        androidx.media3.common.a aVar2;
        if (i < 0 || i >= this.m_aVideoTrackInfo.length) {
            return;
        }
        StringBuilder sb = new StringBuilder("GetVideoTrackInfoNew CALLED | m_iCurrentVideoTrackIndex = ");
        sb.append(this.m_iCurrentVideoTrackIndex);
        sb.append(" | m_ExoPlayer.getVideoFormat() = ");
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        sb.append(exoPlayer != null ? exoPlayer.N() : SafeJsonPrimitive.NULL_STRING);
        sb.append(" | m_Video_Format = ");
        sb.append(this.m_Video_Format);
        AVPLog.Verbose(sb.toString(), new Object[0]);
        Player_Base.TrackInfoForReturn[] trackInfoForReturnArr = this.m_aVideoTrackInfo;
        trackInfoForReturnArr[i].m_aPart1[0] = null;
        int i4 = 1;
        trackInfoForReturnArr[i].m_aPart1[1] = null;
        double[] dArr = trackInfoForReturnArr[i].m_aPart2;
        dArr[0] = 0.0d;
        dArr[1] = 0.0d;
        int i5 = 2;
        dArr[2] = 0.0d;
        dArr[3] = 0.0d;
        dArr[4] = 0.0d;
        dArr[5] = 0.0d;
        dArr[6] = 0.0d;
        androidx.media3.exoplayer.trackselection.n nVar = this.m_TrackSelector;
        u.a aVarO = nVar != null ? nVar.o() : null;
        if (aVarO == null || this.m_ExoPlayer == null) {
            return;
        }
        int i6 = 0;
        while (i6 < aVarO.d()) {
            if (this.m_ExoPlayer.X(i6) == i5) {
                l1 l1VarF = aVarO.f(i6);
                int i7 = 0;
                int i8 = 0;
                while (i7 < l1VarF.a) {
                    e0 e0VarB = l1VarF.b(i7);
                    int i9 = i5;
                    if (l1VarF.a != i4) {
                        i2 = 0;
                        i3 = i4;
                        while (true) {
                            if (i2 >= e0VarB.a) {
                                i4 = 0;
                                i2 = -1;
                                break;
                            } else {
                                if (aVarO.g(i6, i7, i2) == 4) {
                                    i4 = i3;
                                    break;
                                }
                                i2++;
                            }
                        }
                    } else {
                        i2 = 0;
                        i3 = i4;
                    }
                    if (i4 != 0) {
                        if (i8 == i) {
                            this.m_aVideoTrackInfo[i].m_aPart2[0] = 1.0d;
                            if (i == this.m_iCurrentVideoTrackIndex && (aVar2 = this.m_Video_Format) != null) {
                                AVPLog.Verbose("GetVideoTrackInfoNew: videoFormat = " + aVar2.toString(), new Object[0]);
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= e0VarB.a) {
                                        aVar = null;
                                        break;
                                    } else {
                                        if (e0VarB.a(i10).a == aVar2.a) {
                                            aVar = aVar2;
                                            break;
                                        }
                                        i10++;
                                    }
                                }
                            } else {
                                aVar = null;
                                break;
                            }
                            if (aVar != null) {
                                try {
                                    byte[][] bArr = this.m_aVideoTrackInfo[i].m_aPart1;
                                    String str = aVar.b;
                                    bArr[0] = str == null ? null : str.getBytes("UTF-16LE");
                                    byte[][] bArr2 = this.m_aVideoTrackInfo[i].m_aPart1;
                                    String str2 = aVar.d;
                                    bArr2[i3] = str2 == null ? null : str2.getBytes("UTF-16LE");
                                } catch (UnsupportedEncodingException e) {
                                    AVPLog.Debug("[AVProVideo] : GetVideoTrackInfoNew : getBytes has thrown an exception : {0}", e.toString());
                                }
                                double[] dArr2 = this.m_aVideoTrackInfo[i].m_aPart2;
                                dArr2[i3] = aVar.j;
                                dArr2[i9] = aVar.v * aVar.B;
                                dArr2[3] = aVar.w;
                                dArr2[4] = aVar.z;
                                dArr2[5] = aVar.A;
                                dArr2[6] = aVar.D;
                            } else {
                                androidx.media3.common.a aVarA = i2 > -1 ? e0VarB.a(i2) : null;
                                if (aVarA != null) {
                                    try {
                                        byte[][] bArr3 = this.m_aVideoTrackInfo[i].m_aPart1;
                                        String str3 = aVarA.b;
                                        bArr3[0] = str3 == null ? null : str3.getBytes("UTF-16LE");
                                        byte[][] bArr4 = this.m_aVideoTrackInfo[i].m_aPart1;
                                        String str4 = aVarA.d;
                                        bArr4[i3] = str4 == null ? null : str4.getBytes("UTF-16LE");
                                    } catch (UnsupportedEncodingException e2) {
                                        AVPLog.Debug("[AVProVideo] : GetVideoTrackInfoNew : getBytes has thrown an exception : {0}", e2.toString());
                                    }
                                    double[] dArr3 = this.m_aVideoTrackInfo[i].m_aPart2;
                                    dArr3[i3] = aVarA.j;
                                    dArr3[i9] = aVarA.v * aVarA.B;
                                    dArr3[3] = aVarA.w;
                                    dArr3[4] = aVarA.z;
                                    dArr3[5] = aVarA.A;
                                    dArr3[6] = aVarA.D;
                                }
                            }
                            if (aVar == null) {
                                AVPLog.Verbose("GetVideoTrackInfoNew: uid = " + i + " | bitrate = " + this.m_aVideoTrackInfo[i].m_aPart2[i3] + " | width = " + this.m_aVideoTrackInfo[i].m_aPart2[i9] + " | height = " + this.m_aVideoTrackInfo[i].m_aPart2[3] + " | frameRate = " + this.m_aVideoTrackInfo[i].m_aPart2[4] + " | rotationDegrees = " + this.m_aVideoTrackInfo[i].m_aPart2[5], new Object[0]);
                                return;
                            }
                            AVPLog.Verbose("GetVideoTrackInfoNew: uid = " + i + " | format.label = " + aVar.b + " | format.language = " + aVar.d + " | bitrate = " + this.m_aVideoTrackInfo[i].m_aPart2[i3] + " | width = " + this.m_aVideoTrackInfo[i].m_aPart2[i9] + " | height = " + this.m_aVideoTrackInfo[i].m_aPart2[3] + " | frameRate = " + this.m_aVideoTrackInfo[i].m_aPart2[4] + " | rotationDegrees = " + this.m_aVideoTrackInfo[i].m_aPart2[5], new Object[0]);
                            return;
                        }
                        i8++;
                    }
                    i7++;
                    i5 = i9;
                    i4 = i3;
                }
            }
            i6++;
            i5 = i5;
            i4 = i4;
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean IsFinished() {
        return this.m_VideoState == 8;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean IsMediaCachingSupported() {
        return this.m_bUltraBuild;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean IsPaused() {
        return this.m_VideoState == 7;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean IsPlaying() {
        return this.m_bIsPlaying;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean IsSeeking() {
        return this.m_bIsSeeking;
    }

    @Override // com.renderheads.AVPro.Video.AudioInfoListener
    public void NumberOfChannelsChanged(int i) {
        AVPLog.Debug("NumberOfChannelsChanged: channels = " + i, new Object[0]);
        this.m_iCurrentAudioTrack_NumChannels = i;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean OpenVideoFromFileInternal(String str, long j, String str2, int i, final int i2, final int i3, final int i4, final boolean z, boolean z2, final boolean z3) {
        boolean z4;
        List<StreamKey> list;
        boolean z5;
        boolean z6 = false;
        if (this.m_bDebugLogStateChange) {
            StringBuilder sb = new StringBuilder("OpenVideoFromFileInternal | m_ExoPlayer.getPlaybackState() = ");
            ExoPlayer exoPlayer = this.m_ExoPlayer;
            sb.append(exoPlayer != null ? Integer.valueOf(exoPlayer.i0()) : null);
            sb.append(" | m_VideoState = ");
            sb.append(this.m_VideoState);
            AVPLog.Debug(sb.toString(), new Object[0]);
        }
        if (this.m_ExoPlayer == null) {
            if (!this.m_bCreatingExoPlayer.get()) {
                this.m_bCreatingExoPlayer.set(true);
                ((Activity) this.m_Context).runOnUiThread(new Runnable() { // from class: com.renderheads.AVPro.Video.Player_ExoPlayer.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        Player_ExoPlayer.this.CreateExoPlayer(i2, i3, i4, z, z3);
                    }
                });
            }
            return false;
        }
        this.m_ForcedFileFormat = i;
        this.m_bIsPlaying = false;
        this.m_LastPresentationTimeNS = 0L;
        boolean z7 = str.startsWith("http://") || str.startsWith("https://");
        boolean z8 = this.m_bUltraBuild;
        boolean z9 = z8 && z7;
        String str3 = z8 ? str2 : null;
        ExoPlayer exoPlayer2 = this.m_ExoPlayer;
        if (exoPlayer2 == null || this.m_VideoState == 2 || !(exoPlayer2.i0() == 1 || this.m_ExoPlayer.i0() == 3)) {
            StringBuilder sb2 = new StringBuilder("OpenVideoFromFileInternal WILL RETURN FALSE: m_ExoPlayer = ");
            sb2.append(this.m_ExoPlayer);
            sb2.append(" | m_VideoState = ");
            sb2.append(this.m_VideoState);
            sb2.append(" | m_ExoPlayer.getPlaybackState() = ");
            ExoPlayer exoPlayer3 = this.m_ExoPlayer;
            sb2.append(exoPlayer3 != null ? Integer.valueOf(exoPlayer3.i0()) : "NULL");
            AVPLog.Debug(sb2.toString(), new Object[0]);
        } else {
            if (z9) {
                AVPLog.Debug("OpenVideoFromFileInternal: looking to playback from cache", new Object[0]);
                androidx.media3.exoplayer.offline.c cVarGetDownloadForId = GetDownloadForId(Uri.parse(str).getPath());
                if (cVarGetDownloadForId != null) {
                    AVPLog.Debug("OpenVideoFromFileInternal: have a download : state = " + cVarGetDownloadForId.b, new Object[0]);
                    int i5 = cVarGetDownloadForId.b;
                    if (i5 != 0) {
                        if (i5 != 1) {
                            if (i5 != 2 && i5 != 3) {
                                if (i5 != 4 && i5 != 5) {
                                    if (i5 != 7) {
                                        LogInstrumentation.i("AVProVideo", "OpenVideoFromFileInternal: Unknown download state : " + cVarGetDownloadForId.b);
                                        z4 = z9;
                                        list = null;
                                        z5 = true;
                                    } else {
                                        AVPLog.Debug("OpenVideoFromFileInternal: Gonna have to wait to open/play from cache due to state = " + cVarGetDownloadForId.b, new Object[0]);
                                        this.m_iCurrentOpenCloseCommand.set(-1);
                                        z4 = z9;
                                        list = null;
                                        z5 = false;
                                    }
                                }
                            }
                        }
                        AVPLog.Debug("OpenVideoFromFileInternal: NOT going to be opening/playing from cache - state not good : " + cVarGetDownloadForId.b, new Object[0]);
                    }
                    DownloadRequest downloadRequest = cVarGetDownloadForId.a;
                    List<StreamKey> list2 = downloadRequest != null ? downloadRequest.d : null;
                    StringBuilder sb3 = new StringBuilder("OpenVideoFromFileInternal: already ");
                    sb3.append(cVarGetDownloadForId.b == 3 ? "cached" : "caching");
                    sb3.append(" | request = ");
                    sb3.append(cVarGetDownloadForId.a.toString());
                    sb3.append(" | streamKeys = ");
                    sb3.append(list2.toString());
                    AVPLog.Debug(sb3.toString(), new Object[0]);
                    list = list2;
                    z4 = z9;
                    z5 = true;
                } else {
                    AVPLog.Debug("OpenVideoFromFileInternal: NO cached/downloaded data", new Object[0]);
                }
                list = null;
                z4 = false;
                z5 = true;
            } else {
                z4 = z9;
                list = null;
                z5 = true;
            }
            if (z5) {
                AVPLog.Debug("OpenVideoFromFileInternal: building media source and calling prepare", new Object[0]);
                this.m_ExoPlayer.M(false);
                d0 d0VarBuildMediaSource = BuildMediaSource(str, j, str3, z4, list, z2);
                this.m_MediaSource = d0VarBuildMediaSource;
                if (d0VarBuildMediaSource != null) {
                    this.m_LastAbsoluteTime = 0L;
                    this.m_Video_Format = null;
                    this.m_VideoState = 2;
                    AVPLog.Debug("OpenVideoFromFileInternal : m_VideoState = VideoState_Preparing", new Object[0]);
                    this.m_ExoPlayer.C(this.m_MediaSource, true);
                    this.m_ExoPlayer.f();
                    z6 = true;
                } else {
                    System.out.println("[AVProVideo] error failed to prepare");
                }
            }
        }
        this.m_iCurrentOpenCloseCommand.set(-1);
        return z6;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void PauseDownloadOfMediaToCache(String str) {
        if (!this.m_bUltraBuild || str == null || str.isEmpty()) {
            return;
        }
        String path = Uri.parse(str).getPath();
        f fVar = s_DownloadManager;
        if (fVar != null) {
            fVar.t(path, 2);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void PlayerRenderUpdate() {
        UpdateVideoMetadata();
        super.PlayerRenderUpdate();
        this.m_bIsPlaying = _IsPlaying();
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void PlayerRendererSetup() {
        super.PlayerRendererSetup();
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void RemoveMediaFromCache(String str) {
        if (this.m_bUltraBuild) {
            AVPLog.Debug("RemoveMediaFromCache() called: url = " + str, new Object[0]);
            CancelAndRemoveDownload(str);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void ResumeDownloadOfMediaToCache(String str) {
        if (!this.m_bUltraBuild || str == null || str.isEmpty()) {
            return;
        }
        String path = Uri.parse(str).getPath();
        f fVar = s_DownloadManager;
        if (fVar != null) {
            fVar.t(path, 0);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetFocusEnabled(boolean z) {
        if (this.m_bFocusEnabled != z) {
            SpatDecoderQueue spatDecoderQueue = this.m_Spat;
            if (spatDecoderQueue != null) {
                spatDecoderQueue.enableFocus(z, true);
            }
            this.m_bFocusEnabled = z;
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetFocusProps(float f, float f2) {
        SpatDecoderQueue spatDecoderQueue = this.m_Spat;
        if (spatDecoderQueue != null) {
            spatDecoderQueue.setFocusProperties(f, f2);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetFocusRotation(float f, float f2, float f3, float f4) {
        SpatDecoderQueue spatDecoderQueue = this.m_Spat;
        if (spatDecoderQueue != null) {
            spatDecoderQueue.setFocusOrientationQuat(new TBQuat(f, f2, f3, f4));
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetHeadRotation(float f, float f2, float f3, float f4) {
        SetPositionTrackingEnabled(true);
        AudioEngine audioEngine = this.m_AudioEngine;
        if (audioEngine != null) {
            audioEngine.setListenerRotation(new TBQuat(f, f2, f3, f4));
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetLooping(boolean z) {
        AVPLog.Debug("Player_ExoPlayer.SetLooping - bLooping: {0}", Boolean.valueOf(z));
        this.m_bLooping = z;
        RemoveDuplicateCommand(Player_Base.VideoCommand_SetLooping);
        AddVideoCommandInt(Player_Base.VideoCommand_SetLooping, 0);
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetPlayerSurface(Surface surface) {
        AVPLog.Debug("SetPlayerSurface - surface: " + surface, new Object[0]);
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer == null) {
            AVPLog.Debug("Failed to set the player's surface, no exoplayer instance", new Object[0]);
        } else {
            exoPlayer.g(surface);
            this.m_bVideo_RenderSurfaceCreated.set(true);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetPositionTrackingEnabled(boolean z) {
        if (this.m_bPositionTrackingEnabled != z) {
            AudioEngine audioEngine = this.m_AudioEngine;
            if (audioEngine != null) {
                audioEngine.enablePositionalTracking(z, new TBVector(0.0f, 0.0f, 0.0f));
            }
            this.m_bPositionTrackingEnabled = z;
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean SetPreferredVideoResolutionAndBitrate(int i, int i2, int i3) {
        if (i == this.m_iMaxWidth && i2 == this.m_iMaxHeight && i3 == this.m_iPeakBitrateBps) {
            return false;
        }
        this.m_iMaxWidth = i;
        this.m_iMaxHeight = i2;
        this.m_iPeakBitrateBps = i3;
        LimitedAdaptiveTrackSelection.VideoStreamLimiter videoStreamLimiter = this.m_VideoStreamLimiter;
        videoStreamLimiter.m_bDirty = (videoStreamLimiter.m_iMaxWidth == i && videoStreamLimiter.m_iMaxHeight == i2 && videoStreamLimiter.m_iMaxBitrate == i3) ? false : true;
        videoStreamLimiter.m_iMaxWidth = i;
        videoStreamLimiter.m_iMaxHeight = i2;
        videoStreamLimiter.m_iMaxBitrate = i3;
        return false;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetSurface(Surface surface) {
        AVPLog.Debug("surface: " + surface, new Object[0]);
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer == null) {
            AVPLog.Debug("No exoplayer instance?", new Object[0]);
        } else {
            exoPlayer.g(surface);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public long UpdateAPITextureTimestampNS() {
        return this.m_LastPresentationTimeNS;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void UpdateAudioVolumes() {
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.d(!this.m_AudioMuted ? this.m_AudioVolume : 0.0f);
        }
        RenderersFactory_CustomDefault renderersFactory_CustomDefault = this.m_RenderersFactory;
        if (renderersFactory_CustomDefault != null) {
            renderersFactory_CustomDefault.setAudioPan(this.m_AudioPan);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void UpdateLooping() {
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.k0(this.m_bLooping ? 2 : 0);
            AVPLog.Debug("Player_ExoPlayer.UpdateLooping - Looping set to: {0}", Boolean.valueOf(this.m_bLooping));
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void UpdateVideoMetadata() {
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer != null) {
            androidx.media3.common.a aVar = this.m_Video_Format;
            if (aVar != null) {
                this.m_fSourceVideoFrameRate = aVar.z;
                this.m_iSourceVideoBitrate = aVar.j;
                this.m_SourceVideoId = aVar.a;
                this.m_iSourceVideoStereoMode = aVar.D;
            }
            androidx.media3.common.a aVarH0 = exoPlayer.h0();
            if (aVarH0 != null) {
                this.m_iSourceAudioBitrate = aVarH0.j;
                this.m_SourceAudioId = aVarH0.a;
            }
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public double[] _GetBufferedTimeRanges() {
        return CalculateBufferedTimeRangeForPeriod();
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public String _GetCurrentTextCue() {
        String str = "";
        synchronized (this.m_TextCues_LOCK) {
            try {
                if (this.m_TextCues != null) {
                    for (int i = 0; i < this.m_TextCues.size(); i++) {
                        str = str + ((Object) this.m_TextCues.get(i).a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public double[] _GetSeekableTimeRanges() {
        return CalculateSeekableTimeRangeForPeriod();
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public TimedMetadata _GetTimedMetadata() {
        if (this.m_TimedMetadataDeque.isEmpty()) {
            return null;
        }
        return this.m_TimedMetadataDeque.poll();
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean _SetAudioTrack(int i) {
        u.a aVarO;
        AVPLog.Debug("SetAudioTrack called: iTrackIndex = " + i + " | m_iCurrentAudioTrackIndex = " + this.m_iCurrentAudioTrackIndex, new Object[0]);
        if (this.m_ExoPlayer == null || i == this.m_iCurrentAudioTrackIndex || (aVarO = this.m_TrackSelector.o()) == null) {
            return false;
        }
        boolean zClearTrackSelectionForRenderType = ClearTrackSelectionForRenderType(aVarO, 1, this.m_iCurrentAudioTrackIndex);
        this.m_TrackSelectionOverride = null;
        this.m_iCurrentAudioTrackIndex = -1;
        this.m_bAudioTracksDirty_Internal.set(true);
        if (i >= 0 && i < this.m_iNumberAudioTracks) {
            boolean zSetTrackSelectionForRenderType = SetTrackSelectionForRenderType(aVarO, 1, i);
            if (!zClearTrackSelectionForRenderType && !zSetTrackSelectionForRenderType) {
                return false;
            }
            ExoPlayer exoPlayer = this.m_ExoPlayer;
            exoPlayer.d0(exoPlayer.q().a().W(1, false).S(this.m_TrackSelectionOverride).J());
            this.m_iCurrentAudioTrackIndex = i;
            return true;
        }
        return false;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean _SetTextTrack(int i) {
        u.a aVarO;
        AVPLog.Debug("SetTextTrack called: iTrackIndex = " + i + " | m_iCurrentTextTrackIndex = " + this.m_iCurrentTextTrackIndex, new Object[0]);
        if (this.m_ExoPlayer == null || i == this.m_iCurrentTextTrackIndex || (aVarO = this.m_TrackSelector.o()) == null) {
            return false;
        }
        this.m_TrackSelectionOverride = null;
        boolean zClearTrackSelectionForRenderType = ClearTrackSelectionForRenderType(aVarO, 3, this.m_iCurrentTextTrackIndex);
        this.m_iCurrentTextTrackIndex = -1;
        synchronized (this.m_TextCues_LOCK) {
            this.m_TextCues = null;
        }
        this.m_bTextTracksDirty_Internal.set(true);
        if (i < 0 || i >= this.m_iNumberTextTracks) {
            return false;
        }
        boolean zSetTrackSelectionForRenderType = SetTrackSelectionForRenderType(aVarO, 3, i);
        if (!zClearTrackSelectionForRenderType && !zSetTrackSelectionForRenderType) {
            return false;
        }
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        exoPlayer.d0(exoPlayer.q().a().W(3, false).S(this.m_TrackSelectionOverride).J());
        this.m_iCurrentTextTrackIndex = i;
        return true;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean _SetVideoTrack(int i) {
        u.a aVarO;
        int i2;
        int i3;
        int i4;
        AVPLog.Debug("_SetVideoTrack : iTrackIndex = " + i + " | m_iCurrentVideoTrackIndex = " + this.m_iCurrentVideoTrackIndex, new Object[0]);
        if (this.m_ExoPlayer == null) {
            return false;
        }
        if ((i == this.m_iCurrentVideoTrackIndex && this.m_iCurrentVideoVariantIndex < 0) || i < 0 || i >= this.m_iNumberVideoTracks || (aVarO = this.m_TrackSelector.o()) == null) {
            return false;
        }
        boolean z = this.m_iMaxWidth > 0 && this.m_iMaxHeight > 0 && this.m_iCurrentVideoVariantIndex < 0;
        for (int i5 = 0; i5 < aVarO.d(); i5++) {
            if (this.m_ExoPlayer.X(i5) == 2) {
                l1 l1VarF = aVarO.f(i5);
                if (i < l1VarF.a) {
                    ArrayList arrayList = new ArrayList();
                    e0 e0VarB = l1VarF.b(i);
                    int i6 = Integer.MAX_VALUE;
                    int i7 = -1;
                    for (int i8 = 0; i8 < e0VarB.a; i8++) {
                        androidx.media3.common.a aVarA = e0VarB.a(i8);
                        int i9 = aVarA.v;
                        if (i9 > 0 && (i2 = aVarA.w) > 0) {
                            if ((z || this.m_iPeakBitrateBps <= 0 || e0VarB.a == 1) && (i3 = i9 * i2) < i6) {
                                i7 = i8;
                                i6 = i3;
                            }
                            if (aVarO.g(i5, i, i8) == 4 && ((!z || (aVarA.v <= this.m_iMaxWidth && aVarA.w <= this.m_iMaxHeight)) && ((i4 = this.m_iPeakBitrateBps) <= 0 || aVarA.j <= i4))) {
                                arrayList.add(Integer.valueOf(i8));
                            }
                        }
                    }
                    if (i7 > -1 && arrayList.size() == 0) {
                        arrayList.add(Integer.valueOf(i7));
                    }
                    this.m_bVideo_AcceptCommands.set(false);
                    AVPLog.Info("_SetVideoTrack : m_bVideo_AcceptCommands.set( false )", new Object[0]);
                    this.m_bVideo_FormatSet.set(false);
                    this.m_bVideo_ReadyStateSet.set(false);
                    this.m_Video_Format = null;
                    this.m_TrackSelectionOverride = new f0(e0VarB, arrayList);
                    ExoPlayer exoPlayer = this.m_ExoPlayer;
                    exoPlayer.d0(exoPlayer.q().a().W(2, false).S(this.m_TrackSelectionOverride).J());
                    this.m_iCurrentVideoTrackIndex = i;
                    this.m_iCurrentVideoVariantIndex = -1;
                    AVPLog.Debug("_SetVideoTrack : m_iCurrentVideoVariantIndex = " + this.m_iCurrentVideoVariantIndex, new Object[0]);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _SetVideoVariant(int i) {
        int i2;
        int i3;
        AVPLog.Debug("[AVProVideo] : _SetVideoVariant | m_iCurrentVideoTrackIndex = " + this.m_iCurrentVideoTrackIndex + " | iVariantIndex = " + i, new Object[0]);
        if (this.m_ExoPlayer == null || (i2 = this.m_iCurrentVideoTrackIndex) < 0 || this.m_iCurrentVideoVariantIndex == i) {
            return;
        }
        List<Player_Base.VideoTrackVariants> list = this.m_lVideoTrackVariantsInfo;
        Player_Base.VideoTrackVariants videoTrackVariants = list != null ? list.get(i2) : null;
        if (videoTrackVariants == null || videoTrackVariants.m_lVariantsForReturn.size() >= 2) {
            if (i < 0) {
                _SetVideoTrack(this.m_iCurrentVideoTrackIndex);
                return;
            }
            u.a aVarO = this.m_TrackSelector.o();
            if (aVarO == null) {
                return;
            }
            AVPLog.Debug("[AVProVideo] : _SetVideoVariant 1 | mappedTrackInfo.getRendererCount() = " + aVarO.d(), new Object[0]);
            int i4 = 0;
            for (int i5 = 0; i5 < aVarO.d(); i5++) {
                if (this.m_ExoPlayer.X(i5) == 2) {
                    AVPLog.Debug("[AVProVideo] : _SetVideoVariant 2", new Object[0]);
                    l1 l1VarF = aVarO.f(i5);
                    e0 e0VarB = (l1VarF == null || (i3 = this.m_iCurrentVideoTrackIndex) >= l1VarF.a) ? null : l1VarF.b(i3);
                    if (e0VarB != null) {
                        for (int i6 = 0; i6 < e0VarB.a; i6++) {
                            androidx.media3.common.a aVarA = e0VarB.a(i6);
                            if (aVarA != null && aVarA.v > 0 && aVarA.w > 0 && (aVarA.f & 16384) == 0 && aVarO.g(i5, this.m_iCurrentVideoTrackIndex, i6) == 4) {
                                if (i4 == i) {
                                    AVPLog.Debug("[AVProVideo] : _SetVideoVariant 3 : " + aVarA.toString(), new Object[0]);
                                    AVPLog.Debug("[AVProVideo] : _SetVideoVariant 4 : Doing it", new Object[0]);
                                    this.m_bVideo_AcceptCommands.set(false);
                                    AVPLog.Info("_SetVideoVariant : m_bVideo_AcceptCommands.set( false )", new Object[0]);
                                    this.m_bVideo_FormatSet.set(false);
                                    this.m_bVideo_ReadyStateSet.set(false);
                                    this.m_Video_Format = null;
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(Integer.valueOf(i6));
                                    this.m_TrackSelectionOverride = new f0(e0VarB, arrayList);
                                    ExoPlayer exoPlayer = this.m_ExoPlayer;
                                    exoPlayer.d0(exoPlayer.q().a().W(3, false).S(this.m_TrackSelectionOverride).J());
                                    this.m_iCurrentVideoVariantIndex = i;
                                    AVPLog.Debug("_SetVideoVariant : m_iCurrentVideoVariantIndex = " + this.m_iCurrentVideoVariantIndex, new Object[0]);
                                    return;
                                }
                                i4++;
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _pause() {
        int i;
        if (this.m_bDebugLogStateChange) {
            AVPLog.Debug("AVProVideo", "_pause called : m_VideoState = " + this.m_VideoState);
        }
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer == null || (i = this.m_VideoState) == 6 || i == 8) {
            return;
        }
        exoPlayer.M(false);
        this.m_VideoState = 7;
        AVPLog.Debug("_pause : m_VideoState = VideoState_Paused", new Object[0]);
        AudioEngine audioEngine = this.m_AudioEngine;
        if (audioEngine != null) {
            audioEngine.suspend();
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _play() {
        if (this.m_bDebugLogStateChange) {
            AVPLog.Debug("_play called", new Object[0]);
        }
        if (this.m_ExoPlayer != null) {
            AVPLog.Debug("_play: m_VideoState = " + this.m_VideoState, new Object[0]);
            if (this.m_VideoState == 0) {
                this.m_VideoState = 2;
                AVPLog.Debug("_play : m_VideoState = VideoState_Preparing", new Object[0]);
                this.m_ExoPlayer.C(this.m_MediaSource, false);
                this.m_ExoPlayer.f();
            } else {
                this.m_VideoState = 5;
                AVPLog.Debug("_play : m_VideoState = VideoState_Playing", new Object[0]);
            }
            this.m_ExoPlayer.M(true);
            AudioEngine audioEngine = this.m_AudioEngine;
            if (audioEngine != null) {
                audioEngine.start();
            }
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _seek(long j) {
        x5.d0.b bVarF;
        v vVar = this.m_Sink;
        if (vVar != null) {
            vVar.reset();
            this.m_Spat.flushQueue();
        }
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer != null) {
            x5.d0 d0VarT = exoPlayer.T();
            int iW = d0VarT != null ? this.m_ExoPlayer.w() : -1;
            long jN = 0;
            if (iW > -1 && iW < d0VarT.i() && (bVarF = d0VarT.f(iW, new x5.d0.b())) != null) {
                jN = bVarF.n();
            }
            this.m_bVideo_ReadyStateSet.set(false);
            this.m_bVideo_AcceptCommands.set(false);
            this.m_bVideoTracksDirty_Internal.set(false);
            this.m_ExoPlayer.m0(f6.l0.c);
            this.m_bIsSeeking = true;
            this.m_bFinishedSeeking = false;
            AVPLog.Debug("_seek : Seeking to " + j + "ms", new Object[0]);
            this.m_ExoPlayer.seekTo(j + jN);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _seekFast(long j) {
        x5.d0.b bVarF;
        v vVar = this.m_Sink;
        if (vVar != null) {
            vVar.reset();
            this.m_Spat.flushQueue();
        }
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer != null) {
            x5.d0 d0VarT = exoPlayer.T();
            int iW = d0VarT != null ? this.m_ExoPlayer.w() : -1;
            long jN = 0;
            if (iW > -1 && iW < d0VarT.i() && (bVarF = d0VarT.f(iW, new x5.d0.b())) != null) {
                jN = bVarF.n();
            }
            this.m_bVideo_ReadyStateSet.set(false);
            this.m_bVideo_AcceptCommands.set(false);
            this.m_bVideoTracksDirty_Internal.set(false);
            this.m_ExoPlayer.m0(f6.l0.d);
            this.m_bIsSeeking = true;
            this.m_bFinishedSeeking = false;
            AVPLog.Debug("_seekFast : Seeking (fast) to " + j + "ms", new Object[0]);
            this.m_ExoPlayer.seekTo(j + jN);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _seekWithTolerances(long j, long j2, long j3) {
        x5.d0.b bVarF;
        v vVar = this.m_Sink;
        if (vVar != null) {
            vVar.reset();
            this.m_Spat.flushQueue();
        }
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer != null) {
            x5.d0 d0VarT = exoPlayer.T();
            int iW = d0VarT != null ? this.m_ExoPlayer.w() : -1;
            long jN = 0;
            if (iW > -1 && iW < d0VarT.i() && (bVarF = d0VarT.f(iW, new x5.d0.b())) != null) {
                jN = bVarF.n();
            }
            AVPLog.Debug("_seekWithTolerances : Seeking to " + j + "ms | toleranceBeforeUs = " + j2 + "us | toleranceAfterUs = " + j3 + OTCCPAGeolocationConstants.US, new Object[0]);
            this.m_bVideo_ReadyStateSet.set(false);
            this.m_bVideo_AcceptCommands.set(false);
            this.m_bVideoTracksDirty_Internal.set(false);
            this.m_ExoPlayer.m0(new f6.l0(j2, j3));
            this.m_bIsSeeking = true;
            this.m_bFinishedSeeking = false;
            this.m_ExoPlayer.seekTo(j + jN);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _setPlaybackRate(float f) {
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer != null) {
            if (f <= 0.0f) {
                y yVarC = exoPlayer.c();
                if (yVarC != null) {
                    AVPLog.Debug("_setPlaybackRate : MAYBE PAUSE | m_bPlaybackRateSetPaused = " + this.m_bPlaybackRateSetPaused + " | IsPlaying() = " + IsPlaying() + " | currParams.speed = " + yVarC.a + " | m_fPlaybackRate = " + this.m_fPlaybackRate + " | m_ExoPlayer.getPlayWhenReady() = " + this.m_ExoPlayer.r(), new Object[0]);
                }
                this.m_bPlaybackRateSetPaused = IsPaused();
                AVPLog.Debug("_setPlaybackRate : IsPaused() = " + IsPaused(), new Object[0]);
                if (!this.m_bPlaybackRateSetPaused) {
                    _pause();
                }
                this.m_fPlaybackRate = 0.0f;
            } else {
                try {
                    y yVarC2 = exoPlayer.c();
                    if (yVarC2 != null) {
                        AVPLog.Debug("_setPlaybackRate : MAYBE PLAY | m_bPlaybackRateSetPaused = " + this.m_bPlaybackRateSetPaused + " | IsPlaying() = " + IsPlaying() + " | currParams.speed = " + yVarC2.a + " | m_fPlaybackRate = " + this.m_fPlaybackRate + " | m_ExoPlayer.getPlayWhenReady() = " + this.m_ExoPlayer.r(), new Object[0]);
                        if (this.m_bPlaybackRateSetPaused || (!IsPlaying() && (this.m_fPlaybackRate <= 0.0f || !this.m_ExoPlayer.r()))) {
                            _play();
                            this.m_bPlaybackRateSetPaused = false;
                        }
                        this.m_ExoPlayer.b(new y(f, yVarC2.b));
                    }
                    this.m_fPlaybackRate = f;
                } catch (Exception e) {
                    AVPLog.Debug("_setPlaybackRate: exception = " + e.toString(), new Object[0]);
                }
            }
            AVPLog.Debug("_setPlaybackRate: m_fPlaybackRate = " + this.m_fPlaybackRate, new Object[0]);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _stop() {
        if (this.m_ExoPlayer != null) {
            SpatDecoderQueue spatDecoderQueue = this.m_Spat;
            if (spatDecoderQueue != null) {
                spatDecoderQueue.flushQueue();
                this.m_Spat.setEndOfStream(true);
            }
            if (this.m_AudioEngine != null) {
                v vVar = this.m_Sink;
                if (vVar != null) {
                    vVar.reset();
                }
                this.m_AudioEngine.suspend();
            }
            if (this.m_VideoState != 6) {
                this.m_ExoPlayer.stop();
            }
            this.m_VideoState = 6;
            AVPLog.Debug("_stop : m_VideoState = VideoState_Stopped", new Object[0]);
        }
    }

    public abstract /* synthetic */ j0.b executeKeyRequest(UUID uuid, a0.a aVar) throws l6.k0;

    /* JADX INFO: renamed from: executeKeyRequest, reason: collision with other method in class */
    public byte[] m26executeKeyRequest(UUID uuid, a0.a aVar) {
        AVPLog.Debug("executeKeyRequest: uuid = " + uuid.toString() + " | keyRequest = " + aVar.toString(), new Object[0]);
        return new byte[0];
    }

    public abstract /* synthetic */ j0.b executeProvisionRequest(UUID uuid, a0.d dVar) throws l6.k0;

    /* JADX INFO: renamed from: executeProvisionRequest, reason: collision with other method in class */
    public byte[] m27executeProvisionRequest(UUID uuid, a0.d dVar) {
        AVPLog.Debug("executeProvisionRequest: uuid = " + uuid.toString() + " | provisionRequest = " + dVar.toString(), new Object[0]);
        return new byte[0];
    }

    public /* bridge */ /* synthetic */ void onAudioAttributesChanged(b.a aVar, x5.c cVar) {
        super.onAudioAttributesChanged(aVar, cVar);
    }

    public /* bridge */ /* synthetic */ void onAudioCodecError(b.a aVar, Exception exc) {
        super.onAudioCodecError(aVar, exc);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onAudioDecoderInitialized(b.a aVar, String str, long j) {
        super.onAudioDecoderInitialized(aVar, str, j);
    }

    public /* bridge */ /* synthetic */ void onAudioDecoderReleased(b.a aVar, String str) {
        super.onAudioDecoderReleased(aVar, str);
    }

    public /* bridge */ /* synthetic */ void onAudioDisabled(b.a aVar, f6.c cVar) {
        super.onAudioDisabled(aVar, cVar);
    }

    public /* bridge */ /* synthetic */ void onAudioEnabled(b.a aVar, f6.c cVar) {
        super.onAudioEnabled(aVar, cVar);
    }

    public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(b.a aVar, androidx.media3.common.a aVar2, f6.d dVar) {
        super.onAudioInputFormatChanged(aVar, aVar2, dVar);
    }

    public /* bridge */ /* synthetic */ void onAudioPositionAdvancing(b.a aVar, long j) {
        super.onAudioPositionAdvancing(aVar, j);
    }

    public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i) {
        super.onAudioSessionIdChanged(i);
    }

    public /* bridge */ /* synthetic */ void onAudioSinkError(b.a aVar, Exception exc) {
        super.onAudioSinkError(aVar, exc);
    }

    public /* bridge */ /* synthetic */ void onAudioTrackInitialized(b.a aVar, v.a aVar2) {
        super.onAudioTrackInitialized(aVar, aVar2);
    }

    public /* bridge */ /* synthetic */ void onAudioTrackReleased(b.a aVar, v.a aVar2) {
        super.onAudioTrackReleased(aVar, aVar2);
    }

    public /* bridge */ /* synthetic */ void onAudioUnderrun(b.a aVar, int i, long j, long j2) {
        super.onAudioUnderrun(aVar, i, j, j2);
    }

    public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(b.a aVar, z.b bVar) {
        super.onAvailableCommandsChanged(aVar, bVar);
    }

    public /* bridge */ /* synthetic */ void onBandwidthEstimate(b.a aVar, int i, long j, long j2) {
        super.onBandwidthEstimate(aVar, i, j, j2);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onCues(b.a aVar, List list) {
        super.onCues(aVar, list);
    }

    public /* bridge */ /* synthetic */ void onDeviceInfoChanged(b.a aVar, x5.k kVar) {
        super.onDeviceInfoChanged(aVar, kVar);
    }

    public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
        super.onDeviceVolumeChanged(i, z);
    }

    public void onDownloadChanged(f fVar, androidx.media3.exoplayer.offline.c cVar, Exception exc) {
        AVPLog.Debug("DownloadManager: onDownloadChanged | download.state = " + cVar.b + " | download.getBytesDownloaded = " + cVar.a(), new Object[0]);
    }

    public void onDownloadRemoved(f fVar, androidx.media3.exoplayer.offline.c cVar) {
        AVPLog.Debug("DownloadManager: onDownloadRemoved | download.stopReason = " + cVar.f, new Object[0]);
    }

    public void onDownloadsPausedChanged(f fVar, boolean z) {
        AVPLog.Debug("DownloadManager: onDownloadsPausedChanged | downloadsPaused = " + z, new Object[0]);
    }

    public void onDownstreamFormatChanged(int i, d0.b bVar, b0 b0Var) {
        AVPLog.Debug("onDownstreamFormatChanged called", new Object[0]);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onDrmKeysLoaded(b.a aVar) {
        super.onDrmKeysLoaded(aVar);
    }

    public /* bridge */ /* synthetic */ void onDrmKeysRemoved(b.a aVar) {
        super.onDrmKeysRemoved(aVar);
    }

    public /* bridge */ /* synthetic */ void onDrmKeysRestored(b.a aVar) {
        super.onDrmKeysRestored(aVar);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onDrmSessionAcquired(b.a aVar) {
        super.onDrmSessionAcquired(aVar);
    }

    public /* bridge */ /* synthetic */ void onDrmSessionManagerError(b.a aVar, Exception exc) {
        super.onDrmSessionManagerError(aVar, exc);
    }

    public /* bridge */ /* synthetic */ void onDrmSessionReleased(b.a aVar) {
        super.onDrmSessionReleased(aVar);
    }

    public void onDroppedFrames(int i, long j) {
        AVPLog.Debug("onDroppedFrames | count, long count = " + i + " | elapsedMs = " + j, new Object[0]);
    }

    public /* bridge */ /* synthetic */ void onDroppedSeeksWhileScrubbing(b.a aVar, int i) {
        super.onDroppedSeeksWhileScrubbing(aVar, i);
    }

    public void onDroppedVideoFrames(b.a aVar, int i, long j) {
        AVPLog.Debug("onDroppedVideoFrames | count, long droppedFrames = " + i + " | elapsedMs = " + j, new Object[0]);
    }

    public /* bridge */ /* synthetic */ void onEvents(z zVar, b.b bVar) {
        super.onEvents(zVar, bVar);
    }

    public void onIdle(f fVar) {
        AVPLog.Debug("DownloadManager: onIdle", new Object[0]);
    }

    public void onInitialized(f fVar) {
        AVPLog.Debug("DownloadManager: onInitialized", new Object[0]);
    }

    public /* bridge */ /* synthetic */ void onIsLoadingChanged(b.a aVar, boolean z) {
        super.onIsLoadingChanged(aVar, z);
    }

    public /* bridge */ /* synthetic */ void onIsPlayingChanged(b.a aVar, boolean z) {
        super.onIsPlayingChanged(aVar, z);
    }

    public void onLoadCanceled(int i, d0.b bVar, z6.y yVar, b0 b0Var) {
        LogInstrumentation.i("AVProVideo", "onLoadCanceled called");
    }

    public void onLoadCompleted(int i, d0.b bVar, z6.y yVar, b0 b0Var) {
        AVPLog.Debug("onLoadCompleted called", new Object[0]);
    }

    public void onLoadError(int i, d0.b bVar, z6.y yVar, b0 b0Var, IOException iOException, boolean z) {
        LogInstrumentation.i("AVProVideo", "onLoadError (param version) : error = " + iOException);
    }

    public void onLoadStarted(int i, d0.b bVar, z6.y yVar, b0 b0Var, int i2) {
        AVPLog.Debug("onLoadStarted called", new Object[0]);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onLoadingChanged(b.a aVar, boolean z) {
        super.onLoadingChanged(aVar, z);
    }

    public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j) {
        super.onMaxSeekToPreviousPositionChanged(j);
    }

    public /* bridge */ /* synthetic */ void onMediaItemTransition(b.a aVar, x5.r rVar, int i) {
        super.onMediaItemTransition(aVar, rVar, i);
    }

    public /* bridge */ /* synthetic */ void onMediaMetadataChanged(b.a aVar, x5.t tVar) {
        super.onMediaMetadataChanged(aVar, tVar);
    }

    public /* bridge */ /* synthetic */ void onMetadata(b.a aVar, x5.u uVar) {
        super.onMetadata(aVar, uVar);
    }

    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(b.a aVar, boolean z, int i) {
        super.onPlayWhenReadyChanged(aVar, z, i);
    }

    public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(b.a aVar, y yVar) {
        super.onPlaybackParametersChanged(aVar, yVar);
    }

    public void onPlaybackStateChanged(int i) {
        int size;
        AVPLog.Debug("onPlaybackStateChanged: state = " + i + " | m_VideoState = " + this.m_VideoState, new Object[0]);
        if (i == 1) {
            if (this.m_bDebugLogStateChange) {
                AVPLog.Debug("AVProVideo video state: idle", new Object[0]);
            }
            this.m_bIsBuffering = false;
            this.m_VideoState = 0;
            AVPLog.Debug("onPlaybackStateChanged : m_VideoState = VideoState_Idle", new Object[0]);
            return;
        }
        if (i == 2) {
            if (this.m_bDebugLogStateChange) {
                AVPLog.Debug("AVProVideo video state: buffering", new Object[0]);
            }
            if (this.m_VideoState != 2) {
                this.m_VideoState = 4;
                AVPLog.Debug("onPlaybackStateChanged : m_VideoState = VideoState_Buffering", new Object[0]);
            }
            this.m_bIsBuffering = true;
            return;
        }
        if (i != 3) {
            if (i != 4) {
                if (this.m_bDebugLogStateChange) {
                    AVPLog.Debug("AVProVideo video state: " + i, new Object[0]);
                }
                this.m_bIsBuffering = false;
                return;
            }
            if (this.m_bDebugLogStateChange) {
                AVPLog.Debug("AVProVideo video state: ended", new Object[0]);
            }
            this.m_ExoPlayer.M(false);
            this.m_VideoState = 8;
            AVPLog.Debug("onPlaybackStateChanged : m_VideoState = VideoState_Finished", new Object[0]);
            this.m_bIsBuffering = false;
            this.m_bFinishedSeeking = this.m_bIsSeeking;
            this.m_bIsSeeking = false;
            return;
        }
        if (this.m_bDebugLogStateChange) {
            AVPLog.Debug("AVProVideo video state: ready | m_VideoState: " + this.m_VideoState + " | m_bIsBuffering: " + this.m_bIsBuffering, new Object[0]);
        }
        this.m_bIsBuffering = false;
        this.m_bFinishedSeeking = this.m_bIsSeeking;
        this.m_bIsSeeking = false;
        UpdateLooping();
        UpdateAudioVolumes();
        synchronized (this.m_OpenCloseCommandQueue) {
            size = this.m_OpenCloseCommandQueue.size();
        }
        if (size > 0) {
            AVPLog.Debug("onPlaybackStateChanged: STATE_READY : m_OpenCloseCommandQueue has commands queued: " + size, new Object[0]);
            if (this.m_bDebugLogStateChange) {
                AVPLog.Debug("AVProVideo video state: has pending file path", new Object[0]);
                return;
            }
            return;
        }
        int i2 = this.m_VideoState;
        if (i2 >= 2) {
            if (i2 == 2) {
                i2 = 3;
            }
            this.m_VideoState = i2;
            StringBuilder sb = new StringBuilder("onPlaybackStateChanged : m_VideoState = ");
            int i3 = this.m_VideoState;
            sb.append(i3 == 3 ? "VideoState_Prepared" : Integer.valueOf(i3));
            AVPLog.Debug(sb.toString(), new Object[0]);
            UpdateLiveFlagForTimeline(this.m_ExoPlayer.T());
            androidx.media3.common.a aVarN = this.m_ExoPlayer.N();
            if (aVarN == null) {
                aVarN = this.m_Video_Format;
            }
            boolean z = aVarN == null && this.m_ExoPlayer.h0() != null && !this.m_bSourceHasVideo && this.m_bSourceHasAudio;
            AVPLog.Debug("onPlaybackStateChanged: STATE_READY : bIsAudioOnlyFile has = " + z, new Object[0]);
            this.m_bVideo_ReadyStateSet.set(true);
            if (this.m_bVideo_FormatSet.get() || z) {
                AVPLog.Debug("onPlaybackStateChanged : Calling DoReadyStateSetup()", new Object[0]);
                DoReadyStateSetup();
            }
        }
    }

    public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
        super.onPlaybackSuppressionReasonChanged(i);
    }

    public /* bridge */ /* synthetic */ void onPlayerError(b.a aVar, x xVar) {
        super.onPlayerError(aVar, xVar);
    }

    public /* bridge */ /* synthetic */ void onPlayerErrorChanged(b.a aVar, x xVar) {
        super.onPlayerErrorChanged(aVar, xVar);
    }

    public /* bridge */ /* synthetic */ void onPlayerReleased(b.a aVar) {
        super.onPlayerReleased(aVar);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onPlayerStateChanged(b.a aVar, boolean z, int i) {
        super.onPlayerStateChanged(aVar, z, i);
    }

    public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(b.a aVar, x5.t tVar) {
        super.onPlaylistMetadataChanged(aVar, tVar);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i) {
        super.onPositionDiscontinuity(i);
    }

    public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
        super.onRenderedFirstFrame();
    }

    public /* bridge */ /* synthetic */ void onRendererReadyChanged(b.a aVar, int i, int i2, boolean z) {
        super.onRendererReadyChanged(aVar, i, i2, z);
    }

    public void onRepeatModeChanged(int i) {
        AVPLog.Debug("onRepeatModeChanged called", new Object[0]);
    }

    public void onRequirementsStateChanged(f fVar, Requirements requirements, int i) {
        AVPLog.Debug("DownloadManager: onRequirementsStateChanged | notMetRequirements = " + i, new Object[0]);
    }

    public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j) {
        super.onSeekBackIncrementChanged(j);
    }

    public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j) {
        super.onSeekForwardIncrementChanged(j);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onSeekStarted(b.a aVar) {
        super.onSeekStarted(aVar);
    }

    public /* bridge */ /* synthetic */ void onShuffleModeChanged(b.a aVar, boolean z) {
        super.onShuffleModeChanged(aVar, z);
    }

    public void onShuffleModeEnabledChanged(boolean z) {
        AVPLog.Debug("onShuffleModeEnabledChanged called", new Object[0]);
    }

    public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(b.a aVar, boolean z) {
        super.onSkipSilenceEnabledChanged(aVar, z);
    }

    public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
        super.onSurfaceSizeChanged(i, i2);
    }

    public /* bridge */ /* synthetic */ void onTimelineChanged(b.a aVar, int i) {
        super.onTimelineChanged(aVar, i);
    }

    public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(b.a aVar, g0 g0Var) {
        super.onTrackSelectionParametersChanged(aVar, g0Var);
    }

    public /* bridge */ /* synthetic */ void onTracksChanged(b.a aVar, h0 h0Var) {
        super.onTracksChanged(aVar, h0Var);
    }

    public void onUpstreamDiscarded(int i, d0.b bVar, b0 b0Var) {
        AVPLog.Debug("onUpstreamDiscarded called", new Object[0]);
    }

    public /* bridge */ /* synthetic */ void onVideoCodecError(b.a aVar, Exception exc) {
        super.onVideoCodecError(aVar, exc);
    }

    public /* bridge */ /* synthetic */ void onVideoCodecParametersChanged(androidx.media3.exoplayer.b bVar) {
        super.onVideoCodecParametersChanged(bVar);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onVideoDecoderInitialized(b.a aVar, String str, long j) {
        super.onVideoDecoderInitialized(aVar, str, j);
    }

    public /* bridge */ /* synthetic */ void onVideoDecoderReleased(b.a aVar, String str) {
        super.onVideoDecoderReleased(aVar, str);
    }

    public /* bridge */ /* synthetic */ void onVideoDisabled(f6.c cVar) {
        super.onVideoDisabled(cVar);
    }

    public /* bridge */ /* synthetic */ void onVideoEnabled(f6.c cVar) {
        super.onVideoEnabled(cVar);
    }

    public void onVideoFrameAboutToBeRendered(long j, long j2, androidx.media3.common.a aVar, MediaFormat mediaFormat) {
        this.m_LastPresentationTimeNS = (long) (j * 1000.0f);
    }

    public /* bridge */ /* synthetic */ void onVideoFrameProcessingOffset(long j, int i) {
        super.onVideoFrameProcessingOffset(j, i);
    }

    public void onVideoInputFormatChanged(androidx.media3.common.a aVar, f6.d dVar) {
        AVPLog.Debug("onVideoInputFormatChanged : format: {0}", aVar);
        this.m_Video_Format = aVar;
        this.m_bVideo_FormatSet.set(true);
        if (this.m_bVideo_ReadyStateSet.get()) {
            AVPLog.Debug("onVideoInputFormatChanged : Calling DoReadyStateSetup()", new Object[0]);
            DoReadyStateSetup();
        }
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onVideoSizeChanged(b.a aVar, int i, int i2, int i3, float f) {
        super.onVideoSizeChanged(aVar, i, i2, i3, f);
    }

    public /* bridge */ /* synthetic */ void onVolumeChanged(float f) {
        super.onVolumeChanged(f);
    }

    public void onWaitingForRequirementsChanged(f fVar, boolean z) {
        AVPLog.Debug("DownloadManager: onWaitingForRequirementsChanged | waitingForRequirements = " + z, new Object[0]);
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void AddMediaToCache(String str, String str2, final double d, final int i, final int i2, final double d2, final int i3, final int i4) {
        if (this.m_bUltraBuild) {
            if (!str.startsWith("http://") && !str.startsWith("https://")) {
                LogInstrumentation.i("AVProVideo", "Not caching media - trying to cache from a local location");
                return;
            }
            AVPLog.Debug("AddMediaToCache() called: url = " + str + " | minimumRequiredBitRate = " + d + " | minimumRequiredResolutionWidth = " + i + " | minimumRequiredResolutionHeight = " + i2 + " | headers = " + str2, new Object[0]);
            if (s_DownloadManager != null) {
                final Uri uri = Uri.parse(str);
                String path = uri.getPath();
                h hVarF = s_DownloadManager.f();
                if (hVarF != null) {
                    try {
                        if (hVarF.e(uri.getPath()) != null) {
                            return;
                        }
                    } catch (IOException e) {
                        LogInstrumentation.e("AVProVideo", "Failed whilst preparing to cache video getting  current cache status for url: " + str + " : " + e.getMessage());
                    }
                }
                int iB0 = t0.B0(uri);
                int i5 = this.m_ForcedFileFormat;
                if (i5 == 1) {
                    iB0 = 2;
                } else if (i5 == 2) {
                    iB0 = 0;
                } else if (i5 == 3) {
                    iB0 = 1;
                }
                if (s_HttpDataSourceFactory_ForDownload != null && str2 != null && !str2.isEmpty()) {
                    Map<String, String> mapGetStringAsMap = GetStringAsMap(str2, this.m_KeyServerAuthToken);
                    s_HttpDataSourceFactory_ForDownload.d(mapGetStringAsMap);
                    String str3 = mapGetStringAsMap.get(Constants.Network.USER_AGENT_HEADER);
                    if (str3 != null && !str3.isEmpty()) {
                        s_HttpDataSourceFactory_ForDownload.g(str3);
                    }
                }
                if (iB0 == 4 || iB0 == 3 || (d <= 0.0d && i <= 0 && i2 <= 0 && d2 <= 0.0d && i3 <= 0 && i4 <= 0)) {
                    AVPLog.Debug("AddMediaToCache() : Download not limited", new Object[0]);
                    f fVar = s_DownloadManager;
                    if (fVar != null) {
                        fVar.c(new DownloadRequest.b(path, uri).a());
                        return;
                    }
                    return;
                }
                AVPLog.Debug("AddMediaToCache() : Using prepare/download method due to limiting", new Object[0]);
                androidx.media3.exoplayer.offline.d dVarP = androidx.media3.exoplayer.offline.d.p(x5.r.b(uri), androidx.media3.exoplayer.trackselection.n.e.h(this.m_Context), this.m_RenderersFactory, BuildDataSourceFactory(true, false, true, GetStringAsMap(str2, this.m_KeyServerAuthToken)));
                final androidx.media3.exoplayer.trackselection.n.e eVarQ = androidx.media3.exoplayer.offline.d.q(this.m_Context);
                dVarP.z(new androidx.media3.exoplayer.offline.d.b() { // from class: com.renderheads.AVPro.Video.Player_ExoPlayer.3
                    public final void onPrepareError(androidx.media3.exoplayer.offline.d dVar, IOException iOException) {
                        LogInstrumentation.e("AVProVideo", "Error whilst preparing to cache video : " + iOException.getMessage());
                        dVar.A();
                    }

                    /* JADX WARN: Code duplicated, block: B:49:0x015f  */
                    public final void onPrepared(androidx.media3.exoplayer.offline.d dVar, boolean z) {
                        u.a aVar;
                        int i6;
                        androidx.media3.exoplayer.offline.d dVar2;
                        int i7;
                        boolean z2;
                        androidx.media3.exoplayer.offline.d dVar3 = dVar;
                        AVPLog.Debug("DownloadHelper.Callback.onPrepared - downloadHelper: {0}, tracksInfoAvailable: {1}", dVar3, Boolean.valueOf(z));
                        int i8 = 2;
                        int i9 = 0;
                        if (Player_ExoPlayer.s_DownloadManager == null) {
                            Object[] objArr = new Object[0];
                            if (AVPLog$LogLevel$EnumUnboxingSharedUtility.compareTo(3, 2) >= 0) {
                                LogInstrumentation.w("AVProVideo", AVPLog.BuildLogMessage(MessageFormat.format("AddMediaToCache() : onPrepared : DownloadManager is NULL", objArr), 2));
                            }
                            dVar3.A();
                            return;
                        }
                        Player_ExoPlayer.this.LogDownloadHelper(dVar3, uri.getPath());
                        AVPLog.Debug("minimumRequiredBitRate = " + d + " | minimumRequiredResolutionWidth = " + i + " | minimumRequiredResolutionHeight = " + i2, new Object[0]);
                        AVPLog.Debug("maximumRequiredBitRate = " + d2 + " | maximumRequiredResolutionWidth = " + i3 + " | maximumRequiredResolutionHeight = " + i4, new Object[0]);
                        int i10 = 0;
                        while (i10 < dVar3.u()) {
                            dVar3.n(i10);
                            u.a aVarT = dVar3.t(i10);
                            int i11 = i9;
                            while (i11 < aVarT.d()) {
                                l1 l1VarF = aVarT.f(i11);
                                int iE = aVarT.e(i11);
                                ArrayList arrayList = new ArrayList();
                                if (iE == i8) {
                                    int i12 = i9;
                                    while (i12 < l1VarF.a) {
                                        ArrayList arrayList2 = new ArrayList();
                                        e0 e0VarB = l1VarF.b(i12);
                                        int i13 = i9;
                                        int i14 = -1;
                                        while (true) {
                                            int i15 = e0VarB.a;
                                            if (i13 >= i15) {
                                                break;
                                            }
                                            if (i15 == 1 || aVarT.g(i11, i12, i13) == 4) {
                                                androidx.media3.common.a aVarA = e0VarB.a(i13);
                                                StringBuilder sb = new StringBuilder("Testing video track (rendererType = ");
                                                sb.append(iE);
                                                sb.append(" | rendererIndex = ");
                                                sb.append(i11);
                                                sb.append("): bitrate = ");
                                                sb.append(aVarA.j);
                                                sb.append(" | resolution = ");
                                                sb.append(aVarA.v);
                                                sb.append(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR);
                                                i7 = i13;
                                                sb.append(aVarA.w);
                                                AVPLog.Debug(sb.toString(), new Object[0]);
                                                double d3 = aVarA.j;
                                                boolean z3 = d3 >= d && aVarA.w >= i2 && aVarA.v >= i;
                                                double d4 = d2;
                                                if (d3 <= d4 || d4 <= 0.0d) {
                                                    int i16 = aVarA.v;
                                                    int i17 = i3;
                                                    if (i16 <= i17 || i17 <= 0) {
                                                        int i18 = aVarA.w;
                                                        int i19 = i4;
                                                        if (i18 <= i19 || i19 <= 0) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    } else {
                                                        z2 = false;
                                                    }
                                                } else {
                                                    z2 = false;
                                                }
                                                if ((z3 && z2) || (aVarA.v < 0 && aVarA.w < 0)) {
                                                    AVPLog.Debug("Adding video track (rendererType = " + iE + " | rendererIndex = " + i11 + "): bitrate = " + aVarA.j + " | resolution = " + aVarA.v + ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR + aVarA.w, new Object[0]);
                                                    arrayList2.add(Integer.valueOf(i7));
                                                }
                                                i14 = i7;
                                            } else {
                                                i7 = i13;
                                            }
                                            i13 = i7 + 1;
                                            i10 = i10;
                                            aVarT = aVarT;
                                            e0VarB = e0VarB;
                                            l1VarF = l1VarF;
                                        }
                                        u.a aVar2 = aVarT;
                                        l1 l1Var = l1VarF;
                                        int i20 = i10;
                                        if (arrayList2.size() == 0 && i14 > -1) {
                                            arrayList2.add(Integer.valueOf(i14));
                                        }
                                        if (arrayList2.size() > 0) {
                                            arrayList.add(new androidx.media3.exoplayer.trackselection.n.g(i12, com.google.common.primitives.g.p(arrayList2)));
                                        }
                                        i12++;
                                        i10 = i20;
                                        aVarT = aVar2;
                                        l1VarF = l1Var;
                                        i9 = 0;
                                    }
                                    i6 = i10;
                                    aVar = aVarT;
                                    if (arrayList.size() > 0) {
                                        dVar2 = dVar;
                                        dVar2.j(i6, i11, eVarQ, arrayList);
                                    } else {
                                        dVar2 = dVar;
                                    }
                                } else {
                                    aVar = aVarT;
                                    i6 = i10;
                                    dVar2 = dVar3;
                                    for (int i21 = 0; i21 < l1VarF.a; i21++) {
                                        ArrayList arrayList3 = new ArrayList();
                                        e0 e0VarB2 = l1VarF.b(i21);
                                        for (int i22 = 0; i22 < e0VarB2.a; i22++) {
                                            AVPLog.Debug("Adding (rendererType = " + iE + " | rendererIndex = " + i11 + ") periodIndex = " + i6 + " | groupIndex = " + i21 + " | trackIndex = " + i22 + " | format = " + e0VarB2.a(i22).toString(), new Object[0]);
                                            arrayList3.add(Integer.valueOf(i22));
                                        }
                                        if (arrayList3.size() > 0) {
                                            arrayList.add(new androidx.media3.exoplayer.trackselection.n.g(i21, com.google.common.primitives.g.p(arrayList3)));
                                        }
                                    }
                                }
                                if (arrayList.size() > 0) {
                                    dVar2.j(i6, i11, eVarQ, arrayList);
                                }
                                i11++;
                                dVar3 = dVar2;
                                i10 = i6;
                                aVarT = aVar;
                                i8 = 2;
                                i9 = 0;
                            }
                            i10++;
                            dVar3 = dVar3;
                            i8 = 2;
                            i9 = 0;
                        }
                        androidx.media3.exoplayer.offline.d dVar4 = dVar3;
                        if (Player_ExoPlayer.s_DownloadManager != null) {
                            DownloadRequest downloadRequestR = dVar4.r(uri.getPath(), (byte[]) null);
                            AVPLog.Debug("downloadRequest streamKeys = " + downloadRequestR.d, new Object[0]);
                            Player_ExoPlayer.s_DownloadManager.c(downloadRequestR);
                        }
                        dVar4.A();
                    }
                });
            }
        }
    }

    public /* bridge */ /* synthetic */ void onAudioAttributesChanged(x5.c cVar) {
        super.onAudioAttributesChanged(cVar);
    }

    public /* bridge */ /* synthetic */ void onAudioDecoderInitialized(b.a aVar, String str, long j, long j2) {
        super.onAudioDecoderInitialized(aVar, str, j, j2);
    }

    public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(b.a aVar, int i) {
        super.onAudioSessionIdChanged(aVar, i);
    }

    public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(z.b bVar) {
        super.onAvailableCommandsChanged(bVar);
    }

    public /* bridge */ /* synthetic */ void onCues(b.a aVar, y5.c cVar) {
        super.onCues(aVar, cVar);
    }

    public /* bridge */ /* synthetic */ void onDeviceInfoChanged(x5.k kVar) {
        super.onDeviceInfoChanged(kVar);
    }

    public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(b.a aVar, int i, boolean z) {
        super.onDeviceVolumeChanged(aVar, i, z);
    }

    public /* bridge */ /* synthetic */ void onDownstreamFormatChanged(b.a aVar, b0 b0Var) {
        super.onDownstreamFormatChanged(aVar, b0Var);
    }

    public /* bridge */ /* synthetic */ void onDrmKeysLoaded(b.a aVar, l6.h0 h0Var) {
        super.onDrmKeysLoaded(aVar, h0Var);
    }

    public /* bridge */ /* synthetic */ void onDrmSessionAcquired(b.a aVar, int i) {
        super.onDrmSessionAcquired(aVar, i);
    }

    public /* bridge */ /* synthetic */ void onEvents(z zVar, z.c cVar) {
        super.onEvents(zVar, cVar);
    }

    public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z) {
        super.onIsLoadingChanged(z);
    }

    public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z) {
        super.onIsPlayingChanged(z);
    }

    public /* bridge */ /* synthetic */ void onLoadCanceled(b.a aVar, z6.y yVar, b0 b0Var) {
        super.onLoadCanceled(aVar, yVar, b0Var);
    }

    public /* bridge */ /* synthetic */ void onLoadCompleted(b.a aVar, z6.y yVar, b0 b0Var) {
        super.onLoadCompleted(aVar, yVar, b0Var);
    }

    public /* bridge */ /* synthetic */ void onLoadError(b.a aVar, z6.y yVar, b0 b0Var, IOException iOException, boolean z) {
        super.onLoadError(aVar, yVar, b0Var, iOException, z);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onLoadStarted(b.a aVar, z6.y yVar, b0 b0Var) {
        super.onLoadStarted(aVar, yVar, b0Var);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z) {
        super.onLoadingChanged(z);
    }

    public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(b.a aVar, long j) {
        super.onMaxSeekToPreviousPositionChanged(aVar, j);
    }

    public /* bridge */ /* synthetic */ void onMediaItemTransition(x5.r rVar, int i) {
        super.onMediaItemTransition(rVar, i);
    }

    public /* bridge */ /* synthetic */ void onMediaMetadataChanged(x5.t tVar) {
        super.onMediaMetadataChanged(tVar);
    }

    public void onMetadata(x5.u uVar) {
        for (int i = 0; i < uVar.j(); i++) {
            s7.n nVarE = uVar.e(i);
            if (nVarE instanceof s7.n) {
                this.m_TimedMetadataDeque.add(new TimedMetadata(((String) nVarE.d.get(0)).getBytes(StandardCharsets.UTF_16LE), uVar.b));
            } else if (nVarE instanceof o) {
                o oVar = (o) nVarE;
                AVPLog.Debug("onMetadata UrlLinkFrame: " + String.format("%s: url=%s", ((s7.i) oVar).a, oVar.c), new Object[0]);
            } else if (nVarE instanceof s7.m) {
                s7.m mVar = (s7.m) nVarE;
                AVPLog.Debug("onMetadata PrivFrame: " + String.format("%s: owner=%s | dataLength=%d", ((s7.i) mVar).a, mVar.b, Integer.valueOf(mVar.c.length)), new Object[0]);
            } else if (nVarE instanceof s7.f) {
                s7.f fVar = (s7.f) nVarE;
                AVPLog.Debug("onMetadata GeobFrame: " + String.format("%s: mimeType=%s, filename=%s, description=%s", ((s7.i) fVar).a, fVar.b, fVar.c, fVar.d), new Object[0]);
            } else if (nVarE instanceof s7.a) {
                s7.a aVar = (s7.a) nVarE;
                AVPLog.Debug("onMetadata ApicFrame: " + String.format("%s: mimeType=%s, description=%s", ((s7.i) aVar).a, aVar.b, aVar.c), new Object[0]);
            } else if (nVarE instanceof e) {
                e eVar = (e) nVarE;
                AVPLog.Debug("onMetadata CommentFrame: " + String.format("%s: language=%s, description=%s", ((s7.i) eVar).a, eVar.b, eVar.c), new Object[0]);
            } else if (nVarE instanceof s7.i) {
                AVPLog.Debug("onMetadata Id3Frame: " + String.format("%s", ((s7.i) nVarE).a), new Object[0]);
            } else if (nVarE instanceof p7.a) {
                p7.a aVar2 = (p7.a) nVarE;
                AVPLog.Debug("onMetadata EventMessage: " + String.format("EMSG: scheme=%s, id=%d, value=%s", aVar2.a, Long.valueOf(aVar2.d), aVar2.b), new Object[0]);
            } else {
                AVPLog.Debug("onMetadata UNKNOWN: class = " + nVarE.getClass().getCanonicalName(), new Object[0]);
            }
        }
    }

    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
        super.onPlayWhenReadyChanged(z, i);
    }

    public void onPlaybackParametersChanged(y yVar) {
        AVPLog.Debug("onPlaybackParametersChanged called", new Object[0]);
    }

    public /* bridge */ /* synthetic */ void onPlaybackStateChanged(b.a aVar, int i) {
        super.onPlaybackStateChanged(aVar, i);
    }

    public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(b.a aVar, int i) {
        super.onPlaybackSuppressionReasonChanged(aVar, i);
    }

    public void onPlayerError(x xVar) {
        AVPLog.Error("onPlayerError - error: {0}", xVar.getMessage());
        int i = this.m_VideoState;
        if (i <= 0 || i >= 5) {
            return;
        }
        this.m_iLastError = 100;
    }

    public /* bridge */ /* synthetic */ void onPlayerErrorChanged(x xVar) {
        super.onPlayerErrorChanged(xVar);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
        super.onPlayerStateChanged(z, i);
    }

    public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(x5.t tVar) {
        super.onPlaylistMetadataChanged(tVar);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(b.a aVar, int i) {
        super.onPositionDiscontinuity(aVar, i);
    }

    public /* bridge */ /* synthetic */ void onRenderedFirstFrame(b.a aVar, Object obj, long j) {
        super.onRenderedFirstFrame(aVar, obj, j);
    }

    public /* bridge */ /* synthetic */ void onRepeatModeChanged(b.a aVar, int i) {
        super.onRepeatModeChanged(aVar, i);
    }

    public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(b.a aVar, long j) {
        super.onSeekBackIncrementChanged(aVar, j);
    }

    public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(b.a aVar, long j) {
        super.onSeekForwardIncrementChanged(aVar, j);
    }

    public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
        super.onSkipSilenceEnabledChanged(z);
    }

    public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(b.a aVar, int i, int i2) {
        super.onSurfaceSizeChanged(aVar, i, i2);
    }

    public void onTimelineChanged(x5.d0 d0Var, int i) {
        if (i == 1) {
            AVPLog.Debug("onTimelineChanged called : reason = " + i, new Object[0]);
            UpdateLiveFlagForTimeline(d0Var);
            ExoPlayer exoPlayer = this.m_ExoPlayer;
            if (exoPlayer != null) {
                long duration = exoPlayer.getDuration();
                if (duration != -9223372036854775807L) {
                    this.m_DurationMs = duration;
                    AVPLog.Debug("onTimelineChanged called : m_DurationMs = " + this.m_DurationMs, new Object[0]);
                }
            }
        }
    }

    public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(g0 g0Var) {
        super.onTrackSelectionParametersChanged(g0Var);
    }

    public void onTracksChanged(h0 h0Var) {
        com.google.common.collect.j0 j0Var;
        int i;
        int i2;
        this.m_TextureTimeStamp = 0L;
        this.m_LastPresentationTimeNS = 0L;
        androidx.media3.exoplayer.trackselection.n nVar = this.m_TrackSelector;
        e0 e0Var = null;
        boolean z = true;
        int i3 = 0;
        if ((nVar != null ? nVar.o() : null) == null) {
            this.m_iNumberVideoTracks = 0;
            this.m_aVideoTrackInfo = null;
            this.m_bVideoTracksDirty_Internal.set(true);
            AVPLog.Debug("DoReadyStateSetup : Video : m_bVideoTracksDirty_Internal.set( true )", new Object[0]);
            this.m_iNumberAudioTracks = 0;
            this.m_aAudioTrackInfo = null;
            this.m_bAudioTracksDirty_Internal.set(true);
            this.m_iNumberTextTracks = 0;
            this.m_aTextTrackInfo = null;
            this.m_bTextTracksDirty_Internal.set(true);
            return;
        }
        List<Player_Base.VideoTrackVariants> list = this.m_lVideoTrackVariantsInfo;
        if (list != null) {
            list.clear();
        }
        com.google.common.collect.j0 j0VarA = h0Var.a();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i4 < j0VarA.size()) {
            h0.a aVar = (h0.a) j0VarA.get(i4);
            e0 e0VarA = aVar != null ? ((h0.a) j0VarA.get(i4)).a() : e0Var;
            if (e0VarA == null) {
                j0Var = j0VarA;
            } else {
                int iD = aVar.d();
                if (iD == z) {
                    j0Var = j0VarA;
                    boolean zF = aVar.f();
                    for (int i8 = 0; i8 < e0VarA.a; i8++) {
                        boolean zI = aVar.i(i8);
                        AVPLog.Debug("[MOZ] onTracksChanged - iGroupInfo: {0}, iTrack: {1}, trackType: {2}, supported: {3}", Integer.valueOf(i4), Integer.valueOf(i8), Integer.valueOf(iD), Boolean.valueOf(zI));
                        if (zI) {
                            if (this.m_iCurrentAudioTrackIndex == -1 && zF) {
                                this.m_iCurrentAudioTrackIndex = i5;
                                this.m_iDefaultAudioTrackIndex = i5;
                            }
                            this.m_bSourceHasAudio = true;
                            i5++;
                            break;
                        }
                    }
                } else if (iD != 2) {
                    if (iD == 3) {
                        boolean zF2 = aVar.f();
                        for (int i9 = i3; i9 < e0VarA.a; i9++) {
                            if (aVar.i(i9)) {
                                if (this.m_iCurrentTextTrackIndex == -1 && zF2) {
                                    this.m_iCurrentTextTrackIndex = i7;
                                    this.m_iDefaultTextTrackIndex = i7;
                                }
                                this.m_bSourceHasTimedText = z;
                                i7++;
                                break;
                            }
                        }
                    }
                    j0Var = j0VarA;
                } else {
                    boolean zF3 = aVar.f();
                    int i10 = i3;
                    while (true) {
                        int i11 = e0VarA.a;
                        if (i10 >= i11) {
                            j0Var = j0VarA;
                            break;
                        }
                        if (i11 == z || aVar.i(i10)) {
                            if (this.m_iCurrentVideoTrackIndex == -1 && zF3) {
                                this.m_iCurrentVideoTrackIndex = i6;
                                this.m_iDefaultVideoTrackIndex = i6;
                            }
                            this.m_bSourceHasVideo = z;
                            if (this.m_bUltraBuild) {
                                Player_Base.VideoTrackVariants videoTrackVariants = new Player_Base.VideoTrackVariants(this);
                                int i12 = i3;
                                while (i12 < e0VarA.a) {
                                    androidx.media3.common.a aVarA = e0VarA.a(i12);
                                    if (aVarA != null && aVarA.v > 0 && aVarA.w > 0 && (aVarA.f & 16384) == 0 && aVar.i(i12)) {
                                        videoTrackVariants.AddVariant(aVarA.v, aVarA.w, aVarA.h, aVarA.i, aVarA.z, aVarA.k);
                                    }
                                    i12++;
                                    j0VarA = j0VarA;
                                }
                                j0Var = j0VarA;
                                if (this.m_lVideoTrackVariantsInfo != null && videoTrackVariants.GetNumVariants() > 0) {
                                    this.m_lVideoTrackVariantsInfo.add(videoTrackVariants);
                                }
                            } else {
                                j0Var = j0VarA;
                            }
                            i6++;
                            break;
                        }
                        i10++;
                    }
                    if (zF3) {
                        boolean z2 = this.m_iMaxWidth > 0 && this.m_iMaxHeight > 0 && this.m_iCurrentVideoVariantIndex < 0;
                        if ((z2 || this.m_iPeakBitrateBps > 0) && this.m_iDefaultVideoTrackIndex > -1) {
                            ArrayList arrayList = new ArrayList();
                            int i13 = Integer.MAX_VALUE;
                            int i14 = -1;
                            for (int i15 = 0; i15 < e0VarA.a; i15++) {
                                androidx.media3.common.a aVarA2 = e0VarA.a(i15);
                                int i16 = aVarA2.v;
                                if (i16 > 0 && (i = aVarA2.w) > 0) {
                                    int i17 = i16 * i;
                                    if (i17 < i13) {
                                        i14 = i15;
                                        i13 = i17;
                                    }
                                    if (aVar.i(i15) && ((!z2 || (aVarA2.v <= this.m_iMaxWidth && aVarA2.w <= this.m_iMaxHeight)) && ((i2 = this.m_iPeakBitrateBps) <= 0 || aVarA2.j <= i2))) {
                                        arrayList.add(Integer.valueOf(i15));
                                    }
                                }
                            }
                            if (i14 > -1 && arrayList.isEmpty()) {
                                arrayList.add(Integer.valueOf(i14));
                            }
                            this.m_TrackSelectionOverride = new f0(e0VarA, arrayList);
                            ExoPlayer exoPlayer = this.m_ExoPlayer;
                            exoPlayer.d0(exoPlayer.q().a().W(2, false).S(this.m_TrackSelectionOverride).J());
                        }
                    }
                }
            }
            i4++;
            j0VarA = j0Var;
            e0Var = null;
            z = true;
            i3 = 0;
        }
        androidx.media3.common.a aVarH0 = this.m_ExoPlayer.h0();
        if (aVarH0 != null) {
            this.m_iSourceAudioBitrate = aVarH0.j;
            this.m_SourceAudioId = aVarH0.a;
            this.m_iCurrentAudioTrack_NumChannels = aVarH0.G;
        }
        AVPLog.Debug("m_iNumberVideoTracks = " + this.m_iNumberVideoTracks + " | iNumberVideoTracks = " + i6, new Object[0]);
        AVPLog.Debug("m_iNumberAudioTracks = " + this.m_iNumberAudioTracks + " | iNumberAudioTracks = " + i5, new Object[0]);
        AVPLog.Debug("m_iNumberTextTracks = " + this.m_iNumberTextTracks + " | iNumberTextTracks = " + i7, new Object[0]);
        if (this.m_iNumberVideoTracks != i6) {
            this.m_iNumberVideoTracks = i6;
            this.m_aVideoTrackInfo = null;
            if (i6 > 0) {
                this.m_aVideoTrackInfo = new Player_Base.TrackInfoForReturn[i6];
                int i18 = 0;
                while (true) {
                    Player_Base.TrackInfoForReturn[] trackInfoForReturnArr = this.m_aVideoTrackInfo;
                    if (i18 >= trackInfoForReturnArr.length) {
                        break;
                    }
                    trackInfoForReturnArr[i18] = new Player_Base.TrackInfoForReturn(2, 10);
                    i18++;
                }
            }
            this.m_bVideoTracksDirty_Internal.set(true);
            AVPLog.Debug("onTracksChanged : m_bVideoTracksDirty_Internal.set( true )", new Object[0]);
        }
        if (this.m_iNumberAudioTracks != i5) {
            this.m_iNumberAudioTracks = i5;
            this.m_aAudioTrackInfo = null;
            if (i5 > 0) {
                this.m_aAudioTrackInfo = new Player_Base.TrackInfoForReturn[i5];
                int i19 = 0;
                while (true) {
                    Player_Base.TrackInfoForReturn[] trackInfoForReturnArr2 = this.m_aAudioTrackInfo;
                    if (i19 >= trackInfoForReturnArr2.length) {
                        break;
                    }
                    trackInfoForReturnArr2[i19] = new Player_Base.TrackInfoForReturn(2, 4);
                    i19++;
                }
            }
            this.m_bAudioTracksDirty_Internal.set(true);
        }
        if (this.m_iNumberTextTracks != i7) {
            this.m_iNumberTextTracks = i7;
            this.m_aTextTrackInfo = null;
            if (i7 > 0) {
                this.m_aTextTrackInfo = new Player_Base.TrackInfoForReturn[i7];
                int i20 = 0;
                while (true) {
                    Player_Base.TrackInfoForReturn[] trackInfoForReturnArr3 = this.m_aTextTrackInfo;
                    if (i20 >= trackInfoForReturnArr3.length) {
                        break;
                    }
                    trackInfoForReturnArr3[i20] = new Player_Base.TrackInfoForReturn(2, 2);
                    i20++;
                }
            }
            this.m_bTextTracksDirty_Internal.set(true);
        }
        AVPLog.Debug("Total number of audio tracks in source: " + this.m_iNumberAudioTracks + " | current index = " + this.m_iCurrentAudioTrackIndex + " | num channels = " + this.m_iCurrentAudioTrack_NumChannels, new Object[0]);
        StringBuilder sb = new StringBuilder("Total number of video tracks in source: ");
        sb.append(this.m_iNumberVideoTracks);
        sb.append(" | current index = ");
        sb.append(this.m_iCurrentVideoTrackIndex);
        AVPLog.Debug(sb.toString(), new Object[0]);
        AVPLog.Debug("Total number of text tracks in source: " + this.m_iNumberTextTracks + " | current index = " + this.m_iCurrentTextTrackIndex, new Object[0]);
    }

    public /* bridge */ /* synthetic */ void onUpstreamDiscarded(b.a aVar, b0 b0Var) {
        super.onUpstreamDiscarded(aVar, b0Var);
    }

    public /* bridge */ /* synthetic */ void onVideoCodecError(Exception exc) {
        super.onVideoCodecError(exc);
    }

    public /* bridge */ /* synthetic */ void onVideoDecoderInitialized(b.a aVar, String str, long j, long j2) {
        super.onVideoDecoderInitialized(aVar, str, j, j2);
    }

    public /* bridge */ /* synthetic */ void onVideoDecoderReleased(String str) {
        super.onVideoDecoderReleased(str);
    }

    public /* bridge */ /* synthetic */ void onVideoDisabled(b.a aVar, f6.c cVar) {
        super.onVideoDisabled(aVar, cVar);
    }

    public /* bridge */ /* synthetic */ void onVideoEnabled(b.a aVar, f6.c cVar) {
        super.onVideoEnabled(aVar, cVar);
    }

    public /* bridge */ /* synthetic */ void onVideoFrameProcessingOffset(b.a aVar, long j, int i) {
        super.onVideoFrameProcessingOffset(aVar, j, i);
    }

    public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(b.a aVar, androidx.media3.common.a aVar2, f6.d dVar) {
        super.onVideoInputFormatChanged(aVar, aVar2, dVar);
    }

    public /* bridge */ /* synthetic */ void onVideoSizeChanged(b.a aVar, m0 m0Var) {
        super.onVideoSizeChanged(aVar, m0Var);
    }

    public /* bridge */ /* synthetic */ void onVolumeChanged(b.a aVar, float f) {
        super.onVolumeChanged(aVar, f);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onCues(List list) {
        super.onCues(list);
    }

    public /* bridge */ /* synthetic */ void onLoadStarted(b.a aVar, z6.y yVar, b0 b0Var, int i) {
        super.onLoadStarted(aVar, yVar, b0Var, i);
    }

    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(b.a aVar, z.e eVar, z.e eVar2, int i) {
        super.onPositionDiscontinuity(aVar, eVar, eVar2, i);
    }

    public /* bridge */ /* synthetic */ void onRenderedFirstFrame(Object obj, long j) {
        super.onRenderedFirstFrame(obj, j);
    }

    public /* bridge */ /* synthetic */ void onVideoDecoderInitialized(String str, long j, long j2) {
        super.onVideoDecoderInitialized(str, j, j2);
    }

    public void onVideoSizeChanged(m0 m0Var) {
    }

    public void onCues(y5.c cVar) {
        synchronized (this.m_TextCues_LOCK) {
            this.m_TextCues = cVar.a;
        }
    }

    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(z.e eVar, z.e eVar2, int i) {
        super.onPositionDiscontinuity(eVar, eVar2, i);
    }
}
