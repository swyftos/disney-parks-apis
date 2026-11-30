package com.disney.wdpro.photopasslib.common.ui;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.l3;
import androidx.compose.ui.c;
import androidx.compose.ui.platform.x2;
import b2.e;
import com.disney.wdpro.photopasslib.common.ui.TextWithIconKt;
import e3.d;
import i1.jg;
import i1.p7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.h;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/photopasslib/common/ui/TextWithIconProperties;", "properties", "", "accessibilityId", "", "TextWithIcon", "(Lcom/disney/wdpro/photopasslib/common/ui/TextWithIconProperties;Ljava/lang/String;Ln1/m;I)V", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextWithIcon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextWithIcon.kt\ncom/disney/wdpro/photopasslib/common/ui/TextWithIconKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,48:1\n99#2:49\n95#2,10:50\n106#2:90\n80#3,6:60\n87#3,3:75\n90#3,2:84\n94#3:89\n391#4,9:66\n400#4,3:86\n4360#5,6:78\n*S KotlinDebug\n*F\n+ 1 TextWithIcon.kt\ncom/disney/wdpro/photopasslib/common/ui/TextWithIconKt\n*L\n24#1:49\n24#1:50,10\n24#1:90\n24#1:60,6\n24#1:75,3\n24#1:84,2\n24#1:89\n24#1:66,9\n24#1:86,3\n24#1:78,6\n*E\n"})
public final class TextWithIconKt {
    public static final void TextWithIcon(@NotNull final TextWithIconProperties textWithIconProperties, @NotNull final String str, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(textWithIconProperties, "properties");
        Intrinsics.checkNotNullParameter(str, "accessibilityId");
        m mVarA = mVar.A(689427606);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(textWithIconProperties) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(689427606, i2, -1, "com.disney.wdpro.photopasslib.common.ui.TextWithIcon (TextWithIcon.kt:22)");
            }
            e.c cVarI = e.a.i();
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            d0 d0VarB = c3.b(j.a.j(), cVarI, mVarA, 48);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = c.e(mVarA, aVar);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g3 g3Var = g3.a;
            p7.d(d.c(textWithIconProperties.getIcon(), mVarA, 0), (String) null, x2.a(i3.r(aVar, textWithIconProperties.getIconSize()), str), textWithIconProperties.getIconColor(), mVarA, 48, 0);
            l3.a(i3.w(aVar, textWithIconProperties.getSpaceInBetween()), mVarA, 0);
            jg.j(textWithIconProperties.getText(), (androidx.compose.ui.e) null, textWithIconProperties.getTextColor(), (p0.i3) null, textWithIconProperties.getTextSize(), (z) null, e0.b.b(), (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA, 1572864, 0, 262058);
            mVarA = mVarA;
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: t40.b
                public final Object invoke(Object obj, Object obj2) {
                    return TextWithIconKt.TextWithIcon$lambda$1(textWithIconProperties, str, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TextWithIcon$lambda$1(TextWithIconProperties textWithIconProperties, String str, int i, m mVar, int i2) {
        TextWithIcon(textWithIconProperties, str, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
