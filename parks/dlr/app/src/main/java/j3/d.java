package j3;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\u001a#\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\r\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lj3/m0;", "spanStyle", "Lj3/l0;", "paragraphStyle", "Lj3/o0;", "a", "(Lj3/m0;Lj3/l0;)Lj3/o0;", "start", "stop", "", "fraction", "b", "(Lj3/l0;Lj3/l0;F)Lj3/l0;", "c", "(Lj3/m0;Lj3/m0;F)Lj3/m0;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class d {
    @NotNull
    public static final PlatformTextStyle a(@Nullable m0 m0Var, @Nullable PlatformParagraphStyle platformParagraphStyle) {
        return new PlatformTextStyle(m0Var, platformParagraphStyle);
    }

    @NotNull
    public static final PlatformParagraphStyle b(@NotNull PlatformParagraphStyle platformParagraphStyle, @NotNull PlatformParagraphStyle platformParagraphStyle2, float f6) {
        return platformParagraphStyle.getIncludeFontPadding() == platformParagraphStyle2.getIncludeFontPadding() ? platformParagraphStyle : new PlatformParagraphStyle(((n) r2.d(n.d(platformParagraphStyle.getEmojiSupportMatch()), n.d(platformParagraphStyle2.getEmojiSupportMatch()), f6)).getValue(), ((Boolean) r2.d(Boolean.valueOf(platformParagraphStyle.getIncludeFontPadding()), Boolean.valueOf(platformParagraphStyle2.getIncludeFontPadding()), f6)).booleanValue(), null);
    }

    @NotNull
    public static final m0 c(@NotNull m0 m0Var, @NotNull m0 m0Var2, float f6) {
        return m0Var;
    }
}
