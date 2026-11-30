package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001b\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR#\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/FacilityPickUpTimeCopyModel;", OppStringUtils.EMPTY_STRING, "title", OppStringUtils.EMPTY_STRING, "format", "Lkotlin/Function2;", "now", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getFormat", "()Lkotlin/jvm/functions/Function2;", "getNow", "component1", "component2", "component3", "copy", "equals", OppStringUtils.EMPTY_STRING, "other", "hashCode", OppStringUtils.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FacilityPickUpTimeCopyModel {
    public static final int $stable = 0;

    @NotNull
    private final Function2<String, String, String> format;

    @NotNull
    private final String now;

    @NotNull
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public FacilityPickUpTimeCopyModel(@NotNull String str, @NotNull Function2<? super String, ? super String, String> function2, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(function2, "format");
        Intrinsics.checkNotNullParameter(str2, "now");
        this.title = str;
        this.format = function2;
        this.now = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FacilityPickUpTimeCopyModel copy$default(FacilityPickUpTimeCopyModel facilityPickUpTimeCopyModel, String str, Function2 function2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = facilityPickUpTimeCopyModel.title;
        }
        if ((i & 2) != 0) {
            function2 = facilityPickUpTimeCopyModel.format;
        }
        if ((i & 4) != 0) {
            str2 = facilityPickUpTimeCopyModel.now;
        }
        return facilityPickUpTimeCopyModel.copy(str, function2, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final Function2<String, String, String> component2() {
        return this.format;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNow() {
        return this.now;
    }

    @NotNull
    public final FacilityPickUpTimeCopyModel copy(@NotNull String title, @NotNull Function2<? super String, ? super String, String> format, @NotNull String now) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(now, "now");
        return new FacilityPickUpTimeCopyModel(title, format, now);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacilityPickUpTimeCopyModel)) {
            return false;
        }
        FacilityPickUpTimeCopyModel facilityPickUpTimeCopyModel = (FacilityPickUpTimeCopyModel) other;
        return Intrinsics.areEqual(this.title, facilityPickUpTimeCopyModel.title) && Intrinsics.areEqual(this.format, facilityPickUpTimeCopyModel.format) && Intrinsics.areEqual(this.now, facilityPickUpTimeCopyModel.now);
    }

    @NotNull
    public final Function2<String, String, String> getFormat() {
        return this.format;
    }

    @NotNull
    public final String getNow() {
        return this.now;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.format.hashCode()) * 31) + this.now.hashCode();
    }

    @NotNull
    public String toString() {
        return "FacilityPickUpTimeCopyModel(title=" + this.title + ", format=" + this.format + ", now=" + this.now + ")";
    }
}
