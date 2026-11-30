package com.disney.wdpro.commercecheckout.ui.model.saleschat;

import com.disney.wdpro.dine.util.DineCrashHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/model/saleschat/ErrorInformation;", "", "error", "Lcom/disney/wdpro/commercecheckout/ui/model/saleschat/Error;", DineCrashHelper.DINE_RESERVATION_TYPE, "", "<init>", "(Lcom/disney/wdpro/commercecheckout/ui/model/saleschat/Error;Ljava/lang/String;)V", "getError", "()Lcom/disney/wdpro/commercecheckout/ui/model/saleschat/Error;", "getType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ErrorInformation {

    @NotNull
    private final Error error;

    @NotNull
    private final String type;

    public ErrorInformation(@NotNull Error error, @NotNull String str) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
        this.error = error;
        this.type = str;
    }

    public static /* synthetic */ ErrorInformation copy$default(ErrorInformation errorInformation, Error error, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            error = errorInformation.error;
        }
        if ((i & 2) != 0) {
            str = errorInformation.type;
        }
        return errorInformation.copy(error, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Error getError() {
        return this.error;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final ErrorInformation copy(@NotNull Error error, @NotNull String type) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
        return new ErrorInformation(error, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorInformation)) {
            return false;
        }
        ErrorInformation errorInformation = (ErrorInformation) other;
        return Intrinsics.areEqual(this.error, errorInformation.error) && Intrinsics.areEqual(this.type, errorInformation.type);
    }

    @NotNull
    public final Error getError() {
        return this.error;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.error.hashCode() * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "ErrorInformation(error=" + this.error + ", type=" + this.type + ")";
    }

    public /* synthetic */ ErrorInformation(Error error, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(error, (i & 2) != 0 ? "error" : str);
    }
}
