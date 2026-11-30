package ui0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import n1.m;
import n1.w;
import org.bouncycastle.i18n.TextBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bJ%\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\t\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0017¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0017¢\u0006\u0004\b\u000b\u0010\nJ%\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0017¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lui0/l;", "", "Lui0/a;", "entry", "Lkotlin/Function0;", "", "content", "d", "(Lui0/a;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "c", "(Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "a", "", TextBundle.TEXT_ENTRY, "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface l {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: renamed from: ui0.l$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lui0/l$a;", "", "<init>", "()V", "Lui0/l$a$a;", "b", "Lui0/l$a$a;", "a", "()Lui0/l$a$a;", "Default", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private static final C0087a Default = new C0087a();

        /* JADX INFO: renamed from: ui0.l$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lui0/l$a$a;", "Lui0/l;", "<init>", "()V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0087a implements l {
            @Override // ui0.l
            public /* bridge */ void a(@NotNull Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, int i) {
                b.b(this, function2, mVar, i);
            }

            @Override // ui0.l
            public /* bridge */ void b(@NotNull String str, @NotNull Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, int i) {
                b.d(this, str, function2, mVar, i);
            }

            @Override // ui0.l
            public /* bridge */ void c(@NotNull Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, int i) {
                b.c(this, function2, mVar, i);
            }

            @Override // ui0.l
            public /* bridge */ void d(@NotNull a aVar, @NotNull Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, int i) {
                b.a(this, aVar, function2, mVar, i);
            }
        }

        private Companion() {
        }

        @NotNull
        public final C0087a a() {
            return Default;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class b {
        public static void a(@NotNull l lVar, @NotNull a aVar, @NotNull Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, int i) {
            Intrinsics.checkNotNullParameter(aVar, "entry");
            Intrinsics.checkNotNullParameter(function2, "content");
            mVar.s(2130724195);
            if (w.P()) {
                w.Y(2130724195, i, -1, "com.salesforce.android.smi.ui.ViewComponents.ChatFeedEntry (ViewComponents.kt:19)");
            }
            function2.invoke(mVar, Integer.valueOf((i >> 3) & 14));
            if (w.P()) {
                w.X();
            }
            mVar.q();
        }

        public static void b(@NotNull l lVar, @NotNull Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, int i) {
            Intrinsics.checkNotNullParameter(function2, "content");
            mVar.s(1406000704);
            if (w.P()) {
                w.Y(1406000704, i, -1, "com.salesforce.android.smi.ui.ViewComponents.ChatTopAppBar (ViewComponents.kt:39)");
            }
            function2.invoke(mVar, Integer.valueOf(i & 14));
            if (w.P()) {
                w.X();
            }
            mVar.q();
        }

        public static void c(@NotNull l lVar, @NotNull Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, int i) {
            Intrinsics.checkNotNullParameter(function2, "content");
            mVar.s(-617722044);
            if (w.P()) {
                w.Y(-617722044, i, -1, "com.salesforce.android.smi.ui.ViewComponents.ConversationClosed (ViewComponents.kt:29)");
            }
            function2.invoke(mVar, Integer.valueOf(i & 14));
            if (w.P()) {
                w.X();
            }
            mVar.q();
        }

        public static void d(@NotNull l lVar, @NotNull String str, @NotNull Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, int i) {
            Intrinsics.checkNotNullParameter(str, TextBundle.TEXT_ENTRY);
            Intrinsics.checkNotNullParameter(function2, "content");
            mVar.s(-890106744);
            if (w.P()) {
                w.Y(-890106744, i, -1, "com.salesforce.android.smi.ui.ViewComponents.MarkdownContent (ViewComponents.kt:55)");
            }
            function2.invoke(mVar, Integer.valueOf((i >> 3) & 14));
            if (w.P()) {
                w.X();
            }
            mVar.q();
        }
    }

    void a(@NotNull Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, int i);

    void b(@NotNull String str, @NotNull Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, int i);

    void c(@NotNull Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, int i);

    void d(@NotNull a aVar, @NotNull Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, int i);
}
