package com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.analytics;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import hu.c;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/analytics/HawkeyeChangeThemeAnalyticsHelper;", "", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", "oldColorId", "newColorId", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/analytics/HawkeyeChangeThemeAnalyticsHelper$AnalyticsData;", "analyticsData", "", "c", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/analytics/HawkeyeChangeThemeAnalyticsHelper$AnalyticsData;)V", "oldColor", "newColor", "b", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/analytics/HawkeyeChangeThemeAnalyticsHelper$AnalyticsData;)V", "Ljava/lang/String;", "Lcom/disney/wdpro/analytics/k;", "AnalyticsData", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HawkeyeChangeThemeAnalyticsHelper {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final String callingClass;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000bJ\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000b¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/analytics/HawkeyeChangeThemeAnalyticsHelper$AnalyticsData;", "Landroid/os/Parcelable;", "", "isPrimary", "", "productsString", "", "productCount", "<init>", "(ZLjava/lang/String;I)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "c", "()Z", "Ljava/lang/String;", "b", "I", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AnalyticsData implements Parcelable {
        private final boolean isPrimary;
        private final int productCount;

        @NotNull
        private final String productsString;

        @NotNull
        public static final Parcelable.Creator<AnalyticsData> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<AnalyticsData> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AnalyticsData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new AnalyticsData(parcel.readInt() != 0, parcel.readString(), parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AnalyticsData[] newArray(int i) {
                return new AnalyticsData[i];
            }
        }

        public AnalyticsData(boolean z, @NotNull String str, int i) {
            Intrinsics.checkNotNullParameter(str, "productsString");
            this.isPrimary = z;
            this.productsString = str;
            this.productCount = i;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getProductCount() {
            return this.productCount;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getProductsString() {
            return this.productsString;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIsPrimary() {
            return this.isPrimary;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnalyticsData)) {
                return false;
            }
            AnalyticsData analyticsData = (AnalyticsData) other;
            return this.isPrimary == analyticsData.isPrimary && Intrinsics.areEqual(this.productsString, analyticsData.productsString) && this.productCount == analyticsData.productCount;
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.isPrimary) * 31) + this.productsString.hashCode()) * 31) + Integer.hashCode(this.productCount);
        }

        @NotNull
        public String toString() {
            return "AnalyticsData(isPrimary=" + this.isPrimary + ", productsString=" + this.productsString + ", productCount=" + this.productCount + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.isPrimary ? 1 : 0);
            dest.writeString(this.productsString);
            dest.writeInt(this.productCount);
        }
    }

    @Inject
    public HawkeyeChangeThemeAnalyticsHelper(@MACallingClass @NotNull String str, @NotNull k kVar) {
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
        this.analyticsHelper = kVar;
    }

    private final String a(String oldColorId, String newColorId) {
        return "LEDColor:Default:" + oldColorId + "\nLEDColor:Custom:" + newColorId;
    }

    public final void b(@NotNull String oldColor, @NotNull String newColor, @NotNull AnalyticsData analyticsData) {
        Intrinsics.checkNotNullParameter(oldColor, "oldColor");
        Intrinsics.checkNotNullParameter(newColor, "newColor");
        Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
        this.analyticsHelper.b("LightThemes_SaveSelections", MapsKt.mapOf(new Pair[]{TuplesKt.to("view.type", "MagicBandPlus"), TuplesKt.to("s.list2", a(oldColor, newColor)), TuplesKt.to("participant", analyticsData.getIsPrimary() ? "Primary" : "FnF"), TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMoreDetails"), TuplesKt.to("&&events", c.Companion.e(analyticsData.getIsPrimary(), Integer.valueOf(analyticsData.getProductCount()))), TuplesKt.to(AnalyticsContextData.PRODUCT_STRING, analyticsData.getProductsString())}));
    }

    public final void c(@NotNull AnalyticsData analyticsData) {
        Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
        this.analyticsHelper.d("tools/magicbandsandmore/managedetails/magicbandplus/lightthemes", this.callingClass, MapsKt.mapOf(new Pair[]{TuplesKt.to("view.type", "MagicBandPlus"), TuplesKt.to("participant", analyticsData.getIsPrimary() ? "Primary" : "FnF"), TuplesKt.to(AnalyticsContextData.PRODUCT_STRING, analyticsData.getProductsString())}));
    }
}
