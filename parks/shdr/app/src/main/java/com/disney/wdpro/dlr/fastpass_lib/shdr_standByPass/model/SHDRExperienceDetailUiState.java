package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRExperienceDetailUiState;", "", "<init>", "()V", "Available", "NotAvailable", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRExperienceDetailUiState$Available;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRExperienceDetailUiState$NotAvailable;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SHDRExperienceDetailUiState {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRExperienceDetailUiState$Available;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRExperienceDetailUiState;", "playTime", "", "timeWindowStr", "buttonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPlayTime", "()Ljava/lang/String;", "getTimeWindowStr", "getButtonText", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Available extends SHDRExperienceDetailUiState {
        private final String buttonText;
        private final String playTime;
        private final String timeWindowStr;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Available(String playTime, String timeWindowStr, String buttonText) {
            super(null);
            Intrinsics.checkNotNullParameter(playTime, "playTime");
            Intrinsics.checkNotNullParameter(timeWindowStr, "timeWindowStr");
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            this.playTime = playTime;
            this.timeWindowStr = timeWindowStr;
            this.buttonText = buttonText;
        }

        public static /* synthetic */ Available copy$default(Available available, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = available.playTime;
            }
            if ((i & 2) != 0) {
                str2 = available.timeWindowStr;
            }
            if ((i & 4) != 0) {
                str3 = available.buttonText;
            }
            return available.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPlayTime() {
            return this.playTime;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTimeWindowStr() {
            return this.timeWindowStr;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getButtonText() {
            return this.buttonText;
        }

        public final Available copy(String playTime, String timeWindowStr, String buttonText) {
            Intrinsics.checkNotNullParameter(playTime, "playTime");
            Intrinsics.checkNotNullParameter(timeWindowStr, "timeWindowStr");
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            return new Available(playTime, timeWindowStr, buttonText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Available)) {
                return false;
            }
            Available available = (Available) other;
            return Intrinsics.areEqual(this.playTime, available.playTime) && Intrinsics.areEqual(this.timeWindowStr, available.timeWindowStr) && Intrinsics.areEqual(this.buttonText, available.buttonText);
        }

        public final String getButtonText() {
            return this.buttonText;
        }

        public final String getPlayTime() {
            return this.playTime;
        }

        public final String getTimeWindowStr() {
            return this.timeWindowStr;
        }

        public int hashCode() {
            return (((this.playTime.hashCode() * 31) + this.timeWindowStr.hashCode()) * 31) + this.buttonText.hashCode();
        }

        public String toString() {
            return "Available(playTime=" + this.playTime + ", timeWindowStr=" + this.timeWindowStr + ", buttonText=" + this.buttonText + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRExperienceDetailUiState$NotAvailable;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRExperienceDetailUiState;", "notice", "", "buttonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getNotice", "()Ljava/lang/String;", "getButtonText", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NotAvailable extends SHDRExperienceDetailUiState {
        private final String buttonText;
        private final String notice;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotAvailable(String notice, String buttonText) {
            super(null);
            Intrinsics.checkNotNullParameter(notice, "notice");
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            this.notice = notice;
            this.buttonText = buttonText;
        }

        public static /* synthetic */ NotAvailable copy$default(NotAvailable notAvailable, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = notAvailable.notice;
            }
            if ((i & 2) != 0) {
                str2 = notAvailable.buttonText;
            }
            return notAvailable.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNotice() {
            return this.notice;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getButtonText() {
            return this.buttonText;
        }

        public final NotAvailable copy(String notice, String buttonText) {
            Intrinsics.checkNotNullParameter(notice, "notice");
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            return new NotAvailable(notice, buttonText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotAvailable)) {
                return false;
            }
            NotAvailable notAvailable = (NotAvailable) other;
            return Intrinsics.areEqual(this.notice, notAvailable.notice) && Intrinsics.areEqual(this.buttonText, notAvailable.buttonText);
        }

        public final String getButtonText() {
            return this.buttonText;
        }

        public final String getNotice() {
            return this.notice;
        }

        public int hashCode() {
            return (this.notice.hashCode() * 31) + this.buttonText.hashCode();
        }

        public String toString() {
            return "NotAvailable(notice=" + this.notice + ", buttonText=" + this.buttonText + ")";
        }
    }

    private SHDRExperienceDetailUiState() {
    }

    public /* synthetic */ SHDRExperienceDetailUiState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
