package androidx.compose.foundation.internal;

import android.os.Parcel;
import android.util.Base64;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import kotlin.Metadata;

/* JADX INFO: compiled from: ClipboardUtils.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u0015\u0010\n\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\n\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0010J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0015J\u0015\u0010\n\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\n\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u0019J\u0015\u0010\n\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\"J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010#\u001a\u00020$J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010%\u001a\u00020&J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010'\u001a\u00020(J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010)\u001a\u00020*J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010+\u001a\u00020,J\u0015\u0010\n\u001a\u00020\u00072\u0006\u0010-\u001a\u00020.¢\u0006\u0004\b/\u0010\u0010J\u000e\u0010\n\u001a\u00020\u00072\u0006\u00100\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Landroidx/compose/foundation/internal/EncodeHelper;", "", "<init>", "()V", "parcel", "Landroid/os/Parcel;", "reset", "", "encodedString", "", "encode", "spanStyle", "Landroidx/compose/ui/text/SpanStyle;", "color", "Landroidx/compose/ui/graphics/Color;", "encode-8_81llA", "(J)V", "textUnit", "Landroidx/compose/ui/unit/TextUnit;", "encode--R2X_6o", "fontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "fontStyle", "Landroidx/compose/ui/text/font/FontStyle;", "encode-nzbMABs", "(I)V", "fontSynthesis", "Landroidx/compose/ui/text/font/FontSynthesis;", "encode-6p3vJLY", "baselineShift", "Landroidx/compose/ui/text/style/BaselineShift;", "encode-4Dl_Bck", "(F)V", "textGeometricTransform", "Landroidx/compose/ui/text/style/TextGeometricTransform;", "textDecoration", "Landroidx/compose/ui/text/style/TextDecoration;", "shadow", "Landroidx/compose/ui/graphics/Shadow;", "byte", "", "int", "", "float", "", "uLong", "Lkotlin/ULong;", "encode-VKZWuLQ", "string", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EncodeHelper {
    public static final int $stable = 8;
    private Parcel parcel;

    static {
    }

    public EncodeHelper() {
        this.parcel = Parcel.obtain();
    }

    public final void reset() {
        this.parcel.recycle();
        this.parcel = Parcel.obtain();
    }

    public final String encodedString() {
        return Base64.encodeToString(this.parcel.marshall(), 0);
    }

    public final void encode(SpanStyle r5) {
        if (Color.equals-impl0(r5.getColor-0d7_KjU(), Color.Companion.getUnspecified-0d7_KjU()) == true) goto L6;
        encode((byte) 1);
        m796encode8_81llA(r5.getColor-0d7_KjU());
    L6:
        if (TextUnit.equals-impl0(r5.getFontSize-XSAIIZE(), TextUnit.Companion.getUnspecified-XSAIIZE()) == true) goto L8;
        encode((byte) 2);
        m793encodeR2X_6o(r5.getFontSize-XSAIIZE());
    L8:
        FontWeight r0 = r5.getFontWeight();
        if (r0 == null) goto L11;
        encode((byte) 3);
        encode(r0);
    L11:
        FontStyle r1 = r5.getFontStyle-4Lr2A7w();
        if (r1 == null) goto L14;
        int r2 = r1.unbox-impl();
        encode((byte) 4);
        m798encodenzbMABs(r2);
    L14:
        FontSynthesis r3 = r5.getFontSynthesis-ZQGJjVo();
        if (r3 == null) goto L17;
        int r4 = r3.unbox-impl();
        encode((byte) 5);
        m795encode6p3vJLY(r4);
    L17:
        String r6 = r5.getFontFeatureSettings();
        if (r6 == null) goto L21;
        encode((byte) 6);
        encode(r6);
    L21:
        if (TextUnit.equals-impl0(r5.getLetterSpacing-XSAIIZE(), TextUnit.Companion.getUnspecified-XSAIIZE()) == true) goto L23;
        encode((byte) 7);
        m793encodeR2X_6o(r5.getLetterSpacing-XSAIIZE());
    L23:
        BaselineShift r7 = r5.getBaselineShift-5SSeXJ0();
        if (r7 == null) goto L26;
        float r8 = r7.unbox-impl();
        encode((byte) 8);
        m794encode4Dl_Bck(r8);
    L26:
        TextGeometricTransform r9 = r5.getTextGeometricTransform();
        if (r9 == null) goto L30;
        encode((byte) 9);
        encode(r9);
    L30:
        if (Color.equals-impl0(r5.getBackground-0d7_KjU(), Color.Companion.getUnspecified-0d7_KjU()) == true) goto L32;
        encode((byte) 10);
        m796encode8_81llA(r5.getBackground-0d7_KjU());
    L32:
        TextDecoration r10 = r5.getTextDecoration();
        if (r10 == null) goto L35;
        encode((byte) 11);
        encode(r10);
    L35:
        Shadow r11 = r5.getShadow();
        if (r11 == null) goto L39;
        encode((byte) 12);
        encode(r11);
        return;
    }

    /* JADX INFO: renamed from: encode-8_81llA, reason: not valid java name */
    public final void m796encode8_81llA(long r1) {
        m797encodeVKZWuLQ(r1);
    }

    /* JADX INFO: renamed from: encode--R2X_6o, reason: not valid java name */
    public final void m793encodeR2X_6o(long r7) {
        long r0 = TextUnit.getType-UIouoOA(r7);
        byte r3 = 0;
        if (TextUnitType.equals-impl0(r0, TextUnitType.Companion.getUnspecified-UIouoOA()) == false) goto L6;
    L11:
        encode(r3);
        if (TextUnitType.equals-impl0(TextUnit.getType-UIouoOA(r7), TextUnitType.Companion.getUnspecified-UIouoOA()) == true) goto L15;
        encode(TextUnit.getValue-impl(r7));
        return;
    L15:
        return;
    L6:
        if (TextUnitType.equals-impl0(r0, TextUnitType.Companion.getSp-UIouoOA()) == false) goto L9;
        r3 = 1;
        goto L11
    L9:
        if (TextUnitType.equals-impl0(r0, TextUnitType.Companion.getEm-UIouoOA()) == false) goto L11;
        r3 = 2;
        goto L11
    }

    public final void encode(FontWeight r1) {
        encode(r1.getWeight());
    }

    /* JADX INFO: renamed from: encode-nzbMABs, reason: not valid java name */
    public final void m798encodenzbMABs(int r3) {
        byte r1 = 0;
        if (FontStyle.equals-impl0(r3, FontStyle.Companion.getNormal-_-LCdwA()) == false) goto L6;
    L8:
        encode(r1);
        return;
    L6:
        if (FontStyle.equals-impl0(r3, FontStyle.Companion.getItalic-_-LCdwA()) == false) goto L8;
        r1 = 1;
        goto L8
    }

    /* JADX INFO: renamed from: encode-6p3vJLY, reason: not valid java name */
    public final void m795encode6p3vJLY(int r3) {
        byte r1 = 0;
        if (FontSynthesis.equals-impl0(r3, FontSynthesis.Companion.getNone-GVVA2EU()) == false) goto L6;
    L14:
        encode(r1);
        return;
    L6:
        if (FontSynthesis.equals-impl0(r3, FontSynthesis.Companion.getAll-GVVA2EU()) == false) goto L9;
        r1 = 1;
        goto L14
    L9:
        if (FontSynthesis.equals-impl0(r3, FontSynthesis.Companion.getWeight-GVVA2EU()) == false) goto L12;
        r1 = 2;
        goto L14
    L12:
        if (FontSynthesis.equals-impl0(r3, FontSynthesis.Companion.getStyle-GVVA2EU()) == false) goto L14;
        r1 = 3;
        goto L14
    }

    /* JADX INFO: renamed from: encode-4Dl_Bck, reason: not valid java name */
    public final void m794encode4Dl_Bck(float r1) {
        encode(r1);
    }

    public final void encode(TextGeometricTransform r2) {
        encode(r2.getScaleX());
        encode(r2.getSkewX());
    }

    public final void encode(TextDecoration r1) {
        encode(r1.getMask());
    }

    public final void encode(Shadow r5) {
        m796encode8_81llA(r5.getColor-0d7_KjU());
        encode(Float.intBitsToFloat((int) (r5.getOffset-F1C5BW0() >> 32)));
        encode(Float.intBitsToFloat((int) (r5.getOffset-F1C5BW0() & 4294967295L)));
        encode(r5.getBlurRadius());
    }

    public final void encode(byte r1) {
        this.parcel.writeByte(r1);
    }

    public final void encode(int r1) {
        this.parcel.writeInt(r1);
    }

    public final void encode(float r1) {
        this.parcel.writeFloat(r1);
    }

    /* JADX INFO: renamed from: encode-VKZWuLQ, reason: not valid java name */
    public final void m797encodeVKZWuLQ(long r1) {
        this.parcel.writeLong(r1);
    }

    public final void encode(String r1) {
        this.parcel.writeString(r1);
    }
}
