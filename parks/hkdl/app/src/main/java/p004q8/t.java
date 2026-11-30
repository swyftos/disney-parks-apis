package p004q8;

import androidx.compose.runtime.Composer;
import androidx.view.k1;
import androidx.view.m2;
import androidx.view.v1;
import com.newrelic.agent.android.instrumentation.ComposeNavigationInstrumentationKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"q8/x"}, d2 = {}, k = 4, mv = {2, 0, 0}, xi = 48)
public final class t {
    public static final v1 a(m2<? extends k1>[] m2VarArr, Composer composer, int i) {
        return ComposeNavigationInstrumentationKt.withNewRelicNavigationListener(x.h(m2VarArr, composer, i), composer, i);
    }
}
