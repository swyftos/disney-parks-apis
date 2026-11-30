package com.disney.wdpro.photopasslib.ui.cells.storybookbanner;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.photopass.services.dto.CBCustomizableText;
import com.disney.wdpro.photopass.services.dto.CBCustomizableTextStyle;
import com.disney.wdpro.photopass.services.dto.CBGalleryBanner;
import com.disney.wdpro.photopass.services.dto.CBLinkedText;
import com.disney.wdpro.photopass.services.dto.CBMedia;
import com.disney.wdpro.photopass.services.dto.CBNavigationType;
import com.disney.wdpro.photopass.services.dto.CBPhotoPassStyle;
import com.disney.wdpro.photopass.services.dto.CBStyleableCTA;
import com.disney.wdpro.photopasscommons.ext.j;
import com.disney.wdpro.photopasscommons.ext.n;
import com.disney.wdpro.photopasscommons.ext.r;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.databinding.RowGalleryBannerBinding;
import com.disney.wdpro.photopasslib.ui.extentions.UIKt;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\f*\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\u001bJ\u0017\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)¨\u0006*"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/cells/storybookbanner/GalleryBannerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/photopasslib/databinding/RowGalleryBannerBinding;", "binding", "Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/e;", "galleryBannerClickListener", "<init>", "(Lcom/disney/wdpro/photopasslib/databinding/RowGalleryBannerBinding;Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/e;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "constraintLayout", "", "targetViewID", "", "position", "", "setViewConstraints", "(Landroidx/constraintlayout/widget/ConstraintLayout;ILjava/lang/String;)V", "", "hasCta", "ctaPosition", "hasDescription", "descriptionPosition", "positionBannerContent", "(ZLjava/lang/String;ZLjava/lang/String;)V", "measuredDescriptionHeight", "(Ljava/lang/String;)I", "horizontalZone", "(Ljava/lang/String;)Ljava/lang/String;", "Landroidx/constraintlayout/widget/c;", "constraintSet", "applyConstraintPosition", "(Landroidx/constraintlayout/widget/c;ILjava/lang/String;)V", "getHorizontalMarginForText", "()I", "colorFromDoc", "getColor", "Lcom/disney/wdpro/photopasslib/ui/cells/storybookbanner/GalleryBanner;", "galleryBanner", "bind", "(Lcom/disney/wdpro/photopasslib/ui/cells/storybookbanner/GalleryBanner;)V", "Lcom/disney/wdpro/photopasslib/databinding/RowGalleryBannerBinding;", "Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/e;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGalleryBannerViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryBannerViewHolder.kt\ncom/disney/wdpro/photopasslib/ui/cells/storybookbanner/GalleryBannerViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,434:1\n1869#2,2:435\n1869#2,2:437\n1869#2,2:439\n*S KotlinDebug\n*F\n+ 1 GalleryBannerViewHolder.kt\ncom/disney/wdpro/photopasslib/ui/cells/storybookbanner/GalleryBannerViewHolder\n*L\n100#1:435,2\n138#1:437,2\n167#1:439,2\n*E\n"})
public final class GalleryBannerViewHolder extends RecyclerView.g0 {
    public static final int $stable = 8;

    @NotNull
    private final RowGalleryBannerBinding binding;

