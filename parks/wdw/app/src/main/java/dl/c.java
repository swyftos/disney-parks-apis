package dl;

import com.couchbase.lite.internal.core.C4Constants;
import fl.DeviceConfig;
import gl.ComponentThemes;
import gl.VistaTheme;
import io.flutter.plugin.common.BinaryMessenger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.d0;
import po0.s0;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00198\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u001f\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00198\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u0018\u0010#\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R(\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010&\u001a\u0004\u0018\u00010\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Ldl/c;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "isDarkMode", C4Constants.LogDomain.DEFAULT, "b", "(Z)V", "Lgl/a;", "themes", "e", "(Lgl/a;)V", "Lio/flutter/plugin/common/BinaryMessenger;", "binaryMessenger", "Lfl/a;", "deviceConfig", "Ldl/m;", "themeName", "d", "(Lio/flutter/plugin/common/BinaryMessenger;Lfl/a;Ldl/m;)V", "Lpo0/d0;", "a", "Lpo0/d0;", "_themes", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "c", "()Lkotlinx/coroutines/flow/StateFlow;", "Lgl/j;", "_vistaTheme", "getVistaTheme", "vistaTheme", "Ldl/i;", "Ldl/i;", "flutterApi", "f", "Ldl/m;", "value", "g", "Lfl/a;", "getDeviceConfig", "()Lfl/a;", "h", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class c {
    public static final int i = 8;

    @NotNull
    private static final m j = m.VISTA_NOW;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final d0<ComponentThemes> _themes;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<ComponentThemes> themes;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final d0<VistaTheme> _vistaTheme;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<VistaTheme> vistaTheme;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private i flutterApi;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private m themeName;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private DeviceConfig deviceConfig;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"dl/c$b", "Ldl/l;", "Ldl/a;", "bundle", C4Constants.LogDomain.DEFAULT, "a", "(Ldl/a;)V", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class b implements l {
        b() {
        }

        @Override // dl.l
        public void a(ComponentThemeBundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            c.this.e(o.a.b(bundle));
        }
    }

    public c() {
        d0<ComponentThemes> d0VarA = s0.a((Object) null);
        this._themes = d0VarA;
        this.themes = po0.k.c(d0VarA);
        d0<VistaTheme> d0VarA2 = s0.a((Object) null);
        this._vistaTheme = d0VarA2;
        this.vistaTheme = po0.k.c(d0VarA2);
        this.themeName = j;
    }

    private final void b(boolean isDarkMode) {
        e(gl.b.a.a(isDarkMode));
        StringBuilder sb = new StringBuilder();
        sb.append("Applied default theme values (darkMode=");
        sb.append(isDarkMode);
        sb.append(")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(ComponentThemes themes) {
        synchronized (this) {
            this._themes.setValue(themes);
            this._vistaTheme.setValue(themes.b());
            Unit unit = Unit.INSTANCE;
        }
    }

    @NotNull
    public final StateFlow<ComponentThemes> c() {
        return this.themes;
    }

    public final void d(@NotNull BinaryMessenger binaryMessenger, @NotNull DeviceConfig deviceConfig, @NotNull m themeName) {
        Intrinsics.checkNotNullParameter(binaryMessenger, "binaryMessenger");
        Intrinsics.checkNotNullParameter(deviceConfig, "deviceConfig");
        Intrinsics.checkNotNullParameter(themeName, "themeName");
        this.themeName = themeName;
        this.deviceConfig = deviceConfig;
        this.flutterApi = new i(binaryMessenger, null, 2, null);
        l.Companion.f(l.INSTANCE, binaryMessenger, new b(), null, 4, null);
        b(deviceConfig.getIsDarkMode());
    }
}
