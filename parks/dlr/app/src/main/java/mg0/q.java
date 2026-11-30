package mg0;

import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a1\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "content", "Lro0/a;", "node", "Lj3/g3;", ComposeSessionReplayConstants.CSS.STYLE, "Lqo0/a;", "contentChildType", "", "c", "(Ljava/lang/String;Lro0/a;Lj3/g3;Lqo0/a;Ln1/m;II)V", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownHeader.kt\ncom/mikepenz/markdown/compose/elements/MarkdownHeaderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,27:1\n1247#2,6:28\n*S KotlinDebug\n*F\n+ 1 MarkdownHeader.kt\ncom/mikepenz/markdown/compose/elements/MarkdownHeaderKt\n*L\n19#1:28,6\n*E\n"})
public final class q {
    public static final void c(@NotNull final String str, @NotNull final ro0.a aVar, @NotNull final g3 g3Var, @Nullable qo0.a aVar2, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        qo0.a aVar3;
        final qo0.a aVar4;
        int i4;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Intrinsics.checkNotNullParameter(g3Var, ComposeSessionReplayConstants.CSS.STYLE);
        n1.m mVarA = mVar.A(346510580);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= mVarA.changed(aVar) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= mVarA.changed(g3Var) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                aVar3 = aVar2;
                if (mVarA.changed(aVar3)) {
                    i4 = 2048;
                }
                i3 |= i4;
            } else {
                aVar3 = aVar2;
            }
            i4 = Defaults.RESPONSE_BODY_LIMIT;
            i3 |= i4;
        } else {
            aVar3 = aVar2;
        }
        if ((i3 & 1171) == 1170 && mVarA.b()) {
            mVarA.n();
            aVar4 = aVar3;
        } else {
            mVarA.Q();
            if ((i & 1) != 0 && !mVarA.p()) {
                mVarA.n();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
            } else if ((i2 & 8) != 0) {
                aVar3 = qo0.e.t;
                i3 &= -7169;
            }
            qo0.a aVar5 = aVar3;
            int i5 = i3;
            aVar4 = aVar5;
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(346510580, i5, -1, "com.mikepenz.markdown.compose.elements.MarkdownHeader (MarkdownHeader.kt:17)");
            }
            androidx.compose.ui.e.a aVar6 = androidx.compose.ui.e.a;
            mVarA.s(1849434622);
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: mg0.o
                    public final Object invoke(Object obj) {
                        return q.d((g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            mVarA.q();
            u0.k(str, aVar, g3Var, g3.u.f(aVar6, false, (Function1) objN, 1, (Object) null), aVar4, null, mVarA, (i5 & 1022) | ((i5 << 3) & 57344), 32);
            if (n1.w.P()) {
                n1.w.X();
            }
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mg0.p
                public final Object invoke(Object obj, Object obj2) {
                    return q.e(str, aVar, g3Var, aVar4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.u(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(String str, ro0.a aVar, g3 g3Var, qo0.a aVar2, int i, int i2, n1.m mVar, int i3) {
        c(str, aVar, g3Var, aVar2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
