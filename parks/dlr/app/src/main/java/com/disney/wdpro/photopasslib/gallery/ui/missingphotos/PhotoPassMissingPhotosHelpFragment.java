package com.disney.wdpro.photopasslib.gallery.ui.missingphotos;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.f3;
import androidx.fragment.app.r;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.photopass.services.dto.CBAnalytics;
import com.disney.wdpro.photopass.services.dto.CBHelpScreenV2;
import com.disney.wdpro.photopasscommons.ext.d;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.gallery.helpscreen.PhotoPassGalleryHelpScreenKt;
import com.disney.wdpro.photopasslib.gallery.ui.PhotoPassMissingPhotosHelpActivityActions;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassThemeKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.disney.wdpro.support.bottombar.b0;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 ;2\u00020\u00012\u00020\u0002:\u0001;B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0005H\u0016¢\u0006\u0004\b#\u0010\u0004R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/missingphotos/PhotoPassMissingPhotosHelpFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/support/bottombar/b0;", "<init>", "()V", "", "observableLiveData", "Lcom/disney/wdpro/photopass/services/dto/CBHelpScreenV2;", "data", "setUpUIData", "(Lcom/disney/wdpro/photopass/services/dto/CBHelpScreenV2;)V", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "analytics", "sendAnalyticsStateContext", "(Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "getInsetTargetViews", "()Ljava/util/List;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "onDestroyView", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "bannerHelper", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "getBannerHelper", "()Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "setBannerHelper", "(Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;)V", "Lcom/disney/wdpro/photopasslib/gallery/ui/missingphotos/PhotoPassMissingPhotosHelpViewModel;", "photoPassMissingPhotosHelpViewModel$delegate", "Lkotlin/Lazy;", "getPhotoPassMissingPhotosHelpViewModel", "()Lcom/disney/wdpro/photopasslib/gallery/ui/missingphotos/PhotoPassMissingPhotosHelpViewModel;", "photoPassMissingPhotosHelpViewModel", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassMissingPhotosHelpFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassMissingPhotosHelpFragment.kt\ncom/disney/wdpro/photopasslib/gallery/ui/missingphotos/PhotoPassMissingPhotosHelpFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt\n+ 4 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt$getViewModel$1\n*L\n1#1,101:1\n1#2:102\n23#3,3:103\n26#3:107\n23#4:106\n*S KotlinDebug\n*F\n+ 1 PhotoPassMissingPhotosHelpFragment.kt\ncom/disney/wdpro/photopasslib/gallery/ui/missingphotos/PhotoPassMissingPhotosHelpFragment\n*L\n42#1:103,3\n42#1:107\n42#1:106\n*E\n"})
public final class PhotoPassMissingPhotosHelpFragment extends f implements b0 {
    private static PhotoPassMissingPhotosHelpActivityActions photoPassMissingPhotosHelpActivityActions;

    @Inject
    public PhotoPassBannerHelper bannerHelper;

    @Nullable
    private ComposeView composeView;

