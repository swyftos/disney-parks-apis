package com.disney.wdpro.ma.das.ui.booking.jam.di;

import android.content.ActivityNotFoundException;
import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.ui.booking.jam.DasJamFragment;
import com.disney.wdpro.ma.das.ui.booking.jam.DasJamSectionMapper;
import com.disney.wdpro.ma.das.ui.booking.jam.model.transformers.DasConflictTypeToDasJamConflictTypeTransformer;
import com.disney.wdpro.ma.das.ui.booking.party_selection.di.MANavigationClass;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenAction;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenType;
import com.disney.wdpro.ma.das.ui.navigation.DasScreenActionModifier;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.banner.di.BannerOwnerLifecycle;
import com.disney.wdpro.ma.support.banner.di.BannerParentActivity;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import com.google.common.base.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0015\u0010\u0016J=\u0010\"\u001a(\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001bj\u0002`\u001e0\u0018j\u0002`\u001f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b \u0010!J\u001b\u0010&\u001a\u0006\u0012\u0002\b\u00030#2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b$\u0010%J\u000f\u0010*\u001a\u00020'H\u0001¢\u0006\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/di/DasJamUIModule;", "", "<init>", "()V", "", "provideCallingClass", "()Ljava/lang/String;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;", "dasDestination", "Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamSectionMapper;", "provideJAMSectionMapper", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;)Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamSectionMapper;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamFragment;", "fragment", "Landroidx/fragment/app/r;", "provideBannerParentActivity$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamFragment;)Landroidx/fragment/app/r;", "provideBannerParentActivity", "Landroidx/lifecycle/u;", "provideBannerLifecycleOwner$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamFragment;)Landroidx/lifecycle/u;", "provideBannerLifecycleOwner", "Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasScreenActionModifier;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenType;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationFlow;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasGraphActionController;", "provideScreenActionController$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamFragment;)Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "provideScreenActionController", "Ljava/lang/Class;", "provideNavigationClass$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamFragment;)Ljava/lang/Class;", "provideNavigationClass", "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/transformers/DasConflictTypeToDasJamConflictTypeTransformer;", "provideDasConflictTypeTransformer$ma_das_ui_release", "()Lcom/disney/wdpro/ma/das/ui/booking/jam/model/transformers/DasConflictTypeToDasJamConflictTypeTransformer;", "provideDasConflictTypeTransformer", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasJamUIModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasJamUIModule.kt\ncom/disney/wdpro/ma/das/ui/booking/jam/di/DasJamUIModule\n+ 2 MAFragmentExtensions.kt\ncom/disney/wdpro/ma/view_commons/extensions/MAFragmentExtensionsKt\n*L\n1#1,60:1\n12#2,3:61\n*S KotlinDebug\n*F\n+ 1 DasJamUIModule.kt\ncom/disney/wdpro/ma/das/ui/booking/jam/di/DasJamUIModule\n*L\n51#1:61,3\n*E\n"})
public final class DasJamUIModule {
    public static final int $stable = 0;

    @BannerOwnerLifecycle
    @NotNull
    public final u provideBannerLifecycleOwner$ma_das_ui_release(@NotNull DasJamFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        u lifecycle = fragment.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    @BannerParentActivity
    @NotNull
    public final r provideBannerParentActivity$ma_das_ui_release(@NotNull DasJamFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        r activity = fragment.getActivity();
        if (activity != null) {
            return activity;
        }
        throw new ActivityNotFoundException();
    }

    @MACallingClass
    @NotNull
    public final String provideCallingClass() {
        String simpleName = DasJamFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final DasConflictTypeToDasJamConflictTypeTransformer provideDasConflictTypeTransformer$ma_das_ui_release() {
        return new DasConflictTypeToDasJamConflictTypeTransformer();
    }

    @NotNull
    public final DasJamSectionMapper provideJAMSectionMapper(@NotNull o crashHelper, @NotNull DasDestination dasDestination) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(dasDestination, "dasDestination");
        return new DasJamSectionMapper(crashHelper, dasDestination);
    }

    @MANavigationClass
    @NotNull
    public final Class<?> provideNavigationClass$ma_das_ui_release(@NotNull DasJamFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return fragment.getClass();
    }

    @NotNull
    public final MAGraphActionController<MAGraphAction, DasScreenActionModifier, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction>> provideScreenActionController$ma_das_ui_release(@NotNull DasJamFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        MAGraphActionController<MAGraphAction, DasScreenActionModifier, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction>> mAGraphActionControllerRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(mAGraphActionControllerRequireActivity, "requireActivity(...)");
        s.F(mAGraphActionControllerRequireActivity instanceof MAGraphActionController, mAGraphActionControllerRequireActivity + " must implement " + MAGraphActionController.class.getName(), new Object[0]);
        if (mAGraphActionControllerRequireActivity != null) {
            return mAGraphActionControllerRequireActivity;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.ma.support.navigation.MAGraphActionController<com.disney.wdpro.ma.support.navigation.MAGraphAction, com.disney.wdpro.ma.das.ui.navigation.DasScreenActionModifier, com.disney.wdpro.ma.support.navigation.MANavigationFlow<com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenType, com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenAction>>");
    }
}
