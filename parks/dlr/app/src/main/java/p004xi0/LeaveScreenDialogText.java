package p004xi0;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.MessageBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: xi0.z0, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u001a\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\f¨\u0006\u001b"}, d2 = {"Lxi0/z0;", "", "", MessageBundle.TITLE_ENTRY, "subTitle", "leaveText", "cancelText", "loadingText", "errorText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "f", "b", "e", "c", "d", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LeaveScreenDialogText {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String subTitle;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final String leaveText;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    private final String cancelText;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    private final String loadingText;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    private final String errorText;

    public LeaveScreenDialogText(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable String str5, @Nullable String str6) {
        Intrinsics.checkNotNullParameter(str, MessageBundle.TITLE_ENTRY);
        Intrinsics.checkNotNullParameter(str2, "subTitle");
        Intrinsics.checkNotNullParameter(str3, "leaveText");
        Intrinsics.checkNotNullParameter(str4, "cancelText");
        this.title = str;
        this.subTitle = str2;
        this.leaveText = str3;
        this.cancelText = str4;
        this.loadingText = str5;
        this.errorText = str6;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCancelText() {
        return this.cancelText;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getErrorText() {
        return this.errorText;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getLeaveText() {
        return this.leaveText;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getLoadingText() {
        return this.loadingText;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LeaveScreenDialogText)) {
            return false;
        }
        LeaveScreenDialogText leaveScreenDialogText = (LeaveScreenDialogText) other;
        return Intrinsics.areEqual(this.title, leaveScreenDialogText.title) && Intrinsics.areEqual(this.subTitle, leaveScreenDialogText.subTitle) && Intrinsics.areEqual(this.leaveText, leaveScreenDialogText.leaveText) && Intrinsics.areEqual(this.cancelText, leaveScreenDialogText.cancelText) && Intrinsics.areEqual(this.loadingText, leaveScreenDialogText.loadingText) && Intrinsics.areEqual(this.errorText, leaveScreenDialogText.errorText);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((((this.title.hashCode() * 31) + this.subTitle.hashCode()) * 31) + this.leaveText.hashCode()) * 31) + this.cancelText.hashCode()) * 31;
        String str = this.loadingText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.errorText;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LeaveScreenDialogText(title=" + this.title + ", subTitle=" + this.subTitle + ", leaveText=" + this.leaveText + ", cancelText=" + this.cancelText + ", loadingText=" + this.loadingText + ", errorText=" + this.errorText + ")";
    }

    public /* synthetic */ LeaveScreenDialogText(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6);
    }
}
