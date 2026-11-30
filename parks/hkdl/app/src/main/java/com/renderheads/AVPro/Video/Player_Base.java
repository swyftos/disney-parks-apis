package com.renderheads.AVPro.Video;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.util.Base64;
import android.view.Surface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.util.Constants;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Predicate;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
public abstract class Player_Base implements SurfaceTexture.OnFrameAvailableListener {
    protected static int Command_Close = 1;
    protected static int Command_Open = 0;
    protected static final int ErrorCode_DecodeFailed = 200;
    protected static final int ErrorCode_LoadFailed = 100;
    protected static final int ErrorCode_None = 0;
    protected static final int Format_Dash = 2;
    protected static final int Format_HLS = 1;
    protected static final int Format_SS = 3;
    protected static final int Format_Unknown = 0;
    protected static final int Status_Buffering = 32;
    protected static final int Status_Cached = 256;
    protected static final int Status_ExternalPlaybackActive = 128;
    protected static final int Status_Failed = Integer.MIN_VALUE;
    protected static final int Status_Finished = 8;
    protected static final int Status_FinishedSeeking = 512;
    protected static final int Status_HasAudio = 33554432;
    protected static final int Status_HasMetadata = 134217728;
    protected static final int Status_HasText = 67108864;
    protected static final int Status_HasVariants = 268435456;
    protected static final int Status_HasVideo = 16777216;
    protected static final int Status_Paused = 4;
    protected static final int Status_Playing = 2;
    protected static final int Status_ReadyToPlay = 1;
    protected static final int Status_Seeking = 16;
    protected static final int Status_Stalled = 64;
    protected static final int Status_Unknown = 0;
    protected static final int Status_UpdatedAssetInfo = 65536;
    protected static final int Status_UpdatedBufferedTimeRanges = 262144;
    protected static final int Status_UpdatedSeekableTimeRanges = 524288;
    protected static final int Status_UpdatedText = 1048576;
    protected static final int Status_UpdatedTexture = 131072;
    protected static int VideoCommand_AudioVolumes = 4;
    protected static int VideoCommand_Pause = 1;
    protected static int VideoCommand_Play = 0;
    protected static int VideoCommand_PlaybackRate = 7;
    protected static int VideoCommand_Seek = 3;
    protected static int VideoCommand_SeekFast = 6;
    protected static int VideoCommand_SeekWithTolerances = 8;
    protected static int VideoCommand_SetAudioTrack = 10;
    protected static int VideoCommand_SetLooping = 5;
    protected static int VideoCommand_SetTextTrack = 11;
    protected static int VideoCommand_SetVideoTrack = 9;
    protected static int VideoCommand_SetVideoVariant = 12;
    protected static int VideoCommand_Stop = 2;
    protected static final int VideoState_Buffering = 4;
    protected static final int VideoState_Finished = 8;
    protected static final int VideoState_Idle = 0;
    protected static final int VideoState_Opening = 1;
    protected static final int VideoState_Paused = 7;
    protected static final int VideoState_Playing = 5;
    protected static final int VideoState_Prepared = 3;
    protected static final int VideoState_Preparing = 2;
    protected static final int VideoState_Stopped = 6;
    protected static final int VideoState_Unknown = -1;
    protected String m_CodecString;
    protected Queue<VideoCommand> m_CommandQueue;
    protected Context m_Context;
    protected float m_DisplayRate_FrameRate;
    protected long m_DisplayRate_LastSystemTimeMS;
    protected long m_DisplayRate_NumberFrames;
    protected int m_ExtractWaitTimeout;
    protected AtomicBoolean m_Extracting;
    protected long m_FrameArrivalThreadID;
    private String m_NewCodecString;
    protected int m_Rotation;
    protected String m_SourceAudioId;
    protected String m_SourceVideoId;
    protected long m_TextureTimeStamp;
    private TimedMetadata m_TimedMetadata;
    protected int m_VideoState;
    protected TrackInfoForReturn[] m_aAudioTrackInfo;
    protected double[] m_aCachedBufferedTimeRangesResult;
    protected double[] m_aCachedSeekableTimeRangesResult;
    protected double[] m_aGetBufferedTimeRangesResult;
    protected double[] m_aGetSeekableTimeRangesResult;
    protected TrackInfoForReturn[] m_aTextTrackInfo;
    protected TrackInfoForReturn[] m_aVideoTrackInfo;
    protected boolean m_bAudioTracksDirty;
    private boolean m_bIsStalled;
    protected boolean m_bPlaybackRateSetPaused;
    protected boolean m_bSourceHasAudio;
    protected boolean m_bSourceHasSubtitles;
    protected boolean m_bSourceHasTimedText;
    protected boolean m_bSourceHasVideo;
    protected boolean m_bTextTracksDirty;
    protected boolean m_bUltraBuild;
    protected boolean m_bVideoTracksDirty;
    protected AtomicBoolean m_bVideo_AcceptCommands;
    protected AtomicBoolean m_bVideo_FormatSet;
    protected AtomicBoolean m_bVideo_ReadyStateSet;
    protected AtomicBoolean m_bVideo_RenderSurfaceCreated;
    private boolean m_bWantResolutionChange;
    private boolean m_bWasBuffering_Stalled;
    private String m_currentTextCue;
    private double m_dCurrentAbsoluteTimestamp;
    private double m_dGetCurrentTimeS;
    protected float m_fSourceVideoFrameRate;
    protected int m_iAudioSubsystem;
    protected int m_iCurrentAudioTrackIndex;
    protected int m_iCurrentAudioTrack_NumChannels;
    protected int m_iCurrentTextTrackIndex;
    protected int m_iCurrentVideoTrackIndex;
    protected int m_iCurrentVideoVariantIndex;
    protected int m_iDefaultAudioTrackIndex;
    protected int m_iDefaultTextTrackIndex;
    protected int m_iDefaultVideoTrackIndex;
    private int m_iGetAudioBufferedSampleCount;
    protected int m_iLastError;
    private int m_iNewRotation;
    protected int m_iNumberAudioTracks;
    protected AtomicInteger m_iNumberFramesAvailable;
    protected int m_iNumberTextTracks;
    protected int m_iNumberVideoTracks;
    protected int m_iPlayerIndex;
    protected int m_iSourceAudioBitrate;
    protected int m_iSourceVideoBitrate;
    protected int m_iSourceVideoStereoMode;
    private int m_iWantResolutionChangeInFrames;
    private AtomicBoolean m_bUpdateScheduled = new AtomicBoolean(false);
    protected double[] m_aCurrentStateValues = new double[10];
    protected final int Audio_System = 0;
    protected final int Audio_Unity = 1;
    protected final int Audio_SystemWithCapture = 2;
    protected final int Audio_FacebookAudio360 = 3;
    protected int m_iSetting_AudioSubsystem = 0;
    protected int m_iSetting_Audio360ChannelIndex = 0;
    protected int m_iSetting_Audio360LatencyMS = 0;
    protected int m_iSetting_ForcedFileFormat = 0;
    protected boolean m_bSetting_PreferSoftwareDecoder = false;
    protected boolean m_bSetting_ForceRtpTCP = false;
    protected boolean m_bSetting_ForceEnableMediaCodecAsynchronousQueueing = false;
    protected int m_iFileOffset = 0;
    protected LinkedList<OpenCloseCommand> m_OpenCloseCommandQueue = new LinkedList<>();
    protected AtomicInteger m_iCurrentOpenCloseCommand = new AtomicInteger(-1);
    private AtomicBoolean m_resolutionChanged = new AtomicBoolean(false);
    private AtomicInteger m_newResolution = new AtomicInteger(0);
    protected AtomicBoolean m_bVideoTracksDirty_Internal = new AtomicBoolean(false);
    protected AtomicBoolean m_bAudioTracksDirty_Internal = new AtomicBoolean(false);
    protected AtomicBoolean m_bTextTracksDirty_Internal = new AtomicBoolean(false);
    protected String m_KeyServerAuthToken = null;
    protected String m_OverrideDecryptionKey = null;
    protected final ReentrantLock _mutex = new ReentrantLock();
    protected double[] m_aCachedStatusReturn = new double[2];
    private String m_CachedTextCue = "";
    protected List<VideoTrackVariants> m_lVideoTrackVariantsInfo = new ArrayList();
    private double[] m_aAssetInfo = new double[9];
    protected boolean m_bShowPosterFrame = false;
    protected int m_Width = 0;
    protected int m_Height = 0;
    private int m_iNewWidth = 0;
    private int m_iNewHeight = 0;
    protected long m_DurationMs = 0;
    protected boolean m_bLooping = false;
    protected float m_fPlaybackRate = 1.0f;
    protected int m_FrameCount = 0;
    protected boolean m_bIsStream = false;
    protected boolean m_bIsLive = false;
    protected boolean m_bIsBuffering = false;
    protected boolean m_bIsSeeking = false;
    protected boolean m_bFinishedSeeking = false;
    protected float m_AudioVolume = 1.0f;
    protected float m_AudioPan = 0.0f;
    protected boolean m_AudioMuted = false;
    protected float m_fBufferingProgressPercent = 0.0f;

