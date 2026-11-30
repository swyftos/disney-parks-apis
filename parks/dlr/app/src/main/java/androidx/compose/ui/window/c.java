package androidx.compose.ui.window;

import androidx.compose.ui.layout.v;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import x2.c0;
import x2.d0;
import x2.e0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/layout/m;", "", "Lx2/c0;", "measurables", "Lx3/b;", "constraints", "Lx2/e0;", "c", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lx2/e0;"}, k = 3, mv = {2, 0, 0})
@SourceDebugExtension({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$SimpleStack$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,955:1\n151#2,2:956\n35#2,5:958\n153#2:963\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$SimpleStack$1$1\n*L\n443#1:956,2\n443#1:958,5\n443#1:963\n*E\n"})
public final class c implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f6342a = new c();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<v.a, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f6343l = new a();

        public a() {
            super(1);
        }

        public final void a(v.a aVar) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((v.a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function1<v.a, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ v f6344l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(v vVar) {
            super(1);
            this.f6344l = vVar;
        }

        public final void a(v.a aVar) {
            v.a.Q(aVar, this.f6344l, 0, 0, 0.0f, 4, null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((v.a) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.window.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class C0079c extends Lambda implements Function1<v.a, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ List<v> f6345l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0079c(List<? extends v> list) {
            super(1);
            this.f6345l = list;
        }

        public final void a(v.a aVar) {
            int lastIndex = CollectionsKt.getLastIndex(this.f6345l);
            if (lastIndex < 0) {
                return;
            }
            int i6 = 0;
            while (true) {
                v.a aVar2 = aVar;
                v.a.Q(aVar2, this.f6345l.get(i6), 0, 0, 0.0f, 4, null);
                if (i6 == lastIndex) {
                    return;
                }
                i6++;
                aVar = aVar2;
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((v.a) obj);
            return Unit.INSTANCE;
        }
    }

    @Override // x2.d0
    public final e0 c(androidx.compose.ui.layout.m mVar, List<? extends c0> list, long j6) {
        int size = list.size();
        if (size == 0) {
            return androidx.compose.ui.layout.m.s1(mVar, 0, 0, null, a.f6343l, 4, null);
        }
        if (size == 1) {
            v vVarU0 = list.get(0).u0(j6);
            return androidx.compose.ui.layout.m.s1(mVar, vVarU0.getWidth(), vVarU0.getHeight(), null, new b(vVarU0), 4, null);
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i6 = 0; i6 < size2; i6++) {
            v vVarU1 = list.get(i6).u0(j6);
            iMax = Math.max(iMax, vVarU1.getWidth());
            iMax2 = Math.max(iMax2, vVarU1.getHeight());
            arrayList.add(vVarU1);
        }
        return androidx.compose.ui.layout.m.s1(mVar, iMax, iMax2, null, new C0079c(arrayList), 4, null);
    }
}
