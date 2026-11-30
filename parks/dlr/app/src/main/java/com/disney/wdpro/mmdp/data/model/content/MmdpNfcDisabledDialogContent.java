package com.disney.wdpro.mmdp.data.model.content;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/content/MmdpNfcDisabledDialogContent;", "", "title", "", "message", "settingsCta", "closeCta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getSettingsCta", "getCloseCta", "component1", "component2", "component3", "component4", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpNfcDisabledDialogContent {

    @NotNull
    private final String closeCta;

    @NotNull
    private final String message;

    @NotNull
    private final String settingsCta;

    @NotNull
    private final String title;

    public MmdpNfcDisabledDialogContent(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "message");
        Intrinsics.checkNotNullParameter(str3, "settingsCta");
        Intrinsics.checkNotNullParameter(str4, "closeCta");
        this.title = str;
        this.message = str2;
        this.settingsCta = str3;
        this.closeCta = str4;
    }

    public static /* synthetic */ MmdpNfcDisabledDialogContent copy$default(MmdpNfcDisabledDialogContent mmdpNfcDisabledDialogContent, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mmdpNfcDisabledDialogContent.title;
        }
        if ((i & 2) != 0) {
            str2 = mmdpNfcDisabledDialogContent.message;
        }
        if ((i & 4) != 0) {
            str3 = mmdpNfcDisabledDialogContent.settingsCta;
        }
        if ((i & 8) != 0) {
            str4 = mmdpNfcDisabledDialogContent.closeCta;
        }
        return mmdpNfcDisabledDialogContent.copy(str, str2, str3, str4);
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
    public final String getSettingsCta() {
        return this.settingsCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCloseCta() {
        return this.closeCta;
    }

    @NotNull
    public final MmdpNfcDisabledDialogContent copy(@NotNull String title, @NotNull String message, @NotNull String settingsCta, @NotNull String closeCta) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(settingsCta, "settingsCta");
        Intrinsics.checkNotNullParameter(closeCta, "closeCta");
        return new MmdpNfcDisabledDialogContent(title, message, settingsCta, closeCta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpNfcDisabledDialogContent)) {
            return false;
        }
        MmdpNfcDisabledDialogContent mmdpNfcDisabledDialogContent = (MmdpNfcDisabledDialogContent) other;
        return Intrinsics.areEqual(this.title, mmdpNfcDisabledDialogContent.title) && Intrinsics.areEqual(this.message, mmdpNfcDisabledDialogContent.message) && Intrinsics.areEqual(this.settingsCta, mmdpNfcDisabledDialogContent.settingsCta) && Intrinsics.areEqual(this.closeCta, mmdpNfcDisabledDialogContent.closeCta);
    }

    @NotNull
    public final String getCloseCta() {
        return this.closeCta;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getSettingsCta() {
        return this.settingsCta;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.settingsCta.hashCode()) * 31) + this.closeCta.hashCode();
    }

    @NotNull
    public String toString() {
        return "MmdpNfcDisabledDialogContent(title=" + this.title + ", message=" + this.message + ", settingsCta=" + this.settingsCta + ", closeCta=" + this.closeCta + ")";
    }
}
