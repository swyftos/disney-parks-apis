package com.twilio.voice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class CallOptions {
    private static final Set<Class> SUPPORTED_CODECS = new HashSet(Arrays.asList(OpusCodec.class, PcmuCodec.class));
    AudioOptions audioOptions;
    List<LocalAudioTrack> audioTracks;
    Call.CallMessageListener callMessageListener;
    boolean enableDscp;
    boolean enableIceGatheringOnAnyAddressPorts;
    IceOptions iceOptions;
    PlatformInfo platformInfo;
    List<AudioCodec> preferredAudioCodecs;

    static void checkAudioCodecs(List<AudioCodec> list) {
        for (AudioCodec audioCodec : list) {
            Preconditions.checkNotNull(audioCodec);
            Preconditions.checkArgument(SUPPORTED_CODECS.contains(audioCodec.getClass()), String.format("Unsupported audio codec %s", audioCodec.getName()));
        }
    }

    CallOptions() {
    }

    List<LocalAudioTrack> getAudioTracks() {
        return this.audioTracks;
    }

    public IceOptions getIceOptions() {
        return this.iceOptions;
    }

    public List<AudioCodec> getPreferredAudioCodecs() {
        return this.preferredAudioCodecs;
    }

    public boolean isDscpEnabled() {
        return this.enableDscp;
    }

    public boolean isIceGatheringOnAnyAddressPortsEnabled() {
        return this.enableIceGatheringOnAnyAddressPorts;
    }

    public Call.CallMessageListener getCallMessageListener() {
        return this.callMessageListener;
    }

    static void checkAudioTracksReleased(List<LocalAudioTrack> list) {
        if (list != null) {
            Iterator<LocalAudioTrack> it = list.iterator();
            while (it.hasNext()) {
                Preconditions.checkState(!it.next().isReleased(), "LocalAudioTrack cannot be released");
            }
        }
    }

    LocalAudioTrack[] getLocalAudioTracksArray() {
        LocalAudioTrack[] localAudioTrackArr = new LocalAudioTrack[0];
        if (this.audioTracks.size() <= 0) {
            return localAudioTrackArr;
        }
        return (LocalAudioTrack[]) this.audioTracks.toArray(new LocalAudioTrack[this.audioTracks.size()]);
    }

    AudioCodec[] getAudioCodecsArray() {
        AudioCodec[] audioCodecArr = new AudioCodec[0];
        List<AudioCodec> list = this.preferredAudioCodecs;
        if (list == null || list.isEmpty()) {
            return audioCodecArr;
        }
        return (AudioCodec[]) this.preferredAudioCodecs.toArray(new AudioCodec[this.preferredAudioCodecs.size()]);
    }

    AudioOptions getAudioOptions() {
        return this.audioOptions;
    }

    public static abstract class Builder {
        AudioOptions audioOptions;
        List<LocalAudioTrack> audioTracks;
        IceOptions iceOptions;
        List<AudioCodec> preferredAudioCodecs;
        boolean enableDscp = true;
        boolean enableIceGatheringOnAnyAddressPorts = false;
        Call.EventListener eventListener = null;
        Call.CallMessageListener callMessageListener = null;

        Builder() {
        }

        Builder audioTracks(List<LocalAudioTrack> list) {
            Preconditions.checkNotNull(list, "audioTracks must not be null");
            this.audioTracks = new ArrayList(list);
            return this;
        }

        Builder iceOptions(IceOptions iceOptions) {
            Preconditions.checkNotNull(iceOptions, "iceOptions must not be null");
            this.iceOptions = iceOptions;
            return this;
        }

        Builder enableDscp(boolean z) {
            this.enableDscp = z;
            return this;
        }

        Builder enableIceGatheringOnAnyAddressPorts(boolean z) {
            this.enableIceGatheringOnAnyAddressPorts = z;
            return this;
        }

        Builder preferAudioCodecs(List<AudioCodec> list) {
            Preconditions.checkNotNull(list, "preferredAudioCodecs must not be null");
            this.preferredAudioCodecs = new ArrayList(list);
            return this;
        }

        Builder callMessageListener(Call.CallMessageListener callMessageListener) {
            this.callMessageListener = callMessageListener;
            return this;
        }

        Builder audioOptions(AudioOptions audioOptions) {
            Preconditions.checkNotNull(audioOptions, "audioOptions must not be null.");
            this.audioOptions = audioOptions;
            return this;
        }
    }
}
