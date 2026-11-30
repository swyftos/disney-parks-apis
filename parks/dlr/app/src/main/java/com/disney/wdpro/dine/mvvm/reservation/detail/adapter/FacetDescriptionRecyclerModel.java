package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import com.disney.wdpro.commercecheckout.ui.mvp.presenters.CouchbaseResourceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/FacetDescriptionRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "title", "description", CouchbaseResourceConstants.PRICING_MODAL_SECONDARY_DESCRIPTION, "accessibilityDescription", "", "focusOnAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "", "getViewType", "()I", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getDescription", "getSecondaryDescription", "getAccessibilityDescription", "Z", "getFocusOnAccessibility", "()Z", "setFocusOnAccessibility", "(Z)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FacetDescriptionRecyclerModel implements com.disney.wdpro.commons.adapter.g {

    @Nullable
    private final String accessibilityDescription;

    @NotNull
    private final String description;
    private boolean focusOnAccessibility;

    @Nullable
    private final String secondaryDescription;

    @NotNull
    private final String title;

    public FacetDescriptionRecyclerModel(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, boolean z) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "description");
        this.title = str;
        this.description = str2;
        this.secondaryDescription = str3;
        this.accessibilityDescription = str4;
        this.focusOnAccessibility = z;
    }

    @Nullable
    public final String getAccessibilityDescription() {
        return this.accessibilityDescription;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final boolean getFocusOnAccessibility() {
        return this.focusOnAccessibility;
    }

    @Nullable
    public final String getSecondaryDescription() {
        return this.secondaryDescription;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 503;
    }

    public final void setFocusOnAccessibility(boolean z) {
        this.focusOnAccessibility = z;
    }

    public /* synthetic */ FacetDescriptionRecyclerModel(String str, String str2, String str3, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? false : z);
    }
}
