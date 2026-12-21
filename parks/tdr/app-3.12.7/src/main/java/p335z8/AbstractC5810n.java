package p335z8;

import Z8.J;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupInvitationResponse;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.a;

/* JADX INFO: renamed from: z8.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExperienceShareScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\r\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\r\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, d2 = {"Lz8/n;", "Lv8/a;", "<init>", "()V", "m", "f", "l", "e", "b", "c", "a", "d", "k", "j", "g", "h", "i", "Lz8/n$a;", "Lz8/n$b;", "Lz8/n$c;", "Lz8/n$d;", "Lz8/n$e;", "Lz8/n$f;", "Lz8/n$g;", "Lz8/n$h;", "Lz8/n$i;", "Lz8/n$j;", "Lz8/n$k;", "Lz8/n$l;", "Lz8/n$m;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC5810n implements a {

    /* JADX INFO: renamed from: z8.n$a, reason: from toString */
    /* JADX INFO: compiled from: ExperienceShareScreenAction.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lz8/n$a;", "Lz8/n;", "", "isSucceeded", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ExperienceShareGroupDissolveRequested extends AbstractC5810n {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isSucceeded;

        public ExperienceShareGroupDissolveRequested(boolean z10) {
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
            return (other instanceof ExperienceShareGroupDissolveRequested) && this.isSucceeded == ((ExperienceShareGroupDissolveRequested) other).isSucceeded;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isSucceeded);
        }

        public String toString() {
            return "ExperienceShareGroupDissolveRequested(isSucceeded=" + this.isSucceeded + ")";
        }
    }

    /* JADX INFO: renamed from: z8.n$b, reason: from toString */
    /* JADX INFO: compiled from: ExperienceShareScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/n$b;", "Lz8/n;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupInvitationResponse;", "experienceShareGroupInviteResponse", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupInvitationResponse;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupInvitationResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupInvitationResponse;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ExperienceShareGroupInviteRequested extends AbstractC5810n {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final PartyGroupInvitationResponse experienceShareGroupInviteResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExperienceShareGroupInviteRequested(PartyGroupInvitationResponse experienceShareGroupInviteResponse) {
            super(null);
            C4448t.f(experienceShareGroupInviteResponse, "experienceShareGroupInviteResponse");
            this.experienceShareGroupInviteResponse = experienceShareGroupInviteResponse;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PartyGroupInvitationResponse getExperienceShareGroupInviteResponse() {
            return this.experienceShareGroupInviteResponse;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExperienceShareGroupInviteRequested) && C4448t.a(this.experienceShareGroupInviteResponse, ((ExperienceShareGroupInviteRequested) other).experienceShareGroupInviteResponse);
        }

        public int hashCode() {
            return this.experienceShareGroupInviteResponse.hashCode();
        }

        public String toString() {
            return "ExperienceShareGroupInviteRequested(experienceShareGroupInviteResponse=" + this.experienceShareGroupInviteResponse + ")";
        }
    }

    /* JADX INFO: renamed from: z8.n$c, reason: from toString */
    /* JADX INFO: compiled from: ExperienceShareScreenAction.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lz8/n$c;", "Lz8/n;", "", "isSucceeded", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ExperienceShareGroupLeaveRequested extends AbstractC5810n {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isSucceeded;

        public ExperienceShareGroupLeaveRequested(boolean z10) {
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
            return (other instanceof ExperienceShareGroupLeaveRequested) && this.isSucceeded == ((ExperienceShareGroupLeaveRequested) other).isSucceeded;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isSucceeded);
        }

        public String toString() {
            return "ExperienceShareGroupLeaveRequested(isSucceeded=" + this.isSucceeded + ")";
        }
    }

    /* JADX INFO: renamed from: z8.n$d, reason: from toString */
    /* JADX INFO: compiled from: ExperienceShareScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/n$d;", "Lz8/n;", "LZ8/J;", "mode", "<init>", "(LZ8/J;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LZ8/J;", "()LZ8/J;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ExperienceShareGroupMemberListModeChanged extends AbstractC5810n {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final J mode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExperienceShareGroupMemberListModeChanged(J mode) {
            super(null);
            C4448t.f(mode, "mode");
            this.mode = mode;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final J getMode() {
            return this.mode;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExperienceShareGroupMemberListModeChanged) && this.mode == ((ExperienceShareGroupMemberListModeChanged) other).mode;
        }

        public int hashCode() {
            return this.mode.hashCode();
        }

        public String toString() {
            return "ExperienceShareGroupMemberListModeChanged(mode=" + this.mode + ")";
        }
    }

    /* JADX INFO: renamed from: z8.n$e, reason: from toString */
    /* JADX INFO: compiled from: ExperienceShareScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/n$e;", "Lz8/n;", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "experienceShareGroupRegisteredGroup", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "()Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ExperienceShareGroupRegisterRequested extends AbstractC5810n {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final PartyGroup experienceShareGroupRegisteredGroup;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExperienceShareGroupRegisterRequested(PartyGroup experienceShareGroupRegisteredGroup) {
            super(null);
            C4448t.f(experienceShareGroupRegisteredGroup, "experienceShareGroupRegisteredGroup");
            this.experienceShareGroupRegisteredGroup = experienceShareGroupRegisteredGroup;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PartyGroup getExperienceShareGroupRegisteredGroup() {
            return this.experienceShareGroupRegisteredGroup;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExperienceShareGroupRegisterRequested) && C4448t.a(this.experienceShareGroupRegisteredGroup, ((ExperienceShareGroupRegisterRequested) other).experienceShareGroupRegisteredGroup);
        }

        public int hashCode() {
            return this.experienceShareGroupRegisteredGroup.hashCode();
        }

        public String toString() {
            return "ExperienceShareGroupRegisterRequested(experienceShareGroupRegisteredGroup=" + this.experienceShareGroupRegisteredGroup + ")";
        }
    }

    /* JADX INFO: renamed from: z8.n$f, reason: from toString */
    /* JADX INFO: compiled from: ExperienceShareScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lz8/n$f;", "Lz8/n;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "experienceShareGroups", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ExperienceShareGroupsRequested extends AbstractC5810n {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<PartyGroup> experienceShareGroups;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ExperienceShareGroupsRequested(List<? extends PartyGroup> experienceShareGroups) {
            super(null);
            C4448t.f(experienceShareGroups, "experienceShareGroups");
            this.experienceShareGroups = experienceShareGroups;
        }

        public final List<PartyGroup> a() {
            return this.experienceShareGroups;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExperienceShareGroupsRequested) && C4448t.a(this.experienceShareGroups, ((ExperienceShareGroupsRequested) other).experienceShareGroups);
        }

        public int hashCode() {
            return this.experienceShareGroups.hashCode();
        }

        public String toString() {
            return "ExperienceShareGroupsRequested(experienceShareGroups=" + this.experienceShareGroups + ")";
        }
    }

    /* JADX INFO: renamed from: z8.n$g, reason: from toString */
    /* JADX INFO: compiled from: ExperienceShareScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/n$g;", "Lz8/n;", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "onlineCheckInGroup", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "()Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OnlineCheckInGroupGot extends AbstractC5810n {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final OnlineCheckinGroup onlineCheckInGroup;

        public OnlineCheckInGroupGot(OnlineCheckinGroup onlineCheckinGroup) {
            super(null);
            this.onlineCheckInGroup = onlineCheckinGroup;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final OnlineCheckinGroup getOnlineCheckInGroup() {
            return this.onlineCheckInGroup;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnlineCheckInGroupGot) && C4448t.a(this.onlineCheckInGroup, ((OnlineCheckInGroupGot) other).onlineCheckInGroup);
        }

        public int hashCode() {
            OnlineCheckinGroup onlineCheckinGroup = this.onlineCheckInGroup;
            if (onlineCheckinGroup == null) {
                return 0;
            }
            return onlineCheckinGroup.hashCode();
        }

        public String toString() {
            return "OnlineCheckInGroupGot(onlineCheckInGroup=" + this.onlineCheckInGroup + ")";
        }
    }

    /* JADX INFO: renamed from: z8.n$h, reason: from toString */
    /* JADX INFO: compiled from: ExperienceShareScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/n$h;", "Lz8/n;", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "onlineCheckInGroup", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "()Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OnlineCheckInGroupMembersUpdateRequested extends AbstractC5810n {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final OnlineCheckinGroup onlineCheckInGroup;

        public OnlineCheckInGroupMembersUpdateRequested(OnlineCheckinGroup onlineCheckinGroup) {
            super(null);
            this.onlineCheckInGroup = onlineCheckinGroup;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final OnlineCheckinGroup getOnlineCheckInGroup() {
            return this.onlineCheckInGroup;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnlineCheckInGroupMembersUpdateRequested) && C4448t.a(this.onlineCheckInGroup, ((OnlineCheckInGroupMembersUpdateRequested) other).onlineCheckInGroup);
        }

        public int hashCode() {
            OnlineCheckinGroup onlineCheckinGroup = this.onlineCheckInGroup;
            if (onlineCheckinGroup == null) {
                return 0;
            }
            return onlineCheckinGroup.hashCode();
        }

        public String toString() {
            return "OnlineCheckInGroupMembersUpdateRequested(onlineCheckInGroup=" + this.onlineCheckInGroup + ")";
        }
    }

    /* JADX INFO: renamed from: z8.n$i, reason: from toString */
    /* JADX INFO: compiled from: ExperienceShareScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lz8/n$i;", "Lz8/n;", "", "reservationNumber", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ReservationNumberSaved extends AbstractC5810n {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String reservationNumber;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReservationNumberSaved(String reservationNumber) {
            super(null);
            C4448t.f(reservationNumber, "reservationNumber");
            this.reservationNumber = reservationNumber;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getReservationNumber() {
            return this.reservationNumber;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReservationNumberSaved) && C4448t.a(this.reservationNumber, ((ReservationNumberSaved) other).reservationNumber);
        }

        public int hashCode() {
            return this.reservationNumber.hashCode();
        }

        public String toString() {
            return "ReservationNumberSaved(reservationNumber=" + this.reservationNumber + ")";
        }
    }

    /* JADX INFO: renamed from: z8.n$j, reason: from toString */
    /* JADX INFO: compiled from: ExperienceShareScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/n$j;", "Lz8/n;", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "smartKey", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "()Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SmartKeyGot extends AbstractC5810n {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final SmartKeyRealmObject smartKey;

        public SmartKeyGot(SmartKeyRealmObject smartKeyRealmObject) {
            super(null);
            this.smartKey = smartKeyRealmObject;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SmartKeyRealmObject getSmartKey() {
            return this.smartKey;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SmartKeyGot) && C4448t.a(this.smartKey, ((SmartKeyGot) other).smartKey);
        }

        public int hashCode() {
            SmartKeyRealmObject smartKeyRealmObject = this.smartKey;
            if (smartKeyRealmObject == null) {
                return 0;
            }
            return smartKeyRealmObject.hashCode();
        }

        public String toString() {
            return "SmartKeyGot(smartKey=" + this.smartKey + ")";
        }
    }

    /* JADX INFO: renamed from: z8.n$k, reason: from toString */
    /* JADX INFO: compiled from: ExperienceShareScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lz8/n$k;", "Lz8/n;", "", "smartKeyId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SmartKeyIdSaved extends AbstractC5810n {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String smartKeyId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SmartKeyIdSaved(String smartKeyId) {
            super(null);
            C4448t.f(smartKeyId, "smartKeyId");
            this.smartKeyId = smartKeyId;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getSmartKeyId() {
            return this.smartKeyId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SmartKeyIdSaved) && C4448t.a(this.smartKeyId, ((SmartKeyIdSaved) other).smartKeyId);
        }

        public int hashCode() {
            return this.smartKeyId.hashCode();
        }

        public String toString() {
            return "SmartKeyIdSaved(smartKeyId=" + this.smartKeyId + ")";
        }
    }

    /* JADX INFO: renamed from: z8.n$l, reason: from toString */
    /* JADX INFO: compiled from: ExperienceShareScreenAction.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001f\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, d2 = {"Lz8/n$l;", "Lz8/n;", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "group", "Ljava/lang/Exception;", "Lkotlin/Exception;", "requestExperienceShareGroupsException", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;Ljava/lang/Exception;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "()Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "b", "Ljava/lang/Exception;", "()Ljava/lang/Exception;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SpecificDateExperienceShareGroupRequestedAndGot extends AbstractC5810n {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final PartyGroup group;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final Exception requestExperienceShareGroupsException;

        public SpecificDateExperienceShareGroupRequestedAndGot(PartyGroup partyGroup, Exception exc) {
            super(null);
            this.group = partyGroup;
            this.requestExperienceShareGroupsException = exc;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PartyGroup getGroup() {
            return this.group;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Exception getRequestExperienceShareGroupsException() {
            return this.requestExperienceShareGroupsException;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SpecificDateExperienceShareGroupRequestedAndGot)) {
                return false;
            }
            SpecificDateExperienceShareGroupRequestedAndGot specificDateExperienceShareGroupRequestedAndGot = (SpecificDateExperienceShareGroupRequestedAndGot) other;
            return C4448t.a(this.group, specificDateExperienceShareGroupRequestedAndGot.group) && C4448t.a(this.requestExperienceShareGroupsException, specificDateExperienceShareGroupRequestedAndGot.requestExperienceShareGroupsException);
        }

        public int hashCode() {
            PartyGroup partyGroup = this.group;
            int iHashCode = (partyGroup == null ? 0 : partyGroup.hashCode()) * 31;
            Exception exc = this.requestExperienceShareGroupsException;
            return iHashCode + (exc != null ? exc.hashCode() : 0);
        }

        public String toString() {
            return "SpecificDateExperienceShareGroupRequestedAndGot(group=" + this.group + ", requestExperienceShareGroupsException=" + this.requestExperienceShareGroupsException + ")";
        }
    }

    /* JADX INFO: renamed from: z8.n$m, reason: from toString */
    /* JADX INFO: compiled from: ExperienceShareScreenAction.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lz8/n$m;", "Lz8/n;", "", "isGroupDissolve", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TicketAndHistoriesUpdated extends AbstractC5810n {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isGroupDissolve;

        public TicketAndHistoriesUpdated(boolean z10) {
            super(null);
            this.isGroupDissolve = z10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getIsGroupDissolve() {
            return this.isGroupDissolve;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TicketAndHistoriesUpdated) && this.isGroupDissolve == ((TicketAndHistoriesUpdated) other).isGroupDissolve;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isGroupDissolve);
        }

        public String toString() {
            return "TicketAndHistoriesUpdated(isGroupDissolve=" + this.isGroupDissolve + ")";
        }
    }

    public /* synthetic */ AbstractC5810n(C4440k c4440k) {
        this();
    }

    private AbstractC5810n() {
    }
}
