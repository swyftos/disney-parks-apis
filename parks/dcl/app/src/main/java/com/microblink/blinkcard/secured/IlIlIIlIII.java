package com.microblink.blinkcard.secured;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class IlIlIIlIII {
    public final IIIlIIIIII IlIllIlIIl;
    public final boolean IllIIIIllI;
    public final boolean IllIIIllII;
    public final boolean llIIIlllll;
    public final IIIlIIIIII llIIlIlIIl;

    public IlIlIIlIII(String str) {
        this.llIIlIlIIl = null;
        this.IlIllIlIIl = null;
        this.IllIIIllII = false;
        this.llIIIlllll = true;
        this.IllIIIIllI = true;
        if (str == null || str.length() == 0) {
            throw new NullPointerException("Interval expression cannot be null nor empty!");
        }
        String strTrim = str.trim();
        if ("*".equals(strTrim)) {
            this.IllIIIllII = true;
            return;
        }
        if (strTrim.charAt(0) == '[') {
            this.llIIIlllll = true;
        } else {
            if (strTrim.charAt(0) != '<') {
                throw new IllegalArgumentException("Invalid version interval: ".concat(strTrim));
            }
            this.llIIIlllll = false;
        }
        int length = strTrim.length() - 1;
        if (strTrim.charAt(length) == ']') {
            this.IllIIIIllI = true;
        } else {
            if (strTrim.charAt(length) != '>') {
                throw new IllegalArgumentException("Invalid version interval: ".concat(strTrim));
            }
            this.IllIIIIllI = false;
        }
        String[] strArrSplit = strTrim.substring(1, length).split(AnalyticsConstants.ANALYTICS_DELIMITER);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Invalid version interval: ".concat(strTrim));
        }
        if (!"*".equals(strArrSplit[0])) {
            this.llIIlIlIIl = new IIIlIIIIII(strArrSplit[0]);
        }
        if ("*".equals(strArrSplit[1])) {
            return;
        }
        this.IlIllIlIIl = new IIIlIIIIII(strArrSplit[1]);
    }

    public final boolean llIIlIlIIl(IIIlIIIIII iIIlIIIIII) {
        if (this.IllIIIllII) {
            return true;
        }
        IIIlIIIIII iIIlIIIIII2 = this.llIIlIlIIl;
        if (iIIlIIIIII2 != null && (!this.llIIIlllll ? iIIlIIIIII.IlIllIlIIl(iIIlIIIIII2) : iIIlIIIIII.llIIlIlIIl(iIIlIIIIII2))) {
            return false;
        }
        IIIlIIIIII iIIlIIIIII3 = this.IlIllIlIIl;
        return iIIlIIIIII3 == null || (!this.IllIIIIllI ? !iIIlIIIIII3.IlIllIlIIl(iIIlIIIIII) : !iIIlIIIIII3.llIIlIlIIl(iIIlIIIIII));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.IllIIIllII) {
            sb.append('*');
        } else {
            if (this.llIIIlllll) {
                sb.append(AbstractJsonLexerKt.BEGIN_LIST);
            } else {
                sb.append(Typography.less);
            }
            IIIlIIIIII iIIlIIIIII = this.llIIlIlIIl;
            if (iIIlIIIIII != null) {
                sb.append(iIIlIIIIII.toString());
            } else {
                sb.append('*');
            }
            sb.append(AbstractJsonLexerKt.COMMA);
            IIIlIIIIII iIIlIIIIII2 = this.IlIllIlIIl;
            if (iIIlIIIIII2 != null) {
                sb.append(iIIlIIIIII2.toString());
            } else {
                sb.append('*');
            }
            if (this.IllIIIIllI) {
                sb.append(AbstractJsonLexerKt.END_LIST);
            } else {
                sb.append(Typography.greater);
            }
        }
        return sb.toString();
    }
}
