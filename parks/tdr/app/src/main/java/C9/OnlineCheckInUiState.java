package C9;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: C9.t, reason: from toString */
/* JADX INFO: compiled from: OnlineCheckInUiState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0019\u0010\u001d¨\u0006\u001e"}, d2 = {"LC9/t;", "", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "smartKey", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "onlineCheckInGroup", "", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "partyGroupList", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "c", "()Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "b", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "()Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class OnlineCheckInUiState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final SmartKeyRealmObject smartKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final OnlineCheckinGroup onlineCheckInGroup;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final List<PartyGroup> partyGroupList;

    public OnlineCheckInUiState(SmartKeyRealmObject smartKey, OnlineCheckinGroup onlineCheckinGroup, List<? extends PartyGroup> partyGroupList) {
        C1346t.f(smartKey, "smartKey");
        C1346t.f(partyGroupList, "partyGroupList");
        this.smartKey = smartKey;
        this.onlineCheckInGroup = onlineCheckinGroup;
        this.partyGroupList = partyGroupList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final OnlineCheckinGroup getOnlineCheckInGroup() {
        return this.onlineCheckInGroup;
    }

    public final List<PartyGroup> b() {
        return this.partyGroupList;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final SmartKeyRealmObject getSmartKey() {
        return this.smartKey;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnlineCheckInUiState)) {
            return false;
        }
        OnlineCheckInUiState onlineCheckInUiState = (OnlineCheckInUiState) other;
        return C1346t.a(this.smartKey, onlineCheckInUiState.smartKey) && C1346t.a(this.onlineCheckInGroup, onlineCheckInUiState.onlineCheckInGroup) && C1346t.a(this.partyGroupList, onlineCheckInUiState.partyGroupList);
    }

    public int hashCode() {
        int iHashCode = this.smartKey.hashCode() * 31;
        OnlineCheckinGroup onlineCheckinGroup = this.onlineCheckInGroup;
        return ((iHashCode + (onlineCheckinGroup == null ? 0 : onlineCheckinGroup.hashCode())) * 31) + this.partyGroupList.hashCode();
    }

    public String toString() {
        return "OnlineCheckInUiState(smartKey=" + this.smartKey + ", onlineCheckInGroup=" + this.onlineCheckInGroup + ", partyGroupList=" + this.partyGroupList + ")";
    }
}
