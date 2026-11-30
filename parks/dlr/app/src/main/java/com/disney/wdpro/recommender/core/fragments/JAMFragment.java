package com.disney.wdpro.recommender.core.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.onboarding.JAMAnalytics;
import com.disney.wdpro.recommender.core.analytics.onboarding.SelectParkAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.interfaces.ConflictActions;
import com.disney.wdpro.recommender.core.manager.RecommenderManager;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.databinding.FragmentJamBinding;
import com.disney.wdpro.recommender.services.model.Conflict;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.ui.conflicts.ConflictMainAdapter;
import com.disney.wdpro.recommender.ui.sticky_headers.StickyHeadersItemDecoration;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.recommender.ui.utils.SnowballAnimationUtils;
import com.disney.wdpro.recommender.ui.utils.SnowballItemAnimator;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u0000 n2\u00020\u00012\u00020\u0002:\u0003opnB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u001d\u0010\u000e\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u00020\u00052\u0006\u0010#\u001a\u00020 2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020\u00052\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010\u0004J\u0019\u0010+\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b+\u0010\u0017J7\u00102\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u00072\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u001d\u00105\u001a\u00020\u00052\f\u00104\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b5\u0010\u000fR\"\u00107\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010L\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010S\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u001c\u0010]\u001a\b\u0012\u0004\u0012\u00020\f0\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u001c\u0010`\u001a\b\u0012\u0004\u0012\u00020_0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010^R\u001c\u00104\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010^R\u0018\u0010b\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010d\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010f\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010eR\u0016\u0010g\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010eR\u001b\u0010m\u001a\u00020h8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l¨\u0006q"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/JAMFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "Lcom/disney/wdpro/recommender/core/interfaces/ConflictActions;", "<init>", "()V", "", "showTitle", "", "partyMakeUp", "()Ljava/lang/String;", "handleContinueButton", "", "Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;", "guests", "validateParty", "(Ljava/util/List;)V", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "provider", "inject", "(Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "enabled", "setContinueButtonEnabled", "(Z)V", "hideFragment", "onActivityCreated", "guest", "conflictType", "conflictTitle", "conflictMessage", "", "numGuestsInBucket", "guestRemoved", "(Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "guestsReadyToGo", "allConflictsResolved", "Lcom/disney/wdpro/recommender/core/manager/RecommenderManager;", "recommenderManager", "Lcom/disney/wdpro/recommender/core/manager/RecommenderManager;", "getRecommenderManager", "()Lcom/disney/wdpro/recommender/core/manager/RecommenderManager;", "setRecommenderManager", "(Lcom/disney/wdpro/recommender/core/manager/RecommenderManager;)V", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/JAMAnalytics;", "jamAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/JAMAnalytics;", "getJamAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/JAMAnalytics;", "setJamAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/JAMAnalytics;)V", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;", "selectParkAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;", "getSelectParkAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;", "setSelectParkAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;)V", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "getLinkedGuestUtils", "()Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "setLinkedGuestUtils", "(Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "", "guestsInParty", "Ljava/util/List;", "Lcom/disney/wdpro/recommender/services/model/Conflict;", "initialConflicts", "Lcom/disney/wdpro/recommender/ui/conflicts/ConflictMainAdapter;", "adapter", "Lcom/disney/wdpro/recommender/ui/conflicts/ConflictMainAdapter;", "awaitingValidatePartyResponse", "Z", "awaitingValidateParkHopPartyResponse", "needsRefresh", "Lcom/disney/wdpro/recommender/databinding/FragmentJamBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/FragmentJamBinding;", "binding", "Companion", "ConflictGuestsInParty", "ConflictList", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJAMFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JAMFragment.kt\ncom/disney/wdpro/recommender/core/fragments/JAMFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,239:1\n295#2,2:240\n1563#2:254\n1634#2,3:255\n295#2,2:258\n28#3,12:242\n*S KotlinDebug\n*F\n+ 1 JAMFragment.kt\ncom/disney/wdpro/recommender/core/fragments/JAMFragment\n*L\n77#1:240,2\n145#1:254\n145#1:255,3\n175#1:258,2\n140#1:242,12\n*E\n"})
public class JAMFragment extends RecommenderBaseFragment implements ConflictActions {

    @Nullable
    private ConflictMainAdapter adapter;
    private boolean awaitingValidateParkHopPartyResponse;
    private boolean awaitingValidatePartyResponse;

    @Inject
    public JAMAnalytics jamAnalytics;

