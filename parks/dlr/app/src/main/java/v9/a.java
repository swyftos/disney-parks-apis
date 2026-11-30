package v9;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface a<T> {
    T create(Context context);

    List<Class<? extends a<?>>> dependencies();
}
