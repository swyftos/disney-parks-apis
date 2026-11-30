package com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.ui.graphics.k0;
import androidx.lifecycle.m0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStory;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStoryError;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStoryModel;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.util.t;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment;
import com.disney.wdpro.opp.dine.mvvm.core.theme.ThemeKt;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListFragment;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MobileOrderMediaStoryNavigationKt;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.di.MobileOrderMediaStoryFragmentSubComponent;
import com.disney.wdpro.opp.dine.ui.util.FadeTransitionAnimation;
import com.google.common.base.s;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 72\u00020\u0001:\u000287B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR(\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001b\u0010*\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u00069"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/MobileOrderHomeMediaStoryFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBaseFragment;", "<init>", "()V", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/MobileOrderHomeMediaStoryViewModel$MobileOrderHomeMediaStoryEvents;", "event", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "handleMediaGalleryEvents", "(Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/MobileOrderHomeMediaStoryViewModel$MobileOrderHomeMediaStoryEvents;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/di/MobileOrderMediaStoryFragmentSubComponent;", "subComponent", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/di/MobileOrderMediaStoryFragmentSubComponent;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/MobileOrderHomeMediaStoryViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/MobileOrderHomeMediaStoryViewModel;", "viewModel", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryModel;", "mediaStoryModel", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryModel;", "Lro/x;", "finderItem", "Lro/x;", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/MobileOrderHomeMediaStoryFragment$Listener;", "listener", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/MobileOrderHomeMediaStoryFragment$Listener;", "Companion", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderHomeMediaStoryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeMediaStoryFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/MobileOrderHomeMediaStoryFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$1\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,164:1\n65#2,2:165\n50#2:167\n67#2:168\n34#2,3:169\n37#2:173\n34#3:172\n1282#4,6:174\n1282#4,6:180\n1282#4,6:186\n1282#4,6:192\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeMediaStoryFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/MobileOrderHomeMediaStoryFragment\n*L\n73#1:165,2\n73#1:167\n73#1:168\n44#1:169,3\n44#1:173\n44#1:172\n90#1:174,6\n93#1:180,6\n97#1:186,6\n100#1:192,6\n*E\n"})
public final class MobileOrderHomeMediaStoryFragment extends MobileOrderBaseFragment {

    @NotNull
    private static final String MEDIA_STORY_KEY = "mediaStory";

    @Nullable
    private AccessibilityManager accessibilityManager;

    @Nullable
    private x finderItem;

    @Nullable
    private Listener listener;

    @Nullable
    private LocationMediaStoryModel mediaStoryModel;

    @Nullable
    private MobileOrderMediaStoryFragmentSubComponent subComponent;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = t.a(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.a
        public final Object invoke() {
            return MobileOrderHomeMediaStoryFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<MobileOrderHomeMediaStoryViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/MobileOrderHomeMediaStoryFragment$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "MEDIA_STORY_KEY", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "mediaStory", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryModel;", "newInstance", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/MobileOrderHomeMediaStoryFragment;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final MobileOrderHomeMediaStoryFragment newInstance(LocationMediaStoryModel mediaStory) {
            Bundle bundle = new Bundle();
            MobileOrderHomeMediaStoryFragment mobileOrderHomeMediaStoryFragment = new MobileOrderHomeMediaStoryFragment();
            bundle.putParcelable("mediaStory", mediaStory);
            mobileOrderHomeMediaStoryFragment.setArguments(bundle);
            return mobileOrderHomeMediaStoryFragment;
        }

        @JvmStatic
        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(@NotNull LocationMediaStoryModel mediaStory) {
            Intrinsics.checkNotNullParameter(mediaStory, "mediaStory");
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(newInstance(mediaStory)).withAnimations(new FadeTransitionAnimation()).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/MobileOrderHomeMediaStoryFragment$Listener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "goToListFromMediaStory", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getMobileOrderMediaGallerySubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/di/MobileOrderMediaStoryFragmentSubComponent;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        @Nullable
        MobileOrderMediaStoryFragmentSubComponent getMobileOrderMediaGallerySubComponent();

        void goToListFromMediaStory();
    }

    @JvmStatic
    @NotNull
    public static final FragmentNavigationEntry createNavigationEntry(@NotNull LocationMediaStoryModel locationMediaStoryModel) {
        return INSTANCE.createNavigationEntry(locationMediaStoryModel);
    }

    private final MobileOrderHomeMediaStoryViewModel getViewModel() {
        return (MobileOrderHomeMediaStoryViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleMediaGalleryEvents(MobileOrderHomeMediaStoryViewModel.MobileOrderHomeMediaStoryEvents event) {
        if (event instanceof MobileOrderHomeMediaStoryViewModel.MobileOrderHomeMediaStoryEvents.FinderItemFromList) {
            this.finderItem = ((MobileOrderHomeMediaStoryViewModel.MobileOrderHomeMediaStoryEvents.FinderItemFromList) event).getFinderItem();
            getViewModel().trackStateMediaGallery(this.finderItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1(final MobileOrderHomeMediaStoryFragment mobileOrderHomeMediaStoryFragment, m mVar, int i) {
        Unit unit;
        boolean z = false;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1823796674, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.MobileOrderHomeMediaStoryFragment.onViewCreated.<anonymous> (MobileOrderHomeMediaStoryFragment.kt:83)");
            }
            LocationMediaStoryModel locationMediaStoryModel = mobileOrderHomeMediaStoryFragment.mediaStoryModel;
            if (locationMediaStoryModel == null) {
                mVar.s(1390480813);
                mVar.q();
                unit = null;
            } else {
                mVar.s(1390480814);
                AccessibilityManager accessibilityManager = mobileOrderHomeMediaStoryFragment.accessibilityManager;
                if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                    z = true;
                }
                List listD = locationMediaStoryModel.d();
                int iA = locationMediaStoryModel.a();
                LocationMediaStoryError locationMediaStoryErrorB = locationMediaStoryModel.b();
                boolean zP = mVar.P(mobileOrderHomeMediaStoryFragment);
                Object objN = mVar.N();
                if (zP || objN == m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.b
                        public final Object invoke() {
                            return MobileOrderHomeMediaStoryFragment.onViewCreated$lambda$1$0$0$0(this.a);
                        }
                    };
                    mVar.G(objN);
                }
                Function0 function0 = (Function0) objN;
                boolean zP2 = mVar.P(mobileOrderHomeMediaStoryFragment);
                Object objN2 = mVar.N();
                if (zP2 || objN2 == m.a.a()) {
                    objN2 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.c
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderHomeMediaStoryFragment.onViewCreated$lambda$1$0$1$0(this.a, (LocationMediaStory) obj, ((Integer) obj2).intValue());
                        }
                    };
                    mVar.G(objN2);
                }
                Function2 function2 = (Function2) objN2;
                boolean zP3 = mVar.P(mobileOrderHomeMediaStoryFragment);
                Object objN3 = mVar.N();
                if (zP3 || objN3 == m.a.a()) {
                    objN3 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.d
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderHomeMediaStoryFragment.onViewCreated$lambda$1$0$2$0(this.a, (LocationMediaStory) obj, ((Integer) obj2).intValue());
                        }
                    };
                    mVar.G(objN3);
                }
                Function2 function3 = (Function2) objN3;
                boolean zP4 = mVar.P(mobileOrderHomeMediaStoryFragment);
                Object objN4 = mVar.N();
                if (zP4 || objN4 == m.a.a()) {
                    objN4 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.e
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderHomeMediaStoryFragment.onViewCreated$lambda$1$0$3$0(this.a, (LocationMediaStory) obj, ((Integer) obj2).intValue());
                        }
                    };
                    mVar.G(objN4);
                }
                MobileOrderMediaStoryNavigationKt.MobileOrderMediaStoryNavigation(z, listD, iA, locationMediaStoryErrorB, function0, function2, function3, (Function2) objN4, mVar, LocationMediaStoryError.$stable << 9, 0);
                mVar.q();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                mVar.s(321978875);
                String string = mobileOrderHomeMediaStoryFragment.getString(R.string.media_story_default_error_icon);
                String string2 = mobileOrderHomeMediaStoryFragment.getString(R.string.media_story_default_error_icon);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                int iN = y.n(string, string2);
                long jD = k0.d(4294441980L);
                long mediaStoryBackground = ThemeKt.getMediaStoryBackground();
                String string3 = mobileOrderHomeMediaStoryFragment.getString(R.string.media_story_default_error_description);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                rp.d.d((androidx.compose.ui.e) null, new rp.e(iN, jD, 0L, mediaStoryBackground, (String) null, 0L, 0L, string3, k0.d(4294180351L), 0L, (String) null, false, (Function0) null, 7796, (DefaultConstructorMarker) null), mVar, rp.e.$stable << 3, 1);
                mVar.q();
            } else {
                mVar.s(321948898);
                mVar.q();
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1$0$0$0(MobileOrderHomeMediaStoryFragment mobileOrderHomeMediaStoryFragment) {
        Listener listener = mobileOrderHomeMediaStoryFragment.listener;
        if (listener != null) {
            listener.goToListFromMediaStory();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1$0$1$0(MobileOrderHomeMediaStoryFragment mobileOrderHomeMediaStoryFragment, LocationMediaStory locationMediaStory, int i) {
        Intrinsics.checkNotNullParameter(locationMediaStory, "model");
        mobileOrderHomeMediaStoryFragment.getViewModel().trackActionBackToList(mobileOrderHomeMediaStoryFragment.finderItem, locationMediaStory, i);
        Listener listener = mobileOrderHomeMediaStoryFragment.listener;
        if (listener != null) {
            listener.goToListFromMediaStory();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1$0$2$0(MobileOrderHomeMediaStoryFragment mobileOrderHomeMediaStoryFragment, LocationMediaStory locationMediaStory, int i) {
        Intrinsics.checkNotNullParameter(locationMediaStory, "model");
        mobileOrderHomeMediaStoryFragment.getViewModel().trackActionPreviousStory(mobileOrderHomeMediaStoryFragment.finderItem, locationMediaStory, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1$0$3$0(MobileOrderHomeMediaStoryFragment mobileOrderHomeMediaStoryFragment, LocationMediaStory locationMediaStory, int i) {
        Intrinsics.checkNotNullParameter(locationMediaStory, "model");
        mobileOrderHomeMediaStoryFragment.getViewModel().trackActionNextStory(mobileOrderHomeMediaStoryFragment.finderItem, locationMediaStory, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderHomeMediaStoryViewModel viewModel_delegate$lambda$0(MobileOrderHomeMediaStoryFragment mobileOrderHomeMediaStoryFragment) {
        return (MobileOrderHomeMediaStoryViewModel) v1.d(mobileOrderHomeMediaStoryFragment, mobileOrderHomeMediaStoryFragment.getViewModelFactory()).a(MobileOrderHomeMediaStoryViewModel.class);
    }

    @NotNull
    public final k<MobileOrderHomeMediaStoryViewModel> getViewModelFactory() {
        k<MobileOrderHomeMediaStoryViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        s.F(context instanceof MobileOrderHomeListFragment.Listener, "activity must implement " + MobileOrderHomeListFragment.Listener.class.getName(), new Object[0]);
        this.listener = (Listener) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Listener listener = this.listener;
        MobileOrderMediaStoryFragmentSubComponent mobileOrderMediaGallerySubComponent = listener != null ? listener.getMobileOrderMediaGallerySubComponent() : null;
        this.subComponent = mobileOrderMediaGallerySubComponent;
        if (mobileOrderMediaGallerySubComponent != null) {
            mobileOrderMediaGallerySubComponent.inject(this);
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.mobile_order_home_media_story_fragment, container, false);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004d  */
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        LocationMediaStoryModel parcelable;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Context context = getContext();
        if (context != null) {
            Object systemService = context.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            this.accessibilityManager = (AccessibilityManager) systemService;
        }
        m0<MobileOrderHomeMediaStoryViewModel.MobileOrderHomeMediaStoryEvents> mediaStoryEvents = getViewModel().getMediaStoryEvents();
        ViewModelExtKt.a(this, mediaStoryEvents);
        mediaStoryEvents.observe(this, new MobileOrderHomeMediaStoryFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderHomeMediaStoryViewModel.MobileOrderHomeMediaStoryEvents, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.MobileOrderHomeMediaStoryFragment$onViewCreated$$inlined$reObserve$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m183invoke((MobileOrderHomeMediaStoryViewModel.MobileOrderHomeMediaStoryEvents) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m183invoke(MobileOrderHomeMediaStoryViewModel.MobileOrderHomeMediaStoryEvents mobileOrderHomeMediaStoryEvents) {
                this.$receiver$inlined.handleMediaGalleryEvents(mobileOrderHomeMediaStoryEvents);
            }
        }));
        if (Build.VERSION.SDK_INT >= 33) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                parcelable = (LocationMediaStoryModel) arguments.getParcelable("mediaStory", LocationMediaStoryModel.class);
            } else {
                parcelable = null;
            }
        } else {
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                parcelable = arguments2.getParcelable("mediaStory");
            } else {
                parcelable = null;
            }
        }
        this.mediaStoryModel = parcelable;
        MobileOrderHomeMediaStoryViewModel viewModel = getViewModel();
        LocationMediaStoryModel locationMediaStoryModel = this.mediaStoryModel;
        viewModel.getFinderItem(locationMediaStoryModel != null ? locationMediaStoryModel.c() : null);
        view.findViewById(R.id.mobile_order_media_story).setContent(v.c(1823796674, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.f
            public final Object invoke(Object obj, Object obj2) {
                return MobileOrderHomeMediaStoryFragment.onViewCreated$lambda$1(this.a, (m) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    public final void setViewModelFactory(@NotNull k<MobileOrderHomeMediaStoryViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
