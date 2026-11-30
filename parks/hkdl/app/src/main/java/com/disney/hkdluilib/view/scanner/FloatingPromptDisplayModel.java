package com.disney.hkdluilib.view.scanner;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\tHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/disney/hkdluilib/view/scanner/FloatingPromptDisplayModel;", "", "isValid", "", "message", "", "displayDuration", "", "validColorRes", "", "invalidColorRes", "<init>", "(ZLjava/lang/String;JII)V", "()Z", "getMessage", "()Ljava/lang/String;", "getDisplayDuration", "()J", "getValidColorRes", "()I", "getInvalidColorRes", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FloatingPromptDisplayModel {
    public static final int $stable = 0;
    private final long displayDuration;
    private final int invalidColorRes;
    private final boolean isValid;
    private final String message;
    private final int validColorRes;

    public FloatingPromptDisplayModel(boolean z, String str, long j, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, "message");
        this.isValid = z;
        this.message = str;
        this.displayDuration = j;
        this.validColorRes = i;
        this.invalidColorRes = i2;
    }

    public static /* synthetic */ FloatingPromptDisplayModel copy$default(FloatingPromptDisplayModel floatingPromptDisplayModel, boolean z, String str, long j, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = floatingPromptDisplayModel.isValid;
        }
        if ((i3 & 2) != 0) {
            str = floatingPromptDisplayModel.message;
        }
        if ((i3 & 4) != 0) {
            j = floatingPromptDisplayModel.displayDuration;
        }
        if ((i3 & 8) != 0) {
            i = floatingPromptDisplayModel.validColorRes;
        }
        if ((i3 & 16) != 0) {
            i2 = floatingPromptDisplayModel.invalidColorRes;
        }
        long j2 = j;
        return floatingPromptDisplayModel.copy(z, str, j2, i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsValid() {
        return this.isValid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getDisplayDuration() {
        return this.displayDuration;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getValidColorRes() {
        return this.validColorRes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getInvalidColorRes() {
        return this.invalidColorRes;
    }

    public final FloatingPromptDisplayModel copy(boolean isValid, String message, long displayDuration, int validColorRes, int invalidColorRes) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new FloatingPromptDisplayModel(isValid, message, displayDuration, validColorRes, invalidColorRes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FloatingPromptDisplayModel)) {
            return false;
        }
        FloatingPromptDisplayModel floatingPromptDisplayModel = (FloatingPromptDisplayModel) other;
        return this.isValid == floatingPromptDisplayModel.isValid && Intrinsics.areEqual(this.message, floatingPromptDisplayModel.message) && this.displayDuration == floatingPromptDisplayModel.displayDuration && this.validColorRes == floatingPromptDisplayModel.validColorRes && this.invalidColorRes == floatingPromptDisplayModel.invalidColorRes;
    }

    public final long getDisplayDuration() {
        return this.displayDuration;
    }

    public final int getInvalidColorRes() {
        return this.invalidColorRes;
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getValidColorRes() {
        return this.validColorRes;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.isValid) * 31) + this.message.hashCode()) * 31) + Long.hashCode(this.displayDuration)) * 31) + Integer.hashCode(this.validColorRes)) * 31) + Integer.hashCode(this.invalidColorRes);
    }

    public final boolean isValid() {
        return this.isValid;
    }

    public String toString() {
        return "FloatingPromptDisplayModel(isValid=" + this.isValid + ", message=" + this.message + ", displayDuration=" + this.displayDuration + ", validColorRes=" + this.validColorRes + ", invalidColorRes=" + this.invalidColorRes + ")";
    }

    public /* synthetic */ FloatingPromptDisplayModel(boolean z, String str, long j, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str, (i3 & 4) != 0 ? 1500L : j, (i3 & 8) != 0 ? j70.c.hyperion_lime_700 : i, (i3 & 16) != 0 ? j70.c.hyperion_orange_700 : i2);
    }
}
