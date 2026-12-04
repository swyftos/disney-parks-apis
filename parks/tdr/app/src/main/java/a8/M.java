package A8;

import jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: NotificationSettingsScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"LA8/M;", "Lw8/a;", "<init>", "()V", "c", "b", "a", "LA8/M$a;", "LA8/M$b;", "LA8/M$c;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class M implements p066w8.a {

    /* JADX INFO: compiled from: NotificationSettingsScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/M$a;", "LA8/M;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends M {
        public static final a a = new a();

        private a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.M$b, reason: from toString */
    /* JADX INFO: compiled from: NotificationSettingsScreenAction.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"LA8/M$b;", "LA8/M;", "", "isSucceeded", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class OptInPreferenceUpdated extends M {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final boolean isSucceeded;

        public OptInPreferenceUpdated(boolean z) {
            super(null);
            this.isSucceeded = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getIsSucceeded() {
            return this.isSucceeded;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OptInPreferenceUpdated) && this.isSucceeded == ((OptInPreferenceUpdated) other).isSucceeded;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isSucceeded);
        }

        public String toString() {
            return "OptInPreferenceUpdated(isSucceeded=" + this.isSucceeded + ")";
        }
    }

    /* JADX INFO: renamed from: A8.M$c, reason: from toString */
    /* JADX INFO: compiled from: NotificationSettingsScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/M$c;", "LA8/M;", "Ljp/tokyodisneyresort/portalapp/domain/realm/RadioNodeTokenRealmObject;", "radioNodeTokenData", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/realm/RadioNodeTokenRealmObject;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/realm/RadioNodeTokenRealmObject;", "()Ljp/tokyodisneyresort/portalapp/domain/realm/RadioNodeTokenRealmObject;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class RadioNodeTokenGot extends M {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final RadioNodeTokenRealmObject radioNodeTokenData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RadioNodeTokenGot(RadioNodeTokenRealmObject radioNodeTokenData) {
            super(null);
            C1346t.f(radioNodeTokenData, "radioNodeTokenData");
            this.radioNodeTokenData = radioNodeTokenData;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final RadioNodeTokenRealmObject getRadioNodeTokenData() {
            return this.radioNodeTokenData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RadioNodeTokenGot) && C1346t.a(this.radioNodeTokenData, ((RadioNodeTokenGot) other).radioNodeTokenData);
        }

        public int hashCode() {
            return this.radioNodeTokenData.hashCode();
        }

        public String toString() {
            return "RadioNodeTokenGot(radioNodeTokenData=" + this.radioNodeTokenData + ")";
        }
    }

    public /* synthetic */ M(C1338k c1338k) {
        this();
    }

    private M() {
    }
}
