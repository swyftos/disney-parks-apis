package com.disney.wdpro.opp.dine.mvvm.home.domain.entity;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u001b\u001a\u00020\u001cJ\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\u0006\u0010\u001f\u001a\u00020\u0006J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010$\u001a\u00020\nHÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003JL\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\nHÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012¨\u0006,"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderFilter;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "id", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "name", "enable", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "value", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "order", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "retainState", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Double;IZ)V", "getId", "()Ljava/lang/String;", "getName", "getEnable", "()Z", "setEnable", "(Z)V", "getValue", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getOrder", "()I", "getRetainState", "toggle", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getMobileOrderFilterId", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderFilterId;", "isHidden", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Double;IZ)Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderFilter;", "equals", "other", "hashCode", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderFilter.kt\ncom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderFilter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,22:1\n1#2:23\n*E\n"})
public final /* data */ class MobileOrderFilter {
    public static final int $stable = 8;
    private boolean enable;

    @NotNull
    private final String id;

    @NotNull
    private final String name;
    private final int order;
    private final boolean retainState;

    @Nullable
    private final Double value;

    public MobileOrderFilter(@NotNull String str, @NotNull String str2, boolean z, @Nullable Double d, int i, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "name");
        this.id = str;
        this.name = str2;
        this.enable = z;
        this.value = d;
        this.order = i;
        this.retainState = z2;
    }

    public static /* synthetic */ MobileOrderFilter copy$default(MobileOrderFilter mobileOrderFilter, String str, String str2, boolean z, Double d, int i, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mobileOrderFilter.id;
        }
        if ((i2 & 2) != 0) {
            str2 = mobileOrderFilter.name;
        }
        if ((i2 & 4) != 0) {
            z = mobileOrderFilter.enable;
        }
        if ((i2 & 8) != 0) {
            d = mobileOrderFilter.value;
        }
        if ((i2 & 16) != 0) {
            i = mobileOrderFilter.order;
        }
        if ((i2 & 32) != 0) {
            z2 = mobileOrderFilter.retainState;
        }
        int i3 = i;
        boolean z3 = z2;
        return mobileOrderFilter.copy(str, str2, z, d, i3, z3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getRetainState() {
        return this.retainState;
    }

    @NotNull
    public final MobileOrderFilter copy(@NotNull String id, @NotNull String name, boolean enable, @Nullable Double value, int order, boolean retainState) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        return new MobileOrderFilter(id, name, enable, value, order, retainState);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderFilter)) {
            return false;
        }
        MobileOrderFilter mobileOrderFilter = (MobileOrderFilter) other;
        return Intrinsics.areEqual(this.id, mobileOrderFilter.id) && Intrinsics.areEqual(this.name, mobileOrderFilter.name) && this.enable == mobileOrderFilter.enable && Intrinsics.areEqual(this.value, mobileOrderFilter.value) && this.order == mobileOrderFilter.order && this.retainState == mobileOrderFilter.retainState;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final MobileOrderFilterId getMobileOrderFilterId() {
        for (MobileOrderFilterId mobileOrderFilterId : MobileOrderFilterId.values()) {
            if (Intrinsics.areEqual(mobileOrderFilterId.getId(), this.id)) {
                return mobileOrderFilterId;
            }
        }
        return null;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getOrder() {
        return this.order;
    }

    public final boolean getRetainState() {
        return this.retainState;
    }

    @Nullable
    public final Double getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.enable)) * 31;
        Double d = this.value;
        return ((((iHashCode + (d == null ? 0 : d.hashCode())) * 31) + Integer.hashCode(this.order)) * 31) + Boolean.hashCode(this.retainState);
    }

    public final boolean isHidden() {
        return this.order == -1;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    @NotNull
    public String toString() {
        return "MobileOrderFilter(id=" + this.id + ", name=" + this.name + ", enable=" + this.enable + ", value=" + this.value + ", order=" + this.order + ", retainState=" + this.retainState + ")";
    }

    public final void toggle() {
        this.enable = !this.enable;
    }

    public /* synthetic */ MobileOrderFilter(String str, String str2, boolean z, Double d, int i, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? null : d, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? true : z2);
    }
}
