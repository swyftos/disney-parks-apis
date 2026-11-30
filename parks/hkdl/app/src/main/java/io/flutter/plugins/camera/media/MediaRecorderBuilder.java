package io.flutter.plugins.camera.media;

import android.media.CamcorderProfile;
import android.media.EncoderProfiles;
import android.media.MediaRecorder;
import io.flutter.plugins.camera.SdkCapabilityChecker;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class MediaRecorderBuilder {
    private final CamcorderProfile camcorderProfile;
    private boolean enableAudio;
    private final EncoderProfiles encoderProfiles;
    private int mediaOrientation;
    private final RecordingParameters parameters;
    private final MediaRecorderFactory recorderFactory;

    static class MediaRecorderFactory {
        MediaRecorderFactory() {
        }

        MediaRecorder makeMediaRecorder() {
            return new MediaRecorder();
        }
    }

    public static class RecordingParameters {
        public final Integer audioBitrate;
        public final Integer fps;
        public final String outputFilePath;
        public final Integer videoBitrate;

        public RecordingParameters(String str) {
            this(str, null, null, null);
        }

        public RecordingParameters(String str, Integer num, Integer num2, Integer num3) {
            this.outputFilePath = str;
            this.fps = num;
            this.videoBitrate = num2;
            this.audioBitrate = num3;
        }
    }

    public MediaRecorderBuilder(CamcorderProfile camcorderProfile, RecordingParameters recordingParameters) {
        this(camcorderProfile, new MediaRecorderFactory(), recordingParameters);
    }

    public MediaRecorder build() throws IndexOutOfBoundsException, IOException, NullPointerException {
        EncoderProfiles encoderProfiles;
        MediaRecorder mediaRecorderMakeMediaRecorder = this.recorderFactory.makeMediaRecorder();
        if (this.enableAudio) {
            mediaRecorderMakeMediaRecorder.setAudioSource(1);
        }
        mediaRecorderMakeMediaRecorder.setVideoSource(2);
        if (!SdkCapabilityChecker.supportsEncoderProfiles() || (encoderProfiles = this.encoderProfiles) == null) {
            CamcorderProfile camcorderProfile = this.camcorderProfile;
            if (camcorderProfile != null) {
                mediaRecorderMakeMediaRecorder.setOutputFormat(camcorderProfile.fileFormat);
                if (this.enableAudio) {
                    mediaRecorderMakeMediaRecorder.setAudioEncoder(this.camcorderProfile.audioCodec);
                    Integer num = this.parameters.audioBitrate;
                    mediaRecorderMakeMediaRecorder.setAudioEncodingBitRate((num == null || num.intValue() <= 0) ? this.camcorderProfile.audioBitRate : this.parameters.audioBitrate.intValue());
                    mediaRecorderMakeMediaRecorder.setAudioSamplingRate(this.camcorderProfile.audioSampleRate);
                }
                mediaRecorderMakeMediaRecorder.setVideoEncoder(this.camcorderProfile.videoCodec);
                Integer num2 = this.parameters.videoBitrate;
                mediaRecorderMakeMediaRecorder.setVideoEncodingBitRate((num2 == null || num2.intValue() <= 0) ? this.camcorderProfile.videoBitRate : this.parameters.videoBitrate.intValue());
                Integer num3 = this.parameters.fps;
                mediaRecorderMakeMediaRecorder.setVideoFrameRate((num3 == null || num3.intValue() <= 0) ? this.camcorderProfile.videoFrameRate : this.parameters.fps.intValue());
                CamcorderProfile camcorderProfile2 = this.camcorderProfile;
                mediaRecorderMakeMediaRecorder.setVideoSize(camcorderProfile2.videoFrameWidth, camcorderProfile2.videoFrameHeight);
            }
        } else {
            mediaRecorderMakeMediaRecorder.setOutputFormat(encoderProfiles.getRecommendedFileFormat());
            EncoderProfiles.VideoProfile videoProfileA = io.flutter.plugins.camera.a.a(this.encoderProfiles.getVideoProfiles().get(0));
            if (this.enableAudio) {
                EncoderProfiles.AudioProfile audioProfileA = c.a(this.encoderProfiles.getAudioProfiles().get(0));
                mediaRecorderMakeMediaRecorder.setAudioEncoder(audioProfileA.getCodec());
                Integer num4 = this.parameters.audioBitrate;
                mediaRecorderMakeMediaRecorder.setAudioEncodingBitRate((num4 == null || num4.intValue() <= 0) ? audioProfileA.getBitrate() : this.parameters.audioBitrate.intValue());
                mediaRecorderMakeMediaRecorder.setAudioSamplingRate(audioProfileA.getSampleRate());
            }
            mediaRecorderMakeMediaRecorder.setVideoEncoder(videoProfileA.getCodec());
            Integer num5 = this.parameters.videoBitrate;
            mediaRecorderMakeMediaRecorder.setVideoEncodingBitRate((num5 == null || num5.intValue() <= 0) ? videoProfileA.getBitrate() : this.parameters.videoBitrate.intValue());
            Integer num6 = this.parameters.fps;
            mediaRecorderMakeMediaRecorder.setVideoFrameRate((num6 == null || num6.intValue() <= 0) ? videoProfileA.getFrameRate() : this.parameters.fps.intValue());
            mediaRecorderMakeMediaRecorder.setVideoSize(videoProfileA.getWidth(), videoProfileA.getHeight());
        }
        mediaRecorderMakeMediaRecorder.setOutputFile(this.parameters.outputFilePath);
        mediaRecorderMakeMediaRecorder.setOrientationHint(this.mediaOrientation);
        mediaRecorderMakeMediaRecorder.prepare();
        return mediaRecorderMakeMediaRecorder;
    }

    public MediaRecorderBuilder setEnableAudio(boolean z) {
        this.enableAudio = z;
        return this;
    }

    public MediaRecorderBuilder setMediaOrientation(int i) {
        this.mediaOrientation = i;
        return this;
    }

    public MediaRecorderBuilder(EncoderProfiles encoderProfiles, RecordingParameters recordingParameters) {
        this(encoderProfiles, new MediaRecorderFactory(), recordingParameters);
    }

    MediaRecorderBuilder(CamcorderProfile camcorderProfile, MediaRecorderFactory mediaRecorderFactory, RecordingParameters recordingParameters) {
        this.camcorderProfile = camcorderProfile;
        this.encoderProfiles = null;
        this.recorderFactory = mediaRecorderFactory;
        this.parameters = recordingParameters;
    }

    MediaRecorderBuilder(EncoderProfiles encoderProfiles, MediaRecorderFactory mediaRecorderFactory, RecordingParameters recordingParameters) {
        this.encoderProfiles = encoderProfiles;
        this.camcorderProfile = null;
        this.recorderFactory = mediaRecorderFactory;
        this.parameters = recordingParameters;
    }
}
