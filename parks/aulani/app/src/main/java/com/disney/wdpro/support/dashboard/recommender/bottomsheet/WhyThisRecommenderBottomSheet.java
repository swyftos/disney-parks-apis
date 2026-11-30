package com.disney.wdpro.support.dashboard.recommender.bottomsheet;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.facility.model.FacilityWhyThis;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.util.ImageCallback;
import com.disney.wdpro.support.util.ImageUtils;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WhyThisRecommenderBottomSheet.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\fH\u0016J\u001e\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/support/dashboard/recommender/bottomsheet/WhyThisRecommenderBottomSheet;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "bottomSheetBehavior", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/view/View;", "bottomSheetView", "detailsModel", "Lcom/disney/wdpro/facility/model/FacilityWhyThis;", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "makeCustomOutline", "", "card", "Landroidx/cardview/widget/CardView;", "radius", "", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onStart", "setupAction", "vw", "Landroid/widget/TextView;", "cta", "Lcom/disney/wdpro/support/dashboard/CTA;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class WhyThisRecommenderBottomSheet extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private BottomSheetBehavior<View> bottomSheetBehavior;
    private View bottomSheetView;
    private FacilityWhyThis detailsModel;
    private ImageDefinition imageDefinition;

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: compiled from: WhyThisRecommenderBottomSheet.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/support/dashboard/recommender/bottomsheet/WhyThisRecommenderBottomSheet$Companion;", "", "()V", "showAsBottomSheet", "", "context", "Landroidx/fragment/app/FragmentActivity;", "detailsModel", "Lcom/disney/wdpro/facility/model/FacilityWhyThis;", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void showAsBottomSheet(FragmentActivity context, FacilityWhyThis detailsModel, ImageDefinition imageDefinition) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(detailsModel, "detailsModel");
            WhyThisRecommenderBottomSheet whyThisRecommenderBottomSheet = new WhyThisRecommenderBottomSheet();
            whyThisRecommenderBottomSheet.detailsModel = detailsModel;
            whyThisRecommenderBottomSheet.imageDefinition = imageDefinition;
            whyThisRecommenderBottomSheet.show(context.getSupportFragmentManager(), whyThisRecommenderBottomSheet.getTag());
        }
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Resources resources;
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        Dialog dialog = (BottomSheetDialog) dialogOnCreateDialog;
        BottomSheetBehavior<View> bottomSheetBehavior = null;
        View viewInflate = View.inflate(getContext(), R.layout.template_recommendar_why_this, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(context, R.layou…commendar_why_this, null)");
        this.bottomSheetView = viewInflate;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
            viewInflate = null;
        }
        dialog.setContentView(viewInflate);
        View view = this.bottomSheetView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
            view = null;
        }
        Object parent = view.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        BottomSheetBehavior<View> bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(bottomSheetView.parent as View)");
        this.bottomSheetBehavior = bottomSheetBehaviorFrom;
        if (bottomSheetBehaviorFrom == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBehavior");
            bottomSheetBehaviorFrom = null;
        }
        bottomSheetBehaviorFrom.setPeekHeight(-1);
        View view2 = this.bottomSheetView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
            view2 = null;
        }
        TextView textView = (TextView) view2.findViewById(R.id.title);
        FacilityWhyThis facilityWhyThis = this.detailsModel;
        if (facilityWhyThis == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsModel");
            facilityWhyThis = null;
        }
        textView.setText(facilityWhyThis.getTitle());
        View view3 = this.bottomSheetView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
            view3 = null;
        }
        TextView textView2 = (TextView) view3.findViewById(R.id.quoteTitle);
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
        Intrinsics.checkNotNullExpressionValue(bullets, "detailsModel.bullets");
        for (String str : bullets) {
            View viewInflate2 = View.inflate(getContext(), R.layout.template_recommendar_why_this_bullet, null);
            ((TextView) viewInflate2.findViewById(R.id.bullet_text)).setText(str);
            View view4 = this.bottomSheetView;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
                view4 = null;
            }
            ((LinearLayout) view4.findViewById(R.id.bullet_section)).addView(viewInflate2);
        }
        FacilityWhyThis facilityWhyThis4 = this.detailsModel;
        if (facilityWhyThis4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsModel");
            facilityWhyThis4 = null;
        }
        List quotes = facilityWhyThis4.getQuotes();
        Intrinsics.checkNotNullExpressionValue(quotes, "detailsModel.quotes");
        Iterator it = quotes.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            View viewInflate3 = View.inflate(getContext(), R.layout.template_recommendar_why_this_bullet, null);
            viewInflate3.findViewById(R.id.bullet).setVisibility(8);
            ((TextView) viewInflate3.findViewById(R.id.bullet_text)).setText(str2);
            View view5 = this.bottomSheetView;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
                view5 = null;
            }
            ((LinearLayout) view5.findViewById(R.id.quote_section)).addView(viewInflate3);
        }
        Context context = getContext();
        if (context != null && (resources = context.getResources()) != null) {
            View view6 = this.bottomSheetView;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
                view6 = null;
            }
            CardView cardView = (CardView) view6.findViewById(R.id.card_content);
            Intrinsics.checkNotNullExpressionValue(cardView, "bottomSheetView.card_content");
            makeCustomOutline(cardView, resources.getDimension(R.dimen.vertical_module_recommended_card_corner_size));
        }
        View view7 = this.bottomSheetView;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
            view7 = null;
        }
        LottieAnimationView lottieAnimationViewFindViewById = view7.findViewById(R.id.image_view);
        ImageDefinition imageDefinition = this.imageDefinition;
        if (imageDefinition != null) {
            Context context2 = lottieAnimationViewFindViewById.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            View view8 = this.bottomSheetView;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
                view8 = null;
            }
            LottieAnimationView lottieAnimationViewFindViewById2 = view8.findViewById(R.id.image_view);
            Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById2, "bottomSheetView.image_view");
            ImageUtils.loadImage$default(context2, lottieAnimationViewFindViewById2, imageDefinition, Integer.valueOf(R.drawable.card_placeholder), (Drawable) null, (ImageCallback) null, false, 112, (Object) null);
        }
        lottieAnimationViewFindViewById.setVisibility(this.imageDefinition != null ? 0 : 8);
        View view9 = this.bottomSheetView;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
            view9 = null;
        }
        Object parent2 = view9.getParent();
        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
        ((View) parent2).setBackgroundColor(0);
        BottomSheetBehavior<View> bottomSheetBehavior2 = this.bottomSheetBehavior;
        if (bottomSheetBehavior2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBehavior");
        } else {
            bottomSheetBehavior = bottomSheetBehavior2;
        }
        bottomSheetBehavior.setPeekHeight(-1);
        return dialog;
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

    public final void setupAction(TextView vw, final CTA cta, final ActionHandler actionHandler) {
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
        vw.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.support.dashboard.recommender.bottomsheet.WhyThisRecommenderBottomSheet.setupAction.2
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View v) {
                actionHandler.handleAction(cta.getAction(), cta.getAnalytics());
            }
        });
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
}
