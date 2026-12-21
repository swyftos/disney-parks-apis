package kotlin;

import S.l;
import S.n;
import Ta.j;
import Ta.m;
import Ua.s;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.navigation.common.R$styleable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p144kotlin.collections.C4415i;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.M;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.V;
import p314y0.e;
import p337za.G;

/* JADX INFO: compiled from: NavDestination.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@p144kotlin.Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0007\b\u0016\u0018\u0000 f2\u00020\u0001:\u0002.?B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u0015\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0017¢\u0006\u0004\b \u0010!J\u0019\u0010%\u001a\u0004\u0018\u00010$2\b\b\u0001\u0010#\u001a\u00020\"¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\r2\b\b\u0001\u0010'\u001a\u00020\"2\u0006\u0010(\u001a\u00020$¢\u0006\u0004\b)\u0010*J\u001d\u0010.\u001a\u00020\r2\u0006\u0010+\u001a\u00020\u00022\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u001b\u00102\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u000100H\u0007¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0002H\u0016¢\u0006\u0004\b4\u00105J\u001a\u00107\u001a\u00020\u001f2\b\u00106\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\"H\u0016¢\u0006\u0004\b9\u0010:R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010;\u001a\u0004\b<\u00105R.\u0010E\u001a\u0004\u0018\u00010=2\b\u0010>\u001a\u0004\u0018\u00010=8\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0018\u0010G\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010;R$\u0010N\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00120O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020$0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\"\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020,0W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010XR,\u0010#\u001a\u00020\"2\b\b\u0001\u0010#\u001a\u00020\"8G@FX\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010 \u001a\u0004\bZ\u0010:\"\u0004\b[\u0010\\R.\u0010]\u001a\u0004\u0018\u00010\u00022\b\u0010]\u001a\u0004\u0018\u00010\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010;\u001a\u0004\b^\u00105\"\u0004\b_\u0010\u0005R\u001d\u0010c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020,0`8F¢\u0006\u0006\u001a\u0004\ba\u0010bR\u0014\u0010e\u001a\u00020\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bd\u00105¨\u0006g"}, d2 = {"LN1/r;", "", "", "navigatorName", "<init>", "(Ljava/lang/String;)V", "LN1/C;", "navigator", "(LN1/C;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "Lza/G;", "y", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "uriPattern", "g", "LN1/o;", "navDeepLink", "d", "(LN1/o;)V", "LN1/q;", "navDeepLinkRequest", "LN1/r$b;", "x", "(LN1/q;)LN1/r$b;", "previousDestination", "", "i", "(LN1/r;)[I", "", "I", "()Z", "", "id", "LN1/e;", "k", "(I)LN1/e;", "actionId", "action", "B", "(ILN1/e;)V", "argumentName", "LN1/i;", "argument", "a", "(Ljava/lang/String;LN1/i;)V", "Landroid/os/Bundle;", "args", "h", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Ljava/lang/String;", "u", "LN1/s;", "<set-?>", "b", "LN1/s;", "v", "()LN1/s;", "D", "(LN1/s;)V", "parent", "c", "idName", "", "Ljava/lang/CharSequence;", "getLabel", "()Ljava/lang/CharSequence;", "setLabel", "(Ljava/lang/CharSequence;)V", "label", "", "e", "Ljava/util/List;", "deepLinks", "LS/l;", "f", "LS/l;", "actions", "", "Ljava/util/Map;", "_arguments", "t", "C", "(I)V", "route", "w", "H", "", "r", "()Ljava/util/Map;", "arguments", "s", "displayName", "j", "navigation-common_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
public class r {

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Map<String, Class<?>> f9146k = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String navigatorName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private s parent;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String idName;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private CharSequence label;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final List<o> deepLinks;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final l<C1657e> actions;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Map<String, i> _arguments;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int id;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String route;

    /* JADX INFO: renamed from: N1.r$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NavDestination.kt */
    @p144kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\f\u0010\rR$\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000f*\u00020\u000e8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R$\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"LN1/r$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "id", "", "b", "(Landroid/content/Context;I)Ljava/lang/String;", "route", "a", "(Ljava/lang/String;)Ljava/lang/String;", "LN1/r;", "LTa/j;", "c", "(LN1/r;)LTa/j;", "getHierarchy$annotations", "(LN1/r;)V", "hierarchy", "", "Ljava/lang/Class;", "classes", "Ljava/util/Map;", "navigation-common_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: N1.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NavDestination.kt */
        @p144kotlin.Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LN1/r;", "it", "a", "(LN1/r;)LN1/r;"}, k = 3, mv = {1, e.STRING_SET_FIELD_NUMBER, 0})
        static final class C0092a extends AbstractC4450v implements Ka.l<r, r> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0092a f9156a = new C0092a();

            C0092a() {
                super(1);
            }

            @Override // Ka.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final r invoke(r it) {
                C4448t.f(it, "it");
                return it.getParent();
            }
        }

        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final String a(String route) {
            if (route == null) {
                return "";
            }
            return "android-app://androidx.navigation/" + route;
        }

        public final String b(Context context, int id) {
            String strValueOf;
            C4448t.f(context, "context");
            if (id <= 16777215) {
                return String.valueOf(id);
            }
            try {
                strValueOf = context.getResources().getResourceName(id);
            } catch (Resources.NotFoundException unused) {
                strValueOf = String.valueOf(id);
            }
            C4448t.e(strValueOf, "try {\n                co….toString()\n            }");
            return strValueOf;
        }

        public final j<r> c(r rVar) {
            C4448t.f(rVar, "<this>");
            return m.p(rVar, C0092a.f9156a);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: NavDestination.kt */
    @p144kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"LN1/r$b;", "", "LN1/r;", "destination", "Landroid/os/Bundle;", "matchingArgs", "", "isExactDeepLink", "hasMatchingAction", "", "mimeTypeMatchLevel", "<init>", "(LN1/r;Landroid/os/Bundle;ZZI)V", "other", "a", "(LN1/r$b;)I", "LN1/r;", "b", "()LN1/r;", "Landroid/os/Bundle;", "g", "()Landroid/os/Bundle;", "c", "Z", "d", "e", "I", "navigation-common_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final r destination;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Bundle matchingArgs;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final boolean isExactDeepLink;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final boolean hasMatchingAction;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final int mimeTypeMatchLevel;

        public b(r destination, Bundle bundle, boolean z10, boolean z11, int i10) {
            C4448t.f(destination, "destination");
            this.destination = destination;
            this.matchingArgs = bundle;
            this.isExactDeepLink = z10;
            this.hasMatchingAction = z11;
            this.mimeTypeMatchLevel = i10;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b other) {
            C4448t.f(other, "other");
            boolean z10 = this.isExactDeepLink;
            if (z10 && !other.isExactDeepLink) {
                return 1;
            }
            if (!z10 && other.isExactDeepLink) {
                return -1;
            }
            Bundle bundle = this.matchingArgs;
            if (bundle != null && other.matchingArgs == null) {
                return 1;
            }
            if (bundle == null && other.matchingArgs != null) {
                return -1;
            }
            if (bundle != null) {
                int size = bundle.size();
                Bundle bundle2 = other.matchingArgs;
                C4448t.c(bundle2);
                int size2 = size - bundle2.size();
                if (size2 > 0) {
                    return 1;
                }
                if (size2 < 0) {
                    return -1;
                }
            }
            boolean z11 = this.hasMatchingAction;
            if (z11 && !other.hasMatchingAction) {
                return 1;
            }
            if (z11 || !other.hasMatchingAction) {
                return this.mimeTypeMatchLevel - other.mimeTypeMatchLevel;
            }
            return -1;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final r getDestination() {
            return this.destination;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final Bundle getMatchingArgs() {
            return this.matchingArgs;
        }
    }

    public r(String navigatorName) {
        C4448t.f(navigatorName, "navigatorName");
        this.navigatorName = navigatorName;
        this.deepLinks = new ArrayList();
        this.actions = new l<>();
        this._arguments = new LinkedHashMap();
    }

    public static /* synthetic */ int[] j(r rVar, r rVar2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildDeepLinkIds");
        }
        if ((i10 & 1) != 0) {
            rVar2 = null;
        }
        return rVar.i(rVar2);
    }

    public final void B(int actionId, C1657e action) {
        C4448t.f(action, "action");
        if (I()) {
            if (actionId == 0) {
                throw new IllegalArgumentException("Cannot have an action with actionId 0");
            }
            this.actions.o(actionId, action);
        } else {
            throw new UnsupportedOperationException("Cannot add action " + actionId + " to " + this + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
        }
    }

    public final void C(int i10) {
        this.id = i10;
        this.idName = null;
    }

    public final void D(s sVar) {
        this.parent = sVar;
    }

    public final void H(String str) {
        if (str == null) {
            C(0);
        } else {
            if (s.i0(str)) {
                throw new IllegalArgumentException("Cannot have an empty route");
            }
            String strA = INSTANCE.a(str);
            C(strA.hashCode());
            g(strA);
        }
        List<o> list = this.deepLinks;
        for (Object obj : list) {
            if (C4448t.a(((o) obj).getUriPattern(), INSTANCE.a(this.route))) {
                V.a(list).remove(obj);
                this.route = str;
            }
        }
        obj = null;
        V.a(list).remove(obj);
        this.route = str;
    }

    public boolean I() {
        return true;
    }

    public final void a(String argumentName, i argument) {
        C4448t.f(argumentName, "argumentName");
        C4448t.f(argument, "argument");
        this._arguments.put(argumentName, argument);
    }

    public final void d(o navDeepLink) {
        C4448t.f(navDeepLink, "navDeepLink");
        Map<String, i> mapR = r();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, i> entry : mapR.entrySet()) {
            i value = entry.getValue();
            if (!value.getIsNullable() && !value.getIsDefaultValuePresent()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (!navDeepLink.e().contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            this.deepLinks.add(navDeepLink);
            return;
        }
        throw new IllegalArgumentException(("Deep link " + navDeepLink.getUriPattern() + " can't be used to open destination " + this + ".\nFollowing required arguments are missing: " + arrayList).toString());
    }

    public boolean equals(Object other) {
        boolean z10;
        boolean z11;
        if (other != null && (other instanceof r)) {
            r rVar = (r) other;
            boolean z12 = C4423q.r0(this.deepLinks, rVar.deepLinks).size() == this.deepLinks.size();
            if (this.actions.r() != rVar.actions.r()) {
                z10 = false;
                break;
            }
            Iterator it = m.g(n.a(this.actions)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    Iterator it2 = m.g(n.a(rVar.actions)).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z10 = true;
                            break;
                        }
                        if (!this.actions.f((C1657e) it2.next())) {
                        }
                    }
                } else {
                    if (!rVar.actions.f((C1657e) it.next())) {
                    }
                }
                z10 = false;
                break;
            }
            if (r().size() != rVar.r().size()) {
                z11 = false;
                break;
            }
            Iterator it3 = M.v(r()).iterator();
            while (true) {
                if (!it3.hasNext()) {
                    Iterator it4 = M.v(rVar.r()).iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            z11 = true;
                            break;
                        }
                        Map.Entry entry = (Map.Entry) it4.next();
                        if (!r().containsKey(entry.getKey()) || !C4448t.a(r().get(entry.getKey()), entry.getValue())) {
                        }
                    }
                } else {
                    Map.Entry entry2 = (Map.Entry) it3.next();
                    if (!rVar.r().containsKey(entry2.getKey()) || !C4448t.a(rVar.r().get(entry2.getKey()), entry2.getValue())) {
                    }
                }
                z11 = false;
                break;
            }
            if (this.id == rVar.id && C4448t.a(this.route, rVar.route) && z12 && z10 && z11) {
                return true;
            }
        }
        return false;
    }

    public final void g(String uriPattern) {
        C4448t.f(uriPattern, "uriPattern");
        d(new o.a().d(uriPattern).a());
    }

    public final Bundle h(Bundle args) {
        Map<String, i> map;
        if (args == null && ((map = this._arguments) == null || map.isEmpty())) {
            return null;
        }
        Bundle bundle = new Bundle();
        for (Map.Entry<String, i> entry : this._arguments.entrySet()) {
            entry.getValue().d(entry.getKey(), bundle);
        }
        if (args != null) {
            bundle.putAll(args);
            for (Map.Entry<String, i> entry2 : this._arguments.entrySet()) {
                String key = entry2.getKey();
                i value = entry2.getValue();
                if (!value.e(key, bundle)) {
                    throw new IllegalArgumentException(("Wrong argument type for '" + key + "' in argument bundle. " + value.a().b() + " expected.").toString());
                }
            }
        }
        return bundle;
    }

    public int hashCode() {
        Set<String> setKeySet;
        int i10 = this.id * 31;
        String str = this.route;
        int iHashCode = i10 + (str != null ? str.hashCode() : 0);
        for (o oVar : this.deepLinks) {
            int i11 = iHashCode * 31;
            String strK = oVar.getUriPattern();
            int iHashCode2 = (i11 + (strK != null ? strK.hashCode() : 0)) * 31;
            String strD = oVar.getAction();
            int iHashCode3 = (iHashCode2 + (strD != null ? strD.hashCode() : 0)) * 31;
            String strG = oVar.getMimeType();
            iHashCode = iHashCode3 + (strG != null ? strG.hashCode() : 0);
        }
        Iterator itA = n.a(this.actions);
        while (itA.hasNext()) {
            C1657e c1657e = (C1657e) itA.next();
            int iB = ((iHashCode * 31) + c1657e.getDestinationId()) * 31;
            w wVarC = c1657e.getNavOptions();
            iHashCode = iB + (wVarC != null ? wVarC.hashCode() : 0);
            Bundle bundleA = c1657e.getDefaultArguments();
            if (bundleA != null && (setKeySet = bundleA.keySet()) != null) {
                C4448t.e(setKeySet, "keySet()");
                for (String str2 : setKeySet) {
                    int i12 = iHashCode * 31;
                    Bundle bundleA2 = c1657e.getDefaultArguments();
                    C4448t.c(bundleA2);
                    Object obj = bundleA2.get(str2);
                    iHashCode = i12 + (obj != null ? obj.hashCode() : 0);
                }
            }
        }
        for (String str3 : r().keySet()) {
            int iHashCode4 = ((iHashCode * 31) + str3.hashCode()) * 31;
            i iVar = r().get(str3);
            iHashCode = iHashCode4 + (iVar != null ? iVar.hashCode() : 0);
        }
        return iHashCode;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0023  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    public final int[] i(r previousDestination) {
        C4415i c4415i = new C4415i();
        while (true) {
            C4448t.c(this);
            s sVar = this.parent;
            if ((previousDestination != null ? previousDestination.parent : null) != null) {
                s sVar2 = previousDestination.parent;
                C4448t.c(sVar2);
                if (sVar2.K(this.id) != this) {
                    if (sVar != null || sVar.getStartDestId() != this.id) {
                        c4415i.addFirst(this);
                    }
                    if (!C4448t.a(sVar, previousDestination) || sVar == null) {
                        break;
                    }
                    this = sVar;
                } else {
                    c4415i.addFirst(this);
                    break;
                }
            } else {
                if (sVar != null) {
                    c4415i.addFirst(this);
                } else {
                    c4415i.addFirst(this);
                }
                if (!C4448t.a(sVar, previousDestination)) {
                    break;
                }
                this = sVar;
            }
        }
        List listC1 = C4423q.c1(c4415i);
        ArrayList arrayList = new ArrayList(C4423q.v(listC1, 10));
        Iterator it = listC1.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((r) it.next()).id));
        }
        return C4423q.b1(arrayList);
    }

    public final C1657e k(int id) {
        C1657e c1657eG = this.actions.m() ? null : this.actions.g(id);
        if (c1657eG != null) {
            return c1657eG;
        }
        s sVar = this.parent;
        if (sVar != null) {
            return sVar.k(id);
        }
        return null;
    }

    public final Map<String, i> r() {
        return M.s(this._arguments);
    }

    public String s() {
        String str = this.idName;
        return str == null ? String.valueOf(this.id) : str;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final int getId() {
        return this.id;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("(");
        String str = this.idName;
        if (str == null) {
            sb2.append("0x");
            sb2.append(Integer.toHexString(this.id));
        } else {
            sb2.append(str);
        }
        sb2.append(")");
        String str2 = this.route;
        if (str2 != null && !s.i0(str2)) {
            sb2.append(" route=");
            sb2.append(this.route);
        }
        if (this.label != null) {
            sb2.append(" label=");
            sb2.append(this.label);
        }
        String string = sb2.toString();
        C4448t.e(string, "sb.toString()");
        return string;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getNavigatorName() {
        return this.navigatorName;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final s getParent() {
        return this.parent;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final String getRoute() {
        return this.route;
    }

    public b x(q navDeepLinkRequest) {
        r rVar;
        C4448t.f(navDeepLinkRequest, "navDeepLinkRequest");
        if (this.deepLinks.isEmpty()) {
            return null;
        }
        b bVar = null;
        for (o oVar : this.deepLinks) {
            Uri uri = navDeepLinkRequest.getUri();
            Bundle bundleF = uri != null ? oVar.f(uri, this.r()) : null;
            String action = navDeepLinkRequest.getAction();
            boolean z10 = action != null && C4448t.a(action, oVar.getAction());
            String mimeType = navDeepLinkRequest.getMimeType();
            int iH = mimeType != null ? oVar.h(mimeType) : -1;
            if (bundleF != null || z10 || iH > -1) {
                rVar = this;
                b bVar2 = new b(rVar, bundleF, oVar.getIsExactDeepLink(), z10, iH);
                if (bVar == null || bVar2.compareTo(bVar) > 0) {
                    bVar = bVar2;
                }
            } else {
                rVar = this;
            }
            this = rVar;
        }
        return bVar;
    }

    public void y(Context context, AttributeSet attrs) {
        C4448t.f(context, "context");
        C4448t.f(attrs, "attrs");
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, R$styleable.Navigator);
        C4448t.e(typedArrayObtainAttributes, "context.resources.obtain…s, R.styleable.Navigator)");
        H(typedArrayObtainAttributes.getString(R$styleable.Navigator_route));
        if (typedArrayObtainAttributes.hasValue(R$styleable.Navigator_android_id)) {
            C(typedArrayObtainAttributes.getResourceId(R$styleable.Navigator_android_id, 0));
            this.idName = INSTANCE.b(context, this.id);
        }
        this.label = typedArrayObtainAttributes.getText(R$styleable.Navigator_android_label);
        G g10 = G.f62060a;
        typedArrayObtainAttributes.recycle();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public r(C<? extends r> navigator) {
        this(D.INSTANCE.a(navigator.getClass()));
        C4448t.f(navigator, "navigator");
    }
}
