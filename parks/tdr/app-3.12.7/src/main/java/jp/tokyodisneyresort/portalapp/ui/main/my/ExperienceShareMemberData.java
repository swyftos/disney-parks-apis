package jp.tokyodisneyresort.portalapp.ui.main.my;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.q, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: ExperienceShareMemberAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\u0016R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/q;", "", "", "userAvatarUrl", "", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroupMember;", "memberList", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "setUserAvatarUrl", "(Ljava/lang/String;)V", "Ljava/util/List;", "()Ljava/util/List;", "setMemberList", "(Ljava/util/List;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExperienceShareMemberData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private String userAvatarUrl;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private List<? extends PartyGroupMember> memberList;

    /* JADX WARN: Multi-variable type inference failed */
    public ExperienceShareMemberData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final List<PartyGroupMember> a() {
        return this.memberList;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getUserAvatarUrl() {
        return this.userAvatarUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperienceShareMemberData)) {
            return false;
        }
        ExperienceShareMemberData experienceShareMemberData = (ExperienceShareMemberData) other;
        return C4448t.a(this.userAvatarUrl, experienceShareMemberData.userAvatarUrl) && C4448t.a(this.memberList, experienceShareMemberData.memberList);
    }

    public int hashCode() {
        String str = this.userAvatarUrl;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.memberList.hashCode();
    }

    public String toString() {
        return "ExperienceShareMemberData(userAvatarUrl=" + this.userAvatarUrl + ", memberList=" + this.memberList + ")";
    }

    public ExperienceShareMemberData(String str, List<? extends PartyGroupMember> memberList) {
        C4448t.f(memberList, "memberList");
        this.userAvatarUrl = str;
        this.memberList = memberList;
    }

    public /* synthetic */ ExperienceShareMemberData(String str, List list, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? C4423q.k() : list);
    }
}
