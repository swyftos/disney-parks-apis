package kj0;

import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J%\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\t\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0017¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0017¢\u0006\u0004\b\u000b\u0010\nJ%\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0017¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lkj0/l;", "", "Lkj0/a;", "entry", "Lkotlin/Function0;", "", "content", "a", "(Lkj0/a;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "c", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "b", "", "text", "d", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface l {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: renamed from: kj0.l$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lkj0/l$a;", "", "<init>", "()V", "Lkj0/l$a$a;", "b", "Lkj0/l$a$a;", "a", "()Lkj0/l$a$a;", "Default", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final C0024a Default = new C0024a();

        /* JADX INFO: renamed from: kj0.l$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkj0/l$a$a;", "Lkj0/l;", "<init>", "()V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0024a implements l {
            @Override // kj0.l
            public /* bridge */ void a(a aVar, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i) {
                b.a(this, aVar, function2, composer, i);
            }

            @Override // kj0.l
            public /* bridge */ void b(Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i) {
                b.b(this, function2, composer, i);
            }

            @Override // kj0.l
            public /* bridge */ void c(Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i) {
                b.c(this, function2, composer, i);
            }

            @Override // kj0.l
            public /* bridge */ void d(String str, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i) {
                b.d(this, str, function2, composer, i);
            }
        }

        private Companion() {
        }

        public final C0024a a() {
            return Default;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class b {
        public static void a(l lVar, a aVar, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(aVar, "entry");
            Intrinsics.checkNotNullParameter(function2, "content");
            composer.v(2130724195);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2130724195, i, -1, "com.salesforce.android.smi.ui.ViewComponents.ChatFeedEntry (ViewComponents.kt:19)");
            }
            function2.invoke(composer, Integer.valueOf((i >> 3) & 14));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
        }

        public static void b(l lVar, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(function2, "content");
            composer.v(1406000704);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1406000704, i, -1, "com.salesforce.android.smi.ui.ViewComponents.ChatTopAppBar (ViewComponents.kt:39)");
            }
            function2.invoke(composer, Integer.valueOf(i & 14));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
        }

        public static void c(l lVar, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(function2, "content");
            composer.v(-617722044);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-617722044, i, -1, "com.salesforce.android.smi.ui.ViewComponents.ConversationClosed (ViewComponents.kt:29)");
            }
            function2.invoke(composer, Integer.valueOf(i & 14));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
        }

        public static void d(l lVar, String str, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(str, "text");
            Intrinsics.checkNotNullParameter(function2, "content");
            composer.v(-890106744);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-890106744, i, -1, "com.salesforce.android.smi.ui.ViewComponents.MarkdownContent (ViewComponents.kt:55)");
            }
            function2.invoke(composer, Integer.valueOf((i >> 3) & 14));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
        }
    }

    void a(a aVar, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i);

    void b(Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i);

    void c(Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i);

    void d(String str, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i);
}
