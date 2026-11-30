package com.disney.wdpro.photopasslib.vpw;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.e0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import java.io.Serializable;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0001)B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0012\u001a\u00020\u00072\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0019\u0010\tR'\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPhotoSelectorActions;", "<init>", "()V", "Landroidx/lifecycle/e0;", "lifecycleOwner", "", "observeConfirmationLiveData", "(Landroidx/lifecycle/e0;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lkotlin/Triple;", "", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "data", "navigateToPhotoDetail", "(Lkotlin/Triple;)V", "dismissSelectorScreen", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorViewModel;", "testViewModel", "setTestViewModel", "(Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorViewModel;)V", "observeConfirmationLiveDataTest", "Lkotlin/Pair;", "clickedAttractionPreviewWall$delegate", "Lkotlin/Lazy;", "getClickedAttractionPreviewWall", "()Lkotlin/Pair;", "clickedAttractionPreviewWall", "photoSelectorViewModel", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorViewModel;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AttractionPreviewWallPhotoSelectorActivity extends com.disney.wdpro.support.activities.f implements AttractionPhotoSelectorActions {
    public static final int REVIEW_PHOTOS_ACTIVITY_REQUEST_CODE = 1231;

    /* JADX INFO: renamed from: clickedAttractionPreviewWall$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy clickedAttractionPreviewWall = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.vpw.q
        public final Object invoke() {
            return AttractionPreviewWallPhotoSelectorActivity.clickedAttractionPreviewWall_delegate$lambda$0(this.a);
        }
    });
    private AttractionPreviewWallPhotoSelectorViewModel photoSelectorViewModel;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorActivity$Companion;", "", "<init>", "()V", "REVIEW_PHOTOS_ACTIVITY_REQUEST_CODE", "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "attractionPreviewWall", "Lkotlin/Pair;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull Pair<Integer, AttractionPreviewWall> attractionPreviewWall) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(attractionPreviewWall, "attractionPreviewWall");
            Intent intent = new Intent(context, (Class<?>) AttractionPreviewWallPhotoSelectorActivity.class);
            intent.putExtra(PhotoPassExtensionsUtils.KEY_ATTRACTION_PREVIEW_WALL_MEDIA_ITEMS, (Serializable) attractionPreviewWall);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Pair clickedAttractionPreviewWall_delegate$lambda$0(AttractionPreviewWallPhotoSelectorActivity attractionPreviewWallPhotoSelectorActivity) {
        Bundle extras = attractionPreviewWallPhotoSelectorActivity.getIntent().getExtras();
        Serializable serializable = extras != null ? extras.getSerializable(PhotoPassExtensionsUtils.KEY_ATTRACTION_PREVIEW_WALL_MEDIA_ITEMS) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type kotlin.Pair<kotlin.Int, com.disney.wdpro.photopasslib.vpw.AttractionPreviewWall>");
        return (Pair) serializable;
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull Pair<Integer, AttractionPreviewWall> pair) {
        return INSTANCE.createIntent(context, pair);
    }

    private final Pair<Integer, AttractionPreviewWall> getClickedAttractionPreviewWall() {
        return (Pair) this.clickedAttractionPreviewWall.getValue();
    }

    private final void observeConfirmationLiveData(e0 lifecycleOwner) {
        AttractionPreviewWallPhotoSelectorViewModel attractionPreviewWallPhotoSelectorViewModel = this.photoSelectorViewModel;
        if (attractionPreviewWallPhotoSelectorViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoSelectorViewModel");
            attractionPreviewWallPhotoSelectorViewModel = null;
        }
        attractionPreviewWallPhotoSelectorViewModel.getResultPhotoSelectorConfirmationActivityLiveData().observe(lifecycleOwner, new s0() { // from class: com.disney.wdpro.photopasslib.vpw.p
            public final void onChanged(Object obj) {
                AttractionPreviewWallPhotoSelectorActivity.observeConfirmationLiveData$lambda$0(this.a, (Pair) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observeConfirmationLiveData$lambda$0(AttractionPreviewWallPhotoSelectorActivity attractionPreviewWallPhotoSelectorActivity, Pair pair) {
        Intent intent = new Intent();
        intent.putExtra(PhotoPassExtensionsUtils.KEY_REVIEWED_ATTRACTION_PREVIEW_WALL, (Serializable) pair);
        attractionPreviewWallPhotoSelectorActivity.setResult(-1, intent);
        attractionPreviewWallPhotoSelectorActivity.finish();
    }

    @Override // com.disney.wdpro.photopasslib.vpw.AttractionPhotoSelectorActions
    public void dismissSelectorScreen() {
        finish();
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

    @Override // com.disney.wdpro.photopasslib.vpw.AttractionPhotoSelectorActions
    public void navigateToPhotoDetail(@NotNull Triple<Integer, Integer, AttractionPreviewWall> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Bundle bundle = new Bundle();
        bundle.putSerializable(PhotoPassExtensionsUtils.KEY_ATTRACTION_PREVIEW_WALL_DATA, data);
        ((com.disney.wdpro.commons.d) this).navigator.u(AttractionPreviewWallPhotoDetailFragment.INSTANCE.newInstance(bundle)).navigate();
    }

    public final void observeConfirmationLiveDataTest(@NotNull e0 lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        observeConfirmationLiveData(lifecycleOwner);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Object applicationContext = getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent().inject(this);
        getStackComponent().hideHeaderNoAnimation();
        this.photoSelectorViewModel = (AttractionPreviewWallPhotoSelectorViewModel) v1.f(this, getViewModelFactory()).a(AttractionPreviewWallPhotoSelectorViewModel.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable(PhotoPassExtensionsUtils.KEY_ATTRACTION_PREVIEW_WALL_MEDIA_ITEMS, getClickedAttractionPreviewWall());
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        com.disney.wdpro.photopasscommons.ext.q.c(cVar, AttractionPreviewWallPhotoSelectorFragment.INSTANCE.newInstance(bundle));
        observeConfirmationLiveData(this);
    }

    public final void setTestViewModel(@NotNull AttractionPreviewWallPhotoSelectorViewModel testViewModel) {
        Intrinsics.checkNotNullParameter(testViewModel, "testViewModel");
        this.photoSelectorViewModel = testViewModel;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
