package p311xa;

import Ka.p;
import Pa.e;
import Pa.f;
import android.content.res.TypedArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.K;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: TypedArrayExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u001aA\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\u000b\u001a\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0006*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000b\"\u001a\u0010\u0013\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"T", "Landroid/content/res/TypedArray;", "", "index", "Lkotlin/Function2;", "block", "", "d", "(Landroid/content/res/TypedArray;ILKa/p;)Ljava/util/List;", "", "i", "(Landroid/content/res/TypedArray;I)Ljava/util/List;", "g", "", "e", "a", "I", "getRESOURCE_ID_NONE", "()I", "RESOURCE_ID_NONE", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f60641a = -1;

    private static final <T> List<T> d(TypedArray typedArray, int i10, p<? super TypedArray, ? super Integer, ? extends T> pVar) {
        int i11 = f60641a;
        int resourceId = typedArray.getResourceId(i10, i11);
        if (resourceId == i11) {
            return C4423q.k();
        }
        TypedArray typedArrayObtainTypedArray = typedArray.getResources().obtainTypedArray(resourceId);
        C4448t.e(typedArrayObtainTypedArray, "obtainTypedArray(...)");
        e eVarK = f.k(0, typedArrayObtainTypedArray.length());
        ArrayList arrayList = new ArrayList(C4423q.v(eVarK, 10));
        Iterator<Integer> it = eVarK.iterator();
        while (it.hasNext()) {
            arrayList.add(pVar.invoke(typedArrayObtainTypedArray, Integer.valueOf(((K) it).a())));
        }
        typedArrayObtainTypedArray.recycle();
        return arrayList;
    }

    public static final List<Boolean> e(TypedArray typedArray, int i10) {
        C4448t.f(typedArray, "<this>");
        return d(typedArray, i10, new p() { // from class: xa.l1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(m1.f((TypedArray) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(TypedArray typedArray, int i10) {
        C4448t.f(typedArray, "typedArray");
        return typedArray.getBoolean(i10, false);
    }

    public static final List<Integer> g(TypedArray typedArray, int i10) {
        C4448t.f(typedArray, "<this>");
        return d(typedArray, i10, new p() { // from class: xa.j1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(m1.h((TypedArray) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int h(TypedArray typedArray, int i10) {
        C4448t.f(typedArray, "typedArray");
        return typedArray.getInt(i10, 0);
    }

    public static final List<String> i(TypedArray typedArray, int i10) {
        C4448t.f(typedArray, "<this>");
        return d(typedArray, i10, new p() { // from class: xa.k1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return m1.j((TypedArray) obj, ((Integer) obj2).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String j(TypedArray typedArray, int i10) {
        C4448t.f(typedArray, "typedArray");
        String string = typedArray.getString(i10);
        C4448t.d(string, "null cannot be cast to non-null type kotlin.String");
        return string;
    }
}
