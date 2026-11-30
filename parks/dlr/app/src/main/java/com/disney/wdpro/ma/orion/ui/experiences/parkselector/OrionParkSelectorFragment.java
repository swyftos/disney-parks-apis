package com.disney.wdpro.ma.orion.ui.experiences.parkselector;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.x0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.fragment.app.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionParkSelectionPreferenceHelper;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardParkPreference;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.databinding.FragmentOrionParkSelectorBinding;
import com.disney.wdpro.ma.orion.ui.experiences.OrionParkForTipBoard;
import com.disney.wdpro.ma.orion.ui.experiences.parkselector.di.OrionParkSelectorActivitySubcomponentProvider;
import com.disney.wdpro.ma.orion.ui.experiences.parkselector.di.OrionParkSelectorFragmentModule;
import com.disney.wdpro.ma.orion.ui.experiences.views.OrionParkRowView;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 G2\u00020\u00012\u00020\u0002:\u0001GB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0017¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0004R\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00100\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00109\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u000208068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001b\u0010C\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0014\u0010F\u001a\u00020;8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006H"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/parkselector/OrionParkSelectorFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "<init>", "()V", "", "injectDependencies", "", OrionDeepLinkConstants.ID_KEY, "saveParkPreference", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "imageLoader", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "getImageLoader", "()Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "setImageLoader", "(Lcom/disney/wdpro/ma/support/images/MAImageLoader;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionParkSelectionPreferenceHelper;", "parkPreferenceHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionParkSelectionPreferenceHelper;", "getParkPreferenceHelper", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionParkSelectionPreferenceHelper;", "setParkPreferenceHelper", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionParkSelectionPreferenceHelper;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper", "(Lcom/disney/wdpro/analytics/o;)V", "", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "parkRowMap", "Ljava/util/Map;", "Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionParkSelectorBinding;", "_binding", "Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionParkSelectorBinding;", "Lcom/disney/wdpro/ma/orion/ui/experiences/parkselector/OrionParkSelectorViewModel;", "orionParkSelectorViewModel$delegate", "Lkotlin/Lazy;", "getOrionParkSelectorViewModel", "()Lcom/disney/wdpro/ma/orion/ui/experiences/parkselector/OrionParkSelectorViewModel;", "orionParkSelectorViewModel", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionParkSelectorBinding;", "binding", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionParkSelectorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionParkSelectorFragment.kt\ncom/disney/wdpro/ma/orion/ui/experiences/parkselector/OrionParkSelectorFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,167:1\n172#2,9:168\n477#3:177\n1321#3,2:178\n1573#4:180\n1604#4,4:181\n27#5,5:185\n*S KotlinDebug\n*F\n+ 1 OrionParkSelectorFragment.kt\ncom/disney/wdpro/ma/orion/ui/experiences/parkselector/OrionParkSelectorFragment\n*L\n54#1:168,9\n60#1:177\n60#1:178,2\n80#1:180\n80#1:181,4\n118#1:185,5\n*E\n"})
public final class OrionParkSelectorFragment extends Fragment implements MAViewAccessibilityExtensions, TraceFieldInterface {

    @NotNull
    private static final String ARG_MODAL_TITLE = "ARG_MODAL_TITLE";

    @NotNull
    private static final String ARG_PARKS = "ARG_PARKS";

    @Nullable
    private FragmentOrionParkSelectorBinding _binding;
    public Trace _nr_trace;

    @Inject
    public o crashHelper;

    @Inject
    public MAImageLoader imageLoader;

