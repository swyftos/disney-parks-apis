package androidx.core.app;

import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f7356a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f7357b = new Object();

    static Bundle a(o.a aVar) {
        Bundle bundle = new Bundle();
        IconCompat iconCompatD = aVar.d();
        bundle.putInt("icon", iconCompatD != null ? iconCompatD.f() : 0);
        bundle.putCharSequence("title", aVar.h());
        bundle.putParcelable("actionIntent", aVar.a());
        Bundle bundle2 = aVar.c() != null ? new Bundle(aVar.c()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", c(aVar.e()));
        bundle.putBoolean("showsUserInterface", aVar.g());
        bundle.putInt("semanticAction", aVar.f());
        return bundle;
    }

    private static Bundle b(y yVar) {
        Bundle bundle = new Bundle();
        bundle.putString("resultKey", yVar.i());
        bundle.putCharSequence("label", yVar.h());
        bundle.putCharSequenceArray("choices", yVar.e());
        bundle.putBoolean("allowFreeFormInput", yVar.c());
        bundle.putBundle("extras", yVar.g());
        Set<String> setD = yVar.d();
        if (setD != null && !setD.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList<>(setD.size());
            Iterator<String> it = setD.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            bundle.putStringArrayList("allowedDataTypes", arrayList);
        }
        return bundle;
    }

    private static Bundle[] c(y[] yVarArr) {
        if (yVarArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[yVarArr.length];
        for (int i6 = 0; i6 < yVarArr.length; i6++) {
            bundleArr[i6] = b(yVarArr[i6]);
        }
        return bundleArr;
    }
}