    public final class OpenCloseCommand {
        public final int _command;
        public String _FilePath = null;
        public long _FileOffset = 0;
        public String _Header = null;
        public int _ForcedFileFormat = 0;
        public int _AudioSubsystem = 0;
        public int _Audio360Channels = 0;
        public int _Audio360LatencyMS = 0;
        public boolean _PreferSoftwareDecoder = false;
        public boolean _ForceRtpTCP = false;
        public boolean _ForceEnableMediaCodecAsynchronousQueueing = false;

        public OpenCloseCommand(int i) {
            this._command = i;
        }
    }

    public final class TrackInfoForReturn {
        public final Object[] m_aObjects;
        public final byte[][] m_aPart1;
        public final double[] m_aPart2;

        public TrackInfoForReturn(int i, int i2) {
            this.m_aPart1 = null;
            this.m_aPart2 = null;
            this.m_aObjects = new Object[]{bArr, dArr};
            byte[][] bArr = new byte[i][];
            this.m_aPart1 = bArr;
            double[] dArr = new double[i2];
            this.m_aPart2 = dArr;
        }
    }

    public final class Variant {
        public final TrackInfoForReturn m_Variant;

        public Variant(int i, int i2, int i3, int i4, float f, String str) {
            TrackInfoForReturn trackInfoForReturn = new TrackInfoForReturn(0, 7);
            this.m_Variant = trackInfoForReturn;
            double[] dArr = trackInfoForReturn.m_aPart2;
            dArr[0] = i;
            dArr[1] = i2;
            dArr[2] = i3;
            dArr[3] = i4;
            dArr[4] = f;
            dArr[5] = GetCodecTypeFromString(str);
            trackInfoForReturn.m_aPart2[6] = GetCodecTypeFromString("");
        }

        public static long GetCodecTypeFromString(String str) {
            if (str == null) {
                return 0L;
            }
            if (str.startsWith("ac-3")) {
                return 1633889587L;
            }
            if (str.startsWith("alac")) {
                return 1634492771L;
            }
            if (str.startsWith("avc1")) {
                return 1635148593L;
            }
            if (str.startsWith("avc3")) {
                return 1635148595L;
            }
            if (str.startsWith("dvh1")) {
                return 1685481521L;
            }
            if (str.startsWith("dvhe")) {
                return 1685481573L;
            }
            if (str.startsWith("ec-3")) {
                return 1700998451L;
            }
            if (str.startsWith("fLaC")) {
                return 1716281667L;
            }
            if (str.startsWith("hev1")) {
                return 1751479857L;
            }
            if (str.startsWith("hvc1")) {
                return 1752589105L;
            }
            if (str.startsWith("mjpg")) {
                return 1835692135L;
            }
            if (str.startsWith("mp4a")) {
                return 1836069985L;
            }
            if (str.startsWith("stpp")) {
                return 1937010800L;
            }
            return str.startsWith("wvtt") ? 2004251764L : 0L;
        }
    }

    public final class VideoCommand {
        public int _command = -1;
        public int _intValue = 0;
        public long _longValue1 = 0;
        public long _longValue2 = 0;
        public long _longValue3 = 0;
        public float _floatValue = 0.0f;
    }

    public final class VideoTrackVariants {
        public Object[] m_aVariants;
        public final ArrayList m_lVariantsForReturn = new ArrayList();

        public VideoTrackVariants(Player_Base player_Base) {
        }

        public final void AddVariant(int i, int i2, int i3, int i4, float f, String str) {
            this.m_lVariantsForReturn.add(new Variant(i, i2, i3, i4, f, str));
        }

        public final int GetNumVariants() {
            return this.m_lVariantsForReturn.size();
        }
    }

    public Player_Base(int i, boolean z) {
        this.m_iAudioSubsystem = 0;
        this.m_bIsStalled = false;
        this.m_bWasBuffering_Stalled = false;
        this.m_CodecString = "";
        this.m_bWantResolutionChange = false;
        this.m_iWantResolutionChangeInFrames = 0;
        this.m_NewCodecString = "";
        this.m_aCachedSeekableTimeRangesResult = new double[2];
        this.m_aGetSeekableTimeRangesResult = new double[2];
        this.m_aCachedBufferedTimeRangesResult = new double[2];
        this.m_aGetBufferedTimeRangesResult = new double[2];
        this.m_dCurrentAbsoluteTimestamp = 0.0d;
        this.m_dGetCurrentTimeS = 0.0d;
        this.m_iGetAudioBufferedSampleCount = 0;
        this.m_currentTextCue = "";
        this.m_bUltraBuild = z;
        this.m_iPlayerIndex = i;
        this.m_iAudioSubsystem = 0;
        this.m_CodecString = "";
        this.m_bWantResolutionChange = false;
        this.m_iWantResolutionChangeInFrames = 0;
        this.m_NewCodecString = "";
        AtomicInteger atomicInteger = new AtomicInteger();
        this.m_iNumberFramesAvailable = atomicInteger;
        atomicInteger.set(0);
        this.m_TextureTimeStamp = 0L;
        this.m_CommandQueue = new LinkedList();
        this.m_VideoState = -1;
        AVPLog.Debug("Player_Base : m_VideoState = VideoState_Unknown", new Object[0]);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        this.m_bVideo_RenderSurfaceCreated = atomicBoolean;
        atomicBoolean.set(false);
        AtomicBoolean atomicBoolean2 = new AtomicBoolean();
        this.m_bVideo_AcceptCommands = atomicBoolean2;
        atomicBoolean2.set(false);
        AtomicBoolean atomicBoolean3 = new AtomicBoolean();
        this.m_bVideo_FormatSet = atomicBoolean3;
        atomicBoolean3.set(false);
        AtomicBoolean atomicBoolean4 = new AtomicBoolean();
        this.m_bVideo_ReadyStateSet = atomicBoolean4;
        atomicBoolean4.set(false);
        this.m_iCurrentAudioTrackIndex = -1;
        this.m_iCurrentVideoTrackIndex = -1;
        this.m_iCurrentTextTrackIndex = -1;
        this.m_iCurrentVideoVariantIndex = -1;
        AVPLog.Debug("Player_Base : m_iCurrentVideoVariantIndex = " + this.m_iCurrentVideoVariantIndex, new Object[0]);
        this.m_iCurrentAudioTrack_NumChannels = 0;
        this.m_iDefaultAudioTrackIndex = -1;
        this.m_iDefaultVideoTrackIndex = -1;
        this.m_iDefaultTextTrackIndex = -1;
        this.m_bSourceHasVideo = false;
        this.m_iNumberVideoTracks = 0;
        this.m_fSourceVideoFrameRate = 0.0f;
        this.m_iSourceVideoBitrate = 0;
        this.m_iSourceVideoStereoMode = -1;
        this.m_SourceVideoId = "";
        this.m_bVideoTracksDirty = false;
        this.m_bVideoTracksDirty_Internal.set(false);
        this.m_bSourceHasAudio = false;
        this.m_iNumberAudioTracks = 0;
        this.m_iSourceAudioBitrate = 0;
        this.m_SourceAudioId = "";
        this.m_bAudioTracksDirty = false;
        this.m_bAudioTracksDirty_Internal.set(false);
        this.m_iNumberTextTracks = 0;
        this.m_bTextTracksDirty = false;
        this.m_bTextTracksDirty_Internal.set(false);
        this.m_bSourceHasTimedText = false;
        this.m_bSourceHasSubtitles = false;
        this.m_DisplayRate_FrameRate = 0.0f;
        this.m_DisplayRate_NumberFrames = 0L;
        this.m_DisplayRate_LastSystemTimeMS = System.nanoTime();
        this.m_aCachedSeekableTimeRangesResult = new double[2];
        this.m_aGetSeekableTimeRangesResult = new double[2];
        this.m_aCachedBufferedTimeRangesResult = new double[2];
        this.m_aGetBufferedTimeRangesResult = new double[2];
        this.m_dCurrentAbsoluteTimestamp = 0.0d;
        this.m_dGetCurrentTimeS = 0.0d;
        this.m_iGetAudioBufferedSampleCount = 0;
        this.m_currentTextCue = "";
        this.m_bIsStalled = false;
        this.m_bWasBuffering_Stalled = false;
        this.m_iLastError = 0;
        this.m_Extracting = new AtomicBoolean(false);
        this.m_ExtractWaitTimeout = 50;
        this.m_FrameArrivalThreadID = -1L;
    }

