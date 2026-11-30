package com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.ui.hub.manage.l;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.primitive.MAInt;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.viewpager.MAPeekNeighborPagesPageTransformer;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import gu.i;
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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 G2\u00020\u0001:\u0002HIB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J%\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\u0003R(\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001b\u00104\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001b\u00109\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00101\u001a\u0004\b7\u00108R\"\u0010;\u001a\u00020:8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0016\u0010B\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006J"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/HawkeyeManageGuestSelectorFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "initViews", "initDependencyInjection", "", "defaultSelectedGuestId", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "guestList", "j0", "(Ljava/lang/String;Ljava/util/List;)V", "newSelectedGuest", "g0", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;Ljava/util/List;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/g$a;", "state", "h0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/g$a;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onDestroyView", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/g;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "e0", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/pager/b;", "tabConfigurationStrategy", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/pager/b;", "c0", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/pager/b;", "setTabConfigurationStrategy$hawkeye_ui_release", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/pager/b;)V", "guestSelectorViewModel$delegate", "Lkotlin/Lazy;", "Z", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/g;", "guestSelectorViewModel", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/l;", "sharedManageScreenViewModel$delegate", "b0", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/l;", "sharedManageScreenViewModel", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "a0", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/pager/c;", "guestSelectorAdapter", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/pager/c;", "Lwu/f;", "binding", "Lwu/f;", "Companion", "NavigationArgs", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeManageGuestSelectorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeManageGuestSelectorFragment.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/HawkeyeManageGuestSelectorFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,154:1\n1#2:155\n10#3,3:156\n13#3:160\n10#4:159\n*S KotlinDebug\n*F\n+ 1 HawkeyeManageGuestSelectorFragment.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/HawkeyeManageGuestSelectorFragment\n*L\n40#1:156,3\n40#1:160\n40#1:159\n*E\n"})
public final class HawkeyeManageGuestSelectorFragment extends Fragment implements TraceFieldInterface {

    @NotNull
    public static final String GUEST_SELECTOR_TAG = "guest_selector_fragment";

    @NotNull
    private static final String NAVIGATION_ARGS = "navigation_args";
    public Trace _nr_trace;

    @Nullable
    private wu.f binding;
    private com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.pager.c guestSelectorAdapter;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;

    @Inject
    public com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.pager.b tabConfigurationStrategy;

