package p335z8;

import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.a;

/* JADX INFO: renamed from: z8.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JoinGroupIdAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lz8/y;", "Lv8/a;", "<init>", "()V", "a", "Lz8/y$a;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC5820y implements a {

    /* JADX INFO: renamed from: z8.y$a, reason: from toString */
    /* JADX INFO: compiled from: JoinGroupIdAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0005¨\u0006\u0015"}, d2 = {"Lz8/y$a;", "Lz8/y;", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "invitedExperienceShareGroup", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "()Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "setInvitedExperienceShareGroup", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PartyGroupGot extends AbstractC5820y {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private PartyGroup invitedExperienceShareGroup;

        /* JADX WARN: Multi-variable type inference failed */
        public PartyGroupGot() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PartyGroup getInvitedExperienceShareGroup() {
            return this.invitedExperienceShareGroup;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PartyGroupGot) && C4448t.a(this.invitedExperienceShareGroup, ((PartyGroupGot) other).invitedExperienceShareGroup);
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

        public /* synthetic */ PartyGroupGot(PartyGroup partyGroup, int i10, C4440k c4440k) {
            this((i10 & 1) != 0 ? null : partyGroup);
        }

        public PartyGroupGot(PartyGroup partyGroup) {
            super(null);
            this.invitedExperienceShareGroup = partyGroup;
        }
    }

    public /* synthetic */ AbstractC5820y(C4440k c4440k) {
        this();
    }

    private AbstractC5820y() {
    }
}
