package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import G7.C;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import h8.m;
import h8.n;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p008d9.i0;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.q;
import x7.v2;

/* JADX INFO: compiled from: PremierAccessConfirmUseTimeAndTicketView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002+,B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0012\u001a\u00020\r2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016RJ\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u00182\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u00188\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R.\u0010*\u001a\u0004\u0018\u00010#2\b\u0010\u001b\u001a\u0004\u0018\u00010#8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006-"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmUseTimeAndTicketView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Lh8/n;", "tickets", "Lza/G;", "setSelectedTickets", "(Ljava/util/List;)V", "LG7/C;", "premierAccessEntertainmentOfferResponse", "J", "(Ljava/util/List;LG7/C;)V", "Lx7/v2;", "y", "Lx7/v2;", "binding", "Lza/q;", "Lh8/m;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "value", "z", "Lza/q;", "getPremierAccessConfirmData", "()Lza/q;", "setPremierAccessConfirmData", "(Lza/q;)V", "premierAccessConfirmData", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmUseTimeAndTicketView$b;", "A", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmUseTimeAndTicketView$b;", "getShowData", "()Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmUseTimeAndTicketView$b;", "setShowData", "(Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmUseTimeAndTicketView$b;)V", "showData", "b", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PremierAccessConfirmUseTimeAndTicketView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private ShowData showData;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final v2 binding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private q<m, ? extends jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b> premierAccessConfirmData;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessConfirmUseTimeAndTicketView$a, reason: from toString */
    /* JADX INFO: compiled from: PremierAccessConfirmUseTimeAndTicketView.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmUseTimeAndTicketView$a;", "", "", "showAreaName", "showDetailImageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ShowArea {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String showAreaName;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final String showDetailImageUrl;

        /* JADX WARN: Multi-variable type inference failed */
        public ShowArea() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getShowAreaName() {
            return this.showAreaName;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getShowDetailImageUrl() {
            return this.showDetailImageUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowArea)) {
                return false;
            }
            ShowArea showArea = (ShowArea) other;
            return C1346t.a(this.showAreaName, showArea.showAreaName) && C1346t.a(this.showDetailImageUrl, showArea.showDetailImageUrl);
        }

        public int hashCode() {
            String str = this.showAreaName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.showDetailImageUrl;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "ShowArea(showAreaName=" + this.showAreaName + ", showDetailImageUrl=" + this.showDetailImageUrl + ")";
        }

        public ShowArea(String str, String str2) {
            this.showAreaName = str;
            this.showDetailImageUrl = str2;
        }

        public /* synthetic */ ShowArea(String str, String str2, int i, C1338k c1338k) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessConfirmUseTimeAndTicketView$b, reason: from toString */
    /* JADX INFO: compiled from: PremierAccessConfirmUseTimeAndTicketView.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b\u0016\u0010#¨\u0006$"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmUseTimeAndTicketView$b;", "", "", "showPlaceName", "", "showRunningTime", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmUseTimeAndTicketView$a;", "showAreas", "Ljava/util/Date;", "startTime", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmUseTimeAndTicketView$a;Ljava/util/Date;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "Ljava/lang/Integer;", "d", "()Ljava/lang/Integer;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmUseTimeAndTicketView$a;", "()Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmUseTimeAndTicketView$a;", "Ljava/util/Date;", "e", "()Ljava/util/Date;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ShowData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String showPlaceName;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final Integer showRunningTime;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final ShowArea showAreas;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final Date startTime;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        private final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType;

        public ShowData(String str, Integer num, ShowArea showArea, Date date, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
            this.showPlaceName = str;
            this.showRunningTime = num;
            this.showAreas = showArea;
            this.startTime = date;
            this.categoryType = bVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b getCategoryType() {
            return this.categoryType;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final ShowArea getShowAreas() {
            return this.showAreas;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getShowPlaceName() {
            return this.showPlaceName;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Integer getShowRunningTime() {
            return this.showRunningTime;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Date getStartTime() {
            return this.startTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowData)) {
                return false;
            }
            ShowData showData = (ShowData) other;
            return C1346t.a(this.showPlaceName, showData.showPlaceName) && C1346t.a(this.showRunningTime, showData.showRunningTime) && C1346t.a(this.showAreas, showData.showAreas) && C1346t.a(this.startTime, showData.startTime) && this.categoryType == showData.categoryType;
        }

        public int hashCode() {
            String str = this.showPlaceName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.showRunningTime;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            ShowArea showArea = this.showAreas;
            int iHashCode3 = (iHashCode2 + (showArea == null ? 0 : showArea.hashCode())) * 31;
            Date date = this.startTime;
            int iHashCode4 = (iHashCode3 + (date == null ? 0 : date.hashCode())) * 31;
            jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = this.categoryType;
            return iHashCode4 + (bVar != null ? bVar.hashCode() : 0);
        }

        public String toString() {
            return "ShowData(showPlaceName=" + this.showPlaceName + ", showRunningTime=" + this.showRunningTime + ", showAreas=" + this.showAreas + ", startTime=" + this.startTime + ", categoryType=" + this.categoryType + ")";
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PremierAccessConfirmUseTimeAndTicketView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final i0 I(PremierAccessConfirmUseTimeAndTicketView premierAccessConfirmUseTimeAndTicketView, n it) {
        C1346t.f(it, "it");
        Context context = premierAccessConfirmUseTimeAndTicketView.getContext();
        C1346t.e(context, "getContext(...)");
        i0 i0Var = new i0(context, null, 0, 6, null);
        i0Var.setFastPassTicket(it);
        return i0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final i0 K(PremierAccessConfirmUseTimeAndTicketView premierAccessConfirmUseTimeAndTicketView, n it) {
        C1346t.f(it, "it");
        Context context = premierAccessConfirmUseTimeAndTicketView.getContext();
        C1346t.e(context, "getContext(...)");
        i0 i0Var = new i0(context, null, 0, 6, null);
        i0Var.setFastPassTicket(it);
        return i0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J(List<n> tickets, C premierAccessEntertainmentOfferResponse) {
        C1346t.f(premierAccessEntertainmentOfferResponse, "premierAccessEntertainmentOfferResponse");
        if (premierAccessEntertainmentOfferResponse.a() >= 1) {
            List listN = C1321q.n(getContext().getString(R.string.label_fastpass_detail_park_ticket_holders, Integer.valueOf(premierAccessEntertainmentOfferResponse.i())), getContext().getString(R.string.label_fastpass_confirm_children_under_3_years_old, Integer.valueOf(premierAccessEntertainmentOfferResponse.a())));
            ReservationExplanationItemView reservationExplanationItemView = this.binding.w;
            String string = getContext().getString(R.string.label_fastpass_confirm_number_of_people_title);
            C1346t.e(string, "getString(...)");
            ReservationExplanationItemView.h(reservationExplanationItemView, string, listN, false, 4, null);
        } else {
            ReservationExplanationItemView.e(this.binding.w, R.string.label_fastpass_confirm_number_of_people_title, getContext().getString(R.string.label_fastpass_confirm_number_of_people_value, Integer.valueOf(premierAccessEntertainmentOfferResponse.i())), false, 4, null);
        }
        if (tickets != null) {
            LinearLayout ticketListContainer = this.binding.B;
            C1346t.e(ticketListContainer, "ticketListContainer");
        }
    }

    public final q<m, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b> getPremierAccessConfirmData() {
        return this.premierAccessConfirmData;
    }

    public final ShowData getShowData() {
        return this.showData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setPremierAccessConfirmData(q<m, ? extends jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b> qVar) {
        if (C1346t.a(this.premierAccessConfirmData, qVar)) {
            return;
        }
        this.premierAccessConfirmData = qVar;
        if (qVar != null) {
            m mVarA = qVar.a();
            jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarB = qVar.b();
            ReservationExplanationItemView reservationExplanationItemView = this.binding.E;
            int i = bVarB == jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.k ? R.string.label_fastpass_confirm_show_use_time_title : R.string.label_fastpass_confirm_use_time_title;
            Context context = getContext();
            int i2 = R.string.label_fastpass_time_format;
            Date dateD = mVarA.d();
            String string = getContext().getString(R.string.label_time);
            C1346t.e(string, "getString(...)");
            String strA = M.a(dateD, string);
            Date dateB = mVarA.b();
            String string2 = getContext().getString(R.string.label_time);
            C1346t.e(string2, "getString(...)");
            ReservationExplanationItemView.e(reservationExplanationItemView, i, context.getString(i2, strA, M.a(dateB, string2)), false, 4, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setSelectedTickets(List<n> tickets) {
        ReservationExplanationItemView.e(this.binding.D, R.string.label_fastpass_confirm_quantity_title, getContext().getString(R.string.label_fastpass_use_ticket_num, Integer.valueOf(tickets != null ? tickets.size() : 0)), false, 4, null);
        if (tickets != null) {
            LinearLayout ticketListContainer = this.binding.B;
            C1346t.e(ticketListContainer, "ticketListContainer");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setShowData(ShowData showData) {
        if (C1346t.a(this.showData, showData)) {
            return;
        }
        this.showData = showData;
        if (showData != null) {
            Integer showRunningTime = showData.getShowRunningTime();
            if (showRunningTime != null) {
                ReservationExplanationItemView.e(this.binding.z, R.string.label_premier_access_confirm_show_running_time_title, getContext().getString(R.string.label_premier_access_confirm_show_running_time, Integer.valueOf(showRunningTime.intValue())), false, 4, null);
            }
            Date startTime = showData.getStartTime();
            if (startTime != null) {
                ReservationExplanationItemView reservationExplanationItemView = this.binding.A;
                int i = R.string.label_premier_access_confirm_show_start_time_title;
                String string = getContext().getString(R.string.label_time);
                C1346t.e(string, "getString(...)");
                ReservationExplanationItemView.e(reservationExplanationItemView, i, M.a(startTime, string), false, 4, null);
            }
            ReservationExplanationItemView.e(this.binding.y, R.string.label_premier_access_confirm_show_place_name_title, showData.getShowPlaceName(), false, 4, null);
            if (showData.getCategoryType() != jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.k || showData.getShowAreas() == null) {
                return;
            }
            this.binding.x.c(R.string.label_premier_access_confirm_show_area_name_title, showData.getShowAreas(), null);
        }
    }

    public /* synthetic */ PremierAccessConfirmUseTimeAndTicketView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessConfirmUseTimeAndTicketView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        v2 v2VarD = v2.D(LayoutInflater.from(context), this, true);
        C1346t.e(v2VarD, "inflate(...)");
        this.binding = v2VarD;
    }
}
