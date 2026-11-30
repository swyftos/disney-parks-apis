package com.disney.wdpro.photopasslib.vpw;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.support.dashboard.PillButton;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 W2\u00020\u00012\u00020\u0002:\u0001WB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J)\u0010%\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010*\u001a\u00020\u00052\u0006\u0010'\u001a\u00020 2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0005H\u0016¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/R\u0014\u00100\u001a\u00020-8\u0002X\u0082D¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010>\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010:R\u0016\u0010?\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010:R\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010D\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\"\u0010G\u001a\u00020F8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010N\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u0016\u0010U\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006X"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallAdapter$AttractionPreviewWallAdapterListener;", "<init>", "()V", "", "observableLiveData", "playPreviewAttractionPhotosAccessibility", "playRecyclerAccessibility", "", "flag", "setProgressWheelLoaderVisibility", "(Z)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "position", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "attractionPreviewWall", "onItemClickListener", "(ILcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;)V", "showEmptyVPWAttractionScreen", "", "getAnalyticsPageName", "()Ljava/lang/String;", "TRACK_STATE_CASTLE_CONFIRMATION", "Ljava/lang/String;", "Landroidx/recyclerview/widget/RecyclerView;", "attractionPreviewWallRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallAdapter;", "attractionPreviewWallAdapter", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallAdapter;", "Landroid/widget/RelativeLayout;", "attractionPreviewWallContent", "Landroid/widget/RelativeLayout;", "Landroid/widget/TextView;", "textSubtitle", "Landroid/widget/TextView;", "attractionPreviewWallEmptyView", "attractionPreviewWallProgressWheelLoader", "Landroid/widget/ImageButton;", "icBackArrow", "Landroid/widget/ImageButton;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallActions;", "attractionPreviewWallActions", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallActions;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "bannerHelper", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "getBannerHelper", "()Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "setBannerHelper", "(Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;)V", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallViewModel;", "attractionPreviewWallViewModel", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallViewModel;", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAttractionPreviewWallFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttractionPreviewWallFragment.kt\ncom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,262:1\n295#2,2:263\n1#3:265\n*S KotlinDebug\n*F\n+ 1 AttractionPreviewWallFragment.kt\ncom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallFragment\n*L\n144#1:263,2\n*E\n"})
public final class AttractionPreviewWallFragment extends com.disney.wdpro.commons.f implements AttractionPreviewWallAdapter.AttractionPreviewWallAdapterListener {

    @NotNull
    private final String TRACK_STATE_CASTLE_CONFIRMATION = "content/photopass/index/complete";
    private AttractionPreviewWallActions attractionPreviewWallActions;
    private AttractionPreviewWallAdapter attractionPreviewWallAdapter;
    private RelativeLayout attractionPreviewWallContent;
    private RelativeLayout attractionPreviewWallEmptyView;
    private RelativeLayout attractionPreviewWallProgressWheelLoader;
    private RecyclerView attractionPreviewWallRecyclerView;
    private AttractionPreviewWallViewModel attractionPreviewWallViewModel;

