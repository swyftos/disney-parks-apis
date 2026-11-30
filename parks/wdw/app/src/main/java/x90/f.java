package x90;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import l4.k;
import n3.e0;
import n3.m;
import n3.n;
import n3.t;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\"\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0017"}, d2 = {"Landroid/content/res/TypedArray;", "", "index", "Landroidx/compose/ui/graphics/i0;", "fallbackColor", "b", "(Landroid/content/res/TypedArray;IJ)J", "Lx90/c;", "d", "(Landroid/content/res/TypedArray;I)Lx90/c;", "Landroid/content/res/Resources;", "resourceId", "Ln3/m;", "e", "(Landroid/content/res/Resources;I)Ln3/m;", "weight", "Ln3/e0;", "a", "(I)Ln3/e0;", "Ljava/lang/ThreadLocal;", "Landroid/util/TypedValue;", "Ljava/lang/ThreadLocal;", "tempTypedValue", "appcompat-theme_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class f {

    @NotNull
    private static final ThreadLocal<TypedValue> a = new ThreadLocal<>();

    private static final e0 a(int i) {
        if (i >= 0 && i < 150) {
            return e0.b.i();
        }
        if (150 <= i && i < 250) {
            return e0.b.j();
        }
        if (250 <= i && i < 350) {
            return e0.b.k();
        }
        if (350 <= i && i < 450) {
            return e0.b.l();
        }
        if (450 <= i && i < 550) {
            return e0.b.m();
        }
        if (550 <= i && i < 650) {
            return e0.b.n();
        }
        if (650 <= i && i < 750) {
            return e0.b.o();
        }
        if (750 > i || i >= 850) {
            return (850 > i || i >= 1000) ? e0.b.l() : e0.b.q();
        }
        return e0.b.p();
    }

    public static final long b(@NotNull TypedArray typedArray, int i, long j) {
        Intrinsics.checkNotNullParameter(typedArray, "$this$getComposeColor");
        return typedArray.hasValue(i) ? k0.b(k.b(typedArray, i)) : j;
    }

    public static /* synthetic */ long c(TypedArray typedArray, int i, long j, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j = i0.b.j();
        }
        return b(typedArray, i, j);
    }

    @Nullable
    public static final FontFamilyWithWeight d(@NotNull TypedArray typedArray, int i) {
        Intrinsics.checkNotNullParameter(typedArray, "<this>");
        ThreadLocal<TypedValue> threadLocal = a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        TypedValue typedValue2 = typedValue;
        if (typedArray.getValue(i, typedValue2) && typedValue2.type == 3) {
            CharSequence charSequence = typedValue2.string;
            if (Intrinsics.areEqual(charSequence, C.SANS_SERIF_NAME)) {
                return new FontFamilyWithWeight(m.b.d(), null, 2, null);
            }
            if (Intrinsics.areEqual(charSequence, "sans-serif-thin")) {
                return new FontFamilyWithWeight(m.b.d(), e0.b.h());
            }
            if (Intrinsics.areEqual(charSequence, "sans-serif-light")) {
                return new FontFamilyWithWeight(m.b.d(), e0.b.d());
            }
            if (Intrinsics.areEqual(charSequence, "sans-serif-medium")) {
                return new FontFamilyWithWeight(m.b.d(), e0.b.e());
            }
            if (Intrinsics.areEqual(charSequence, "sans-serif-black")) {
                return new FontFamilyWithWeight(m.b.d(), e0.b.a());
            }
            if (Intrinsics.areEqual(charSequence, C.SERIF_NAME)) {
                return new FontFamilyWithWeight(m.b.e(), null, 2, null);
            }
            if (Intrinsics.areEqual(charSequence, "cursive")) {
                return new FontFamilyWithWeight(m.b.a(), null, 2, null);
            }
            if (Intrinsics.areEqual(charSequence, "monospace")) {
                return new FontFamilyWithWeight(m.b.c(), null, 2, null);
            }
            if (typedValue2.resourceId != 0) {
                CharSequence charSequence2 = typedValue2.string;
                Intrinsics.checkNotNullExpressionValue(charSequence2, "tv.string");
                if (StringsKt.startsWith$default(charSequence2, "res/font", false, 2, (Object) null)) {
                    CharSequence charSequence3 = typedValue2.string;
                    Intrinsics.checkNotNullExpressionValue(charSequence3, "tv.string");
                    if (!StringsKt.endsWith$default(charSequence3, ".xml", false, 2, (Object) null)) {
                        return new FontFamilyWithWeight(t.c(t.b(typedValue2.resourceId, (e0) null, 0, 0, 14, (Object) null)), null, 2, null);
                    }
                    Resources resources = typedArray.getResources();
                    Intrinsics.checkNotNullExpressionValue(resources, "resources");
                    m mVarE = e(resources, typedValue2.resourceId);
                    if (mVarE != null) {
                        return new FontFamilyWithWeight(mVarE, null, 2, null);
                    }
                    return null;
                }
            }
        }
        return null;
    }

    @SuppressLint({"RestrictedApi"})
    private static final m e(Resources resources, int i) {
        XmlResourceParser xml = resources.getXml(i);
        Intrinsics.checkNotNullExpressionValue(xml, "getXml(resourceId)");
        try {
            l4.e.b bVarB = l4.e.b(xml, resources);
            if (!(bVarB instanceof l4.e.b)) {
                return null;
            }
            l4.e.c[] cVarArrA = bVarB.a();
            Intrinsics.checkNotNullExpressionValue(cVarArrA, "result.entries");
            ArrayList arrayList = new ArrayList(cVarArrA.length);
            for (l4.e.c cVar : cVarArrA) {
                arrayList.add(t.b(cVar.a(), a(cVar.d()), cVar.e() ? z.b.a() : z.b.b(), 0, 8, (Object) null));
            }
            return n.a(arrayList);
        } finally {
            xml.close();
        }
    }
}
