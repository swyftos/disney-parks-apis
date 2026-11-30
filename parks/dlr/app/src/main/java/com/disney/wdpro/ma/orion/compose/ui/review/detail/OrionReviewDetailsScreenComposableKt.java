package com.disney.wdpro.ma.orion.compose.ui.review.detail;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.ui.graphics.x1;
import c1.h1;
import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MAErrorBannerComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.common.loader.OrionVistaLoaderComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.common.model.OrionTwoButtonDialogModel;
import com.disney.wdpro.ma.orion.compose.ui.review.alert_dialog.OfferExpiredDialogKt;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.alert_dialog.MACloseDialogComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.alert_dialog.MACloseDialogConfig;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.alert_dialog.ShowCloseDialog;
import com.disney.wdpro.ma.orion.compose.ui.review.model.OrionReviewDetailsItem;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import d0.w0;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a!\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0018\u001a\u00020\u00022\n\b\u0001\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0018\u0010\u0004\"\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrionReviewDetailsScreenState;", "state", "", "OrionReviewDetailsScreenComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrionReviewDetailsScreenState;Ln1/m;I)V", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState;", "uiState", "OrionReviewDetailsUiComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState;Ln1/m;I)V", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailBannerState;", "bannerState", "OrionReviewBannerComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailBannerState;Ln1/m;I)V", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDialogState;", "dialogState", "OrionReviewDialogComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDialogState;Ln1/m;I)V", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState$OrderDetailsFetched;", "ReviewOrderDetailsFetchedComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState$OrderDetailsFetched;Ln1/m;I)V", "Landroidx/compose/ui/e;", "modifier", "ReviewOrderDetailsScrollableContentComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState$OrderDetailsFetched;Ln1/m;II)V", "Preview_ReviewDetailsComposable", "", "LOADER_TAG", "Ljava/lang/String;", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionReviewDetailsScreenComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionReviewDetailsScreenComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/review/detail/OrionReviewDetailsScreenComposableKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,432:1\n70#2:433\n67#2,9:434\n77#2:473\n80#3,6:443\n87#3,3:458\n90#3,2:467\n94#3:472\n80#3,6:512\n87#3,3:527\n90#3,2:536\n94#3:541\n391#4,9:449\n400#4,3:469\n391#4,9:518\n400#4,3:538\n4360#5,6:461\n4360#5,6:530\n113#6:474\n113#6:475\n113#6:482\n113#6:483\n113#6:484\n113#6:485\n113#6:492\n113#6:493\n113#6:494\n113#6:495\n1282#7,6:476\n1282#7,6:486\n1282#7,6:496\n1282#7,6:543\n87#8:502\n84#8,9:503\n94#8:542\n168#9,13:549\n*S KotlinDebug\n*F\n+ 1 OrionReviewDetailsScreenComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/review/detail/OrionReviewDetailsScreenComposableKt\n*L\n165#1:433\n165#1:434,9\n165#1:473\n165#1:443,6\n165#1:458,3\n165#1:467,2\n165#1:472\n357#1:512,6\n357#1:527,3\n357#1:536,2\n357#1:541\n165#1:449,9\n165#1:469,3\n357#1:518,9\n357#1:538,3\n165#1:461,6\n357#1:530,6\n208#1:474\n209#1:475\n224#1:482\n235#1:483\n270#1:484\n271#1:485\n286#1:492\n298#1:493\n335#1:494\n336#1:495\n212#1:476,6\n274#1:486,6\n339#1:496,6\n379#1:543,6\n357#1:502\n357#1:503,9\n357#1:542\n380#1:549,13\n*E\n"})
public final class OrionReviewDetailsScreenComposableKt {

