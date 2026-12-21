package co.ujet.android.clean.entity.menu.channel;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lco/ujet/android/clean/entity/menu/channel/VoicemailChannel;", "Lco/ujet/android/clean/entity/menu/channel/Channel;", "Lco/ujet/android/clean/entity/menu/channel/VoiceCallChannel;", "voiceCallChannel", "<init>", "(Lco/ujet/android/clean/entity/menu/channel/VoiceCallChannel;)V", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class VoicemailChannel extends Channel {
    public final String a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoicemailChannel(VoiceCallChannel voiceCallChannel) {
        super(voiceCallChannel);
        Intrinsics.checkNotNullParameter(voiceCallChannel, "voiceCallChannel");
        this.a = voiceCallChannel.getVoicemailReason();
        a(voiceCallChannel.n());
    }
}
