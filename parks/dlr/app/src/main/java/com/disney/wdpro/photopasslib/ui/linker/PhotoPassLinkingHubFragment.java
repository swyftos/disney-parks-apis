package com.disney.wdpro.photopasslib.ui.linker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.r;
import androidx.viewpager.widget.ViewPager;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.photopass.services.configuration.PhotoPassPark;
import com.disney.wdpro.photopasscommons.ext.g;
import com.disney.wdpro.photopasscommons.ext.i;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.databinding.FragmentLinkingHubTabsBinding;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.util.linkhub.LinkHubTabsAnalyticsUtil;
import com.disney.wdpro.photopasslib.util.linkhub.LinkHubTabsUtil;
import com.disney.wdpro.support.widget.tabs.DisneyHeaderTabLayout;
import com.google.android.material.tabs.TabLayout;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 _2\u00020\u0001:\u0001_B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\t2\u0006\u0010%\u001a\u00020\"2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\tH\u0016¢\u0006\u0004\b(\u0010\u0003J\u000f\u0010)\u001a\u00020\u000eH\u0016¢\u0006\u0004\b)\u0010*R\u001c\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010-\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u0010.R\u0016\u00100\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u0010.R\u0016\u00101\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u0010.R\u0016\u00102\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u0010.R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R2\u00108\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000506j\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0005`78\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010P\u001a\u00020O8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001b\u0010[\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0014\u0010]\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^¨\u0006`"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassLinkingHubFragment;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "", "Lf80/b;", "createTabs", "()Ljava/util/List;", "disneyTab", "", "processTabAction", "(Lf80/b;)V", "Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabType;", "type", "", "getAnalyticsAction", "(Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabType;)Ljava/lang/String;", "selectedTab", "", "getTabPosition", "(Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabType;)I", "applyGlueTextToTabs", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "getAnalyticsPageName", "()Ljava/lang/String;", "disneyTabs", "Ljava/util/List;", "scanTab", "Lf80/b;", "manualEntryTab", "qrTab", "ticketsTab", "memoryMakerTab", "Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassLinkingHubActions;", "linkingHubListener", "Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassLinkingHubActions;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "mapTabs", "Ljava/util/HashMap;", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "photoPassConfig", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "getPhotoPassConfig", "()Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "setPhotoPassConfig", "(Lcom/disney/wdpro/photopasslib/PhotoPassConfig;)V", "Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabsState;", "linkingHubState", "Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabsState;", "getLinkingHubState", "()Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabsState;", "setLinkingHubState", "(Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabsState;)V", "Lcom/disney/wdpro/photopasslib/util/linkhub/LinkHubTabsAnalyticsUtil;", "linkHubTabsAnalyticsUtil", "Lcom/disney/wdpro/photopasslib/util/linkhub/LinkHubTabsAnalyticsUtil;", "getLinkHubTabsAnalyticsUtil", "()Lcom/disney/wdpro/photopasslib/util/linkhub/LinkHubTabsAnalyticsUtil;", "setLinkHubTabsAnalyticsUtil", "(Lcom/disney/wdpro/photopasslib/util/linkhub/LinkHubTabsAnalyticsUtil;)V", "Lcom/disney/wdpro/photopasslib/util/linkhub/LinkHubTabsUtil;", "linkHubTabsUtil", "Lcom/disney/wdpro/photopasslib/util/linkhub/LinkHubTabsUtil;", "getLinkHubTabsUtil", "()Lcom/disney/wdpro/photopasslib/util/linkhub/LinkHubTabsUtil;", "setLinkHubTabsUtil", "(Lcom/disney/wdpro/photopasslib/util/linkhub/LinkHubTabsUtil;)V", "Lcom/disney/wdpro/photopasslib/databinding/FragmentLinkingHubTabsBinding;", "binding$delegate", "Lcom/disney/wdpro/photopasscommons/ext/i;", "getBinding", "()Lcom/disney/wdpro/photopasslib/databinding/FragmentLinkingHubTabsBinding;", "binding", "Landroidx/viewpager/widget/ViewPager$j;", "pagerListener", "Landroidx/viewpager/widget/ViewPager$j;", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassLinkingHubFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassLinkingHubFragment.kt\ncom/disney/wdpro/photopasslib/ui/linker/PhotoPassLinkingHubFragment\n+ 2 PhotoPassExtensions.kt\ncom/disney/wdpro/photopasslib/ui/util/PhotoPassExtensionsUtils\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,219:1\n618#2,4:220\n1878#3,3:224\n*S KotlinDebug\n*F\n+ 1 PhotoPassLinkingHubFragment.kt\ncom/disney/wdpro/photopasslib/ui/linker/PhotoPassLinkingHubFragment\n*L\n89#1:220,4\n204#1:224,3\n*E\n"})
public final class PhotoPassLinkingHubFragment extends f {