    private boolean GetHaveNetworkConnection() {
        Context context = this.m_Context;
        if (context != null) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            for (Network network : connectivityManager.getAllNetworks()) {
                NetworkInfo networkInfo = connectivityManager.getNetworkInfo(network);
                if (networkInfo != null && ((networkInfo.getTypeName().equalsIgnoreCase("WIFI") || networkInfo.getTypeName().equalsIgnoreCase("MOBILE")) && networkInfo.isAvailable() && networkInfo.isConnected())) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean UpdateAndGetIsStalled() {
        return false;
    }

    private boolean UpdateAndGetIsStalled_Simple() {
        StringBuilder sb;
        boolean zIsPlaying = IsPlaying();
        boolean zIsBuffering = IsBuffering();
        if (this.m_bIsStalled) {
            if (!zIsBuffering) {
                this.m_bIsStalled = false;
                sb = new StringBuilder("UpdateAndGetIsStalled_Simple : m_bIsStalled = FALSE | bIsPlaying = ");
                sb.append(zIsPlaying);
                sb.append(" | bIsBuffering = ");
                sb.append(zIsBuffering);
                LogInstrumentation.i("AVProVideo", sb.toString());
            }
        } else if (this.m_bIsStream && zIsPlaying && !this.m_bWasBuffering_Stalled && zIsBuffering && !GetHaveNetworkConnection()) {
            this.m_bIsStalled = true;
            sb = new StringBuilder("UpdateAndGetIsStalled_Simple : m_bIsStalled = TRUE | bIsPlaying = ");
            sb.append(zIsPlaying);
            sb.append(" | m_bWasBuffering_Stalled = ");
            zIsPlaying = this.m_bWasBuffering_Stalled;
            sb.append(zIsPlaying);
            sb.append(" | bIsBuffering = ");
            sb.append(zIsBuffering);
            LogInstrumentation.i("AVProVideo", sb.toString());
        }
        this.m_bWasBuffering_Stalled = zIsBuffering;
        return this.m_bIsStalled;
    }

    private void UpdateCommandQueue() {
        if (this.m_bVideo_AcceptCommands.get()) {
            this._mutex.lock();
            if (this.m_CommandQueue != null) {
                while (!this.m_CommandQueue.isEmpty()) {
                    VideoCommand videoCommandPoll = this.m_CommandQueue.poll();
                    int i = videoCommandPoll._command;
                    if (i == VideoCommand_Play) {
                        this._play();
                    } else if (i == VideoCommand_Pause) {
                        this._pause();
                    } else if (i == VideoCommand_Stop) {
                        this._stop();
                    } else if (i == VideoCommand_Seek) {
                        this._seek(videoCommandPoll._longValue1);
                    } else if (i == VideoCommand_SeekFast) {
                        this._seekFast(videoCommandPoll._longValue1);
                    } else if (i == VideoCommand_SeekWithTolerances) {
                        this._seekWithTolerances(videoCommandPoll._longValue1, videoCommandPoll._longValue2, videoCommandPoll._longValue3);
                    } else {
                        Player_Base player_Base = this;
                        if (i == VideoCommand_AudioVolumes) {
                            player_Base.UpdateAudioVolumes();
                        } else if (i == VideoCommand_SetLooping) {
                            player_Base.UpdateLooping();
                        } else if (i == VideoCommand_PlaybackRate) {
                            player_Base._setPlaybackRate(videoCommandPoll._floatValue);
                        } else if (i == VideoCommand_SetVideoTrack) {
                            player_Base._SetVideoTrack(videoCommandPoll._intValue);
                        } else if (i == VideoCommand_SetAudioTrack) {
                            player_Base._SetAudioTrack(videoCommandPoll._intValue);
                        } else if (i == VideoCommand_SetTextTrack) {
                            player_Base._SetTextTrack(videoCommandPoll._intValue);
                        } else if (i == VideoCommand_SetVideoVariant) {
                            player_Base._SetVideoVariant(videoCommandPoll._intValue);
                        }
                        this = player_Base;
                    }
                }
            }
            this._mutex.unlock();
        }
    }

    private void UpdateDisplayFrameRate(int i) {
        long jNanoTime = System.nanoTime();
        long j = (jNanoTime - this.m_DisplayRate_LastSystemTimeMS) / Constants.Network.MAX_PAYLOAD_SIZE;
        long j2 = this.m_DisplayRate_NumberFrames + ((long) i);
        this.m_DisplayRate_NumberFrames = j2;
        if (j >= 500) {
            this.m_DisplayRate_FrameRate = j2 / (j * 0.001f);
            this.m_DisplayRate_NumberFrames = 0L;
            this.m_DisplayRate_LastSystemTimeMS = jNanoTime;
        }
    }

    private void UpdateForResolutionChange() {
        if (this.m_bWantResolutionChange) {
            int i = this.m_iWantResolutionChangeInFrames - 1;
            this.m_iWantResolutionChangeInFrames = i;
            if (i <= 0) {
                this.m_bWantResolutionChange = false;
                this.m_iWantResolutionChangeInFrames = 0;
                AVPLog.Debug("Resolution has changed to: [{0}, {1}]", Integer.toString(this.m_iNewWidth), Integer.toString(this.m_iNewHeight));
                SetPlayerSurface(Manager.CreateSurface(this.m_iPlayerIndex, this.m_iNewWidth, this.m_iNewHeight, this.m_iNewRotation));
                this.m_newResolution.set((this.m_iNewWidth & 65535) | ((65535 & this.m_iNewHeight) << 16));
                this.m_resolutionChanged.set(true);
                this.m_Width = this.m_iNewWidth;
                this.m_Height = this.m_iNewHeight;
                this.m_Rotation = this.m_iNewRotation;
                this.m_CodecString = this.m_NewCodecString;
                this.m_bVideo_AcceptCommands.set(true);
                AVPLog.Info("UpdateForResolutionChange : m_bVideo_AcceptCommands.set( true )", new Object[0]);
            }
        }
    }

    private void UpdateOpenCloseCommandQueue() {
        if (this.m_iCurrentOpenCloseCommand.get() < 0) {
            synchronized (this.m_OpenCloseCommandQueue) {
                try {
                    OpenCloseCommand openCloseCommandPollFirst = this.m_OpenCloseCommandQueue.pollFirst();
                    if (openCloseCommandPollFirst != null) {
                        this.m_iCurrentOpenCloseCommand.set(openCloseCommandPollFirst._command);
                        int i = openCloseCommandPollFirst._command;
                        if (i == Command_Close) {
                            AVPLog.Debug("OPEN CLOSE COMMAND: _CloseVideo", new Object[0]);
                            _CloseVideo();
                        } else if (i == Command_Open) {
                            AVPLog.Debug("OPEN CLOSE COMMAND: _OpenVideoFromFile", new Object[0]);
                            boolean z_OpenVideoFromFile = _OpenVideoFromFile(openCloseCommandPollFirst._FilePath, openCloseCommandPollFirst._FileOffset, openCloseCommandPollFirst._Header, openCloseCommandPollFirst._ForcedFileFormat, openCloseCommandPollFirst._AudioSubsystem, openCloseCommandPollFirst._Audio360Channels, openCloseCommandPollFirst._Audio360LatencyMS, openCloseCommandPollFirst._PreferSoftwareDecoder, openCloseCommandPollFirst._ForceRtpTCP, openCloseCommandPollFirst._ForceEnableMediaCodecAsynchronousQueueing);
                            AVPLog.Debug("OPEN CLOSE COMMAND: _OpenVideoFromFile returned " + z_OpenVideoFromFile, new Object[0]);
                            if (!z_OpenVideoFromFile) {
                                this.m_OpenCloseCommandQueue.addFirst(openCloseCommandPollFirst);
                                this.m_iCurrentOpenCloseCommand.set(-1);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private void UpdateTextureTransform() {
    }

    private void _CloseVideo() {
        AVPLog.Debug("CloseVideo: Closing video in state = " + this.m_VideoState, new Object[0]);
        if (this.m_VideoState != -1) {
            this.m_CommandQueue = new LinkedList();
            this.m_bVideo_AcceptCommands.set(false);
            SetUpdateScheduled(false);
            this.m_Width = 0;
            this.m_Height = 0;
            this.m_CodecString = "";
            this.m_bWantResolutionChange = false;
            this.m_iWantResolutionChangeInFrames = 0;
            this.m_iNewWidth = 0;
            this.m_iNewHeight = 0;
            this.m_NewCodecString = "";
            this.m_DurationMs = 0L;
            this.m_fPlaybackRate = 1.0f;
            this.m_iCurrentAudioTrackIndex = -1;
            this.m_iCurrentVideoTrackIndex = -1;
            this.m_iCurrentTextTrackIndex = -1;
            this.m_iCurrentVideoVariantIndex = -1;
            AVPLog.Debug("_CloseVideo : m_iCurrentVideoVariantIndex = " + this.m_iCurrentVideoVariantIndex, new Object[0]);
            this.m_iCurrentAudioTrack_NumChannels = 0;
            this.m_iDefaultAudioTrackIndex = -1;
            this.m_iDefaultVideoTrackIndex = -1;
            this.m_iDefaultTextTrackIndex = -1;
            this.m_bSourceHasVideo = false;
            this.m_iNumberVideoTracks = 0;
            this.m_fSourceVideoFrameRate = 0.0f;
            this.m_iSourceVideoBitrate = 0;
            this.m_iSourceVideoStereoMode = -1;
            this.m_SourceVideoId = "";
            this.m_bVideoTracksDirty = false;
            this.m_bVideoTracksDirty_Internal.set(false);
            this.m_bSourceHasAudio = false;
            this.m_iNumberAudioTracks = 0;
            this.m_iSourceAudioBitrate = 0;
            this.m_SourceAudioId = "";
            this.m_bAudioTracksDirty = false;
            this.m_bAudioTracksDirty_Internal.set(false);
            this.m_iNumberTextTracks = 0;
            this.m_bTextTracksDirty = false;
            this.m_bTextTracksDirty_Internal.set(false);
            this.m_bSourceHasTimedText = false;
            this.m_bSourceHasSubtitles = false;
            this.m_aCachedSeekableTimeRangesResult = new double[2];
            this.m_aGetSeekableTimeRangesResult = new double[2];
            this.m_aCachedBufferedTimeRangesResult = new double[2];
            this.m_aGetBufferedTimeRangesResult = new double[2];
            this.m_dCurrentAbsoluteTimestamp = 0.0d;
            this.m_dGetCurrentTimeS = 0.0d;
            this.m_iGetAudioBufferedSampleCount = 0;
            this.m_currentTextCue = "";
            this.m_TextureTimeStamp = 0L;
            this.m_FrameCount = 0;
            this.m_fBufferingProgressPercent = 0.0f;
            this.m_bVideo_FormatSet.set(false);
            this.m_bVideo_ReadyStateSet.set(false);
            this.m_bIsStalled = false;
            this.m_bWasBuffering_Stalled = false;
            this.m_iLastError = 0;
            CloseVideoOnPlayer();
            this.m_VideoState = -1;
            AVPLog.Debug("_CloseVideo : m_VideoState = VideoState_Unknown", new Object[0]);
            if (this.m_iCurrentOpenCloseCommand.get() != Command_Close) {
                return;
            }
        } else if (this.m_iCurrentOpenCloseCommand.get() != Command_Close) {
            return;
        }
        this.m_iCurrentOpenCloseCommand.set(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _Deinitialise() {
        AVPLog.Debug("_Deinitialise() CALLED", new Object[0]);
        _CloseVideo();
        this._mutex.lock();
        Queue<VideoCommand> queue = this.m_CommandQueue;
        if (queue != null) {
            queue.clear();
            this.m_CommandQueue = null;
        }
        this._mutex.unlock();
        DeinitializeVideoPlayer();
        AVPLog.Debug("_Deinitialise() END", new Object[0]);
    }

    public static /* synthetic */ boolean a(int i, VideoCommand videoCommand) {
        return videoCommand._command == i;
    }

    public abstract void AddMediaToCache(String str, String str2, double d, int i, int i2);

    public abstract void AddMediaToCache(String str, String str2, double d, int i, int i2, double d2, int i3, int i4);

    public void AddVideoCommandFloat(int i, float f) {
        this._mutex.lock();
        Queue<VideoCommand> queue = this.m_CommandQueue;
        if (queue != null) {
            VideoCommand videoCommand = new VideoCommand();
            videoCommand._command = i;
            videoCommand._floatValue = f;
            queue.add(videoCommand);
        }
        this._mutex.unlock();
    }

    public void AddVideoCommandInt(int i, int i2) {
        this._mutex.lock();
        Queue<VideoCommand> queue = this.m_CommandQueue;
        if (queue != null) {
            VideoCommand videoCommand = new VideoCommand();
            videoCommand._command = i;
            videoCommand._intValue = i2;
            queue.add(videoCommand);
        }
        this._mutex.unlock();
    }

    public void AddVideoCommandLong(int i, long j) {
        this._mutex.lock();
        Queue<VideoCommand> queue = this.m_CommandQueue;
        if (queue != null) {
            VideoCommand videoCommand = new VideoCommand();
            videoCommand._command = i;
            videoCommand._longValue1 = j;
            queue.add(videoCommand);
        }
        this._mutex.unlock();
    }

    public void AddVideoCommandLongLongLong(int i, long j, long j2, long j3) {
        this._mutex.lock();
        Queue<VideoCommand> queue = this.m_CommandQueue;
        if (queue != null) {
            VideoCommand videoCommand = new VideoCommand();
            videoCommand._command = i;
            videoCommand._longValue1 = j;
            videoCommand._longValue2 = j2;
            videoCommand._longValue3 = j3;
            queue.add(videoCommand);
        }
        this._mutex.unlock();
    }

    public abstract boolean CanPlay();

    public abstract void CancelDownloadOfMediaToCache(String str);

    /* JADX WARN: Code duplicated, block: B:22:0x0086 A[Catch: all -> 0x003f, TryCatch #0 {all -> 0x003f, blocks: (B:5:0x000c, B:7:0x0014, B:10:0x0042, B:12:0x004a, B:14:0x0058, B:15:0x005f, B:17:0x0061, B:19:0x006b, B:21:0x0079, B:22:0x0086, B:24:0x008f, B:26:0x009d, B:28:0x00ab, B:29:0x00c0, B:30:0x00c4), top: B:33:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00c4 A[Catch: all -> 0x003f, TryCatch #0 {all -> 0x003f, blocks: (B:5:0x000c, B:7:0x0014, B:10:0x0042, B:12:0x004a, B:14:0x0058, B:15:0x005f, B:17:0x0061, B:19:0x006b, B:21:0x0079, B:22:0x0086, B:24:0x008f, B:26:0x009d, B:28:0x00ab, B:29:0x00c0, B:30:0x00c4), top: B:33:0x000c }] */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x00c4, please report this as an issue */
    public void CloseVideo() {
        LinkedList<OpenCloseCommand> linkedList;
        OpenCloseCommand openCloseCommand;
        AVPLog.Debug("CloseVideo CALLED", new Object[0]);
        synchronized (this.m_OpenCloseCommandQueue) {
            for (int i = 0; i < this.m_OpenCloseCommandQueue.size(); i++) {
                try {
                    AVPLog.Debug("CloseVideo: command (" + i + ") : command = " + this.m_OpenCloseCommandQueue.get(i)._command, new Object[0]);
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.m_OpenCloseCommandQueue.size() <= 0) {
                if (this.m_OpenCloseCommandQueue.size() <= 1 && this.m_OpenCloseCommandQueue.getFirst()._command == Command_Close && this.m_OpenCloseCommandQueue.get(1)._command == Command_Open) {
                    AVPLog.Debug("CloseVideo: Early out : Currently closing and the next is an open, just remove everything except the close", new Object[0]);
                    this.m_OpenCloseCommandQueue.clear();
                    linkedList = this.m_OpenCloseCommandQueue;
                    openCloseCommand = new OpenCloseCommand(Command_Close);
                } else {
                    AVPLog.Debug("CloseVideo: Something already being processed currently, add the close to the list | m_iCurrentOpenCloseCommand.get() = " + this.m_iCurrentOpenCloseCommand.get() + " | m_OpenCloseCommandQueue.size() = " + this.m_OpenCloseCommandQueue.size(), new Object[0]);
                    linkedList = this.m_OpenCloseCommandQueue;
                    openCloseCommand = new OpenCloseCommand(Command_Close);
                }
                linkedList.add(openCloseCommand);
            } else if (this.m_OpenCloseCommandQueue.getLast()._command == Command_Close) {
                AVPLog.Debug("CloseVideo: Early out : Last command is already a close", new Object[0]);
            } else if (this.m_iCurrentOpenCloseCommand.get() == Command_Close && this.m_OpenCloseCommandQueue.getFirst()._command == Command_Open) {
                AVPLog.Debug("CloseVideo: Early out : Currently closing and the next is an open, just remove the open", new Object[0]);
                this.m_OpenCloseCommandQueue.clear();
            } else {
                if (this.m_OpenCloseCommandQueue.size() <= 1) {
                    AVPLog.Debug("CloseVideo: Something already being processed currently, add the close to the list | m_iCurrentOpenCloseCommand.get() = " + this.m_iCurrentOpenCloseCommand.get() + " | m_OpenCloseCommandQueue.size() = " + this.m_OpenCloseCommandQueue.size(), new Object[0]);
                    linkedList = this.m_OpenCloseCommandQueue;
                    openCloseCommand = new OpenCloseCommand(Command_Close);
                } else {
                    AVPLog.Debug("CloseVideo: Something already being processed currently, add the close to the list | m_iCurrentOpenCloseCommand.get() = " + this.m_iCurrentOpenCloseCommand.get() + " | m_OpenCloseCommandQueue.size() = " + this.m_OpenCloseCommandQueue.size(), new Object[0]);
                    linkedList = this.m_OpenCloseCommandQueue;
                    openCloseCommand = new OpenCloseCommand(Command_Close);
                }
                linkedList.add(openCloseCommand);
            }
        }
    }

    public abstract void CloseVideoOnPlayer();

    public void Deinitialise() {
        synchronized (this.m_OpenCloseCommandQueue) {
            this.m_OpenCloseCommandQueue.clear();
            this.m_iCurrentOpenCloseCommand.set(-1);
        }
        ((Activity) this.m_Context).runOnUiThread(new Runnable() { // from class: com.renderheads.AVPro.Video.Player_Base.1
            @Override // java.lang.Runnable
            public final void run() {
                Player_Base.this._Deinitialise();
            }
        });
    }

    public abstract void DeinitializeVideoPlayer();

    public boolean GetAndSetUpdateScheduled() {
        if (this.m_bUpdateScheduled.get()) {
            return true;
        }
        this.m_bUpdateScheduled.set(true);
        return false;
    }

    public double[] GetAssetInfo() {
        int i;
        double[] dArr = this.m_aAssetInfo;
        dArr[0] = 1.0d;
        dArr[1] = GetDurationS();
        this.m_aAssetInfo[2] = GetWidth();
        this.m_aAssetInfo[3] = GetHeight();
        this.m_aAssetInfo[4] = GetSourceVideoFrameRate();
        this.m_aAssetInfo[5] = GetNumberVideoTracks();
        this.m_aAssetInfo[6] = GetNumberAudioTracks();
        this.m_aAssetInfo[7] = GetNumberTextTracks();
        this.m_aAssetInfo[8] = 0.0d;
        if (this.m_bUltraBuild) {
            List<VideoTrackVariants> list = this.m_lVideoTrackVariantsInfo;
            VideoTrackVariants videoTrackVariants = (list == null || (i = this.m_iCurrentVideoTrackIndex) <= -1 || i >= list.size()) ? null : this.m_lVideoTrackVariantsInfo.get(this.m_iCurrentVideoTrackIndex);
            this.m_aAssetInfo[8] = (videoTrackVariants == null || videoTrackVariants.m_lVariantsForReturn.size() == 0) ? 0 : videoTrackVariants.m_lVariantsForReturn.size();
        }
        AVPLog.Debug("GetAssetInfo: duration = " + this.m_aAssetInfo[1] + " | width = " + this.m_aAssetInfo[2] + " | height = " + this.m_aAssetInfo[3] + " | frameRate = " + this.m_aAssetInfo[4] + " | videoTrackCount = " + this.m_aAssetInfo[5] + " | audioTrackCount = " + this.m_aAssetInfo[6] + " | textTrackCount = " + this.m_aAssetInfo[7] + " | varaintCount = " + this.m_aAssetInfo[8], new Object[0]);
        return this.m_aAssetInfo;
    }

    public abstract int GetAudioBufferedSampleCount();

    public float GetAudioPan() {
        return this.m_AudioPan;
    }

    public Object[] GetAudioTrackInfoNew(int i) {
        if (i <= -1) {
            return null;
        }
        TrackInfoForReturn[] trackInfoForReturnArr = this.m_aAudioTrackInfo;
        if (i < trackInfoForReturnArr.length) {
            return trackInfoForReturnArr[i].m_aObjects;
        }
        return null;
    }

    public boolean GetAudioTracksDirty() {
        return this.m_bAudioTracksDirty;
    }

    public double[] GetBufferedTimeRanges() {
        return this.m_aCachedBufferedTimeRangesResult;
    }

    public abstract float GetBufferingProgressPercent();

    public abstract double[] GetCachedMediaStatus(String str);

    public Context GetContext() {
        return this.m_Context;
    }

    public abstract double GetCurrentAbsoluteTimestamp();

    public int GetCurrentAudioTrackBitrate() {
        return this.m_iSourceAudioBitrate;
    }

    public String GetCurrentAudioTrackId() {
        return this.m_SourceAudioId;
    }

    public int GetCurrentAudioTrackIndex() {
        return this.m_iCurrentAudioTrackIndex;
    }

    public int GetCurrentAudioTrackNumChannels() {
        return this.m_iCurrentAudioTrack_NumChannels;
    }

    public double[] GetCurrentStateValues() {
        return this.m_aCurrentStateValues;
    }

    public String GetCurrentTextCue() {
        return this.m_CachedTextCue;
    }

    public int GetCurrentTextTrackIndex() {
        return this.m_iCurrentTextTrackIndex;
    }

    public abstract double GetCurrentTimeS();

    public int GetCurrentVideoTrackBitrate() {
        return this.m_iSourceVideoBitrate;
    }

    public String GetCurrentVideoTrackId() {
        return this.m_SourceVideoId;
    }

    public int GetCurrentVideoTrackIndex() {
        return this.m_iCurrentVideoTrackIndex;
    }

    public int GetCurrentVideoTrackStereoMode() {
        return this.m_iSourceVideoStereoMode;
    }

    public int GetCurrentVideoTrackVariantIndex() {
        return this.m_iCurrentVideoVariantIndex;
    }

    public Object[] GetCurrentVideoTrackVariantInfo(int i) {
        List<VideoTrackVariants> list = this.m_lVideoTrackVariantsInfo;
        if (list != null) {
            int i2 = this.m_iCurrentVideoTrackIndex;
            VideoTrackVariants videoTrackVariants = (i2 <= -1 || i2 >= list.size()) ? null : this.m_lVideoTrackVariantsInfo.get(this.m_iCurrentVideoTrackIndex);
            if (videoTrackVariants != null) {
                int size = videoTrackVariants.m_lVariantsForReturn.size();
                if (i > -1 && i < size) {
                    return ((Variant) videoTrackVariants.m_lVariantsForReturn.get(i)).m_Variant.m_aObjects;
                }
            }
        }
        return null;
    }

    public Object[] GetCurrentVideoTrackVariantsInfo() {
        List<VideoTrackVariants> list = this.m_lVideoTrackVariantsInfo;
        if (list != null) {
            int i = this.m_iCurrentVideoTrackIndex;
            VideoTrackVariants videoTrackVariants = (i <= -1 || i >= list.size()) ? null : this.m_lVideoTrackVariantsInfo.get(this.m_iCurrentVideoTrackIndex);
            if (videoTrackVariants != null) {
                int size = videoTrackVariants.m_lVariantsForReturn.size();
                videoTrackVariants.m_aVariants = new Object[size];
                for (int i2 = 0; i2 < size; i2++) {
                    videoTrackVariants.m_aVariants[i2] = ((Variant) videoTrackVariants.m_lVariantsForReturn.get(i2)).m_Variant.m_aObjects;
                }
                return videoTrackVariants.m_aVariants;
            }
        }
        return null;
    }

    public float GetDisplayRate() {
        return this.m_DisplayRate_FrameRate;
    }

    public double GetDurationS() {
        if (this.m_bIsLive) {
            return Double.POSITIVE_INFINITY;
        }
        return this.m_DurationMs * 0.001d;
    }

    public long GetEstimatedBandwidthUsed() {
        return 0L;
    }

    public int GetFrameCount() {
        return this.m_FrameCount;
    }

    public int GetHeight() {
        return this.m_Height;
    }

    public int GetLastErrorCode() {
        int i = this.m_iLastError;
        this.m_iLastError = 0;
        return i;
    }

    public int GetNumberAudioTracks() {
        return this.m_iNumberAudioTracks;
    }

    public int GetNumberTextTracks() {
        return this.m_iNumberTextTracks;
    }

    public int GetNumberVideoTracks() {
        return this.m_iNumberVideoTracks;
    }

    public float GetPlaybackRate() {
        return this.m_fPlaybackRate;
    }

    public int GetPlayerIndex() {
        return this.m_iPlayerIndex;
    }

    public double[] GetSeekableTimeRanges() {
        return this.m_aCachedSeekableTimeRangesResult;
    }

    public float GetSourceVideoFrameRate() {
        return this.m_fSourceVideoFrameRate;
    }

    public Map<String, String> GetStringAsMap(String str, String str2) {
        AVPLog.Debug("GetStringAsMap CALLED", new Object[0]);
        HashMap map = null;
        if (this.m_bUltraBuild) {
            if (str != null && !str.isEmpty()) {
                map = new HashMap();
                for (String str3 : str.split("[\\r\\n]+")) {
                    String[] strArrSplit = str3.split(":", 2);
                    map.put(strArrSplit[0], strArrSplit.length == 1 ? "" : strArrSplit[1]);
                }
            }
            if (str2 != null && !str2.isEmpty()) {
                if (map == null) {
                    map = new HashMap();
                }
                map.put("Authorization", str2);
            }
            if (map != null) {
                AVPLog.Debug("GetStringAsMap : pairsMap = " + map.toString(), new Object[0]);
            }
        }
        return map;
    }

    public Object[] GetTextTrackInfoNew(int i) {
        if (i <= -1) {
            return null;
        }
        TrackInfoForReturn[] trackInfoForReturnArr = this.m_aTextTrackInfo;
        if (i < trackInfoForReturnArr.length) {
            return trackInfoForReturnArr[i].m_aObjects;
        }
        return null;
    }

    public boolean GetTextTracksDirty() {
        return this.m_bTextTracksDirty;
    }

    public long GetTextureTimeStamp() {
        return this.m_TextureTimeStamp / 100;
    }

    public TimedMetadata GetTimedMetadata() {
        return this.m_TimedMetadata;
    }

    public int GetVideoDimensions() {
        return this.m_newResolution.get();
    }

    public Object[] GetVideoTrackInfoNew(int i) {
        if (i <= -1) {
            return null;
        }
        TrackInfoForReturn[] trackInfoForReturnArr = this.m_aVideoTrackInfo;
        if (i < trackInfoForReturnArr.length) {
            return trackInfoForReturnArr[i].m_aObjects;
        }
        return null;
    }

    public Object[] GetVideoTrackVariantsInfo(int i) {
        List<VideoTrackVariants> list = this.m_lVideoTrackVariantsInfo;
        if (list != null) {
            VideoTrackVariants videoTrackVariants = (i <= -1 || i >= list.size()) ? null : this.m_lVideoTrackVariantsInfo.get(i);
            if (videoTrackVariants != null) {
                int size = videoTrackVariants.m_lVariantsForReturn.size();
                videoTrackVariants.m_aVariants = new Object[size];
                for (int i2 = 0; i2 < size; i2++) {
                    videoTrackVariants.m_aVariants[i2] = ((Variant) videoTrackVariants.m_lVariantsForReturn.get(i2)).m_Variant.m_aObjects;
                }
                return videoTrackVariants.m_aVariants;
            }
        }
        return null;
    }

    public boolean GetVideoTracksDirty() {
        return this.m_bVideoTracksDirty;
    }

    public float GetVolume() {
        return this.m_AudioVolume;
    }

    public int GetWidth() {
        return this.m_Width;
    }

    public abstract float[] GrabAudio(int i, int i2);

    public boolean HasAudio() {
        return this.m_bSourceHasAudio;
    }

    public boolean HasMetaData() {
        if (GetDurationS() > 0.0d) {
            return (this.m_bSourceHasVideo && GetWidth() > 0 && GetHeight() > 0) || this.m_bSourceHasAudio;
        }
        return false;
    }

    public boolean HasSubtitles() {
        return this.m_bSourceHasSubtitles;
    }

    public boolean HasTimedText() {
        return this.m_bSourceHasTimedText;
    }

    public boolean HasVideo() {
        return this.m_bSourceHasVideo;
    }

    public boolean Initialise(Context context, boolean z, int i, int i2, int i3, int i4, boolean z2, int i5, int i6, int i7, int i8, double d, float f, float f2, boolean z3, boolean z4) {
        AVPLog.Debug("iMinBufferMs = " + i5 + " | iMaxBufferMs = " + i6 + " | iBufferForPlaybackMs = " + i7 + " | iBufferForPlaybackAfterRebufferMs = " + i8, new Object[0]);
        this.m_Context = context;
        SetPlayerOptions(this.m_bShowPosterFrame);
        return InitialisePlayer(z, i, i2, i3, i4, z2, i5, i6, i7, i8, d, f, f2, z3, z4);
    }

    public abstract boolean InitialisePlayer(boolean z, int i, int i2, int i3, int i4, boolean z2, int i5, int i6, int i7, int i8, double d, float f, float f2, boolean z3, boolean z4);

    public abstract void InternalUpdateAudioTrackInfoNew(int i);

    public abstract void InternalUpdateTextTrackInfoNew(int i);

    public abstract void InternalUpdateVideoTrackInfoNew(int i);

    public boolean IsBuffering() {
        return this.m_bIsBuffering;
    }

    public boolean IsExpectingNewVideoFrame() {
        int iFloor;
        if (HasVideo() && !IsFinished() && !IsPaused() && IsPlaying() && GetPlaybackRate() != 0.0f) {
            float fGetSourceVideoFrameRate = GetSourceVideoFrameRate();
            if (fGetSourceVideoFrameRate > 0.0f) {
                double dGetDurationS = GetDurationS();
                Math.max(0.0d, dGetDurationS);
                iFloor = (int) Math.floor(Math.max(0.0d, fGetSourceVideoFrameRate) * dGetDurationS);
            } else {
                iFloor = 0;
            }
            if (Manager.GetTextureFrameCount(this.m_iPlayerIndex) <= 0 || iFloor != 1) {
                return true;
            }
        }
        return false;
    }

    public abstract boolean IsFinished();

    public boolean IsLooping() {
        return this.m_bLooping;
    }

    public abstract boolean IsMediaCachingSupported();

    public boolean IsMuted() {
        return this.m_AudioMuted;
    }

    public abstract boolean IsPaused();

    public abstract boolean IsPlaying();

    public abstract boolean IsSeeking();

    public void MuteAudio(boolean z) {
        this.m_AudioMuted = z;
        RemoveDuplicateCommand(VideoCommand_AudioVolumes);
        AddVideoCommandInt(VideoCommand_AudioVolumes, 0);
    }

    public boolean OpenVideoFromFile(String str, String str2) {
        synchronized (this.m_OpenCloseCommandQueue) {
            AVPLog.Debug("OpenVideoFromFile: filePath = " + str + " | forcedFileFormat = " + this.m_iSetting_ForcedFileFormat + " | audioSubsystem = " + this.m_iSetting_AudioSubsystem + " | audio360Channels = " + this.m_iSetting_Audio360ChannelIndex + " | audio360LatencyMS = " + this.m_iSetting_Audio360LatencyMS + " | preferSoftwareDecoder = " + this.m_bSetting_PreferSoftwareDecoder + " | forceRtpTCP = " + this.m_bSetting_ForceRtpTCP + " | forceEnableMediaCodecAsynchronousQueueing = " + this.m_bSetting_ForceEnableMediaCodecAsynchronousQueueing, new Object[0]);
            OpenCloseCommand openCloseCommand = new OpenCloseCommand(Command_Open);
            openCloseCommand._FilePath = str;
            openCloseCommand._FileOffset = (long) this.m_iFileOffset;
            openCloseCommand._Header = str2;
            openCloseCommand._ForcedFileFormat = this.m_iSetting_ForcedFileFormat;
            openCloseCommand._AudioSubsystem = this.m_iSetting_AudioSubsystem;
            openCloseCommand._Audio360Channels = this.m_iSetting_Audio360ChannelIndex;
            openCloseCommand._Audio360LatencyMS = this.m_iSetting_Audio360LatencyMS;
            openCloseCommand._PreferSoftwareDecoder = this.m_bSetting_PreferSoftwareDecoder;
            openCloseCommand._ForceRtpTCP = this.m_bSetting_ForceRtpTCP;
            openCloseCommand._ForceEnableMediaCodecAsynchronousQueueing = this.m_bSetting_ForceEnableMediaCodecAsynchronousQueueing;
            this.m_OpenCloseCommandQueue.add(openCloseCommand);
        }
        return true;
    }

    public abstract boolean OpenVideoFromFileInternal(String str, long j, String str2, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3);

    public void Pause() {
        RemoveDuplicateCommand(VideoCommand_Stop);
        RemoveDuplicateCommand(VideoCommand_Play);
        RemoveDuplicateCommand(VideoCommand_Pause);
        AddVideoCommandInt(VideoCommand_Pause, 0);
        AVPLog.Debug("Adding VideoCommand_Pause to the command queue", new Object[0]);
    }

    public abstract void PauseDownloadOfMediaToCache(String str);

    public void Play() {
        RemoveDuplicateCommand(VideoCommand_Stop);
        RemoveDuplicateCommand(VideoCommand_Play);
        RemoveDuplicateCommand(VideoCommand_Pause);
        AddVideoCommandInt(VideoCommand_Play, 0);
        AVPLog.Debug("Adding VideoCommand_Play to the command queue", new Object[0]);
    }

    public void PlayerRenderUpdate() {
        UpdateForResolutionChange();
        UpdateOpenCloseCommandQueue();
        _GetSeekableTimeRanges();
        _GetBufferedTimeRanges();
        this.m_dCurrentAbsoluteTimestamp = GetCurrentAbsoluteTimestamp();
        this.m_dGetCurrentTimeS = GetCurrentTimeS();
        this.m_iGetAudioBufferedSampleCount = GetAudioBufferedSampleCount();
        this.m_currentTextCue = _GetCurrentTextCue();
        this.m_TimedMetadata = _GetTimedMetadata();
    }

    public void PlayerRendererSetup() {
    }

    public void RemoveDuplicateCommand(final int i) {
        this._mutex.lock();
        Queue<VideoCommand> queue = this.m_CommandQueue;
        if (queue != null) {
            queue.removeIf(new Predicate() { // from class: com.renderheads.AVPro.Video.a
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return Player_Base.a(i, (Player_Base.VideoCommand) obj);
                }
            });
        }
        this._mutex.unlock();
    }

    public abstract void RemoveMediaFromCache(String str);

    public boolean Render() {
        return true;
    }

    public boolean ResolutionHasChanged(int[] iArr) {
        int i = this.m_newResolution.get();
        boolean zCompareAndSet = this.m_resolutionChanged.compareAndSet(true, false);
        if (zCompareAndSet) {
            iArr[0] = 65535 & i;
            iArr[1] = i >>> 16;
        }
        return zCompareAndSet;
    }

    public abstract void ResumeDownloadOfMediaToCache(String str);

    public void Seek(double d) {
        RemoveDuplicateCommand(VideoCommand_Seek);
        RemoveDuplicateCommand(VideoCommand_SeekFast);
        RemoveDuplicateCommand(VideoCommand_SeekWithTolerances);
        AddVideoCommandLong(VideoCommand_Seek, (long) Math.floor(1000.0d * d));
        AVPLog.Debug("Adding VideoCommand_Seek to the command queue : timeSeconds = " + d, new Object[0]);
    }

    public void SeekFast(double d) {
        RemoveDuplicateCommand(VideoCommand_Seek);
        RemoveDuplicateCommand(VideoCommand_SeekFast);
        RemoveDuplicateCommand(VideoCommand_SeekWithTolerances);
        AddVideoCommandLong(VideoCommand_SeekFast, (long) Math.floor(1000.0d * d));
        AVPLog.Debug("Adding VideoCommand_SeekFast to the command queue : timeSeconds = " + d, new Object[0]);
    }

    public void SeekWithTolerances(double d, long j, long j2) {
        RemoveDuplicateCommand(VideoCommand_Seek);
        RemoveDuplicateCommand(VideoCommand_SeekFast);
        RemoveDuplicateCommand(VideoCommand_SeekWithTolerances);
        AddVideoCommandLongLongLong(VideoCommand_SeekWithTolerances, (long) Math.floor(1000.0d * d), j, j2);
        AVPLog.Debug("Adding VideoCommand_SeekWithTolerances to the command queue : timeSeconds + " + d, new Object[0]);
    }

    public void SetAudioPan(float f) {
        this.m_AudioPan = Math.max(Math.min(f, 1.0f), -1.0f);
        RemoveDuplicateCommand(VideoCommand_AudioVolumes);
        AddVideoCommandInt(VideoCommand_AudioVolumes, 0);
    }

    public void SetAudioTrack(int i) {
        RemoveDuplicateCommand(VideoCommand_SetAudioTrack);
        AddVideoCommandInt(VideoCommand_SetAudioTrack, i);
        AVPLog.Debug("Adding VideoCommand_SetAudioTrack to the command queue : trackIndex = " + i, new Object[0]);
    }

    public abstract void SetFocusEnabled(boolean z);

    public abstract void SetFocusProps(float f, float f2);

    public abstract void SetFocusRotation(float f, float f2, float f3, float f4);

    public abstract void SetHeadRotation(float f, float f2, float f3, float f4);

    public void SetKeyServerAuthToken(String str) {
        this.m_KeyServerAuthToken = str;
    }

    public abstract void SetLooping(boolean z);

    public void SetOverrideDecryptionKey(byte[] bArr) {
        this.m_OverrideDecryptionKey = bArr != null ? Base64.encodeToString(bArr, 0) : null;
    }

    public void SetPlaybackRate(float f) {
        RemoveDuplicateCommand(VideoCommand_PlaybackRate);
        AddVideoCommandFloat(VideoCommand_PlaybackRate, f);
        AVPLog.Debug("Adding VideoCommand_PlaybackRate to the command queue : rate = " + f, new Object[0]);
    }

    public void SetPlayerOptions(boolean z) {
        this.m_bShowPosterFrame = z;
    }

    public abstract void SetPlayerSurface(Surface surface);

    public abstract void SetPositionTrackingEnabled(boolean z);

    public abstract boolean SetPreferredVideoResolutionAndBitrate(int i, int i2, int i3);

    public void SetSetting_Audio360ChannelIndex(int i) {
        this.m_iSetting_Audio360ChannelIndex = i;
    }

    public void SetSetting_Audio360LatencyMS(int i) {
        this.m_iSetting_Audio360LatencyMS = i;
    }

    public void SetSetting_AudioSubsystem(int i) {
        this.m_iSetting_AudioSubsystem = i;
    }

    public void SetSetting_FileOffset(int i) {
        this.m_iFileOffset = i;
    }

    public void SetSetting_ForceEnableMediaCodecAsynchronousQueueing(boolean z) {
        this.m_bSetting_ForceEnableMediaCodecAsynchronousQueueing = z;
    }

    public void SetSetting_ForceRtpTCP(boolean z) {
        this.m_bSetting_ForceRtpTCP = z;
    }

    public void SetSetting_ForcedFileFormat(int i) {
        this.m_iSetting_ForcedFileFormat = i;
    }

    public void SetSetting_PreferSoftwareDecoder(boolean z) {
        this.m_bSetting_PreferSoftwareDecoder = z;
    }

    public void SetShowPosterFrame(boolean z) {
        this.m_bShowPosterFrame = z;
    }

    public void SetSurface(Surface surface) {
    }

    public void SetTextTrack(int i) {
        RemoveDuplicateCommand(VideoCommand_SetTextTrack);
        AddVideoCommandInt(VideoCommand_SetTextTrack, i);
        AVPLog.Debug("Adding VideoCommand_SetTextTrack to the command queue : trackIndex = " + i, new Object[0]);
    }

    public void SetUpdateScheduled(boolean z) {
        this.m_bUpdateScheduled.set(z);
    }

    public void SetVideoTrack(int i) {
        RemoveDuplicateCommand(VideoCommand_SetVideoTrack);
        AddVideoCommandInt(VideoCommand_SetVideoTrack, i);
        AVPLog.Debug("Adding VideoCommand_SetVideoTrack to the command queue : trackIndex = " + i, new Object[0]);
    }

    public void SetVideoVariant(int i) {
        RemoveDuplicateCommand(VideoCommand_SetVideoVariant);
        AddVideoCommandInt(VideoCommand_SetVideoVariant, i);
        AVPLog.Debug("Adding VideoCommand_SetVideoVariant to the command queue : variantIndex = " + i, new Object[0]);
    }

    public void SetVolume(float f) {
        this.m_AudioVolume = Math.max(Math.min(f, 1.0f), 0.0f);
        RemoveDuplicateCommand(VideoCommand_AudioVolumes);
        AddVideoCommandInt(VideoCommand_AudioVolumes, 0);
    }

    public boolean SignalResolutionChange(int i, int i2, int i3, String str) {
        String str2;
        AVPLog.Debug("SignalResolutionChange : NEW = width: {0}, height: {1}, codecs: {2} | OLD = width: {3}, height: {4}, codecs: {5}", Integer.toString(i), Integer.toString(i2), str, Integer.toString(this.m_Width), Integer.toString(this.m_Height), this.m_CodecString);
        int i4 = (this.m_Width & 65535) | ((this.m_Height & 65535) << 16);
        boolean z = i4 != (((65535 & i2) << 16) | (i & 65535));
        boolean z2 = (str == null || (str2 = this.m_CodecString) == null || str2.equalsIgnoreCase(str)) ? false : true;
        if (!z && !z2) {
            this.m_bVideo_AcceptCommands.set(true);
            AVPLog.Debug("SignalResolutionChange : m_bVideo_AcceptCommands.set( true ) because resolution/codec is not going to be changed", new Object[0]);
            return z;
        }
        this.m_bWantResolutionChange = true;
        this.m_iWantResolutionChangeInFrames = i4 == 0 ? 2 : 0;
        this.m_iNewWidth = i;
        this.m_iNewHeight = i2;
        this.m_iNewRotation = i3;
        this.m_NewCodecString = str;
        return z;
    }

    public boolean StartExtractFrame() {
        if (this.m_FrameArrivalThreadID == Thread.currentThread().getId()) {
            return false;
        }
        if (this.m_Extracting.get()) {
            return true;
        }
        this.m_Extracting.set(true);
        return true;
    }

    public void Stop() {
        RemoveDuplicateCommand(VideoCommand_Stop);
        RemoveDuplicateCommand(VideoCommand_Play);
        RemoveDuplicateCommand(VideoCommand_Pause);
        AddVideoCommandInt(VideoCommand_Stop, 0);
        AVPLog.Debug("Adding VideoCommand_Stop to the command queue", new Object[0]);
    }

    public void Update() {
        TrackInfoForReturn[] trackInfoForReturnArr;
        if (this.m_bVideoTracksDirty_Internal.getAndSet(false) && (trackInfoForReturnArr = this.m_aVideoTrackInfo) != null && trackInfoForReturnArr.length > 0) {
            for (int i = 0; i < this.m_aVideoTrackInfo.length; i++) {
                InternalUpdateVideoTrackInfoNew(i);
            }
            this.m_bVideoTracksDirty = true;
        }
        if (this.m_bAudioTracksDirty_Internal.getAndSet(false)) {
            TrackInfoForReturn[] trackInfoForReturnArr2 = this.m_aAudioTrackInfo;
            if (trackInfoForReturnArr2 != null && trackInfoForReturnArr2.length > 0) {
                for (int i2 = 0; i2 < this.m_aAudioTrackInfo.length; i2++) {
                    InternalUpdateAudioTrackInfoNew(i2);
                }
            }
            this.m_bAudioTracksDirty = true;
        }
        if (this.m_bTextTracksDirty_Internal.getAndSet(false)) {
            TrackInfoForReturn[] trackInfoForReturnArr3 = this.m_aTextTrackInfo;
            if (trackInfoForReturnArr3 != null && trackInfoForReturnArr3.length > 0) {
                for (int i3 = 0; i3 < this.m_aTextTrackInfo.length; i3++) {
                    InternalUpdateTextTrackInfoNew(i3);
                }
            }
            this.m_bTextTracksDirty = true;
        }
        PlayerRenderUpdate();
        UpdateCommandQueue();
    }

    public abstract long UpdateAPITextureTimestampNS();

    public abstract void UpdateAudioVolumes();

    public abstract void UpdateLooping();

    public void UpdateStatus() {
        boolean z;
        List<VideoTrackVariants> list;
        boolean zUpdateAndGetIsStalled_Simple = UpdateAndGetIsStalled_Simple();
        synchronized (this.m_OpenCloseCommandQueue) {
            int i = 0;
            while (true) {
                try {
                    if (i >= this.m_OpenCloseCommandQueue.size()) {
                        z = false;
                        break;
                    } else {
                        if (this.m_OpenCloseCommandQueue.get(i)._command == Command_Close) {
                            z = true;
                            break;
                        }
                        i++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        int i2 = (z || !CanPlay()) ? 0 : 1;
        if (!z && IsPlaying()) {
            i2 |= 2;
        }
        if (IsPaused()) {
            i2 |= 4;
        }
        if (IsFinished()) {
            i2 |= 8;
        }
        if (IsSeeking()) {
            i2 |= 16;
        }
        if (IsBuffering()) {
            i2 |= Status_Buffering;
        }
        if (zUpdateAndGetIsStalled_Simple) {
            i2 |= 64;
        }
        if (this.m_bFinishedSeeking) {
            i2 |= Status_FinishedSeeking;
            this.m_bFinishedSeeking = false;
        }
        if (this.m_iLastError != 0) {
            i2 |= Status_Failed;
        }
        if (!z && (GetVideoTracksDirty() || GetAudioTracksDirty() || GetTextTracksDirty())) {
            i2 |= 65536;
            AVPLog.Debug("Status_UpdatedAssetInfo BEING SET TRUE", new Object[0]);
            this.m_bVideoTracksDirty = false;
            this.m_bAudioTracksDirty = false;
            this.m_bTextTracksDirty = false;
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            double[] dArr = this.m_aGetSeekableTimeRangesResult;
            if (i3 >= dArr.length) {
                break;
            }
            double d = dArr[i3];
            double[] dArr2 = this.m_aCachedSeekableTimeRangesResult;
            if (d != dArr2[i3]) {
                z2 = true;
            }
            dArr2[i3] = d;
            i3++;
        }
        if (z2) {
            i2 |= Status_UpdatedSeekableTimeRanges;
        }
        int i4 = 0;
        boolean z3 = false;
        while (true) {
            double[] dArr3 = this.m_aGetBufferedTimeRangesResult;
            if (i4 >= dArr3.length) {
                break;
            }
            double d2 = dArr3[i4];
            double[] dArr4 = this.m_aCachedBufferedTimeRangesResult;
            if (d2 != dArr4[i4]) {
                z3 = true;
            }
            dArr4[i4] = d2;
            i4++;
        }
        if (z3) {
            i2 |= Status_UpdatedBufferedTimeRanges;
        }
        String str = this.m_currentTextCue;
        if (str.compareTo(this.m_CachedTextCue) != 0) {
            this.m_CachedTextCue = str;
            i2 |= Status_UpdatedText;
        }
        if (HasVideo()) {
            i2 |= Status_HasVideo;
        }
        if (HasAudio()) {
            i2 |= Status_HasAudio;
        }
        if (HasTimedText()) {
            i2 |= Status_HasText;
        }
        if (!z && HasMetaData()) {
            i2 |= Status_HasMetadata;
        }
        if (this.m_bUltraBuild && (list = this.m_lVideoTrackVariantsInfo) != null && !list.isEmpty()) {
            i2 |= Status_HasVariants;
        }
        double epochMilli = this.m_dCurrentAbsoluteTimestamp;
        if (epochMilli != 0.0d) {
            epochMilli -= Instant.parse("2001-01-01T00:00:00Z").toEpochMilli() * 0.001d;
        }
        double[] dArr5 = this.m_aCurrentStateValues;
        dArr5[0] = i2;
        dArr5[1] = this.m_dGetCurrentTimeS;
        dArr5[2] = epochMilli;
        dArr5[3] = this.m_iCurrentVideoTrackIndex;
        dArr5[4] = this.m_iCurrentAudioTrackIndex;
        dArr5[5] = this.m_iCurrentTextTrackIndex;
        dArr5[6] = 2.0d;
        dArr5[7] = 2.0d;
        dArr5[8] = this.m_iGetAudioBufferedSampleCount;
        dArr5[9] = this.m_iCurrentVideoVariantIndex;
    }

    public abstract void UpdateVideoMetadata();

    public void WaitForExtract() {
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i >= this.m_ExtractWaitTimeout || !this.m_Extracting.get()) {
                break;
            }
            try {
                Thread.sleep(10L);
                i = i2;
            } catch (InterruptedException unused) {
            }
        }
        this.m_Extracting.set(false);
    }

    public void WaitForNewFrame() {
        int i = this.m_FrameCount;
        int i2 = this.m_iNumberFramesAvailable.get();
        int i3 = 0;
        while (i + i2 >= this.m_FrameCount) {
            int i4 = i3 + 1;
            if (i3 >= this.m_ExtractWaitTimeout) {
                break;
            }
            Manager.RenderPlayer(this.m_iPlayerIndex);
            try {
                Thread.sleep(10L);
                i3 = i4;
            } catch (InterruptedException unused) {
            }
        }
        this.m_Extracting.set(false);
    }

    public abstract double[] _GetBufferedTimeRanges();

    public abstract String _GetCurrentTextCue();

    public abstract double[] _GetSeekableTimeRanges();

    public abstract TimedMetadata _GetTimedMetadata();

    public boolean _OpenVideoFromFile(String str, long j, String str2, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3) {
        AVPLog.Debug("_OpenVideoFromFile: " + str, new Object[0]);
        _CloseVideo();
        SetUpdateScheduled(false);
        this.m_VideoState = 1;
        AVPLog.Debug("_OpenVideoFromFile : m_VideoState = VideoState_Opening", new Object[0]);
        this.m_iCurrentVideoTrackIndex = -1;
        this.m_iCurrentAudioTrackIndex = -1;
        this.m_iCurrentTextTrackIndex = -1;
        this.m_iCurrentAudioTrack_NumChannels = 0;
        this.m_iDefaultAudioTrackIndex = -1;
        this.m_iDefaultVideoTrackIndex = -1;
        this.m_iDefaultTextTrackIndex = -1;
        this.m_bSourceHasVideo = false;
        this.m_bSourceHasAudio = false;
        this.m_iNumberAudioTracks = 0;
        this.m_iNumberVideoTracks = 0;
        this.m_bVideoTracksDirty = false;
        this.m_bVideoTracksDirty_Internal.set(false);
        this.m_bAudioTracksDirty = false;
        this.m_bAudioTracksDirty_Internal.set(false);
        this.m_iNumberTextTracks = 0;
        this.m_bTextTracksDirty = false;
        this.m_bTextTracksDirty_Internal.set(false);
        this.m_bSourceHasTimedText = false;
        this.m_bSourceHasSubtitles = false;
        this.m_fSourceVideoFrameRate = 0.0f;
        this.m_bWantResolutionChange = false;
        this.m_iWantResolutionChangeInFrames = 0;
        this.m_iNewWidth = this.m_Width;
        this.m_iNewHeight = this.m_Height;
        this.m_NewCodecString = "";
        this.m_DurationMs = 0L;
        this.m_FrameCount = 0;
        this.m_bIsStream = false;
        this.m_bIsLive = false;
        this.m_bIsBuffering = false;
        this.m_bIsSeeking = false;
        this.m_bFinishedSeeking = false;
        this.m_fBufferingProgressPercent = 0.0f;
        this.m_aCachedSeekableTimeRangesResult = new double[2];
        this.m_aGetSeekableTimeRangesResult = new double[2];
        this.m_aCachedBufferedTimeRangesResult = new double[2];
        this.m_aGetBufferedTimeRangesResult = new double[2];
        this.m_dCurrentAbsoluteTimestamp = 0.0d;
        this.m_dGetCurrentTimeS = 0.0d;
        this.m_iGetAudioBufferedSampleCount = 0;
        this.m_currentTextCue = "";
        this.m_bIsStalled = false;
        this.m_bWasBuffering_Stalled = false;
        boolean zOpenVideoFromFileInternal = OpenVideoFromFileInternal(str, j, str2, i, i2, i3, i4, z, z2, z3);
        if (!zOpenVideoFromFileInternal) {
            this.m_VideoState = -1;
            AVPLog.Debug("_OpenVideoFromFile : m_VideoState = VideoState_Unknown", new Object[0]);
        }
        AVPLog.Debug("_OpenVideoFromFile : OpenVideoFromFileInternal returned " + zOpenVideoFromFileInternal, new Object[0]);
        return zOpenVideoFromFileInternal;
    }

    public abstract boolean _SetAudioTrack(int i);

    public abstract boolean _SetTextTrack(int i);

    public abstract boolean _SetVideoTrack(int i);

    public abstract void _SetVideoVariant(int i);

    public abstract void _pause();

    public abstract void _play();

    public abstract void _seek(long j);

    public abstract void _seekFast(long j);

    public abstract void _seekWithTolerances(long j, long j2, long j3);

    public abstract void _setPlaybackRate(float f);

    public abstract void _stop();

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this) {
            this.m_FrameArrivalThreadID = Thread.currentThread().getId();
            this.m_iNumberFramesAvailable.incrementAndGet();
        }
    }
}
