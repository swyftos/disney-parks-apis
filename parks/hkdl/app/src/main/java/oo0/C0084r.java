package oo0;

import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import fh0.MarkdownComponentModel;
import fh0.e;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.e0;
import kotlin.i0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import no0.a;
import no0.c;
import so0.b;

/* JADX INFO: renamed from: eh0.r, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a;\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Loo0/a;", "node", "Lfh0/e;", "components", MMEConstants.EMPTY, "content", MMEConstants.EMPTY, "includeSpacer", "skipLinkDefinition", "a", "(Loo0/a;Lfh0/e;Ljava/lang/String;ZZLandroidx/compose/runtime/Composer;II)Z", "multiplatform-markdown-renderer_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownExtension.kt\ncom/mikepenz/markdown/compose/MarkdownExtensionKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,95:1\n75#2:96\n75#2:97\n1869#3,2:98\n*S KotlinDebug\n*F\n+ 1 MarkdownExtension.kt\ncom/mikepenz/markdown/compose/MarkdownExtensionKt\n*L\n54#1:96\n57#1:97\n89#1:98,2\n*E\n"})
public final class C0084r {
    /* JADX WARN: Code duplicated, block: B:88:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:91:0x02b1 A[LOOP:0: B:89:0x02ab->B:91:0x02b1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:94:0x02d3  */
    public static final boolean a(a aVar, e eVar, String str, boolean z, boolean z2, Composer composer, int i, int i2) {
        Unit unit;
        boolean z3;
        Iterator it;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(aVar, "node");
        Intrinsics.checkNotNullParameter(eVar, "components");
        Intrinsics.checkNotNullParameter(str, "content");
        composer2.v(-666637068);
        boolean z4 = (i2 & 8) != 0 ? true : z;
        boolean z5 = (i2 & 16) != 0 ? true : z2;
        if (d.P()) {
            d.Y(-666637068, i, -1, "com.mikepenz.markdown.compose.MarkdownElement (MarkdownExtension.kt:49)");
        }
        MarkdownComponentModel markdownComponentModel = new MarkdownComponentModel(str, aVar, (i0) composer2.p(g2.O()), null, 8, null);
        composer2.v(-688083262);
        if (z4) {
            j3.a(g3.i(Modifier.a, ((e0) composer2.p(g2.N())).getBlock()), composer2, 0);
        }
        composer2.t();
        a type = aVar.getType();
        if (Intrinsics.areEqual(type, no0.e.b)) {
            composer2.v(-688079201);
            eVar.getText().invoke(markdownComponentModel, composer2, 0);
            composer2.t();
        } else if (Intrinsics.areEqual(type, no0.e.q)) {
            composer2.v(-688077986);
            eVar.p().invoke(markdownComponentModel, composer2, 0);
            composer2.t();
        } else if (Intrinsics.areEqual(type, c.g)) {
            composer2.v(-688076572);
            eVar.s().invoke(markdownComponentModel, composer2, 0);
            composer2.t();
        } else if (Intrinsics.areEqual(type, c.h)) {
            composer2.v(-688074972);
            eVar.b().invoke(markdownComponentModel, composer2, 0);
            composer2.t();
        } else if (Intrinsics.areEqual(type, c.z)) {
            composer2.v(-688073533);
            eVar.e().invoke(markdownComponentModel, composer2, 0);
            composer2.t();
        } else if (Intrinsics.areEqual(type, c.A)) {
            composer2.v(-688072125);
            eVar.j().invoke(markdownComponentModel, composer2, 0);
            composer2.t();
        } else if (Intrinsics.areEqual(type, c.B)) {
            composer2.v(-688070717);
            eVar.i().invoke(markdownComponentModel, composer2, 0);
            composer2.t();
        } else if (Intrinsics.areEqual(type, c.C)) {
            composer2.v(-688069309);
            eVar.h().invoke(markdownComponentModel, composer2, 0);
            composer2.t();
        } else if (Intrinsics.areEqual(type, c.D)) {
            composer2.v(-688067901);
            eVar.f().invoke(markdownComponentModel, composer2, 0);
            composer2.t();
        } else if (Intrinsics.areEqual(type, c.E)) {
            composer2.v(-688066493);
            eVar.k().invoke(markdownComponentModel, composer2, 0);
            composer2.t();
        } else if (Intrinsics.areEqual(type, c.x)) {
            composer2.v(-688064983);
            eVar.n().invoke(markdownComponentModel, composer2, 0);
            composer2.t();
        } else if (Intrinsics.areEqual(type, c.y)) {
            composer2.v(-688063287);
            eVar.m().invoke(markdownComponentModel, composer2, 0);
            composer2.t();
        } else if (Intrinsics.areEqual(type, c.f)) {
            composer2.v(-688061499);
            eVar.c().invoke(markdownComponentModel, composer2, 0);
            composer2.t();
        } else if (Intrinsics.areEqual(type, c.k)) {
            composer2.v(-688059900);
            eVar.d().invoke(markdownComponentModel, composer2, 0);
            composer2.t();
        } else if (Intrinsics.areEqual(type, c.d)) {
            composer2.v(-688058234);
            eVar.o().invoke(markdownComponentModel, composer2, 0);
            composer2.t();
        } else if (Intrinsics.areEqual(type, c.c)) {
            composer2.v(-688056440);
            eVar.r().invoke(markdownComponentModel, composer2, 0);
            composer2.t();
        } else if (Intrinsics.areEqual(type, c.v)) {
            composer2.v(-688054880);
            eVar.getImage().invoke(markdownComponentModel, composer2, 0);
            composer2.t();
        } else if (Intrinsics.areEqual(type, c.n)) {
            composer2.v(145178168);
            if (!z5) {
                eVar.g().invoke(markdownComponentModel, composer2, 0);
            }
            composer2.t();
        } else {
            if (!Intrinsics.areEqual(type, no0.e.C)) {
                if (Intrinsics.areEqual(type, b.c)) {
                    composer2.v(-688046944);
                    eVar.a().invoke(markdownComponentModel, composer2, 0);
                    composer2.t();
                } else {
                    composer2.v(145412249);
                    Function4<a, MarkdownComponentModel, Composer, Integer, Unit> custom = eVar.getCustom();
                    if (custom == null) {
                        unit = null;
                    } else {
                        custom.invoke(aVar.getType(), markdownComponentModel, composer2, 0);
                        unit = Unit.INSTANCE;
                    }
                    boolean z6 = unit != null;
                    composer2.t();
                    z3 = z6;
                }
                if (!z3) {
                    it = aVar.getChildren().iterator();
                    while (it.hasNext()) {
                        boolean z7 = z4;
                        boolean z8 = z5;
                        a((a) it.next(), eVar, str, z7, z8, composer2, i & 65520, 0);
                        composer2 = composer;
                        z5 = z8;
                        z4 = z7;
                    }
                }
                if (d.P()) {
                    d.X();
                }
                composer.t();
                return z3;
            }
            composer2.v(-688048535);
            eVar.l().invoke(markdownComponentModel, composer2, 0);
            composer2.t();
        }
        z3 = true;
        if (!z3) {
            it = aVar.getChildren().iterator();
            while (it.hasNext()) {
                boolean z9 = z4;
                boolean z10 = z5;
                a((a) it.next(), eVar, str, z9, z10, composer2, i & 65520, 0);
                composer2 = composer;
                z5 = z10;
                z4 = z9;
            }
        }
        if (d.P()) {
            d.X();
        }
        composer.t();
        return z3;
    }
}
