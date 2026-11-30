package com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui;

import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBCameraScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBCta;
import com.disney.wdpro.photopass.services.dto.CBDisclosureText;
import com.disney.wdpro.photopass.services.dto.CBExploreContent;
import com.disney.wdpro.photopass.services.dto.CBExploreCta;
import com.disney.wdpro.photopass.services.dto.CBExploreScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBInfoDrawer;
import com.disney.wdpro.photopass.services.dto.CBLens;
import com.disney.wdpro.photopass.services.dto.CBLensPreview;
import com.disney.wdpro.photopass.services.dto.CBLocation;
import com.disney.wdpro.photopass.services.dto.CBMedia;
import com.disney.wdpro.photopass.services.dto.CBRestrictionsDocument;
import com.disney.wdpro.photopass.services.dto.CBText;
import com.disney.wdpro.photopasslib.ar_plus.common.ARPlusLensesUtils;
import com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.model.ARPlusExploreLensNavigation;
import com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.model.ARPlusExploreLensRecyclerViewItem;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractor;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusUserRestriction;
import com.disney.wdpro.profile_ui.utils.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ%\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00112\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u000b¢\u0006\u0004\b#\u0010\rJ\r\u0010$\u001a\u00020\u000b¢\u0006\u0004\b$\u0010\rJ\r\u0010%\u001a\u00020\u000b¢\u0006\u0004\b%\u0010\rJ\r\u0010&\u001a\u00020\u000b¢\u0006\u0004\b&\u0010\rJ\r\u0010'\u001a\u00020\u000b¢\u0006\u0004\b'\u0010\rJ\u0015\u0010*\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020(¢\u0006\u0004\b-\u0010+J\u0015\u0010/\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020(¢\u0006\u0004\b/\u0010+R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00100R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00101R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u00102R\u001a\u00105\u001a\b\u0012\u0004\u0012\u000204038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R \u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002070\u0011038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00106R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R!\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010\u001eR\u001b\u0010C\u001a\u00020?8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b@\u0010=\u001a\u0004\bA\u0010BR\u0017\u0010G\u001a\b\u0012\u0004\u0012\u0002040D8F¢\u0006\u0006\u001a\u0004\bE\u0010FR\u001d\u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002070\u00110D8F¢\u0006\u0006\u001a\u0004\bH\u0010F¨\u0006J"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBCameraScreenDocument;", "cbCameraScreen", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserInteractor;", "userInteractor", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authManager", "<init>", "(Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserInteractor;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "", "getUIContentForUserLoggedIn", "()V", "getUIContentForUserLoggedOut", "", "hasGenieEntitlement", "", "Lcom/disney/wdpro/photopass/services/dto/CBLens;", "cbFilteredLenses", "setUIContent", "(ZLjava/util/List;)V", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/model/ARPlusExploreLensRecyclerViewItem$ARPlusExploreLensGenieInfo;", "getGenieUIContent", "(Z)Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/model/ARPlusExploreLensRecyclerViewItem$ARPlusExploreLensGenieInfo;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUserRestriction;", "userRestrictions", "getFilteredLensesForUserLoggedIn", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUserRestriction;)Ljava/util/List;", "getFilteredLensesForUserLoggedOut", "()Ljava/util/List;", "cbLenses", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/model/ARPlusExploreLensRecyclerViewItem$ARPlusExploreLens;", "mapCBLensesToExploreLenses", "(Ljava/util/List;)Ljava/util/List;", "getUIContent", "showErrorBanner", "navigateBack", "navigateToLearnAboutGenie", "navigateToGenieLegalDisclosure", "", ARPlusLensActivity.LENS_ID, "navigateToSingleLensView", "(Ljava/lang/String;)V", "deeplink", "navigateToRestrictionsWithDeeplink", "url", "navigateToRestrictionsWithUrl", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserInteractor;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/model/ARPlusExploreLensNavigation;", "_navigation", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/model/ARPlusExploreLensRecyclerViewItem;", "_uiContent", "Lkotlinx/coroutines/m0;", "userRestrictionsExceptionHandler", "Lkotlinx/coroutines/m0;", "cbLenses$delegate", "Lkotlin/Lazy;", "getCbLenses", "Lcom/disney/wdpro/photopass/services/dto/CBExploreContent;", "exploreContent$delegate", "getExploreContent", "()Lcom/disney/wdpro/photopass/services/dto/CBExploreContent;", "exploreContent", "Landroidx/lifecycle/m0;", "getNavigation", "()Landroidx/lifecycle/m0;", "navigation", "getUiContent", "uiContent", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nARPlusExploreLensViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ARPlusExploreLensViewModel.kt\ncom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensViewModel\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,171:1\n47#2,4:172\n1869#3,2:176\n774#3:178\n865#3,2:179\n1869#3,2:181\n*S KotlinDebug\n*F\n+ 1 ARPlusExploreLensViewModel.kt\ncom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensViewModel\n*L\n42#1:172,4\n81#1:176,2\n122#1:178\n122#1:179,2\n123#1:181,2\n*E\n"})
public final class ARPlusExploreLensViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<ARPlusExploreLensNavigation> _navigation;

    @NotNull
    private final r0<List<ARPlusExploreLensRecyclerViewItem>> _uiContent;

    @NotNull
    private AuthenticationManager authManager;

    @NotNull
    private final CBPhotoPassDocumentRepository<CBCameraScreenDocument> cbCameraScreen;

    /* JADX INFO: renamed from: cbLenses$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy cbLenses;

    /* JADX INFO: renamed from: exploreContent$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy exploreContent;

    @NotNull
    private final UserInteractor userInteractor;

    @NotNull
    private final m0 userRestrictionsExceptionHandler;

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.ARPlusExploreLensViewModel$getUIContentForUserLoggedIn$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.ARPlusExploreLensViewModel$getUIContentForUserLoggedIn$1", f = "ARPlusExploreLensViewModel.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ARPlusExploreLensViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UserInteractor userInteractor = ARPlusExploreLensViewModel.this.userInteractor;
                this.label = 1;
                obj = userInteractor.getUserRestrictions(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ARPlusUserRestriction aRPlusUserRestriction = (ARPlusUserRestriction) obj;
            ARPlusExploreLensViewModel aRPlusExploreLensViewModel = ARPlusExploreLensViewModel.this;
            Boolean hasEntitlement = aRPlusUserRestriction.getHasEntitlement();
            aRPlusExploreLensViewModel.setUIContent(hasEntitlement != null ? hasEntitlement.booleanValue() : false, ARPlusExploreLensViewModel.this.getFilteredLensesForUserLoggedIn(aRPlusUserRestriction));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public ARPlusExploreLensViewModel(@NotNull CBPhotoPassDocumentRepository<CBCameraScreenDocument> cBPhotoPassDocumentRepository, @NotNull UserInteractor userInteractor, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(cBPhotoPassDocumentRepository, "cbCameraScreen");
        Intrinsics.checkNotNullParameter(userInteractor, "userInteractor");
        Intrinsics.checkNotNullParameter(authenticationManager, "authManager");
        this.cbCameraScreen = cBPhotoPassDocumentRepository;
        this.userInteractor = userInteractor;
        this.authManager = authenticationManager;
        this._navigation = new r0<>();
        this._uiContent = new r0<>();
        this.userRestrictionsExceptionHandler = new ARPlusExploreLensViewModel$special$$inlined$CoroutineExceptionHandler$1(m0.e0, this);
        this.cbLenses = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.h
            public final Object invoke() {
                return ARPlusExploreLensViewModel.cbLenses_delegate$lambda$0(this.a);
            }
        });
        this.exploreContent = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.i
            public final Object invoke() {
                return ARPlusExploreLensViewModel.exploreContent_delegate$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List cbLenses_delegate$lambda$0(ARPlusExploreLensViewModel aRPlusExploreLensViewModel) {
        List lenses;
        CBCameraScreenDocument document = aRPlusExploreLensViewModel.cbCameraScreen.getDocument();
        return (document == null || (lenses = document.getLenses()) == null) ? CollectionsKt.emptyList() : lenses;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CBExploreContent exploreContent_delegate$lambda$0(ARPlusExploreLensViewModel aRPlusExploreLensViewModel) {
        CBExploreContent exploreContent;
        CBCameraScreenDocument document = aRPlusExploreLensViewModel.cbCameraScreen.getDocument();
        return (document == null || (exploreContent = document.getExploreContent()) == null) ? new CBExploreContent((CBExploreCta) null, (CBExploreCta) null, (CBExploreCta) null, (CBExploreScreenDocument) null, (CBRestrictionsDocument) null, 31, (DefaultConstructorMarker) null) : exploreContent;
    }

    private final List<CBLens> getCbLenses() {
        return (List) this.cbLenses.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<CBLens> getFilteredLensesForUserLoggedIn(ARPlusUserRestriction userRestrictions) {
        List<CBLens> cbLenses = getCbLenses();
        if (Intrinsics.areEqual(userRestrictions.isUserUnderAge(), Boolean.TRUE)) {
            ARPlusLensesUtils aRPlusLensesUtils = ARPlusLensesUtils.INSTANCE;
            cbLenses = aRPlusLensesUtils.filterOutGateUnder18Lenses(aRPlusLensesUtils.filterOutBiometricLenses(cbLenses));
        }
        return ARPlusLensesUtils.INSTANCE.filterLensesByGuestAffiliations(cbLenses, userRestrictions.getAffiliations());
    }

    private final List<CBLens> getFilteredLensesForUserLoggedOut() {
        return ARPlusLensesUtils.INSTANCE.filterLensesByGuestAffiliations(getCbLenses(), CollectionsKt.emptyList());
    }

    private final ARPlusExploreLensRecyclerViewItem.ARPlusExploreLensGenieInfo getGenieUIContent(boolean hasGenieEntitlement) {
        String text;
        String text2;
        String text3;
        String src;
        CBDisclosureText disclosureText;
        CBMedia icon;
        String accessibility;
        CBDisclosureText disclosureText2;
        CBMedia icon2;
        CBDisclosureText disclosureText3;
        CBText title;
        CBCta primaryCTA;
        CBText title2;
        CBText description;
        CBExploreScreenDocument exploreScreen = getExploreContent().getExploreScreen();
        if (exploreScreen == null || (description = exploreScreen.getDescription()) == null || (text = description.getText()) == null) {
            text = "";
        }
        CBExploreScreenDocument exploreScreen2 = getExploreContent().getExploreScreen();
        if (exploreScreen2 == null || (primaryCTA = exploreScreen2.getPrimaryCTA()) == null || (title2 = primaryCTA.getTitle()) == null || (text2 = title2.getText()) == null) {
            text2 = "";
        }
        CBExploreScreenDocument exploreScreen3 = getExploreContent().getExploreScreen();
        if (exploreScreen3 == null || (disclosureText3 = exploreScreen3.getDisclosureText()) == null || (title = disclosureText3.getTitle()) == null || (text3 = title.getText()) == null) {
            text3 = "";
        }
        CBExploreScreenDocument exploreScreen4 = getExploreContent().getExploreScreen();
        if (exploreScreen4 == null || (disclosureText2 = exploreScreen4.getDisclosureText()) == null || (icon2 = disclosureText2.getIcon()) == null || (src = icon2.getSrc()) == null) {
            src = "";
        }
        CBExploreScreenDocument exploreScreen5 = getExploreContent().getExploreScreen();
        return new ARPlusExploreLensRecyclerViewItem.ARPlusExploreLensGenieInfo(text, hasGenieEntitlement, text2, text3, src, (exploreScreen5 == null || (disclosureText = exploreScreen5.getDisclosureText()) == null || (icon = disclosureText.getIcon()) == null || (accessibility = icon.getAccessibility()) == null) ? "" : accessibility);
    }

    private final void getUIContentForUserLoggedIn() {
        kotlinx.coroutines.i.d(s1.a(this), this.userRestrictionsExceptionHandler, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getUIContentForUserLoggedOut() {
        setUIContent(false, getFilteredLensesForUserLoggedOut());
    }

    private final List<ARPlusExploreLensRecyclerViewItem.ARPlusExploreLens> mapCBLensesToExploreLenses(List<CBLens> cbLenses) {
        String src;
        String str;
        String str2;
        CBMedia image;
        String accessibility;
        CBLocation location;
        CBCta locationCTA;
        CBText title;
        CBLocation location2;
        CBText text;
        CBLocation location3;
        CBMedia icon;
        CBText name;
        CBMedia media;
        ArrayList arrayList = new ArrayList();
        ArrayList<CBLens> arrayList2 = new ArrayList();
        for (Object obj : cbLenses) {
            if (Intrinsics.areEqual(((CBLens) obj).getShouldBeHidden(), Boolean.FALSE)) {
                arrayList2.add(obj);
            }
        }
        for (CBLens cBLens : arrayList2) {
            String lensId = cBLens.getLensId();
            if (lensId == null) {
                lensId = "";
            }
            CBLensPreview lensPreview = cBLens.getLensPreview();
            String text2 = null;
            String src2 = (lensPreview == null || (media = lensPreview.getMedia()) == null) ? null : media.getSrc();
            if (src2 == null) {
                src2 = "";
            }
            CBMedia carouselIcon = cBLens.getCarouselIcon();
            String src3 = carouselIcon != null ? carouselIcon.getSrc() : null;
            if (src3 == null) {
                src3 = "";
            }
            CBInfoDrawer infoDrawer = cBLens.getInfoDrawer();
            String text3 = (infoDrawer == null || (name = infoDrawer.getName()) == null) ? null : name.getText();
            if (text3 == null) {
                text3 = "";
            }
            Boolean boolIsGeolocated = cBLens.isGeolocated();
            boolean zBooleanValue = boolIsGeolocated != null ? boolIsGeolocated.booleanValue() : false;
            CBInfoDrawer infoDrawer2 = cBLens.getInfoDrawer();
            if (infoDrawer2 == null || (location3 = infoDrawer2.getLocation()) == null || (icon = location3.getIcon()) == null || (src = icon.getSrc()) == null) {
                src = "";
            }
            CBInfoDrawer infoDrawer3 = cBLens.getInfoDrawer();
            String text4 = (infoDrawer3 == null || (location2 = infoDrawer3.getLocation()) == null || (text = location2.getText()) == null) ? null : text.getText();
            CBInfoDrawer infoDrawer4 = cBLens.getInfoDrawer();
            if (infoDrawer4 != null && (location = infoDrawer4.getLocation()) != null && (locationCTA = location.getLocationCTA()) != null && (title = locationCTA.getTitle()) != null) {
                text2 = title.getText();
            }
            String str3 = text4 + Constants.WHITE_SPACE_STRING + text2;
            CBInfoDrawer infoDrawer5 = cBLens.getInfoDrawer();
            if (infoDrawer5 == null || (image = infoDrawer5.getImage()) == null || (accessibility = image.getAccessibility()) == null) {
                String str4 = src;
                str = "";
                str2 = str4;
            } else {
                str2 = src;
                str = accessibility;
            }
            arrayList.add(new ARPlusExploreLensRecyclerViewItem.ARPlusExploreLens(lensId, src2, src3, text3, zBooleanValue, str2, str3, str));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUIContent(boolean hasGenieEntitlement, List<CBLens> cbFilteredLenses) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getGenieUIContent(hasGenieEntitlement));
        Iterator<T> it = mapCBLensesToExploreLenses(cbFilteredLenses).iterator();
        while (it.hasNext()) {
            arrayList.add((ARPlusExploreLensRecyclerViewItem.ARPlusExploreLens) it.next());
        }
        this._uiContent.postValue(arrayList);
    }

    @NotNull
    public final CBExploreContent getExploreContent() {
        return (CBExploreContent) this.exploreContent.getValue();
    }

    @NotNull
    public final androidx.lifecycle.m0<ARPlusExploreLensNavigation> getNavigation() {
        return this._navigation;
    }

    public final void getUIContent() {
        if (this.authManager.isUserAuthenticated()) {
            getUIContentForUserLoggedIn();
        } else {
            getUIContentForUserLoggedOut();
        }
    }

    @NotNull
    public final androidx.lifecycle.m0<List<ARPlusExploreLensRecyclerViewItem>> getUiContent() {
        return this._uiContent;
    }

    public final void navigateBack() {
        this._navigation.postValue(ARPlusExploreLensNavigation.NavigateBack.INSTANCE);
    }

    public final void navigateToGenieLegalDisclosure() {
        this._navigation.postValue(ARPlusExploreLensNavigation.NavigateToGenieLegalDisclosure.INSTANCE);
    }

    public final void navigateToLearnAboutGenie() {
        CBCta primaryCTA;
        String deeplink;
        CBExploreScreenDocument exploreScreen = getExploreContent().getExploreScreen();
        if (exploreScreen == null || (primaryCTA = exploreScreen.getPrimaryCTA()) == null || (deeplink = primaryCTA.getDeeplink()) == null) {
            return;
        }
        this._navigation.postValue(new ARPlusExploreLensNavigation.NavigateWithDeeplink(deeplink));
    }

    public final void navigateToRestrictionsWithDeeplink(@NotNull String deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        this._navigation.postValue(new ARPlusExploreLensNavigation.NavigateWithDeeplink(deeplink));
    }

    public final void navigateToRestrictionsWithUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this._navigation.postValue(new ARPlusExploreLensNavigation.NavigateToRestrictionsWithUrl(url));
    }

    public final void navigateToSingleLensView(@NotNull String lensId) {
        Intrinsics.checkNotNullParameter(lensId, ARPlusLensActivity.LENS_ID);
        this._navigation.postValue(new ARPlusExploreLensNavigation.NavigateToARPlusCamera(lensId));
    }

    public final void showErrorBanner() {
        this._navigation.postValue(ARPlusExploreLensNavigation.ShowErrorBanner.INSTANCE);
    }
}