    @Nullable
    private final com.disney.wdpro.photopasscommons.ext.ui.universaladapter.e galleryBannerClickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GalleryBannerViewHolder(@NotNull RowGalleryBannerBinding rowGalleryBannerBinding, @Nullable com.disney.wdpro.photopasscommons.ext.ui.universaladapter.e eVar) {
        super(rowGalleryBannerBinding.getRoot());
        Intrinsics.checkNotNullParameter(rowGalleryBannerBinding, "binding");
        this.binding = rowGalleryBannerBinding;
        this.galleryBannerClickListener = eVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void applyConstraintPosition(androidx.constraintlayout.widget.c constraintSet, int targetViewID, String position) {
        if (position != null) {
            switch (position.hashCode()) {
                case -1682792238:
                    if (position.equals("bottomLeft")) {
                        constraintSet.s(targetViewID, 4, this.binding.guidelineBottom.getId(), 3);
                        constraintSet.s(targetViewID, 6, this.binding.guidelineLeft.getId(), 7);
                        break;
                    }
                    break;
                case -1140120836:
                    if (position.equals("topLeft")) {
                        constraintSet.s(targetViewID, 3, this.binding.guidelineTop.getId(), 4);
                        constraintSet.s(targetViewID, 6, this.binding.guidelineLeft.getId(), 7);
                        constraintSet.t(targetViewID, 7, this.binding.guidelineRight.getId(), 6, getHorizontalMarginForText());
                        break;
                    }
                    break;
                case -978346553:
                    if (position.equals("topRight")) {
                        constraintSet.s(targetViewID, 3, this.binding.guidelineTop.getId(), 4);
                        constraintSet.t(targetViewID, 6, this.binding.guidelineLeft.getId(), 7, getHorizontalMarginForText());
                        constraintSet.s(targetViewID, 7, this.binding.guidelineRight.getId(), 6);
                        break;
                    }
                    break;
                case -696883702:
                    if (position.equals("topCenter")) {
                        constraintSet.s(targetViewID, 4, this.binding.guidelineHorizontalCenter.getId(), 3);
                        constraintSet.s(targetViewID, 6, this.binding.guidelineLeft.getId(), 7);
                        constraintSet.s(targetViewID, 7, this.binding.guidelineRight.getId(), 6);
                    }
                    break;
                case -621290831:
                    if (position.equals("bottomRight")) {
                        constraintSet.s(targetViewID, 4, this.binding.guidelineBottom.getId(), 3);
                        constraintSet.s(targetViewID, 7, this.binding.guidelineRight.getId(), 6);
                        break;
                    }
                    break;
                case 1781909088:
                    if (position.equals("bottomCenter")) {
                        constraintSet.s(targetViewID, 3, this.binding.guidelineHorizontalCenter.getId(), 4);
                        constraintSet.s(targetViewID, 6, this.binding.guidelineLeft.getId(), 7);
                        constraintSet.s(targetViewID, 7, this.binding.guidelineRight.getId(), 6);
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0$0(GalleryBannerViewHolder galleryBannerViewHolder, CBGalleryBanner cBGalleryBanner, String str) {
        String text;
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.p(galleryBannerViewHolder.binding.getRoot());
        int id = galleryBannerViewHolder.binding.tvTitle.getId();
        CBCustomizableText title = cBGalleryBanner.getTitle();
        galleryBannerViewHolder.applyConstraintPosition(cVar, id, title != null ? title.getPosition() : null);
        CBCustomizableText description = cBGalleryBanner.getDescription();
        if (description != null && (text = description.getText()) != null && text.length() > 0 && StringsKt.contains$default(str, "\n", false, 2, (Object) null)) {
            cVar.a0(galleryBannerViewHolder.binding.guidelineHorizontalCenter.getId(), 0.55f);
        }
        cVar.i(galleryBannerViewHolder.binding.getRoot());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0$4$0(GalleryBannerViewHolder galleryBannerViewHolder, CBStyleableCTA cBStyleableCTA, View view) {
        com.disney.wdpro.photopasscommons.ext.ui.universaladapter.e eVar = galleryBannerViewHolder.galleryBannerClickListener;
        if (eVar != null) {
            String type = cBStyleableCTA.getType();
            if (type == null) {
                type = "";
            }
            String navigateTo = cBStyleableCTA.getNavigateTo();
            eVar.onCtaClicked(type, navigateTo != null ? navigateTo : "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0$5(GalleryBannerViewHolder galleryBannerViewHolder, String str, String str2, View view) {
        com.disney.wdpro.photopasscommons.ext.ui.universaladapter.e eVar = galleryBannerViewHolder.galleryBannerClickListener;
        if (eVar != null) {
            eVar.onCellClicked(str, str2);
        }
    }

    private final String getColor(String colorFromDoc) {
        if (StringsKt.startsWith$default(colorFromDoc, "#", false, 2, (Object) null)) {
            return colorFromDoc;
        }
        return "#" + colorFromDoc;
    }

    private final int getHorizontalMarginForText() {
        return (int) ((((RecyclerView.g0) this).itemView.getWidth() - (((RecyclerView.g0) this).itemView.getResources().getDimension(R.dimen.pp_gallery_banner_guideline_horizontal_margin) * 2)) / 3);
    }

    private final String horizontalZone(String str) {
        String strRemovePrefix;
        if (str == null || (strRemovePrefix = StringsKt.removePrefix(str, "top")) == null) {
            return null;
        }
        return StringsKt.removePrefix(strRemovePrefix, "bottom");
    }

    private final int measuredDescriptionHeight(String descriptionPosition) {
        this.binding.tvDescription.measure(View.MeasureSpec.makeMeasureSpec(RangesKt.coerceAtLeast((((RecyclerView.g0) this).itemView.getWidth() - (((RecyclerView.g0) this).itemView.getResources().getDimensionPixelSize(R.dimen.pp_gallery_banner_guideline_horizontal_margin) * 2)) - ((Intrinsics.areEqual(descriptionPosition, "topLeft") || Intrinsics.areEqual(descriptionPosition, "topRight")) ? getHorizontalMarginForText() : 0), 0), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        return this.binding.tvDescription.getMeasuredHeight();
    }

    private final void positionBannerContent(final boolean hasCta, final String ctaPosition, final boolean hasDescription, final String descriptionPosition) {
        if (hasCta || hasDescription) {
            ((RecyclerView.g0) this).itemView.post(new Runnable() { // from class: com.disney.wdpro.photopasslib.ui.cells.storybookbanner.e
                @Override // java.lang.Runnable
                public final void run() {
                    GalleryBannerViewHolder.positionBannerContent$lambda$0(this.a, hasCta, ctaPosition, hasDescription, descriptionPosition);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void positionBannerContent$lambda$0(GalleryBannerViewHolder galleryBannerViewHolder, boolean z, String str, boolean z2, String str2) {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.p(galleryBannerViewHolder.binding.getRoot());
        int dimensionPixelSize = ((RecyclerView.g0) galleryBannerViewHolder).itemView.getResources().getDimensionPixelSize(R.dimen.pp_gallery_banner_guideline_vertically_margin);
        cVar.Y(galleryBannerViewHolder.binding.guidelineTop.getId(), dimensionPixelSize);
        cVar.Z(galleryBannerViewHolder.binding.guidelineBottom.getId(), dimensionPixelSize);
        if (z) {
            galleryBannerViewHolder.applyConstraintPosition(cVar, galleryBannerViewHolder.binding.btnGalleryBanner.getId(), str);
            if (str != null && StringsKt.startsWith$default(str, "bottom", false, 2, (Object) null)) {
                cVar.n(galleryBannerViewHolder.binding.btnGalleryBanner.getId(), 3);
            }
        }
        if (z2) {
            int iMeasuredDescriptionHeight = galleryBannerViewHolder.measuredDescriptionHeight(str2);
            int height = ((RecyclerView.g0) galleryBannerViewHolder).itemView.getHeight() - (dimensionPixelSize * 2);
            if (iMeasuredDescriptionHeight > height) {
                int iCoerceAtLeast = RangesKt.coerceAtLeast(dimensionPixelSize - ((iMeasuredDescriptionHeight - height) / 2), ((RecyclerView.g0) galleryBannerViewHolder).itemView.getResources().getDimensionPixelSize(R.dimen.pp_gallery_banner_guideline_vertically_margin_min));
                cVar.Y(galleryBannerViewHolder.binding.guidelineTop.getId(), iCoerceAtLeast);
                cVar.Z(galleryBannerViewHolder.binding.guidelineBottom.getId(), iCoerceAtLeast);
            }
            if (z && str != null && StringsKt.startsWith$default(str, "bottom", false, 2, (Object) null) && Intrinsics.areEqual(galleryBannerViewHolder.horizontalZone(str), galleryBannerViewHolder.horizontalZone(str2))) {
                int dimensionPixelSize2 = ((RecyclerView.g0) galleryBannerViewHolder).itemView.getResources().getDimensionPixelSize(R.dimen.pp_gallery_banner_cta_top_spacing);
                if (iMeasuredDescriptionHeight + dimensionPixelSize + dimensionPixelSize2 > (((RecyclerView.g0) galleryBannerViewHolder).itemView.getHeight() - dimensionPixelSize) - ((RecyclerView.g0) galleryBannerViewHolder).itemView.getResources().getDimensionPixelSize(R.dimen.pp_gallery_banner_cta_height)) {
                    cVar.n(galleryBannerViewHolder.binding.btnGalleryBanner.getId(), 4);
                    cVar.t(galleryBannerViewHolder.binding.btnGalleryBanner.getId(), 3, galleryBannerViewHolder.binding.tvDescription.getId(), 4, dimensionPixelSize2);
                }
            }
        }
        cVar.i(galleryBannerViewHolder.binding.getRoot());
    }

    private final void setViewConstraints(final ConstraintLayout constraintLayout, final int targetViewID, final String position) {
        ((RecyclerView.g0) this).itemView.post(new Runnable() { // from class: com.disney.wdpro.photopasslib.ui.cells.storybookbanner.d
            @Override // java.lang.Runnable
            public final void run() {
                GalleryBannerViewHolder.setViewConstraints$lambda$0(constraintLayout, this, targetViewID, position);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setViewConstraints$lambda$0(ConstraintLayout constraintLayout, GalleryBannerViewHolder galleryBannerViewHolder, int i, String str) {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.p(constraintLayout);
        galleryBannerViewHolder.applyConstraintPosition(cVar, i, str);
        cVar.i(constraintLayout);
    }

    @SuppressLint({"ResourceType"})
    public final void bind(@NotNull GalleryBanner galleryBanner) {
        boolean z;
        boolean z2;
        String title;
        String type;
        String string;
        boolean z3;
        List<CBLinkedText> linkedTexts;
        List<CBPhotoPassStyle> styled;
        Float size;
        String string2;
        List<CBPhotoPassStyle> styled2;
        Float size2;
        CBMedia backgroundImage;
        String src;
        String src2;
        Intrinsics.checkNotNullParameter(galleryBanner, "galleryBanner");
        final CBGalleryBanner data = galleryBanner.getData();
        CBMedia backgroundImage2 = data.getBackgroundImage();
        if ((backgroundImage2 != null ? backgroundImage2.getSrc() : null) == null || (backgroundImage = data.getBackgroundImage()) == null || (src = backgroundImage.getSrc()) == null || src.length() <= 0) {
            this.binding.ivBackground.setBackgroundColor(androidx.core.content.a.getColor(((RecyclerView.g0) this).itemView.getContext(), R.color.pp_gallery_banner_default_background));
        } else {
            ImageView imageView = this.binding.ivBackground;
            Intrinsics.checkNotNullExpressionValue(imageView, "ivBackground");
            CBMedia backgroundImage3 = data.getBackgroundImage();
            if (backgroundImage3 == null || (src2 = backgroundImage3.getSrc()) == null) {
                src2 = "";
            }
            j.b(imageView, src2, R.drawable.pp_storybook_banner_bg_placeholder, 0, 4, (Object) null);
        }
        CBCustomizableText title2 = data.getTitle();
        final String text = title2 != null ? title2.getText() : null;
        if (text == null || text.length() <= 0) {
            TextView textView = this.binding.tvTitle;
            Intrinsics.checkNotNullExpressionValue(textView, "tvTitle");
            r.d(textView, false, 0L, 3, (Object) null);
        } else {
            TextView textView2 = this.binding.tvTitle;
            Intrinsics.checkNotNullExpressionValue(textView2, "tvTitle");
            r.g(textView2, false, 0L, 3, (Object) null);
            this.binding.tvTitle.setText(text);
            TextView textView3 = this.binding.tvTitle;
            CBCustomizableText title3 = data.getTitle();
            if (title3 == null || (string2 = title3.getHex()) == null) {
                string2 = ((RecyclerView.g0) this).itemView.getContext().getString(R.color.pp_gallery_banner_default_text_color);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            textView3.setTextColor(Color.parseColor(getColor(string2)));
            TextView textView4 = this.binding.tvTitle;
            CBCustomizableText title4 = data.getTitle();
            textView4.setTextSize(2, (title4 == null || (size2 = title4.getSize()) == null) ? this.binding.tvTitle.getTextSize() : size2.floatValue());
            TextView textView5 = this.binding.tvTitle;
            Typeface typeface = textView5.getTypeface();
            CBCustomizableTextStyle.Companion companion = CBCustomizableTextStyle.Companion;
            CBCustomizableText title5 = data.getTitle();
            textView5.setTypeface(typeface, companion.getStyle(title5 != null ? title5.getStyle() : null));
            TextView textView6 = this.binding.tvTitle;
            CBCustomizableText title6 = data.getTitle();
            textView6.setGravity(UIKt.getGravityFromDoc(title6 != null ? title6.getAlignment() : null));
            ((RecyclerView.g0) this).itemView.post(new Runnable() { // from class: com.disney.wdpro.photopasslib.ui.cells.storybookbanner.a
                @Override // java.lang.Runnable
                public final void run() {
                    GalleryBannerViewHolder.bind$lambda$0$0(this.a, data, text);
                }
            });
            SpannableString spannableString = new SpannableString(text);
            CBCustomizableText title7 = data.getTitle();
            if (title7 != null && (styled2 = title7.getStyled()) != null) {
                for (CBPhotoPassStyle cBPhotoPassStyle : styled2) {
                    Pair pairA = n.a(text, cBPhotoPassStyle.getText());
                    int iIntValue = ((Number) pairA.component1()).intValue();
                    int iIntValue2 = ((Number) pairA.component2()).intValue();
                    if (iIntValue != -1 && iIntValue2 != -1) {
                        spannableString.setSpan(new StyleSpan(CBCustomizableTextStyle.Companion.getStyle(cBPhotoPassStyle.getStyle())), iIntValue, iIntValue2, 33);
                        Float size3 = cBPhotoPassStyle.getSize();
                        spannableString.setSpan(new AbsoluteSizeSpan((int) (size3 != null ? size3.floatValue() : this.binding.tvTitle.getTextSize()), true), iIntValue, iIntValue2, 33);
                    }
                }
            }
        }
        CBCustomizableText description = data.getDescription();
        String text2 = description != null ? description.getText() : null;
        if (text2 == null || text2.length() <= 0) {
            TextView textView7 = this.binding.tvDescription;
            Intrinsics.checkNotNullExpressionValue(textView7, "tvDescription");
            r.d(textView7, false, 0L, 3, (Object) null);
        } else {
            TextView textView8 = this.binding.tvDescription;
            Intrinsics.checkNotNullExpressionValue(textView8, "tvDescription");
            r.g(textView8, false, 0L, 3, (Object) null);
            this.binding.tvDescription.setText(text2);
            TextView textView9 = this.binding.tvDescription;
            CBCustomizableText description2 = data.getDescription();
            if (description2 == null || (string = description2.getHex()) == null) {
                string = ((RecyclerView.g0) this).itemView.getContext().getString(R.color.pp_gallery_banner_default_text_color);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            textView9.setTextColor(Color.parseColor(getColor(string)));
            TextView textView10 = this.binding.tvDescription;
            CBCustomizableText description3 = data.getDescription();
            textView10.setTextSize(2, (description3 == null || (size = description3.getSize()) == null) ? this.binding.tvDescription.getTextSize() : size.floatValue());
            TextView textView11 = this.binding.tvDescription;
            Typeface typeface2 = textView11.getTypeface();
            CBCustomizableTextStyle.Companion companion2 = CBCustomizableTextStyle.Companion;
            CBCustomizableText description4 = data.getDescription();
            textView11.setTypeface(typeface2, companion2.getStyle(description4 != null ? description4.getStyle() : null));
            TextView textView12 = this.binding.tvDescription;
            CBCustomizableText description5 = data.getDescription();
            textView12.setGravity(UIKt.getGravityFromDoc(description5 != null ? description5.getAlignment() : null));
            ConstraintLayout root = this.binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            int id = this.binding.tvDescription.getId();
            CBCustomizableText description6 = data.getDescription();
            setViewConstraints(root, id, description6 != null ? description6.getPosition() : null);
            SpannableString spannableString2 = new SpannableString(text2);
            CBCustomizableText description7 = data.getDescription();
            if (description7 != null && (styled = description7.getStyled()) != null) {
                for (CBPhotoPassStyle cBPhotoPassStyle2 : styled) {
                    Pair pairA2 = n.a(text2, cBPhotoPassStyle2.getText());
                    int iIntValue3 = ((Number) pairA2.component1()).intValue();
                    int iIntValue4 = ((Number) pairA2.component2()).intValue();
                    if (iIntValue3 != -1 && iIntValue4 != -1) {
                        spannableString2.setSpan(new StyleSpan(CBCustomizableTextStyle.Companion.getStyle(cBPhotoPassStyle2.getStyle())), iIntValue3, iIntValue4, 33);
                        Float size4 = cBPhotoPassStyle2.getSize();
                        spannableString2.setSpan(new AbsoluteSizeSpan((int) (size4 != null ? size4.floatValue() : this.binding.tvDescription.getTextSize()), true), iIntValue3, iIntValue4, 33);
                    }
                }
            }
            CBCustomizableText description8 = data.getDescription();
            if (description8 == null || (linkedTexts = description8.getLinkedTexts()) == null) {
                z3 = false;
            } else {
                z3 = false;
                for (CBLinkedText cBLinkedText : linkedTexts) {
                    String text3 = cBLinkedText.getText();
                    final String navigateTo = cBLinkedText.getNavigateTo();
                    if (text3 != null && text3.length() != 0 && navigateTo != null && navigateTo.length() != 0 && Intrinsics.areEqual(cBLinkedText.getType(), CBNavigationType.URL.getValue())) {
                        Pair pairA3 = n.a(text2, text3);
                        int iIntValue5 = ((Number) pairA3.component1()).intValue();
                        int iIntValue6 = ((Number) pairA3.component2()).intValue();
                        if (iIntValue5 != -1 && iIntValue6 != -1) {
                            spannableString2.setSpan(new UnderlineSpan(), iIntValue5, iIntValue6, 33);
                            spannableString2.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.photopasslib.ui.cells.storybookbanner.GalleryBannerViewHolder$bind$1$4$1
                                @Override // android.text.style.ClickableSpan
                                public void onClick(View view) {
                                    Intrinsics.checkNotNullParameter(view, "view");
                                    com.disney.wdpro.photopasscommons.ext.ui.universaladapter.e eVar = this.this$0.galleryBannerClickListener;
                                    if (eVar != null) {
                                        eVar.onCellRowClicked(navigateTo);
                                    }
                                }
                            }, iIntValue5, iIntValue6, 33);
                            z3 = true;
                        }
                    }
                }
            }
            this.binding.tvDescription.setMovementMethod(z3 ? LinkMovementMethod.getInstance() : null);
            this.binding.tvDescription.setText(spannableString2);
        }
        final CBStyleableCTA cta = data.getCta();
        if (cta == null || (title = cta.getTitle()) == null || title.length() <= 0) {
            z = false;
            z2 = false;
        } else {
            HyperionButton hyperionButton = this.binding.btnGalleryBanner;
            Intrinsics.checkNotNullExpressionValue(hyperionButton, "btnGalleryBanner");
            r.g(hyperionButton, false, 0L, 3, (Object) null);
            this.binding.btnGalleryBanner.setText(cta.getTitle());
            this.binding.btnGalleryBanner.setEnabled(Intrinsics.areEqual(cta.getActive(), Boolean.TRUE));
            HyperionButton hyperionButton2 = this.binding.btnGalleryBanner;
            Float size5 = cta.getSize();
            hyperionButton2.setTextSize(2, size5 != null ? size5.floatValue() : this.binding.btnGalleryBanner.getTextSize());
            HyperionButton hyperionButton3 = this.binding.btnGalleryBanner;
            String textColor = cta.getTextColor();
            if (textColor == null) {
                textColor = ((RecyclerView.g0) this).itemView.getContext().getString(R.color.pp_gallery_banner_default_text_color);
                Intrinsics.checkNotNullExpressionValue(textColor, "getString(...)");
            }
            hyperionButton3.setTextColor(Color.parseColor(getColor(textColor)));
            Drawable background = this.binding.btnGalleryBanner.getBackground();
            String backgroundColor = cta.getBackgroundColor();
            if (backgroundColor == null) {
                backgroundColor = ((RecyclerView.g0) this).itemView.getContext().getString(R.color.pp_gallery_banner_default_background);
                Intrinsics.checkNotNullExpressionValue(backgroundColor, "getString(...)");
            }
            background.setTint(Color.parseColor(getColor(backgroundColor)));
            HyperionButton hyperionButton4 = this.binding.btnGalleryBanner;
            hyperionButton4.setTypeface(hyperionButton4.getTypeface(), CBCustomizableTextStyle.Companion.getStyle(cta.getStyle()));
            String navigateTo2 = cta.getNavigateTo();
            if (navigateTo2 == null || navigateTo2.length() <= 0 || (type = cta.getType()) == null || type.length() <= 0) {
                z = false;
                this.binding.btnGalleryBanner.setClickable(false);
                this.binding.btnGalleryBanner.setFocusable(false);
                this.binding.btnGalleryBanner.setFocusableInTouchMode(false);
            } else {
                this.binding.btnGalleryBanner.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ui.cells.storybookbanner.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GalleryBannerViewHolder.bind$lambda$0$4$0(this.a, cta, view);
                    }
                });
                z = false;
            }
            z2 = true;
        }
        CBStyleableCTA cta2 = data.getCta();
        String position = cta2 != null ? cta2.getPosition() : null;
        boolean z4 = (text2 == null || text2.length() <= 0) ? z : true;
        CBCustomizableText description9 = data.getDescription();
        positionBannerContent(z2, position, z4, description9 != null ? description9.getPosition() : null);
        final String deeplinkType = data.getDeeplinkType();
        final String deeplink = data.getDeeplink();
        if (deeplinkType == null || deeplinkType.length() == 0 || deeplink == null || deeplink.length() == 0) {
            return;
        }
        ((RecyclerView.g0) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ui.cells.storybookbanner.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GalleryBannerViewHolder.bind$lambda$0$5(this.a, deeplinkType, deeplink, view);
            }
        });
    }
}
