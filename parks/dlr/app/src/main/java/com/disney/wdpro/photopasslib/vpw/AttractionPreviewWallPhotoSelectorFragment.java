package com.disney.wdpro.photopasslib.vpw;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.r0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.photopasslib.ui.view.PhotoPassToolTip;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.support.dashboard.PillButton;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 e2\u00020\u00012\u00020\u0002:\u0001eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J-\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u00020\u00052\u0006\u0010&\u001a\u00020#2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b'\u0010(J#\u0010,\u001a\u00020\u00052\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020*0)H\u0016¢\u0006\u0004\b,\u0010-J)\u00101\u001a\u00020\u00052\u0018\u00100\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020/0.H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105R'\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020/0)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0016\u0010;\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010>\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010D\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010G\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010J\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010M\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010P\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR\"\u0010S\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010Z\u001a\u00020Y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u0016\u0010a\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010c\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010d¨\u0006f"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorAdapter$AttractionPreviewWallReviewPhotosActions;", "<init>", "()V", "", "setupRecyclerView", "", "counter", "updateItemCheckedValue", "(I)V", "suppressSelectionButtonBackgroundClickThrough", "observePhotoSelectorLiveData", "observeGuestPhotoSelectionsLiveData", "setupClickListeners", "submitPhotoSelections", "", "flag", "setProgressWheelLoaderVisibility", "(Z)V", "defaultTextAndAccessibilitySelectionsButton", "showConfirmationDialog", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lkotlin/Pair;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallMedia;", "selections", "itemSelectionChanged", "(Lkotlin/Pair;)V", "Lkotlin/Triple;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "data", "imageClicked", "(Lkotlin/Triple;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "clickedAttraction$delegate", "Lkotlin/Lazy;", "getClickedAttraction", "()Lkotlin/Pair;", "clickedAttraction", "attractionPreviewWall", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorAdapter;", "photoSelectorGridAdapter", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorAdapter;", "Landroidx/recyclerview/widget/RecyclerView;", "photoSelectorRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/widget/RelativeLayout;", "submitProgressWheelLoader", "Landroid/widget/RelativeLayout;", "Lcom/disney/wdpro/support/dashboard/PillButton;", "btnPreviewSelectPhotos", "Lcom/disney/wdpro/support/dashboard/PillButton;", "Lcom/disney/wdpro/photopasslib/ui/view/PhotoPassToolTip;", "toolTip", "Lcom/disney/wdpro/photopasslib/ui/view/PhotoPassToolTip;", "Landroid/widget/ImageView;", "dismissHeader", "Landroid/widget/ImageView;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPhotoSelectorActions;", "photoSelectorActions", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPhotoSelectorActions;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "bannerHelper", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "getBannerHelper", "()Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "setBannerHelper", "(Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;)V", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorViewModel;", "photoSelectorViewModel", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorViewModel;", "isPhotoClickCounterActivated", "Z", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAttractionPreviewWallPhotoSelectorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttractionPreviewWallPhotoSelectorFragment.kt\ncom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,348:1\n1#2:349\n295#3,2:350\n1869#3,2:352\n295#3,2:354\n295#3,2:356\n*S KotlinDebug\n*F\n+ 1 AttractionPreviewWallPhotoSelectorFragment.kt\ncom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorFragment\n*L\n158#1:350,2\n290#1:352,2\n242#1:354,2\n271#1:356,2\n*E\n"})
public final class AttractionPreviewWallPhotoSelectorFragment extends com.disney.wdpro.commons.f implements AttractionPreviewWallPhotoSelectorAdapter.AttractionPreviewWallReviewPhotosActions {
    private AttractionPreviewWall attractionPreviewWall;

    @Inject
    public PhotoPassBannerHelper bannerHelper;
    private PillButton btnPreviewSelectPhotos;

