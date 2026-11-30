package com.disney.wdpro.facilityui.fragments.maplist.adapters;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.coroutines.MMEConstants;
import com.disney.wdpro.facilityui.h2;
import com.disney.wdpro.facilityui.k2;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.widget.CircleImageView;
import com.google.common.base.y;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import so.MapPinCTA;
import so.MapPinInfoModelDescriptionItem;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f¢\u0006\u0004\b\u000e\u0010\u000fJ=\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001fR$\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010#R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010#R\u0014\u0010,\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010#R\u0014\u0010-\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010#R\u0016\u0010.\u001a\u0004\u0018\u00010!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010#R\u0016\u0010/\u001a\u0004\u0018\u00010!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010#R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00103\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010#R\u0014\u00104\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010#¨\u00065"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/w;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "", "isDisplayingForStack", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/o$a;", "imageDownloadListener", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "downloadImages", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;ZLcom/disney/wdpro/facilityui/fragments/maplist/adapters/o$a;Ljava/util/HashSet;)V", "view", "Lso/l;", "cta", "isClickEnabled", "", "visibilityOnNull", "", "l", "(Landroid/view/View;Lso/l;Lcom/disney/wdpro/support/dashboard/ActionHandler;ZI)V", "Lso/r;", MMEConstants.ML_MODEL, "i", "(Lso/r;)V", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Z", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/o$a;", "Ljava/util/HashSet;", "Landroid/widget/TextView;", "txtTitle", "Landroid/widget/TextView;", "txtSubTitle", "Landroid/view/ViewGroup;", "container", "Landroid/view/ViewGroup;", "Lcom/disney/wdpro/support/widget/CircleImageView;", "imgThumbnail", "Lcom/disney/wdpro/support/widget/CircleImageView;", "defaultImage", "imgHeader", "txtHeader", "txtSecondaryButton", "txtPrimaryButton", "Landroid/widget/LinearLayout;", "descriptionContainer", "Landroid/widget/LinearLayout;", "alertIconView", "alertTextView", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderMapViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderMapViewHolder.kt\ncom/disney/wdpro/facilityui/fragments/maplist/adapters/RecommenderMapViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n1915#2,2:220\n1#3:222\n*S KotlinDebug\n*F\n+ 1 RecommenderMapViewHolder.kt\ncom/disney/wdpro/facilityui/fragments/maplist/adapters/RecommenderMapViewHolder\n*L\n74#1:220,2\n*E\n"})
public final class w extends RecyclerView.g0 {

    @Nullable
    private final ActionHandler actionHandler;

    @NotNull
    private final TextView alertIconView;

    @NotNull
    private final TextView alertTextView;

    @NotNull
    private final ViewGroup container;

    @NotNull
    private final TextView defaultImage;

    @NotNull
    private final LinearLayout descriptionContainer;

    @NotNull
    private final HashSet<String> downloadImages;

    @Nullable
    private final o.a imageDownloadListener;

    @NotNull
    private final TextView imgHeader;

    @NotNull
    private final CircleImageView imgThumbnail;
    private final boolean isDisplayingForStack;

    @NotNull
    private final TextView txtHeader;

    @Nullable
    private final TextView txtPrimaryButton;

    @Nullable
    private final TextView txtSecondaryButton;

    @NotNull
    private final TextView txtSubTitle;