    /* JADX INFO: renamed from: orionParkSelectorViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy orionParkSelectorViewModel;

    @Inject
    public OrionParkSelectionPreferenceHelper parkPreferenceHelper;
    private Map<Integer, OrionParkUiModel> parkRowMap;

    @Inject
    public x time;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final Map<String, Integer> park_row_id_map = MapsKt.mapOf(new Pair[]{TuplesKt.to(OrionParkForTipBoard.MAGIC_KINGDOM.getId(), Integer.valueOf(R.id.orion_tipboard_park_row_id_mk)), TuplesKt.to(OrionParkForTipBoard.EPCOT.getId(), Integer.valueOf(R.id.orion_tipboard_park_row_id_ep)), TuplesKt.to(OrionParkForTipBoard.ANIMAL_KINGDOM.getId(), Integer.valueOf(R.id.orion_tipboard_park_row_id_ak)), TuplesKt.to(OrionParkForTipBoard.DISNEY_HOLLYWOOD_STUDIOS.getId(), Integer.valueOf(R.id.orion_tipboard_park_row_id_hs)), TuplesKt.to(OrionParkForTipBoard.DISNEYLAND_PARK.getId(), Integer.valueOf(R.id.orion_tipboard_park_row_id_dp)), TuplesKt.to(OrionParkForTipBoard.DISNEYLAND_CALIFORNIA.getId(), Integer.valueOf(R.id.orion_tipboard_park_row_id_ca))});

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/parkselector/OrionParkSelectorFragment$Companion;", "", "<init>", "()V", OrionParkSelectorFragment.ARG_MODAL_TITLE, "", OrionParkSelectorFragment.ARG_PARKS, "park_row_id_map", "", "", "newInstance", "Lcom/disney/wdpro/ma/orion/ui/experiences/parkselector/OrionParkSelectorFragment;", "title", "parks", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OrionParkSelectorFragment newInstance(@NotNull String title, @NotNull List<OrionParkUiModel> parks) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(parks, "parks");
            OrionParkSelectorFragment orionParkSelectorFragment = new OrionParkSelectorFragment();
            Bundle bundle = new Bundle();
            bundle.putString(OrionParkSelectorFragment.ARG_MODAL_TITLE, title);
            bundle.putParcelableArrayList(OrionParkSelectorFragment.ARG_PARKS, new ArrayList<>(parks));
            orionParkSelectorFragment.setArguments(bundle);
            return orionParkSelectorFragment;
        }

        private Companion() {
        }
    }

    public OrionParkSelectorFragment() {
        final Function0 function0 = null;
        this.orionParkSelectorViewModel = s0.b(this, Reflection.getOrCreateKotlinClass(OrionParkSelectorViewModel.class), new Function0<w1>() { // from class: com.disney.wdpro.ma.orion.ui.experiences.parkselector.OrionParkSelectorFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m406invoke() {
                w1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<z5.a>() { // from class: com.disney.wdpro.ma.orion.ui.experiences.parkselector.OrionParkSelectorFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            public final z5.a invoke() {
                z5.a aVar;
                Function0 function1 = function0;
                if (function1 != null && (aVar = (z5.a) function1.invoke()) != null) {
                    return aVar;
                }
                z5.a defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0<u1.c>() { // from class: com.disney.wdpro.ma.orion.ui.experiences.parkselector.OrionParkSelectorFragment$special$$inlined$activityViewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final u1.c m408invoke() {
                u1.c defaultViewModelProviderFactory = this.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
    }

    private final FragmentOrionParkSelectorBinding getBinding() {
        FragmentOrionParkSelectorBinding fragmentOrionParkSelectorBinding = this._binding;
        Intrinsics.checkNotNull(fragmentOrionParkSelectorBinding);
        return fragmentOrionParkSelectorBinding;
    }

    private final OrionParkSelectorViewModel getOrionParkSelectorViewModel() {
        return (OrionParkSelectorViewModel) this.orionParkSelectorViewModel.getValue();
    }

    private final void injectDependencies() {
        OrionParkSelectorActivitySubcomponentProvider orionParkSelectorActivitySubcomponentProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionParkSelectorActivitySubcomponentProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.experiences.parkselector.di.OrionParkSelectorActivitySubcomponentProvider");
        orionParkSelectorActivitySubcomponentProviderRequireActivity.getParkSelectorActivitySubcomponent().getParkSelectorFragmentSubcomponentBuilder().parkSelectorModule(new OrionParkSelectorFragmentModule(this)).build().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$1$0$0(OrionParkSelectorFragment orionParkSelectorFragment, OrionParkUiModel orionParkUiModel) {
        orionParkSelectorFragment.saveParkPreference(orionParkUiModel.getParkId());
        Intent intentPutExtra = new Intent().putExtra(OrionParkSelectorModalActivity.SELECTED_PARK_KEY, (Parcelable) orionParkUiModel);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        r activity = orionParkSelectorFragment.getActivity();
        if (activity != null) {
            activity.setResult(55, intentPutExtra);
        }
        orionParkSelectorFragment.getOrionParkSelectorViewModel().setTrackBackButtonAnalytics(false);
        r activity2 = orionParkSelectorFragment.getActivity();
        if (activity2 != null) {
            activity2.onBackPressed();
        }
        return Unit.INSTANCE;
    }

    private final void saveParkPreference(String id) {
        o crashHelper = getCrashHelper();
        try {
            getParkPreferenceHelper().savePreference(new OrionTipBoardParkPreference.Builder((String) null, (String) null, 3, (DefaultConstructorMarker) null).localDateTime(TimeExtensionsKt.toLocalDateTime(getTime())).parkId(id).build());
            new Result.Success(Unit.INSTANCE);
        } catch (Exception e) {
            crashHelper.recordHandledException(e);
            new Result.Failure(e);
        }
    }

    public /* bridge */ void announceForAccessibilityIfScreenReaderOn(@NotNull View view, @NotNull String str) {
        super.announceForAccessibilityIfScreenReaderOn(view, str);
    }

