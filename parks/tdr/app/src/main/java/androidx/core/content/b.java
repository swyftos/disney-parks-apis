package androidx.core.content;

import android.content.res.Configuration;
import kotlin.Metadata;

/* JADX INFO: compiled from: OnConfigurationChangedProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\b\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\b\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Landroidx/core/content/b;", "", "Lm0/a;", "Landroid/content/res/Configuration;", "listener", "Lza/G;", "addOnConfigurationChangedListener", "(Lm0/a;)V", "removeOnConfigurationChangedListener", "core_release"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public interface b {
    void addOnConfigurationChangedListener(p062m0.a<Configuration> listener);

    void removeOnConfigurationChangedListener(p062m0.a<Configuration> listener);
}
