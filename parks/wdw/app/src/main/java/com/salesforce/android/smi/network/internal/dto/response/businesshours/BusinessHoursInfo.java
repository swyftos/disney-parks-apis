package com.salesforce.android.smi.network.internal.dto.response.businesshours;

import com.squareup.moshi.JsonClass;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\nJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\nHÆ\u0003J7\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/salesforce/android/smi/network/internal/dto/response/businesshours/BusinessHoursInfo;", "", "name", "", "isActive", "", "businessHours", "", "Lcom/salesforce/android/smi/network/internal/dto/response/businesshours/BusinessHours;", "requestTimestamp", "", "<init>", "(Ljava/lang/String;ZLjava/util/List;J)V", "getName", "()Ljava/lang/String;", "()Z", "getBusinessHours", "()Ljava/util/List;", "getRequestTimestamp", "()J", "isWithinBusinessHours", "time", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBusinessHoursInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BusinessHoursInfo.kt\ncom/salesforce/android/smi/network/internal/dto/response/businesshours/BusinessHoursInfo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,35:1\n1869#2,2:36\n*S KotlinDebug\n*F\n+ 1 BusinessHoursInfo.kt\ncom/salesforce/android/smi/network/internal/dto/response/businesshours/BusinessHoursInfo\n*L\n26#1:36,2\n*E\n"})
public final /* data */ class BusinessHoursInfo {

    @NotNull
    private final List<BusinessHours> businessHours;
    private final boolean isActive;

    @NotNull
    private final String name;
    private final long requestTimestamp;

    public BusinessHoursInfo(@NotNull String str, boolean z, @NotNull List<BusinessHours> list, long j) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(list, "businessHours");
        this.name = str;
        this.isActive = z;
        this.businessHours = list;
        this.requestTimestamp = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BusinessHoursInfo copy$default(BusinessHoursInfo businessHoursInfo, String str, boolean z, List list, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = businessHoursInfo.name;
        }
        if ((i & 2) != 0) {
            z = businessHoursInfo.isActive;
        }
        if ((i & 4) != 0) {
            list = businessHoursInfo.businessHours;
        }
        if ((i & 8) != 0) {
            j = businessHoursInfo.requestTimestamp;
        }
        List list2 = list;
        return businessHoursInfo.copy(str, z, list2, j);
    }

    public static /* synthetic */ boolean isWithinBusinessHours$default(BusinessHoursInfo businessHoursInfo, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = new Date().getTime();
        }
        return businessHoursInfo.isWithinBusinessHours(j);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    @NotNull
    public final List<BusinessHours> component3() {
        return this.businessHours;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getRequestTimestamp() {
        return this.requestTimestamp;
    }

    @NotNull
    public final BusinessHoursInfo copy(@NotNull String name, boolean isActive, @NotNull List<BusinessHours> businessHours, long requestTimestamp) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(businessHours, "businessHours");
        return new BusinessHoursInfo(name, isActive, businessHours, requestTimestamp);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BusinessHoursInfo)) {
            return false;
        }
        BusinessHoursInfo businessHoursInfo = (BusinessHoursInfo) other;
        return Intrinsics.areEqual(this.name, businessHoursInfo.name) && this.isActive == businessHoursInfo.isActive && Intrinsics.areEqual(this.businessHours, businessHoursInfo.businessHours) && this.requestTimestamp == businessHoursInfo.requestTimestamp;
    }

    @NotNull
    public final List<BusinessHours> getBusinessHours() {
        return this.businessHours;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final long getRequestTimestamp() {
        return this.requestTimestamp;
    }

    public int hashCode() {
        return (((((this.name.hashCode() * 31) + Boolean.hashCode(this.isActive)) * 31) + this.businessHours.hashCode()) * 31) + Long.hashCode(this.requestTimestamp);
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public final boolean isWithinBusinessHours(long time) {
        if (!this.isActive) {
            return false;
        }
        for (BusinessHours businessHours : this.businessHours) {
            if (time >= businessHours.getStartTime() && time <= businessHours.getEndTime()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public String toString() {
        return "BusinessHoursInfo(name=" + this.name + ", isActive=" + this.isActive + ", businessHours=" + this.businessHours + ", requestTimestamp=" + this.requestTimestamp + ")";
    }

    public /* synthetic */ BusinessHoursInfo(String str, boolean z, List list, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, list, (i & 8) != 0 ? new Date().getTime() : j);
    }
}