    @Inject
    public PhotoPassBannerHelper bannerHelper;
    private ImageButton icBackArrow;
    private TextView textSubtitle;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallFragment;", "params", "Landroid/os/Bundle;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAttractionPreviewWallFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttractionPreviewWallFragment.kt\ncom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,262:1\n1#2:263\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AttractionPreviewWallFragment newInstance(@NotNull Bundle params) {
            Intrinsics.checkNotNullParameter(params, "params");
            AttractionPreviewWallFragment attractionPreviewWallFragment = new AttractionPreviewWallFragment();
            attractionPreviewWallFragment.setArguments(params);
            return attractionPreviewWallFragment;
        }

        private Companion() {
        }
    }

    private final void observableLiveData() {
        AttractionPreviewWallViewModel attractionPreviewWallViewModel = this.attractionPreviewWallViewModel;
        AttractionPreviewWallViewModel attractionPreviewWallViewModel2 = null;
        if (attractionPreviewWallViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWallViewModel");
            attractionPreviewWallViewModel = null;
        }
        attractionPreviewWallViewModel.getAttractionPreviewWallSuccessLiveData().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.photopasslib.vpw.h
            public final void onChanged(Object obj) {
                AttractionPreviewWallFragment.observableLiveData$lambda$0(this.a, (List) obj);
            }
        });
        AttractionPreviewWallViewModel attractionPreviewWallViewModel3 = this.attractionPreviewWallViewModel;
        if (attractionPreviewWallViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWallViewModel");
        } else {
            attractionPreviewWallViewModel2 = attractionPreviewWallViewModel3;
        }
        attractionPreviewWallViewModel2.getAttractionPreviewWallErrorLiveData().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.photopasslib.vpw.i
            public final void onChanged(Object obj) {
                AttractionPreviewWallFragment.observableLiveData$lambda$1(this.a, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observableLiveData$lambda$0(AttractionPreviewWallFragment attractionPreviewWallFragment, List list) {
        attractionPreviewWallFragment.setProgressWheelLoaderVisibility(false);
        if (list.isEmpty()) {
            attractionPreviewWallFragment.showEmptyVPWAttractionScreen();
            return;
        }
        AttractionPreviewWallAdapter attractionPreviewWallAdapter = attractionPreviewWallFragment.attractionPreviewWallAdapter;
        if (attractionPreviewWallAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWallAdapter");
            attractionPreviewWallAdapter = null;
        }
        Intrinsics.checkNotNull(list);
        attractionPreviewWallAdapter.setAttractionPreviewWallItems(list);
        if (com.disney.wdpro.support.util.b.r(attractionPreviewWallFragment.getContext()).t()) {
            attractionPreviewWallFragment.playPreviewAttractionPhotosAccessibility();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observableLiveData$lambda$1(AttractionPreviewWallFragment attractionPreviewWallFragment, String str) {
        attractionPreviewWallFragment.setProgressWheelLoaderVisibility(false);
        ((com.disney.wdpro.commons.f) attractionPreviewWallFragment).analyticsHelper.l(new com.disney.wdpro.analytics.m.a("User Alert").c("alert.title", "").c("alert.message", PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(attractionPreviewWallFragment.getString(R.string.pp_media_list_load_error))).d());
        androidx.fragment.app.r activity = attractionPreviewWallFragment.getActivity();
        if (activity != null) {
            PhotoPassBannerHelper.showErrorBanner$default(attractionPreviewWallFragment.getBannerHelper(), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(attractionPreviewWallFragment.getString(R.string.pp_media_list_load_error)), activity, null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(AttractionPreviewWallFragment attractionPreviewWallFragment, View view) {
        AttractionPreviewWallActions attractionPreviewWallActions = attractionPreviewWallFragment.attractionPreviewWallActions;
        if (attractionPreviewWallActions == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWallActions");
            attractionPreviewWallActions = null;
        }
        attractionPreviewWallActions.navigateBack();
    }

    private final void playPreviewAttractionPhotosAccessibility() {
        TextView textView = this.textSubtitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textSubtitle");
            textView = null;
        }
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.photopasslib.vpw.g
            @Override // java.lang.Runnable
            public final void run() {
                AttractionPreviewWallFragment.playPreviewAttractionPhotosAccessibility$lambda$0(this.a);
            }
        }, PhotoPassExtensionsUtils.intResToLong(context, R.integer.vpwAccessibilitySubtitleDelay));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playPreviewAttractionPhotosAccessibility$lambda$0(AttractionPreviewWallFragment attractionPreviewWallFragment) {
        TextView textView = attractionPreviewWallFragment.textSubtitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textSubtitle");
            textView = null;
        }
        textView.setImportantForAccessibility(1);
        textView.setFocusableInTouchMode(true);
        textView.setFocusable(true);
        textView.requestFocus();
    }

    private final void playRecyclerAccessibility() {
        View view = this.attractionPreviewWallRecyclerView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWallRecyclerView");
            view = null;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.photopasslib.vpw.j
            @Override // java.lang.Runnable
            public final void run() {
                AttractionPreviewWallFragment.playRecyclerAccessibility$lambda$0(this.a);
            }
        }, PhotoPassExtensionsUtils.intResToLong(context, R.integer.vpwAccessibilityShowFirstItemDelay));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playRecyclerAccessibility$lambda$0(AttractionPreviewWallFragment attractionPreviewWallFragment) {
        View view = attractionPreviewWallFragment.attractionPreviewWallRecyclerView;
        ViewGroup viewGroup = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWallRecyclerView");
            view = null;
        }
        view.setImportantForAccessibility(2);
        ViewGroup viewGroup2 = attractionPreviewWallFragment.attractionPreviewWallRecyclerView;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWallRecyclerView");
        } else {
            viewGroup = viewGroup2;
        }
        View childAt = viewGroup.getChildAt(0);
        if (childAt != null) {
            childAt.setImportantForAccessibility(1);
            childAt.setFocusable(true);
            childAt.setFocusableInTouchMode(true);
            childAt.requestFocus();
        }
    }

    private final void setProgressWheelLoaderVisibility(boolean flag) {
        RelativeLayout relativeLayout = this.attractionPreviewWallProgressWheelLoader;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWallProgressWheelLoader");
            relativeLayout = null;
        }
        relativeLayout.setVisibility(flag ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEmptyVPWAttractionScreen$lambda$0(AttractionPreviewWallFragment attractionPreviewWallFragment, View view) {
        if (attractionPreviewWallFragment.getActivity() != null) {
            ((com.disney.wdpro.commons.f) attractionPreviewWallFragment).analyticsHelper.l(new com.disney.wdpro.analytics.m.a(AnalyticsTrackActions.PHOTOPASS_GALLERY).c("link.category", AnalyticsTrackActions.PHOTO_PASS_INDEX_LINK_CATEGORY).d());
            AttractionPreviewWallActions attractionPreviewWallActions = attractionPreviewWallFragment.attractionPreviewWallActions;
            if (attractionPreviewWallActions == null) {
                Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWallActions");
                attractionPreviewWallActions = null;
            }
            attractionPreviewWallActions.navigateToGallery();
        }
    }

    @NotNull
    public String getAnalyticsPageName() {
        return AnalyticsTrackActions.TRACK_STATE_PREVIEW_WALL;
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

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        Bundle extras;
        androidx.fragment.app.r activity;
        if (-1 != resultCode || requestCode != 1231 || data == null || (extras = data.getExtras()) == null) {
            return;
        }
        Pair serializable = extras.getSerializable(PhotoPassExtensionsUtils.KEY_REVIEWED_ATTRACTION_PREVIEW_WALL);
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type kotlin.Pair<kotlin.Int, com.disney.wdpro.photopasslib.vpw.AttractionPreviewWall>");
        Pair pair = serializable;
        int iIntValue = ((Number) pair.getFirst()).intValue();
        AttractionPreviewWall attractionPreviewWall = (AttractionPreviewWall) pair.getSecond();
        attractionPreviewWall.setStatus(AttractionPreviewWallStatus.ATTRACTION_PHOTO_SELECTIONS_SENT);
        AttractionPreviewWallAdapter attractionPreviewWallAdapter = this.attractionPreviewWallAdapter;
        Object obj = null;
        if (attractionPreviewWallAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWallAdapter");
            attractionPreviewWallAdapter = null;
        }
        attractionPreviewWallAdapter.updateSelectedAttraction(iIntValue, attractionPreviewWall);
        for (Object obj2 : attractionPreviewWall.getAttractionPreviewWallMedia()) {
            if (((AttractionPreviewWallMedia) obj2).isSelected()) {
                obj = obj2;
                break;
            }
        }
        if (((AttractionPreviewWallMedia) obj) != null && (activity = getActivity()) != null) {
            activity.setResult(-1);
        }
        if (com.disney.wdpro.support.util.b.r(getContext()).t()) {
            playRecyclerAccessibility();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.attractionPreviewWallActions = (AttractionPreviewWallActions) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.fragment.app.r activity = getActivity();
        Object applicationContext = activity != null ? activity.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent().inject(this);
        this.attractionPreviewWallViewModel = (AttractionPreviewWallViewModel) v1.d(this, getViewModelFactory()).a(AttractionPreviewWallViewModel.class);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.attraction_preview_wall_fragment, container, false);
    }

    @Override // com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallAdapter.AttractionPreviewWallAdapterListener
    public void onItemClickListener(int position, @NotNull AttractionPreviewWall attractionPreviewWall) {
        Intrinsics.checkNotNullParameter(attractionPreviewWall, "attractionPreviewWall");
        ((com.disney.wdpro.commons.f) this).analyticsHelper.l(new com.disney.wdpro.analytics.m.a("VPW" + PhotoPassExtensionsUtils.attractionNameFormatted(attractionPreviewWall)).c("link.category", AnalyticsTrackActions.PHOTO_PASS_INDEX_LINK_CATEGORY).d());
        AttractionPreviewWallActions attractionPreviewWallActions = this.attractionPreviewWallActions;
        if (attractionPreviewWallActions == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWallActions");
            attractionPreviewWallActions = null;
        }
        attractionPreviewWallActions.navigateToAttractionPreviewWallPhotos(this, new Pair<>(Integer.valueOf(position), attractionPreviewWall));
    }

    public void onResume() {
        super.onResume();
        if (com.disney.wdpro.support.util.b.r(getContext()).t()) {
            com.disney.wdpro.support.util.b.E(getActivity(), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.apw_title)));
        }
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(R.id.attraction_preview_wall_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.attractionPreviewWallContent = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.text_attraction_preview_wall_subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.textSubtitle = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.attraction_empty_view_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.attractionPreviewWallEmptyView = (RelativeLayout) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.apw_loader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.attractionPreviewWallProgressWheelLoader = (RelativeLayout) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.ib_back_arrow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.icBackArrow = (ImageButton) viewFindViewById5;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.attractionPreviewWallAdapter = new AttractionPreviewWallAdapter(context, this);
        View viewFindViewById6 = view.findViewById(R.id.attraction_preview_wall_recycler);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        View view2 = (RecyclerView) viewFindViewById6;
        this.attractionPreviewWallRecyclerView = view2;
        ImageButton imageButton = null;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWallRecyclerView");
            view2 = null;
        }
        view2.setLayoutManager(new LinearLayoutManager(view2.getContext(), 1, false));
        AttractionPreviewWallAdapter attractionPreviewWallAdapter = this.attractionPreviewWallAdapter;
        if (attractionPreviewWallAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWallAdapter");
            attractionPreviewWallAdapter = null;
        }
        view2.setAdapter(attractionPreviewWallAdapter);
        observableLiveData();
        setProgressWheelLoaderVisibility(true);
        AttractionPreviewWallViewModel attractionPreviewWallViewModel = this.attractionPreviewWallViewModel;
        if (attractionPreviewWallViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWallViewModel");
            attractionPreviewWallViewModel = null;
        }
        AttractionPreviewWallViewModel.getVirtualPreviewWallItems$default(attractionPreviewWallViewModel, null, 1, null);
        ImageButton imageButton2 = this.icBackArrow;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("icBackArrow");
        } else {
            imageButton = imageButton2;
        }
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.vpw.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                AttractionPreviewWallFragment.onViewCreated$lambda$1(this.a, view3);
            }
        });
    }

    public final void setBannerHelper(@NotNull PhotoPassBannerHelper photoPassBannerHelper) {
        Intrinsics.checkNotNullParameter(photoPassBannerHelper, "<set-?>");
        this.bannerHelper = photoPassBannerHelper;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    @Override // com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallAdapter.AttractionPreviewWallAdapterListener
    public void showEmptyVPWAttractionScreen() {
        if (isAdded()) {
            RelativeLayout relativeLayout = this.attractionPreviewWallEmptyView;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWallEmptyView");
                relativeLayout = null;
            }
            relativeLayout.setVisibility(0);
            RelativeLayout relativeLayout2 = this.attractionPreviewWallContent;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWallContent");
                relativeLayout2 = null;
            }
            relativeLayout2.setVisibility(8);
            ((com.disney.wdpro.commons.f) this).analyticsHelper.d(this.TRACK_STATE_CASTLE_CONFIRMATION, AttractionPreviewWallFragment.class.getSimpleName(), new com.disney.wdpro.analytics.m.a(AnalyticsTrackActions.PHOTOPASS_GALLERY).c("link.category", AnalyticsTrackActions.PHOTO_PASS_INDEX_LINK_CATEGORY).d().b());
            RelativeLayout relativeLayout3 = this.attractionPreviewWallEmptyView;
            if (relativeLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWallEmptyView");
                relativeLayout3 = null;
            }
            View viewFindViewById = relativeLayout3.findViewById(R.id.text_empty_attraction_body);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById;
            RelativeLayout relativeLayout4 = this.attractionPreviewWallEmptyView;
            if (relativeLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWallEmptyView");
                relativeLayout4 = null;
            }
            PillButton pillButtonFindViewById = relativeLayout4.findViewById(R.id.btn_go_to_gallery);
            Intrinsics.checkNotNullExpressionValue(pillButtonFindViewById, "findViewById(...)");
            PillButton pillButton = pillButtonFindViewById;
            PhotoPassExtensionsUtils.applyStyle$default(pillButton, 0, 0, 3, null);
            pillButton.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.apw_empty_view_gallery_button_text)));
            textView.setContentDescription(textView.getText());
            com.disney.wdpro.support.util.b bVarR = com.disney.wdpro.support.util.b.r(getContext());
            if (bVarR.t()) {
                bVarR.y(textView);
                bVarR.k(textView, textView.getContentDescription().toString());
            }
            pillButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.vpw.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AttractionPreviewWallFragment.showEmptyVPWAttractionScreen$lambda$0(this.a, view);
                }
            });
        }
    }
}
