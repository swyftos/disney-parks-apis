package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.infodrawer;

import android.content.Context;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.r0;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.facility.localization.GlueTextDataMap;
import com.disney.wdpro.photopass.services.dto.CBAffiliationTag;
import com.disney.wdpro.photopass.services.dto.CBAnalytics;
import com.disney.wdpro.photopass.services.dto.CBCta;
import com.disney.wdpro.photopass.services.dto.CBGate;
import com.disney.wdpro.photopass.services.dto.CBMedia;
import com.disney.wdpro.photopass.services.dto.CBText;
import com.disney.wdpro.photopasscommons.ext.o;
import com.disney.wdpro.photopasscommons.ext.r;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLensInfoDrawerUI;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 u2\u00020\u0001:\u0001uB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010P\u001a\u0002072\b\b\u0002\u0010Q\u001a\u00020\u0007J\u0018\u0010R\u001a\u0002072\u0010\b\u0002\u0010S\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010DJ\u0006\u0010T\u001a\u000207J\u000e\u0010U\u001a\u0002072\u0006\u0010V\u001a\u000202J&\u0010W\u001a\u0002072\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020N2\u0006\u0010[\u001a\u00020N2\u0006\u0010\\\u001a\u00020NJ\u0018\u0010]\u001a\u0002072\u0006\u0010V\u001a\u0002022\b\u0010^\u001a\u0004\u0018\u00010_J\u001e\u0010`\u001a\u0002072\u0006\u0010a\u001a\u0002022\u0006\u0010b\u001a\u0002022\u0006\u0010c\u001a\u000202J\u0006\u0010d\u001a\u000207J\n\u0010e\u001a\u0004\u0018\u00010JH\u0002J\b\u0010f\u001a\u000207H\u0002J\b\u0010g\u001a\u000207H\u0002J\u0010\u0010h\u001a\u0002072\u0006\u0010i\u001a\u00020jH\u0002J\u0010\u0010k\u001a\u0002072\u0006\u0010l\u001a\u000202H\u0002J\b\u0010m\u001a\u000207H\u0002J\u0010\u0010n\u001a\u0002072\u0006\u0010b\u001a\u000202H\u0002J\u0010\u0010o\u001a\u0002072\u0006\u0010^\u001a\u00020_H\u0002J\u001c\u0010p\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002020q2\u0006\u0010b\u001a\u000202H\u0002J\b\u0010r\u001a\u000207H\u0002J\b\u0010s\u001a\u000207H\u0002J\b\u0010t\u001a\u000207H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00120)X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010*\u001a\u0004\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/RN\u00100\u001a6\u0012\u0013\u0012\u001102¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(5\u0012\u0015\u0012\u0013\u0018\u000102¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(6\u0012\u0004\u0012\u000207\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R7\u0010<\u001a\u001f\u0012\u0013\u0012\u001102¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(>\u0012\u0004\u0012\u000207\u0018\u00010=X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010C\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR(\u0010I\u001a\u0010\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u000207\u0018\u00010=X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010@\"\u0004\bL\u0010BR\u0011\u0010M\u001a\u00020N8F¢\u0006\u0006\u001a\u0004\bM\u0010O¨\u0006v"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/custom/infodrawer/LensInfoDrawer;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "imageDescription", "Landroid/widget/ImageView;", "closeButton", "Landroid/widget/ImageButton;", "lensTitle", "Landroid/widget/TextView;", "lensDescription", "lensLocationContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "lensLocationDescriptionFirstLine", "lensLocationDescriptionSecondLine", "lensAffiliationTagContainer", "lensAffiliationTagIcon", "lensAffiliationTagFirstLine", "lensAffiliationTagSecondLine", "lensSubscriptionContainer", "lensSubscriptionImage", "lensSubscriptionDescription", "tipButton", "tipButtonImage", "tipButtonText", "shareButton", "shareButtonText", "shareButtonImage", "lensInfoButton", "Landroid/widget/Button;", "lensInfoContainer", "parentContainer", "bottomSpace", "Landroid/widget/Space;", "bottomSheetBehavior", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "ctaListener", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/custom/infodrawer/InfoDrawerCtaListener;", "getCtaListener", "()Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/custom/infodrawer/InfoDrawerCtaListener;", "setCtaListener", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/custom/infodrawer/InfoDrawerCtaListener;)V", "analyticsListener", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "state", "action", "", "getAnalyticsListener", "()Lkotlin/jvm/functions/Function2;", "setAnalyticsListener", "(Lkotlin/jvm/functions/Function2;)V", "deepLinkListener", "Lkotlin/Function1;", "deepLink", "getDeepLinkListener", "()Lkotlin/jvm/functions/Function1;", "setDeepLinkListener", "(Lkotlin/jvm/functions/Function1;)V", "hideDrawerListener", "Lkotlin/Function0;", "getHideDrawerListener", "()Lkotlin/jvm/functions/Function0;", "setHideDrawerListener", "(Lkotlin/jvm/functions/Function0;)V", "lastViewFocusedAccessibility", "Landroid/view/View;", "getLastViewFocusedAccessibility", "setLastViewFocusedAccessibility", "isExpanded", "", "()Z", "setBottomSpace", "marginBottom", "show", "onFinishListener", "dismiss", "showGiveConsentView", "text", "showLensInfoView", "uiData", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;", "showImage", "shouldShowTipButton", "shouldShowGateRestriction", "showUnderAgeView", "affiliationTag", "Lcom/disney/wdpro/photopass/services/dto/CBAffiliationTag;", "showBipaJurisdictionRestrictionView", "tile", "description", "imageURL", "requestFocusFirstViewAccessibility", "getBottommostView", "hide", "setUpListeners", "showGateRestriction", "gate", "Lcom/disney/wdpro/photopass/services/dto/CBGate;", "shouldShowImageDescription", "link", "resetVisibilityViews", "showLocationDescription", "showAffiliationDescription", "getDescriptionInTwoLines", "Lkotlin/Pair;", "enableShareButton", "hideTipsAndShareButtons", "sendLocationAnalytics", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLensInfoDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LensInfoDrawer.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/custom/infodrawer/LensInfoDrawer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,502:1\n1#2:503\n255#3:504\n255#3:505\n255#3:506\n255#3:507\n255#3:508\n255#3:509\n1869#4,2:510\n*S KotlinDebug\n*F\n+ 1 LensInfoDrawer.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/custom/infodrawer/LensInfoDrawer\n*L\n326#1:504\n335#1:505\n336#1:506\n337#1:507\n338#1:508\n339#1:509\n469#1:510,2\n*E\n"})
public final class LensInfoDrawer extends CoordinatorLayout {
    private static final int LOCATION_DESCRIPTION_FIRST_LINE_MAX_CHARACTER = 45;

    @Nullable
    private Function2<? super String, ? super String, Unit> analyticsListener;

    @NotNull
    private BottomSheetBehavior<ConstraintLayout> bottomSheetBehavior;

    @NotNull
    private Space bottomSpace;

    @NotNull
    private ImageButton closeButton;

    @Nullable
    private InfoDrawerCtaListener ctaListener;

    @Nullable
    private Function1<? super String, Unit> deepLinkListener;

    @Nullable
    private Function0<Unit> hideDrawerListener;

    @NotNull
    private ImageView imageDescription;

    @Nullable
    private Function1<? super View, Unit> lastViewFocusedAccessibility;

    @NotNull
    private ConstraintLayout lensAffiliationTagContainer;

    @NotNull
    private TextView lensAffiliationTagFirstLine;

    @NotNull
    private ImageView lensAffiliationTagIcon;

    @NotNull
    private TextView lensAffiliationTagSecondLine;

    @NotNull
    private TextView lensDescription;

    @NotNull
    private Button lensInfoButton;

    @NotNull
    private ConstraintLayout lensInfoContainer;

    @NotNull
    private ConstraintLayout lensLocationContainer;

    @NotNull
    private TextView lensLocationDescriptionFirstLine;

    @NotNull
    private TextView lensLocationDescriptionSecondLine;

    @NotNull
    private ConstraintLayout lensSubscriptionContainer;

    @NotNull
    private TextView lensSubscriptionDescription;

    @NotNull
    private ImageView lensSubscriptionImage;

    @NotNull
    private TextView lensTitle;

    @NotNull
    private ConstraintLayout parentContainer;

    @NotNull
    private ConstraintLayout shareButton;

    @NotNull
    private ImageView shareButtonImage;

    @NotNull
    private TextView shareButtonText;

    @NotNull
    private ConstraintLayout tipButton;

    @NotNull
    private ImageView tipButtonImage;

    @NotNull
    private TextView tipButtonText;
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LensInfoDrawer(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dismiss$lambda$0(LensInfoDrawer lensInfoDrawer) {
        if (lensInfoDrawer.bottomSheetBehavior.getState() != 4) {
            lensInfoDrawer.bottomSheetBehavior.setState(4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void enableShareButton() {
        this.shareButtonImage.setColorFilter(getContext().getColor(R.color.white), PorterDuff.Mode.SRC_IN);
        this.shareButtonText.setTextColor(getContext().getColor(R.color.white));
        r.g(this.shareButton, false, 0L, 3, (Object) null);
    }

    private final View getBottommostView() {
        if (this.shareButton.getVisibility() == 0) {
            return this.shareButton;
        }
        if (this.tipButton.getVisibility() == 0) {
            return this.tipButton;
        }
        if (this.lensInfoButton.getVisibility() == 0) {
            return this.lensInfoButton;
        }
        if (this.lensDescription.getVisibility() == 0) {
            return this.lensDescription;
        }
        if (this.lensTitle.getVisibility() == 0) {
            return this.lensTitle;
        }
        return null;
    }

    private final Pair<String, String> getDescriptionInTwoLines(String description) {
        String str = "";
        String str2 = "";
        for (String str3 : StringsKt.split$default(description, new String[]{Constants.WHITE_SPACE_STRING}, false, 0, 6, (Object) null)) {
            if (str.length() + str3.length() < 45) {
                str = ((Object) str) + Constants.WHITE_SPACE_STRING + str3;
            } else {
                str2 = ((Object) str2) + Constants.WHITE_SPACE_STRING + str3;
            }
        }
        return new Pair<>(StringsKt.trim(str).toString(), StringsKt.trim(str2).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void hide() {
        PhotoPassExtensionsUtils.slideDown$default(this, 0L, null, 3, null);
        r.d(this, false, 0L, 3, (Object) null);
        resetVisibilityViews();
        Function0<Unit> function0 = this.hideDrawerListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void hideTipsAndShareButtons() {
        r.d(this.tipButton, false, 0L, 3, (Object) null);
        r.d(this.shareButton, false, 0L, 3, (Object) null);
    }

    private final void resetVisibilityViews() {
        r.d(this.lensInfoButton, false, 0L, 3, (Object) null);
        r.g(this.closeButton, false, 0L, 3, (Object) null);
        r.d(this.imageDescription, false, 0L, 3, (Object) null);
        r.g(this.lensDescription, false, 0L, 3, (Object) null);
        r.g(this.lensTitle, false, 0L, 3, (Object) null);
        r.d(this.lensSubscriptionContainer, false, 0L, 3, (Object) null);
        r.g(this.lensSubscriptionImage, false, 0L, 3, (Object) null);
        r.g(this.lensSubscriptionDescription, false, 0L, 3, (Object) null);
        r.d(this.lensLocationContainer, false, 0L, 3, (Object) null);
        r.d(this.lensAffiliationTagContainer, false, 0L, 3, (Object) null);
        r.g(this.shareButton, false, 0L, 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendLocationAnalytics() {
        Function2<? super String, ? super String, Unit> function2 = this.analyticsListener;
        if (function2 != null) {
            function2.invoke(AnalyticsTrackActions.STATE_AR_PLUS_LAL_CAMERA_LENS, AnalyticsTrackActions.TRACK_STATE_AR_PLUS_LENS_INFO_DRAWER_GEO_GATED);
        }
    }

    public static /* synthetic */ void setBottomSpace$default(LensInfoDrawer lensInfoDrawer, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        lensInfoDrawer.setBottomSpace(i);
    }

    private final void setUpListeners() {
        this.parentContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.infodrawer.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.dismiss();
            }
        });
        this.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.infodrawer.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LensInfoDrawer.setUpListeners$lambda$1(this.a, view);
            }
        });
        this.lensLocationDescriptionFirstLine.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.infodrawer.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.sendLocationAnalytics();
            }
        });
        this.lensLocationDescriptionSecondLine.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.infodrawer.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.sendLocationAnalytics();
            }
        });
        this.bottomSheetBehavior.addBottomSheetCallback(new BottomSheetBehavior.g() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.infodrawer.LensInfoDrawer.setUpListeners.5
            public void onSlide(View bottomSheet, float slideOffset) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            public void onStateChanged(View bottomSheet, int newState) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (newState == 4) {
                    LensInfoDrawer.this.hide();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpListeners$lambda$1(LensInfoDrawer lensInfoDrawer, View view) {
        Function2<? super String, ? super String, Unit> function2 = lensInfoDrawer.analyticsListener;
        if (function2 != null) {
            function2.invoke(AnalyticsTrackActions.STATE_AR_PLUS_LAL_CAMERA_LENS, AnalyticsTrackActions.AR_PLUS_GENIE_CLOSE);
        }
        lensInfoDrawer.dismiss();
    }

    private final void shouldShowImageDescription(String link) {
        if (StringsKt.isBlank(link)) {
            r.d(this.imageDescription, false, 0L, 3, (Object) null);
        } else {
            com.disney.wdpro.photopasscommons.ext.j.b(this.imageDescription, link, 0, 0, 6, (Object) null);
            r.g(this.imageDescription, false, 0L, 3, (Object) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void show$default(LensInfoDrawer lensInfoDrawer, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        lensInfoDrawer.show(function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void show$lambda$0(LensInfoDrawer lensInfoDrawer, Function0 function0) {
        if (lensInfoDrawer.bottomSheetBehavior.getState() != 3) {
            lensInfoDrawer.bottomSheetBehavior.setState(3);
            PhotoPassExtensionsUtils.slideUp$default(lensInfoDrawer, 0L, function0, 1, null);
            r.g(lensInfoDrawer, false, 0L, 3, (Object) null);
        }
    }

    private final void showAffiliationDescription(CBAffiliationTag affiliationTag) {
        String text;
        String src;
        CBText text2 = affiliationTag.getText();
        if (text2 == null || (text = text2.getText()) == null) {
            text = "";
        }
        CBMedia icon = affiliationTag.getIcon();
        String str = (icon == null || (src = icon.getSrc()) == null) ? "" : src;
        if (StringsKt.isBlank(text)) {
            r.d(this.lensAffiliationTagContainer, false, 0L, 3, (Object) null);
            return;
        }
        if (!StringsKt.isBlank(str)) {
            com.disney.wdpro.photopasscommons.ext.j.b(this.lensAffiliationTagIcon, str, 0, 0, 6, (Object) null);
        }
        if (text.length() > 45) {
            this.lensAffiliationTagFirstLine.setText((CharSequence) getDescriptionInTwoLines(text).getFirst());
            this.lensAffiliationTagSecondLine.setText((CharSequence) getDescriptionInTwoLines(text).getSecond());
            r.g(this.lensAffiliationTagSecondLine, false, 0L, 3, (Object) null);
        } else {
            this.lensAffiliationTagFirstLine.setText(text);
            r.d(this.lensAffiliationTagSecondLine, false, 0L, 3, (Object) null);
        }
        this.lensAffiliationTagContainer.setContentDescription(text);
        r.g(this.lensAffiliationTagContainer, false, 0L, 3, (Object) null);
    }

    private final void showGateRestriction(final CBGate gate) {
        String text;
        String text2;
        String src;
        CBText title;
        String text3;
        CBText title2;
        CBText text4 = gate.getText();
        if (text4 == null || (text = text4.getText()) == null) {
            text = "";
        }
        CBCta primaryCTA = gate.getPrimaryCTA();
        if (primaryCTA == null || (title2 = primaryCTA.getTitle()) == null || (text2 = title2.getText()) == null) {
            text2 = "";
        }
        ImageView imageView = this.lensSubscriptionImage;
        CBMedia icon = gate.getIcon();
        if (icon == null || (src = icon.getSrc()) == null) {
            src = "";
        }
        com.disney.wdpro.photopasscommons.ext.j.b(imageView, src, 0, 0, 6, (Object) null);
        this.lensSubscriptionDescription.setText(text + Constants.WHITE_SPACE_STRING + text2);
        this.lensSubscriptionContainer.setContentDescription(text + Constants.WHITE_SPACE_STRING + text2);
        o.b(this.lensSubscriptionDescription, this.lensSubscriptionContainer);
        r.g(this.lensSubscriptionContainer, false, 0L, 3, (Object) null);
        CBCta secondaryCTA = gate.getSecondaryCTA();
        if (secondaryCTA == null || (title = secondaryCTA.getTitle()) == null || (text3 = title.getText()) == null) {
            return;
        }
        this.lensInfoButton.setText(text3);
        r.g(this.lensInfoButton, false, 0L, 3, (Object) null);
        this.lensInfoButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.infodrawer.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LensInfoDrawer.showGateRestriction$lambda$0$0$0(this.a, gate, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showGateRestriction$lambda$0$0$0(LensInfoDrawer lensInfoDrawer, CBGate cBGate, View view) {
        CBAnalytics analytics;
        String deeplink;
        Function1<? super String, Unit> function1 = lensInfoDrawer.deepLinkListener;
        if (function1 != null) {
            CBCta secondaryCTA = cBGate.getSecondaryCTA();
            if (secondaryCTA == null || (deeplink = secondaryCTA.getDeeplink()) == null) {
                deeplink = "";
            }
            function1.invoke(deeplink);
        }
        Function2<? super String, ? super String, Unit> function2 = lensInfoDrawer.analyticsListener;
        if (function2 != null) {
            CBCta secondaryCTA2 = cBGate.getSecondaryCTA();
            function2.invoke(AnalyticsTrackActions.STATE_AR_PLUS_LAL_CAMERA_LENS, (secondaryCTA2 == null || (analytics = secondaryCTA2.getAnalytics()) == null) ? null : analytics.getAction());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showGiveConsentView$lambda$0(LensInfoDrawer lensInfoDrawer, View view) {
        InfoDrawerCtaListener infoDrawerCtaListener = lensInfoDrawer.ctaListener;
        if (infoDrawerCtaListener != null) {
            infoDrawerCtaListener.lensInfoCTAPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showLensInfoView$lambda$0$0(boolean z, final LensInfoDrawer lensInfoDrawer, final ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI, boolean z2, boolean z3, final ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI2) {
        String text;
        String accessibility;
        String text2;
        String accessibility2;
        String text3;
        String accessibility3;
        String text4;
        CBMedia media;
        String src;
        CBText title;
        CBText title2;
        CBText title3;
        if (z) {
            lensInfoDrawer.shouldShowImageDescription(aRPlusLensInfoDrawerUI.getImage());
            lensInfoDrawer.imageDescription.setContentDescription(aRPlusLensInfoDrawerUI.getImageAccessibility());
        }
        TextView textView = lensInfoDrawer.lensTitle;
        CBText titleCBText = aRPlusLensInfoDrawerUI.getTitleCBText();
        String str = "";
        if (titleCBText == null || (text = titleCBText.getText()) == null) {
            text = "";
        }
        textView.setText(text);
        TextView textView2 = lensInfoDrawer.lensTitle;
        String string = lensInfoDrawer.getResources().getString(R.string.ar_plus_lens_title_accessibility);
        com.disney.wdpro.commons.repository.b.a aVar = com.disney.wdpro.commons.repository.b.Companion;
        GlueTextDataMap glueTextDataMapD = aVar.d();
        CBText titleCBText2 = aRPlusLensInfoDrawerUI.getTitleCBText();
        if (titleCBText2 == null || (accessibility = titleCBText2.getAccessibility()) == null) {
            accessibility = "";
        }
        textView2.setContentDescription(m.d(string, glueTextDataMapD, new Object[]{accessibility}));
        TextView textView3 = lensInfoDrawer.lensDescription;
        CBText descriptionCBText = aRPlusLensInfoDrawerUI.getDescriptionCBText();
        if (descriptionCBText == null || (text2 = descriptionCBText.getText()) == null) {
            text2 = "";
        }
        textView3.setText(text2);
        TextView textView4 = lensInfoDrawer.lensDescription;
        String string2 = lensInfoDrawer.getResources().getString(R.string.ar_plus_lens_description_accessibility);
        GlueTextDataMap glueTextDataMapD2 = aVar.d();
        CBText descriptionCBText2 = aRPlusLensInfoDrawerUI.getDescriptionCBText();
        if (descriptionCBText2 == null || (accessibility2 = descriptionCBText2.getAccessibility()) == null) {
            accessibility2 = "";
        }
        textView4.setContentDescription(m.d(string2, glueTextDataMapD2, new Object[]{accessibility2}));
        TextView textView5 = lensInfoDrawer.tipButtonText;
        CBCta tipsCTA = aRPlusLensInfoDrawerUI.getTipsCTA();
        if (tipsCTA == null || (title3 = tipsCTA.getTitle()) == null || (text3 = title3.getText()) == null) {
            text3 = "";
        }
        textView5.setText(text3);
        ConstraintLayout constraintLayout = lensInfoDrawer.tipButton;
        String string3 = lensInfoDrawer.getContext().getString(R.string.button_accessibility);
        GlueTextDataMap glueTextDataMapD3 = aVar.d();
        CBCta tipsCTA2 = aRPlusLensInfoDrawerUI.getTipsCTA();
        if (tipsCTA2 == null || (title2 = tipsCTA2.getTitle()) == null || (accessibility3 = title2.getAccessibility()) == null) {
            accessibility3 = "";
        }
        constraintLayout.setContentDescription(m.d(string3, glueTextDataMapD3, new Object[]{accessibility3}));
        TextView textView6 = lensInfoDrawer.shareButtonText;
        CBCta shareCTA = aRPlusLensInfoDrawerUI.getShareCTA();
        if (shareCTA == null || (title = shareCTA.getTitle()) == null || (text4 = title.getText()) == null) {
            text4 = "";
        }
        textView6.setText(text4);
        ImageView imageView = lensInfoDrawer.shareButtonImage;
        CBCta shareCTA2 = aRPlusLensInfoDrawerUI.getShareCTA();
        if (shareCTA2 != null && (media = shareCTA2.getMedia()) != null && (src = media.getSrc()) != null) {
            str = src;
        }
        boolean z4 = false;
        com.disney.wdpro.photopasscommons.ext.j.a(imageView, str, 0, R.drawable.ic_share_icon);
        lensInfoDrawer.shareButton.setContentDescription(m.d(lensInfoDrawer.getContext().getString(R.string.button_accessibility), aVar.d(), new Object[]{lensInfoDrawer.shareButtonText.getText()}));
        if (aRPlusLensInfoDrawerUI.getShouldShowShare()) {
            lensInfoDrawer.enableShareButton();
        } else {
            r.d(lensInfoDrawer.shareButton, false, 0L, 3, (Object) null);
        }
        if (aRPlusLensInfoDrawerUI.isGeolocated()) {
            lensInfoDrawer.showLocationDescription(aRPlusLensInfoDrawerUI.getLocationDescription() + Constants.WHITE_SPACE_STRING + aRPlusLensInfoDrawerUI.getLocationCta());
        } else {
            r.d(lensInfoDrawer.lensLocationContainer, false, 0L, 3, (Object) null);
        }
        CBAffiliationTag affiliationTag = aRPlusLensInfoDrawerUI.getAffiliationTag();
        if (affiliationTag != null) {
            lensInfoDrawer.showAffiliationDescription(affiliationTag);
        } else {
            r.d(lensInfoDrawer.lensAffiliationTagContainer, false, 0L, 3, (Object) null);
        }
        ConstraintLayout constraintLayout2 = lensInfoDrawer.tipButton;
        if (aRPlusLensInfoDrawerUI.getHasTip() && z2) {
            z4 = true;
        }
        r.e(constraintLayout2, z4);
        if (z3) {
            lensInfoDrawer.showGateRestriction((CBGate) CollectionsKt.first(aRPlusLensInfoDrawerUI.getGates()));
        }
        lensInfoDrawer.shareButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.infodrawer.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LensInfoDrawer.showLensInfoView$lambda$0$0$1(this.a, aRPlusLensInfoDrawerUI, aRPlusLensInfoDrawerUI2, view);
            }
        });
        lensInfoDrawer.tipButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.infodrawer.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LensInfoDrawer.showLensInfoView$lambda$0$0$2(this.a, aRPlusLensInfoDrawerUI, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showLensInfoView$lambda$0$0$1(LensInfoDrawer lensInfoDrawer, ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI, ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI2, View view) {
        String deeplink;
        CBAnalytics analytics;
        String deeplinkText;
        String string = lensInfoDrawer.getContext().getString(R.string.ar_plus_share_lens_deeplink);
        com.disney.wdpro.commons.repository.b.a aVar = com.disney.wdpro.commons.repository.b.Companion;
        GlueTextDataMap glueTextDataMapD = aVar.d();
        CBCta shareCTA = aRPlusLensInfoDrawerUI.getShareCTA();
        String str = "";
        if (shareCTA == null || (deeplink = shareCTA.getDeeplink()) == null) {
            deeplink = "";
        }
        String strD = m.d(string, glueTextDataMapD, new Object[]{deeplink, aRPlusLensInfoDrawerUI2.getLensId()});
        String string2 = lensInfoDrawer.getContext().getString(R.string.ar_plus_share_lens_placeholder);
        GlueTextDataMap glueTextDataMapD2 = aVar.d();
        CBCta shareCTA2 = aRPlusLensInfoDrawerUI.getShareCTA();
        if (shareCTA2 != null && (deeplinkText = shareCTA2.getDeeplinkText()) != null) {
            str = deeplinkText;
        }
        String strD2 = m.d(string2, glueTextDataMapD2, new Object[]{str, strD});
        InfoDrawerCtaListener infoDrawerCtaListener = lensInfoDrawer.ctaListener;
        if (infoDrawerCtaListener != null) {
            infoDrawerCtaListener.shareLensCTAPressed(strD2);
        }
        lensInfoDrawer.dismiss();
        Function2<? super String, ? super String, Unit> function2 = lensInfoDrawer.analyticsListener;
        if (function2 != null) {
            CBCta shareCTA3 = aRPlusLensInfoDrawerUI.getShareCTA();
            function2.invoke(AnalyticsTrackActions.STATE_AR_PLUS_LAL_CAMERA_LENS, (shareCTA3 == null || (analytics = shareCTA3.getAnalytics()) == null) ? null : analytics.getAction());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLensInfoView$lambda$0$0$2(LensInfoDrawer lensInfoDrawer, ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI, View view) {
        CBAnalytics analytics;
        Function2<? super String, ? super String, Unit> function2 = lensInfoDrawer.analyticsListener;
        if (function2 != null) {
            CBCta tipsCTA = aRPlusLensInfoDrawerUI.getTipsCTA();
            function2.invoke(AnalyticsTrackActions.STATE_AR_PLUS_LAL_CAMERA_LENS, (tipsCTA == null || (analytics = tipsCTA.getAnalytics()) == null) ? null : analytics.getAction());
        }
        lensInfoDrawer.dismiss();
        InfoDrawerCtaListener infoDrawerCtaListener = lensInfoDrawer.ctaListener;
        if (infoDrawerCtaListener != null) {
            infoDrawerCtaListener.tipCTAPressed();
        }
    }

    private final void showLocationDescription(String description) {
        if (StringsKt.isBlank(description)) {
            r.d(this.lensLocationContainer, false, 0L, 3, (Object) null);
            return;
        }
        if (description.length() > 45) {
            this.lensLocationDescriptionFirstLine.setText((CharSequence) getDescriptionInTwoLines(description).getFirst());
            this.lensLocationDescriptionSecondLine.setText((CharSequence) getDescriptionInTwoLines(description).getSecond());
            r.g(this.lensLocationDescriptionSecondLine, false, 0L, 3, (Object) null);
        } else {
            this.lensLocationDescriptionFirstLine.setText(description);
            r.d(this.lensLocationDescriptionSecondLine, false, 0L, 3, (Object) null);
        }
        this.lensLocationContainer.setContentDescription(description);
        r.g(this.lensLocationContainer, false, 0L, 3, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void dismiss() {
        post(new Runnable() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.infodrawer.e
            @Override // java.lang.Runnable
            public final void run() {
                LensInfoDrawer.dismiss$lambda$0(this.a);
            }
        });
    }

    @Nullable
    public final Function2<String, String, Unit> getAnalyticsListener() {
        return this.analyticsListener;
    }

    @Nullable
    public final InfoDrawerCtaListener getCtaListener() {
        return this.ctaListener;
    }

    @Nullable
    public final Function1<String, Unit> getDeepLinkListener() {
        return this.deepLinkListener;
    }

    @Nullable
    public final Function0<Unit> getHideDrawerListener() {
        return this.hideDrawerListener;
    }

    @Nullable
    public final Function1<View, Unit> getLastViewFocusedAccessibility() {
        return this.lastViewFocusedAccessibility;
    }

    public final boolean isExpanded() {
        return this.bottomSheetBehavior.getState() == 3;
    }

    public final void requestFocusFirstViewAccessibility() {
        if (this.imageDescription.getVisibility() == 0) {
            com.disney.wdpro.photopasscommons.ext.b.c(this.imageDescription);
        } else {
            com.disney.wdpro.photopasscommons.ext.b.c(this.closeButton);
        }
    }

    public final void setAnalyticsListener(@Nullable Function2<? super String, ? super String, Unit> function2) {
        this.analyticsListener = function2;
    }

    public final void setBottomSpace(int marginBottom) {
        ViewGroup.LayoutParams layoutParams = this.bottomSpace.getLayoutParams();
        layoutParams.height = marginBottom;
        this.bottomSpace.setLayoutParams(layoutParams);
    }

    public final void setCtaListener(@Nullable InfoDrawerCtaListener infoDrawerCtaListener) {
        this.ctaListener = infoDrawerCtaListener;
    }

    public final void setDeepLinkListener(@Nullable Function1<? super String, Unit> function1) {
        this.deepLinkListener = function1;
    }

    public final void setHideDrawerListener(@Nullable Function0<Unit> function0) {
        this.hideDrawerListener = function0;
    }

    public final void setLastViewFocusedAccessibility(@Nullable Function1<? super View, Unit> function1) {
        this.lastViewFocusedAccessibility = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void show(@Nullable final Function0<Unit> onFinishListener) {
        post(new Runnable() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.infodrawer.b
            @Override // java.lang.Runnable
            public final void run() {
                LensInfoDrawer.show$lambda$0(this.a, onFinishListener);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showBipaJurisdictionRestrictionView(@NotNull String tile, @NotNull String description, @NotNull String imageURL) {
        Function1<? super View, Unit> function1;
        Intrinsics.checkNotNullParameter(tile, "tile");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(imageURL, "imageURL");
        resetVisibilityViews();
        this.lensTitle.setText(tile);
        this.lensTitle.setContentDescription(m.d(getResources().getString(R.string.ar_plus_lens_title_accessibility), com.disney.wdpro.commons.repository.b.Companion.d(), new Object[]{tile}));
        this.lensDescription.setText(description);
        this.lensDescription.setContentDescription(description);
        shouldShowImageDescription(imageURL);
        hideTipsAndShareButtons();
        Function2<? super String, ? super String, Unit> function2 = this.analyticsListener;
        if (function2 != null) {
            function2.invoke("content/photopass/ARplus/Camera/Lens/Gated_BIPALocation", (Object) null);
        }
        View bottommostView = getBottommostView();
        if (bottommostView == null || (function1 = this.lastViewFocusedAccessibility) == null) {
            return;
        }
        function1.invoke(bottommostView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showGiveConsentView(@NotNull String text) {
        Function1<? super View, Unit> function1;
        Intrinsics.checkNotNullParameter(text, "text");
        resetVisibilityViews();
        this.lensTitle.setText(text);
        TextView textView = this.lensTitle;
        String str = String.format(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getResources().getString(R.string.ar_plus_lens_title_accessibility)), Arrays.copyOf(new Object[]{text}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setContentDescription(str);
        r.d(this.lensDescription, false, 0L, 3, (Object) null);
        this.lensInfoButton.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getContext().getString(R.string.ar_plus_lens_info_consent_button_text)));
        r.g(this.lensInfoButton, false, 0L, 3, (Object) null);
        this.lensInfoButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.infodrawer.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LensInfoDrawer.showGiveConsentView$lambda$0(this.a, view);
            }
        });
        hideTipsAndShareButtons();
        Function2<? super String, ? super String, Unit> function2 = this.analyticsListener;
        if (function2 != null) {
            function2.invoke("content/photopass/ARplus/Camera/Lens/Gated_ConsentRequired", (Object) null);
        }
        View bottommostView = getBottommostView();
        if (bottommostView == null || (function1 = this.lastViewFocusedAccessibility) == null) {
            return;
        }
        function1.invoke(bottommostView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showLensInfoView(@NotNull final ARPlusLensInfoDrawerUI uiData, final boolean showImage, final boolean shouldShowTipButton, final boolean shouldShowGateRestriction) {
        Function1<? super View, Unit> function1;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        post(new Runnable() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.infodrawer.g
            @Override // java.lang.Runnable
            public final void run() {
                LensInfoDrawer.showLensInfoView$lambda$0$0(showImage, this, uiData, shouldShowTipButton, shouldShowGateRestriction, uiData);
            }
        });
        View bottommostView = getBottommostView();
        if (bottommostView == null || (function1 = this.lastViewFocusedAccessibility) == null) {
            return;
        }
        function1.invoke(bottommostView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showUnderAgeView(@NotNull String text, @Nullable CBAffiliationTag affiliationTag) {
        Function1<? super View, Unit> function1;
        Intrinsics.checkNotNullParameter(text, "text");
        resetVisibilityViews();
        this.lensTitle.setText(text);
        this.lensTitle.setContentDescription(m.d(getResources().getString(R.string.ar_plus_lens_title_accessibility), com.disney.wdpro.commons.repository.b.Companion.d(), new Object[]{text}));
        r.d(this.lensDescription, false, 0L, 3, (Object) null);
        hideTipsAndShareButtons();
        if (affiliationTag != null) {
            showAffiliationDescription(affiliationTag);
        } else {
            r.d(this.lensAffiliationTagContainer, false, 0L, 3, (Object) null);
        }
        Function2<? super String, ? super String, Unit> function2 = this.analyticsListener;
        if (function2 != null) {
            function2.invoke("content/photopass/ARplus/Camera/Lens/Gated_Minor", (Object) null);
        }
        View bottommostView = getBottommostView();
        if (bottommostView == null || (function1 = this.lastViewFocusedAccessibility) == null) {
            return;
        }
        function1.invoke(bottommostView);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LensInfoDrawer(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public LensInfoDrawer(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        addView(LayoutInflater.from(context).inflate(R.layout.lens_info_drawer_layout, (ViewGroup) this, false));
        View viewFindViewById = findViewById(R.id.lens_info_image_description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.imageDescription = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.lens_info_close_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.closeButton = (ImageButton) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.lens_info_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.lensTitle = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.lens_info_description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.lensDescription = (TextView) viewFindViewById4;
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.lens_info_container_location);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.lensLocationContainer = constraintLayoutFindViewById;
        View viewFindViewById5 = findViewById(R.id.lens_info_location_description_first_line);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.lensLocationDescriptionFirstLine = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.lens_info_location_description_second_line);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.lensLocationDescriptionSecondLine = (TextView) viewFindViewById6;
        ConstraintLayout constraintLayoutFindViewById2 = findViewById(R.id.lens_info_container_affiliation_tag);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.lensAffiliationTagContainer = constraintLayoutFindViewById2;
        View viewFindViewById7 = findViewById(R.id.lens_info_affiliation_tag_image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.lensAffiliationTagIcon = (ImageView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.lens_info_affiliation_tag_first_line);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.lensAffiliationTagFirstLine = (TextView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.lens_info_affiliation_tag_second_line);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.lensAffiliationTagSecondLine = (TextView) viewFindViewById9;
        ConstraintLayout constraintLayoutFindViewById3 = findViewById(R.id.lens_info_container_subscription);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById3, "findViewById(...)");
        this.lensSubscriptionContainer = constraintLayoutFindViewById3;
        View viewFindViewById10 = findViewById(R.id.lens_info_subscription_image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.lensSubscriptionImage = (ImageView) viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.lens_info_subscription_description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.lensSubscriptionDescription = (TextView) viewFindViewById11;
        ConstraintLayout constraintLayoutFindViewById4 = findViewById(R.id.lens_info_button_tips);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById4, "findViewById(...)");
        this.tipButton = constraintLayoutFindViewById4;
        View viewFindViewById12 = findViewById(R.id.lens_info_icon_tips);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.tipButtonImage = (ImageView) viewFindViewById12;
        View viewFindViewById13 = findViewById(R.id.lens_info_tips_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.tipButtonText = (TextView) viewFindViewById13;
        ConstraintLayout constraintLayoutFindViewById5 = findViewById(R.id.lens_info_button_share);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById5, "findViewById(...)");
        this.shareButton = constraintLayoutFindViewById5;
        View viewFindViewById14 = findViewById(R.id.lens_info_icon_share);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.shareButtonImage = (ImageView) viewFindViewById14;
        View viewFindViewById15 = findViewById(R.id.lens_info_share_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.shareButtonText = (TextView) viewFindViewById15;
        View viewFindViewById16 = findViewById(R.id.lens_info_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.lensInfoButton = (Button) viewFindViewById16;
        ConstraintLayout constraintLayoutFindViewById6 = findViewById(R.id.lens_info_container);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById6, "findViewById(...)");
        this.lensInfoContainer = constraintLayoutFindViewById6;
        ConstraintLayout constraintLayoutFindViewById7 = findViewById(R.id.lens_info_parent_container);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById7, "findViewById(...)");
        this.parentContainer = constraintLayoutFindViewById7;
        View viewFindViewById17 = findViewById(R.id.bottom_space);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.bottomSpace = (Space) viewFindViewById17;
        BottomSheetBehavior<ConstraintLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(this.parentContainer);
        bottomSheetBehaviorFrom.setHideable(true);
        bottomSheetBehaviorFrom.setPeekHeight(0);
        bottomSheetBehaviorFrom.setState(4);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "apply(...)");
        this.bottomSheetBehavior = bottomSheetBehaviorFrom;
        setUpListeners();
        r0.o0(this.lensTitle, true);
    }

    public /* synthetic */ LensInfoDrawer(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
