package com.disney.wdpro.opp.dine.mvvm.home.domain.entity;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/QuickFilterToggleModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "id", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "order", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "text", "enabled", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "retainState", "<init>", "(Ljava/lang/String;ILjava/lang/String;ZZ)V", "getId", "()Ljava/lang/String;", "getOrder", "()I", "getText", "getEnabled", "()Z", "getRetainState", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class QuickFilterToggleModel {
    public static final int $stable = 0;
    private final boolean enabled;

    @NotNull
    private final String id;
    private final int order;
    private final boolean retainState;

    @NotNull
    private final String text;

    public QuickFilterToggleModel(@NotNull String str, int i, @NotNull String str2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "text");
        this.id = str;
        this.order = i;
        this.text = str2;
        this.enabled = z;
        this.retainState = z2;
    }

    public static /* synthetic */ QuickFilterToggleModel copy$default(QuickFilterToggleModel quickFilterToggleModel, String str, int i, String str2, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = quickFilterToggleModel.id;
        }
        if ((i2 & 2) != 0) {
            i = quickFilterToggleModel.order;
        }
        if ((i2 & 4) != 0) {
            str2 = quickFilterToggleModel.text;
        }
        if ((i2 & 8) != 0) {
            z = quickFilterToggleModel.enabled;
        }
        if ((i2 & 16) != 0) {
            z2 = quickFilterToggleModel.retainState;
        }
        boolean z3 = z2;
        String str3 = str2;
        return quickFilterToggleModel.copy(str, i, str3, z, z3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getOrder() {
        return this.order;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getRetainState() {
        return this.retainState;
    }

    @NotNull
    public final QuickFilterToggleModel copy(@NotNull String id, int order, @NotNull String text, boolean enabled, boolean retainState) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        return new QuickFilterToggleModel(id, order, text, enabled, retainState);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickFilterToggleModel)) {
            return false;
        }
        QuickFilterToggleModel quickFilterToggleModel = (QuickFilterToggleModel) other;
        return Intrinsics.areEqual(this.id, quickFilterToggleModel.id) && this.order == quickFilterToggleModel.order && Intrinsics.areEqual(this.text, quickFilterToggleModel.text) && this.enabled == quickFilterToggleModel.enabled && this.retainState == quickFilterToggleModel.retainState;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final int getOrder() {
        return this.order;
    }

    public final boolean getRetainState() {
        return this.retainState;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + Integer.hashCode(this.order)) * 31) + this.text.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.retainState);
    }

    @NotNull
    public String toString() {
        return "QuickFilterToggleModel(id=" + this.id + ", order=" + this.order + ", text=" + this.text + ", enabled=" + this.enabled + ", retainState=" + this.retainState + ")";
    }
}
