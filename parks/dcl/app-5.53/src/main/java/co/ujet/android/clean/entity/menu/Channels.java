package co.ujet.android.clean.entity.menu;

import androidx.annotation.Keep;
import co.ujet.android.clean.entity.company.Company;
import co.ujet.android.clean.entity.menu.channel.Channel;
import co.ujet.android.clean.entity.menu.channel.ChatChannel;
import co.ujet.android.clean.entity.menu.channel.EmailChannel;
import co.ujet.android.clean.entity.menu.channel.ExternalDeflectionLinks;
import co.ujet.android.clean.entity.menu.channel.InstantCallChannel;
import co.ujet.android.clean.entity.menu.channel.PstnCallChannel;
import co.ujet.android.clean.entity.menu.channel.ScheduledCallChannel;
import co.ujet.android.clean.entity.menu.channel.VideoChannel;
import co.ujet.android.clean.entity.menu.channel.VoiceCallChannel;
import co.ujet.android.clean.entity.menu.channel.VoicemailChannel;
import co.ujet.android.commons.domain.ExternalDeflectionLink;
import co.ujet.android.commons.libs.uson.SerializedName;
import co.ujet.android.extensions.ListExtensionsKt;
import co.ujet.android.modulemanager.EntryPointFactory;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001BU\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lco/ujet/android/clean/entity/menu/Channels;", "Ljava/io/Serializable;", "Lco/ujet/android/clean/entity/menu/channel/EmailChannel;", "emailChannel", "Lco/ujet/android/clean/entity/menu/channel/ChatChannel;", "chatChannel", "Lco/ujet/android/clean/entity/menu/channel/VideoChannel;", "videoCallChannel", "Lco/ujet/android/clean/entity/menu/channel/VoiceCallChannel;", "voiceCallChannel", "Lco/ujet/android/clean/entity/menu/channel/ExternalDeflectionLinks;", "externalDeflectionLinks", "Ljava/util/ArrayList;", "Lco/ujet/android/clean/entity/menu/channel/Channel;", "enabledChannels", "<init>", "(Lco/ujet/android/clean/entity/menu/channel/EmailChannel;Lco/ujet/android/clean/entity/menu/channel/ChatChannel;Lco/ujet/android/clean/entity/menu/channel/VideoChannel;Lco/ujet/android/clean/entity/menu/channel/VoiceCallChannel;Lco/ujet/android/clean/entity/menu/channel/ExternalDeflectionLinks;Ljava/util/ArrayList;)V", "Lco/ujet/android/clean/entity/menu/channel/EmailChannel;", "b", "()Lco/ujet/android/clean/entity/menu/channel/EmailChannel;", "Lco/ujet/android/clean/entity/menu/channel/ChatChannel;", "a", "()Lco/ujet/android/clean/entity/menu/channel/ChatChannel;", "Lco/ujet/android/clean/entity/menu/channel/VideoChannel;", "getVideoCallChannel", "()Lco/ujet/android/clean/entity/menu/channel/VideoChannel;", "Lco/ujet/android/clean/entity/menu/channel/VoiceCallChannel;", AnalyticsConstants.ANALYTICS_REQUEST_CONTEXT_DATA_KEY, "()Lco/ujet/android/clean/entity/menu/channel/VoiceCallChannel;", "Lco/ujet/android/clean/entity/menu/channel/ExternalDeflectionLinks;", "getExternalDeflectionLinks", "()Lco/ujet/android/clean/entity/menu/channel/ExternalDeflectionLinks;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nChannels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Channels.kt\nco/ujet/android/clean/entity/menu/Channels\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n1755#2,3:86\n1755#2,3:89\n*S KotlinDebug\n*F\n+ 1 Channels.kt\nco/ujet/android/clean/entity/menu/Channels\n*L\n78#1:86,3\n82#1:89,3\n*E\n"})
public final /* data */ class Channels implements Serializable {

    /* JADX INFO: renamed from: a, reason: from toString */
    public final transient ArrayList enabledChannels;

    @SerializedName("chat")
    private final ChatChannel chatChannel;

    @SerializedName("email")
    private final EmailChannel emailChannel;

    @SerializedName("external_deflection_link")
    private final ExternalDeflectionLinks externalDeflectionLinks;

    @SerializedName("video_call")
    private final VideoChannel videoCallChannel;

    @SerializedName("voice_call")
    private final VoiceCallChannel voiceCallChannel;

    @Keep
    public Channels() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ChatChannel getChatChannel() {
        return this.chatChannel;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final EmailChannel getEmailChannel() {
        return this.emailChannel;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final VoiceCallChannel getVoiceCallChannel() {
        return this.voiceCallChannel;
    }

    public final boolean d() {
        List listListOfNotNull = CollectionsKt.listOfNotNull(new Channel[]{this.emailChannel, this.chatChannel, this.videoCallChannel, this.voiceCallChannel});
        if (!(listListOfNotNull instanceof Collection) || !listListOfNotNull.isEmpty()) {
            Iterator it = listListOfNotNull.iterator();
            while (it.hasNext()) {
                if (((Channel) it.next()).c()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Channels)) {
            return false;
        }
        Channels channels = (Channels) obj;
        return Intrinsics.areEqual(this.emailChannel, channels.emailChannel) && Intrinsics.areEqual(this.chatChannel, channels.chatChannel) && Intrinsics.areEqual(this.videoCallChannel, channels.videoCallChannel) && Intrinsics.areEqual(this.voiceCallChannel, channels.voiceCallChannel) && Intrinsics.areEqual(this.externalDeflectionLinks, channels.externalDeflectionLinks) && Intrinsics.areEqual(this.enabledChannels, channels.enabledChannels);
    }

    public final int hashCode() {
        EmailChannel emailChannel = this.emailChannel;
        int iHashCode = (emailChannel == null ? 0 : emailChannel.hashCode()) * 31;
        ChatChannel chatChannel = this.chatChannel;
        int iHashCode2 = (iHashCode + (chatChannel == null ? 0 : chatChannel.hashCode())) * 31;
        VideoChannel videoChannel = this.videoCallChannel;
        int iHashCode3 = (iHashCode2 + (videoChannel == null ? 0 : videoChannel.hashCode())) * 31;
        VoiceCallChannel voiceCallChannel = this.voiceCallChannel;
        int iHashCode4 = (iHashCode3 + (voiceCallChannel == null ? 0 : voiceCallChannel.hashCode())) * 31;
        ExternalDeflectionLinks externalDeflectionLinks = this.externalDeflectionLinks;
        return this.enabledChannels.hashCode() + ((iHashCode4 + (externalDeflectionLinks != null ? externalDeflectionLinks.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Channels(emailChannel=" + this.emailChannel + ", chatChannel=" + this.chatChannel + ", videoCallChannel=" + this.videoCallChannel + ", voiceCallChannel=" + this.voiceCallChannel + ", externalDeflectionLinks=" + this.externalDeflectionLinks + ", enabledChannels=" + this.enabledChannels + ")";
    }

    @Keep
    public Channels(EmailChannel emailChannel, ChatChannel chatChannel, VideoChannel videoChannel, VoiceCallChannel voiceCallChannel, ExternalDeflectionLinks externalDeflectionLinks, ArrayList<Channel> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "enabledChannels");
        this.emailChannel = emailChannel;
        this.chatChannel = chatChannel;
        this.videoCallChannel = videoChannel;
        this.voiceCallChannel = voiceCallChannel;
        this.externalDeflectionLinks = externalDeflectionLinks;
        this.enabledChannels = arrayList;
    }

    public final ArrayList a(Company company) {
        boolean z;
        List listH;
        if (!this.enabledChannels.isEmpty()) {
            return this.enabledChannels;
        }
        ArrayList arrayList = this.enabledChannels;
        EmailChannel emailChannel = this.emailChannel;
        ListExtensionsKt.a(arrayList, emailChannel != null ? Boolean.valueOf(emailChannel.getIsEnabled()) : null, this.emailChannel);
        ArrayList arrayList2 = this.enabledChannels;
        ChatChannel chatChannel = this.chatChannel;
        Boolean boolValueOf = chatChannel != null ? Boolean.valueOf(chatChannel.getIsEnabled()) : null;
        EntryPointFactory entryPointFactory = EntryPointFactory.INSTANCE;
        Boolean boolValueOf2 = Boolean.valueOf(entryPointFactory.hasChatEntryPoint());
        Boolean bool = Boolean.TRUE;
        boolean z2 = false;
        ListExtensionsKt.a(arrayList2, Boolean.valueOf(Intrinsics.areEqual(boolValueOf, bool) && Intrinsics.areEqual(boolValueOf2, bool)), this.chatChannel);
        VoiceCallChannel voiceCallChannel = this.voiceCallChannel;
        if (voiceCallChannel != null) {
            boolean zHasCallEntryPoint = entryPointFactory.hasCallEntryPoint();
            ListExtensionsKt.a(this.enabledChannels, Boolean.valueOf(Intrinsics.areEqual(voiceCallChannel.getIsScheduleEnabled(), bool) || Intrinsics.areEqual(Boolean.valueOf(zHasCallEntryPoint ^ true), bool)), new ScheduledCallChannel(voiceCallChannel, voiceCallChannel.getDeflectionType()));
            ListExtensionsKt.a(this.enabledChannels, Boolean.valueOf(Intrinsics.areEqual(voiceCallChannel.getIsInstantEnabled(), bool) && Intrinsics.areEqual(Boolean.valueOf(zHasCallEntryPoint), bool)), new InstantCallChannel(voiceCallChannel));
            PstnCallChannel pstnCallChannel = new PstnCallChannel(voiceCallChannel);
            if (!zHasCallEntryPoint) {
                pstnCallChannel.a(company != null && company.l());
            }
            ListExtensionsKt.a(this.enabledChannels, Boolean.valueOf(voiceCallChannel.l() || !zHasCallEntryPoint), pstnCallChannel);
            ListExtensionsKt.a(this.enabledChannels, Boolean.valueOf(voiceCallChannel.n() && zHasCallEntryPoint), new VoicemailChannel(voiceCallChannel));
        }
        ArrayList arrayList3 = this.enabledChannels;
        VideoChannel videoChannel = this.videoCallChannel;
        ListExtensionsKt.a(arrayList3, videoChannel != null ? Boolean.valueOf(videoChannel.getIsEnabled()) : null, this.videoCallChannel);
        ExternalDeflectionLinks externalDeflectionLinks = this.externalDeflectionLinks;
        Boolean boolValueOf3 = externalDeflectionLinks != null ? Boolean.valueOf(externalDeflectionLinks.getIsEnabled()) : null;
        ExternalDeflectionLinks externalDeflectionLinks2 = this.externalDeflectionLinks;
        if (externalDeflectionLinks2 != null && (listH = externalDeflectionLinks2.h()) != null && !listH.isEmpty()) {
            Iterator it = listH.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (((ExternalDeflectionLink) it.next()).getEnabled()) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        Boolean boolValueOf4 = Boolean.valueOf(z);
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(boolValueOf3, bool2) && Intrinsics.areEqual(boolValueOf4, bool2)) {
            z2 = true;
        }
        ListExtensionsKt.a(this.enabledChannels, Boolean.valueOf(z2), this.externalDeflectionLinks);
        return this.enabledChannels;
    }

    public /* synthetic */ Channels(EmailChannel emailChannel, ChatChannel chatChannel, VideoChannel videoChannel, VoiceCallChannel voiceCallChannel, ExternalDeflectionLinks externalDeflectionLinks, ArrayList arrayList, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : emailChannel, (i & 2) != 0 ? null : chatChannel, (i & 4) != 0 ? null : videoChannel, (i & 8) != 0 ? null : voiceCallChannel, (i & 16) != 0 ? null : externalDeflectionLinks, (i & 32) != 0 ? new ArrayList() : arrayList);
    }
}
