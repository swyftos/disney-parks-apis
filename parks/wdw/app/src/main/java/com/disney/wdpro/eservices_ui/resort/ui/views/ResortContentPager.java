package com.disney.wdpro.eservices_ui.resort.ui.views;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.resort.config.ResortReservationTabs;
import com.disney.wdpro.eservices_ui.resort.detail.TabFragment;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.facilityui.manager.k;
import gp.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001$B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0015\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010\u001eR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010 R\u001c\u0010\"\u001a\b\u0018\u00010!R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/views/ResortContentPager;", "Landroidx/viewpager/widget/ViewPager;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "position", "", "onTabSelected", "(I)V", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "setFragmentManager", "(Landroidx/fragment/app/FragmentManager;)V", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "resortReservationModel", "Lcom/disney/wdpro/facilityui/manager/k;", "facetCategoryConfig", "setData", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;Lcom/disney/wdpro/facilityui/manager/k;)V", "Landroidx/fragment/app/Fragment;", "getCurrentFragment", "()Landroidx/fragment/app/Fragment;", "Landroid/view/MotionEvent;", MMEConstants.CUSTOM_INFO_LOG, "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "onInterceptTouchEvent", "Landroidx/fragment/app/FragmentManager;", "Lcom/disney/wdpro/eservices_ui/resort/ui/views/ResortContentPager$ResortTabsPagerAdapter;", "resortTabsPagerAdapter", "Lcom/disney/wdpro/eservices_ui/resort/ui/views/ResortContentPager$ResortTabsPagerAdapter;", "ResortTabsPagerAdapter", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResortContentPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortContentPager.kt\ncom/disney/wdpro/eservices_ui/resort/ui/views/ResortContentPager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,157:1\n1#2:158\n*E\n"})
public final class ResortContentPager extends ViewPager {

    @Nullable
    private FragmentManager fragmentManager;

