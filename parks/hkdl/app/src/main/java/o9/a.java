package o9;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface a<T> {
    T create(Context context);

    List<Class<? extends a<?>>> dependencies();
}
