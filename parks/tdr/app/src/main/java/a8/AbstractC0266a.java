package A8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Avatar;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: A8.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AvatarSelectScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"LA8/a;", "Lw8/a;", "<init>", "()V", "e", "b", "a", "c", "d", "LA8/a$a;", "LA8/a$b;", "LA8/a$c;", "LA8/a$d;", "LA8/a$e;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class AbstractC0266a implements p066w8.a {

    /* JADX INFO: renamed from: A8.a$a, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: AvatarSelectScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LA8/a$a;", "LA8/a;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Avatar;", "avatarList", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class AvatarListGot extends AbstractC0266a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<Avatar> avatarList;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AvatarListGot(List<? extends Avatar> avatarList) {
            super(null);
            C1346t.f(avatarList, "avatarList");
            this.avatarList = avatarList;
        }

        public final List<Avatar> a() {
            return this.avatarList;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AvatarListGot) && C1346t.a(this.avatarList, ((AvatarListGot) other).avatarList);
        }

        public int hashCode() {
            return this.avatarList.hashCode();
        }

        public String toString() {
            return "AvatarListGot(avatarList=" + this.avatarList + ")";
        }
    }

    /* JADX INFO: renamed from: A8.a$b, reason: from toString */
    /* JADX INFO: compiled from: AvatarSelectScreenAction.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"LA8/a$b;", "LA8/a;", "", "isSucceededAvatarListRequest", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class IsSucceededAvatarListRequest extends AbstractC0266a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final boolean isSucceededAvatarListRequest;

        public IsSucceededAvatarListRequest(boolean z) {
            super(null);
            this.isSucceededAvatarListRequest = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getIsSucceededAvatarListRequest() {
            return this.isSucceededAvatarListRequest;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IsSucceededAvatarListRequest) && this.isSucceededAvatarListRequest == ((IsSucceededAvatarListRequest) other).isSucceededAvatarListRequest;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isSucceededAvatarListRequest);
        }

        public String toString() {
            return "IsSucceededAvatarListRequest(isSucceededAvatarListRequest=" + this.isSucceededAvatarListRequest + ")";
        }
    }

    /* JADX INFO: renamed from: A8.a$c, reason: from toString */
    /* JADX INFO: compiled from: AvatarSelectScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/a$c;", "LA8/a;", "", "isSucceededRequestAvatarId", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class IsSucceededAvatarSetRequest extends AbstractC0266a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final long isSucceededRequestAvatarId;

        public IsSucceededAvatarSetRequest(long j) {
            super(null);
            this.isSucceededRequestAvatarId = j;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getIsSucceededRequestAvatarId() {
            return this.isSucceededRequestAvatarId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IsSucceededAvatarSetRequest) && this.isSucceededRequestAvatarId == ((IsSucceededAvatarSetRequest) other).isSucceededRequestAvatarId;
        }

        public int hashCode() {
            return Long.hashCode(this.isSucceededRequestAvatarId);
        }

        public String toString() {
            return "IsSucceededAvatarSetRequest(isSucceededRequestAvatarId=" + this.isSucceededRequestAvatarId + ")";
        }
    }

    /* JADX INFO: renamed from: A8.a$d, reason: from toString */
    /* JADX INFO: compiled from: AvatarSelectScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/a$d;", "LA8/a;", "Ljp/tokyodisneyresort/portalapp/domain/data/Avatar;", "succeededSaveAvatar", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/Avatar;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/Avatar;", "()Ljp/tokyodisneyresort/portalapp/domain/data/Avatar;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class SucceededSaveAvatar extends AbstractC0266a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Avatar succeededSaveAvatar;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SucceededSaveAvatar(Avatar succeededSaveAvatar) {
            super(null);
            C1346t.f(succeededSaveAvatar, "succeededSaveAvatar");
            this.succeededSaveAvatar = succeededSaveAvatar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Avatar getSucceededSaveAvatar() {
            return this.succeededSaveAvatar;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SucceededSaveAvatar) && C1346t.a(this.succeededSaveAvatar, ((SucceededSaveAvatar) other).succeededSaveAvatar);
        }

        public int hashCode() {
            return this.succeededSaveAvatar.hashCode();
        }

        public String toString() {
            return "SucceededSaveAvatar(succeededSaveAvatar=" + this.succeededSaveAvatar + ")";
        }
    }

    /* JADX INFO: renamed from: A8.a$e, reason: from toString */
    /* JADX INFO: compiled from: AvatarSelectScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/a$e;", "LA8/a;", "", "avatarId", "<init>", "(Ljava/lang/Long;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Long;", "()Ljava/lang/Long;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class UserInfoAvatarIdGot extends AbstractC0266a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Long avatarId;

        public UserInfoAvatarIdGot(Long l) {
            super(null);
            this.avatarId = l;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Long getAvatarId() {
            return this.avatarId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UserInfoAvatarIdGot) && C1346t.a(this.avatarId, ((UserInfoAvatarIdGot) other).avatarId);
        }

        public int hashCode() {
            Long l = this.avatarId;
            if (l == null) {
                return 0;
            }
            return l.hashCode();
        }

        public String toString() {
            return "UserInfoAvatarIdGot(avatarId=" + this.avatarId + ")";
        }
    }

    public /* synthetic */ AbstractC0266a(C1338k c1338k) {
        this();
    }

    private AbstractC0266a() {
    }
}
