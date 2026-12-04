package kotlin;

import Ua.s;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.navigation.R$styleable;
import java.io.IOException;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import org.xmlpull.v1.XmlPullParserException;
import p123z0.e;
import za.G;

/* JADX INFO: compiled from: NavInflater.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 !2\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u0019\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\u001f\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010 J7\u0010!\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u00020#2\b\b\u0001\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010'¨\u0006("}, d2 = {"LO1/v;", "", "Landroid/content/Context;", "context", "LO1/D;", "navigatorProvider", "<init>", "(Landroid/content/Context;LO1/D;)V", "Landroid/content/res/Resources;", "res", "Landroid/content/res/XmlResourceParser;", "parser", "Landroid/util/AttributeSet;", "attrs", "", "graphResId", "LO1/r;", "a", "(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;Landroid/util/AttributeSet;I)LO1/r;", "dest", "Lza/G;", "f", "(Landroid/content/res/Resources;LO1/r;Landroid/util/AttributeSet;I)V", "Landroid/os/Bundle;", "bundle", "e", "(Landroid/content/res/Resources;Landroid/os/Bundle;Landroid/util/AttributeSet;I)V", "Landroid/content/res/TypedArray;", "LO1/i;", "d", "(Landroid/content/res/TypedArray;Landroid/content/res/Resources;I)LO1/i;", "g", "(Landroid/content/res/Resources;LO1/r;Landroid/util/AttributeSet;)V", "c", "(Landroid/content/res/Resources;LO1/r;Landroid/util/AttributeSet;Landroid/content/res/XmlResourceParser;I)V", "LO1/s;", "b", "(I)LO1/s;", "Landroid/content/Context;", "LO1/D;", "navigation-runtime_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
public final class v {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f3535d = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final D navigatorProvider;

    /* JADX INFO: renamed from: O1.v$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NavInflater.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\t8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"LO1/v$a;", "", "<init>", "()V", "Landroid/util/TypedValue;", "value", "LO1/z;", "navType", "expectedNavType", "", "argType", "foundType", "a", "(Landroid/util/TypedValue;LO1/z;LO1/z;Ljava/lang/String;Ljava/lang/String;)LO1/z;", "APPLICATION_ID_PLACEHOLDER", "Ljava/lang/String;", "TAG_ACTION", "TAG_ARGUMENT", "TAG_DEEP_LINK", "TAG_INCLUDE", "Ljava/lang/ThreadLocal;", "sTmpValue", "Ljava/lang/ThreadLocal;", "navigation-runtime_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        public final z<?> a(TypedValue value, z<?> navType, z<?> expectedNavType, String argType, String foundType) throws XmlPullParserException {
            t.f(value, "value");
            t.f(expectedNavType, "expectedNavType");
            t.f(foundType, "foundType");
            if (navType == null || navType == expectedNavType) {
                return navType == null ? expectedNavType : navType;
            }
            throw new XmlPullParserException("Type is " + argType + " but found " + foundType + ": " + value.data);
        }

        private Companion() {
        }
    }

    public v(Context context, D d5) {
        t.f(context, "context");
        t.f(d5, "navigatorProvider");
        this.context = context;
        this.navigatorProvider = d5;
    }

    private final r a(Resources res, XmlResourceParser parser, AttributeSet attrs, int graphResId) throws XmlPullParserException, IOException {
        int depth;
        D d5 = this.navigatorProvider;
        String name = parser.getName();
        t.e(name, "parser.name");
        r rVarA = d5.d(name).a();
        rVarA.y(this.context, attrs);
        int depth2 = parser.getDepth() + 1;
        while (true) {
            int next = parser.next();
            if (next == 1 || ((depth = parser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2) {
                String name2 = parser.getName();
                if (t.a("argument", name2)) {
                    this.f(res, rVarA, attrs, graphResId);
                } else if (t.a("deepLink", name2)) {
                    this.g(res, rVarA, attrs);
                } else if (t.a("action", name2)) {
                    this.c(res, rVarA, attrs, parser, graphResId);
                } else {
                    v vVar = this;
                    Resources resources = res;
                    XmlResourceParser xmlResourceParser = parser;
                    AttributeSet attributeSet = attrs;
                    int i5 = graphResId;
                    if (t.a("include", name2) && (rVarA instanceof s)) {
                        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, R$styleable.NavInclude);
                        t.e(typedArrayObtainAttributes, "res.obtainAttributes(att…n.R.styleable.NavInclude)");
                        ((s) rVarA).J(vVar.b(typedArrayObtainAttributes.getResourceId(R$styleable.NavInclude_graph, 0)));
                        G g5 = G.a;
                        typedArrayObtainAttributes.recycle();
                    } else if (rVarA instanceof s) {
                        ((s) rVarA).J(vVar.a(resources, xmlResourceParser, attributeSet, i5));
                    }
                    this = vVar;
                    res = resources;
                    attrs = attributeSet;
                    parser = xmlResourceParser;
                    graphResId = i5;
                }
            }
        }
        return rVarA;
    }

    private final void c(Resources res, r dest, AttributeSet attrs, XmlResourceParser parser, int graphResId) throws XmlPullParserException, IOException {
        int depth;
        Context context = this.context;
        int[] iArr = androidx.navigation.common.R$styleable.NavAction;
        t.e(iArr, "NavAction");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, iArr, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(androidx.navigation.common.R$styleable.NavAction_android_id, 0);
        C0586e c0586e = new C0586e(typedArrayObtainStyledAttributes.getResourceId(androidx.navigation.common.R$styleable.NavAction_destination, 0), null, null, 6, null);
        w.a aVar = new w.a();
        aVar.d(typedArrayObtainStyledAttributes.getBoolean(androidx.navigation.common.R$styleable.NavAction_launchSingleTop, false));
        aVar.j(typedArrayObtainStyledAttributes.getBoolean(androidx.navigation.common.R$styleable.NavAction_restoreState, false));
        aVar.g(typedArrayObtainStyledAttributes.getResourceId(androidx.navigation.common.R$styleable.NavAction_popUpTo, -1), typedArrayObtainStyledAttributes.getBoolean(androidx.navigation.common.R$styleable.NavAction_popUpToInclusive, false), typedArrayObtainStyledAttributes.getBoolean(androidx.navigation.common.R$styleable.NavAction_popUpToSaveState, false));
        aVar.b(typedArrayObtainStyledAttributes.getResourceId(androidx.navigation.common.R$styleable.NavAction_enterAnim, -1));
        aVar.c(typedArrayObtainStyledAttributes.getResourceId(androidx.navigation.common.R$styleable.NavAction_exitAnim, -1));
        aVar.e(typedArrayObtainStyledAttributes.getResourceId(androidx.navigation.common.R$styleable.NavAction_popEnterAnim, -1));
        aVar.f(typedArrayObtainStyledAttributes.getResourceId(androidx.navigation.common.R$styleable.NavAction_popExitAnim, -1));
        c0586e.e(aVar.a());
        Bundle bundle = new Bundle();
        int depth2 = parser.getDepth() + 1;
        while (true) {
            int next = parser.next();
            if (next == 1 || ((depth = parser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && t.a("argument", parser.getName())) {
                e(res, bundle, attrs, graphResId);
            }
        }
        if (!bundle.isEmpty()) {
            c0586e.d(bundle);
        }
        dest.z(resourceId, c0586e);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final i d(TypedArray a5, Resources res, int graphResId) throws XmlPullParserException {
        i.a aVar = new i.a();
        int i5 = 0;
        aVar.c(a5.getBoolean(androidx.navigation.common.R$styleable.NavArgument_nullable, false));
        ThreadLocal<TypedValue> threadLocal = f3535d;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        TypedValue typedValue2 = typedValue;
        String string = a5.getString(androidx.navigation.common.R$styleable.NavArgument_argType);
        Object objH = null;
        z<Object> zVarA = string != null ? z.INSTANCE.a(string, res.getResourcePackageName(graphResId)) : null;
        if (a5.getValue(androidx.navigation.common.R$styleable.NavArgument_android_defaultValue, typedValue2)) {
            z<Object> zVar = z.f3567e;
            if (zVarA == zVar) {
                int i6 = typedValue2.resourceId;
                if (i6 != 0) {
                    i5 = i6;
                } else if (typedValue2.type != 16 || typedValue2.data != 0) {
                    throw new XmlPullParserException("unsupported value '" + ((Object) typedValue2.string) + "' for " + zVarA.b() + ". Must be a reference to a resource.");
                }
                objH = Integer.valueOf(i5);
            } else {
                int i7 = typedValue2.resourceId;
                if (i7 != 0) {
                    if (zVarA != null) {
                        throw new XmlPullParserException("unsupported value '" + ((Object) typedValue2.string) + "' for " + zVarA.b() + ". You must use a \"" + zVar.b() + "\" type to reference other resources.");
                    }
                    objH = Integer.valueOf(i7);
                    zVarA = zVar;
                } else if (zVarA == z.f3575m) {
                    objH = a5.getString(androidx.navigation.common.R$styleable.NavArgument_android_defaultValue);
                } else {
                    int i8 = typedValue2.type;
                    if (i8 == 3) {
                        String string2 = typedValue2.string.toString();
                        if (zVarA == null) {
                            zVarA = z.INSTANCE.b(string2);
                        }
                        objH = zVarA.h(string2);
                    } else if (i8 == 4) {
                        zVarA = INSTANCE.a(typedValue2, zVarA, z.f3571i, string, "float");
                        objH = Float.valueOf(typedValue2.getFloat());
                    } else if (i8 == 5) {
                        zVarA = INSTANCE.a(typedValue2, zVarA, z.f3566d, string, "dimension");
                        objH = Integer.valueOf((int) typedValue2.getDimension(res.getDisplayMetrics()));
                    } else if (i8 == 18) {
                        zVarA = INSTANCE.a(typedValue2, zVarA, z.f3573k, string, "boolean");
                        objH = Boolean.valueOf(typedValue2.data != 0);
                    } else {
                        if (i8 < 16 || i8 > 31) {
                            throw new XmlPullParserException("unsupported argument type " + typedValue2.type);
                        }
                        z<Object> zVar2 = z.f3571i;
                        if (zVarA == zVar2) {
                            zVarA = INSTANCE.a(typedValue2, zVarA, zVar2, string, "float");
                            objH = Float.valueOf(typedValue2.data);
                        } else {
                            zVarA = INSTANCE.a(typedValue2, zVarA, z.f3566d, string, "integer");
                            objH = Integer.valueOf(typedValue2.data);
                        }
                    }
                }
            }
        }
        if (objH != null) {
            aVar.b(objH);
        }
        if (zVarA != null) {
            aVar.d(zVarA);
        }
        return aVar.a();
    }

    private final void e(Resources res, Bundle bundle, AttributeSet attrs, int graphResId) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = res.obtainAttributes(attrs, androidx.navigation.common.R$styleable.NavArgument);
        t.e(typedArrayObtainAttributes, "res.obtainAttributes(att… R.styleable.NavArgument)");
        String string = typedArrayObtainAttributes.getString(androidx.navigation.common.R$styleable.NavArgument_android_name);
        if (string == null) {
            throw new XmlPullParserException("Arguments must have a name");
        }
        t.e(string, "array.getString(R.stylea…uments must have a name\")");
        i iVarD = d(typedArrayObtainAttributes, res, graphResId);
        if (iVarD.getIsDefaultValuePresent()) {
            iVarD.d(string, bundle);
        }
        G g5 = G.a;
        typedArrayObtainAttributes.recycle();
    }

    private final void f(Resources res, r dest, AttributeSet attrs, int graphResId) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = res.obtainAttributes(attrs, androidx.navigation.common.R$styleable.NavArgument);
        t.e(typedArrayObtainAttributes, "res.obtainAttributes(att… R.styleable.NavArgument)");
        String string = typedArrayObtainAttributes.getString(androidx.navigation.common.R$styleable.NavArgument_android_name);
        if (string == null) {
            throw new XmlPullParserException("Arguments must have a name");
        }
        t.e(string, "array.getString(R.stylea…uments must have a name\")");
        dest.a(string, d(typedArrayObtainAttributes, res, graphResId));
        G g5 = G.a;
        typedArrayObtainAttributes.recycle();
    }

    private final void g(Resources res, r dest, AttributeSet attrs) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = res.obtainAttributes(attrs, androidx.navigation.common.R$styleable.NavDeepLink);
        t.e(typedArrayObtainAttributes, "res.obtainAttributes(att… R.styleable.NavDeepLink)");
        String string = typedArrayObtainAttributes.getString(androidx.navigation.common.R$styleable.NavDeepLink_uri);
        String string2 = typedArrayObtainAttributes.getString(androidx.navigation.common.R$styleable.NavDeepLink_action);
        String string3 = typedArrayObtainAttributes.getString(androidx.navigation.common.R$styleable.NavDeepLink_mimeType);
        if ((string == null || string.length() == 0) && ((string2 == null || string2.length() == 0) && (string3 == null || string3.length() == 0))) {
            throw new XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
        }
        o.a aVar = new o.a();
        if (string != null) {
            String packageName = this.context.getPackageName();
            t.e(packageName, "context.packageName");
            aVar.d(s.H(string, "${applicationId}", packageName, false, 4, (Object) null));
        }
        if (string2 != null && string2.length() != 0) {
            String packageName2 = this.context.getPackageName();
            t.e(packageName2, "context.packageName");
            aVar.b(s.H(string2, "${applicationId}", packageName2, false, 4, (Object) null));
        }
        if (string3 != null) {
            String packageName3 = this.context.getPackageName();
            t.e(packageName3, "context.packageName");
            aVar.c(s.H(string3, "${applicationId}", packageName3, false, 4, (Object) null));
        }
        dest.d(aVar.a());
        G g5 = G.a;
        typedArrayObtainAttributes.recycle();
    }

    @SuppressLint({"ResourceType"})
    public final s b(int graphResId) {
        int next;
        Resources resources = this.context.getResources();
        XmlResourceParser xml = resources.getXml(graphResId);
        t.e(xml, "res.getXml(graphResId)");
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            try {
                try {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } catch (Exception e5) {
                    throw new RuntimeException("Exception inflating " + resources.getResourceName(graphResId) + " line " + xml.getLineNumber(), e5);
                }
            } catch (Throwable th) {
                xml.close();
                throw th;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        t.e(resources, "res");
        t.e(attributeSetAsAttributeSet, "attrs");
        r rVarA = a(resources, xml, attributeSetAsAttributeSet, graphResId);
        if (rVarA instanceof s) {
            s sVar = (s) rVarA;
            xml.close();
            return sVar;
        }
        throw new IllegalArgumentException(("Root element <" + name + "> did not inflate into a NavGraph").toString());
    }
}
