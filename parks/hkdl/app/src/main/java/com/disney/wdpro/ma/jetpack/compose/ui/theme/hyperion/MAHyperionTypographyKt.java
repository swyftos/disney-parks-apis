package com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion;

import com.disney.wdpro.ma.jetpack.compose.R;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypographyKt;
import com.google.ar.core.ImageMetadata;
import k1.b0;
import k1.g2;
import k3.d0;
import k3.k;
import k3.l;
import k3.m;
import k3.s;
import k3.y;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0001\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\" \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lk3/l;", "MAFontFamily", "Lk3/l;", "getMAFontFamily", "()Lk3/l;", "Lk1/g2;", "Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography;", "LocalHyperionTypography", "Lk1/g2;", "getLocalHyperionTypography", "()Lk1/g2;", "ma-jetpack-compose_release"}, k = ImageMetadata.COLOR_CORRECTION_GAINS, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
public final class MAHyperionTypographyKt {
    private static final g2<MAHyperionTypography> LocalHyperionTypography;
    private static final l MAFontFamily;

    static {
        int i = R.font.inspiretwdc_light;
        d0.a aVar = d0.b;
        k kVarB = s.b(i, aVar.h(), 0, 0, 12, (Object) null);
        int i2 = R.font.inspiretwdc_light_italic;
        d0 d0VarH = aVar.h();
        y.a aVar2 = y.b;
        MAFontFamily = m.b(new k[]{kVarB, s.b(i2, d0VarH, aVar2.a(), 0, 8, (Object) null), s.b(R.font.inspiretwdc_light, aVar.f(), 0, 0, 12, (Object) null), s.b(R.font.inspiretwdc_light_italic, aVar.f(), aVar2.a(), 0, 8, (Object) null), s.b(R.font.inspiretwdc_heavy, aVar.b(), 0, 0, 12, (Object) null), s.b(R.font.inspiretwdc_heavy_italic, aVar.b(), aVar2.a(), 0, 8, (Object) null), s.b(R.font.inspiretwdc_black, aVar.a(), 0, 0, 12, (Object) null), s.b(R.font.inspiretwdc_black_italic, aVar.a(), aVar2.a(), 0, 8, (Object) null)});
        LocalHyperionTypography = b0.j(new Function0() { // from class: gx.d
            public final Object invoke() {
                return MAHyperionTypographyKt.LocalHyperionTypography$lambda$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MAHyperionTypography LocalHyperionTypography$lambda$0() {
        return new MAHyperionTypography();
    }

    public static final g2<MAHyperionTypography> getLocalHyperionTypography() {
        return LocalHyperionTypography;
    }

    public static final l getMAFontFamily() {
        return MAFontFamily;
    }
}
