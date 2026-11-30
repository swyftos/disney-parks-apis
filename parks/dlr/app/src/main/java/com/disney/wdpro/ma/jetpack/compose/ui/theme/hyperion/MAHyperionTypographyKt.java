package com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion;

import com.disney.wdpro.ma.jetpack.compose.R;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypographyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import n1.h0;
import n1.w2;
import n3.e0;
import n3.l;
import n3.m;
import n3.n;
import n3.t;
import n3.z;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0001\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\" \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ln3/m;", "MAFontFamily", "Ln3/m;", "getMAFontFamily", "()Ln3/m;", "Ln1/w2;", "Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography;", "LocalHyperionTypography", "Ln1/w2;", "getLocalHyperionTypography", "()Ln1/w2;", "ma-jetpack-compose_release"}, k = BERTags.INTEGER, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class MAHyperionTypographyKt {

    @NotNull
    private static final w2<MAHyperionTypography> LocalHyperionTypography;

    @NotNull
    private static final m MAFontFamily;

    static {
        int i = R.font.inspiretwdc_light;
        e0.a aVar = e0.b;
        l lVarB = t.b(i, aVar.h(), 0, 0, 12, (Object) null);
        int i2 = R.font.inspiretwdc_light_italic;
        e0 e0VarH = aVar.h();
        z.a aVar2 = z.b;
        MAFontFamily = n.c(new l[]{lVarB, t.b(i2, e0VarH, aVar2.a(), 0, 8, (Object) null), t.b(R.font.inspiretwdc_light, aVar.f(), 0, 0, 12, (Object) null), t.b(R.font.inspiretwdc_light_italic, aVar.f(), aVar2.a(), 0, 8, (Object) null), t.b(R.font.inspiretwdc_heavy, aVar.b(), 0, 0, 12, (Object) null), t.b(R.font.inspiretwdc_heavy_italic, aVar.b(), aVar2.a(), 0, 8, (Object) null), t.b(R.font.inspiretwdc_black, aVar.a(), 0, 0, 12, (Object) null), t.b(R.font.inspiretwdc_black_italic, aVar.a(), aVar2.a(), 0, 8, (Object) null)});
        LocalHyperionTypography = h0.j(new Function0() { // from class: gz.d
            public final Object invoke() {
                return MAHyperionTypographyKt.LocalHyperionTypography$lambda$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MAHyperionTypography LocalHyperionTypography$lambda$0() {
        return new MAHyperionTypography();
    }

    @NotNull
    public static final w2<MAHyperionTypography> getLocalHyperionTypography() {
        return LocalHyperionTypography;
    }

    @NotNull
    public static final m getMAFontFamily() {
        return MAFontFamily;
    }
}
