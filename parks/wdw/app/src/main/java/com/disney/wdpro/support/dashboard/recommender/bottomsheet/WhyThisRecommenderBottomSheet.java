package com.disney.wdpro.support.dashboard.recommender.bottomsheet;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Outline;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.r;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.facility.flex.s;
import com.disney.wdpro.facility.model.FacilityWhyThis;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.views.n;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.a;
import com.google.android.material.bottomsheet.b;
import h80.d;
import h80.e;
import h80.g;
import h80.i;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p80.h;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J%\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u0003R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/disney/wdpro/support/dashboard/recommender/bottomsheet/WhyThisRecommenderBottomSheet;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "Landroidx/cardview/widget/CardView;", "card", "", "radius", "", "makeCustomOutline", "(Landroidx/cardview/widget/CardView;F)V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onStart", "Landroid/widget/TextView;", "vw", "Lcom/disney/wdpro/support/dashboard/CTA;", "cta", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "setupAction", "(Landroid/widget/TextView;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "onDestroyView", "Lcom/disney/wdpro/facility/model/FacilityWhyThis;", "detailsModel", "Lcom/disney/wdpro/facility/model/FacilityWhyThis;", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/view/View;", "bottomSheetBehavior", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Lp80/h;", "bottomSheetView", "Lp80/h;", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWhyThisRecommenderBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WhyThisRecommenderBottomSheet.kt\ncom/disney/wdpro/support/dashboard/recommender/bottomsheet/WhyThisRecommenderBottomSheet\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,150:1\n1869#2,2:151\n1869#2,2:153\n*S KotlinDebug\n*F\n+ 1 WhyThisRecommenderBottomSheet.kt\ncom/disney/wdpro/support/dashboard/recommender/bottomsheet/WhyThisRecommenderBottomSheet\n*L\n80#1:151,2\n86#1:153,2\n*E\n"})
public final class WhyThisRecommenderBottomSheet extends b {
    private BottomSheetBehavior<View> bottomSheetBehavior;

    @Nullable
    private h bottomSheetView;
    private FacilityWhyThis detailsModel;

    @Nullable
    private ImageDefinition imageDefinition;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/support/dashboard/recommender/bottomsheet/WhyThisRecommenderBottomSheet$Companion;", "", "<init>", "()V", "Landroidx/fragment/app/r;", "context", "Lcom/disney/wdpro/facility/model/FacilityWhyThis;", "detailsModel", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "imageDefinition", "", "showAsBottomSheet", "(Landroidx/fragment/app/r;Lcom/disney/wdpro/facility/model/FacilityWhyThis;Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void showAsBottomSheet(@NotNull r context, @NotNull FacilityWhyThis detailsModel, @Nullable ImageDefinition imageDefinition) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(detailsModel, "detailsModel");
            WhyThisRecommenderBottomSheet whyThisRecommenderBottomSheet = new WhyThisRecommenderBottomSheet();
            whyThisRecommenderBottomSheet.detailsModel = detailsModel;
            whyThisRecommenderBottomSheet.imageDefinition = imageDefinition;
            whyThisRecommenderBottomSheet.show(context.getSupportFragmentManager(), whyThisRecommenderBottomSheet.getTag());
        }

