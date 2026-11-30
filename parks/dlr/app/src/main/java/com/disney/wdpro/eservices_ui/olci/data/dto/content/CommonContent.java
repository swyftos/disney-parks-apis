package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CommonContent;", "", "continueLabel", "", "saveLabel", "nextLabel", "cancelLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getContinueLabel", "()Ljava/lang/String;", "getSaveLabel", "getNextLabel", "getCancelLabel", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class CommonContent {
    public static final int $stable = 0;

    @NotNull
    private final String cancelLabel;

    @NotNull
    private final String continueLabel;

    @NotNull
    private final String nextLabel;

    @NotNull
    private final String saveLabel;

    public CommonContent() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ CommonContent copy$default(CommonContent commonContent, String str, String str2, String str3, String str4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = commonContent.getContinueLabel();
        }
        if ((i & 2) != 0) {
            str2 = commonContent.getSaveLabel();
        }
        if ((i & 4) != 0) {
            str3 = commonContent.getNextLabel();
        }
        if ((i & 8) != 0) {
            str4 = commonContent.getCancelLabel();
        }
        return commonContent.copy(str, str2, str3, str4);
    }

    @NotNull
    public final String component1() {
        return getContinueLabel();
    }

    @NotNull
    public final String component2() {
        return getSaveLabel();
    }

    @NotNull
    public final String component3() {
        return getNextLabel();
    }

    @NotNull
    public final String component4() {
        return getCancelLabel();
    }

    @NotNull
    public final CommonContent copy(@NotNull String continueLabel, @NotNull String saveLabel, @NotNull String nextLabel, @NotNull String cancelLabel) {
        Intrinsics.checkNotNullParameter(continueLabel, "continueLabel");
        Intrinsics.checkNotNullParameter(saveLabel, "saveLabel");
        Intrinsics.checkNotNullParameter(nextLabel, "nextLabel");
        Intrinsics.checkNotNullParameter(cancelLabel, "cancelLabel");
        return new CommonContent(continueLabel, saveLabel, nextLabel, cancelLabel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommonContent)) {
            return false;
        }
        CommonContent commonContent = (CommonContent) other;
        return Intrinsics.areEqual(getContinueLabel(), commonContent.getContinueLabel()) && Intrinsics.areEqual(getSaveLabel(), commonContent.getSaveLabel()) && Intrinsics.areEqual(getNextLabel(), commonContent.getNextLabel()) && Intrinsics.areEqual(getCancelLabel(), commonContent.getCancelLabel());
    }

    @NotNull
    public String getCancelLabel() {
        return this.cancelLabel;
    }

    @NotNull
    public String getContinueLabel() {
        return this.continueLabel;
    }

    @NotNull
    public String getNextLabel() {
        return this.nextLabel;
    }

    @NotNull
    public String getSaveLabel() {
        return this.saveLabel;
    }

    public int hashCode() {
        return (((((getContinueLabel().hashCode() * 31) + getSaveLabel().hashCode()) * 31) + getNextLabel().hashCode()) * 31) + getCancelLabel().hashCode();
    }

    @NotNull
    public String toString() {
        return "CommonContent(continueLabel=" + getContinueLabel() + ", saveLabel=" + getSaveLabel() + ", nextLabel=" + getNextLabel() + ", cancelLabel=" + getCancelLabel() + ")";
    }

    public CommonContent(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "continueLabel");
        Intrinsics.checkNotNullParameter(str2, "saveLabel");
        Intrinsics.checkNotNullParameter(str3, "nextLabel");
        Intrinsics.checkNotNullParameter(str4, "cancelLabel");
        this.continueLabel = str;
        this.saveLabel = str2;
        this.nextLabel = str3;
        this.cancelLabel = str4;
    }

    public /* synthetic */ CommonContent(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
    }
}
