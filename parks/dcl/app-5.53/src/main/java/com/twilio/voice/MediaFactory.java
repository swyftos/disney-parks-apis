package com.twilio.voice;

import android.content.Context;
import java.util.HashSet;
import java.util.Set;
import tvo.webrtc.audio.AudioDeviceModule;
import tvo.webrtc.audio.JavaAudioDeviceModule;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
class MediaFactory {
    private static final String RELEASE_MESSAGE_TEMPLATE = "MediaFactory released %s unavailable";
    private static volatile MediaFactory instance;
    private static final Logger logger = Logger.getLogger(MediaFactory.class);
    private static volatile Set<Object> mediaFactoryOwners = new HashSet();
    private AudioDeviceModule audioDeviceModule;
    private AudioDeviceProxy audioDeviceProxy;
    private long nativeMediaFactoryHandle;

    private static native long nativeCreate(Context context, long j);

    private native LocalAudioTrack nativeCreateAudioTrack(long j, Context context, boolean z, AudioOptions audioOptions, String str);

    private static native long nativeCreateWithCustomDevice(MediaFactory mediaFactory, Context context, AudioDevice audioDevice, AudioFormat audioFormat, AudioFormat audioFormat2);

    private native void nativeRelease(long j);

    static MediaFactory instance(Object obj, Context context) {
        Preconditions.checkNotNull(obj, "owner must not be null");
        Preconditions.checkNotNull(context, "context must not be null");
        Preconditions.checkApplicationContext(context);
        synchronized (MediaFactory.class) {
            try {
                if (instance == null) {
                    Voice.loadLibrary(context);
                    AudioDevice audioDevice = Voice.getAudioDevice();
                    if (audioDevice instanceof DefaultAudioDevice) {
                        JavaAudioDeviceModule javaAudioDeviceModuleCreateAudioDeviceModule = JavaAudioDeviceModule.builder(context).setUseHardwareNoiseSuppressor(((DefaultAudioDevice) audioDevice).useHardwareNoiseSuppressor()).setUseHardwareAcousticEchoCanceler(((DefaultAudioDevice) audioDevice).useHardwareAcousticEchoCanceler()).createAudioDeviceModule();
                        long jNativeCreate = nativeCreate(context, javaAudioDeviceModuleCreateAudioDeviceModule.getNativeAudioDeviceModulePointer());
                        if (jNativeCreate == 0) {
                            logger.e("Failed to instance MediaFactory");
                        } else {
                            instance = new MediaFactory(javaAudioDeviceModuleCreateAudioDeviceModule, jNativeCreate);
                        }
                    } else {
                        AudioFormat capturerFormat = audioDevice.getCapturerFormat();
                        AudioFormat rendererFormat = audioDevice.getRendererFormat();
                        instance = new MediaFactory();
                        instance.nativeMediaFactoryHandle = nativeCreateWithCustomDevice(instance, context, audioDevice, capturerFormat, rendererFormat);
                    }
                }
                mediaFactoryOwners.add(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        return instance;
    }

    synchronized LocalAudioTrack createAudioTrack(Context context, boolean z, AudioOptions audioOptions, String str) {
        try {
            try {
                Preconditions.checkNotNull(context, "context must not be null");
                Preconditions.checkNotNull(audioOptions, "audioOptions must not be null");
                Preconditions.checkApplicationContext(context, "must create local audio track with application context");
                Preconditions.checkState(this.nativeMediaFactoryHandle != 0, RELEASE_MESSAGE_TEMPLATE, "createAudioTrack");
                return nativeCreateAudioTrack(this.nativeMediaFactoryHandle, context, z, audioOptions, str);
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    void release(Object obj) {
        if (instance != null) {
            synchronized (MediaFactory.class) {
                try {
                    mediaFactoryOwners.remove(obj);
                    if (instance != null && mediaFactoryOwners.isEmpty()) {
                        AudioDeviceModule audioDeviceModule = this.audioDeviceModule;
                        if (audioDeviceModule != null) {
                            audioDeviceModule.release();
                        }
                        AudioDeviceProxy audioDeviceProxy = this.audioDeviceProxy;
                        if (audioDeviceProxy != null) {
                            audioDeviceProxy.release();
                        }
                        this.audioDeviceProxy = null;
                        nativeRelease(this.nativeMediaFactoryHandle);
                        this.nativeMediaFactoryHandle = 0L;
                        instance = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    long getNativeMediaFactoryHandle() {
        return this.nativeMediaFactoryHandle;
    }

    void setAudioDeviceProxy(AudioDeviceProxy audioDeviceProxy) {
        this.audioDeviceProxy = audioDeviceProxy;
    }

    static boolean isReleased() {
        boolean z;
        synchronized (MediaFactory.class) {
            z = instance == null;
        }
        return z;
    }

    static void manualRelease() {
        synchronized (MediaFactory.class) {
            try {
                if (instance != null) {
                    mediaFactoryOwners.clear();
                    instance.release(new Object());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public MediaFactory() {
    }

    private MediaFactory(AudioDeviceModule audioDeviceModule, long j) {
        this.nativeMediaFactoryHandle = j;
        this.audioDeviceModule = audioDeviceModule;
    }
}
