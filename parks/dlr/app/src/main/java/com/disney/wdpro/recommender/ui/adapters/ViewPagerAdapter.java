package com.disney.wdpro.recommender.ui.adapters;

import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.l0;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.fragments.CreatePartyFragment;
import com.disney.wdpro.recommender.core.fragments.DateParkSelectorFragment;
import com.disney.wdpro.recommender.core.fragments.GenerateItineraryFragment;
import com.disney.wdpro.recommender.core.fragments.GetExpeditedAccessFragment;
import com.disney.wdpro.recommender.core.fragments.GetGeniePlusFragment;
import com.disney.wdpro.recommender.core.fragments.InterestsFragment;
import com.disney.wdpro.recommender.core.fragments.ItineraryFragment;
import com.disney.wdpro.recommender.core.fragments.JoinVirtualQueueFragment;
import com.disney.wdpro.recommender.core.fragments.MustDoFragment;
import com.disney.wdpro.recommender.core.fragments.OpeningFragment;
import com.disney.wdpro.recommender.core.fragments.ParkTimeFragment;
import com.disney.wdpro.recommender.core.fragments.PlaceholderFragment;
import com.disney.wdpro.recommender.core.fragments.PrePlanningFragment;
import com.disney.wdpro.recommender.core.fragments.PreferencesFragment;
import com.disney.wdpro.recommender.core.fragments.WelcomeFragment;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ[\u0010\u0011\u001a>\u0012\u0004\u0012\u00020\b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f0\fj\u001e\u0012\u0004\u0012\u00020\b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f`\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u001cH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u001cH\u0016¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u000e¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0013¢\u0006\u0004\b(\u0010\u0019J\u0017\u0010)\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u0004\u0018\u00010\u000e2\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b,\u0010-J%\u00102\u001a\u0002012\u0006\u0010.\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u00132\u0006\u00100\u001a\u00020\b¢\u0006\u0004\b2\u00103R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00107\u001a\u0004\b8\u00109R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010:R\u001c\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001c0;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001c\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000e0>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@RR\u0010A\u001a>\u0012\u0004\u0012\u00020\b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f0\fj\u001e\u0012\u0004\u0012\u00020\b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f`\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0017\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001c0;8F¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lcom/disney/wdpro/recommender/ui/adapters/ViewPagerAdapter;", "Landroidx/fragment/app/l0;", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/core/fragments/PrePlanningFragment;", "prePlanningFragment", "Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;", "entryPoint", "<init>", "(Landroidx/fragment/app/FragmentManager;Landroid/content/Context;Lcom/disney/wdpro/recommender/core/fragments/PrePlanningFragment;Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;)V", "Ljava/util/HashMap;", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "Lkotlin/collections/ArrayList;", "Lkotlin/collections/HashMap;", "initializeOnboardingFlow", "(Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;Lcom/disney/wdpro/recommender/core/fragments/PrePlanningFragment;)Ljava/util/HashMap;", "", "position", "Landroidx/fragment/app/Fragment;", "getItem", "(I)Landroidx/fragment/app/Fragment;", "getCount", "()I", "Landroid/view/ViewGroup;", "container", "", "instantiateItem", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "object", "", "destroyItem", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "getItemPosition", "(Ljava/lang/Object;)I", "fragment", "getItemMerlinStep", "(Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;)I", "getGenerateItineraryMerlinStep", "getFragmentWithPosition", "(I)Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "pagerInstance", "getRegisteredFragment", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "currentFragment", "currentPosition", "newEntryPoint", "", "switchOnboardingState", "(Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;ILcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;)Z", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/recommender/core/fragments/PrePlanningFragment;", "getPrePlanningFragment", "()Lcom/disney/wdpro/recommender/core/fragments/PrePlanningFragment;", "Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;", "", "_items", "Ljava/util/List;", "Landroid/util/SparseArray;", "registeredFragments", "Landroid/util/SparseArray;", "onboardingFlow", "Ljava/util/HashMap;", "currentSwapPosition", "I", "getItems", "()Ljava/util/List;", "items", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewPagerAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewPagerAdapter.kt\ncom/disney/wdpro/recommender/ui/adapters/ViewPagerAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,255:1\n1#2:256\n360#3,7:257\n*S KotlinDebug\n*F\n+ 1 ViewPagerAdapter.kt\ncom/disney/wdpro/recommender/ui/adapters/ViewPagerAdapter\n*L\n105#1:257,7\n*E\n"})
public final class ViewPagerAdapter extends l0 {
    public static final int $stable = 8;

    @NotNull
    private List<Object> _items;

    @NotNull
    private final Context context;
    private int currentSwapPosition;

    @NotNull
    private RecommenderEntryPoint entryPoint;

    @NotNull
    private HashMap<RecommenderEntryPoint, ArrayList<RecommenderBaseFragment>> onboardingFlow;

    @NotNull
    private final PrePlanningFragment prePlanningFragment;

    @NotNull
    private SparseArray<RecommenderBaseFragment> registeredFragments;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecommenderEntryPoint.values().length];
            try {
                iArr[RecommenderEntryPoint.Onboarding_PreArrival.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecommenderEntryPoint.Onboarding_DayOf_NotOnboarded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecommenderEntryPoint.Onboarding_DayOf_Onboarded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RecommenderEntryPoint.Onboarding_ParkHopper.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RecommenderEntryPoint.Onboarding_RopeDrop.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RecommenderEntryPoint.Preferences.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[RecommenderEntryPoint.GeniePlusStandalone.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewPagerAdapter(@NotNull FragmentManager fragmentManager, @NotNull Context context, @NotNull PrePlanningFragment prePlanningFragment, @NotNull RecommenderEntryPoint recommenderEntryPoint) {
        super(fragmentManager, 1);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(prePlanningFragment, "prePlanningFragment");
        Intrinsics.checkNotNullParameter(recommenderEntryPoint, "entryPoint");
        this.context = context;
        this.prePlanningFragment = prePlanningFragment;
        this.entryPoint = recommenderEntryPoint;
        this.registeredFragments = new SparseArray<>();
        this.currentSwapPosition = -1;
        synchronized (this) {
            this._items = new ArrayList();
            RecommenderComponentProvider applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
            applicationContext.getRecommenderComponent().inject(this);
            this.onboardingFlow = initializeOnboardingFlow(this.entryPoint, prePlanningFragment);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final HashMap<RecommenderEntryPoint, ArrayList<RecommenderBaseFragment>> initializeOnboardingFlow(RecommenderEntryPoint entryPoint, PrePlanningFragment prePlanningFragment) throws NoWhenBranchMatchedException {
        HashMap<RecommenderEntryPoint, ArrayList<RecommenderBaseFragment>> mapHashMapOf;
        ViewPagerAdapter viewPagerAdapter;
        switch (WhenMappings.$EnumSwitchMapping$0[entryPoint.ordinal()]) {
            case MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX /* 1 */:
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default = WelcomeFragment.Companion.newInstance$default(WelcomeFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default.setPrePlanningFragment(prePlanningFragment);
                Unit unit = Unit.INSTANCE;
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance = DateParkSelectorFragment.Companion.newInstance();
                recommenderBaseFragmentNewInstance.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default2 = CreatePartyFragment.Companion.newInstance$default(CreatePartyFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default2.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default2, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default3 = MustDoFragment.Companion.newInstance$default(MustDoFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default3.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default3, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default4 = InterestsFragment.Companion.newInstance$default(InterestsFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default4.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default4, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default5 = PreferencesFragment.Companion.newInstance$default(PreferencesFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default5.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default5, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default6 = GenerateItineraryFragment.Companion.newInstance$default(GenerateItineraryFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default6.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default6, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default7 = ItineraryFragment.Companion.newInstance$default(ItineraryFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default7.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default7, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to(entryPoint, new ArrayList(CollectionsKt.mutableListOf(new RecommenderBaseFragment[]{recommenderBaseFragmentNewInstance$default, recommenderBaseFragmentNewInstance, recommenderBaseFragmentNewInstance$default2, recommenderBaseFragmentNewInstance$default3, recommenderBaseFragmentNewInstance$default4, recommenderBaseFragmentNewInstance$default5, recommenderBaseFragmentNewInstance$default6, recommenderBaseFragmentNewInstance$default7})))});
                break;
            case ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS /* 2 */:
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default8 = WelcomeFragment.Companion.newInstance$default(WelcomeFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default8.setPrePlanningFragment(prePlanningFragment);
                Unit unit2 = Unit.INSTANCE;
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default8, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance2 = DateParkSelectorFragment.Companion.newInstance();
                recommenderBaseFragmentNewInstance2.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance2, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default9 = CreatePartyFragment.Companion.newInstance$default(CreatePartyFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default9.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default9, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default10 = MustDoFragment.Companion.newInstance$default(MustDoFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default10.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default10, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default11 = InterestsFragment.Companion.newInstance$default(InterestsFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default11.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default11, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default12 = PreferencesFragment.Companion.newInstance$default(PreferencesFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default12.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default12, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default13 = JoinVirtualQueueFragment.Companion.newInstance$default(JoinVirtualQueueFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default13.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default13, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default14 = GetExpeditedAccessFragment.Companion.newInstance$default(GetExpeditedAccessFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default14.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default14, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default15 = GenerateItineraryFragment.Companion.newInstance$default(GenerateItineraryFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default15.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default15, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default16 = ItineraryFragment.Companion.newInstance$default(ItineraryFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default16.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default16, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default17 = PlaceholderFragment.Companion.newInstance$default(PlaceholderFragment.Companion, "", (Bundle) null, 2, (Object) null);
                recommenderBaseFragmentNewInstance$default17.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default17, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to(entryPoint, CollectionsKt.arrayListOf(new RecommenderBaseFragment[]{recommenderBaseFragmentNewInstance$default8, recommenderBaseFragmentNewInstance2, recommenderBaseFragmentNewInstance$default9, recommenderBaseFragmentNewInstance$default10, recommenderBaseFragmentNewInstance$default11, recommenderBaseFragmentNewInstance$default12, recommenderBaseFragmentNewInstance$default13, recommenderBaseFragmentNewInstance$default14, recommenderBaseFragmentNewInstance$default15, recommenderBaseFragmentNewInstance$default16, recommenderBaseFragmentNewInstance$default17}))});
                break;
            case 3:
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default18 = JoinVirtualQueueFragment.Companion.newInstance$default(JoinVirtualQueueFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default18.setPrePlanningFragment(prePlanningFragment);
                Unit unit3 = Unit.INSTANCE;
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default18, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default19 = GetExpeditedAccessFragment.Companion.newInstance$default(GetExpeditedAccessFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default19.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default19, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default20 = GenerateItineraryFragment.Companion.newInstance$default(GenerateItineraryFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default20.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default20, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default21 = ItineraryFragment.Companion.newInstance$default(ItineraryFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default21.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default21, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to(entryPoint, CollectionsKt.arrayListOf(new RecommenderBaseFragment[]{recommenderBaseFragmentNewInstance$default18, recommenderBaseFragmentNewInstance$default19, recommenderBaseFragmentNewInstance$default20, recommenderBaseFragmentNewInstance$default21}))});
                break;
            case 4:
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default22 = ParkTimeFragment.Companion.newInstance$default(ParkTimeFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default22.setPrePlanningFragment(prePlanningFragment);
                Unit unit4 = Unit.INSTANCE;
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default22, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default23 = CreatePartyFragment.Companion.newInstance$default(CreatePartyFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default23.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default23, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default24 = MustDoFragment.Companion.newInstance$default(MustDoFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default24.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default24, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default25 = GenerateItineraryFragment.Companion.newInstance$default(GenerateItineraryFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default25.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default25, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default26 = ItineraryFragment.Companion.newInstance$default(ItineraryFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default26.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default26, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to(entryPoint, CollectionsKt.arrayListOf(new RecommenderBaseFragment[]{recommenderBaseFragmentNewInstance$default22, recommenderBaseFragmentNewInstance$default23, recommenderBaseFragmentNewInstance$default24, recommenderBaseFragmentNewInstance$default25, recommenderBaseFragmentNewInstance$default26}))});
                break;
            case ScanAndGoConstantsKt.TOTAL_COLONS_IN_PAYMENT_METHODS_ANALYTICS /* 5 */:
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default27 = JoinVirtualQueueFragment.Companion.newInstance$default(JoinVirtualQueueFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default27.setPrePlanningFragment(prePlanningFragment);
                Unit unit5 = Unit.INSTANCE;
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default27, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default28 = GetExpeditedAccessFragment.Companion.newInstance$default(GetExpeditedAccessFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default28.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default28, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default29 = GenerateItineraryFragment.Companion.newInstance$default(GenerateItineraryFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default29.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default29, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default30 = ItineraryFragment.Companion.newInstance$default(ItineraryFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default30.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default30, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to(entryPoint, CollectionsKt.arrayListOf(new RecommenderBaseFragment[]{recommenderBaseFragmentNewInstance$default27, recommenderBaseFragmentNewInstance$default28, recommenderBaseFragmentNewInstance$default29, recommenderBaseFragmentNewInstance$default30}))});
                break;
            case 6:
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default31 = OpeningFragment.Companion.newInstance$default(OpeningFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default31.setPrePlanningFragment(prePlanningFragment);
                Unit unit6 = Unit.INSTANCE;
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default31, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default32 = MustDoFragment.Companion.newInstance$default(MustDoFragment.Companion, (Bundle) null, 1, (Object) null);
                recommenderBaseFragmentNewInstance$default32.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default32, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                RecommenderBaseFragment recommenderBaseFragmentNewInstance$default33 = PlaceholderFragment.Companion.newInstance$default(PlaceholderFragment.Companion, "", (Bundle) null, 2, (Object) null);
                recommenderBaseFragmentNewInstance$default33.setPrePlanningFragment(prePlanningFragment);
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance$default33, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to(entryPoint, CollectionsKt.arrayListOf(new RecommenderBaseFragment[]{recommenderBaseFragmentNewInstance$default31, recommenderBaseFragmentNewInstance$default32, recommenderBaseFragmentNewInstance$default33}))});
                break;
            case 7:
                RecommenderBaseFragment recommenderBaseFragmentNewInstance3 = GetGeniePlusFragment.Companion.newInstance(prePlanningFragment.getArguments());
                recommenderBaseFragmentNewInstance3.setPrePlanningFragment(prePlanningFragment);
                Unit unit7 = Unit.INSTANCE;
                Intrinsics.checkNotNull(recommenderBaseFragmentNewInstance3, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
                mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to(entryPoint, CollectionsKt.arrayListOf(new RecommenderBaseFragment[]{recommenderBaseFragmentNewInstance3}))});
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        ArrayList<RecommenderBaseFragment> arrayList = mapHashMapOf.get(entryPoint);
        if (arrayList != null) {
            viewPagerAdapter = this;
            viewPagerAdapter._items = CollectionsKt.toMutableList(arrayList);
        } else {
            viewPagerAdapter = this;
        }
        viewPagerAdapter.notifyDataSetChanged();
        return mapHashMapOf;
    }

    public void destroyItem(@NotNull ViewGroup container, int position, @NotNull Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        this.registeredFragments.remove(position);
        super.destroyItem(container, position, object);
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public int getCount() {
        return this._items.size();
    }

    @Nullable
    public final RecommenderBaseFragment getFragmentWithPosition(int position) {
        if (position < 0) {
            position = 0;
        }
        ArrayList<RecommenderBaseFragment> arrayList = this.onboardingFlow.get(this.entryPoint);
        if (arrayList != null) {
            return arrayList.get(position);
        }
        return null;
    }

    public final int getGenerateItineraryMerlinStep() {
        ArrayList<RecommenderBaseFragment> arrayList = this.onboardingFlow.get(this.entryPoint);
        if (arrayList != null) {
            Iterator<RecommenderBaseFragment> it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (it.next() instanceof GenerateItineraryFragment) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    @NotNull
    public Fragment getItem(int position) {
        ArrayList<RecommenderBaseFragment> arrayList;
        synchronized (this) {
            arrayList = this.onboardingFlow.get(this.entryPoint);
        }
        if (arrayList == null) {
            throw new IllegalStateException("EntryPoint flow is null or empty");
        }
        if (position >= 0 && position < arrayList.size()) {
            RecommenderBaseFragment recommenderBaseFragment = arrayList.get(position);
            Intrinsics.checkNotNullExpressionValue(recommenderBaseFragment, "get(...)");
            RecommenderBaseFragment recommenderBaseFragment2 = recommenderBaseFragment;
            recommenderBaseFragment2.setArguments(this.prePlanningFragment.getArguments());
            return recommenderBaseFragment2;
        }
        throw new IndexOutOfBoundsException("Position " + position + " is out of bounds for the onboarding flow size " + arrayList.size());
    }

    public final int getItemMerlinStep(@NotNull RecommenderBaseFragment fragment) {
        ArrayList<RecommenderBaseFragment> arrayList;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ArrayList<RecommenderBaseFragment> arrayList2 = this.onboardingFlow.get(this.entryPoint);
        if (arrayList2 == null || !arrayList2.contains(fragment) || (arrayList = this.onboardingFlow.get(this.entryPoint)) == null) {
            return -1;
        }
        return arrayList.indexOf(fragment);
    }

    public int getItemPosition(@NotNull Object object) {
        ArrayList<RecommenderBaseFragment> arrayList;
        Intrinsics.checkNotNullParameter(object, "object");
        if (!(object instanceof RecommenderBaseFragment) || (arrayList = this.onboardingFlow.get(this.entryPoint)) == null || !arrayList.contains(object)) {
            return -2;
        }
        ArrayList<RecommenderBaseFragment> arrayList2 = this.onboardingFlow.get(this.entryPoint);
        Integer numValueOf = arrayList2 != null ? Integer.valueOf(arrayList2.indexOf(object)) : null;
        if ((numValueOf == null || numValueOf.intValue() > this.currentSwapPosition) && numValueOf != null) {
            return numValueOf.intValue();
        }
        return -1;
    }

    @NotNull
    public final List<Object> getItems() {
        return this._items;
    }

    @NotNull
    public final PrePlanningFragment getPrePlanningFragment() {
        return this.prePlanningFragment;
    }

    @Nullable
    public final RecommenderBaseFragment getRegisteredFragment(@NotNull ViewGroup pagerInstance, int position) {
        Intrinsics.checkNotNullParameter(pagerInstance, "pagerInstance");
        RecommenderBaseFragment recommenderBaseFragment = this.registeredFragments.get(position);
        if (recommenderBaseFragment != null) {
            return recommenderBaseFragment;
        }
        Object objInstantiateItem = instantiateItem(pagerInstance, position);
        if (objInstantiateItem instanceof RecommenderBaseFragment) {
            return (RecommenderBaseFragment) objInstantiateItem;
        }
        return null;
    }

    @NotNull
    public Object instantiateItem(@NotNull ViewGroup container, int position) {
        Intrinsics.checkNotNullParameter(container, "container");
        Object objInstantiateItem = super.instantiateItem(container, position);
        Intrinsics.checkNotNull(objInstantiateItem, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderBaseFragment");
        RecommenderBaseFragment recommenderBaseFragment = (RecommenderBaseFragment) objInstantiateItem;
        this.registeredFragments.put(position, recommenderBaseFragment);
        return recommenderBaseFragment;
    }

    public final boolean switchOnboardingState(@NotNull RecommenderBaseFragment currentFragment, int currentPosition, @NotNull RecommenderEntryPoint newEntryPoint) {
        Intrinsics.checkNotNullParameter(currentFragment, "currentFragment");
        Intrinsics.checkNotNullParameter(newEntryPoint, "newEntryPoint");
        if (newEntryPoint == this.entryPoint) {
            return false;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[newEntryPoint.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            return false;
        }
        this.currentSwapPosition = currentPosition;
        this.registeredFragments.clear();
        this.onboardingFlow = initializeOnboardingFlow(newEntryPoint, this.prePlanningFragment);
        this.entryPoint = newEntryPoint;
        return true;
    }

    public /* synthetic */ ViewPagerAdapter(FragmentManager fragmentManager, Context context, PrePlanningFragment prePlanningFragment, RecommenderEntryPoint recommenderEntryPoint, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentManager, context, prePlanningFragment, (i & 8) != 0 ? RecommenderEntryPoint.Onboarding_DayOf_NotOnboarded : recommenderEntryPoint);
    }
}
