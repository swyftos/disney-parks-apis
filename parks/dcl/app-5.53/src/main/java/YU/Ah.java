package YU;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class Ah {
    public static int Ghc = 3992;

    Ah() {
    }

    public static ArrayList<View> getAllChild(View view) {
        int i;
        if (!(view instanceof ViewGroup)) {
            ArrayList<View> arrayList = new ArrayList<>();
            arrayList.add(view);
            return arrayList;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        ViewGroup viewGroup = (ViewGroup) view;
        arrayList2.add(view);
        int i2 = 0;
        while (i2 < viewGroup.getChildCount()) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(getAllChild(viewGroup.getChildAt(i2)));
            arrayList2.addAll(arrayList3);
            i2++;
            if (Ghc <= 3991) {
                do {
                    i = Ghc;
                } while (i + 39 != 30);
                while (true) {
                    Ghc = ((Ghc ^ 4091) + i) ^ 2562;
                }
            }
        }
        return arrayList2;
    }
}
