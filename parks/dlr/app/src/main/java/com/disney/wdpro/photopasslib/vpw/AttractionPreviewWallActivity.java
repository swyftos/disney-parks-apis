package com.disney.wdpro.photopasslib.vpw;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryActivity;
import com.disney.wdpro.photopasslib.ui.PhotoPassEntries;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00152\u00020\u00012\u00020\u0002:\u0001\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0004¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallActivity;", "Lcom/disney/wdpro/support/activities/d;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallActions;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/commons/f;", "attractionPreviewWallFragment", "Lkotlin/Pair;", "", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "clickedAttraction", "navigateToAttractionPreviewWallPhotos", "(Lcom/disney/wdpro/commons/f;Lkotlin/Pair;)V", "navigateToGallery", "navigateBack", "onBackPressed", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AttractionPreviewWallActivity extends com.disney.wdpro.support.activities.d implements AttractionPreviewWallActions {
    public static final int ATTRACTION_PREVIEW_WALL_REQUEST_CODE = 1380;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = com.disney.wdpro.support.activities.d.$stable;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallActivity$Companion;", "", "<init>", "()V", "ATTRACTION_PREVIEW_WALL_REQUEST_CODE", "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) AttractionPreviewWallActivity.class);
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context) {
        return INSTANCE.createIntent(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallActions
    public void navigateBack() {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallActions
    public void navigateToAttractionPreviewWallPhotos(@NotNull com.disney.wdpro.commons.f attractionPreviewWallFragment, @NotNull Pair<Integer, AttractionPreviewWall> clickedAttraction) {
        Intrinsics.checkNotNullParameter(attractionPreviewWallFragment, "attractionPreviewWallFragment");
        Intrinsics.checkNotNullParameter(clickedAttraction, "clickedAttraction");
        ((com.disney.wdpro.commons.d) this).navigator.w(AttractionPreviewWallPhotoSelectorActivity.INSTANCE.createIntent(this, clickedAttraction)).r(attractionPreviewWallFragment).w(com.disney.wdpro.aligator.d.STACK).v(AttractionPreviewWallPhotoSelectorActivity.REVIEW_PHOTOS_ACTIVITY_REQUEST_CODE).withAnimations(new com.disney.wdpro.support.anim.d()).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallActions
    public void navigateToGallery() {
        Intent intentCreateIntent = GalleryActivity.INSTANCE.createIntent(this);
        intentCreateIntent.putExtra(PhotoPassExtensionsUtils.PHOTO_PASS_FLOW, PhotoPassEntries.VIRTUAL_PREVIEW_WALL);
        ((com.disney.wdpro.commons.d) this).navigator.o(new IntentNavigationEntry.b(intentCreateIntent).withAnimations(new com.disney.wdpro.support.anim.d()).q().o().m());
    }

    public void onBackPressed() {
        super/*androidx.activity.s*/.onBackPressed();
        ((com.disney.wdpro.commons.d) this).analyticsHelper.l(new com.disney.wdpro.analytics.m.a("Back").c("link.category", AnalyticsTrackActions.PHOTO_PASS_INDEX_LINK_CATEGORY).d());
    }

    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        com.disney.wdpro.photopasscommons.ext.q.c(cVar, AttractionPreviewWallFragment.INSTANCE.newInstance(new Bundle()));
    }
}
