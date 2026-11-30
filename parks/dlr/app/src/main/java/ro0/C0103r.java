package ro0;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg0.MarkdownComponentModel;
import lg0.e;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001qg0.e0;
import p001qg0.i0;
import qo0.a;
import qo0.c;
import vo0.b;

/* JADX INFO: renamed from: kg0.r, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a;\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lro0/a;", "node", "Llg0/e;", "components", "", "content", "", "includeSpacer", "skipLinkDefinition", "a", "(Lro0/a;Llg0/e;Ljava/lang/String;ZZLn1/m;II)Z", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownExtension.kt\ncom/mikepenz/markdown/compose/MarkdownExtensionKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,95:1\n75#2:96\n75#2:97\n1869#3,2:98\n*S KotlinDebug\n*F\n+ 1 MarkdownExtension.kt\ncom/mikepenz/markdown/compose/MarkdownExtensionKt\n*L\n54#1:96\n57#1:97\n89#1:98,2\n*E\n"})
public final class C0103r {
    /* JADX WARN: Code duplicated, block: B:88:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:91:0x02b1 A[LOOP:0: B:89:0x02ab->B:91:0x02b1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:94:0x02d3  */
    public static final boolean a(@NotNull a aVar, @NotNull e eVar, @NotNull String str, boolean z, boolean z2, @Nullable m mVar, int i, int i2) {
        Unit unit;
        boolean z3;
        Iterator it;
        m mVar2 = mVar;
        Intrinsics.checkNotNullParameter(aVar, "node");
        Intrinsics.checkNotNullParameter(eVar, "components");
        Intrinsics.checkNotNullParameter(str, "content");
        mVar2.s(-666637068);
        boolean z4 = (i2 & 8) != 0 ? true : z;
        boolean z5 = (i2 & 16) != 0 ? true : z2;
        if (w.P()) {
            w.Y(-666637068, i, -1, "com.mikepenz.markdown.compose.MarkdownElement (MarkdownExtension.kt:49)");
        }
        MarkdownComponentModel markdownComponentModel = new MarkdownComponentModel(str, aVar, (i0) mVar2.l(w2.O()), null, 8, null);
        mVar2.s(-688083262);
        if (z4) {
            l3.a(i3.i(androidx.compose.ui.e.a, ((e0) mVar2.l(w2.N())).getBlock()), mVar2, 0);
        }
        mVar2.q();
        a type = aVar.getType();
        if (Intrinsics.areEqual(type, qo0.e.b)) {
            mVar2.s(-688079201);
            eVar.getText().invoke(markdownComponentModel, mVar2, 0);
            mVar2.q();
        } else if (Intrinsics.areEqual(type, qo0.e.q)) {
            mVar2.s(-688077986);
            eVar.p().invoke(markdownComponentModel, mVar2, 0);
            mVar2.q();
        } else if (Intrinsics.areEqual(type, c.g)) {
            mVar2.s(-688076572);
            eVar.s().invoke(markdownComponentModel, mVar2, 0);
            mVar2.q();
        } else if (Intrinsics.areEqual(type, c.h)) {
            mVar2.s(-688074972);
            eVar.b().invoke(markdownComponentModel, mVar2, 0);
            mVar2.q();
        } else if (Intrinsics.areEqual(type, c.z)) {
            mVar2.s(-688073533);
            eVar.e().invoke(markdownComponentModel, mVar2, 0);
            mVar2.q();
        } else if (Intrinsics.areEqual(type, c.A)) {
            mVar2.s(-688072125);
            eVar.j().invoke(markdownComponentModel, mVar2, 0);
            mVar2.q();
        } else if (Intrinsics.areEqual(type, c.B)) {
            mVar2.s(-688070717);
            eVar.i().invoke(markdownComponentModel, mVar2, 0);
            mVar2.q();
        } else if (Intrinsics.areEqual(type, c.C)) {
            mVar2.s(-688069309);
            eVar.h().invoke(markdownComponentModel, mVar2, 0);
            mVar2.q();
        } else if (Intrinsics.areEqual(type, c.D)) {
            mVar2.s(-688067901);
            eVar.f().invoke(markdownComponentModel, mVar2, 0);
            mVar2.q();
        } else if (Intrinsics.areEqual(type, c.E)) {
            mVar2.s(-688066493);
            eVar.k().invoke(markdownComponentModel, mVar2, 0);
            mVar2.q();
        } else if (Intrinsics.areEqual(type, c.x)) {
            mVar2.s(-688064983);
            eVar.n().invoke(markdownComponentModel, mVar2, 0);
            mVar2.q();
        } else if (Intrinsics.areEqual(type, c.y)) {
            mVar2.s(-688063287);
            eVar.m().invoke(markdownComponentModel, mVar2, 0);
            mVar2.q();
        } else if (Intrinsics.areEqual(type, c.f)) {
            mVar2.s(-688061499);
            eVar.c().invoke(markdownComponentModel, mVar2, 0);
            mVar2.q();
        } else if (Intrinsics.areEqual(type, c.k)) {
            mVar2.s(-688059900);
            eVar.d().invoke(markdownComponentModel, mVar2, 0);
            mVar2.q();
        } else if (Intrinsics.areEqual(type, c.d)) {
            mVar2.s(-688058234);
            eVar.o().invoke(markdownComponentModel, mVar2, 0);
            mVar2.q();
        } else if (Intrinsics.areEqual(type, c.c)) {
            mVar2.s(-688056440);
            eVar.r().invoke(markdownComponentModel, mVar2, 0);
            mVar2.q();
        } else if (Intrinsics.areEqual(type, c.v)) {
            mVar2.s(-688054880);
            eVar.getImage().invoke(markdownComponentModel, mVar2, 0);
            mVar2.q();
        } else if (Intrinsics.areEqual(type, c.n)) {
            mVar2.s(145178168);
            if (!z5) {
                eVar.g().invoke(markdownComponentModel, mVar2, 0);
            }
            mVar2.q();
        } else {
            if (!Intrinsics.areEqual(type, qo0.e.C)) {
                if (Intrinsics.areEqual(type, b.c)) {
                    mVar2.s(-688046944);
                    eVar.a().invoke(markdownComponentModel, mVar2, 0);
                    mVar2.q();
                } else {
                    mVar2.s(145412249);
                    Function4<a, MarkdownComponentModel, m, Integer, Unit> custom = eVar.getCustom();
                    if (custom == null) {
                        unit = null;
                    } else {
                        custom.invoke(aVar.getType(), markdownComponentModel, mVar2, 0);
                        unit = Unit.INSTANCE;
                    }
                    boolean z6 = unit != null;
                    mVar2.q();
                    z3 = z6;
                }
                if (!z3) {
                    it = aVar.getChildren().iterator();
                    while (it.hasNext()) {
                        boolean z7 = z4;
                        boolean z8 = z5;
                        a((a) it.next(), eVar, str, z7, z8, mVar2, i & 65520, 0);
                        mVar2 = mVar;
                        z5 = z8;
                        z4 = z7;
                    }
                }
                if (w.P()) {
                    w.X();
                }
                mVar.q();
                return z3;
            }
            mVar2.s(-688048535);
            eVar.l().invoke(markdownComponentModel, mVar2, 0);
            mVar2.q();
        }
        z3 = true;
        if (!z3) {
            it = aVar.getChildren().iterator();
            while (it.hasNext()) {
                boolean z9 = z4;
                boolean z10 = z5;
                a((a) it.next(), eVar, str, z9, z10, mVar2, i & 65520, 0);
                mVar2 = mVar;
                z5 = z10;
                z4 = z9;
            }
        }
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return z3;
    }
}