        private Companion() {
        }
    }

    private final void makeCustomOutline(CardView card, final float radius) {
        card.setOutlineProvider(new ViewOutlineProvider() { // from class: com.disney.wdpro.support.dashboard.recommender.bottomsheet.WhyThisRecommenderBottomSheet.makeCustomOutline.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                int width = view.getWidth();
                int height = view.getHeight();
                float f = radius;
                outline.setRoundRect(0, 0, width, height + ((int) f), f);
            }
        });
        card.setClipToOutline(true);
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Resources resources;
        a aVarOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(aVarOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        a aVar = aVarOnCreateDialog;
        h hVarC = h.c(LayoutInflater.from(requireContext()));
        this.bottomSheetView = hVarC;
        if (hVarC != null) {
            aVar.setContentView(hVarC.getRoot());
            Object parent = hVarC.getRoot().getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            BottomSheetBehavior<View> bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            this.bottomSheetBehavior = bottomSheetBehaviorFrom;
            BottomSheetBehavior<View> bottomSheetBehavior = null;
            if (bottomSheetBehaviorFrom == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBehavior");
                bottomSheetBehaviorFrom = null;
            }
            bottomSheetBehaviorFrom.setPeekHeight(-1);
            TextView textView = hVarC.title;
            FacilityWhyThis facilityWhyThis = this.detailsModel;
            if (facilityWhyThis == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailsModel");
                facilityWhyThis = null;
            }
            textView.setText(facilityWhyThis.getTitle());
            TextView textView2 = hVarC.quoteTitle;
            FacilityWhyThis facilityWhyThis2 = this.detailsModel;
            if (facilityWhyThis2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailsModel");
                facilityWhyThis2 = null;
            }
            textView2.setText(facilityWhyThis2.getQuotesTitle());
            FacilityWhyThis facilityWhyThis3 = this.detailsModel;
            if (facilityWhyThis3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailsModel");
                facilityWhyThis3 = null;
            }
            List<String> bullets = facilityWhyThis3.getBullets();
            Intrinsics.checkNotNullExpressionValue(bullets, "getBullets(...)");
            for (String str : bullets) {
                View viewInflate = View.inflate(getContext(), i.template_recommendar_why_this_bullet, null);
                ((TextView) viewInflate.findViewById(g.bullet_text)).setText(str);
                hVarC.bulletSection.addView(viewInflate);
            }
            FacilityWhyThis facilityWhyThis4 = this.detailsModel;
            if (facilityWhyThis4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailsModel");
                facilityWhyThis4 = null;
            }
            List quotes = facilityWhyThis4.getQuotes();
            Intrinsics.checkNotNullExpressionValue(quotes, "getQuotes(...)");
            Iterator it = quotes.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str2 = (String) it.next();
                View viewInflate2 = View.inflate(getContext(), i.template_recommendar_why_this_bullet, null);
                ((ImageView) viewInflate2.findViewById(g.bullet)).setVisibility(8);
                ((TextView) viewInflate2.findViewById(g.bullet_text)).setText(str2);
                hVarC.quoteSection.addView(viewInflate2);
            }
            Context context = getContext();
            if (context != null && (resources = context.getResources()) != null) {
                CardView cardView = hVarC.cardContent;
                Intrinsics.checkNotNullExpressionValue(cardView, "cardContent");
                makeCustomOutline(cardView, resources.getDimension(d.vertical_module_recommended_card_corner_size));
            }
            LottieAnimationView lottieAnimationView = hVarC.imageView;
            ImageDefinition imageDefinition = this.imageDefinition;
            if (imageDefinition != null) {
                Context context2 = lottieAnimationView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                LottieAnimationView lottieAnimationView2 = hVarC.imageView;
                Intrinsics.checkNotNullExpressionValue(lottieAnimationView2, "imageView");
                s.j(context2, lottieAnimationView2, imageDefinition, Integer.valueOf(e.card_placeholder), null, null, false, 112, null);
            }
            lottieAnimationView.setVisibility(this.imageDefinition != null ? 0 : 8);
            Object parent2 = hVarC.getRoot().getParent();
            Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
            ((View) parent2).setBackgroundColor(0);
            BottomSheetBehavior<View> bottomSheetBehavior2 = this.bottomSheetBehavior;
            if (bottomSheetBehavior2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBehavior");
            } else {
                bottomSheetBehavior = bottomSheetBehavior2;
            }
            bottomSheetBehavior.setPeekHeight(-1);
        }
        return aVar;
    }

    public void onDestroyView() {
        super/*androidx.fragment.app.l*/.onDestroyView();
        this.bottomSheetView = null;
    }

    public void onStart() {
        super.onStart();
        BottomSheetBehavior<View> bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBehavior");
            bottomSheetBehavior = null;
        }
        bottomSheetBehavior.setState(3);
    }

    public final void setupAction(@NotNull TextView vw, @NotNull final CTA cta, @NotNull final ActionHandler actionHandler) {
        int i;
        Intrinsics.checkNotNullParameter(vw, "vw");
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        if (cta.getText().getText().length() > 0) {
            vw.setText(cta.getText().getText());
            i = 0;
        } else {
            i = 8;
        }
        vw.setVisibility(i);
        vw.setOnClickListener(new n() { // from class: com.disney.wdpro.support.dashboard.recommender.bottomsheet.WhyThisRecommenderBottomSheet.setupAction.2
            @Override // com.disney.wdpro.support.views.n
            public void onDebouncedClick(View v) {
                actionHandler.handleAction(cta.getAction(), cta.getAnalytics());
            }
        });
    }
}
