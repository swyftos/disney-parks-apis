package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 02\u00020\u0001:\u00010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010&\u001a\u00020\u00072\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(J(\u0010*\u001a\u00020\u00072\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\r\u0010\tR\u001b\u0010\u000f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0010\u0010\tR\u001b\u0010\u0012\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0013\u0010\tR\u001b\u0010\u0015\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u000b\u001a\u0004\b\u0016\u0010\tR\u001b\u0010\u0018\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u0019\u0010\tR\u001b\u0010\u001b\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u000b\u001a\u0004\b\u001c\u0010\tR\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u000b\u001a\u0004\b \u0010!R\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u000b\u001a\u0004\b$\u0010!¨\u00061"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HubCarouselHelper;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "titleLineHeight", "", "getTitleLineHeight", "()I", "titleLineHeight$delegate", "Lkotlin/Lazy;", "subtitleLineHeight", "getSubtitleLineHeight", "subtitleLineHeight$delegate", "textViewWidth", "getTextViewWidth", "textViewWidth$delegate", "imageHeight", "getImageHeight", "imageHeight$delegate", "normalMargin", "getNormalMargin", "normalMargin$delegate", "smallMargin", "getSmallMargin", "smallMargin$delegate", "fixedComponentOfHeight", "getFixedComponentOfHeight", "fixedComponentOfHeight$delegate", "carouselTitlePaint", "Landroid/text/TextPaint;", "getCarouselTitlePaint", "()Landroid/text/TextPaint;", "carouselTitlePaint$delegate", "carouselSubtitlePaint", "getCarouselSubtitlePaint", "carouselSubtitlePaint$delegate", "calculateItemHeight", "items", "", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "textHeight", "text", "", "lineHeight", "textPaint", "targetWidth", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHubCarouselHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCarouselHelper.kt\ncom/disney/wdpro/support/dashboard/HubCarouselHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,144:1\n1869#2,2:145\n*S KotlinDebug\n*F\n+ 1 HubCarouselHelper.kt\ncom/disney/wdpro/support/dashboard/HubCarouselHelper\n*L\n97#1:145,2\n*E\n"})
public final class HubCarouselHelper {
    public static final int ZERO = 0;

    @Nullable
    private static volatile HubCarouselHelper instance;

