package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmOfferState;", "Ljava/io/Serializable;", "<init>", "()V", "Normal", "NextSelection", "NotAvailable", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmOfferState$NextSelection;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmOfferState$Normal;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmOfferState$NotAvailable;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SHDRReviewAndConfirmOfferState implements Serializable {

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmOfferState$NextSelection;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmOfferState;", "offerId", "", "startDateTime", "Ljava/util/Date;", "endDateTime", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;)V", "getOfferId", "()Ljava/lang/String;", "getStartDateTime", "()Ljava/util/Date;", "getEndDateTime", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NextSelection extends SHDRReviewAndConfirmOfferState {
        private final Date endDateTime;
        private final String offerId;
        private final Date startDateTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NextSelection(String offerId, Date startDateTime, Date endDateTime) {
            super(null);
            Intrinsics.checkNotNullParameter(offerId, "offerId");
            Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
            Intrinsics.checkNotNullParameter(endDateTime, "endDateTime");
            this.offerId = offerId;
            this.startDateTime = startDateTime;
            this.endDateTime = endDateTime;
        }

        public static /* synthetic */ NextSelection copy$default(NextSelection nextSelection, String str, Date date, Date date2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = nextSelection.offerId;
            }
            if ((i & 2) != 0) {
                date = nextSelection.startDateTime;
            }
            if ((i & 4) != 0) {
                date2 = nextSelection.endDateTime;
            }
            return nextSelection.copy(str, date, date2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOfferId() {
            return this.offerId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Date getStartDateTime() {
            return this.startDateTime;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Date getEndDateTime() {
            return this.endDateTime;
        }

        public final NextSelection copy(String offerId, Date startDateTime, Date endDateTime) {
            Intrinsics.checkNotNullParameter(offerId, "offerId");
            Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
            Intrinsics.checkNotNullParameter(endDateTime, "endDateTime");
            return new NextSelection(offerId, startDateTime, endDateTime);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NextSelection)) {
                return false;
            }
            NextSelection nextSelection = (NextSelection) other;
            return Intrinsics.areEqual(this.offerId, nextSelection.offerId) && Intrinsics.areEqual(this.startDateTime, nextSelection.startDateTime) && Intrinsics.areEqual(this.endDateTime, nextSelection.endDateTime);
        }

        public final Date getEndDateTime() {
            return this.endDateTime;
        }

        public final String getOfferId() {
            return this.offerId;
        }

        public final Date getStartDateTime() {
            return this.startDateTime;
        }

        public int hashCode() {
            return (((this.offerId.hashCode() * 31) + this.startDateTime.hashCode()) * 31) + this.endDateTime.hashCode();
        }

        public String toString() {
            return "NextSelection(offerId=" + this.offerId + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmOfferState$Normal;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmOfferState;", "offerId", "", "startDateTime", "Ljava/util/Date;", "endDateTime", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;)V", "getOfferId", "()Ljava/lang/String;", "getStartDateTime", "()Ljava/util/Date;", "getEndDateTime", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Normal extends SHDRReviewAndConfirmOfferState {
        private final Date endDateTime;
        private final String offerId;
        private final Date startDateTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Normal(String offerId, Date startDateTime, Date endDateTime) {
            super(null);
            Intrinsics.checkNotNullParameter(offerId, "offerId");
            Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
            Intrinsics.checkNotNullParameter(endDateTime, "endDateTime");
            this.offerId = offerId;
            this.startDateTime = startDateTime;
            this.endDateTime = endDateTime;
        }

        public static /* synthetic */ Normal copy$default(Normal normal, String str, Date date, Date date2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = normal.offerId;
            }
            if ((i & 2) != 0) {
                date = normal.startDateTime;
            }
            if ((i & 4) != 0) {
                date2 = normal.endDateTime;
            }
            return normal.copy(str, date, date2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOfferId() {
            return this.offerId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Date getStartDateTime() {
            return this.startDateTime;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Date getEndDateTime() {
            return this.endDateTime;
        }

        public final Normal copy(String offerId, Date startDateTime, Date endDateTime) {
            Intrinsics.checkNotNullParameter(offerId, "offerId");
            Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
            Intrinsics.checkNotNullParameter(endDateTime, "endDateTime");
            return new Normal(offerId, startDateTime, endDateTime);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Normal)) {
                return false;
            }
            Normal normal = (Normal) other;
            return Intrinsics.areEqual(this.offerId, normal.offerId) && Intrinsics.areEqual(this.startDateTime, normal.startDateTime) && Intrinsics.areEqual(this.endDateTime, normal.endDateTime);
        }

        public final Date getEndDateTime() {
            return this.endDateTime;
        }

        public final String getOfferId() {
            return this.offerId;
        }

        public final Date getStartDateTime() {
            return this.startDateTime;
        }

        public int hashCode() {
            return (((this.offerId.hashCode() * 31) + this.startDateTime.hashCode()) * 31) + this.endDateTime.hashCode();
        }

        public String toString() {
            return "Normal(offerId=" + this.offerId + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmOfferState$NotAvailable;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmOfferState;", "<init>", "()V", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NotAvailable extends SHDRReviewAndConfirmOfferState {
        public static final NotAvailable INSTANCE = new NotAvailable();

        private NotAvailable() {
            super(null);
        }
    }

    private SHDRReviewAndConfirmOfferState() {
    }

    public /* synthetic */ SHDRReviewAndConfirmOfferState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
