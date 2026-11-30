package pu;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: pu.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\u000bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lpu/a;", "", "", "accessibilityDescription", "peptasiaString", "Lkotlin/Function0;", "", "clickListener", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "c", "Lkotlin/jvm/functions/Function0;", "b", "()Lkotlin/jvm/functions/Function0;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeHeaderIconModel {
    public static final int $stable = 0;

    @NotNull
    private final String accessibilityDescription;

    @NotNull
    private final Function0<Unit> clickListener;

    @NotNull
    private final String peptasiaString;

    public HawkeyeHeaderIconModel(@NotNull String str, @NotNull String str2, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(str, "accessibilityDescription");
        Intrinsics.checkNotNullParameter(str2, "peptasiaString");
        Intrinsics.checkNotNullParameter(function0, "clickListener");
        this.accessibilityDescription = str;
        this.peptasiaString = str2;
        this.clickListener = function0;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAccessibilityDescription() {
        return this.accessibilityDescription;
    }

    @NotNull
    public final Function0<Unit> b() {
        return this.clickListener;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPeptasiaString() {
        return this.peptasiaString;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeHeaderIconModel)) {
            return false;
        }
        HawkeyeHeaderIconModel hawkeyeHeaderIconModel = (HawkeyeHeaderIconModel) other;
        return Intrinsics.areEqual(this.accessibilityDescription, hawkeyeHeaderIconModel.accessibilityDescription) && Intrinsics.areEqual(this.peptasiaString, hawkeyeHeaderIconModel.peptasiaString) && Intrinsics.areEqual(this.clickListener, hawkeyeHeaderIconModel.clickListener);
    }

    public int hashCode() {
        return (((this.accessibilityDescription.hashCode() * 31) + this.peptasiaString.hashCode()) * 31) + this.clickListener.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeHeaderIconModel(accessibilityDescription=" + this.accessibilityDescription + ", peptasiaString=" + this.peptasiaString + ", clickListener=" + this.clickListener + ")";
    }
}
