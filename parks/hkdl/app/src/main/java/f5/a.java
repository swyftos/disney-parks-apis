package f5;

import android.content.Context;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.properties.ReadOnlyProperty;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ae\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\r0\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022 \b\u0002\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b0\u00070\u00052\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"", "name", "Ld5/b;", "Lg5/f;", "corruptionHandler", "Lkotlin/Function1;", "Landroid/content/Context;", "", "Lc5/g;", "produceMigrations", "Lkotlinx/coroutines/p0;", "scope", "Lkotlin/properties/ReadOnlyProperty;", "Lc5/i;", "a", "(Ljava/lang/String;Ld5/b;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/p0;)Lkotlin/properties/ReadOnlyProperty;", "datastore-preferences_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "PreferenceDataStoreDelegateKt")
public final class a {

    /* JADX INFO: renamed from: f5.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroid/content/Context;", "it", "", "Lc5/g;", "Lg5/f;", "a", "(Landroid/content/Context;)Ljava/util/List;"}, k = 3, mv = {1, 8, 0})
    static final class C0182a extends Lambda implements Function1<Context, List<? extends ln0.g<g5.f>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0182a f12523a = new C0182a();

        C0182a() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<ln0.g<g5.f>> invoke(Context context) {
            Intrinsics.checkNotNullParameter(context, "it");
            return CollectionsKt.emptyList();
        }
    }

    public static final ReadOnlyProperty<Context, ln0.i<g5.f>> a(String str, d5.b<g5.f> bVar, Function1<? super Context, ? extends List<? extends ln0.g<g5.f>>> function1, p0 p0Var) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(function1, "produceMigrations");
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        return new c(str, bVar, function1, p0Var);
    }

    public static /* synthetic */ ReadOnlyProperty b(String str, d5.b bVar, Function1 function1, p0 p0Var, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            bVar = null;
        }
        if ((i6 & 4) != 0) {
            function1 = C0182a.f12523a;
        }
        if ((i6 & 8) != 0) {
            p0Var = q0.a(g1.b().plus(b3.b((f2) null, 1, (Object) null)));
        }
        return a(str, bVar, function1, p0Var);
    }
}
