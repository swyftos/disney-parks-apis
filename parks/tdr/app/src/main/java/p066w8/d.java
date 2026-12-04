package p066w8;

import Ca.e;
import Ka.p;
import Xa.C0525a0;
import Xa.C0540i;
import Xa.C0574z0;
import Xa.InterfaceC0571y;
import Xa.J;
import Xa.K;
import Za.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p002ab.o;
import p002ab.t;
import p002ab.v;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.f;
import p032kotlin.coroutines.jvm.internal.l;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: CoroutineDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001b2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lw8/d;", "", "<init>", "()V", "", "Lw8/b;", "actions", "Lw8/u;", "displayType", "", "errorTag", "Lza/G;", "b", "([Lw8/b;Lw8/u;Ljava/lang/String;)V", "LXa/y;", "a", "LXa/y;", "job", "LXa/J;", "LXa/J;", "scope", "Lab/o;", "Lw8/a;", "c", "Lab/o;", "_actions", "Lab/t;", "d", "()Lab/t;", "events", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final InterfaceC0571y job;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final J scope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final o<a> _actions;

    /* JADX INFO: compiled from: CoroutineDispatcher.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.CoroutineDispatcher$dispatch$1", f = "CoroutineDispatcher.kt", l = {60, 64, 64, 69, 72}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/J;", "Lza/G;", "<anonymous>", "(LXa/J;)V"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends l implements p<J, e<? super G>, Object> {
        Object j;
        Object k;
        Object l;
        int m;
        int n;
        int o;
        final /* synthetic */ u q;
        final /* synthetic */ ActionCreate[] r;
        final /* synthetic */ String s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(u uVar, ActionCreate[] actionCreateArr, String str, e<? super b> eVar) {
            super(2, eVar);
            this.q = uVar;
            this.r = actionCreateArr;
            this.s = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(Object obj, e<?> eVar) {
            return d.this.new b(this.q, this.r, this.s, eVar);
        }

        @Override // Ka.p
        public final Object invoke(J j, e<? super G> eVar) {
            return ((b) create(j, eVar)).invokeSuspend(G.a);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0083 A[Catch: Exception -> 0x003f, TryCatch #0 {Exception -> 0x003f, blocks: (B:14:0x0036, B:27:0x0083, B:31:0x00a4, B:19:0x0052, B:25:0x007b), top: B:44:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:29:0x009b  */
        /* JADX WARN: Code duplicated, block: B:30:0x009d  */
        /* JADX WARN: Code duplicated, block: B:34:0x00b7  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00b7 -> B:35:0x00ba). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 274
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: w8.d.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public d() {
        InterfaceC0571y interfaceC0571yB = C0574z0.b(null, 1, null);
        this.job = interfaceC0571yB;
        this.scope = K.a(C0525a0.b().plus(interfaceC0571yB));
        this._actions = v.a(0, 64, a.SUSPEND);
    }

    public static /* synthetic */ void c(d dVar, ActionCreate[] actionCreateArr, u uVar, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            uVar = u.NONE;
        }
        if ((i & 4) != 0) {
            str = "";
        }
        dVar.b(actionCreateArr, uVar, str);
    }

    public final void b(ActionCreate[] actions, u displayType, String errorTag) {
        C1346t.f(actions, "actions");
        C1346t.f(displayType, "displayType");
        C1346t.f(errorTag, "errorTag");
        C0540i.d(this.scope, null, null, new b(displayType, actions, errorTag, null), 3, null);
    }

    public final t<a> d() {
        return p002ab.f.a(this._actions);
    }
}