    /* JADX INFO: renamed from: carouselSubtitlePaint$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy carouselSubtitlePaint;

    /* JADX INFO: renamed from: carouselTitlePaint$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy carouselTitlePaint;

    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: fixedComponentOfHeight$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy fixedComponentOfHeight;

    /* JADX INFO: renamed from: imageHeight$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy imageHeight;

    /* JADX INFO: renamed from: normalMargin$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy normalMargin;

    /* JADX INFO: renamed from: smallMargin$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy smallMargin;

    /* JADX INFO: renamed from: subtitleLineHeight$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy subtitleLineHeight;

    /* JADX INFO: renamed from: textViewWidth$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy textViewWidth;

    /* JADX INFO: renamed from: titleLineHeight$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy titleLineHeight;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HubCarouselHelper$Companion;", "", "<init>", "()V", "ZERO", "", "instance", "Lcom/disney/wdpro/support/dashboard/HubCarouselHelper;", "getInstance", "context", "Landroid/content/Context;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HubCarouselHelper getInstance(@NotNull Context context) {
            HubCarouselHelper hubCarouselHelper;
            Intrinsics.checkNotNullParameter(context, "context");
            if (HubCarouselHelper.instance != null) {
                HubCarouselHelper hubCarouselHelper2 = HubCarouselHelper.instance;
                Intrinsics.checkNotNull(hubCarouselHelper2);
                return hubCarouselHelper2;
            }
            synchronized (this) {
                try {
                    if (HubCarouselHelper.instance == null) {
                        Context applicationContext = context.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        HubCarouselHelper.instance = new HubCarouselHelper(applicationContext, null);
                    }
                    hubCarouselHelper = HubCarouselHelper.instance;
                    Intrinsics.checkNotNull(hubCarouselHelper);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return hubCarouselHelper;
        }

        private Companion() {
        }
    }

    public /* synthetic */ HubCarouselHelper(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextPaint carouselSubtitlePaint_delegate$lambda$0(HubCarouselHelper hubCarouselHelper) {
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(l4.h.h(hubCarouselHelper.context, h70.f.twdc_font_roman));
        textPaint.setTextSize(hubCarouselHelper.context.getResources().getDimension(h70.d.font_size_14));
        return textPaint;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextPaint carouselTitlePaint_delegate$lambda$0(HubCarouselHelper hubCarouselHelper) {
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(l4.h.h(hubCarouselHelper.context, h70.f.twdc_font_black_900));
        textPaint.setTextSize(hubCarouselHelper.context.getResources().getDimension(h70.d.font_size_18));
        return textPaint;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int fixedComponentOfHeight_delegate$lambda$0(HubCarouselHelper hubCarouselHelper) {
        return hubCarouselHelper.getImageHeight() + hubCarouselHelper.getNormalMargin() + hubCarouselHelper.getSmallMargin() + hubCarouselHelper.getNormalMargin();
    }

    private final TextPaint getCarouselSubtitlePaint() {
        return (TextPaint) this.carouselSubtitlePaint.getValue();
    }

    private final TextPaint getCarouselTitlePaint() {
        return (TextPaint) this.carouselTitlePaint.getValue();
    }

    private final int getFixedComponentOfHeight() {
        return ((Number) this.fixedComponentOfHeight.getValue()).intValue();
    }

    private final int getImageHeight() {
        return ((Number) this.imageHeight.getValue()).intValue();
    }

    private final int getNormalMargin() {
        return ((Number) this.normalMargin.getValue()).intValue();
    }

    private final int getSmallMargin() {
        return ((Number) this.smallMargin.getValue()).intValue();
    }

    private final int getSubtitleLineHeight() {
        return ((Number) this.subtitleLineHeight.getValue()).intValue();
    }

    private final int getTextViewWidth() {
        return ((Number) this.textViewWidth.getValue()).intValue();
    }

    private final int getTitleLineHeight() {
        return ((Number) this.titleLineHeight.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int imageHeight_delegate$lambda$0(HubCarouselHelper hubCarouselHelper) {
        return hubCarouselHelper.context.getResources().getDimensionPixelSize(h70.d.multicard_carousel_item_height);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int normalMargin_delegate$lambda$0(HubCarouselHelper hubCarouselHelper) {
        return hubCarouselHelper.context.getResources().getDimensionPixelSize(h70.d.margin_normal);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int smallMargin_delegate$lambda$0(HubCarouselHelper hubCarouselHelper) {
        return hubCarouselHelper.context.getResources().getDimensionPixelSize(h70.d.margin_small);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int subtitleLineHeight_delegate$lambda$0(HubCarouselHelper hubCarouselHelper) {
        return hubCarouselHelper.context.getResources().getDimensionPixelSize(h70.d.hub_carousel_subtitle_line_height);
    }

    private final int textHeight(String text, int lineHeight, TextPaint textPaint, int targetWidth) {
        String str;
        TextPaint textPaint2;
        int i;
        Integer numValueOf = null;
        float fontMetricsInt = lineHeight - textPaint.getFontMetricsInt(null);
        BoringLayout.Metrics metricsIsBoring = BoringLayout.isBoring(text, textPaint, null);
        if (metricsIsBoring == null || metricsIsBoring.width > targetWidth) {
            str = text;
            textPaint2 = textPaint;
            i = targetWidth;
        } else {
            str = text;
            textPaint2 = textPaint;
            i = targetWidth;
            numValueOf = Integer.valueOf(BoringLayout.make(str, textPaint2, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, fontMetricsInt, metricsIsBoring, true).getHeight());
        }
        if (numValueOf == null) {
            StaticLayout.Builder maxLines = StaticLayout.Builder.obtain(str, 0, str.length(), textPaint2, i).setAlignment(Layout.Alignment.ALIGN_NORMAL).setTextDirection(TextDirectionHeuristics.LTR).setLineSpacing(fontMetricsInt, 1.0f).setIncludePad(true).setMaxLines(Integer.MAX_VALUE);
            Intrinsics.checkNotNullExpressionValue(maxLines, "setMaxLines(...)");
            numValueOf = Integer.valueOf(maxLines.build().getHeight());
        }
        return numValueOf.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int textViewWidth_delegate$lambda$0(HubCarouselHelper hubCarouselHelper) {
        return hubCarouselHelper.context.getResources().getDimensionPixelSize(h70.d.multicard_carousel_item_width) - (hubCarouselHelper.getNormalMargin() * 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int titleLineHeight_delegate$lambda$0(HubCarouselHelper hubCarouselHelper) {
        return hubCarouselHelper.context.getResources().getDimensionPixelSize(h70.d.hub_carousel_title_line_height);
    }

    public final int calculateItemHeight(@NotNull List<ShowcaseItem> items) {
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

    private HubCarouselHelper(Context context) {
        this.context = context;
        this.titleLineHeight = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.b
            public final Object invoke() {
                return Integer.valueOf(HubCarouselHelper.titleLineHeight_delegate$lambda$0(this.a));
            }
        });
        this.subtitleLineHeight = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.c
            public final Object invoke() {
                return Integer.valueOf(HubCarouselHelper.subtitleLineHeight_delegate$lambda$0(this.a));
            }
        });
        this.textViewWidth = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.d
            public final Object invoke() {
                return Integer.valueOf(HubCarouselHelper.textViewWidth_delegate$lambda$0(this.a));
            }
        });
        this.imageHeight = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.e
            public final Object invoke() {
                return Integer.valueOf(HubCarouselHelper.imageHeight_delegate$lambda$0(this.a));
            }
        });
        this.normalMargin = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.f
            public final Object invoke() {
                return Integer.valueOf(HubCarouselHelper.normalMargin_delegate$lambda$0(this.a));
            }
        });
        this.smallMargin = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.g
            public final Object invoke() {
                return Integer.valueOf(HubCarouselHelper.smallMargin_delegate$lambda$0(this.a));
            }
        });
        this.fixedComponentOfHeight = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.h
            public final Object invoke() {
                return Integer.valueOf(HubCarouselHelper.fixedComponentOfHeight_delegate$lambda$0(this.a));
            }
        });
        this.carouselTitlePaint = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.i
            public final Object invoke() {
                return HubCarouselHelper.carouselTitlePaint_delegate$lambda$0(this.a);
            }
        });
        this.carouselSubtitlePaint = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.j
            public final Object invoke() {
                return HubCarouselHelper.carouselSubtitlePaint_delegate$lambda$0(this.a);
            }
        });
    }
}
