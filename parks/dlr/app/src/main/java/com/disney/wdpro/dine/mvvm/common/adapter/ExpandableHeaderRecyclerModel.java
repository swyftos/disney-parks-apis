package com.disney.wdpro.dine.mvvm.common.adapter;

import com.disney.wdpro.commons.adapter.g;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0010\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0007\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "id", "", "headerText", "", "isExpanded", "focusOnAccessibility", "<init>", "(ILjava/lang/String;ZZ)V", "getViewType", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "I", "getId", "Ljava/lang/String;", "getHeaderText", "()Ljava/lang/String;", "Z", "()Z", "setExpanded", "(Z)V", "getFocusOnAccessibility", "setFocusOnAccessibility", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExpandableHeaderRecyclerModel implements g {
    private boolean focusOnAccessibility;

    @NotNull
    private final String headerText;
    private final int id;
    private boolean isExpanded;

    public ExpandableHeaderRecyclerModel(int i, @NotNull String str, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "headerText");
        this.id = i;
        this.headerText = str;
        this.isExpanded = z;
        this.focusOnAccessibility = z2;
    }

    public boolean equals(@Nullable Object other) {
        if (other instanceof ExpandableHeaderRecyclerModel) {
            return Integer.valueOf(this.id).equals(Integer.valueOf(((ExpandableHeaderRecyclerModel) other).id));
        }
        return false;
    }

    public final boolean getFocusOnAccessibility() {
        return this.focusOnAccessibility;
    }

    @NotNull
    public final String getHeaderText() {
        return this.headerText;
    }

    public final int getId() {
        return this.id;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 108;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.id));
    }

    /* JADX INFO: renamed from: isExpanded, reason: from getter */
    public final boolean getIsExpanded() {
        return this.isExpanded;
    }

    public final void setExpanded(boolean z) {
        this.isExpanded = z;
    }

    public final void setFocusOnAccessibility(boolean z) {
        this.focusOnAccessibility = z;
    }

    public /* synthetic */ ExpandableHeaderRecyclerModel(int i, String str, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? false : z2);
    }
}
