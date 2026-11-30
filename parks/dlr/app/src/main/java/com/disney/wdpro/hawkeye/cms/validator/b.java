package com.disney.wdpro.hawkeye.cms.validator;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import yr.HawkeyeRawBannerError;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/hawkeye/cms/validator/b;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lyr/a;", "Lcom/disney/wdpro/hawkeye/cms/validator/a;", "<init>", "()V", "input", "a", "(Lyr/a;)Lcom/disney/wdpro/hawkeye/cms/validator/a;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements ModelMapper<yr.a, HawkeyeValidatorContent> {
    @Inject
    public b() {
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public HawkeyeValidatorContent map(@NotNull yr.a input) {
        String messageText;
        HawkeyeRawBannerError scanServiceErrorBanner;
        String message;
        yr.a.ScanMediaError scanMediaError;
        Intrinsics.checkNotNullParameter(input, "input");
        Map<String, yr.a.ScanMediaError> mapG = input.g();
        String str = StringUtils.EMPTY;
        if (mapG == null || (scanMediaError = mapG.get("BAND_PLUS")) == null || (messageText = scanMediaError.getMessageText()) == null) {
            messageText = StringUtils.EMPTY;
        }
        yr.a.HawkeyeRawScanErrorBanners errorBanners = input.getErrorBanners();
        if (errorBanners != null && (scanServiceErrorBanner = errorBanners.getScanServiceErrorBanner()) != null && (message = scanServiceErrorBanner.getMessage()) != null) {
            str = message;
        }
        return new HawkeyeValidatorContent(messageText, str);
    }
}
