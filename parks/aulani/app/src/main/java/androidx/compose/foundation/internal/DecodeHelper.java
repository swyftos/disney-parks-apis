package androidx.compose.foundation.internal;

import android.os.Parcel;
import android.util.Base64;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.AndroidColor_androidKt;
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
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: ClipboardUtils.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\r\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\rJ\u0006\u0010\u0011\u001a\u00020\u0012J\r\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u0016J\u000f\u0010\u001a\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020#H\u0002J\b\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020'H\u0002J\u000f\u0010(\u001a\u00020)H\u0002¢\u0006\u0004\b*\u0010\rJ\b\u0010+\u001a\u00020,H\u0002J\n\u0010-\u001a\u0004\u0018\u00010\u0003H\u0002J\b\u0010.\u001a\u00020'H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Landroidx/compose/foundation/internal/DecodeHelper;", "", "string", "", "<init>", "(Ljava/lang/String;)V", "parcel", "Landroid/os/Parcel;", "decodeSpanStyle", "Landroidx/compose/ui/text/SpanStyle;", "decodeColor", "Landroidx/compose/ui/graphics/Color;", "decodeColor-0d7_KjU", "()J", "decodeTextUnit", "Landroidx/compose/ui/unit/TextUnit;", "decodeTextUnit-XSAIIZE", "decodeFontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "decodeFontStyle", "Landroidx/compose/ui/text/font/FontStyle;", "decodeFontStyle-_-LCdwA", "()I", "decodeFontSynthesis", "Landroidx/compose/ui/text/font/FontSynthesis;", "decodeFontSynthesis-GVVA2EU", "decodeBaselineShift", "Landroidx/compose/ui/text/style/BaselineShift;", "decodeBaselineShift-y9eOQZs", "()F", "decodeTextGeometricTransform", "Landroidx/compose/ui/text/style/TextGeometricTransform;", "decodeTextDecoration", "Landroidx/compose/ui/text/style/TextDecoration;", "decodeShadow", "Landroidx/compose/ui/graphics/Shadow;", "decodeByte", "", "decodeInt", "", "decodeULong", "Lkotlin/ULong;", "decodeULong-s-VKNKU", "decodeFloat", "", "decodeString", "dataAvailable", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DecodeHelper {
    public static final int $stable = 8;
    private final Parcel parcel;

    static {
    }

    public DecodeHelper(String r3) {
        Parcel r0 = Parcel.obtain();
        this.parcel = r0;
        byte[] r4 = Base64.decode(r3, 0);
        r0.unmarshall(r4, 0, r4.length);
        r0.setDataPosition(0);
    }

    public final SpanStyle decodeSpanStyle() {
        MutableSpanStyle r0 = new MutableSpanStyle(0, 0, null, null, null, null, null, 0, null, null, null, 0, null, null, 16383, null);
    L4:
        if (this.parcel.dataAvail() <= 1) goto L61;
        byte r2 = decodeByte();
        if (r2 == 1) goto L8;
        if (r2 == 2) goto L13;
        if (r2 == 3) goto L18;
        if (r2 == 4) goto L22;
        if (r2 == 5) goto L26;
        if (r2 == 6) goto L30;
        if (r2 == 7) goto L34;
        if (r2 == 8) goto L38;
        if (r2 == 9) goto L43;
        if (r2 == 10) goto L48;
        if (r2 == 11) goto L53;
        if (r2 != 12) goto L4;
        if (dataAvailable() < 20) goto L61;
        r0.setShadow(decodeShadow());
        goto L4
    L53:
        if (dataAvailable() < 4) goto L61;
        r0.setTextDecoration(decodeTextDecoration());
        goto L4
    L48:
        if (dataAvailable() < 8) goto L61;
        r0.m806setBackground8_81llA(m789decodeColor0d7_KjU());
        goto L4
    L43:
        if (dataAvailable() < 8) goto L61;
        r0.setTextGeometricTransform(decodeTextGeometricTransform());
        goto L4
    L38:
        if (dataAvailable() < 4) goto L61;
        r0.m807setBaselineShift_isdbwI(BaselineShift.box-impl(m787decodeBaselineShifty9eOQZs()));
        goto L4
    L34:
        if (dataAvailable() < 5) goto L61;
        r0.m812setLetterSpacingR2X_6o(m792decodeTextUnitXSAIIZE());
        goto L4
    L30:
        r0.setFontFeatureSettings(decodeString());
        goto L4
    L26:
        if (dataAvailable() < 1) goto L61;
        r0.m811setFontSynthesistDdu0R4(FontSynthesis.box-impl(m791decodeFontSynthesisGVVA2EU()));
        goto L4
    L22:
        if (dataAvailable() < 1) goto L61;
        r0.m810setFontStylemLjRB2g(FontStyle.box-impl(m790decodeFontStyle_LCdwA()));
        goto L4
    L18:
        if (dataAvailable() < 4) goto L61;
        r0.setFontWeight(decodeFontWeight());
        goto L4
    L13:
        if (dataAvailable() < 5) goto L61;
        r0.m809setFontSizeR2X_6o(m792decodeTextUnitXSAIIZE());
        goto L4
    L8:
        if (dataAvailable() < 8) goto L61;
        r0.m808setColor8_81llA(m789decodeColor0d7_KjU());
    L61:
        return r0.toSpanStyle();
    }

    /* JADX INFO: renamed from: decodeColor-0d7_KjU, reason: not valid java name */
    public final long m789decodeColor0d7_KjU() {
        return AndroidColor_androidKt.fromColorLong(Color.Companion, this.parcel.readLong());
    }

    /* JADX INFO: renamed from: decodeTextUnit-XSAIIZE, reason: not valid java name */
    public final long m792decodeTextUnitXSAIIZE() {
        byte r0 = decodeByte();
        if (r0 != 1) goto L6;
        long r1 = TextUnitType.Companion.getSp-UIouoOA();
    L10:
        if (TextUnitType.equals-impl0(r1, TextUnitType.Companion.getUnspecified-UIouoOA()) == false) goto L14;
        return TextUnit.Companion.getUnspecified-XSAIIZE();
    L14:
        return TextUnitKt.TextUnit-anM5pPY(decodeFloat(), r1);
    L6:
        if (r0 != 2) goto L8;
        r1 = TextUnitType.Companion.getEm-UIouoOA();
        goto L10
    L8:
        r1 = TextUnitType.Companion.getUnspecified-UIouoOA();
        goto L10
    }

    public final FontWeight decodeFontWeight() {
        return new FontWeight(decodeInt());
    }

    /* JADX INFO: renamed from: decodeFontStyle-_-LCdwA, reason: not valid java name */
    public final int m790decodeFontStyle_LCdwA() {
        byte r1 = decodeByte();
        if (r1 != 0) goto L7;
        return FontStyle.Companion.getNormal-_-LCdwA();
    L7:
        if (r1 != 1) goto L11;
        return FontStyle.Companion.getItalic-_-LCdwA();
    L11:
        return FontStyle.Companion.getNormal-_-LCdwA();
    }

    /* JADX INFO: renamed from: decodeFontSynthesis-GVVA2EU, reason: not valid java name */
    public final int m791decodeFontSynthesisGVVA2EU() {
        byte r1 = decodeByte();
        if (r1 != 0) goto L7;
        return FontSynthesis.Companion.getNone-GVVA2EU();
    L7:
        if (r1 != 1) goto L11;
        return FontSynthesis.Companion.getAll-GVVA2EU();
    L11:
        if (r1 != 3) goto L15;
        return FontSynthesis.Companion.getStyle-GVVA2EU();
    L15:
        if (r1 != 2) goto L19;
        return FontSynthesis.Companion.getWeight-GVVA2EU();
    L19:
        return FontSynthesis.Companion.getNone-GVVA2EU();
    }

    /* JADX INFO: renamed from: decodeBaselineShift-y9eOQZs, reason: not valid java name */
    private final float m787decodeBaselineShifty9eOQZs() {
        return BaselineShift.constructor-impl(decodeFloat());
    }

    private final TextGeometricTransform decodeTextGeometricTransform() {
        return new TextGeometricTransform(decodeFloat(), decodeFloat());
    }

    private final TextDecoration decodeTextDecoration() {
        int r4 = decodeInt();
        if ((TextDecoration.Companion.getLineThrough().getMask() & r4) == 0) goto L5;
        boolean r0 = true;
    L7:
        if ((r4 & TextDecoration.Companion.getUnderline().getMask()) == 0) goto L9;
        boolean r5 = true;
    L10:
        if (r0 == false) goto L14;
        if (r5 == false) goto L14;
        return TextDecoration.Companion.combine(CollectionsKt.listOf(new TextDecoration[]{TextDecoration.Companion.getLineThrough(), TextDecoration.Companion.getUnderline()}));
    L14:
        if (r0 == true) goto L16;
        if (r5 == false) goto L21;
        return TextDecoration.Companion.getUnderline();
    L21:
        return TextDecoration.Companion.getNone();
    L16:
        return TextDecoration.Companion.getLineThrough();
    L9:
        r5 = false;
        goto L10
    L5:
        r0 = false;
        goto L7
    }

    private final Shadow decodeShadow() {
        long r1 = m789decodeColor0d7_KjU();
        float r3 = decodeFloat();
        float r4 = decodeFloat();
        long r5 = Float.floatToRawIntBits(r3);
        return new Shadow(r1, Offset.constructor-impl((((long) Float.floatToRawIntBits(r4)) & 4294967295L) | (r5 << 32)), decodeFloat(), null);
    }

    private final byte decodeByte() {
        return this.parcel.readByte();
    }

    private final int decodeInt() {
        return this.parcel.readInt();
    }

    /* JADX INFO: renamed from: decodeULong-s-VKNKU, reason: not valid java name */
    private final long m788decodeULongsVKNKU() {
        return ULong.constructor-impl(this.parcel.readLong());
    }

    private final float decodeFloat() {
        return this.parcel.readFloat();
    }

    private final String decodeString() {
        return this.parcel.readString();
    }

    private final int dataAvailable() {
        return this.parcel.dataAvail();
    }
}
