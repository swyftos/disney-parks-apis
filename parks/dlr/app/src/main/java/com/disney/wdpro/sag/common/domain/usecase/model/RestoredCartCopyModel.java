package com.disney.wdpro.sag.common.domain.usecase.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/sag/common/domain/usecase/model/RestoredCartCopyModel;", "", "title", "", "message", "confirmCTA", "denyCTA", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getConfirmCTA", "getDenyCTA", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class RestoredCartCopyModel {
    public static final int $stable = 0;

    @NotNull
    private final String confirmCTA;

    @NotNull
    private final String denyCTA;

    @NotNull
    private final String message;

    @NotNull
    private final String title;

    public RestoredCartCopyModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "message");
        Intrinsics.checkNotNullParameter(str3, "confirmCTA");
        Intrinsics.checkNotNullParameter(str4, "denyCTA");
        this.title = str;
        this.message = str2;
        this.confirmCTA = str3;
        this.denyCTA = str4;
    }

    public static /* synthetic */ RestoredCartCopyModel copy$default(RestoredCartCopyModel restoredCartCopyModel, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = restoredCartCopyModel.title;
        }
        if ((i & 2) != 0) {
            str2 = restoredCartCopyModel.message;
        }
        if ((i & 4) != 0) {
            str3 = restoredCartCopyModel.confirmCTA;
        }
        if ((i & 8) != 0) {
            str4 = restoredCartCopyModel.denyCTA;
        }
        return restoredCartCopyModel.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getConfirmCTA() {
        return this.confirmCTA;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDenyCTA() {
        return this.denyCTA;
    }

    @NotNull
    public final RestoredCartCopyModel copy(@NotNull String title, @NotNull String message, @NotNull String confirmCTA, @NotNull String denyCTA) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(confirmCTA, "confirmCTA");
        Intrinsics.checkNotNullParameter(denyCTA, "denyCTA");
        return new RestoredCartCopyModel(title, message, confirmCTA, denyCTA);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RestoredCartCopyModel)) {
            return false;
        }
        RestoredCartCopyModel restoredCartCopyModel = (RestoredCartCopyModel) other;
        return Intrinsics.areEqual(this.title, restoredCartCopyModel.title) && Intrinsics.areEqual(this.message, restoredCartCopyModel.message) && Intrinsics.areEqual(this.confirmCTA, restoredCartCopyModel.confirmCTA) && Intrinsics.areEqual(this.denyCTA, restoredCartCopyModel.denyCTA);
    }

    @NotNull
    public final String getConfirmCTA() {
        return this.confirmCTA;
    }

    @NotNull
    public final String getDenyCTA() {
        return this.denyCTA;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.confirmCTA.hashCode()) * 31) + this.denyCTA.hashCode();
    }

    @NotNull
    public String toString() {
        return "RestoredCartCopyModel(title=" + this.title + ", message=" + this.message + ", confirmCTA=" + this.confirmCTA + ", denyCTA=" + this.denyCTA + ")";
    }
}