    /* JADX INFO: renamed from: clickedAttraction$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy clickedAttraction = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.vpw.y
        public final Object invoke() {
            return AttractionPreviewWallPhotoSelectorFragment.clickedAttraction_delegate$lambda$0(this.a);
        }
    });
    private ImageView dismissHeader;
    private boolean isPhotoClickCounterActivated;
    private AttractionPhotoSelectorActions photoSelectorActions;
    private AttractionPreviewWallPhotoSelectorAdapter photoSelectorGridAdapter;
    private RecyclerView photoSelectorRecyclerView;
    private AttractionPreviewWallPhotoSelectorViewModel photoSelectorViewModel;
    private RelativeLayout submitProgressWheelLoader;
    private PhotoPassToolTip toolTip;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorFragment;", "params", "Landroid/os/Bundle;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAttractionPreviewWallPhotoSelectorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttractionPreviewWallPhotoSelectorFragment.kt\ncom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,348:1\n1#2:349\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final AttractionPreviewWallPhotoSelectorFragment newInstance(@NotNull Bundle params) {
            Intrinsics.checkNotNullParameter(params, "params");
            AttractionPreviewWallPhotoSelectorFragment attractionPreviewWallPhotoSelectorFragment = new AttractionPreviewWallPhotoSelectorFragment();
            attractionPreviewWallPhotoSelectorFragment.setArguments(params);
            return attractionPreviewWallPhotoSelectorFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair clickedAttraction_delegate$lambda$0(AttractionPreviewWallPhotoSelectorFragment attractionPreviewWallPhotoSelectorFragment) {
        Bundle arguments = attractionPreviewWallPhotoSelectorFragment.getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(PhotoPassExtensionsUtils.KEY_ATTRACTION_PREVIEW_WALL_MEDIA_ITEMS) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type kotlin.Pair<kotlin.Int, com.disney.wdpro.photopasslib.vpw.AttractionPreviewWall>");
        return (Pair) serializable;
    }

    private final void defaultTextAndAccessibilitySelectionsButton() {
        TextView textView = this.btnPreviewSelectPhotos;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPreviewSelectPhotos");
            textView = null;
        }
        textView.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(textView.getResources().getString(R.string.apw_select_no_photos)));
        String str = String.format(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(textView.getContext().getString(R.string.generic_button_message_for_accessibility)), Arrays.copyOf(new Object[]{textView.getText()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setContentDescription(str);
    }

    private final Pair<Integer, AttractionPreviewWall> getClickedAttraction() {
        return (Pair) this.clickedAttraction.getValue();
    }

    @JvmStatic
    @NotNull
    public static final AttractionPreviewWallPhotoSelectorFragment newInstance(@NotNull Bundle bundle) {
        return INSTANCE.newInstance(bundle);
    }

    private final void observeGuestPhotoSelectionsLiveData() {
        AttractionPreviewWallPhotoSelectorViewModel attractionPreviewWallPhotoSelectorViewModel = this.photoSelectorViewModel;
        AttractionPreviewWallPhotoSelectorViewModel attractionPreviewWallPhotoSelectorViewModel2 = null;
        if (attractionPreviewWallPhotoSelectorViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoSelectorViewModel");
            attractionPreviewWallPhotoSelectorViewModel = null;
        }
        attractionPreviewWallPhotoSelectorViewModel.getSubmitSelectionsSuccessLiveData().observe(this, new s0() { // from class: com.disney.wdpro.photopasslib.vpw.t
            public final void onChanged(Object obj) {
                AttractionPreviewWallPhotoSelectorFragment.observeGuestPhotoSelectionsLiveData$lambda$0(this.a, (Boolean) obj);
            }
        });
        AttractionPreviewWallPhotoSelectorViewModel attractionPreviewWallPhotoSelectorViewModel3 = this.photoSelectorViewModel;
        if (attractionPreviewWallPhotoSelectorViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoSelectorViewModel");
        } else {
            attractionPreviewWallPhotoSelectorViewModel2 = attractionPreviewWallPhotoSelectorViewModel3;
        }
        attractionPreviewWallPhotoSelectorViewModel2.getSubmitSelectionsErrorLiveData().observe(this, new s0() { // from class: com.disney.wdpro.photopasslib.vpw.u
            public final void onChanged(Object obj) {
                AttractionPreviewWallPhotoSelectorFragment.observeGuestPhotoSelectionsLiveData$lambda$1(this.a, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeGuestPhotoSelectionsLiveData$lambda$0(AttractionPreviewWallPhotoSelectorFragment attractionPreviewWallPhotoSelectorFragment, Boolean bool) {
        attractionPreviewWallPhotoSelectorFragment.setProgressWheelLoaderVisibility(false);
        AttractionPreviewWallPhotoSelectorViewModel attractionPreviewWallPhotoSelectorViewModel = attractionPreviewWallPhotoSelectorFragment.photoSelectorViewModel;
        AttractionPreviewWall attractionPreviewWall = null;
        if (attractionPreviewWallPhotoSelectorViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoSelectorViewModel");
            attractionPreviewWallPhotoSelectorViewModel = null;
        }
        r0<Pair<Integer, AttractionPreviewWall>> resultPhotoSelectorConfirmationActivityLiveData = attractionPreviewWallPhotoSelectorViewModel.getResultPhotoSelectorConfirmationActivityLiveData();
        Object first = attractionPreviewWallPhotoSelectorFragment.getClickedAttraction().getFirst();
        AttractionPreviewWall attractionPreviewWall2 = attractionPreviewWallPhotoSelectorFragment.attractionPreviewWall;
        if (attractionPreviewWall2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWall");
        } else {
            attractionPreviewWall = attractionPreviewWall2;
        }
        resultPhotoSelectorConfirmationActivityLiveData.setValue(new Pair(first, attractionPreviewWall));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeGuestPhotoSelectionsLiveData$lambda$1(final AttractionPreviewWallPhotoSelectorFragment attractionPreviewWallPhotoSelectorFragment, String str) {
        attractionPreviewWallPhotoSelectorFragment.setProgressWheelLoaderVisibility(false);
        String strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(attractionPreviewWallPhotoSelectorFragment.getString(R.string.apw_media_selection_dismissing_error));
        AttractionPreviewWall attractionPreviewWall = attractionPreviewWallPhotoSelectorFragment.attractionPreviewWall;
        Object obj = null;
        if (attractionPreviewWall == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWall");
            attractionPreviewWall = null;
        }
        for (Object obj2 : attractionPreviewWall.getAttractionPreviewWallMedia()) {
            if (((AttractionPreviewWallMedia) obj2).isSelected()) {
                obj = obj2;
                break;
            }
        }
        if (((AttractionPreviewWallMedia) obj) != null) {
            strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(attractionPreviewWallPhotoSelectorFragment.getString(R.string.apw_media_selection_adding_error));
        }
        ((com.disney.wdpro.commons.f) attractionPreviewWallPhotoSelectorFragment).analyticsHelper.l(new com.disney.wdpro.analytics.m.a("User Alert").c("alert.title", "").c("alert.message", strAsPhotoPassGlueText).d());
        androidx.fragment.app.r activity = attractionPreviewWallPhotoSelectorFragment.getActivity();
        if (activity != null) {
            attractionPreviewWallPhotoSelectorFragment.getBannerHelper().showErrorBannerListener(strAsPhotoPassGlueText, new ErrorBannerFragment.d() { // from class: com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallPhotoSelectorFragment$observeGuestPhotoSelectionsLiveData$2$3$1
                public void onErrorBannerDismiss(String tag) {
                }

                public void onErrorBannerRetry(String tag) {
                    this.this$0.submitPhotoSelections();
                }
            }, activity, true);
        }
    }

    private final void observePhotoSelectorLiveData() {
        AttractionPreviewWallPhotoSelectorViewModel attractionPreviewWallPhotoSelectorViewModel = this.photoSelectorViewModel;
        if (attractionPreviewWallPhotoSelectorViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoSelectorViewModel");
            attractionPreviewWallPhotoSelectorViewModel = null;
        }
        attractionPreviewWallPhotoSelectorViewModel.getGuestPhotoSelectionsLiveData().observe(this, new s0() { // from class: com.disney.wdpro.photopasslib.vpw.x
            public final void onChanged(Object obj) {
                AttractionPreviewWallPhotoSelectorFragment.observePhotoSelectorLiveData$lambda$0(this.a, (Triple) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observePhotoSelectorLiveData$lambda$0(AttractionPreviewWallPhotoSelectorFragment attractionPreviewWallPhotoSelectorFragment, Triple triple) {
        if (triple != null) {
            int iIntValue = ((Number) triple.getFirst()).intValue();
            int iIntValue2 = ((Number) triple.getSecond()).intValue();
            AttractionPreviewWallMedia attractionPreviewWallMedia = (AttractionPreviewWallMedia) triple.getThird();
            AttractionPreviewWallPhotoSelectorAdapter attractionPreviewWallPhotoSelectorAdapter = attractionPreviewWallPhotoSelectorFragment.photoSelectorGridAdapter;
            if (attractionPreviewWallPhotoSelectorAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoSelectorGridAdapter");
                attractionPreviewWallPhotoSelectorAdapter = null;
            }
            attractionPreviewWallPhotoSelectorAdapter.updateGridItem(iIntValue, iIntValue2, attractionPreviewWallMedia);
        }
    }

    private final void setProgressWheelLoaderVisibility(boolean flag) {
        RelativeLayout relativeLayout = this.submitProgressWheelLoader;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("submitProgressWheelLoader");
            relativeLayout = null;
        }
        relativeLayout.setVisibility(flag ? 0 : 8);
    }

    private final void setupClickListeners() {
        View view = this.btnPreviewSelectPhotos;
        ImageView imageView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPreviewSelectPhotos");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.vpw.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AttractionPreviewWallPhotoSelectorFragment.setupClickListeners$lambda$0(this.a, view2);
            }
        });
        ImageView imageView2 = this.dismissHeader;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dismissHeader");
        } else {
            imageView = imageView2;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.vpw.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AttractionPreviewWallPhotoSelectorFragment.setupClickListeners$lambda$1(this.a, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupClickListeners$lambda$0(AttractionPreviewWallPhotoSelectorFragment attractionPreviewWallPhotoSelectorFragment, View view) {
        AttractionPreviewWall attractionPreviewWall = attractionPreviewWallPhotoSelectorFragment.attractionPreviewWall;
        Object obj = null;
        if (attractionPreviewWall == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWall");
            attractionPreviewWall = null;
        }
        for (Object obj2 : attractionPreviewWall.getAttractionPreviewWallMedia()) {
            if (((AttractionPreviewWallMedia) obj2).isSelected()) {
                obj = obj2;
                break;
            }
        }
        if (((AttractionPreviewWallMedia) obj) != null) {
            attractionPreviewWallPhotoSelectorFragment.submitPhotoSelections();
        } else {
            attractionPreviewWallPhotoSelectorFragment.showConfirmationDialog();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupClickListeners$lambda$1(AttractionPreviewWallPhotoSelectorFragment attractionPreviewWallPhotoSelectorFragment, View view) {
        ((com.disney.wdpro.commons.f) attractionPreviewWallPhotoSelectorFragment).analyticsHelper.l(new com.disney.wdpro.analytics.m.a(AnalyticsTrackActions.TRACK_PHOTO_PASS_EXIT_ACTION).c("link.category", AnalyticsTrackActions.PHOTO_PASS_INDEX_LINK_CATEGORY).d());
        AttractionPhotoSelectorActions attractionPhotoSelectorActions = attractionPreviewWallPhotoSelectorFragment.photoSelectorActions;
        if (attractionPhotoSelectorActions == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoSelectorActions");
            attractionPhotoSelectorActions = null;
        }
        attractionPhotoSelectorActions.dismissSelectorScreen();
    }

    private final void setupRecyclerView() {
        RecyclerView recyclerView = this.photoSelectorRecyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoSelectorRecyclerView");
            recyclerView = null;
        }
        AttractionPreviewWallPhotoSelectorAdapter attractionPreviewWallPhotoSelectorAdapter = this.photoSelectorGridAdapter;
        if (attractionPreviewWallPhotoSelectorAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoSelectorGridAdapter");
            attractionPreviewWallPhotoSelectorAdapter = null;
        }
        recyclerView.setAdapter(attractionPreviewWallPhotoSelectorAdapter);
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 2));
        AttractionPreviewWall attractionPreviewWall = this.attractionPreviewWall;
        if (attractionPreviewWall == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWall");
            attractionPreviewWall = null;
        }
        recyclerView.setItemViewCacheSize(attractionPreviewWall.getAttractionPreviewWallMedia().size());
        RecyclerView recyclerView3 = this.photoSelectorRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoSelectorRecyclerView");
        } else {
            recyclerView2 = recyclerView3;
        }
        recyclerView2.addOnScrollListener(new RecyclerView.v() { // from class: com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallPhotoSelectorFragment.setupRecyclerView.2
            public void onScrolled(RecyclerView recyclerView4, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView4, "recyclerView");
                super.onScrolled(recyclerView4, dx, dy);
                PhotoPassToolTip photoPassToolTip = AttractionPreviewWallPhotoSelectorFragment.this.toolTip;
                PhotoPassToolTip photoPassToolTip2 = null;
                if (photoPassToolTip == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolTip");
                    photoPassToolTip = null;
                }
                if (photoPassToolTip.getIsTooltipViewVisible()) {
                    PhotoPassToolTip photoPassToolTip3 = AttractionPreviewWallPhotoSelectorFragment.this.toolTip;
                    if (photoPassToolTip3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toolTip");
                    } else {
                        photoPassToolTip2 = photoPassToolTip3;
                    }
                    photoPassToolTip2.scaleOut();
                }
            }
        });
    }

    private final void showConfirmationDialog() {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.l(new com.disney.wdpro.analytics.m.a(AnalyticsTrackActions.TRACK_VPW_NO_SELECTIONS).c("link.category", AnalyticsTrackActions.PHOTO_PASS_INDEX_LINK_CATEGORY).d());
        androidx.fragment.app.r activity = getActivity();
        Intrinsics.checkNotNull(activity);
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(activity);
        aVar.setTitle(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.apw_decline_photos_dialog_title))).h(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.apw_decline_photos_dialog_content))).b(true);
        aVar.o(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.apw_decline_photos_dialog_ok_button)), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallPhotoSelectorFragment.showConfirmationDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                AttractionPreviewWallPhotoSelectorFragment.this.submitPhotoSelections();
                dialog.dismiss();
                ((com.disney.wdpro.commons.f) AttractionPreviewWallPhotoSelectorFragment.this).analyticsHelper.l(new com.disney.wdpro.analytics.m.a(AnalyticsTrackActions.TRACK_VPW_DIALOG_DISCARD_ALL_PHOTOS).c("link.category", AnalyticsTrackActions.PHOTO_PASS_INDEX_LINK_CATEGORY).d());
            }
        });
        aVar.j(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.apw_decline_photos_dialog_cancel_button)), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallPhotoSelectorFragment.showConfirmationDialog.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                dialog.dismiss();
                ((com.disney.wdpro.commons.f) AttractionPreviewWallPhotoSelectorFragment.this).analyticsHelper.l(new com.disney.wdpro.analytics.m.a(AnalyticsTrackActions.TRACK_VPW_DIALOG_CANCEL).c("link.category", AnalyticsTrackActions.PHOTO_PASS_INDEX_LINK_CATEGORY).d());
            }
        });
        aVar.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void submitPhotoSelections() {
        AttractionPreviewWall attractionPreviewWall = this.attractionPreviewWall;
        AttractionPreviewWall attractionPreviewWall2 = null;
        if (attractionPreviewWall == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWall");
            attractionPreviewWall = null;
        }
        Iterator<T> it = attractionPreviewWall.getAttractionPreviewWallMedia().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((AttractionPreviewWallMedia) it.next()).isSelected()) {
                i++;
            }
        }
        ((com.disney.wdpro.commons.f) this).analyticsHelper.l(new com.disney.wdpro.analytics.m.a(AnalyticsTrackActions.TRACK_VPW_ADD_TO_GALLERY).c("link.category", AnalyticsTrackActions.PHOTO_PASS_INDEX_LINK_CATEGORY).c(AnalyticsTrackActions.PHOTO_PASS_SELF_SERVICE_COMPLETED, AnalyticsConstants.CONTEXT_VALUE_ONE).c(AnalyticsTrackActions.PHOTO_PASS_PHOTO_NUMBER, String.valueOf(i)).c(AnalyticsTrackActions.PHOTO_PASS_SELF_SERVICE_TYPE, AnalyticsTrackActions.PHOTO_PASS_VPW).d());
        setProgressWheelLoaderVisibility(true);
        AttractionPreviewWallPhotoSelectorViewModel attractionPreviewWallPhotoSelectorViewModel = this.photoSelectorViewModel;
        if (attractionPreviewWallPhotoSelectorViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoSelectorViewModel");
            attractionPreviewWallPhotoSelectorViewModel = null;
        }
        AttractionPreviewWall attractionPreviewWall3 = this.attractionPreviewWall;
        if (attractionPreviewWall3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWall");
        } else {
            attractionPreviewWall2 = attractionPreviewWall3;
        }
        attractionPreviewWallPhotoSelectorViewModel.submitGuestPhotoSelections(attractionPreviewWall2);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void suppressSelectionButtonBackgroundClickThrough() {
        PhotoPassToolTip photoPassToolTip = this.toolTip;
        if (photoPassToolTip == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolTip");
            photoPassToolTip = null;
        }
        photoPassToolTip.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.photopasslib.vpw.z
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return AttractionPreviewWallPhotoSelectorFragment.suppressSelectionButtonBackgroundClickThrough$lambda$0(this.a, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean suppressSelectionButtonBackgroundClickThrough$lambda$0(AttractionPreviewWallPhotoSelectorFragment attractionPreviewWallPhotoSelectorFragment, View view, MotionEvent motionEvent) {
        PhotoPassToolTip photoPassToolTip = attractionPreviewWallPhotoSelectorFragment.toolTip;
        if (photoPassToolTip == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolTip");
            photoPassToolTip = null;
        }
        photoPassToolTip.fadeOut();
        return view.getVisibility() == 0;
    }

    private final void updateItemCheckedValue(int counter) {
        if (counter == 0) {
            defaultTextAndAccessibilitySelectionsButton();
            return;
        }
        TextView textView = null;
        if (counter == 1) {
            PhotoPassToolTip photoPassToolTip = this.toolTip;
            if (photoPassToolTip == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolTip");
                photoPassToolTip = null;
            }
            if (!photoPassToolTip.getIsTooltipViewVisible() && !this.isPhotoClickCounterActivated) {
                this.isPhotoClickCounterActivated = true;
                PhotoPassToolTip photoPassToolTip2 = this.toolTip;
                if (photoPassToolTip2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolTip");
                    photoPassToolTip2 = null;
                }
                photoPassToolTip2.fadeIn();
            }
        }
        TextView textView2 = this.btnPreviewSelectPhotos;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPreviewSelectPhotos");
        } else {
            textView = textView2;
        }
        textView.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(textView.getResources().getQuantityString(R.plurals.apw_select_photos_plurals, counter), Integer.valueOf(counter)));
        String str = String.format(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(textView.getContext().getString(R.string.generic_button_message_for_accessibility)), Arrays.copyOf(new Object[]{textView.getText()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setContentDescription(str);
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
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallPhotoSelectorAdapter.AttractionPreviewWallReviewPhotosActions
    public void imageClicked(@NotNull Triple<Integer, Integer, AttractionPreviewWall> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        AttractionPhotoSelectorActions attractionPhotoSelectorActions = this.photoSelectorActions;
        if (attractionPhotoSelectorActions == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoSelectorActions");
            attractionPhotoSelectorActions = null;
        }
        attractionPhotoSelectorActions.navigateToPhotoDetail(data);
    }

    @Override // com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallPhotoSelectorAdapter.AttractionPreviewWallReviewPhotosActions
    public void itemSelectionChanged(@NotNull Pair<Integer, AttractionPreviewWallMedia> selections) {
        Intrinsics.checkNotNullParameter(selections, "selections");
        int iIntValue = ((Number) selections.getFirst()).intValue();
        AttractionPreviewWallMedia attractionPreviewWallMedia = (AttractionPreviewWallMedia) selections.getSecond();
        AttractionPreviewWall attractionPreviewWall = this.attractionPreviewWall;
        Object obj = null;
        if (attractionPreviewWall == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWall");
            attractionPreviewWall = null;
        }
        for (Object obj2 : attractionPreviewWall.getAttractionPreviewWallMedia()) {
            if (Intrinsics.areEqual(((AttractionPreviewWallMedia) obj2).getBundleId(), attractionPreviewWallMedia.getBundleId())) {
                obj = obj2;
                break;
            }
        }
        AttractionPreviewWallMedia attractionPreviewWallMedia2 = (AttractionPreviewWallMedia) obj;
        if (attractionPreviewWallMedia2 != null) {
            attractionPreviewWallMedia2.setSelected(attractionPreviewWallMedia.isSelected());
        }
        updateItemCheckedValue(iIntValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.photoSelectorActions = (AttractionPhotoSelectorActions) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.fragment.app.r activity = getActivity();
        Object applicationContext = activity != null ? activity.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent().inject(this);
        androidx.fragment.app.r activity2 = getActivity();
        if (activity2 != null) {
            this.photoSelectorViewModel = (AttractionPreviewWallPhotoSelectorViewModel) v1.f(activity2, getViewModelFactory()).a(AttractionPreviewWallPhotoSelectorViewModel.class);
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.attraction_preview_wall_photo_selector_fragment, container, false);
    }

    public void onResume() {
        super.onResume();
        if (com.disney.wdpro.support.util.b.r(getContext()).t()) {
            com.disney.wdpro.support.util.b.E(getActivity(), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.apw_media_title)));
        }
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        this.attractionPreviewWall = (AttractionPreviewWall) getClickedAttraction().getSecond();
        com.disney.wdpro.analytics.m.a aVar = new com.disney.wdpro.analytics.m.a(AnalyticsTrackActions.PHOTOPASS_GALLERY);
        aVar.c("entity.type", AnalyticsTrackActions.PHOTO_PASS_INDEX_LINK_CATEGORY);
        aVar.c(AnalyticsTrackActions.PHOTO_PASS_SELF_SERVICE_INITIATED, AnalyticsConstants.CONTEXT_VALUE_ONE);
        aVar.c(AnalyticsTrackActions.PHOTO_PASS_SELF_SERVICE_TYPE, AnalyticsTrackActions.PHOTO_PASS_VPW);
        com.disney.wdpro.analytics.m mVarD = aVar.d();
        com.disney.wdpro.analytics.k kVar = ((com.disney.wdpro.commons.f) this).analyticsHelper;
        AttractionPreviewWall attractionPreviewWall = this.attractionPreviewWall;
        AttractionPreviewWall attractionPreviewWall2 = null;
        if (attractionPreviewWall == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWall");
            attractionPreviewWall = null;
        }
        String lowerCase = PhotoPassExtensionsUtils.attractionNameFormatted(attractionPreviewWall).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        kVar.d("content/photopass/index/" + lowerCase, AttractionPreviewWallPhotoSelectorFragment.class.getSimpleName(), mVarD.b());
        PillButton pillButtonFindViewById = view.findViewById(R.id.preview_select_photos_btn);
        Intrinsics.checkNotNullExpressionValue(pillButtonFindViewById, "findViewById(...)");
        PillButton pillButton = pillButtonFindViewById;
        this.btnPreviewSelectPhotos = pillButton;
        if (pillButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPreviewSelectPhotos");
            pillButton = null;
        }
        PhotoPassExtensionsUtils.applyStyle$default(pillButton, 0, 0, 3, null);
        View viewFindViewById = view.findViewById(R.id.tool_tip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.toolTip = (PhotoPassToolTip) viewFindViewById;
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.recycler_attraction_photo_selector);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.photoSelectorRecyclerView = recyclerViewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.submit_photos_loader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.submitProgressWheelLoader = (RelativeLayout) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.icon_header_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.dismissHeader = (ImageView) viewFindViewById3;
        defaultTextAndAccessibilitySelectionsButton();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        AttractionPreviewWallPhotoSelectorAdapter attractionPreviewWallPhotoSelectorAdapter = new AttractionPreviewWallPhotoSelectorAdapter(context, this);
        this.photoSelectorGridAdapter = attractionPreviewWallPhotoSelectorAdapter;
        AttractionPreviewWall attractionPreviewWall3 = this.attractionPreviewWall;
        if (attractionPreviewWall3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWall");
        } else {
            attractionPreviewWall2 = attractionPreviewWall3;
        }
        attractionPreviewWallPhotoSelectorAdapter.setAttractionPreviewWallMediaItems(attractionPreviewWall2);
        setupClickListeners();
        suppressSelectionButtonBackgroundClickThrough();
        setupRecyclerView();
        observeGuestPhotoSelectionsLiveData();
        observePhotoSelectorLiveData();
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
