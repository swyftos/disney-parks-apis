package kotlin;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import com.disney.wdpro.analytics.f;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import n9.c;
import n9.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xmlpull.v1.XmlPullParserException;
import t4.e;
import v8.a;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \"2\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J3\u0010\u001a\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\n\u0010\u0019\u001a\u00060\u0017j\u0002`\u00182\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010!J7\u0010\"\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u00020$2\b\b\u0001\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010(¨\u0006)"}, d2 = {"Lu8/x1;", ResidentOffersDataFactory.EMPTY_STRING, "Landroid/content/Context;", "context", "Lu8/m2;", "navigatorProvider", "<init>", "(Landroid/content/Context;Lu8/m2;)V", "Landroid/content/res/Resources;", "res", "Landroid/content/res/XmlResourceParser;", "parser", "Landroid/util/AttributeSet;", "attrs", ResidentOffersDataFactory.EMPTY_STRING, "graphResId", "Lu8/k1;", "a", "(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;Landroid/util/AttributeSet;I)Lu8/k1;", "dest", ResidentOffersDataFactory.EMPTY_STRING, "f", "(Landroid/content/res/Resources;Lu8/k1;Landroid/util/AttributeSet;I)V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "savedState", "e", "(Landroid/content/res/Resources;Landroid/os/Bundle;Landroid/util/AttributeSet;I)V", "Landroid/content/res/TypedArray;", "Lu8/b0;", "d", "(Landroid/content/res/TypedArray;Landroid/content/res/Resources;I)Lu8/b0;", "g", "(Landroid/content/res/Resources;Lu8/k1;Landroid/util/AttributeSet;)V", "c", "(Landroid/content/res/Resources;Lu8/k1;Landroid/util/AttributeSet;Landroid/content/res/XmlResourceParser;I)V", "Lu8/o1;", "b", "(I)Lu8/o1;", "Landroid/content/Context;", "Lu8/m2;", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavInflater.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavInflater.android.kt\nandroidx/navigation/NavInflater\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n+ 4 Context.kt\nandroidx/core/content/ContextKt\n+ 5 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 7 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 8 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 9 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,367:1\n1#2:368\n1#2:408\n233#3,3:369\n233#3,3:372\n233#3,3:375\n233#3,3:378\n52#4,8:381\n60#4:412\n27#5:389\n46#5:390\n32#5,4:391\n31#5,7:401\n126#6:395\n153#6,3:396\n37#7,2:399\n106#8:409\n90#8:411\n46#9:410\n*S KotlinDebug\n*F\n+ 1 NavInflater.android.kt\nandroidx/navigation/NavInflater\n*L\n314#1:408\n112#1:369,3\n130#1:372,3\n146#1:375,3\n263#1:378,3\n297#1:381,8\n297#1:412\n314#1:389\n314#1:390\n314#1:391,4\n314#1:401,7\n314#1:395\n314#1:396,3\n314#1:399,2\n314#1:409\n334#1:411\n314#1:410\n*E\n"})
public final class x1 {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final ThreadLocal<TypedValue> d = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final m2 navigatorProvider;

