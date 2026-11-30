package u0;

import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.compose.foundation.t1;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s0.TextContextMenuData;
import s0.TextContextMenuItem;
import s0.TextContextMenuRemoteActionItem;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0002\"(B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0017JM\u0010 \u001a\u00028\u0000\"\b\b\u0000\u0010\u001a*\u00020\u0019\"\b\b\u0001\u0010\u001b*\u00020\u00192\u0006\u0010\u001c\u001a\u00028\u00012\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u001d0\u00042\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0002¢\u0006\u0004\b \u0010!J\u0018\u0010\"\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u001d¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u001d¢\u0006\u0004\b&\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010'R\"\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R \u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001d0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010)R \u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001d0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010)R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lu0/k;", "Lw0/j;", "Landroid/view/View;", "view", "Lkotlin/Function1;", "Lu0/k0;", "callbackInjector", "Lkotlin/Function0;", "Lx2/r;", "coordinatesProvider", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Lu0/k$b;", "session", "Lw0/i;", "dataProvider", "s", "(Lu0/k$b;Lw0/i;)Lu0/k0;", "Ls0/c;", "y", "(Lw0/i;)Ls0/c;", "Lh2/g;", "w", "(Lw0/i;)Lh2/g;", "r", "", "T", "S", "scope", "", "onValueChanged", "block", "A", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "a", "(Lw0/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "G", "()V", "v", "Landroid/view/View;", "b", "Lkotlin/jvm/functions/Function1;", "c", "Lkotlin/jvm/functions/Function0;", "Landroidx/compose/foundation/t1;", "d", "Landroidx/compose/foundation/t1;", "mutatorMutex", "Landroidx/compose/runtime/snapshots/k;", "e", "Landroidx/compose/runtime/snapshots/k;", "snapshotStateObserver", "f", "onDataChange", "g", "onPositionChange", "Landroid/view/ActionMode;", "h", "Landroid/view/ActionMode;", "actionMode", "Ljava/lang/Runnable;", "i", "Ljava/lang/Runnable;", "startActionModeRunnable", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidTextContextMenuToolbarProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,495:1\n1#2:496\n*E\n"})
public final class k implements w0.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final View view;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final Function1<k0, k0> callbackInjector;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function0<x2.r> coordinatesProvider;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t1 mutatorMutex = new t1();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.compose.runtime.snapshots.k snapshotStateObserver = new androidx.compose.runtime.snapshots.k(new Function1() { // from class: u0.d
        public final Object invoke(Object obj) {
            return k.E(this.f21979a, (Function0) obj);
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<Object, Unit> onDataChange = new Function1() { // from class: u0.e
        public final Object invoke(Object obj) {
            return k.C(this.f21981a, obj);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<Object, Unit> onPositionChange = new Function1() { // from class: u0.f
        public final Object invoke(Object obj) {
            return k.D(this.f21987a, obj);
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private ActionMode actionMode;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Runnable startActionModeRunnable;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010 R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\"R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lu0/k$a;", "Lu0/k0;", "Ls0/g;", "session", "Lkotlin/Function0;", "Ls0/c;", "dataBuilder", "Lh2/g;", "positioner", "Landroid/view/View;", "view", "<init>", "(Ls0/g;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroid/view/View;)V", "Landroid/view/Menu;", "menu", "", "c", "(Landroid/view/Menu;)Z", "Landroid/view/ActionMode;", "mode", "a", "(Landroid/view/ActionMode;Landroid/view/View;)Lh2/g;", "onCreateActionMode", "(Landroid/view/ActionMode;Landroid/view/Menu;)Z", "onPrepareActionMode", "Landroid/view/MenuItem;", "item", "onActionItemClicked", "(Landroid/view/ActionMode;Landroid/view/MenuItem;)Z", "", "onDestroyActionMode", "(Landroid/view/ActionMode;)V", "Ls0/g;", "b", "Lkotlin/jvm/functions/Function0;", "d", "Landroid/view/View;", "e", "Ls0/c;", "previousData", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAndroidTextContextMenuToolbarProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider$TextActionModeCallbackImpl\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,495:1\n35#2,5:496\n1#3:501\n*S KotlinDebug\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider$TextActionModeCallbackImpl\n*L\n274#1:496,5\n*E\n"})
    static final class a implements k0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final s0.g session;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final Function0<TextContextMenuData> dataBuilder;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private Function0<h2.g> positioner;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final View view;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private TextContextMenuData previousData;

        public a(@NotNull s0.g gVar, @NotNull Function0<TextContextMenuData> function0, @NotNull Function0<h2.g> function1, @NotNull View view) {
            this.session = gVar;
            this.dataBuilder = function0;
            this.positioner = function1;
            this.view = view;
        }

        private final boolean c(Menu menu) {
            TextContextMenuData textContextMenuData = (TextContextMenuData) this.dataBuilder.invoke();
            if (Intrinsics.areEqual(textContextMenuData, this.previousData)) {
                return false;
            }
            menu.clear();
            List<s0.b> listB = textContextMenuData.b();
            int size = listB.size();
            int i6 = 1;
            int i7 = 1;
            for (int i8 = 0; i8 < size; i8++) {
                final s0.b bVar = listB.get(i8);
                if (bVar instanceof TextContextMenuItem) {
                    int i9 = i6 + 1;
                    MenuItem menuItemAdd = menu.add(i7, i6, i6, ((TextContextMenuItem) bVar).getLabel());
                    menuItemAdd.setShowAsAction(2);
                    menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: u0.j
                        @Override // android.view.MenuItem.OnMenuItemClickListener
                        public final boolean onMenuItemClick(MenuItem menuItem) {
                            return k.a.d(bVar, this, menuItem);
                        }
                    });
                    i6 = i9;
                } else if (bVar instanceof TextContextMenuRemoteActionItem) {
                    TextContextMenuRemoteActionItem textContextMenuRemoteActionItem = (TextContextMenuRemoteActionItem) bVar;
                    y0.f22094a.e(menu, i6, this.view.getContext(), textContextMenuRemoteActionItem.getTextClassification(), textContextMenuRemoteActionItem.getIndex());
                    i6++;
                } else if (bVar instanceof s0.f) {
                    i7++;
                }
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean d(s0.b bVar, a aVar, MenuItem menuItem) {
            ((TextContextMenuItem) bVar).d().invoke(aVar.session);
            return true;
        }

        @Override // u0.k0
        @NotNull
        public h2.g a(@NotNull ActionMode mode, @Nullable View view) {
            return (h2.g) this.positioner.invoke();
        }

        @Override // u0.k0
        public boolean onActionItemClicked(@NotNull ActionMode mode, @NotNull MenuItem item) {
            return false;
        }

        @Override // u0.k0
        public boolean onCreateActionMode(@NotNull ActionMode mode, @NotNull Menu menu) {
            c(menu);
            return menu.size() > 0;
        }

        @Override // u0.k0
        public void onDestroyActionMode(@NotNull ActionMode mode) {
            this.session.close();
        }

        @Override // u0.k0
        public boolean onPrepareActionMode(@NotNull ActionMode mode, @NotNull Menu menu) {
            return c(menu);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\t¨\u0006\u000b"}, d2 = {"Lu0/k$b;", "Ls0/g;", "<init>", "()V", "", "close", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lym0/g;", "Lym0/g;", "channel", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class b implements s0.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final ym0.g<Unit> channel = ym0.j.b(0, (ym0.a) null, (Function1) null, 7, (Object) null);

        @Nullable
        public final Object a(@NotNull Continuation<? super Unit> continuation) {
            Object objL = this.channel.l(continuation);
            return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.INSTANCE;
        }

        @Override // s0.g
        public void close() {
            this.channel.e(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider$showTextContextMenu$2", f = "AndroidTextContextMenuToolbarProvider.android.kt", i = {}, l = {180}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nAndroidTextContextMenuToolbarProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider$showTextContextMenu$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,495:1\n1#2:496\n*E\n"})
    static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f22024o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ w0.i f22026q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(w0.i iVar, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f22026q = iVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(k kVar, k0 k0Var, b bVar) {
            ActionMode actionModeB = u0.f22079a.b(kVar.view, k0Var);
            Intrinsics.areEqual(kVar.actionMode, actionModeB);
            if (actionModeB == null) {
                bVar.close();
            }
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return k.this.new c(this.f22026q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f22024o;
            try {
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    final b bVar = new b();
                    final k0 k0VarS = k.this.s(bVar, this.f22026q);
                    Looper looperMyLooper = Looper.myLooper();
                    Handler handler = k.this.view.getHandler();
                    if (looperMyLooper != (handler != null ? handler.getLooper() : null)) {
                        Runnable runnable = k.this.startActionModeRunnable;
                        if (runnable == null) {
                            final k kVar = k.this;
                            Runnable runnable2 = new Runnable() { // from class: u0.l
                                @Override // java.lang.Runnable
                                public final void run() {
                                    k.c.c(kVar, k0VarS, bVar);
                                }
                            };
                            k.this.startActionModeRunnable = runnable2;
                            runnable = runnable2;
                        }
                        Boxing.boxBoolean(k.this.view.post(runnable));
                    } else {
                        k kVar2 = k.this;
                        ActionMode actionModeB = u0.f22079a.b(kVar2.view, k0VarS);
                        if (actionModeB == null) {
                            return Unit.INSTANCE;
                        }
                        kVar2.actionMode = actionModeB;
                    }
                    this.f22024o = 1;
                    if (bVar.a(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                k.this.snapshotStateObserver.f();
                ActionMode actionMode = k.this.actionMode;
                if (actionMode != null) {
                    actionMode.finish();
                }
                Runnable runnable3 = k.this.startActionModeRunnable;
                if (runnable3 != null) {
                    Boxing.boxBoolean(k.this.view.removeCallbacks(runnable3));
                }
                k.this.actionMode = null;
                return Unit.INSTANCE;
            } catch (Throwable th) {
                k.this.snapshotStateObserver.f();
                ActionMode actionMode2 = k.this.actionMode;
                if (actionMode2 != null) {
                    actionMode2.finish();
                }
                Runnable runnable4 = k.this.startActionModeRunnable;
                if (runnable4 != null) {
                    Boxing.boxBoolean(k.this.view.removeCallbacks(runnable4));
                }
                k.this.actionMode = null;
                throw th;
            }
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(@NotNull View view, @Nullable Function1<? super k0, ? extends k0> function1, @NotNull Function0<? extends x2.r> function0) {
        this.view = view;
        this.callbackInjector = function1;
        this.coordinatesProvider = function0;
    }

    private final <T, S> T A(S scope, Function1<? super S, Unit> onValueChanged, final Function0<? extends T> block) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        this.snapshotStateObserver.k(scope, onValueChanged, new Function0() { // from class: u0.c
            public final Object invoke() {
                return k.B(objectRef, block);
            }
        });
        T t5 = (T) objectRef.element;
        if (t5 != null) {
            return t5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("result");
        return (T) Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(Ref.ObjectRef objectRef, Function0 function0) {
        objectRef.element = function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(k kVar, Object obj) {
        ActionMode actionMode = kVar.actionMode;
        if (actionMode != null) {
            actionMode.invalidate();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(k kVar, Object obj) {
        ActionMode actionMode = kVar.actionMode;
        if (actionMode != null) {
            u0.f22079a.a(actionMode);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(k kVar, final Function0 function0) {
        Handler handler = kVar.view.getHandler();
        if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
            function0.invoke();
        } else {
            Handler handler2 = kVar.view.getHandler();
            if (handler2 != null) {
                handler2.post(new Runnable() { // from class: u0.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        k.F(function0);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(Function0 function0) {
        function0.invoke();
    }

    private final h2.g r(w0.i dataProvider) {
        x2.r rVar = (x2.r) this.coordinatesProvider.invoke();
        return dataProvider.G1(rVar).t(x2.s.e(rVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final k0 s(b session, final w0.i dataProvider) {
        k0 k0Var;
        a aVar = new a(session, new Function0() { // from class: u0.g
            public final Object invoke() {
                return k.t(this.f21992a, dataProvider);
            }
        }, new Function0() { // from class: u0.h
            public final Object invoke() {
                return k.u(this.f21995a, dataProvider);
            }
        }, this.view);
        Function1<k0, k0> function1 = this.callbackInjector;
        return (function1 == null || (k0Var = (k0) function1.invoke(aVar)) == null) ? aVar : k0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextContextMenuData t(k kVar, w0.i iVar) {
        return kVar.y(iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h2.g u(k kVar, w0.i iVar) {
        return kVar.w(iVar);
    }

    private final h2.g w(final w0.i dataProvider) {
        return (h2.g) A("positioner", this.onPositionChange, new Function0() { // from class: u0.b
            public final Object invoke() {
                return k.x(this.f21968a, dataProvider);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h2.g x(k kVar, w0.i iVar) {
        return kVar.r(iVar);
    }

    private final TextContextMenuData y(final w0.i dataProvider) {
        return (TextContextMenuData) A("dataBuilder", this.onDataChange, new Function0() { // from class: u0.a
            public final Object invoke() {
                return k.z(dataProvider);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextContextMenuData z(w0.i iVar) {
        return iVar.X();
    }

    public final void G() {
        this.snapshotStateObserver.q();
    }

    @Override // w0.j
    @Nullable
    public Object a(@NotNull w0.i iVar, @NotNull Continuation<? super Unit> continuation) {
        Object objE = t1.e(this.mutatorMutex, null, new c(iVar, null), continuation, 1, null);
        return objE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objE : Unit.INSTANCE;
    }

    public final void v() {
        this.snapshotStateObserver.r();
        this.snapshotStateObserver.f();
        ActionMode actionMode = this.actionMode;
        if (actionMode != null) {
            actionMode.finish();
        }
        this.actionMode = null;
    }
}
