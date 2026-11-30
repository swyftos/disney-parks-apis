package com.disney.wdpro.photopasslib.linking;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.photopass.services.dto.AssociationRequestDTO;
import com.disney.wdpro.photopass.services.model.Association;
import com.disney.wdpro.photopasscommons.ext.m;
import com.disney.wdpro.photopasslib.business.PhotoPassLinkManager;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryActivity;
import com.disney.wdpro.photopasslib.ui.PhotoPassEntries;
import com.disney.wdpro.photopasslib.ui.activities.PhotoPassLinkingHubActivity;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.support.anim.d;
import java.io.Serializable;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y70.a;
import y70.c;
import y70.e;
import y70.f;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJG\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u00112\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR$\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/photopasslib/linking/PhotopassAccountValidator;", "Ly70/a;", "Lcom/disney/wdpro/photopasslib/business/PhotoPassLinkManager;", "linkManager", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/photopasslib/business/PhotoPassLinkManager;Landroid/content/Context;)V", "Lcom/disney/wdpro/photopass/services/model/Association;", "association", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "navigateToGalleryWithLoader", "(Lcom/disney/wdpro/photopass/services/model/Association;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigateTo", "(Landroid/content/Context;)Lcom/disney/wdpro/aligator/NavigationEntry;", "navigateToConfirmation", "", "id", "", "extraData", "name", "Ly70/c;", "tabType", "Ly70/e;", "reservationLinkingCallBack", "", "validateLink", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ly70/c;Ly70/e;)V", "Lcom/disney/wdpro/photopasslib/business/PhotoPassLinkManager;", "Landroid/content/Context;", "Lkotlin/Pair;", "associationData", "Lkotlin/Pair;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotopassAccountValidator implements a {
    public static final int $stable = 8;

    @Nullable
    private Pair<? extends Association, String> associationData;

    @NotNull
    private final Context context;

    @NotNull
    private final PhotoPassLinkManager linkManager;

    @Inject
    public PhotopassAccountValidator(@NotNull PhotoPassLinkManager photoPassLinkManager, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(photoPassLinkManager, "linkManager");
        Intrinsics.checkNotNullParameter(context, "context");
        this.linkManager = photoPassLinkManager;
        this.context = context;
    }

    private final IntentNavigationEntry navigateToGalleryWithLoader(Association association) {
        Intent intentCreateIntent = GalleryActivity.INSTANCE.createIntent(this.context);
        intentCreateIntent.putExtra(PhotoPassLinkingHubActivity.INSTANCE.getPHOTO_PASS_LINK_RESULT(), (Serializable) association);
        intentCreateIntent.putExtra(PhotoPassExtensionsUtils.PHOTO_PASS_FLOW, PhotoPassEntries.LINKING_FLOW);
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(intentCreateIntent).withAnimations(new d()).q().o().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    @NotNull
    public NavigationEntry<?> navigateTo(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Pair<? extends Association, String> pair = this.associationData;
        return navigateToGalleryWithLoader(pair != null ? (Association) pair.getFirst() : null);
    }

    @NotNull
    public NavigationEntry<?> navigateToConfirmation(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Pair<? extends Association, String> pair = this.associationData;
        return navigateToGalleryWithLoader(pair != null ? (Association) pair.getFirst() : null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    public void validateLink(@NotNull String id, @Nullable Map<String, String> extraData, @Nullable String name, @NotNull c tabType, @NotNull e reservationLinkingCallBack) throws NoWhenBranchMatchedException, InterruptedException, NotImplementedError {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(reservationLinkingCallBack, "reservationLinkingCallBack");
        AssociationRequestDTO associationRequestDTO = new AssociationRequestDTO(CollectionsKt.listOf(PhotoPassExtensionsUtils.removeSpaceAndPrependPaddingIfNeeded(id)));
        t<f> tVar = new t<f>() { // from class: com.disney.wdpro.photopasslib.linking.PhotopassAccountValidator$validateLink$response$1
        };
        m.c cVarAssociatePhotoPassId = this.linkManager.associatePhotoPassId(associationRequestDTO);
        if (cVarAssociatePhotoPassId instanceof m.c) {
            m.c cVar = cVarAssociatePhotoPassId;
            this.associationData = new Pair<>(cVar.a(), id);
            if (((Association) cVar.a()).getMediaLink() != null && PhotoPassExtensionsUtils.isAulaniCode(id)) {
                Thread.sleep(PhotoPassExtensionsUtils.LINKING_DELAY);
            }
            tVar.setResult(new f(true, (String) null, 2, (DefaultConstructorMarker) null));
            reservationLinkingCallBack.a(tVar);
            return;
        }
        if (!(cVarAssociatePhotoPassId instanceof m.a)) {
            if (!(cVarAssociatePhotoPassId instanceof m.b)) {
                throw new NoWhenBranchMatchedException();
            }
            throw new NotImplementedError((String) null, 1, (DefaultConstructorMarker) null);
        }
        m.a aVar = (m.a) cVarAssociatePhotoPassId;
        Throwable thA = aVar.a();
        if (thA != null) {
            thA.getMessage();
        }
        Throwable thA2 = aVar.a();
        tVar.setResult(new f(false, thA2 != null ? thA2.getMessage() : null));
        reservationLinkingCallBack.a(tVar);
    }
}