    @NotNull
    public /* bridge */ AccessibilityManager getAccessibilityManager(@NotNull View view) {
        return super.getAccessibilityManager(view);
    }

    @NotNull
    public final o getCrashHelper() {
        o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @NotNull
    public final MAImageLoader getImageLoader() {
        MAImageLoader mAImageLoader = this.imageLoader;
        if (mAImageLoader != null) {
            return mAImageLoader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imageLoader");
        return null;
    }

    @NotNull
    public final OrionParkSelectionPreferenceHelper getParkPreferenceHelper() {
        OrionParkSelectionPreferenceHelper orionParkSelectionPreferenceHelper = this.parkPreferenceHelper;
        if (orionParkSelectionPreferenceHelper != null) {
            return orionParkSelectionPreferenceHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkPreferenceHelper");
        return null;
    }

    @NotNull
    public final x getTime() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [android.view.View, com.disney.wdpro.ma.orion.ui.experiences.views.OrionParkRowView] */
    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        injectDependencies();
        LinearLayout linearLayout = getBinding().parksContainerLinearLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "parksContainerLinearLayout");
        Sequence<??> sequenceFilter = SequencesKt.filter(x0.a(linearLayout), new Function1<Object, Boolean>() { // from class: com.disney.wdpro.ma.orion.ui.experiences.parkselector.OrionParkSelectorFragment$onActivityCreated$$inlined$filterIsInstance$1
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m405invoke(Object obj) {
                return Boolean.valueOf(obj instanceof OrionParkRowView);
            }
        });
        Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        for (?? r0 : sequenceFilter) {
            Map<Integer, OrionParkUiModel> map = this.parkRowMap;
            if (map == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parkRowMap");
                map = null;
            }
            OrionParkUiModel orionParkUiModel = map.get(Integer.valueOf(r0.getId()));
            if (orionParkUiModel == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            r0.setAsset(getImageLoader(), orionParkUiModel.getParkAsset());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r12v6, types: [android.view.View, androidx.constraintlayout.widget.ConstraintLayout, com.disney.wdpro.ma.orion.ui.experiences.views.OrionParkRowView] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r18v0, types: [androidx.fragment.app.Fragment, com.disney.wdpro.ma.orion.ui.experiences.parkselector.OrionParkSelectorFragment] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        List listEmptyList;
        ?? r12;
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionParkSelectorFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            while (true) {
                try {
                    TraceMachine.enterMethod((Trace) null, "OrionParkSelectorFragment#onCreateView", (ArrayList) null);
                    break;
                } catch (NoSuchFieldError unused2) {
                }
            }
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentOrionParkSelectorBinding.inflate(inflater, container, false);
        getBinding().parksContainerLinearLayout.removeAllViews();
        HashMap map = new HashMap();
        Bundle arguments = getArguments();
        if (arguments == null || (listEmptyList = arguments.getParcelableArrayList(ARG_PARKS)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list = listEmptyList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final OrionParkUiModel orionParkUiModel = (OrionParkUiModel) obj;
            View view = new View(getContext());
            view.setLayoutParams(new LinearLayout.LayoutParams(-1, view.getContext().getResources().getDimensionPixelSize(R.dimen.orion_thin_divider_1dp)));
            view.setBackground(androidx.core.content.a.getDrawable(view.getContext(), R.drawable.line_divider));
            view.setImportantForAccessibility(2);
            Context context = getContext();
            if (context != null) {
                ?? orionParkRowView = new OrionParkRowView(context, null, 0, 6, null);
                Integer num = park_row_id_map.get(orionParkUiModel.getParkId());
                orionParkRowView.setId(num != null ? num.intValue() : View.generateViewId());
                orionParkRowView.setText(orionParkUiModel.getParkName());
                orionParkRowView.setContentDescription(orionParkUiModel.getParkName());
                orionParkRowView.setImportantForAccessibility(1);
                setAccessibilityClassName(orionParkRowView, Button.class);
                map.put(Integer.valueOf(orionParkRowView.getId()), orionParkUiModel);
                ViewExtensionsKt.setOnDebouncedClickListener$default((View) orionParkRowView, 0, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.parkselector.a
                    public final Object invoke() {
                        return OrionParkSelectorFragment.onCreateView$lambda$0$1$0$0(this.a, orionParkUiModel);
                    }
                }, 1, (Object) null);
                r12 = orionParkRowView;
            } else {
                r12 = 0;
            }
            getBinding().parksContainerLinearLayout.addView(r12);
            if (i != CollectionsKt.getLastIndex(listEmptyList)) {
                getBinding().parksContainerLinearLayout.addView(view);
            }
            arrayList.add(Unit.INSTANCE);
            i = i2;
        }
        this.parkRowMap = map;
        ConstraintLayout root = getBinding().getRoot();
        TraceMachine.exitMethod();
        return root;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString(ARG_MODAL_TITLE)) == null || string.length() <= 0) {
            return;
        }
        getBinding().parkTitleTextView.setText(string);
        getBinding().parkTitleTextViewContainer.setContentDescription(string);
        ConstraintLayout constraintLayout = getBinding().parkTitleTextViewContainer;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "parkTitleTextViewContainer");
        setMAAccessibilityHeading(constraintLayout, true);
    }

    public /* bridge */ void requestFocusOnLayout(@NotNull View view) {
        super.requestFocusOnLayout(view);
    }

    public /* bridge */ void setAccessibilityClassName(@NotNull View view, @NotNull Class<? extends View> cls) {
        super.setAccessibilityClassName(view, cls);
    }

    public final void setCrashHelper(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<set-?>");
        this.crashHelper = oVar;
    }

    public final void setImageLoader(@NotNull MAImageLoader mAImageLoader) {
        Intrinsics.checkNotNullParameter(mAImageLoader, "<set-?>");
        this.imageLoader = mAImageLoader;
    }

    public /* bridge */ void setMAAccessibilityHeading(@NotNull View view, boolean z) {
        super.setMAAccessibilityHeading(view, z);
    }

    public final void setParkPreferenceHelper(@NotNull OrionParkSelectionPreferenceHelper orionParkSelectionPreferenceHelper) {
        Intrinsics.checkNotNullParameter(orionParkSelectionPreferenceHelper, "<set-?>");
        this.parkPreferenceHelper = orionParkSelectionPreferenceHelper;
    }

    public /* bridge */ void setRoleDescription(@NotNull View view, @NotNull String str) {
        super.setRoleDescription(view, str);
    }

    public final void setTime(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }
}