    @Inject
    public MAViewModelFactory<g> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: guestSelectorViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy guestSelectorViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.a
        public final Object invoke() {
            return HawkeyeManageGuestSelectorFragment.f0(this.a);
        }
    });

    /* JADX INFO: renamed from: sharedManageScreenViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy sharedManageScreenViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.b
        public final Object invoke() {
            return HawkeyeManageGuestSelectorFragment.m0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000bJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0013R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/HawkeyeManageGuestSelectorFragment$NavigationArgs;", "Landroid/os/Parcelable;", "", "defaultGuestSelectedId", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "guestList", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NavigationArgs implements Parcelable {

        @NotNull
        private final String defaultGuestSelectedId;

        @NotNull
        private final List<HawkeyeHubGuest> guestList;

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
                return new NavigationArgs(string, arrayList);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final NavigationArgs[] newArray(int i) {
                return new NavigationArgs[i];
            }
        }

        public NavigationArgs(@NotNull String str, @NotNull List<HawkeyeHubGuest> list) {
            Intrinsics.checkNotNullParameter(str, "defaultGuestSelectedId");
            Intrinsics.checkNotNullParameter(list, "guestList");
            this.defaultGuestSelectedId = str;
            this.guestList = list;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDefaultGuestSelectedId() {
            return this.defaultGuestSelectedId;
        }

        @NotNull
        public final List<HawkeyeHubGuest> b() {
            return this.guestList;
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
            return Intrinsics.areEqual(this.defaultGuestSelectedId, navigationArgs.defaultGuestSelectedId) && Intrinsics.areEqual(this.guestList, navigationArgs.guestList);
        }

        public int hashCode() {
            return (this.defaultGuestSelectedId.hashCode() * 31) + this.guestList.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigationArgs(defaultGuestSelectedId=" + this.defaultGuestSelectedId + ", guestList=" + this.guestList + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.defaultGuestSelectedId);
            List<HawkeyeHubGuest> list = this.guestList;
            dest.writeInt(list.size());
            Iterator<HawkeyeHubGuest> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable((Parcelable) it.next(), flags);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.HawkeyeManageGuestSelectorFragment$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/HawkeyeManageGuestSelectorFragment$a;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/HawkeyeManageGuestSelectorFragment$NavigationArgs;", "navigationArgs", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/HawkeyeManageGuestSelectorFragment;", "a", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/HawkeyeManageGuestSelectorFragment$NavigationArgs;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/HawkeyeManageGuestSelectorFragment;", "", "GUEST_SELECTOR_TAG", "Ljava/lang/String;", "NAVIGATION_ARGS", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HawkeyeManageGuestSelectorFragment a(@NotNull NavigationArgs navigationArgs) {
            Intrinsics.checkNotNullParameter(navigationArgs, "navigationArgs");
            HawkeyeManageGuestSelectorFragment hawkeyeManageGuestSelectorFragment = new HawkeyeManageGuestSelectorFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(HawkeyeManageGuestSelectorFragment.NAVIGATION_ARGS, navigationArgs);
            hawkeyeManageGuestSelectorFragment.setArguments(bundle);
            return hawkeyeManageGuestSelectorFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/HawkeyeManageGuestSelectorFragment$b", "Landroidx/viewpager2/widget/ViewPager2$i;", "", "position", "", "onPageSelected", "(I)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends ViewPager2.i {
        b() {
        }

        public void onPageSelected(int position) {
            HawkeyeManageGuestSelectorFragment.this.Z().v(position);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final g Z() {
        return (g) this.guestSelectorViewModel.getValue();
    }

    private final l b0() {
        return (l) this.sharedManageScreenViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g f0(HawkeyeManageGuestSelectorFragment hawkeyeManageGuestSelectorFragment) {
        return (g) v1.d(hawkeyeManageGuestSelectorFragment, hawkeyeManageGuestSelectorFragment.e0()).a(g.class);
    }

    private final void g0(HawkeyeHubGuest newSelectedGuest, List<HawkeyeHubGuest> guestList) {
        b0().C(CollectionsKt.indexOf(guestList, newSelectedGuest));
        if (newSelectedGuest != null) {
            b0().y(newSelectedGuest);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    private final void h0(final g.a state) throws NoWhenBranchMatchedException, NotImplementedError {
        if (!(state instanceof g.a.Initialized)) {
            if (Intrinsics.areEqual(state, g.a.C0054a.INSTANCE)) {
                return;
            }
            if (state != null) {
                throw new NoWhenBranchMatchedException();
            }
            throw new NotImplementedError("An operation is not implemented: State was null");
        }
        g.a.Initialized bVar = (g.a.Initialized) state;
        c0().c(bVar.a());
        com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.pager.c cVar = this.guestSelectorAdapter;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestSelectorAdapter");
            cVar = null;
        }
        cVar.setItems(bVar.a());
        final wu.f fVar = this.binding;
        if (fVar != null) {
            fVar.guestListPager.post(new Runnable() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.e
                @Override // java.lang.Runnable
                public final void run() {
                    HawkeyeManageGuestSelectorFragment.i0(fVar, state, this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i0(wu.f fVar, g.a aVar, HawkeyeManageGuestSelectorFragment hawkeyeManageGuestSelectorFragment) {
        fVar.guestListPager.m(((g.a.Initialized) aVar).getStartingGuestPosition(), true);
        fVar.guestListPager.j(hawkeyeManageGuestSelectorFragment.new b());
    }

    private final void initDependencyInjection() {
        com.disney.wdpro.hawkeye.ui.di.c cVarRequireActivity = requireActivity();
        Intrinsics.checkNotNull(cVarRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.di.HawkeyeMagicBandsAndMoreSubcomponentProvider");
        cVarRequireActivity.v().l().a(this);
    }

    private final void initViews() {
        wu.f fVar = this.binding;
        if (fVar != null) {
            fVar.guestListPager.setClipChildren(false);
            View childAt = fVar.guestListPager.getChildAt(0);
            ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup != null) {
                viewGroup.setClipChildren(false);
            }
            com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.pager.c cVar = new com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.pager.c(a0());
            this.guestSelectorAdapter = cVar;
            fVar.guestListPager.setAdapter(cVar);
            fVar.guestListPager.setOffscreenPageLimit(2);
            fVar.guestListPager.setPageTransformer(new MAPeekNeighborPagesPageTransformer(new MAInt.MANonNegativeInt(MathKt.roundToInt(getResources().getDimension(i.hawkeye_translation_to_reveal_side_guests)))));
            new com.google.android.material.tabs.d(fVar.guestTabs, fVar.guestListPager, c0()).a();
        }
    }

    private final void j0(String defaultSelectedGuestId, final List<HawkeyeHubGuest> guestList) {
        Z().s().observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.c
            public final Object invoke(Object obj) {
                return HawkeyeManageGuestSelectorFragment.k0(this.a, (g.a) obj);
            }
        }));
        Z().r().observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.d
            public final Object invoke(Object obj) {
                return HawkeyeManageGuestSelectorFragment.l0(this.a, guestList, (HawkeyeHubGuest) obj);
            }
        }));
        Z().t(defaultSelectedGuestId, guestList);
        b0().B(guestList.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    public static final Unit k0(HawkeyeManageGuestSelectorFragment hawkeyeManageGuestSelectorFragment, g.a aVar) throws NoWhenBranchMatchedException, NotImplementedError {
        hawkeyeManageGuestSelectorFragment.h0(aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l0(HawkeyeManageGuestSelectorFragment hawkeyeManageGuestSelectorFragment, List list, HawkeyeHubGuest hawkeyeHubGuest) {
        hawkeyeManageGuestSelectorFragment.g0(hawkeyeHubGuest, list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l m0(HawkeyeManageGuestSelectorFragment hawkeyeManageGuestSelectorFragment) {
        Fragment fragmentRequireParentFragment = hawkeyeManageGuestSelectorFragment.requireParentFragment();
        Intrinsics.checkNotNullExpressionValue(fragmentRequireParentFragment, "requireParentFragment(...)");
        return (l) v1.c(fragmentRequireParentFragment).a(l.class);
    }

    @NotNull
    public final MAAssetTypeRendererFactory a0() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.pager.b c0() {
        com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.pager.b bVar = this.tabConfigurationStrategy;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tabConfigurationStrategy");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<g> e0() {
        MAViewModelFactory<g> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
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
        initViews();
        j0(navigationArgs.getDefaultGuestSelectedId(), navigationArgs.b());
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "HawkeyeManageGuestSelectorFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "HawkeyeManageGuestSelectorFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        wu.f fVarC = wu.f.c(inflater, container, false);
        this.binding = fVarC;
        ConstraintLayout constraintLayoutB = fVarC != null ? fVarC.b() : null;
        TraceMachine.exitMethod();
        return constraintLayoutB;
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
