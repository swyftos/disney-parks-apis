package jd;

import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.platform.ComposeView;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import id.j;
import id.n;
import id.o;
import id.r;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import s1.v;
import z.a1;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\u00132\u0010\u0010\u001a\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00190\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0017¨\u0006 "}, d2 = {"Ljd/b;", "Lld/a;", "Lid/b;", NotificationUtils.BODY_PARSE, "Lid/o;", "presentationDelegate", "Lid/r;", "presentationUtilityProvider", "Lld/b;", "appLifecycleProvider", "Lkotlinx/coroutines/p0;", "mainScope", "<init>", "(Lid/b;Lid/o;Lid/r;Lld/b;Lkotlinx/coroutines/p0;)V", "Landroid/content/Context;", "activityContext", "Landroidx/compose/ui/platform/ComposeView;", "q", "(Landroid/content/Context;)Landroidx/compose/ui/platform/ComposeView;", "", "p", "()Z", "x", "()Lid/b;", "", "Lid/n;", "visiblePresentations", "t", "(Ljava/util/List;)Z", "k", "Lid/b;", "w", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAlertPresentable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertPresentable.kt\ncom/adobe/marketing/mobile/services/ui/alert/AlertPresentable\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,81:1\n1747#2,3:82\n*S KotlinDebug\n*F\n+ 1 AlertPresentable.kt\ncom/adobe/marketing/mobile/services/ui/alert/AlertPresentable\n*L\n78#1:82,3\n*E\n"})
public final class b extends ld.a<id.b> {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final id.b alert;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "(Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 5, 1})
    static final class a extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: jd.b$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class C0060a extends Lambda implements Function0<Unit> {
            final /* synthetic */ b a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0060a(b bVar) {
                super(0);
                this.a = bVar;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m226invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m226invoke() {
                this.a.getAlert().c();
                throw null;
            }
        }

        /* JADX INFO: renamed from: jd.b$a$b, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class C0061b extends Lambda implements Function0<Unit> {
            final /* synthetic */ b a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0061b(b bVar) {
                super(0);
                this.a = bVar;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m227invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m227invoke() {
                this.a.getAlert().c();
                throw null;
            }
        }

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class c extends Lambda implements Function0<Unit> {
            final /* synthetic */ b a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(b bVar) {
                super(0);
                this.a = bVar;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m228invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m228invoke() {
                this.a.dismiss();
            }
        }

        a() {
            super(2);
        }

        public final void a(Composer composer, int i) {
            if ((i & 11) == 2 && composer.c()) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(1228840351, i, -1, "com.adobe.marketing.mobile.services.ui.alert.AlertPresentable.getContent.<anonymous>.<anonymous> (AlertPresentable.kt:47)");
            }
            ld.d presentationStateManager = b.this.getPresentationStateManager();
            b.this.getAlert().d();
            kd.a.a(presentationStateManager, null, new C0060a(b.this), new C0061b(b.this), new c(b.this), composer, a1.d);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(id.b bVar, o oVar, r rVar, ld.b bVar2, p0 p0Var) {
        super(bVar, rVar, oVar, bVar2, p0Var);
        Intrinsics.checkNotNullParameter(bVar, NotificationUtils.BODY_PARSE);
        Intrinsics.checkNotNullParameter(rVar, "presentationUtilityProvider");
        Intrinsics.checkNotNullParameter(bVar2, "appLifecycleProvider");
        Intrinsics.checkNotNullParameter(p0Var, "mainScope");
        this.alert = bVar;
    }

    @Override // ld.a
    public boolean p() {
        return false;
    }

    @Override // ld.a
    public ComposeView q(Context activityContext) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        ComposeView composeView = new ComposeView(activityContext, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        composeView.setContent(v.c(1228840351, true, new a()));
        return composeView;
    }

    @Override // ld.a
    public boolean t(List<? extends n<?>> visiblePresentations) {
        Intrinsics.checkNotNullParameter(visiblePresentations, "visiblePresentations");
        List<? extends n<?>> list = visiblePresentations;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            n nVar = (n) it.next();
            if ((nVar instanceof id.b) || (nVar instanceof j)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final id.b getAlert() {
        return this.alert;
    }

    @Override // id.m
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public id.b a() {
        return this.alert;
    }
}
