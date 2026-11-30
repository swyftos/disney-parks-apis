package eo;

import android.content.Context;
import com.disney.wdpro.commons.utils.x;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\n"}, d2 = {"Leo/a;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lfo/a;", "a", "()Lfo/a;", "Landroid/content/Context;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    @NotNull
    private final Context context;

    @Inject
    public a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    public final fo.a a() {
        fo.a aVar = new fo.a();
        x.k(this.context).registerOnSharedPreferenceChangeListener(aVar);
        return aVar;
    }
}