    /* JADX INFO: renamed from: u8.x1$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\t8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lu8/x1$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Landroid/util/TypedValue;", "value", "Lu8/b2;", "navType", "expectedNavType", ResidentOffersDataFactory.EMPTY_STRING, "argType", "foundType", "a", "(Landroid/util/TypedValue;Lu8/b2;Lu8/b2;Ljava/lang/String;Ljava/lang/String;)Lu8/b2;", "TAG_ARGUMENT", "Ljava/lang/String;", "TAG_DEEP_LINK", "TAG_ACTION", "TAG_INCLUDE", "APPLICATION_ID_PLACEHOLDER", "Ljava/lang/ThreadLocal;", "sTmpValue", "Ljava/lang/ThreadLocal;", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final b2<?> a(@NotNull TypedValue value, @Nullable b2<?> navType, @NotNull b2<?> expectedNavType, @Nullable String argType, @NotNull String foundType) throws XmlPullParserException {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(expectedNavType, "expectedNavType");
            Intrinsics.checkNotNullParameter(foundType, "foundType");
            if (navType == null || navType == expectedNavType) {
                return navType == null ? expectedNavType : navType;
            }
            throw new XmlPullParserException("Type is " + argType + " but found " + foundType + ": " + value.data);
        }

        private Companion() {
        }
    }

    public x1(@NotNull Context context, @NotNull m2 m2Var) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(m2Var, "navigatorProvider");
        this.context = context;
        this.navigatorProvider = m2Var;
    }

    private final k1 a(Resources res, XmlResourceParser parser, AttributeSet attrs, int graphResId) throws XmlPullParserException, IOException {
        int depth;
        m2 m2Var = this.navigatorProvider;
        String name = parser.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        k1 k1VarC = m2Var.e(name).c();
        k1VarC.x(this.context, attrs);
        int depth2 = parser.getDepth() + 1;
        while (true) {
            int next = parser.next();
            if (next == 1 || ((depth = parser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2) {
                String name2 = parser.getName();
                if (Intrinsics.areEqual("argument", name2)) {
                    this.f(res, k1VarC, attrs, graphResId);
                } else if (Intrinsics.areEqual("deepLink", name2)) {
                    this.g(res, k1VarC, attrs);
                } else if (Intrinsics.areEqual(f.KEY_TRACK_ACTION, name2)) {
                    this.c(res, k1VarC, attrs, parser, graphResId);
                } else {
                    x1 x1Var = this;
                    Resources resources = res;
                    XmlResourceParser xmlResourceParser = parser;
                    AttributeSet attributeSet = attrs;
                    int i = graphResId;
                    if (Intrinsics.areEqual("include", name2) && (k1VarC instanceof o1)) {
                        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, q2.NavInclude);
                        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "obtainAttributes(...)");
                        ((o1) k1VarC).F(x1Var.b(typedArrayObtainAttributes.getResourceId(q2.NavInclude_graph, 0)));
                        Unit unit = Unit.INSTANCE;
                        typedArrayObtainAttributes.recycle();
                    } else if (k1VarC instanceof o1) {
                        ((o1) k1VarC).F(x1Var.a(resources, xmlResourceParser, attributeSet, i));
                    }
                    this = x1Var;
                    res = resources;
                    attrs = attributeSet;
                    parser = xmlResourceParser;
                    graphResId = i;
                }
            }
        }
        return k1VarC;
    }

    private final void c(Resources res, k1 dest, AttributeSet attrs, XmlResourceParser parser, int graphResId) throws XmlPullParserException, IOException {
        Pair[] pairArr;
        int depth;
        Context context = this.context;
        int[] iArr = a.NavAction;
        Intrinsics.checkNotNullExpressionValue(iArr, "NavAction");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, iArr, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(a.NavAction_android_id, 0);
        x xVar = new x(typedArrayObtainStyledAttributes.getResourceId(a.NavAction_destination, 0), null, null, 6, null);
        y1.a aVar = new y1.a();
        aVar.d(typedArrayObtainStyledAttributes.getBoolean(a.NavAction_launchSingleTop, false));
        aVar.l(typedArrayObtainStyledAttributes.getBoolean(a.NavAction_restoreState, false));
        aVar.g(typedArrayObtainStyledAttributes.getResourceId(a.NavAction_popUpTo, -1), typedArrayObtainStyledAttributes.getBoolean(a.NavAction_popUpToInclusive, false), typedArrayObtainStyledAttributes.getBoolean(a.NavAction_popUpToSaveState, false));
        aVar.b(typedArrayObtainStyledAttributes.getResourceId(a.NavAction_enterAnim, -1));
        aVar.c(typedArrayObtainStyledAttributes.getResourceId(a.NavAction_exitAnim, -1));
        aVar.e(typedArrayObtainStyledAttributes.getResourceId(a.NavAction_popEnterAnim, -1));
        aVar.f(typedArrayObtainStyledAttributes.getResourceId(a.NavAction_popExitAnim, -1));
        xVar.e(aVar.a());
        Map mapEmptyMap = MapsKt.emptyMap();
        if (mapEmptyMap.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapEmptyMap.size());
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                arrayList.add(TuplesKt.to((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleA = e.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        k.a(bundleA);
        int depth2 = parser.getDepth() + 1;
        while (true) {
            int next = parser.next();
            if (next == 1 || ((depth = parser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && Intrinsics.areEqual("argument", parser.getName())) {
                e(res, bundleA, attrs, graphResId);
            }
        }
        if (!c.x(c.a(bundleA))) {
            xVar.d(bundleA);
        }
        dest.y(resourceId, xVar);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final b0 d(TypedArray a, Resources res, int graphResId) throws XmlPullParserException {
        int iValueOf;
        b0.a aVar = new b0.a();
        aVar.c(a.getBoolean(a.NavArgument_nullable, false));
        ThreadLocal<TypedValue> threadLocal = d;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        TypedValue typedValue2 = typedValue;
        String string = a.getString(a.NavArgument_argType);
        Object objL = null;
        b2<Object> b2VarA = string != null ? w1.a(b2.INSTANCE, string, res.getResourcePackageName(graphResId)) : null;
        if (a.getValue(a.NavArgument_android_defaultValue, typedValue2)) {
            b2<Object> b2Var = b2.e;
            if (b2VarA == b2Var) {
                int i = typedValue2.resourceId;
                if (i != 0) {
                    iValueOf = Integer.valueOf(i);
                } else {
                    if (typedValue2.type != 16 || typedValue2.data != 0) {
                        throw new XmlPullParserException("unsupported value '" + ((Object) typedValue2.string) + "' for " + b2VarA.getName() + ". Must be a reference to a resource.");
                    }
                    iValueOf = 0;
                }
                objL = iValueOf;
            } else {
                int i2 = typedValue2.resourceId;
                if (i2 != 0) {
                    if (b2VarA != null) {
                        throw new XmlPullParserException("unsupported value '" + ((Object) typedValue2.string) + "' for " + b2VarA.getName() + ". You must use a \"" + b2Var.getName() + "\" type to reference other resources.");
                    }
                    objL = Integer.valueOf(i2);
                    b2VarA = b2Var;
                } else if (b2VarA == b2.q) {
                    objL = a.getString(a.NavArgument_android_defaultValue);
                } else {
                    int i3 = typedValue2.type;
                    if (i3 == 3) {
                        String string2 = typedValue2.string.toString();
                        if (b2VarA == null) {
                            b2VarA = b2.INSTANCE.b(string2);
                        }
                        objL = b2VarA.l(string2);
                    } else if (i3 == 4) {
                        b2VarA = INSTANCE.a(typedValue2, b2VarA, b2.k, string, "float");
                        objL = Float.valueOf(typedValue2.getFloat());
                    } else if (i3 == 5) {
                        b2VarA = INSTANCE.a(typedValue2, b2VarA, b2.d, string, "dimension");
                        objL = Integer.valueOf((int) typedValue2.getDimension(res.getDisplayMetrics()));
                    } else if (i3 == 18) {
                        b2VarA = INSTANCE.a(typedValue2, b2VarA, b2.n, string, "boolean");
                        objL = Boolean.valueOf(typedValue2.data != 0);
                    } else {
                        if (i3 < 16 || i3 > 31) {
                            throw new XmlPullParserException("unsupported argument type " + typedValue2.type);
                        }
                        b2<Object> b2Var2 = b2.k;
                        if (b2VarA == b2Var2) {
                            b2VarA = INSTANCE.a(typedValue2, b2VarA, b2Var2, string, "float");
                            objL = Float.valueOf(typedValue2.data);
                        } else {
                            b2VarA = INSTANCE.a(typedValue2, b2VarA, b2.d, string, "integer");
                            objL = Integer.valueOf(typedValue2.data);
                        }
                    }
                }
            }
        }
        if (objL != null) {
            aVar.b(objL);
        }
        if (b2VarA != null) {
            aVar.d(b2VarA);
        }
        return aVar.a();
    }

    private final void e(Resources res, Bundle savedState, AttributeSet attrs, int graphResId) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = res.obtainAttributes(attrs, a.NavArgument);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "obtainAttributes(...)");
        String string = typedArrayObtainAttributes.getString(a.NavArgument_android_name);
        if (string == null) {
            throw new XmlPullParserException("Arguments must have a name");
        }
        b0 b0VarD = d(typedArrayObtainAttributes, res, graphResId);
        if (b0VarD.getIsDefaultValuePresent()) {
            b0VarD.e(string, savedState);
        }
        Unit unit = Unit.INSTANCE;
        typedArrayObtainAttributes.recycle();
    }

    private final void f(Resources res, k1 dest, AttributeSet attrs, int graphResId) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = res.obtainAttributes(attrs, a.NavArgument);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "obtainAttributes(...)");
        String string = typedArrayObtainAttributes.getString(a.NavArgument_android_name);
        if (string == null) {
            throw new XmlPullParserException("Arguments must have a name");
        }
        dest.d(string, d(typedArrayObtainAttributes, res, graphResId));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainAttributes.recycle();
    }

    private final void g(Resources res, k1 dest, AttributeSet attrs) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = res.obtainAttributes(attrs, a.NavDeepLink);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "obtainAttributes(...)");
        String string = typedArrayObtainAttributes.getString(a.NavDeepLink_uri);
        String string2 = typedArrayObtainAttributes.getString(a.NavDeepLink_action);
        String string3 = typedArrayObtainAttributes.getString(a.NavDeepLink_mimeType);
        if ((string == null || string.length() == 0) && ((string2 == null || string2.length() == 0) && (string3 == null || string3.length() == 0))) {
            throw new XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
        }
        e1.a aVar = new e1.a();
        if (string != null) {
            String packageName = this.context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            aVar.d(StringsKt.replace$default(string, "${applicationId}", packageName, false, 4, (Object) null));
        }
        if (string2 != null && string2.length() != 0) {
            String packageName2 = this.context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName2, "getPackageName(...)");
            aVar.b(StringsKt.replace$default(string2, "${applicationId}", packageName2, false, 4, (Object) null));
        }
        if (string3 != null) {
            String packageName3 = this.context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName3, "getPackageName(...)");
            aVar.c(StringsKt.replace$default(string3, "${applicationId}", packageName3, false, 4, (Object) null));
        }
        dest.e(aVar.a());
        Unit unit = Unit.INSTANCE;
        typedArrayObtainAttributes.recycle();
    }

    @SuppressLint({"ResourceType"})
    @NotNull
    public final o1 b(int graphResId) {
        int next;
        Resources resources = this.context.getResources();
        XmlResourceParser xml = resources.getXml(graphResId);
        Intrinsics.checkNotNullExpressionValue(xml, "getXml(...)");
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            try {
                try {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } catch (Exception e) {
                    throw new RuntimeException("Exception inflating " + resources.getResourceName(graphResId) + " line " + xml.getLineNumber(), e);
                }
            } catch (Throwable th2) {
                xml.close();
                throw th2;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        Intrinsics.checkNotNull(resources);
        Intrinsics.checkNotNull(attributeSetAsAttributeSet);
        k1 k1VarA = a(resources, xml, attributeSetAsAttributeSet, graphResId);
        if (k1VarA instanceof o1) {
            o1 o1Var = (o1) k1VarA;
            xml.close();
            return o1Var;
        }
        throw new IllegalArgumentException(("Root element <" + name + "> did not inflate into a NavGraph").toString());
    }
}
