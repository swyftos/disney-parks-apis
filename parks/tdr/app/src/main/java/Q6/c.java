package Q6;

import Ia.k;
import Ka.l;
import S6.Library;
import S6.License;
import Ta.m;
import Ua.p;
import Ua.s;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.util.Log;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.M;
import kotlin.collections.U;
import kotlin.collections.q;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.v;

/* JADX INFO: compiled from: Libs.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0002\u00130B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\t\u0010\nJ;\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJk\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\f0\"j\b\u0012\u0004\u0012\u00020\f`#2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00042\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u001f\u001a\u00020\u000f2\b\b\u0002\u0010 \u001a\u00020\u000f2\b\b\u0002\u0010!\u001a\u00020\u000f¢\u0006\u0004\b$\u0010%J#\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u000f¢\u0006\u0004\b&\u0010'J\u001d\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\f0\"j\b\u0012\u0004\u0012\u00020\f`#¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\u0012\u0012\u0004\u0012\u00020\f0\"j\b\u0012\u0004\u0012\u00020\f`#¢\u0006\u0004\b*\u0010)J\u001d\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u00170\"j\b\u0012\u0004\u0012\u00020\u0017`#¢\u0006\u0004\b+\u0010)J\u0017\u0010,\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b,\u0010-J+\u0010.\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b.\u0010/J+\u00100\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b0\u0010/J\u0017\u00101\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u0005¢\u0006\u0004\b1\u00102J)\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005032\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b4\u00105J)\u00108\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u00052\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000503¢\u0006\u0004\b8\u00109J/\u0010<\u001a\u00020;2 \u0010:\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000503\u0018\u000103¢\u0006\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010>R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\f0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010AR\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\f0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010AR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00170@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010AR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8F¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006G"}, d2 = {"LQ6/c;", "", "Landroid/content/Context;", "context", "", "", "fields", "", "libraryEnchantments", "<init>", "(Landroid/content/Context;[Ljava/lang/String;Ljava/util/Map;)V", "", "LS6/a;", "libraries", "searchTerm", "", "idOnly", "", "limit", "a", "(Ljava/util/List;Ljava/lang/String;ZI)Ljava/util/List;", "ctx", "licenseName", "LS6/b;", "e", "(Landroid/content/Context;Ljava/lang/String;)LS6/b;", "libraryName", "d", "(Landroid/content/Context;Ljava/lang/String;)LS6/a;", "internalLibraries", "excludeLibraries", "autoDetect", "checkCachedDetection", "sort", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "p", "(Landroid/content/Context;[Ljava/lang/String;[Ljava/lang/String;ZZZ)Ljava/util/ArrayList;", "f", "(Landroid/content/Context;Z)Ljava/util/List;", "i", "()Ljava/util/ArrayList;", "h", "m", "k", "(Ljava/lang/String;)LS6/a;", "c", "(Ljava/lang/String;ZI)Ljava/util/List;", "b", "l", "(Ljava/lang/String;)LS6/b;", "Ljava/util/HashMap;", "g", "(Landroid/content/Context;Ljava/lang/String;)Ljava/util/HashMap;", "insertIntoVar", "variables", "n", "(Ljava/lang/String;Ljava/util/HashMap;)Ljava/lang/String;", "modifications", "Lza/G;", "o", "(Ljava/util/HashMap;)V", "Z", "usedGradlePlugin", "", "Ljava/util/List;", "internLibraries", "externLibraries", "licenses", "j", "()Ljava/util/List;", "aboutlibraries-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private boolean usedGradlePlugin;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List<Library> internLibraries;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List<Library> externLibraries;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List<License> licenses;

    /* JADX INFO: compiled from: Libs.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"LQ6/c$b;", "", "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "aboutlibraries-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum b {
        AUTHOR_NAME,
        AUTHOR_WEBSITE,
        LIBRARY_NAME,
        LIBRARY_DESCRIPTION,
        LIBRARY_VERSION,
        LIBRARY_ARTIFACT_ID,
        LIBRARY_WEBSITE,
        LIBRARY_OPEN_SOURCE,
        LIBRARY_REPOSITORY_LINK,
        LIBRARY_CLASSPATH,
        LICENSE_NAME,
        LICENSE_SHORT_DESCRIPTION,
        LICENSE_DESCRIPTION,
        LICENSE_WEBSITE
    }

    /* JADX INFO: renamed from: Q6.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Libs.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LS6/a;", "library", "", "<anonymous>", "(LS6/a;)Z"}, k = 3, mv = {1, 5, 1})
    static final class C0030c extends v implements l<Library, Boolean> {
        final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0030c(String str) {
            super(1);
            this.a = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Library library) {
            t.f(library, "library");
            return Boolean.valueOf(s.R(library.getDefinedName(), this.a, true));
        }
    }

    /* JADX INFO: compiled from: Libs.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LS6/a;", "library", "", "<anonymous>", "(LS6/a;)Z"}, k = 3, mv = {1, 5, 1})
    static final class d extends v implements l<Library, Boolean> {
        final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str) {
            super(1);
            this.a = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Library library) {
            t.f(library, "library");
            boolean z = true;
            if (!s.R(library.getLibraryName(), this.a, true) && !s.R(library.getDefinedName(), this.a, true)) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX INFO: compiled from: Libs.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class e extends v implements l<String, String> {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Context context, String str) {
            super(1);
            this.a = context;
            this.b = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            t.f(str, "it");
            return U6.a.e(this.a, t.n(str, this.b));
        }
    }

    /* JADX INFO: compiled from: Libs.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class f extends v implements l<String, Boolean> {
        public static final f a = new f();

        f() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(String str) {
            t.f(str, "it");
            return Boolean.valueOf(!s.i0(str));
        }
    }

    public c(Context context, String[] strArr, Map<String, String> map) {
        Library libraryD;
        t.f(context, "context");
        t.f(strArr, "fields");
        t.f(map, "libraryEnchantments");
        this.internLibraries = new ArrayList();
        this.externLibraries = new ArrayList();
        this.licenses = new ArrayList();
        ArrayList<String> arrayList = new ArrayList();
        ArrayList<String> arrayList2 = new ArrayList();
        ArrayList<String> arrayList3 = new ArrayList();
        ArrayList<String> arrayList4 = new ArrayList();
        int length = strArr.length;
        int i = 0;
        while (i < length) {
            String str = strArr[i];
            i++;
            if (s.N(str, "define_license_", false, 2, (Object) null)) {
                arrayList.add(s.H(str, "define_license_", "", false, 4, (Object) null));
            } else if (s.N(str, "define_int_", false, 2, (Object) null)) {
                arrayList2.add(s.H(str, "define_int_", "", false, 4, (Object) null));
            } else if (s.N(str, "define_plu_", false, 2, (Object) null)) {
                arrayList4.add(s.H(str, "define_plu_", "", false, 4, (Object) null));
            } else if (s.N(str, "define_", false, 2, (Object) null)) {
                arrayList3.add(s.H(str, "define_", "", false, 4, (Object) null));
            }
        }
        for (String str2 : arrayList) {
            t.e(str2, "licenseIdentifier");
            License licenseE = e(context, str2);
            if (licenseE != null) {
                this.licenses.add(licenseE);
            }
        }
        for (String str3 : arrayList4) {
            t.e(str3, "pluginLibraryIdentifier");
            Library libraryD2 = d(context, str3);
            if (libraryD2 != null) {
                libraryD2.v(false);
                libraryD2.H(true);
                this.externLibraries.add(libraryD2);
                this.usedGradlePlugin = true;
                String str4 = map.get(str3);
                if (str4 != null && (libraryD = d(context, str4)) != null) {
                    libraryD2.b(libraryD);
                }
            }
        }
        if (arrayList4.isEmpty()) {
            for (String str5 : arrayList2) {
                t.e(str5, "internalIdentifier");
                Library libraryD3 = d(context, str5);
                if (libraryD3 != null) {
                    libraryD3.v(true);
                    this.internLibraries.add(libraryD3);
                }
            }
            for (String str6 : arrayList3) {
                t.e(str6, "externalIdentifier");
                Library libraryD4 = d(context, str6);
                if (libraryD4 != null) {
                    libraryD4.v(false);
                    this.externLibraries.add(libraryD4);
                }
            }
        }
    }

    private final List<Library> a(List<Library> libraries, String searchTerm, boolean idOnly, int limit) {
        Object next;
        if (limit == 1) {
            Iterator<T> it = libraries.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!s.z(((Library) next).getDefinedName(), searchTerm, true));
            Library library = (Library) next;
            if (library != null) {
                return q.e(library);
            }
        }
        l c0030c = idOnly ? new C0030c(searchTerm) : new d(searchTerm);
        ArrayList arrayList = new ArrayList();
        for (Object obj : libraries) {
            if (((Boolean) c0030c.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return q.W0(arrayList, limit);
    }

    private final Library d(Context ctx, String libraryName) {
        String strH = s.H(libraryName, "-", "_", false, 4, (Object) null);
        try {
            Library library = new Library(strH, false, false, U6.a.e(ctx, "library_" + strH + "_libraryName"), null, null, null, null, null, null, null, false, null, null, 16374, null);
            HashMap<String, String> mapG = g(ctx, strH);
            library.s(U6.a.e(ctx, "library_" + strH + "_author"));
            library.t(U6.a.e(ctx, "library_" + strH + "_authorWebsite"));
            library.x(n(U6.a.e(ctx, "library_" + strH + "_libraryDescription"), mapG));
            library.z(U6.a.e(ctx, "library_" + strH + "_libraryVersion"));
            library.w(U6.a.e(ctx, "library_" + strH + "_libraryArtifactId"));
            library.C(U6.a.e(ctx, "library_" + strH + "_libraryWebsite"));
            String strE = U6.a.e(ctx, "library_" + strH + "_licenseIds");
            String strE2 = U6.a.e(ctx, "library_" + strH + "_licenseId");
            if (s.i0(strE) && s.i0(strE2)) {
                library.E(U.c(new License("", U6.a.e(ctx, "library_" + strH + "_licenseVersion"), U6.a.e(ctx, "library_" + strH + "_licenseLink"), n(U6.a.e(ctx, "library_" + strH + "_licenseContent"), mapG), n(U6.a.e(ctx, "library_" + strH + "_licenseContent"), mapG))));
            } else {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (String str : s.i0(strE) ? q.e(strE2) : s.I0(strE, new String[]{","}, false, 0, 6, (Object) null)) {
                    License licenseL = l(str);
                    if (licenseL != null) {
                        License licenseB = License.b(licenseL, null, null, null, null, null, 31, null);
                        licenseB.j(n(licenseB.getLicenseShortDescription(), mapG));
                        licenseB.h(n(licenseB.getLicenseDescription(), mapG));
                        linkedHashSet.add(licenseB);
                    } else {
                        linkedHashSet.add(new License("", str, "", "", ""));
                    }
                }
                library.E(linkedHashSet);
            }
            Boolean boolValueOf = Boolean.valueOf(U6.a.e(ctx, "library_" + strH + "_isOpenSource"));
            t.e(boolValueOf, "valueOf(ctx.getStringRes… name + \"_isOpenSource\"))");
            library.G(boolValueOf.booleanValue());
            library.J(U6.a.e(ctx, "library_" + strH + "_repositoryLink"));
            library.u(U6.a.e(ctx, "library_" + strH + "_classPath"));
            if (s.i0(library.getLibraryName()) && s.i0(library.getLibraryDescription())) {
                return null;
            }
            return library;
        } catch (Exception e2) {
            Log.e("aboutlibraries", t.n("Failed to generateLibrary from file: ", e2));
            return null;
        }
    }

    private final License e(Context ctx, String licenseName) {
        String strH = s.H(licenseName, "-", "_", false, 4, (Object) null);
        try {
            String strE = U6.a.e(ctx, "license_" + strH + "_licenseDescription");
            if (s.N(strE, "raw:", false, 2, (Object) null)) {
                InputStream inputStreamOpenRawResource = ctx.getResources().openRawResource(U6.a.d(ctx, s.z0(strE, "raw:")));
                t.e(inputStreamOpenRawResource, "ctx.resources.openRawRes…on.removePrefix(\"raw:\")))");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, Ua.d.b), 8192);
                try {
                    strE = k.c(bufferedReader);
                    Ia.b.a(bufferedReader, (Throwable) null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Ia.b.a(bufferedReader, th);
                        throw th2;
                    }
                }
            }
            String str = strE;
            return new License(strH, U6.a.e(ctx, "license_" + strH + "_licenseName"), U6.a.e(ctx, "license_" + strH + "_licenseWebsite"), U6.a.e(ctx, "license_" + strH + "_licenseShortDescription"), str);
        } catch (Exception e2) {
            Log.e("aboutlibraries", t.n("Failed to generateLicense from file: ", e2));
            return null;
        }
    }

    public final List<Library> b(String searchTerm, boolean idOnly, int limit) {
        t.f(searchTerm, "searchTerm");
        return a(h(), searchTerm, idOnly, limit);
    }

    public final List<Library> c(String searchTerm, boolean idOnly, int limit) {
        t.f(searchTerm, "searchTerm");
        return a(i(), searchTerm, idOnly, limit);
    }

    public final List<Library> f(Context ctx, boolean checkCachedDetection) {
        List listL;
        List listK;
        t.f(ctx, "ctx");
        PackageInfo packageInfoC = U6.a.c(ctx);
        SharedPreferences sharedPreferences = ctx.getSharedPreferences("aboutLibraries", 0);
        boolean z = packageInfoC != null && sharedPreferences.getInt("versionCode", -1) == packageInfoC.versionCode;
        if (checkCachedDetection && packageInfoC != null && z) {
            String string = sharedPreferences.getString("autoDetectedLibraries", "");
            String[] strArr = null;
            if (string != null && (listL = new p(";").l(string, 0)) != null) {
                if (listL.isEmpty()) {
                    listK = q.k();
                    break;
                }
                ListIterator listIterator = listL.listIterator(listL.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        listK = q.k();
                        break;
                    }
                    if (((String) listIterator.previous()).length() != 0) {
                        listK = q.W0(listL, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                if (listK != null) {
                    Object[] array = listK.toArray(new String[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    strArr = (String[]) array;
                }
            }
            if (strArr != null) {
                if (!(strArr.length == 0)) {
                    ArrayList arrayList = new ArrayList(strArr.length);
                    Iterator itA = kotlin.jvm.internal.c.a(strArr);
                    while (itA.hasNext()) {
                        Library libraryK = k((String) itA.next());
                        if (libraryK != null) {
                            arrayList.add(libraryK);
                        }
                    }
                    return arrayList;
                }
            }
        }
        List<Library> listA = R6.a.a.a(ctx, j());
        if (packageInfoC != null && !z) {
            StringBuilder sb = new StringBuilder();
            for (Library library : listA) {
                sb.append(";");
                sb.append(library.getDefinedName());
            }
            sharedPreferences.edit().putInt("versionCode", packageInfoC.versionCode).putString("autoDetectedLibraries", sb.toString()).apply();
        }
        return listA;
    }

    public final HashMap<String, String> g(Context ctx, String libraryName) {
        List listK;
        t.f(ctx, "ctx");
        t.f(libraryName, "libraryName");
        HashMap<String, String> map = new HashMap<>();
        String str = (String) m.C(m.y(m.I(m.s(new String[]{"define_", "define_int_", "define_plu_"}), new e(ctx, libraryName)), f.a));
        if (str == null) {
            str = "";
        }
        if (str.length() <= 0) {
            return map;
        }
        int i = 0;
        List listL = new p(";").l(str, 0);
        if (!listL.isEmpty()) {
            ListIterator listIterator = listL.listIterator(listL.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    listK = q.k();
                    break;
                }
                if (((String) listIterator.previous()).length() != 0) {
                    listK = q.W0(listL, listIterator.nextIndex() + 1);
                    break;
                }
            }
        } else {
            listK = q.k();
            break;
        }
        Object[] array = listK.toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String[] strArr = (String[]) array;
        if (!(strArr.length == 0)) {
            int length = strArr.length;
            while (i < length) {
                String str2 = strArr[i];
                i++;
                String strE = U6.a.e(ctx, "library_" + libraryName + '_' + str2);
                if (strE.length() > 0) {
                    map.put(str2, strE);
                }
            }
        }
        return map;
    }

    public final ArrayList<Library> h() {
        return new ArrayList<>(this.externLibraries);
    }

    public final ArrayList<Library> i() {
        return new ArrayList<>(this.internLibraries);
    }

    public final List<Library> j() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(i());
        arrayList.addAll(h());
        return arrayList;
    }

    public final Library k(String libraryName) {
        t.f(libraryName, "libraryName");
        for (Library library : j()) {
            if (s.z(library.getLibraryName(), libraryName, true) || s.z(library.getDefinedName(), libraryName, true)) {
                return library;
            }
        }
        return null;
    }

    public final License l(String licenseName) {
        t.f(licenseName, "licenseName");
        for (License license : m()) {
            if (s.z(license.getLicenseName(), licenseName, true) || s.z(license.getDefinedName(), licenseName, true)) {
                return license;
            }
        }
        return null;
    }

    public final ArrayList<License> m() {
        return new ArrayList<>(this.licenses);
    }

    public final String n(String insertIntoVar, HashMap<String, String> variables) {
        t.f(insertIntoVar, "insertIntoVar");
        t.f(variables, "variables");
        String strH = insertIntoVar;
        for (Map.Entry<String, String> entry : variables.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (value.length() > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("<<<");
                Locale locale = Locale.US;
                t.e(locale, "US");
                if (key == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                String upperCase = key.toUpperCase(locale);
                t.e(upperCase, "(this as java.lang.String).toUpperCase(locale)");
                sb.append(upperCase);
                sb.append(">>>");
                strH = s.H(strH, sb.toString(), value, false, 4, (Object) null);
            }
        }
        return s.H(s.H(strH, "<<<", "", false, 4, (Object) null), ">>>", "", false, 4, (Object) null);
    }

    public final void o(HashMap<String, HashMap<String, String>> modifications) {
        if (modifications == null) {
            return;
        }
        for (Map.Entry<String, HashMap<String, String>> entry : modifications.entrySet()) {
            String key = entry.getKey();
            HashMap<String, String> value = entry.getValue();
            List<Library> listB = b(key, true, 1);
            if (listB == null || listB.isEmpty()) {
                listB = c(key, true, 1);
            }
            if (listB.size() == 1) {
                Library library = listB.get(0);
                for (Map.Entry<String, String> entry2 : value.entrySet()) {
                    String key2 = entry2.getKey();
                    String value2 = entry2.getValue();
                    Locale locale = Locale.US;
                    t.e(locale, "US");
                    if (key2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    String upperCase = key2.toUpperCase(locale);
                    t.e(upperCase, "(this as java.lang.String).toUpperCase(locale)");
                    if (t.a(upperCase, b.AUTHOR_NAME.name())) {
                        library.s(value2);
                    } else if (t.a(upperCase, b.AUTHOR_WEBSITE.name())) {
                        library.t(value2);
                    } else if (t.a(upperCase, b.LIBRARY_NAME.name())) {
                        library.y(value2);
                    } else if (t.a(upperCase, b.LIBRARY_DESCRIPTION.name())) {
                        library.x(value2);
                    } else if (t.a(upperCase, b.LIBRARY_VERSION.name())) {
                        library.z(value2);
                    } else if (t.a(upperCase, b.LIBRARY_ARTIFACT_ID.name())) {
                        library.w(value2);
                    } else if (t.a(upperCase, b.LIBRARY_WEBSITE.name())) {
                        library.C(value2);
                    } else if (t.a(upperCase, b.LIBRARY_OPEN_SOURCE.name())) {
                        library.G(Boolean.parseBoolean(value2));
                    } else if (t.a(upperCase, b.LIBRARY_REPOSITORY_LINK.name())) {
                        library.J(value2);
                    } else if (t.a(upperCase, b.LIBRARY_CLASSPATH.name())) {
                        library.u(value2);
                    } else if (t.a(upperCase, b.LICENSE_NAME.name())) {
                        if (library.p() == null) {
                            library.D(new License("", "", "", "", ""));
                        }
                        License licenseP = library.p();
                        if (licenseP != null) {
                            licenseP.i(value2);
                        }
                    } else if (t.a(upperCase, b.LICENSE_SHORT_DESCRIPTION.name())) {
                        if (library.p() == null) {
                            library.D(new License("", "", "", "", ""));
                        }
                        License licenseP2 = library.p();
                        if (licenseP2 != null) {
                            licenseP2.j(value2);
                        }
                    } else if (t.a(upperCase, b.LICENSE_DESCRIPTION.name())) {
                        if (library.p() == null) {
                            library.D(new License("", "", "", "", ""));
                        }
                        License licenseP3 = library.p();
                        if (licenseP3 != null) {
                            licenseP3.h(value2);
                        }
                    } else if (t.a(upperCase, b.LICENSE_WEBSITE.name())) {
                        if (library.p() == null) {
                            library.D(new License("", "", "", "", ""));
                        }
                        License licenseP4 = library.p();
                        if (licenseP4 != null) {
                            licenseP4.k(value2);
                        }
                    }
                }
            }
        }
    }

    public final ArrayList<Library> p(Context ctx, String[] internalLibraries, String[] excludeLibraries, boolean autoDetect, boolean checkCachedDetection, boolean sort) {
        t.f(internalLibraries, "internalLibraries");
        t.f(excludeLibraries, "excludeLibraries");
        int i = 0;
        boolean z = excludeLibraries.length == 0;
        HashMap map = new HashMap();
        ArrayList<Library> arrayList = new ArrayList<>();
        if (!this.usedGradlePlugin && autoDetect && ctx != null) {
            List<Library> listF = f(ctx, checkCachedDetection);
            arrayList.addAll(listF);
            if (!z) {
                for (Library library : listF) {
                    map.put(library.getDefinedName(), library);
                }
            }
        }
        ArrayList<Library> arrayListH = h();
        arrayList.addAll(arrayListH);
        if (!z) {
            for (Library library2 : arrayListH) {
                String definedName = library2.getDefinedName();
                t.e(library2, "lib");
                map.put(definedName, library2);
            }
        }
        if (!(internalLibraries.length == 0)) {
            int length = internalLibraries.length;
            int i2 = 0;
            while (i2 < length) {
                String str = internalLibraries[i2];
                i2++;
                Library libraryK = k(str);
                if (libraryK != null) {
                    arrayList.add(libraryK);
                    map.put(libraryK.getDefinedName(), libraryK);
                }
            }
        }
        if (!z) {
            int length2 = excludeLibraries.length;
            while (i < length2) {
                String str2 = excludeLibraries[i];
                i++;
                Library library3 = (Library) map.get(str2);
                if (library3 != null) {
                    arrayList.remove(library3);
                }
            }
        }
        if (sort) {
            q.z(arrayList);
        }
        return arrayList;
    }

    public /* synthetic */ c(Context context, String[] strArr, Map map, int i, kotlin.jvm.internal.k kVar) {
        this(context, (i & 2) != 0 ? U6.b.a(context) : strArr, (i & 4) != 0 ? M.h() : map);
    }
}