    @NotNull
    private final TextView txtTitle;

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/facilityui/fragments/maplist/adapters/w$a", "Lcom/squareup/picasso/Callback;", "", "onSuccess", "()V", "Ljava/lang/Exception;", "exception", "onError", "(Ljava/lang/Exception;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRecommenderMapViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderMapViewHolder.kt\ncom/disney/wdpro/facilityui/fragments/maplist/adapters/RecommenderMapViewHolder$onBindView$1$8\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n1#2:220\n*E\n"})
    public static final class a implements Callback {
        final /* synthetic */ so.r $this_apply;

        a(so.r rVar) {
            this.$this_apply = rVar;
        }

        public void onError(Exception exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
        }

        public void onSuccess() {
            String imageRef;
            w.this.defaultImage.setVisibility(8);
            w.this.imgThumbnail.setVisibility(0);
            if (w.this.imageDownloadListener != null) {
                HashSet hashSet = w.this.downloadImages;
                ImageDefinition primaryImage = this.$this_apply.getPrimaryImage();
                if (CollectionsKt.contains(hashSet, primaryImage != null ? primaryImage.getImageRef() : null)) {
                    return;
                }
                ImageDefinition primaryImage2 = this.$this_apply.getPrimaryImage();
                if (primaryImage2 != null && (imageRef = primaryImage2.getImageRef()) != null) {
                    w.this.downloadImages.add(imageRef);
                }
                w.this.imageDownloadListener.a();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/facilityui/fragments/maplist/adapters/w$b", "Lcom/disney/wdpro/support/views/n;", "Landroid/view/View;", "v", "", "onDebouncedClick", "(Landroid/view/View;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends com.disney.wdpro.support.views.n {
        final /* synthetic */ ActionHandler $actionHandler;
        final /* synthetic */ MapPinCTA $cta;

        b(ActionHandler actionHandler, MapPinCTA mapPinCTA) {
            this.$actionHandler = actionHandler;
            this.$cta = mapPinCTA;
        }

        public void onDebouncedClick(View v) {
            this.$actionHandler.handleAction(this.$cta.getAction(), this.$cta.e());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(@NotNull View view, @Nullable ActionHandler actionHandler, boolean z, @Nullable o.a aVar, @NotNull HashSet<String> hashSet) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(hashSet, "downloadImages");
        this.actionHandler = actionHandler;
        this.isDisplayingForStack = z;
        this.imageDownloadListener = aVar;
        this.downloadImages = hashSet;
        View viewFindViewById = view.findViewById(k2.txt_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.txtTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(k2.txt_subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.txtSubTitle = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(k2.container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.container = (ViewGroup) viewFindViewById3;
        CircleImageView circleImageViewFindViewById = view.findViewById(k2.image);
        Intrinsics.checkNotNullExpressionValue(circleImageViewFindViewById, "findViewById(...)");
        this.imgThumbnail = circleImageViewFindViewById;
        View viewFindViewById4 = view.findViewById(k2.default_image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.defaultImage = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(k2.img_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.imgHeader = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(k2.txt_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.txtHeader = (TextView) viewFindViewById6;
        this.txtSecondaryButton = (TextView) view.findViewById(k2.btn_secondary_action);
        this.txtPrimaryButton = (TextView) view.findViewById(k2.btn_primary_action);
        View viewFindViewById7 = view.findViewById(k2.lin_description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.descriptionContainer = (LinearLayout) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(k2.alert_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.alertIconView = (TextView) viewFindViewById8;
        View viewFindViewById9 = view.findViewById(k2.alert_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.alertTextView = (TextView) viewFindViewById9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j(w wVar, so.r rVar, View view, MotionEvent motionEvent) {
        ActionHandler actionHandler;
        if (motionEvent.getActionMasked() == 1 && (actionHandler = wVar.actionHandler) != null) {
            MapPinCTA primaryCta = rVar.getPrimaryCta();
            Action action = primaryCta != null ? primaryCta.getAction() : null;
            Intrinsics.checkNotNull(action);
            MapPinCTA primaryCta2 = rVar.getPrimaryCta();
            actionHandler.handleAction(action, primaryCta2 != null ? primaryCta2.e() : null);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(w wVar, so.r rVar, View view, MotionEvent motionEvent) {
        ActionHandler actionHandler;
        if (motionEvent.getActionMasked() == 1 && (actionHandler = wVar.actionHandler) != null) {
            MapPinCTA secondaryCta = rVar.getSecondaryCta();
            Action action = secondaryCta != null ? secondaryCta.getAction() : null;
            Intrinsics.checkNotNull(action);
            actionHandler.handleAction(action, rVar.getSecondaryCta().e());
        }
        return true;
    }

    private final void l(View view, MapPinCTA cta, ActionHandler actionHandler, boolean isClickEnabled, int visibilityOnNull) {
        if (cta == null) {
            view.setVisibility(visibilityOnNull);
            return;
        }
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            com.disney.wdpro.support.extensions.a.g(textView, cta.getLabel(), 0, 2, (Object) null);
            textView.setCompoundDrawablesWithIntrinsicBounds(cta.getIconLeft() != null ? androidx.core.content.a.getDrawable(textView.getContext(), cta.getIconLeft().intValue()) : null, (Drawable) null, cta.getIconRight() != null ? androidx.core.content.a.getDrawable(textView.getContext(), cta.getIconRight().intValue()) : null, (Drawable) null);
        }
        if (isClickEnabled) {
            view.setOnClickListener(new b(actionHandler, cta));
        }
    }

    static /* synthetic */ void m(w wVar, View view, MapPinCTA mapPinCTA, ActionHandler actionHandler, boolean z, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            i = 8;
        }
        wVar.l(view, mapPinCTA, actionHandler, z2, i);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void i(@NotNull final so.r model) {
        TextView textView;
        ActionHandler actionHandler;
        ActionHandler actionHandler2;
        Intrinsics.checkNotNullParameter(model, MMEConstants.ML_MODEL);
        com.disney.wdpro.support.extensions.a.g(this.txtHeader, model.getHeaderText(), 0, 2, (Object) null);
        com.disney.wdpro.support.extensions.a.c(this.imgHeader, model.getHeaderIcon(), (String) null, (String) null, 6, (Object) null);
        com.disney.wdpro.support.extensions.a.g(this.txtTitle, model.getTitle(), 0, 2, (Object) null);
        com.disney.wdpro.support.extensions.a.g(this.txtSubTitle, model.getSubTitle(), 0, 2, (Object) null);
        com.disney.wdpro.support.extensions.a.c(this.alertIconView, model.getAlertIcon(), (String) null, (String) null, 6, (Object) null);
        com.disney.wdpro.support.extensions.a.g(this.alertTextView, model.getAlertText(), 0, 2, (Object) null);
        com.disney.wdpro.support.extensions.a.c(this.defaultImage, model.getPrimaryPlaceholderImage(), model.getPrimaryPlaceholderImageBackgroundColor(), (String) null, 4, (Object) null);
        this.descriptionContainer.removeAllViews();
        List<MapPinInfoModelDescriptionItem> listF = model.f();
        if (listF != null) {
            for (MapPinInfoModelDescriptionItem mapPinInfoModelDescriptionItem : listF) {
                View viewInflate = LayoutInflater.from(((RecyclerView.g0) this).itemView.getContext()).inflate(h80.i.template_recommender_description_part, (ViewGroup) this.descriptionContainer, false);
                TextView textView2 = (TextView) viewInflate.findViewById(k2.recommender_description_title);
                Intrinsics.checkNotNull(textView2);
                com.disney.wdpro.support.extensions.a.f(textView2, mapPinInfoModelDescriptionItem.getTitle(), 0, 2, (Object) null);
                TextView textView3 = (TextView) viewInflate.findViewById(k2.recommender_description_subtitle);
                Intrinsics.checkNotNull(textView3);
                com.disney.wdpro.support.extensions.a.f(textView3, mapPinInfoModelDescriptionItem.getSubTitle(), 0, 2, (Object) null);
                this.descriptionContainer.addView(viewInflate);
            }
            this.descriptionContainer.setVisibility(0);
        }
        TextView textView4 = this.txtPrimaryButton;
        if (textView4 != null && (actionHandler2 = this.actionHandler) != null) {
            m(this, textView4, model.getPrimaryCta(), actionHandler2, false, 0, 24, null);
        }
        TextView textView5 = this.txtPrimaryButton;
        if (textView5 != null) {
            textView5.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.facilityui.fragments.maplist.adapters.u
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return w.j(this.a, model, view, motionEvent);
                }
            });
        }
        TextView textView6 = this.txtSecondaryButton;
        if (textView6 != null && (actionHandler = this.actionHandler) != null) {
            m(this, textView6, model.getSecondaryCta(), actionHandler, false, 0, 24, null);
        }
        TextView textView7 = this.txtSecondaryButton;
        if (textView7 != null) {
            textView7.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.facilityui.fragments.maplist.adapters.v
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return w.k(this.a, model, view, motionEvent);
                }
            });
        }
        TextView textView8 = this.txtPrimaryButton;
        if (textView8 == null || textView8.getVisibility() != 8) {
            TextView textView9 = this.txtPrimaryButton;
            if (textView9 != null && textView9.getVisibility() == 0) {
                TextView textView10 = this.txtSecondaryButton;
                if (textView10 == null || textView10.getVisibility() != 8) {
                    TextView textView11 = this.txtPrimaryButton;
                    ViewGroup.LayoutParams layoutParams = textView11.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    Resources resources = textView11.getContext().getResources();
                    ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = (int) (((int) resources.getDimension(h2.margin_mid_xxlarge)) / resources.getDisplayMetrics().density);
                } else {
                    ViewGroup.LayoutParams layoutParams2 = this.txtPrimaryButton.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = 0;
                }
                TextView textView12 = this.txtSecondaryButton;
                if (textView12 != null) {
                    ViewGroup.LayoutParams layoutParams3 = textView12.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    Resources resources2 = textView12.getContext().getResources();
                    ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = (int) (((int) resources2.getDimension(h2.margin_mid_xxlarge)) / resources2.getDisplayMetrics().density);
                }
            }
        } else {
            TextView textView13 = this.txtSecondaryButton;
            ViewGroup.LayoutParams layoutParams4 = textView13 != null ? textView13.getLayoutParams() : null;
            Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin = 0;
        }
        ConstraintLayout constraintLayoutFindViewById = ((RecyclerView.g0) this).itemView.findViewById(k2.container);
        TextView textView14 = this.txtPrimaryButton;
        ViewGroup.LayoutParams layoutParams5 = textView14 != null ? textView14.getLayoutParams() : null;
        ConstraintLayout.b bVar = layoutParams5 instanceof ConstraintLayout.b ? (ConstraintLayout.b) layoutParams5 : null;
        TextView textView15 = this.txtSecondaryButton;
        ViewGroup.LayoutParams layoutParams6 = textView15 != null ? textView15.getLayoutParams() : null;
        ConstraintLayout.b bVar2 = layoutParams6 instanceof ConstraintLayout.b ? (ConstraintLayout.b) layoutParams6 : null;
        TextView textView16 = this.txtPrimaryButton;
        float f = (textView16 == null || textView16.getVisibility() != 0 || (textView = this.txtSecondaryButton) == null || textView.getVisibility() != 0) ? 1.0f : 0.5f;
        if (bVar != null) {
            bVar.V = f;
        }
        TextView textView17 = this.txtPrimaryButton;
        if (textView17 != null) {
            textView17.setLayoutParams(bVar);
        }
        if (bVar2 != null) {
            bVar2.V = f;
        }
        TextView textView18 = this.txtSecondaryButton;
        if (textView18 != null) {
            textView18.setLayoutParams(bVar2);
        }
        constraintLayoutFindViewById.requestLayout();
        if (this.isDisplayingForStack && this.actionHandler != null) {
            View view = ((RecyclerView.g0) this).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            Lazy<MapPinCTA> lazyA = model.a();
            m(this, view, lazyA != null ? (MapPinCTA) lazyA.getValue() : null, this.actionHandler, false, 0, 8, null);
        }
        ImageDefinition primaryImage = model.getPrimaryImage();
        if (!y.b(primaryImage != null ? primaryImage.getImageRef() : null)) {
            Picasso picasso = Picasso.get();
            ImageDefinition primaryImage2 = model.getPrimaryImage();
            String imageRef = primaryImage2 != null ? primaryImage2.getImageRef() : null;
            Intrinsics.checkNotNull(imageRef);
            picasso.load(imageRef).into(this.imgThumbnail, new a(model));
        }
        if (this.isDisplayingForStack) {
            this.container.setBackground(null);
            ViewGroup viewGroup = this.container;
            viewGroup.setPadding(viewGroup.getPaddingTop(), this.container.getPaddingTop(), this.container.getPaddingTop(), this.container.getPaddingTop());
        }
    }
}
