package kotlin;

import Ua.p;
import Ua.s;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.q;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.v;
import za.k;
import za.l;

/* JADX INFO: compiled from: NavDeepLink.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0010!\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0004'+\u000f,B'\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\n\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010 \u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001d\u001a\u00020\u001c2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u001eH\u0007¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u000e2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0019H\u0016¢\u0006\u0004\b%\u0010&R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010(\u001a\u0004\b-\u0010*R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010/R \u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010(R\u001d\u00109\u001a\u0004\u0018\u00010\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u00106\u001a\u0004\b7\u00108R\u0016\u0010;\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010:R\u0016\u0010=\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0018\u0010>\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010(R\u001d\u0010?\u001a\u0004\u0018\u00010\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u00106\u001a\u0004\b<\u00108R*\u0010E\u001a\u00020\u000e2\u0006\u0010@\u001a\u00020\u000e8G@@X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010:\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00020F8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b2\u0010G¨\u0006I"}, d2 = {"LO1/o;", "", "", "uriPattern", "action", "mimeType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "uri", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "uriRegex", "Ljava/util/regex/Pattern;", "fillInPattern", "", "c", "(Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/regex/Pattern;)Z", "Landroid/os/Bundle;", "bundle", "name", "value", "LO1/i;", "argument", "m", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;LO1/i;)Z", "", "h", "(Ljava/lang/String;)I", "Landroid/net/Uri;", "deepLink", "", "arguments", "f", "(Landroid/net/Uri;Ljava/util/Map;)Landroid/os/Bundle;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "b", "d", "g", "", "Ljava/util/List;", "", "LO1/o$d;", "e", "Ljava/util/Map;", "paramArgMap", "patternFinalRegex", "Lza/k;", "j", "()Ljava/util/regex/Pattern;", "pattern", "Z", "isParameterizedQuery", "i", "isSingleQueryParamValueOnly", "mimeTypeFinalRegex", "mimeTypePattern", "<set-?>", "l", "()Z", "setExactDeepLink$navigation_common_release", "(Z)V", "isExactDeepLink", "", "()Ljava/util/List;", "argumentsNames", "navigation-common_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
public final class o {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final b f3473m = new b(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Deprecated
    private static final Pattern f3474n = Pattern.compile("^[a-zA-Z]+[+\\w\\-.]*:");

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String uriPattern;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String action;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String mimeType;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String patternFinalRegex;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean isParameterizedQuery;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isSingleQueryParamValueOnly;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private String mimeTypeFinalRegex;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private boolean isExactDeepLink;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<String> arguments = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Map<String, d> paramArgMap = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final k pattern = l.a(new f());

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final k mimeTypePattern = l.a(new e());

    /* JADX INFO: compiled from: NavDeepLink.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00062\u00020\u0001:\u0001\rB\t\b\u0017¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000f¨\u0006\u0010"}, d2 = {"LO1/o$a;", "", "<init>", "()V", "", "uriPattern", "d", "(Ljava/lang/String;)LO1/o$a;", "action", "b", "mimeType", "c", "LO1/o;", "a", "()LO1/o;", "Ljava/lang/String;", "navigation-common_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String uriPattern;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private String action;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private String mimeType;

        public final o a() {
            return new o(this.uriPattern, this.action, this.mimeType);
        }

        public final a b(String action) {
            t.f(action, "action");
            if (action.length() <= 0) {
                throw new IllegalArgumentException("The NavDeepLink cannot have an empty action.");
            }
            this.action = action;
            return this;
        }

        public final a c(String mimeType) {
            t.f(mimeType, "mimeType");
            this.mimeType = mimeType;
            return this;
        }

        public final a d(String uriPattern) {
            t.f(uriPattern, "uriPattern");
            this.uriPattern = uriPattern;
            return this;
        }
    }

    /* JADX INFO: compiled from: NavDeepLink.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LO1/o$b;", "", "<init>", "()V", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "SCHEME_PATTERN", "Ljava/util/regex/Pattern;", "navigation-common_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    private static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.k kVar) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: NavDeepLink.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u0005R\"\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u0005¨\u0006\u0012"}, d2 = {"LO1/o$c;", "", "", "mimeType", "<init>", "(Ljava/lang/String;)V", "other", "", "a", "(LO1/o$c;)I", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "setType", "type", "b", "setSubType", "subType", "navigation-common_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    private static final class c implements Comparable<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String type;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private String subType;

        public c(String str) {
            List listK;
            t.f(str, "mimeType");
            List listL = new p("/").l(str, 0);
            if (listL.isEmpty()) {
                listK = q.k();
            } else {
                ListIterator listIterator = listL.listIterator(listL.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        listK = q.W0(listL, listIterator.nextIndex() + 1);
                    }
                }
                listK = q.k();
            }
            this.type = (String) listK.get(0);
            this.subType = (String) listK.get(1);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c other) {
            t.f(other, "other");
            int i5 = t.a(this.type, other.type) ? 2 : 0;
            return t.a(this.subType, other.subType) ? i5 + 1 : i5;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getSubType() {
            return this.subType;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getType() {
            return this.type;
        }
    }

    /* JADX INFO: compiled from: NavDeepLink.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eR$\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\bR\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"LO1/o$d;", "", "<init>", "()V", "", "name", "Lza/G;", "a", "(Ljava/lang/String;)V", "", "index", "b", "(I)Ljava/lang/String;", "f", "()I", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "e", "paramRegex", "", "Ljava/util/List;", "c", "()Ljava/util/List;", "arguments", "navigation-common_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String paramRegex;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final List<String> arguments = new ArrayList();

        public final void a(String name) {
            t.f(name, "name");
            this.arguments.add(name);
        }

        public final String b(int index) {
            return this.arguments.get(index);
        }

        public final List<String> c() {
            return this.arguments;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getParamRegex() {
            return this.paramRegex;
        }

        public final void e(String str) {
            this.paramRegex = str;
        }

        public final int f() {
            return this.arguments.size();
        }
    }

    /* JADX INFO: compiled from: NavDeepLink.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ljava/util/regex/Pattern;", "a", "()Ljava/util/regex/Pattern;"}, k = 3, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class e extends v implements Ka.a<Pattern> {
        e() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Pattern invoke() {
            String str = o.this.mimeTypeFinalRegex;
            if (str != null) {
                return Pattern.compile(str);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: NavDeepLink.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ljava/util/regex/Pattern;", "a", "()Ljava/util/regex/Pattern;"}, k = 3, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class f extends v implements Ka.a<Pattern> {
        f() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Pattern invoke() {
            String str = o.this.patternFinalRegex;
            if (str != null) {
                return Pattern.compile(str, 2);
            }
            return null;
        }
    }

    public o(String str, String str2, String str3) {
        this.uriPattern = str;
        this.action = str2;
        this.mimeType = str3;
        if (str != null) {
            Uri uri = Uri.parse(str);
            this.isParameterizedQuery = uri.getQuery() != null;
            StringBuilder sb = new StringBuilder("^");
            if (!f3474n.matcher(str).find()) {
                sb.append("http[s]?://");
            }
            Pattern patternCompile = Pattern.compile("\\{(.+?)\\}");
            if (this.isParameterizedQuery) {
                Matcher matcher = Pattern.compile("(\\?)").matcher(str);
                if (matcher.find()) {
                    String strSubstring = str.substring(0, matcher.start());
                    t.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    t.e(patternCompile, "fillInPattern");
                    this.isExactDeepLink = c(strSubstring, sb, patternCompile);
                }
                for (String str4 : uri.getQueryParameterNames()) {
                    StringBuilder sb2 = new StringBuilder();
                    String queryParameter = uri.getQueryParameter(str4);
                    if (queryParameter == null) {
                        this.isSingleQueryParamValueOnly = true;
                        queryParameter = str4;
                    }
                    Matcher matcher2 = patternCompile.matcher(queryParameter);
                    d dVar = new d();
                    int iEnd = 0;
                    while (matcher2.find()) {
                        String strGroup = matcher2.group(1);
                        if (strGroup == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        dVar.a(strGroup);
                        t.e(queryParameter, "queryParam");
                        String strSubstring2 = queryParameter.substring(iEnd, matcher2.start());
                        t.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb2.append(Pattern.quote(strSubstring2));
                        sb2.append("(.+?)?");
                        iEnd = matcher2.end();
                    }
                    if (iEnd < queryParameter.length()) {
                        t.e(queryParameter, "queryParam");
                        String strSubstring3 = queryParameter.substring(iEnd);
                        t.e(strSubstring3, "this as java.lang.String).substring(startIndex)");
                        sb2.append(Pattern.quote(strSubstring3));
                    }
                    String string = sb2.toString();
                    t.e(string, "argRegex.toString()");
                    dVar.e(s.H(string, ".*", "\\E.*\\Q", false, 4, (Object) null));
                    Map<String, d> map = this.paramArgMap;
                    t.e(str4, "paramName");
                    map.put(str4, dVar);
                }
            } else {
                t.e(patternCompile, "fillInPattern");
                this.isExactDeepLink = c(str, sb, patternCompile);
            }
            String string2 = sb.toString();
            t.e(string2, "uriRegex.toString()");
            this.patternFinalRegex = s.H(string2, ".*", "\\E.*\\Q", false, 4, (Object) null);
        }
        if (this.mimeType != null) {
            if (!Pattern.compile("^[\\s\\S]+/[\\s\\S]+$").matcher(this.mimeType).matches()) {
                throw new IllegalArgumentException(("The given mimeType " + this.mimeType + " does not match to required \"type/subtype\" format").toString());
            }
            c cVar = new c(this.mimeType);
            this.mimeTypeFinalRegex = s.H("^(" + cVar.getType() + "|[*]+)/(" + cVar.getSubType() + "|[*]+)$", "*|[*]", "[\\s\\S]", false, 4, (Object) null);
        }
    }

    private final boolean c(String uri, StringBuilder uriRegex, Pattern fillInPattern) {
        Matcher matcher = fillInPattern.matcher(uri);
        boolean z4 = !s.T(uri, ".*", false, 2, (Object) null);
        int iEnd = 0;
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (strGroup == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            this.arguments.add(strGroup);
            String strSubstring = uri.substring(iEnd, matcher.start());
            t.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            uriRegex.append(Pattern.quote(strSubstring));
            uriRegex.append("([^/]+?)");
            iEnd = matcher.end();
            z4 = false;
        }
        if (iEnd < uri.length()) {
            String strSubstring2 = uri.substring(iEnd);
            t.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
            uriRegex.append(Pattern.quote(strSubstring2));
        }
        uriRegex.append("($|(\\?(.)*)|(\\#(.)*))");
        return z4;
    }

    private final Pattern i() {
        return (Pattern) this.mimeTypePattern.getValue();
    }

    private final Pattern j() {
        return (Pattern) this.pattern.getValue();
    }

    private final boolean m(Bundle bundle, String name, String value, i argument) {
        if (argument != null) {
            argument.a().d(bundle, name, value);
            return false;
        }
        bundle.putString(name, value);
        return false;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    public final List<String> e() {
        List<String> list = this.arguments;
        Collection<d> collectionValues = this.paramArgMap.values();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            q.B(arrayList, ((d) it.next()).c());
        }
        return q.J0(list, arrayList);
    }

    public boolean equals(Object other) {
        if (other != null && (other instanceof o)) {
            o oVar = (o) other;
            if (t.a(this.uriPattern, oVar.uriPattern) && t.a(this.action, oVar.action) && t.a(this.mimeType, oVar.mimeType)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r16v0, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r17v0, types: [O1.o] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.os.Bundle, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.regex.Matcher] */
    public final Bundle f(Uri deepLink, Map<String, i> arguments) {
        ?? r6;
        ?? r16;
        ?? r12;
        String strGroup;
        Matcher matcher;
        t.f(deepLink, "deepLink");
        t.f(arguments, "arguments");
        Pattern patternJ = j();
        ?? r5 = 0;
        r5 = 0;
        Matcher matcher2 = patternJ != null ? patternJ.matcher(deepLink.toString()) : null;
        if (matcher2 == null || !matcher2.matches()) {
            return null;
        }
        Bundle bundle = new Bundle();
        int size = this.arguments.size();
        int i5 = 0;
        while (i5 < size) {
            String str = this.arguments.get(i5);
            i5++;
            String strDecode = Uri.decode(matcher2.group(i5));
            i iVar = arguments.get(str);
            try {
                t.e(strDecode, "value");
                if (m(bundle, str, strDecode, iVar)) {
                    return null;
                }
            } catch (IllegalArgumentException unused) {
            }
        }
        if (this.isParameterizedQuery) {
            for (String str2 : this.paramArgMap.keySet()) {
                d dVar = this.paramArgMap.get(str2);
                String queryParameter = deepLink.getQueryParameter(str2);
                if (this.isSingleQueryParamValueOnly) {
                    String string = deepLink.toString();
                    t.e(string, "deepLink.toString()");
                    String strR0 = s.R0(string, '?', (String) r5, 2, (Object) r5);
                    if (!t.a(strR0, string)) {
                        queryParameter = strR0;
                    }
                }
                if (queryParameter != null) {
                    t.c(dVar);
                    matcher = Pattern.compile(dVar.getParamRegex(), 32).matcher(queryParameter);
                    if (!matcher.matches()) {
                        r6 = matcher;
                        return r5;
                    }
                } else {
                    r6 = r5;
                }
                r6 = matcher;
                Bundle bundle2 = new Bundle();
                try {
                    t.c(dVar);
                    int iF = dVar.f();
                    int i6 = 0;
                    ?? r7 = r5;
                    while (i6 < iF) {
                        if (r6 != 0) {
                            strGroup = r6.group(i6 + 1);
                            if (strGroup == null) {
                                r12 = strGroup;
                                r12 = "";
                            }
                        } else {
                            r12 = r7;
                        }
                        r12 = strGroup;
                        String strB = dVar.b(i6);
                        i iVar2 = arguments.get(strB);
                        if (r12 != 0) {
                            StringBuilder sb = new StringBuilder();
                            r16 = r7;
                            try {
                                sb.append('{');
                                sb.append(strB);
                                sb.append('}');
                                if (!t.a((Object) r12, sb.toString()) && m(bundle2, strB, r12, iVar2)) {
                                    return r16;
                                }
                            } catch (IllegalArgumentException unused2) {
                                continue;
                            }
                        } else {
                            r16 = r7;
                        }
                        i6++;
                        r7 = r16;
                    }
                    r16 = r7;
                    bundle.putAll(bundle2);
                } catch (IllegalArgumentException unused3) {
                    r16 = r5;
                }
                r5 = r16;
            }
        }
        ?? r17 = r5;
        for (Map.Entry<String, i> entry : arguments.entrySet()) {
            String key = entry.getKey();
            i value = entry.getValue();
            if (value != null && !value.getIsNullable() && !value.getIsDefaultValuePresent() && !bundle.containsKey(key)) {
                return r17;
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    public final int h(String mimeType) {
        t.f(mimeType, "mimeType");
        if (this.mimeType == null) {
            return -1;
        }
        Pattern patternI = i();
        t.c(patternI);
        if (patternI.matcher(mimeType).matches()) {
            return new c(this.mimeType).compareTo(new c(mimeType));
        }
        return -1;
    }

    public int hashCode() {
        String str = this.uriPattern;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.action;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.mimeType;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getUriPattern() {
        return this.uriPattern;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getIsExactDeepLink() {
        return this.isExactDeepLink;
    }
}
