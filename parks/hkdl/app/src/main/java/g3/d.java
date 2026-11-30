package g3;

import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\u001a#\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\r\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lg3/h0;", "spanStyle", "Lg3/g0;", "paragraphStyle", "Lg3/i0;", "a", "(Lg3/h0;Lg3/g0;)Lg3/i0;", "start", "stop", "", "fraction", "b", "(Lg3/g0;Lg3/g0;F)Lg3/g0;", "c", "(Lg3/h0;Lg3/h0;F)Lg3/h0;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class d {
    public static final PlatformTextStyle a(h0 h0Var, PlatformParagraphStyle platformParagraphStyle) {
        return new PlatformTextStyle(h0Var, platformParagraphStyle);
    }

    public static final PlatformParagraphStyle b(PlatformParagraphStyle platformParagraphStyle, PlatformParagraphStyle platformParagraphStyle2, float f6) {
        return platformParagraphStyle.getIncludeFontPadding() == platformParagraphStyle2.getIncludeFontPadding() ? platformParagraphStyle : new PlatformParagraphStyle(((j) l2.d(j.d(platformParagraphStyle.getEmojiSupportMatch()), j.d(platformParagraphStyle2.getEmojiSupportMatch()), f6)).getValue(), ((Boolean) l2.d(Boolean.valueOf(platformParagraphStyle.getIncludeFontPadding()), Boolean.valueOf(platformParagraphStyle2.getIncludeFontPadding()), f6)).booleanValue(), null);
    }

    public static final h0 c(h0 h0Var, h0 h0Var2, float f6) {
        return h0Var;
    }
}
