package com.disney.wdpro.photopasslib.extension.ui;

import com.disney.wdpro.photopass.services.dto.CBAnalytics;
import com.disney.wdpro.photopass.services.dto.CBConditions;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003JM\u0010\u001d\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011¨\u0006$"}, d2 = {"Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionScreenUiData;", "", "conditions", "", "Lcom/disney/wdpro/photopass/services/dto/CBConditions;", "errorMessage", "", "header", "screenAnalytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "screenTitle", "successMessage", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Ljava/lang/String;Ljava/lang/String;)V", "getConditions", "()Ljava/util/List;", "getErrorMessage", "()Ljava/lang/String;", "getHeader", "getScreenAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "getScreenTitle", "getSuccessMessage", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExtensionScreenUiData {
    public static final int $stable = 8;

    @NotNull
    private final List<CBConditions> conditions;

    @NotNull
    private final String errorMessage;

    @NotNull
    private final String header;

    @Nullable
    private final CBAnalytics screenAnalytics;

    @NotNull
    private final String screenTitle;

    @NotNull
    private final String successMessage;

    public ExtensionScreenUiData(@NotNull List<CBConditions> list, @NotNull String str, @NotNull String str2, @Nullable CBAnalytics cBAnalytics, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(list, "conditions");
        Intrinsics.checkNotNullParameter(str, "errorMessage");
        Intrinsics.checkNotNullParameter(str2, "header");
        Intrinsics.checkNotNullParameter(str3, "screenTitle");
        Intrinsics.checkNotNullParameter(str4, "successMessage");
        this.conditions = list;
        this.errorMessage = str;
        this.header = str2;
        this.screenAnalytics = cBAnalytics;
        this.screenTitle = str3;
        this.successMessage = str4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExtensionScreenUiData copy$default(ExtensionScreenUiData extensionScreenUiData, List list, String str, String str2, CBAnalytics cBAnalytics, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            list = extensionScreenUiData.conditions;
        }
        if ((i & 2) != 0) {
            str = extensionScreenUiData.errorMessage;
        }
        if ((i & 4) != 0) {
            str2 = extensionScreenUiData.header;
        }
        if ((i & 8) != 0) {
            cBAnalytics = extensionScreenUiData.screenAnalytics;
        }
        if ((i & 16) != 0) {
            str3 = extensionScreenUiData.screenTitle;
        }
        if ((i & 32) != 0) {
            str4 = extensionScreenUiData.successMessage;
        }
        String str5 = str3;
        String str6 = str4;
        return extensionScreenUiData.copy(list, str, str2, cBAnalytics, str5, str6);
    }

    @NotNull
    public final List<CBConditions> component1() {
        return this.conditions;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSuccessMessage() {
        return this.successMessage;
    }

    @NotNull
    public final ExtensionScreenUiData copy(@NotNull List<CBConditions> conditions, @NotNull String errorMessage, @NotNull String header, @Nullable CBAnalytics screenAnalytics, @NotNull String screenTitle, @NotNull String successMessage) {
        Intrinsics.checkNotNullParameter(conditions, "conditions");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(successMessage, "successMessage");
        return new ExtensionScreenUiData(conditions, errorMessage, header, screenAnalytics, screenTitle, successMessage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtensionScreenUiData)) {
            return false;
        }
        ExtensionScreenUiData extensionScreenUiData = (ExtensionScreenUiData) other;
        return Intrinsics.areEqual(this.conditions, extensionScreenUiData.conditions) && Intrinsics.areEqual(this.errorMessage, extensionScreenUiData.errorMessage) && Intrinsics.areEqual(this.header, extensionScreenUiData.header) && Intrinsics.areEqual(this.screenAnalytics, extensionScreenUiData.screenAnalytics) && Intrinsics.areEqual(this.screenTitle, extensionScreenUiData.screenTitle) && Intrinsics.areEqual(this.successMessage, extensionScreenUiData.successMessage);
    }

    @NotNull
    public final List<CBConditions> getConditions() {
        return this.conditions;
    }

    @NotNull
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final String getHeader() {
        return this.header;
    }

    @Nullable
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @NotNull
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final String getSuccessMessage() {
        return this.successMessage;
    }

    public int hashCode() {
        int iHashCode = ((((this.conditions.hashCode() * 31) + this.errorMessage.hashCode()) * 31) + this.header.hashCode()) * 31;
        CBAnalytics cBAnalytics = this.screenAnalytics;
        return ((((iHashCode + (cBAnalytics == null ? 0 : cBAnalytics.hashCode())) * 31) + this.screenTitle.hashCode()) * 31) + this.successMessage.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExtensionScreenUiData(conditions=" + this.conditions + ", errorMessage=" + this.errorMessage + ", header=" + this.header + ", screenAnalytics=" + this.screenAnalytics + ", screenTitle=" + this.screenTitle + ", successMessage=" + this.successMessage + ")";
    }
}
