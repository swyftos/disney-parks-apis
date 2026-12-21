package co.ujet.android.clean.entity.psa;

import androidx.annotation.Keep;
import co.ujet.android.clean.entity.menu.Channels;
import co.ujet.android.clean.entity.menu.Menu;
import co.ujet.android.clean.entity.menu.channel.Channel;
import co.ujet.android.clean.entity.menu.channel.ChatChannel;
import co.ujet.android.clean.entity.menu.channel.EmailChannel;
import co.ujet.android.clean.entity.menu.channel.InstantCallChannel;
import co.ujet.android.clean.entity.menu.channel.VoiceCallChannel;
import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011¨\u0006\u0016"}, d2 = {"Lco/ujet/android/clean/entity/psa/PreSessionSmartActionSetting;", "Ljava/io/Serializable;", "", "skipEnabled", "Lco/ujet/android/clean/entity/psa/PreSessionSmartActionStatus;", "verification", "photo", AssuranceConstants.ControlType.SCREENSHOT, "video", MessagingConstants.ContentCard.UIKeys.TEXT, "<init>", "(Ljava/lang/Boolean;Lco/ujet/android/clean/entity/psa/PreSessionSmartActionStatus;Lco/ujet/android/clean/entity/psa/PreSessionSmartActionStatus;Lco/ujet/android/clean/entity/psa/PreSessionSmartActionStatus;Lco/ujet/android/clean/entity/psa/PreSessionSmartActionStatus;Lco/ujet/android/clean/entity/psa/PreSessionSmartActionStatus;)V", "Ljava/lang/Boolean;", "getSkipEnabled", "()Ljava/lang/Boolean;", "Lco/ujet/android/clean/entity/psa/PreSessionSmartActionStatus;", AnalyticsConstants.ANALYTICS_REQUEST_CONTEXT_DATA_KEY, "()Lco/ujet/android/clean/entity/psa/PreSessionSmartActionStatus;", "a", "getScreenshot", "d", "b", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nPreSessionSmartActionSetting.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreSessionSmartActionSetting.kt\nco/ujet/android/clean/entity/psa/PreSessionSmartActionSetting\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n1755#2,3:50\n*S KotlinDebug\n*F\n+ 1 PreSessionSmartActionSetting.kt\nco/ujet/android/clean/entity/psa/PreSessionSmartActionSetting\n*L\n43#1:50,3\n*E\n"})
public final /* data */ class PreSessionSmartActionSetting implements Serializable {

    @SerializedName("photo")
    private final PreSessionSmartActionStatus photo;

    @SerializedName(AssuranceConstants.ControlType.SCREENSHOT)
    private final PreSessionSmartActionStatus screenshot;

    @SerializedName("skip_enabled")
    private final Boolean skipEnabled;

    @SerializedName(MessagingConstants.ContentCard.UIKeys.TEXT)
    private final PreSessionSmartActionStatus text;

    @SerializedName("verification")
    private final PreSessionSmartActionStatus verification;

    @SerializedName("video")
    private final PreSessionSmartActionStatus video;

    @Keep
    public PreSessionSmartActionSetting() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final PreSessionSmartActionStatus getPhoto() {
        return this.photo;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final PreSessionSmartActionStatus getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final PreSessionSmartActionStatus getVerification() {
        return this.verification;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final PreSessionSmartActionStatus getVideo() {
        return this.video;
    }

    public final boolean e() {
        return Intrinsics.areEqual(this.skipEnabled, Boolean.TRUE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreSessionSmartActionSetting)) {
            return false;
        }
        PreSessionSmartActionSetting preSessionSmartActionSetting = (PreSessionSmartActionSetting) obj;
        return Intrinsics.areEqual(this.skipEnabled, preSessionSmartActionSetting.skipEnabled) && Intrinsics.areEqual(this.verification, preSessionSmartActionSetting.verification) && Intrinsics.areEqual(this.photo, preSessionSmartActionSetting.photo) && Intrinsics.areEqual(this.screenshot, preSessionSmartActionSetting.screenshot) && Intrinsics.areEqual(this.video, preSessionSmartActionSetting.video) && Intrinsics.areEqual(this.text, preSessionSmartActionSetting.text);
    }

    public final int hashCode() {
        Boolean bool = this.skipEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        PreSessionSmartActionStatus preSessionSmartActionStatus = this.verification;
        int iHashCode2 = (iHashCode + (preSessionSmartActionStatus == null ? 0 : preSessionSmartActionStatus.hashCode())) * 31;
        PreSessionSmartActionStatus preSessionSmartActionStatus2 = this.photo;
        int iHashCode3 = (iHashCode2 + (preSessionSmartActionStatus2 == null ? 0 : preSessionSmartActionStatus2.hashCode())) * 31;
        PreSessionSmartActionStatus preSessionSmartActionStatus3 = this.screenshot;
        int iHashCode4 = (iHashCode3 + (preSessionSmartActionStatus3 == null ? 0 : preSessionSmartActionStatus3.hashCode())) * 31;
        PreSessionSmartActionStatus preSessionSmartActionStatus4 = this.video;
        int iHashCode5 = (iHashCode4 + (preSessionSmartActionStatus4 == null ? 0 : preSessionSmartActionStatus4.hashCode())) * 31;
        PreSessionSmartActionStatus preSessionSmartActionStatus5 = this.text;
        return iHashCode5 + (preSessionSmartActionStatus5 != null ? preSessionSmartActionStatus5.hashCode() : 0);
    }

    public final String toString() {
        return "PreSessionSmartActionSetting(skipEnabled=" + this.skipEnabled + ", verification=" + this.verification + ", photo=" + this.photo + ", screenshot=" + this.screenshot + ", video=" + this.video + ", text=" + this.text + ")";
    }

    @Keep
    public PreSessionSmartActionSetting(Boolean bool, PreSessionSmartActionStatus preSessionSmartActionStatus, PreSessionSmartActionStatus preSessionSmartActionStatus2, PreSessionSmartActionStatus preSessionSmartActionStatus3, PreSessionSmartActionStatus preSessionSmartActionStatus4, PreSessionSmartActionStatus preSessionSmartActionStatus5) {
        this.skipEnabled = bool;
        this.verification = preSessionSmartActionStatus;
        this.photo = preSessionSmartActionStatus2;
        this.screenshot = preSessionSmartActionStatus3;
        this.video = preSessionSmartActionStatus4;
        this.text = preSessionSmartActionStatus5;
    }

    public final boolean a(Menu menu, Channel channel) {
        Channels channels;
        EmailChannel emailChannelB;
        Channels channels2;
        ChatChannel chatChannelA;
        boolean z;
        Channels channels3;
        VoiceCallChannel voiceCallChannelC;
        Intrinsics.checkNotNullParameter(menu, "selectedMenu");
        boolean z2 = !(channel instanceof VoiceCallChannel ? true : channel instanceof InstantCallChannel) ? !(channel instanceof ChatChannel) ? !(!(channel instanceof EmailChannel) || (channels = menu.getChannels()) == null || (emailChannelB = channels.getEmailChannel()) == null || emailChannelB.getIsPsaEnabled()) : !((channels2 = menu.getChannels()) == null || (chatChannelA = channels2.getChatChannel()) == null || chatChannelA.getIsPsaEnabled()) : (channels3 = menu.getChannels()) == null || (voiceCallChannelC = channels3.getVoiceCallChannel()) == null || voiceCallChannelC.getIsPsaEnabled();
        List listListOf = CollectionsKt.listOf(new PreSessionSmartActionStatus[]{this.verification, this.photo, this.video, this.text});
        if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
            Iterator it = listListOf.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                PreSessionSmartActionStatus preSessionSmartActionStatus = (PreSessionSmartActionStatus) it.next();
                if (preSessionSmartActionStatus != null && Intrinsics.areEqual(preSessionSmartActionStatus.getEnabled(), Boolean.TRUE)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        return !z2 && z;
    }

    public /* synthetic */ PreSessionSmartActionSetting(Boolean bool, PreSessionSmartActionStatus preSessionSmartActionStatus, PreSessionSmartActionStatus preSessionSmartActionStatus2, PreSessionSmartActionStatus preSessionSmartActionStatus3, PreSessionSmartActionStatus preSessionSmartActionStatus4, PreSessionSmartActionStatus preSessionSmartActionStatus5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : preSessionSmartActionStatus, (i & 4) != 0 ? null : preSessionSmartActionStatus2, (i & 8) != 0 ? null : preSessionSmartActionStatus3, (i & 16) != 0 ? null : preSessionSmartActionStatus4, (i & 32) != 0 ? null : preSessionSmartActionStatus5);
    }
}