    @Nullable
    private ResortTabsPagerAdapter resortTabsPagerAdapter;

    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u0015J\u000f\u0010\u001c\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$R$\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010&0%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/views/ResortContentPager$ResortTabsPagerAdapter;", "Lcom/disney/wdpro/eservices_ui/resort/ui/views/CustomFragmentPagerAdapter;", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "resortReservationModel", "Lcom/disney/wdpro/facilityui/manager/k;", "facetCategoryConfig", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/ui/views/ResortContentPager;Landroidx/fragment/app/FragmentManager;Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;Lcom/disney/wdpro/facilityui/manager/k;)V", "Lgp/j$a;", "facet", "", "isFacetPresent", "(Lgp/j$a;)Z", "", "position", "Lcom/disney/wdpro/eservices_ui/resort/detail/TabFragment;", "getItem", "(I)Lcom/disney/wdpro/eservices_ui/resort/detail/TabFragment;", "Landroid/view/ViewGroup;", "container", "", "instantiateItem", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "getTabFragment", "getCount", "()I", "", "getPageTitle", "(I)Ljava/lang/CharSequence;", "Landroidx/fragment/app/FragmentManager;", "Landroid/content/Context;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "Lcom/disney/wdpro/facilityui/manager/k;", "Ljava/util/HashMap;", "", "fragmentTags", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/eservices_ui/resort/config/ResortReservationTabs;", "availableTabs", "Ljava/util/List;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nResortContentPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortContentPager.kt\ncom/disney/wdpro/eservices_ui/resort/ui/views/ResortContentPager$ResortTabsPagerAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,157:1\n774#2:158\n865#2,2:159\n774#2:161\n865#2,2:162\n*S KotlinDebug\n*F\n+ 1 ResortContentPager.kt\ncom/disney/wdpro/eservices_ui/resort/ui/views/ResortContentPager$ResortTabsPagerAdapter\n*L\n98#1:158\n98#1:159,2\n99#1:161\n99#1:162,2\n*E\n"})
    public final class ResortTabsPagerAdapter extends CustomFragmentPagerAdapter {

        @NotNull
        private final List<ResortReservationTabs> availableTabs;

        @NotNull
        private final Context context;

        @Nullable
        private final k facetCategoryConfig;

        @Nullable
        private final FragmentManager fragmentManager;

        @NotNull
        private HashMap<Integer, String> fragmentTags;

        @Nullable
        private final ResortReservationModel resortReservationModel;
        final /* synthetic */ ResortContentPager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResortTabsPagerAdapter(@Nullable ResortContentPager resortContentPager, @NotNull FragmentManager fragmentManager, @Nullable Context context, @Nullable ResortReservationModel resortReservationModel, k kVar) {
            ArrayList arrayList;
            super(fragmentManager);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = resortContentPager;
            this.fragmentManager = fragmentManager;
            this.context = context;
            this.resortReservationModel = resortReservationModel;
            this.facetCategoryConfig = kVar;
            this.fragmentTags = new HashMap<>();
            if (resortReservationModel != null) {
                List<ResortReservationTabs> availableTabs = resortReservationModel.getAvailableTabs();
                arrayList = new ArrayList();
                for (Object obj : availableTabs) {
                    if (isFacetPresent(((ResortReservationTabs) obj).getFacet())) {
                        arrayList.add(obj);
                    }
                }
            } else {
                List list = ArraysKt.toList(ResortReservationTabs.values());
                arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (isFacetPresent(((ResortReservationTabs) obj2).getFacet())) {
                        arrayList.add(obj2);
                    }
                }
            }
            this.availableTabs = arrayList;
        }

        private final boolean isFacetPresent(j.a facet) {
            if (facet != null) {
                ResortReservationModel resortReservationModel = this.resortReservationModel;
                Boolean boolValueOf = resortReservationModel != null ? Boolean.valueOf(!resortReservationModel.isFacetPresent(facet, this.facetCategoryConfig)) : null;
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
            }
            return true;
        }

        public int getCount() {
            return this.availableTabs.size();
        }

        @NotNull
        public CharSequence getPageTitle(int position) {
            return this.availableTabs.get(position).getTitle(this.context);
        }

        @Nullable
        public final TabFragment<?> getTabFragment(int position) {
            String str = this.fragmentTags.get(Integer.valueOf(position));
            if (str != null) {
                FragmentManager fragmentManager = this.fragmentManager;
                Fragment fragmentP0 = fragmentManager != null ? fragmentManager.p0(str) : null;
                if (fragmentP0 instanceof TabFragment) {
                    return (TabFragment) fragmentP0;
                }
            }
            return null;
        }

        @Override // com.disney.wdpro.eservices_ui.resort.ui.views.CustomFragmentPagerAdapter
        @NotNull
        public Object instantiateItem(@NotNull ViewGroup container, int position) {
            Intrinsics.checkNotNullParameter(container, "container");
            Object objInstantiateItem = super.instantiateItem(container, position);
            if (objInstantiateItem instanceof Fragment) {
                this.fragmentTags.put(Integer.valueOf(position), ((Fragment) objInstantiateItem).getTag());
            }
            return objInstantiateItem;
        }

        @Override // com.disney.wdpro.eservices_ui.resort.ui.views.CustomFragmentPagerAdapter
        @NotNull
        public TabFragment<?> getItem(int position) {
            return this.availableTabs.get(position).getTabFragment(this.resortReservationModel);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public ResortContentPager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTabSelected(int position) {
        TabFragment<?> tabFragment;
        ResortTabsPagerAdapter resortTabsPagerAdapter = this.resortTabsPagerAdapter;
        if (resortTabsPagerAdapter == null || (tabFragment = resortTabsPagerAdapter.getTabFragment(position)) == null) {
            return;
        }
        tabFragment.onTabSelected();
    }

    @Nullable
    public final Fragment getCurrentFragment() {
        ResortTabsPagerAdapter resortTabsPagerAdapter = this.resortTabsPagerAdapter;
        if (resortTabsPagerAdapter != null) {
            return resortTabsPagerAdapter.getTabFragment(getCurrentItem());
        }
        return null;
    }

    public boolean onInterceptTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        return false;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setData(@Nullable ResortReservationModel resortReservationModel, @Nullable k facetCategoryConfig) {
        if (this.fragmentManager == null) {
            throw new IllegalStateException("Fragment Manager needs to be set before calling setData");
        }
        FragmentManager fragmentManager = this.fragmentManager;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ResortTabsPagerAdapter resortTabsPagerAdapter = new ResortTabsPagerAdapter(this, fragmentManager, context, resortReservationModel, facetCategoryConfig);
        this.resortTabsPagerAdapter = resortTabsPagerAdapter;
        setAdapter(resortTabsPagerAdapter);
        addOnPageChangeListener(new ViewPager.j() { // from class: com.disney.wdpro.eservices_ui.resort.ui.views.ResortContentPager.setData.2
            public void onPageScrollStateChanged(int state) {
            }

            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            public void onPageSelected(int position) {
                ResortContentPager.this.onTabSelected(position);
            }
        });
    }

    public final void setFragmentManager(@Nullable FragmentManager fragmentManager) {
        this.fragmentManager = fragmentManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ResortContentPager(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ResortContentPager(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }
}
