package com.twobigears.audio360;

import android.content.Context;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public class AudioEngine {
    public static final int AUDIO360_MAX_BUS_NAME_SIZE = 256;
    private EventListener eventListener_;
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected AudioEngine(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static AudioEngine create(EngineInitSettings engineInitSettings, Context context) {
        long jAudioEngine_create__SWIG_0 = Audio360JNI.AudioEngine_create__SWIG_0(EngineInitSettings.getCPtr(engineInitSettings), engineInitSettings, context != null ? context.getAssets() : null);
        if (jAudioEngine_create__SWIG_0 == 0) {
            return null;
        }
        return new AudioEngine(jAudioEngine_create__SWIG_0, true);
    }

    public static String getAudioDeviceName(int i) {
        return Audio360JNI.AudioEngine_getAudioDeviceName(i);
    }

    protected static long getCPtr(AudioEngine audioEngine) {
        if (audioEngine == null) {
            return 0L;
        }
        return audioEngine.swigCPtr;
    }

    public static int getNumAudioDevices() {
        return Audio360JNI.AudioEngine_getNumAudioDevices();
    }

    private void setEventListenerInternal(EventListener eventListener) {
        Audio360JNI.AudioEngine_setEventListenerInternal(this.swigCPtr, this, EventListener.getCPtr(eventListener), eventListener);
    }

    public EngineError closeAudioInput() {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_closeAudioInput(this.swigCPtr, this));
    }

    public EngineError connect(SWIGTYPE_p_void sWIGTYPE_p_void, SWIGTYPE_p_void sWIGTYPE_p_void2) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_connect__SWIG_0(this.swigCPtr, this, SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void), SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void2)));
    }

    public EngineError connectToMasterBus(SWIGTYPE_p_void sWIGTYPE_p_void) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_connectToMasterBus__SWIG_0(this.swigCPtr, this, SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void)));
    }

    public EngineError createAudioObject(AudioObject audioObject, Options options) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_createAudioObject__SWIG_0(this.swigCPtr, this, AudioObject.getCPtr(audioObject), audioObject, options.swigValue()));
    }

    public EngineError createBus(SWIGTYPE_p_p_void sWIGTYPE_p_p_void) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_createBus(this.swigCPtr, this, SWIGTYPE_p_p_void.getCPtr(sWIGTYPE_p_p_void)));
    }

    public EngineError createSpatDecoderFile(SpatDecoderFile spatDecoderFile, Options options) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_createSpatDecoderFile__SWIG_0(this.swigCPtr, this, SpatDecoderFile.getCPtr(spatDecoderFile), spatDecoderFile, options.swigValue()));
    }

    public SpatDecoderQueue createSpatDecoderQueue() {
        long jAudioEngine_createSpatDecoderQueue__SWIG_0 = Audio360JNI.AudioEngine_createSpatDecoderQueue__SWIG_0(this.swigCPtr, this);
        if (jAudioEngine_createSpatDecoderQueue__SWIG_0 == 0) {
            return null;
        }
        return new SpatDecoderQueue(jAudioEngine_createSpatDecoderQueue__SWIG_0, false);
    }

    public synchronized void delete() {
        try {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    Audio360JNI.delete_AudioEngine(j);
                }
                this.swigCPtr = 0L;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void destroyAudioObject(AudioObject audioObject) {
        Audio360JNI.AudioEngine_destroyAudioObject(this.swigCPtr, this, AudioObject.getCPtr(audioObject), audioObject);
    }

    public EngineError destroyBus(SWIGTYPE_p_p_void sWIGTYPE_p_p_void) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_destroyBus(this.swigCPtr, this, SWIGTYPE_p_p_void.getCPtr(sWIGTYPE_p_p_void)));
    }

    public void destroySpatDecoderFile(SpatDecoderFile spatDecoderFile) {
        Audio360JNI.AudioEngine_destroySpatDecoderFile(this.swigCPtr, this, SpatDecoderFile.getCPtr(spatDecoderFile), spatDecoderFile);
    }

    public void destroySpatDecoderQueue(SpatDecoderQueue spatDecoderQueue) {
        Audio360JNI.AudioEngine_destroySpatDecoderQueue(this.swigCPtr, this, SpatDecoderQueue.getCPtr(spatDecoderQueue), spatDecoderQueue);
    }

    public EngineError disconnectOutput(SWIGTYPE_p_void sWIGTYPE_p_void) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_disconnectOutput__SWIG_0(this.swigCPtr, this, SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void)));
    }

    public void enableLoudness(boolean z) {
        Audio360JNI.AudioEngine_enableLoudness__SWIG_0(this.swigCPtr, this, z);
    }

    public void enableMasterMute(boolean z) {
        Audio360JNI.AudioEngine_enableMasterMute(this.swigCPtr, this, z);
    }

    public EngineError enablePositionalTracking(boolean z, TBVector tBVector) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_enablePositionalTracking(this.swigCPtr, this, z, TBVector.getCPtr(tBVector), tBVector));
    }

    public void enableTestTone(boolean z, float f, float f2) {
        Audio360JNI.AudioEngine_enableTestTone__SWIG_0(this.swigCPtr, this, z, f, f2);
    }

    protected void finalize() {
        delete();
    }

    public AudioAssetManager getAudioAssetManager() {
        long jAudioEngine_getAudioAssetManager = Audio360JNI.AudioEngine_getAudioAssetManager(this.swigCPtr, this);
        if (jAudioEngine_getAudioAssetManager == 0) {
            return null;
        }
        return new AudioAssetManager(jAudioEngine_getAudioAssetManager, false);
    }

    public EngineError getAudioMix(ByteBuffer byteBuffer, int i, int i2) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_getAudioMix(this.swigCPtr, this, byteBuffer, i, i2));
    }

    public int getBufferSize() {
        return Audio360JNI.AudioEngine_getBufferSize(this.swigCPtr, this);
    }

    public long getDSPTime() {
        return Audio360JNI.AudioEngine_getDSPTime(this.swigCPtr, this);
    }

    public EngineError getGain(SWIGTYPE_p_void sWIGTYPE_p_void, float[] fArr) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_getGain(this.swigCPtr, this, SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void), fArr));
    }

    public TBVector getListenerForward() {
        return new TBVector(Audio360JNI.AudioEngine_getListenerForward(this.swigCPtr, this), true);
    }

    public TBVector getListenerPosition() {
        return new TBVector(Audio360JNI.AudioEngine_getListenerPosition(this.swigCPtr, this), true);
    }

    public TBQuat getListenerRotation() {
        return new TBQuat(Audio360JNI.AudioEngine_getListenerRotation(this.swigCPtr, this), true);
    }

    public float getListenerScale() {
        return Audio360JNI.AudioEngine_getListenerScale(this.swigCPtr, this);
    }

    public TBVector getListenerUp() {
        return new TBVector(Audio360JNI.AudioEngine_getListenerUp(this.swigCPtr, this), true);
    }

    public String getMasterBusName() {
        return Audio360JNI.AudioEngine_getMasterBusName(this.swigCPtr, this);
    }

    public boolean getMasterReverbBypass() {
        return Audio360JNI.AudioEngine_getMasterReverbBypass(this.swigCPtr, this);
    }

    public float getMasterReverbDampening() {
        return Audio360JNI.AudioEngine_getMasterReverbDampening(this.swigCPtr, this);
    }

    public float getMasterReverbRoomSize() {
        return Audio360JNI.AudioEngine_getMasterReverbRoomSize(this.swigCPtr, this);
    }

    public float getMasterReverbWetLevel() {
        return Audio360JNI.AudioEngine_getMasterReverbWetLevel(this.swigCPtr, this);
    }

    public float getMasterReverbWidth() {
        return Audio360JNI.AudioEngine_getMasterReverbWidth(this.swigCPtr, this);
    }

    public float getMasterVolume() {
        return Audio360JNI.AudioEngine_getMasterVolume(this.swigCPtr, this);
    }

    public String getName(SWIGTYPE_p_void sWIGTYPE_p_void) {
        return Audio360JNI.AudioEngine_getName(this.swigCPtr, this, SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void));
    }

    public int getNumBinaural() {
        return Audio360JNI.AudioEngine_getNumBinaural(this.swigCPtr, this);
    }

    public long getNumOutputBuffers() {
        return Audio360JNI.AudioEngine_getNumOutputBuffers(this.swigCPtr, this);
    }

    public String getOutputAudioDeviceName() {
        return Audio360JNI.AudioEngine_getOutputAudioDeviceName(this.swigCPtr, this);
    }

    public double getOutputLatencyMs() {
        return Audio360JNI.AudioEngine_getOutputLatencyMs(this.swigCPtr, this);
    }

    public int getOutputLatencySamples() {
        return Audio360JNI.AudioEngine_getOutputLatencySamples(this.swigCPtr, this);
    }

    public LoudnessStatistics getRenderedLoudness() {
        return new LoudnessStatistics(Audio360JNI.AudioEngine_getRenderedLoudness(this.swigCPtr, this), true);
    }

    public float getSampleRate() {
        return Audio360JNI.AudioEngine_getSampleRate(this.swigCPtr, this);
    }

    public EngineStatistics getStats() {
        return new EngineStatistics(Audio360JNI.AudioEngine_getStats(this.swigCPtr, this), true);
    }

    public String getVersionHash() {
        return Audio360JNI.AudioEngine_getVersionHash(this.swigCPtr, this);
    }

    public int getVersionMajor() {
        return Audio360JNI.AudioEngine_getVersionMajor(this.swigCPtr, this);
    }

    public int getVersionMinor() {
        return Audio360JNI.AudioEngine_getVersionMinor(this.swigCPtr, this);
    }

    public int getVersionPatch() {
        return Audio360JNI.AudioEngine_getVersionPatch(this.swigCPtr, this);
    }

    public boolean isMasterMuteEnabled() {
        return Audio360JNI.AudioEngine_isMasterMuteEnabled(this.swigCPtr, this);
    }

    public EngineError mixAudioInput(boolean z) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_mixAudioInput(this.swigCPtr, this, z));
    }

    public EngineError openAudioInput(String str) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_openAudioInput(this.swigCPtr, this, str));
    }

    public boolean positionalTrackingEnabled() {
        return Audio360JNI.AudioEngine_positionalTrackingEnabled(this.swigCPtr, this);
    }

    public void resetLoudness() {
        Audio360JNI.AudioEngine_resetLoudness(this.swigCPtr, this);
    }

    public boolean saveGraph(String str) {
        return Audio360JNI.AudioEngine_saveGraph(this.swigCPtr, this, str);
    }

    public EngineError setAudioInputMixCallback(SWIGTYPE_p_f_p_float_size_t_size_t_p_void__void sWIGTYPE_p_f_p_float_size_t_size_t_p_void__void, SWIGTYPE_p_void sWIGTYPE_p_void) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_setAudioInputMixCallback(this.swigCPtr, this, SWIGTYPE_p_f_p_float_size_t_size_t_p_void__void.getCPtr(sWIGTYPE_p_f_p_float_size_t_size_t_p_void__void), SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void)));
    }

    public void setEventListener(EventListener eventListener) {
        EventListener eventListener2 = this.eventListener_;
        if (eventListener2 != null) {
            eventListener2.delete();
            this.eventListener_ = null;
        }
        this.eventListener_ = eventListener;
        setEventListenerInternal(eventListener);
    }

    public EngineError setGain(SWIGTYPE_p_void sWIGTYPE_p_void, float f, float f2) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_setGain(this.swigCPtr, this, SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void), f, f2));
    }

    public EngineError setInputMixGain(float f) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_setInputMixGain(this.swigCPtr, this, f));
    }

    public void setListenerPosition(TBVector tBVector) {
        Audio360JNI.AudioEngine_setListenerPosition(this.swigCPtr, this, TBVector.getCPtr(tBVector), tBVector);
    }

    public void setListenerRotation(TBVector tBVector, TBVector tBVector2) {
        Audio360JNI.AudioEngine_setListenerRotation__SWIG_0(this.swigCPtr, this, TBVector.getCPtr(tBVector), tBVector, TBVector.getCPtr(tBVector2), tBVector2);
    }

    public void setListenerScale(float f) {
        Audio360JNI.AudioEngine_setListenerScale(this.swigCPtr, this, f);
    }

    public EngineError setMasterReverbBypass(boolean z) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_setMasterReverbBypass(this.swigCPtr, this, z));
    }

    public EngineError setMasterReverbDampening(float f) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_setMasterReverbDampening(this.swigCPtr, this, f));
    }

    public EngineError setMasterReverbRoomSize(float f) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_setMasterReverbRoomSize(this.swigCPtr, this, f));
    }

    public EngineError setMasterReverbWetLevel(float f) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_setMasterReverbWetLevel(this.swigCPtr, this, f));
    }

    public EngineError setMasterReverbWidth(float f) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_setMasterReverbWidth(this.swigCPtr, this, f));
    }

    public void setMasterVolume(float f, float f2) {
        Audio360JNI.AudioEngine_setMasterVolume(this.swigCPtr, this, f, f2);
    }

    public EngineError setName(SWIGTYPE_p_void sWIGTYPE_p_void, String str) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_setName(this.swigCPtr, this, SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void), str));
    }

    public EngineError setNumBinaural(int i) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_setNumBinaural(this.swigCPtr, this, i));
    }

    public EngineError setNumOutputBuffers(long j) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_setNumOutputBuffers(this.swigCPtr, this, j));
    }

    public EngineError start() {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_start(this.swigCPtr, this));
    }

    public EngineError suspend() {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_suspend(this.swigCPtr, this));
    }

    public void update() {
        Audio360JNI.AudioEngine_update(this.swigCPtr, this);
    }

    public EngineError connect(AudioObject audioObject, SWIGTYPE_p_void sWIGTYPE_p_void) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_connect__SWIG_1(this.swigCPtr, this, AudioObject.getCPtr(audioObject), audioObject, SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void)));
    }

    public EngineError connectToMasterBus(AudioObject audioObject) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_connectToMasterBus__SWIG_1(this.swigCPtr, this, AudioObject.getCPtr(audioObject), audioObject));
    }

    public AudioObject createAudioObject() {
        long jAudioEngine_createAudioObject__SWIG_1 = Audio360JNI.AudioEngine_createAudioObject__SWIG_1(this.swigCPtr, this);
        if (jAudioEngine_createAudioObject__SWIG_1 == 0) {
            return null;
        }
        return new AudioObject(jAudioEngine_createAudioObject__SWIG_1, false);
    }

    public SpatDecoderFile createSpatDecoderFile() {
        long jAudioEngine_createSpatDecoderFile__SWIG_1 = Audio360JNI.AudioEngine_createSpatDecoderFile__SWIG_1(this.swigCPtr, this);
        if (jAudioEngine_createSpatDecoderFile__SWIG_1 == 0) {
            return null;
        }
        return new SpatDecoderFile(jAudioEngine_createSpatDecoderFile__SWIG_1, false);
    }

    public EngineError disconnectOutput(AudioObject audioObject) {
        return EngineError.swigToEnum(Audio360JNI.AudioEngine_disconnectOutput__SWIG_1(this.swigCPtr, this, AudioObject.getCPtr(audioObject), audioObject));
    }

    public void enableLoudness() {
        Audio360JNI.AudioEngine_enableLoudness__SWIG_1(this.swigCPtr, this);
    }

    public void enableTestTone(boolean z, float f) {
        Audio360JNI.AudioEngine_enableTestTone__SWIG_1(this.swigCPtr, this, z, f);
    }

    public void setListenerRotation(TBQuat tBQuat) {
        Audio360JNI.AudioEngine_setListenerRotation__SWIG_1(this.swigCPtr, this, TBQuat.getCPtr(tBQuat), tBQuat);
    }

    public static AudioEngine create(float f, Context context) {
        long jAudioEngine_create__SWIG_1 = Audio360JNI.AudioEngine_create__SWIG_1(f, context != null ? context.getAssets() : null);
        if (jAudioEngine_create__SWIG_1 == 0) {
            return null;
        }
        return new AudioEngine(jAudioEngine_create__SWIG_1, true);
    }

    public SpatDecoderQueue createSpatDecoderQueue(ChannelMap channelMap, PCMType pCMType) {
        long jAudioEngine_createSpatDecoderQueue__SWIG_1 = Audio360JNI.AudioEngine_createSpatDecoderQueue__SWIG_1(this.swigCPtr, this, channelMap.swigValue(), pCMType.swigValue());
        if (jAudioEngine_createSpatDecoderQueue__SWIG_1 == 0) {
            return null;
        }
        return new SpatDecoderQueue(jAudioEngine_createSpatDecoderQueue__SWIG_1, false);
    }

    public void enableTestTone(boolean z) {
        Audio360JNI.AudioEngine_enableTestTone__SWIG_2(this.swigCPtr, this, z);
    }

    public void setListenerRotation(float f, float f2, float f3) {
        Audio360JNI.AudioEngine_setListenerRotation__SWIG_2(this.swigCPtr, this, f, f2, f3);
    }

    public static AudioEngine create(float f, int i, Context context) {
        long jAudioEngine_create__SWIG_2 = Audio360JNI.AudioEngine_create__SWIG_2(f, i, context != null ? context.getAssets() : null);
        if (jAudioEngine_create__SWIG_2 == 0) {
            return null;
        }
        return new AudioEngine(jAudioEngine_create__SWIG_2, false);
    }

    public static AudioEngine create(float f, int i, int i2, Context context) {
        long jAudioEngine_create__SWIG_3 = Audio360JNI.AudioEngine_create__SWIG_3(f, i, i2, context != null ? context.getAssets() : null);
        if (jAudioEngine_create__SWIG_3 == 0) {
            return null;
        }
        return new AudioEngine(jAudioEngine_create__SWIG_3, false);
    }
}
