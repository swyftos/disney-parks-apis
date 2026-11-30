package p000;

import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αδδδααδ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final /* synthetic */ class C0221 extends FunctionReference implements Function1<String, Object> {
    public C0221(Context context) {
        super(1, context);
    }

    public final String getName() {
        return C0441.m1559040F040F040F("U(\u0003OC\t,\"\u0004/9.\u0004rV8", (char) (C0420.m1522046D046D() ^ 831682925), (char) (C0420.m1522046D046D() ^ 831682821));
    }

    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinClass(Context.class);
    }

    public final String getSignature() {
        return C0441.m1557040F040F040F040F("\u001bNxsWe\u00020TM\u001cFf\r$B x4G\u0018\u0018\u0002z\f.bF\b]v\n,XHS3dwJP2->f\u0015x4c!8Q z", (char) (C0421.m1523046D046D046D046D() ^ (-2116079767)), (char) (C0420.m1522046D046D() ^ 831682907), (char) (C0418.m1516046D046D046D() ^ 1672317490));
    }

    /* JADX INFO: renamed from: ЙЙЙЙ0419Й0419, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final Object invoke(String str) {
        Intrinsics.checkParameterIsNotNull(str, C0441.m1557040F040F040F040F("3t", (char) (C0418.m1516046D046D046D() ^ 1672317669), (char) (C0421.m1523046D046D046D046D() ^ (-2116079669)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
        return ((Context) ((FunctionReference) this).receiver).getSystemService(str);
    }
}
