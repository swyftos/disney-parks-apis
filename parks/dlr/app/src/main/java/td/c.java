package td;

import a0.a1;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import androidx.compose.ui.platform.ComposeView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.p0;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pd.h;
import pd.n;
import pd.o;
import pd.r;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000W\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0005*\u0001#\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001d\u001a\u00020\u00152\u0010\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Ltd/c;", "Lsd/a;", "Lpd/h;", "floatingButton", "Ltd/e;", "floatingButtonViewModel", "Lpd/o;", "presentationDelegate", "Lpd/r;", "presentationUtilityProvider", "Lsd/b;", "appLifecycleProvider", "Lkotlinx/coroutines/p0;", "mainScope", "<init>", "(Lpd/h;Ltd/e;Lpd/o;Lpd/r;Lsd/b;Lkotlinx/coroutines/p0;)V", "Landroid/content/Context;", "activityContext", "Landroidx/compose/ui/platform/ComposeView;", "q", "(Landroid/content/Context;)Landroidx/compose/ui/platform/ComposeView;", "", "p", "()Z", "y", "()Lpd/h;", "", "Lpd/n;", "visiblePresentations", "t", "(Ljava/util/List;)Z", "k", "Lpd/h;", "l", "Ltd/e;", "td/c$a", "m", "Ltd/c$a;", "floatingButtonEventHandler", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class c extends sd.a<h> {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final h floatingButton;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final e floatingButtonViewModel;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    private final a floatingButtonEventHandler;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"td/c$a", "Ltd/a;", "Landroid/graphics/Bitmap;", "graphic", "", "a", "(Landroid/graphics/Bitmap;)V", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a implements td.a {
        a() {
        }

        @Override // td.a
        public void a(@NotNull Bitmap graphic) {
            Intrinsics.checkNotNullParameter(graphic, "graphic");
            c.this.floatingButtonViewModel.d(graphic);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "(Ln1/m;I)V"}, k = 3, mv = {1, 5, 1})
    static final class b extends Lambda implements Function2<m, Integer, Unit> {

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ c l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(c cVar) {
                super(0);
                this.l = cVar;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m247invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m247invoke() {
                this.l.floatingButton.getEventListener().b(this.l);
            }
        }

        /* JADX INFO: renamed from: td.c$b$b, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class C0092b extends Lambda implements Function1<h2.e, Unit> {
            final /* synthetic */ c l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0092b(c cVar) {
                super(1);
                this.l = cVar;
            }

            public final void a(long j) {
                this.l.floatingButton.getEventListener().h(this.l);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a(((h2.e) obj).t());
                return Unit.INSTANCE;
            }
        }

        b() {
            super(2);
        }

        public final void a(@Nullable m mVar, int i) {
            if ((i & 11) == 2 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(302621519, i, -1, "com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonPresentable.getContent.<anonymous>.<anonymous> (FloatingButtonPresentable.kt:65)");
            }
            ud.b.a(c.this.getPresentationStateManager(), c.this.floatingButton.getSettings(), c.this.floatingButtonViewModel, new a(c.this), new C0092b(c.this), mVar, a1.d | 576);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull h hVar, @NotNull e eVar, @Nullable o oVar, @NotNull r rVar, @NotNull sd.b bVar, @NotNull p0 p0Var) {
        super(hVar, rVar, oVar, bVar, p0Var);
        Intrinsics.checkNotNullParameter(hVar, "floatingButton");
        Intrinsics.checkNotNullParameter(eVar, "floatingButtonViewModel");
        Intrinsics.checkNotNullParameter(rVar, "presentationUtilityProvider");
        Intrinsics.checkNotNullParameter(bVar, "appLifecycleProvider");
        Intrinsics.checkNotNullParameter(p0Var, "mainScope");
        this.floatingButton = hVar;
        this.floatingButtonViewModel = eVar;
        a aVar = new a();
        this.floatingButtonEventHandler = aVar;
        hVar.f(aVar);
        eVar.d(hVar.getSettings().getInitialGraphic());
    }

    @Override // sd.a
    public boolean p() {
        return false;
    }

    @Override // sd.a
    @NotNull
    public ComposeView q(@NotNull Context activityContext) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        ComposeView composeView = new ComposeView(s(activityContext), (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        composeView.setContent(v.c(302621519, true, new b()));
        return composeView;
    }

    @Override // sd.a
    public boolean t(@NotNull List<? extends n<?>> visiblePresentations) {
        Intrinsics.checkNotNullParameter(visiblePresentations, "visiblePresentations");
        return false;
    }

    @Override // pd.m
    @NotNull
    /* JADX INFO: renamed from: y, reason: from getter and merged with bridge method [inline-methods] */
    public h a() {
        return this.floatingButton;
    }
}
