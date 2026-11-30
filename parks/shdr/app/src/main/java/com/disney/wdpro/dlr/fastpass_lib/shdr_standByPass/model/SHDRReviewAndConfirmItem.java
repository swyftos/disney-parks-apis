package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmItem;", "", "<init>", "()V", "NoticeInfo", "GuestInfo", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SHDRReviewAndConfirmItem {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003JW\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmItem$GuestInfo;", "", "id", "", "imageUrl", "isTicket", "", "name", "ticketOrPassName", "enableViewPhoto", "onClickShowPhoto", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "getId", "()Ljava/lang/String;", "getImageUrl", "()Z", "getName", "getTicketOrPassName", "getEnableViewPhoto", "getOnClickShowPhoto", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class GuestInfo {
        private final boolean enableViewPhoto;
        private final String id;
        private final String imageUrl;
        private final boolean isTicket;
        private final String name;
        private final Function0 onClickShowPhoto;
        private final String ticketOrPassName;

        public GuestInfo(String id, String str, boolean z, String name, String ticketOrPassName, boolean z2, Function0 onClickShowPhoto) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(ticketOrPassName, "ticketOrPassName");
            Intrinsics.checkNotNullParameter(onClickShowPhoto, "onClickShowPhoto");
            this.id = id;
            this.imageUrl = str;
            this.isTicket = z;
            this.name = name;
            this.ticketOrPassName = ticketOrPassName;
            this.enableViewPhoto = z2;
            this.onClickShowPhoto = onClickShowPhoto;
        }

        public static /* synthetic */ GuestInfo copy$default(GuestInfo guestInfo, String str, String str2, boolean z, String str3, String str4, boolean z2, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                str = guestInfo.id;
            }
            if ((i & 2) != 0) {
                str2 = guestInfo.imageUrl;
            }
            if ((i & 4) != 0) {
                z = guestInfo.isTicket;
            }
            if ((i & 8) != 0) {
                str3 = guestInfo.name;
            }
            if ((i & 16) != 0) {
                str4 = guestInfo.ticketOrPassName;
            }
            if ((i & 32) != 0) {
                z2 = guestInfo.enableViewPhoto;
            }
            if ((i & 64) != 0) {
                function0 = guestInfo.onClickShowPhoto;
            }
            boolean z3 = z2;
            Function0 function1 = function0;
            String str5 = str4;
            boolean z4 = z;
            return guestInfo.copy(str, str2, z4, str3, str5, z3, function1);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsTicket() {
            return this.isTicket;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getTicketOrPassName() {
            return this.ticketOrPassName;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getEnableViewPhoto() {
            return this.enableViewPhoto;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Function0 getOnClickShowPhoto() {
            return this.onClickShowPhoto;
        }

        public final GuestInfo copy(String id, String imageUrl, boolean isTicket, String name, String ticketOrPassName, boolean enableViewPhoto, Function0 onClickShowPhoto) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(ticketOrPassName, "ticketOrPassName");
            Intrinsics.checkNotNullParameter(onClickShowPhoto, "onClickShowPhoto");
            return new GuestInfo(id, imageUrl, isTicket, name, ticketOrPassName, enableViewPhoto, onClickShowPhoto);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GuestInfo)) {
                return false;
            }
            GuestInfo guestInfo = (GuestInfo) other;
            return Intrinsics.areEqual(this.id, guestInfo.id) && Intrinsics.areEqual(this.imageUrl, guestInfo.imageUrl) && this.isTicket == guestInfo.isTicket && Intrinsics.areEqual(this.name, guestInfo.name) && Intrinsics.areEqual(this.ticketOrPassName, guestInfo.ticketOrPassName) && this.enableViewPhoto == guestInfo.enableViewPhoto && Intrinsics.areEqual(this.onClickShowPhoto, guestInfo.onClickShowPhoto);
        }

        public final boolean getEnableViewPhoto() {
            return this.enableViewPhoto;
        }

        public final String getId() {
            return this.id;
        }

        public final String getImageUrl() {
            return this.imageUrl;
        }

        public final String getName() {
            return this.name;
        }

        public final Function0 getOnClickShowPhoto() {
            return this.onClickShowPhoto;
        }

        public final String getTicketOrPassName() {
            return this.ticketOrPassName;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.imageUrl;
            return ((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isTicket)) * 31) + this.name.hashCode()) * 31) + this.ticketOrPassName.hashCode()) * 31) + Boolean.hashCode(this.enableViewPhoto)) * 31) + this.onClickShowPhoto.hashCode();
        }

        public final boolean isTicket() {
            return this.isTicket;
        }

        public String toString() {
            return "GuestInfo(id=" + this.id + ", imageUrl=" + this.imageUrl + ", isTicket=" + this.isTicket + ", name=" + this.name + ", ticketOrPassName=" + this.ticketOrPassName + ", enableViewPhoto=" + this.enableViewPhoto + ", onClickShowPhoto=" + this.onClickShowPhoto + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006#"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmItem$NoticeInfo;", "", RtspHeaders.DATE, "", "experienceImageUrl", "experienceName", "tags", "", "offerState", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmOfferState;", "guestsNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmOfferState;Ljava/lang/String;)V", "getDate", "()Ljava/lang/String;", "getExperienceImageUrl", "getExperienceName", "getTags", "()Ljava/util/List;", "getOfferState", "()Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmOfferState;", "getGuestsNumber", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NoticeInfo {
        private final String date;
        private final String experienceImageUrl;
        private final String experienceName;
        private final String guestsNumber;
        private final SHDRReviewAndConfirmOfferState offerState;
        private final List<String> tags;

        public NoticeInfo(String date, String str, String experienceName, List<String> list, SHDRReviewAndConfirmOfferState offerState, String str2) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(experienceName, "experienceName");
            Intrinsics.checkNotNullParameter(offerState, "offerState");
            this.date = date;
            this.experienceImageUrl = str;
            this.experienceName = experienceName;
            this.tags = list;
            this.offerState = offerState;
            this.guestsNumber = str2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NoticeInfo copy$default(NoticeInfo noticeInfo, String str, String str2, String str3, List list, SHDRReviewAndConfirmOfferState sHDRReviewAndConfirmOfferState, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = noticeInfo.date;
            }
            if ((i & 2) != 0) {
                str2 = noticeInfo.experienceImageUrl;
            }
            if ((i & 4) != 0) {
                str3 = noticeInfo.experienceName;
            }
            if ((i & 8) != 0) {
                list = noticeInfo.tags;
            }
            if ((i & 16) != 0) {
                sHDRReviewAndConfirmOfferState = noticeInfo.offerState;
            }
            if ((i & 32) != 0) {
                str4 = noticeInfo.guestsNumber;
            }
            SHDRReviewAndConfirmOfferState sHDRReviewAndConfirmOfferState2 = sHDRReviewAndConfirmOfferState;
            String str5 = str4;
            return noticeInfo.copy(str, str2, str3, list, sHDRReviewAndConfirmOfferState2, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDate() {
            return this.date;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getExperienceImageUrl() {
            return this.experienceImageUrl;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getExperienceName() {
            return this.experienceName;
        }

        public final List<String> component4() {
            return this.tags;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final SHDRReviewAndConfirmOfferState getOfferState() {
            return this.offerState;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getGuestsNumber() {
            return this.guestsNumber;
        }

        public final NoticeInfo copy(String date, String experienceImageUrl, String experienceName, List<String> tags, SHDRReviewAndConfirmOfferState offerState, String guestsNumber) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(experienceName, "experienceName");
            Intrinsics.checkNotNullParameter(offerState, "offerState");
            return new NoticeInfo(date, experienceImageUrl, experienceName, tags, offerState, guestsNumber);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NoticeInfo)) {
                return false;
            }
            NoticeInfo noticeInfo = (NoticeInfo) other;
            return Intrinsics.areEqual(this.date, noticeInfo.date) && Intrinsics.areEqual(this.experienceImageUrl, noticeInfo.experienceImageUrl) && Intrinsics.areEqual(this.experienceName, noticeInfo.experienceName) && Intrinsics.areEqual(this.tags, noticeInfo.tags) && Intrinsics.areEqual(this.offerState, noticeInfo.offerState) && Intrinsics.areEqual(this.guestsNumber, noticeInfo.guestsNumber);
        }

        public final String getDate() {
            return this.date;
        }

        public final String getExperienceImageUrl() {
            return this.experienceImageUrl;
        }

        public final String getExperienceName() {
            return this.experienceName;
        }

        public final String getGuestsNumber() {
            return this.guestsNumber;
        }

        public final SHDRReviewAndConfirmOfferState getOfferState() {
            return this.offerState;
        }

        public final List<String> getTags() {
            return this.tags;
        }

        public int hashCode() {
            int iHashCode = this.date.hashCode() * 31;
            String str = this.experienceImageUrl;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.experienceName.hashCode()) * 31;
            List<String> list = this.tags;
            int iHashCode3 = (((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.offerState.hashCode()) * 31;
            String str2 = this.guestsNumber;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "NoticeInfo(date=" + this.date + ", experienceImageUrl=" + this.experienceImageUrl + ", experienceName=" + this.experienceName + ", tags=" + this.tags + ", offerState=" + this.offerState + ", guestsNumber=" + this.guestsNumber + ")";
        }
    }

    private SHDRReviewAndConfirmItem() {
    }

    public /* synthetic */ SHDRReviewAndConfirmItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
