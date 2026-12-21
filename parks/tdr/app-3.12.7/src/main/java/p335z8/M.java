package p335z8;

import jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: NotificationSettingsScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lz8/M;", "Lv8/a;", "<init>", "()V", "c", "b", "a", "Lz8/M$a;", "Lz8/M$b;", "Lz8/M$c;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class M implements p283v8.a {

    /* JADX INFO: compiled from: NotificationSettingsScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz8/M$a;", "Lz8/M;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends M {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f61441a = new a();

        private a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: z8.M$b, reason: from toString */
    /* JADX INFO: compiled from: NotificationSettingsScreenAction.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lz8/M$b;", "Lz8/M;", "", "isSucceeded", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OptInPreferenceUpdated extends M {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isSucceeded;

        public OptInPreferenceUpdated(boolean z10) {
            super(null);
            this.isSucceeded = z10;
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

    /* JADX INFO: renamed from: z8.M$c, reason: from toString */
    /* JADX INFO: compiled from: NotificationSettingsScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/M$c;", "Lz8/M;", "Ljp/tokyodisneyresort/portalapp/domain/realm/RadioNodeTokenRealmObject;", "radioNodeTokenData", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/realm/RadioNodeTokenRealmObject;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/realm/RadioNodeTokenRealmObject;", "()Ljp/tokyodisneyresort/portalapp/domain/realm/RadioNodeTokenRealmObject;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RadioNodeTokenGot extends M {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final RadioNodeTokenRealmObject radioNodeTokenData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RadioNodeTokenGot(RadioNodeTokenRealmObject radioNodeTokenData) {
            super(null);
            C4448t.f(radioNodeTokenData, "radioNodeTokenData");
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
            return (other instanceof RadioNodeTokenGot) && C4448t.a(this.radioNodeTokenData, ((RadioNodeTokenGot) other).radioNodeTokenData);
        }

        public int hashCode() {
            return this.radioNodeTokenData.hashCode();
        }

        public String toString() {
            return "RadioNodeTokenGot(radioNodeTokenData=" + this.radioNodeTokenData + ")";
        }
    }

    public /* synthetic */ M(C4440k c4440k) {
        this();
    }

    private M() {
    }
}
