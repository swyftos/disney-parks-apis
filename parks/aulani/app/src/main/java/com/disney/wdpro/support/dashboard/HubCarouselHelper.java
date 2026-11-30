package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import androidx.core.content.res.ResourcesCompat;
import com.disney.wdpro.support.R;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HubCarouselHelper.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 /2\u00020\u0001:\u0001/B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010%\u001a\u00020\u000f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'J(\u0010)\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u000fH\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\f\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\n\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0014\u0010\u0011R\u001b\u0010\u0016\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\n\u001a\u0004\b\u0017\u0010\u0011R\u001b\u0010\u0019\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\n\u001a\u0004\b\u001a\u0010\u0011R\u001b\u0010\u001c\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\n\u001a\u0004\b\u001d\u0010\u0011R\u001b\u0010\u001f\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\n\u001a\u0004\b \u0010\u0011R\u001b\u0010\"\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\n\u001a\u0004\b#\u0010\u0011¨\u00060"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HubCarouselHelper;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "carouselSubtitlePaint", "Landroid/text/TextPaint;", "getCarouselSubtitlePaint", "()Landroid/text/TextPaint;", "carouselSubtitlePaint$delegate", "Lkotlin/Lazy;", "carouselTitlePaint", "getCarouselTitlePaint", "carouselTitlePaint$delegate", "fixedComponentOfHeight", "", "getFixedComponentOfHeight", "()I", "fixedComponentOfHeight$delegate", "imageHeight", "getImageHeight", "imageHeight$delegate", "normalMargin", "getNormalMargin", "normalMargin$delegate", "smallMargin", "getSmallMargin", "smallMargin$delegate", "subtitleLineHeight", "getSubtitleLineHeight", "subtitleLineHeight$delegate", "textViewWidth", "getTextViewWidth", "textViewWidth$delegate", "titleLineHeight", "getTitleLineHeight", "titleLineHeight$delegate", "calculateItemHeight", "items", "", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "textHeight", "text", "", "lineHeight", "textPaint", "targetWidth", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HubCarouselHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int ZERO = 0;
    private static volatile HubCarouselHelper instance;

    /* JADX INFO: renamed from: carouselSubtitlePaint$delegate, reason: from kotlin metadata */
    private final Lazy carouselSubtitlePaint;

    /* JADX INFO: renamed from: carouselTitlePaint$delegate, reason: from kotlin metadata */
    private final Lazy carouselTitlePaint;
    private final Context context;

    /* JADX INFO: renamed from: fixedComponentOfHeight$delegate, reason: from kotlin metadata */
    private final Lazy fixedComponentOfHeight;

    /* JADX INFO: renamed from: imageHeight$delegate, reason: from kotlin metadata */
    private final Lazy imageHeight;

    /* JADX INFO: renamed from: normalMargin$delegate, reason: from kotlin metadata */
    private final Lazy normalMargin;

    /* JADX INFO: renamed from: smallMargin$delegate, reason: from kotlin metadata */
    private final Lazy smallMargin;

    /* JADX INFO: renamed from: subtitleLineHeight$delegate, reason: from kotlin metadata */
    private final Lazy subtitleLineHeight;

    /* JADX INFO: renamed from: textViewWidth$delegate, reason: from kotlin metadata */
    private final Lazy textViewWidth;

    /* JADX INFO: renamed from: titleLineHeight$delegate, reason: from kotlin metadata */
    private final Lazy titleLineHeight;

    public /* synthetic */ HubCarouselHelper(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private HubCarouselHelper(Context context) {
        this.context = context;
        this.titleLineHeight = LazyKt.lazy(new Function0<Integer>() { // from class: com.disney.wdpro.support.dashboard.HubCarouselHelper$titleLineHeight$2
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Integer m55invoke() {
                return Integer.valueOf(this.this$0.context.getResources().getDimensionPixelSize(R.dimen.hub_carousel_title_line_height));
            }
        });
        this.subtitleLineHeight = LazyKt.lazy(new Function0<Integer>() { // from class: com.disney.wdpro.support.dashboard.HubCarouselHelper$subtitleLineHeight$2
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Integer m53invoke() {
                return Integer.valueOf(this.this$0.context.getResources().getDimensionPixelSize(R.dimen.hub_carousel_subtitle_line_height));
            }
        });
        this.textViewWidth = LazyKt.lazy(new Function0<Integer>() { // from class: com.disney.wdpro.support.dashboard.HubCarouselHelper$textViewWidth$2
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Integer m54invoke() {
                return Integer.valueOf(this.this$0.context.getResources().getDimensionPixelSize(R.dimen.multicard_carousel_item_width) - (this.this$0.getNormalMargin() * 2));
            }
        });
        this.imageHeight = LazyKt.lazy(new Function0<Integer>() { // from class: com.disney.wdpro.support.dashboard.HubCarouselHelper$imageHeight$2
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Integer m50invoke() {
                return Integer.valueOf(this.this$0.context.getResources().getDimensionPixelSize(R.dimen.multicard_carousel_item_height));
            }
        });
        this.normalMargin = LazyKt.lazy(new Function0<Integer>() { // from class: com.disney.wdpro.support.dashboard.HubCarouselHelper$normalMargin$2
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Integer m51invoke() {
                return Integer.valueOf(this.this$0.context.getResources().getDimensionPixelSize(R.dimen.margin_normal));
            }
        });
        this.smallMargin = LazyKt.lazy(new Function0<Integer>() { // from class: com.disney.wdpro.support.dashboard.HubCarouselHelper$smallMargin$2
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Integer m52invoke() {
                return Integer.valueOf(this.this$0.context.getResources().getDimensionPixelSize(R.dimen.margin_small));
            }
        });
        this.fixedComponentOfHeight = LazyKt.lazy(new Function0<Integer>() { // from class: com.disney.wdpro.support.dashboard.HubCarouselHelper$fixedComponentOfHeight$2
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Integer m49invoke() {
                return Integer.valueOf(this.this$0.getImageHeight() + this.this$0.getNormalMargin() + this.this$0.getSmallMargin() + this.this$0.getNormalMargin());
            }
        });
        this.carouselTitlePaint = LazyKt.lazy(new Function0<TextPaint>() { // from class: com.disney.wdpro.support.dashboard.HubCarouselHelper$carouselTitlePaint$2
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final TextPaint m48invoke() {
                TextPaint textPaint = new TextPaint(1);
                HubCarouselHelper hubCarouselHelper = this.this$0;
                textPaint.setTypeface(ResourcesCompat.getFont(hubCarouselHelper.context, R.font.avenir_black_real));
                textPaint.setTextSize(hubCarouselHelper.context.getResources().getDimension(R.dimen.font_size_18));
                return textPaint;
            }
        });
        this.carouselSubtitlePaint = LazyKt.lazy(new Function0<TextPaint>() { // from class: com.disney.wdpro.support.dashboard.HubCarouselHelper$carouselSubtitlePaint$2
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final TextPaint m47invoke() {
                TextPaint textPaint = new TextPaint(1);
                HubCarouselHelper hubCarouselHelper = this.this$0;
                textPaint.setTypeface(ResourcesCompat.getFont(hubCarouselHelper.context, R.font.avenir_black));
                textPaint.setTextSize(hubCarouselHelper.context.getResources().getDimension(R.dimen.font_size_14));
                return textPaint;
            }
        });
    }

    /* JADX INFO: compiled from: HubCarouselHelper.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HubCarouselHelper$Companion;", "", "()V", "ZERO", "", "instance", "Lcom/disney/wdpro/support/dashboard/HubCarouselHelper;", "getInstance", "context", "Landroid/content/Context;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final HubCarouselHelper getInstance(Context context) {
            HubCarouselHelper hubCarouselHelper;
            Intrinsics.checkNotNullParameter(context, "context");
            if (HubCarouselHelper.instance != null) {
                HubCarouselHelper hubCarouselHelper2 = HubCarouselHelper.instance;
                Intrinsics.checkNotNull(hubCarouselHelper2);
                return hubCarouselHelper2;
            }
            synchronized (this) {
                if (HubCarouselHelper.instance == null) {
                    Companion companion = HubCarouselHelper.INSTANCE;
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
                    HubCarouselHelper.instance = new HubCarouselHelper(applicationContext, null);
                }
                hubCarouselHelper = HubCarouselHelper.instance;
                Intrinsics.checkNotNull(hubCarouselHelper);
            }
            return hubCarouselHelper;
        }
    }

    private final int getTitleLineHeight() {
        return ((Number) this.titleLineHeight.getValue()).intValue();
    }

    private final int getSubtitleLineHeight() {
        return ((Number) this.subtitleLineHeight.getValue()).intValue();
    }

    private final int getTextViewWidth() {
        return ((Number) this.textViewWidth.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getImageHeight() {
        return ((Number) this.imageHeight.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getNormalMargin() {
        return ((Number) this.normalMargin.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getSmallMargin() {
        return ((Number) this.smallMargin.getValue()).intValue();
    }

    private final int getFixedComponentOfHeight() {
        return ((Number) this.fixedComponentOfHeight.getValue()).intValue();
    }

    private final TextPaint getCarouselTitlePaint() {
        return (TextPaint) this.carouselTitlePaint.getValue();
    }

    private final TextPaint getCarouselSubtitlePaint() {
        return (TextPaint) this.carouselSubtitlePaint.getValue();
    }

    public final int calculateItemHeight(List<ShowcaseItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        int i = Integer.MIN_VALUE;
        for (ShowcaseItem showcaseItem : items) {
            int iTextHeight = textHeight(showcaseItem.getTitle().getText(), getTitleLineHeight(), getCarouselTitlePaint(), getTextViewWidth());
            Text subtitle = showcaseItem.getSubtitle();
            int iTextHeight2 = iTextHeight + (subtitle != null ? textHeight(subtitle.getText(), getSubtitleLineHeight(), getCarouselSubtitlePaint(), getTextViewWidth()) : 0) + getFixedComponentOfHeight();
            if (iTextHeight2 > i) {
                i = iTextHeight2;
            }
        }
        return i;
    }

    private final int textHeight(String text, int lineHeight, TextPaint textPaint, int targetWidth) {
        TextPaint textPaint2;
        int i;
        Integer numValueOf = null;
        float fontMetricsInt = lineHeight - textPaint.getFontMetricsInt(null);
        String str = text;
        BoringLayout.Metrics metricsIsBoring = BoringLayout.isBoring(str, textPaint, null);
        if (metricsIsBoring == null || metricsIsBoring.width > targetWidth) {
            textPaint2 = textPaint;
            i = targetWidth;
        } else {
            textPaint2 = textPaint;
            i = targetWidth;
            numValueOf = Integer.valueOf(BoringLayout.make(str, textPaint2, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, fontMetricsInt, metricsIsBoring, true).getHeight());
        }
        if (numValueOf == null) {
            StaticLayout.Builder maxLines = StaticLayout.Builder.obtain(str, 0, text.length(), textPaint2, i).setAlignment(Layout.Alignment.ALIGN_NORMAL).setTextDirection(TextDirectionHeuristics.LTR).setLineSpacing(fontMetricsInt, 1.0f).setIncludePad(true).setMaxLines(Integer.MAX_VALUE);
            Intrinsics.checkNotNullExpressionValue(maxLines, "obtain(text, 0, text.len…etMaxLines(Int.MAX_VALUE)");
            numValueOf = Integer.valueOf(maxLines.build().getHeight());
        }
        return numValueOf.intValue();
    }
}
