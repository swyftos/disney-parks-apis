package com.disney.wdpro.dine.mvvm.reservation.detail.resources;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\tH&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/resources/SpecialRequestResourceWrapper;", "", "getSpecialRequestHeaderTitle", "", "getSpecialRequestSubHeader", "getAllergiesHeading", "getSpecialRequestHeading", "getSpecialRequestContent", "getDietaryImageDrawableResource", "", "getAccessibilityImageDrawableResource", "getOtherAllergiesText", "getNoneText", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SpecialRequestResourceWrapper {
    int getAccessibilityImageDrawableResource();

    @NotNull
    String getAllergiesHeading();

    int getDietaryImageDrawableResource();

    @NotNull
    String getNoneText();

    @NotNull
    String getOtherAllergiesText();

    @NotNull
    String getSpecialRequestContent();

    @NotNull
    String getSpecialRequestHeaderTitle();

    @NotNull
    String getSpecialRequestHeading();

    @NotNull
    String getSpecialRequestSubHeader();
}
