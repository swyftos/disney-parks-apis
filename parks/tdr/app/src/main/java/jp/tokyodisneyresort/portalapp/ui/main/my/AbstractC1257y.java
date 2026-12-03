package jp.tokyodisneyresort.portalapp.ui.main.my;

import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.data.Spotlight;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MyItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0010\u000e\b\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u0006\u001a\u001bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\u0006\u0010\f\u0082\u0001\u0010\u001c\u001d\u001e\u001f !\"#$%&'()*+¨\u0006,"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/y;", "", "", "viewType", "<init>", "(I)V", "a", "I", "b", "()I", "", "Ljava/lang/String;", "()Ljava/lang/String;", "id", "p", "m", "n", "o", "j", "k", "i", "g", "h", "d", "c", "l", "f", "e", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$a;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$b;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$c;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$d;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$e;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$f;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$g;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$h;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$i;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$j;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$k;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$l;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$m;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$n;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$o;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$p;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class AbstractC1257y {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int viewType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String id;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.y$a, reason: from toString */
    /* JADX INFO: compiled from: MyItem.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/y$a;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y;", "", "LO7/i;", "dataUtilizationList", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class DataUtilizationItem extends AbstractC1257y {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final List<O7.i> dataUtilizationList;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DataUtilizationItem(List<O7.i> dataUtilizationList) {
            super(14, null);
            C1346t.f(dataUtilizationList, "dataUtilizationList");
            this.dataUtilizationList = dataUtilizationList;
        }

        public final List<O7.i> c() {
            return this.dataUtilizationList;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DataUtilizationItem) && C1346t.a(this.dataUtilizationList, ((DataUtilizationItem) other).dataUtilizationList);
        }

        public int hashCode() {
            return this.dataUtilizationList.hashCode();
        }

        public String toString() {
            return "DataUtilizationItem(dataUtilizationList=" + this.dataUtilizationList + ")";
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.y$b, reason: from toString */
    /* JADX INFO: compiled from: MyItem.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\r¨\u0006\u0018"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/y$b;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y;", "", "Ljava/util/Date;", "selectableUseDateList", "", "selectedDatePosition", "<init>", "(Ljava/util/List;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Ljava/util/List;", "()Ljava/util/List;", "d", "I", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class DateSelectItem extends AbstractC1257y {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final List<Date> selectableUseDateList;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final int selectedDatePosition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public DateSelectItem(List<? extends Date> selectableUseDateList, int i) {
            super(1, null);
            C1346t.f(selectableUseDateList, "selectableUseDateList");
            this.selectableUseDateList = selectableUseDateList;
            this.selectedDatePosition = i;
        }

        public final List<Date> c() {
            return this.selectableUseDateList;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getSelectedDatePosition() {
            return this.selectedDatePosition;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DateSelectItem)) {
                return false;
            }
            DateSelectItem dateSelectItem = (DateSelectItem) other;
            return C1346t.a(this.selectableUseDateList, dateSelectItem.selectableUseDateList) && this.selectedDatePosition == dateSelectItem.selectedDatePosition;
        }

        public int hashCode() {
            return (this.selectableUseDateList.hashCode() * 31) + Integer.hashCode(this.selectedDatePosition);
        }

        public String toString() {
            return "DateSelectItem(selectableUseDateList=" + this.selectableUseDateList + ", selectedDatePosition=" + this.selectedDatePosition + ")";
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.y$c, reason: from toString */
    /* JADX INFO: compiled from: MyItem.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\b¨\u0006\u0018"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/y$c;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y;", "LP7/e;", "reservation", "<init>", "(LP7/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "LP7/e;", "()LP7/e;", "d", "Ljava/lang/String;", "a", "id", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class EndedMyPlanItem extends AbstractC1257y {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final P7.e reservation;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EndedMyPlanItem(P7.e reservation) {
            super(10, null);
            C1346t.f(reservation, "reservation");
            this.reservation = reservation;
            this.id = getViewType() + "_" + reservation.getId();
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.main.my.AbstractC1257y
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final P7.e getReservation() {
            return this.reservation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EndedMyPlanItem) && C1346t.a(this.reservation, ((EndedMyPlanItem) other).reservation);
        }

        public int hashCode() {
            return this.reservation.hashCode();
        }

        public String toString() {
            return "EndedMyPlanItem(reservation=" + this.reservation + ")";
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.y$d */
    /* JADX INFO: compiled from: MyItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/y$d;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d extends AbstractC1257y {
        public static final d c = new d();

        private d() {
            super(9, null);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.y$e, reason: from toString */
    /* JADX INFO: compiled from: MyItem.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/y$e;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y;", "", "userAvatarUrl", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "group", "<init>", "(Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Ljava/lang/String;", "d", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "()Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ExperienceShareGroupItem extends AbstractC1257y {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final String userAvatarUrl;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final PartyGroup group;

        public ExperienceShareGroupItem(String str, PartyGroup partyGroup) {
            super(15, null);
            this.userAvatarUrl = str;
            this.group = partyGroup;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final PartyGroup getGroup() {
            return this.group;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getUserAvatarUrl() {
            return this.userAvatarUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExperienceShareGroupItem)) {
                return false;
            }
            ExperienceShareGroupItem experienceShareGroupItem = (ExperienceShareGroupItem) other;
            return C1346t.a(this.userAvatarUrl, experienceShareGroupItem.userAvatarUrl) && C1346t.a(this.group, experienceShareGroupItem.group);
        }

        public int hashCode() {
            String str = this.userAvatarUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            PartyGroup partyGroup = this.group;
            return iHashCode + (partyGroup != null ? partyGroup.hashCode() : 0);
        }

        public String toString() {
            return "ExperienceShareGroupItem(userAvatarUrl=" + this.userAvatarUrl + ", group=" + this.group + ")";
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.y$f, reason: from toString */
    /* JADX INFO: compiled from: MyItem.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/y$f;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y;", "", "imageUrl", "", "showNewBadge", "<init>", "(Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "c", "Ljava/lang/String;", "d", "Z", "()Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class MyPhotoItem extends AbstractC1257y {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final String imageUrl;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final boolean showNewBadge;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MyPhotoItem(String imageUrl, boolean z) {
            super(12, null);
            C1346t.f(imageUrl, "imageUrl");
            this.imageUrl = imageUrl;
            this.showNewBadge = z;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getShowNewBadge() {
            return this.showNewBadge;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MyPhotoItem)) {
                return false;
            }
            MyPhotoItem myPhotoItem = (MyPhotoItem) other;
            return C1346t.a(this.imageUrl, myPhotoItem.imageUrl) && this.showNewBadge == myPhotoItem.showNewBadge;
        }

        public int hashCode() {
            return (this.imageUrl.hashCode() * 31) + Boolean.hashCode(this.showNewBadge);
        }

        public String toString() {
            return "MyPhotoItem(imageUrl=" + this.imageUrl + ", showNewBadge=" + this.showNewBadge + ")";
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.y$g */
    /* JADX INFO: compiled from: MyItem.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/y$g;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y;", "", "planCount", "<init>", "(I)V", "c", "I", "()I", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g extends AbstractC1257y {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final int planCount;

        public g(int i) {
            super(7, null);
            this.planCount = i;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getPlanCount() {
            return this.planCount;
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.y$h */
    /* JADX INFO: compiled from: MyItem.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u001a\u0010\u000e\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/y$h;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y;", "LP7/e;", "reservation", "<init>", "(LP7/e;)V", "c", "LP7/e;", "()LP7/e;", "", "d", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "id", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class h extends AbstractC1257y {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final P7.e reservation;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(P7.e reservation) {
            super(8, null);
            C1346t.f(reservation, "reservation");
            this.reservation = reservation;
            this.id = getViewType() + "_" + reservation.getId();
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.main.my.AbstractC1257y
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final P7.e getReservation() {
            return this.reservation;
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.y$i */
    /* JADX INFO: compiled from: MyItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/y$i;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class i extends AbstractC1257y {
        public i() {
            super(6, null);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.y$j */
    /* JADX INFO: compiled from: MyItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/y$j;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class j extends AbstractC1257y {
        public static final j c = new j();

        private j() {
            super(5, null);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.y$k, reason: from toString */
    /* JADX INFO: compiled from: MyItem.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019¨\u0006\u001a"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/y$k;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y;", "", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "smartKeys", "Ljava/util/Date;", "selectedDate", "<init>", "(Ljava/util/List;Ljava/util/Date;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Ljava/util/List;", "d", "()Ljava/util/List;", "Ljava/util/Date;", "()Ljava/util/Date;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class SmartCheckInItem extends AbstractC1257y {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final List<SmartKeyRealmObject> smartKeys;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final Date selectedDate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SmartCheckInItem(List<? extends SmartKeyRealmObject> smartKeys, Date date) {
            super(11, null);
            C1346t.f(smartKeys, "smartKeys");
            this.smartKeys = smartKeys;
            this.selectedDate = date;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Date getSelectedDate() {
            return this.selectedDate;
        }

        public final List<SmartKeyRealmObject> d() {
            return this.smartKeys;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SmartCheckInItem)) {
                return false;
            }
            SmartCheckInItem smartCheckInItem = (SmartCheckInItem) other;
            return C1346t.a(this.smartKeys, smartCheckInItem.smartKeys) && C1346t.a(this.selectedDate, smartCheckInItem.selectedDate);
        }

        public int hashCode() {
            int iHashCode = this.smartKeys.hashCode() * 31;
            Date date = this.selectedDate;
            return iHashCode + (date == null ? 0 : date.hashCode());
        }

        public String toString() {
            return "SmartCheckInItem(smartKeys=" + this.smartKeys + ", selectedDate=" + this.selectedDate + ")";
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.y$l, reason: from toString */
    /* JADX INFO: compiled from: MyItem.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/y$l;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Spotlight;", "spotlightList", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class SpotLightItem extends AbstractC1257y {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final List<Spotlight> spotlightList;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SpotLightItem(List<? extends Spotlight> spotlightList) {
            super(13, null);
            C1346t.f(spotlightList, "spotlightList");
            this.spotlightList = spotlightList;
        }

        public final List<Spotlight> c() {
            return this.spotlightList;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SpotLightItem) && C1346t.a(this.spotlightList, ((SpotLightItem) other).spotlightList);
        }

        public int hashCode() {
            return this.spotlightList.hashCode();
        }

        public String toString() {
            return "SpotLightItem(spotlightList=" + this.spotlightList + ")";
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.y$m */
    /* JADX INFO: compiled from: MyItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/y$m;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class m extends AbstractC1257y {
        public static final m c = new m();

        private m() {
            super(2, null);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.y$n, reason: from toString */
    /* JADX INFO: compiled from: MyItem.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0005¨\u0006\u0015"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/y$n;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "ticketGroup", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "setTicketGroup", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class TicketListItem extends AbstractC1257y {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private TicketGroupV3 ticketGroup;

        public TicketListItem(TicketGroupV3 ticketGroupV3) {
            super(3, null);
            this.ticketGroup = ticketGroupV3;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final TicketGroupV3 getTicketGroup() {
            return this.ticketGroup;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TicketListItem) && C1346t.a(this.ticketGroup, ((TicketListItem) other).ticketGroup);
        }

        public int hashCode() {
            TicketGroupV3 ticketGroupV3 = this.ticketGroup;
            if (ticketGroupV3 == null) {
                return 0;
            }
            return ticketGroupV3.hashCode();
        }

        public String toString() {
            return "TicketListItem(ticketGroup=" + this.ticketGroup + ")";
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.y$o */
    /* JADX INFO: compiled from: MyItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/y$o;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class o extends AbstractC1257y {
        public static final o c = new o();

        private o() {
            super(4, null);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.y$p, reason: from toString */
    /* JADX INFO: compiled from: MyItem.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001*BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011Jb\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010!\u001a\u0004\b\"\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b#\u0010\u0015R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b(\u0010\u001eR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b)\u0010\u001e¨\u0006+"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/y$p;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y;", "", "isLoggedIn", "changedAvatar", "", "userName", "avatarUrl", "avatarAnimationUrl", "", "avatarId", "isRefreshAvatarIcon", "isReplayEventAnimation", "<init>", "(ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JZZ)V", "other", "e", "(Ljp/tokyodisneyresort/portalapp/ui/main/my/y$p;)Z", "c", "(ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JZZ)Ljp/tokyodisneyresort/portalapp/ui/main/my/y$p;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "equals", "(Ljava/lang/Object;)Z", "Z", "k", "()Z", "d", "i", "Ljava/lang/String;", "j", "f", "h", "g", "J", "()J", "l", "m", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class UserInfoItem extends AbstractC1257y {

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final boolean isLoggedIn;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final boolean changedAvatar;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        private final String userName;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        private final String avatarUrl;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        private final String avatarAnimationUrl;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        private final long avatarId;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        private final boolean isRefreshAvatarIcon;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        private final boolean isReplayEventAnimation;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.y$p$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: MyItem.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/y$p$a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;", "userInfo", "", "isLoggedIn", "changedAvatar", "isRefreshAvatarIcon", "isReplayEventAnimation", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$p;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;ZZZZ)Ljp/tokyodisneyresort/portalapp/ui/main/my/y$p;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C1338k c1338k) {
                this();
            }

            public final UserInfoItem a(UserInfoRealmObject userInfo, boolean isLoggedIn, boolean changedAvatar, boolean isRefreshAvatarIcon, boolean isReplayEventAnimation) {
                String strBn;
                String strCn;
                return new UserInfoItem(isLoggedIn, changedAvatar, (userInfo == null || (strCn = userInfo.cn()) == null) ? "" : strCn, (userInfo == null || (strBn = userInfo.bn()) == null) ? "" : strBn, userInfo != null ? userInfo.Zm() : null, userInfo != null ? userInfo.an() : -1L, isRefreshAvatarIcon, isReplayEventAnimation);
            }

            private Companion() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UserInfoItem(boolean z, boolean z2, String userName, String avatarUrl, String str, long j, boolean z3, boolean z4) {
            super(0, null);
            C1346t.f(userName, "userName");
            C1346t.f(avatarUrl, "avatarUrl");
            this.isLoggedIn = z;
            this.changedAvatar = z2;
            this.userName = userName;
            this.avatarUrl = avatarUrl;
            this.avatarAnimationUrl = str;
            this.avatarId = j;
            this.isRefreshAvatarIcon = z3;
            this.isReplayEventAnimation = z4;
        }

        public static /* synthetic */ UserInfoItem d(UserInfoItem userInfoItem, boolean z, boolean z2, String str, String str2, String str3, long j, boolean z3, boolean z4, int i, Object obj) {
            if ((i & 1) != 0) {
                z = userInfoItem.isLoggedIn;
            }
            if ((i & 2) != 0) {
                z2 = userInfoItem.changedAvatar;
            }
            if ((i & 4) != 0) {
                str = userInfoItem.userName;
            }
            if ((i & 8) != 0) {
                str2 = userInfoItem.avatarUrl;
            }
            if ((i & 16) != 0) {
                str3 = userInfoItem.avatarAnimationUrl;
            }
            if ((i & 32) != 0) {
                j = userInfoItem.avatarId;
            }
            if ((i & 64) != 0) {
                z3 = userInfoItem.isRefreshAvatarIcon;
            }
            if ((i & 128) != 0) {
                z4 = userInfoItem.isReplayEventAnimation;
            }
            long j2 = j;
            String str4 = str2;
            String str5 = str3;
            String str6 = str;
            return userInfoItem.c(z, z2, str6, str4, str5, j2, z3, z4);
        }

        public final UserInfoItem c(boolean isLoggedIn, boolean changedAvatar, String userName, String avatarUrl, String avatarAnimationUrl, long avatarId, boolean isRefreshAvatarIcon, boolean isReplayEventAnimation) {
            C1346t.f(userName, "userName");
            C1346t.f(avatarUrl, "avatarUrl");
            return new UserInfoItem(isLoggedIn, changedAvatar, userName, avatarUrl, avatarAnimationUrl, avatarId, isRefreshAvatarIcon, isReplayEventAnimation);
        }

        public final boolean e(UserInfoItem other) {
            C1346t.f(other, "other");
            return this.isLoggedIn == other.isLoggedIn && C1346t.a(this.userName, other.userName) && this.avatarId != other.avatarId && !C1346t.a(this.avatarUrl, other.avatarUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserInfoItem)) {
                return false;
            }
            UserInfoItem userInfoItem = (UserInfoItem) other;
            return this.isLoggedIn == userInfoItem.isLoggedIn && this.changedAvatar == userInfoItem.changedAvatar && C1346t.a(this.userName, userInfoItem.userName) && C1346t.a(this.avatarUrl, userInfoItem.avatarUrl) && C1346t.a(this.avatarAnimationUrl, userInfoItem.avatarAnimationUrl) && this.avatarId == userInfoItem.avatarId && this.isRefreshAvatarIcon == userInfoItem.isRefreshAvatarIcon && this.isReplayEventAnimation == userInfoItem.isReplayEventAnimation;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getAvatarAnimationUrl() {
            return this.avatarAnimationUrl;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final long getAvatarId() {
            return this.avatarId;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getAvatarUrl() {
            return this.avatarUrl;
        }

        public int hashCode() {
            int iHashCode = ((((((Boolean.hashCode(this.isLoggedIn) * 31) + Boolean.hashCode(this.changedAvatar)) * 31) + this.userName.hashCode()) * 31) + this.avatarUrl.hashCode()) * 31;
            String str = this.avatarAnimationUrl;
            return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.avatarId)) * 31) + Boolean.hashCode(this.isRefreshAvatarIcon)) * 31) + Boolean.hashCode(this.isReplayEventAnimation);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getChangedAvatar() {
            return this.changedAvatar;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getUserName() {
            return this.userName;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final boolean getIsLoggedIn() {
            return this.isLoggedIn;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final boolean getIsRefreshAvatarIcon() {
            return this.isRefreshAvatarIcon;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final boolean getIsReplayEventAnimation() {
            return this.isReplayEventAnimation;
        }

        public String toString() {
            return "UserInfoItem(isLoggedIn=" + this.isLoggedIn + ", changedAvatar=" + this.changedAvatar + ", userName=" + this.userName + ", avatarUrl=" + this.avatarUrl + ", avatarAnimationUrl=" + this.avatarAnimationUrl + ", avatarId=" + this.avatarId + ", isRefreshAvatarIcon=" + this.isRefreshAvatarIcon + ", isReplayEventAnimation=" + this.isReplayEventAnimation + ")";
        }
    }

    public /* synthetic */ AbstractC1257y(int i2, C1338k c1338k) {
        this(i2);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getViewType() {
        return this.viewType;
    }

    private AbstractC1257y(int i2) {
        this.viewType = i2;
        this.id = String.valueOf(i2);
    }
}
