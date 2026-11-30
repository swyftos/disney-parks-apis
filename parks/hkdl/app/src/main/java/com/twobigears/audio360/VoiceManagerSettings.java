package com.twobigears.audio360;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public class VoiceManagerSettings {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VoiceManagerSettings(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(VoiceManagerSettings voiceManagerSettings) {
        if (voiceManagerSettings == null) {
            return 0L;
        }
        return voiceManagerSettings.swigCPtr;
    }

    public synchronized void delete() {
        try {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    Audio360JNI.delete_VoiceManagerSettings(j);
                }
                this.swigCPtr = 0L;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    protected void finalize() {
        delete();
    }

    public long getMaxPhysicalVoices() {
        return Audio360JNI.VoiceManagerSettings_maxPhysicalVoices_get(this.swigCPtr, this);
    }

    public long getMaxVirtualVoices() {
        return Audio360JNI.VoiceManagerSettings_maxVirtualVoices_get(this.swigCPtr, this);
    }

    public void setMaxPhysicalVoices(long j) {
        Audio360JNI.VoiceManagerSettings_maxPhysicalVoices_set(this.swigCPtr, this, j);
    }

    public void setMaxVirtualVoices(long j) {
        Audio360JNI.VoiceManagerSettings_maxVirtualVoices_set(this.swigCPtr, this, j);
    }

    public VoiceManagerSettings() {
        this(Audio360JNI.new_VoiceManagerSettings(), true);
    }
}
