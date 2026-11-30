package com.google.android.exoplayer2.text.ttml;

import android.text.TextUtils;
import com.google.common.base.c;
import com.google.common.collect.e1;
import com.google.common.collect.h1;
import com.google.common.collect.t2;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
final class TextEmphasis {
    public static final int MARK_SHAPE_AUTO = -1;
    public static final int POSITION_OUTSIDE = -2;
    public final int markFill;
    public final int markShape;
    public final int position;
    private static final Pattern WHITESPACE_PATTERN = Pattern.compile("\\s+");
    private static final e1<String> SINGLE_STYLE_VALUES = e1.B(TtmlNode.TEXT_EMPHASIS_AUTO, "none");
    private static final e1<String> MARK_SHAPE_VALUES = e1.C(TtmlNode.TEXT_EMPHASIS_MARK_DOT, TtmlNode.TEXT_EMPHASIS_MARK_SESAME, TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
    private static final e1<String> MARK_FILL_VALUES = e1.B(TtmlNode.TEXT_EMPHASIS_MARK_FILLED, TtmlNode.TEXT_EMPHASIS_MARK_OPEN);
    private static final e1<String> POSITION_VALUES = e1.C(TtmlNode.ANNOTATION_POSITION_AFTER, TtmlNode.ANNOTATION_POSITION_BEFORE, TtmlNode.ANNOTATION_POSITION_OUTSIDE);

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Position {
    }

    private TextEmphasis(int i, int i2, int i3) {
        this.markShape = i;
        this.markFill = i2;
        this.position = i3;
    }

    public static TextEmphasis parse(String str) {
        if (str == null) {
            return null;
        }
        String strF = c.f(str.trim());
        if (strF.isEmpty()) {
            return null;
        }
        return parseWords(e1.v(TextUtils.split(strF, WHITESPACE_PATTERN)));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    /* JADX WARN: Code duplicated, block: B:27:0x006e  */
    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00da  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ee  */
    private static TextEmphasis parseWords(e1<String> e1Var) {
        int i;
        t2.e eVarE;
        int i2;
        t2.e eVarE2;
        t2.e eVarE3;
        String str;
        int iHashCode;
        int i3;
        String str2;
        int iHashCode2;
        String str3;
        int iHashCode3;
        String str4 = (String) h1.h(t2.e(POSITION_VALUES, e1Var), TtmlNode.ANNOTATION_POSITION_OUTSIDE);
        int iHashCode4 = str4.hashCode();
        int i4 = 1;
        if (iHashCode4 != -1392885889) {
            if (iHashCode4 != -1106037339) {
                if (iHashCode4 == 92734940 && str4.equals(TtmlNode.ANNOTATION_POSITION_AFTER)) {
                    i = 2;
                }
            } else if (str4.equals(TtmlNode.ANNOTATION_POSITION_OUTSIDE)) {
                i = -2;
            }
            eVarE = t2.e(SINGLE_STYLE_VALUES, e1Var);
            i2 = -1;
            if (!eVarE.isEmpty()) {
                str3 = (String) eVarE.iterator().next();
                iHashCode3 = str3.hashCode();
                if (iHashCode3 != 3005871) {
                    str3.equals(TtmlNode.TEXT_EMPHASIS_AUTO);
                } else if (iHashCode3 == 3387192 && str3.equals("none")) {
                    i2 = 0;
                }
                return new TextEmphasis(i2, 0, i);
            }
            eVarE2 = t2.e(MARK_FILL_VALUES, e1Var);
            eVarE3 = t2.e(MARK_SHAPE_VALUES, e1Var);
            if (!eVarE2.isEmpty() && eVarE3.isEmpty()) {
                return new TextEmphasis(-1, 0, i);
            }
            str = (String) h1.h(eVarE2, TtmlNode.TEXT_EMPHASIS_MARK_FILLED);
            iHashCode = str.hashCode();
            if (iHashCode != -1274499742) {
                if (iHashCode == 3417674 && str.equals(TtmlNode.TEXT_EMPHASIS_MARK_OPEN)) {
                    i3 = 2;
                }
                str2 = (String) h1.h(eVarE3, TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
                iHashCode2 = str2.hashCode();
                if (iHashCode2 != -1360216880) {
                    str2.equals(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
                } else if (iHashCode2 != -905816648) {
                    if (iHashCode2 == 99657 && str2.equals(TtmlNode.TEXT_EMPHASIS_MARK_DOT)) {
                        i4 = 2;
                    }
                } else if (str2.equals(TtmlNode.TEXT_EMPHASIS_MARK_SESAME)) {
                    i4 = 3;
                }
                return new TextEmphasis(i4, i3, i);
            }
            str.equals(TtmlNode.TEXT_EMPHASIS_MARK_FILLED);
            i3 = 1;
            str2 = (String) h1.h(eVarE3, TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
            iHashCode2 = str2.hashCode();
            if (iHashCode2 != -1360216880) {
                str2.equals(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
            } else if (iHashCode2 != -905816648) {
                if (iHashCode2 == 99657) {
                    i4 = 2;
                }
            } else if (str2.equals(TtmlNode.TEXT_EMPHASIS_MARK_SESAME)) {
                i4 = 3;
            }
            return new TextEmphasis(i4, i3, i);
        }
        str4.equals(TtmlNode.ANNOTATION_POSITION_BEFORE);
        i = 1;
        eVarE = t2.e(SINGLE_STYLE_VALUES, e1Var);
        i2 = -1;
        if (!eVarE.isEmpty()) {
            str3 = (String) eVarE.iterator().next();
            iHashCode3 = str3.hashCode();
            if (iHashCode3 != 3005871) {
                str3.equals(TtmlNode.TEXT_EMPHASIS_AUTO);
            } else if (iHashCode3 == 3387192) {
                i2 = 0;
            }
            return new TextEmphasis(i2, 0, i);
        }
        eVarE2 = t2.e(MARK_FILL_VALUES, e1Var);
        eVarE3 = t2.e(MARK_SHAPE_VALUES, e1Var);
        if (!eVarE2.isEmpty()) {
        }
        str = (String) h1.h(eVarE2, TtmlNode.TEXT_EMPHASIS_MARK_FILLED);
        iHashCode = str.hashCode();
        if (iHashCode != -1274499742) {
            if (iHashCode == 3417674) {
                i3 = 2;
            }
            str2 = (String) h1.h(eVarE3, TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
            iHashCode2 = str2.hashCode();
            if (iHashCode2 != -1360216880) {
                str2.equals(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
            } else if (iHashCode2 != -905816648) {
                if (iHashCode2 == 99657) {
                    i4 = 2;
                }
            } else if (str2.equals(TtmlNode.TEXT_EMPHASIS_MARK_SESAME)) {
                i4 = 3;
            }
            return new TextEmphasis(i4, i3, i);
        }
        str.equals(TtmlNode.TEXT_EMPHASIS_MARK_FILLED);
        i3 = 1;
        str2 = (String) h1.h(eVarE3, TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
        iHashCode2 = str2.hashCode();
        if (iHashCode2 != -1360216880) {
            str2.equals(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
        } else if (iHashCode2 != -905816648) {
            if (iHashCode2 == 99657) {
                i4 = 2;
            }
        } else if (str2.equals(TtmlNode.TEXT_EMPHASIS_MARK_SESAME)) {
            i4 = 3;
        }
        return new TextEmphasis(i4, i3, i);
    }
}
