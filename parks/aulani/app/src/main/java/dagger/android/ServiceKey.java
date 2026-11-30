package dagger.android;

import android.app.Service;
import dagger.MapKey;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@MapKey
@Target({ElementType.METHOD})
@Documented
public @interface ServiceKey {
    Class<? extends Service> value();
}
