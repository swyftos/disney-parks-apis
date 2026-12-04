package Q6;

import Ka.p;
import S6.Library;
import T6.m;
import T6.n;
import Ua.s;
import V6.l;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import com.mikepenz.aboutlibraries.R$id;
import com.mikepenz.aboutlibraries.R$layout;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.v;
import za.G;

/* JADX INFO: compiled from: LibsFragmentCompat.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0018\u00010\u0014R\u00020\u0000H\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR \u0010 \u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d0\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR \u0010$\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d0!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R&\u0010.\u001a\u0012\u0012\u0004\u0012\u00020*0)j\b\u0012\u0004\u0012\u00020*`+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001e\u00102\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001c\u00104\u001a\b\u0018\u00010\u0014R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u00103¨\u00065"}, d2 = {"LQ6/f;", "Landroid/widget/Filterable;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "arguments", "Landroid/view/View;", "g", "(Landroid/content/Context;Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "i", "(Landroid/view/View;)V", "LQ6/f$a;", "libraryTask", "f", "(LQ6/f$a;)V", "h", "Landroid/widget/Filter;", "getFilter", "()Landroid/widget/Filter;", "LV6/b;", "LV6/l;", "a", "LV6/b;", "adapter", "LW6/a;", "b", "LW6/a;", "itemAdapter", "LQ6/d;", "c", "LQ6/d;", "builder", "Ljava/util/ArrayList;", "LS6/a;", "Lkotlin/collections/ArrayList;", "d", "Ljava/util/ArrayList;", "libraries", "Ljava/util/Comparator;", "e", "Ljava/util/Comparator;", "comparator", "LQ6/f$a;", "libTask", "aboutlibraries"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class f implements Filterable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private V6.b<l<?>> adapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private W6.a<l<?>> itemAdapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private d builder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private ArrayList<Library> libraries = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Comparator<Library> comparator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private a libTask;

    /* JADX INFO: compiled from: LibsFragmentCompat.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\u00020\u00032\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\n\"\u00020\u0002H\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR$\u0010#\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006$"}, d2 = {"LQ6/f$a;", "Landroid/os/AsyncTask;", "", "Lza/G;", "Landroid/content/Context;", "ctx", "<init>", "(LQ6/f;Landroid/content/Context;)V", "onPreExecute", "()V", "", "strings", "a", "([Ljava/lang/String;)V", "nothing", "b", "(Lza/G;)V", "Landroid/content/Context;", "getCtx", "()Landroid/content/Context;", "setCtx", "(Landroid/content/Context;)V", "Ljava/lang/String;", "versionName", "", "c", "Ljava/lang/Integer;", "versionCode", "Landroid/graphics/drawable/Drawable;", "d", "Landroid/graphics/drawable/Drawable;", "getIcon$aboutlibraries", "()Landroid/graphics/drawable/Drawable;", "setIcon$aboutlibraries", "(Landroid/graphics/drawable/Drawable;)V", "icon", "aboutlibraries"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public final class a extends AsyncTask<String, G, G> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private Context ctx;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private String versionName;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private Integer versionCode;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private Drawable icon;
        final /* synthetic */ f e;

        public a(f fVar, Context context) {
            t.f(fVar, "this$0");
            t.f(context, "ctx");
            this.e = fVar;
            this.ctx = context;
        }

        /* JADX WARN: Code duplicated, block: B:150:0x02fd  */
        protected void a(String... strings) {
            Q6.c cVar;
            boolean z;
            ApplicationInfo applicationInfo;
            PackageInfo packageInfo;
            t.f(strings, "strings");
            d dVar = this.e.builder;
            if (dVar == null) {
                t.w("builder");
                dVar = null;
            }
            if (dVar.getFields().length == 0) {
                Context context = this.ctx;
                d dVar2 = this.e.builder;
                if (dVar2 == null) {
                    t.w("builder");
                    dVar2 = null;
                }
                cVar = new Q6.c(context, null, dVar2.v(), 2, null);
            } else {
                Context context2 = this.ctx;
                d dVar3 = this.e.builder;
                if (dVar3 == null) {
                    t.w("builder");
                    dVar3 = null;
                }
                String[] fields = dVar3.getFields();
                d dVar4 = this.e.builder;
                if (dVar4 == null) {
                    t.w("builder");
                    dVar4 = null;
                }
                cVar = new Q6.c(context2, fields, dVar4.v());
            }
            Q6.c cVar2 = cVar;
            d dVar5 = this.e.builder;
            if (dVar5 == null) {
                t.w("builder");
                dVar5 = null;
            }
            Context context3 = this.ctx;
            d dVar6 = this.e.builder;
            if (dVar6 == null) {
                t.w("builder");
                dVar6 = null;
            }
            Boolean boolA = U6.a.a(context3, dVar6.get_showLicense(), "aboutLibraries_showLicense");
            dVar5.X(boolA == null ? false : boolA.booleanValue());
            d dVar7 = this.e.builder;
            if (dVar7 == null) {
                t.w("builder");
                dVar7 = null;
            }
            Context context4 = this.ctx;
            d dVar8 = this.e.builder;
            if (dVar8 == null) {
                t.w("builder");
                dVar8 = null;
            }
            Boolean boolA2 = U6.a.a(context4, dVar8.get_showVersion(), "aboutLibraries_showVersion");
            boolean z2 = true;
            dVar7.Y(boolA2 == null ? true : boolA2.booleanValue());
            d dVar9 = this.e.builder;
            if (dVar9 == null) {
                t.w("builder");
                dVar9 = null;
            }
            Context context5 = this.ctx;
            d dVar10 = this.e.builder;
            if (dVar10 == null) {
                t.w("builder");
                dVar10 = null;
            }
            Boolean boolA3 = U6.a.a(context5, dVar10.get_aboutShowIcon(), "aboutLibraries_description_showIcon");
            dVar9.T(boolA3 == null ? false : boolA3.booleanValue());
            d dVar11 = this.e.builder;
            if (dVar11 == null) {
                t.w("builder");
                dVar11 = null;
            }
            Context context6 = this.ctx;
            d dVar12 = this.e.builder;
            if (dVar12 == null) {
                t.w("builder");
                dVar12 = null;
            }
            Boolean boolA4 = U6.a.a(context6, dVar12.get_aboutShowVersion(), "aboutLibraries_description_showVersion");
            dVar11.U(boolA4 == null ? false : boolA4.booleanValue());
            d dVar13 = this.e.builder;
            if (dVar13 == null) {
                t.w("builder");
                dVar13 = null;
            }
            Context context7 = this.ctx;
            d dVar14 = this.e.builder;
            if (dVar14 == null) {
                t.w("builder");
                dVar14 = null;
            }
            Boolean boolA5 = U6.a.a(context7, dVar14.get_aboutShowVersionName(), "aboutLibraries_description_showVersionName");
            dVar13.W(boolA5 == null ? false : boolA5.booleanValue());
            d dVar15 = this.e.builder;
            if (dVar15 == null) {
                t.w("builder");
                dVar15 = null;
            }
            Context context8 = this.ctx;
            d dVar16 = this.e.builder;
            if (dVar16 == null) {
                t.w("builder");
                dVar16 = null;
            }
            Boolean boolA6 = U6.a.a(context8, dVar16.get_aboutShowVersionCode(), "aboutLibraries_description_showVersionCode");
            dVar15.V(boolA6 == null ? false : boolA6.booleanValue());
            d dVar17 = this.e.builder;
            if (dVar17 == null) {
                t.w("builder");
                dVar17 = null;
            }
            Context context9 = this.ctx;
            d dVar18 = this.e.builder;
            if (dVar18 == null) {
                t.w("builder");
                dVar18 = null;
            }
            String strB = U6.a.b(context9, dVar18.getAboutAppName(), "aboutLibraries_description_name");
            if (strB == null) {
                strB = "";
            }
            dVar17.L(strB);
            d dVar19 = this.e.builder;
            if (dVar19 == null) {
                t.w("builder");
                dVar19 = null;
            }
            Context context10 = this.ctx;
            d dVar20 = this.e.builder;
            if (dVar20 == null) {
                t.w("builder");
                dVar20 = null;
            }
            String strB2 = U6.a.b(context10, dVar20.getAboutDescription(), "aboutLibraries_description_text");
            dVar19.S(strB2 != null ? strB2 : "");
            d dVar21 = this.e.builder;
            if (dVar21 == null) {
                t.w("builder");
                dVar21 = null;
            }
            Context context11 = this.ctx;
            d dVar22 = this.e.builder;
            if (dVar22 == null) {
                t.w("builder");
                dVar22 = null;
            }
            dVar21.M(U6.a.b(context11, dVar22.getAboutAppSpecial1(), "aboutLibraries_description_special1_name"));
            d dVar23 = this.e.builder;
            if (dVar23 == null) {
                t.w("builder");
                dVar23 = null;
            }
            Context context12 = this.ctx;
            d dVar24 = this.e.builder;
            if (dVar24 == null) {
                t.w("builder");
                dVar24 = null;
            }
            dVar23.N(U6.a.b(context12, dVar24.getAboutAppSpecial1Description(), "aboutLibraries_description_special1_text"));
            d dVar25 = this.e.builder;
            if (dVar25 == null) {
                t.w("builder");
                dVar25 = null;
            }
            Context context13 = this.ctx;
            d dVar26 = this.e.builder;
            if (dVar26 == null) {
                t.w("builder");
                dVar26 = null;
            }
            dVar25.O(U6.a.b(context13, dVar26.getAboutAppSpecial2(), "aboutLibraries_description_special2_name"));
            d dVar27 = this.e.builder;
            if (dVar27 == null) {
                t.w("builder");
                dVar27 = null;
            }
            Context context14 = this.ctx;
            d dVar28 = this.e.builder;
            if (dVar28 == null) {
                t.w("builder");
                dVar28 = null;
            }
            dVar27.P(U6.a.b(context14, dVar28.getAboutAppSpecial2Description(), "aboutLibraries_description_special2_text"));
            d dVar29 = this.e.builder;
            if (dVar29 == null) {
                t.w("builder");
                dVar29 = null;
            }
            Context context15 = this.ctx;
            d dVar30 = this.e.builder;
            if (dVar30 == null) {
                t.w("builder");
                dVar30 = null;
            }
            dVar29.Q(U6.a.b(context15, dVar30.getAboutAppSpecial3(), "aboutLibraries_description_special3_name"));
            d dVar31 = this.e.builder;
            if (dVar31 == null) {
                t.w("builder");
                dVar31 = null;
            }
            Context context16 = this.ctx;
            d dVar32 = this.e.builder;
            if (dVar32 == null) {
                t.w("builder");
                dVar32 = null;
            }
            dVar31.R(U6.a.b(context16, dVar32.getAboutAppSpecial3Description(), "aboutLibraries_description_special3_text"));
            d dVar33 = this.e.builder;
            if (dVar33 == null) {
                t.w("builder");
                dVar33 = null;
            }
            cVar2.o(dVar33.w());
            d dVar34 = this.e.builder;
            if (dVar34 == null) {
                t.w("builder");
                dVar34 = null;
            }
            if (dVar34.getSort()) {
                d dVar35 = this.e.builder;
                if (dVar35 == null) {
                    t.w("builder");
                    dVar35 = null;
                }
                if (dVar35.u() == null && this.e.comparator == null) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            f fVar = this.e;
            Context context17 = this.ctx;
            d dVar36 = fVar.builder;
            if (dVar36 == null) {
                t.w("builder");
                dVar36 = null;
            }
            String[] internalLibraries = dVar36.getInternalLibraries();
            d dVar37 = this.e.builder;
            if (dVar37 == null) {
                t.w("builder");
                dVar37 = null;
            }
            String[] excludeLibraries = dVar37.getExcludeLibraries();
            d dVar38 = this.e.builder;
            if (dVar38 == null) {
                t.w("builder");
                dVar38 = null;
            }
            boolean autoDetect = dVar38.getAutoDetect();
            d dVar39 = this.e.builder;
            if (dVar39 == null) {
                t.w("builder");
                dVar39 = null;
            }
            fVar.libraries = cVar2.p(context17, internalLibraries, excludeLibraries, autoDetect, dVar39.getCheckCachedDetection(), z);
            if (this.e.comparator != null) {
                Collections.sort(this.e.libraries, this.e.comparator);
            } else {
                d dVar40 = this.e.builder;
                if (dVar40 == null) {
                    t.w("builder");
                    dVar40 = null;
                }
                if (dVar40.u() != null) {
                    ArrayList arrayList = this.e.libraries;
                    d dVar41 = this.e.builder;
                    if (dVar41 == null) {
                        t.w("builder");
                        dVar41 = null;
                    }
                    Collections.sort(arrayList, dVar41.u());
                }
            }
            d dVar42 = this.e.builder;
            if (dVar42 == null) {
                t.w("builder");
                dVar42 = null;
            }
            if (!dVar42.getAboutShowVersion()) {
                d dVar43 = this.e.builder;
                if (dVar43 == null) {
                    t.w("builder");
                    dVar43 = null;
                }
                if (!dVar43.getAboutShowVersionName()) {
                    d dVar44 = this.e.builder;
                    if (dVar44 == null) {
                        t.w("builder");
                        dVar44 = null;
                    }
                    if (!dVar44.getAboutShowVersionCode()) {
                        z2 = false;
                    }
                }
            }
            d dVar45 = this.e.builder;
            if (dVar45 == null) {
                t.w("builder");
                dVar45 = null;
            }
            if (dVar45.getAboutShowIcon() && z2) {
                PackageManager packageManager = this.ctx.getPackageManager();
                String packageName = this.ctx.getPackageName();
                try {
                    applicationInfo = packageManager.getApplicationInfo(packageName, 0);
                    try {
                        packageInfo = packageManager.getPackageInfo(packageName, 0);
                    } catch (Exception unused) {
                        packageInfo = null;
                    }
                } catch (Exception unused2) {
                    applicationInfo = null;
                }
                d dVar46 = this.e.builder;
                if (dVar46 == null) {
                    t.w("builder");
                    dVar46 = null;
                }
                if (dVar46.getAboutShowIcon() && applicationInfo != null) {
                    this.icon = applicationInfo.loadIcon(packageManager);
                }
                this.versionName = null;
                this.versionCode = null;
                if (packageInfo != null) {
                    this.versionName = packageInfo.versionName;
                    this.versionCode = Integer.valueOf(packageInfo.versionCode);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Code duplicated, block: B:22:0x0054  */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(G nothing) {
            boolean z;
            t.f(nothing, "nothing");
            W6.a aVar = this.e.itemAdapter;
            W6.a aVar2 = null;
            if (aVar == null) {
                t.w("itemAdapter");
                aVar = null;
            }
            aVar.j();
            d dVar = this.e.builder;
            if (dVar == null) {
                t.w("builder");
                dVar = null;
            }
            if (dVar.getAboutShowVersion()) {
                z = true;
            } else {
                d dVar2 = this.e.builder;
                if (dVar2 == null) {
                    t.w("builder");
                    dVar2 = null;
                }
                if (dVar2.getAboutShowVersionName()) {
                    z = true;
                } else {
                    d dVar3 = this.e.builder;
                    if (dVar3 == null) {
                        t.w("builder");
                        dVar3 = null;
                    }
                    if (dVar3.getAboutShowVersionCode()) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            d dVar4 = this.e.builder;
            if (dVar4 == null) {
                t.w("builder");
                dVar4 = null;
            }
            if (dVar4.getAboutShowIcon() && z) {
                W6.a aVar3 = this.e.itemAdapter;
                if (aVar3 == null) {
                    t.w("itemAdapter");
                    aVar3 = null;
                }
                d dVar5 = this.e.builder;
                if (dVar5 == null) {
                    t.w("builder");
                    dVar5 = null;
                }
                aVar3.h(new T6.f(dVar5).C(this.versionName).B(this.versionCode).A(this.icon));
            }
            ArrayList arrayList = new ArrayList();
            p<Library, d, l<?>> pVarC = e.a.c();
            for (Library library : this.e.libraries) {
                if (pVarC != null) {
                    t.e(library, "library");
                    d dVar6 = this.e.builder;
                    if (dVar6 == null) {
                        t.w("builder");
                        dVar6 = null;
                    }
                    arrayList.add(pVarC.invoke(library, dVar6));
                } else {
                    d dVar7 = this.e.builder;
                    if (dVar7 == null) {
                        t.w("builder");
                        dVar7 = null;
                    }
                    if (dVar7.getAboutMinimalDesign()) {
                        t.e(library, "library");
                        d dVar8 = this.e.builder;
                        if (dVar8 == null) {
                            t.w("builder");
                            dVar8 = null;
                        }
                        arrayList.add(new T6.p(library, dVar8));
                    } else {
                        t.e(library, "library");
                        d dVar9 = this.e.builder;
                        if (dVar9 == null) {
                            t.w("builder");
                            dVar9 = null;
                        }
                        arrayList.add(new m(library, dVar9));
                    }
                }
            }
            W6.a aVar4 = this.e.itemAdapter;
            if (aVar4 == null) {
                t.w("itemAdapter");
            } else {
                aVar2 = aVar4;
            }
            aVar2.g(arrayList);
            super.onPostExecute(nothing);
            e.a.b();
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ G doInBackground(String[] strArr) {
            a(strArr);
            return G.a;
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            e.a.b();
        }
    }

    /* JADX INFO: compiled from: LibsFragmentCompat.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Q6.b.values().length];
            iArr[Q6.b.THREAD_POOL_EXECUTOR.ordinal()] = 1;
            iArr[Q6.b.SERIAL_EXECUTOR.ordinal()] = 2;
            iArr[Q6.b.DEFAULT_EXECUTOR.ordinal()] = 3;
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: LibsFragmentCompat.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"LV6/l;", "item", "", "constraint", "", "<no name provided>", "(LV6/l;Ljava/lang/CharSequence;)Z"}, k = 3, mv = {1, 5, 1})
    static final class c extends v implements p<l<?>, CharSequence, Boolean> {
        public static final c a = new c();

        c() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(l<?> lVar, CharSequence charSequence) {
            boolean zR;
            t.f(lVar, "item");
            if (charSequence == null || s.i0(charSequence)) {
                return Boolean.TRUE;
            }
            if (lVar instanceof m) {
                zR = s.R(((m) lVar).getLibrary().getLibraryName(), charSequence, true);
            } else {
                zR = lVar instanceof T6.p ? s.R(((T6.p) lVar).getLibrary().getLibraryName(), charSequence, true) : false;
            }
            return Boolean.valueOf(zR);
        }
    }

    protected final void f(a libraryTask) {
        d dVar;
        if (libraryTask == null || (dVar = this.builder) == null) {
            return;
        }
        if (dVar == null) {
            t.w("builder");
            dVar = null;
        }
        int i = b.a[dVar.getLibTaskExecutor().ordinal()];
        if (i == 1) {
            libraryTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new String[0]);
        } else if (i == 2) {
            libraryTask.executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new String[0]);
        } else {
            if (i != 3) {
                return;
            }
            libraryTask.execute(new String[0]);
        }
    }

    public final View g(Context context, LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState, Bundle arguments) {
        RecyclerView recyclerView;
        t.f(context, "context");
        t.f(inflater, "inflater");
        W6.a<l<?>> aVar = null;
        Serializable serializable = arguments == null ? null : arguments.getSerializable("data");
        d dVar = serializable instanceof d ? (d) serializable : null;
        if (dVar == null) {
            Log.i("AboutLibraries", "Fallback to default configuration, due to missing argument");
            dVar = new d();
        }
        this.builder = dVar;
        RecyclerView recyclerViewInflate = inflater.inflate(R$layout.fragment_opensource, container, false);
        e eVar = e.a;
        eVar.g();
        int id = recyclerViewInflate.getId();
        int i = R$id.cardListView;
        if (id == i) {
            recyclerView = recyclerViewInflate;
        } else {
            RecyclerView recyclerViewFindViewById = recyclerViewInflate.findViewById(i);
            if (recyclerViewFindViewById == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            }
            recyclerView = recyclerViewFindViewById;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        if (eVar.a() != null) {
            recyclerView.setItemAnimator(eVar.a());
        } else {
            recyclerView.setItemAnimator(new g());
        }
        W6.a<l<?>> aVar2 = new W6.a<>();
        this.itemAdapter = aVar2;
        V6.b<l<?>> bVarF = V6.b.INSTANCE.f(aVar2);
        this.adapter = bVarF;
        if (bVarF == null) {
            t.w("adapter");
            bVarF = null;
        }
        recyclerView.setAdapter(bVarF);
        d dVar2 = this.builder;
        if (dVar2 == null) {
            t.w("builder");
            dVar2 = null;
        }
        if (dVar2.getShowLoadingProgress()) {
            W6.a<l<?>> aVar3 = this.itemAdapter;
            if (aVar3 == null) {
                t.w("itemAdapter");
                aVar3 = null;
            }
            aVar3.h(new n());
        }
        eVar.g();
        U6.f.h(recyclerView, 80, 8388611, 8388613);
        W6.a<l<?>> aVar4 = this.itemAdapter;
        if (aVar4 == null) {
            t.w("itemAdapter");
        } else {
            aVar = aVar4;
        }
        aVar.m().c(c.a);
        t.e(recyclerViewInflate, "view");
        return recyclerViewInflate;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        W6.a<l<?>> aVar = this.itemAdapter;
        if (aVar == null) {
            t.w("itemAdapter");
            aVar = null;
        }
        return aVar.m();
    }

    public final void h() {
        a aVar = this.libTask;
        if (aVar != null) {
            if (aVar != null) {
                aVar.cancel(true);
            }
            this.libTask = null;
        }
    }

    public final void i(View view) {
        t.f(view, "view");
        if (view.getContext() != null) {
            Context applicationContext = view.getContext().getApplicationContext();
            t.e(applicationContext, "view.context.applicationContext");
            a aVar = new a(this, applicationContext);
            this.libTask = aVar;
            f(aVar);
        }
    }
}
