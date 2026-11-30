package com.disney.wdpro.hawkeye.ui.hub.manage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.HawkeyeManageGuestSelectorFragment;
import com.disney.wdpro.hawkeye.ui.hub.manage.settings.analytics.HawkeyeSettingsModalAnalyticsData;
import com.disney.wdpro.hawkeye.ui.hub.manage.tab.HawkeyeMediaTypeTabView;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.view_commons.extensions.MATextViewExtensions;
import com.google.android.material.tabs.TabLayout;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wu.o;
import ww.HawkeyeManageViewGuestSelection;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000³\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0007*\u0001`\b\u0007\u0018\u0000 c2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002deB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0005J%\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b#\u0010\"J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010'\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b'\u0010(J-\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b0\u00101J\u0019\u00102\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010-H\u0017¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0006H\u0016¢\u0006\u0004\b4\u0010\u0005J\u000f\u00105\u001a\u00020\u001fH\u0016¢\u0006\u0004\b5\u00106R\u001b\u0010<\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R(\u0010?\u001a\b\u0012\u0004\u0012\u00020>0=8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u001b\u0010U\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u00109\u001a\u0004\bS\u0010TR\"\u0010W\u001a\u00020V8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u0016\u0010^\u001a\u00020]8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010a\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010b¨\u0006f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/HawkeyeManageScreenFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/view_commons/extensions/MATextViewExtensions;", "Lgu/f;", "<init>", "()V", "", "o0", "w0", "", "position", "f0", "(I)V", "initDependencyInjection", "", "selectedGuestId", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "guestList", "r0", "(Ljava/lang/String;Ljava/util/List;)V", hy.c.GUEST_ID, hy.c.PUBLIC_ID, "Lpu/b;", "selectedProduct", "s0", "(Ljava/lang/String;Ljava/lang/String;Lpu/b;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/l$a;", "state", "n0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/l$a;)V", "", "isVisible", "A0", "(Z)V", "B0", "p0", "(Lpu/b;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/a$a;", "y0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/a$a;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onDestroyView", "onBackPressed", "()Z", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/l;", "manageScreenSharedViewModel$delegate", "Lkotlin/Lazy;", "j0", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/l;", "manageScreenSharedViewModel", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/a;", "guestMediaTypesViewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "i0", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setGuestMediaTypesViewModelFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "k0", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lwu/i;", "binding", "Lwu/i;", "Lwu/o;", "mergeBinding", "Lwu/o;", "guestMediaTypesViewModel$delegate", "h0", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/a;", "guestMediaTypesViewModel", "Lxw/b;", "tabConfigurationStrategy", "Lxw/b;", "l0", "()Lxw/b;", "setTabConfigurationStrategy$hawkeye_ui_release", "(Lxw/b;)V", "Lxw/a;", "mediaTabsAdapter", "Lxw/a;", "com/disney/wdpro/hawkeye/ui/hub/manage/HawkeyeManageScreenFragment$d", "tabSelectedListener", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/HawkeyeManageScreenFragment$d;", "Companion", "NavigationArgs", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeManageScreenFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeManageScreenFragment.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/HawkeyeManageScreenFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,282:1\n1#2:283\n257#3,2:284\n257#3,2:286\n257#3,2:288\n257#3,2:290\n257#3,2:292\n257#3,2:294\n10#4,3:296\n13#4:300\n10#5:299\n*S KotlinDebug\n*F\n+ 1 HawkeyeManageScreenFragment.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/HawkeyeManageScreenFragment\n*L\n209#1:284,2\n210#1:286,2\n211#1:288,2\n212#1:290,2\n217#1:292,2\n218#1:294,2\n61#1:296,3\n61#1:300\n61#1:299\n*E\n"})
public final class HawkeyeManageScreenFragment extends Fragment implements MATextViewExtensions, gu.f, TraceFieldInterface {

    @NotNull
    private static final String MANAGE_SCREEN_TAG = "manage_screen_fragment";

    @NotNull
    private static final String NAVIGATION_ARGS = "navigation_args";
    public Trace _nr_trace;

    @Nullable
    private wu.i binding;

    @Inject
    public MAViewModelFactory<a> guestMediaTypesViewModelFactory;
    private xw.a mediaTabsAdapter;

    @Nullable
    private o mergeBinding;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;

    @Inject
    public xw.b tabConfigurationStrategy;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: manageScreenSharedViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy manageScreenSharedViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.f
        public final Object invoke() {
            return HawkeyeManageScreenFragment.x0(this.a);
        }
    });

    /* JADX INFO: renamed from: guestMediaTypesViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy guestMediaTypesViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.g
        public final Object invoke() {
            return HawkeyeManageScreenFragment.m0(this.a);
        }
    });

    @NotNull
    private final d tabSelectedListener = new d();

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b%\u0010\u0016¨\u0006&"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/HawkeyeManageScreenFragment$NavigationArgs;", "Landroid/os/Parcelable;", "", "selectedGuestId", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "guestList", "Lpu/b;", "selectedProduct", hy.c.PUBLIC_ID, "<init>", "(Ljava/lang/String;Ljava/util/List;Lpu/b;Ljava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "Ljava/util/List;", "a", "()Ljava/util/List;", "Lpu/b;", "d", "()Lpu/b;", "b", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NavigationArgs implements Parcelable {

        @NotNull
        private final List<HawkeyeHubGuest> guestList;

        @NotNull
        private final String publicId;

        @NotNull
        private final String selectedGuestId;

        @NotNull
        private final pu.b selectedProduct;

        @NotNull
        public static final Parcelable.Creator<NavigationArgs> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<NavigationArgs> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final NavigationArgs createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                int i = parcel.readInt();
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readParcelable(NavigationArgs.class.getClassLoader()));
                }
                return new NavigationArgs(string, arrayList, pu.b.valueOf(parcel.readString()), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final NavigationArgs[] newArray(int i) {
                return new NavigationArgs[i];
            }
        }

        public NavigationArgs(@NotNull String str, @NotNull List<HawkeyeHubGuest> list, @NotNull pu.b bVar, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "selectedGuestId");
            Intrinsics.checkNotNullParameter(list, "guestList");
            Intrinsics.checkNotNullParameter(bVar, "selectedProduct");
            Intrinsics.checkNotNullParameter(str2, hy.c.PUBLIC_ID);
            this.selectedGuestId = str;
            this.guestList = list;
            this.selectedProduct = bVar;
            this.publicId = str2;
        }

        @NotNull
        public final List<HawkeyeHubGuest> a() {
            return this.guestList;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getPublicId() {
            return this.publicId;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getSelectedGuestId() {
            return this.selectedGuestId;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final pu.b getSelectedProduct() {
            return this.selectedProduct;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigationArgs)) {
                return false;
            }
            NavigationArgs navigationArgs = (NavigationArgs) other;
            return Intrinsics.areEqual(this.selectedGuestId, navigationArgs.selectedGuestId) && Intrinsics.areEqual(this.guestList, navigationArgs.guestList) && this.selectedProduct == navigationArgs.selectedProduct && Intrinsics.areEqual(this.publicId, navigationArgs.publicId);
        }

        public int hashCode() {
            return (((((this.selectedGuestId.hashCode() * 31) + this.guestList.hashCode()) * 31) + this.selectedProduct.hashCode()) * 31) + this.publicId.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigationArgs(selectedGuestId=" + this.selectedGuestId + ", guestList=" + this.guestList + ", selectedProduct=" + this.selectedProduct + ", publicId=" + this.publicId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.selectedGuestId);
            List<HawkeyeHubGuest> list = this.guestList;
            dest.writeInt(list.size());
            Iterator<HawkeyeHubGuest> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable((Parcelable) it.next(), flags);
            }
            dest.writeString(this.selectedProduct.name());
            dest.writeString(this.publicId);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.HawkeyeManageScreenFragment$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/HawkeyeManageScreenFragment$a;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/HawkeyeManageScreenFragment$NavigationArgs;", "navigationArgs", "", "noPush", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "a", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/HawkeyeManageScreenFragment$NavigationArgs;Z)Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "", "MANAGE_SCREEN_TAG", "Ljava/lang/String;", "NAVIGATION_ARGS", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHawkeyeManageScreenFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeManageScreenFragment.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/HawkeyeManageScreenFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,282:1\n1#2:283\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry a(@NotNull NavigationArgs navigationArgs, boolean noPush) {
            Intrinsics.checkNotNullParameter(navigationArgs, "navigationArgs");
            HawkeyeManageScreenFragment hawkeyeManageScreenFragment = new HawkeyeManageScreenFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(HawkeyeManageScreenFragment.NAVIGATION_ARGS, navigationArgs);
            hawkeyeManageScreenFragment.setArguments(bundle);
            FragmentNavigationEntry.b bVarWithAnimations = new FragmentNavigationEntry.b(hawkeyeManageScreenFragment).p(HawkeyeManageScreenFragment.MANAGE_SCREEN_TAG).withAnimations(new com.disney.wdpro.support.anim.e());
            if (noPush) {
                bVarWithAnimations.m();
            }
            FragmentNavigationEntry fragmentNavigationEntryK = bVarWithAnimations.k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/hawkeye/ui/hub/manage/HawkeyeManageScreenFragment$b", "Landroidx/viewpager2/widget/ViewPager2$i;", "", "position", "", "onPageSelected", "(I)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends ViewPager2.i {
        b() {
        }

        public void onPageSelected(int position) {
            super.onPageSelected(position);
            HawkeyeManageScreenFragment.this.f0(position);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class c implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"com/disney/wdpro/hawkeye/ui/hub/manage/HawkeyeManageScreenFragment$d", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$f;", "tab", "", "onTabSelected", "(Lcom/google/android/material/tabs/TabLayout$f;)V", "onTabUnselected", "onTabReselected", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements TabLayout.d {
        d() {
        }

        public void onTabReselected(TabLayout.f tab) {
        }

        public void onTabSelected(TabLayout.f tab) {
            Object objE = tab != null ? tab.e() : null;
            HawkeyeMediaTypeTabView hawkeyeMediaTypeTabView = objE instanceof HawkeyeMediaTypeTabView ? (HawkeyeMediaTypeTabView) objE : null;
            pu.b tabIdentifier = hawkeyeMediaTypeTabView != null ? hawkeyeMediaTypeTabView.getTabIdentifier() : null;
            HawkeyeManageViewGuestSelection hawkeyeManageViewGuestSelection = (HawkeyeManageViewGuestSelection) HawkeyeManageScreenFragment.this.j0().r().getValue();
            if (hawkeyeManageViewGuestSelection != null) {
                HawkeyeManageScreenFragment hawkeyeManageScreenFragment = HawkeyeManageScreenFragment.this;
                hawkeyeManageScreenFragment.h0().t(new HawkeyeSettingsModalAnalyticsData(hawkeyeManageScreenFragment.j0().getNumberOfUsers(), hawkeyeManageScreenFragment.j0().getPositionOfUser(), null, 4, null), hawkeyeManageViewGuestSelection.getGuest(), tabIdentifier);
            }
            if (tabIdentifier != null) {
                HawkeyeManageScreenFragment.this.j0().D(tabIdentifier);
            }
        }

        public void onTabUnselected(TabLayout.f tab) {
        }
    }

    private final void A0(boolean isVisible) {
        wu.i iVar = this.binding;
        if (iVar != null) {
            FrameLayout frameLayout = iVar.guestSelectorFragment;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "guestSelectorFragment");
            frameLayout.setVisibility(isVisible ? 0 : 8);
            View view = iVar.tabShadowTopView;
            Intrinsics.checkNotNullExpressionValue(view, "tabShadowTopView");
            view.setVisibility(isVisible ? 0 : 8);
            FrameLayout frameLayout2 = iVar.tabContainerLayout;
            Intrinsics.checkNotNullExpressionValue(frameLayout2, "tabContainerLayout");
            frameLayout2.setVisibility(isVisible ? 0 : 8);
            ViewPager2 viewPager2 = iVar.guestMediaViewPager;
            Intrinsics.checkNotNullExpressionValue(viewPager2, "guestMediaViewPager");
            viewPager2.setVisibility(isVisible ? 0 : 8);
        }
    }

    private final void B0(boolean isVisible) {
        TextView textView;
        MAAssetView mAAssetView;
        o oVar = this.mergeBinding;
        if (oVar != null && (mAAssetView = oVar.generalErrorAssetView) != null) {
            mAAssetView.setVisibility(isVisible ? 0 : 8);
        }
        o oVar2 = this.mergeBinding;
        if (oVar2 == null || (textView = oVar2.productDidNotLoadTv) == null) {
            return;
        }
        textView.setVisibility(isVisible ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f0(int position) {
        xw.a aVar = this.mediaTabsAdapter;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTabsAdapter");
            aVar = null;
        }
        final View view = aVar.I().get(position).getView();
        if (view != null) {
            view.post(new Runnable() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.i
                @Override // java.lang.Runnable
                public final void run() {
                    HawkeyeManageScreenFragment.g0(view, this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g0(View view, HawkeyeManageScreenFragment hawkeyeManageScreenFragment) {
        wu.i iVar;
        ViewPager2 viewPager2;
        ViewPager2 viewPager3;
        ViewGroup.LayoutParams layoutParams;
        view.measure(View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        wu.i iVar2 = hawkeyeManageScreenFragment.binding;
        if ((iVar2 != null && (viewPager3 = iVar2.guestMediaViewPager) != null && (layoutParams = viewPager3.getLayoutParams()) != null && layoutParams.height == view.getMeasuredHeight()) || (iVar = hawkeyeManageScreenFragment.binding) == null || (viewPager2 = iVar.guestMediaViewPager) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = (iVar == null || viewPager2 == null) ? null : viewPager2.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = view.getMeasuredHeight();
        }
        viewPager2.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final a h0() {
        return (a) this.guestMediaTypesViewModel.getValue();
    }

    private final void initDependencyInjection() {
        com.disney.wdpro.hawkeye.ui.di.c activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.di.HawkeyeMagicBandsAndMoreSubcomponentProvider");
        activity.v().a().a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final l j0() {
        return (l) this.manageScreenSharedViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a m0(HawkeyeManageScreenFragment hawkeyeManageScreenFragment) {
        return (a) v1.d(hawkeyeManageScreenFragment, hawkeyeManageScreenFragment.i0()).a(a.class);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void n0(l.a state) throws NoWhenBranchMatchedException {
        TextView textView;
        MAAssetView mAAssetView;
        if (Intrinsics.areEqual(state, l.a.C0055a.INSTANCE)) {
            A0(true);
            B0(false);
            return;
        }
        if (!(state instanceof l.a.ProductErrorState)) {
            throw new NoWhenBranchMatchedException();
        }
        A0(false);
        B0(true);
        o oVar = this.mergeBinding;
        if (oVar != null && (mAAssetView = oVar.generalErrorAssetView) != null) {
            mAAssetView.drawAsset(((l.a.ProductErrorState) state).getIcon());
        }
        o oVar2 = this.mergeBinding;
        if (oVar2 == null || (textView = oVar2.productDidNotLoadTv) == null) {
            return;
        }
        setTextAndContentDescription(textView, ((l.a.ProductErrorState) state).getMessage());
    }

    private final void o0() {
        MAAssetView mAAssetView;
        o oVar = this.mergeBinding;
        if (oVar == null || (mAAssetView = oVar.generalErrorAssetView) == null) {
            return;
        }
        mAAssetView.configure(new MAAssetView.MAAssetViewConfig(k0(), (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
    }

    private final void p0(pu.b selectedProduct) {
        h0().r().observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.h
            public final Object invoke(Object obj) {
                return HawkeyeManageScreenFragment.q0(this.a, (a.AbstractC0046a) obj);
            }
        }));
        h0().s(selectedProduct);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    public static final Unit q0(HawkeyeManageScreenFragment hawkeyeManageScreenFragment, a.AbstractC0046a abstractC0046a) throws NotImplementedError {
        hawkeyeManageScreenFragment.y0(abstractC0046a);
        return Unit.INSTANCE;
    }

    private final void r0(String selectedGuestId, List<HawkeyeHubGuest> guestList) {
        getChildFragmentManager().r().c(gu.l.guestSelectorFragment, HawkeyeManageGuestSelectorFragment.INSTANCE.a(new HawkeyeManageGuestSelectorFragment.NavigationArgs(selectedGuestId, guestList)), HawkeyeManageGuestSelectorFragment.GUEST_SELECTOR_TAG).k();
    }

    private final void s0(String guestId, String publicId, pu.b selectedProduct) {
        j0().x(guestId, publicId, selectedProduct);
        j0().r().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.c
            public final void onChanged(Object obj) {
                HawkeyeManageScreenFragment.t0(this.a, (HawkeyeManageViewGuestSelection) obj);
            }
        });
        j0().w().observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.d
            public final Object invoke(Object obj) {
                return HawkeyeManageScreenFragment.u0(this.a, (Boolean) obj);
            }
        }));
        j0().s().observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.e
            public final Object invoke(Object obj) {
                return HawkeyeManageScreenFragment.v0(this.a, (l.a) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t0(HawkeyeManageScreenFragment hawkeyeManageScreenFragment, HawkeyeManageViewGuestSelection hawkeyeManageViewGuestSelection) {
        hawkeyeManageScreenFragment.h0().u(hawkeyeManageViewGuestSelection.getGuest());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u0(HawkeyeManageScreenFragment hawkeyeManageScreenFragment, Boolean bool) {
        wu.i iVar = hawkeyeManageScreenFragment.binding;
        if (iVar != null) {
            hawkeyeManageScreenFragment.f0(iVar.guestMediaViewPager.getCurrentItem());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit v0(HawkeyeManageScreenFragment hawkeyeManageScreenFragment, l.a aVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(aVar);
        hawkeyeManageScreenFragment.n0(aVar);
        return Unit.INSTANCE;
    }

    private final void w0() {
        this.mediaTabsAdapter = new xw.a(this);
        wu.i iVar = this.binding;
        if (iVar != null) {
            iVar.guestMediaViewPager.setOffscreenPageLimit(5);
            ViewPager2 viewPager2 = iVar.guestMediaViewPager;
            RecyclerView.h hVar = this.mediaTabsAdapter;
            if (hVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaTabsAdapter");
                hVar = null;
            }
            viewPager2.setAdapter(hVar);
            iVar.guestMediaViewPager.setUserInputEnabled(false);
            new com.google.android.material.tabs.d(iVar.guestMediaTabs, iVar.guestMediaViewPager, l0()).a();
            iVar.guestMediaViewPager.j(new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l x0(HawkeyeManageScreenFragment hawkeyeManageScreenFragment) {
        return (l) v1.c(hawkeyeManageScreenFragment).a(l.class);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    private final void y0(a.AbstractC0046a state) throws NotImplementedError {
        ViewPager2 viewPager2;
        if (!(state instanceof a.AbstractC0046a.b)) {
            throw new NotImplementedError("An operation is not implemented: show error since a null media tab is weird");
        }
        a.AbstractC0046a.b bVar = (a.AbstractC0046a.b) state;
        l0().a(bVar.a());
        xw.a aVar = this.mediaTabsAdapter;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTabsAdapter");
            aVar = null;
        }
        aVar.J(bVar.a());
        final int iB = (bVar.getSelectedMediaTabIndex() == -1 || !bVar.a().get(bVar.getSelectedMediaTabIndex()).getAvailable()) ? 0 : bVar.getSelectedMediaTabIndex();
        j0().D(bVar.a().get(iB).getId());
        wu.i iVar = this.binding;
        if (iVar == null || (viewPager2 = iVar.guestMediaViewPager) == null) {
            return;
        }
        viewPager2.post(new Runnable() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.j
            @Override // java.lang.Runnable
            public final void run() {
                HawkeyeManageScreenFragment.z0(this.a, iB);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z0(HawkeyeManageScreenFragment hawkeyeManageScreenFragment, int i) {
        wu.i iVar = hawkeyeManageScreenFragment.binding;
        if (iVar != null) {
            iVar.guestMediaViewPager.setCurrentItem(i);
            iVar.guestMediaTabs.addOnTabSelectedListener(hawkeyeManageScreenFragment.tabSelectedListener);
        }
    }

    @NotNull
    public final MAViewModelFactory<a> i0() {
        MAViewModelFactory<a> mAViewModelFactory = this.guestMediaTypesViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("guestMediaTypesViewModelFactory");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory k0() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
        return null;
    }

    @NotNull
    public final xw.b l0() {
        xw.b bVar = this.tabConfigurationStrategy;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tabConfigurationStrategy");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        NavigationArgs navigationArgs;
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null || (navigationArgs = (NavigationArgs) arguments.getParcelable(NAVIGATION_ARGS)) == null) {
            return;
        }
        initDependencyInjection();
        o0();
        r0(navigationArgs.getSelectedGuestId(), navigationArgs.a());
        s0(navigationArgs.getSelectedGuestId(), navigationArgs.getPublicId(), navigationArgs.getSelectedProduct());
        w0();
        p0(navigationArgs.getSelectedProduct());
    }

    public boolean onBackPressed() {
        h0().v();
        return false;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NestedScrollView nestedScrollViewB;
        try {
            TraceMachine.enterMethod(this._nr_trace, "HawkeyeManageScreenFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "HawkeyeManageScreenFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        wu.i iVarC = wu.i.c(inflater, container, false);
        this.binding = iVarC;
        this.mergeBinding = (iVarC == null || (nestedScrollViewB = iVarC.b()) == null) ? null : o.a(nestedScrollViewB);
        wu.i iVar = this.binding;
        NestedScrollView nestedScrollViewB2 = iVar != null ? iVar.b() : null;
        TraceMachine.exitMethod();
        return nestedScrollViewB2;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }
}
