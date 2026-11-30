package com.disney.wdpro.photopasslib.util.linkhub;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.photopass.services.configuration.PhotoPassPark;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.linker.LinkingHubTabType;
import com.disney.wdpro.photopasslib.ui.linker.PhotoPassQRCodeFragment;
import com.disney.wdpro.photopasslib.ui.linker.PhotoPassTicketsPassesFragment;
import com.disney.wdpro.photopasslib.ui.linker.auto.PhotoPassIdScanFragment;
import com.disney.wdpro.photopasslib.ui.linker.manual.PhotoPassIdManualEntryFragment;
import f80.b;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0005¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/photopasslib/util/linkhub/LinkHubTabsUtil;", "", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "photoPassConfig", "<init>", "(Lcom/disney/wdpro/photopasslib/PhotoPassConfig;)V", "Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabType;", "tab", "", "getTabParkTitle", "(Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabType;)I", "type", "Landroidx/fragment/app/Fragment;", "getFragment", "(Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabType;)Landroidx/fragment/app/Fragment;", "getIcon", "Landroid/content/res/Resources;", "resources", "Lf80/b;", "createTab", "(Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabType;Landroid/content/res/Resources;)Lf80/b;", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "getPhotoPassConfig", "()Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "setPhotoPassConfig", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LinkHubTabsUtil {
    public static final int $stable = 8;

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
    public LinkHubTabsUtil(@NotNull PhotoPassConfig photoPassConfig) {
        Intrinsics.checkNotNullParameter(photoPassConfig, "photoPassConfig");
        this.photoPassConfig = photoPassConfig;
    }

    private final Fragment getFragment(LinkingHubTabType type) {
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                Bundle bundle = new Bundle();
                bundle.putSerializable(PhotoPassIdScanFragment.SCAN_ENTRY_TYPE, PhotoPassIdScanFragment.ScanEntryType.SCAN_ENTRY);
                return PhotoPassIdScanFragment.INSTANCE.newInstance(bundle);
            case 2:
                Bundle bundle2 = new Bundle();
                bundle2.putSerializable(PhotoPassIdScanFragment.SCAN_ENTRY_TYPE, PhotoPassIdScanFragment.ScanEntryType.LAL_SCAN_ENTRY);
                return PhotoPassIdScanFragment.INSTANCE.newInstance(bundle2);
            case 3:
                return PhotoPassIdManualEntryFragment.INSTANCE.newInstance(new Bundle());
            case 4:
                return PhotoPassIdManualEntryFragment.INSTANCE.newInstance(new Bundle());
            case 5:
                return PhotoPassQRCodeFragment.INSTANCE.newInstance(new Bundle());
            case 6:
                return PhotoPassTicketsPassesFragment.INSTANCE.newInstance(new Bundle());
            case 7:
                return PhotoPassTicketsPassesFragment.INSTANCE.newInstance(new Bundle());
            default:
                return new Fragment();
        }
    }

    private final int getIcon(LinkingHubTabType type) {
        int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i != 6) {
            return i != 7 ? type.getDlrIcon() : LinkingHubTabType.MEMORY_MAKER_TAB.getWdwIcon();
        }
        return this.photoPassConfig.getParkAffiliation() == PhotoPassPark.WDW ? LinkingHubTabType.TICKETS_TAB.getWdwIcon() : LinkingHubTabType.TICKETS_TAB.getDlrIcon();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final int getTabParkTitle(LinkingHubTabType tab) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[tab.ordinal()]) {
            case 1:
                return this.photoPassConfig.getParkAffiliation() == PhotoPassPark.WDW ? LinkingHubTabType.SCAN_ENTRY_TAB.getWdwTitle() : LinkingHubTabType.SCAN_ENTRY_TAB.getDlrTitle();
            case 2:
                return this.photoPassConfig.getParkAffiliation() == PhotoPassPark.WDW ? LinkingHubTabType.LAL_SCAN_ENTRY_TAB.getWdwTitle() : LinkingHubTabType.LAL_SCAN_ENTRY_TAB.getDlrTitle();
            case 3:
                return this.photoPassConfig.getParkAffiliation() == PhotoPassPark.WDW ? LinkingHubTabType.MANUAL_ENTRY_TAB.getWdwTitle() : LinkingHubTabType.MANUAL_ENTRY_TAB.getDlrTitle();
            case 4:
                return this.photoPassConfig.getParkAffiliation() == PhotoPassPark.WDW ? LinkingHubTabType.LAL_MANUAL_ENTRY_TAB.getWdwTitle() : LinkingHubTabType.LAL_MANUAL_ENTRY_TAB.getDlrTitle();
            case 5:
                return this.photoPassConfig.getParkAffiliation() == PhotoPassPark.WDW ? LinkingHubTabType.QR_CODE_TAB.getWdwTitle() : LinkingHubTabType.QR_CODE_TAB.getDlrTitle();
            case 6:
                return this.photoPassConfig.getParkAffiliation() == PhotoPassPark.WDW ? LinkingHubTabType.TICKETS_TAB.getWdwTitle() : LinkingHubTabType.TICKETS_TAB.getDlrTitle();
            case 7:
                return this.photoPassConfig.getParkAffiliation() == PhotoPassPark.WDW ? LinkingHubTabType.MEMORY_MAKER_TAB.getWdwTitle() : LinkingHubTabType.MEMORY_MAKER_TAB.getDlrTitle();
            case 8:
                return LinkingHubTabType.NO_TYPE.getWdwTitle();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public final b createTab(@NotNull LinkingHubTabType type, @NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(resources, "resources");
        b bVarE = new b.a().f(getFragment(type)).g(getIcon(type)).h(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(resources.getString(getTabParkTitle(type)))).e();
        Intrinsics.checkNotNullExpressionValue(bVarE, "build(...)");
        return bVarE;
    }

    @NotNull
    public final PhotoPassConfig getPhotoPassConfig() {
        return this.photoPassConfig;
    }

    public final void setPhotoPassConfig(@NotNull PhotoPassConfig photoPassConfig) {
        Intrinsics.checkNotNullParameter(photoPassConfig, "<set-?>");
        this.photoPassConfig = photoPassConfig;
    }
}
