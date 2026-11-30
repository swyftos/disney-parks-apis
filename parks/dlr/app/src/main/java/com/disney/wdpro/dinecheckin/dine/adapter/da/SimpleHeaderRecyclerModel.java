package com.disney.wdpro.dinecheckin.dine.adapter.da;

import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\fJ\u0010\u0010\u0012\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\nJ\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/dinecheckin/dine/adapter/da/SimpleHeaderRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "header", "", "focusOnAccessibility", "<init>", "(Ljava/lang/String;Z)V", "", "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lcom/disney/wdpro/dinecheckin/dine/adapter/da/SimpleHeaderRecyclerModel;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHeader", "Z", "getFocusOnAccessibility", "setFocusOnAccessibility", "(Z)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SimpleHeaderRecyclerModel implements g {
    public static final int $stable = 8;
    private boolean focusOnAccessibility;

    @NotNull
    private final String header;

    public SimpleHeaderRecyclerModel(@NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "header");
        this.header = str;
        this.focusOnAccessibility = z;
    }

    public static /* synthetic */ SimpleHeaderRecyclerModel copy$default(SimpleHeaderRecyclerModel simpleHeaderRecyclerModel, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = simpleHeaderRecyclerModel.header;
        }
        if ((i & 2) != 0) {
            z = simpleHeaderRecyclerModel.focusOnAccessibility;
        }
        return simpleHeaderRecyclerModel.copy(str, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getFocusOnAccessibility() {
        return this.focusOnAccessibility;
    }

    @NotNull
    public final SimpleHeaderRecyclerModel copy(@NotNull String header, boolean focusOnAccessibility) {
        Intrinsics.checkNotNullParameter(header, "header");
        return new SimpleHeaderRecyclerModel(header, focusOnAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SimpleHeaderRecyclerModel)) {
            return false;
        }
        SimpleHeaderRecyclerModel simpleHeaderRecyclerModel = (SimpleHeaderRecyclerModel) other;
        return Intrinsics.areEqual(this.header, simpleHeaderRecyclerModel.header) && this.focusOnAccessibility == simpleHeaderRecyclerModel.focusOnAccessibility;
    }

    public final boolean getFocusOnAccessibility() {
        return this.focusOnAccessibility;
    }

    @NotNull
    public final String getHeader() {
        return this.header;
    }

    public int getViewType() {
        return 2004;
    }

    public int hashCode() {
        return (this.header.hashCode() * 31) + Boolean.hashCode(this.focusOnAccessibility);
    }

    public final void setFocusOnAccessibility(boolean z) {
        this.focusOnAccessibility = z;
    }

    @NotNull
    public String toString() {
        return "SimpleHeaderRecyclerModel(header=" + this.header + ", focusOnAccessibility=" + this.focusOnAccessibility + ")";
    }

    public /* synthetic */ SimpleHeaderRecyclerModel(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z);
    }
}
