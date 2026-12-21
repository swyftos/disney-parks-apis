package bo.app;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import com.braze.support.BrazeFileUtils;
import com.braze.support.BrazeLogger;
import com.braze.support.IntentUtils;
import com.braze.support.WebContentUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class f6 implements s2 {
    public static final a e = new a(null);
    private final SharedPreferences a;
    private final Map b;
    private final Map c;
    private final File d;

    public static final class a {

        /* JADX INFO: renamed from: bo.app.f6$a$a, reason: collision with other inner class name */
        static final class C0014a extends Lambda implements Function0 {
            final /* synthetic */ File[] b;

            /* JADX INFO: renamed from: bo.app.f6$a$a$a, reason: collision with other inner class name */
            static final class C0015a extends Lambda implements Function1 {
                public static final C0015a b = new C0015a();

                C0015a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final CharSequence invoke(File file) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "it.name");
                    return name;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0014a(File[] fileArr) {
                super(0);
                this.b = fileArr;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Local triggered asset directory contains files: " + ArraysKt.joinToString$default(this.b, " , ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, C0015a.b, 30, (Object) null);
            }
        }

        static final class b extends Lambda implements Function0 {
            final /* synthetic */ File b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(File file) {
                super(0);
                this.b = file;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Deleting obsolete asset '" + this.b.getPath() + "' from filesystem.";
            }
        }

        static final class c extends Lambda implements Function0 {
            public static final c b = new c();

            c() {
                super(0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Exception while deleting obsolete assets from filesystem.";
            }
        }

        static final class d extends Lambda implements Function0 {
            final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(String str) {
                super(0);
                this.b = str;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Not removing local path for remote path " + this.b + " from cache because it is being preserved until the end of the app run.";
            }
        }

        static final class e extends Lambda implements Function0 {
            final /* synthetic */ String b;
            final /* synthetic */ String c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            e(String str, String str2) {
                super(0);
                this.b = str;
                this.c = str2;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Removing obsolete local path " + this.b + " for obsolete remote path " + this.c + " from cache.";
            }
        }

        static final class f extends Lambda implements Function0 {
            final /* synthetic */ File b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            f(File file) {
                super(0);
                this.b = file;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Deleting triggers directory at: " + this.b.getAbsolutePath();
            }
        }

        static final class g extends Lambda implements Function0 {
            final /* synthetic */ Ref.ObjectRef b;
            final /* synthetic */ String c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            g(Ref.ObjectRef objectRef, String str) {
                super(0);
                this.b = objectRef;
                this.c = str;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Using file extension " + ((String) this.b.element) + " for remote asset url: " + this.c;
            }
        }

        static final class h extends Lambda implements Function0 {
            final /* synthetic */ String b;
            final /* synthetic */ String c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            h(String str, String str2) {
                super(0);
                this.b = str;
                this.c = str2;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Retrieving trigger local asset path '" + this.b + "' from local storage for remote path '" + this.c + '\'';
            }
        }

        static final class i extends Lambda implements Function0 {
            final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            i(String str) {
                super(0);
                this.b = str;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Encountered unexpected exception while parsing stored triggered action local assets on remote asset '" + this.b + '\'';
            }
        }

        static final class j extends Lambda implements Function0 {
            final /* synthetic */ z2 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            j(z2 z2Var) {
                super(0);
                this.b = z2Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Pre-fetch off for triggered action " + this.b.getId() + ". Not pre-fetching assets.";
            }
        }

        static final class k extends Lambda implements Function0 {
            final /* synthetic */ z2 b;
            final /* synthetic */ String c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            k(z2 z2Var, String str) {
                super(0);
                this.b = z2Var;
                this.c = str;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Received new remote path for triggered action " + this.b.getId() + " at " + this.c + '.';
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            File file = new File(context.getCacheDir(), "ab_triggers");
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.V, (Throwable) null, new f(file), 2, (Object) null);
            BrazeFileUtils.deleteFileOrDirectory(file);
        }

        public final String b(String str) {
            String lastPathSegment;
            int iLastIndexOf$default;
            Intrinsics.checkNotNullParameter(str, "remoteAssetUrl");
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            Uri uri = Uri.parse(str);
            if (uri != null && (lastPathSegment = uri.getLastPathSegment()) != null && lastPathSegment.length() != 0 && (iLastIndexOf$default = StringsKt.lastIndexOf$default(lastPathSegment, '.', 0, false, 6, (Object) null)) > -1) {
                String strSubstring = lastPathSegment.substring(iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                objectRef.element = strSubstring;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f6.e, BrazeLogger.Priority.V, (Throwable) null, new g(objectRef, str), 2, (Object) null);
            }
            return IntentUtils.getRequestCode() + ((String) objectRef.element);
        }

        private a() {
        }

        public final void a(File file, Map map, Map map2) {
            Intrinsics.checkNotNullParameter(file, "triggeredAssetDirectory");
            Intrinsics.checkNotNullParameter(map, "remoteToLocalAssetsMap");
            Intrinsics.checkNotNullParameter(map2, "preservedLocalAssetMap");
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.V, (Throwable) null, new C0014a(fileArrListFiles), 2, (Object) null);
            try {
                ArrayList arrayList = new ArrayList();
                for (File file2 : fileArrListFiles) {
                    if (!map.containsValue(file2.getPath())) {
                        arrayList.add(file2);
                    }
                }
                ArrayList<File> arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (!map2.containsValue(((File) obj).getPath())) {
                        arrayList2.add(obj);
                    }
                }
                for (File file3 : arrayList2) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f6.e, (BrazeLogger.Priority) null, (Throwable) null, new b(file3), 3, (Object) null);
                    Intrinsics.checkNotNullExpressionValue(file3, "obsoleteFile");
                    BrazeFileUtils.deleteFileOrDirectory(file3);
                }
            } catch (Exception e2) {
                BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e2, c.b);
            }
        }

        public final Map a(SharedPreferences sharedPreferences) {
            a aVar;
            Intrinsics.checkNotNullParameter(sharedPreferences, "storagePrefs");
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            Map<String, ?> all = sharedPreferences.getAll();
            if (all != null && !all.isEmpty()) {
                for (String str : all.keySet()) {
                    try {
                        String string = sharedPreferences.getString(str, null);
                        if (string == null || StringsKt.isBlank(string)) {
                            aVar = this;
                        } else {
                            aVar = this;
                            try {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, aVar, (BrazeLogger.Priority) null, (Throwable) null, new h(string, str), 3, (Object) null);
                                Intrinsics.checkNotNullExpressionValue(str, "remoteAssetKey");
                                concurrentHashMap.put(str, string);
                            } catch (Exception e2) {
                                e = e2;
                                BrazeLogger.INSTANCE.brazelog(aVar, BrazeLogger.Priority.E, e, new i(str));
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        aVar = this;
                    }
                    this = aVar;
                }
            }
            return concurrentHashMap;
        }

        public final void a(SharedPreferences.Editor editor, Map map, Set set, Map map2) {
            Intrinsics.checkNotNullParameter(editor, "editor");
            Intrinsics.checkNotNullParameter(map, "localAssetPaths");
            Intrinsics.checkNotNullParameter(set, "newRemotePathStrings");
            Intrinsics.checkNotNullParameter(map2, "preservedLocalAssetPathMap");
            for (String str : new HashSet(map.keySet())) {
                if (map2.containsKey(str)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new d(str), 3, (Object) null);
                } else if (!set.contains(str)) {
                    map.remove(str);
                    editor.remove(str);
                    String str2 = (String) map.get(str);
                    if (str2 != null && !StringsKt.isBlank(str2)) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new e(str2, str), 3, (Object) null);
                        BrazeFileUtils.deleteFileOrDirectory(new File(str2));
                    }
                }
            }
        }

        public final boolean a(String str) {
            Intrinsics.checkNotNullParameter(str, "path");
            return new File(str).exists();
        }

        public final Pair a(List list) {
            Intrinsics.checkNotNullParameter(list, "triggeredActions");
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                z2 z2Var = (z2) it.next();
                if (!z2Var.d()) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new j(z2Var), 3, (Object) null);
                } else {
                    for (s4 s4Var : z2Var.l()) {
                        String strB = s4Var.b();
                        if (!StringsKt.isBlank(strB)) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new k(z2Var, strB), 3, (Object) null);
                            linkedHashSet.add(s4Var);
                            linkedHashSet2.add(strB);
                        }
                    }
                }
            }
            return new Pair(linkedHashSet, linkedHashSet2);
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[t4.values().length];
            try {
                iArr[t4.ZIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[t4.IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[t4.FILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    static final class c extends Lambda implements Function0 {
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, String str2) {
            super(0);
            this.b = str;
            this.c = str2;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Storing local triggered action html zip asset at local path " + this.b + " for remote path " + this.c;
        }
    }

    static final class d extends Lambda implements Function0 {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str) {
            super(0);
            this.b = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to store html zip asset for remote path " + this.b + ". Not storing local asset";
        }
    }

    static final class e extends Lambda implements Function0 {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str) {
            super(0);
            this.b = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Could not download " + this.b;
        }
    }

    static final class f extends Lambda implements Function0 {
        final /* synthetic */ String b;
        final /* synthetic */ Map c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, Map map) {
            super(0);
            this.b = str;
            this.c = map;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Not caching " + this.b + " due to headers " + this.c;
        }
    }

    static final class g extends Lambda implements Function0 {
        final /* synthetic */ Uri b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Uri uri, String str) {
            super(0);
            this.b = uri;
            this.c = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Storing local triggered action asset at local path " + this.b.getPath() + " for remote path " + this.c;
        }
    }

    static final class h extends Lambda implements Function0 {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(String str) {
            super(0);
            this.b = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to store asset for remote path " + this.b + ". Not storing local asset";
        }
    }

    static final class i extends Lambda implements Function0 {
        final /* synthetic */ z2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(z2 z2Var) {
            super(0);
            this.b = z2Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Prefetch is turned off for this triggered action. Not retrieving local asset paths. Action id: " + this.b.getId();
        }
    }

    static final class j extends Lambda implements Function0 {
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(String str, String str2) {
            super(0);
            this.b = str;
            this.c = str2;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Found local asset at path " + this.b + " for remote asset at path: " + this.c;
        }
    }

    static final class k extends Lambda implements Function0 {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(String str) {
            super(0);
            this.b = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Could not find local asset for remote path " + this.b;
        }
    }

    static final class l extends Lambda implements Function0 {
        final /* synthetic */ z2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(z2 z2Var) {
            super(0);
            this.b = z2Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "No local assets found for action id: " + this.b.getId();
        }
    }

    static final class m extends Lambda implements Function0 {
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(String str, String str2) {
            super(0);
            this.b = str;
            this.c = str2;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Adding new local path '" + this.b + "' for remote path '" + this.c + "' to cache.";
        }
    }

    static final class n extends Lambda implements Function0 {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(String str) {
            super(0);
            this.b = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to add new local path for remote path " + this.b;
        }
    }

    public f6(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "apiKey");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.appboy.storage.triggers.local_assets." + str, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…ey, Context.MODE_PRIVATE)");
        this.a = sharedPreferences;
        this.b = e.a(sharedPreferences);
        this.c = new LinkedHashMap();
        this.d = new File(context.getCacheDir().getPath() + "/ab_triggers");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // bo.app.x2
    public void a(List list) throws NoWhenBranchMatchedException {
        f6 f6Var;
        Intrinsics.checkNotNullParameter(list, "triggeredActions");
        a aVar = e;
        Pair pairA = aVar.a(list);
        Set set = (Set) pairA.component1();
        Set set2 = (Set) pairA.component2();
        SharedPreferences.Editor editorEdit = this.a.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "localAssetEditor");
        aVar.a(editorEdit, this.b, set2, this.c);
        aVar.a(this.d, this.b, this.c);
        ArrayList<s4> arrayList = new ArrayList();
        for (Object obj : set) {
            if (!this.b.containsKey(((s4) obj).b())) {
                arrayList.add(obj);
            }
        }
        for (s4 s4Var : arrayList) {
            String strB = s4Var.b();
            try {
                String strA = this.a(s4Var);
                if (strA == null || StringsKt.isBlank(strA)) {
                    f6Var = this;
                } else {
                    f6Var = this;
                    try {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f6Var, (BrazeLogger.Priority) null, (Throwable) null, new m(strA, strB), 3, (Object) null);
                        f6Var.b.put(strB, strA);
                        editorEdit.putString(strB, strA);
                    } catch (Exception e2) {
                        e = e2;
                        BrazeLogger.INSTANCE.brazelog(f6Var, BrazeLogger.Priority.E, e, new n(strB));
                    }
                }
            } catch (Exception e3) {
                e = e3;
                f6Var = this;
            }
            this = f6Var;
        }
        editorEdit.apply();
    }

    @Override // bo.app.s2
    public Map a(z2 z2Var) {
        Intrinsics.checkNotNullParameter(z2Var, "triggeredAction");
        if (!z2Var.d()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new i(z2Var), 3, (Object) null);
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = z2Var.l().iterator();
        while (it.hasNext()) {
            String strB = ((s4) it.next()).b();
            String str = (String) this.b.get(strB);
            if (str != null && e.a(str)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new j(str, strB), 3, (Object) null);
                this.c.put(strB, str);
                linkedHashMap.put(strB, str);
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.W, (Throwable) null, new k(strB), 2, (Object) null);
            }
        }
        if (linkedHashMap.isEmpty()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.W, (Throwable) null, new l(z2Var), 2, (Object) null);
        }
        return linkedHashMap;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String a(s4 s4Var) throws NoWhenBranchMatchedException {
        Long lA;
        Intrinsics.checkNotNullParameter(s4Var, "remotePath");
        String strB = s4Var.b();
        int i2 = b.a[s4Var.a().ordinal()];
        if (i2 == 1) {
            String localHtmlUrlFromRemoteUrl = WebContentUtils.getLocalHtmlUrlFromRemoteUrl(this.d, strB);
            if (localHtmlUrlFromRemoteUrl != null && !StringsKt.isBlank(localHtmlUrlFromRemoteUrl)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.I, (Throwable) null, new c(localHtmlUrlFromRemoteUrl, strB), 2, (Object) null);
                return localHtmlUrlFromRemoteUrl;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new d(strB), 3, (Object) null);
            return null;
        }
        if (i2 != 2 && i2 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        String strB2 = e.b(strB);
        try {
            String string = this.d.toString();
            Intrinsics.checkNotNullExpressionValue(string, "triggeredAssetDirectory.toString()");
            Pair pairDownloadFileToPath$default = BrazeFileUtils.downloadFileToPath$default(string, strB, strB2, (String) null, 8, (Object) null);
            File file = (File) pairDownloadFileToPath$default.component1();
            Map map = (Map) pairDownloadFileToPath$default.component2();
            String str = (String) map.get("expires");
            if (str != null && (lA = com.braze.support.g.a(str)) != null && lA.longValue() <= 0) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new f(strB, map), 3, (Object) null);
                return null;
            }
            Uri uriFromFile = Uri.fromFile(file);
            if (uriFromFile != null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.I, (Throwable) null, new g(uriFromFile, strB), 2, (Object) null);
                return uriFromFile.getPath();
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new h(strB), 3, (Object) null);
            return null;
        } catch (Exception e2) {
            BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e2, new e(strB));
            return null;
        }
    }
}
