package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.hawkeye.domain.HawkeyeAssignableGuests;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.analytics.HawkeyeChangeThemeAnalyticsHelper;
import com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeOtaUpdateScreenConfig;
import com.disney.wdpro.hawkeye.ui.hub.manage.settings.HawkeyeSettingsModalActivity;
import com.disney.wdpro.hawkeye.ui.link.HawkeyePairingFlowActivity;
import com.disney.wdpro.hawkeye.ui.link.assignAdmission.HawkeyeAssignAdmissionActivity;
import hy.c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/HawkeyeMbpNavigationDestination;", "Landroid/os/Parcelable;", "<init>", "()V", "UpdateScreen", "SettingsScreen", "DLRChangeThemeScreen", "DLRAssignAdmissionScreen", "PairScreen", "DLRPhotoPassPopupScreen", "ActiveFeaturesScreen", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/HawkeyeMbpNavigationDestination$ActiveFeaturesScreen;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/HawkeyeMbpNavigationDestination$DLRAssignAdmissionScreen;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/HawkeyeMbpNavigationDestination$DLRChangeThemeScreen;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/HawkeyeMbpNavigationDestination$DLRPhotoPassPopupScreen;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/HawkeyeMbpNavigationDestination$PairScreen;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/HawkeyeMbpNavigationDestination$SettingsScreen;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/HawkeyeMbpNavigationDestination$UpdateScreen;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class HawkeyeMbpNavigationDestination implements Parcelable {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0012\u0010\tJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/HawkeyeMbpNavigationDestination$ActiveFeaturesScreen;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/HawkeyeMbpNavigationDestination;", "", "feature", "variant", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "b", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ActiveFeaturesScreen extends HawkeyeMbpNavigationDestination {

        @NotNull
        private final String feature;

        @NotNull
        private final String variant;

        @NotNull
        public static final Parcelable.Creator<ActiveFeaturesScreen> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<ActiveFeaturesScreen> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ActiveFeaturesScreen createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ActiveFeaturesScreen(parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ActiveFeaturesScreen[] newArray(int i) {
                return new ActiveFeaturesScreen[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ActiveFeaturesScreen(@NotNull String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "feature");
            Intrinsics.checkNotNullParameter(str2, "variant");
            this.feature = str;
            this.variant = str2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getFeature() {
            return this.feature;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getVariant() {
            return this.variant;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActiveFeaturesScreen)) {
                return false;
            }
            ActiveFeaturesScreen activeFeaturesScreen = (ActiveFeaturesScreen) other;
            return Intrinsics.areEqual(this.feature, activeFeaturesScreen.feature) && Intrinsics.areEqual(this.variant, activeFeaturesScreen.variant);
        }

        public int hashCode() {
            return (this.feature.hashCode() * 31) + this.variant.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActiveFeaturesScreen(feature=" + this.feature + ", variant=" + this.variant + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.feature);
            dest.writeString(this.variant);
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0015\u0010\fJ\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/HawkeyeMbpNavigationDestination$DLRChangeThemeScreen;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/HawkeyeMbpNavigationDestination;", "", "vid", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;", "mbpDetailsInfo", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/analytics/HawkeyeChangeThemeAnalyticsHelper$AnalyticsData;", "analyticsData", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/analytics/HawkeyeChangeThemeAnalyticsHelper$AnalyticsData;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;", "b", "()Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/analytics/HawkeyeChangeThemeAnalyticsHelper$AnalyticsData;", "a", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/analytics/HawkeyeChangeThemeAnalyticsHelper$AnalyticsData;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DLRChangeThemeScreen extends HawkeyeMbpNavigationDestination {

        @NotNull
        private final HawkeyeChangeThemeAnalyticsHelper.AnalyticsData analyticsData;

        @NotNull
        private final HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo mbpDetailsInfo;

        @NotNull
        private final String vid;

        @NotNull
        public static final Parcelable.Creator<DLRChangeThemeScreen> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<DLRChangeThemeScreen> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DLRChangeThemeScreen createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new DLRChangeThemeScreen(parcel.readString(), parcel.readParcelable(DLRChangeThemeScreen.class.getClassLoader()), HawkeyeChangeThemeAnalyticsHelper.AnalyticsData.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DLRChangeThemeScreen[] newArray(int i) {
                return new DLRChangeThemeScreen[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DLRChangeThemeScreen(@NotNull String str, @NotNull HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo hawkeyeMBPDetailsInfo, @NotNull HawkeyeChangeThemeAnalyticsHelper.AnalyticsData analyticsData) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "vid");
            Intrinsics.checkNotNullParameter(hawkeyeMBPDetailsInfo, "mbpDetailsInfo");
            Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
            this.vid = str;
            this.mbpDetailsInfo = hawkeyeMBPDetailsInfo;
            this.analyticsData = analyticsData;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeChangeThemeAnalyticsHelper.AnalyticsData getAnalyticsData() {
            return this.analyticsData;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo getMbpDetailsInfo() {
            return this.mbpDetailsInfo;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getVid() {
            return this.vid;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DLRChangeThemeScreen)) {
                return false;
            }
            DLRChangeThemeScreen dLRChangeThemeScreen = (DLRChangeThemeScreen) other;
            return Intrinsics.areEqual(this.vid, dLRChangeThemeScreen.vid) && Intrinsics.areEqual(this.mbpDetailsInfo, dLRChangeThemeScreen.mbpDetailsInfo) && Intrinsics.areEqual(this.analyticsData, dLRChangeThemeScreen.analyticsData);
        }

        public int hashCode() {
            return (((this.vid.hashCode() * 31) + this.mbpDetailsInfo.hashCode()) * 31) + this.analyticsData.hashCode();
        }

        @NotNull
        public String toString() {
            return "DLRChangeThemeScreen(vid=" + this.vid + ", mbpDetailsInfo=" + this.mbpDetailsInfo + ", analyticsData=" + this.analyticsData + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.vid);
            dest.writeParcelable(this.mbpDetailsInfo, flags);
            this.analyticsData.writeToParcel(dest, flags);
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\bJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/HawkeyeMbpNavigationDestination$DLRPhotoPassPopupScreen;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/HawkeyeMbpNavigationDestination;", "", c.EXTERNAL_NUMBER, "<init>", "(Ljava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DLRPhotoPassPopupScreen extends HawkeyeMbpNavigationDestination {

        @NotNull
        private final String externalNumber;

        @NotNull
        public static final Parcelable.Creator<DLRPhotoPassPopupScreen> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<DLRPhotoPassPopupScreen> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DLRPhotoPassPopupScreen createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new DLRPhotoPassPopupScreen(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DLRPhotoPassPopupScreen[] newArray(int i) {
                return new DLRPhotoPassPopupScreen[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DLRPhotoPassPopupScreen(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, c.EXTERNAL_NUMBER);
            this.externalNumber = str;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getExternalNumber() {
            return this.externalNumber;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DLRPhotoPassPopupScreen) && Intrinsics.areEqual(this.externalNumber, ((DLRPhotoPassPopupScreen) other).externalNumber);
        }

        public int hashCode() {
            return this.externalNumber.hashCode();
        }

        @NotNull
        public String toString() {
            return "DLRPhotoPassPopupScreen(externalNumber=" + this.externalNumber + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.externalNumber);
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\bJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/HawkeyeMbpNavigationDestination$PairScreen;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/HawkeyeMbpNavigationDestination;", "Lcom/disney/wdpro/hawkeye/ui/link/HawkeyePairingFlowActivity$HawkeyePairingData;", "params", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/link/HawkeyePairingFlowActivity$HawkeyePairingData;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/ui/link/HawkeyePairingFlowActivity$HawkeyePairingData;", "a", "()Lcom/disney/wdpro/hawkeye/ui/link/HawkeyePairingFlowActivity$HawkeyePairingData;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PairScreen extends HawkeyeMbpNavigationDestination {

        @NotNull
        private final HawkeyePairingFlowActivity.HawkeyePairingData params;

        @NotNull
        public static final Parcelable.Creator<PairScreen> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<PairScreen> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PairScreen createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new PairScreen(HawkeyePairingFlowActivity.HawkeyePairingData.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final PairScreen[] newArray(int i) {
                return new PairScreen[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PairScreen(@NotNull HawkeyePairingFlowActivity.HawkeyePairingData hawkeyePairingData) {
            super(null);
            Intrinsics.checkNotNullParameter(hawkeyePairingData, "params");
            this.params = hawkeyePairingData;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyePairingFlowActivity.HawkeyePairingData getParams() {
            return this.params;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PairScreen) && Intrinsics.areEqual(this.params, ((PairScreen) other).params);
        }

        public int hashCode() {
            return this.params.hashCode();
        }

        @NotNull
        public String toString() {
            return "PairScreen(params=" + this.params + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.params.writeToParcel(dest, flags);
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\bJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/HawkeyeMbpNavigationDestination$SettingsScreen;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/HawkeyeMbpNavigationDestination;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/HawkeyeSettingsModalActivity$HawkeyeSettingsData;", "settingsData", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/HawkeyeSettingsModalActivity$HawkeyeSettingsData;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/HawkeyeSettingsModalActivity$HawkeyeSettingsData;", "a", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/HawkeyeSettingsModalActivity$HawkeyeSettingsData;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SettingsScreen extends HawkeyeMbpNavigationDestination {

        @NotNull
        private final HawkeyeSettingsModalActivity.HawkeyeSettingsData settingsData;

        @NotNull
        public static final Parcelable.Creator<SettingsScreen> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<SettingsScreen> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SettingsScreen createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new SettingsScreen(HawkeyeSettingsModalActivity.HawkeyeSettingsData.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SettingsScreen[] newArray(int i) {
                return new SettingsScreen[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SettingsScreen(@NotNull HawkeyeSettingsModalActivity.HawkeyeSettingsData hawkeyeSettingsData) {
            super(null);
            Intrinsics.checkNotNullParameter(hawkeyeSettingsData, "settingsData");
            this.settingsData = hawkeyeSettingsData;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeSettingsModalActivity.HawkeyeSettingsData getSettingsData() {
            return this.settingsData;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SettingsScreen) && Intrinsics.areEqual(this.settingsData, ((SettingsScreen) other).settingsData);
        }

        public int hashCode() {
            return this.settingsData.hashCode();
        }

        @NotNull
        public String toString() {
            return "SettingsScreen(settingsData=" + this.settingsData + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.settingsData.writeToParcel(dest, flags);
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\bJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/HawkeyeMbpNavigationDestination$UpdateScreen;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/HawkeyeMbpNavigationDestination;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;", "updateScreenConfig", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;", "a", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UpdateScreen extends HawkeyeMbpNavigationDestination {

        @NotNull
        private final HawkeyeOtaUpdateScreenConfig updateScreenConfig;

        @NotNull
        public static final Parcelable.Creator<UpdateScreen> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<UpdateScreen> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final UpdateScreen createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new UpdateScreen((HawkeyeOtaUpdateScreenConfig) parcel.readParcelable(UpdateScreen.class.getClassLoader()));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final UpdateScreen[] newArray(int i) {
                return new UpdateScreen[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateScreen(@NotNull HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfig) {
            super(null);
            Intrinsics.checkNotNullParameter(hawkeyeOtaUpdateScreenConfig, "updateScreenConfig");
            this.updateScreenConfig = hawkeyeOtaUpdateScreenConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeOtaUpdateScreenConfig getUpdateScreenConfig() {
            return this.updateScreenConfig;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateScreen) && Intrinsics.areEqual(this.updateScreenConfig, ((UpdateScreen) other).updateScreenConfig);
        }

        public int hashCode() {
            return this.updateScreenConfig.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpdateScreen(updateScreenConfig=" + this.updateScreenConfig + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.updateScreenConfig, flags);
        }
    }

    public /* synthetic */ HawkeyeMbpNavigationDestination(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private HawkeyeMbpNavigationDestination() {
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\"\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b&\u0010\u0016¨\u0006'"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/HawkeyeMbpNavigationDestination$DLRAssignAdmissionScreen;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/HawkeyeMbpNavigationDestination;", "", "swid", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$b;", "flowType", c.EXTERNAL_NUMBER, "Lcom/disney/wdpro/hawkeye/domain/HawkeyeAssignableGuests;", "assignableGuests", "currentlyAssignedGuestAdmissionId", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$b;Ljava/lang/String;Lcom/disney/wdpro/hawkeye/domain/HawkeyeAssignableGuests;Ljava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$b;", "c", "()Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$b;", "b", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeAssignableGuests;", "getAssignableGuests", "()Lcom/disney/wdpro/hawkeye/domain/HawkeyeAssignableGuests;", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DLRAssignAdmissionScreen extends HawkeyeMbpNavigationDestination {

        @Nullable
        private final HawkeyeAssignableGuests assignableGuests;

        @Nullable
        private final String currentlyAssignedGuestAdmissionId;

        @NotNull
        private final String externalNumber;

        @NotNull
        private final HawkeyeAssignAdmissionActivity.b flowType;

        @NotNull
        private final String swid;

        @NotNull
        public static final Parcelable.Creator<DLRAssignAdmissionScreen> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<DLRAssignAdmissionScreen> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DLRAssignAdmissionScreen createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new DLRAssignAdmissionScreen(parcel.readString(), HawkeyeAssignAdmissionActivity.b.valueOf(parcel.readString()), parcel.readString(), parcel.readParcelable(DLRAssignAdmissionScreen.class.getClassLoader()), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DLRAssignAdmissionScreen[] newArray(int i) {
                return new DLRAssignAdmissionScreen[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DLRAssignAdmissionScreen(@NotNull String str, @NotNull HawkeyeAssignAdmissionActivity.b bVar, @NotNull String str2, @Nullable HawkeyeAssignableGuests hawkeyeAssignableGuests, @Nullable String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "swid");
            Intrinsics.checkNotNullParameter(bVar, "flowType");
            Intrinsics.checkNotNullParameter(str2, c.EXTERNAL_NUMBER);
            this.swid = str;
            this.flowType = bVar;
            this.externalNumber = str2;
            this.assignableGuests = hawkeyeAssignableGuests;
            this.currentlyAssignedGuestAdmissionId = str3;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCurrentlyAssignedGuestAdmissionId() {
            return this.currentlyAssignedGuestAdmissionId;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getExternalNumber() {
            return this.externalNumber;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeAssignAdmissionActivity.b getFlowType() {
            return this.flowType;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getSwid() {
            return this.swid;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DLRAssignAdmissionScreen)) {
                return false;
            }
            DLRAssignAdmissionScreen dLRAssignAdmissionScreen = (DLRAssignAdmissionScreen) other;
            return Intrinsics.areEqual(this.swid, dLRAssignAdmissionScreen.swid) && this.flowType == dLRAssignAdmissionScreen.flowType && Intrinsics.areEqual(this.externalNumber, dLRAssignAdmissionScreen.externalNumber) && Intrinsics.areEqual(this.assignableGuests, dLRAssignAdmissionScreen.assignableGuests) && Intrinsics.areEqual(this.currentlyAssignedGuestAdmissionId, dLRAssignAdmissionScreen.currentlyAssignedGuestAdmissionId);
        }

        public int hashCode() {
            int iHashCode = ((((this.swid.hashCode() * 31) + this.flowType.hashCode()) * 31) + this.externalNumber.hashCode()) * 31;
            HawkeyeAssignableGuests hawkeyeAssignableGuests = this.assignableGuests;
            int iHashCode2 = (iHashCode + (hawkeyeAssignableGuests == null ? 0 : hawkeyeAssignableGuests.hashCode())) * 31;
            String str = this.currentlyAssignedGuestAdmissionId;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DLRAssignAdmissionScreen(swid=" + this.swid + ", flowType=" + this.flowType + ", externalNumber=" + this.externalNumber + ", assignableGuests=" + this.assignableGuests + ", currentlyAssignedGuestAdmissionId=" + this.currentlyAssignedGuestAdmissionId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.swid);
            dest.writeString(this.flowType.name());
            dest.writeString(this.externalNumber);
            dest.writeParcelable(this.assignableGuests, flags);
            dest.writeString(this.currentlyAssignedGuestAdmissionId);
        }

        public /* synthetic */ DLRAssignAdmissionScreen(String str, HawkeyeAssignAdmissionActivity.b bVar, String str2, HawkeyeAssignableGuests hawkeyeAssignableGuests, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, bVar, str2, (i & 8) != 0 ? null : hawkeyeAssignableGuests, (i & 16) != 0 ? null : str3);
        }
    }
}
