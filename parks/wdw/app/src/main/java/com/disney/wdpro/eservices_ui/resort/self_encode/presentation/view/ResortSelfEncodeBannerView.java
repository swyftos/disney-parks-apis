package com.disney.wdpro.eservices_ui.resort.self_encode.presentation.view;

import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncodeCTABanner;
import com.disney.wdpro.service.model.resort.ResortItem;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J0\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH&J\u001c\u0010\u000e\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rH&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/view/ResortSelfEncodeBannerView;", "", "setBannerTitle", "", "text", "", "accessibilityText", "setBannerLinkOnDescription", "reservationNumber", "facilityId", "ctaBanner", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeCTABanner;", "resortItem", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "setBannerDescription", "hideBanner", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ResortSelfEncodeBannerView {
    void hideBanner(@Nullable ResortItem resortItem);

    void setBannerDescription(@Nullable String text, @Nullable String accessibilityText);

    void setBannerLinkOnDescription(@Nullable String reservationNumber, @Nullable String facilityId, @Nullable SelfEncodeCTABanner ctaBanner, @Nullable ResortItem resortItem);

    void setBannerTitle(@Nullable String text, @Nullable String accessibilityText);
}
