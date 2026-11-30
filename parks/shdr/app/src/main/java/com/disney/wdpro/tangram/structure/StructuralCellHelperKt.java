package com.disney.wdpro.tangram.structure;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.text.HtmlCompat;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.MultiTransformation;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.font.DisneyFonts;
import com.disney.wdpro.support.util.glide.RoundedCornersTransformation;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.dataparser.concrete.Card;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram.util.TangramViewMetrics;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.math.BigInteger;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0002\u001a$\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u001a\u0016\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003\u001a \u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002\u001aV\u0010\r\u001a\u00020\u0001*\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00022\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\f2\b\b\u0002\u0010\u0018\u001a\u00020\u0016\u001a,\u0010\u0019\u001a\u00020\u0001*\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0018\u001a\u00020\u0016\u001a\"\u0010\u001a\u001a\u00020\u0001*\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00022\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e\u001a\"\u0010\u001f\u001a\u00020\u0001*\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00022\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e\u001a\"\u0010 \u001a\u00020\u0001*\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00022\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e\u001a8\u0010!\u001a\u00020\u0001*\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00022\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\"\u001a\u0004\u0018\u00010\u00162\b\b\u0003\u0010#\u001a\u00020\f\u001a2\u0010$\u001a\u00020\u0001*\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00022\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016\u001a$\u0010%\u001a\u00020\u0001*\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00022\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010&\u001a\u0004\u0018\u00010'\u001a$\u0010(\u001a\u00020\u0001*\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00022\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010)\u001a\u0004\u0018\u00010*\u001a\u0012\u0010+\u001a\u00020\f*\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\u001a\u0010\u0010,\u001a\u00020\u00162\b\u0010-\u001a\u0004\u0018\u00010\u0016\u001a.\u0010.\u001a\u00020\u0001*\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00022\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\"\u001a\u0004\u0018\u00010\u0016\u001a\u0012\u00101\u001a\u0004\u0018\u00010\u00162\b\u0010\"\u001a\u0004\u0018\u00010\u0016\"\u000e\u0010/\u001a\u000200X\u0082T¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"setViewSize", "", "Lcom/disney/wdpro/tangram/structure/StructuralCell;", "Landroid/view/View;", "view", "layoutParam", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$LayoutParam;", "setViewRatio", MapBundleKey.OfflineMapKey.OFFLINE_RATION, "", "setViewHeight", "with", "", "setImageStyle", "imageView", "Landroid/widget/ImageView;", "uri", "", "sizeWrap", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$SizeWrap;", "defaultRadius", "defaultBorderColor", "", "defaultBorderSize", ConfigurationName.KEY, "setViewSizeByKey", "setTitleStyle", "textView", "Landroid/widget/TextView;", "data", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "setTextStyle", "setSubTitleStyle", "setTextIconStyle", "text", "fontId", "setTextStyleByKey", "setTextViewColor", "color", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$BaseColor;", "setTextViewFont", UIProperty.font, "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$BaseFont;", "getRealItemSize", "parseIconStr", "iconUri", "setTextIconStyle2", "ZERO_WIDTH_SPACE", "", "addHyphenBreakOpportunities", "tangram_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StructuralCellHelperKt {
    private static final char ZERO_WIDTH_SPACE = 8203;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SimpleStyle.FontType.values().length];
            try {
                iArr[SimpleStyle.FontType.HEAVY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SimpleStyle.FontType.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String addHyphenBreakOpportunities(String str) {
        if (str != null) {
            return StringsKt.replace$default(str, Constants.STRIP_LINE, "-\u200b", false, 4, (Object) null);
        }
        return null;
    }

    public static final int getRealItemSize(StructuralCell<? extends View> structuralCell) {
        Intrinsics.checkNotNullParameter(structuralCell, "<this>");
        Card parentCard = structuralCell.getParentCard();
        if (parentCard == null) {
            return -1;
        }
        int size = parentCard.getCells().size();
        if (parentCard.getHeader() != null) {
            size--;
        }
        return parentCard.getFooter() != null ? size - 1 : size;
    }

    public static final String parseIconStr(String str) {
        if (str == null) {
            return "";
        }
        if (URLUtil.isNetworkUrl(str)) {
            return str;
        }
        String string = new BigInteger(StringsKt.replace$default(str, "0x", "", false, 4, (Object) null), CharsKt.checkRadix(16)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return HtmlCompat.fromHtml("&#" + string + Constants.SEMICOLON_STRING, 0).toString();
    }

    public static final void setImageStyle(StructuralCell<? extends View> structuralCell, ImageView imageView, Object obj, SimpleStyle.SizeWrap sizeWrap, int i, String defaultBorderColor, int i2, String key) {
        Transformation roundedCorners;
        Integer radius;
        Intrinsics.checkNotNullParameter(structuralCell, "<this>");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(defaultBorderColor, "defaultBorderColor");
        Intrinsics.checkNotNullParameter(key, "key");
        Double dValueOf = null;
        SimpleStyle.LayoutParam image = sizeWrap != null ? sizeWrap.getImage() : null;
        setViewSizeByKey(structuralCell, imageView, sizeWrap, key);
        RequestBuilder<Drawable> requestBuilderLoad = Glide.with(imageView.getContext()).load(obj);
        Intrinsics.checkNotNullExpressionValue(requestBuilderLoad, "load(...)");
        Style.Companion companion = Style.INSTANCE;
        if (image != null && (radius = image.getRadius()) != null) {
            dValueOf = Double.valueOf(radius.intValue());
        }
        Integer numDp2pxWithNUll = companion.dp2pxWithNUll(dValueOf);
        int iIntValue = numDp2pxWithNUll != null ? numDp2pxWithNUll.intValue() : companion.dp2px(i);
        int iDp2px = companion.dp2px(i2);
        if (iIntValue > 0) {
            if (iDp2px > 0) {
                Context context = imageView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                roundedCorners = new RoundedCornersTransformation(context, iIntValue, iDp2px, defaultBorderColor, iDp2px);
            } else {
                roundedCorners = new RoundedCorners(iIntValue);
            }
            requestBuilderLoad.transform(new MultiTransformation(new CenterCrop(), roundedCorners));
        }
        requestBuilderLoad.into(imageView);
    }

    public static /* synthetic */ void setImageStyle$default(StructuralCell structuralCell, ImageView imageView, Object obj, SimpleStyle.SizeWrap sizeWrap, int i, String str, int i2, String str2, int i3, Object obj2) {
        if ((i3 & 8) != 0) {
            i = 0;
        }
        if ((i3 & 16) != 0) {
            str = "#ffffff";
        }
        if ((i3 & 32) != 0) {
            i2 = 0;
        }
        if ((i3 & 64) != 0) {
            str2 = SimpleStyle.StyleParamEnum.KEY_STYLE_IMAGE.getType();
        }
        setImageStyle(structuralCell, imageView, obj, sizeWrap, i, str, i2, str2);
    }

    public static final void setSubTitleStyle(StructuralCell<? extends View> structuralCell, TextView textView, BaseData data) {
        Intrinsics.checkNotNullParameter(structuralCell, "<this>");
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(data, "data");
        String subTitle = data.getSubTitle();
        if (subTitle == null) {
            subTitle = "";
        }
        setTextStyleByKey(structuralCell, textView, data, subTitle, SimpleStyle.StyleParamEnum.KEY_STYLE_SUBTITLE.getType());
    }

    public static final void setTextIconStyle(StructuralCell<? extends View> structuralCell, TextView textView, BaseData baseData, String str, int i) {
        Intrinsics.checkNotNullParameter(structuralCell, "<this>");
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (baseData == null) {
            return;
        }
        if (str == null) {
            str = "";
        }
        setTextStyleByKey(structuralCell, textView, baseData, str, SimpleStyle.StyleParamEnum.KEY_STYLE_ICON.getType());
        textView.setTypeface(DisneyFonts.getTypeface(textView.getContext(), i));
    }

    public static /* synthetic */ void setTextIconStyle$default(StructuralCell structuralCell, TextView textView, BaseData baseData, String str, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = R.font.peptasia;
        }
        setTextIconStyle(structuralCell, textView, baseData, str, i);
    }

    public static final void setTextIconStyle2(StructuralCell<? extends View> structuralCell, TextView textView, BaseData baseData, String str) {
        Intrinsics.checkNotNullParameter(structuralCell, "<this>");
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (baseData == null) {
            return;
        }
        setTextIconStyle$default(structuralCell, textView, baseData, parseIconStr(str), 0, 8, null);
    }

    public static final void setTextStyle(StructuralCell<? extends View> structuralCell, TextView textView, BaseData data) {
        Intrinsics.checkNotNullParameter(structuralCell, "<this>");
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(data, "data");
        String text = data.getText();
        if (text == null) {
            text = "";
        }
        setTextStyleByKey(structuralCell, textView, data, text, SimpleStyle.StyleParamEnum.KEY_STYLE_TEXT.getType());
    }

    public static final void setTextStyleByKey(StructuralCell<? extends View> structuralCell, TextView textView, BaseData data, String text, String key) {
        SimpleStyle.FontWrap font;
        Map<String, SimpleStyle.BaseFont> fontsMap;
        SimpleStyle.ColorWrap color;
        Map<String, SimpleStyle.BaseColor> colorsMap;
        Intrinsics.checkNotNullParameter(structuralCell, "<this>");
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(key, "key");
        SimpleStyle simpleStyle = data.getSimpleStyle();
        SimpleStyle.BaseFont baseFont = null;
        SimpleStyle.BaseColor baseColor = (simpleStyle == null || (color = simpleStyle.getColor()) == null || (colorsMap = color.getColorsMap()) == null) ? null : colorsMap.get(key);
        SimpleStyle simpleStyle2 = data.getSimpleStyle();
        if (simpleStyle2 != null && (font = simpleStyle2.getFont()) != null && (fontsMap = font.getFontsMap()) != null) {
            baseFont = fontsMap.get(key);
        }
        setTextViewFont(structuralCell, textView, baseFont);
        setTextViewColor(structuralCell, textView, baseColor);
        textView.setText(text);
    }

    public static final void setTextViewColor(StructuralCell<? extends View> structuralCell, TextView textView, SimpleStyle.BaseColor baseColor) {
        Intrinsics.checkNotNullParameter(structuralCell, "<this>");
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (baseColor == null) {
            return;
        }
        textView.setTextColor(structuralCell.readerColor(baseColor.getNormal(), "#1C1E41"));
    }

    public static final void setTextViewFont(StructuralCell<? extends View> structuralCell, TextView textView, SimpleStyle.BaseFont baseFont) {
        Typeface avenirHeavyTypeface;
        Intrinsics.checkNotNullParameter(structuralCell, "<this>");
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (baseFont == null) {
            return;
        }
        Integer lines = baseFont.getLines();
        if (lines != null) {
            textView.setMaxLines(lines.intValue());
        }
        Integer size = baseFont.getSize();
        if (size != null) {
            textView.setTextSize(1, size.intValue());
        }
        SimpleStyle.FontType type = baseFont.getType();
        if (type != null) {
            int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            if (i != 1) {
                avenirHeavyTypeface = i != 2 ? DisneyFonts.getAvenirRomanTypeface(textView.getContext()) : DisneyFonts.getAvenirRomanTypeface(textView.getContext());
            } else {
                avenirHeavyTypeface = DisneyFonts.getAvenirHeavyTypeface(textView.getContext());
            }
            textView.setTypeface(avenirHeavyTypeface);
        }
    }

    public static final void setTitleStyle(StructuralCell<? extends View> structuralCell, TextView textView, BaseData data) {
        Intrinsics.checkNotNullParameter(structuralCell, "<this>");
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(data, "data");
        String title = data.getTitle();
        if (title == null) {
            title = "";
        }
        setTextStyleByKey(structuralCell, textView, data, title, SimpleStyle.StyleParamEnum.KEY_STYLE_TITLE.getType());
    }

    private static final void setViewHeight(int i, double d, View view) {
        if (i <= 0) {
            i = TangramViewMetrics.screenWidth();
        }
        view.getLayoutParams().height = (int) ((((double) i) * d) + 0.5d);
    }

    public static final void setViewRatio(final double d, final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (d <= TangramUtils.DEFAULT_ZERO_MARGIN) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ConstraintLayout.LayoutParams)) {
            if (view.getWidth() > 0) {
                setViewHeight(view.getWidth(), d, view);
                return;
            } else {
                view.post(new Runnable() { // from class: com.disney.wdpro.tangram.structure.StructuralCellHelperKt$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        StructuralCellHelperKt.setViewRatio$lambda$4(view, d);
                    }
                });
                return;
            }
        }
        ((ConstraintLayout.LayoutParams) layoutParams).dimensionRatio = "W," + ((int) (d * ((double) 100))) + ":100";
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setViewRatio$lambda$4(View view, double d) {
        setViewHeight(view.getWidth(), d, view);
    }

    public static final void setViewSize(StructuralCell<? extends View> structuralCell, View view, SimpleStyle.LayoutParam layoutParam) {
        Intrinsics.checkNotNullParameter(structuralCell, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        if (layoutParam == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Integer width = layoutParam.getWidth();
        if (width != null) {
            Integer numDp2pxWithNUll = Style.INSTANCE.dp2pxWithNUll(Double.valueOf(width.intValue()));
            layoutParams.width = numDp2pxWithNUll != null ? numDp2pxWithNUll.intValue() : layoutParams.width;
        }
        Integer height = layoutParam.getHeight();
        if (height != null) {
            Integer numDp2pxWithNUll2 = Style.INSTANCE.dp2pxWithNUll(Double.valueOf(height.intValue()));
            layoutParams.height = numDp2pxWithNUll2 != null ? numDp2pxWithNUll2.intValue() : layoutParams.height;
        }
        Double ratio = layoutParam.getRatio();
        if (ratio != null) {
            setViewRatio(ratio.doubleValue(), view);
        }
    }

    public static final void setViewSizeByKey(StructuralCell<? extends View> structuralCell, View view, SimpleStyle.SizeWrap sizeWrap, String key) {
        SimpleStyle.LayoutParam layoutParam;
        Intrinsics.checkNotNullParameter(structuralCell, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(key, "key");
        if (sizeWrap == null || (layoutParam = sizeWrap.getSizesMap().get(key)) == null) {
            return;
        }
        setViewSize(structuralCell, view, layoutParam);
    }
}
