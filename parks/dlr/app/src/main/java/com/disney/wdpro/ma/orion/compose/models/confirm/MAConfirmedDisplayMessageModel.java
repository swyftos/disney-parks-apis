package com.disney.wdpro.ma.orion.compose.models.confirm;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAConfirmedDisplayMessageModel;", "", "confirmationMessage", "", "spanContent", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getConfirmationMessage", "()Ljava/lang/String;", "getSpanContent", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAConfirmedDisplayMessageModel {
    public static final int $stable = 0;

    @NotNull
    private final String confirmationMessage;

    @NotNull
    private final String spanContent;

    public MAConfirmedDisplayMessageModel(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "confirmationMessage");
        Intrinsics.checkNotNullParameter(str2, "spanContent");
        this.confirmationMessage = str;
        this.spanContent = str2;
    }

    public static /* synthetic */ MAConfirmedDisplayMessageModel copy$default(MAConfirmedDisplayMessageModel mAConfirmedDisplayMessageModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mAConfirmedDisplayMessageModel.confirmationMessage;
        }
        if ((i & 2) != 0) {
            str2 = mAConfirmedDisplayMessageModel.spanContent;
        }
        return mAConfirmedDisplayMessageModel.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConfirmationMessage() {
        return this.confirmationMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSpanContent() {
        return this.spanContent;
    }

    @NotNull
    public final MAConfirmedDisplayMessageModel copy(@NotNull String confirmationMessage, @NotNull String spanContent) {
        Intrinsics.checkNotNullParameter(confirmationMessage, "confirmationMessage");
        Intrinsics.checkNotNullParameter(spanContent, "spanContent");
        return new MAConfirmedDisplayMessageModel(confirmationMessage, spanContent);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAConfirmedDisplayMessageModel)) {
            return false;
        }
        MAConfirmedDisplayMessageModel mAConfirmedDisplayMessageModel = (MAConfirmedDisplayMessageModel) other;
        return Intrinsics.areEqual(this.confirmationMessage, mAConfirmedDisplayMessageModel.confirmationMessage) && Intrinsics.areEqual(this.spanContent, mAConfirmedDisplayMessageModel.spanContent);
    }

    @NotNull
    public final String getConfirmationMessage() {
        return this.confirmationMessage;
    }

    @NotNull
    public final String getSpanContent() {
        return this.spanContent;
    }

    public int hashCode() {
        return (this.confirmationMessage.hashCode() * 31) + this.spanContent.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAConfirmedDisplayMessageModel(confirmationMessage=" + this.confirmationMessage + ", spanContent=" + this.spanContent + ")";
    }
}
