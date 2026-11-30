package com.disney.wdpro.photopasslib.util.linkhub;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.m;
import com.disney.wdpro.photopass.services.configuration.PhotoPassPark;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.ui.linker.LinkingHubTabType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/photopasslib/util/linkhub/LinkHubTabsAnalyticsUtil;", "", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "photoPassConfig", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/photopasslib/PhotoPassConfig;Lcom/disney/wdpro/analytics/k;)V", "Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabType;", "tab", "", "getTabParkAnalyticsAction", "(Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabType;)Ljava/lang/String;", "photoPassTrackAction", "", "sendAnalyticsTagging", "(Ljava/lang/String;)V", "tabAction", "sendAnalyticsTabAction", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "getPhotoPassConfig", "()Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "setPhotoPassConfig", "(Lcom/disney/wdpro/photopasslib/PhotoPassConfig;)V", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/k;)V", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LinkHubTabsAnalyticsUtil {
    public static final int $stable = 8;

    @NotNull
    private k analyticsHelper;

    @NotNull
    private PhotoPassConfig photoPassConfig;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LinkingHubTabType.values().length];
            try {
                iArr[LinkingHubTabType.SCAN_ENTRY_TAB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LinkingHubTabType.LAL_SCAN_ENTRY_TAB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LinkingHubTabType.MANUAL_ENTRY_TAB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LinkingHubTabType.LAL_MANUAL_ENTRY_TAB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LinkingHubTabType.QR_CODE_TAB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LinkingHubTabType.TICKETS_TAB.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[LinkingHubTabType.MEMORY_MAKER_TAB.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[LinkingHubTabType.NO_TYPE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public LinkHubTabsAnalyticsUtil(@NotNull PhotoPassConfig photoPassConfig, @NotNull k kVar) {
        Intrinsics.checkNotNullParameter(photoPassConfig, "photoPassConfig");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.photoPassConfig = photoPassConfig;
        this.analyticsHelper = kVar;
    }

    @NotNull
    public final k getAnalyticsHelper() {
        return this.analyticsHelper;
    }

    @NotNull
    public final PhotoPassConfig getPhotoPassConfig() {
        return this.photoPassConfig;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final String getTabParkAnalyticsAction(@NotNull LinkingHubTabType tab) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(tab, "tab");
        switch (WhenMappings.$EnumSwitchMapping$0[tab.ordinal()]) {
            case 1:
                return this.photoPassConfig.getParkAffiliation() == PhotoPassPark.WDW ? LinkingHubTabType.SCAN_ENTRY_TAB.getWdwAnalyticsAction() : LinkingHubTabType.SCAN_ENTRY_TAB.getDlrAnalyticsAction();
            case 2:
                return this.photoPassConfig.getParkAffiliation() == PhotoPassPark.WDW ? LinkingHubTabType.LAL_SCAN_ENTRY_TAB.getWdwAnalyticsAction() : LinkingHubTabType.LAL_SCAN_ENTRY_TAB.getDlrAnalyticsAction();
            case 3:
                return this.photoPassConfig.getParkAffiliation() == PhotoPassPark.WDW ? LinkingHubTabType.MANUAL_ENTRY_TAB.getWdwAnalyticsAction() : LinkingHubTabType.MANUAL_ENTRY_TAB.getDlrAnalyticsAction();
            case 4:
                return this.photoPassConfig.getParkAffiliation() == PhotoPassPark.WDW ? LinkingHubTabType.LAL_MANUAL_ENTRY_TAB.getWdwAnalyticsAction() : LinkingHubTabType.LAL_MANUAL_ENTRY_TAB.getDlrAnalyticsAction();
            case 5:
                return this.photoPassConfig.getParkAffiliation() == PhotoPassPark.WDW ? LinkingHubTabType.QR_CODE_TAB.getWdwAnalyticsAction() : LinkingHubTabType.QR_CODE_TAB.getDlrAnalyticsAction();
            case 6:
                return this.photoPassConfig.getParkAffiliation() == PhotoPassPark.WDW ? LinkingHubTabType.TICKETS_TAB.getWdwAnalyticsAction() : LinkingHubTabType.TICKETS_TAB.getDlrAnalyticsAction();
            case 7:
                return this.photoPassConfig.getParkAffiliation() == PhotoPassPark.WDW ? LinkingHubTabType.MEMORY_MAKER_TAB.getWdwAnalyticsAction() : LinkingHubTabType.MEMORY_MAKER_TAB.getDlrAnalyticsAction();
            case 8:
                return LinkingHubTabType.NO_TYPE.getLinkPhotosAnalytics();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void sendAnalyticsTabAction(@NotNull String tabAction) {
        Intrinsics.checkNotNullParameter(tabAction, "tabAction");
        this.analyticsHelper.l(new m.a(tabAction).c("link.category", AnalyticsTrackActions.PHOTOPASS_LINK_CATEGORY).d());
    }

    public final void sendAnalyticsTagging(@NotNull String photoPassTrackAction) {
        Intrinsics.checkNotNullParameter(photoPassTrackAction, "photoPassTrackAction");
        this.analyticsHelper.l(new m.a(photoPassTrackAction).c("link.category", AnalyticsTrackActions.PHOTOPASS_CATEGORY).d());
    }

    public final void setAnalyticsHelper(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.analyticsHelper = kVar;
    }

    public final void setPhotoPassConfig(@NotNull PhotoPassConfig photoPassConfig) {
        Intrinsics.checkNotNullParameter(photoPassConfig, "<set-?>");
        this.photoPassConfig = photoPassConfig;
    }
}
