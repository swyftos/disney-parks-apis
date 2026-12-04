package U7;

import Ka.p;
import Pa.e;
import Pa.f;
import android.content.res.TypedArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.collections.K;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: TypedArrayExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u001aA\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\u000b\u001a\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0006*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000b\"\u001a\u0010\u0013\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"T", "Landroid/content/res/TypedArray;", "", "index", "Lkotlin/Function2;", "block", "", "d", "(Landroid/content/res/TypedArray;ILKa/p;)Ljava/util/List;", "", "i", "(Landroid/content/res/TypedArray;I)Ljava/util/List;", "g", "", "e", "a", "I", "getRESOURCE_ID_NONE", "()I", "RESOURCE_ID_NONE", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class k1 {
    private static final int a = -1;

    private static final <T> List<T> d(TypedArray typedArray, int i, p<? super TypedArray, ? super Integer, ? extends T> pVar) {
        int i2 = a;
        int resourceId = typedArray.getResourceId(i, i2);
        if (resourceId == i2) {
            return C1321q.k();
        }
        TypedArray typedArrayObtainTypedArray = typedArray.getResources().obtainTypedArray(resourceId);
        C1346t.e(typedArrayObtainTypedArray, "obtainTypedArray(...)");
        e eVarK = f.k(0, typedArrayObtainTypedArray.length());
        ArrayList arrayList = new ArrayList(C1321q.v(eVarK, 10));
        Iterator<Integer> it = eVarK.iterator();
        while (it.hasNext()) {
            arrayList.add(pVar.invoke(typedArrayObtainTypedArray, Integer.valueOf(((K) it).a())));
        }
        typedArrayObtainTypedArray.recycle();
        return arrayList;
    }

    public static final List<Boolean> e(TypedArray typedArray, int i) {
        C1346t.f(typedArray, "<this>");
        return d(typedArray, i, new p() { // from class: ya.j1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(k1.f((TypedArray) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(TypedArray typedArray, int i) {
        C1346t.f(typedArray, "typedArray");
        return typedArray.getBoolean(i, false);
    }

    public static final List<Integer> g(TypedArray typedArray, int i) {
        C1346t.f(typedArray, "<this>");
        return d(typedArray, i, new p() { // from class: ya.h1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(k1.h((TypedArray) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int h(TypedArray typedArray, int i) {
        C1346t.f(typedArray, "typedArray");
        return typedArray.getInt(i, 0);
    }

    public static final List<String> i(TypedArray typedArray, int i) {
        C1346t.f(typedArray, "<this>");
        return d(typedArray, i, new p() { // from class: ya.i1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return k1.j((TypedArray) obj, ((Integer) obj2).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String j(TypedArray typedArray, int i) {
        C1346t.f(typedArray, "typedArray");
        String string = typedArray.getString(i);
        C1346t.d(string, "null cannot be cast to non-null type kotlin.String");
        return string;
    }
}
