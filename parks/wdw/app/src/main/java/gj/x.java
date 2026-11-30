package gj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lgj/x;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "Lgj/m;", "components", "modifier", ResidentOffersDataFactory.EMPTY_STRING, "g", "(Ljava/util/List;Lgj/m;)V", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", ResidentOffersDataFactory.EMPTY_STRING, "hashCode", "()I", "version", "Lgj/o;", "operator", "f", "(Lgj/x;Lgj/o;)I", "a", "Ljava/util/List;", "b", "Lgj/m;", "c", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class x {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static m d = m.INSTANCE.a("0");

    @NotNull
    private static p<x> e = new p<>();

    @NotNull
    private static final j<x> f = new j() { // from class: gj.w
        @Override // gj.j
        public final Object create() {
            return x.h();
        }
    };

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private List<m> components = CollectionsKt.emptyList();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private m modifier;

    /* JADX INFO: renamed from: gj.x$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lgj/x$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "version", "Lgj/x;", "a", "(Ljava/lang/String;)Lgj/x;", "b", "()Lgj/x;", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Lgj/x;)V", "Lgj/p;", "recycler", "Lgj/p;", "Lgj/j;", "versionInstanceCreator", "Lgj/j;", "Lgj/m;", "zeroNumber", "Lgj/m;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nVersionMatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VersionMatcher.kt\ncom/contentsquare/android/core/utils/Version$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,251:1\n1#2:252\n1549#3:253\n1620#3,3:254\n1855#3,2:257\n*S KotlinDebug\n*F\n+ 1 VersionMatcher.kt\ncom/contentsquare/android/core/utils/Version$Companion\n*L\n144#1:253\n144#1:254,3\n156#1:257,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final x a(String version) {
            Intrinsics.checkNotNullParameter(version, "version");
            List listSplit$default = StringsKt.split$default(StringsKt.trim(version).toString(), new String[]{"-"}, false, 2, 2, (Object) null);
            String str = (String) CollectionsKt.getOrNull(listSplit$default, 1);
            m mVarA = str != null ? m.INSTANCE.a(str) : null;
            List listSplit$default2 = StringsKt.split$default((CharSequence) listSplit$default.get(0), new String[]{"."}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default2, 10));
            Iterator it = listSplit$default2.iterator();
            while (it.hasNext()) {
                arrayList.add(m.INSTANCE.a((String) it.next()));
            }
            x xVarB = b();
            xVarB.g(arrayList, mVarA);
            return xVarB;
        }

        @NotNull
        public final x b() {
            return (x) x.e.a(x.f);
        }

        public final void c(x version) {
            Intrinsics.checkNotNullParameter(version, "version");
            Iterator it = version.components.iterator();
            while (it.hasNext()) {
                m.INSTANCE.b((m) it.next());
            }
            m mVar = version.modifier;
            if (mVar != null) {
                m.INSTANCE.b(mVar);
            }
            x.e.b(version);
        }

        private Companion() {
        }
    }

    private x() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x h() {
        return new x();
    }

    public boolean equals(Object other) {
        if (!(other instanceof x)) {
            return super.equals(other);
        }
        x xVar = (x) other;
        return Intrinsics.areEqual(xVar.components, this.components) && Intrinsics.areEqual(xVar.modifier, this.modifier);
    }

    public final int f(x version, o operator) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(operator, "operator");
        int iMax = Math.max(this.components.size(), version.components.size());
        for (int i = 0; i < iMax; i++) {
            m mVar = (m) CollectionsKt.getOrNull(this.components, i);
            if (mVar == null) {
                mVar = d;
            }
            m mVar2 = (m) CollectionsKt.getOrNull(version.components, i);
            if (mVar2 == null) {
                mVar2 = d;
            }
            if (!Intrinsics.areEqual(mVar, mVar2)) {
                return mVar.d(mVar2, operator);
            }
        }
        m mVar3 = this.modifier;
        if (mVar3 == null) {
            mVar3 = d;
        }
        m mVar4 = version.modifier;
        if (mVar4 == null) {
            mVar4 = d;
        }
        return mVar3.d(mVar4, operator);
    }

    public final void g(List<m> components, m modifier) {
        Intrinsics.checkNotNullParameter(components, "components");
        this.components = components;
        this.modifier = modifier;
    }

    public int hashCode() {
        int iHashCode = this.components.hashCode() * 31;
        m mVar = this.modifier;
        return iHashCode + (mVar != null ? mVar.hashCode() : 0);
    }
}
