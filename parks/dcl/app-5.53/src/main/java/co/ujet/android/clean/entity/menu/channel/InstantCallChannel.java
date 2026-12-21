package co.ujet.android.clean.entity.menu.channel;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/clean/entity/menu/channel/InstantCallChannel;", "Lco/ujet/android/clean/entity/menu/channel/Channel;", "voiceCallChannel", "Lco/ujet/android/clean/entity/menu/channel/VoiceCallChannel;", "(Lco/ujet/android/clean/entity/menu/channel/VoiceCallChannel;)V", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InstantCallChannel extends Channel {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstantCallChannel(VoiceCallChannel voiceCallChannel) {
        super(voiceCallChannel);
        Intrinsics.checkNotNullParameter(voiceCallChannel, "voiceCallChannel");
        a(Intrinsics.areEqual(voiceCallChannel.getIsInstantEnabled(), Boolean.TRUE));
    }
}