    @Inject
    public LinkedGuestUtils linkedGuestUtils;
    private boolean needsRefresh;

    @Inject
    public RecommenderManager recommenderManager;

    @Inject
    public SelectParkAnalytics selectParkAnalytics;

    @Nullable
    private OldOnboardingViewModel viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(JAMFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentJamBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private List<ILinkedGuest> guestsInParty = new ArrayList();

    @NotNull
    private List<Conflict> initialConflicts = CollectionsKt.emptyList();

    @NotNull
    private List<? extends ILinkedGuest> guestsReadyToGo = CollectionsKt.emptyList();

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, JAMFragment$binding$2.INSTANCE);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/JAMFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/JAMFragment;", "guestsInParty", "", "Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;", "conflicts", "", "Lcom/disney/wdpro/recommender/services/model/Conflict;", "(Ljava/util/List;[Lcom/disney/wdpro/recommender/services/model/Conflict;)Lcom/disney/wdpro/recommender/core/fragments/JAMFragment;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final JAMFragment newInstance(@NotNull List<? extends ILinkedGuest> guestsInParty, @NotNull Conflict[] conflicts) {
            Intrinsics.checkNotNullParameter(guestsInParty, "guestsInParty");
            Intrinsics.checkNotNullParameter(conflicts, "conflicts");
            JAMFragment jAMFragment = new JAMFragment();
            Bundle bundle = new Bundle();
            ArrayList arrayListJ = com.google.common.collect.n1.j(guestsInParty);
            Intrinsics.checkNotNullExpressionValue(arrayListJ, "newArrayList(...)");
            bundle.putSerializable(RecommenderConstants.LINKED_GUESTS_IN_PARTY, new ConflictGuestsInParty(arrayListJ));
            bundle.putSerializable("conflicts", new ConflictList((ArrayList) ArraysKt.toCollection(conflicts, new ArrayList())));
            jAMFragment.setArguments(bundle);
            return jAMFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0004\b\u0006\u0010\u0007R*\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/JAMFragment$ConflictGuestsInParty;", "Ljava/io/Serializable;", "guests", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/util/ArrayList;)V", "getGuests", "()Ljava/util/ArrayList;", "setGuests", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ConflictGuestsInParty implements Serializable {

        @NotNull
        private ArrayList<ILinkedGuest> guests;

        public ConflictGuestsInParty(@NotNull ArrayList<ILinkedGuest> arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "guests");
            this.guests = arrayList;
        }

        @NotNull
        public final ArrayList<ILinkedGuest> getGuests() {
            return this.guests;
        }

        public final void setGuests(@NotNull ArrayList<ILinkedGuest> arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
            this.guests = arrayList;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0004\b\u0006\u0010\u0007R*\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/JAMFragment$ConflictList;", "Ljava/io/Serializable;", "conflicts", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/recommender/services/model/Conflict;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/util/ArrayList;)V", "getConflicts", "()Ljava/util/ArrayList;", "setConflicts", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ConflictList implements Serializable {

        @NotNull
        private ArrayList<Conflict> conflicts;

        public ConflictList(@NotNull ArrayList<Conflict> arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "conflicts");
            this.conflicts = arrayList;
        }

        @NotNull
        public final ArrayList<Conflict> getConflicts() {
            return this.conflicts;
        }

        public final void setConflicts(@NotNull ArrayList<Conflict> arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
            this.conflicts = arrayList;
        }
    }

    private final FragmentJamBinding getBinding() {
        return (FragmentJamBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleContinueButton() {
        JAMAnalytics jamAnalytics = getJamAnalytics();
        int size = this.guestsReadyToGo.size();
        String strPartyMakeUp = partyMakeUp();
        if (strPartyMakeUp == null) {
            strPartyMakeUp = "";
        }
        JAMAnalytics.trackJamContinue$default(jamAnalytics, size, strPartyMakeUp, null, 4, null);
        if (this.guestsReadyToGo.isEmpty()) {
            return;
        }
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        RecommenderBaseFragment currentFragment = prePlanningFragment != null ? prePlanningFragment.getCurrentFragment() : null;
        if (currentFragment instanceof CreatePartyFragment) {
            ((CreatePartyFragment) currentFragment).setAwaitingValidatePartyResponse(true);
            validateParty(this.guestsReadyToGo);
        }
    }

    private final String partyMakeUp() {
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarGuestsInParty$recommender_lib_release;
        List list;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel == null || (r0VarGuestsInParty$recommender_lib_release = oldOnboardingViewModel.guestsInParty$recommender_lib_release()) == null || (list = (List) r0VarGuestsInParty$recommender_lib_release.getValue()) == null) {
            return null;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(getLinkedGuestUtils().toGuest((ILinkedGuest) it.next()));
        }
        return (String) getAnalyticsUtils().formatPartyInfo$recommender_lib_release(arrayList).getSecond();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void showTitle() throws NoWhenBranchMatchedException {
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            String string = prePlanningFragment.getRecommenderThemer().getString(MerlinStringType.NotSoFastScreenTitle);
            prePlanningFragment.getBinding().fragmentNameDisplay.setText(string);
            prePlanningFragment.getBinding().fragmentNameDisplay.setContentDescription(string);
            prePlanningFragment.getBinding().fragmentNameDisplay.setAlpha(1.0f);
        }
    }

    private final void validateParty(final List<? extends ILinkedGuest> guests) {
        setContinueButtonEnabled(false);
        this.awaitingValidatePartyResponse = true;
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.fadeOut(new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.x1
                public final Object invoke() {
                    return JAMFragment.validateParty$lambda$0(this.a, guests);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit validateParty$lambda$0(JAMFragment jAMFragment, List list) {
        Object next;
        String guestId;
        jAMFragment.hideFragment();
        SelectParkAnalytics selectParkAnalytics = jAMFragment.getSelectParkAnalytics();
        String simpleName = jAMFragment.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        selectParkAnalytics.trackLoadingEligibility(simpleName, list.size());
        PrePlanningFragment prePlanningFragment = jAMFragment.getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.showLoader(jAMFragment.getRecommenderThemer().getString(MerlinStringType.CreatePartyTransitionDescription));
        }
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ILinkedGuest) next).isPrimaryGuest(), Boolean.TRUE));
        ILinkedGuest iLinkedGuest = (ILinkedGuest) next;
        if (iLinkedGuest == null || (guestId = iLinkedGuest.getGuestId()) == null) {
            guestId = "";
        }
        OldOnboardingViewModel oldOnboardingViewModel = jAMFragment.viewModel;
        if (oldOnboardingViewModel != null) {
            oldOnboardingViewModel.validateParty$recommender_lib_release(list, guestId);
        }
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ConflictActions
    public void allConflictsResolved(@NotNull List<? extends ILinkedGuest> guestsReadyToGo) {
        Intrinsics.checkNotNullParameter(guestsReadyToGo, "guestsReadyToGo");
        this.guestsReadyToGo = guestsReadyToGo;
        if (!guestsReadyToGo.isEmpty()) {
            setContinueButtonEnabled(true);
            return;
        }
        hideFragment();
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.showCurrentPage();
        }
    }

    @NotNull
    public final JAMAnalytics getJamAnalytics() {
        JAMAnalytics jAMAnalytics = this.jamAnalytics;
        if (jAMAnalytics != null) {
            return jAMAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("jamAnalytics");
        return null;
    }

    @NotNull
    public final LinkedGuestUtils getLinkedGuestUtils() {
        LinkedGuestUtils linkedGuestUtils = this.linkedGuestUtils;
        if (linkedGuestUtils != null) {
            return linkedGuestUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkedGuestUtils");
        return null;
    }

    @NotNull
    public final RecommenderManager getRecommenderManager() {
        RecommenderManager recommenderManager = this.recommenderManager;
        if (recommenderManager != null) {
            return recommenderManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderManager");
        return null;
    }

    @NotNull
    public final SelectParkAnalytics getSelectParkAnalytics() {
        SelectParkAnalytics selectParkAnalytics = this.selectParkAnalytics;
        if (selectParkAnalytics != null) {
            return selectParkAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectParkAnalytics");
        return null;
    }

    @NotNull
    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ConflictActions
    public void guestRemoved(@NotNull ILinkedGuest guest, @NotNull String conflictType, @NotNull String conflictTitle, @NotNull String conflictMessage, int numGuestsInBucket) {
        Intrinsics.checkNotNullParameter(guest, "guest");
        Intrinsics.checkNotNullParameter(conflictType, "conflictType");
        Intrinsics.checkNotNullParameter(conflictTitle, "conflictTitle");
        Intrinsics.checkNotNullParameter(conflictMessage, "conflictMessage");
        JAMAnalytics.trackJamRemoveGuest$default(getJamAnalytics(), conflictType, conflictMessage, numGuestsInBucket, null, 8, null);
        this.guestsInParty.remove(guest);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void hideFragment() {
        if (isHidden()) {
            return;
        }
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
        androidx.fragment.app.n0 n0VarR = parentFragmentManager.r();
        Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction()");
        n0VarR.u(this);
        n0VarR.k();
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    protected void inject(@NotNull RecommenderComponentProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.inject(provider);
        provider.getRecommenderComponent().inject(this);
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(1);
        SnowballItemAnimator defaultItemAnimator = SnowballAnimationUtils.getDefaultItemAnimator(getResources());
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        ConflictMainAdapter conflictMainAdapter = new ConflictMainAdapter(rVarRequireActivity, this);
        this.adapter = conflictMainAdapter;
        StickyHeadersItemDecoration stickyHeadersItemDecoration = new StickyHeadersItemDecoration(conflictMainAdapter);
        getBinding().itemList.setItemAnimator(defaultItemAnimator);
        getBinding().itemList.setLayoutManager(linearLayoutManager);
        getBinding().itemList.setAdapter(this.adapter);
        getBinding().itemList.addItemDecoration(stickyHeadersItemDecoration);
        ConflictMainAdapter conflictMainAdapter2 = this.adapter;
        if (conflictMainAdapter2 != null) {
            conflictMainAdapter2.setGuestsAndQueue(this.guestsInParty, this.initialConflicts);
        }
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onAttach(@NotNull Context context) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        List listE0 = getParentFragmentManager().E0();
        Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
        Iterator it = listE0.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((Fragment) next) instanceof PrePlanningFragment));
        setPrePlanningFragment(next instanceof PrePlanningFragment ? (PrePlanningFragment) next : null);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        this.viewModel = (OldOnboardingViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(OldOnboardingViewModel.class);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_jam, container, false);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable(RecommenderConstants.LINKED_GUESTS_IN_PARTY);
            if (serializable instanceof ConflictGuestsInParty) {
                this.guestsInParty = ((ConflictGuestsInParty) serializable).getGuests();
            }
            Serializable serializable2 = arguments.getSerializable("conflicts");
            Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.JAMFragment.ConflictList");
            this.initialConflicts = ((ConflictList) serializable2).getConflicts();
        }
        return viewInflate;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        String name;
        androidx.lifecycle.r0<Facility> r0VarSelectedPark$recommender_lib_release;
        Facility facility;
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        showTitle();
        getBinding().continueButton.setText(getRecommenderThemer().getString(MerlinStringType.CommonContinue));
        getBinding().continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.w1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.handleContinueButton();
            }
        });
        Iterator<Conflict> it = this.initialConflicts.iterator();
        int length = 0;
        while (it.hasNext()) {
            length += it.next().getGuestIds().length;
        }
        JAMAnalytics jamAnalytics = getJamAnalytics();
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        int size = this.guestsInParty.size();
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        Long l = (oldOnboardingViewModel == null || (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel.selectedDate$recommender_lib_release()) == null) ? null : (Long) r0VarSelectedDate$recommender_lib_release.getValue();
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 == null || (r0VarSelectedPark$recommender_lib_release = oldOnboardingViewModel2.selectedPark$recommender_lib_release()) == null || (facility = (Facility) r0VarSelectedPark$recommender_lib_release.getValue()) == null || (name = facility.getName()) == null) {
            name = "no park";
        }
        JAMAnalytics.trackJamLoaded$default(jamAnalytics, simpleName, size, length, l, name, null, 32, null);
    }

    public final void setContinueButtonEnabled(boolean enabled) {
        getBinding().continueButton.setEnabled(enabled);
    }

    public final void setJamAnalytics(@NotNull JAMAnalytics jAMAnalytics) {
        Intrinsics.checkNotNullParameter(jAMAnalytics, "<set-?>");
        this.jamAnalytics = jAMAnalytics;
    }

    public final void setLinkedGuestUtils(@NotNull LinkedGuestUtils linkedGuestUtils) {
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "<set-?>");
        this.linkedGuestUtils = linkedGuestUtils;
    }

    public final void setRecommenderManager(@NotNull RecommenderManager recommenderManager) {
        Intrinsics.checkNotNullParameter(recommenderManager, "<set-?>");
        this.recommenderManager = recommenderManager;
    }

    public final void setSelectParkAnalytics(@NotNull SelectParkAnalytics selectParkAnalytics) {
        Intrinsics.checkNotNullParameter(selectParkAnalytics, "<set-?>");
        this.selectParkAnalytics = selectParkAnalytics;
    }

    public final void setViewModelFactory(@NotNull androidx.lifecycle.u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