    @NotNull
    private static final String LOADER_TAG = "OrionReviewDetailsLoader";

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void OrionReviewBannerComposable(@Nullable final ReviewDetailBannerState reviewDetailBannerState, @Nullable n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        n1.m mVarA = mVar.A(846073511);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? mVarA.changed(reviewDetailBannerState) : mVarA.P(reviewDetailBannerState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(846073511, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.review.detail.OrionReviewBannerComposable (OrionReviewDetailsScreenComposable.kt:175)");
            }
            if (reviewDetailBannerState == null) {
                mVarA.s(-1786988312);
            } else {
                mVarA.s(-1786988311);
                if (reviewDetailBannerState instanceof ReviewDetailBannerState.InteractiveBanner) {
                    mVarA.s(-1684413672);
                    ReviewDetailBannerState.InteractiveBanner interactiveBanner = (ReviewDetailBannerState.InteractiveBanner) reviewDetailBannerState;
                    MAErrorBannerComposableKt.MAErrorBannerComposable(interactiveBanner.getErrorBannerConfig(), interactiveBanner.getErrorBannerConfig().getScreenContentInteractive() ? i3.A(androidx.compose.ui.e.a, b2.e.a.a(), false, 2, (Object) null) : androidx.compose.ui.e.a, mVarA, MABannerConfig.$stable, 0);
                    mVarA.q();
                } else {
                    if (!Intrinsics.areEqual(reviewDetailBannerState, ReviewDetailBannerState.NoBanner.INSTANCE)) {
                        mVarA.s(-1162715986);
                        mVarA.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA.s(-1684024095);
                    mVarA.q();
                }
            }
            mVarA.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.q
                public final Object invoke(Object obj, Object obj2) {
                    return OrionReviewDetailsScreenComposableKt.OrionReviewBannerComposable$lambda$1(reviewDetailBannerState, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit OrionReviewBannerComposable$lambda$1(ReviewDetailBannerState reviewDetailBannerState, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        OrionReviewBannerComposable(reviewDetailBannerState, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void OrionReviewDetailsScreenComposable(@Nullable final OrionReviewDetailsScreenState orionReviewDetailsScreenState, @Nullable n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        n1.m mVarA = mVar.A(-786967361);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? mVarA.changed(orionReviewDetailsScreenState) : mVarA.P(orionReviewDetailsScreenState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-786967361, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.review.detail.OrionReviewDetailsScreenComposable (OrionReviewDetailsScreenComposable.kt:127)");
            }
            if (orionReviewDetailsScreenState == null) {
                mVarA.s(1681918250);
            } else {
                mVarA.s(1681918251);
                OrionReviewDetailsUiComposable(orionReviewDetailsScreenState.getUiState(), mVarA, 0);
                OrionReviewDialogComposable(orionReviewDetailsScreenState.getDialogState(), mVarA, 0);
            }
            mVarA.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.s
                public final Object invoke(Object obj, Object obj2) {
                    return OrionReviewDetailsScreenComposableKt.OrionReviewDetailsScreenComposable$lambda$1(orionReviewDetailsScreenState, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit OrionReviewDetailsScreenComposable$lambda$1(OrionReviewDetailsScreenState orionReviewDetailsScreenState, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        OrionReviewDetailsScreenComposable(orionReviewDetailsScreenState, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void OrionReviewDetailsUiComposable(final ReviewDetailsUiState reviewDetailsUiState, n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        n1.m mVarA = mVar.A(1406635868);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(reviewDetailsUiState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1406635868, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.review.detail.OrionReviewDetailsUiComposable (OrionReviewDetailsScreenComposable.kt:135)");
            }
            if (reviewDetailsUiState == null) {
                mVarA.s(-906641994);
            } else {
                mVarA.s(-906641993);
                if (reviewDetailsUiState instanceof ReviewDetailsUiState.Loading) {
                    mVarA.s(-1320977953);
                    OrionVistaLoaderComposableKt.OrionVistaLoaderComposable(LOADER_TAG, "OrionReviewDetailsScreenComposable", null, ((ReviewDetailsUiState.Loading) reviewDetailsUiState).getText(), null, null, null, null, mVarA, 54, 244);
                    mVarA = mVarA;
                    mVarA.q();
                } else if (reviewDetailsUiState instanceof ReviewDetailsUiState.OrderDetailsFetched) {
                    mVarA.s(-1320711074);
                    ReviewOrderDetailsFetchedComposable((ReviewDetailsUiState.OrderDetailsFetched) reviewDetailsUiState, mVarA, i2 & 14);
                    mVarA.q();
                } else if (reviewDetailsUiState instanceof ReviewDetailsUiState.EmptyBasket) {
                    mVarA.s(-1320593460);
                    ReviewDetailsUiState.EmptyBasket emptyBasket = (ReviewDetailsUiState.EmptyBasket) reviewDetailsUiState;
                    ReviewDetailEmptyStateComposablesKt.MAReviewDetailEmptyStateComposable(null, new MAReviewDetailEmptyState(emptyBasket.getStateDescription(), emptyBasket.getAssetType(), emptyBasket.getDockedCtaModel().getData()), emptyBasket.getDockedCtaModel().getCtaAction(), mVarA, 0, 1);
                    mVarA.q();
                } else if (reviewDetailsUiState instanceof ReviewDetailsUiState.OrderItemRemovalError) {
                    mVarA.s(-1320120028);
                    OrionOrderItemRemovalErrorComposableKt.OrionOrderItemRemovalErrorComposable(null, ((ReviewDetailsUiState.OrderItemRemovalError) reviewDetailsUiState).getModel(), mVarA, 0, 1);
                    mVarA.q();
                } else {
                    if (!Intrinsics.areEqual(reviewDetailsUiState, ReviewDetailsUiState.NoContentToDisplay.INSTANCE)) {
                        mVarA.s(-1012443853);
                        mVarA.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA.s(-1319950799);
                    androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null);
                    x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
                    int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
                    n1.i0 i0VarF = mVarA.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarD);
                    z2.g.a aVar = z2.g.k0;
                    Function0 function0A = aVar.a();
                    if (mVarA.B() == null) {
                        n1.h.d();
                    }
                    mVarA.k();
                    if (mVarA.z()) {
                        mVarA.T(function0A);
                    } else {
                        mVarA.g();
                    }
                    n1.m mVarA2 = z4.a(mVarA);
                    z4.b(mVarA2, d0VarI, aVar.e());
                    z4.b(mVarA2, i0VarF, aVar.g());
                    Function2 function2B = aVar.b();
                    if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                        mVarA2.G(Integer.valueOf(iHashCode));
                        mVarA2.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA2, eVarE, aVar.f());
                    androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                    mVarA.i();
                    mVarA.q();
                }
            }
            mVarA.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.r
                public final Object invoke(Object obj, Object obj2) {
                    return OrionReviewDetailsScreenComposableKt.OrionReviewDetailsUiComposable$lambda$1(reviewDetailsUiState, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit OrionReviewDetailsUiComposable$lambda$1(ReviewDetailsUiState reviewDetailsUiState, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        OrionReviewDetailsUiComposable(reviewDetailsUiState, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void OrionReviewDialogComposable(final ReviewDetailsDialogState reviewDetailsDialogState, n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        n1.m mVarA = mVar.A(1021103392);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? mVarA.changed(reviewDetailsDialogState) : mVarA.P(reviewDetailsDialogState) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1021103392, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.review.detail.OrionReviewDialogComposable (OrionReviewDetailsScreenComposable.kt:196)");
            }
            if (reviewDetailsDialogState == null) {
                mVarA.s(-1561883010);
                mVarA.q();
                mVar2 = mVarA;
            } else {
                mVarA.s(-1561883009);
                if (Intrinsics.areEqual(reviewDetailsDialogState, ReviewDetailsDialogState.NoDialog.INSTANCE)) {
                    mVarA.s(51380921);
                    mVarA.q();
                    mVar2 = mVarA;
                } else if (reviewDetailsDialogState instanceof ReviewDetailsDialogState.RemoveProductDialog) {
                    mVarA.s(51579259);
                    ReviewDetailsDialogState.RemoveProductDialog removeProductDialog = (ReviewDetailsDialogState.RemoveProductDialog) reviewDetailsDialogState;
                    OrionTwoButtonDialogModel dialogModel = removeProductDialog.getDialogModel();
                    long jD = androidx.compose.ui.graphics.k0.d(4280630102L);
                    androidx.compose.ui.e eVarI = i3.i(i3.w(androidx.compose.ui.e.a, x3.h.h(258)), x3.h.h(181));
                    Object objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.t
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN);
                    }
                    androidx.compose.ui.e eVarJ = androidx.compose.foundation.z.j(eVarI, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN, 14, (Object) null);
                    TextWithAccessibility title = dialogModel.getTitle();
                    u3.j.a aVar = u3.j.b;
                    int iA = aVar.a();
                    MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
                    float f = 16;
                    MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(title, iA, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 18, jD, (n3.m) null, 27, 8, (Object) null), new MAPadding(x3.h.h(f), x3.h.h(f), x3.h.h(f), x3.h.h(f), (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
                    float f2 = 12;
                    MATextStyleConfig mATextStyleConfig2 = new MATextStyleConfig(dialogModel.getDescription(), aVar.a(), MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, jD, (n3.m) null, 24, 8, (Object) null), new MAPadding(0.0f, 0.0f, x3.h.h(f2), x3.h.h(f2), 3, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
                    TextWithAccessibility text = dialogModel.getLeftButton().getText();
                    int iA2 = aVar.a();
                    MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.BLACK_900;
                    MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
                    MACloseDialogComposableKt.MACloseDialogComposable(eVarJ, new MACloseDialogConfig(mATextStyleConfig, mATextStyleConfig2, new MATextStyleConfig(text, iA2, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), (MAPadding) null, 8, (DefaultConstructorMarker) null), new MATextStyleConfig(dialogModel.getRightButton().getText(), aVar.a(), MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getOrange().getColor700-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), (MAPadding) null, 8, (DefaultConstructorMarker) null), new ShowCloseDialog(true), removeProductDialog.getOnDismissListener(), removeProductDialog.getOnBackListener(), dialogModel.getLeftButton().getListener(), dialogModel.getRightButton().getListener(), null, 512, null), mVarA, MATextStyleConfig.$stable << 3, 0);
                    mVarA.q();
                    mVar2 = mVarA;
                } else if (reviewDetailsDialogState instanceof ReviewDetailsDialogState.CloseDialog) {
                    mVarA.s(54965730);
                    ReviewDetailsDialogState.CloseDialog closeDialog = (ReviewDetailsDialogState.CloseDialog) reviewDetailsDialogState;
                    OrionTwoButtonDialogModel dialogModel2 = closeDialog.getDialogModel();
                    androidx.compose.ui.e eVarI2 = i3.i(i3.w(androidx.compose.ui.e.a, x3.h.h(258)), x3.h.h(181));
                    Object objN2 = mVarA.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.u
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN2);
                    }
                    androidx.compose.ui.e eVarJ2 = androidx.compose.foundation.z.j(eVarI2, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN2, 14, (Object) null);
                    TextWithAccessibility title2 = dialogModel2.getTitle();
                    u3.j.a aVar2 = u3.j.b;
                    int iA3 = aVar2.a();
                    MAHyperionTypography.Companion companion2 = MAHyperionTypography.Companion;
                    MAHyperionTypography.HyperionFontWeight hyperionFontWeight2 = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
                    MAHyperionColors mAHyperionColors2 = MAHyperionColors.INSTANCE;
                    float f3 = 16;
                    MATextStyleConfig mATextStyleConfig3 = new MATextStyleConfig(title2, iA3, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion2, hyperionFontWeight2, 18, mAHyperionColors2.getSlate().getColor900-0d7_KjU(), (n3.m) null, 27, 8, (Object) null), new MAPadding(x3.h.h(f3), x3.h.h(f3), x3.h.h(f3), x3.h.h(f3), (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
                    float f4 = 12;
                    mVar2 = mVarA;
                    MATextStyleConfig mATextStyleConfig4 = new MATextStyleConfig(dialogModel2.getDescription(), aVar2.a(), MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion2, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, mAHyperionColors2.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), new MAPadding(0.0f, 0.0f, x3.h.h(f4), x3.h.h(f4), 3, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
                    TextWithAccessibility text2 = dialogModel2.getLeftButton().getText();
                    int iA4 = aVar2.a();
                    MAHyperionTypography.HyperionFontWeight hyperionFontWeight3 = MAHyperionTypography.HyperionFontWeight.BLACK_900;
                    MACloseDialogComposableKt.MACloseDialogComposable(eVarJ2, new MACloseDialogConfig(mATextStyleConfig3, mATextStyleConfig4, new MATextStyleConfig(text2, iA4, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion2, hyperionFontWeight3, 16, mAHyperionColors2.getBlue().getColor700-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), (MAPadding) null, 8, (DefaultConstructorMarker) null), new MATextStyleConfig(dialogModel2.getRightButton().getText(), aVar2.a(), MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion2, hyperionFontWeight3, 16, mAHyperionColors2.getOrange().getColor700-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), (MAPadding) null, 8, (DefaultConstructorMarker) null), new ShowCloseDialog(true), closeDialog.getOnDismissListener(), closeDialog.getOnBackListener(), dialogModel2.getLeftButton().getListener(), dialogModel2.getRightButton().getListener(), null, 512, null), mVar2, MATextStyleConfig.$stable << 3, 0);
                    mVar2.q();
                } else {
                    mVar2 = mVarA;
                    if (reviewDetailsDialogState instanceof ReviewDetailsDialogState.OfferExpiredDialog) {
                        mVar2.s(58263293);
                        ReviewDetailsDialogState.OfferExpiredDialog offerExpiredDialog = (ReviewDetailsDialogState.OfferExpiredDialog) reviewDetailsDialogState;
                        offerExpiredDialog.getDialogModel();
                        androidx.compose.ui.e eVarI3 = i3.i(i3.w(androidx.compose.ui.e.a, x3.h.h(258)), x3.h.h(181));
                        Object objN3 = mVar2.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.v
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVar2.G(objN3);
                        }
                        OfferExpiredDialogKt.ExperienceExpiredDialog(androidx.compose.foundation.z.j(eVarI3, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 14, (Object) null), offerExpiredDialog.getDialogModel(), mVar2, 0, 0);
                        mVar2.q();
                    } else {
                        mVar2.s(58765648);
                        mVar2.q();
                    }
                }
                mVar2.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.w
                public final Object invoke(Object obj, Object obj2) {
                    return OrionReviewDetailsScreenComposableKt.OrionReviewDialogComposable$lambda$1(reviewDetailsDialogState, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionReviewDialogComposable$lambda$1(ReviewDetailsDialogState reviewDetailsDialogState, int i, n1.m mVar, int i2) {
        OrionReviewDialogComposable(reviewDetailsDialogState, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void Preview_ReviewDetailsComposable(@Nullable final OrionReviewDetailsScreenState orionReviewDetailsScreenState, @Nullable n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        n1.m mVarA = mVar.A(-443704199);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? mVarA.changed(orionReviewDetailsScreenState) : mVarA.P(orionReviewDetailsScreenState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-443704199, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.review.detail.Preview_ReviewDetailsComposable (OrionReviewDetailsScreenComposable.kt:426)");
            }
            OrionReviewDetailsScreenComposable(orionReviewDetailsScreenState, mVarA, i2 & 14);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.z
                public final Object invoke(Object obj, Object obj2) {
                    return OrionReviewDetailsScreenComposableKt.Preview_ReviewDetailsComposable$lambda$0(orionReviewDetailsScreenState, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit Preview_ReviewDetailsComposable$lambda$0(OrionReviewDetailsScreenState orionReviewDetailsScreenState, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        Preview_ReviewDetailsComposable(orionReviewDetailsScreenState, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void ReviewOrderDetailsFetchedComposable(final ReviewDetailsUiState.OrderDetailsFetched orderDetailsFetched, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(884265722);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(orderDetailsFetched) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(884265722, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewOrderDetailsFetchedComposable (OrionReviewDetailsScreenComposable.kt:355)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarF = i3.f(aVar, 0.0f, 1, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarF);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            ReviewOrderDetailsScrollableContentComposable(androidx.compose.foundation.layout.f0.c(androidx.compose.foundation.layout.g0.a, aVar, 1.0f, false, 2, (Object) null), orderDetailsFetched, mVarA, (i2 << 3) & 112, 0);
            ReviewDetailCTAComposableKt.MAReviewDetailCTAComposable(null, orderDetailsFetched.getDockedCtaModel().getData(), orderDetailsFetched.getDockedCtaModel().getCtaAction(), mVarA, 0, 1);
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.a0
                public final Object invoke(Object obj, Object obj2) {
                    return OrionReviewDetailsScreenComposableKt.ReviewOrderDetailsFetchedComposable$lambda$1(orderDetailsFetched, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewOrderDetailsFetchedComposable$lambda$1(ReviewDetailsUiState.OrderDetailsFetched orderDetailsFetched, int i, n1.m mVar, int i2) {
        ReviewOrderDetailsFetchedComposable(orderDetailsFetched, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void ReviewOrderDetailsScrollableContentComposable(androidx.compose.ui.e eVar, final ReviewDetailsUiState.OrderDetailsFetched orderDetailsFetched, n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        final androidx.compose.ui.e eVar3;
        n1.m mVarA = mVar.A(-1713097200);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(orderDetailsFetched) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-1713097200, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewOrderDetailsScrollableContentComposable (OrionReviewDetailsScreenComposable.kt:375)");
            }
            boolean zP = mVarA.P(orderDetailsFetched);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.x
                    public final Object invoke(Object obj) {
                        return OrionReviewDetailsScreenComposableKt.ReviewOrderDetailsScrollableContentComposable$lambda$0$0(orderDetailsFetched, (LazyListScope) obj);
                    }
                };
                mVarA.G(objN);
            }
            LazyDslKt.LazyColumn(eVar3, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN, mVarA, i3 & 14, 510);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.y
                public final Object invoke(Object obj, Object obj2) {
                    return OrionReviewDetailsScreenComposableKt.ReviewOrderDetailsScrollableContentComposable$lambda$1(eVar3, orderDetailsFetched, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewOrderDetailsScrollableContentComposable$lambda$0$0(ReviewDetailsUiState.OrderDetailsFetched orderDetailsFetched, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        final List<OrionReviewDetailsItem> scrollableItems = orderDetailsFetched.getScrollableItems();
        final OrionReviewDetailsScreenComposableKt$ReviewOrderDetailsScrollableContentComposable$lambda$0$0$$inlined$items$default$1 orionReviewDetailsScreenComposableKt$ReviewOrderDetailsScrollableContentComposable$lambda$0$0$$inlined$items$default$1 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.OrionReviewDetailsScreenComposableKt$ReviewOrderDetailsScrollableContentComposable$lambda$0$0$$inlined$items$default$1
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m332invoke(OrionReviewDetailsItem orionReviewDetailsItem) {
                return null;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m332invoke((OrionReviewDetailsItem) obj);
            }
        };
        lazyListScope.items(scrollableItems.size(), (Function1) null, new Function1<Integer, Object>() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.OrionReviewDetailsScreenComposableKt$ReviewOrderDetailsScrollableContentComposable$lambda$0$0$$inlined$items$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final Object invoke(int i) {
                return orionReviewDetailsScreenComposableKt$ReviewOrderDetailsScrollableContentComposable$lambda$0$0$$inlined$items$default$1.invoke(scrollableItems.get(i));
            }
        }, v1.v.c(802480018, true, new Function4<i0.h, Integer, n1.m, Integer, Unit>() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.OrionReviewDetailsScreenComposableKt$ReviewOrderDetailsScrollableContentComposable$lambda$0$0$$inlined$items$default$4
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) throws NoWhenBranchMatchedException {
                invoke((i0.h) obj, ((Number) obj2).intValue(), (n1.m) obj3, ((Number) obj4).intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void invoke(i0.h hVar, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
                int i3;
                if ((i2 & 6) == 0) {
                    i3 = (mVar.changed(hVar) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= mVar.w(i) ? 32 : 16;
                }
                if (!mVar.e((i3 & 147) != 146, i3 & 1)) {
                    mVar.n();
                    return;
                }
                if (n1.w.P()) {
                    n1.w.Y(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                OrionReviewDetailsItem orionReviewDetailsItem = (OrionReviewDetailsItem) scrollableItems.get(i);
                mVar.s(781732414);
                if (orionReviewDetailsItem instanceof OrionReviewDetailsItem.OrderItem) {
                    mVar.s(781752749);
                    OrionReviewDetailsItem.OrderItem orderItem = (OrionReviewDetailsItem.OrderItem) orionReviewDetailsItem;
                    if (orderItem.getData().getWarningMessage() != null) {
                        mVar.s(781799590);
                        androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                        x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar, 0);
                        int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
                        n1.i0 i0VarF = mVar.f();
                        androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar);
                        z2.g.a aVar2 = z2.g.k0;
                        Function0 function0A = aVar2.a();
                        if (mVar.B() == null) {
                            n1.h.d();
                        }
                        mVar.k();
                        if (mVar.z()) {
                            mVar.T(function0A);
                        } else {
                            mVar.g();
                        }
                        n1.m mVarA = z4.a(mVar);
                        z4.b(mVarA, d0VarA, aVar2.e());
                        z4.b(mVarA, i0VarF, aVar2.g());
                        Function2 function2B = aVar2.b();
                        if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE, aVar2.f());
                        androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                        MAReviewDetailProductsDisplayComposableKt.MAReviewDetailProductsDisplayComposable(null, orderItem.getData(), orderItem.getImportantDetailsClickHandler(), orderItem.getRemoveClickHandler(), mVar, 0, 1);
                        ReviewDetailIconWithTextComposableKt.ReviewDetailIconWithTextComposable(orderItem.getData().getWarningMessage(), mVar, 0);
                        mVar.i();
                        mVar.q();
                    } else {
                        mVar.s(782289390);
                        MAReviewDetailProductsDisplayComposableKt.MAReviewDetailProductsDisplayComposable(null, orderItem.getData(), orderItem.getImportantDetailsClickHandler(), orderItem.getRemoveClickHandler(), mVar, 0, 1);
                        mVar.q();
                    }
                    mVar.q();
                } else if (orionReviewDetailsItem instanceof OrionReviewDetailsItem.SubtotalItem) {
                    mVar.s(782657608);
                    ReviewSubTotalComposableKt.ReviewSubTotalComposable(((OrionReviewDetailsItem.SubtotalItem) orionReviewDetailsItem).getData(), mVar, 0);
                    mVar.q();
                } else if (orionReviewDetailsItem instanceof OrionReviewDetailsItem.Divider) {
                    mVar.s(782795806);
                    OrionReviewDetailsItem.Divider divider = (OrionReviewDetailsItem.Divider) orionReviewDetailsItem;
                    h1.b(p2.q(androidx.compose.ui.e.a, divider.getPadding().getStart-D9Ej5fM(), divider.getPadding().getTop-D9Ej5fM(), divider.getPadding().getEnd-D9Ej5fM(), divider.getPadding().getBottom-D9Ej5fM()), MAHyperionColors.INSTANCE.getCoolGrey().getColor300-0d7_KjU(), x3.h.h(1), 0.0f, mVar, 384, 8);
                    mVar.q();
                } else {
                    if (!(orionReviewDetailsItem instanceof OrionReviewDetailsItem.Spacer)) {
                        mVar.s(-1637350811);
                        mVar.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVar.s(783288799);
                    l3.a(i3.r(androidx.compose.ui.e.a, ((OrionReviewDetailsItem.Spacer) orionReviewDetailsItem).m340getWidthD9Ej5fM()), mVar, 0);
                    mVar.q();
                }
                mVar.q();
                if (n1.w.P()) {
                    n1.w.X();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewOrderDetailsScrollableContentComposable$lambda$1(androidx.compose.ui.e eVar, ReviewDetailsUiState.OrderDetailsFetched orderDetailsFetched, int i, int i2, n1.m mVar, int i3) {
        ReviewOrderDetailsScrollableContentComposable(eVar, orderDetailsFetched, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
