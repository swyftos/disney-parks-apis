package com.disney.wdpro.facilityui.views.category_selector;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.looksery.sdk.listener.AnalyticsListener;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.facilityui.views.category_selector.f, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u001a\u0010\u0010R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/facilityui/views/category_selector/f;", "", "", ResortConfigurationModel.BUTTON_TITLE_KEY, "accessibilityTitle", "", AnalyticsListener.ANALYTICS_COUNT_KEY, "type", "Lkotlin/Function0;", "", "onClick", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "a", "I", "c", "e", "Lkotlin/jvm/functions/Function0;", "d", "()Lkotlin/jvm/functions/Function0;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FilterButtonState {

    @NotNull
    private final String accessibilityTitle;

    @NotNull
    private final String buttonTitle;
    private final int count;

    @NotNull
    private final Function0<Unit> onClick;
    private final int type;

    public FilterButtonState(@NotNull String str, @NotNull String str2, int i, int i2, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(str, ResortConfigurationModel.BUTTON_TITLE_KEY);
        Intrinsics.checkNotNullParameter(str2, "accessibilityTitle");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        this.buttonTitle = str;
        this.accessibilityTitle = str2;
        this.count = i;
        this.type = i2;
        this.onClick = function0;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAccessibilityTitle() {
        return this.accessibilityTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getButtonTitle() {
        return this.buttonTitle;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final Function0<Unit> d() {
        return this.onClick;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getType() {
        return this.type;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterButtonState)) {
            return false;
        }
        FilterButtonState filterButtonState = (FilterButtonState) other;
        return Intrinsics.areEqual(this.buttonTitle, filterButtonState.buttonTitle) && Intrinsics.areEqual(this.accessibilityTitle, filterButtonState.accessibilityTitle) && this.count == filterButtonState.count && this.type == filterButtonState.type && Intrinsics.areEqual(this.onClick, filterButtonState.onClick);
    }

    public int hashCode() {
        return (((((((this.buttonTitle.hashCode() * 31) + this.accessibilityTitle.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + Integer.hashCode(this.type)) * 31) + this.onClick.hashCode();
    }

    @NotNull
    public String toString() {
        return "FilterButtonState(buttonTitle=" + this.buttonTitle + ", accessibilityTitle=" + this.accessibilityTitle + ", count=" + this.count + ", type=" + this.type + ", onClick=" + this.onClick + ")";
    }

    public /* synthetic */ FilterButtonState(String str, String str2, int i, int i2, Function0 function0, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? str : str2, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 1 : i2, function0);
    }
}
