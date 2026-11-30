package com.adobe.marketing.mobile.aepcomposeui.style;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextOverflow;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AepTextStyle.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001c\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&BP\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bø\u0001\u0000¢\u0006\u0002\u0010\rR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R%\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000eø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006'"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;", "", "modifier", "Landroidx/compose/ui/Modifier;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "softWrap", "", "maxLines", "", "minLines", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/style/TextOverflow;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getMaxLines", "()Ljava/lang/Integer;", "setMaxLines", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getMinLines", "setMinLines", "getModifier", "()Landroidx/compose/ui/Modifier;", "setModifier", "(Landroidx/compose/ui/Modifier;)V", "getOverflow-oLHJmLw", "()Landroidx/compose/ui/text/style/TextOverflow;", "setOverflow-EBpUvns", "(Landroidx/compose/ui/text/style/TextOverflow;)V", "getSoftWrap", "()Ljava/lang/Boolean;", "setSoftWrap", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getTextStyle", "()Landroidx/compose/ui/text/TextStyle;", "setTextStyle", "(Landroidx/compose/ui/text/TextStyle;)V", "Companion", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AepTextStyle {
    private Integer maxLines;
    private Integer minLines;
    private Modifier modifier;
    private TextOverflow overflow;
    private Boolean softWrap;
    private TextStyle textStyle;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ AepTextStyle(Modifier modifier, TextStyle textStyle, TextOverflow textOverflow, Boolean bool, Integer num, Integer num2, DefaultConstructorMarker defaultConstructorMarker) {
        this(modifier, textStyle, textOverflow, bool, num, num2);
    }

    private AepTextStyle(Modifier modifier, TextStyle textStyle, TextOverflow textOverflow, Boolean bool, Integer num, Integer num2) {
        this.modifier = modifier;
        this.textStyle = textStyle;
        this.overflow = textOverflow;
        this.softWrap = bool;
        this.maxLines = num;
        this.minLines = num2;
    }

    public /* synthetic */ AepTextStyle(Modifier modifier, TextStyle textStyle, TextOverflow textOverflow, Boolean bool, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : modifier, (i & 2) != 0 ? null : textStyle, (i & 4) != 0 ? null : textOverflow, (i & 8) != 0 ? null : bool, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : num2, null);
    }

    public final Modifier getModifier() {
        return this.modifier;
    }

    public final void setModifier(Modifier modifier) {
        this.modifier = modifier;
    }

    public final TextStyle getTextStyle() {
        return this.textStyle;
    }

    public final void setTextStyle(TextStyle textStyle) {
        this.textStyle = textStyle;
    }

    /* JADX INFO: renamed from: getOverflow-oLHJmLw, reason: not valid java name and from getter */
    public final TextOverflow getOverflow() {
        return this.overflow;
    }

    /* JADX INFO: renamed from: setOverflow-EBpUvns, reason: not valid java name */
    public final void m28setOverflowEBpUvns(TextOverflow textOverflow) {
        this.overflow = textOverflow;
    }

    public final Boolean getSoftWrap() {
        return this.softWrap;
    }

    public final void setSoftWrap(Boolean bool) {
        this.softWrap = bool;
    }

    public final Integer getMaxLines() {
        return this.maxLines;
    }

    public final void setMaxLines(Integer num) {
        this.maxLines = num;
    }

    public final Integer getMinLines() {
        return this.minLines;
    }

    public final void setMinLines(Integer num) {
        this.minLines = num;
    }

    /* JADX INFO: compiled from: AepTextStyle.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J#\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle$Companion;", "", "()V", "merge", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;", "defaultStyle", "overridingStyle", "merge$messaging_phoneRelease", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ AepTextStyle merge$messaging_phoneRelease$default(Companion companion, AepTextStyle aepTextStyle, AepTextStyle aepTextStyle2, int i, Object obj) {
            if ((i & 1) != 0) {
                aepTextStyle = new AepTextStyle(null, null, null, null, null, null, 63, null);
            }
            if ((i & 2) != 0) {
                aepTextStyle2 = null;
            }
            return companion.merge$messaging_phoneRelease(aepTextStyle, aepTextStyle2);
        }

        public final AepTextStyle merge$messaging_phoneRelease(AepTextStyle defaultStyle, AepTextStyle overridingStyle) {
            Intrinsics.checkNotNullParameter(defaultStyle, "defaultStyle");
            if (overridingStyle == null) {
                return defaultStyle;
            }
            Modifier modifier = overridingStyle.getModifier();
            if (modifier == null) {
                modifier = defaultStyle.getModifier();
            }
            Modifier modifier2 = modifier;
            TextStyle textStyle = overridingStyle.getTextStyle();
            if (textStyle == null) {
                textStyle = defaultStyle.getTextStyle();
            }
            TextStyle textStyle2 = textStyle;
            TextOverflow overflow = overridingStyle.getOverflow();
            if (overflow == null) {
                overflow = defaultStyle.getOverflow();
            }
            TextOverflow textOverflow = overflow;
            Boolean softWrap = overridingStyle.getSoftWrap();
            if (softWrap == null) {
                softWrap = defaultStyle.getSoftWrap();
            }
            Boolean bool = softWrap;
            Integer maxLines = overridingStyle.getMaxLines();
            if (maxLines == null) {
                maxLines = defaultStyle.getMaxLines();
            }
            Integer num = maxLines;
            Integer minLines = overridingStyle.getMinLines();
            if (minLines == null) {
                minLines = defaultStyle.getMinLines();
            }
            return new AepTextStyle(modifier2, textStyle2, textOverflow, bool, num, minLines, null);
        }
    }
}
