package co.ujet.android.clean.entity.menu.channel;

import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0010\b&\u0018\u00002\u00020\u0001:\u0001\u001fB\t\b\u0017¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0005R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u000bR$\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t8\u0006@BX\u0087\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u000b\u001a\u0004\b\u001a\u0010\rR(\u0010\u001b\u001a\u0004\u0018\u00010\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00108\u0006@BX\u0087\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u000e\u0010\u0014R\"\u0010\u001c\u001a\u00020\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000f¨\u0006 "}, d2 = {"Lco/ujet/android/clean/entity/menu/channel/Channel;", "", "<init>", "()V", "channel", "(Lco/ujet/android/clean/entity/menu/channel/Channel;)V", "", "menuId", "Ljava/lang/Integer;", "", "isEnabled", "Z", "d", "()Z", "a", "(Z)V", "", "subtitle", "Ljava/lang/String;", "getSubtitle", "()Ljava/lang/String;", "setSubtitle", "(Ljava/lang/String;)V", "isDeflected", "<set-?>", "isPsaEnabled", "f", "deflectionReason", "virtualAgentAvailable", "b", "setVirtualAgentAvailable", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public abstract class Channel {

    @SerializedName("deflected_reason")
    private String deflectionReason;

    @SerializedName("deflected")
    private boolean isDeflected;

    @SerializedName("enabled")
    private boolean isEnabled;

    @SerializedName("pre_session_smart_action")
    private boolean isPsaEnabled;

    @SerializedName("menu_id")
    private Integer menuId;

    @SerializedName("subtitle")
    private String subtitle;

    @SerializedName("virtual_agent_available")
    private boolean virtualAgentAvailable;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/clean/entity/menu/channel/Channel$Companion;", "", "", "DEFLECTION_REASON_AFTER_HOURS", "Ljava/lang/String;", "DEFLECTION_REASON_OVER_CAPACITY", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new Companion(null);
    }

    @Keep
    public Channel() {
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDeflectionReason() {
        return this.deflectionReason;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getVirtualAgentAvailable() {
        return this.virtualAgentAvailable;
    }

    public final boolean c() {
        return this.isDeflected && Intrinsics.areEqual("after_hours", this.deflectionReason);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public boolean getIsEnabled() {
        return this.isEnabled;
    }

    public final boolean e() {
        return this.isDeflected && Intrinsics.areEqual("over_capacity", this.deflectionReason);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsPsaEnabled() {
        return this.isPsaEnabled;
    }

    public Channel(Channel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.menuId = channel.menuId;
        a(channel.getIsEnabled());
        this.subtitle = channel.subtitle;
        this.isDeflected = channel.isDeflected;
        this.deflectionReason = channel.deflectionReason;
        this.isPsaEnabled = channel.isPsaEnabled;
        this.virtualAgentAvailable = channel.virtualAgentAvailable;
    }

    public void a(boolean z) {
        this.isEnabled = z;
    }
}
