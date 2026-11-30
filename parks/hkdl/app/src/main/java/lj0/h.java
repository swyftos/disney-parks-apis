package lj0;

import android.content.Context;
import androidx.compose.runtime.Composer;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qk0.SMIColorSchemes;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 #2\u00020\u0001:\u0001,B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R<\u0010\u0019\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0018\u00010\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010 \u001a\u00020\u001a8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0019\u0010%\u001a\u0004\u0018\u00010!8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010+\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006-"}, d2 = {"Llj0/h;", "Lcom/salesforce/android/smi/ui/a;", "Lkj0/j;", "configuration", "<init>", "(Lkj0/j;)V", "Landroid/content/Context;", "context", "Lrh0/e;", "c", "(Landroid/content/Context;)Lrh0/e;", "Lrh0/d;", "b", "(Landroid/content/Context;)Lrh0/d;", "Lkj0/j;", "getConfiguration", "()Lkj0/j;", "Lkotlin/Function1;", "", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "Lkotlin/jvm/functions/Function1;", "e", "()Lkotlin/jvm/functions/Function1;", "setPreChatFieldValueProvider", "(Lkotlin/jvm/functions/Function1;)V", "preChatFieldValueProvider", "Lkj0/l;", "d", "Lkj0/l;", "()Lkj0/l;", "setViewComponents", "(Lkj0/l;)V", "viewComponents", "Lqk0/e;", "Lqk0/e;", "g", "()Lqk0/e;", "colorsOverride", "Lpk0/b;", "f", "Lpk0/b;", "h", "()Lpk0/b;", "iconsOverride", "a", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h implements com.salesforce.android.smi.ui.a {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int h = 8;
    private static final String i;
    private static final Logger j;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final kj0.j configuration;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Function1<? super List<? extends PreChatField>, ? extends List<? extends PreChatField>> preChatFieldValueProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private kj0.l viewComponents;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final SMIColorSchemes colorsOverride;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final pk0.b iconsOverride;

    /* JADX INFO: renamed from: lj0.h$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001c\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Llj0/h$a;", "", "<init>", "()V", "Lkj0/j;", "configuration", "Lcom/salesforce/android/smi/ui/a;", "a", "(Lkj0/j;)Lcom/salesforce/android/smi/ui/a;", "", "TAG", "Ljava/lang/String;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "logger", "Ljava/util/logging/Logger;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final com.salesforce.android.smi.ui.a a(kj0.j configuration) {
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            h.j.log(Level.INFO, "Creating new UIClient instance\n" + configuration);
            return new h(configuration, null);
        }

        private Companion() {
        }
    }

    static {
        String name = h.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        i = name;
        j = Logger.getLogger(name);
    }

    public /* synthetic */ h(kj0.j jVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(jVar);
    }

    public /* bridge */ void a(Function0<Unit> function0, Composer composer, int i2) {
        com.salesforce.android.smi.ui.a.b.a(this, function0, composer, i2);
    }

    public rh0.d b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return c(context).d(getConfiguration().c());
    }

    public rh0.e c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return rh0.e.a.a().b(context, getConfiguration());
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public kj0.l getViewComponents() {
        return this.viewComponents;
    }

    public Function1<List<? extends PreChatField>, List<PreChatField>> e() {
        return this.preChatFieldValueProvider;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final SMIColorSchemes getColorsOverride() {
        return this.colorsOverride;
    }

    public kj0.j getConfiguration() {
        return this.configuration;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final pk0.b getIconsOverride() {
        return this.iconsOverride;
    }

    private h(kj0.j jVar) {
        this.configuration = jVar;
        this.viewComponents = kj0.l.a.a();
        this.iconsOverride = pk0.d.c();
    }
}
