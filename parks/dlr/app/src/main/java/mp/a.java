package mp;

import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0005\u001a\u0012\u001c\u001d\tB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lmp/a;", "Ljp/a;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "Lmp/a$a;", "params", StringUtils.EMPTY, "d", "(Lmp/a$a;)V", "Lmp/a$e;", "h", "(Lmp/a$e;)V", "Lmp/a$c;", "f", "(Lmp/a$c;)V", "Lmp/a$b;", "e", "(Lmp/a$b;)V", "Lmp/a$d;", "g", "(Lmp/a$d;)V", StringUtils.EMPTY, "tag", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "c", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends jp.a {
    public static final int $stable = 8;

    @NotNull
    private final String tag;

    /* JADX INFO: renamed from: mp.a$a, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0019\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, d2 = {"Lmp/a$a;", StringUtils.EMPTY, StringUtils.EMPTY, "location", "park", "pageDetailName", "oneSourceId", "alertTitle", "alertMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "f", "e", "d", "b", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackBuildYourOrderErrorStateParams {
        public static final int $stable = 0;

        @Nullable
        private final String alertMessage;

        @Nullable
        private final String alertTitle;

        @Nullable
        private final String location;

        @Nullable
        private final String oneSourceId;

        @Nullable
        private final String pageDetailName;

        @Nullable
        private final String park;

        public TrackBuildYourOrderErrorStateParams(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
            this.location = str;
            this.park = str2;
            this.pageDetailName = str3;
            this.oneSourceId = str4;
            this.alertTitle = str5;
            this.alertMessage = str6;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAlertMessage() {
            return this.alertMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getAlertTitle() {
            return this.alertTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getLocation() {
            return this.location;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getPageDetailName() {
            return this.pageDetailName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackBuildYourOrderErrorStateParams)) {
                return false;
            }
            TrackBuildYourOrderErrorStateParams trackBuildYourOrderErrorStateParams = (TrackBuildYourOrderErrorStateParams) other;
            return Intrinsics.areEqual(this.location, trackBuildYourOrderErrorStateParams.location) && Intrinsics.areEqual(this.park, trackBuildYourOrderErrorStateParams.park) && Intrinsics.areEqual(this.pageDetailName, trackBuildYourOrderErrorStateParams.pageDetailName) && Intrinsics.areEqual(this.oneSourceId, trackBuildYourOrderErrorStateParams.oneSourceId) && Intrinsics.areEqual(this.alertTitle, trackBuildYourOrderErrorStateParams.alertTitle) && Intrinsics.areEqual(this.alertMessage, trackBuildYourOrderErrorStateParams.alertMessage);
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getPark() {
            return this.park;
        }

        public int hashCode() {
            String str = this.location;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.park;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.pageDetailName;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.oneSourceId;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.alertTitle;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.alertMessage;
            return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TrackBuildYourOrderErrorStateParams(location=" + this.location + ", park=" + this.park + ", pageDetailName=" + this.pageDetailName + ", oneSourceId=" + this.oneSourceId + ", alertTitle=" + this.alertTitle + ", alertMessage=" + this.alertMessage + ")";
        }
    }

    /* JADX INFO: renamed from: mp.a$b, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lmp/a$b;", StringUtils.EMPTY, StringUtils.EMPTY, "pageDetailName", "oneSourceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackDismissActionParams {
        public static final int $stable = 0;

        @Nullable
        private final String oneSourceId;

        @Nullable
        private final String pageDetailName;

        public TrackDismissActionParams(@Nullable String str, @Nullable String str2) {
            this.pageDetailName = str;
            this.oneSourceId = str2;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getPageDetailName() {
            return this.pageDetailName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackDismissActionParams)) {
                return false;
            }
            TrackDismissActionParams trackDismissActionParams = (TrackDismissActionParams) other;
            return Intrinsics.areEqual(this.pageDetailName, trackDismissActionParams.pageDetailName) && Intrinsics.areEqual(this.oneSourceId, trackDismissActionParams.oneSourceId);
        }

        public int hashCode() {
            String str = this.pageDetailName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.oneSourceId;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TrackDismissActionParams(pageDetailName=" + this.pageDetailName + ", oneSourceId=" + this.oneSourceId + ")";
        }
    }

    /* JADX INFO: renamed from: mp.a$c, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"Lmp/a$c;", StringUtils.EMPTY, StringUtils.EMPTY, "pageDetailName", "oneSourceId", "alertMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "b", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackMakeAnewSelectionActionParams {
        public static final int $stable = 0;

        @Nullable
        private final String alertMessage;

        @Nullable
        private final String oneSourceId;

        @Nullable
        private final String pageDetailName;

        public TrackMakeAnewSelectionActionParams(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.pageDetailName = str;
            this.oneSourceId = str2;
            this.alertMessage = str3;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAlertMessage() {
            return this.alertMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPageDetailName() {
            return this.pageDetailName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackMakeAnewSelectionActionParams)) {
                return false;
            }
            TrackMakeAnewSelectionActionParams trackMakeAnewSelectionActionParams = (TrackMakeAnewSelectionActionParams) other;
            return Intrinsics.areEqual(this.pageDetailName, trackMakeAnewSelectionActionParams.pageDetailName) && Intrinsics.areEqual(this.oneSourceId, trackMakeAnewSelectionActionParams.oneSourceId) && Intrinsics.areEqual(this.alertMessage, trackMakeAnewSelectionActionParams.alertMessage);
        }

        public int hashCode() {
            String str = this.pageDetailName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.oneSourceId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.alertMessage;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TrackMakeAnewSelectionActionParams(pageDetailName=" + this.pageDetailName + ", oneSourceId=" + this.oneSourceId + ", alertMessage=" + this.alertMessage + ")";
        }
    }

    /* JADX INFO: renamed from: mp.a$d, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lmp/a$d;", StringUtils.EMPTY, StringUtils.EMPTY, "pageDetailName", "oneSourceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackSelectANewTimeActionParams {
        public static final int $stable = 0;

        @Nullable
        private final String oneSourceId;

        @Nullable
        private final String pageDetailName;

        public TrackSelectANewTimeActionParams(@Nullable String str, @Nullable String str2) {
            this.pageDetailName = str;
            this.oneSourceId = str2;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getPageDetailName() {
            return this.pageDetailName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackSelectANewTimeActionParams)) {
                return false;
            }
            TrackSelectANewTimeActionParams trackSelectANewTimeActionParams = (TrackSelectANewTimeActionParams) other;
            return Intrinsics.areEqual(this.pageDetailName, trackSelectANewTimeActionParams.pageDetailName) && Intrinsics.areEqual(this.oneSourceId, trackSelectANewTimeActionParams.oneSourceId);
        }

        public int hashCode() {
            String str = this.pageDetailName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.oneSourceId;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TrackSelectANewTimeActionParams(pageDetailName=" + this.pageDetailName + ", oneSourceId=" + this.oneSourceId + ")";
        }
    }

    /* JADX INFO: renamed from: mp.a$e, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"Lmp/a$e;", StringUtils.EMPTY, StringUtils.EMPTY, "linkType", "pageDetailName", "oneSourceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "c", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackSelectThisTimeActionParams {
        public static final int $stable = 0;

        @Nullable
        private final String linkType;

        @Nullable
        private final String oneSourceId;

        @Nullable
        private final String pageDetailName;

        public TrackSelectThisTimeActionParams(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.linkType = str;
            this.pageDetailName = str2;
            this.oneSourceId = str3;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLinkType() {
            return this.linkType;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPageDetailName() {
            return this.pageDetailName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackSelectThisTimeActionParams)) {
                return false;
            }
            TrackSelectThisTimeActionParams trackSelectThisTimeActionParams = (TrackSelectThisTimeActionParams) other;
            return Intrinsics.areEqual(this.linkType, trackSelectThisTimeActionParams.linkType) && Intrinsics.areEqual(this.pageDetailName, trackSelectThisTimeActionParams.pageDetailName) && Intrinsics.areEqual(this.oneSourceId, trackSelectThisTimeActionParams.oneSourceId);
        }

        public int hashCode() {
            String str = this.linkType;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.pageDetailName;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.oneSourceId;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TrackSelectThisTimeActionParams(linkType=" + this.linkType + ", pageDetailName=" + this.pageDetailName + ", oneSourceId=" + this.oneSourceId + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public a(@NotNull com.disney.wdpro.analytics.k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        String simpleName = Reflection.getOrCreateKotlinClass(a.class).getSimpleName();
        this.tag = simpleName == null ? StringUtils.EMPTY : simpleName;
    }

    @Override // jp.a
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getTag() {
        return this.tag;
    }

    public final void d(@NotNull TrackBuildYourOrderErrorStateParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        map.put("entity.type", "Dining");
        String location = params.getLocation();
        String str = StringUtils.EMPTY;
        if (location == null) {
            location = StringUtils.EMPTY;
        }
        map.put("location", location);
        String park = params.getPark();
        if (park == null) {
            park = StringUtils.EMPTY;
        }
        map.put("park", park);
        String pageDetailName = params.getPageDetailName();
        if (pageDetailName == null) {
            pageDetailName = StringUtils.EMPTY;
        }
        map.put("page.detailname", pageDetailName);
        String oneSourceId = params.getOneSourceId();
        if (oneSourceId == null) {
            oneSourceId = StringUtils.EMPTY;
        }
        map.put("onesourceid", oneSourceId);
        String alertTitle = params.getAlertTitle();
        if (alertTitle == null) {
            alertTitle = StringUtils.EMPTY;
        }
        map.put("alert.title", alertTitle);
        String alertMessage = params.getAlertMessage();
        if (alertMessage != null) {
            str = alertMessage;
        }
        map.put("alert.message", str);
        c("tools/mobileorder/buildyourordererror", map);
    }

    public final void e(@NotNull TrackDismissActionParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        map.put("link.category", "MobileOrder");
        String pageDetailName = params.getPageDetailName();
        String str = StringUtils.EMPTY;
        if (pageDetailName == null) {
            pageDetailName = StringUtils.EMPTY;
        }
        map.put("page.detailname", pageDetailName);
        String oneSourceId = params.getOneSourceId();
        if (oneSourceId != null) {
            str = oneSourceId;
        }
        map.put("onesourceid", str);
        b("Dismiss", map);
    }

    public final void f(@NotNull TrackMakeAnewSelectionActionParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        map.put("link.category", "MobileOrder");
        String pageDetailName = params.getPageDetailName();
        String str = StringUtils.EMPTY;
        if (pageDetailName == null) {
            pageDetailName = StringUtils.EMPTY;
        }
        map.put("page.detailname", pageDetailName);
        String oneSourceId = params.getOneSourceId();
        if (oneSourceId != null) {
            str = oneSourceId;
        }
        map.put("onesourceid", str);
        String alertMessage = params.getAlertMessage();
        if (alertMessage != null && !StringsKt.isBlank(alertMessage)) {
            map.put("alert.message", params.getAlertMessage());
        }
        b("MakeANewSelection", map);
    }

    public final void g(@NotNull TrackSelectANewTimeActionParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        map.put("link.category", "MobileOrder");
        String pageDetailName = params.getPageDetailName();
        String str = StringUtils.EMPTY;
        if (pageDetailName == null) {
            pageDetailName = StringUtils.EMPTY;
        }
        map.put("page.detailname", pageDetailName);
        String oneSourceId = params.getOneSourceId();
        if (oneSourceId != null) {
            str = oneSourceId;
        }
        map.put("onesourceid", str);
        b("SelectANewTime", map);
    }

    public final void h(@NotNull TrackSelectThisTimeActionParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        map.put("link.category", "MobileOrder");
        String linkType = params.getLinkType();
        String str = StringUtils.EMPTY;
        if (linkType == null) {
            linkType = StringUtils.EMPTY;
        }
        map.put("link.type", linkType);
        String pageDetailName = params.getPageDetailName();
        if (pageDetailName == null) {
            pageDetailName = StringUtils.EMPTY;
        }
        map.put("page.detailname", pageDetailName);
        String oneSourceId = params.getOneSourceId();
        if (oneSourceId != null) {
            str = oneSourceId;
        }
        map.put("onesourceid", str);
        b("ContinueWithThisTime", map);
    }
}
