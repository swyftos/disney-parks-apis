package vd;

import a0.a1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.compose.ui.platform.ComposeView;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pd.j;
import pd.n;
import pd.o;
import pd.r;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00018B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001e\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010#\u001a\u00020\u00182\u0010\u0010\"\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030!0 H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00182\u0006\u0010*\u001a\u00020)H\u0001¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00103\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00102R\u001e\u00106\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00069"}, d2 = {"Lvd/f;", "Lsd/a;", "Lpd/j;", "inAppMessage", "Lpd/o;", "presentationDelegate", "Lpd/r;", "presentationUtilityProvider", "Lsd/b;", "appLifecycleProvider", "Lkotlinx/coroutines/p0;", "mainScope", "<init>", "(Lpd/j;Lpd/o;Lpd/r;Lsd/b;Lkotlinx/coroutines/p0;)V", "Lvd/h;", "B", "()Lvd/h;", "C", "()Lpd/j;", "Landroid/content/Context;", "activityContext", "Landroidx/compose/ui/platform/ComposeView;", "q", "(Landroid/content/Context;)Landroidx/compose/ui/platform/ComposeView;", "", "p", "()Z", "Lkotlin/Function0;", "", "onAnimationComplete", "m", "(Lkotlin/jvm/functions/Function0;)V", "", "Lpd/n;", "visiblePresentations", "t", "(Ljava/util/List;)Z", "Landroid/webkit/WebView;", "webView", "A", "(Landroid/webkit/WebView;)Landroid/webkit/WebView;", "", "uri", "D", "(Ljava/lang/String;)Z", "k", "Lpd/j;", "l", "Lpd/r;", "Lvd/a;", "Lvd/a;", "inAppMessageEventHandler", "n", "Lkotlin/jvm/functions/Function0;", "animationCompleteCallback", "o", "a", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nInAppMessagePresentable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InAppMessagePresentable.kt\ncom/adobe/marketing/mobile/services/ui/message/InAppMessagePresentable\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,201:1\n1747#2,3:202\n*S KotlinDebug\n*F\n+ 1 InAppMessagePresentable.kt\ncom/adobe/marketing/mobile/services/ui/message/InAppMessagePresentable\n*L\n135#1:202,3\n*E\n"})
public final class f extends sd.a<j> {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final j inAppMessage;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final r presentationUtilityProvider;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    private final a inAppMessageEventHandler;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    private Function0<Unit> animationCompleteCallback;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "url", "", "a", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 5, 1})
    static final class b extends Lambda implements Function1<String, Boolean> {
        b() {
            super(1);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "url");
            return Boolean.valueOf(f.this.D(str));
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "(Ln1/m;I)V"}, k = 3, mv = {1, 5, 1})
    static final class c extends Lambda implements Function2<m, Integer, Unit> {

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class a extends Lambda implements Function1<WebView, Unit> {
            final /* synthetic */ f l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(f fVar) {
                super(1);
                this.l = fVar;
            }

            public final void a(@NotNull WebView webView) {
                Intrinsics.checkNotNullParameter(webView, "it");
                this.l.A(webView);
                this.l.inAppMessageEventHandler.b(webView);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((WebView) obj);
                return Unit.INSTANCE;
            }
        }

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ f l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(f fVar) {
                super(0);
                this.l = fVar;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m251invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m251invoke() {
                if (this.l.getState() != pd.m.a.DETACHED) {
                    return;
                }
                Function0 function0 = this.l.animationCompleteCallback;
                if (function0 != null) {
                    function0.invoke();
                }
                this.l.animationCompleteCallback = null;
            }
        }

        /* JADX INFO: renamed from: vd.f$c$c, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class C0102c extends Lambda implements Function0<Unit> {
            final /* synthetic */ f l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0102c(f fVar) {
                super(0);
                this.l = fVar;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m252invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m252invoke() {
                this.l.inAppMessage.getEventListener().e(this.l);
                this.l.dismiss();
            }
        }

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class d extends Lambda implements Function1<g.d, Unit> {
            final /* synthetic */ f l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(f fVar) {
                super(1);
                this.l = fVar;
            }

            public final void a(@NotNull g.d dVar) {
                Intrinsics.checkNotNullParameter(dVar, "gesture");
                this.l.dismiss();
                String str = this.l.inAppMessage.getSettings().i().get(dVar);
                if (str != null) {
                    this.l.D(str);
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((g.d) obj);
                return Unit.INSTANCE;
            }
        }

        c() {
            super(2);
        }

        public final void a(@Nullable m mVar, int i) {
            if ((i & 11) == 2 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-2139146386, i, -1, "com.adobe.marketing.mobile.services.ui.message.InAppMessagePresentable.getContent.<anonymous>.<anonymous> (InAppMessagePresentable.kt:85)");
            }
            a0.d.b(f.this.getPresentationStateManager(), f.this.inAppMessage.getSettings(), new a(f.this), new b(f.this), new C0102c(f.this), new d(f.this), mVar, a1.d | 64);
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
    public f(@NotNull j jVar, @Nullable o oVar, @NotNull r rVar, @NotNull sd.b bVar, @NotNull p0 p0Var) {
        super(jVar, rVar, oVar, bVar, p0Var);
        Intrinsics.checkNotNullParameter(jVar, "inAppMessage");
        Intrinsics.checkNotNullParameter(rVar, "presentationUtilityProvider");
        Intrinsics.checkNotNullParameter(bVar, "appLifecycleProvider");
        Intrinsics.checkNotNullParameter(p0Var, "mainScope");
        this.inAppMessage = jVar;
        this.presentationUtilityProvider = rVar;
        a aVar = new a(new LinkedHashMap(), p0Var);
        this.inAppMessageEventHandler = aVar;
        jVar.f(aVar);
    }

    private final h B() {
        return new h(this.inAppMessage.getSettings(), this.presentationUtilityProvider, new b());
    }

    @NotNull
    public final WebView A(@NotNull WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setDomStorageEnabled(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
        settings.setDefaultTextEncodingName(StandardCharsets.UTF_8.name());
        settings.setMediaPlaybackRequiresUserGesture(false);
        webView.setVerticalScrollBarEnabled(this.inAppMessage.getSettings().i().isEmpty());
        webView.setHorizontalScrollBarEnabled(this.inAppMessage.getSettings().i().isEmpty());
        webView.setScrollbarFadingEnabled(true);
        webView.setScrollBarStyle(0);
        webView.setBackgroundColor(0);
        webView.setWebViewClient(B());
        return webView;
    }

    @Override // pd.m
    @NotNull
    /* JADX INFO: renamed from: C, reason: from getter and merged with bridge method [inline-methods] */
    public j a() {
        return this.inAppMessage;
    }

    public final boolean D(@NotNull String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return this.inAppMessage.getEventListener().c(this, uri) || this.presentationUtilityProvider.a(uri);
    }

    @Override // sd.a
    protected void m(@NotNull Function0<Unit> onAnimationComplete) {
        Intrinsics.checkNotNullParameter(onAnimationComplete, "onAnimationComplete");
        this.animationCompleteCallback = onAnimationComplete;
    }

    @Override // sd.a
    public boolean p() {
        return true;
    }

    @Override // sd.a
    @NotNull
    public ComposeView q(@NotNull Context activityContext) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        ComposeView composeView = new ComposeView(activityContext, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        composeView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        composeView.setContent(v.c(-2139146386, true, new c()));
        return composeView;
    }

    @Override // sd.a
    public boolean t(@NotNull List<? extends n<?>> visiblePresentations) {
        Intrinsics.checkNotNullParameter(visiblePresentations, "visiblePresentations");
        List<? extends n<?>> list = visiblePresentations;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            n nVar = (n) it.next();
            if ((nVar instanceof j) || (nVar instanceof pd.b)) {
                return true;
            }
        }
        return false;
    }
}
