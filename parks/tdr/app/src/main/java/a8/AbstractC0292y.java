package A8;

import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: A8.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JoinGroupIdAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"LA8/y;", "Lw8/a;", "<init>", "()V", "a", "LA8/y$a;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class AbstractC0292y implements p066w8.a {

    /* JADX INFO: renamed from: A8.y$a, reason: from toString */
    /* JADX INFO: compiled from: JoinGroupIdAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0005¨\u0006\u0015"}, d2 = {"LA8/y$a;", "LA8/y;", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "invitedExperienceShareGroup", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "()Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "setInvitedExperienceShareGroup", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PartyGroupGot extends AbstractC0292y {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private PartyGroup invitedExperienceShareGroup;

        /* JADX WARN: Illegal instructions before constructor call */
        public PartyGroupGot() {
            PartyGroup partyGroup = null;
            this(partyGroup, 1, partyGroup);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PartyGroup getInvitedExperienceShareGroup() {
            return this.invitedExperienceShareGroup;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PartyGroupGot) && C1346t.a(this.invitedExperienceShareGroup, ((PartyGroupGot) other).invitedExperienceShareGroup);
        }

        public int hashCode() {
            PartyGroup partyGroup = this.invitedExperienceShareGroup;
            if (partyGroup == null) {
                return 0;
            }
            return partyGroup.hashCode();
        }

        public String toString() {
            return "PartyGroupGot(invitedExperienceShareGroup=" + this.invitedExperienceShareGroup + ")";
        }

        public /* synthetic */ PartyGroupGot(PartyGroup partyGroup, int i, C1338k c1338k) {
            this((i & 1) != 0 ? null : partyGroup);
        }

        public PartyGroupGot(PartyGroup partyGroup) {
            super(null);
            this.invitedExperienceShareGroup = partyGroup;
        }
    }

    public /* synthetic */ AbstractC0292y(C1338k c1338k) {
        this();
    }

    private AbstractC0292y() {
    }
}