    /* JADX INFO: renamed from: photoPassMissingPhotosHelpViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy photoPassMissingPhotosHelpViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.missingphotos.a
        public final Object invoke() {
            return PhotoPassMissingPhotosHelpFragment.photoPassMissingPhotosHelpViewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/missingphotos/PhotoPassMissingPhotosHelpFragment$Companion;", "", "<init>", "()V", "photoPassMissingPhotosHelpActivityActions", "Lcom/disney/wdpro/photopasslib/gallery/ui/PhotoPassMissingPhotosHelpActivityActions;", "newInstance", "Lcom/disney/wdpro/photopasslib/gallery/ui/missingphotos/PhotoPassMissingPhotosHelpFragment;", "params", "Landroid/os/Bundle;", "activityActions", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPhotoPassMissingPhotosHelpFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassMissingPhotosHelpFragment.kt\ncom/disney/wdpro/photopasslib/gallery/ui/missingphotos/PhotoPassMissingPhotosHelpFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,101:1\n1#2:102\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PhotoPassMissingPhotosHelpFragment newInstance(@NotNull Bundle params, @NotNull PhotoPassMissingPhotosHelpActivityActions activityActions) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(activityActions, "activityActions");
            PhotoPassMissingPhotosHelpFragment.photoPassMissingPhotosHelpActivityActions = activityActions;
            PhotoPassMissingPhotosHelpFragment photoPassMissingPhotosHelpFragment = new PhotoPassMissingPhotosHelpFragment();
            photoPassMissingPhotosHelpFragment.setArguments(params);
            return photoPassMissingPhotosHelpFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.ui.missingphotos.PhotoPassMissingPhotosHelpFragment$observableLiveData$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<CBHelpScreenV2, Unit> {
        AnonymousClass1(Object obj) {
            super(1, obj, PhotoPassMissingPhotosHelpFragment.class, "setUpUIData", "setUpUIData(Lcom/disney/wdpro/photopass/services/dto/CBHelpScreenV2;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CBHelpScreenV2) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CBHelpScreenV2 cBHelpScreenV2) {
            Intrinsics.checkNotNullParameter(cBHelpScreenV2, "p0");
            ((PhotoPassMissingPhotosHelpFragment) ((CallableReference) this).receiver).setUpUIData(cBHelpScreenV2);
        }
    }

    private final PhotoPassMissingPhotosHelpViewModel getPhotoPassMissingPhotosHelpViewModel() {
        return (PhotoPassMissingPhotosHelpViewModel) this.photoPassMissingPhotosHelpViewModel.getValue();
    }

    private final void observableLiveData() {
        d.b(this, getPhotoPassMissingPhotosHelpViewModel().getHelpScreenData(), new AnonymousClass1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$1$0(final PhotoPassMissingPhotosHelpFragment photoPassMissingPhotosHelpFragment, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1427324796, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.missingphotos.PhotoPassMissingPhotosHelpFragment.onCreateView.<anonymous>.<anonymous> (PhotoPassMissingPhotosHelpFragment.kt:54)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, v.e(942123185, true, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.missingphotos.b
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassMissingPhotosHelpFragment.onCreateView$lambda$1$0$0(this.a, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 384, 3);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$1$0$0(PhotoPassMissingPhotosHelpFragment photoPassMissingPhotosHelpFragment, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(942123185, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.missingphotos.PhotoPassMissingPhotosHelpFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (PhotoPassMissingPhotosHelpFragment.kt:55)");
            }
            PhotoPassMissingPhotosHelpViewModel photoPassMissingPhotosHelpViewModel = photoPassMissingPhotosHelpFragment.getPhotoPassMissingPhotosHelpViewModel();
            PhotoPassMissingPhotosHelpActivityActions photoPassMissingPhotosHelpActivityActions2 = photoPassMissingPhotosHelpActivityActions;
            if (photoPassMissingPhotosHelpActivityActions2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPassMissingPhotosHelpActivityActions");
                photoPassMissingPhotosHelpActivityActions2 = null;
            }
            PhotoPassGalleryHelpScreenKt.PhotoPassGalleryHelpScreen(photoPassMissingPhotosHelpViewModel, photoPassMissingPhotosHelpActivityActions2, mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoPassMissingPhotosHelpViewModel photoPassMissingPhotosHelpViewModel_delegate$lambda$0(PhotoPassMissingPhotosHelpFragment photoPassMissingPhotosHelpFragment) {
        r rVarRequireActivity = photoPassMissingPhotosHelpFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (PhotoPassMissingPhotosHelpViewModel) v1.f(rVarRequireActivity, photoPassMissingPhotosHelpFragment.getViewModelFactory()).a(PhotoPassMissingPhotosHelpViewModel.class);
    }

    private final void sendAnalyticsStateContext(CBAnalytics analytics) {
        com.disney.wdpro.analytics.m mVarD = new com.disney.wdpro.analytics.m.a(analytics.getAction()).a(analytics.getData()).d();
        ((f) this).analyticsHelper.l(mVarD);
        ((f) this).analyticsHelper.d(AnalyticsTrackActions.TRACK_STATE_MISSING_PHOTOS_HELP, PhotoPassMissingPhotosHelpFragment.class.getSimpleName(), mVarD.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUpUIData(CBHelpScreenV2 data) {
        CBAnalytics screenAnalytics = data.getScreenAnalytics();
        if (screenAnalytics != null) {
            sendAnalyticsStateContext(screenAnalytics);
        }
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final PhotoPassBannerHelper getBannerHelper() {
        PhotoPassBannerHelper photoPassBannerHelper = this.bannerHelper;
        if (photoPassBannerHelper != null) {
            return photoPassBannerHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerHelper");
        return null;
    }

    @NotNull
    public /* bridge */ List<View> getInsetMarginViews() {
        return super.getInsetMarginViews();
    }

    @NotNull
    public List<View> getInsetTargetViews() {
        return CollectionsKt.listOfNotNull(this.composeView);
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        r activity = getActivity();
        Object applicationContext = activity != null ? activity.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent().inject(this);
        getPhotoPassMissingPhotosHelpViewModel().fetchPhotoPassMissingPhotosDocument();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        this.composeView = composeView;
        composeView.setViewCompositionStrategy(f3.d.b);
        composeView.setContent(v.c(1427324796, true, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.missingphotos.c
            public final Object invoke(Object obj, Object obj2) {
                return PhotoPassMissingPhotosHelpFragment.onCreateView$lambda$1$0(this.a, (m) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.composeView = null;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        observableLiveData();
    }

    public final void setBannerHelper(@NotNull PhotoPassBannerHelper photoPassBannerHelper) {
        Intrinsics.checkNotNullParameter(photoPassBannerHelper, "<set-?>");
        this.bannerHelper = photoPassBannerHelper;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
