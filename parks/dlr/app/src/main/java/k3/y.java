package k3;

import android.os.Build;
import android.text.StaticLayout;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lk3/y;", "Lk3/f0;", "<init>", "()V", "Lk3/g0;", "params", "Landroid/text/StaticLayout;", "b", "(Lk3/g0;)Landroid/text/StaticLayout;", "layout", "", "useFallbackLineSpacing", "a", "(Landroid/text/StaticLayout;Z)Z", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class y implements f0 {
    @Override // k3.f0
    public boolean a(@NotNull StaticLayout layout, boolean useFallbackLineSpacing) {
        return Build.VERSION.SDK_INT >= 33 ? c0.a(layout) : useFallbackLineSpacing;
    }

    @Override // k3.f0
    @NotNull
    public StaticLayout b(@NotNull g0 params) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(params.getText(), params.getStart(), params.getEnd(), params.getPaint(), params.getWidth());
        builderObtain.setTextDirection(params.getTextDir());
        builderObtain.setAlignment(params.getAlignment());
        builderObtain.setMaxLines(params.getMaxLines());
        builderObtain.setEllipsize(params.getEllipsize());
        builderObtain.setEllipsizedWidth(params.getEllipsizedWidth());
        builderObtain.setLineSpacing(params.getLineSpacingExtra(), params.getLineSpacingMultiplier());
        builderObtain.setIncludePad(params.getIncludePadding());
        builderObtain.setBreakStrategy(params.getBreakStrategy());
        builderObtain.setHyphenationFrequency(params.getHyphenationFrequency());
        builderObtain.setIndents(params.getLeftIndents(), params.getRightIndents());
        int i6 = Build.VERSION.SDK_INT;
        z.a(builderObtain, params.getJustificationMode());
        a0.a(builderObtain, params.getUseFallbackLineSpacing());
        if (i6 >= 33) {
            c0.b(builderObtain, params.getLineBreakStyle(), params.getLineBreakWordStyle());
        }
        if (i6 >= 35) {
            d0.a(builderObtain);
        }
        return builderObtain.build();
    }
}
