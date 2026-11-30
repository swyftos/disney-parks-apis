package gq;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.fragment.app.r;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.support.widget.SnowballHeader;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/fragment/app/r;", "Lpu/i;", "Ldq/c;", "headerViewModelFactory", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "snowballHeader", "", "b", "(Landroidx/fragment/app/r;Lpu/i;Lcom/disney/wdpro/support/widget/SnowballHeader;)V", "", "a", "(Landroidx/fragment/app/r;)Z", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActivityExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityExt.kt\ncom/disney/wdpro/dinecheckin/ext/ActivityExtKt\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,88:1\n19#2,3:89\n22#2:93\n29#2:94\n29#2:95\n29#2:96\n29#2:97\n29#2:98\n29#2:99\n19#3:92\n*S KotlinDebug\n*F\n+ 1 ActivityExt.kt\ncom/disney/wdpro/dinecheckin/ext/ActivityExtKt\n*L\n19#1:89,3\n19#1:93\n20#1:94\n21#1:95\n22#1:96\n29#1:97\n36#1:98\n43#1:99\n19#1:92\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: gq.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$observe$1\n+ 2 ActivityExt.kt\ncom/disney/wdpro/dinecheckin/ext/ActivityExtKt\n*L\n1#1,43:1\n20#2:44\n*E\n"})
    public static final class C0079a<T> implements s0 {
        final /* synthetic */ SnowballHeader $snowballHeader$inlined;

        public C0079a(SnowballHeader snowballHeader) {
            this.$snowballHeader$inlined = snowballHeader;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void onChanged(T t) {
            this.$snowballHeader$inlined.setHeaderTitle((String) t);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$observe$1\n+ 2 ActivityExt.kt\ncom/disney/wdpro/dinecheckin/ext/ActivityExtKt\n*L\n1#1,43:1\n21#2:44\n*E\n"})
    public static final class b<T> implements s0 {
        final /* synthetic */ SnowballHeader $snowballHeader$inlined;

        public b(SnowballHeader snowballHeader) {
            this.$snowballHeader$inlined = snowballHeader;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void onChanged(T t) {
            this.$snowballHeader$inlined.setTitleContentDescription((String) t);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$observe$1\n+ 2 ActivityExt.kt\ncom/disney/wdpro/dinecheckin/ext/ActivityExtKt\n*L\n1#1,43:1\n23#2,6:44\n*E\n"})
    public static final class c<T> implements s0 {
        final /* synthetic */ SnowballHeader $snowballHeader$inlined;

        public c(SnowballHeader snowballHeader) {
            this.$snowballHeader$inlined = snowballHeader;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void onChanged(T t) {
            if (Intrinsics.areEqual((Boolean) t, Boolean.TRUE)) {
                this.$snowballHeader$inlined.p();
            } else {
                this.$snowballHeader$inlined.k();
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$observe$1\n+ 2 ActivityExt.kt\ncom/disney/wdpro/dinecheckin/ext/ActivityExtKt\n*L\n1#1,43:1\n30#2,6:44\n*E\n"})
    public static final class d<T> implements s0 {
        final /* synthetic */ SnowballHeader $snowballHeader$inlined;

        public d(SnowballHeader snowballHeader) {
            this.$snowballHeader$inlined = snowballHeader;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void onChanged(T t) {
            View view = (View) t;
            if (view != null) {
                this.$snowballHeader$inlined.e(view);
                return;
            }
            RelativeLayout rightViewContainer = this.$snowballHeader$inlined.getRightViewContainer();
            if (rightViewContainer != null) {
                rightViewContainer.removeAllViews();
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$observe$1\n+ 2 ActivityExt.kt\ncom/disney/wdpro/dinecheckin/ext/ActivityExtKt\n*L\n1#1,43:1\n37#2,6:44\n*E\n"})
    public static final class e<T> implements s0 {
        final /* synthetic */ SnowballHeader $snowballHeader$inlined;

        public e(SnowballHeader snowballHeader) {
            this.$snowballHeader$inlined = snowballHeader;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void onChanged(T t) {
            if (Intrinsics.areEqual((Boolean) t, Boolean.FALSE)) {
                this.$snowballHeader$inlined.k();
            } else {
                this.$snowballHeader$inlined.p();
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$observe$1\n+ 2 ActivityExt.kt\ncom/disney/wdpro/dinecheckin/ext/ActivityExtKt\n*L\n1#1,43:1\n44#2,5:44\n*E\n"})
    public static final class f<T> implements s0 {
        final /* synthetic */ SnowballHeader $snowballHeader$inlined;

        public f(SnowballHeader snowballHeader) {
            this.$snowballHeader$inlined = snowballHeader;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void onChanged(T t) {
            dq.b.HeaderNavigationAction headerNavigationAction = (dq.b.HeaderNavigationAction) t;
            this.$snowballHeader$inlined.setNavigationIcon(headerNavigationAction != null ? headerNavigationAction.getNavigationIcon() : 0);
            this.$snowballHeader$inlined.getToolbar().setNavigationOnClickListener(new g(headerNavigationAction));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class g implements View.OnClickListener {
        final /* synthetic */ dq.b.HeaderNavigationAction $navigationAction;

        g(dq.b.HeaderNavigationAction headerNavigationAction) {
            this.$navigationAction = headerNavigationAction;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Function0<Unit> function0D;
            dq.b.HeaderNavigationAction headerNavigationAction = this.$navigationAction;
            if (headerNavigationAction == null || (function0D = headerNavigationAction.d()) == null) {
                return;
            }
            function0D.invoke();
        }
    }

    public static final boolean a(r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        List<eq.a> listE0 = rVar.getSupportFragmentManager().E0();
        Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
        for (eq.a aVar : listE0) {
            if ((aVar instanceof eq.a) && aVar.isResumed()) {
                return aVar.a();
            }
        }
        return false;
    }

    public static final void b(r rVar, pu.i<dq.c> iVar, SnowballHeader snowballHeader) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        Intrinsics.checkNotNullParameter(iVar, "headerViewModelFactory");
        Intrinsics.checkNotNullParameter(snowballHeader, "snowballHeader");
        dq.c cVar = (dq.c) v1.d(rVar, iVar).a(dq.c.class);
        cVar.G().observe(rVar, new C0079a(snowballHeader));
        cVar.F().observe(rVar, new b(snowballHeader));
        cVar.I().observe(rVar, new c(snowballHeader));
        cVar.H().observe(rVar, new d(snowballHeader));
        cVar.J().observe(rVar, new e(snowballHeader));
        cVar.E().observe(rVar, new f(snowballHeader));
    }
}
