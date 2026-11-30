package com.disney.wdpro.dinecheckin.dine.adapter.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J.\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u0010\u0010\u0014\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000bJ\u001a\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\rR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/dinecheckin/dine/adapter/model/LandingMessageRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", CheckInServiceConstantsKt.PROPERTY_TITLE, "subtitle", "", "focusOnAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "", "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Z)Lcom/disney/wdpro/dinecheckin/dine/adapter/model/LandingMessageRecyclerModel;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getSubtitle", "Z", "getFocusOnAccessibility", "setFocusOnAccessibility", "(Z)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LandingMessageRecyclerModel implements g {
    public static final int $stable = 8;
    private boolean focusOnAccessibility;

    @NotNull
    private final String subtitle;

    @NotNull
    private final String title;

    public LandingMessageRecyclerModel(@NotNull String str, @NotNull String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, CheckInServiceConstantsKt.PROPERTY_TITLE);
        Intrinsics.checkNotNullParameter(str2, "subtitle");
        this.title = str;
        this.subtitle = str2;
        this.focusOnAccessibility = z;
    }

    public static /* synthetic */ LandingMessageRecyclerModel copy$default(LandingMessageRecyclerModel landingMessageRecyclerModel, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = landingMessageRecyclerModel.title;
        }
        if ((i & 2) != 0) {
            str2 = landingMessageRecyclerModel.subtitle;
        }
        if ((i & 4) != 0) {
            z = landingMessageRecyclerModel.focusOnAccessibility;
        }
        return landingMessageRecyclerModel.copy(str, str2, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getFocusOnAccessibility() {
        return this.focusOnAccessibility;
    }

    @NotNull
    public final LandingMessageRecyclerModel copy(@NotNull String title, @NotNull String subtitle, boolean focusOnAccessibility) {
        Intrinsics.checkNotNullParameter(title, CheckInServiceConstantsKt.PROPERTY_TITLE);
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        return new LandingMessageRecyclerModel(title, subtitle, focusOnAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LandingMessageRecyclerModel)) {
            return false;
        }
        LandingMessageRecyclerModel landingMessageRecyclerModel = (LandingMessageRecyclerModel) other;
        return Intrinsics.areEqual(this.title, landingMessageRecyclerModel.title) && Intrinsics.areEqual(this.subtitle, landingMessageRecyclerModel.subtitle) && this.focusOnAccessibility == landingMessageRecyclerModel.focusOnAccessibility;
    }

    public final boolean getFocusOnAccessibility() {
        return this.focusOnAccessibility;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int getViewType() {
        return 2003;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + Boolean.hashCode(this.focusOnAccessibility);
    }

    public final void setFocusOnAccessibility(boolean z) {
        this.focusOnAccessibility = z;
    }

    @NotNull
    public String toString() {
        return "LandingMessageRecyclerModel(title=" + this.title + ", subtitle=" + this.subtitle + ", focusOnAccessibility=" + this.focusOnAccessibility + ")";
    }

    public /* synthetic */ LandingMessageRecyclerModel(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? false : z);
    }
}