    @NotNull
    public static final String landPage = "landPage";
    private List<? extends f80.b> disneyTabs;

    @Inject
    public LinkHubTabsAnalyticsUtil linkHubTabsAnalyticsUtil;

    @Inject
    public LinkHubTabsUtil linkHubTabsUtil;
    private PhotoPassLinkingHubActions linkingHubListener;

    @Inject
    public LinkingHubTabsState linkingHubState;
    private f80.b manualEntryTab;
    private f80.b memoryMakerTab;

    @Inject
    public PhotoPassConfig photoPassConfig;
    private f80.b qrTab;
    private f80.b scanTab;
    private f80.b ticketsTab;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(PhotoPassLinkingHubFragment.class, "binding", "getBinding()Lcom/disney/wdpro/photopasslib/databinding/FragmentLinkingHubTabsBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private HashMap<LinkingHubTabType, f80.b> mapTabs = new HashMap<>();

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final i binding = g.b(this, PhotoPassLinkingHubFragment$binding$2.INSTANCE);

    @NotNull
    private final ViewPager.j pagerListener = new ViewPager.j() { // from class: com.disney.wdpro.photopasslib.ui.linker.PhotoPassLinkingHubFragment$pagerListener$1
        public void onPageScrollStateChanged(int state) {
        }

        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        }

        public void onPageSelected(int position) {
            PhotoPassLinkingHubFragment photoPassLinkingHubFragment = this.this$0;
            List list = photoPassLinkingHubFragment.disneyTabs;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyTabs");
                list = null;
            }
            photoPassLinkingHubFragment.processTabAction((f80.b) list.get(position));
        }
    };

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassLinkingHubFragment$Companion;", "", "<init>", "()V", PhotoPassLinkingHubFragment.landPage, "", "newInstance", "Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassLinkingHubFragment;", "params", "Landroid/os/Bundle;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPhotoPassLinkingHubFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassLinkingHubFragment.kt\ncom/disney/wdpro/photopasslib/ui/linker/PhotoPassLinkingHubFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n1#2:220\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final PhotoPassLinkingHubFragment newInstance(@NotNull Bundle params) {
            Intrinsics.checkNotNullParameter(params, "params");
            PhotoPassLinkingHubFragment photoPassLinkingHubFragment = new PhotoPassLinkingHubFragment();
            photoPassLinkingHubFragment.setArguments(params);
            return photoPassLinkingHubFragment;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LinkingHubTabType.values().length];
            try {
                iArr[LinkingHubTabType.TICKETS_TAB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LinkingHubTabType.MEMORY_MAKER_TAB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void applyGlueTextToTabs() {
        TabLayout.f tabAt;
        int i = 0;
        TabLayout childAt = getBinding().ppDisneyTabLayout.getChildAt(0);
        TabLayout tabLayout = childAt instanceof TabLayout ? childAt : null;
        if (tabLayout == null) {
            return;
        }
        boolean z = getPhotoPassConfig().getParkAffiliation() == PhotoPassPark.WDW;
        for (Object obj : z ? CollectionsKt.listOf(new LinkingHubTabType[]{LinkingHubTabType.SCAN_ENTRY_TAB, LinkingHubTabType.MANUAL_ENTRY_TAB, LinkingHubTabType.QR_CODE_TAB, LinkingHubTabType.TICKETS_TAB, LinkingHubTabType.MEMORY_MAKER_TAB}) : CollectionsKt.listOf(new LinkingHubTabType[]{LinkingHubTabType.MANUAL_ENTRY_TAB, LinkingHubTabType.SCAN_ENTRY_TAB, LinkingHubTabType.QR_CODE_TAB, LinkingHubTabType.TICKETS_TAB})) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            LinkingHubTabType linkingHubTabType = (LinkingHubTabType) obj;
            int wdwTitle = z ? linkingHubTabType.getWdwTitle() : linkingHubTabType.getDlrTitle();
            if (wdwTitle != 0 && (tabAt = tabLayout.getTabAt(i)) != null) {
                tabAt.u(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(wdwTitle)));
            }
            i = i2;
        }
    }

    private final List<f80.b> createTabs() {
        LinkHubTabsUtil linkHubTabsUtil = getLinkHubTabsUtil();
        LinkingHubTabType linkingHubTabType = LinkingHubTabType.SCAN_ENTRY_TAB;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        this.scanTab = linkHubTabsUtil.createTab(linkingHubTabType, resources);
        LinkingHubTabType linkingHubTabType2 = LinkingHubTabType.MANUAL_ENTRY_TAB;
        Resources resources2 = getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        this.manualEntryTab = linkHubTabsUtil.createTab(linkingHubTabType2, resources2);
        LinkingHubTabType linkingHubTabType3 = LinkingHubTabType.QR_CODE_TAB;
        Resources resources3 = getResources();
        Intrinsics.checkNotNullExpressionValue(resources3, "getResources(...)");
        this.qrTab = linkHubTabsUtil.createTab(linkingHubTabType3, resources3);
        LinkingHubTabType linkingHubTabType4 = LinkingHubTabType.TICKETS_TAB;
        Resources resources4 = getResources();
        Intrinsics.checkNotNullExpressionValue(resources4, "getResources(...)");
        this.ticketsTab = linkHubTabsUtil.createTab(linkingHubTabType4, resources4);
        LinkingHubTabType linkingHubTabType5 = LinkingHubTabType.MEMORY_MAKER_TAB;
        Resources resources5 = getResources();
        Intrinsics.checkNotNullExpressionValue(resources5, "getResources(...)");
        this.memoryMakerTab = linkHubTabsUtil.createTab(linkingHubTabType5, resources5);
        f80.b bVar = null;
        if (getPhotoPassConfig().getParkAffiliation() != PhotoPassPark.WDW) {
            f80.b bVar2 = this.manualEntryTab;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("manualEntryTab");
                bVar2 = null;
            }
            f80.b bVar3 = this.scanTab;
            if (bVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scanTab");
                bVar3 = null;
            }
            f80.b bVar4 = this.qrTab;
            if (bVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("qrTab");
                bVar4 = null;
            }
            f80.b bVar5 = this.ticketsTab;
            if (bVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ticketsTab");
            } else {
                bVar = bVar5;
            }
            return CollectionsKt.listOf(new f80.b[]{bVar2, bVar3, bVar4, bVar});
        }
        f80.b bVar6 = this.scanTab;
        if (bVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanTab");
            bVar6 = null;
        }
        f80.b bVar7 = this.manualEntryTab;
        if (bVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("manualEntryTab");
            bVar7 = null;
        }
        f80.b bVar8 = this.qrTab;
        if (bVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrTab");
            bVar8 = null;
        }
        f80.b bVar9 = this.ticketsTab;
        if (bVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ticketsTab");
            bVar9 = null;
        }
        f80.b bVar10 = this.memoryMakerTab;
        if (bVar10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("memoryMakerTab");
        } else {
            bVar = bVar10;
        }
        return CollectionsKt.listOf(new f80.b[]{bVar6, bVar7, bVar8, bVar9, bVar});
    }

    private final String getAnalyticsAction(LinkingHubTabType type) {
        LinkHubTabsAnalyticsUtil linkHubTabsAnalyticsUtil = getLinkHubTabsAnalyticsUtil();
        linkHubTabsAnalyticsUtil.sendAnalyticsTabAction(type.getLinkPhotosAnalytics());
        getLinkingHubState().setCurrentTab(type);
        return linkHubTabsAnalyticsUtil.getTabParkAnalyticsAction(type);
    }

    private final FragmentLinkingHubTabsBinding getBinding() {
        return (FragmentLinkingHubTabsBinding) this.binding.c(this, $$delegatedProperties[0]);
    }

    private final int getTabPosition(LinkingHubTabType selectedTab) {
        List<? extends f80.b> list = this.disneyTabs;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyTabs");
            list = null;
        }
        int iIndexOf = CollectionsKt.indexOf(list, this.mapTabs.get(selectedTab));
        if (iIndexOf > 0) {
            return iIndexOf;
        }
        return 0;
    }

    @JvmStatic
    @NotNull
    public static final PhotoPassLinkingHubFragment newInstance(@NotNull Bundle bundle) {
        return INSTANCE.newInstance(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(PhotoPassLinkingHubFragment photoPassLinkingHubFragment, LinkingHubTabType linkingHubTabType) {
        photoPassLinkingHubFragment.pagerListener.onPageSelected(photoPassLinkingHubFragment.getTabPosition(linkingHubTabType));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processTabAction(f80.b disneyTab) {
        String analyticsAction;
        String linkPhotosAnalytics = LinkingHubTabType.NO_TYPE == getLinkingHubState().getOldTab() ? "default" : getLinkingHubState().getOldTab().getLinkPhotosAnalytics();
        getLinkingHubState().setOldTab(getLinkingHubState().getCurrentTab());
        f80.b bVar = this.scanTab;
        PhotoPassLinkingHubActions photoPassLinkingHubActions = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanTab");
            bVar = null;
        }
        boolean z = false;
        if (Intrinsics.areEqual(disneyTab, bVar)) {
            analyticsAction = getAnalyticsAction(LinkingHubTabType.SCAN_ENTRY_TAB);
        } else {
            f80.b bVar2 = this.manualEntryTab;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("manualEntryTab");
                bVar2 = null;
            }
            if (Intrinsics.areEqual(disneyTab, bVar2)) {
                analyticsAction = getAnalyticsAction(LinkingHubTabType.MANUAL_ENTRY_TAB);
            } else {
                f80.b bVar3 = this.qrTab;
                if (bVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("qrTab");
                    bVar3 = null;
                }
                if (Intrinsics.areEqual(disneyTab, bVar3)) {
                    analyticsAction = getAnalyticsAction(LinkingHubTabType.QR_CODE_TAB);
                } else {
                    f80.b bVar4 = this.ticketsTab;
                    if (bVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ticketsTab");
                        bVar4 = null;
                    }
                    if (Intrinsics.areEqual(disneyTab, bVar4)) {
                        analyticsAction = getAnalyticsAction(LinkingHubTabType.TICKETS_TAB);
                    } else {
                        f80.b bVar5 = this.memoryMakerTab;
                        if (bVar5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("memoryMakerTab");
                            bVar5 = null;
                        }
                        if (Intrinsics.areEqual(disneyTab, bVar5)) {
                            analyticsAction = getAnalyticsAction(LinkingHubTabType.MEMORY_MAKER_TAB);
                        } else {
                            analyticsAction = "";
                        }
                    }
                    z = true;
                }
            }
        }
        getLinkHubTabsAnalyticsUtil().sendAnalyticsTabAction(linkPhotosAnalytics);
        int i = WhenMappings.$EnumSwitchMapping$0[getLinkingHubState().getCurrentTab().ordinal()];
        if (i == 1 || i == 2) {
            LinkingHubTabType currentTab = getLinkingHubState().getCurrentTab();
            getLinkingHubState().setCurrentTab(getLinkingHubState().getOldTab());
            getLinkingHubState().setOldTab(currentTab);
        }
        getLinkHubTabsAnalyticsUtil().sendAnalyticsTagging(analyticsAction);
        if (z) {
            PhotoPassLinkingHubActions photoPassLinkingHubActions2 = this.linkingHubListener;
            if (photoPassLinkingHubActions2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linkingHubListener");
            } else {
                photoPassLinkingHubActions = photoPassLinkingHubActions2;
            }
            photoPassLinkingHubActions.navigateToTicketsAndPasses();
        }
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final LinkHubTabsAnalyticsUtil getLinkHubTabsAnalyticsUtil() {
        LinkHubTabsAnalyticsUtil linkHubTabsAnalyticsUtil = this.linkHubTabsAnalyticsUtil;
        if (linkHubTabsAnalyticsUtil != null) {
            return linkHubTabsAnalyticsUtil;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkHubTabsAnalyticsUtil");
        return null;
    }

    @NotNull
    public final LinkHubTabsUtil getLinkHubTabsUtil() {
        LinkHubTabsUtil linkHubTabsUtil = this.linkHubTabsUtil;
        if (linkHubTabsUtil != null) {
            return linkHubTabsUtil;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkHubTabsUtil");
        return null;
    }

    @NotNull
    public final LinkingHubTabsState getLinkingHubState() {
        LinkingHubTabsState linkingHubTabsState = this.linkingHubState;
        if (linkingHubTabsState != null) {
            return linkingHubTabsState;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkingHubState");
        return null;
    }

    @NotNull
    public final PhotoPassConfig getPhotoPassConfig() {
        PhotoPassConfig photoPassConfig = this.photoPassConfig;
        if (photoPassConfig != null) {
            return photoPassConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("photoPassConfig");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.linkingHubListener = (PhotoPassLinkingHubActions) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        r activity = getActivity();
        f80.b bVar = null;
        Object applicationContext = activity != null ? activity.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent().inject(this);
        this.disneyTabs = createTabs();
        HashMap<LinkingHubTabType, f80.b> map = this.mapTabs;
        LinkingHubTabType linkingHubTabType = LinkingHubTabType.SCAN_ENTRY_TAB;
        f80.b bVar2 = this.scanTab;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanTab");
            bVar2 = null;
        }
        map.put(linkingHubTabType, bVar2);
        HashMap<LinkingHubTabType, f80.b> map2 = this.mapTabs;
        LinkingHubTabType linkingHubTabType2 = LinkingHubTabType.MANUAL_ENTRY_TAB;
        f80.b bVar3 = this.manualEntryTab;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("manualEntryTab");
            bVar3 = null;
        }
        map2.put(linkingHubTabType2, bVar3);
        HashMap<LinkingHubTabType, f80.b> map3 = this.mapTabs;
        LinkingHubTabType linkingHubTabType3 = LinkingHubTabType.QR_CODE_TAB;
        f80.b bVar4 = this.qrTab;
        if (bVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrTab");
            bVar4 = null;
        }
        map3.put(linkingHubTabType3, bVar4);
        HashMap<LinkingHubTabType, f80.b> map4 = this.mapTabs;
        LinkingHubTabType linkingHubTabType4 = LinkingHubTabType.TICKETS_TAB;
        f80.b bVar5 = this.ticketsTab;
        if (bVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ticketsTab");
            bVar5 = null;
        }
        map4.put(linkingHubTabType4, bVar5);
        HashMap<LinkingHubTabType, f80.b> map5 = this.mapTabs;
        LinkingHubTabType linkingHubTabType5 = LinkingHubTabType.MEMORY_MAKER_TAB;
        f80.b bVar6 = this.memoryMakerTab;
        if (bVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("memoryMakerTab");
        } else {
            bVar = bVar6;
        }
        map5.put(linkingHubTabType5, bVar);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_linking_hub_tabs, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public void onStart() {
        super.onStart();
        getBinding().ppDisneyTabLayout.setCurrentTab(getTabPosition(getLinkingHubState().getCurrentTab()));
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        final LinkingHubTabType linkingHubTabType;
        Object serializable;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        List<? extends f80.b> list = null;
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                serializable = arguments.getSerializable(landPage, LinkingHubTabType.class);
            } else {
                Object serializable2 = arguments.getSerializable(landPage);
                if (!(serializable2 instanceof LinkingHubTabType)) {
                    serializable2 = null;
                }
                serializable = (LinkingHubTabType) serializable2;
            }
            linkingHubTabType = (LinkingHubTabType) serializable;
        } else {
            linkingHubTabType = null;
        }
        Intrinsics.checkNotNull(linkingHubTabType, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.ui.linker.LinkingHubTabType");
        getLinkingHubState().setCurrentTab(linkingHubTabType);
        DisneyHeaderTabLayout disneyHeaderTabLayout = getBinding().ppDisneyTabLayout;
        List<? extends f80.b> list2 = this.disneyTabs;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyTabs");
            list2 = null;
        }
        disneyHeaderTabLayout.c(list2, getChildFragmentManager(), getTabPosition(linkingHubTabType));
        ViewPager viewPagerFindViewById = getBinding().ppDisneyTabLayout.findViewById(R.id.view_pager);
        if (viewPagerFindViewById != null) {
            List<? extends f80.b> list3 = this.disneyTabs;
            if (list3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyTabs");
            } else {
                list = list3;
            }
            viewPagerFindViewById.setOffscreenPageLimit(list.size() - 1);
        }
        applyGlueTextToTabs();
        getBinding().ppDisneyTabLayout.setOnPageChangeListener(this.pagerListener);
        getBinding().ppDisneyTabLayout.post(new Runnable() { // from class: com.disney.wdpro.photopasslib.ui.linker.a
            @Override // java.lang.Runnable
            public final void run() {
                PhotoPassLinkingHubFragment.onViewCreated$lambda$0(this.a, linkingHubTabType);
            }
        });
    }

    public final void setLinkHubTabsAnalyticsUtil(@NotNull LinkHubTabsAnalyticsUtil linkHubTabsAnalyticsUtil) {
        Intrinsics.checkNotNullParameter(linkHubTabsAnalyticsUtil, "<set-?>");
        this.linkHubTabsAnalyticsUtil = linkHubTabsAnalyticsUtil;
    }

    public final void setLinkHubTabsUtil(@NotNull LinkHubTabsUtil linkHubTabsUtil) {
        Intrinsics.checkNotNullParameter(linkHubTabsUtil, "<set-?>");
        this.linkHubTabsUtil = linkHubTabsUtil;
    }

    public final void setLinkingHubState(@NotNull LinkingHubTabsState linkingHubTabsState) {
        Intrinsics.checkNotNullParameter(linkingHubTabsState, "<set-?>");
        this.linkingHubState = linkingHubTabsState;
    }

    public final void setPhotoPassConfig(@NotNull PhotoPassConfig photoPassConfig) {
        Intrinsics.checkNotNullParameter(photoPassConfig, "<set-?>");
        this.photoPassConfig = photoPassConfig;
    }
}
