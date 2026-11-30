package com.renderheads.AVPro.Video;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.net.Uri;
import android.os.Build;
import android.view.Surface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
public class Player_MediaPlayer extends Player_Base implements MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener, MediaPlayer.OnInfoListener, MediaPlayer.OnErrorListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnSeekCompleteListener {
    private long m_FirstTimeStamp;
    private MediaExtractor m_MediaExtractor;
    private MediaPlayer m_MediaPlayer;
    private MediaPlayer.TrackInfo[] m_aTrackInfo;
    private boolean m_bGotFirstTimeStamp;

    public Player_MediaPlayer(int i, boolean z) {
        super(i, z);
        this.m_FirstTimeStamp = 0L;
        this.m_bGotFirstTimeStamp = false;
        this.m_aTrackInfo = null;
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

    private MediaPlayer.TrackInfo GetTrackInfo(int i, int i2) {
        MediaPlayer.TrackInfo[] trackInfoArr = this.m_aTrackInfo;
        if (trackInfoArr == null) {
            return null;
        }
        int i3 = 0;
        for (MediaPlayer.TrackInfo trackInfo : trackInfoArr) {
            if (trackInfo != null && trackInfo.getTrackType() == i) {
                if (i3 == i2) {
                    return trackInfo;
                }
                i3++;
            }
        }
        return null;
    }

    private void ResetPlaybackFrameRate() {
        this.m_DisplayRate_FrameRate = 0.0f;
        this.m_DisplayRate_NumberFrames = 0L;
        this.m_DisplayRate_LastSystemTimeMS = System.nanoTime();
    }

    private void UpdateGetDuration() {
        MediaPlayer mediaPlayer = this.m_MediaPlayer;
        if (mediaPlayer != null) {
            this.m_DurationMs = mediaPlayer.getDuration();
        }
        AVPLog.Debug("Video duration is: " + this.m_DurationMs + "ms", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMediaPlayerDataSourceFromZip(String str, String str2, long j) throws Throwable {
        Throwable th;
        if (this.m_MediaPlayer == null) {
            return;
        }
        FileInputStream fileInputStream = null;
        try {
            ne.a aVar = new ne.a(str);
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                FileDescriptor fd = fileInputStream2.getFD();
                ne.a.a aVarZipFindFile = zipFindFile(aVar, str2);
                this.m_MediaPlayer.setDataSource(fd, aVarZipFindFile.j + j, aVarZipFindFile.i - j);
                MediaExtractor mediaExtractor = this.m_MediaExtractor;
                if (mediaExtractor != null) {
                    try {
                        mediaExtractor.setDataSource(fd, aVarZipFindFile.j + j, aVarZipFindFile.i - j);
                    } catch (IOException unused) {
                        this.m_MediaExtractor.release();
                        this.m_MediaExtractor = null;
                    }
                }
                fileInputStream2.close();
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
                if (fileInputStream == null) {
                    throw th;
                }
                fileInputStream.close();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static ne.a.a zipFindFile(ne.a aVar, String str) {
        for (ne.a.a aVar2 : aVar.b()) {
            if (aVar2.b.equals(str)) {
                return aVar2;
            }
        }
        throw new RuntimeException(String.format("File \"%s\"not found in zip", str));
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void AddMediaToCache(String str, String str2, double d, int i, int i2) {
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean CanPlay() {
        int i = this.m_VideoState;
        return i == 6 || i == 7 || i == 5 || i == 8;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void CancelDownloadOfMediaToCache(String str) {
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void CloseVideoOnPlayer() {
        AVPLog.Debug("CloseVideoOnPlayer() CALLED | m_VideoState = " + this.m_VideoState, new Object[0]);
        if (this.m_VideoState >= 3) {
            _pause();
            _stop();
        }
        MediaExtractor mediaExtractor = this.m_MediaExtractor;
        if (mediaExtractor != null) {
            mediaExtractor.release();
            this.m_MediaExtractor = null;
        }
        this.m_aTrackInfo = null;
        this.m_FirstTimeStamp = 0L;
        this.m_bGotFirstTimeStamp = false;
        if (this.m_MediaPlayer == null) {
            this.m_iCurrentOpenCloseCommand.set(-1);
            return;
        }
        this.m_VideoState = -1;
        AVPLog.Debug("CloseVideoOnPlayer : m_VideoState = VideoState_Unknown", new Object[0]);
        this.m_MediaPlayer.setSurface(null);
        Manager.DestroySurface(this.m_iPlayerIndex);
        new Thread(new Runnable() { // from class: com.renderheads.AVPro.Video.Player_MediaPlayer.1
            @Override // java.lang.Runnable
            public final void run() {
                if (Player_MediaPlayer.this.m_MediaPlayer != null) {
                    Player_MediaPlayer.this.m_MediaPlayer.reset();
                }
                Player_MediaPlayer.this.m_iCurrentOpenCloseCommand.set(-1);
            }
        }).start();
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void DeinitializeVideoPlayer() {
        MediaPlayer mediaPlayer = this.m_MediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setOnPreparedListener(null);
            this.m_MediaPlayer.setOnVideoSizeChangedListener(null);
            this.m_MediaPlayer.setOnErrorListener(null);
            this.m_MediaPlayer.setOnCompletionListener(null);
            this.m_MediaPlayer.setOnSeekCompleteListener(null);
            this.m_MediaPlayer.setOnBufferingUpdateListener(null);
            this.m_MediaPlayer.setOnInfoListener(null);
            this.m_MediaPlayer.setSurface(null);
            this.m_MediaPlayer.stop();
            this.m_MediaPlayer.reset();
            this.m_MediaPlayer.release();
            this.m_MediaPlayer = null;
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public int GetAudioBufferedSampleCount() {
        return 0;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public float GetBufferingProgressPercent() {
        return this.m_fBufferingProgressPercent;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public double[] GetCachedMediaStatus(String str) {
        double[] dArr = this.m_aCachedStatusReturn;
        dArr[1] = 0.0d;
        dArr[0] = 0.0d;
        return dArr;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public double GetCurrentAbsoluteTimestamp() {
        return 0.0d;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public double GetCurrentTimeS() {
        int i;
        MediaPlayer mediaPlayer = this.m_MediaPlayer;
        if (mediaPlayer == null || (i = this.m_VideoState) < 3 || i > 8) {
            return 0.0d;
        }
        long currentPosition = mediaPlayer.getCurrentPosition();
        long j = this.m_DurationMs;
        if (currentPosition > j && j > 0) {
            currentPosition = j;
        }
        return currentPosition * 0.001d;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public float[] GrabAudio(int i, int i2) {
        return null;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean InitialisePlayer(boolean z, int i, int i2, int i3, int i4, boolean z2, int i5, int i6, int i7, int i8, double d, float f, float f2, boolean z3, boolean z4) {
        this.m_MediaPlayer = new MediaPlayer();
        this.m_aTrackInfo = null;
        this.m_iAudioSubsystem = i;
        return true;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void InternalUpdateAudioTrackInfoNew(int i) {
        char c;
        char c2;
        char c3;
        MediaFormat mediaFormat;
        AVPLog.Debug("InternalUpdateAudioTrackInfoNew: uid = " + i + " | m_aAudioTrackInfo.length = " + this.m_aAudioTrackInfo.length, new Object[0]);
        if (i >= 0) {
            Player_Base.TrackInfoForReturn[] trackInfoForReturnArr = this.m_aAudioTrackInfo;
            if (i >= trackInfoForReturnArr.length) {
                return;
            }
            byte[] bytes = null;
            trackInfoForReturnArr[i].m_aPart1[0] = null;
            char c4 = 1;
            trackInfoForReturnArr[i].m_aPart1[1] = null;
            double[] dArr = trackInfoForReturnArr[i].m_aPart2;
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
            char c5 = 2;
            dArr[2] = 0.0d;
            char c6 = 3;
            dArr[3] = 0.0d;
            MediaPlayer.TrackInfo trackInfoGetTrackInfo = GetTrackInfo(2, i);
            MediaFormat format = trackInfoGetTrackInfo != null ? trackInfoGetTrackInfo.getFormat() : null;
            if (format == null) {
                MediaExtractor mediaExtractor = this.m_MediaExtractor;
                if (mediaExtractor != null) {
                    int trackCount = mediaExtractor.getTrackCount();
                    int i2 = 0;
                    int i3 = 0;
                    while (true) {
                        c3 = c5;
                        if (i2 >= trackCount) {
                            c2 = c4;
                            c = c6;
                            mediaFormat = null;
                            break;
                        }
                        MediaFormat trackFormat = this.m_MediaExtractor.getTrackFormat(i2);
                        if (trackFormat != null) {
                            String string = trackFormat.getString("mime");
                            c2 = c4;
                            StringBuilder sb = new StringBuilder("InternalUpdateAudioTrackInfoNew: uid = ");
                            sb.append(i);
                            c = c6;
                            sb.append(" | mimeType = ");
                            sb.append(string);
                            AVPLog.Debug(sb.toString(), new Object[0]);
                            if (string != null && string.startsWith("audio/")) {
                                if (i3 == i) {
                                    mediaFormat = trackFormat;
                                    break;
                                }
                                i3++;
                            }
                        } else {
                            c2 = c4;
                            c = c6;
                        }
                        i2++;
                        c5 = c3;
                        c4 = c2;
                        c6 = c;
                    }
                    if (mediaFormat != null) {
                        this.m_aAudioTrackInfo[i].m_aPart2[0] = 1.0d;
                        if (mediaFormat.containsKey("bitrate")) {
                            this.m_aAudioTrackInfo[i].m_aPart2[c2] = mediaFormat.getInteger("bitrate");
                        }
                        if (mediaFormat.containsKey("sample-rate")) {
                            this.m_aAudioTrackInfo[i].m_aPart2[c3] = mediaFormat.getInteger("sample-rate");
                        }
                        if (mediaFormat.containsKey("channel-count")) {
                            this.m_aAudioTrackInfo[i].m_aPart2[c] = mediaFormat.getInteger("channel-count");
                        }
                    }
                }
                AVPLog.Debug("InternalUpdateAudioTrackInfoNew: uid = " + i + " | estimatedDataRate = " + this.m_aAudioTrackInfo[i].m_aPart2[c2] + " | sampleRate = " + this.m_aAudioTrackInfo[i].m_aPart2[c3] + " | channelCount = " + this.m_aAudioTrackInfo[i].m_aPart2[c], new Object[0]);
            }
            try {
                byte[][] bArr = this.m_aAudioTrackInfo[i].m_aPart1;
                if (trackInfoGetTrackInfo.getLanguage() != null) {
                    bytes = trackInfoGetTrackInfo.getLanguage().getBytes("UTF-16LE");
                }
                bArr[1] = bytes;
            } catch (UnsupportedEncodingException e) {
                AVPLog.Debug("[AVProVideo] : InternalUpdateAudioTrackInfoNew : getBytes has thrown an exception : {0}", e.toString());
            }
            this.m_aAudioTrackInfo[i].m_aPart2[0] = 1.0d;
            if (format.containsKey("bitrate")) {
                this.m_aAudioTrackInfo[i].m_aPart2[1] = format.getInteger("bitrate");
            }
            if (format.containsKey("sample-rate")) {
                this.m_aAudioTrackInfo[i].m_aPart2[2] = format.getInteger("sample-rate");
            }
            if (format.containsKey("channel-count")) {
                this.m_aAudioTrackInfo[i].m_aPart2[3] = format.getInteger("channel-count");
            }
            c3 = 2;
            c2 = 1;
            c = 3;
            AVPLog.Debug("InternalUpdateAudioTrackInfoNew: uid = " + i + " | estimatedDataRate = " + this.m_aAudioTrackInfo[i].m_aPart2[c2] + " | sampleRate = " + this.m_aAudioTrackInfo[i].m_aPart2[c3] + " | channelCount = " + this.m_aAudioTrackInfo[i].m_aPart2[c], new Object[0]);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void InternalUpdateTextTrackInfoNew(int i) {
        if (i >= 0) {
            Player_Base.TrackInfoForReturn[] trackInfoForReturnArr = this.m_aTextTrackInfo;
            if (i >= trackInfoForReturnArr.length) {
                return;
            }
            byte[] bytes = null;
            MediaFormat mediaFormat = null;
            trackInfoForReturnArr[i].m_aPart1[0] = null;
            trackInfoForReturnArr[i].m_aPart1[1] = null;
            double[] dArr = trackInfoForReturnArr[i].m_aPart2;
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
            MediaPlayer.TrackInfo trackInfoGetTrackInfo = GetTrackInfo(3, i);
            MediaFormat format = trackInfoGetTrackInfo != null ? trackInfoGetTrackInfo.getFormat() : null;
            if (format != null) {
                try {
                    byte[][] bArr = this.m_aTextTrackInfo[i].m_aPart1;
                    if (trackInfoGetTrackInfo.getLanguage() != null) {
                        bytes = trackInfoGetTrackInfo.getLanguage().getBytes("UTF-16LE");
                    }
                    bArr[1] = bytes;
                } catch (UnsupportedEncodingException e) {
                    AVPLog.Debug("InternalUpdateTextTrackInfoNew : getBytes has thrown an exception : {0}", e.toString());
                }
                this.m_aTextTrackInfo[i].m_aPart2[0] = 1.0d;
                if (format.containsKey("bitrate")) {
                    this.m_aTextTrackInfo[i].m_aPart2[1] = format.getInteger("bitrate");
                }
            } else {
                MediaExtractor mediaExtractor = this.m_MediaExtractor;
                if (mediaExtractor != null) {
                    int trackCount = mediaExtractor.getTrackCount();
                    int i2 = 0;
                    for (int i3 = 0; i3 < trackCount; i3++) {
                        MediaFormat trackFormat = this.m_MediaExtractor.getTrackFormat(i3);
                        if (trackFormat != null) {
                            String string = trackFormat.getString("mime");
                            AVPLog.Debug("InternalUpdateTextTrackInfoNew: uid = " + i + " | mimeType = " + string, new Object[0]);
                            if (string != null && string.startsWith("text/")) {
                                if (i2 == i) {
                                    mediaFormat = trackFormat;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    if (mediaFormat != null) {
                        this.m_aTextTrackInfo[i].m_aPart2[0] = 1.0d;
                        if (mediaFormat.containsKey("bitrate")) {
                            this.m_aTextTrackInfo[i].m_aPart2[1] = mediaFormat.getInteger("bitrate");
                        }
                    }
                }
            }
            AVPLog.Debug("InternalUpdateTextTrackInfoNew: uid = " + i + " | estimatedDataRate = " + this.m_aTextTrackInfo[i].m_aPart2[1], new Object[0]);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void InternalUpdateVideoTrackInfoNew(int i) {
        char c;
        char c2;
        char c3;
        double d;
        MediaFormat trackFormat;
        byte[] bytes;
        if (i >= 0) {
            Player_Base.TrackInfoForReturn[] trackInfoForReturnArr = this.m_aVideoTrackInfo;
            if (i >= trackInfoForReturnArr.length) {
                return;
            }
            trackInfoForReturnArr[i].m_aPart1[0] = null;
            trackInfoForReturnArr[i].m_aPart1[1] = null;
            double[] dArr = trackInfoForReturnArr[i].m_aPart2;
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
            dArr[2] = GetWidth();
            char c4 = 3;
            this.m_aVideoTrackInfo[i].m_aPart2[3] = GetHeight();
            double[] dArr2 = this.m_aVideoTrackInfo[i].m_aPart2;
            dArr2[4] = 0.0d;
            char c5 = 5;
            dArr2[5] = 0.0d;
            MediaPlayer.TrackInfo trackInfoGetTrackInfo = GetTrackInfo(1, i);
            MediaFormat format = trackInfoGetTrackInfo != null ? trackInfoGetTrackInfo.getFormat() : null;
            double d2 = 1.0d;
            if (format == null) {
                c = 4;
                MediaExtractor mediaExtractor = this.m_MediaExtractor;
                if (mediaExtractor != null) {
                    int trackCount = mediaExtractor.getTrackCount();
                    int i2 = 0;
                    int i3 = 0;
                    while (true) {
                        if (i2 >= trackCount) {
                            c2 = c5;
                            c3 = c4;
                            d = d2;
                            trackFormat = null;
                            break;
                        }
                        trackFormat = this.m_MediaExtractor.getTrackFormat(i2);
                        c2 = c5;
                        if (trackFormat != null) {
                            String string = trackFormat.getString("mime");
                            c3 = c4;
                            StringBuilder sb = new StringBuilder("InternalUpdateVideoTrackInfoNew: uid = ");
                            sb.append(i);
                            d = d2;
                            sb.append(" | mimeType = ");
                            sb.append(string);
                            AVPLog.Debug(sb.toString(), new Object[0]);
                            if (string != null && string.startsWith("video/")) {
                                if (i3 == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                        } else {
                            c3 = c4;
                            d = d2;
                        }
                        i2++;
                        c5 = c2;
                        c4 = c3;
                        d2 = d;
                    }
                    if (trackFormat != null) {
                        double[] dArr3 = this.m_aVideoTrackInfo[i].m_aPart2;
                        dArr3[0] = d;
                        dArr3[2] = trackFormat.getInteger("width");
                        this.m_aVideoTrackInfo[i].m_aPart2[c3] = trackFormat.getInteger("height");
                        if (trackFormat.containsKey("frame-rate")) {
                            try {
                                try {
                                    this.m_aVideoTrackInfo[i].m_aPart2[4] = trackFormat.getFloat("frame-rate");
                                } catch (Exception unused) {
                                }
                            } catch (Exception unused2) {
                                this.m_aVideoTrackInfo[i].m_aPart2[4] = trackFormat.getInteger("frame-rate");
                            }
                        }
                        if (trackFormat.containsKey("rotation-degrees")) {
                            this.m_aVideoTrackInfo[i].m_aPart2[c2] = trackFormat.getInteger("rotation-degrees");
                        }
                    }
                }
                AVPLog.Debug("InternalUpdateVideoTrackInfoNew: uid = " + i + " | width = " + this.m_aVideoTrackInfo[i].m_aPart2[2] + " | height = " + this.m_aVideoTrackInfo[i].m_aPart2[c3] + " | framerate = " + this.m_aVideoTrackInfo[i].m_aPart2[c] + " | rotation = " + this.m_aVideoTrackInfo[i].m_aPart2[c2], new Object[0]);
            }
            try {
                byte[][] bArr = this.m_aVideoTrackInfo[i].m_aPart1;
                if (trackInfoGetTrackInfo.getLanguage() == null) {
                    c = 4;
                    bytes = null;
                } else {
                    c = 4;
                    try {
                        bytes = trackInfoGetTrackInfo.getLanguage().getBytes("UTF-16LE");
                    } catch (UnsupportedEncodingException e) {
                        e = e;
                        AVPLog.Error("InternalUpdateVideoTrackInfoNew: Error getting video track name for track id = " + i + " | " + e.toString(), new Object[0]);
                    }
                }
                bArr[1] = bytes;
            } catch (UnsupportedEncodingException e2) {
                e = e2;
                c = 4;
            }
            double[] dArr4 = this.m_aVideoTrackInfo[i].m_aPart2;
            dArr4[0] = 1.0d;
            dArr4[2] = format.getInteger("width");
            this.m_aVideoTrackInfo[i].m_aPart2[3] = format.getInteger("height");
            if (format.containsKey("frame-rate")) {
                this.m_aVideoTrackInfo[i].m_aPart2[c] = format.getFloat("frame-rate");
            }
            if (format.containsKey("rotation-degrees")) {
                this.m_aVideoTrackInfo[i].m_aPart2[5] = format.getInteger("rotation-degrees");
            }
            c2 = 5;
            c3 = 3;
            AVPLog.Debug("InternalUpdateVideoTrackInfoNew: uid = " + i + " | width = " + this.m_aVideoTrackInfo[i].m_aPart2[2] + " | height = " + this.m_aVideoTrackInfo[i].m_aPart2[c3] + " | framerate = " + this.m_aVideoTrackInfo[i].m_aPart2[c] + " | rotation = " + this.m_aVideoTrackInfo[i].m_aPart2[c2], new Object[0]);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean IsFinished() {
        return this.m_VideoState == 8;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean IsMediaCachingSupported() {
        return false;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean IsPaused() {
        return this.m_VideoState == 7;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean IsPlaying() {
        return this.m_VideoState == 5;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean IsSeeking() {
        int i = this.m_VideoState;
        return i == 2 || i == 4;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean OpenVideoFromFileInternal(final String str, final long j, final String str2, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3) {
        AVPLog.Debug("OpenVideoFromFileInternal: filepath = " + str, new Object[0]);
        if (this.m_MediaPlayer != null) {
            new Thread(new Runnable() { // from class: com.renderheads.AVPro.Video.Player_MediaPlayer.2
                /* JADX WARN: Code duplicated, block: B:137:? A[Catch: IOException -> 0x0235, SYNTHETIC, TRY_LEAVE, TryCatch #3 {IOException -> 0x0235, blocks: (B:71:0x0226, B:76:0x0234, B:75:0x0231), top: B:110:0x0148 }] */
                /* JADX WARN: Code duplicated, block: B:75:0x0231 A[Catch: IOException -> 0x0235, TryCatch #3 {IOException -> 0x0235, blocks: (B:71:0x0226, B:76:0x0234, B:75:0x0231), top: B:110:0x0148 }] */
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    String str3;
                    FileInputStream fileInputStream;
                    AVPLog.Debug("OpenVideoFromFileInternal: top of opening thread", new Object[0]);
                    Player_MediaPlayer.this.m_aTrackInfo = null;
                    Player_MediaPlayer.this.m_FirstTimeStamp = 0L;
                    Player_MediaPlayer.this.m_bGotFirstTimeStamp = false;
                    try {
                        String lowerCase = str.toLowerCase();
                        if (lowerCase.startsWith("http://") || lowerCase.startsWith("https://") || lowerCase.startsWith("rtmp://") || lowerCase.startsWith("rtsp://")) {
                            String str4 = str2;
                            if (str4 == null || str4.isEmpty()) {
                                Player_MediaPlayer.this.m_MediaPlayer.setDataSource(str);
                                AVPLog.Debug("OpenVideoFromFileInternal: Playing remote file via URI", new Object[0]);
                                Player_MediaPlayer.this.m_MediaExtractor = new MediaExtractor();
                                try {
                                    Player_MediaPlayer.this.m_MediaExtractor.setDataSource(str);
                                } catch (IOException e) {
                                    AVPLog.Debug("OpenVideoFromFileInternal: mediaExtractorE = " + e, new Object[0]);
                                    Player_MediaPlayer.this.m_MediaExtractor.release();
                                    Player_MediaPlayer.this.m_MediaExtractor = null;
                                }
                                Player_MediaPlayer.this.m_bIsStream = true;
                            } else {
                                MediaPlayer mediaPlayer = Player_MediaPlayer.this.m_MediaPlayer;
                                Context context = Player_MediaPlayer.this.m_Context;
                                Uri uri = Uri.parse(str);
                                Player_MediaPlayer player_MediaPlayer = Player_MediaPlayer.this;
                                mediaPlayer.setDataSource(context, uri, player_MediaPlayer.GetStringAsMap(str2, player_MediaPlayer.m_KeyServerAuthToken));
                                AVPLog.Debug("OpenVideoFromFileInternal: Playing remote file via URI with header", new Object[0]);
                                Player_MediaPlayer.this.m_MediaExtractor = new MediaExtractor();
                                try {
                                    MediaExtractor mediaExtractor = Player_MediaPlayer.this.m_MediaExtractor;
                                    Context context2 = Player_MediaPlayer.this.m_Context;
                                    Uri uri2 = Uri.parse(str);
                                    Player_MediaPlayer player_MediaPlayer2 = Player_MediaPlayer.this;
                                    mediaExtractor.setDataSource(context2, uri2, player_MediaPlayer2.GetStringAsMap(str2, player_MediaPlayer2.m_KeyServerAuthToken));
                                } catch (IOException unused) {
                                    Player_MediaPlayer.this.m_MediaExtractor.release();
                                    Player_MediaPlayer.this.m_MediaExtractor = null;
                                }
                                Player_MediaPlayer.this.m_bIsStream = true;
                            }
                            Player_MediaPlayer.this.m_iCurrentOpenCloseCommand.set(-1);
                            AVPLog.Debug("OpenVideoFromFileInternal: bottom of opening thread", new Object[0]);
                        }
                        String strSubstring = str;
                        if (strSubstring.startsWith("file:/")) {
                            strSubstring = str.substring(6);
                        }
                        try {
                            int iLastIndexOf = strSubstring.lastIndexOf(".obb!/");
                            if (iLastIndexOf <= -1) {
                                throw new IOException("OpenVideoFromFileInternal: Not an obb file");
                            }
                            int i5 = iLastIndexOf + 6;
                            String strSubstring2 = strSubstring.substring(11, iLastIndexOf + 4);
                            String strSubstring3 = strSubstring.substring(i5);
                            AVPLog.Debug("setMediaPlayerDataSourceFromZip: zipPathName: " + strSubstring2, new Object[0]);
                            AVPLog.Debug("setMediaPlayerDataSourceFromZip: zipFileName: " + strSubstring3, new Object[0]);
                            Player_MediaPlayer.this.setMediaPlayerDataSourceFromZip(strSubstring2, strSubstring3, j);
                            AVPLog.Debug("OpenVideoFromFileInternal: laying via setMediaPlayerDataSourceFromZip method", new Object[0]);
                        } catch (IOException unused2) {
                            AVPLog.Debug("OpenVideoFromFileInternal: Failed to play via obb/zip method", new Object[0]);
                            try {
                                AssetFileDescriptor assetFileDescriptorOpenFd = Player_MediaPlayer.this.m_Context.getAssets().openFd(strSubstring.substring(strSubstring.lastIndexOf("/assets/") + 8));
                                if (assetFileDescriptorOpenFd != null) {
                                    try {
                                        Player_MediaPlayer.this.m_MediaPlayer.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset() + j, assetFileDescriptorOpenFd.getLength() - j);
                                        Player_MediaPlayer.this.m_MediaExtractor = new MediaExtractor();
                                        try {
                                            Player_MediaPlayer.this.m_MediaExtractor.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset() + j, assetFileDescriptorOpenFd.getLength() - j);
                                        } catch (IOException e2) {
                                            AVPLog.Debug("OpenVideoFromFileInternal: mediaExtractorE = " + e2, new Object[0]);
                                            Player_MediaPlayer.this.m_MediaExtractor.release();
                                            Player_MediaPlayer.this.m_MediaExtractor = null;
                                        }
                                    } catch (IOException unused3) {
                                        AVPLog.Debug("OpenVideoFromFileInternal: Failed to play via AssetManager method", new Object[0]);
                                        try {
                                            try {
                                                if (j == 0) {
                                                    try {
                                                        fileInputStream = new FileInputStream(strSubstring);
                                                        try {
                                                            FileDescriptor fd = fileInputStream.getFD();
                                                            Player_MediaPlayer.this.m_MediaPlayer.setDataSource(fd);
                                                            AVPLog.Debug("OpenVideoFromFileInternal: Playing with NO offset via file descriptor method", new Object[0]);
                                                            Player_MediaPlayer.this.m_MediaExtractor = new MediaExtractor();
                                                            try {
                                                                Player_MediaPlayer.this.m_MediaExtractor.setDataSource(fd);
                                                            } catch (IOException e3) {
                                                                AVPLog.Debug("OpenVideoFromFileInternal: mediaExtractorE = " + e3, new Object[0]);
                                                                Player_MediaPlayer.this.m_MediaExtractor.release();
                                                                Player_MediaPlayer.this.m_MediaExtractor = null;
                                                            }
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            if (fileInputStream != null) {
                                                                fileInputStream.close();
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        fileInputStream = null;
                                                    }
                                                } else {
                                                    try {
                                                        fileInputStream = new FileInputStream(strSubstring);
                                                        try {
                                                            try {
                                                                FileDescriptor fd2 = fileInputStream.getFD();
                                                                Player_MediaPlayer.this.m_MediaPlayer.setDataSource(fd2, j, fileInputStream.getChannel().size() - j);
                                                                AVPLog.Debug("OpenVideoFromFileInternal: Playing with offset via file descriptor method", new Object[0]);
                                                                Player_MediaPlayer.this.m_MediaExtractor = new MediaExtractor();
                                                                try {
                                                                    try {
                                                                        Player_MediaPlayer.this.m_MediaExtractor.setDataSource(fd2, j, fileInputStream.getChannel().size() - j);
                                                                    } catch (IOException e4) {
                                                                        e = e4;
                                                                        AVPLog.Debug("OpenVideoFromFileInternal: mediaExtractorE = " + e, new Object[0]);
                                                                        Player_MediaPlayer.this.m_MediaExtractor.release();
                                                                        Player_MediaPlayer.this.m_MediaExtractor = null;
                                                                        fileInputStream.close();
                                                                        Player_MediaPlayer.this.m_MediaPlayer.setOnPreparedListener(this);
                                                                        Player_MediaPlayer.this.m_MediaPlayer.setOnVideoSizeChangedListener(this);
                                                                        Player_MediaPlayer.this.m_MediaPlayer.setOnErrorListener(this);
                                                                        Player_MediaPlayer.this.m_MediaPlayer.setOnCompletionListener(this);
                                                                        Player_MediaPlayer.this.m_MediaPlayer.setOnSeekCompleteListener(this);
                                                                        Player_MediaPlayer.this.m_MediaPlayer.setOnBufferingUpdateListener(this);
                                                                        Player_MediaPlayer.this.m_MediaPlayer.setOnInfoListener(this);
                                                                        Player_MediaPlayer.this.m_MediaPlayer.setLooping(Player_MediaPlayer.this.m_bLooping);
                                                                        Player_MediaPlayer.this.m_VideoState = 2;
                                                                        AVPLog.Debug("OpenVideoFromFileInternal : m_VideoState = VideoState_Preparing", new Object[0]);
                                                                        Player_MediaPlayer.this.m_bIsBuffering = true;
                                                                        AVPLog.Debug("Setting m_bIsBuffering = true in OPEN", new Object[0]);
                                                                        Player_MediaPlayer.this.m_MediaPlayer.prepareAsync();
                                                                        Player_MediaPlayer.this.m_iCurrentOpenCloseCommand.set(-1);
                                                                        AVPLog.Debug("OpenVideoFromFileInternal: bottom of opening thread", new Object[0]);
                                                                    }
                                                                } catch (IOException e5) {
                                                                    e = e5;
                                                                }
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                if (fileInputStream != null) {
                                                                    throw th;
                                                                }
                                                                fileInputStream.close();
                                                                throw th;
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            if (fileInputStream != null) {
                                                                throw th;
                                                            }
                                                            fileInputStream.close();
                                                            throw th;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        fileInputStream = null;
                                                    }
                                                }
                                                fileInputStream.close();
                                            } catch (IOException unused4) {
                                                AVPLog.Debug("OpenVideoFromFileInternal: Failed to play via File method", new Object[0]);
                                                Uri uri3 = Uri.parse("file:/" + str3);
                                                Player_MediaPlayer.this.m_MediaPlayer.setDataSource(Player_MediaPlayer.this.m_Context, uri3);
                                                AVPLog.Debug("OpenVideoFromFileInternal: Playing via URI method", new Object[0]);
                                                Player_MediaPlayer.this.m_MediaExtractor = new MediaExtractor();
                                                try {
                                                    Player_MediaPlayer.this.m_MediaExtractor.setDataSource(Player_MediaPlayer.this.m_Context, uri3, (Map<String, String>) null);
                                                } catch (IOException e6) {
                                                    AVPLog.Debug("OpenVideoFromFileInternal: mediaExtractorE = " + e6, new Object[0]);
                                                    Player_MediaPlayer.this.m_MediaExtractor.release();
                                                    Player_MediaPlayer.this.m_MediaExtractor = null;
                                                }
                                            }
                                        } catch (IOException unused5) {
                                            str3 = strSubstring;
                                        }
                                    }
                                }
                            } catch (IOException unused6) {
                            }
                        }
                        Player_MediaPlayer.this.m_MediaPlayer.setOnPreparedListener(this);
                        Player_MediaPlayer.this.m_MediaPlayer.setOnVideoSizeChangedListener(this);
                        Player_MediaPlayer.this.m_MediaPlayer.setOnErrorListener(this);
                        Player_MediaPlayer.this.m_MediaPlayer.setOnCompletionListener(this);
                        Player_MediaPlayer.this.m_MediaPlayer.setOnSeekCompleteListener(this);
                        Player_MediaPlayer.this.m_MediaPlayer.setOnBufferingUpdateListener(this);
                        Player_MediaPlayer.this.m_MediaPlayer.setOnInfoListener(this);
                        Player_MediaPlayer.this.m_MediaPlayer.setLooping(Player_MediaPlayer.this.m_bLooping);
                        Player_MediaPlayer.this.m_VideoState = 2;
                        AVPLog.Debug("OpenVideoFromFileInternal : m_VideoState = VideoState_Preparing", new Object[0]);
                        Player_MediaPlayer.this.m_bIsBuffering = true;
                        AVPLog.Debug("Setting m_bIsBuffering = true in OPEN", new Object[0]);
                        Player_MediaPlayer.this.m_MediaPlayer.prepareAsync();
                    } catch (IOException e7) {
                        AVPLog.Debug("OpenVideoFromFileInternal: Failed to open video file: " + e7, new Object[0]);
                        Player_MediaPlayer.this.m_iLastError = 100;
                    }
                    Player_MediaPlayer.this.m_iCurrentOpenCloseCommand.set(-1);
                    AVPLog.Debug("OpenVideoFromFileInternal: bottom of opening thread", new Object[0]);
                }
            }).start();
            return true;
        }
        this.m_iCurrentOpenCloseCommand.set(-1);
        return true;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void PauseDownloadOfMediaToCache(String str) {
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void PlayerRenderUpdate() {
        super.PlayerRenderUpdate();
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void PlayerRendererSetup() {
        super.PlayerRendererSetup();
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void RemoveMediaFromCache(String str) {
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void ResumeDownloadOfMediaToCache(String str) {
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetFocusEnabled(boolean z) {
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetFocusProps(float f, float f2) {
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetFocusRotation(float f, float f2, float f3, float f4) {
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetHeadRotation(float f, float f2, float f3, float f4) {
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetLooping(boolean z) {
        this.m_bLooping = z;
        if (this.m_MediaPlayer != null && this.m_VideoState >= 3) {
            UpdateLooping();
        } else {
            RemoveDuplicateCommand(Player_Base.VideoCommand_SetLooping);
            AddVideoCommandInt(Player_Base.VideoCommand_SetLooping, 0);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetPlayerSurface(Surface surface) {
        MediaPlayer mediaPlayer = this.m_MediaPlayer;
        if (mediaPlayer == null) {
            AVPLog.Debug("Failed to set player surface, no player", new Object[0]);
            return;
        }
        mediaPlayer.setSurface(surface);
        this.m_bVideo_RenderSurfaceCreated.set(true);
        AVPLog.Debug("SetPlayerSurface : m_bVideo_RenderSurfaceCreated.set(true);", new Object[0]);
        if (this.m_VideoState == 3) {
            AVPLog.Debug("SetPlayerSurface : m_VideoState = VideoState_Stopped WAS m_VideoState = " + this.m_VideoState, new Object[0]);
            this.m_VideoState = 6;
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetPositionTrackingEnabled(boolean z) {
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean SetPreferredVideoResolutionAndBitrate(int i, int i2, int i3) {
        return false;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public long UpdateAPITextureTimestampNS() {
        MediaPlayer mediaPlayer = this.m_MediaPlayer;
        if (mediaPlayer != null) {
            return mediaPlayer.getTimestamp().getAnchorMediaTimeUs() * 1000;
        }
        return 0L;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void UpdateAudioVolumes() {
        float f;
        float f2 = 0.0f;
        if (this.m_AudioMuted) {
            f = 0.0f;
        } else {
            float fMax = Math.max(Math.min(Math.abs(this.m_AudioPan - 1.0f), 1.0f), 0.0f);
            float fMax2 = Math.max(Math.min(this.m_AudioPan + 1.0f, 1.0f), 0.0f);
            float f3 = this.m_AudioVolume;
            float f4 = fMax * f3;
            float f5 = fMax2 * f3;
            if (f4 > 1.0f) {
                f4 = 1.0f;
            }
            f = f5 <= 1.0f ? f5 : 1.0f;
            f2 = f4;
        }
        MediaPlayer mediaPlayer = this.m_MediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(f2, f);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void UpdateLooping() {
        MediaPlayer mediaPlayer = this.m_MediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(this.m_bLooping);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void UpdateVideoMetadata() {
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public double[] _GetBufferedTimeRanges() {
        double[] dArr = this.m_aGetBufferedTimeRangesResult;
        dArr[0] = 0.0d;
        dArr[1] = 0.0d;
        return dArr;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public String _GetCurrentTextCue() {
        return "";
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public double[] _GetSeekableTimeRanges() {
        double[] dArr = this.m_aGetSeekableTimeRangesResult;
        dArr[0] = 0.0d;
        dArr[1] = 0.0d;
        return dArr;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public TimedMetadata _GetTimedMetadata() {
        return null;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean _SetAudioTrack(int i) {
        MediaPlayer.TrackInfo[] trackInfoArr;
        if (this.m_MediaPlayer != null && (trackInfoArr = this.m_aTrackInfo) != null && i != this.m_iCurrentAudioTrackIndex) {
            for (MediaPlayer.TrackInfo trackInfo : trackInfoArr) {
                if (trackInfo != null) {
                    trackInfo.getTrackType();
                }
            }
            if (this.m_iCurrentAudioTrackIndex > -1 && i < 0) {
                int i2 = 0;
                int i3 = 0;
                for (MediaPlayer.TrackInfo trackInfo2 : this.m_aTrackInfo) {
                    if (trackInfo2 != null && trackInfo2.getTrackType() == 2) {
                        if (i2 == this.m_iCurrentAudioTrackIndex) {
                            this.m_MediaPlayer.deselectTrack(i3);
                            this.m_iCurrentAudioTrackIndex = -1;
                            this.m_iCurrentAudioTrack_NumChannels = 0;
                            AVPLog.Debug("Deselecting Audio track", new Object[0]);
                            break;
                        }
                        i2++;
                    }
                    i3++;
                }
            }
            if (i > -1 && i < this.m_iNumberAudioTracks) {
                int i4 = 0;
                int i5 = 0;
                for (MediaPlayer.TrackInfo trackInfo3 : this.m_aTrackInfo) {
                    if (trackInfo3 != null && trackInfo3.getTrackType() == 2) {
                        if (i4 == i) {
                            this.m_MediaPlayer.selectTrack(i5);
                            this.m_iCurrentAudioTrackIndex = i;
                            MediaFormat format = trackInfo3.getFormat();
                            if (format != null && format.containsKey("channel-count")) {
                                this.m_iCurrentAudioTrack_NumChannels = format.getInteger("channel-count");
                            }
                            AVPLog.Debug("Selecting Audio track: " + this.m_iCurrentAudioTrackIndex + " | num channels = " + this.m_iCurrentAudioTrack_NumChannels, new Object[0]);
                            return true;
                        }
                        i4++;
                    }
                    i5++;
                }
            }
        }
        return false;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean _SetTextTrack(int i) {
        MediaPlayer.TrackInfo[] trackInfoArr;
        int i2;
        if (this.m_MediaPlayer != null && (trackInfoArr = this.m_aTrackInfo) != null && i != (i2 = this.m_iCurrentTextTrackIndex)) {
            if (i2 > -1 && i < 0) {
                int i3 = 0;
                int i4 = 0;
                for (MediaPlayer.TrackInfo trackInfo : trackInfoArr) {
                    if (trackInfo != null && trackInfo.getTrackType() == 4) {
                        if (i3 == this.m_iCurrentTextTrackIndex) {
                            this.m_MediaPlayer.deselectTrack(i4);
                            this.m_iCurrentTextTrackIndex = -1;
                            break;
                        }
                        i3++;
                    }
                    i4++;
                }
            }
            if (i > -1 && i < this.m_iNumberTextTracks) {
                int i5 = 0;
                int i6 = 0;
                for (MediaPlayer.TrackInfo trackInfo2 : this.m_aTrackInfo) {
                    if (trackInfo2 != null && trackInfo2.getTrackType() == 4) {
                        if (i5 == i) {
                            this.m_MediaPlayer.selectTrack(i6);
                            this.m_iCurrentTextTrackIndex = i;
                            return true;
                        }
                        i5++;
                    }
                    i6++;
                }
            }
        }
        return false;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean _SetVideoTrack(int i) {
        MediaPlayer.TrackInfo[] trackInfoArr;
        if (this.m_MediaPlayer != null && (trackInfoArr = this.m_aTrackInfo) != null && i != this.m_iCurrentVideoTrackIndex && i > -1 && i < this.m_iNumberVideoTracks) {
            int i2 = 0;
            int i3 = 0;
            for (MediaPlayer.TrackInfo trackInfo : trackInfoArr) {
                if (trackInfo != null && trackInfo.getTrackType() == 1) {
                    if (i2 == i) {
                        this.m_MediaPlayer.selectTrack(i3);
                        this.m_iCurrentVideoTrackIndex = i;
                        return true;
                    }
                    i2++;
                }
                i3++;
            }
        }
        return false;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _SetVideoVariant(int i) {
        AVPLog.Info("_SetVideoVariant is not supported when using the MediaPlayer API", new Object[0]);
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _pause() {
        AVPLog.Debug("_pause called | m_VideoState = " + this.m_VideoState, new Object[0]);
        int i = this.m_VideoState;
        if (i <= 4 || i == 6 || i == 8) {
            return;
        }
        MediaPlayer mediaPlayer = this.m_MediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
        ResetPlaybackFrameRate();
        this.m_VideoState = 7;
        AVPLog.Debug("_pause : m_VideoState = VideoState_Paused", new Object[0]);
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _play() {
        AVPLog.Debug("_play called", new Object[0]);
        MediaPlayer mediaPlayer = this.m_MediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
        ResetPlaybackFrameRate();
        this.m_VideoState = 5;
        AVPLog.Debug("_play : m_VideoState = VideoState_Playing", new Object[0]);
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _seek(long j) {
        if (this.m_MediaPlayer != null) {
            this.m_bIsSeeking = true;
            this.m_bFinishedSeeking = false;
            this.m_bVideo_AcceptCommands.set(false);
            this.m_MediaPlayer.seekTo(j, 3);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _seekFast(long j) {
        if (this.m_MediaPlayer != null) {
            this.m_bIsSeeking = true;
            this.m_bFinishedSeeking = false;
            this.m_bVideo_AcceptCommands.set(false);
            this.m_MediaPlayer.seekTo(j, 0);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _seekWithTolerances(long j, long j2, long j3) {
        if (j2 == Long.MAX_VALUE && j3 == Long.MAX_VALUE) {
            AVPLog.Debug("Seeking (FAST) to " + j + "ms | toleranceBeforeUs = " + j2 + "ms | toleranceAfterUs = " + j3 + "ms", new Object[0]);
            _seekFast(j);
            return;
        }
        AVPLog.Debug("Seeking (ACCURATE) to " + j + "ms | toleranceBeforeUs = " + j2 + "ms | toleranceAfterUs = " + j3 + "ms", new Object[0]);
        _seek(j);
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _setPlaybackRate(float f) {
        MediaPlayer mediaPlayer = this.m_MediaPlayer;
        if (mediaPlayer == null || this.m_VideoState < 3) {
            return;
        }
        if (f < 0.01f) {
            PlaybackParams playbackParams = mediaPlayer.getPlaybackParams();
            if (playbackParams != null) {
                AVPLog.Debug("_setPlaybackRate : MAYBE PAUSE | m_bPlaybackRateSetPaused = " + this.m_bPlaybackRateSetPaused + " | IsPlaying() = " + IsPlaying() + " | currParams.getSpeed = " + playbackParams.getSpeed() + " | m_fPlaybackRate = " + this.m_fPlaybackRate, new Object[0]);
            }
            this.m_bPlaybackRateSetPaused = IsPaused();
            AVPLog.Debug("_setPlaybackRate : IsPaused() = " + IsPaused(), new Object[0]);
            if (!this.m_bPlaybackRateSetPaused) {
                _pause();
            }
            this.m_fPlaybackRate = 0.0f;
        } else {
            try {
                PlaybackParams playbackParams2 = mediaPlayer.getPlaybackParams();
                if (playbackParams2 != null) {
                    AVPLog.Debug("_setPlaybackRate : MAYBE PLAY | m_bPlaybackRateSetPaused = " + this.m_bPlaybackRateSetPaused + " | IsPlaying() = " + IsPlaying() + " | currParams.getSpeed = " + playbackParams2.getSpeed() + " | m_fPlaybackRate = " + this.m_fPlaybackRate, new Object[0]);
                    if (this.m_bPlaybackRateSetPaused || (!IsPlaying() && (playbackParams2.getSpeed() <= 0.0f || this.m_fPlaybackRate <= 0.0f))) {
                        _play();
                        this.m_bPlaybackRateSetPaused = false;
                    }
                    PlaybackParams playbackParams3 = new PlaybackParams();
                    playbackParams3.setSpeed(f);
                    this.m_MediaPlayer.setPlaybackParams(playbackParams3);
                }
                this.m_fPlaybackRate = f;
            } catch (Exception e) {
                AVPLog.Debug("_setPlaybackRate: exception = " + e.toString(), new Object[0]);
            }
        }
        AVPLog.Debug("_setPlaybackRate: m_fPlaybackRate = " + this.m_fPlaybackRate, new Object[0]);
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _stop() {
        AVPLog.Debug("_stop called", new Object[0]);
        int i = this.m_VideoState;
        if (i <= 4 || i >= 6) {
            return;
        }
        MediaPlayer mediaPlayer = this.m_MediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
        ResetPlaybackFrameRate();
        this.m_VideoState = 6;
        AVPLog.Debug("_stop : m_VideoState = VideoState_Stopped", new Object[0]);
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        AVPLog.Verbose("onBufferingUpdate : percent = " + i, new Object[0]);
        this.m_fBufferingProgressPercent = (float) i;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        int i;
        if (this.m_bLooping || (i = this.m_VideoState) < 3 || i >= 8) {
            return;
        }
        this.m_VideoState = 8;
        AVPLog.Debug("onCompletion : m_VideoState = VideoState_Finished", new Object[0]);
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        int i3;
        AVPLog.Debug("onError what(" + i + "), extra(" + i2 + ")", new Object[0]);
        int i4 = this.m_VideoState;
        if (i4 == 1 || i4 == 2 || i4 == 4) {
            i3 = 100;
        } else {
            if (i4 != 5) {
                return false;
            }
            i3 = 200;
        }
        this.m_iLastError = i3;
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        AVPLog.Debug("onInfo called : what = " + i, new Object[0]);
        if (i == 701) {
            this.m_bIsBuffering = true;
            AVPLog.Debug("Setting m_bIsBuffering = true in onInfo", new Object[0]);
        } else if (i == 702) {
            this.m_bIsBuffering = false;
            AVPLog.Debug("Setting m_bIsBuffering = false in onInfo", new Object[0]);
        } else if (i == 801) {
            AVPLog.Debug("MEDIA_INFO_NOT_SEEKABLE is true", new Object[0]);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0189  */
    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        MediaExtractor mediaExtractor;
        AVPLog.Debug("onPrepared called", new Object[0]);
        int i7 = 3;
        this.m_VideoState = 3;
        AVPLog.Debug("onPrepared : m_VideoState = VideoState_Prepared", new Object[0]);
        AVPLog.Debug("Setting m_bIsBuffering = false in onPrepared", new Object[0]);
        this.m_bIsBuffering = false;
        UpdateGetDuration();
        List<Player_Base.VideoTrackVariants> list = this.m_lVideoTrackVariantsInfo;
        if (list != null) {
            list.clear();
        }
        boolean z2 = true;
        if (this.m_bIsStream) {
            this.m_bSourceHasAudio = true;
            i = 1;
        } else {
            i = 0;
        }
        MediaPlayer mediaPlayer2 = this.m_MediaPlayer;
        int i8 = 4;
        if (mediaPlayer2 != null) {
            MediaPlayer.TrackInfo[] trackInfo = mediaPlayer2.getTrackInfo();
            this.m_aTrackInfo = trackInfo;
            int i9 = 2;
            if (trackInfo != null) {
                AVPLog.Debug("Source has " + this.m_aTrackInfo.length + " tracks", new Object[0]);
                MediaPlayer.TrackInfo[] trackInfoArr = this.m_aTrackInfo;
                if (trackInfoArr.length > 0) {
                    int length = trackInfoArr.length;
                    int i10 = 0;
                    int i11 = 0;
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                    int i12 = 0;
                    int i13 = 0;
                    int i14 = -1;
                    while (i11 < length) {
                        MediaPlayer.TrackInfo trackInfo2 = trackInfoArr[i11];
                        if (trackInfo2 != null) {
                            AVPLog.Debug("TrackInfo for track " + i12 + " : " + trackInfo2.getTrackType(), new Object[0]);
                            int trackType = trackInfo2.getTrackType();
                            if (trackType == z2) {
                                MediaFormat format = trackInfo2.getFormat();
                                if (format != null) {
                                    if (this.m_fSourceVideoFrameRate == 0.0f && format.containsKey("frame-rate")) {
                                        this.m_fSourceVideoFrameRate = format.getInteger("frame-rate");
                                        AVPLog.Debug("Source video frame rate: " + this.m_fSourceVideoFrameRate, new Object[0]);
                                    }
                                    if (format.containsKey("is-default") && format.getInteger("is-default") == 1) {
                                        i5 = i3;
                                    }
                                }
                                if (this.m_fSourceVideoFrameRate == 0.0f && (mediaExtractor = this.m_MediaExtractor) != null) {
                                    MediaFormat trackFormat = mediaExtractor.getTrackFormat(i12);
                                    if (trackFormat.containsKey("frame-rate")) {
                                        this.m_fSourceVideoFrameRate = trackFormat.getInteger("frame-rate");
                                    }
                                    AVPLog.Debug("Source video frame rate: " + this.m_fSourceVideoFrameRate, new Object[0]);
                                }
                                AVPLog.Debug("TrackInfo for VIDEO : m_fSourceVideoFrameRate = " + this.m_fSourceVideoFrameRate + " | Build.VERSION.SDK_INT = " + Build.VERSION.SDK_INT, new Object[0]);
                                i3++;
                            } else if (trackType == i9) {
                                MediaFormat format2 = trackInfo2.getFormat();
                                if (format2 != null && format2.containsKey("is-default") && format2.getInteger("is-default") == z2) {
                                    i13 = i10;
                                }
                                i10++;
                            } else if (trackType == i7) {
                                this.m_bSourceHasTimedText = z2;
                            } else if (trackType != i8) {
                                LogInstrumentation.i("AVProVideo", "Unhandled track of type: " + trackInfo2.getTrackType());
                            } else {
                                MediaFormat format3 = trackInfo2.getFormat();
                                if (format3 != null && format3.containsKey("is-default") && format3.getInteger("is-default") == z2) {
                                    i14 = i4;
                                }
                                i4++;
                            }
                        }
                        i12++;
                        i11++;
                        i7 = 3;
                        z2 = true;
                        i8 = 4;
                        i9 = 2;
                    }
                    i = i10;
                    i2 = i13;
                    i6 = i14;
                } else {
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                    i6 = -1;
                }
            } else {
                i2 = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                i6 = -1;
            }
            if (this.m_bSourceHasVideo && i3 == 0) {
                this.m_iCurrentVideoTrackIndex = 0;
                this.m_iCurrentVideoVariantIndex = -1;
                AVPLog.Debug("onPrepared : m_iCurrentVideoVariantIndex = " + this.m_iCurrentVideoVariantIndex, new Object[0]);
                i5 = 0;
                i3 = 1;
            }
            if (this.m_iNumberVideoTracks != i3) {
                this.m_iNumberVideoTracks = i3;
                this.m_aVideoTrackInfo = null;
                if (i3 > 0) {
                    this.m_aVideoTrackInfo = new Player_Base.TrackInfoForReturn[i3];
                    int i15 = 0;
                    while (true) {
                        Player_Base.TrackInfoForReturn[] trackInfoForReturnArr = this.m_aVideoTrackInfo;
                        if (i15 >= trackInfoForReturnArr.length) {
                            break;
                        }
                        trackInfoForReturnArr[i15] = new Player_Base.TrackInfoForReturn(2, 6);
                        i15++;
                    }
                    for (int i16 = 0; i16 < this.m_aVideoTrackInfo.length; i16++) {
                        InternalUpdateVideoTrackInfoNew(i16);
                    }
                }
                this.m_bVideoTracksDirty = true;
            }
            if (this.m_iNumberAudioTracks != i) {
                this.m_iNumberAudioTracks = i;
                this.m_aAudioTrackInfo = null;
                if (i > 0) {
                    this.m_aAudioTrackInfo = new Player_Base.TrackInfoForReturn[i];
                    int i17 = 0;
                    while (true) {
                        Player_Base.TrackInfoForReturn[] trackInfoForReturnArr2 = this.m_aAudioTrackInfo;
                        if (i17 >= trackInfoForReturnArr2.length) {
                            break;
                        }
                        trackInfoForReturnArr2[i17] = new Player_Base.TrackInfoForReturn(2, 4);
                        i17++;
                    }
                    for (int i18 = 0; i18 < this.m_aAudioTrackInfo.length; i18++) {
                        InternalUpdateAudioTrackInfoNew(i18);
                    }
                }
                this.m_bAudioTracksDirty = true;
            }
            if (this.m_iNumberTextTracks != i4) {
                this.m_iNumberTextTracks = i4;
                this.m_aTextTrackInfo = null;
                if (i4 > 0) {
                    this.m_aTextTrackInfo = new Player_Base.TrackInfoForReturn[i4];
                    int i19 = 0;
                    while (true) {
                        Player_Base.TrackInfoForReturn[] trackInfoForReturnArr3 = this.m_aTextTrackInfo;
                        if (i19 >= trackInfoForReturnArr3.length) {
                            break;
                        }
                        trackInfoForReturnArr3[i19] = new Player_Base.TrackInfoForReturn(2, 2);
                        i19++;
                    }
                    for (int i20 = 0; i20 < this.m_aTextTrackInfo.length; i20++) {
                        InternalUpdateTextTrackInfoNew(i20);
                    }
                }
                z = true;
                this.m_bTextTracksDirty = true;
            } else {
                z = true;
            }
            if (i3 > 0) {
                _SetVideoTrack(i5);
                this.m_bSourceHasVideo = z;
                this.m_iDefaultVideoTrackIndex = i5;
            }
            if (i > 0) {
                _SetAudioTrack(i2);
                this.m_bSourceHasAudio = z;
                this.m_iDefaultAudioTrackIndex = i2;
            }
            if (i4 > 0) {
                _SetTextTrack(i6);
                this.m_bSourceHasSubtitles = z;
                this.m_iDefaultTextTrackIndex = i6;
            }
            AVPLog.Debug("Total number of video tracks in source: " + this.m_iNumberVideoTracks + " | current index = " + this.m_iCurrentVideoTrackIndex, new Object[0]);
            AVPLog.Debug("Total number of audio tracks in source: " + this.m_iNumberAudioTracks + " | current index = " + this.m_iCurrentAudioTrackIndex + " | num channels = " + this.m_iCurrentAudioTrack_NumChannels, new Object[0]);
            StringBuilder sb = new StringBuilder("Total number of text tracks in source: ");
            sb.append(this.m_iNumberTextTracks);
            sb.append(" | current index = ");
            sb.append(this.m_iCurrentTextTrackIndex);
            AVPLog.Debug(sb.toString(), new Object[0]);
        }
        if (this.m_bIsStream || this.m_iNumberAudioTracks > 0 || this.m_bVideo_RenderSurfaceCreated.get()) {
            this.m_bVideo_AcceptCommands.set(true);
            AVPLog.Info("onPrepared : m_bVideo_AcceptCommands.set( true )", new Object[0]);
            int i21 = this.m_VideoState;
            if (i21 != 5 && i21 != 4) {
                this.m_VideoState = 6;
                AVPLog.Debug("onPrepared : m_VideoState = VideoState_Stopped", new Object[0]);
            }
        }
        if (!this.m_bIsStream || this.m_Width > 0) {
            Seek(0.0d);
        }
    }

    public void onRenderersError(Exception exc) {
        AVPLog.Debug("ERROR - onRenderersError: " + exc, new Object[0]);
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(MediaPlayer mediaPlayer) {
        AVPLog.Debug("onSeekComplete fired", new Object[0]);
        this.m_bFinishedSeeking = this.m_bIsSeeking;
        this.m_bIsSeeking = false;
        this.m_bVideo_AcceptCommands.set(true);
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        AVPLog.Debug("onVideoSizeChanged CALLED: New size: " + i + " x " + i2 + " | Current size: " + this.m_Width + " x " + this.m_Height, new Object[0]);
        if (this.m_Width == i && this.m_Height == i2) {
            AVPLog.Debug("onVideoSizeChanged : Same as current size", new Object[0]);
            return;
        }
        AVPLog.Debug("onVideoSizeChanged : New size: " + i + " x " + i2, new Object[0]);
        this.m_bSourceHasVideo = true;
        SignalResolutionChange(i, i2, 0, this.m_CodecString);
        this.m_Width = i;
        this.m_Height = i2;
        this.m_Rotation = 0;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void AddMediaToCache(String str, String str2, double d, int i, int i2, double d2, int i3, int i4) {
    }
}
