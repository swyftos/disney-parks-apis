package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.error;

import com.braze.configuration.BrazeConfigurationProvider;
import com.disney.wdpro.ma.support.banner.BaseBannerMessageType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: HawkeyeErrorTypes.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0006B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0001\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/error/HawkeyeErrorTypes;", "Lcom/disney/wdpro/ma/support/banner/BaseBannerMessageType;", "withRetry", "", "<init>", "(Z)V", BrazeConfigurationProvider.DEFAULT_NOTIFICATION_CHANNEL_NAME_DEFAULT_VALUE, "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/error/HawkeyeErrorTypes$General;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class HawkeyeErrorTypes extends BaseBannerMessageType {
    public /* synthetic */ HawkeyeErrorTypes(boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(z);
    }

    /* JADX INFO: compiled from: HawkeyeErrorTypes.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/error/HawkeyeErrorTypes$General;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/error/HawkeyeErrorTypes;", "withRetry", "", "<init>", "(Z)V", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class General extends HawkeyeErrorTypes {
        public General(boolean z) {
            super(z, null);
        }
    }

    private HawkeyeErrorTypes(boolean z) {
        super(z);
    }
}
