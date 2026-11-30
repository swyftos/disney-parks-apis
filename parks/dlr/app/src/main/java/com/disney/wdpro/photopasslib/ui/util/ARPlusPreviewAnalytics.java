package com.disney.wdpro.photopasslib.ui.util;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/util/ARPlusPreviewAnalytics;", "", "<init>", "()V", "PRODUCT_TYPE_AR_PLUS", "", "CAPTURE_TYPE_AR_PLUS_VIDEO", "CAPTURE_TYPE_AR_PLUS_PHOTO", "DEFAULT_LENS_ID", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ARPlusPreviewAnalytics {
    public static final int $stable = 0;

    @NotNull
    public static final String CAPTURE_TYPE_AR_PLUS_PHOTO = "PHOTO";

    @NotNull
    public static final String CAPTURE_TYPE_AR_PLUS_VIDEO = "VIDEO";

    @NotNull
    public static final String DEFAULT_LENS_ID = "00000000-0000-0000-0000-000000000000";

    @NotNull
    public static final ARPlusPreviewAnalytics INSTANCE = new ARPlusPreviewAnalytics();

    @NotNull
    public static final String PRODUCT_TYPE_AR_PLUS = "AR";

    private ARPlusPreviewAnalytics() {
    }
}
