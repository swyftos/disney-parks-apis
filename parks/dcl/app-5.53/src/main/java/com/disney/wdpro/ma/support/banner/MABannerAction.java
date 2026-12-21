package com.disney.wdpro.ma.support.banner;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MABannerModels.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\t\nB\u0013\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0002\u000b\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/support/banner/MABannerAction;", "", "", "bannerTag", "<init>", "(Ljava/lang/String;)V", "Ljava/lang/String;", "getBannerTag", "()Ljava/lang/String;", "Dismiss", "Retry", "Lcom/disney/wdpro/ma/support/banner/MABannerAction$Dismiss;", "Lcom/disney/wdpro/ma/support/banner/MABannerAction$Retry;", "ma-banner_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class MABannerAction {
    private final String bannerTag;

    public /* synthetic */ MABannerAction(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    private MABannerAction(String str) {
        this.bannerTag = str;
    }

    /* JADX INFO: compiled from: MABannerModels.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/support/banner/MABannerAction$Dismiss;", "Lcom/disney/wdpro/ma/support/banner/MABannerAction;", "bannerTag", "", "(Ljava/lang/String;)V", "ma-banner_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Dismiss extends MABannerAction {
        public Dismiss(String str) {
            super(str, null);
        }
    }

    /* JADX INFO: compiled from: MABannerModels.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/support/banner/MABannerAction$Retry;", "Lcom/disney/wdpro/ma/support/banner/MABannerAction;", "bannerTag", "", "(Ljava/lang/String;)V", "ma-banner_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Retry extends MABannerAction {
        public Retry(String str) {
            super(str, null);
        }
    }
}
