package jw;

import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.InstanceCreator;
import java.lang.reflect.Type;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Singleton
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000b¨\u0006\f"}, d2 = {"Ljw/g;", "Lcom/google/gson/InstanceCreator;", "Ljw/f;", "Lso/a;", "disneyLocale", "<init>", "(Lso/a;)V", "Ljava/lang/reflect/Type;", UXProxyConstants.FlowControl.TYPE_KEY, "a", "(Ljava/lang/reflect/Type;)Ljw/f;", "Lso/a;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g implements InstanceCreator<f> {
    private final so.a disneyLocale;

    @Inject
    public g(so.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        this.disneyLocale = aVar;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public f createInstance(Type type) {
        return new f(this.disneyLocale);
    }
}
