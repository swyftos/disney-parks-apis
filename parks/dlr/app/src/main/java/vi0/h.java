package vi0;

import ak0.SMIColorSchemes;
import android.content.Context;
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
import n1.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 ,2\u00020\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R<\u0010\u001b\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0018\u00010\u00128\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010!\u001a\u00020\u001c8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b\u0015\u0010 R\u0019\u0010&\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\b\u001e\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010+\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b\u0017\u0010(\u001a\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lvi0/h;", "Lcom/salesforce/android/smi/ui/a;", "Lui0/j;", "configuration", "<init>", "(Lui0/j;)V", "Landroid/content/Context;", "context", "Lah0/f;", "d", "(Landroid/content/Context;)Lah0/f;", "Lah0/d;", "a", "(Landroid/content/Context;)Lah0/d;", "b", "Lui0/j;", "getConfiguration", "()Lui0/j;", "Lkotlin/Function1;", "", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "c", "Lkotlin/jvm/functions/Function1;", "f", "()Lkotlin/jvm/functions/Function1;", "setPreChatFieldValueProvider", "(Lkotlin/jvm/functions/Function1;)V", "preChatFieldValueProvider", "Lui0/l;", "Lui0/l;", "e", "()Lui0/l;", "(Lui0/l;)V", "viewComponents", "Lak0/e;", "Lak0/e;", "h", "()Lak0/e;", "colorsOverride", "Lzj0/b;", "Lzj0/b;", "i", "()Lzj0/b;", "iconsOverride", "g", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h implements com.salesforce.android.smi.ui.a {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int h = 8;

    @NotNull
    private static final String i;
    private static final Logger j;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final ui0.j configuration;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private Function1<? super List<? extends PreChatField>, ? extends List<? extends PreChatField>> preChatFieldValueProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private ui0.l viewComponents;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private final SMIColorSchemes colorsOverride;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final zj0.b iconsOverride;

    /* JADX INFO: renamed from: vi0.h$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001c\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lvi0/h$a;", "", "<init>", "()V", "Lui0/j;", "configuration", "Lcom/salesforce/android/smi/ui/a;", "a", "(Lui0/j;)Lcom/salesforce/android/smi/ui/a;", "", "TAG", "Ljava/lang/String;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "logger", "Ljava/util/logging/Logger;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final com.salesforce.android.smi.ui.a a(@NotNull ui0.j configuration) {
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

    public /* synthetic */ h(ui0.j jVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(jVar);
    }

    @Override // com.salesforce.android.smi.ui.a
    @NotNull
    public ah0.d a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return d(context).h(getConfiguration().getConversationId());
    }

    @Override // com.salesforce.android.smi.ui.a
    public /* bridge */ void b(@NotNull Function0<Unit> function0, @Nullable m mVar, int i2) {
        com.salesforce.android.smi.ui.a.b.a(this, function0, mVar, i2);
    }

    @Override // com.salesforce.android.smi.ui.a
    public void c(@NotNull ui0.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.viewComponents = lVar;
    }

    @Override // com.salesforce.android.smi.ui.a
    @NotNull
    public ah0.f d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ah0.f.a.c().b(context, getConfiguration());
    }

    @Override // com.salesforce.android.smi.ui.a
    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public ui0.l getViewComponents() {
        return this.viewComponents;
    }

    @Override // com.salesforce.android.smi.ui.a
    @Nullable
    public Function1<List<? extends PreChatField>, List<PreChatField>> f() {
        return this.preChatFieldValueProvider;
    }

    @Override // com.salesforce.android.smi.ui.a
    @NotNull
    public ui0.j getConfiguration() {
        return this.configuration;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final SMIColorSchemes getColorsOverride() {
        return this.colorsOverride;
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final zj0.b getIconsOverride() {
        return this.iconsOverride;
    }

    private h(ui0.j jVar) {
        this.configuration = jVar;
        this.viewComponents = ui0.l.INSTANCE.a();
        this.iconsOverride = zj0.d.c();
    }
}
