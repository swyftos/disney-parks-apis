package com.go.disney.disneycruise.common.model;

import com.disney.wdpro.profile_ui.R;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CarouselTabModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001Ba\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0003\u0010\b\u001a\u00020\u0007\u0012\b\b\u0003\u0010\t\u001a\u00020\u0007\u0012\b\b\u0003\u0010\n\u001a\u00020\u0007\u0012\b\b\u0003\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0003\u0010\f\u001a\u00020\u0007\u0012\b\b\u0003\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/common/model/CarouselTabModel;", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "isSelected", "", "marginStart", "", "marginEnd", "style", "unselectedTextColor", "selectedTextColor", "unselectedBackground", "selectedBackground", "<init>", "(Ljava/lang/String;ZIIIIIII)V", "getName", "()Ljava/lang/String;", "()Z", "setSelected", "(Z)V", "getMarginStart", "()I", "getMarginEnd", "getStyle", "getUnselectedTextColor", "getSelectedTextColor", "getUnselectedBackground", "getSelectedBackground", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CarouselTabModel {
    private boolean isSelected;
    private final int marginEnd;
    private final int marginStart;
    private final String name;
    private final int selectedBackground;
    private final int selectedTextColor;
    private final int style;
    private final int unselectedBackground;
    private final int unselectedTextColor;

    @JvmOverloads
    public CarouselTabModel(String str, boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        Intrinsics.checkNotNullParameter(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        this.name = str;
        this.isSelected = z;
        this.marginStart = i;
        this.marginEnd = i2;
        this.style = i3;
        this.unselectedTextColor = i4;
        this.selectedTextColor = i5;
        this.unselectedBackground = i6;
        this.selectedBackground = i7;
    }

    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public /* synthetic */ CarouselTabModel(String str, boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i8 & 2) != 0 ? false : z, (i8 & 4) != 0 ? R.dimen.zero_dimension : i, (i8 & 8) != 0 ? R.dimen.zero_dimension : i2, (i8 & 16) != 0 ? R$style.CarouselTabsViewStyle : i3, (i8 & 32) != 0 ? R$color.polaris_active_teal : i4, (i8 & 64) != 0 ? R$color.polaris_hover_teal : i5, (i8 & 128) != 0 ? R$drawable.carousel_tab_unselected_background : i6, (i8 & 256) != 0 ? R$drawable.carousel_tab_selected_background : i7);
    }

    public final int getMarginStart() {
        return this.marginStart;
    }

    public final int getMarginEnd() {
        return this.marginEnd;
    }

    public final int getStyle() {
        return this.style;
    }

    public final int getUnselectedTextColor() {
        return this.unselectedTextColor;
    }

    public final int getSelectedTextColor() {
        return this.selectedTextColor;
    }

    public final int getUnselectedBackground() {
        return this.unselectedBackground;
    }

    public final int getSelectedBackground() {
        return this.selectedBackground;
    }
}
