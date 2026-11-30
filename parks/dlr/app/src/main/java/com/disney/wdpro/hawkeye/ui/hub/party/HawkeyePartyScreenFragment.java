package com.disney.wdpro.hawkeye.ui.hub.party;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.ui.hub.party.adapter.i;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.ma_loader.MAFullScreenLoaderConfig;
import com.disney.wdpro.ma.support.ma_loader.MALoaderExtensions;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import com.disney.wdpro.ma.view_commons.opacity.MAOpacitySpec;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mx.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wu.m;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 `2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001`B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R(\u00100\u001a\b\u0012\u0004\u0012\u00020/0.8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00107\u001a\u0002068\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR(\u0010F\u001a\b\u0012\u0004\u0012\u00020E0D8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010M\u001a\u00020L8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0018\u0010T\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u001b\u0010Z\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u001b\u0010_\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010W\u001a\u0004\b]\u0010^¨\u0006a"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/party/HawkeyePartyScreenFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderExtensions;", "Lgu/f;", "<init>", "()V", "", "j0", "initDependencyInjection", "k0", "Lcom/disney/wdpro/hawkeye/ui/hub/party/g$b;", "viewContent", "i0", "(Lcom/disney/wdpro/hawkeye/ui/hub/party/g$b;)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loadingDescription", "Lcom/disney/wdpro/ma/support/ma_loader/MAFullScreenLoaderConfig;", "Z", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Lcom/disney/wdpro/ma/support/ma_loader/MAFullScreenLoaderConfig;", "loaderText", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "a0", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "", "onBackPressed", "()Z", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "f0", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "X", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "setDimensionTransformer$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/i;", "recyclerViewAdapter", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/i;", "e0", "()Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/i;", "setRecyclerViewAdapter$hawkeye_ui_release", "(Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/i;)V", "Lgv/a;", "screenHeader", "Lgv/a;", "g0", "()Lgv/a;", "setScreenHeader$hawkeye_ui_release", "(Lgv/a;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/hawkeye/ui/hub/party/g;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "h0", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "V", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper$hawkeye_ui_release", "(Lcom/disney/wdpro/analytics/o;)V", "Lwu/m;", "binding", "Lwu/m;", "partyScreenViewModel$delegate", "Lkotlin/Lazy;", "c0", "()Lcom/disney/wdpro/hawkeye/ui/hub/party/g;", "partyScreenViewModel", "Lcom/disney/wdpro/hawkeye/ui/hub/party/a;", "mediaTypeSelectionViewModel$delegate", "b0", "()Lcom/disney/wdpro/hawkeye/ui/hub/party/a;", "mediaTypeSelectionViewModel", "Companion", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyePartyScreenFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyePartyScreenFragment.kt\ncom/disney/wdpro/hawkeye/ui/hub/party/HawkeyePartyScreenFragment\n+ 2 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,191:1\n10#2,3:192\n13#2:196\n10#3:195\n*S KotlinDebug\n*F\n+ 1 HawkeyePartyScreenFragment.kt\ncom/disney/wdpro/hawkeye/ui/hub/party/HawkeyePartyScreenFragment\n*L\n69#1:192,3\n69#1:196\n69#1:195\n*E\n"})
public final class HawkeyePartyScreenFragment extends Fragment implements MALoaderExtensions, gu.f, TraceFieldInterface {

    @NotNull
    private static final String GUEST_LIST_PARAMS = "guest_list";

    @NotNull
    private static final String TAG = "party_selection";
    public Trace _nr_trace;

    @Nullable
    private m binding;

    @Inject
    public o crashHelper;

    @Inject
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;

    @Inject
    public i recyclerViewAdapter;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;

    @Inject
    public gv.a screenHeader;

    @Inject
    public MAViewModelFactory<g> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: partyScreenViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy partyScreenViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.party.d
        public final Object invoke() {
            return HawkeyePartyScreenFragment.o0(this.a);
        }
    });

    /* JADX INFO: renamed from: mediaTypeSelectionViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mediaTypeSelectionViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.party.e
        public final Object invoke() {
            return HawkeyePartyScreenFragment.n0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/party/HawkeyePartyScreenFragment$Companion;", "", "<init>", "()V", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "guestList", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "a", "(Ljava/util/List;)Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "", "TAG", "Ljava/lang/String;", "GUEST_LIST_PARAMS", "PartyScreenParams", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0013\u0010\tJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/party/HawkeyePartyScreenFragment$Companion$PartyScreenParams;", "Landroid/os/Parcelable;", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "guestList", "<init>", "(Ljava/util/List;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "a", "()Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PartyScreenParams implements Parcelable {

            @NotNull
            private final List<HawkeyeHubGuest> guestList;

            @NotNull
            public static final Parcelable.Creator<PartyScreenParams> CREATOR = new a();
            public static final int $stable = 8;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class a implements Parcelable.Creator<PartyScreenParams> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final PartyScreenParams createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    int i = parcel.readInt();
                    ArrayList arrayList = new ArrayList(i);
                    for (int i2 = 0; i2 != i; i2++) {
                        arrayList.add(parcel.readParcelable(PartyScreenParams.class.getClassLoader()));
                    }
                    return new PartyScreenParams(arrayList);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final PartyScreenParams[] newArray(int i) {
                    return new PartyScreenParams[i];
                }
            }

            public PartyScreenParams(@NotNull List<HawkeyeHubGuest> list) {
                Intrinsics.checkNotNullParameter(list, "guestList");
                this.guestList = list;
            }

            @NotNull
            public final List<HawkeyeHubGuest> a() {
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
                return (other instanceof PartyScreenParams) && Intrinsics.areEqual(this.guestList, ((PartyScreenParams) other).guestList);
            }

            public int hashCode() {
                return this.guestList.hashCode();
            }

            @NotNull
            public String toString() {
                return "PartyScreenParams(guestList=" + this.guestList + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                List<HawkeyeHubGuest> list = this.guestList;
                dest.writeInt(list.size());
                Iterator<HawkeyeHubGuest> it = list.iterator();
                while (it.hasNext()) {
                    dest.writeParcelable((Parcelable) it.next(), flags);
                }
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry a(@NotNull List<HawkeyeHubGuest> guestList) {
            Intrinsics.checkNotNullParameter(guestList, "guestList");
            HawkeyePartyScreenFragment hawkeyePartyScreenFragment = new HawkeyePartyScreenFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(HawkeyePartyScreenFragment.GUEST_LIST_PARAMS, new PartyScreenParams(guestList));
            hawkeyePartyScreenFragment.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(hawkeyePartyScreenFragment).m().p(HawkeyePartyScreenFragment.TAG).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class a implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        a(Function1 function1) {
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

    private final MAFullScreenLoaderConfig Z(TextWithAccessibility loadingDescription) {
        return new MAFullScreenLoaderConfig(a0(loadingDescription), new MAColorType.MAIntColor(-1), new MAOpacitySpec.MAOpacityAlphaPercentage(0.8f), 0, V(), 8, (DefaultConstructorMarker) null);
    }

    private final MALoaderLayout.Config a0(TextWithAccessibility loaderText) {
        MALoaderLayout.Config.DescriptionConfig descriptionConfig = new MALoaderLayout.Config.DescriptionConfig(new MATextStyleConfig(loaderText, (Integer) null, (MATextStyleConfig.PaddingConfig) null, 6, (DefaultConstructorMarker) null), (MADimensionSpec) null, (MALoaderLayout.DescriptionPosition) null, (MALoaderLayout.ElapsedTimeMessage) null, 12, (DefaultConstructorMarker) null);
        return new MALoaderLayout.Config(X(), new MALoaderLayout.LoaderType.MALoaderAsset(new MAAssetType.MALottieAsset.MALocalLottieAsset(gu.o.lottie_loader, MAAssetType.MAVideoLoopMode.LOOP), f0(), new MASize(new MADimensionSpec.MADimensionInDp(52.0f), new MADimensionSpec.MADimensionInDp(52.0f)), (MALoaderLayout.LoaderGravity) null, (MAPadding) null, (String) null, 56, (DefaultConstructorMarker) null), descriptionConfig);
    }

    private final com.disney.wdpro.hawkeye.ui.hub.party.a b0() {
        return (com.disney.wdpro.hawkeye.ui.hub.party.a) this.mediaTypeSelectionViewModel.getValue();
    }

    private final g c0() {
        return (g) this.partyScreenViewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void i0(g.ViewContent viewContent) throws NoWhenBranchMatchedException {
        g0().w(viewContent.getScreenTitle().getText());
        g.a aVarA = viewContent.getContentState();
        if (aVarA instanceof g.a.WithGuests) {
            e0().submitList(((g.a.WithGuests) aVarA).a());
            dismissMAFullScreenLoader(this);
        } else if (aVarA instanceof g.a.C0087a) {
            dismissMAFullScreenLoader(this);
            Toast.makeText(getContext(), "There was an error", 1).show();
        } else {
            if (!(aVarA instanceof g.a.Loading)) {
                throw new NoWhenBranchMatchedException();
            }
            showMAFullScreenLoader(this, Z(((g.a.Loading) aVarA).getLoadingDescription()));
        }
    }

    private final void initDependencyInjection() {
        if (getContext() != null) {
            com.disney.wdpro.hawkeye.ui.di.c activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.di.HawkeyeMagicBandsAndMoreSubcomponentProvider");
            n.a aVarD = activity.v().d();
            FragmentManager parentFragmentManager = getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
            aVarD.a(new mx.f(parentFragmentManager)).build().a(this);
        }
    }

    private final void j0() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        m mVar = this.binding;
        if (mVar != null && (recyclerView2 = mVar.guestListRecyclerView) != null) {
            recyclerView2.setAdapter(e0());
        }
        m mVar2 = this.binding;
        if (mVar2 == null || (recyclerView = mVar2.guestListRecyclerView) == null) {
            return;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
    }

    private final void k0() {
        c0().D().observe(getViewLifecycleOwner(), new a(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.party.b
            public final Object invoke(Object obj) {
                return HawkeyePartyScreenFragment.l0(this.a, (g.ViewContent) obj);
            }
        }));
        Bundle arguments = getArguments();
        Companion.PartyScreenParams partyScreenParams = arguments != null ? (Companion.PartyScreenParams) arguments.getParcelable(GUEST_LIST_PARAMS) : null;
        c0().F(partyScreenParams != null ? partyScreenParams.a() : null);
        b0().r().observe(getViewLifecycleOwner(), new a(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.party.c
            public final Object invoke(Object obj) {
                return HawkeyePartyScreenFragment.m0(this.a, (MAConsumeOnceEvent) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit l0(HawkeyePartyScreenFragment hawkeyePartyScreenFragment, g.ViewContent bVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(bVar);
        hawkeyePartyScreenFragment.i0(bVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m0(HawkeyePartyScreenFragment hawkeyePartyScreenFragment, MAConsumeOnceEvent mAConsumeOnceEvent) {
        com.disney.wdpro.hawkeye.ui.hub.party.a.MediaTypeSelection mediaTypeSelection = (com.disney.wdpro.hawkeye.ui.hub.party.a.MediaTypeSelection) mAConsumeOnceEvent.getPayloadIfNotHandled();
        if (mediaTypeSelection != null) {
            hawkeyePartyScreenFragment.c0().H(mediaTypeSelection.getGuest(), mediaTypeSelection.getSelectedProductTypeId(), mediaTypeSelection.getIsLinked());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.party.a n0(HawkeyePartyScreenFragment hawkeyePartyScreenFragment) {
        return (com.disney.wdpro.hawkeye.ui.hub.party.a) v1.e(hawkeyePartyScreenFragment.requireActivity()).a(com.disney.wdpro.hawkeye.ui.hub.party.a.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g o0(HawkeyePartyScreenFragment hawkeyePartyScreenFragment) {
        return (g) v1.d(hawkeyePartyScreenFragment, hawkeyePartyScreenFragment.h0()).a(g.class);
    }

    @NotNull
    public final o V() {
        o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> X() {
        MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer = this.dimensionTransformer;
        if (mADimensionSpecTransformer != null) {
            return mADimensionSpecTransformer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dimensionTransformer");
        return null;
    }

    @NotNull
    public final i e0() {
        i iVar = this.recyclerViewAdapter;
        if (iVar != null) {
            return iVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recyclerViewAdapter");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory f0() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
        return null;
    }

    @NotNull
    public final gv.a g0() {
        gv.a aVar = this.screenHeader;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenHeader");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<g> h0() {
        MAViewModelFactory<g> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public boolean onBackPressed() {
        c0().onBackPressed();
        return false;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "HawkeyePartyScreenFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "HawkeyePartyScreenFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        m mVarC = m.c(inflater, container, false);
        this.binding = mVarC;
        ConstraintLayout constraintLayoutB = mVarC != null ? mVarC.b() : null;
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

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        initDependencyInjection();
        j0();
        k0();
    }
}
