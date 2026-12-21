package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import D7.PremierAccessEntertainmentOfferResponse;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import jp.tokyodisneyresort.portalapp.utils.O;
import p037c9.i0;
import p088g8.PremierAccessOffer;
import p088g8.PremierAccessTicket;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC5068t2;
import p337za.q;

/* JADX INFO: compiled from: PremierAccessConfirmUseTimeAndTicketView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002+,B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0012\u001a\u00020\r2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016RJ\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u00182\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u00188\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R.\u0010*\u001a\u0004\u0018\u00010#2\b\u0010\u001b\u001a\u0004\u0018\u00010#8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006-"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmUseTimeAndTicketView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Lg8/n;", "tickets", "Lza/G;", "setSelectedTickets", "(Ljava/util/List;)V", "LD7/C;", "premierAccessEntertainmentOfferResponse", "K", "(Ljava/util/List;LD7/C;)V", "Lt7/t2;", "y", "Lt7/t2;", "binding", "Lza/q;", "Lg8/m;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "value", "z", "Lza/q;", "getPremierAccessConfirmData", "()Lza/q;", "setPremierAccessConfirmData", "(Lza/q;)V", "premierAccessConfirmData", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmUseTimeAndTicketView$b;", "A", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmUseTimeAndTicketView$b;", "getShowData", "()Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmUseTimeAndTicketView$b;", "setShowData", "(Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmUseTimeAndTicketView$b;)V", "showData", "b", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PremierAccessConfirmUseTimeAndTicketView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private ShowData showData;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final AbstractC5068t2 binding;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private q<PremierAccessOffer, ? extends jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b> premierAccessConfirmData;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessConfirmUseTimeAndTicketView$a, reason: from toString */
    /* JADX INFO: compiled from: PremierAccessConfirmUseTimeAndTicketView.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmUseTimeAndTicketView$a;", "", "", "showAreaName", "showDetailImageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ShowArea {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String showAreaName;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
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
            return C4448t.a(this.showAreaName, showArea.showAreaName) && C4448t.a(this.showDetailImageUrl, showArea.showDetailImageUrl);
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

        public /* synthetic */ ShowArea(String str, String str2, int i10, C4440k c4440k) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessConfirmUseTimeAndTicketView$b, reason: from toString */
    /* JADX INFO: compiled from: PremierAccessConfirmUseTimeAndTicketView.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b\u0016\u0010#¨\u0006$"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmUseTimeAndTicketView$b;", "", "", "showPlaceName", "", "showRunningTime", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmUseTimeAndTicketView$a;", "showAreas", "Ljava/util/Date;", "startTime", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmUseTimeAndTicketView$a;Ljava/util/Date;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "Ljava/lang/Integer;", "d", "()Ljava/lang/Integer;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmUseTimeAndTicketView$a;", "()Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmUseTimeAndTicketView$a;", "Ljava/util/Date;", "e", "()Ljava/util/Date;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ShowData {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String showPlaceName;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final Integer showRunningTime;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final ShowArea showAreas;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final Date startTime;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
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
            return C4448t.a(this.showPlaceName, showData.showPlaceName) && C4448t.a(this.showRunningTime, showData.showRunningTime) && C4448t.a(this.showAreas, showData.showAreas) && C4448t.a(this.startTime, showData.startTime) && this.categoryType == showData.categoryType;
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
        C4448t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i0 J(PremierAccessConfirmUseTimeAndTicketView premierAccessConfirmUseTimeAndTicketView, PremierAccessTicket it) {
        C4448t.f(it, "it");
        Context context = premierAccessConfirmUseTimeAndTicketView.getContext();
        C4448t.e(context, "getContext(...)");
        i0 i0Var = new i0(context, null, 0, 6, null);
        i0Var.setFastPassTicket(it);
        return i0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i0 L(PremierAccessConfirmUseTimeAndTicketView premierAccessConfirmUseTimeAndTicketView, PremierAccessTicket it) {
        C4448t.f(it, "it");
        Context context = premierAccessConfirmUseTimeAndTicketView.getContext();
        C4448t.e(context, "getContext(...)");
        i0 i0Var = new i0(context, null, 0, 6, null);
        i0Var.setFastPassTicket(it);
        return i0Var;
    }

    public final void K(List<PremierAccessTicket> tickets, PremierAccessEntertainmentOfferResponse premierAccessEntertainmentOfferResponse) {
        C4448t.f(premierAccessEntertainmentOfferResponse, "premierAccessEntertainmentOfferResponse");
        if (premierAccessEntertainmentOfferResponse.getAdditionalSeatAmount() >= 1) {
            List listN = C4423q.n(getContext().getString(R$string.label_fastpass_detail_park_ticket_holders, Integer.valueOf(premierAccessEntertainmentOfferResponse.getTicketUseSeatAmount())), getContext().getString(R$string.label_fastpass_confirm_children_under_3_years_old, Integer.valueOf(premierAccessEntertainmentOfferResponse.getAdditionalSeatAmount())));
            ReservationExplanationItemView reservationExplanationItemView = this.binding.f54093w;
            String string = getContext().getString(R$string.label_fastpass_confirm_number_of_people_title);
            C4448t.e(string, "getString(...)");
            ReservationExplanationItemView.h(reservationExplanationItemView, string, listN, false, 4, null);
        } else {
            ReservationExplanationItemView.e(this.binding.f54093w, R$string.label_fastpass_confirm_number_of_people_title, getContext().getString(R$string.label_fastpass_confirm_number_of_people_value, Integer.valueOf(premierAccessEntertainmentOfferResponse.getTicketUseSeatAmount())), false, 4, null);
        }
        if (tickets != null) {
            LinearLayout ticketListContainer = this.binding.f54089B;
            C4448t.e(ticketListContainer, "ticketListContainer");
        }
    }

    public final q<PremierAccessOffer, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b> getPremierAccessConfirmData() {
        return this.premierAccessConfirmData;
    }

    public final ShowData getShowData() {
        return this.showData;
    }

    public final void setPremierAccessConfirmData(q<PremierAccessOffer, ? extends jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b> qVar) {
        if (C4448t.a(this.premierAccessConfirmData, qVar)) {
            return;
        }
        this.premierAccessConfirmData = qVar;
        if (qVar != null) {
            PremierAccessOffer premierAccessOfferA = qVar.a();
            jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarB = qVar.b();
            ReservationExplanationItemView reservationExplanationItemView = this.binding.f54092E;
            int i10 = bVarB == jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44177k ? R$string.label_fastpass_confirm_show_use_time_title : R$string.label_fastpass_confirm_use_time_title;
            Context context = getContext();
            int i11 = R$string.label_fastpass_time_format;
            Date startAt = premierAccessOfferA.getStartAt();
            String string = getContext().getString(R$string.label_time);
            C4448t.e(string, "getString(...)");
            String strA = O.a(startAt, string);
            Date endAt = premierAccessOfferA.getEndAt();
            String string2 = getContext().getString(R$string.label_time);
            C4448t.e(string2, "getString(...)");
            ReservationExplanationItemView.e(reservationExplanationItemView, i10, context.getString(i11, strA, O.a(endAt, string2)), false, 4, null);
        }
    }

    public final void setSelectedTickets(List<PremierAccessTicket> tickets) {
        ReservationExplanationItemView.e(this.binding.f54091D, R$string.label_fastpass_confirm_quantity_title, getContext().getString(R$string.label_fastpass_use_ticket_num, Integer.valueOf(tickets != null ? tickets.size() : 0)), false, 4, null);
        if (tickets != null) {
            LinearLayout ticketListContainer = this.binding.f54089B;
            C4448t.e(ticketListContainer, "ticketListContainer");
        }
    }

    public final void setShowData(ShowData showData) {
        if (C4448t.a(this.showData, showData)) {
            return;
        }
        this.showData = showData;
        if (showData != null) {
            Integer showRunningTime = showData.getShowRunningTime();
            if (showRunningTime != null) {
                ReservationExplanationItemView.e(this.binding.f54096z, R$string.label_premier_access_confirm_show_running_time_title, getContext().getString(R$string.label_premier_access_confirm_show_running_time, Integer.valueOf(showRunningTime.intValue())), false, 4, null);
            }
            Date startTime = showData.getStartTime();
            if (startTime != null) {
                ReservationExplanationItemView reservationExplanationItemView = this.binding.f54088A;
                int i10 = R$string.label_premier_access_confirm_show_start_time_title;
                String string = getContext().getString(R$string.label_time);
                C4448t.e(string, "getString(...)");
                ReservationExplanationItemView.e(reservationExplanationItemView, i10, O.a(startTime, string), false, 4, null);
            }
            ReservationExplanationItemView.e(this.binding.f54095y, R$string.label_premier_access_confirm_show_place_name_title, showData.getShowPlaceName(), false, 4, null);
            if (showData.getCategoryType() != jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44177k || showData.getShowAreas() == null) {
                return;
            }
            this.binding.f54094x.c(R$string.label_premier_access_confirm_show_area_name_title, showData.getShowAreas(), null);
        }
    }

    public /* synthetic */ PremierAccessConfirmUseTimeAndTicketView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PremierAccessConfirmUseTimeAndTicketView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        AbstractC5068t2 abstractC5068t2D = AbstractC5068t2.D(LayoutInflater.from(context), this, true);
        C4448t.e(abstractC5068t2D, "inflate(...)");
        this.binding = abstractC5068t2D;
    }
}
