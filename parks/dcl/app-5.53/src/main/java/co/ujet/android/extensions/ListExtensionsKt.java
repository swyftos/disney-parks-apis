package co.ujet.android.extensions;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ujet_basicRelease"}, k = 2, mv = {1, 8, 0})
public final class ListExtensionsKt {
    public static final ArrayList a(ArrayList arrayList, Boolean bool, Object obj) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && obj != null) {
            arrayList.add(obj);
        }
        return arrayList;
    }
}
