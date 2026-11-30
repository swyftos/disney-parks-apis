package com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerCopyModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "header", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "headerIcon", "arriveBetween", "arrivalExpired", "imHereCta", "viewMyOrderDetailsCta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHeader", "()Ljava/lang/String;", "getHeaderIcon", "getArriveBetween", "getArrivalExpired", "getImHereCta", "getViewMyOrderDetailsCta", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MyOrderRecyclerCopyModel {
    public static final int $stable = 0;

    @NotNull
    private final String arrivalExpired;

    @NotNull
    private final String arriveBetween;

    @NotNull
    private final String header;

    @NotNull
    private final String headerIcon;

    @NotNull
    private final String imHereCta;

    @NotNull
    private final String viewMyOrderDetailsCta;

    public MyOrderRecyclerCopyModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        Intrinsics.checkNotNullParameter(str, "header");
        Intrinsics.checkNotNullParameter(str2, "headerIcon");
        Intrinsics.checkNotNullParameter(str3, "arriveBetween");
        Intrinsics.checkNotNullParameter(str4, "arrivalExpired");
        Intrinsics.checkNotNullParameter(str5, "imHereCta");
        Intrinsics.checkNotNullParameter(str6, "viewMyOrderDetailsCta");
        this.header = str;
        this.headerIcon = str2;
        this.arriveBetween = str3;
        this.arrivalExpired = str4;
        this.imHereCta = str5;
        this.viewMyOrderDetailsCta = str6;
    }

    public static /* synthetic */ MyOrderRecyclerCopyModel copy$default(MyOrderRecyclerCopyModel myOrderRecyclerCopyModel, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = myOrderRecyclerCopyModel.header;
        }
        if ((i & 2) != 0) {
            str2 = myOrderRecyclerCopyModel.headerIcon;
        }
        if ((i & 4) != 0) {
            str3 = myOrderRecyclerCopyModel.arriveBetween;
        }
        if ((i & 8) != 0) {
            str4 = myOrderRecyclerCopyModel.arrivalExpired;
        }
        if ((i & 16) != 0) {
            str5 = myOrderRecyclerCopyModel.imHereCta;
        }
        if ((i & 32) != 0) {
            str6 = myOrderRecyclerCopyModel.viewMyOrderDetailsCta;
        }
        String str7 = str5;
        String str8 = str6;
        return myOrderRecyclerCopyModel.copy(str, str2, str3, str4, str7, str8);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeaderIcon() {
        return this.headerIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getArriveBetween() {
        return this.arriveBetween;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getArrivalExpired() {
        return this.arrivalExpired;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getImHereCta() {
        return this.imHereCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getViewMyOrderDetailsCta() {
        return this.viewMyOrderDetailsCta;
    }

    @NotNull
    public final MyOrderRecyclerCopyModel copy(@NotNull String header, @NotNull String headerIcon, @NotNull String arriveBetween, @NotNull String arrivalExpired, @NotNull String imHereCta, @NotNull String viewMyOrderDetailsCta) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(headerIcon, "headerIcon");
        Intrinsics.checkNotNullParameter(arriveBetween, "arriveBetween");
        Intrinsics.checkNotNullParameter(arrivalExpired, "arrivalExpired");
        Intrinsics.checkNotNullParameter(imHereCta, "imHereCta");
        Intrinsics.checkNotNullParameter(viewMyOrderDetailsCta, "viewMyOrderDetailsCta");
        return new MyOrderRecyclerCopyModel(header, headerIcon, arriveBetween, arrivalExpired, imHereCta, viewMyOrderDetailsCta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyOrderRecyclerCopyModel)) {
            return false;
        }
        MyOrderRecyclerCopyModel myOrderRecyclerCopyModel = (MyOrderRecyclerCopyModel) other;
        return Intrinsics.areEqual(this.header, myOrderRecyclerCopyModel.header) && Intrinsics.areEqual(this.headerIcon, myOrderRecyclerCopyModel.headerIcon) && Intrinsics.areEqual(this.arriveBetween, myOrderRecyclerCopyModel.arriveBetween) && Intrinsics.areEqual(this.arrivalExpired, myOrderRecyclerCopyModel.arrivalExpired) && Intrinsics.areEqual(this.imHereCta, myOrderRecyclerCopyModel.imHereCta) && Intrinsics.areEqual(this.viewMyOrderDetailsCta, myOrderRecyclerCopyModel.viewMyOrderDetailsCta);
    }

    @NotNull
    public final String getArrivalExpired() {
        return this.arrivalExpired;
    }

    @NotNull
    public final String getArriveBetween() {
        return this.arriveBetween;
    }

    @NotNull
    public final String getHeader() {
        return this.header;
    }

    @NotNull
    public final String getHeaderIcon() {
        return this.headerIcon;
    }

    @NotNull
    public final String getImHereCta() {
        return this.imHereCta;
    }

    @NotNull
    public final String getViewMyOrderDetailsCta() {
        return this.viewMyOrderDetailsCta;
    }

    public int hashCode() {
        return (((((((((this.header.hashCode() * 31) + this.headerIcon.hashCode()) * 31) + this.arriveBetween.hashCode()) * 31) + this.arrivalExpired.hashCode()) * 31) + this.imHereCta.hashCode()) * 31) + this.viewMyOrderDetailsCta.hashCode();
    }

    @NotNull
    public String toString() {
        return "MyOrderRecyclerCopyModel(header=" + this.header + ", headerIcon=" + this.headerIcon + ", arriveBetween=" + this.arriveBetween + ", arrivalExpired=" + this.arrivalExpired + ", imHereCta=" + this.imHereCta + ", viewMyOrderDetailsCta=" + this.viewMyOrderDetailsCta + ")";
    }
}
