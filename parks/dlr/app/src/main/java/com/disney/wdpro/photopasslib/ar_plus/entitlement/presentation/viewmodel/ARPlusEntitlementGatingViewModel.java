package com.disney.wdpro.photopasslib.ar_plus.entitlement.presentation.viewmodel;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBCameraScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBEntitlements;
import com.disney.wdpro.photopass.services.dto.CBGatings;
import com.disney.wdpro.photopass.services.dto.CBGeniePlus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/entitlement/presentation/viewmodel/ARPlusEntitlementGatingViewModel;", "Landroidx/lifecycle/r1;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBCameraScreenDocument;", "cbCameraScreen", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;)V", "", "checkDeepLink", "()V", "Lkotlin/coroutines/CoroutineContext;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Landroidx/lifecycle/r0;", "", "_genieDeepLink", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "getGenieDeepLink", "()Landroidx/lifecycle/m0;", "genieDeepLink", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ARPlusEntitlementGatingViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<String> _genieDeepLink;

    @NotNull
    private final CBPhotoPassDocumentRepository<CBCameraScreenDocument> cbCameraScreen;

    @NotNull
    private final CoroutineContext coroutineContext;

    @Inject
    public ARPlusEntitlementGatingViewModel(@NotNull CoroutineContext coroutineContext, @NotNull CBPhotoPassDocumentRepository<CBCameraScreenDocument> cBPhotoPassDocumentRepository) {
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(cBPhotoPassDocumentRepository, "cbCameraScreen");
        this.coroutineContext = coroutineContext;
        this.cbCameraScreen = cBPhotoPassDocumentRepository;
        this._genieDeepLink = new r0<>();
    }

    public final void checkDeepLink() {
        CBGatings gating;
        CBEntitlements entitlements;
        CBGeniePlus genieplus;
        String deeplink;
        CBCameraScreenDocument document = this.cbCameraScreen.getDocument();
        if (document == null || (gating = document.getGating()) == null || (entitlements = gating.getEntitlements()) == null || (genieplus = entitlements.getGenieplus()) == null || (deeplink = genieplus.getDeeplink()) == null) {
            return;
        }
        this._genieDeepLink.setValue(deeplink);
    }

    @NotNull
    public final m0<String> getGenieDeepLink() {
        return this._genieDeepLink;
    }
}
