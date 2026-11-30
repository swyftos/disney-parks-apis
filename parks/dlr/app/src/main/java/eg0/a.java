package eg0;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public static void a(Fragment fragment, int i, c cVar) {
        Intent intent = new Intent((Context) fragment.getActivity(), cVar.g());
        cVar.n(intent);
        fragment.startActivityForResult(intent, i);
    }
}
