package com.disney.wdpro.dine.mvvm.reservation.detail.resources;

import android.content.Context;
import com.disney.wdpro.dine.ui.R;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\u0007H\u0016J\b\u0010\u0010\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/resources/SpecialRequestResourceWrapperImpl;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/resources/SpecialRequestResourceWrapper;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getSpecialRequestHeaderTitle", "", "getSpecialRequestSubHeader", "getAllergiesHeading", "getSpecialRequestHeading", "getSpecialRequestContent", "getDietaryImageDrawableResource", "", "getAccessibilityImageDrawableResource", "getOtherAllergiesText", "getNoneText", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SpecialRequestResourceWrapperImpl implements SpecialRequestResourceWrapper {

    @NotNull
    private final Context context;

    @Inject
    public SpecialRequestResourceWrapperImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.SpecialRequestResourceWrapper
    public int getAccessibilityImageDrawableResource() {
        return R.drawable.ic_reservation_accessibility;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.SpecialRequestResourceWrapper
    @NotNull
    public String getAllergiesHeading() {
        String string = this.context.getString(R.string.dine_allergies_heading);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.SpecialRequestResourceWrapper
    public int getDietaryImageDrawableResource() {
        return R.drawable.ic_reservation_dietary;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.SpecialRequestResourceWrapper
    @NotNull
    public String getNoneText() {
        String string = this.context.getString(R.string.dine_none_text);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.SpecialRequestResourceWrapper
    @NotNull
    public String getOtherAllergiesText() {
        String string = this.context.getString(R.string.dine_other_allergies_text);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.SpecialRequestResourceWrapper
    @NotNull
    public String getSpecialRequestContent() {
        String string = this.context.getString(R.string.dine_special_request_content);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.SpecialRequestResourceWrapper
    @NotNull
    public String getSpecialRequestHeaderTitle() {
        String string = this.context.getString(R.string.dine_special_request_header_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.SpecialRequestResourceWrapper
    @NotNull
    public String getSpecialRequestHeading() {
        String string = this.context.getString(R.string.dine_special_request_heading);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.SpecialRequestResourceWrapper
    @NotNull
    public String getSpecialRequestSubHeader() {
        String string = this.context.getString(R.string.dine_special_request_sub_header_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
