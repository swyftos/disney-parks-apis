package com.disney.wdpro.tangram_ui.mycenter;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.commons.LanguageChangeManager;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.DensityUtils;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.dataparser.concrete.Card;
import com.disney.wdpro.tangram.structure.StructuralCell;
import com.disney.wdpro.tangram.structure.StructuralCellHelperKt;
import com.disney.wdpro.tangram_ui.R;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016J\u0018\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0018\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterMiddleViewCellWrapper;", "Lcom/disney/wdpro/tangram/structure/StructuralCell;", "Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterMiddleView;", "<init>", "()V", "title", "Landroid/widget/TextView;", "subTitle", "image", "Landroid/widget/ImageView;", "rootViewConstraintLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "redDotImageView", "initView", "", "view", "parseCellViewData", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "adapterCellsMargin", "leftItem", "", "parseCellViewStyle", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "unbindView", "Companion", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyCenterMiddleViewCellWrapper extends StructuralCell<MyCenterMiddleView> {
    private static final float IMAGE_MARGIN_START_RATIO = 0.06f;
    private static final float ITEM_HEIGHT_RATIO = 0.4f;
    private static final float ITEM_WIDTH_RATIO = 0.5f;
    private static final float MARGIN_DP_10 = 10.0f;
    private static final float MARGIN_DP_18 = 18.0f;
    private static final int PARENT_CARD_MARGIN_TOP = 100;
    private ImageView image;
    private ImageView redDotImageView;
    private ConstraintLayout rootViewConstraintLayout;
    private TextView subTitle;
    private TextView title;

    private final void adapterCellsMargin(MyCenterMiddleView view) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Context context = view.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        float f = displayMetrics.widthPixels * 0.5f;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) f, (int) (0.4f * f));
        if (leftItem()) {
            DensityUtils densityUtils = DensityUtils.INSTANCE;
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            int i = -densityUtils.dipToPx(context2, MARGIN_DP_10);
            Context context3 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            int i2 = -densityUtils.dipToPx(context3, MARGIN_DP_10);
            Context context4 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            layoutParams.setMargins(i, 0, i2, -densityUtils.dipToPx(context4, MARGIN_DP_18));
        } else {
            DensityUtils densityUtils2 = DensityUtils.INSTANCE;
            Context context5 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            int i3 = -densityUtils2.dipToPx(context5, MARGIN_DP_10);
            Context context6 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            int i4 = -densityUtils2.dipToPx(context6, MARGIN_DP_10);
            Context context7 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
            layoutParams.setMargins(i3, 0, i4, -densityUtils2.dipToPx(context7, MARGIN_DP_18));
        }
        ConstraintLayout constraintLayout = this.rootViewConstraintLayout;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewConstraintLayout");
            constraintLayout = null;
        }
        constraintLayout.setLayoutParams(layoutParams);
    }

    private final boolean leftItem() {
        return getPosotion() % 2 == 0;
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void initView(MyCenterMiddleView view) {
        BaseData baseData;
        SimpleStyle simpleStyle;
        SimpleStyle.StyleBean styleBean;
        SimpleStyle.Layout layout;
        SimpleStyle.MarginWrap margin;
        SimpleStyle.Margin section;
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        view.setOnClickListener(this);
        this.title = view.getTitleTextView();
        this.subTitle = view.getSubTitleTextView();
        this.image = view.getImageView();
        this.redDotImageView = view.getRedDotImageView();
        this.rootViewConstraintLayout = view.getRootViewConstraintLayout();
        Card parentCard = getParentCard();
        if (parentCard == null || (baseData = parentCard.getBaseData()) == null || (simpleStyle = baseData.getSimpleStyle()) == null || (styleBean = simpleStyle.getStyleBean()) == null || (layout = styleBean.getLayout()) == null || (margin = layout.getMargin()) == null || (section = margin.getSection()) == null) {
            return;
        }
        section.setTop(100);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0052  */
    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewData(MyCenterMiddleView view, BaseData baseData) {
        ImageView imageView;
        boolean z;
        String title;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(baseData, "baseData");
        adapterCellsMargin(view);
        String text = baseData.getText();
        ImageView imageView2 = null;
        if (text == null || text.length() == 0) {
            imageView = this.redDotImageView;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("redDotImageView");
                imageView = null;
            }
            imageView.setVisibility(8);
            z = false;
        } else {
            String text2 = baseData.getText();
            Integer numValueOf = text2 != null ? Integer.valueOf(Integer.parseInt(text2)) : null;
            Intrinsics.checkNotNull(numValueOf);
            if (numValueOf.intValue() > 0) {
                ImageView imageView3 = this.redDotImageView;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("redDotImageView");
                    imageView3 = null;
                }
                imageView3.setVisibility(0);
                z = true;
            } else {
                imageView = this.redDotImageView;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("redDotImageView");
                    imageView = null;
                }
                imageView.setVisibility(8);
                z = false;
            }
        }
        ImageView imageView4 = this.image;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("image");
            imageView4 = null;
        }
        String image = baseData.getImage();
        SimpleStyle simpleStyle = baseData.getSimpleStyle();
        StructuralCellHelperKt.setImageStyle$default(this, imageView4, image, simpleStyle != null ? simpleStyle.getSize() : null, 0, null, 0, null, 120, null);
        TextView textView = this.title;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("title");
            textView = null;
        }
        StructuralCellHelperKt.setTitleStyle(this, textView, baseData);
        LanguageChangeManager languageChangeManager = LanguageChangeManager.INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (Intrinsics.areEqual(languageChangeManager.getAppLanguage(context), "en")) {
            ImageView imageView5 = this.image;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("image");
                imageView5 = null;
            }
            int i = imageView5.getLayoutParams().width;
            ImageView imageView6 = this.image;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("image");
                imageView6 = null;
            }
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(i, imageView6.getLayoutParams().height);
            layoutParams.setMarginStart((int) (view.getContext().getResources().getDisplayMetrics().widthPixels * IMAGE_MARGIN_START_RATIO));
            layoutParams.bottomToBottom = 0;
            layoutParams.startToStart = 0;
            layoutParams.topToTop = 0;
            ImageView imageView7 = this.image;
            if (imageView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("image");
            } else {
                imageView2 = imageView7;
            }
            imageView2.setLayoutParams(layoutParams);
        }
        if (z) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = view.getContext().getString(R.string.new_message);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            title = String.format(string, Arrays.copyOf(new Object[]{getBaseData().getTitle()}, 1));
            Intrinsics.checkNotNullExpressionValue(title, "format(...)");
        } else {
            title = getBaseData().getTitle();
        }
        AccessibilityUtil.setAccessibilityDelegate(view, title, Button.class.getName());
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewStyle(MyCenterMiddleView view, SimpleStyle simpleStyle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(simpleStyle, "simpleStyle");
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell, com.disney.wdpro.tangram.structure.BaseCell
    public void unbindView(MyCenterMiddleView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.unbindView(view);
        view.setOnClickListener(null);
    }
}
