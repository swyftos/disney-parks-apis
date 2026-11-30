package com.disney.wdpro.sag.common.components;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/sag/common/components/FullScreenErrorModel;", "", "toolbar", "Lcom/disney/wdpro/sag/common/components/FullScreenErrorToolbarModel;", "title", "", "message", "buttonLabel", "<init>", "(Lcom/disney/wdpro/sag/common/components/FullScreenErrorToolbarModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getToolbar", "()Lcom/disney/wdpro/sag/common/components/FullScreenErrorToolbarModel;", "getTitle", "()Ljava/lang/String;", "getMessage", "getButtonLabel", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class FullScreenErrorModel {
    public static final int $stable = 0;

    @NotNull
    private final String buttonLabel;

    @NotNull
    private final String message;

    @NotNull
    private final String title;

    @NotNull
    private final FullScreenErrorToolbarModel toolbar;

    public FullScreenErrorModel(@NotNull FullScreenErrorToolbarModel fullScreenErrorToolbarModel, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(fullScreenErrorToolbarModel, "toolbar");
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "message");
        Intrinsics.checkNotNullParameter(str3, "buttonLabel");
        this.toolbar = fullScreenErrorToolbarModel;
        this.title = str;
        this.message = str2;
        this.buttonLabel = str3;
    }

    public static /* synthetic */ FullScreenErrorModel copy$default(FullScreenErrorModel fullScreenErrorModel, FullScreenErrorToolbarModel fullScreenErrorToolbarModel, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            fullScreenErrorToolbarModel = fullScreenErrorModel.toolbar;
        }
        if ((i & 2) != 0) {
            str = fullScreenErrorModel.title;
        }
        if ((i & 4) != 0) {
            str2 = fullScreenErrorModel.message;
        }
        if ((i & 8) != 0) {
            str3 = fullScreenErrorModel.buttonLabel;
        }
        return fullScreenErrorModel.copy(fullScreenErrorToolbarModel, str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FullScreenErrorToolbarModel getToolbar() {
        return this.toolbar;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    @NotNull
    public final FullScreenErrorModel copy(@NotNull FullScreenErrorToolbarModel toolbar, @NotNull String title, @NotNull String message, @NotNull String buttonLabel) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(buttonLabel, "buttonLabel");
        return new FullScreenErrorModel(toolbar, title, message, buttonLabel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FullScreenErrorModel)) {
            return false;
        }
        FullScreenErrorModel fullScreenErrorModel = (FullScreenErrorModel) other;
        return Intrinsics.areEqual(this.toolbar, fullScreenErrorModel.toolbar) && Intrinsics.areEqual(this.title, fullScreenErrorModel.title) && Intrinsics.areEqual(this.message, fullScreenErrorModel.message) && Intrinsics.areEqual(this.buttonLabel, fullScreenErrorModel.buttonLabel);
    }

    @NotNull
    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final FullScreenErrorToolbarModel getToolbar() {
        return this.toolbar;
    }

    public int hashCode() {
        return (((((this.toolbar.hashCode() * 31) + this.title.hashCode()) * 31) + this.message.hashCode()) * 31) + this.buttonLabel.hashCode();
    }

    @NotNull
    public String toString() {
        return "FullScreenErrorModel(toolbar=" + this.toolbar + ", title=" + this.title + ", message=" + this.message + ", buttonLabel=" + this.buttonLabel + ")";
    }
}
